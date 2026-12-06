package org.airconnecthanoi.shared.web.problem;

import java.time.Duration;
import java.util.List;

import org.springframework.http.HttpStatus;

/** An answer of the API other than success, turned into a {@link Problem} by {@link ApiProblems}. */
public class ApiException extends RuntimeException {

	private final HttpStatus status;

	private final ProblemCode code;

	private final List<FieldError> errors;

	private final Duration retryAfter;

	public ApiException(HttpStatus status, ProblemCode code) {
		this(status, code, List.of(), null);
	}

	private ApiException(HttpStatus status, ProblemCode code, List<FieldError> errors, Duration retryAfter) {
		super(code.name(), null, false, false);
		this.status = status;
		this.code = code;
		this.errors = List.copyOf(errors);
		this.retryAfter = retryAfter;
	}

	/** {@code 400 VALIDATION_FAILED} with the invalid fields. */
	public static ApiException invalid(List<FieldError> errors) {
		return new ApiException(HttpStatus.BAD_REQUEST, ProblemCode.VALIDATION_FAILED, errors, null);
	}

	/** {@code 429 TOO_MANY_REQUESTS} with the time to wait. */
	public static ApiException tooManyRequests(Duration retryAfter) {
		return new ApiException(HttpStatus.TOO_MANY_REQUESTS, ProblemCode.TOO_MANY_REQUESTS, List.of(), retryAfter);
	}

	public HttpStatus status() {
		return status;
	}

	public ProblemCode code() {
		return code;
	}

	public List<FieldError> errors() {
		return errors;
	}

	public Duration retryAfter() {
		return retryAfter;
	}
}
