package org.airconnecthanoi.shared.jobs;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

/** Without a configured invoker (local development) every job call is refused. */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class LocalJobEndpointsTest {

	@Autowired
	MockMvc mvc;

	@Test
	void everyCallIsRefusedWhenNoInvokerIsConfigured() throws Exception {
		mvc.perform(post("/internal/jobs/hourly")
			.with(jwt().jwt((jwt) -> jwt.claim("email", "anyone@example.org").claim("email_verified", true))))
			.andExpect(status().isForbidden());
	}
}
