package org.airconnecthanoi.notifications;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatExceptionOfType;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import java.util.Optional;

import net.javacrumbs.shedlock.core.LockConfiguration;
import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.core.SimpleLock;
import org.airconnecthanoi.Covers;
import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.shared.jobs.Cadence;
import org.airconnecthanoi.shared.jobs.ScheduledWork;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.IllegalTransactionStateException;
import org.springframework.transaction.support.TransactionTemplate;

/** Sending with demonstrator mode on (ADR 0008; test plan T-2, T-6). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=true",
		"airconnect.email.allow-list=team@example.org, Tester@Example.org",
		"airconnect.public-url=https://staging.example.org/" })
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class EmailSendingTest {

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	Emails emails;

	@Autowired
	TransactionTemplate transaction;

	@Autowired
	JdbcClient jdbc;

	@Autowired
	MutableClock clock;

	@Autowired
	ScheduledWork scheduledWork;

	@Autowired
	LockProvider lockProvider;

	@BeforeEach
	void clean() throws Exception {
		jdbc.sql("DELETE FROM email_outbox").update();
		jdbc.sql("DELETE FROM email_send_log").update();
		jdbc.sql("DELETE FROM blocked_email_address").update();
		jdbc.sql("DELETE FROM shedlock").update();
		clock.set(EmailTestSupport.START);
		EmailTestSupport.clearMailbox();
	}

	@Test
	@Covers({ "FR-NOTIF-003", "FR-NOTIF-008", "FR-NOTIF-046", "NFR-031" })
	void allowListedAddressReceivesTheMarkedEmailRightAfterCommit() throws Exception {
		queue(email("tester@example.org", EmailKind.ACCOUNT_SECURITY, null));

		assertThat(EmailTestSupport.caught()).singleElement().satisfies((caught) -> {
			assertThat(caught.fromName()).isEqualTo("AirConnect Hanoi");
			assertThat(caught.fromAddress()).isEqualTo("no-reply@example.org");
			assertThat(caught.to()).isEqualTo("tester@example.org");
			assertThat(caught.subject()).isEqualTo("[Demonstrator] Confirm your email address");
			assertThat(caught.text()).contains("Open the link to confirm.")
				.contains("AirConnect Hanoi — independent student project")
				.contains("https://staging.example.org/contact");
		});
		assertThat(outboxSize()).isZero();
		assertThat(log()).containsEntry("outcome", "sent")
			.containsEntry("recipient_masked", "te•••@ex•••.org")
			.containsEntry("email_kind", "account_security");
	}

	@Test
	@Covers({ "FR-NOTIF-046", "NFR-031" })
	void addressOutsideTheAllowListIsRefusedAndLogged() throws Exception {
		queue(email("parent@school.example.vn", EmailKind.WORKFLOW, EmailGroup.REVIEW));

		assertThat(EmailTestSupport.caught()).isEmpty();
		assertThat(outboxSize()).isZero();
		assertThat(log()).containsEntry("outcome", "refused").containsEntry("recipient_masked", "pa•••@sc•••.vn");
	}

	@Test
	@Covers("NFR-028")
	void blockedAddressIsRefused() throws Exception {
		jdbc.sql("INSERT INTO blocked_email_address (address_hash, reason, marked_at) VALUES (:hash, 'hard_bounce', now())")
			.param("hash", hashOf("team@example.org"))
			.update();

		queue(email("TEAM@example.org", EmailKind.ACCOUNT_SECURITY, null));

		assertThat(EmailTestSupport.caught()).isEmpty();
		assertThat(log()).containsEntry("outcome", "refused");
	}

	@Test
	@Covers("FR-NOTIF-033")
	void alertEmailIsDroppedAfterItsDeadline() throws Exception {
		Instant sixPmHanoi = Instant.parse("2026-12-07T11:00:00Z");
		clock.set(sixPmHanoi.plusSeconds(60));

		queue(new OutgoingEmail("team@example.org", null, EmailKind.ALERT, EmailGroup.ALERT, "alert_threshold",
				"Air quality alert", "The air quality index passed your threshold.", sixPmHanoi));

		assertThat(EmailTestSupport.caught()).isEmpty();
		assertThat(log()).containsEntry("outcome", "dropped");
	}

	@Test
	void alertEmailBeforeItsDeadlineIsSent() throws Exception {
		Instant sixPmHanoi = Instant.parse("2026-12-07T11:00:00Z");
		clock.set(sixPmHanoi.minusSeconds(60));

		queue(new OutgoingEmail("team@example.org", null, EmailKind.ALERT, EmailGroup.ALERT, "alert_threshold",
				"Air quality alert", "The air quality index passed your threshold.", sixPmHanoi));

		assertThat(EmailTestSupport.caught()).hasSize(1);
	}

	@Test
	void nothingIsSentWhenTheEventRollsBack() throws Exception {
		transaction.executeWithoutResult((status) -> {
			emails.queue(email("team@example.org", EmailKind.ACCOUNT_SECURITY, null));
			status.setRollbackOnly();
		});

		assertThat(EmailTestSupport.caught()).isEmpty();
		assertThat(outboxSize()).isZero();
	}

	@Test
	void queueingOutsideATransactionIsAProgrammingError() {
		assertThatExceptionOfType(IllegalTransactionStateException.class)
			.isThrownBy(() -> emails.queue(email("team@example.org", EmailKind.ACCOUNT_SECURITY, null)));
	}

	@Test
	void retryStepDoesNotRunWhileAnotherInstanceHoldsItsLock() throws Exception {
		insertDueEmail("team@example.org");
		Optional<SimpleLock> lock = lockProvider
			.lock(new LockConfiguration(Instant.now(), "email_retry", Duration.ofMinutes(1), Duration.ZERO));
		assertThat(lock).isPresent();

		scheduledWork.run(Cadence.EVERY_5_MINUTES);
		assertThat(outboxSize()).isOne();
		assertThat(EmailTestSupport.caught()).isEmpty();

		lock.get().unlock();
		scheduledWork.run(Cadence.EVERY_5_MINUTES);
		assertThat(outboxSize()).isZero();
		assertThat(EmailTestSupport.caught()).hasSize(1);
	}

	private void queue(OutgoingEmail email) {
		transaction.executeWithoutResult((status) -> emails.queue(email));
	}

	private static OutgoingEmail email(String to, EmailKind kind, EmailGroup group) {
		return new OutgoingEmail(to, null, kind, group, "account_verification", "Confirm your email address",
				"Open the link to confirm.", null);
	}

	private void insertDueEmail(String to) {
		jdbc.sql("""
				INSERT INTO email_outbox (recipient_email, email_kind, event_type, subject, body_text, next_attempt_at)
				VALUES (:to, 'account_security', 'account_verification', 'Subject', 'Body', :due)""")
			.param("to", to)
			.param("due", clock.instant().minusSeconds(1).atOffset(java.time.ZoneOffset.UTC))
			.update();
	}

	private String hashOf(String address) {
		return new org.airconnecthanoi.notifications.internal.AddressProtection("test-only-address-hash-key")
			.hash(address);
	}

	private int outboxSize() {
		return jdbc.sql("SELECT count(*) FROM email_outbox").query(Integer.class).single();
	}

	private Map<String, Object> log() {
		return jdbc.sql("SELECT outcome, recipient_masked, email_kind FROM email_send_log").query().singleRow();
	}
}
