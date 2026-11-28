package org.airconnecthanoi.shared;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * The single switch of demonstrator mode (FR-ACC-038). Every demonstrator-only
 * mechanism asks this component; no code reads the setting directly (ADR 0002).
 * It is configuration ({@code AIRCONNECT_DEMONSTRATOR_MODE}), so switching it
 * needs a restart, not a rebuild.
 */
@Component
public class DemonstratorMode {

	/** Wording of the demonstrator band (NFR-055), reused in link previews (NFR-058). */
	public static final String LABEL = "Demonstrator — sample content, forms limited to test accounts";

	private final boolean on;

	public DemonstratorMode(@Value("${airconnect.demonstrator-mode}") boolean on) {
		this.on = on;
	}

	public boolean isOn() {
		return on;
	}
}
