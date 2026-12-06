package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.SessionTestSupport.ACCESS;
import static org.airconnecthanoi.accounts.SessionTestSupport.PASSWORD;
import static org.airconnecthanoi.accounts.SessionTestSupport.REFRESH;
import static org.airconnecthanoi.accounts.SessionTestSupport.cookies;
import static org.airconnecthanoi.accounts.SessionTestSupport.refresh;
import static org.airconnecthanoi.accounts.SessionTestSupport.setCookie;
import static org.airconnecthanoi.accounts.SessionTestSupport.signInBody;
import static org.airconnecthanoi.accounts.SessionTestSupport.value;
import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Duration;
import java.util.UUID;

import jakarta.servlet.http.Cookie;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.notifications.EmailTestSupport;
import org.airconnecthanoi.shared.jobs.Cadence;
import org.airconnecthanoi.shared.jobs.ScheduledWork;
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

/** R-06 sessions: the confirmation tests of ADR 0009 and the sign-in rules of UF-08 (demonstrator mode off). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class SessionsTest {

	private static final String EMAIL = "an@example.org";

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

	@Autowired
	ScheduledWork scheduledWork;

	UUID accountId;

	@BeforeEach
	void setUp() throws Exception {
		SessionTestSupport.clean(jdbc);
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
		accountId = SessionTestSupport.account(jdbc, encoder, EMAIL, "active", false);
	}

	@Test
	@Covers({ "FR-ACC-012", "NFR-018" })
	void cookiesHaveTheAttributesOfAdr0009() throws Exception {
		MvcResult session = signIn(false);
		assertThat(setCookie(session, ACCESS)).contains("Path=/;", "Secure", "HttpOnly", "SameSite=Lax")
			.doesNotContain("Max-Age", "Expires", "Domain");
		assertThat(setCookie(session, REFRESH)).contains("Path=/api/auth;", "Secure", "HttpOnly", "SameSite=Lax")
			.doesNotContain("Max-Age", "Domain");

		MvcResult remembered = signIn(true);
		assertThat(setCookie(remembered, ACCESS)).contains("Max-Age=900");
		assertThat(setCookie(remembered, REFRESH)).contains("Max-Age=" + Duration.ofDays(30).toSeconds());
	}

	@Test
	@Covers("NFR-025")
	void signInWithoutTheCsrfHeaderIsRefused() throws Exception {
		mvc.perform(post("/api/auth/session").contentType(MediaType.APPLICATION_JSON)
			.content(signInBody(EMAIL, PASSWORD, false))).andExpect(status().isForbidden());
	}

	@Test
	@Covers({ "FR-ACC-012", "NFR-019" })
	void theAccessCookieSignsRequestsInAndApiIsDeniedByDefault() throws Exception {
		MvcResult session = signIn(false);
		mvc.perform(get("/api/auth/session").cookie(cookies(session)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.accountId").value(accountId.toString()))
			.andExpect(jsonPath("$.displayName").value("Nguyễn Văn An"))
			.andExpect(jsonPath("$.isTestAccount").value(false))
			.andExpect(jsonPath("$.unreadNotifications").value(0));

		mvc.perform(get("/api/auth/session"))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.code").value("NOT_SIGNED_IN"));
		mvc.perform(get("/api/some-future-endpoint")).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/auth/session").cookie(new Cookie(ACCESS, "forged.token.value")))
			.andExpect(status().isUnauthorized());
	}

	@Test
	@Covers({ "FR-ACC-012", "NFR-021" })
	void aWrongPasswordAndAnUnknownAddressGetTheSameAnswer() throws Exception {
		mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, "not the password", false)))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
		mvc.perform(postJson("/api/auth/session", signInBody("nobody@example.org", PASSWORD, false)))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
	}

	@Test
	@Covers("NFR-021")
	void tenFailuresLockTheAccountFor15MinutesWithANotice() throws Exception {
		for (int i = 0; i < 10; i++) {
			mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, "wrong " + i, false)))
				.andExpect(status().isUnauthorized());
		}
		assertThat(EmailTestSupport.caught()).singleElement()
			.satisfies((email) -> assertThat(email.subject()).isEqualTo("Your account is locked for 15 minutes"));

		mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, PASSWORD, false)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("ACCOUNT_LOCKED"))
			.andExpect(jsonPath("$.lockedUntil").value("2026-12-07T03:15:00Z"));
		mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, "still wrong", false)))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));

		clock.advance(Duration.ofMinutes(15));
		signIn(false);
	}

	@Test
	@Covers({ "FR-ACC-006", "FR-ACC-030" })
	void theReasonIsGivenOnlyAfterACorrectPassword() throws Exception {
		SessionTestSupport.account(jdbc, encoder, "new@example.org", "unverified", false);
		SessionTestSupport.account(jdbc, encoder, "off@example.org", "suspended", false);

		mvc.perform(postJson("/api/auth/session", signInBody("new@example.org", "wrong password", false)))
			.andExpect(jsonPath("$.code").value("INVALID_CREDENTIALS"));
		mvc.perform(postJson("/api/auth/session", signInBody("new@example.org", PASSWORD, false)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("EMAIL_NOT_VERIFIED"));
		mvc.perform(postJson("/api/auth/session", signInBody("off@example.org", PASSWORD, false)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("ACCOUNT_SUSPENDED"))
			.andExpect(jsonPath("$.suspensionReason").value("Repeated off-topic posts"));
	}

	@Test
	@Covers("NFR-018")
	void aReusedRefreshTokenRevokesItsFamilyExceptWithin10Seconds() throws Exception {
		String first = value(signIn(false), REFRESH);
		MvcResult rotated = mvc.perform(refresh(first)).andExpect(status().isOk()).andReturn();
		String second = value(rotated, REFRESH);
		assertThat(second).isNotEqualTo(first);

		clock.advance(Duration.ofSeconds(5));
		String third = value(mvc.perform(refresh(first)).andExpect(status().isOk()).andReturn(), REFRESH);

		clock.advance(Duration.ofSeconds(11));
		MvcResult reuse = mvc.perform(refresh(first))
			.andExpect(status().isUnauthorized())
			.andExpect(jsonPath("$.code").value("REFRESH_INVALID"))
			.andReturn();
		assertThat(setCookie(reuse, REFRESH)).contains("Max-Age=0");
		mvc.perform(refresh(third)).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/auth/session").cookie(new Cookie(ACCESS, value(rotated, ACCESS))))
			.andExpect(status().isUnauthorized());
	}

	@Test
	@Covers({ "NFR-018", "NFR-019" })
	void suspensionRefusesTheTokensAtOnce() throws Exception {
		MvcResult session = signIn(true);
		jdbc.sql("UPDATE account SET state = 'suspended', suspension_reason = 'Test' WHERE id = :id")
			.param("id", accountId)
			.update();

		mvc.perform(get("/api/auth/session").cookie(cookies(session))).andExpect(status().isUnauthorized());
		mvc.perform(refresh(value(session, REFRESH))).andExpect(status().isUnauthorized());
	}

	@Test
	@Covers("NFR-018")
	void aStaffSessionEndsAfter2HoursWithoutRefreshAnd12HoursInAll() throws Exception {
		jdbc.sql("INSERT INTO role_grant (account_id, role) VALUES (:id, 'moderator')").param("id", accountId).update();

		String idle = value(signIn(true), REFRESH);
		clock.advance(Duration.ofHours(2));
		mvc.perform(refresh(idle)).andExpect(status().isUnauthorized());

		clock.set(EmailTestSupport.START);
		String token = value(signIn(true), REFRESH);
		for (int hour = 1; hour < 12; hour++) {
			clock.advance(Duration.ofMinutes(60));
			token = value(mvc.perform(refresh(token)).andExpect(status().isOk()).andReturn(), REFRESH);
		}
		clock.advance(Duration.ofMinutes(60));
		mvc.perform(refresh(token)).andExpect(status().isUnauthorized());
	}

	@Test
	@Covers("NFR-018")
	void rememberMeLasts30DaysFromSignInAndOtherwise24HoursWithoutRefresh() throws Exception {
		String remembered = value(signIn(true), REFRESH);
		clock.advance(Duration.ofDays(29));
		remembered = value(mvc.perform(refresh(remembered)).andExpect(status().isOk()).andReturn(), REFRESH);
		clock.advance(Duration.ofDays(1));
		mvc.perform(refresh(remembered)).andExpect(status().isUnauthorized());

		clock.set(EmailTestSupport.START);
		String browser = value(signIn(false), REFRESH);
		clock.advance(Duration.ofHours(23));
		browser = value(mvc.perform(refresh(browser)).andExpect(status().isOk()).andReturn(), REFRESH);
		clock.advance(Duration.ofHours(24));
		mvc.perform(refresh(browser)).andExpect(status().isUnauthorized());
	}

	@Test
	@Covers("FR-ACC-013")
	void signOutMakesBothCookiesUseless() throws Exception {
		MvcResult session = signIn(true);
		MvcResult out = mvc.perform(delete("/api/auth/session").with(csrf()).cookie(cookies(session)))
			.andExpect(status().isNoContent())
			.andReturn();
		assertThat(setCookie(out, ACCESS)).contains("Max-Age=0");
		assertThat(setCookie(out, REFRESH)).contains("Max-Age=0");

		mvc.perform(get("/api/auth/session").cookie(cookies(session))).andExpect(status().isUnauthorized());
		mvc.perform(refresh(value(session, REFRESH))).andExpect(status().isUnauthorized());
	}

	@Test
	void theDailyJobDeletesEndedSessionsAndRecordsItsRun() throws Exception {
		String ended = value(signIn(false), REFRESH);
		mvc.perform(refresh(ended)).andExpect(status().isOk());
		signIn(true);
		clock.advance(Duration.ofHours(25));

		scheduledWork.run(Cadence.DAILY);

		assertThat(jdbc.sql("SELECT count(*) FROM refresh_token").query(Integer.class).single())
			.as("only the remember-me session remains")
			.isOne();
		assertThat(jdbc.sql("SELECT job, outcome FROM scheduled_job_run").query().singleRow())
			.containsEntry("job", "retention")
			.containsEntry("outcome", "success");
	}

	private MvcResult signIn(boolean rememberMe) throws Exception {
		return mvc.perform(postJson("/api/auth/session", signInBody(EMAIL, PASSWORD, rememberMe)))
			.andExpect(status().isOk())
			.andReturn();
	}
}
