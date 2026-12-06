package org.airconnecthanoi.shared.jobs;

/**
 * One piece of scheduled work, provided by the module that owns it (for example
 * the air-quality fetch). Steps of the same cadence run in their {@code @Order}.
 * A step must be idempotent and never replay a missed run (ADR 0006).
 */
public interface ScheduledStep {

	Cadence cadence();

	String name();

	void run();
}
