package org.airconnecthanoi.notifications;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Duration;
import java.time.Instant;
import java.time.OffsetDateTime;

import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.shared.jobs.Cadence;
import org.airconnecthanoi.shared.jobs.ScheduledWork;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * With the mail server unreachable, an email is tried 5 times: at once, then
 * after 5 minutes, 15 minutes, 1 hour and 4 hours; then it has failed for good.
 */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "spring.mail.host=localhost",
		"spring.mail.port=1" })
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class EmailRetryTest {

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

	@Test
	void failedEmailIsRetriedWithIncreasingDelaysThenFailsForGood() {
		transaction.executeWithoutResult((status) -> emails.queue(new OutgoingEmail("team@example.org", null,
				EmailKind.ACCOUNT_SECURITY, null, "account_verification", "Subject", "Body", null)));
		assertThat(attempts()).isEqualTo(1);
		assertThat(nextAttempt()).isEqualTo(EmailTestSupport.START.plus(Duration.ofMinutes(5)));

		// Not yet due: the 5-minute call before the delay changes nothing.
		clock.advance(Duration.ofMinutes(4));
		scheduledWork.run(Cadence.EVERY_5_MINUTES);
		assertThat(attempts()).isEqualTo(1);

		Duration[] delays = { Duration.ofMinutes(15), Duration.ofHours(1), Duration.ofHours(4) };
		for (int i = 0; i < delays.length; i++) {
			clock.set(nextAttempt());
			Instant attemptAt = clock.instant();
			scheduledWork.run(Cadence.EVERY_5_MINUTES);
			assertThat(attempts()).isEqualTo(i + 2);
			assertThat(nextAttempt()).isEqualTo(attemptAt.plus(delays[i]));
		}

		clock.set(nextAttempt());
		scheduledWork.run(Cadence.EVERY_5_MINUTES);
		assertThat(jdbc.sql("SELECT count(*) FROM email_outbox").query(Integer.class).single()).isZero();
		assertThat(jdbc.sql("SELECT outcome FROM email_send_log").query(String.class).single()).isEqualTo("failed");
	}

	private int attempts() {
		return jdbc.sql("SELECT attempts FROM email_outbox").query(Integer.class).single();
	}

	private Instant nextAttempt() {
		return jdbc.sql("SELECT next_attempt_at FROM email_outbox").query(OffsetDateTime.class).single().toInstant();
	}
}
