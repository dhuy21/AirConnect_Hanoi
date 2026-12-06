package org.airconnecthanoi.notifications.internal;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.airconnecthanoi.notifications.OutgoingEmail;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Tables {@code email_outbox}, {@code email_send_log} and {@code blocked_email_address} (schema §5.2 to §5.4). */
@Repository
public class EmailOutbox {

	/** An email claimed for one sending attempt. */
	public record Claimed(UUID id, String to, UUID accountId, String kind, String group, String eventType,
			String subject, String body, Instant notAfter, int attempts, UUID demonstrationSessionId) {
	}

	private final JdbcClient jdbc;

	public EmailOutbox(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	public UUID add(OutgoingEmail email, String subject, String body, Instant now) {
		return jdbc.sql("""
				INSERT INTO email_outbox (recipient_email, recipient_account_id, email_kind, email_group, event_type,
				  subject, body_text, not_after, next_attempt_at)
				VALUES (:to, :account, :kind, :group, :event, :subject, :body, :notAfter, :now)
				RETURNING id""")
			.param("to", email.to())
			.param("account", email.recipientAccountId())
			.param("kind", email.kind().code())
			.param("group", email.group() == null ? null : email.group().code())
			.param("event", email.eventType())
			.param("subject", subject)
			.param("body", body)
			.param("notAfter", utc(email.notAfter()))
			.param("now", utc(now))
			.query(UUID.class)
			.single();
	}

	/**
	 * Claims a due email for one attempt: counts the attempt and holds the row
	 * until {@code leaseUntil}, so that no other caller sends it meanwhile.
	 */
	public Optional<Claimed> claim(UUID id, Instant now, Instant leaseUntil) {
		return jdbc.sql("""
				UPDATE email_outbox
				SET state = 'sending', attempts = attempts + 1, next_attempt_at = :lease, updated_at = :now
				WHERE id = :id AND next_attempt_at <= :now
				RETURNING id, recipient_email, recipient_account_id, email_kind, email_group, event_type, subject,
				  body_text, not_after, attempts, demonstration_session_id""")
			.param("id", id)
			.param("now", utc(now))
			.param("lease", utc(leaseUntil))
			.query((rs, row) -> new Claimed(rs.getObject("id", UUID.class), rs.getString("recipient_email"),
					rs.getObject("recipient_account_id", UUID.class), rs.getString("email_kind"),
					rs.getString("email_group"), rs.getString("event_type"), rs.getString("subject"),
					rs.getString("body_text"), instant(rs.getObject("not_after", OffsetDateTime.class)),
					rs.getInt("attempts"), rs.getObject("demonstration_session_id", UUID.class)))
			.optional();
	}

	public List<UUID> due(Instant now, int limit) {
		return jdbc.sql("SELECT id FROM email_outbox WHERE next_attempt_at <= :now ORDER BY next_attempt_at LIMIT :limit")
			.param("now", utc(now))
			.param("limit", limit)
			.query(UUID.class)
			.list();
	}

	public void retryAt(UUID id, Instant next, Instant now) {
		jdbc.sql("UPDATE email_outbox SET state = 'retry', next_attempt_at = :next, updated_at = :now WHERE id = :id")
			.param("id", id)
			.param("next", utc(next))
			.param("now", utc(now))
			.update();
	}

	/** Records the final outcome in the send log and removes the email from the outbox (P-12). */
	public void finish(Claimed email, String outcome, String masked, String hash, String providerMessageId,
			Instant now) {
		jdbc.sql("""
				INSERT INTO email_send_log (recipient_masked, recipient_hash, email_kind, event_type, outcome,
				  provider_message_id, sent_at, demonstration_session_id)
				VALUES (:masked, :hash, :kind, :event, :outcome, :messageId, :now, :session)""")
			.param("masked", masked)
			.param("hash", hash)
			.param("kind", email.kind())
			.param("event", email.eventType())
			.param("outcome", outcome)
			.param("messageId", providerMessageId)
			.param("now", utc(now))
			.param("session", email.demonstrationSessionId())
			.update();
		jdbc.sql("DELETE FROM email_outbox WHERE id = :id").param("id", email.id()).update();
	}

	public boolean isBlocked(String addressHash) {
		return jdbc.sql("SELECT EXISTS (SELECT 1 FROM blocked_email_address WHERE address_hash = :hash)")
			.param("hash", addressHash)
			.query(Boolean.class)
			.single();
	}

	private static OffsetDateTime utc(Instant instant) {
		return instant == null ? null : instant.atOffset(ZoneOffset.UTC);
	}

	private static Instant instant(OffsetDateTime value) {
		return value == null ? null : value.toInstant();
	}
}
