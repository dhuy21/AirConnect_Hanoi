package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.tokenIn;
import static org.airconnecthanoi.accounts.SessionTestSupport.PASSWORD;
import static org.airconnecthanoi.accounts.SessionTestSupport.REFRESH;
import static org.airconnecthanoi.accounts.SessionTestSupport.cookies;
import static org.airconnecthanoi.accounts.SessionTestSupport.refresh;
import static org.airconnecthanoi.accounts.SessionTestSupport.signInBody;
import static org.airconnecthanoi.accounts.SessionTestSupport.value;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Duration;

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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

/** R-06 forgotten password (UF-08 A1, E5; API contract §5). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=",
		"airconnect.public-url=https://staging.example.org" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class PasswordResetTest {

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

	@BeforeEach
	void setUp() throws Exception {
		SessionTestSupport.clean(jdbc);
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
		SessionTestSupport.account(jdbc, encoder, EMAIL, "active", false);
	}

	@Test
	@Covers({ "FR-ACC-014", "NFR-017", "NFR-019", "NFR-020", "NFR-021" })
	void aResetEndsEverySessionLiftsTheLockAndDoesNotSignIn() throws Exception {
		MvcResult otherBrowser = signIn(PASSWORD);
		jdbc.sql("UPDATE account SET locked_until = :until").param("until", EmailTestSupport.START.plusSeconds(600)
			.atOffset(java.time.ZoneOffset.UTC)).update();

		String token = requestLink();
		mvc.perform(postJson("/api/password-resets/confirm", confirm(token, "password1234")))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("PASSWORD_TOO_COMMON"));
		MvcResult confirmed = mvc.perform(postJson("/api/password-resets/confirm", confirm(token, NEW_PASSWORD)))
			.andExpect(status().isNoContent())
			.andReturn();
		assertThat(confirmed.getResponse().getHeaders("Set-Cookie")).as("not signed in")
			.noneMatch((header) -> header.startsWith("__Host-ACCESS=") && !header.contains("Max-Age=0"));

		assertThat(EmailTestSupport.caught()).extracting(EmailTestSupport.Caught::subject)
			.containsExactlyInAnyOrder("Choose a new password", "Your password was changed");
		mvc.perform(get("/api/auth/session").cookie(cookies(otherBrowser))).andExpect(status().isUnauthorized());
		mvc.perform(refresh(value(otherBrowser, REFRESH))).andExpect(status().isUnauthorized());

		mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, PASSWORD, false)))
			.andExpect(status().isUnauthorized());
		signIn(NEW_PASSWORD);

		mvc.perform(postJson("/api/password-resets/confirm", confirm(token, NEW_PASSWORD + "!")))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));
	}

	@Test
	@Covers({ "NFR-020", "NFR-021" })
	void linksLast1HourAndAtMost3AreSentAnHour() throws Exception {
		String token = requestLink();
		clock.advance(Duration.ofHours(1));
		mvc.perform(postJson("/api/password-resets/confirm", confirm(token, NEW_PASSWORD)))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));

		EmailTestSupport.clearMailbox();
		for (int i = 0; i < 4; i++) {
			mvc.perform(postJson("/api/password-resets", "{\"email\":\"" + EMAIL + "\"}"))
				.andExpect(status().isAccepted());
		}
		assertThat(EmailTestSupport.caught()).hasSize(3);
	}

	@Test
	@Covers({ "FR-ACC-014", "NFR-007" })
	void onlyActiveAccountsGetALinkAndTheAnswerIsAlwaysTheSame() throws Exception {
		SessionTestSupport.account(jdbc, encoder, "new@example.org", "unverified", false);
		SessionTestSupport.account(jdbc, encoder, "off@example.org", "suspended", false);
		for (String email : new String[] { "new@example.org", "off@example.org", "nobody@example.org" }) {
			mvc.perform(postJson("/api/password-resets", "{\"email\":\"" + email + "\"}"))
				.andExpect(status().isAccepted())
				.andExpect(jsonPath("$.message").value("If this address can receive it, an email is on its way."));
		}
		assertThat(EmailTestSupport.caught()).isEmpty();
	}

	private String requestLink() throws Exception {
		mvc.perform(postJson("/api/password-resets", "{\"email\":\"AN@example.org\"}")).andExpect(status().isAccepted());
		String text = EmailTestSupport.caught().get(0).text();
		assertThat(text).contains("https://staging.example.org/password-reset#token=");
		return tokenIn(text);
	}

	private MvcResult signIn(String password) throws Exception {
		return mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, password, false)))
			.andExpect(status().isOk())
			.andReturn();
	}

	private static String confirm(String token, String newPassword) {
		return "{\"token\":\"%s\",\"newPassword\":\"%s\"}".formatted(token, newPassword);
	}
}
