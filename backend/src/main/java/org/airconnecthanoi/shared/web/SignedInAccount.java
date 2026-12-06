package org.airconnecthanoi.shared.web;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

/**
 * The account behind a request, read from PostgreSQL on every request (ADR 0009,
 * NFR-019): its identifier, its current staff roles, its session (refresh family)
 * and when its access token expires.
 */
public record SignedInAccount(UUID id, Set<String> roles, UUID sessionId, Instant accessExpiresAt) {

	public SignedInAccount {
		roles = Set.copyOf(roles);
	}
}
