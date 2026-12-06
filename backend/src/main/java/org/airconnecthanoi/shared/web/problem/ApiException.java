package org.airconnecthanoi.shared.web.problem;

import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;

/** An answer of the API other than success, turned into a {@link Problem} by {@link ApiProblems}. */
public class ApiException extends RuntimeException {

	private final HttpStatus status;

	private final ProblemCode code;

	private final List<FieldError> errors;

	private final Duration retryAfter;

	private final Map<String, Object> properties;

	public ApiException(HttpStatus status, ProblemCode code) {
		this(status, code, List.of(), null, Map.of());
	}

	private ApiException(HttpStatus status, ProblemCode code, List<FieldError> errors, Duration retryAfter,
			Map<String, Object> properties) {
		super(code.name(), null, false, false);
		this.status = status;
		this.code = code;
		this.errors = List.copyOf(errors);
		this.retryAfter = retryAfter;
		this.properties = Map.copyOf(properties);
	}

	/** The same answer with one more member, e.g. {@code lockedUntil} with {@code ACCOUNT_LOCKED}. */
	public ApiException with(String name, Object value) {
		Map<String, Object> more = new LinkedHashMap<>(properties);
		more.put(name, value);
		return new ApiException(status, code, errors, retryAfter, more);
	}

	/** {@code 400 VALIDATION_FAILED} with the invalid fields. */
	public static ApiException invalid(List<FieldError> errors) {
		return new ApiException(HttpStatus.BAD_REQUEST, ProblemCode.VALIDATION_FAILED, errors, null, Map.of());
	}

	/** {@code 429 TOO_MANY_REQUESTS} with the time to wait. */
	public static ApiException tooManyRequests(Duration retryAfter) {
		return new ApiException(HttpStatus.TOO_MANY_REQUESTS, ProblemCode.TOO_MANY_REQUESTS, List.of(), retryAfter,
				Map.of());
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

	public Map<String, Object> properties() {
		return properties;
	}
}
