package org.airconnecthanoi.accounts.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Password rules of NFR-017: 8 to 128 characters (P-A1), no composition rules,
 * common and breached passwords refused, Argon2id with 19 MiB, t = 2, p = 1.
 */
@Configuration
public class PasswordPolicy {

	public static final int MIN_LENGTH = 8;

	public static final int MAX_LENGTH = 128;

	private final Set<String> common = load("passwords/common-passwords.txt");

	/** Argon2id: salt 16 bytes, hash 32 bytes, parallelism 1, memory 19 MiB, 2 iterations. */
	@Bean
	PasswordEncoder passwordEncoder() {
		return new Argon2PasswordEncoder(16, 32, 1, 19 * 1024, 2);
	}

	/** The code of the first rule the password breaks, or {@code null} when it is acceptable. */
	public ProblemCode check(String password) {
		if (password == null) {
			return ProblemCode.PASSWORD_TOO_SHORT;
		}
		long length = password.codePoints().count();
		if (length < MIN_LENGTH) {
			return ProblemCode.PASSWORD_TOO_SHORT;
		}
		if (length > MAX_LENGTH) {
			return ProblemCode.PASSWORD_TOO_LONG;
		}
		return common.contains(password.toLowerCase(Locale.ROOT)) ? ProblemCode.PASSWORD_TOO_COMMON : null;
	}

	private static Set<String> load(String path) {
		Set<String> passwords = new HashSet<>();
		try (BufferedReader reader = new BufferedReader(
				new InputStreamReader(new ClassPathResource(path).getInputStream(), StandardCharsets.UTF_8))) {
			reader.lines().filter((line) -> !line.startsWith("#") && !line.isEmpty()).forEach(passwords::add);
		}
		catch (IOException ex) {
			throw new UncheckedIOException(ex);
		}
		return Set.copyOf(passwords);
	}
}
