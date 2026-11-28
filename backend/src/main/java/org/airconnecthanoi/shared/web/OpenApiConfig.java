package org.airconnecthanoi.shared.web;

import java.util.List;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Description of the API contract committed as {@code backend/openapi.json} (ADR 0002). */
@Configuration
public class OpenApiConfig {

	@Bean
	OpenAPI airConnectOpenApi() {
		// The API is served on the same origin as the application (ADR 0003): a relative server URL.
		return new OpenAPI().info(new Info().title("AirConnect Hanoi API").version("1"))
			.servers(List.of(new Server().url("/")));
	}
}
