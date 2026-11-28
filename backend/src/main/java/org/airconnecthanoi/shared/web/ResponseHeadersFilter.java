package org.airconnecthanoi.shared.web;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

import org.airconnecthanoi.shared.DemonstratorMode;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 * Content security policy with a per-request nonce (NFR-025, NFR-009: no third-party
 * host except the map-tile server, NFR-052) and, in demonstrator mode, the request
 * not to be indexed (NFR-002).
 */
@Component
public class ResponseHeadersFilter extends OncePerRequestFilter {

	/** Request attribute holding the nonce, used by {@link IndexHtmlTransformer}. */
	public static final String NONCE_ATTRIBUTE = ResponseHeadersFilter.class.getName() + ".nonce";

	static final String MAP_TILES = "https://tile.openstreetmap.org";

	private static final SecureRandom RANDOM = new SecureRandom();

	private final DemonstratorMode demonstratorMode;

	public ResponseHeadersFilter(DemonstratorMode demonstratorMode) {
		this.demonstratorMode = demonstratorMode;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		byte[] bytes = new byte[16];
		RANDOM.nextBytes(bytes);
		String nonce = Base64.getEncoder().encodeToString(bytes);
		request.setAttribute(NONCE_ATTRIBUTE, nonce);

		response.setHeader("Content-Security-Policy", String.join("; ",
				"default-src 'self'",
				"script-src 'self'",
				"style-src 'self' 'nonce-" + nonce + "'",
				"img-src 'self' data: " + MAP_TILES,
				"font-src 'self'",
				"connect-src 'self'",
				"object-src 'none'",
				"base-uri 'self'",
				"form-action 'self'",
				"frame-ancestors 'none'"));
		if (demonstratorMode.isOn()) {
			response.setHeader("X-Robots-Tag", "noindex, nofollow");
		}
		chain.doFilter(request, new Utf8HtmlResponse(response));
	}

	/** HTML is always sent with its charset, so link-preview robots read dashes and Vietnamese correctly. */
	private static final class Utf8HtmlResponse extends HttpServletResponseWrapper {

		Utf8HtmlResponse(HttpServletResponse response) {
			super(response);
		}

		@Override
		public void setContentType(String type) {
			boolean htmlWithoutCharset = type != null && type.startsWith("text/html") && !type.contains("charset");
			super.setContentType(htmlWithoutCharset ? "text/html;charset=UTF-8" : type);
		}
	}
}
