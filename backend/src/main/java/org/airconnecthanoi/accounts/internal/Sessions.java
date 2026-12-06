package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.Notifications;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.airconnecthanoi.shared.web.SessionAuthenticator;
import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/** Sign-in, refresh and sign-out of ADR 0009 (UF-08; API contract §5). */
@Service
class Sessions implements SessionAuthenticator {

	static final Duration REMEMBER_ME = Duration.ofDays(30);

	static final Duration IDLE = Duration.ofHours(24);

	static final Duration STAFF_TOTAL = Duration.ofHours(12);

	static final Duration STAFF_IDLE = Duration.ofHours(2);

	/** A used refresh token presented again within this time is a concurrent refresh from another tab. */
	static final Duration GRACE = Duration.ofSeconds(10);

	static final int LOCK_AFTER = 10;

	static final Duration LOCK_FOR = Duration.ofMinutes(15);

	/**
	 * What a successful sign-in or refresh gives the browser.
	 *
	 * @param refreshExpiresAt end of a persistent session, or {@code null} for a browser session
	 */
	record Issued(SessionInfo info, String accessToken, String refreshToken, Instant refreshExpiresAt) {
	}

	private final SessionStore store;

	private final AccessTokens accessTokens;

	private final PasswordEncoder passwordEncoder;

	private final DemonstratorMode demonstratorMode;

	private final Emails emails;

	private final Notifications notifications;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String passwordResetUrl;

	/** Compared when the address has no account, so that the answer takes as long (A-7). */
	private final String timingHash;

	Sessions(SessionStore store, AccessTokens accessTokens, PasswordEncoder passwordEncoder,
			DemonstratorMode demonstratorMode, Emails emails, Notifications notifications,
			TransactionTemplate transaction, Clock clock,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.store = store;
		this.accessTokens = accessTokens;
		this.passwordEncoder = passwordEncoder;
		this.demonstratorMode = demonstratorMode;
		this.emails = emails;
		this.notifications = notifications;
		this.transaction = transaction;
		this.clock = clock;
		this.passwordResetUrl = publicUrl.replaceAll("/+$", "") + "/password-reset";
		this.timingHash = passwordEncoder.encode(UUID.randomUUID().toString());
	}

	/**
	 * Signs in. A wrong password and an unknown address give the same answer; the
	 * reason a person cannot enter is given only after a correct password (P-A6).
	 */
	Issued signIn(String email, String password, boolean rememberMe) {
		if (email == null || email.isBlank() || password == null || password.isEmpty() || password.length() > 512) {
			throw ApiException.invalid(List.of(new FieldError(email == null || email.isBlank() ? "email" : "password",
					ProblemCode.VALIDATION_FAILED)));
		}
		Instant now = clock.instant();
		Optional<SessionStore.Account> found = store.byEmail(email.strip());
		if (found.isEmpty()) {
			passwordEncoder.matches(password, timingHash);
			throw invalidCredentials();
		}
		SessionStore.Account account = found.get();
		boolean correct = passwordEncoder.matches(password, account.passwordHash());
		if (account.lockedUntil() != null && now.isBefore(account.lockedUntil())) {
			if (!correct) {
				throw invalidCredentials();
			}
			throw new ApiException(HttpStatus.FORBIDDEN, ProblemCode.ACCOUNT_LOCKED).with("lockedUntil",
					account.lockedUntil());
		}
		if (!correct) {
			transaction.executeWithoutResult((status) -> {
				if (store.recordFailure(account.id(), LOCK_AFTER, now.plus(LOCK_FOR), now)) {
					sendLockNotice(account);
					notifications.notify(account.id(), "temporary_lock", null, null, true);
				}
			});
			throw invalidCredentials();
		}
		store.clearFailures(account.id(), now);
		switch (account.state()) {
			case "unverified" -> throw new ApiException(HttpStatus.FORBIDDEN, ProblemCode.EMAIL_NOT_VERIFIED);
			case "suspended" -> throw new ApiException(HttpStatus.FORBIDDEN, ProblemCode.ACCOUNT_SUSPENDED)
				.with("suspensionReason", account.suspensionReason());
			default -> {
			}
		}
		if (demonstratorMode.isOn() && !account.testAccount()) {
			throw new ApiException(HttpStatus.FORBIDDEN, ProblemCode.DEMONSTRATOR_FORMS_LIMITED);
		}
		store.recordSignIn(account.id(), now);
		return newPair(account, UUID.randomUUID(), rememberMe, now, now);
	}

	/** Rotates the refresh token (ADR 0009); any failure ends with {@code 401 REFRESH_INVALID}. */
	Issued refresh(String refreshToken) {
		Instant now = clock.instant();
		SessionStore.RefreshToken token = Optional.ofNullable(refreshToken)
			.flatMap((value) -> store.refreshToken(LinkTokens.hash(value)))
			.orElseThrow(Sessions::refreshInvalid);
		return switch (token.state()) {
			case "current" -> store.markUsed(token.id(), now) ? continueFamily(token, now)
					: fromCurrentOfFamily(token.familyId(), now);
			case "used" -> {
				if (token.usedAt() != null && now.isBefore(token.usedAt().plus(GRACE))) {
					yield fromCurrentOfFamily(token.familyId(), now);
				}
				store.revokeFamily(token.familyId()); // reuse after rotation: treated as theft
				throw refreshInvalid();
			}
			default -> throw refreshInvalid();
		};
	}

	/** Sign-out: revokes the family of the refresh token, if any (FR-ACC-013). */
	void signOut(String refreshToken) {
		if (refreshToken != null) {
			store.refreshToken(LinkTokens.hash(refreshToken)).ifPresent((token) -> store.revokeFamily(token.familyId()));
		}
	}

	SessionInfo info(SignedInAccount signedIn) {
		SessionStore.Account account = store.byId(signedIn.id()).orElseThrow();
		return info(account, List.copyOf(signedIn.roles().stream().sorted().toList()), signedIn.accessExpiresAt());
	}

	/**
	 * After a password change on "My account": every session has ended; the
	 * browser that made the change gets a new one, with the same "remember me" and
	 * sign-in time (ADR 0009, UF-09 step 3).
	 */
	Issued renew(SignedInAccount signedIn) {
		Instant now = clock.instant();
		SessionStore.Account account = store.byId(signedIn.id()).orElseThrow();
		SessionStore.Origin origin = store.origin(signedIn.sessionId()).orElse(new SessionStore.Origin(false, now));
		return newPair(account, UUID.randomUUID(), origin.rememberMe(), origin.signedInAt(), now);
	}

	/** Every request (NFR-019): a valid token of the current version, for an account that may be used. */
	@Override
	public Optional<SignedInAccount> authenticate(String accessToken) {
		return accessTokens.read(accessToken)
			.flatMap((claims) -> store.byId(claims.accountId())
				.filter((account) -> account.tokenVersion() == claims.tokenVersion() && usable(account)
						&& store.familyOpen(claims.familyId()))
				.map((account) -> new SignedInAccount(account.id(), Set.copyOf(store.roles(account.id())),
						claims.familyId(), claims.expiresAt())));
	}

	private Issued fromCurrentOfFamily(UUID familyId, Instant now) {
		SessionStore.RefreshToken current = store.currentOfFamily(familyId).orElseThrow(Sessions::refreshInvalid);
		if (!store.markUsed(current.id(), now)) {
			throw refreshInvalid();
		}
		return continueFamily(current, now);
	}

	private Issued continueFamily(SessionStore.RefreshToken token, Instant now) {
		SessionStore.Account account = store.byId(token.accountId()).orElseThrow(Sessions::refreshInvalid);
		boolean staff = !store.roles(account.id()).isEmpty();
		if (!usable(account) || ended(token, staff, now)) {
			store.revokeFamily(token.familyId());
			throw refreshInvalid();
		}
		return newPair(account, token.familyId(), token.rememberMe(), token.signedInAt(), now);
	}

	/** Lifetimes of NFR-018 as decided in ADR 0009; staff limits apply whatever "remember me" says. */
	static boolean ended(SessionStore.RefreshToken token, boolean staff, Instant now) {
		if (staff) {
			return !now.isBefore(token.signedInAt().plus(STAFF_TOTAL))
					|| !now.isBefore(token.lastUsedAt().plus(STAFF_IDLE));
		}
		return token.rememberMe() ? !now.isBefore(token.signedInAt().plus(REMEMBER_ME))
				: !now.isBefore(token.lastUsedAt().plus(IDLE));
	}

	private Issued newPair(SessionStore.Account account, UUID familyId, boolean rememberMe, Instant signedInAt,
			Instant now) {
		List<String> roles = store.roles(account.id());
		String refresh = LinkTokens.newToken();
		store.addRefreshToken(account.id(), familyId, LinkTokens.hash(refresh), rememberMe, signedInAt, now);
		Instant persistentUntil = !rememberMe ? null
				: signedInAt.plus(roles.isEmpty() ? REMEMBER_ME : STAFF_TOTAL);
		return new Issued(info(account, roles, now.plus(AccessTokens.LIFETIME)),
				accessTokens.issue(account.id(), account.tokenVersion(), familyId, now), refresh, persistentUntil);
	}

	private boolean usable(SessionStore.Account account) {
		return "active".equals(account.state()) && (!demonstratorMode.isOn() || account.testAccount());
	}

	private SessionInfo info(SessionStore.Account account, List<String> roles, Instant accessExpiresAt) {
		// School representatives come with R-13.
		return new SessionInfo(account.id(), account.displayName(), roles, null, account.testAccount(),
				accessExpiresAt, notifications.unreadCount(account.id()));
	}

	private void sendLockNotice(SessionStore.Account account) {
		emails.queue(new OutgoingEmail(account.email(), account.id(), EmailKind.ACCOUNT_SECURITY, null,
				"temporary_lock", "Your account is locked for 15 minutes", """
						Someone tried to sign in to your AirConnect Hanoi account with a wrong password 10 times in a row.
						For your safety, the account is locked for 15 minutes.

						If it was not you, choose a new password now; this also lifts the lock:
						%s""".formatted(passwordResetUrl), null));
	}

	private static ApiException invalidCredentials() {
		return new ApiException(HttpStatus.UNAUTHORIZED, ProblemCode.INVALID_CREDENTIALS);
	}

	private static ApiException refreshInvalid() {
		return new ApiException(HttpStatus.UNAUTHORIZED, ProblemCode.REFRESH_INVALID);
	}
}
