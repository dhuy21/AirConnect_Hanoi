package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Optional;
import java.util.UUID;

import org.airconnecthanoi.shared.DemonstratorMode;
import org.airconnecthanoi.shared.audit.AuditLog;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * Creates the first administrator for the installation command (NFR-026), never
 * through the public interface: no password exists in clear; a one-time "set your
 * password" link valid 48 hours is returned and emailed.
 */
@Service
class FirstAdministrator {

	private final AdminStore store;

	private final AccountAdministration administration;

	private final AuditLog auditLog;

	private final PasswordEncoder passwordEncoder;

	private final DemonstratorMode demonstratorMode;

	private final TransactionTemplate transaction;

	private final Clock clock;

	FirstAdministrator(AdminStore store, AccountAdministration administration, AuditLog auditLog,
			PasswordEncoder passwordEncoder, DemonstratorMode demonstratorMode, TransactionTemplate transaction,
			Clock clock) {
		this.store = store;
		this.administration = administration;
		this.auditLog = auditLog;
		this.passwordEncoder = passwordEncoder;
		this.demonstratorMode = demonstratorMode;
		this.transaction = transaction;
		this.clock = clock;
	}

	/** The set-password link, or nothing when an administrator already exists. */
	Optional<String> install(String email) {
		return Optional.ofNullable(transaction.execute((status) -> {
			if (store.anyAdministrator()) {
				return null;
			}
			Instant now = clock.instant();
			// In demonstrator mode only test accounts sign in (NFR-001): the administrator is one.
			UUID id = store.createAdministrator(email.strip(), passwordEncoder.encode(LinkTokens.newToken()),
					LocalDate.now(clock.withZone(ZoneId.of("Asia/Ho_Chi_Minh"))), demonstratorMode.isOn(), now);
			auditLog.record(id, "administrator", "role_grant", "account", id, null, null);
			return administration.sendSetPasswordLink(id, email.strip(), now);
		}));
	}
}
