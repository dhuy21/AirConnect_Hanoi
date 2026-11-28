package org.airconnecthanoi.shared.web;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;

import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Demonstrator mode switched by configuration, without a rebuild (FR-ACC-038):
 * the request not to be indexed (NFR-002) and the label in link previews (NFR-058).
 */
class DemonstratorModeHeadersTest {

	@Nested
	@SpringBootTest(properties = "airconnect.demonstrator-mode=true")
	@AutoConfigureMockMvc
	@Import(TestcontainersConfiguration.class)
	class ModeOn {

		@Autowired
		MockMvc mvc;

		@Test
		void everyResponseAsksNotToBeIndexed() throws Exception {
			mvc.perform(get("/")).andExpect(header().string("X-Robots-Tag", "noindex, nofollow"));
			mvc.perform(get("/api/version")).andExpect(header().string("X-Robots-Tag", "noindex, nofollow"));
		}

		@Test
		void linkPreviewCarriesTheDemonstratorLabel() throws Exception {
			mvc.perform(get("/schools/any"))
				.andExpect(content().string(containsString("content=\"AirConnect Hanoi — Demonstrator\"")))
				.andExpect(content().string(containsString("Demonstrator — sample content, forms limited to test accounts")));
		}
	}

	@Nested
	@SpringBootTest(properties = "airconnect.demonstrator-mode=false")
	@AutoConfigureMockMvc
	@Import(TestcontainersConfiguration.class)
	class ModeOff {

		@Autowired
		MockMvc mvc;

		@Test
		void noIndexingRequest() throws Exception {
			mvc.perform(get("/")).andExpect(header().doesNotExist("X-Robots-Tag"));
		}

		@Test
		void linkPreviewHasNoDemonstratorLabel() throws Exception {
			mvc.perform(get("/schools/any"))
				.andExpect(content().string(containsString("content=\"AirConnect Hanoi\"")))
				.andExpect(content().string(not(containsString("Demonstrator"))));
		}
	}
}
