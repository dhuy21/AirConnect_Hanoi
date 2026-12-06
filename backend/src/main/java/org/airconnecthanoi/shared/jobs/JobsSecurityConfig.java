package org.airconnecthanoi.shared.jobs;

import java.util.function.Supplier;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authorization.AuthorizationDecision;
import org.springframework.security.authorization.AuthorizationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.intercept.RequestAuthorizationContext;

/**
 * The job endpoints accept only Google-signed OIDC tokens issued to Cloud
 * Scheduler's service account, for this service's URL (ADR 0010). Without a
 * configured invoker (local development) every call is refused.
 */
@Configuration
public class JobsSecurityConfig {

	static final String GOOGLE_ISSUER = "https://accounts.google.com";

	static final String GOOGLE_KEYS = "https://www.googleapis.com/oauth2/v3/certs";

	private final String audience;

	private final String invoker;

	public JobsSecurityConfig(@Value("${airconnect.jobs.audience}") String audience,
			@Value("${airconnect.jobs.invoker}") String invoker) {
		this.audience = audience;
		this.invoker = invoker;
	}

	@Bean
	@Order(1)
	SecurityFilterChain jobsFilterChain(HttpSecurity http) throws Exception {
		http.securityMatcher("/internal/**")
			.authorizeHttpRequests((requests) -> requests.anyRequest().access(invokerOnly()))
			.csrf((csrf) -> csrf.disable()) // called by Cloud Scheduler, not by a browser
			.sessionManagement((session) -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.oauth2ResourceServer((server) -> server.jwt((jwt) -> jwt.decoder(googleIdTokenDecoder())));
		return http.build();
	}

	JwtDecoder googleIdTokenDecoder() {
		NimbusJwtDecoder decoder = NimbusJwtDecoder.withJwkSetUri(GOOGLE_KEYS).build();
		decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(JwtValidators.createDefaultWithIssuer(GOOGLE_ISSUER),
				audienceValidator(audience)));
		return decoder;
	}

	static OAuth2TokenValidator<Jwt> audienceValidator(String expected) {
		return (jwt) -> !expected.isBlank() && jwt.getAudience() != null && jwt.getAudience().contains(expected)
				? OAuth2TokenValidatorResult.success()
				: OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid_token", "Wrong audience", null));
	}

	private AuthorizationManager<RequestAuthorizationContext> invokerOnly() {
		return (Supplier<? extends Authentication> authentication, RequestAuthorizationContext context) -> {
			if (invoker.isBlank() || !(authentication.get() instanceof JwtAuthenticationToken token)) {
				return new AuthorizationDecision(false);
			}
			Jwt jwt = token.getToken();
			boolean verified = Boolean.TRUE.equals(jwt.getClaimAsBoolean("email_verified"));
			return new AuthorizationDecision(verified && invoker.equals(jwt.getClaimAsString("email")));
		};
	}
}
