package org.airconnecthanoi.accounts;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.http.Cookie;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

/** Accounts, cookies and requests shared by the session tests. */
final class SessionTestSupport {

	static final String PASSWORD = "chè đậu xanh ở Hàng Bạc";

	static final String ACCESS = "__Host-ACCESS";

	static final String REFRESH = "__Secure-REFRESH";

	private SessionTestSupport() {
	}

	static UUID account(JdbcClient jdbc, PasswordEncoder encoder, String email, String state, boolean testAccount) {
		return jdbc.sql("""
				INSERT INTO account (email, password_hash, display_name, age_confirmed_on, state, suspension_reason,
				  is_test_account)
				VALUES (:email, :hash, 'Nguyễn Văn An', :today, :state, :reason, :test) RETURNING id""")
			.param("email", email)
			.param("hash", encoder.encode(PASSWORD))
			.param("today", LocalDate.of(2026, 12, 7))
			.param("state", state)
			.param("reason", "suspended".equals(state) ? "Repeated off-topic posts" : null)
			.param("test", testAccount)
			.query(UUID.class)
			.single();
	}

	static String signInBody(String email, String password, boolean rememberMe) {
		return """
				{"email":"%s","password":"%s","rememberMe":%s}""".formatted(email, password, rememberMe);
	}

	/** The Set-Cookie header of this cookie in the answer. */
	static String setCookie(MvcResult result, String name) {
		return result.getResponse()
			.getHeaders("Set-Cookie")
			.stream()
			.filter((header) -> header.startsWith(name + "="))
			.findFirst()
			.orElseThrow(() -> new AssertionError("No Set-Cookie for " + name));
	}

	static String value(MvcResult result, String name) {
		String header = setCookie(result, name);
		return header.substring(name.length() + 1, header.indexOf(';'));
	}

	/** The cookies a browser holds after this answer. */
	static Cookie[] cookies(MvcResult result) {
		return List.of(ACCESS, REFRESH)
			.stream()
			.map((name) -> new Cookie(name, value(result, name)))
			.toArray(Cookie[]::new);
	}

	static MockHttpServletRequestBuilder refresh(String refreshToken) {
		return MockMvcRequestBuilders.post("/api/auth/session/refresh")
			.with(csrf())
			.cookie(new Cookie(REFRESH, refreshToken));
	}

	static void clean(JdbcClient jdbc) {
		for (String table : new String[] { "scheduled_job_run", "shedlock", "refresh_token", "role_grant" }) {
			jdbc.sql("DELETE FROM " + table).update();
		}
		RegistrationTestSupport.clean(jdbc);
	}
}
