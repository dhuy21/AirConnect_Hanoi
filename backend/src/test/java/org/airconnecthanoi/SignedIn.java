package org.airconnecthanoi;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.airconnecthanoi.shared.web.SignedInAccount;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.request.RequestPostProcessor;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.authentication;

/** A request signed in as an account with these roles, without going through sign-in. */
public final class SignedIn {

	private SignedIn() {
	}

	public static RequestPostProcessor as(UUID accountId, String... roles) {
		SignedInAccount account = new SignedInAccount(accountId, Set.of(roles), UUID.randomUUID(), Instant.MAX);
		List<SimpleGrantedAuthority> authorities = Set.of(roles)
			.stream()
			.map((role) -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase(java.util.Locale.ROOT)))
			.toList();
		return authentication(UsernamePasswordAuthenticationToken.authenticated(account, null, authorities));
	}
}
