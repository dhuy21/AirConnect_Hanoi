package org.airconnecthanoi.shared.web;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.WebUtils;

/**
 * Signs the request in when its access cookie is valid. An invalid or expired
 * token leaves the request anonymous: public endpoints still answer, and the
 * others answer {@code 401 NOT_SIGNED_IN}, upon which Angular refreshes.
 */
class AccessCookieFilter extends OncePerRequestFilter {

	private final SessionAuthenticator authenticator;

	AccessCookieFilter(SessionAuthenticator authenticator) {
		this.authenticator = authenticator;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
			throws ServletException, IOException {
		Cookie cookie = WebUtils.getCookie(request, SessionAuthenticator.ACCESS_COOKIE);
		if (cookie != null && !cookie.getValue().isBlank()) {
			authenticator.authenticate(cookie.getValue()).ifPresent((account) -> {
				List<SimpleGrantedAuthority> authorities = account.roles()
					.stream()
					.map((role) -> new SimpleGrantedAuthority("ROLE_" + role.toUpperCase(Locale.ROOT)))
					.toList();
				SecurityContextHolder.getContext()
					.setAuthentication(UsernamePasswordAuthenticationToken.authenticated(account, null, authorities));
			});
		}
		chain.doFilter(request, response);
	}
}
