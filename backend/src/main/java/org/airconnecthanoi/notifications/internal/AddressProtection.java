package org.airconnecthanoi.notifications.internal;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.HexFormat;
import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Keyed hash (P-15, NFR-028) and masked form (DEC-160) of an email address, so
 * that logs and the blocked-address list never hold the address itself.
 */
@Component
public class AddressProtection {

	private static final String ALGORITHM = "HmacSHA256";

	private final SecretKeySpec key;

	public AddressProtection(@Value("${airconnect.email.address-hash-key}") String key) {
		if (key.isBlank()) {
			throw new IllegalStateException("airconnect.email.address-hash-key (AIRCONNECT_EMAIL_ADDRESS_HASH_KEY) is not set");
		}
		this.key = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), ALGORITHM);
	}

	/** HMAC-SHA-256 of the lower-case address, in hexadecimal. */
	public String hash(String address) {
		try {
			Mac mac = Mac.getInstance(ALGORITHM);
			mac.init(key);
			return HexFormat.of().formatHex(mac.doFinal(address.toLowerCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8)));
		}
		catch (GeneralSecurityException ex) {
			throw new IllegalStateException(ex);
		}
	}

	/** Partly masked address, e.g. {@code ng•••@ex•••.org}. */
	public static String mask(String address) {
		int at = address.lastIndexOf('@');
		String local = at < 0 ? address : address.substring(0, at);
		String domain = at < 0 ? "" : address.substring(at + 1);
		int dot = domain.lastIndexOf('.');
		String name = dot < 0 ? domain : domain.substring(0, dot);
		String tld = dot < 0 ? "" : domain.substring(dot);
		return start(local) + "•••@" + start(name) + "•••" + tld;
	}

	private static String start(String text) {
		return text.substring(0, Math.min(2, text.length()));
	}
}
