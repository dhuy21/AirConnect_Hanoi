package org.airconnecthanoi.notifications.internal;

import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Makes one sending attempt for one email of the outbox, applying the checks of
 * ADR 0008 before sending: the alert deadline (FR-NOTIF-033), the blocked-address
 * list (NFR-028) and, in demonstrator mode, the allow-list (NFR-031).
 */
@Component
public class EmailDispatcher {

	/** Attempts in all: the first one, then retries after these delays (product owner, 2026-12-06). */
	static final List<Duration> RETRY_DELAYS = List.of(Duration.ofMinutes(5), Duration.ofMinutes(15),
			Duration.ofHours(1), Duration.ofHours(4));

	static final int MAX_ATTEMPTS = RETRY_DELAYS.size() + 1;

	/** How long a claimed email is held before another caller may try it. */
	static final Duration LEASE = Duration.ofMinutes(10);

	private static final Logger log = LoggerFactory.getLogger(EmailDispatcher.class);

	private final EmailOutbox outbox;

	private final EmailSettingsStore settings;

	private final UnsubscribeLinks unsubscribeLinks;

	private final AddressProtection protection;

	private final JavaMailSender mailSender;

	private final DemonstratorMode demonstratorMode;

	private final Clock clock;

	private final TransactionTemplate newTransaction;

	private final InternetAddress from;

	public EmailDispatcher(EmailOutbox outbox, EmailSettingsStore settings, UnsubscribeLinks unsubscribeLinks,
			AddressProtection protection, JavaMailSender mailSender,
			DemonstratorMode demonstratorMode, Clock clock, PlatformTransactionManager transactionManager,
			@Value("${airconnect.email.from-address}") String fromAddress) throws Exception {
		this.outbox = outbox;
		this.settings = settings;
		this.unsubscribeLinks = unsubscribeLinks;
		this.protection = protection;
		this.mailSender = mailSender;
		this.demonstratorMode = demonstratorMode;
		this.clock = clock;
		// Called after the event's commit: every database step runs in its own transaction.
		this.newTransaction = new TransactionTemplate(transactionManager);
		this.newTransaction.setPropagationBehavior(TransactionDefinition.PROPAGATION_REQUIRES_NEW);
		this.from = new InternetAddress(fromAddress, Emails.SENDER_NAME, StandardCharsets.UTF_8.name());
	}

	/** One attempt for the email, if it is due and not held by another caller. */
	public void dispatch(UUID id) {
		Instant now = clock.instant();
		EmailOutbox.Claimed email = newTransaction.execute((status) -> outbox.claim(id, now, now.plus(LEASE)))
			.orElse(null);
		if (email == null) {
			return;
		}
		String hash = protection.hash(email.to());
		String refusal = newTransaction.execute((status) -> refusal(email, hash, now));
		if (refusal != null) {
			finish(email, refusal, hash, null);
			return;
		}
		try {
			finish(email, "sent", hash, send(email));
		}
		catch (MailException | MessagingException ex) {
			failed(email, hash, ex);
		}
	}

	private String refusal(EmailOutbox.Claimed email, String hash, Instant now) {
		if (email.notAfter() != null && now.isAfter(email.notAfter())) {
			return "dropped";
		}
		if (switchable(email) && !settings.allows(email.accountId(), email.group())) {
			return "dropped"; // switched off since it was queued (FR-NOTIF-004)
		}
		if (outbox.isBlocked(hash)) {
			return "refused";
		}
		if (demonstratorMode.isOn() && !demonstratorMode.isAllowListed(email.to())) {
			log.warn("Email {} refused: {} is not on the demonstrator allow-list", email.id(),
					AddressProtection.mask(email.to()));
			return "refused";
		}
		return null;
	}

	private String send(EmailOutbox.Claimed email) throws MessagingException {
		MimeMessage message = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(message, StandardCharsets.UTF_8.name());
		helper.setFrom(from);
		helper.setTo(email.to());
		helper.setSubject(email.subject());
		helper.setText(email.body());
		if (switchable(email)) {
			// One-click unsubscribe of mailbox providers (RFC 8058, FR-NOTIF-005).
			message.setHeader("List-Unsubscribe", "<" + unsubscribeLinks.oneClickLink(email.accountId(), email.group()) + ">");
			message.setHeader("List-Unsubscribe-Post", "List-Unsubscribe=One-Click");
		}
		mailSender.send(message);
		return message.getMessageID();
	}

	/** Workflow and alert emails to an account, which its email settings can switch off. */
	private static boolean switchable(EmailOutbox.Claimed email) {
		return !"account_security".equals(email.kind()) && email.accountId() != null && email.group() != null;
	}

	private void failed(EmailOutbox.Claimed email, String hash, Exception ex) {
		if (email.attempts() >= MAX_ATTEMPTS) {
			log.error("Email {} failed for good after {} attempts", email.id(), email.attempts(), ex);
			finish(email, "failed", hash, null);
			return;
		}
		Instant next = clock.instant().plus(RETRY_DELAYS.get(email.attempts() - 1));
		log.warn("Email {} attempt {} failed; next attempt at {}", email.id(), email.attempts(), next, ex);
		newTransaction.executeWithoutResult((status) -> outbox.retryAt(email.id(), next, clock.instant()));
	}

	private void finish(EmailOutbox.Claimed email, String outcome, String hash, String messageId) {
		newTransaction.executeWithoutResult((status) -> outbox.finish(email, outcome,
				AddressProtection.mask(email.to()), hash, messageId, clock.instant()));
	}
}
