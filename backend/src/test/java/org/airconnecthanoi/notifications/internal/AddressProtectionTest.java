package org.airconnecthanoi.notifications.internal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalStateException;

import org.airconnecthanoi.Covers;
import org.junit.jupiter.api.Test;

class AddressProtectionTest {

	@Test
	@Covers("NFR-028")
	void hashIgnoresLetterCaseAndDependsOnTheKey() {
		AddressProtection protection = new AddressProtection("key-one");
		assertThat(protection.hash("An.Nguyen@Example.org")).isEqualTo(protection.hash("an.nguyen@example.org"))
			.hasSize(64)
			.doesNotContain("example");
		assertThat(new AddressProtection("key-two").hash("an.nguyen@example.org"))
			.isNotEqualTo(protection.hash("an.nguyen@example.org"));
	}

	@Test
	void masksTheAddress() {
		assertThat(AddressProtection.mask("nguyen.an@example.org")).isEqualTo("ng•••@ex•••.org");
		assertThat(AddressProtection.mask("a@b.vn")).isEqualTo("a•••@b•••.vn");
	}

	@Test
	void refusesToStartWithoutKey() {
		assertThatIllegalStateException().isThrownBy(() -> new AddressProtection(" "));
	}
}
