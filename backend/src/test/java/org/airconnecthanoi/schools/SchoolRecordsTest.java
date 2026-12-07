package org.airconnecthanoi.schools;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.List;
import java.util.UUID;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.SignedIn;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

/** R-09: wards / communes, school records, import and managed lists (UF-29; API contract P2 §1). */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class SchoolRecordsTest {

	private static final UUID ADMIN = UUID.randomUUID();

	@Autowired
	MockMvc mvc;

	@Autowired
	JdbcClient jdbc;

	UUID hoanKiem;

	UUID dongDa;

	@BeforeEach
	void setUp() {
		jdbc.sql("DELETE FROM school").update();
		hoanKiem = ward("Phường Hoàn Kiếm");
		dongDa = ward("Phường Đống Đa");
	}

	@Test
	@Covers({ "FR-SCH-004", "FR-SCH-005", "NFR-048" })
	void the126UnitsAreListedInVietnameseOrder() throws Exception {
		List<String> names = jdbc.sql("SELECT name FROM ward_commune ORDER BY name").query(String.class).list();
		assertThat(names).hasSize(126);
		assertThat(names.stream().filter((n) -> n.startsWith("Phường ")).count()).isEqualTo(51);
		assertThat(names.stream().filter((n) -> n.startsWith("Xã ")).count()).isEqualTo(75);
		// ADR 0004 confirmation, first half: Đ is sorted after D.
		assertThat(names.indexOf("Phường Dương Nội")).isLessThan(names.indexOf("Phường Đại Mỗ"));
		assertThat(names.indexOf("Phường Định Công")).isGreaterThan(names.indexOf("Phường Dương Nội"));

		mvc.perform(get("/api/wards-communes"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.length()").value(126))
			.andExpect(jsonPath("$[0].name").value("Phường Ba Đình"));
	}

	@Test
	@Covers({ "FR-SCH-001", "FR-SCH-002", "FR-SCH-003", "FR-SCH-006", "FR-SCH-014", "FR-SCH-027", "FR-ADM-027", "FR-ADM-040" })
	void anAdministratorAddsAndEditsASchoolDirectly() throws Exception {
		String decomposed = Normalizer.normalize("Trường THCS An Ví Dụ", Normalizer.Form.NFD);
		String id = com.jayway.jsonpath.JsonPath.read(mvc.perform(admin(post("/api/admin/schools"))
			.content(school(decomposed, hoanKiem, "lower_secondary", "21.030000", "105.850000", "null")))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.officialName").value("Trường THCS An Ví Dụ"))
			.andExpect(jsonPath("$.wardCommune.name").value("Phường Hoàn Kiếm"))
			.andExpect(jsonPath("$.isActive").value(true))
			.andExpect(jsonPath("$.sourceNote").value("Cổng thông tin phường, 2026-12"))
			.andReturn()
			.getResponse()
			.getContentAsString(StandardCharsets.UTF_8), "$.id");

		mvc.perform(admin(post("/api/admin/schools"))
			.content(school("TRƯỜNG THCS AN VÍ DỤ", hoanKiem, "lower_secondary", "null", "null", "null")))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("SCHOOL_DUPLICATE"));
		mvc.perform(admin(post("/api/admin/schools"))
			.content(school("Trường THCS An Ví Dụ", dongDa, "lower_secondary", "null", "null", "null")))
			.andExpect(status().isCreated());

		mvc.perform(admin(put("/api/admin/schools/" + id))
			.content(school("Trường THCS An Ví Dụ Mới", hoanKiem, "lower_secondary", "21.030000", "105.850000", "\"HN-0001\"")))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.schoolCode").value("HN-0001"));
		mvc.perform(admin(get("/api/admin/schools")).param("q", "truong thcs an vi du moi"))
			.andExpect(jsonPath("$.totalItems").value(1));
		mvc.perform(admin(get("/api/admin/schools")).param("q", "hn-0001"))
			.andExpect(jsonPath("$.items[0].id").value(id));

		mvc.perform(admin(post("/api/admin/schools/" + id + "/deactivation"))).andExpect(status().isNoContent());
		mvc.perform(admin(get("/api/admin/schools/" + id))).andExpect(jsonPath("$.isActive").value(false));
		mvc.perform(admin(delete("/api/admin/schools/" + id + "/deactivation"))).andExpect(status().isNoContent());
		assertThat(jdbc.sql("SELECT count(*) FROM audit_log_entry WHERE item_ref = :id AND action = 'school_record_change'")
			.param("id", UUID.fromString(id))
			.query(Integer.class)
			.single()).isEqualTo(4);
	}

	@Test
	@Covers({ "FR-SCH-001", "FR-SCH-002", "FR-SCH-004" })
	void invalidRecordsAreRefused() throws Exception {
		mvc.perform(admin(post("/api/admin/schools"))
			.content(school("Trường Mầm non", hoanKiem, "preschool", "21.9", "105.8", "null")))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[?(@.field == 'level')].code").value("VALIDATION_FAILED"))
			.andExpect(jsonPath("$.errors[?(@.field == 'latitude')].code").value("LOCATION_OUTSIDE_HANOI"));
		mvc.perform(admin(post("/api/admin/schools"))
			.content(school("Trường X", UUID.randomUUID(), "primary", "null", "null", "null")))
			.andExpect(jsonPath("$.errors[0].code").value("WARD_COMMUNE_UNKNOWN"));
	}

	@Test
	@Covers("FR-ADM-021")
	void onlyAdministratorsKeepSchoolRecords() throws Exception {
		mvc.perform(get("/api/admin/schools").with(SignedIn.as(UUID.randomUUID(), "moderator")))
			.andExpect(status().isForbidden());
		mvc.perform(get("/api/admin/schools")).andExpect(status().isUnauthorized());
	}

	@Test
	@Covers({ "FR-ADM-027", "FR-SCH-027", "FR-SCH-002", "FR-SCH-003" })
	void theImportPreviewsThenImportsAllOrNothing() throws Exception {
		mvc.perform(admin(post("/api/admin/schools"))
			.content(school("Trường Tiểu học Có Sẵn", hoanKiem, "primary", "null", "null", "null")))
			.andExpect(status().isCreated());
		String header = "official_name,full_address,ward_commune,level,ownership,latitude,longitude,general_email,phone,school_code,source_note\n";
		String good = header
				+ "Trường THCS Mới Một,\"1 phố Một, Hà Nội\",Hoàn Kiếm,THCS,công lập,21.03,105.85,,,,Danh sách phường\n"
				+ "Trường Tiểu học Có Sẵn,2 phố Hai,phuong hoan kiem,tiểu học,public,,,,,,Danh sách phường\n"
				+ "Trường THPT Mới Hai,3 phố Ba,Phường Đống Đa,upper_secondary,tư thục,,,info@school.example.vn,024 1234 5678,,Danh sách phường\n"
				+ "Trường THCS Mới Một,1 phố Một,Hoàn Kiếm,lower_secondary,public,,,,,,Danh sách phường\n";
		String bad = good + "Trường Lạ,4 phố Bốn,Phường Không Có,THCS,công lập,,,,,,Danh sách phường\n";

		mvc.perform(upload(multipart("/api/admin/school-import/preview").file(csv(bad))))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.newCount").value(2))
			.andExpect(jsonPath("$.duplicateCount").value(2))
			.andExpect(jsonPath("$.invalidCount").value(1))
			.andExpect(jsonPath("$.rows[1].status").value("duplicate"))
			.andExpect(jsonPath("$.rows[3].duplicateOf").isEmpty())
			.andExpect(jsonPath("$.rows[4].line").value(6))
			.andExpect(jsonPath("$.rows[4].errors[0].field").value("ward_commune"));
		mvc.perform(upload(multipart("/api/admin/school-import").file(csv(bad))))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.code").value("IMPORT_HAS_INVALID_ROWS"));
		assertThat(schools()).isOne();

		mvc.perform(upload(multipart("/api/admin/school-import").file(csv("﻿" + good))))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.createdCount").value(2))
			.andExpect(jsonPath("$.skippedDuplicates.length()").value(2));
		assertThat(schools()).isEqualTo(3);
		assertThat(jdbc.sql("SELECT level || '/' || ownership FROM school WHERE official_name = 'Trường THPT Mới Hai'")
			.query(String.class)
			.single()).isEqualTo("upper_secondary/private");
	}

	@Test
	void unreadableFilesAreRefused() throws Exception {
		byte[] latin1 = "official_name,full_address\nTrường,x\n".getBytes(StandardCharsets.ISO_8859_1);
		mvc.perform(upload(multipart("/api/admin/school-import/preview")
			.file(new MockMultipartFile("file", "schools.csv", "text/csv", latin1))))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.code").value("FILE_INVALID"));
		mvc.perform(upload(multipart("/api/admin/school-import/preview").file(csv("name,address\nA,B\n"))))
			.andExpect(jsonPath("$.code").value("FILE_INVALID"));
		mvc.perform(admin(get("/api/admin/school-import/template")))
			.andExpect(status().isOk())
			.andExpect(result -> assertThat(result.getResponse().getContentAsString(StandardCharsets.UTF_8))
				.startsWith("﻿official_name,full_address,ward_commune"));
	}

	@Test
	@Covers({ "FR-ADM-031", "FR-ADM-040" })
	void managedListsAreRenamedRetiredAndReinstatedNeverDeleted() throws Exception {
		mvc.perform(admin(get("/api/admin/reference-lists/difficulty-categories")))
			.andExpect(jsonPath("$[?(@.name == 'Finance')].isRetired").value(false));
		String id = com.jayway.jsonpath.JsonPath.read(mvc.perform(admin(post("/api/admin/reference-lists/forwarded-to-units"))
			.content("{\"name\":\"UBND phường Hoàn Kiếm\"}"))
			.andExpect(status().isCreated())
			.andReturn()
			.getResponse()
			.getContentAsString(StandardCharsets.UTF_8), "$.id");
		mvc.perform(admin(post("/api/admin/reference-lists/forwarded-to-units")).content("{\"name\":\"ubnd phường hoàn kiếm\"}"))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("NAME_IN_USE"));
		mvc.perform(admin(patch("/api/admin/reference-lists/forwarded-to-units/" + id)).content("{\"isRetired\":true}"))
			.andExpect(jsonPath("$.isRetired").value(true))
			.andExpect(jsonPath("$.name").value("UBND phường Hoàn Kiếm"));
		mvc.perform(admin(patch("/api/admin/reference-lists/forwarded-to-units/" + id))
			.content("{\"name\":\"UBND phường Hoàn Kiếm (cũ)\",\"isRetired\":false}"))
			.andExpect(jsonPath("$.isRetired").value(false));
		mvc.perform(admin(get("/api/admin/reference-lists/tags"))).andExpect(status().isNotFound());
		assertThat(jdbc.sql("SELECT count(*) FROM audit_log_entry WHERE item_ref = :id AND action = 'reference_list_change'")
			.param("id", UUID.fromString(id))
			.query(Integer.class)
			.single()).isEqualTo(3);
	}

	private MockHttpServletRequestBuilder admin(MockHttpServletRequestBuilder request) {
		return request.with(csrf()).with(SignedIn.as(ADMIN, "administrator")).contentType(MediaType.APPLICATION_JSON);
	}

	private org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder upload(
			org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder request) {
		request.with(csrf()).with(SignedIn.as(ADMIN, "administrator"));
		return request;
	}

	private static MockMultipartFile csv(String text) {
		return new MockMultipartFile("file", "schools.csv", "text/csv", text.getBytes(StandardCharsets.UTF_8));
	}

	private static String school(String name, UUID ward, String level, String latitude, String longitude,
			String code) {
		return """
				{"officialName":"%s","fullAddress":"12 phố Ví Dụ, Hà Nội","wardCommuneId":"%s","level":"%s",
				 "ownership":"public","latitude":%s,"longitude":%s,"generalEmail":null,"phone":null,"schoolCode":%s,
				 "sourceNote":"Cổng thông tin phường, 2026-12"}""".formatted(name, ward, level, latitude, longitude, code);
	}

	private UUID ward(String name) {
		return jdbc.sql("SELECT id FROM ward_commune WHERE name = :name").param("name", name).query(UUID.class).single();
	}

	private int schools() {
		return jdbc.sql("SELECT count(*) FROM school").query(Integer.class).single();
	}
}
