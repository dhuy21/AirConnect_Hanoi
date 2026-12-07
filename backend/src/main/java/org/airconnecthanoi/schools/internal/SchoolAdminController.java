package org.airconnecthanoi.schools.internal;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.airconnecthanoi.shared.web.SignedInAccount;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.Problem;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

/** R-09 — school records and import, administrators only (UF-29; API contract P2 §1). */
@RestController
@Tag(name = "admin-schools", description = "R-09 — school records, import and managed lists, administrators only (UF-29)")
public class SchoolAdminController {

	private static final String PROBLEM_JSON = "application/problem+json";

	private final SchoolAdministration administration;

	private final SchoolImport schoolImport;

	private final SchoolStore store;

	SchoolAdminController(SchoolAdministration administration, SchoolImport schoolImport, SchoolStore store) {
		this.administration = administration;
		this.schoolImport = schoolImport;
		this.store = store;
	}

	@Schema(requiredProperties = { "officialName", "fullAddress", "wardCommuneId", "level", "ownership", "sourceNote" })
	public record SchoolInput(String officialName, String fullAddress, UUID wardCommuneId, String level,
			String ownership, BigDecimal latitude, BigDecimal longitude, String generalEmail, String phone,
			String schoolCode, String sourceNote) {
	}

	@Schema(requiredProperties = { "id", "officialName", "fullAddress", "wardCommune", "level", "ownership",
			"sourceNote", "isActive" })
	public record SchoolRecord(UUID id, String officialName, String fullAddress,
			WardCommuneController.WardCommune wardCommune, String level, String ownership, BigDecimal latitude,
			BigDecimal longitude, String generalEmail, String phone, String schoolCode, String sourceNote,
			@com.fasterxml.jackson.annotation.JsonProperty("isActive") @Schema(name = "isActive") boolean isActive,
			Instant participatingSince) {
	}

	@Schema(requiredProperties = { "items", "page", "size", "totalItems" })
	public record SchoolRecordPage(List<SchoolRecord> items, int page, int size, long totalItems) {
	}

	@Schema(requiredProperties = { "line", "status", "errors" })
	public record ImportRow(int line, String status, String officialName, String wardCommune,
			List<FieldError> errors, UUID duplicateOf) {
	}

	@Schema(requiredProperties = { "newCount", "duplicateCount", "invalidCount", "rows" })
	public record ImportPreview(long newCount, long duplicateCount, long invalidCount, List<ImportRow> rows) {
	}

	@Schema(requiredProperties = { "createdCount", "skippedDuplicates" })
	public record ImportResult(long createdCount, List<ImportRow> skippedDuplicates) {
	}

	@GetMapping("/api/admin/schools")
	@ApiResponse(responseCode = "200", description = "A page of school records")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SchoolRecordPage searchSchools(@RequestParam(required = false) String q,
			@RequestParam(required = false) UUID wardCommuneId, @RequestParam(required = false) String level,
			@RequestParam(required = false) Boolean active, @RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "20") int size) {
		int safePage = Math.max(0, page);
		int safeSize = Math.min(100, Math.max(1, size));
		List<SchoolRecord> items = store.search(q, wardCommuneId, level, active, safePage, safeSize)
			.stream()
			.map(SchoolAdminController::record)
			.toList();
		return new SchoolRecordPage(items, safePage, safeSize, store.count(q, wardCommuneId, level, active));
	}

	@PostMapping("/api/admin/schools")
	@ResponseStatus(HttpStatus.CREATED)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "201", description = "Created")
	@ApiResponse(responseCode = "400", description = "Invalid input", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "SCHOOL_DUPLICATE", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SchoolRecord createSchool(@AuthenticationPrincipal SignedInAccount admin, @RequestBody SchoolInput body) {
		return record(administration.create(admin.id(), raw(body)));
	}

	@GetMapping("/api/admin/schools/{id}")
	@ApiResponse(responseCode = "200", description = "The school record")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SchoolRecord getSchool(@PathVariable UUID id) {
		return record(administration.get(id));
	}

	@PutMapping("/api/admin/schools/{id}")
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Saved")
	@ApiResponse(responseCode = "400", description = "Invalid input", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "409", description = "SCHOOL_DUPLICATE", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public SchoolRecord updateSchool(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id,
			@RequestBody SchoolInput body) {
		return record(administration.update(admin.id(), id, raw(body)));
	}

	@PostMapping("/api/admin/schools/{id}/deactivation")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Deactivated")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void deactivateSchool(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id) {
		administration.setActive(admin.id(), id, false);
	}

	@DeleteMapping("/api/admin/schools/{id}/deactivation")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "204", description = "Reactivated")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "404", description = "Not found", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public void reactivateSchool(@AuthenticationPrincipal SignedInAccount admin, @PathVariable UUID id) {
		administration.setActive(admin.id(), id, true);
	}

	@GetMapping(path = "/api/admin/school-import/template", produces = "text/csv")
	@ApiResponse(responseCode = "200", description = "The template")
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public org.springframework.http.ResponseEntity<byte[]> getSchoolImportTemplate() {
		byte[] bom = { (byte) 0xEF, (byte) 0xBB, (byte) 0xBF }; // so that Excel reads it as UTF-8
		byte[] body = SchoolImport.TEMPLATE.getBytes(java.nio.charset.StandardCharsets.UTF_8);
		byte[] file = new byte[bom.length + body.length];
		System.arraycopy(bom, 0, file, 0, bom.length);
		System.arraycopy(body, 0, file, bom.length, body.length);
		return org.springframework.http.ResponseEntity.ok()
			.header("Content-Disposition", "attachment; filename=\"school-import-template.csv\"")
			.contentType(new MediaType("text", "csv", java.nio.charset.StandardCharsets.UTF_8))
			.body(file);
	}

	@PostMapping(path = "/api/admin/school-import/preview", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "The preview")
	@ApiResponse(responseCode = "400", description = "FILE_INVALID", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public ImportPreview previewSchoolImport(@RequestPart("file") MultipartFile file) {
		SchoolImport.Preview preview = schoolImport.preview(bytes(file));
		return new ImportPreview(preview.count("new"), preview.count("duplicate"), preview.count("invalid"),
				preview.rows().stream().map(SchoolAdminController::row).toList());
	}

	@PostMapping(path = "/api/admin/school-import", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@Parameter(name = "X-XSRF-TOKEN", in = ParameterIn.HEADER, required = true, schema = @Schema(type = "string"))
	@ApiResponse(responseCode = "200", description = "Imported")
	@ApiResponse(responseCode = "400", description = "FILE_INVALID or IMPORT_HAS_INVALID_ROWS", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "401", description = "NOT_SIGNED_IN", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	@ApiResponse(responseCode = "403", description = "Not an administrator", content = @Content(mediaType = PROBLEM_JSON, schema = @Schema(implementation = Problem.class)))
	public ImportResult importSchools(@AuthenticationPrincipal SignedInAccount admin,
			@RequestPart("file") MultipartFile file) {
		SchoolImport.Preview done = schoolImport.importFile(admin.id(), bytes(file));
		return new ImportResult(done.count("new"), done.rows()
			.stream()
			.filter((row) -> row.status().equals("duplicate"))
			.map(SchoolAdminController::row)
			.toList());
	}

	private static byte[] bytes(MultipartFile file) {
		try {
			return file.getBytes();
		}
		catch (IOException ex) {
			throw new ApiException(HttpStatus.BAD_REQUEST, ProblemCode.FILE_INVALID);
		}
	}

	private static SchoolValidation.Raw raw(SchoolInput body) {
		return new SchoolValidation.Raw(body.officialName(), body.fullAddress(), body.wardCommuneId(), body.level(),
				body.ownership(), body.latitude(), body.longitude(), body.generalEmail(), body.phone(),
				body.schoolCode(), body.sourceNote());
	}

	private static SchoolRecord record(SchoolStore.School school) {
		return new SchoolRecord(school.id(), school.officialName(), school.fullAddress(),
				new WardCommuneController.WardCommune(school.wardId(), school.wardName()), school.level(),
				school.ownership(), school.latitude(), school.longitude(), school.generalEmail(), school.phone(),
				school.schoolCode(), school.sourceNote(), school.active(), school.participatingSince());
	}

	private static ImportRow row(SchoolImport.Row row) {
		return new ImportRow(row.line(), row.status(), row.officialName(), row.wardCommune(), row.errors(),
				row.duplicateOf());
	}
}
