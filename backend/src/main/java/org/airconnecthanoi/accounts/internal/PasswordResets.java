package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.regex.Pattern;

import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.Notifications;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/** Forgotten password (UF-08 A1; API contract §5). */
@Service
class PasswordResets {

	static final Duration LINK_LIFETIME = Duration.ofHours(1);

	static final int REQUESTS_PER_HOUR = 3;

	private static final String PURPOSE = "password_reset";

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	private final AccountStore accounts;

	private final SessionStore sessions;

	private final PasswordPolicy passwordPolicy;

	private final PasswordEncoder passwordEncoder;

	private final Emails emails;

	private final Notifications notifications;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String resetUrl;

	PasswordResets(AccountStore accounts, SessionStore sessions, PasswordPolicy passwordPolicy,
			PasswordEncoder passwordEncoder, Emails emails, Notifications notifications, TransactionTemplate transaction,
			Clock clock,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.accounts = accounts;
		this.sessions = sessions;
		this.passwordPolicy = passwordPolicy;
		this.passwordEncoder = passwordEncoder;
		this.emails = emails;
		this.notifications = notifications;
		this.transaction = transaction;
		this.clock = clock;
		// The token follows '#': browsers never send it to a server, so it stays out of every log.
		this.resetUrl = publicUrl.replaceAll("/+$", "") + "/password-reset#token=";
	}

	/** Sends a 1-hour link to an active account, at most 3 an hour; silent in every other case. */
	void request(String email) {
		if (email == null || !EMAIL.matcher(email.strip()).matches()) {
			throw ApiException.invalid(List.of(new FieldError("email", ProblemCode.EMAIL_INVALID)));
		}
		Instant now = clock.instant();
		transaction.executeWithoutResult((status) -> accounts.findActive(email.strip()).ifPresent((account) -> {
			if (accounts.linksSince(account.id(), PURPOSE, now.minus(Duration.ofHours(1))) >= REQUESTS_PER_HOUR) {
				return;
			}
			String token = LinkTokens.newToken();
			accounts.newLink(account.id(), PURPOSE, LinkTokens.hash(token), now, LINK_LIFETIME);
			emails.queue(new OutgoingEmail(account.email(), account.id(), EmailKind.ACCOUNT_SECURITY, null,
					"password_reset", "Choose a new password", """
							Someone asked to reset the password of the AirConnect Hanoi account with this email address.

							To choose a new password, open this link within 1 hour:
							%s

							The link works once. If you did not ask for it, ignore this email: your password stays the same."""
						.formatted(resetUrl + token), null));
			notifications.notify(account.id(), "password_reset", null, null, true);
		}));
	}

	/**
	 * Sets the new password, ends every session, lifts a temporary lock and sends
	 * the "password changed" email; does not sign the person in (DEC-183 (4)).
	 */
	void confirm(String token, String newPassword) {
		ProblemCode password = passwordPolicy.check(newPassword);
		if (password != null) {
			throw ApiException.invalid(List.of(new FieldError("newPassword", password)));
		}
		boolean done = token != null && token.length() >= 20 && token.length() <= 200
				&& Boolean.TRUE.equals(transaction.execute((status) -> {
					Instant now = clock.instant();
					return accounts.useLink(LinkTokens.hash(token), PURPOSE, now).flatMap(sessions::byId).map((account) -> {
						sessions.setPassword(account.id(), passwordEncoder.encode(newPassword), now);
						// The emailed link proves the address: a test account set up by an administrator is verified (P-A14).
						accounts.activate(account.id(), now);
						passwordChanged(account);
						return true;
					}).orElse(false);
				}));
		if (!done) {
			throw ApiException.invalid(List.of(new FieldError("token", ProblemCode.LINK_INVALID)));
		}
	}

	/** The "password changed" email and notification, in the caller's transaction (FR-NOTIF-011). */
	void passwordChanged(SessionStore.Account account) {
		emails.queue(new OutgoingEmail(account.email(), account.id(), EmailKind.ACCOUNT_SECURITY, null,
				"password_changed", "Your password was changed", """
						The password of your AirConnect Hanoi account was changed, and your other sessions were ended.

						If you did not change it, choose a new password at once and tell the team through the contact form.""",
				null));
		notifications.notify(account.id(), "password_changed", null, null, true);
	}
}
