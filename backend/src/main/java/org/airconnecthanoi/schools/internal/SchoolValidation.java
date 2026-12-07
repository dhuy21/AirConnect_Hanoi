package org.airconnecthanoi.schools.internal;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

import org.airconnecthanoi.shared.text.SearchText;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;

/**
 * The rules of a school record (FR-SCH-001 to 006, FR-SCH-022, FR-SCH-027; schema
 * §4.3, P-6, P-7), shared by the form and the import.
 */
final class SchoolValidation {

	static final Set<String> LEVELS = Set.of("primary", "lower_secondary", "upper_secondary");

	static final Set<String> OWNERSHIPS = Set.of("public", "private", "international");

	/** Vietnamese wordings accepted by the import (P-B4), compared without diacritics. */
	static final Map<String, String> LEVEL_WORDS = Map.of("tieu hoc", "primary", "thcs", "lower_secondary",
			"trung hoc co so", "lower_secondary", "thpt", "upper_secondary", "trung hoc pho thong", "upper_secondary");

	static final Map<String, String> OWNERSHIP_WORDS = Map.of("cong lap", "public", "tu thuc", "private",
			"quoc te", "international");

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	/** The raw values of a record, as typed or as read from a row. */
	record Raw(String officialName, String fullAddress, UUID wardId, String level, String ownership,
			BigDecimal latitude, BigDecimal longitude, String generalEmail, String phone, String schoolCode,
			String sourceNote) {
	}

	/** The fields to store, or the errors. */
	record Result(SchoolStore.Fields fields, List<FieldError> errors) {
	}

	/** The names of the fields in error messages: those of the API, or the columns of the CSV. */
	record Names(String officialName, String fullAddress, String ward, String level, String ownership,
			String latitude, String generalEmail, String phone, String schoolCode, String sourceNote) {

		static final Names API = new Names("officialName", "fullAddress", "wardCommuneId", "level", "ownership",
				"latitude", "generalEmail", "phone", "schoolCode", "sourceNote");

		static final Names CSV = new Names("official_name", "full_address", "ward_commune", "level", "ownership",
				"latitude", "general_email", "phone", "school_code", "source_note");
	}

	private SchoolValidation() {
	}

	static Result check(Raw raw, Names names, java.util.function.Predicate<UUID> wardExists) {
		List<FieldError> errors = new ArrayList<>();
		String name = required(raw.officialName(), 200, names.officialName(), errors);
		String address = required(raw.fullAddress(), 300, names.fullAddress(), errors);
		String source = required(raw.sourceNote(), 500, names.sourceNote(), errors);
		if (raw.wardId() == null || !wardExists.test(raw.wardId())) {
			errors.add(new FieldError(names.ward(), ProblemCode.WARD_COMMUNE_UNKNOWN));
		}
		String level = raw.level() == null ? null : raw.level().strip();
		if (level == null || !LEVELS.contains(level)) {
			errors.add(new FieldError(names.level(), ProblemCode.VALIDATION_FAILED));
		}
		String ownership = raw.ownership() == null ? null : raw.ownership().strip();
		if (ownership == null || !OWNERSHIPS.contains(ownership)) {
			errors.add(new FieldError(names.ownership(), ProblemCode.VALIDATION_FAILED));
		}
		BigDecimal latitude = raw.latitude();
		BigDecimal longitude = raw.longitude();
		if ((latitude == null) != (longitude == null)) {
			errors.add(new FieldError(names.latitude(), ProblemCode.VALIDATION_FAILED));
		}
		else if (latitude != null && !insideHanoi(latitude, longitude)) {
			errors.add(new FieldError(names.latitude(), ProblemCode.LOCATION_OUTSIDE_HANOI));
		}
		String email = optional(raw.generalEmail());
		if (email != null && (email.length() > 254 || !EMAIL.matcher(email).matches())) {
			errors.add(new FieldError(names.generalEmail(), ProblemCode.EMAIL_INVALID));
		}
		String phone = optional(raw.phone());
		if (phone != null && phone.codePoints().count() > 30) {
			errors.add(new FieldError(names.phone(), ProblemCode.LENGTH_OUT_OF_RANGE));
		}
		String code = optional(raw.schoolCode());
		if (code != null && code.codePoints().count() > 20) {
			errors.add(new FieldError(names.schoolCode(), ProblemCode.LENGTH_OUT_OF_RANGE));
		}
		if (!errors.isEmpty()) {
			return new Result(null, List.copyOf(errors));
		}
		return new Result(new SchoolStore.Fields(name, address, raw.wardId(), level, ownership, scale(latitude),
				scale(longitude), email, phone, code, source), List.of());
	}

	/** The level from its code or Vietnamese wording; the value itself when unknown, so that it is refused. */
	static String level(String value) {
		return value == null ? null : LEVEL_WORDS.getOrDefault(SearchText.normalize(value), value.strip());
	}

	static String ownership(String value) {
		return value == null ? null : OWNERSHIP_WORDS.getOrDefault(SearchText.normalize(value), value.strip());
	}

	/** The box of P-7: latitude 20.50 to 21.40, longitude 105.25 to 106.05. */
	static boolean insideHanoi(BigDecimal latitude, BigDecimal longitude) {
		return latitude.compareTo(new BigDecimal("20.50")) >= 0 && latitude.compareTo(new BigDecimal("21.40")) <= 0
				&& longitude.compareTo(new BigDecimal("105.25")) >= 0
				&& longitude.compareTo(new BigDecimal("106.05")) <= 0;
	}

	private static String required(String value, int max, String field, List<FieldError> errors) {
		String text = value == null ? "" : value.strip();
		long length = text.codePoints().count();
		if (length < 1 || length > max) {
			errors.add(new FieldError(field, ProblemCode.LENGTH_OUT_OF_RANGE));
		}
		return text;
	}

	private static String optional(String value) {
		return value == null || value.isBlank() ? null : value.strip();
	}

	private static BigDecimal scale(BigDecimal value) {
		return value == null ? null : value.setScale(6, RoundingMode.HALF_UP);
	}
}
