package org.airconnecthanoi.staff.internal;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.airconnecthanoi.shared.web.problem.Problem;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** R-08 — the audit log, read by administrators only, newest first (FR-ADM-040 to FR-ADM-042). */
@RestController
@Tag(name = "admin")
public class AuditLogController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private static final String FILTER = """
			FROM audit_log_entry
			WHERE (CAST(:from AS timestamptz) IS NULL OR occurred_at >= :from)
			  AND (CAST(:to AS timestamptz) IS NULL OR occurred_at < :to)
			  AND (CAST(:role AS text) IS NULL OR actor_role = :role)
			  AND (CAST(:action AS text) IS NULL OR action = :action)""";

	private final JdbcClient jdbc;

	public AuditLogController(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	@Schema(requiredProperties = { "id", "actorRef", "actorRole", "action", "itemType", "itemRef", "occurredAt" })
	public record AuditEntry(UUID id, UUID actorRef, String actorRole, String action, String itemType, UUID itemRef,
			UUID relatedRef, String deletionReason, Instant occurredAt) {
	}

	@Schema(requiredProperties = { "items", "page", "size", "totalItems" })
	public record AuditEntryPage(List<AuditEntry> items, int page, int size, long totalItems) {
	}

	@GetMapping("/api/admin/audit-log")
	@ApiResponse(responseCode = "200", description = "A page of entries")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public AuditEntryPage readAuditLog(
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
			@RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to,
			@RequestParam(required = false) String actorRole, @RequestParam(required = false) String action,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
		int safePage = Math.max(0, page);
		int safeSize = Math.min(100, Math.max(1, size));
		OffsetDateTime start = from == null ? null : from.atOffset(ZoneOffset.UTC);
		OffsetDateTime end = to == null ? null : to.atOffset(ZoneOffset.UTC);
		List<AuditEntry> items = jdbc.sql("""
				SELECT id, actor_ref, actor_role, action, item_type, item_ref, related_ref, deletion_reason, occurred_at
				""" + FILTER + " ORDER BY occurred_at DESC, id DESC LIMIT :size OFFSET :offset")
			.param("from", start)
			.param("to", end)
			.param("role", actorRole)
			.param("action", action)
			.param("size", safeSize)
			.param("offset", (long) safePage * safeSize)
			.query((rs, row) -> new AuditEntry(rs.getObject("id", UUID.class), rs.getObject("actor_ref", UUID.class),
					rs.getString("actor_role"), rs.getString("action"), rs.getString("item_type"),
					rs.getObject("item_ref", UUID.class), rs.getObject("related_ref", UUID.class),
					rs.getString("deletion_reason"), rs.getObject("occurred_at", OffsetDateTime.class).toInstant()))
			.list();
		long total = jdbc.sql("SELECT count(*) " + FILTER)
			.param("from", start)
			.param("to", end)
			.param("role", actorRole)
			.param("action", action)
			.query(Long.class)
			.single();
		return new AuditEntryPage(items, safePage, safeSize, total);
	}
}
