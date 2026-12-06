package org.airconnecthanoi.shared.text;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;

import java.text.Normalizer;
import java.util.Set;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;

import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import tools.jackson.databind.json.JsonMapper;

/** NFR-047: text stored in NFC, limits counted in characters. */
@SpringBootTest
@Import(TestcontainersConfiguration.class)
class TextNormalizationTest {

	/** "Trường" with the letters and their marks decomposed (NFD). */
	private static final String DECOMPOSED = Normalizer.normalize("Trường", Normalizer.Form.NFD);

	@Autowired
	JsonMapper jsonMapper;

	@Test
	void decomposedTextIsPrecondition() {
		assertThat(DECOMPOSED).isNotEqualTo("Trường").hasSizeGreaterThan("Trường".length());
	}

	@Test
	void jsonBodiesAreNormalisedToNfc() {
		Body body = jsonMapper.readValue("{\"name\":\"" + DECOMPOSED + "\"}", Body.class);
		assertThat(body.name()).isEqualTo("Trường");
	}

	@Test
	void requestParametersAreNormalisedToNfc() throws Exception {
		MockMvc mvc = MockMvcBuilders.standaloneSetup(new EchoController())
			.setControllerAdvice(new TextNormalization.Binding())
			.build();
		mvc.perform(get("/echo").param("q", DECOMPOSED)).andExpect(content().string("NFC"));
	}

	@Test
	void lengthLimitsCountCharacters() {
		Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
		assertThat(validator.validate(new Limited(DECOMPOSED))).as("6 characters, even when decomposed").isEmpty();
		assertThat(validator.validate(new Limited("🙂🙂🙂🙂🙂🙂"))).as("6 emoji are 6 characters").isEmpty();
		Set<ConstraintViolation<Limited>> tooLong = validator.validate(new Limited("Trường học"));
		assertThat(tooLong).hasSize(1);
	}

	record Body(String name) {
	}

	record Limited(@CharacterLength(max = 6) String text) {
	}

	@RestController
	static class EchoController {

		@GetMapping("/echo")
		String echo(@RequestParam String q) {
			return "Trường".equals(q) ? "NFC" : "not NFC";
		}
	}
}
