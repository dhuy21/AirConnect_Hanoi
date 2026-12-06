package org.airconnecthanoi.accounts.internal;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Account administration on {@code account} and {@code role_grant} (schema §2.1, §2.2; API contract §9). */
@Repository
class AdminStore {

	/** An account as administrators see it (P-A13: never age or consent records). */
	record Summary(UUID id, String email, String displayName, List<String> roles, String state, Instant createdAt,
			Instant lastSignInAt, boolean testAccount, String suspensionReason) {
	}

	private static final String SUMMARY = """
			SELECT a.id, a.email, a.display_name, a.state, a.created_at, a.last_sign_in_at, a.is_test_account,
			  a.suspension_reason,
			  COALESCE((SELECT string_agg(r.role, ',' ORDER BY r.role) FROM role_grant r WHERE r.account_id = a.id), '') AS roles
			FROM account a""";

	private final JdbcClient jdbc;

	AdminStore(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	/** Accounts whose address contains the text, ignoring case (P-A12). */
	List<Summary> search(String emailPart, int page, int size) {
		return jdbc.sql(SUMMARY + " WHERE strpos(lower(a.email), lower(:part)) > 0 ORDER BY lower(a.email) LIMIT :size OFFSET :offset")
			.param("part", emailPart)
			.param("size", size)
			.param("offset", (long) page * size)
			.query(AdminStore::summary)
			.list();
	}

	long count(String emailPart) {
		return jdbc.sql("SELECT count(*) FROM account WHERE strpos(lower(email), lower(:part)) > 0")
			.param("part", emailPart)
			.query(Long.class)
			.single();
	}

	Optional<Summary> find(UUID id) {
		return jdbc.sql(SUMMARY + " WHERE a.id = :id").param("id", id).query(AdminStore::summary).optional();
	}

	/** True when the role was not held before (granting twice changes nothing, P-A15). */
	boolean grant(UUID accountId, String role, Instant now) {
		return jdbc.sql("""
				INSERT INTO role_grant (account_id, role, granted_at, created_at, updated_at)
				VALUES (:id, :role, :now, :now, :now) ON CONFLICT DO NOTHING""")
			.param("id", accountId)
			.param("role", role)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update() == 1;
	}

	boolean remove(UUID accountId, String role) {
		return jdbc.sql("DELETE FROM role_grant WHERE account_id = :id AND role = :role")
			.param("id", accountId)
			.param("role", role)
			.update() == 1;
	}

	/** Existing tokens of the account are refused at once (NFR-019, ADR 0009). */
	void endSessions(UUID accountId, Instant now) {
		jdbc.sql("UPDATE account SET token_version = token_version + 1, updated_at = :now WHERE id = :id")
			.param("id", accountId)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update();
		jdbc.sql("UPDATE refresh_token SET state = 'revoked' WHERE account_id = :id AND state <> 'revoked'")
			.param("id", accountId)
			.update();
	}

	void suspend(UUID accountId, String reason, Instant now) {
		jdbc.sql("UPDATE account SET state = 'suspended', suspension_reason = :reason, updated_at = :now WHERE id = :id")
			.param("id", accountId)
			.param("reason", reason)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update();
	}

	boolean reinstate(UUID accountId, Instant now) {
		return jdbc.sql("""
				UPDATE account SET state = 'active', suspension_reason = NULL, updated_at = :now
				WHERE id = :id AND state = 'suspended'""")
			.param("id", accountId)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update() == 1;
	}

	boolean anyAdministrator() {
		return jdbc.sql("SELECT EXISTS (SELECT 1 FROM role_grant WHERE role = 'administrator')")
			.query(Boolean.class)
			.single();
	}

	/** An administrator created by the installation command, active from the start (NFR-026). */
	UUID createAdministrator(String email, String passwordHash, LocalDate today, boolean testAccount, Instant now) {
		UUID id = jdbc.sql("""
				INSERT INTO account (email, password_hash, display_name, age_confirmed_on, state, is_test_account,
				  created_at, updated_at)
				VALUES (:email, :hash, 'Administrator', :today, 'active', :test, :now, :now) RETURNING id""")
			.param("email", email)
			.param("hash", passwordHash)
			.param("today", today)
			.param("test", testAccount)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.query(UUID.class)
			.single();
		jdbc.sql("INSERT INTO email_settings (account_id) VALUES (:id)").param("id", id).update();
		grant(id, "administrator", now);
		return id;
	}

	private static Summary summary(ResultSet rs, int row) throws SQLException {
		String roles = rs.getString("roles");
		OffsetDateTime lastSignIn = rs.getObject("last_sign_in_at", OffsetDateTime.class);
		return new Summary(rs.getObject("id", UUID.class), rs.getString("email"), rs.getString("display_name"),
				roles.isEmpty() ? List.of() : Arrays.asList(roles.split(",")), rs.getString("state"),
				rs.getObject("created_at", OffsetDateTime.class).toInstant(),
				lastSignIn == null ? null : lastSignIn.toInstant(), rs.getBoolean("is_test_account"),
				rs.getString("suspension_reason"));
	}
}
