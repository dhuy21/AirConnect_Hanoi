package org.airconnecthanoi.accounts;

import static org.airconnecthanoi.accounts.RegistrationTestSupport.postJson;
import static org.airconnecthanoi.accounts.RegistrationTestSupport.tokenIn;
import static org.airconnecthanoi.accounts.SessionTestSupport.PASSWORD;
import static org.airconnecthanoi.accounts.SessionTestSupport.cookies;
import static org.airconnecthanoi.accounts.SessionTestSupport.signInBody;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.airconnecthanoi.Covers;
import org.airconnecthanoi.MutableClock;
import org.airconnecthanoi.TestcontainersConfiguration;
import org.airconnecthanoi.notifications.EmailGroup;
import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.EmailTestSupport;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.support.TransactionTemplate;

/** R-08 account administration and audit log (UF-30; API contract §9). */
@SpringBootTest(properties = { "airconnect.demonstrator-mode=false", "airconnect.email.allow-list=" })
@AutoConfigureMockMvc
@Import({ TestcontainersConfiguration.class, EmailTestSupport.Clock.class })
class AdministrationTest {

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

	@Autowired
	MutableClock clock;

	@Autowired
	Emails emails;

	@Autowired
	TransactionTemplate transaction;

	UUID adminId;

	UUID userId;

	MvcResult admin;

	MvcResult user;

	@BeforeEach
	void setUp() throws Exception {
		SessionTestSupport.clean(jdbc);
		jdbc.sql("DELETE FROM notification").update();
		clock.set(EmailTestSupport.START);
		adminId = SessionTestSupport.account(jdbc, encoder, "admin@example.org", "active", false);
		userId = SessionTestSupport.account(jdbc, encoder, "lan@example.org", "active", false);
		jdbc.sql("INSERT INTO email_settings (account_id) VALUES (:a), (:u)").param("a", adminId).param("u", userId).update();
		jdbc.sql("INSERT INTO role_grant (account_id, role) VALUES (:id, 'administrator')").param("id", adminId).update();
		admin = signIn("admin@example.org");
		user = signIn("lan@example.org");
		EmailTestSupport.clearMailbox();
	}

	@Test
	@Covers({ "FR-ADM-021", "NFR-019" })
	void onlyAdministratorsReachTheAdministration() throws Exception {
		mvc.perform(get("/api/admin/accounts").param("email", "example").cookie(cookies(user)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.code").value("FORBIDDEN"));
		mvc.perform(get("/api/admin/audit-log").cookie(cookies(user))).andExpect(status().isForbidden());
		mvc.perform(get("/api/admin/audit-log")).andExpect(status().isUnauthorized());

		mvc.perform(get("/api/admin/accounts").param("email", "LAN@").cookie(cookies(admin)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.totalItems").value(1))
			.andExpect(jsonPath("$.items[0].accountId").value(userId.toString()))
			.andExpect(jsonPath("$.items[0].email").doesNotExist());
		mvc.perform(get("/api/admin/accounts").param("email", "la").cookie(cookies(admin)))
			.andExpect(jsonPath("$.totalItems").value(0));
		mvc.perform(get("/api/admin/accounts/" + userId).cookie(cookies(admin)))
			.andExpect(jsonPath("$.email").value("lan@example.org"))
			.andExpect(jsonPath("$.ageConfirmedOn").doesNotExist());
	}

	@Test
	@Covers({ "FR-ACC-016", "FR-ACC-017", "FR-ACC-018", "FR-ADM-040", "FR-ADM-042", "FR-NOTIF-014" })
	void aGrantedRoleShowsAtOnceIsAuditedAndNotified() throws Exception {
		mvc.perform(admin(put("/api/admin/accounts/" + userId + "/roles/moderator"))).andExpect(status().isNoContent());
		mvc.perform(admin(put("/api/admin/accounts/" + userId + "/roles/moderator"))).andExpect(status().isNoContent());

		mvc.perform(get("/api/auth/session").cookie(cookies(user))).andExpect(jsonPath("$.roles[0]").value("moderator"));
		assertThat(auditEntries(userId, "role_grant")).as("granting twice changes nothing").isOne();
		mvc.perform(get("/api/admin/audit-log").cookie(cookies(admin)))
			.andExpect(jsonPath("$.items[0].action").value("role_grant"))
			.andExpect(jsonPath("$.items[0].actorRef").value(adminId.toString()))
			.andExpect(jsonPath("$.items[0].actorRole").value("administrator"))
			.andExpect(jsonPath("$.items[0].itemRef").value(userId.toString()))
			.andExpect(content().string(Matchers.not(Matchers.containsString("@example.org"))));
		assertThat(EmailTestSupport.caught()).extracting(EmailTestSupport.Caught::subject)
			.containsExactly("A staff role was granted to you");
		mvc.perform(get("/api/me/notifications").cookie(cookies(user)))
			.andExpect(jsonPath("$.items[0].eventType").value("role_granted"));
		mvc.perform(admin(put("/api/admin/accounts/" + userId + "/roles/superuser"))).andExpect(status().isNotFound());
	}

	@Test
	@Covers({ "FR-ACC-017", "NFR-019" })
	void aRemovedRoleEndsTheSessionsAtOnce() throws Exception {
		jdbc.sql("INSERT INTO role_grant (account_id, role) VALUES (:id, 'editor')").param("id", userId).update();
		mvc.perform(admin(delete("/api/admin/accounts/" + userId + "/roles/editor"))).andExpect(status().isNoContent());

		mvc.perform(get("/api/auth/session").cookie(cookies(user))).andExpect(status().isUnauthorized());
		assertThat(auditEntries(userId, "role_removal")).isOne();
		mvc.perform(get("/api/admin/audit-log").param("action", "role_removal").cookie(cookies(admin)))
			.andExpect(jsonPath("$.items[0].itemRef").value(userId.toString()));
	}

	@Test
	@Covers({ "FR-ACC-020", "FR-ACC-033" })
	void theLastAdministratorKeepsTheRole() throws Exception {
		mvc.perform(admin(delete("/api/admin/accounts/" + adminId + "/roles/administrator")))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("LAST_ADMINISTRATOR"));
		mvc.perform(admin(delete("/api/me/roles/administrator"))).andExpect(status().isConflict());
		mvc.perform(admin(post("/api/admin/accounts/" + adminId + "/deletion")).content("{\"reasonCategory\":\"other\"}"))
			.andExpect(status().isConflict());
		mvc.perform(admin(post("/api/admin/accounts/" + adminId + "/suspension")).content("{\"reason\":\"Test\"}"))
			.andExpect(status().isBadRequest());
	}

	@Test
	@Covers("FR-ACC-033")
	void aStaffMemberGivesUpTheirRoleAndKeepsThisSession() throws Exception {
		jdbc.sql("INSERT INTO role_grant (account_id, role) VALUES (:id, 'moderator')").param("id", userId).update();
		MvcResult other = signIn("lan@example.org");
		MvcResult gaveUp = mvc.perform(delete("/api/me/roles/moderator").with(csrf()).cookie(cookies(user)))
			.andExpect(status().isNoContent())
			.andReturn();

		mvc.perform(get("/api/auth/session").cookie(cookies(other))).andExpect(status().isUnauthorized());
		mvc.perform(get("/api/auth/session").cookie(cookies(gaveUp)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.roles").isEmpty());
		mvc.perform(get("/api/admin/audit-log").cookie(cookies(admin)))
			.andExpect(jsonPath("$.items[0].actorRef").value(userId.toString()))
			.andExpect(jsonPath("$.items[0].actorRole").value("moderator"));
	}

	@Test
	@Covers({ "FR-ACC-030", "FR-ADM-023", "FR-NOTIF-014" })
	void aSuspendedAccountIsSignedOutGetsOnlySecurityEmailsAndCanBeReinstated() throws Exception {
		mvc.perform(admin(post("/api/admin/accounts/" + userId + "/suspension")).content("{\"reason\":\" \"}"))
			.andExpect(status().isBadRequest())
			.andExpect(jsonPath("$.errors[0].code").value("LENGTH_OUT_OF_RANGE"));
		mvc.perform(admin(post("/api/admin/accounts/" + userId + "/suspension"))
			.content("{\"reason\":\"Off-topic reports, repeated\"}")).andExpect(status().isNoContent());

		mvc.perform(get("/api/auth/session").cookie(cookies(user))).andExpect(status().isUnauthorized());
		mvc.perform(postJson("/api/auth/session", signInBody("lan@example.org", PASSWORD, false)))
			.andExpect(status().isForbidden())
			.andExpect(jsonPath("$.suspensionReason").value("Off-topic reports, repeated"));
		transaction.executeWithoutResult((status) -> emails.queue(new OutgoingEmail("lan@example.org", userId,
				EmailKind.WORKFLOW, EmailGroup.REVIEW, "review_rejected", "Rejected", "A review outcome.", null)));
		assertThat(EmailTestSupport.caught()).extracting(EmailTestSupport.Caught::subject)
			.containsExactly("Your account was suspended");

		mvc.perform(admin(delete("/api/admin/accounts/" + userId + "/suspension"))).andExpect(status().isNoContent());
		signIn("lan@example.org");
		mvc.perform(get("/api/admin/audit-log").cookie(cookies(admin)))
			.andExpect(jsonPath("$.items[0].action").value("reinstatement"))
			.andExpect(jsonPath("$.items[1].action").value("suspension"));
	}

	@Test
	@Covers({ "FR-ACC-030", "FR-ADM-023", "FR-ADM-042" })
	void anAdministratorDeletesAnAccountWithAReasonCategory() throws Exception {
		mvc.perform(admin(post("/api/admin/accounts/" + userId + "/deletion")).content("{\"reasonCategory\":\"because\"}"))
			.andExpect(status().isBadRequest());
		mvc.perform(admin(post("/api/admin/accounts/" + userId + "/deletion")).content("{\"reasonCategory\":\"rule_breach\"}"))
			.andExpect(status().isNoContent());

		assertThat(jdbc.sql("SELECT count(*) FROM account WHERE id = :id").param("id", userId).query(Integer.class).single())
			.isZero();
		mvc.perform(get("/api/admin/audit-log").cookie(cookies(admin)))
			.andExpect(jsonPath("$.items[0].action").value("account_deletion"))
			.andExpect(jsonPath("$.items[0].itemRef").value(userId.toString()))
			.andExpect(jsonPath("$.items[0].deletionReason").value("rule_breach"));
	}

	@Test
	@Covers({ "FR-ACC-036", "FR-ACC-032", "NFR-026" })
	void aTestAccountSetsItsOwnPasswordFromTheLink() throws Exception {
		mvc.perform(admin(post("/api/admin/test-accounts")).content("{\"email\":\"tester@example.org\",\"displayName\":\"Tester\"}"))
			.andExpect(status().isCreated())
			.andExpect(jsonPath("$.isTestAccount").value(true))
			.andExpect(jsonPath("$.state").value("unverified"));
		mvc.perform(admin(post("/api/admin/test-accounts")).content("{\"email\":\"TESTER@example.org\",\"displayName\":\"Again\"}"))
			.andExpect(status().isConflict())
			.andExpect(jsonPath("$.code").value("EMAIL_IN_USE"));

		String token = tokenIn(EmailTestSupport.caught().get(0).text());
		mvc.perform(postJson("/api/password-resets/confirm", "{\"token\":\"" + token + "\",\"newPassword\":\"" + PASSWORD + "\"}"))
			.andExpect(status().isNoContent());
		mvc.perform(postJson("/api/auth/session", signInBody("tester@example.org", PASSWORD, false)))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.isTestAccount").value(true));
	}

	@Test
	@Covers("FR-ADM-041")
	void nobodyCanChangeOrDeleteTheAuditLog() throws Exception {
		mvc.perform(admin(put("/api/admin/accounts/" + userId + "/roles/operator"))).andExpect(status().isNoContent());
		assertThatThrownBy(() -> jdbc.sql("UPDATE audit_log_entry SET action = 'export'").update())
			.hasMessageContaining("audit log entries cannot be changed or deleted");
		assertThatThrownBy(() -> jdbc.sql("DELETE FROM audit_log_entry").update())
			.hasMessageContaining("audit log entries cannot be changed or deleted");
	}

	private int auditEntries(UUID item, String action) {
		return jdbc.sql("SELECT count(*) FROM audit_log_entry WHERE item_ref = :item AND action = :action")
			.param("item", item)
			.param("action", action)
			.query(Integer.class)
			.single();
	}

	private MvcResult signIn(String email) throws Exception {
		return mvc.perform(postJson("/api/auth/session", signInBody(email, PASSWORD, false)))
			.andExpect(status().isOk())
			.andReturn();
	}

	private MockHttpServletRequestBuilder admin(MockHttpServletRequestBuilder request) {
		return request.with(csrf()).cookie(cookies(admin)).contentType(MediaType.APPLICATION_JSON);
	}
}
