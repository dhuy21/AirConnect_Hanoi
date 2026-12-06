package org.airconnecthanoi.notifications;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * An email to queue. The subject and body come from the template of the event,
 * in English, without user-written text (FR-NOTIF-007, FR-NOTIF-009).
 *
 * @param to recipient address
 * @param recipientAccountId the recipient's account, or {@code null} for a visitor
 * @param kind kind of email (FR-NOTIF-003)
 * @param group group the person can switch off, or {@code null} for account and
 * security emails and for visitors
 * @param eventType catalogue code of the event (schema §5.9)
 * @param subject subject from the template
 * @param body plain-text body from the template
 * @param notAfter for alert emails, the time after which the email is dropped
 * (18:00 Hanoi time the same day); otherwise {@code null}
 */
public record OutgoingEmail(String to, UUID recipientAccountId, EmailKind kind, EmailGroup group, String eventType,
		String subject, String body, Instant notAfter) {

	public OutgoingEmail {
		Objects.requireNonNull(to, "to");
		Objects.requireNonNull(kind, "kind");
		Objects.requireNonNull(eventType, "eventType");
		Objects.requireNonNull(subject, "subject");
		Objects.requireNonNull(body, "body");
	}
}
