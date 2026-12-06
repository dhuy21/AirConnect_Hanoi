package org.airconnecthanoi;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.hamcrest.Matchers.containsString;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class ApplicationTests {

	@Autowired
	MockMvc mvc;

	@Test
	void versionEndpointAnswers() throws Exception {
		mvc.perform(get("/api/version"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.name").value("AirConnect Hanoi"));
	}

	@Test
	void angularRouteReturnsIndexWithoutCache() throws Exception {
		mvc.perform(get("/some/angular/route"))
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("test index")))
			.andExpect(header().string("Cache-Control", "no-cache"));
	}

	@Test
	void unknownApiPathIsNotFoundOnceSignedIn() throws Exception {
		// Without an account every /api path is refused first: denied by default (NFR-019, R-06).
		mvc.perform(get("/api/does-not-exist")).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/does-not-exist").with(user("signed-in"))).andExpect(status().isNotFound());
	}

	@Test
	void hashedAssetIsCachedLong() throws Exception {
		mvc.perform(get("/main-ABCDEF12.js"))
			.andExpect(status().isOk())
			.andExpect(header().string("Cache-Control", containsString("immutable")));
	}

	@Test
	void healthIsUp() throws Exception {
		mvc.perform(get("/actuator/health")).andExpect(status().isOk());
	}
}
