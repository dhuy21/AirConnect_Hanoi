package org.airconnecthanoi.shared.web;

import java.io.IOException;
import java.time.Duration;
import java.util.regex.Pattern;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

/**
 * Serves the Angular application from the same origin as the API (ADR 0003).
 * A path that is not under {@code /api/} and is not a static file returns
 * {@code index.html}, so Angular routes survive a reload.
 */
@Configuration
public class SpaWebConfig implements WebMvcConfigurer {

	private final IndexHtmlTransformer indexHtmlTransformer;

	public SpaWebConfig(IndexHtmlTransformer indexHtmlTransformer) {
		this.indexHtmlTransformer = indexHtmlTransformer;
	}

	private static final String STATIC = "classpath:/static/";

	/** Angular build output names hashed files like {@code main-AB12CD34.js}. */
	private static final Pattern HASHED = Pattern.compile(".*-[A-Z0-9]{8,}\\.[a-z0-9]+$");

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/**")
			.addResourceLocations(STATIC)
			.resourceChain(false) // no caching: index.html is filled per request
			.addResolver(new PathResourceResolver() {
				@Override
				protected Resource getResource(String resourcePath, Resource location) throws IOException {
					Resource requested = location.createRelative(resourcePath);
					if (requested.exists() && requested.isReadable()) {
						return requested;
					}
					if (resourcePath.startsWith("api/") || resourcePath.equals("api")) {
						return null;
					}
					Resource index = new ClassPathResource("static/index.html");
					return index.exists() ? index : null;
				}
			})
			.addTransformer(indexHtmlTransformer);
	}

	/** Long cache for hashed assets; {@code index.html} and other files are revalidated. */
	@Bean
	OncePerRequestFilter spaCacheHeaders() {
		return new OncePerRequestFilter() {
			@Override
			protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
					FilterChain chain) throws ServletException, IOException {
				String path = request.getRequestURI();
				if (!path.startsWith("/api/") && !path.startsWith("/actuator/")) {
					CacheControl cache = HASHED.matcher(path).matches()
							? CacheControl.maxAge(Duration.ofDays(365)).cachePublic().immutable()
							: CacheControl.noCache();
					response.setHeader("Cache-Control", cache.getHeaderValue());
				}
				chain.doFilter(request, response);
			}
		};
	}
}
