package org.airconnecthanoi.notifications;

import java.time.Clock;
import java.util.UUID;

import org.airconnecthanoi.notifications.internal.EmailDispatcher;
import org.airconnecthanoi.notifications.internal.EmailOutbox;
import org.airconnecthanoi.notifications.internal.UnsubscribeLinks;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * The one component through which every email is sent (ADR 0008). An email is
 * written to the outbox in the transaction of the event that causes it, and sent
 * right after that transaction commits; a failed attempt is retried by the
 * 5-minute scheduled call (ADR 0008 as amended by ADR 0010).
 */
@Service
public class Emails {

	/** Sender name (FR-NOTIF-008). */
	public static final String SENDER_NAME = "AirConnect Hanoi";

	/** Footer of every email (NFR-030). */
	public static final String FOOTER = "AirConnect Hanoi — independent student project";

	/** Subject mark while demonstrator mode is on (FR-NOTIF-046). */
	public static final String DEMONSTRATOR_MARK = "[Demonstrator] ";

	private static final Logger log = LoggerFactory.getLogger(Emails.class);

	private final EmailOutbox outbox;

	private final EmailDispatcher dispatcher;

	private final DemonstratorMode demonstratorMode;

	private final UnsubscribeLinks unsubscribeLinks;

	private final Clock clock;

	private final String contactUrl;

	public Emails(EmailOutbox outbox, EmailDispatcher dispatcher, DemonstratorMode demonstratorMode,
			UnsubscribeLinks unsubscribeLinks, Clock clock, @Value("${airconnect.public-url}") String publicUrl) {
		this.outbox = outbox;
		this.dispatcher = dispatcher;
		this.demonstratorMode = demonstratorMode;
		this.unsubscribeLinks = unsubscribeLinks;
		this.clock = clock;
		this.contactUrl = publicUrl.replaceAll("/+$", "") + "/contact";
	}

	/** Queues the email in the caller's transaction; it is sent once that transaction commits. */
	@Transactional(propagation = Propagation.MANDATORY)
	public void queue(OutgoingEmail email) {
		String subject = (demonstratorMode.isOn() ? DEMONSTRATOR_MARK : "") + email.subject();
		String body = email.body() + "\n\n-- \n" + FOOTER + "\nContact: " + contactUrl + "\n";
		if (email.kind() != EmailKind.ACCOUNT_SECURITY && email.recipientAccountId() != null && email.group() != null) {
			// Workflow and alert emails can be switched off from the email itself (FR-NOTIF-005).
			body += "Stop these emails: " + unsubscribeLinks.pageLink(email.recipientAccountId(), email.group()) + "\n";
		}
		UUID id = outbox.add(email, subject, body, clock.instant());
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
			@Override
			public void afterCommit() {
				try {
					dispatcher.dispatch(id);
				}
				catch (RuntimeException ex) {
					// The email stays in the outbox; the 5-minute call sends it later.
					log.error("Sending email {} after commit failed", id, ex);
				}
			}
		});
	}
}
