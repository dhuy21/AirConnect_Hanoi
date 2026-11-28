package org.airconnecthanoi.shared.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Smallest API endpoint: proves the contract chain backend → openapi.json → Angular client. */
@RestController
@RequestMapping("/api/version")
public class VersionController {

	private final String version;

	public VersionController(@Value("${airconnect.version}") String version) {
		this.version = version;
	}

	@GetMapping(produces = "application/json")
	public VersionResponse version() {
		return new VersionResponse("AirConnect Hanoi", version, "probe");
	}

	public record VersionResponse(String name, String version, String probe) {
	}
}
