package org.airconnecthanoi.shared.jobs;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

/**
 * Local development only ({@code airconnect.jobs.local-scheduler=true}): runs the
 * three cadences that Cloud Scheduler calls in deployed environments, which do
 * not use this in-process scheduler (ADR 0006 as amended by ADR 0010).
 */
@Configuration(proxyBeanMethods = false)
@EnableScheduling
@ConditionalOnProperty(name = "airconnect.jobs.local-scheduler", havingValue = "true")
public class LocalScheduler {

	private static final String HANOI = "Asia/Ho_Chi_Minh";

	private final ScheduledWork scheduledWork;

	public LocalScheduler(ScheduledWork scheduledWork) {
		this.scheduledWork = scheduledWork;
	}

	@Scheduled(cron = "0 */5 * * * *", zone = HANOI)
	void every5Minutes() {
		scheduledWork.run(Cadence.EVERY_5_MINUTES);
	}

	@Scheduled(cron = "0 5 * * * *", zone = HANOI)
	void hourly() {
		scheduledWork.run(Cadence.HOURLY);
	}

	@Scheduled(cron = "0 0 2 * * *", zone = HANOI)
	void daily() {
		scheduledWork.run(Cadence.DAILY);
	}
}
