package org.airconnecthanoi.shared.jobs;

import java.util.Arrays;
import java.util.Optional;

/** The three schedules of Cloud Scheduler (ADR 0006 as amended by ADR 0010). */
public enum Cadence {

	EVERY_5_MINUTES("every-5-minutes"), HOURLY("hourly"), DAILY("daily");

	private final String path;

	Cadence(String path) {
		this.path = path;
	}

	public String path() {
		return path;
	}

	public static Optional<Cadence> fromPath(String path) {
		return Arrays.stream(values()).filter((cadence) -> cadence.path.equals(path)).findFirst();
	}
}
