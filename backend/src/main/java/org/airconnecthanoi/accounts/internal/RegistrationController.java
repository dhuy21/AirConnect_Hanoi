package org.airconnecthanoi.accounts.internal;

import java.time.Duration;
import java.time.LocalDate;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;

import org.airconnecthanoi.shared.web.RateLimiter;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** R-05 — registration and email verification (UF-07; API contract §3). */
@RestController
@Tag(name = "registration", description = "R-05 — registration and email verification (UF-07)")
public class RegistrationController {

	/** Requests per network address and hour; a school network may carry a whole class (product owner, 2026-12-06). */
	static final int REQUESTS_PER_HOUR = 60;

	static final String NEUTRAL = "If this address can receive it, an email is on its way.";

	private static final String PROBLEM_JSON = "application/problem+json";

	private final Registration registration;

	private final RateLimiter rateLimiter;

	public RegistrationController(Registration registration, RateLimiter rateLimiter) {
		this.registration = registration;
		this.rateLimiter = rateLimiter;
	}

	@Schema(requiredProperties = { "privacyNoticeVersion", "minimumAge", "passwordMinLength", "passwordMaxLength",
			"displayNameMaxLength" })
	public record RegistrationSettings(String privacyNoticeVersion, int minimumAge, int passwordMinLength,
			int passwordMaxLength, int displayNameMaxLength) {
	}

	@Schema(requiredProperties = { "email", "password", "displayName", "dateOfBirth", "privacyNoticeVersion",
			"privacyNoticeAccepted" })
	public record RegistrationRequest(String email, String password, String displayName, LocalDate dateOfBirth,
			String privacyNoticeVersion, Boolean privacyNoticeAccepted) {
	}

	@Schema(requiredProperties = "token")
	public record TokenRequest(String token) {
	}

	@Schema(requiredProperties = "email")
	public record EmailRequest(String email) {
	}

	@Schema(requiredProperties = "message")
	public record NeutralAnswer(String message) {
	}

	@GetMapping("/api/registrations/settings")
	@ApiResponse(responseCode = "200", description = "Settings")
	public RegistrationSettings getRegistrationSettings() {
		return new RegistrationSettings(registration.privacyNoticeVersion(), Registration.MINIMUM_AGE,
				PasswordPolicy.MIN_LENGTH, PasswordPolicy.MAX_LENGTH, Registration.DISPLAY_NAME_MAX_LENGTH);
	}

	@PostMapping("/api/registrations")
	@ResponseStatus(HttpStatus.ACCEPTED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "202", description = "Accepted, whatever the state of the address (A-7)")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "DEMONSTRATOR_FORMS_LIMITED",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "429", description = "Too many requests from this network address",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public NeutralAnswer register(@RequestBody RegistrationRequest body, HttpServletRequest request) {
		rateLimiter.check("registration", request.getRemoteAddr(), REQUESTS_PER_HOUR, Duration.ofHours(1));
		registration.register(body);
		return new NeutralAnswer(NEUTRAL);
	}

	@PostMapping("/api/email-verifications")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "The account is active")
	@ApiResponse(responseCode = "400", description = "LINK_INVALID",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void verifyEmail(@RequestBody TokenRequest body) {
		registration.verify(body.token());
	}

	@PostMapping("/api/email-verifications/resend")
	@ResponseStatus(HttpStatus.ACCEPTED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "202", description = "Accepted, whatever the state of the address (A-7)")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "429", description = "Too many requests from this network address",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public NeutralAnswer resendEmailVerification(@RequestBody EmailRequest body, HttpServletRequest request) {
		rateLimiter.check("verification-resend", request.getRemoteAddr(), REQUESTS_PER_HOUR, Duration.ofHours(1));
		registration.resend(body.email());
		return new NeutralAnswer(NEUTRAL);
	}
}
