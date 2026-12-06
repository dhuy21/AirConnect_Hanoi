package org.airconnecthanoi.shared.audit;

import java.time.Clock;
import java.time.ZoneOffset;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

/**
 * Writes the audit log of staff actions (FR-ADM-040), in the caller's
 * transaction: who (internal identifier and role), what, when and which item,
 * never a name, email or user-written text (FR-ADM-042). Entries cannot be
 * changed or deleted (FR-ADM-041, enforced by the database).
 */
@Component
public class AuditLog {

	private final JdbcClient jdbc;

	private final Clock clock;

	public AuditLog(JdbcClient jdbc, Clock clock) {
		this.jdbc = jdbc;
		this.clock = clock;
	}

	/**
	 * @param action an action code of the physical schema §5.6
	 * @param deletionReason only for {@code account_deletion}, otherwise {@code null}
	 */
	public void record(UUID actorRef, String actorRole, String action, String itemType, UUID itemRef,
			UUID relatedRef, String deletionReason) {
		jdbc.sql("""
				INSERT INTO audit_log_entry (actor_ref, actor_role, action, item_type, item_ref, related_ref,
				  deletion_reason, occurred_at)
				VALUES (:actor, :role, :action, :itemType, :item, :related, :reason, :now)""")
			.param("actor", actorRef)
			.param("role", actorRole)
			.param("action", action)
			.param("itemType", itemType)
			.param("item", itemRef)
			.param("related", relatedRef)
			.param("reason", deletionReason)
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.update();
	}
}
