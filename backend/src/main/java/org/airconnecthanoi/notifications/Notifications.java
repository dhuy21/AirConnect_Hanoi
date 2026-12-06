package org.airconnecthanoi.notifications;

import java.time.Clock;
import java.time.ZoneOffset;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;

/**
 * The notification list used by every module (FR-NOTIF-001, FR-NOTIF-002): one
 * item per notified event; the email, when the event has one, is queued by the
 * caller through {@link Emails}. The item's text is written from the event's
 * template when the list is read (P-A10).
 */
@Service
public class Notifications {

	private final JdbcClient jdbc;

	private final Clock clock;

	public Notifications(JdbcClient jdbc, Clock clock) {
		this.jdbc = jdbc;
		this.clock = clock;
	}

	/**
	 * Adds an item to the recipient's list, in the caller's transaction, only while
	 * the recipient's account is active (FR-NOTIF-002 for account and security events).
	 */
	public void notify(UUID recipientAccountId, String eventType, String relatedItemType, UUID relatedItemId,
			boolean emailed) {
		jdbc.sql("""
				INSERT INTO notification (recipient_account_id, event_type, related_item_type, related_item_id, emailed,
				  created_at, updated_at)
				SELECT id, :event, :type, :item, :emailed, :now, :now FROM account WHERE id = :account AND state = 'active'""")
			.param("account", recipientAccountId)
			.param("event", eventType)
			.param("type", relatedItemType)
			.param("item", relatedItemId)
			.param("emailed", emailed)
			.param("now", clock.instant().atOffset(ZoneOffset.UTC))
			.update();
	}

	/** The number on the bell (FR-NOTIF-045). */
	public int unreadCount(UUID accountId) {
		return jdbc.sql("SELECT count(*) FROM notification WHERE recipient_account_id = :id AND NOT is_read")
			.param("id", accountId)
			.query(Integer.class)
			.single();
	}
}
