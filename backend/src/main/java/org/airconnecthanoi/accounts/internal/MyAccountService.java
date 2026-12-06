package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.regex.Pattern;

import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/** "My account" (UF-09; FR-ACC-029, FR-ACC-034; API contract §7). */
@Service
class MyAccountService {

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	private final AccountStore accounts;

	private final SessionStore sessions;

	private final Sessions sessionService;

	private final PasswordResets passwordResets;

	private final PasswordPolicy passwordPolicy;

	private final PasswordEncoder passwordEncoder;

	private final DemonstratorMode demonstratorMode;

	private final Emails emails;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String verificationUrl;

	MyAccountService(AccountStore accounts, SessionStore sessions, Sessions sessionService,
			PasswordResets passwordResets, PasswordPolicy passwordPolicy, PasswordEncoder passwordEncoder,
			DemonstratorMode demonstratorMode, Emails emails, TransactionTemplate transaction, Clock clock,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.accounts = accounts;
		this.sessions = sessions;
		this.sessionService = sessionService;
		this.passwordResets = passwordResets;
		this.passwordPolicy = passwordPolicy;
		this.passwordEncoder = passwordEncoder;
		this.demonstratorMode = demonstratorMode;
		this.emails = emails;
		this.transaction = transaction;
		this.clock = clock;
		this.verificationUrl = publicUrl.replaceAll("/+$", "") + "/email-verification#token=";
	}

	void rename(SignedInAccount who, String displayName) {
		String name = displayName == null ? "" : displayName.strip();
		long length = name.codePoints().count();
		if (length < 1 || length > Registration.DISPLAY_NAME_MAX_LENGTH) {
			throw ApiException.invalid(List.of(new FieldError("displayName", ProblemCode.LENGTH_OUT_OF_RANGE)));
		}
		accounts.rename(who.id(), name, clock.instant());
	}

	/** New password with the current one: every other session ends, this one is renewed (NFR-019). */
	Sessions.Issued changePassword(SignedInAccount who, String currentPassword, String newPassword) {
		SessionStore.Account account = checkPassword(who, currentPassword, "currentPassword");
		ProblemCode rule = passwordPolicy.check(newPassword);
		if (rule != null) {
			throw ApiException.invalid(List.of(new FieldError("newPassword", rule)));
		}
		String hash = passwordEncoder.encode(newPassword);
		transaction.executeWithoutResult((status) -> {
			sessions.setPassword(account.id(), hash, clock.instant());
			passwordResets.passwordChanged(account);
		});
		return sessionService.renew(who);
	}

	/** Asks to change the address, with the current password (P-A9); the new address gets a 48-hour link. */
	void requestEmailChange(SignedInAccount who, String newEmail, String currentPassword) {
		String email = newEmail == null ? null : newEmail.strip();
		if (email == null || email.length() > 254 || !EMAIL.matcher(email).matches()) {
			throw ApiException.invalid(List.of(new FieldError("newEmail", ProblemCode.EMAIL_INVALID)));
		}
		SessionStore.Account account = checkPassword(who, currentPassword, "currentPassword");
		if (demonstratorMode.isOn() && !demonstratorMode.isAllowListed(email)) {
			throw ApiException.invalid(List.of(new FieldError("newEmail", ProblemCode.DEMONSTRATOR_FORMS_LIMITED)));
		}
		if (accounts.emailTaken(email)) {
			throw new ApiException(HttpStatus.CONFLICT, ProblemCode.EMAIL_IN_USE);
		}
		transaction.executeWithoutResult((status) -> {
			Instant now = clock.instant();
			String token = LinkTokens.newToken();
			accounts.setPendingEmail(account.id(), email, now);
			accounts.newLink(account.id(), "email_change_verification", LinkTokens.hash(token), now,
					Registration.LINK_LIFETIME);
			emails.queue(new OutgoingEmail(email, account.id(), EmailKind.ACCOUNT_SECURITY, null, "email_verification",
					"Confirm your new email address", """
							This address was entered as the new email address of an AirConnect Hanoi account.

							To confirm it, open this link within 48 hours:
							%s

							The link works once. If you did not ask for this change, ignore this email."""
						.formatted(verificationUrl + token), null));
		});
	}

	/** Deletes the account, with its password (FR-ACC-029); the last administrator cannot (FR-ACC-020). */
	void delete(SignedInAccount who, String password) {
		SessionStore.Account account = checkPassword(who, password, "password");
		transaction.executeWithoutResult((status) -> {
			if (sessions.roles(account.id()).contains("administrator") && accounts.administrators() <= 1) {
				throw new ApiException(HttpStatus.CONFLICT, ProblemCode.LAST_ADMINISTRATOR);
			}
			accounts.delete(account.id());
			// Sent to the address alone: nothing tied to the deleted account remains (FR-NOTIF-015).
			emails.queue(new OutgoingEmail(account.email(), null, EmailKind.ACCOUNT_SECURITY, null,
					"account_deleted", "Your account was deleted", """
							Your AirConnect Hanoi account was deleted, with its settings and notifications.
							No more emails will be sent to you about it.""", null));
		});
	}

	private SessionStore.Account checkPassword(SignedInAccount who, String password, String field) {
		SessionStore.Account account = sessions.byId(who.id()).orElseThrow();
		if (password == null || !passwordEncoder.matches(password, account.passwordHash())) {
			throw ApiException.invalid(List.of(new FieldError(field, ProblemCode.CURRENT_PASSWORD_WRONG)));
		}
		return account;
	}
}
