package org.airconnecthanoi.accounts.internal;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Who is signed in, returned by sign-in, refresh and {@code GET /api/auth/session}
 * (P-A7). The roles only shape the navigation; permissions are checked on the server.
 */
@Schema(requiredProperties = { "accountId", "displayName", "roles", "isTestAccount", "accessExpiresAt",
		"unreadNotifications" })
public record SessionInfo(UUID accountId, String displayName, List<String> roles, UUID representedSchoolId,
		@JsonProperty("isTestAccount") @Schema(name = "isTestAccount") boolean isTestAccount, Instant accessExpiresAt,
		int unreadNotifications) {
}
