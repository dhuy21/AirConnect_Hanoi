package org.airconnecthanoi.notifications;

/** Groups of email a person can switch off, each with its unsubscribe link (FR-NOTIF-004, P-3). */
public enum EmailGroup {

	REVIEW("review"), HELP("help"), REPORT("report"), STAFF("staff"), ALERT("alert");

	private final String code;

	EmailGroup(String code) {
		this.code = code;
	}

	/** Value stored in the database. */
	public String code() {
		return code;
	}
}
