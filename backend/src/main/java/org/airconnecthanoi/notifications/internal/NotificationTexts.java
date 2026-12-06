package org.airconnecthanoi.notifications.internal;

import java.util.Map;

/**
 * Text of each notification, written by the backend from the event's template
 * (P-A10): English, no user-written text (FR-NOTIF-007), no other person's data
 * (FR-NOTIF-040). Each package adds the texts of its events.
 */
final class NotificationTexts {

	private static final Map<String, String> TEXTS = Map.of(
			"password_reset", "A link to choose a new password was sent to your email address.",
			"password_changed", "Your password was changed, and your other sessions were ended.",
			"temporary_lock", "Your account was locked for 15 minutes after 10 failed sign-ins.",
			"role_granted", "A staff role was granted to your account; the staff area shows its tools.",
			"role_removed", "A staff role was removed from your account.",
			"account_suspended", "Your account was suspended.",
			"account_reinstated", "Your account was reinstated; you can use the platform again.");

	private NotificationTexts() {
	}

	static String text(String eventType) {
		return TEXTS.getOrDefault(eventType, "Something changed on AirConnect Hanoi.");
	}
}
