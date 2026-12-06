package org.airconnecthanoi.notifications;

import static org.assertj.core.api.Assertions.assertThat;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.support.TransactionTemplate;

/** With demonstrator mode off there is no allow-list and no mark (test plan T-2). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=" })
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class EmailWithoutDemonstratorModeTest {

	@DynamicPropertySource
	static void mail(DynamicPropertyRegistry registry) {
		EmailTestSupport.mailProperties(registry);
	}

	@Autowired
	Emails emails;

	@Autowired
	TransactionTemplate transaction;

	@BeforeEach
	void clean() throws Exception {
		EmailTestSupport.clearMailbox();
	}

	@Test
	@Covers({ "FR-NOTIF-046", "NFR-031" })
	void anyAddressReceivesTheEmailWithoutTheDemonstratorMark() throws Exception {
		transaction.executeWithoutResult((status) -> emails.queue(new OutgoingEmail("principal@school.example.vn", null,
				EmailKind.ACCOUNT_SECURITY, null, "account_verification", "Confirm your email address",
				"Open the link to confirm.", null)));

		assertThat(EmailTestSupport.caught()).singleElement()
			.satisfies((caught) -> assertThat(caught.subject()).isEqualTo("Confirm your email address"));
	}
}
