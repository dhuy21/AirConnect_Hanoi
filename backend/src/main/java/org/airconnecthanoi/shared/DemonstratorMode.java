package org.airconnecthanoi.shared;

import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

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

	private final Set<String> allowList;

	public DemonstratorMode(@Value("${airconnect.demonstrator-mode}") boolean on,
			@Value("${airconnect.email.allow-list}") String allowList) {
		this.on = on;
		this.allowList = Arrays.stream(allowList.split(","))
			.map((address) -> address.trim().toLowerCase(Locale.ROOT))
			.filter((address) -> !address.isEmpty())
			.collect(Collectors.toUnmodifiableSet());
	}

	public boolean isOn() {
		return on;
	}

	/**
	 * Whether the address is on the team's allow-list ({@code AIRCONNECT_EMAIL_ALLOW_LIST}):
	 * while the mode is on, only these addresses receive email (NFR-031) and may
	 * register, as test accounts (FR-ACC-032, FR-ACC-036).
	 */
	public boolean isAllowListed(String address) {
		return address != null && allowList.contains(address.trim().toLowerCase(Locale.ROOT));
	}
}
