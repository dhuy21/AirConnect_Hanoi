package org.airconnecthanoi.notifications.internal;

import java.time.Clock;
import java.time.Instant;
import java.util.List;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/** R-07 — email settings of the signed-in account (FR-NOTIF-004, FR-NOTIF-006; API contract §7). */
@RestController
@Tag(name = "me")
public class EmailSettingsController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final EmailSettingsStore store;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String alertConsentVersion;

	public EmailSettingsController(EmailSettingsStore store, TransactionTemplate transaction, Clock clock,
			@Value("${airconnect.alert-consent.version}") String alertConsentVersion) {
		this.store = store;
		this.transaction = transaction;
		this.clock = clock;
		this.alertConsentVersion = alertConsentVersion;
	}

	@Schema(requiredProperties = { "reviewEmails", "helpEmails", "reportEmails", "staffEmails", "alertOptIn",
			"alertConsentWordingVersion" })
	public record EmailSettings(boolean reviewEmails, boolean helpEmails, boolean reportEmails, boolean staffEmails,
			boolean alertOptIn, String alertConsentWordingVersion) {
	}

	@Schema(requiredProperties = { "reviewEmails", "helpEmails", "reportEmails", "staffEmails", "alertOptIn",
			"alertConsentWordingVersion" })
	public record EmailSettingsUpdate(Boolean reviewEmails, Boolean helpEmails, Boolean reportEmails,
			Boolean staffEmails, Boolean alertOptIn, String alertConsentWordingVersion) {
	}

	@GetMapping("/api/me/email-settings")
	@ApiResponse(responseCode = "200", description = "Settings")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public EmailSettings getMyEmailSettings(@AuthenticationPrincipal SignedInAccount account) {
		return view(store.read(account.id()));
	}

	@PutMapping("/api/me/email-settings")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Saved")
	@ApiResponse(responseCode = "400", description = "Invalid input",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public EmailSettings updateMyEmailSettings(@AuthenticationPrincipal SignedInAccount account,
			@RequestBody EmailSettingsUpdate body) {
		if (body.reviewEmails() == null || body.helpEmails() == null || body.reportEmails() == null
				|| body.staffEmails() == null || body.alertOptIn() == null || body.alertConsentWordingVersion() == null
				|| body.alertConsentWordingVersion().isBlank() || body.alertConsentWordingVersion().length() > 100) {
			throw ApiException.invalid(List.of(new FieldError("settings", ProblemCode.VALIDATION_FAILED)));
		}
		EmailSettingsStore.Settings next = new EmailSettingsStore.Settings(body.reviewEmails(), body.helpEmails(),
				body.reportEmails(), body.staffEmails(), body.alertOptIn());
		return transaction.execute((status) -> {
			Instant now = clock.instant();
			EmailSettingsStore.Settings before = store.read(account.id());
			store.save(account.id(), next, now);
			if (before.alertOptIn() != next.alertOptIn()) {
				// Switching workflow emails is a setting; the alert email is a consent (FR-NOTIF-006).
				store.recordAlertConsent(account.id(), next.alertOptIn(), body.alertConsentWordingVersion(),
						"email_settings", now);
			}
			return view(next);
		});
	}

	private EmailSettings view(EmailSettingsStore.Settings settings) {
		return new EmailSettings(settings.reviewEmails(), settings.helpEmails(), settings.reportEmails(),
				settings.staffEmails(), settings.alertOptIn(), alertConsentVersion);
	}
}
