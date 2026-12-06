package org.airconnecthanoi.accounts;

import static org.assertj.core.api.Assertions.assertThat;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.notifications.EmailTestSupport;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

/** The installation command creates the first administrator once (NFR-026, R-08). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=true", "airconnect.email.allow-list=team@example.org" })
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class FirstAdministratorTest {

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	ApplicationContext context;

	@Autowired
	JdbcClient jdbc;

	@Test
	@Covers({ "NFR-026", "FR-ACC-016" })
	void createsOneAdministratorWithAOneTimeLinkAndRefusesASecond() throws Exception {
		// The command (InstallCommand) exits the process; the test calls its work directly.
		Object service = context.getBean("firstAdministrator");
		var install = service.getClass().getDeclaredMethod("install", String.class);
		install.setAccessible(true);
		SessionTestSupport.clean(jdbc);
		EmailTestSupport.clearMailbox();

		assertThat(install.invoke(service, "team@example.org")).asString().contains("/password-reset#token=");
		assertThat(jdbc.sql("""
				SELECT a.state || '/' || a.is_test_account || '/' || r.role FROM account a
				JOIN role_grant r ON r.account_id = a.id""").query(String.class).single())
			.isEqualTo("active/true/administrator");
		assertThat(EmailTestSupport.caught()).singleElement()
			.satisfies((email) -> assertThat(email.subject()).isEqualTo("[Demonstrator] Set your password"));

		assertThat(install.invoke(service, "team@example.org")).isEqualTo(java.util.Optional.empty());
		assertThat(jdbc.sql("SELECT count(*) FROM account").query(Integer.class).single()).isOne();
	}
}
