package org.airconnecthanoi.shared.web.problem;

import io.swagger.v3.oas.annotations.media.Schema;

/** One invalid field of a request (convention A-5). */
public record FieldError(@Schema(requiredMode = Schema.RequiredMode.REQUIRED) String field,
		@Schema(requiredMode = Schema.RequiredMode.REQUIRED) ProblemCode code) {
}
