package org.airconnecthanoi.schools.internal;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.airconnecthanoi.shared.text.SearchText;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

/** Tables {@code ward_commune} and {@code school} (schema §4.2, §4.3). */
@Repository
class SchoolStore {

	record Ward(UUID id, String name, String nameSearch) {
	}

	/** A school record as stored. */
	record School(UUID id, String officialName, String fullAddress, UUID wardId, String wardName, String level,
			String ownership, BigDecimal latitude, BigDecimal longitude, String generalEmail, String phone,
			String schoolCode, String sourceNote, boolean active, Instant participatingSince) {
	}

	/** The validated fields of a school, ready to store. */
	record Fields(String officialName, String fullAddress, UUID wardId, String level, String ownership,
			BigDecimal latitude, BigDecimal longitude, String generalEmail, String phone, String schoolCode,
			String sourceNote) {
	}

	private static final String SCHOOL = """
			SELECT s.id, s.official_name, s.full_address, s.ward_commune_id, w.name AS ward_name, s.level, s.ownership,
			  s.latitude, s.longitude, s.general_email, s.phone, s.school_code, s.source_note, s.is_active,
			  s.participating_since
			FROM school s JOIN ward_commune w ON w.id = s.ward_commune_id""";

	private final JdbcClient jdbc;

	SchoolStore(JdbcClient jdbc) {
		this.jdbc = jdbc;
	}

	/** The 126 units, in Vietnamese order (NFR-048). */
	List<Ward> wards() {
		return jdbc.sql("SELECT id, name, name_search FROM ward_commune ORDER BY name")
			.query((rs, row) -> new Ward(rs.getObject("id", UUID.class), rs.getString("name"),
					rs.getString("name_search")))
			.list();
	}

	boolean wardExists(UUID id) {
		return jdbc.sql("SELECT EXISTS (SELECT 1 FROM ward_commune WHERE id = :id)")
			.param("id", id)
			.query(Boolean.class)
			.single();
	}

	Optional<School> find(UUID id) {
		return jdbc.sql(SCHOOL + " WHERE s.id = :id").param("id", id).query(SchoolStore::school).optional();
	}

	/** Search of the administrators: name or code, without diacritics, in Vietnamese order. */
	List<School> search(String q, UUID wardId, String level, Boolean active, int page, int size) {
		return jdbc.sql(SCHOOL + " " + FILTER + " ORDER BY s.official_name, s.id LIMIT :size OFFSET :offset")
			.params(filter(q, wardId, level, active))
			.param("size", size)
			.param("offset", (long) page * size)
			.query(SchoolStore::school)
			.list();
	}

	long count(String q, UUID wardId, String level, Boolean active) {
		return jdbc.sql("SELECT count(*) FROM school s " + FILTER)
			.params(filter(q, wardId, level, active))
			.query(Long.class)
			.single();
	}

	private static final String FILTER = """
			 WHERE (CAST(:q AS text) IS NULL OR strpos(s.official_name_search, :q) > 0
			        OR strpos(lower(COALESCE(s.school_code, '')), :q) > 0)
			   AND (CAST(:ward AS uuid) IS NULL OR s.ward_commune_id = :ward)
			   AND (CAST(:level AS text) IS NULL OR s.level = :level)
			   AND (CAST(:active AS boolean) IS NULL OR s.is_active = :active)""";

	private static java.util.Map<String, Object> filter(String q, UUID wardId, String level, Boolean active) {
		java.util.Map<String, Object> params = new java.util.HashMap<>();
		params.put("q", q == null || q.isBlank() ? null : SearchText.normalize(q));
		params.put("ward", wardId);
		params.put("level", level);
		params.put("active", active);
		return params;
	}

	/**
	 * The existing school this one would duplicate (DEC-158, P-8): the same code; or,
	 * without a code, the same name ignoring case, ward / commune and level.
	 */
	Optional<UUID> duplicateOf(Fields fields, UUID except) {
		if (fields.schoolCode() != null) {
			return jdbc.sql("SELECT id FROM school WHERE school_code = :code AND (CAST(:except AS uuid) IS NULL OR id <> :except)")
				.param("code", fields.schoolCode())
				.param("except", except)
				.query(UUID.class)
				.optional();
		}
		return jdbc.sql("""
				SELECT id FROM school WHERE school_code IS NULL AND lower(official_name) = lower(:name)
				  AND ward_commune_id = :ward AND level = :level AND (CAST(:except AS uuid) IS NULL OR id <> :except)""")
			.param("name", fields.officialName())
			.param("ward", fields.wardId())
			.param("level", fields.level())
			.param("except", except)
			.query(UUID.class)
			.optional();
	}

	UUID insert(Fields fields, Instant now) {
		return jdbc.sql("""
				INSERT INTO school (official_name, official_name_search, full_address, full_address_search, ward_commune_id,
				  level, ownership, latitude, longitude, general_email, phone, school_code, source_note, created_at, updated_at)
				VALUES (:name, :nameSearch, :address, :addressSearch, :ward, :level, :ownership, :lat, :lng, :email, :phone,
				  :code, :source, :now, :now)
				RETURNING id""")
			.params(params(fields, now))
			.query(UUID.class)
			.single();
	}

	void update(UUID id, Fields fields, Instant now) {
		jdbc.sql("""
				UPDATE school SET official_name = :name, official_name_search = :nameSearch, full_address = :address,
				  full_address_search = :addressSearch, ward_commune_id = :ward, level = :level, ownership = :ownership,
				  latitude = :lat, longitude = :lng, general_email = :email, phone = :phone, school_code = :code,
				  source_note = :source, updated_at = :now
				WHERE id = :id""")
			.params(params(fields, now))
			.param("id", id)
			.update();
	}

	/** True when the state changed. */
	boolean setActive(UUID id, boolean active, Instant now) {
		return jdbc.sql("UPDATE school SET is_active = :active, updated_at = :now WHERE id = :id AND is_active <> :active")
			.param("id", id)
			.param("active", active)
			.param("now", now.atOffset(ZoneOffset.UTC))
			.update() == 1;
	}

	private static java.util.Map<String, Object> params(Fields fields, Instant now) {
		java.util.Map<String, Object> params = new java.util.HashMap<>();
		params.put("name", fields.officialName());
		params.put("nameSearch", SearchText.normalize(fields.officialName()));
		params.put("address", fields.fullAddress());
		params.put("addressSearch", SearchText.normalize(fields.fullAddress()));
		params.put("ward", fields.wardId());
		params.put("level", fields.level());
		params.put("ownership", fields.ownership());
		params.put("lat", fields.latitude());
		params.put("lng", fields.longitude());
		params.put("email", fields.generalEmail());
		params.put("phone", fields.phone());
		params.put("code", fields.schoolCode());
		params.put("source", fields.sourceNote());
		params.put("now", now.atOffset(ZoneOffset.UTC));
		return params;
	}

	private static School school(ResultSet rs, int row) throws SQLException {
		OffsetDateTime since = rs.getObject("participating_since", OffsetDateTime.class);
		return new School(rs.getObject("id", UUID.class), rs.getString("official_name"), rs.getString("full_address"),
				rs.getObject("ward_commune_id", UUID.class), rs.getString("ward_name"), rs.getString("level"),
				rs.getString("ownership"), rs.getBigDecimal("latitude"), rs.getBigDecimal("longitude"),
				rs.getString("general_email"), rs.getString("phone"), rs.getString("school_code"),
				rs.getString("source_note"), rs.getBoolean("is_active"), since == null ? null : since.toInstant());
	}
}
