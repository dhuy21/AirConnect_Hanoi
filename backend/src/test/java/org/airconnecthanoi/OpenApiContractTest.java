package org.airconnecthanoi;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Contract drift check (ADR 0002): the committed {@code openapi.json} must equal
 * what the code generates. To regenerate it:
 * {@code ./mvnw test -Dtest=OpenApiContractTest -Dopenapi.write=true}.
 */
@SpringBootTest(properties = "springdoc.api-docs.enabled=true")
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class OpenApiContractTest {

	private static final Path CONTRACT = Path.of("openapi.json");

	@Autowired
	MockMvc mvc;

	@Test
	void committedContractMatchesCode() throws Exception {
		String generated = mvc.perform(get("/api/openapi"))
			.andReturn().getResponse().getContentAsString(StandardCharsets.UTF_8).strip() + "\n";

		if (Boolean.getBoolean("openapi.write")) {
			Files.writeString(CONTRACT, generated, StandardCharsets.UTF_8);
		}

		assertThat(Files.exists(CONTRACT))
			.as("backend/openapi.json is missing; regenerate it with -Dopenapi.write=true")
			.isTrue();
		assertThat(Files.readString(CONTRACT, StandardCharsets.UTF_8))
			.as("backend/openapi.json is out of date; regenerate it with -Dopenapi.write=true")
			.isEqualTo(generated);
	}
}
