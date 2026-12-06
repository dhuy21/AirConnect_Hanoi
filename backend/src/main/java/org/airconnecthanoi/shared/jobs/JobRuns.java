package org.airconnecthanoi.shared.jobs;

import java.time.Clock;
import java.time.ZoneOffset;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

/** Records each run of a listed job in {@code scheduled_job_run} (ADR 0006, schema §5.7). */
@Component
public class JobRuns {

	private final JdbcClient jdbc;

	private final Clock clock;

	public JobRuns(JdbcClient jdbc, Clock clock) {
		this.jdbc = jdbc;
		this.clock = clock;
	}

	/** Runs the work and records its start, end and outcome; a failure is recorded, then thrown again. */
	public void record(String job, Runnable work) {
		UUID id = jdbc.sql("INSERT INTO scheduled_job_run (job, started_at) VALUES (:job, :now) RETURNING id")
			.param("job", job)
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.query(UUID.class)
			.single();
		try {
			work.run();
			end(id, "success", null);
		}
		catch (RuntimeException ex) {
			end(id, "failure", ex.getClass().getSimpleName());
			throw ex;
		}
	}

	private void end(UUID id, String outcome, String message) {
		jdbc.sql("UPDATE scheduled_job_run SET ended_at = :now, outcome = :outcome, message = :message, updated_at = :now WHERE id = :id")
			.param("id", id)
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.param("outcome", outcome)
			.param("message", message)
			.update();
	}
}
