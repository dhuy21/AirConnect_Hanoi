package org.airconnecthanoi.accounts.internal;

import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import com.nimbusds.jose.jwk.source.ImmutableSecret;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.security.oauth2.jwt.JwtTimestampValidator;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;
import org.springframework.stereotype.Component;

/**
 * Access tokens of ADR 0009: JWTs valid 15 minutes, signed with HMAC-SHA256,
 * carrying the account identifier, its token version and the session's refresh
 * family, and no role. The family lets sign-out end the access token at once.
 */
@Component
class AccessTokens {

	static final Duration LIFETIME = Duration.ofMinutes(15);

	/** The account and token version a valid token names, and when it expires. */
	record Claims(UUID accountId, int tokenVersion, UUID familyId, Instant expiresAt) {
	}

	private final NimbusJwtEncoder encoder;

	private final NimbusJwtDecoder decoder;

	private final Clock clock;

	AccessTokens(@Value("${airconnect.auth.jwt-secret}") String secret, Clock clock) {
		byte[] bytes = secret.getBytes(StandardCharsets.UTF_8);
		if (bytes.length < 32) {
			throw new IllegalStateException(
					"airconnect.auth.jwt-secret (AIRCONNECT_JWT_SECRET) must be set, at least 256 bits (ADR 0009)");
		}
		SecretKey key = new SecretKeySpec(bytes, "HmacSHA256");
		this.encoder = new NimbusJwtEncoder(new ImmutableSecret<>(key));
		this.decoder = NimbusJwtDecoder.withSecretKey(key).macAlgorithm(MacAlgorithm.HS256).build();
		JwtTimestampValidator expiry = new JwtTimestampValidator(Duration.ZERO);
		expiry.setClock(clock);
		this.decoder.setJwtValidator(expiry);
		this.clock = clock;
	}

	String issue(UUID accountId, int tokenVersion, UUID familyId, Instant now) {
		JwtClaimsSet claims = JwtClaimsSet.builder()
			.subject(accountId.toString())
			.claim("ver", tokenVersion)
			.claim("fam", familyId.toString())
			.issuedAt(now)
			.expiresAt(now.plus(LIFETIME))
			.build();
		return encoder.encode(JwtEncoderParameters.from(JwsHeader.with(MacAlgorithm.HS256).build(), claims))
			.getTokenValue();
	}

	Optional<Claims> read(String token) {
		try {
			Jwt jwt = decoder.decode(token);
			Number version = jwt.getClaim("ver");
			String family = jwt.getClaimAsString("fam");
			if (version == null || family == null || jwt.getExpiresAt() == null
					|| !jwt.getExpiresAt().isAfter(clock.instant())) {
				return Optional.empty();
			}
			return Optional.of(new Claims(UUID.fromString(jwt.getSubject()), version.intValue(),
					UUID.fromString(family), jwt.getExpiresAt()));
		}
		catch (JwtException | IllegalArgumentException ex) {
			return Optional.empty();
		}
	}
}
