package org.airconnecthanoi.accounts.internal;

import java.time.Duration;
import java.time.Instant;

import jakarta.servlet.http.HttpServletResponse;

import org.airconnecthanoi.shared.web.SessionAuthenticator;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;

/** The two cookies of ADR 0009: {@code __Host-ACCESS} and {@code __Secure-REFRESH}. */
final class SessionCookies {

	private SessionCookies() {
	}

	/** Sets both cookies; persistent until the session ends, or browser-session cookies. */
	static void set(HttpServletResponse response, Sessions.Issued issued, Instant now) {
		boolean persistent = issued.refreshExpiresAt() != null;
		response.addHeader(HttpHeaders.SET_COOKIE, cookie(SessionAuthenticator.ACCESS_COOKIE, issued.accessToken(),
				"/", persistent ? AccessTokens.LIFETIME : null).toString());
		response.addHeader(HttpHeaders.SET_COOKIE, cookie(SessionAuthenticator.REFRESH_COOKIE, issued.refreshToken(),
				"/api/auth", persistent ? Duration.between(now, issued.refreshExpiresAt()) : null).toString());
	}

	static void clear(HttpServletResponse response) {
		response.addHeader(HttpHeaders.SET_COOKIE,
				cookie(SessionAuthenticator.ACCESS_COOKIE, "", "/", Duration.ZERO).toString());
		response.addHeader(HttpHeaders.SET_COOKIE,
				cookie(SessionAuthenticator.REFRESH_COOKIE, "", "/api/auth", Duration.ZERO).toString());
	}

	/** Cookie attributes of ADR 0009; without a lifetime it is a browser-session cookie. */
	private static ResponseCookie cookie(String name, String value, String path, Duration maxAge) {
		ResponseCookie.ResponseCookieBuilder builder = ResponseCookie.from(name, value)
			.httpOnly(true)
			.secure(true)
			.sameSite("Lax")
			.path(path);
		return (maxAge == null ? builder : builder.maxAge(maxAge)).build();
	}
}
