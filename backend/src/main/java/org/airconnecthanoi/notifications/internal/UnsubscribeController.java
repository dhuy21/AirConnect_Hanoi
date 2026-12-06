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

import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** R-07 — unsubscribe without signing in (FR-NOTIF-005; API contract §7, P-A11). */
@RestController
@Tag(name = "unsubscribe", description = "R-07 — unsubscribe without signing in (FR-NOTIF-005)")
public class UnsubscribeController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final UnsubscribeLinks links;

	private final EmailSettingsStore settings;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String alertConsentVersion;

	public UnsubscribeController(UnsubscribeLinks links, EmailSettingsStore settings, TransactionTemplate transaction,
			Clock clock, @Value("${airconnect.alert-consent.version}") String alertConsentVersion) {
		this.links = links;
		this.settings = settings;
		this.transaction = transaction;
		this.clock = clock;
		this.alertConsentVersion = alertConsentVersion;
	}

	@Schema(requiredProperties = "token")
	public record UnsubscribeRequest(String token) {
	}

	@Schema(requiredProperties = "emailGroup")
	public record UnsubscribeResult(String emailGroup) {
	}

	@PostMapping("/api/unsubscribe")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "The email group switched off")
	@ApiResponse(responseCode = "400", description = "LINK_INVALID",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public UnsubscribeResult unsubscribe(@RequestBody UnsubscribeRequest body) {
		return new UnsubscribeResult(switchOff(body.token()));
	}

	@PostMapping(path = "/api/unsubscribe/one-click", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
	@Parameter(name = "token", in = ParameterIn.QUERY, required = true,
			schema = @Schema(type = "string", minLength = 20, maxLength = 200))
	@io.swagger.v3.oas.annotations.parameters.RequestBody(required = true,
			content = @Content(mediaType = MediaType.APPLICATION_FORM_URLENCODED_VALUE))
	@ApiResponse(responseCode = "200", description = "The email group switched off")
	@ApiResponse(responseCode = "400", description = "LINK_INVALID",
			content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void unsubscribeOneClick(@RequestParam @Parameter(hidden = true) String token) {
		switchOff(token);
	}

	private String switchOff(String token) {
		UnsubscribeLinks.Target target = links.resolve(token)
			.orElseThrow(() -> ApiException.invalid(List.of(new FieldError("token", ProblemCode.LINK_INVALID))));
		transaction.executeWithoutResult((status) -> {
			Instant now = clock.instant();
			EmailSettingsStore.Settings before = settings.read(target.accountId());
			EmailSettingsStore.Settings after = new EmailSettingsStore.Settings(
					before.reviewEmails() && !"review".equals(target.emailGroup()),
					before.helpEmails() && !"help".equals(target.emailGroup()),
					before.reportEmails() && !"report".equals(target.emailGroup()),
					before.staffEmails() && !"staff".equals(target.emailGroup()),
					before.alertOptIn() && !"alert".equals(target.emailGroup()));
			settings.save(target.accountId(), after, now);
			if (before.alertOptIn() && !after.alertOptIn()) {
				settings.recordAlertConsent(target.accountId(), false, alertConsentVersion, "unsubscribe_link", now);
			}
		});
		return target.emailGroup();
	}
}
