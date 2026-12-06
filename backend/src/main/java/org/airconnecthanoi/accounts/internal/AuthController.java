package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.airconnecthanoi.shared.web.RateLimiter;
import org.airconnecthanoi.shared.web.SessionAuthenticator;
import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.WebUtils;

/** R-06 — sign-in, sessions and password reset (UF-08; API contract §5, ADR 0009). */
@RestController
@Tag(name = "auth", description = "R-06 — sign-in, sessions and password reset (UF-08, ADR 0009)")
public class AuthController {

	/** Sign-ins per network address and hour; a school network may carry a whole class (product owner, 2026-12-06). */
	static final int SIGN_INS_PER_HOUR = 100;

	private static final String PROBLEM_JSON = "application/problem+json";

	private final Sessions sessions;

	private final PasswordResets passwordResets;

	private final RateLimiter rateLimiter;

	private final Clock clock;

	AuthController(Sessions sessions, PasswordResets passwordResets, RateLimiter rateLimiter, Clock clock) {
		this.sessions = sessions;
		this.passwordResets = passwordResets;
		this.rateLimiter = rateLimiter;
		this.clock = clock;
	}

	@Schema(requiredProperties = { "email", "password", "rememberMe" })
	public record SignInRequest(String email, String password, Boolean rememberMe) {
	}

	@Schema(requiredProperties = { "token", "newPassword" })
	public record PasswordResetConfirmRequest(String token, String newPassword) {
	}

	@GetMapping("/api/auth/csrf")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@ApiResponse(responseCode = "204", description = "Cookie set")
	public void getCsrfCookie() {
		// The XSRF-TOKEN cookie is written by Spring Security on every answer (SecurityConfig).
	}

	@GetMapping("/api/auth/session")
	@ApiResponse(responseCode = "200", description = "Session info")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SessionInfo getSession(@AuthenticationPrincipal SignedInAccount account) {
		return sessions.info(account);
	}

	@PostMapping("/api/auth/session")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Signed in")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "INVALID_CREDENTIALS",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "EMAIL_NOT_VERIFIED, ACCOUNT_SUSPENDED, ACCOUNT_LOCKED or DEMONSTRATOR_FORMS_LIMITED",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "429", description = "Too many requests from this network address",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SessionInfo signIn(@RequestBody SignInRequest body, HttpServletRequest request,
			HttpServletResponse response) {
		rateLimiter.check("sign-in", request.getRemoteAddr(), SIGN_INS_PER_HOUR, Duration.ofHours(1));
		return setCookies(response,
				sessions.signIn(body.email(), body.password(), Boolean.TRUE.equals(body.rememberMe())));
	}

	@PostMapping("/api/auth/session/refresh")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Refreshed; new cookies set")
	@ApiResponse(responseCode = "401", description = "REFRESH_INVALID; both cookies are cleared",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SessionInfo refreshSession(HttpServletRequest request, HttpServletResponse response) {
		try {
			return setCookies(response, sessions.refresh(refreshCookie(request)));
		}
		catch (ApiException ex) {
			clearCookies(response);
			throw ex;
		}
	}

	@DeleteMapping("/api/auth/session")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Signed out")
	public void signOut(HttpServletRequest request, HttpServletResponse response) {
		sessions.signOut(refreshCookie(request));
		clearCookies(response);
	}

	@PostMapping("/api/password-resets")
	@ResponseStatus(HttpStatus.ACCEPTED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "202", description = "Accepted, whatever the state of the address (A-7)")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "429", description = "Too many requests from this network address",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public RegistrationController.NeutralAnswer requestPasswordReset(
			@RequestBody RegistrationController.EmailRequest body, HttpServletRequest request) {
		rateLimiter.check("password-reset", request.getRemoteAddr(), RegistrationController.REQUESTS_PER_HOUR,
				Duration.ofHours(1));
		passwordResets.request(body.email());
		return new RegistrationController.NeutralAnswer(RegistrationController.NEUTRAL);
	}

	@PostMapping("/api/password-resets/confirm")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Password changed")
	@ApiResponse(responseCode = "400", description = "LINK_INVALID or a password code",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void confirmPasswordReset(@RequestBody PasswordResetConfirmRequest body) {
		passwordResets.confirm(body.token(), body.newPassword());
	}

	private SessionInfo setCookies(HttpServletResponse response, Sessions.Issued issued) {
		Instant now = clock.instant();
		boolean persistent = issued.refreshExpiresAt() != null;
		response.addHeader(HttpHeaders.SET_COOKIE,
				cookie(SessionAuthenticator.ACCESS_COOKIE, issued.accessToken(), "/",
						persistent ? AccessTokens.LIFETIME : null)
					.toString());
		response.addHeader(HttpHeaders.SET_COOKIE,
				cookie(SessionAuthenticator.REFRESH_COOKIE, issued.refreshToken(), "/api/auth",
						persistent ? Duration.between(now, issued.refreshExpiresAt()) : null)
					.toString());
		return issued.info();
	}

	private static void clearCookies(HttpServletResponse response) {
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

	private static String refreshCookie(HttpServletRequest request) {
		Cookie cookie = WebUtils.getCookie(request, SessionAuthenticator.REFRESH_COOKIE);
		return cookie == null || cookie.getValue().isBlank() ? null : cookie.getValue();
	}
}
