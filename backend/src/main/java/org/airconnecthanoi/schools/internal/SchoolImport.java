package org.airconnecthanoi.schools.internal;

import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.airconnecthanoi.shared.audit.AuditLog;
import org.airconnecthanoi.shared.text.SearchText;
import org.airconnecthanoi.shared.text.TextNormalization;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * The school import of UF-29 (FR-ADM-027; P-B1 to P-B4): a CSV file in UTF-8,
 * previewed then imported; one invalid row and nothing is imported; duplicates,
 * of an existing school or of an earlier row, are skipped and listed.
 */
@Service
class SchoolImport {

	static final int MAX_BYTES = 2 * 1024 * 1024;

	static final int MAX_ROWS = 1000;

	static final List<String> COLUMNS = List.of("official_name", "full_address", "ward_commune", "level", "ownership",
			"latitude", "longitude", "general_email", "phone", "school_code", "source_note");

	private static final List<String> REQUIRED = List.of("official_name", "full_address", "ward_commune", "level",
			"ownership", "source_note");

	static final String TEMPLATE = String.join(",", COLUMNS) + "\n"
			+ "Trường THCS An Ví Dụ,\"12 phố Ví Dụ, Hà Nội\",Phường Hoàn Kiếm,THCS,công lập,21.028511,105.852000,,,,"
			+ "\"Danh sách trường của phường, cổng thông tin phường\"\n";

	/** One row of the file and what happens to it. */
	record Row(int line, String status, String officialName, String wardCommune, List<FieldError> errors,
			UUID duplicateOf, SchoolStore.Fields fields) {
	}

	record Preview(List<Row> rows) {

		long count(String status) {
			return rows.stream().filter((row) -> row.status().equals(status)).count();
		}
	}

	private final SchoolStore store;

	private final AuditLog auditLog;

	private final TransactionTemplate transaction;

	private final Clock clock;

	SchoolImport(SchoolStore store, AuditLog auditLog, TransactionTemplate transaction, Clock clock) {
		this.store = store;
		this.auditLog = auditLog;
		this.transaction = transaction;
		this.clock = clock;
	}

	/** Checks every row; stores nothing. */
	Preview preview(byte[] file) {
		List<CSVRecord> records = read(file);
		Map<String, List<UUID>> wardsByName = wardsByName();
		Map<String, Integer> seen = new HashMap<>();
		List<Row> rows = new ArrayList<>();
		for (CSVRecord record : records) {
			int line = (int) record.getRecordNumber() + 1;
			String wardText = value(record, "ward_commune");
			List<UUID> wards = wardText == null ? List.of() : wardsByName.getOrDefault(SearchText.normalize(wardText), List.of());
			SchoolValidation.Raw raw;
			List<FieldError> parseErrors = new ArrayList<>();
			BigDecimal latitude = decimal(record, "latitude", parseErrors);
			BigDecimal longitude = decimal(record, "longitude", parseErrors);
			raw = new SchoolValidation.Raw(value(record, "official_name"), value(record, "full_address"),
					wards.size() == 1 ? wards.get(0) : null, SchoolValidation.level(value(record, "level")),
					SchoolValidation.ownership(value(record, "ownership")), latitude, longitude,
					value(record, "general_email"), value(record, "phone"), value(record, "school_code"),
					value(record, "source_note"));
			SchoolValidation.Result result = SchoolValidation.check(raw, SchoolValidation.Names.CSV, (id) -> true);
			List<FieldError> errors = new ArrayList<>(parseErrors);
			errors.addAll(result.errors());
			if (!errors.isEmpty()) {
				rows.add(new Row(line, "invalid", raw.officialName(), wardText, List.copyOf(errors), null, null));
				continue;
			}
			SchoolStore.Fields fields = result.fields();
			String key = fields.schoolCode() != null ? "code:" + fields.schoolCode()
					: "name:" + fields.officialName().toLowerCase(java.util.Locale.ROOT) + "|" + fields.wardId() + "|"
							+ fields.level();
			UUID existing = store.duplicateOf(fields, null).orElse(null);
			if (existing != null || seen.containsKey(key)) {
				rows.add(new Row(line, "duplicate", fields.officialName(), wardText, List.of(), existing, null));
				continue;
			}
			seen.put(key, line);
			rows.add(new Row(line, "new", fields.officialName(), wardText, List.of(), null, fields));
		}
		return new Preview(List.copyOf(rows));
	}

	/** Imports the new rows, in one transaction, or nothing when a row is invalid (P-B3). */
	Preview importFile(UUID admin, byte[] file) {
		Preview preview = preview(file);
		if (preview.count("invalid") > 0) {
			throw new ApiException(HttpStatus.BAD_REQUEST, ProblemCode.IMPORT_HAS_INVALID_ROWS);
		}
		transaction.executeWithoutResult((status) -> {
			Instant now = clock.instant();
			for (Row row : preview.rows()) {
				if (row.fields() != null) {
					UUID id = store.insert(row.fields(), now);
					auditLog.record(admin, "administrator", "school_record_change", "school", id, null, null);
				}
			}
		});
		return preview;
	}

	private List<CSVRecord> read(byte[] file) {
		if (file == null || file.length == 0 || file.length > MAX_BYTES) {
			throw fileInvalid();
		}
		String text;
		try {
			text = StandardCharsets.UTF_8.newDecoder()
				.onMalformedInput(CodingErrorAction.REPORT)
				.onUnmappableCharacter(CodingErrorAction.REPORT)
				.decode(ByteBuffer.wrap(file))
				.toString();
		}
		catch (CharacterCodingException ex) {
			throw fileInvalid(); // not UTF-8 (P-B1)
		}
		if (text.startsWith("﻿")) {
			text = text.substring(1); // the byte-order mark Excel writes
		}
		CSVFormat format = CSVFormat.DEFAULT.builder()
			.setHeader()
			.setSkipHeaderRecord(true)
			.setIgnoreHeaderCase(true)
			.setTrim(true)
			.setIgnoreEmptyLines(true)
			.get();
		try (CSVParser parser = CSVParser.parse(new StringReader(text), format)) {
			if (!parser.getHeaderNames().stream().map((h) -> h.toLowerCase(java.util.Locale.ROOT)).toList().containsAll(REQUIRED)) {
				throw fileInvalid();
			}
			List<CSVRecord> records = parser.getRecords();
			if (records.isEmpty() || records.size() > MAX_ROWS) {
				throw fileInvalid();
			}
			return records;
		}
		catch (IOException | java.io.UncheckedIOException | IllegalArgumentException | IllegalStateException ex) {
			throw fileInvalid();
		}
	}

	/** Names of the 126 units, with and without "phường" / "xã", without diacritics (P-B4). */
	private Map<String, List<UUID>> wardsByName() {
		Map<String, List<UUID>> names = new HashMap<>();
		for (SchoolStore.Ward ward : store.wards()) {
			names.computeIfAbsent(ward.nameSearch(), (k) -> new ArrayList<>()).add(ward.id());
			String bare = ward.nameSearch().replaceFirst("^(phuong|xa) ", "");
			if (!bare.equals(ward.nameSearch())) {
				names.computeIfAbsent(bare, (k) -> new ArrayList<>()).add(ward.id());
			}
		}
		return names;
	}

	private static String value(CSVRecord record, String column) {
		String found = null;
		for (Map.Entry<String, String> entry : record.toMap().entrySet()) {
			if (entry.getKey().equalsIgnoreCase(column)) {
				found = entry.getValue();
			}
		}
		// The file is stored in NFC like every text input (NFR-047).
		return found == null || found.isBlank() ? null : TextNormalization.nfc(found);
	}

	private static BigDecimal decimal(CSVRecord record, String column, List<FieldError> errors) {
		String text = value(record, column);
		if (text == null) {
			return null;
		}
		try {
			return new BigDecimal(text.replace(',', '.'));
		}
		catch (NumberFormatException ex) {
			errors.add(new FieldError(column, ProblemCode.VALIDATION_FAILED));
			return null;
		}
	}

	private static ApiException fileInvalid() {
		return new ApiException(HttpStatus.BAD_REQUEST, ProblemCode.FILE_INVALID);
	}
}
