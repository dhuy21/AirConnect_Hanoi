package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Duration;

import net.javacrumbs.shedlock.core.LockConfiguration;
import net.javacrumbs.shedlock.core.LockingTaskExecutor;

import org.airconnecthanoi.shared.jobs.Cadence;
import org.airconnecthanoi.shared.jobs.JobRuns;
import org.airconnecthanoi.shared.jobs.ScheduledStep;
import org.springframework.stereotype.Component;

/** Daily: deletes revoked refresh tokens and ended sessions (ADR 0009), recorded as the retention job. */
@Component
class SessionCleanupStep implements ScheduledStep {

	private final SessionStore store;

	private final JobRuns jobRuns;

	private final LockingTaskExecutor lockingExecutor;

	private final Clock clock;

	SessionCleanupStep(SessionStore store, JobRuns jobRuns, LockingTaskExecutor lockingExecutor, Clock clock) {
		this.store = store;
		this.jobRuns = jobRuns;
		this.lockingExecutor = lockingExecutor;
		this.clock = clock;
	}

	@Override
	public Cadence cadence() {
		return Cadence.DAILY;
	}

	@Override
	public String name() {
		return "refresh_token_cleanup";
	}

	@Override
	public void run() {
		lockingExecutor.executeWithLock(
				(Runnable) () -> jobRuns.record("retention", () -> store.deleteEnded(clock.instant())),
				new LockConfiguration(clock.instant(), "retention", Duration.ofMinutes(30), Duration.ZERO));
	}
}
