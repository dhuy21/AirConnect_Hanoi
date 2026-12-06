package org.airconnecthanoi.shared.jobs;

import io.swagger.v3.oas.annotations.Hidden;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Job endpoints called by Cloud Scheduler only (ADR 0010); not part of the public
 * API contract, hence hidden from OpenAPI. Access is checked by {@link JobsSecurityConfig}.
 */
@Hidden
@RestController
public class JobsController {

	private final ScheduledWork scheduledWork;

	public JobsController(ScheduledWork scheduledWork) {
		this.scheduledWork = scheduledWork;
	}

	@PostMapping("/internal/jobs/{cadence}")
	public ResponseEntity<Void> run(@PathVariable String cadence) {
		return Cadence.fromPath(cadence).<ResponseEntity<Void>>map((found) -> {
			scheduledWork.run(found);
			return ResponseEntity.noContent().build();
		}).orElseGet(() -> ResponseEntity.notFound().build());
	}
}
