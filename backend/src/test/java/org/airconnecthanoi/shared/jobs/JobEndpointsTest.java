package org.airconnecthanoi.shared.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.List;
import java.util.Map;

import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.test.web.servlet.MockMvc;

/** Only Cloud Scheduler's service account may call the job endpoints (ADR 0010). */
@SpringBootTest(properties = { "airconnect.jobs.invoker=scheduler@staging.iam.gserviceaccount.com",
		"airconnect.jobs.audience=https://app.example.run.app" })
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class JobEndpointsTest {

	private static final String SCHEDULER = "scheduler@staging.iam.gserviceaccount.com";

	@Autowired
	MockMvc mvc;

	@Test
	void callWithoutTokenIsRefused() throws Exception {
		mvc.perform(post("/internal/jobs/hourly")).andExpect(status().isUnauthorized());
	}

	@Test
	void tokenOfAnotherAccountIsRefused() throws Exception {
		mvc.perform(post("/internal/jobs/hourly")
			.with(jwt().jwt((jwt) -> jwt.claim("email", "someone@example.org").claim("email_verified", true))))
			.andExpect(status().isForbidden());
	}

	@Test
	void schedulerTokenRunsTheCadenceWithoutCsrf() throws Exception {
		mvc.perform(post("/internal/jobs/hourly")
			.with(jwt().jwt((jwt) -> jwt.claim("email", SCHEDULER).claim("email_verified", true))))
			.andExpect(status().isNoContent());
	}

	@Test
	void unknownCadenceIsNotFound() throws Exception {
		mvc.perform(post("/internal/jobs/weekly")
			.with(jwt().jwt((jwt) -> jwt.claim("email", SCHEDULER).claim("email_verified", true))))
			.andExpect(status().isNotFound());
	}

	@Test
	void tokenForAnotherServiceIsRejectedByTheAudienceCheck() {
		Jwt forOtherService = new Jwt("t", Instant.now(), Instant.now().plusSeconds(60), Map.of("alg", "RS256"),
				Map.of("aud", List.of("https://other.example.run.app"), "iss", JobsSecurityConfig.GOOGLE_ISSUER));
		Jwt forThisService = new Jwt("t", Instant.now(), Instant.now().plusSeconds(60), Map.of("alg", "RS256"),
				Map.of("aud", List.of("https://app.example.run.app"), "iss", JobsSecurityConfig.GOOGLE_ISSUER));
		var validator = JobsSecurityConfig.audienceValidator("https://app.example.run.app");
		assertThat(validator.validate(forOtherService).hasErrors()).isTrue();
		assertThat(validator.validate(forThisService).hasErrors()).isFalse();
		assertThat(JobsSecurityConfig.audienceValidator("").validate(forThisService).hasErrors()).isTrue();
	}
}
