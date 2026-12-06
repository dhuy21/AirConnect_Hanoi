package org.airconnecthanoi.shared.web;

import java.util.Optional;

/**
 * Turns the access token of the {@code __Host-ACCESS} cookie into the signed-in
 * account, or nothing when the token is invalid, expired, of an older token
 * version, or of an account that may not be used (ADR 0009). Implemented by the
 * accounts module.
 */
public interface SessionAuthenticator {

	String ACCESS_COOKIE = "__Host-ACCESS";

	String REFRESH_COOKIE = "__Secure-REFRESH";

	Optional<SignedInAccount> authenticate(String accessToken);
}
