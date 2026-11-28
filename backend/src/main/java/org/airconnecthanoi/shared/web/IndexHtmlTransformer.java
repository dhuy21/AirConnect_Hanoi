package org.airconnecthanoi.shared.web;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.http.HttpServletRequest;

import org.airconnecthanoi.shared.DemonstratorMode;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.resource.ResourceTransformer;
import org.springframework.web.servlet.resource.ResourceTransformerChain;
import org.springframework.web.servlet.resource.TransformedResource;
import org.springframework.web.util.HtmlUtils;

/**
 * Fills the placeholders of {@code index.html} when it is served (ADR 0003): the
 * nonce Angular uses for its styles, and the link-preview (Open Graph) tags, which
 * carry the demonstrator label while demonstrator mode is on (NFR-058).
 */
@Component
public class IndexHtmlTransformer implements ResourceTransformer {

	static final String TITLE = "AirConnect Hanoi";

	static final String DESCRIPTION = "Hanoi schools working together to protect children from air pollution.";

	private final DemonstratorMode demonstratorMode;

	public IndexHtmlTransformer(DemonstratorMode demonstratorMode) {
		this.demonstratorMode = demonstratorMode;
	}

	@Override
	public Resource transform(HttpServletRequest request, Resource resource, ResourceTransformerChain chain)
			throws IOException {
		Resource transformed = chain.transform(request, resource);
		if (!"index.html".equals(transformed.getFilename())) {
			return transformed;
		}
		String title = demonstratorMode.isOn() ? TITLE + " — Demonstrator" : TITLE;
		String description = demonstratorMode.isOn() ? DemonstratorMode.LABEL + ". " + DESCRIPTION : DESCRIPTION;
		Object nonce = request.getAttribute(ResponseHeadersFilter.NONCE_ATTRIBUTE);

		String html = new String(transformed.getContentAsByteArray(), StandardCharsets.UTF_8)
			.replace("__OG_TITLE__", HtmlUtils.htmlEscape(title, "UTF-8"))
			.replace("__OG_DESCRIPTION__", HtmlUtils.htmlEscape(description, "UTF-8"))
			.replace("__CSP_NONCE__", nonce == null ? "" : nonce.toString());
		return new TransformedResource(transformed, html.getBytes(StandardCharsets.UTF_8));
	}
}
