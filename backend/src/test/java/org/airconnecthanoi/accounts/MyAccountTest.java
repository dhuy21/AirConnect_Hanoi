package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.registration;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.tokenIn;
import static org.airconnecthanoi.accounts.SessionTestSupport.PASSWORD;
import static org.airconnecthanoi.accounts.SessionTestSupport.REFRESH;
import static org.airconnecthanoi.accounts.SessionTestSupport.cookies;
import static org.airconnecthanoi.accounts.SessionTestSupport.refresh;
import static org.airconnecthanoi.accounts.SessionTestSupport.setCookie;
import static org.airconnecthanoi.accounts.SessionTestSupport.signInBody;
import static org.airconnecthanoi.accounts.SessionTestSupport.value;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.text.Normalizer;
import java.util.UUID;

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
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

/** R-07 "My account" (UF-09; FR-ACC-029, FR-ACC-034; API contract §7). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class MyAccountTest {

	private static final String EMAIL = "an@example.org";

	private static final String NEW_PASSWORD = "mùa thu Hà Nội lá vàng rơi";

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	MockMvc mvc;

	@Autowired
	JdbcClient jdbc;

	@Autowired
	PasswordEncoder encoder;

	@Autowired
	MutableClock clock;

	UUID accountId;

	MvcResult session;

	@BeforeEach
	void setUp() throws Exception {
		SessionTestSupport.clean(jdbc);
		jdbc.sql("DELETE FROM notification").update();
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
		accountId = SessionTestSupport.account(jdbc, encoder, EMAIL, "active", false);
		jdbc.sql("INSERT INTO email_settings (account_id) VALUES (:id)").param("id", accountId).update();
		session = signIn(EMAIL, PASSWORD);
	}

	@Test
	@Covers({ "FR-ACC-034", "FR-ACC-009", "NFR-047" })
	void showsEveryDataHeldAndChangesTheDisplayName() throws Exception {
		mvc.perform(get("/api/me").cookie(cookies(session)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.accountId").value(accountId.toString()))
			.andExpect(jsonPath("$.email").value(EMAIL))
			.andExpect(jsonPath("$.pendingEmail").isEmpty())
			.andExpect(jsonPath("$.ageConfirmedOn").value("2026-12-07"))
			.andExpect(jsonPath("$.roles").isEmpty())
			.andExpect(jsonPath("$.isTestAccount").value(false));

		String decomposed = Normalizer.normalize("Trần Thị Mai", Normalizer.Form.NFD);
		mvc.perform(me(patch("/api/me")).content("{\"displayName\":\"" + decomposed + "\"}"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.displayName").value("Trần Thị Mai"));
		mvc.perform(me(patch("/api/me")).content("{\"displayName\":\"" + "x".repeat(51) + "\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LENGTH_OUT_OF_RANGE"));
	}

	@Test
	@Covers({ "FR-ACC-034", "NFR-017", "NFR-019", "FR-NOTIF-002" })
	void aPasswordChangeKeepsThisSessionAndEndsTheOthers() throws Exception {
		MvcResult otherBrowser = signIn(EMAIL, PASSWORD);
		mvc.perform(me(post("/api/me/password")).content(change("wrong password", NEW_PASSWORD)))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("CURRENT_PASSWORD_WRONG"));

		MvcResult changed = mvc.perform(me(post("/api/me/password")).content(change(PASSWORD, NEW_PASSWORD)))
			.andExpect(status().isNoContent())
			.andReturn();

		mvc.perform(get("/api/auth/session").cookie(cookies(otherBrowser))).andExpect(status().isUnauthorized());
		mvc.perform(refresh(value(otherBrowser, REFRESH))).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/auth/session").cookie(cookies(session))).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/auth/session").cookie(cookies(changed)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.unreadNotifications").value(1));
		mvc.perform(refresh(value(changed, REFRESH))).andExpect(status().isOk());
		assertThat(EmailTestSupport.caught()).extracting(EmailTestSupport.Caught::subject)
			.containsExactly("Your password was changed");
	}

	@Test
	@Covers({ "FR-ACC-034", "FR-ACC-006", "NFR-020" })
	void anEmailChangeIsVerifiedOnTheNewAddressAndTheFormerOneIsTold() throws Exception {
		SessionTestSupport.account(jdbc, encoder, "taken@example.org", "active", false);
		mvc.perform(me(post("/api/me/email-change")).content(emailChange("new@example.org", "wrong password")))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("CURRENT_PASSWORD_WRONG"));
		mvc.perform(me(post("/api/me/email-change")).content(emailChange("TAKEN@example.org", PASSWORD)))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("EMAIL_IN_USE"));

		mvc.perform(me(post("/api/me/email-change")).content(emailChange("new@example.org", PASSWORD)))
			.andExpect(status().isAccepted());
		mvc.perform(get("/api/me").cookie(cookies(session))).andExpect(jsonPath("$.pendingEmail").value("new@example.org"));
		EmailTestSupport.Caught link = EmailTestSupport.caught().get(0);
		assertThat(link.to()).isEqualTo("new@example.org");
		EmailTestSupport.clearMailbox();

		mvc.perform(postJson("/api/email-verifications", "{\"token\":\"" + tokenIn(link.text()) + "\"}"))
			.andExpect(status().isNoContent());

		mvc.perform(get("/api/me").cookie(cookies(session)))
			.andExpect(jsonPath("$.email").value("new@example.org"))
			.andExpect(jsonPath("$.pendingEmail").isEmpty());
		assertThat(EmailTestSupport.caught()).singleElement().satisfies((email) -> {
			assertThat(email.to()).isEqualTo(EMAIL);
			assertThat(email.subject()).isEqualTo("Your email address was changed");
		});
		signIn("new@example.org", PASSWORD);
	}

	@Test
	@Covers({ "FR-ACC-029", "FR-NOTIF-015", "FR-ACC-020" })
	void anAccountIsDeletedWithItsDataAndTheAddressCanRegisterAgain() throws Exception {
		jdbc.sql("INSERT INTO notification (recipient_account_id, event_type) VALUES (:id, 'password_changed')")
			.param("id", accountId)
			.update();
		mvc.perform(me(post("/api/me/deletion")).content("{\"password\":\"wrong password\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("CURRENT_PASSWORD_WRONG"));

		jdbc.sql("INSERT INTO role_grant (account_id, role) VALUES (:id, 'administrator')").param("id", accountId).update();
		mvc.perform(me(post("/api/me/deletion")).content("{\"password\":\"" + PASSWORD + "\"}"))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("LAST_ADMINISTRATOR"));
		jdbc.sql("DELETE FROM role_grant").update();

		MvcResult deleted = mvc.perform(me(post("/api/me/deletion")).content("{\"password\":\"" + PASSWORD + "\"}"))
			.andExpect(status().isNoContent())
			.andReturn();
		assertThat(setCookie(deleted, "__Host-ACCESS")).contains("Max-Age=0");
		for (String table : new String[] { "account", "notification", "email_settings", "refresh_token" }) {
			assertThat(jdbc.sql("SELECT count(*) FROM " + table).query(Integer.class).single()).as(table).isZero();
		}
		assertThat(EmailTestSupport.caught()).singleElement()
			.satisfies((email) -> assertThat(email.subject()).isEqualTo("Your account was deleted"));

		mvc.perform(postJson("/api/registrations", registration(EMAIL, PASSWORD, "An", "2000-01-01")))
			.andExpect(status().isAccepted());
		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isOne();
	}

	private MvcResult signIn(String email, String password) throws Exception {
		return mvc.perform(postJson("/api/auth/session", signInBody(email, password, false)))
			.andExpect(status().isOk())
			.andReturn();
	}

	private MockHttpServletRequestBuilder me(MockHttpServletRequestBuilder request) {
		return request.with(csrf()).cookie(cookies(session)).contentType(MediaType.APPLICATION_JSON);
	}

	private static String change(String current, String next) {
		return "{\"currentPassword\":\"%s\",\"newPassword\":\"%s\"}".formatted(current, next);
	}

	private static String emailChange(String email, String password) {
		return "{\"newEmail\":\"%s\",\"currentPassword\":\"%s\"}".formatted(email, password);
	}
}
