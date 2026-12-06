package org.airconnecthanoi.notifications;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.servlet.http.Cookie;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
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
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.support.TransactionTemplate;

/** R-07 notification list, email settings and unsubscribe (UF-10; FR-NOTIF-001 to 006, FR-NOTIF-045). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=",
		"airconnect.public-url=https://staging.example.org" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class NotificationsAndEmailSettingsTest {

	private static final String PASSWORD = "chè đậu xanh ở Hàng Bạc";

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
	Notifications notifications;

	@Autowired
	Emails emails;

	@Autowired
	TransactionTemplate transaction;

	UUID accountId;

	Cookie[] session;

	@BeforeEach
	void setUp() throws Exception {
		for (String table : new String[] { "email_outbox", "email_send_log", "consent_record", "email_link_token",
				"refresh_token", "notification", "email_settings", "account" }) {
			jdbc.sql("DELETE FROM " + table).update();
		}
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
		accountId = jdbc.sql("""
				INSERT INTO account (email, password_hash, display_name, age_confirmed_on, state)
				VALUES ('an@example.org', :hash, 'An', :today, 'active') RETURNING id""")
			.param("hash", encoder.encode(PASSWORD))
			.param("today", LocalDate.of(2026, 12, 7))
			.query(UUID.class)
			.single();
		jdbc.sql("INSERT INTO email_settings (account_id) VALUES (:id)").param("id", accountId).update();
		var signedIn = mvc.perform(post("/api/auth/session").with(csrf())
			.contentType(MediaType.APPLICATION_JSON)
			.content("{\"email\":\"an@example.org\",\"password\":\"" + PASSWORD + "\",\"rememberMe\":false}"))
			.andExpect(status().isOk())
			.andReturn();
		session = signedIn.getResponse().getCookies();
	}

	@Test
	@Covers({ "FR-NOTIF-001", "FR-NOTIF-002", "FR-NOTIF-045", "FR-DASH-001" })
	void theListHasItsUnreadCountAndMarkAllAsRead() throws Exception {
		transaction.executeWithoutResult((status) -> {
			notifications.notify(accountId, "password_reset", null, null, true);
			clock.advance(Duration.ofMinutes(1));
			notifications.notify(accountId, "password_changed", null, null, true);
		});

		mvc.perform(get("/api/me/notifications").cookie(session))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.totalItems").value(2))
			.andExpect(jsonPath("$.items[0].eventType").value("password_changed"))
			.andExpect(jsonPath("$.items[0].text").value("Your password was changed, and your other sessions were ended."))
			.andExpect(jsonPath("$.items[0].isRead").value(false));
		mvc.perform(get("/api/auth/session").cookie(session)).andExpect(jsonPath("$.unreadNotifications").value(2));

		String first = jdbc.sql("SELECT id FROM notification WHERE event_type = 'password_reset'")
			.query(String.class)
			.single();
		mvc.perform(signedIn(post("/api/me/notifications/" + first + "/read"))).andExpect(status().isNoContent());
		mvc.perform(get("/api/auth/session").cookie(session)).andExpect(jsonPath("$.unreadNotifications").value(1));
		mvc.perform(signedIn(post("/api/me/notifications/" + UUID.randomUUID() + "/read")))
			.andExpect(status().isNotFound());

		mvc.perform(signedIn(post("/api/me/notifications/read-all"))).andExpect(status().isNoContent());
		mvc.perform(get("/api/auth/session").cookie(session)).andExpect(jsonPath("$.unreadNotifications").value(0));
	}

	@Test
	@Covers({ "FR-NOTIF-004", "FR-NOTIF-006", "NFR-006" })
	void theAlertEmailIsAConsentWhileWorkflowEmailsAreSettings() throws Exception {
		mvc.perform(get("/api/me/email-settings").cookie(session))
			.andExpect(jsonPath("$.reviewEmails").value(true))
			.andExpect(jsonPath("$.alertOptIn").value(false))
			.andExpect(jsonPath("$.alertConsentWordingVersion").value("2026-12-draft-1"));

		mvc.perform(signedIn(put("/api/me/email-settings")).content(settings(false, true)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.reviewEmails").value(false))
			.andExpect(jsonPath("$.alertOptIn").value(true));
		mvc.perform(signedIn(put("/api/me/email-settings")).content(settings(false, false))).andExpect(status().isOk());
		mvc.perform(signedIn(put("/api/me/email-settings")).content(settings(true, false))).andExpect(status().isOk());

		assertThat(jdbc.sql("SELECT consent_type || '/' || channel || '/' || wording_version FROM consent_record ORDER BY recorded_at, created_at")
			.query(String.class)
			.list()).containsExactly("alert_opt_in/email_settings/2026-12-draft-1",
					"alert_withdrawal/email_settings/2026-12-draft-1");
	}

	@Test
	@Covers({ "FR-NOTIF-005", "FR-NOTIF-004" })
	void aWorkflowEmailCarriesItsUnsubscribeLinksWhichWorkWithoutSigningIn() throws Exception {
		queueReviewEmail();
		EmailTestSupport.Caught caught = EmailTestSupport.caught().get(0);
		Matcher page = Pattern.compile("https://staging.example.org/unsubscribe#token=([A-Za-z0-9_-]+)")
			.matcher(caught.text());
		assertThat(page.find()).isTrue();
		String token = page.group(1);
		assertThat(caught.headers()).containsEntry("List-Unsubscribe",
				"<https://staging.example.org/api/unsubscribe/one-click?token=" + token + ">")
			.containsEntry("List-Unsubscribe-Post", "List-Unsubscribe=One-Click");

		mvc.perform(post("/api/unsubscribe").with(csrf())
			.contentType(MediaType.APPLICATION_JSON)
			.content("{\"token\":\"" + token + "\"}"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.emailGroup").value("review"));
		assertThat(jdbc.sql("SELECT review_emails FROM email_settings").query(Boolean.class).single()).isFalse();

		EmailTestSupport.clearMailbox();
		queueReviewEmail();
		assertThat(EmailTestSupport.caught()).as("switched off: not sent").isEmpty();
		assertThat(jdbc.sql("SELECT outcome FROM email_send_log ORDER BY sent_at DESC, created_at DESC LIMIT 1")
			.query(String.class)
			.single()).isEqualTo("dropped");

		mvc.perform(post("/api/unsubscribe/one-click").param("token", token)
			.contentType(MediaType.APPLICATION_FORM_URLENCODED)
			.content("List-Unsubscribe=One-Click")).andExpect(status().isOk());
		mvc.perform(post("/api/unsubscribe").with(csrf())
			.contentType(MediaType.APPLICATION_JSON)
			.content("{\"token\":\"not-a-valid-unsubscribe-token\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LINK_INVALID"));
	}

	@Test
	@Covers({ "FR-NOTIF-005", "FR-NOTIF-006" })
	void unsubscribingFromAlertsRecordsTheWithdrawal() throws Exception {
		jdbc.sql("UPDATE email_settings SET alert_opt_in = true").update();
		String token = new UnsubscribeLinksAccess().token(jdbc, accountId, transaction, emails);
		mvc.perform(post("/api/unsubscribe/one-click").param("token", token)
			.contentType(MediaType.APPLICATION_FORM_URLENCODED)
			.content("List-Unsubscribe=One-Click")).andExpect(status().isOk());
		assertThat(jdbc.sql("SELECT alert_opt_in FROM email_settings").query(Boolean.class).single()).isFalse();
		assertThat(jdbc.sql("SELECT consent_type || '/' || channel FROM consent_record").query(String.class).list())
			.containsExactly("alert_withdrawal/unsubscribe_link");
	}

	private void queueReviewEmail() {
		transaction.executeWithoutResult((status) -> emails.queue(new OutgoingEmail("an@example.org", accountId,
				EmailKind.WORKFLOW, EmailGroup.REVIEW, "review_changes_requested", "Changes were requested",
				"Changes were requested on an update of your school.", null)));
	}

	private MockHttpServletRequestBuilder signedIn(MockHttpServletRequestBuilder request) {
		return request.with(csrf()).cookie(session).contentType(MediaType.APPLICATION_JSON);
	}

	private static String settings(boolean review, boolean alert) {
		return """
				{"reviewEmails":%s,"helpEmails":true,"reportEmails":true,"staffEmails":true,"alertOptIn":%s,
				 "alertConsentWordingVersion":"2026-12-draft-1"}""".formatted(review, alert);
	}

	/** Gets the alert group's link from an alert email, as a person would. */
	private static final class UnsubscribeLinksAccess {

		String token(JdbcClient jdbc, UUID accountId, TransactionTemplate transaction, Emails emails) throws Exception {
			transaction.executeWithoutResult((status) -> emails.queue(new OutgoingEmail("an@example.org", accountId,
					EmailKind.ALERT, EmailGroup.ALERT, "air_quality_alert", "Air quality alert", "The index passed your threshold.",
					null)));
			List<EmailTestSupport.Caught> caught = EmailTestSupport.caught();
			Matcher matcher = Pattern.compile("#token=([A-Za-z0-9_-]+)").matcher(caught.get(0).text());
			assertThat(matcher.find()).isTrue();
			return matcher.group(1);
		}
	}
}
