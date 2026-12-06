package org.airconnecthanoi.notifications.internal;

import java.time.Clock;
import java.time.Duration;

import net.javacrumbs.shedlock.core.LockConfiguration;
import net.javacrumbs.shedlock.core.LockingTaskExecutor;

import org.airconnecthanoi.shared.jobs.Cadence;
import org.airconnecthanoi.shared.jobs.ScheduledStep;
import org.springframework.stereotype.Component;

/**
 * Every 5 minutes: another attempt for each email whose earlier attempt failed or
 * was interrupted (ADR 0008 as amended by ADR 0010). One instance at a time.
 */
@Component
public class EmailRetryStep implements ScheduledStep {

	static final String NAME = "email_retry";

	private static final int BATCH = 100;

	private final EmailOutbox outbox;

	private final EmailDispatcher dispatcher;

	private final LockingTaskExecutor lockingExecutor;

	private final Clock clock;

	public EmailRetryStep(EmailOutbox outbox, EmailDispatcher dispatcher, LockingTaskExecutor lockingExecutor,
			Clock clock) {
		this.outbox = outbox;
		this.dispatcher = dispatcher;
		this.lockingExecutor = lockingExecutor;
		this.clock = clock;
	}

	@Override
	public Cadence cadence() {
		return Cadence.EVERY_5_MINUTES;
	}

	@Override
	public String name() {
		return NAME;
	}

	@Override
	public void run() {
		lockingExecutor.executeWithLock(
				(Runnable) () -> outbox.due(clock.instant(), BATCH).forEach(dispatcher::dispatch),
				new LockConfiguration(clock.instant(), NAME, Duration.ofMinutes(4), Duration.ZERO));
	}
}
