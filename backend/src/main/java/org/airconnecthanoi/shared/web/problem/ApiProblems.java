package org.airconnecthanoi.shared.web.problem;

import java.net.URI;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Every error answer is a Problem Details document with a stable {@code code}
 * (convention A-5): the API's own refusals, and Spring's (unreadable body,
 * unknown path, wrong method), which get a code from their status.
 */
@RestControllerAdvice
public class ApiProblems extends ResponseEntityExceptionHandler {

	private static final Map<Integer, ProblemCode> BY_STATUS = Map.of(400, ProblemCode.VALIDATION_FAILED, 401, ProblemCode.NOT_SIGNED_IN, 403,
			ProblemCode.FORBIDDEN, 404, ProblemCode.NOT_FOUND, 429, ProblemCode.TOO_MANY_REQUESTS);

	@ExceptionHandler(ApiException.class)
	ResponseEntity<ProblemDetail> handle(ApiException ex) {
		ProblemDetail problem = problem(ex.status(), ex.code());
		if (!ex.errors().isEmpty()) {
			problem.setProperty("errors", ex.errors());
		}
		ex.properties().forEach(problem::setProperty);
		HttpHeaders headers = new HttpHeaders();
		if (ex.retryAfter() != null) {
			headers.set(HttpHeaders.RETRY_AFTER, Long.toString(Math.max(1, ex.retryAfter().toSeconds())));
		}
		return ResponseEntity.status(ex.status()).headers(headers).body(problem);
	}

	@Override
	protected ResponseEntity<Object> handleExceptionInternal(Exception ex, Object body, HttpHeaders headers,
			HttpStatusCode statusCode, WebRequest request) {
		if (body instanceof ProblemDetail detail && (detail.getProperties() == null
				|| !detail.getProperties().containsKey("code"))) {
			ProblemCode code = BY_STATUS.get(statusCode.value());
			if (code != null) {
				detail.setType(type(code));
				detail.setProperty("code", code);
			}
		}
		return super.handleExceptionInternal(ex, body, headers, statusCode, request);
	}

	static ProblemDetail problem(HttpStatus status, ProblemCode code) {
		ProblemDetail problem = ProblemDetail.forStatus(status);
		problem.setType(type(code));
		problem.setProperty("code", code);
		return problem;
	}

	private static URI type(ProblemCode code) {
		return URI.create("/problems/" + code.name().toLowerCase(Locale.ROOT).replace('_', '-'));
	}
}
