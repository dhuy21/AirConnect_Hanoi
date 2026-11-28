package org.airconnecthanoi;

import org.springframework.boot.SpringApplication;

/** Runs the application locally with a throw-away PostgreSQL: {@code ./mvnw spring-boot:test-run}. */
public class TestAirConnectHanoiApplication {

	public static void main(String[] args) {
		SpringApplication.from(AirConnectHanoiApplication::main)
			.with(TestcontainersConfiguration.class)
			.run(args);
	}
}
