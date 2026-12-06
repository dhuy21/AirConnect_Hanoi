package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;

import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** R-07 — "My account" of the signed-in account (UF-09; API contract §7). */
@RestController
@Tag(name = "me", description = "R-07 — My account, notifications, email settings (UF-09, UF-10)")
public class MeController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final MyAccountService service;

	private final AccountAdministration administration;

	private final Sessions sessionService;

	private final AccountStore accounts;

	private final SessionStore sessions;

	private final Clock clock;

	MeController(MyAccountService service, AccountAdministration administration, Sessions sessionService,
			AccountStore accounts, SessionStore sessions, Clock clock) {
		this.service = service;
		this.administration = administration;
		this.sessionService = sessionService;
		this.accounts = accounts;
		this.sessions = sessions;
		this.clock = clock;
	}

	@Schema(requiredProperties = { "id", "name" })
	public record SchoolRef(UUID id, String name) {
	}

	@Schema(requiredProperties = { "accountId", "email", "displayName", "ageConfirmedOn", "createdAt", "roles",
			"isTestAccount" })
	public record MyAccount(UUID accountId, String email, String pendingEmail, String displayName,
			LocalDate ageConfirmedOn, SchoolRef linkedSchool, SchoolRef representedSchool, Instant createdAt,
			List<String> roles, @JsonProperty("isTestAccount") @Schema(name = "isTestAccount") boolean isTestAccount) {
	}

	@Schema(requiredProperties = "displayName")
	public record DisplayNameChange(String displayName) {
	}

	@Schema(requiredProperties = { "currentPassword", "newPassword" })
	public record PasswordChange(String currentPassword, String newPassword) {
	}

	@Schema(requiredProperties = { "newEmail", "currentPassword" })
	public record EmailChange(String newEmail, String currentPassword) {
	}

	@Schema(requiredProperties = "password")
	public record PasswordConfirmation(String password) {
	}

	@GetMapping("/api/me")
	@ApiResponse(responseCode = "200", description = "Account data")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public MyAccount getMyAccount(@AuthenticationPrincipal SignedInAccount who) {
		return view(who.id());
	}

	@PatchMapping("/api/me")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Saved")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public MyAccount updateMyAccount(@AuthenticationPrincipal SignedInAccount who,
			@RequestBody DisplayNameChange body) {
		service.rename(who, body.displayName());
		return view(who.id());
	}

	@PostMapping("/api/me/password")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Changed; new cookies set for this session")
	@ApiResponse(responseCode = "400", description = "CURRENT_PASSWORD_WRONG or a password code",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void changeMyPassword(@AuthenticationPrincipal SignedInAccount who, @RequestBody PasswordChange body,
			HttpServletResponse response) {
		SessionCookies.set(response, service.changePassword(who, body.currentPassword(), body.newPassword()),
				clock.instant());
	}

	@PostMapping("/api/me/email-change")
	@ResponseStatus(HttpStatus.ACCEPTED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "202", description = "A link was sent to the new address")
	@ApiResponse(responseCode = "400", description = "Invalid input or CURRENT_PASSWORD_WRONG",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "EMAIL_IN_USE",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public RegistrationController.NeutralAnswer requestEmailChange(@AuthenticationPrincipal SignedInAccount who,
			@RequestBody EmailChange body) {
		service.requestEmailChange(who, body.newEmail(), body.currentPassword());
		return new RegistrationController.NeutralAnswer(RegistrationController.NEUTRAL);
	}

	@PostMapping("/api/me/deletion")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Deleted; cookies cleared; deletion email sent")
	@ApiResponse(responseCode = "400", description = "CURRENT_PASSWORD_WRONG",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "LAST_ADMINISTRATOR",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void deleteMyAccount(@AuthenticationPrincipal SignedInAccount who, @RequestBody PasswordConfirmation body,
			HttpServletResponse response) {
		service.delete(who, body.password());
		SessionCookies.clear(response);
	}

	@DeleteMapping("/api/me/roles/{role}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Role given up")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "LAST_ADMINISTRATOR",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void giveUpMyRole(@AuthenticationPrincipal SignedInAccount who, @PathVariable String role,
			HttpServletResponse response) {
		if (!who.roles().contains(role)) {
			return;
		}
		administration.remove(who, role, who.id(), role);
		// Every other session ends; this browser keeps a renewed one (product owner, 2026-12-06).
		SessionCookies.set(response, sessionService.renew(who), clock.instant());
	}

	private MyAccount view(UUID id) {
		AccountStore.Profile profile = accounts.profile(id);
		// Linked and represented schools come with the school packages (R-09, R-13).
		return new MyAccount(profile.id(), profile.email(), profile.pendingEmail(), profile.displayName(),
				profile.ageConfirmedOn(), null, null, profile.createdAt(), sessions.roles(id), profile.testAccount());
	}
}
