package org.airconnecthanoi.shared.web;

import java.io.IOException;
import java.time.Duration;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AnonymousAuthenticationFilter;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter.ReferrerPolicy;

/**
 * Security headers and HTTPS rules (NFR-025), and sessions (ADR 0009): every
 * {@code /api} endpoint needs a signed-in account unless it is listed as public
 * here (denied by default, NFR-019); permissions beyond that are checked by each
 * endpoint. The content security policy is written by {@link ResponseHeadersFilter}
 * because it carries a per-request nonce. Requests that change data carry the
 * {@code X-XSRF-TOKEN} header copied by Angular from the {@code XSRF-TOKEN}
 * cookie (ADR 0009, convention A-4).
 */
@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http, SessionAuthenticator authenticator) throws Exception {
		http.authorizeHttpRequests((requests) -> requests
			.requestMatchers(HttpMethod.GET, "/api/version", "/api/openapi", "/api/registrations/settings",
					"/api/auth/csrf", "/api/wards-communes")
			.permitAll()
			.requestMatchers(HttpMethod.POST, "/api/registrations", "/api/email-verifications",
					"/api/email-verifications/resend", "/api/auth/session", "/api/auth/session/refresh",
					"/api/password-resets", "/api/password-resets/confirm", "/api/unsubscribe",
					"/api/unsubscribe/one-click")
			.permitAll()
			.requestMatchers(HttpMethod.DELETE, "/api/auth/session")
			.permitAll()
			.requestMatchers("/api/admin/**")
			.hasRole("ADMINISTRATOR") // FR-ADM-021
			.requestMatchers("/api/**")
			.authenticated()
			.anyRequest()
			.permitAll())
			.addFilterBefore(new AccessCookieFilter(authenticator), AnonymousAuthenticationFilter.class)
			.exceptionHandling((handling) -> handling
				.authenticationEntryPoint((request, response, ex) -> problem(response, 401, "NOT_SIGNED_IN"))
				.accessDeniedHandler((request, response, ex) -> problem(response, 403, "FORBIDDEN")))
			.sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			// RFC 8058 one-click unsubscribe is posted by mailbox providers, without a CSRF header (P-A11).
			.csrf((csrf) -> csrf.spa().ignoringRequestMatchers("/api/unsubscribe/one-click"))
			.headers((headers) -> headers
				.cacheControl((cache) -> cache.disable()) // set per path by SpaWebConfig
				.frameOptions((frame) -> frame.deny())
				.httpStrictTransportSecurity((hsts) -> hsts.maxAgeInSeconds(Duration.ofDays(365).toSeconds()))
				.referrerPolicy((referrer) -> referrer.policy(ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN)));
		return http.build();
	}

	/** Problem Details answer written before Spring MVC is reached (convention A-5). */
	private static void problem(HttpServletResponse response, int status, String code) throws IOException {
		response.setStatus(status);
		response.setContentType("application/problem+json");
		response.getWriter()
			.write("{\"type\":\"/problems/" + code.toLowerCase(java.util.Locale.ROOT).replace('_', '-') + "\",\"title\":\""
					+ (status == 401 ? "Unauthorized" : "Forbidden") + "\",\"status\":" + status + ",\"code\":\""
					+ code + "\"}");
	}
}
