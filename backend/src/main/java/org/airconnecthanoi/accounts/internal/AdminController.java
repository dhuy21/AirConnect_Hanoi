package org.airconnecthanoi.accounts.internal;

import java.time.Instant;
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
import org.airconnecthanoi.shared.web.problem.Problem;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/** R-08 — account administration, administrators only (UF-30; API contract §9; FR-ADM-021). */
@RestController
@Tag(name = "admin", description = "R-08 — account administration and audit log, administrators only (UF-30)")
public class AdminController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final AccountAdministration administration;

	private final AdminStore store;

	AdminController(AccountAdministration administration, AdminStore store) {
		this.administration = administration;
		this.store = store;
	}

	@Schema(requiredProperties = { "accountId", "displayName", "roles", "state", "createdAt", "isTestAccount" })
	public record AccountSummary(UUID accountId, String displayName, List<String> roles, String state,
			Instant createdAt, Instant lastSignInAt,
			@JsonProperty("isTestAccount") @Schema(name = "isTestAccount") boolean isTestAccount) {
	}

	@Schema(requiredProperties = { "items", "page", "size", "totalItems" })
	public record AccountSummaryPage(List<AccountSummary> items, int page, int size, long totalItems) {
	}

	@Schema(requiredProperties = { "accountId", "displayName", "roles", "state", "createdAt", "isTestAccount" })
	public record AccountDetail(UUID accountId, String displayName, List<String> roles, String state,
			Instant createdAt, Instant lastSignInAt,
			@JsonProperty("isTestAccount") @Schema(name = "isTestAccount") boolean isTestAccount, String email,
			String suspensionReason) {
	}

	@Schema(requiredProperties = "reason")
	public record SuspensionRequest(String reason) {
	}

	@Schema(requiredProperties = "reasonCategory")
	public record AdminDeletionRequest(String reasonCategory) {
	}

	@Schema(requiredProperties = { "email", "displayName" })
	public record TestAccountRequest(String email, String displayName) {
	}

	@GetMapping("/api/admin/accounts")
	@ApiResponse(responseCode = "200", description = "A page of accounts")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public AccountSummaryPage searchAccounts(@RequestParam String email,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
		int safePage = Math.max(0, page);
		int safeSize = Math.min(100, Math.max(1, size));
		String part = email.strip();
		if (part.codePoints().count() < 3) {
			return new AccountSummaryPage(List.of(), safePage, safeSize, 0); // at least 3 characters (P-A12)
		}
		List<AccountSummary> items = store.search(part, safePage, safeSize).stream().map(AdminController::summary).toList();
		return new AccountSummaryPage(items, safePage, safeSize, store.count(part));
	}

	@GetMapping("/api/admin/accounts/{id}")
	@ApiResponse(responseCode = "200", description = "The account")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public AccountDetail getAccount(@PathVariable UUID id) {
		return detail(administration.get(id));
	}

	@PutMapping("/api/admin/accounts/{id}/roles/{role}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Granted")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void grantRole(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id,
			@PathVariable String role) {
		administration.grant(admin, id, role);
	}

	@DeleteMapping("/api/admin/accounts/{id}/roles/{role}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Removed")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "LAST_ADMINISTRATOR",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void removeRole(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id,
			@PathVariable String role) {
		administration.remove(admin, "administrator", id, role);
	}

	@PostMapping("/api/admin/accounts/{id}/suspension")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Suspended")
	@ApiResponse(responseCode = "400", description = "Invalid input; the account is the administrator's own or the last administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void suspendAccount(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id,
			@RequestBody SuspensionRequest body) {
		administration.suspend(admin, id, body.reason());
	}

	@DeleteMapping("/api/admin/accounts/{id}/suspension")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Reinstated")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void reinstateAccount(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id) {
		administration.reinstate(admin, id);
	}

	@PostMapping("/api/admin/accounts/{id}/deletion")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Deleted")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "LAST_ADMINISTRATOR",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void deleteAccount(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id,
			@RequestBody AdminDeletionRequest body) {
		administration.delete(admin, id, body.reasonCategory());
	}

	@PostMapping("/api/admin/test-accounts")
	@ResponseStatus(HttpStatus.CREATED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "201", description = "Created; a set-password link was emailed")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "EMAIL_IN_USE",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public AccountDetail createTestAccount(@RequestBody TestAccountRequest body) {
		return detail(administration.createTestAccount(body.email(), body.displayName()));
	}

	private static AccountSummary summary(AdminStore.Summary account) {
		return new AccountSummary(account.id(), account.displayName(), account.roles(), account.state(),
				account.createdAt(), account.lastSignInAt(), account.testAccount());
	}

	private static AccountDetail detail(AdminStore.Summary account) {
		return new AccountDetail(account.id(), account.displayName(), account.roles(), account.state(),
				account.createdAt(), account.lastSignInAt(), account.testAccount(), account.email(),
				account.suspensionReason());
	}
}
