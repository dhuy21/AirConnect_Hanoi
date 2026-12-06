package org.airconnecthanoi.notifications.internal;

import java.time.Clock;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** R-07 — the notification list of the signed-in account (FR-DASH-020, FR-NOTIF-045; API contract §7). */
@RestController
@Tag(name = "me")
public class NotificationController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final JdbcClient jdbc;

	private final Clock clock;

	public NotificationController(JdbcClient jdbc, Clock clock) {
		this.jdbc = jdbc;
		this.clock = clock;
	}

	@Schema(requiredProperties = { "id", "eventType", "text", "createdAt", "isRead" })
	public record Notification(UUID id, String eventType, String text, String relatedItemType, UUID relatedItemId,
			Instant createdAt, @JsonProperty("isRead") @Schema(name = "isRead") boolean isRead) {
	}

	@Schema(requiredProperties = { "items", "page", "size", "totalItems" })
	public record NotificationPage(List<Notification> items, int page, int size, long totalItems) {
	}

	@GetMapping("/api/me/notifications")
	@ApiResponse(responseCode = "200", description = "A page of notifications")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public NotificationPage listMyNotifications(@AuthenticationPrincipal SignedInAccount account,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
		int safePage = Math.max(0, page);
		int safeSize = Math.min(100, Math.max(1, size));
		List<Notification> items = jdbc.sql("""
				SELECT id, event_type, related_item_type, related_item_id, created_at, is_read FROM notification
				WHERE recipient_account_id = :id ORDER BY created_at DESC, id DESC LIMIT :size OFFSET :offset""")
			.param("id", account.id())
			.param("size", safeSize)
			.param("offset", (long) safePage * safeSize)
			.query((rs, row) -> new Notification(rs.getObject("id", UUID.class), rs.getString("event_type"),
					NotificationTexts.text(rs.getString("event_type")), rs.getString("related_item_type"),
					rs.getObject("related_item_id", UUID.class),
					rs.getObject("created_at", OffsetDateTime.class).toInstant(), rs.getBoolean("is_read")))
			.list();
		long total = jdbc.sql("SELECT count(*) FROM notification WHERE recipient_account_id = :id")
			.param("id", account.id())
			.query(Long.class)
			.single();
		return new NotificationPage(items, safePage, safeSize, total);
	}

	@PostMapping("/api/me/notifications/{id}/read")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Marked read")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found, or not this account's",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void markNotificationRead(@AuthenticationPrincipal SignedInAccount account, @PathVariable UUID id) {
		int updated = jdbc.sql("""
				UPDATE notification SET is_read = true, updated_at = :now
				WHERE id = :id AND recipient_account_id = :account""")
			.param("id", id)
			.param("account", account.id())
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.update();
		if (updated == 0) {
			throw new ApiException(HttpStatus.NOT_FOUND, ProblemCode.NOT_FOUND);
		}
	}

	@PostMapping("/api/me/notifications/read-all")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "All marked read")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void markAllNotificationsRead(@AuthenticationPrincipal SignedInAccount account) {
		jdbc.sql("""
				UPDATE notification SET is_read = true, updated_at = :now
				WHERE recipient_account_id = :account AND NOT is_read""")
			.param("account", account.id())
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.update();
	}
}
