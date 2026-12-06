package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.registration;
import static org.assertj.core.api.Assertions.assertThat;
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
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;

/** With demonstrator mode off anyone may register, and accounts are not test accounts (test plan T-2). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class RegistrationWithoutDemonstratorModeTest {

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	MockMvc mvc;

	@Autowired
	JdbcClient jdbc;

	@BeforeEach
	void clean() throws Exception {
		RegistrationTestSupport.clean(jdbc);
		EmailTestSupport.clearMailbox();
	}

	@Test
	@Covers({ "FR-ACC-003", "FR-ACC-036" })
	void anyAddressRegistersAsARegularAccount() throws Exception {
		mvc.perform(postJson("/api/registrations",
				registration("principal@school.example.vn", "chè đậu xanh ở Hàng Bạc", "Hiệu trưởng", "1980-01-01")))
			.andExpect(status().isAccepted());

		assertThat(jdbc.sql("SELECT is_test_account FROM account").query(Boolean.class).single()).isFalse();
		assertThat(EmailTestSupport.caught()).singleElement()
			.satisfies((email) -> assertThat(email.subject()).isEqualTo("Confirm your email address"));
	}
}
