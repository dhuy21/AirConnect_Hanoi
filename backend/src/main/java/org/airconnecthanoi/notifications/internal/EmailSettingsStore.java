package org.airconnecthanoi.notifications.internal;

import java.time.Instant;
import java.time.ZoneOffset;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Table {@code email_settings} and the alert consents of {@code consent_record} (schema §2.3, §2.6). */
@Repository
public class EmailSettingsStore {

	/** The five switches of FR-NOTIF-004. */
	public record Settings(boolean reviewEmails, boolean helpEmails, boolean reportEmails, boolean staffEmails,
			boolean alertOptIn) {
	}

	private final JdbcClient jdbc;

	public EmailSettingsStore(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	Settings read(UUID accountId) {
		return jdbc.sql("""
				SELECT review_emails, help_emails, report_emails, staff_emails, alert_opt_in
				FROM email_settings WHERE account_id = :id""")
			.param("id", accountId)
			.query((rs, row) -> new Settings(rs.getBoolean(1), rs.getBoolean(2), rs.getBoolean(3), rs.getBoolean(4),
					rs.getBoolean(5)))
			.single();
	}

	void save(UUID accountId, Settings settings, Instant now) {
		jdbc.sql("""
				UPDATE email_settings SET review_emails = :review, help_emails = :help, report_emails = :report,
				  staff_emails = :staff, alert_opt_in = :alert, updated_at = :now
				WHERE account_id = :id""")
			.param("id", accountId)
			.param("review", settings.reviewEmails())
			.param("help", settings.helpEmails())
			.param("report", settings.reportEmails())
			.param("staff", settings.staffEmails())
			.param("alert", settings.alertOptIn())
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update();
	}

	/** Whether the recipient's settings still allow an email of this group (FR-NOTIF-004), for an active account. */
	boolean allows(UUID accountId, String emailGroup) {
		String column = switch (emailGroup) {
			case "review" -> "review_emails";
			case "help" -> "help_emails";
			case "report" -> "report_emails";
			case "staff" -> "staff_emails";
			case "alert" -> "alert_opt_in";
			default -> throw new IllegalArgumentException(emailGroup);
		};
		// A suspended account receives only account and security emails (FR-ACC-030).
		return jdbc.sql("SELECT s." + column + " FROM email_settings s JOIN account a ON a.id = s.account_id"
				+ " WHERE s.account_id = :id AND a.state = 'active'")
			.param("id", accountId)
			.query(Boolean.class)
			.optional()
			.orElse(false);
	}

	/** An alert opt-in or withdrawal (FR-NOTIF-006, NFR-006). */
	void recordAlertConsent(UUID accountId, boolean optIn, String wordingVersion, String channel, Instant now) {
		jdbc.sql("""
				INSERT INTO consent_record (subject_ref, subject_email, consent_type, recorded_at, wording_version, channel)
				SELECT id, email, :type, :now, :version, :channel FROM account WHERE id = :id""")
			.param("id", accountId)
			.param("type", optIn ? "alert_opt_in" : "alert_withdrawal")
			.param("now", now.atOffset(ZoneOffset.UTC))
			.param("version", wordingVersion)
			.param("channel", channel)
			.update();
	}
}
