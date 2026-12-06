package org.airconnecthanoi.shared.web.problem;

import java.time.Instant;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Shape of every error answer, RFC 9457 Problem Details with a stable code
 * (convention A-5). Documentation only: answers are built by {@link ApiProblems}.
 */
@Schema(description = "RFC 9457 Problem Details (convention A-5).")
public record Problem(@Schema(requiredMode = Schema.RequiredMode.REQUIRED) String type,
		@Schema(requiredMode = Schema.RequiredMode.REQUIRED) String title,
		@Schema(requiredMode = Schema.RequiredMode.REQUIRED) int status,
		@Schema(requiredMode = Schema.RequiredMode.REQUIRED) ProblemCode code, String detail, Instant lockedUntil,
		String suspensionReason, List<FieldError> errors) {
}
