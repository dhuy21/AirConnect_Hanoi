package org.airconnecthanoi.shared.jobs;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/** Runs the steps of one cadence when Cloud Scheduler calls (ADR 0006 as amended by ADR 0010). */
@Service
public class ScheduledWork {

	private static final Logger log = LoggerFactory.getLogger(ScheduledWork.class);

	private final List<ScheduledStep> steps;

	public ScheduledWork(List<ScheduledStep> steps) {
		this.steps = steps;
	}

	/** Runs every step of the cadence, in order; a failing step does not stop the next ones. */
	public int run(Cadence cadence) {
		int ran = 0;
		for (ScheduledStep step : steps) {
			if (step.cadence() != cadence) {
				continue;
			}
			try {
				step.run();
				ran++;
			}
			catch (RuntimeException ex) {
				log.error("Scheduled step {} failed", step.name(), ex);
			}
		}
		log.info("Scheduled work {}: {} step(s) run", cadence.path(), ran);
		return ran;
	}
}
