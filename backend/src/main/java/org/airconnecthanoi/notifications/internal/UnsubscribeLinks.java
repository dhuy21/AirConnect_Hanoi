package org.airconnecthanoi.notifications.internal;

import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Optional;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.airconnecthanoi.notifications.EmailGroup;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

/**
 * One unsubscribe link per account and email group, that never expires (P-3,
 * DEC-160). Its token is computed from the server's key, so every email of the
 * group carries the same link while only its SHA-256 is stored (C-12; product
 * owner, 2026-12-06).
 */
@Component
public class UnsubscribeLinks {

	/** The account and group a valid token switches off. */
	public record Target(UUID accountId, String emailGroup) {
	}

	private final JdbcClient jdbc;

	private final SecretKeySpec key;

	private final String pageUrl;

	private final String oneClickUrl;

	public UnsubscribeLinks(JdbcClient jdbc, @Value("${airconnect.email.address-hash-key}") String key,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.jdbc = jdbc;
		this.key = new SecretKeySpec(("unsubscribe|" + key).getBytes(StandardCharsets.UTF_8), "HmacSHA256");
		String base = publicUrl.replaceAll("/+$", "");
		this.pageUrl = base + "/unsubscribe#token=";
		this.oneClickUrl = base + "/api/unsubscribe/one-click?token=";
	}

	/** Link of the Unsubscribe page, written in the email's footer; the link's row is created the first time. */
	public String pageLink(UUID accountId, EmailGroup group) {
		String token = token(accountId, group.code());
		jdbc.sql("""
				INSERT INTO email_link_token (account_id, purpose, email_group, token_hash)
				VALUES (:account, 'unsubscribe', :group, :hash)
				ON CONFLICT (account_id, email_group) WHERE purpose = 'unsubscribe' DO NOTHING""")
			.param("account", accountId)
			.param("group", group.code())
			.param("hash", sha256(token))
			.update();
		return pageUrl + token;
	}

	/** Address of the one-click unsubscribe of RFC 8058, for the {@code List-Unsubscribe} header. */
	String oneClickLink(UUID accountId, String emailGroup) {
		return oneClickUrl + token(accountId, emailGroup);
	}

	Optional<Target> resolve(String token) {
		if (token == null || token.length() < 20 || token.length() > 200) {
			return Optional.empty();
		}
		return jdbc.sql("""
				SELECT account_id, email_group FROM email_link_token
				WHERE token_hash = :hash AND purpose = 'unsubscribe'""")
			.param("hash", sha256(token))
			.query((rs, row) -> new Target(rs.getObject("account_id", UUID.class), rs.getString("email_group")))
			.optional();
	}

	private String token(UUID accountId, String group) {
		try {
			Mac mac = Mac.getInstance("HmacSHA256");
			mac.init(key);
			return Base64.getUrlEncoder()
				.withoutPadding()
				.encodeToString(mac.doFinal((accountId + "|" + group).getBytes(StandardCharsets.UTF_8)));
		}
		catch (GeneralSecurityException ex) {
			throw new IllegalStateException(ex);
		}
	}

	private static String sha256(String token) {
		try {
			return HexFormat.of()
				.formatHex(MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8)));
		}
		catch (GeneralSecurityException ex) {
			throw new IllegalStateException(ex);
		}
	}
}
