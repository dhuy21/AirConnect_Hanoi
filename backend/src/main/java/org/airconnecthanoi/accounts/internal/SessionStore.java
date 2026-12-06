package org.airconnecthanoi.accounts.internal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Sign-in columns of {@code account}, {@code role_grant} and {@code refresh_token} (schema §2.1, §2.2, §2.5). */
@Repository
class SessionStore {

	/** What sign-in and every request need to know about an account. */
	record Account(UUID id, String email, String passwordHash, String displayName, String state,
			String suspensionReason, boolean testAccount, int tokenVersion, Instant lockedUntil) {
	}

	/** One refresh token of a family. */
	record RefreshToken(UUID id, UUID accountId, UUID familyId, boolean rememberMe, Instant signedInAt,
			Instant lastUsedAt, String state, Instant usedAt) {
	}

	private static final String ACCOUNT_COLUMNS = """
			id, email, password_hash, display_name, state, suspension_reason, is_test_account, token_version,
			locked_until""";

	private static final String TOKEN_COLUMNS = """
			id, account_id, family_id, remember_me, signed_in_at, last_used_at, state, used_at""";

	private final JdbcClient jdbc;

	SessionStore(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	Optional<Account> byEmail(String email) {
		return jdbc.sql("SELECT " + ACCOUNT_COLUMNS + " FROM account WHERE lower(email) = lower(:email)")
			.param("email", email)
			.query(SessionStore::account)
			.optional();
	}

	Optional<Account> byId(UUID id) {
		return jdbc.sql("SELECT " + ACCOUNT_COLUMNS + " FROM account WHERE id = :id")
			.param("id", id)
			.query(SessionStore::account)
			.optional();
	}

	List<String> roles(UUID accountId) {
		return jdbc.sql("SELECT role FROM role_grant WHERE account_id = :id ORDER BY role")
			.param("id", accountId)
			.query(String.class)
			.list();
	}

	/** Counts a failed sign-in; returns true when it is the one that locks the account (NFR-021). */
	boolean recordFailure(UUID accountId, int lockAfter, Instant lockUntil, Instant now) {
		int failures = jdbc.sql("""
				UPDATE account SET failed_sign_in_count = failed_sign_in_count + 1, updated_at = :now
				WHERE id = :id RETURNING failed_sign_in_count""")
			.param("id", accountId)
			.param("now", utc(now))
			.query(Integer.class)
			.single();
		if (failures < lockAfter) {
			return false;
		}
		jdbc.sql("UPDATE account SET failed_sign_in_count = 0, locked_until = :until, updated_at = :now WHERE id = :id")
			.param("id", accountId)
			.param("until", utc(lockUntil))
			.param("now", utc(now))
			.update();
		return true;
	}

	void clearFailures(UUID accountId, Instant now) {
		jdbc.sql("UPDATE account SET failed_sign_in_count = 0, updated_at = :now WHERE id = :id AND failed_sign_in_count > 0")
			.param("id", accountId)
			.param("now", utc(now))
			.update();
	}

	void recordSignIn(UUID accountId, Instant now) {
		jdbc.sql("UPDATE account SET last_sign_in_at = :now, updated_at = :now WHERE id = :id")
			.param("id", accountId)
			.param("now", utc(now))
			.update();
	}

	/**
	 * New password: ends every session (token version and refresh families) and
	 * lifts a temporary lock (UF-08 A1, NFR-019).
	 */
	void setPassword(UUID accountId, String passwordHash, Instant now) {
		jdbc.sql("""
				UPDATE account SET password_hash = :hash, token_version = token_version + 1, failed_sign_in_count = 0,
				  locked_until = NULL, updated_at = :now
				WHERE id = :id""")
			.param("id", accountId)
			.param("hash", passwordHash)
			.param("now", utc(now))
			.update();
		revokeAccount(accountId);
	}

	void addRefreshToken(UUID accountId, UUID familyId, String tokenHash, boolean rememberMe, Instant signedInAt,
			Instant now) {
		jdbc.sql("""
				INSERT INTO refresh_token (account_id, family_id, token_hash, remember_me, signed_in_at, last_used_at,
				  state, created_at)
				VALUES (:account, :family, :hash, :remember, :signedIn, :now, 'current', :now)""")
			.param("account", accountId)
			.param("family", familyId)
			.param("hash", tokenHash)
			.param("remember", rememberMe)
			.param("signedIn", utc(signedInAt))
			.param("now", utc(now))
			.update();
	}

	Optional<RefreshToken> refreshToken(String tokenHash) {
		return jdbc.sql("SELECT " + TOKEN_COLUMNS + " FROM refresh_token WHERE token_hash = :hash")
			.param("hash", tokenHash)
			.query(SessionStore::token)
			.optional();
	}

	Optional<RefreshToken> currentOfFamily(UUID familyId) {
		return jdbc.sql("SELECT " + TOKEN_COLUMNS + " FROM refresh_token WHERE family_id = :family AND state = 'current'")
			.param("family", familyId)
			.query(SessionStore::token)
			.optional();
	}

	/** Marks a current token used; false when another request rotated it first. */
	boolean markUsed(UUID tokenId, Instant now) {
		return jdbc.sql("UPDATE refresh_token SET state = 'used', used_at = :now WHERE id = :id AND state = 'current'")
			.param("id", tokenId)
			.param("now", utc(now))
			.update() == 1;
	}

	/** Whether the session is still open: its family has a token that is not revoked. */
	boolean familyOpen(UUID familyId) {
		return jdbc.sql("SELECT EXISTS (SELECT 1 FROM refresh_token WHERE family_id = :family AND state <> 'revoked')")
			.param("family", familyId)
			.query(Boolean.class)
			.single();
	}

	/** "Remember me" and the sign-in time of a session, kept when a password change renews it. */
	record Origin(boolean rememberMe, Instant signedInAt) {
	}

	Optional<Origin> origin(UUID familyId) {
		return jdbc.sql("SELECT remember_me, signed_in_at FROM refresh_token WHERE family_id = :family LIMIT 1")
			.param("family", familyId)
			.query((rs, row) -> new Origin(rs.getBoolean("remember_me"), instant(rs, "signed_in_at")))
			.optional();
	}

	void revokeFamily(UUID familyId) {
		jdbc.sql("UPDATE refresh_token SET state = 'revoked' WHERE family_id = :family AND state <> 'revoked'")
			.param("family", familyId)
			.update();
	}

	void revokeAccount(UUID accountId) {
		jdbc.sql("UPDATE refresh_token SET state = 'revoked' WHERE account_id = :id AND state <> 'revoked'")
			.param("id", accountId)
			.update();
	}

	/**
	 * Daily clean-up (ADR 0009): revoked tokens, and families past their lifetime
	 * (staff 12 hours or 2 hours idle; 30 days with "remember me"; 24 hours idle without).
	 */
	int deleteEnded(Instant now) {
		return jdbc.sql("""
				DELETE FROM refresh_token t
				WHERE t.state = 'revoked'
				   OR t.signed_in_at <= :remember
				   OR (NOT t.remember_me AND t.family_id IN (
				        SELECT family_id FROM refresh_token GROUP BY family_id HAVING max(last_used_at) <= :idle))
				   OR (EXISTS (SELECT 1 FROM role_grant r WHERE r.account_id = t.account_id)
				       AND (t.signed_in_at <= :staffTotal OR t.family_id IN (
				        SELECT family_id FROM refresh_token GROUP BY family_id HAVING max(last_used_at) <= :staffIdle)))""")
			.param("remember", utc(now.minus(Sessions.REMEMBER_ME)))
			.param("idle", utc(now.minus(Sessions.IDLE)))
			.param("staffTotal", utc(now.minus(Sessions.STAFF_TOTAL)))
			.param("staffIdle", utc(now.minus(Sessions.STAFF_IDLE)))
			.update();
	}

	private static Account account(ResultSet rs, int row) throws SQLException {
		return new Account(rs.getObject("id", UUID.class), rs.getString("email"), rs.getString("password_hash"),
				rs.getString("display_name"), rs.getString("state"), rs.getString("suspension_reason"),
				rs.getBoolean("is_test_account"), rs.getInt("token_version"), instant(rs, "locked_until"));
	}

	private static RefreshToken token(ResultSet rs, int row) throws SQLException {
		return new RefreshToken(rs.getObject("id", UUID.class), rs.getObject("account_id", UUID.class),
				rs.getObject("family_id", UUID.class), rs.getBoolean("remember_me"), instant(rs, "signed_in_at"),
				instant(rs, "last_used_at"), rs.getString("state"), instant(rs, "used_at"));
	}

	private static Instant instant(ResultSet rs, String column) throws SQLException {
		OffsetDateTime value = rs.getObject(column, OffsetDateTime.class);
		return value == null ? null : value.toInstant();
	}

	private static OffsetDateTime utc(Instant instant) {
		return instant.atOffset(ZoneOffset.UTC);
	}
}
