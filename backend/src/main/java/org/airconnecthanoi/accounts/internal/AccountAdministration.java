package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.Notifications;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.airconnecthanoi.shared.audit.AuditLog;
import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Staff roles and account administration (UF-30; FR-ACC-016 to 020, FR-ACC-030,
 * FR-ADM-023; API contract §9). Every change is in the audit log (FR-ADM-040) and
 * ends the account's sessions where ADR 0009 says so.
 */
@Service
class AccountAdministration {

	static final Set<String> STAFF_ROLES = Set.of("editor", "moderator", "operator", "administrator");

	static final Set<String> DELETION_REASONS = Set.of("at_request", "rule_breach", "under_16", "other");

	private static final String ADMINISTRATOR = "administrator";

	private static final ZoneId HANOI = ZoneId.of("Asia/Ho_Chi_Minh");

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	private final AdminStore store;

	private final AccountStore accounts;

	private final AuditLog auditLog;

	private final Notifications notifications;

	private final Emails emails;

	private final DemonstratorMode demonstratorMode;

	private final PasswordEncoder passwordEncoder;

	private final TransactionTemplate transaction;

	private final JdbcClient jdbc;

	private final Clock clock;

	private final String publicUrl;

	AccountAdministration(AdminStore store, AccountStore accounts, AuditLog auditLog, Notifications notifications,
			Emails emails, DemonstratorMode demonstratorMode, PasswordEncoder passwordEncoder,
			TransactionTemplate transaction, JdbcClient jdbc, Clock clock,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.store = store;
		this.accounts = accounts;
		this.auditLog = auditLog;
		this.notifications = notifications;
		this.emails = emails;
		this.demonstratorMode = demonstratorMode;
		this.passwordEncoder = passwordEncoder;
		this.transaction = transaction;
		this.jdbc = jdbc;
		this.clock = clock;
		this.publicUrl = publicUrl.replaceAll("/+$", "");
	}

	AdminStore.Summary get(UUID id) {
		return store.find(id).orElseThrow(AccountAdministration::notFound);
	}

	void grant(SignedInAccount admin, UUID id, String role) {
		checkRole(role);
		transaction.executeWithoutResult((status) -> {
			AdminStore.Summary account = get(id);
			Instant now = clock.instant();
			if (store.grant(id, role, now)) {
				auditLog.record(admin.id(), ADMINISTRATOR, "role_grant", "account", id, null, null);
				notifications.notify(id, "role_granted", null, null, true);
				email(account, "role_granted", "A staff role was granted to you", """
						The %s role was granted to your AirConnect Hanoi account.
						Sign in to see the staff area: %s""".formatted(role, publicUrl));
			}
		});
	}

	/** Removes a role, by an administrator or by its holder (FR-ACC-033); never from the last administrator. */
	void remove(SignedInAccount actor, String actorRole, UUID id, String role) {
		checkRole(role);
		transaction.executeWithoutResult((status) -> {
			lockRoles();
			AdminStore.Summary account = get(id);
			if (!account.roles().contains(role)) {
				return;
			}
			if (ADMINISTRATOR.equals(role) && administrators() <= 1) {
				throw new ApiException(HttpStatus.CONFLICT, ProblemCode.LAST_ADMINISTRATOR);
			}
			Instant now = clock.instant();
			store.remove(id, role);
			store.endSessions(id, now);
			auditLog.record(actor.id(), actorRole, "role_removal", "account", id, null, null);
			notifications.notify(id, "role_removed", null, null, true);
			email(account, "role_removed", "A staff role was removed", """
					The %s role was removed from your AirConnect Hanoi account.""".formatted(role));
		});
	}

	void suspend(SignedInAccount admin, UUID id, String reason) {
		String text = reason == null ? "" : reason.strip();
		long length = text.codePoints().count();
		if (length < 1 || length > 1000) {
			throw ApiException.invalid(List.of(new FieldError("reason", ProblemCode.LENGTH_OUT_OF_RANGE)));
		}
		if (admin.id().equals(id)) {
			throw ApiException.invalid(List.of(new FieldError("account", ProblemCode.FORBIDDEN)));
		}
		transaction.executeWithoutResult((status) -> {
			lockRoles();
			AdminStore.Summary account = get(id);
			if (account.roles().contains(ADMINISTRATOR) && administrators() <= 1) {
				throw ApiException.invalid(List.of(new FieldError("account", ProblemCode.LAST_ADMINISTRATOR)));
			}
			Instant now = clock.instant();
			store.suspend(id, text, now);
			store.endSessions(id, now);
			auditLog.record(admin.id(), ADMINISTRATOR, "suspension", "account", id, null, null);
			email(account, "account_suspended", "Your account was suspended", """
					An administrator suspended your AirConnect Hanoi account. The reason is shown when you try to sign in.
					You may ask for the deletion of your account through the contact form.""");
		});
	}

	void reinstate(SignedInAccount admin, UUID id) {
		transaction.executeWithoutResult((status) -> {
			AdminStore.Summary account = get(id);
			if (store.reinstate(id, clock.instant())) {
				auditLog.record(admin.id(), ADMINISTRATOR, "reinstatement", "account", id, null, null);
				notifications.notify(id, "account_reinstated", null, null, true);
				email(account, "account_reinstated", "Your account was reinstated", """
						Your AirConnect Hanoi account was reinstated: you can sign in again.""");
			}
		});
	}

	/** Deletes an account with a reason category (FR-ADM-023); never the last administrator. */
	void delete(SignedInAccount admin, UUID id, String reasonCategory) {
		if (reasonCategory == null || !DELETION_REASONS.contains(reasonCategory)) {
			throw ApiException.invalid(List.of(new FieldError("reasonCategory", ProblemCode.VALIDATION_FAILED)));
		}
		transaction.executeWithoutResult((status) -> {
			lockRoles();
			AdminStore.Summary account = get(id);
			if (account.roles().contains(ADMINISTRATOR) && administrators() <= 1) {
				throw new ApiException(HttpStatus.CONFLICT, ProblemCode.LAST_ADMINISTRATOR);
			}
			accounts.delete(id);
			auditLog.record(admin.id(), ADMINISTRATOR, "account_deletion", "account", id, null, reasonCategory);
			emails.queue(new OutgoingEmail(account.email(), null, EmailKind.ACCOUNT_SECURITY, null, "account_deleted",
					"Your account was deleted", """
							Your AirConnect Hanoi account was deleted by an administrator, with its settings and notifications.
							No more emails will be sent to you about it.""", null));
		});
	}

	/**
	 * A labelled test account (FR-ACC-032, FR-ACC-036): it receives a 48-hour
	 * "set your password" link that also confirms its address (P-A14).
	 */
	AdminStore.Summary createTestAccount(String email, String displayName) {
		String address = email == null ? null : email.strip();
		String name = displayName == null ? "" : displayName.strip();
		if (address == null || address.length() > 254 || !EMAIL.matcher(address).matches()) {
			throw ApiException.invalid(List.of(new FieldError("email", ProblemCode.EMAIL_INVALID)));
		}
		long nameLength = name.codePoints().count();
		if (nameLength < 1 || nameLength > Registration.DISPLAY_NAME_MAX_LENGTH) {
			throw ApiException.invalid(List.of(new FieldError("displayName", ProblemCode.LENGTH_OUT_OF_RANGE)));
		}
		if (demonstratorMode.isOn() && !demonstratorMode.isAllowListed(address)) {
			throw ApiException.invalid(List.of(new FieldError("email", ProblemCode.DEMONSTRATOR_FORMS_LIMITED)));
		}
		if (accounts.emailTaken(address)) {
			throw new ApiException(HttpStatus.CONFLICT, ProblemCode.EMAIL_IN_USE);
		}
		String unusable = passwordEncoder.encode(LinkTokens.newToken());
		UUID id = transaction.execute((status) -> {
			Instant now = clock.instant();
			UUID created = accounts.createUnverified(address, unusable, name, LocalDate.now(clock.withZone(HANOI)), true,
					now);
			sendSetPasswordLink(created, address, now);
			return created;
		});
		return get(id);
	}

	/** A one-time "set your password" link valid 48 hours, emailed (test accounts) or returned (installation). */
	String sendSetPasswordLink(UUID accountId, String address, Instant now) {
		String token = LinkTokens.newToken();
		accounts.newLink(accountId, "password_reset", LinkTokens.hash(token), now, Registration.LINK_LIFETIME);
		String link = publicUrl + "/password-reset#token=" + token;
		emails.queue(new OutgoingEmail(address, accountId, EmailKind.ACCOUNT_SECURITY, null, "password_reset",
				"Set your password", """
						An AirConnect Hanoi account was created for this email address.

						To choose its password, open this link within 48 hours:
						%s

						The link works once.""".formatted(link), null));
		return link;
	}

	private void email(AdminStore.Summary account, String event, String subject, String body) {
		emails.queue(new OutgoingEmail(account.email(), account.id(), EmailKind.ACCOUNT_SECURITY, null, event, subject,
				body, null));
	}

	/** Serialises changes of administrators, so that two of them cannot remove each other at once (FR-ACC-020). */
	private void lockRoles() {
		jdbc.sql("LOCK TABLE role_grant IN SHARE ROW EXCLUSIVE MODE").update();
	}

	private int administrators() {
		return accounts.administrators();
	}

	private static void checkRole(String role) {
		if (!STAFF_ROLES.contains(role)) {
			throw notFound();
		}
	}

	private static ApiException notFound() {
		return new ApiException(HttpStatus.NOT_FOUND, ProblemCode.NOT_FOUND);
	}
}
