package org.airconnecthanoi.schools.internal;

import java.util.List;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** R-09 — the 126 wards and communes, public (FR-SCH-004; P-B5). */
@RestController
@Tag(name = "reference", description = "R-09 — fixed reference data, public")
public class WardCommuneController {

	private final SchoolStore store;

	WardCommuneController(SchoolStore store) {
		this.store = store;
	}

	@Schema(requiredProperties = { "id", "name" })
	public record WardCommune(UUID id, String name) {
	}

	@GetMapping("/api/wards-communes")
	@ApiResponse(responseCode = "200", description = "Wards and communes")
	public List<WardCommune> listWardsCommunes() {
		return store.wards().stream().map((ward) -> new WardCommune(ward.id(), ward.name())).toList();
	}
}
