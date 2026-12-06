package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.SessionTestSupport.PASSWORD;
import static org.airconnecthanoi.accounts.SessionTestSupport.signInBody;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.notifications.EmailTestSupport;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

/** In demonstrator mode only test accounts sign in (UF-08, NFR-001; test plan T-2). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=true", "airconnect.email.allow-list=test@example.org" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class SessionsDemonstratorTest {

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	MockMvc mvc;

	@Autowired
	JdbcClient jdbc;

	@Autowired
	PasswordEncoder encoder;

	@BeforeEach
	void setUp() {
		SessionTestSupport.clean(jdbc);
		SessionTestSupport.account(jdbc, encoder, "test@example.org", "active", true);
		SessionTestSupport.account(jdbc, encoder, "real@example.org", "active", false);
	}

	@Test
	@Covers({ "NFR-001", "FR-ACC-032" })
	void onlyTestAccountsSignIn() throws Exception {
		mvc.perform(postJson("/api/auth/session", signInBody("test@example.org", PASSWORD, false)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.isTestAccount").value(true));
		mvc.perform(postJson("/api/auth/session", signInBody("real@example.org", PASSWORD, false)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("DEMONSTRATOR_FORMS_LIMITED"));
		mvc.perform(postJson("/api/auth/session", signInBody("real@example.org", "wrong password", false)))
			.andExpect(status().isUnauthorized());
	}

	@Test
	@Covers("NFR-031")
	void aTestAccountCannotMoveToAnAddressOutsideTheAllowList() throws Exception {
		var session = mvc.perform(postJson("/api/auth/session", signInBody("test@example.org", PASSWORD, false)))
			.andExpect(status().isOk())
			.andReturn();
		mvc.perform(org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post("/api/me/email-change")
			.with(org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf())
			.cookie(SessionTestSupport.cookies(session))
			.contentType("application/json")
			.content("{\"newEmail\":\"someone@school.example.vn\",\"currentPassword\":\"" + PASSWORD + "\"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("DEMONSTRATOR_FORMS_LIMITED"));
	}
}
