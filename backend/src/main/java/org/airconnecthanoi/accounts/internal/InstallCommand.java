package org.airconnecthanoi.accounts.internal;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Component;

/**
 * The installation command (NFR-026): creates the first administrator, prints
 * the one-time link and stops the application.
 * <pre>docker compose run --rm app --airconnect.install.first-admin=team@example.org</pre>
 */
@Component
@ConditionalOnProperty(name = "airconnect.install.first-admin")
class InstallCommand implements ApplicationRunner {

	private final FirstAdministrator firstAdministrator;

	private final ConfigurableApplicationContext context;

	private final String email;

	InstallCommand(FirstAdministrator firstAdministrator, ConfigurableApplicationContext context,
			@Value("${airconnect.install.first-admin}") String email) {
		this.firstAdministrator = firstAdministrator;
		this.context = context;
		this.email = email;
	}

	@Override
	public void run(ApplicationArguments arguments) {
		int exitCode = firstAdministrator.install(email).map((link) -> {
			System.out.println("First administrator created for " + email.strip() + ".");
			System.out.println("Open this one-time link within 48 hours to choose the password:");
			System.out.println(link);
			return 0;
		}).orElseGet(() -> {
			System.out.println("An administrator already exists: nothing was created.");
			return 1;
		});
		System.exit(SpringApplication.exit(context, () -> exitCode));
	}
}
