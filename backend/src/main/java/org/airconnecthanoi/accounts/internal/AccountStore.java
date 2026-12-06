package org.airconnecthanoi.accounts.internal;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Tables {@code account}, {@code email_settings}, {@code email_link_token} and {@code consent_record} (schema §2). */
@Repository
public class AccountStore {

	/** An account waiting for its address to be verified. */
	record Unverified(UUID id, String email, Instant createdAt) {
	}

	private final JdbcClient jdbc;

	public AccountStore(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	boolean emailTaken(String email) {
		return jdbc.sql("SELECT EXISTS (SELECT 1 FROM account WHERE lower(email) = lower(:email))")
			.param("email", email)
			.query(Boolean.class)
			.single();
	}

	/** A new unverified account with its default email settings (schema §2.1, §2.3). */
	UUID createUnverified(String email, String passwordHash, String displayName, LocalDate ageConfirmedOn,
			boolean testAccount, Instant now) {
		UUID id = jdbc.sql("""
				INSERT INTO account (email, password_hash, display_name, age_confirmed_on, state, is_test_account,
				  created_at, updated_at)
				VALUES (:email, :hash, :name, :ageConfirmedOn, 'unverified', :test, :now, :now)
				RETURNING id""")
			.param("email", email)
			.param("hash", passwordHash)
			.param("name", displayName)
			.param("ageConfirmedOn", ageConfirmedOn)
			.param("test", testAccount)
			.param("now", utc(now))
			.query(UUID.class)
			.single();
		jdbc.sql("INSERT INTO email_settings (account_id) VALUES (:id)").param("id", id).update();
		return id;
	}

	void recordPrivacyNoticeConsent(UUID accountId, String email, String version, Instant now) {
		jdbc.sql("""
				INSERT INTO consent_record (subject_ref, subject_email, consent_type, recorded_at, wording_version, channel)
				VALUES (:id, :email, 'privacy_notice', :now, :version, 'registration_form')""")
			.param("id", accountId)
			.param("email", email)
			.param("now", utc(now))
			.param("version", version)
			.update();
	}

	/** Replaces the account's unused verification links by a new one (UF-07 E4). */
	void newVerificationLink(UUID accountId, String tokenHash, Instant now, Duration lifetime) {
		jdbc.sql("""
				UPDATE email_link_token SET used_at = :now
				WHERE account_id = :id AND purpose = 'email_verification' AND used_at IS NULL""")
			.param("id", accountId)
			.param("now", utc(now))
			.update();
		jdbc.sql("""
				INSERT INTO email_link_token (account_id, purpose, token_hash, expires_at, created_at)
				VALUES (:id, 'email_verification', :hash, :expires, :now)""")
			.param("id", accountId)
			.param("hash", tokenHash)
			.param("expires", utc(now.plus(lifetime)))
			.param("now", utc(now))
			.update();
	}

	Optional<Unverified> findUnverified(String email) {
		return jdbc.sql("SELECT id, email, created_at FROM account WHERE lower(email) = lower(:email) AND state = 'unverified'")
			.param("email", email)
			.query((rs, row) -> new Unverified(rs.getObject("id", UUID.class), rs.getString("email"),
					rs.getObject("created_at", OffsetDateTime.class).toInstant()))
			.optional();
	}

	/** Links asked for with "Send a new link" since {@code since}: the registration's own link is not counted. */
	int resendsSince(Unverified account, Instant since) {
		return jdbc.sql("""
				SELECT count(*) FROM email_link_token
				WHERE account_id = :id AND purpose = 'email_verification' AND created_at > :since
				  AND created_at <> :registeredAt""")
			.param("id", account.id())
			.param("since", utc(since))
			.param("registeredAt", utc(account.createdAt()))
			.query(Integer.class)
			.single();
	}

	/** Uses a valid verification link and activates its account; false when the link is invalid. */
	boolean verify(String tokenHash, Instant now) {
		Optional<UUID> accountId = jdbc.sql("""
				UPDATE email_link_token SET used_at = :now
				WHERE token_hash = :hash AND purpose = 'email_verification' AND used_at IS NULL AND expires_at > :now
				RETURNING account_id""")
			.param("hash", tokenHash)
			.param("now", utc(now))
			.query(UUID.class)
			.optional();
		accountId.ifPresent((id) -> jdbc
			.sql("UPDATE account SET state = 'active', updated_at = :now WHERE id = :id AND state = 'unverified'")
			.param("id", id)
			.param("now", utc(now))
			.update());
		return accountId.isPresent();
	}

	private static OffsetDateTime utc(Instant instant) {
		return instant.atOffset(ZoneOffset.UTC);
	}
}
