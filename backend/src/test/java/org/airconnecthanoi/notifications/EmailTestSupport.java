package org.airconnecthanoi.notifications;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.airconnecthanoi.MutableClock;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.testcontainers.containers.GenericContainer;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

/** Mailpit catches the emails of the tests (test plan, rule T-6), and a clock the tests set. */
public final class EmailTestSupport {

	/** 2026-12-07 10:00 in Hanoi. */
	public static final Instant START = Instant.parse("2026-12-07T03:00:00Z");

	static final GenericContainer<?> MAILPIT = new GenericContainer<>("axllent/mailpit:v1.34.1").withExposedPorts(1025,
			8025);

	static {
		MAILPIT.start();
	}

	private static final HttpClient HTTP = HttpClient.newHttpClient();

	private static final JsonMapper JSON = JsonMapper.builder().build();

	/** A caught email. */
	public record Caught(String fromName, String fromAddress, String to, String subject, String text,
			Map<String, String> headers) {
	}

	@TestConfiguration(proxyBeanMethods = false)
	public static class Clock {

		@Bean
		@Primary
		MutableClock testClock() {
			return new MutableClock(START);
		}
	}

	private EmailTestSupport() {
	}

	public static void mailProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.mail.host", MAILPIT::getHost);
		registry.add("spring.mail.port", () -> MAILPIT.getMappedPort(1025));
	}

	public static void clearMailbox() throws Exception {
		HTTP.send(HttpRequest.newBuilder(api("/api/v1/messages")).DELETE().build(), HttpResponse.BodyHandlers.ofString());
	}

	public static List<Caught> caught() throws Exception {
		JsonNode list = get("/api/v1/messages");
		List<Caught> result = new ArrayList<>();
		for (JsonNode message : list.get("messages")) {
			String id = message.get("ID").asString();
			JsonNode full = get("/api/v1/message/" + id);
			Map<String, String> headers = new TreeMap<>();
			get("/api/v1/message/" + id + "/headers").properties()
				.forEach((header) -> headers.put(header.getKey(), header.getValue().get(0).asString()));
			result.add(new Caught(full.get("From").get("Name").asString(), full.get("From").get("Address").asString(),
					full.get("To").get(0).get("Address").asString(), full.get("Subject").asString(),
					full.get("Text").asString(), headers));
		}
		return result;
	}

	private static JsonNode get(String path) throws Exception {
		String body = HTTP.send(HttpRequest.newBuilder(api(path)).GET().build(), HttpResponse.BodyHandlers.ofString())
			.body();
		return JSON.readTree(body);
	}

	private static URI api(String path) {
		return URI.create("http://" + MAILPIT.getHost() + ":" + MAILPIT.getMappedPort(8025) + path);
	}
}
