package org.airconnecthanoi.notifications;

/** The three kinds of email (FR-NOTIF-003). */
public enum EmailKind {

	/** Always sent, no unsubscribe link. */
	ACCOUNT_SECURITY("account_security"),
	/** On by default, can be switched off per group (FR-NOTIF-004). */
	WORKFLOW("workflow"),
	/** Sent only after the person opts in; dropped after 18:00 Hanoi time (FR-NOTIF-033). */
	ALERT("alert");

	private final String code;

	EmailKind(String code) {
		this.code = code;
	}

	/** Value stored in the database. */
	public String code() {
		return code;
	}
}
