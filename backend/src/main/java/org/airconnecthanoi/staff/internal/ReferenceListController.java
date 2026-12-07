package org.airconnecthanoi.staff.internal;

import java.time.Clock;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.airconnecthanoi.shared.audit.AuditLog;
import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * R-09 — the three managed reference lists (FR-ADM-031; P-B7): add, rename,
 * retire and reinstate, never delete; each change is an audit entry
 * {@code reference_list_change}.
 */
@RestController
@Tag(name = "admin-schools")
public class ReferenceListController {

	private static final String PROBLEM_JSON = "application/problem+json";

	/** The path name of each list and its table. */
	private static final Map<String, String> TABLES = Map.of("difficulty-categories", "difficulty_category",
			"pollution-cause-types", "pollution_cause_type", "forwarded-to-units", "forwarded_to_unit");

	private final JdbcClient jdbc;

	private final AuditLog auditLog;

	private final TransactionTemplate transaction;

	private final Clock clock;

	public ReferenceListController(JdbcClient jdbc, AuditLog auditLog, TransactionTemplate transaction, Clock clock) {
		this.jdbc = jdbc;
		this.auditLog = auditLog;
		this.transaction = transaction;
		this.clock = clock;
	}

	@Schema(requiredProperties = { "id", "name", "isRetired" })
	public record ReferenceItem(UUID id, String name,
			@JsonProperty("isRetired") @Schema(name = "isRetired") boolean isRetired) {
	}

	@Schema(requiredProperties = "name")
	public record ReferenceItemName(String name) {
	}

	public record ReferenceItemChange(String name,
			@JsonProperty("isRetired") @Schema(name = "isRetired") Boolean isRetired) {
	}

	@GetMapping("/api/admin/reference-lists/{list}")
	@ApiResponse(responseCode = "200", description = "The items")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Unknown list", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public List<ReferenceItem> getReferenceList(@PathVariable String list) {
		return jdbc.sql("SELECT id, name, is_retired FROM " + table(list) + " ORDER BY name COLLATE \"vi-x-icu\"")
			.query((rs, row) -> new ReferenceItem(rs.getObject("id", UUID.class), rs.getString("name"),
					rs.getBoolean("is_retired")))
			.list();
	}

	@PostMapping("/api/admin/reference-lists/{list}")
	@ResponseStatus(HttpStatus.CREATED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "201", description = "Added")
	@ApiResponse(responseCode = "400", description = "Invalid input", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Unknown list", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "NAME_IN_USE", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public ReferenceItem addReferenceItem(@AuthenticationPrincipal SignedInAccount admin, @PathVariable String list,
			@RequestBody ReferenceItemName body) {
		String table = table(list);
		String name = name(body.name());
		return transaction.execute((status) -> {
			refuseNameInUse(table, name, null);
			UUID id = jdbc.sql("INSERT INTO " + table + " (name) VALUES (:name) RETURNING id")
				.param("name", name)
				.query(UUID.class)
				.single();
			auditLog.record(admin.id(), "administrator", "reference_list_change", table, id, null, null);
			return new ReferenceItem(id, name, false);
		});
	}

	@PatchMapping("/api/admin/reference-lists/{list}/{id}")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Saved")
	@ApiResponse(responseCode = "400", description = "Invalid input", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "NAME_IN_USE", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public ReferenceItem updateReferenceItem(@AuthenticationPrincipal SignedInAccount admin,
			@PathVariable String list, @PathVariable UUID id, @RequestBody ReferenceItemChange body) {
		String table = table(list);
		if (body.name() == null && body.isRetired() == null) {
			throw ApiException.invalid(List.of(new FieldError("name", ProblemCode.VALIDATION_FAILED)));
		}
		String name = body.name() == null ? null : name(body.name());
		return transaction.execute((status) -> {
			ReferenceItem item = jdbc.sql("SELECT id, name, is_retired FROM " + table + " WHERE id = :id")
				.param("id", id)
				.query((rs, row) -> new ReferenceItem(rs.getObject("id", UUID.class), rs.getString("name"),
						rs.getBoolean("is_retired")))
				.optional()
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, ProblemCode.NOT_FOUND));
			if (name != null) {
				refuseNameInUse(table, name, id);
			}
			ReferenceItem next = new ReferenceItem(id, name == null ? item.name() : name,
					body.isRetired() == null ? item.isRetired() : body.isRetired());
			jdbc.sql("UPDATE " + table + " SET name = :name, is_retired = :retired, updated_at = :now WHERE id = :id")
				.param("id", id)
				.param("name", next.name())
				.param("retired", next.isRetired())
				.param("now", clock.instant().atOffset(ZoneOffset.UTC))
				.update();
			auditLog.record(admin.id(), "administrator", "reference_list_change", table, id, null, null);
			return next;
		});
	}

	private void refuseNameInUse(String table, String name, UUID except) {
		boolean used = jdbc.sql("SELECT EXISTS (SELECT 1 FROM " + table
				+ " WHERE lower(name) = lower(:name) AND (CAST(:except AS uuid) IS NULL OR id <> :except))")
			.param("name", name)
			.param("except", except)
			.query(Boolean.class)
			.single();
		if (used) {
			throw new ApiException(HttpStatus.CONFLICT, ProblemCode.NAME_IN_USE);
		}
	}

	private static String name(String value) {
		String name = value == null ? "" : value.strip();
		long length = name.codePoints().count();
		if (length < 1 || length > 100) {
			throw ApiException.invalid(List.of(new FieldError("name", ProblemCode.LENGTH_OUT_OF_RANGE)));
		}
		return name;
	}

	/** The table of a list path; only these three names ever reach the SQL. */
	private static String table(String list) {
		String table = TABLES.get(list);
		if (table == null) {
			throw new ApiException(HttpStatus.NOT_FOUND, ProblemCode.NOT_FOUND);
		}
		return table;
	}
}
