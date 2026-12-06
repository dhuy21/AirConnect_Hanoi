package org.airconnecthanoi.accounts;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.http.MediaType;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

/** Requests and clean-up shared by the registration tests. */
final class RegistrationTestSupport {

	static final String VERSION = "2026-12-draft-1";

	private static final AtomicInteger ADDRESSES = new AtomicInteger();

	private static final Pattern TOKEN = Pattern.compile("#token=([A-Za-z0-9_-]+)");

	private RegistrationTestSupport() {
	}

	/** A POST with the CSRF header, from its own network address unless one is given. */
	static MockHttpServletRequestBuilder postJson(String path, String json) {
		return postJson(path, json, "198.51.100." + (ADDRESSES.incrementAndGet() % 250));
	}

	static MockHttpServletRequestBuilder postJson(String path, String json, String remoteAddress) {
		return post(path).with(csrf()).with((request) -> {
			request.setRemoteAddr(remoteAddress);
			return request;
		}).contentType(MediaType.APPLICATION_JSON).content(json);
	}

	static String registration(String email, String password, String displayName, String dateOfBirth) {
		return """
				{"email":"%s","password":"%s","displayName":"%s","dateOfBirth":"%s",
				 "privacyNoticeVersion":"%s","privacyNoticeAccepted":true}"""
			.formatted(email, password, displayName, dateOfBirth, VERSION);
	}

	static String tokenIn(String emailText) {
		Matcher matcher = TOKEN.matcher(emailText);
		if (!matcher.find()) {
			throw new AssertionError("No link in: " + emailText);
		}
		return matcher.group(1);
	}

	static void clean(JdbcClient jdbc) {
		for (String table : new String[] { "email_outbox", "email_send_log", "consent_record", "email_link_token",
				"email_settings", "account" }) {
			jdbc.sql("DELETE FROM " + table).update();
		}
	}
}
