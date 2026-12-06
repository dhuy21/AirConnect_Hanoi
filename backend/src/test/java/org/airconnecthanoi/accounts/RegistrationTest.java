package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.registration;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.tokenIn;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.text.Normalizer;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.notifications.EmailTestSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

/** R-05 with demonstrator mode on (UF-07; API contract §3; test plan T-2, T-3, T-5, T-6). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=true",
		"airconnect.email.allow-list=lan@example.org,minh@example.org,an@example.org",
		"airconnect.public-url=https://staging.example.org" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class RegistrationTest {

	private static final String PASSPHRASE = "chè đậu xanh ở Hàng Bạc";

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	MockMvc mvc;

	@Autowired
	JdbcClient jdbc;

	@Autowired
	MutableClock clock;

	@BeforeEach
	void clean() throws Exception {
		RegistrationTestSupport.clean(jdbc);
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
	}

	@Test
	void settingsGiveTheFormItsLimits() throws Exception {
		mvc.perform(get("/api/registrations/settings"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.privacyNoticeVersion").value("2026-12-draft-1"))
			.andExpect(jsonPath("$.minimumAge").value(16))
			.andExpect(jsonPath("$.passwordMinLength").value(8))
			.andExpect(jsonPath("$.passwordMaxLength").value(128))
			.andExpect(jsonPath("$.displayNameMaxLength").value(50));
	}

	@Test
	@Covers({ "FR-ACC-003", "FR-ACC-004", "FR-ACC-005", "FR-ACC-006", "FR-ACC-009", "FR-ACC-036", "NFR-006",
			"NFR-007", "NFR-017", "NFR-020" })
	void registersConfirmsTheAddressAndStoresNoBirthDate() throws Exception {
		mvc.perform(postJson("/api/registrations", registration("lan@example.org", PASSPHRASE, "Nguyễn Thị Lan",
				"2008-05-14")))
			.andExpect(status().isAccepted())
			.andExpect(jsonPath("$.message").value("If this address can receive it, an email is on its way."));

		Map<String, Object> account = account("lan@example.org");
		assertThat(account).containsEntry("state", "unverified")
			.containsEntry("display_name", "Nguyễn Thị Lan")
			.containsEntry("is_test_account", true)
			.containsEntry("age_confirmed_on", java.sql.Date.valueOf(LocalDate.of(2026, 12, 7)));
		assertThat((String) account.get("password_hash")).startsWith("$argon2id$v=19$m=19456,t=2,p=1$");
		assertThat(jdbc.sql("""
				SELECT count(*) FROM information_schema.columns
				WHERE table_name = 'account' AND (column_name LIKE '%birth%' OR column_name LIKE '%dob%')""")
			.query(Integer.class)
			.single()).as("no birth date is stored").isZero();
		assertThat(jdbc.sql("SELECT consent_type, wording_version, channel FROM consent_record").query().singleRow())
			.containsEntry("consent_type", "privacy_notice")
			.containsEntry("wording_version", "2026-12-draft-1")
			.containsEntry("channel", "registration_form");
		assertThat(jdbc.sql("SELECT count(*) FROM email_settings").query(Integer.class).single()).isOne();

		List<EmailTestSupport.Caught> caught = EmailTestSupport.caught();
		assertThat(caught).singleElement().satisfies((email) -> {
			assertThat(email.subject()).isEqualTo("[Demonstrator] Confirm your email address");
			assertThat(email.text()).contains("https://staging.example.org/email-verification#token=")
				.doesNotContain("Nguyễn Thị Lan");
		});
		String token = tokenIn(caught.get(0).text());
		assertThat(jdbc.sql("SELECT token_hash FROM email_link_token").query(String.class).single())
			.as("only the hash of the link is stored")
			.hasSize(64)
			.isNotEqualTo(token);

		mvc.perform(postJson("/api/email-verifications", "{\"token\":\"" + token + "\"}"))
			.andExpect(status().isNoContent());
		assertThat(account("lan@example.org")).containsEntry("state", "active");

		mvc.perform(postJson("/api/email-verifications", "{\"token\":\"" + token + "\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));
	}

	@Test
	@Covers({ "FR-ACC-004", "FR-ACC-005" })
	void under16IsRefusedCountingTheDayInHanoi() throws Exception {
		// 00:30 on 7 December in Hanoi is still 6 December in UTC.
		clock.set(Instant.parse("2026-12-06T17:30:00Z"));
		mvc.perform(postJson("/api/registrations", registration("minh@example.org", PASSPHRASE, "Minh", "2010-12-08")))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].field").value("dateOfBirth"))
			.andExpect(jsonPath("$.errors[0].code").value("UNDER_16"));
		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isZero();

		mvc.perform(postJson("/api/registrations", registration("minh@example.org", PASSPHRASE, "Minh", "2010-12-07")))
			.andExpect(status().isAccepted());
	}

	@Test
	@Covers({ "FR-ACC-007", "NFR-007" })
	void aSecondRegistrationWithTheSameAddressGetsTheSameAnswerAndNothingIsSent() throws Exception {
		mvc.perform(postJson("/api/registrations", registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")))
			.andExpect(status().isAccepted());
		EmailTestSupport.clearMailbox();

		mvc.perform(postJson("/api/registrations", registration("LAN@Example.org", PASSPHRASE, "Lan", "2000-01-01")))
			.andExpect(status().isAccepted())
			.andExpect(jsonPath("$.message").value("If this address can receive it, an email is on its way."));

		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isOne();
		assertThat(EmailTestSupport.caught()).isEmpty();
	}

	@Test
	@Covers("NFR-017")
	void passwordRules() throws Exception {
		expectFieldError(registration("lan@example.org", "password123", "Lan", "2000-01-01"), "password",
				"PASSWORD_TOO_COMMON");
		expectFieldError(registration("lan@example.org", "Password123", "Lan", "2000-01-01"), "password",
				"PASSWORD_TOO_COMMON");
		expectFieldError(registration("lan@example.org", "ngắn", "Lan", "2000-01-01"), "password",
				"PASSWORD_TOO_SHORT");
		expectFieldError(registration("lan@example.org", "x".repeat(129), "Lan", "2000-01-01"), "password",
				"PASSWORD_TOO_LONG");
		mvc.perform(postJson("/api/registrations", registration("lan@example.org", "đ".repeat(128), "Lan", "2000-01-01")))
			.andExpect(status().isAccepted());
	}

	@Test
	@Covers({ "FR-ACC-003", "NFR-047" })
	void decomposedVietnameseIsStoredInNfcAndCountedInCharacters() throws Exception {
		String fifty = "Đ".repeat(50);
		expectFieldError(registration("lan@example.org", PASSPHRASE, fifty + "a", "2000-01-01"), "displayName",
				"LENGTH_OUT_OF_RANGE");
		expectFieldError(registration("lan@example.org", PASSPHRASE, "   ", "2000-01-01"), "displayName",
				"LENGTH_OUT_OF_RANGE");

		String decomposed = Normalizer.normalize("Trần Văn Đức", Normalizer.Form.NFD);
		mvc.perform(postJson("/api/registrations", registration("an@example.org", PASSPHRASE, decomposed, "2000-01-01")))
			.andExpect(status().isAccepted());
		assertThat(account("an@example.org")).containsEntry("display_name", "Trần Văn Đức");
	}

	@Test
	@Covers("NFR-006")
	void privacyNoticeMustBeAcceptedInItsCurrentVersion() throws Exception {
		expectFieldError(registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")
			.replace("\"privacyNoticeAccepted\":true", "\"privacyNoticeAccepted\":false"), "privacyNoticeAccepted",
				"PRIVACY_NOTICE_NOT_ACCEPTED");
		expectFieldError(registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")
			.replace("2026-12-draft-1", "2026-11-draft-0"), "privacyNoticeVersion", "PRIVACY_NOTICE_OUTDATED");
	}

	@Test
	@Covers({ "FR-ACC-032", "NFR-001" })
	void anAddressOutsideTheAllowListSeesTheDemonstratorRefusal() throws Exception {
		mvc.perform(postJson("/api/registrations",
				registration("principal@school.example.vn", PASSPHRASE, "Hiệu trưởng", "1980-01-01")))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("DEMONSTRATOR_FORMS_LIMITED"));
		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isZero();
	}

	@Test
	@Covers({ "NFR-020", "NFR-021" })
	void newLinksReplaceOldOnesAtMost3TimesAnHour() throws Exception {
		mvc.perform(postJson("/api/registrations", registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")))
			.andExpect(status().isAccepted());
		String first = tokenIn(EmailTestSupport.caught().get(0).text());

		for (int i = 0; i < 4; i++) {
			clock.advance(Duration.ofMinutes(1));
			mvc.perform(postJson("/api/email-verifications/resend", "{\"email\":\"lan@example.org\"}"))
				.andExpect(status().isAccepted());
		}
		assertThat(EmailTestSupport.caught()).as("registration link and 3 new links").hasSize(4);

		mvc.perform(postJson("/api/email-verifications", "{\"token\":\"" + first + "\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));

		clock.advance(Duration.ofHours(1));
		mvc.perform(postJson("/api/email-verifications/resend", "{\"email\":\"lan@example.org\"}"))
			.andExpect(status().isAccepted());
		assertThat(EmailTestSupport.caught()).as("a new hour allows a new link").hasSize(5);

		mvc.perform(postJson("/api/email-verifications/resend", "{\"email\":\"nobody@example.org\"}"))
			.andExpect(status().isAccepted())
			.andExpect(jsonPath("$.message").value("If this address can receive it, an email is on its way."));
	}

	@Test
	@Covers("NFR-020")
	void aLinkExpiresAfter48Hours() throws Exception {
		mvc.perform(postJson("/api/registrations", registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")))
			.andExpect(status().isAccepted());
		String token = tokenIn(EmailTestSupport.caught().get(0).text());

		clock.advance(Duration.ofHours(48));
		mvc.perform(postJson("/api/email-verifications", "{\"token\":\"" + token + "\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));
		assertThat(account("lan@example.org")).containsEntry("state", "unverified");
	}

	@Test
	void tooManyRegistrationsFromOneNetworkAddressAreRefused() throws Exception {
		for (int i = 0; i < 10; i++) {
			mvc.perform(postJson("/api/registrations", "{}", "203.0.113.7")).andExpect(status().isBadRequest());
		}
		mvc.perform(postJson("/api/registrations", "{}", "203.0.113.7"))
			.andExpect(status().isTooManyRequests())
			.andExpect(header().string("Retry-After", "3600"))
			.andExpect(jsonPath("$.code").value("TOO_MANY_REQUESTS"));
	}

	@Test
	void anUnreadableBodyIsAValidationProblem() throws Exception {
		mvc.perform(postJson("/api/registrations", "{\"dateOfBirth\":\"14/05/2008\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.code").value("VALIDATION_FAILED"));
	}

	@Test
	void requestsWithoutTheCsrfHeaderAreRefused() throws Exception {
		mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/registrations")
			.contentType("application/json")
			.content(registration("lan@example.org", PASSPHRASE, "Lan", "2000-01-01")))
			.andExpect(status().isForbidden());
		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isZero();
	}

	private void expectFieldError(String json, String field, String code) throws Exception {
		mvc.perform(postJson("/api/registrations", json))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.code").value("VALIDATION_FAILED"))
			.andExpect(jsonPath("$.errors[?(@.field == '" + field + "')].code").value(code));
	}

	private Map<String, Object> account(String email) {
		return jdbc.sql("SELECT * FROM account WHERE email = :email").param("email", email).query().singleRow();
	}
}
