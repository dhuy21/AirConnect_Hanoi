package org.airconnecthanoi.shared.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.user;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.airconnecthanoi.TestcontainersConfiguration;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

/** Security headers and the single error format (NFR-025). */
@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class SecurityHeadersTest {

	@Autowired
	MockMvc mvc;

	@Test
	void pagesCarryTheSecurityHeaders() throws Exception {
		mvc.perform(get("/").secure(true))
			.andExpect(status().isOk())
			.andExpect(header().string("X-Frame-Options", "DENY"))
			.andExpect(header().string("X-Content-Type-Options", "nosniff"))
			.andExpect(header().string("Strict-Transport-Security", "max-age=31536000 ; includeSubDomains"))
			.andExpect(header().string("Referrer-Policy", "strict-origin-when-cross-origin"));
	}

	@Test
	void contentSecurityPolicyAllowsOnlyOwnOriginAndMapTiles() throws Exception {
		String csp = mvc.perform(get("/api/version")).andReturn().getResponse().getHeader("Content-Security-Policy");
		assertThat(csp).contains("default-src 'self'", "script-src 'self'", "frame-ancestors 'none'",
				"img-src 'self' data: https://tile.openstreetmap.org");
		assertThat(csp).doesNotContain("unsafe-inline", "unsafe-eval");
	}

	@Test
	void indexNonceMatchesTheContentSecurityPolicyAndChangesPerRequest() throws Exception {
		String first = nonceInPage(mvc.perform(get("/some/route")).andReturn());
		String second = nonceInPage(mvc.perform(get("/some/route")).andReturn());
		assertThat(first).isNotBlank().isNotEqualTo(second);
	}

	@Test
	void apiErrorsUseProblemDetails() throws Exception {
		mvc.perform(get("/api/does-not-exist").with(user("signed-in")))
			.andExpect(status().isNotFound())
			.andExpect(content().contentTypeCompatibleWith("application/problem+json"));
		mvc.perform(get("/api/does-not-exist"))
			.andExpect(status().isUnauthorized())
			.andExpect(content().contentTypeCompatibleWith("application/problem+json"));
	}

	private static String nonceInPage(MvcResult result) throws Exception {
		String html = result.getResponse().getContentAsString();
		Matcher matcher = Pattern.compile("ngCspNonce=\"([^\"]+)\"").matcher(html);
		assertThat(matcher.find()).as("nonce in index.html").isTrue();
		String nonce = matcher.group(1);
		assertThat(result.getResponse().getHeader("Content-Security-Policy")).contains("'nonce-" + nonce + "'");
		return nonce;
	}
}
