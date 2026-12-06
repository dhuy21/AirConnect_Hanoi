package org.airconnecthanoi.shared.web;

import java.time.Duration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.header.writers.ReferrerPolicyHeaderWriter.ReferrerPolicy;

/**
 * Security headers and HTTPS rules (NFR-025). Every request is allowed until
 * sign-in is built (roadmap R-06); the content security policy is written by
 * {@link ResponseHeadersFilter} because it carries a per-request nonce. Requests
 * that change data carry the {@code X-XSRF-TOKEN} header copied by Angular from
 * the {@code XSRF-TOKEN} cookie (ADR 0009, convention A-4).
 */
@Configuration
public class SecurityConfig {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests((requests) -> requests.anyRequest().permitAll())
			.sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.csrf((csrf) -> csrf.spa())
			.headers((headers) -> headers
				.cacheControl((cache) -> cache.disable()) // set per path by SpaWebConfig
				.frameOptions((frame) -> frame.deny())
				.httpStrictTransportSecurity((hsts) -> hsts.maxAgeInSeconds(Duration.ofDays(365).toSeconds()))
				.referrerPolicy((referrer) -> referrer.policy(ReferrerPolicy.STRICT_ORIGIN_WHEN_CROSS_ORIGIN)));
		return http.build();
	}
}
