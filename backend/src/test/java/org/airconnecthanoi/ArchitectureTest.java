package org.airconnecthanoi;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import java.util.List;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import jakarta.persistence.Entity;
import org.junit.jupiter.api.Test;
import org.springframework.data.repository.Repository;

/** Module boundaries of the modular monolith (ADR 0002). */
class ArchitectureTest {

	private static final String ROOT = "org.airconnecthanoi";

	private static final List<String> MODULES = List.of("accounts", "schools", "submissions", "airquality",
			"handbook", "feedback", "dashboard", "help", "notifications", "staff");

	private static final JavaClasses CLASSES = new ClassFileImporter()
		.withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
		.importPackages(ROOT);

	@Test
	void noModuleReachesIntoAnotherModulesInternals() {
		for (String module : MODULES) {
			noClasses().that().resideOutsideOfPackage(ROOT + "." + module + "..")
				.should().dependOnClassesThat().resideInAPackage(ROOT + "." + module + ".internal..")
				.because("a module uses another module only through its public classes (ADR 0002)")
				.check(CLASSES);
		}
	}

	@Test
	void entitiesAndRepositoriesAreInternal() {
		classes().that().areAnnotatedWith(Entity.class)
			.should().resideInAPackage("..internal..")
			.check(CLASSES);
		classes().that().areAssignableTo(Repository.class)
			.should().resideInAPackage("..internal..")
			.check(CLASSES);
	}

	@Test
	void sharedDependsOnNoModule() {
		for (String module : MODULES) {
			noClasses().that().resideInAPackage(ROOT + ".shared..")
				.should().dependOnClassesThat().resideInAPackage(ROOT + "." + module + "..")
				.check(CLASSES);
		}
	}
}
