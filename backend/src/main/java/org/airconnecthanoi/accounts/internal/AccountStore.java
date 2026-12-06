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

	/** Replaces the account's unused links of this purpose by a new one (UF-07 E4, UF-08 E5). */
	void newLink(UUID accountId, String purpose, String tokenHash, Instant now, Duration lifetime) {
		jdbc.sql("""
				UPDATE email_link_token SET used_at = :now
				WHERE account_id = :id AND purpose = :purpose AND used_at IS NULL""")
			.param("id", accountId)
			.param("purpose", purpose)
			.param("now", utc(now))
			.update();
		jdbc.sql("""
				INSERT INTO email_link_token (account_id, purpose, token_hash, expires_at, created_at)
				VALUES (:id, :purpose, :hash, :expires, :now)""")
			.param("id", accountId)
			.param("purpose", purpose)
			.param("hash", tokenHash)
			.param("expires", utc(now.plus(lifetime)))
			.param("now", utc(now))
			.update();
	}

	Optional<Unverified> findUnverified(String email) {
		return find(email, "unverified");
	}

	/** An active account, the only state that gets a password-reset link (product owner, 2026-12-06). */
	Optional<Unverified> findActive(String email) {
		return find(email, "active");
	}

	private Optional<Unverified> find(String email, String state) {
		return jdbc.sql("SELECT id, email, created_at FROM account WHERE lower(email) = lower(:email) AND state = :state")
			.param("email", email)
			.param("state", state)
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

	/** Links of this purpose created since {@code since} (rate limits of NFR-021). */
	int linksSince(UUID accountId, String purpose, Instant since) {
		return jdbc.sql("""
				SELECT count(*) FROM email_link_token
				WHERE account_id = :id AND purpose = :purpose AND created_at > :since""")
			.param("id", accountId)
			.param("purpose", purpose)
			.param("since", utc(since))
			.query(Integer.class)
			.single();
	}

	/** A used email link: its account and purpose. */
	record UsedLink(UUID accountId, String purpose) {
	}

	/** Uses a valid email-address link (registration or change of address, UF-07, UF-09). */
	Optional<UsedLink> useAddressLink(String tokenHash, Instant now) {
		return jdbc.sql("""
				UPDATE email_link_token SET used_at = :now
				WHERE token_hash = :hash AND purpose IN ('email_verification', 'email_change_verification')
				  AND used_at IS NULL AND expires_at > :now
				RETURNING account_id, purpose""")
			.param("hash", tokenHash)
			.param("now", utc(now))
			.query((rs, row) -> new UsedLink(rs.getObject("account_id", UUID.class), rs.getString("purpose")))
			.optional();
	}

	/** Account data shown on "My account" (FR-ACC-034). */
	record Profile(UUID id, String email, String pendingEmail, String displayName, LocalDate ageConfirmedOn,
			Instant createdAt, boolean testAccount) {
	}

	Profile profile(UUID id) {
		return jdbc.sql("""
				SELECT id, email, pending_email, display_name, age_confirmed_on, created_at, is_test_account
				FROM account WHERE id = :id""")
			.param("id", id)
			.query((rs, row) -> new Profile(rs.getObject("id", UUID.class), rs.getString("email"),
					rs.getString("pending_email"), rs.getString("display_name"),
					rs.getObject("age_confirmed_on", LocalDate.class),
					rs.getObject("created_at", OffsetDateTime.class).toInstant(), rs.getBoolean("is_test_account")))
			.single();
	}

	void rename(UUID id, String displayName, Instant now) {
		jdbc.sql("UPDATE account SET display_name = :name, updated_at = :now WHERE id = :id")
			.param("id", id)
			.param("name", displayName)
			.param("now", utc(now))
			.update();
	}

	void setPendingEmail(UUID id, String email, Instant now) {
		jdbc.sql("UPDATE account SET pending_email = :email, updated_at = :now WHERE id = :id")
			.param("id", id)
			.param("email", email)
			.param("now", utc(now))
			.update();
	}

	/** Replaces the address by the verified pending one; returns the former address. */
	Optional<String> applyPendingEmail(UUID id, Instant now) {
		Optional<String> former = jdbc.sql("SELECT email FROM account WHERE id = :id AND pending_email IS NOT NULL")
			.param("id", id)
			.query(String.class)
			.optional();
		former.ifPresent((email) -> jdbc
			.sql("UPDATE account SET email = pending_email, pending_email = NULL, updated_at = :now WHERE id = :id")
			.param("id", id)
			.param("now", utc(now))
			.update());
		return former;
	}

	int administrators() {
		return jdbc.sql("SELECT count(*) FROM role_grant WHERE role = 'administrator'").query(Integer.class).single();
	}

	/** Deletes the account; its settings, tokens, sessions, roles, notifications and pending emails go with it. */
	void delete(UUID id) {
		jdbc.sql("DELETE FROM account WHERE id = :id").param("id", id).update();
	}

	/** Uses a valid link of this purpose: its account, or nothing when it expired, was used or was replaced. */
	Optional<UUID> useLink(String tokenHash, String purpose, Instant now) {
		return jdbc.sql("""
				UPDATE email_link_token SET used_at = :now
				WHERE token_hash = :hash AND purpose = :purpose AND used_at IS NULL AND expires_at > :now
				RETURNING account_id""")
			.param("hash", tokenHash)
			.param("purpose", purpose)
			.param("now", utc(now))
			.query(UUID.class)
			.optional();
	}

	void activate(UUID accountId, Instant now) {
		jdbc.sql("UPDATE account SET state = 'active', updated_at = :now WHERE id = :id AND state = 'unverified'")
			.param("id", accountId)
			.param("now", utc(now))
			.update();
	}

	private static OffsetDateTime utc(Instant instant) {
		return instant.atOffset(ZoneOffset.UTC);
	}
}
