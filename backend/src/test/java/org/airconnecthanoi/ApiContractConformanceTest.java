package org.airconnecthanoi;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;
import org.yaml.snakeyaml.Yaml;

/**
 * The API built so far matches the approved contracts (D-4 for P1, DEC-201 for P2:
 * {@code docs/api/p1.openapi.yaml}, {@code docs/api/p2.openapi.yaml}; test plan §1
 * "Contract"): for every operation the code has, the same path, method,
 * parameters, answer codes, and the same fields and required fields of the
 * request and success bodies. The code has no {@code /api} operation outside a contract.
 */
class ApiContractConformanceTest {

	private static final List<Path> CONTRACTS = List.of(Path.of("../docs/api/p1.openapi.yaml"),
			Path.of("../docs/api/p2.openapi.yaml"));

	private static final Path GENERATED = Path.of("openapi.json");

	/** Operations built before the P1 contract existed (R-01). */
	private static final Set<String> OUTSIDE_P1 = Set.of("GET /api/version");

	@Test
	void implementedOperationsMatchTheContract() throws Exception {
		List<Map<String, Object>> contracts = new ArrayList<>();
		for (Path path : CONTRACTS) {
			contracts.add(load(path));
		}
		Map<String, Object> generated = load(GENERATED);
		List<String> checked = new ArrayList<>();

		for (Map.Entry<String, Object> path : map(generated.get("paths")).entrySet()) {
			for (Map.Entry<String, Object> operation : map(path.getValue()).entrySet()) {
				String name = operation.getKey().toUpperCase() + " " + path.getKey();
				if (OUTSIDE_P1.contains(name)) {
					continue;
				}
				Map<String, Object> contract = null;
				Map<String, Object> expected = null;
				for (Map<String, Object> candidate : contracts) {
					Map<String, Object> paths = map(candidate.get("paths"));
					if (paths.containsKey(path.getKey()) && map(paths.get(path.getKey())).containsKey(operation.getKey())) {
						contract = candidate;
						expected = map(map(paths.get(path.getKey())).get(operation.getKey()));
					}
				}
				assertThat(expected).as("%s is not in an approved contract", name).isNotNull();
				Map<String, Object> actual = map(operation.getValue());

				assertThat(actual.get("operationId")).as(name + " operationId").isEqualTo(expected.get("operationId"));
				assertThat(parameters(actual, generated)).as(name + " parameters")
					.isEqualTo(parameters(expected, contract));
				assertThat(map(actual.get("responses")).keySet()).as(name + " answer codes")
					.containsExactlyInAnyOrderElementsOf(map(expected.get("responses")).keySet());
				assertThat(fields(requestSchema(actual, generated), generated)).as(name + " request fields")
					.isEqualTo(fields(requestSchema(expected, contract), contract));
				assertThat(fields(successSchema(actual, generated), generated)).as(name + " answer fields")
					.isEqualTo(fields(successSchema(expected, contract), contract));
				checked.add(name);
			}
		}
		assertThat(checked).as("operations compared with the contract").isNotEmpty();
	}

	private static Set<String> parameters(Map<String, Object> operation, Map<String, Object> document) {
		Set<String> names = new TreeSet<>();
		for (Object parameter : list(operation.get("parameters"))) {
			Map<String, Object> resolved = resolve(map(parameter), document);
			// A parameter without "required" is optional, as OpenAPI says.
			names.add(resolved.get("in") + ":" + resolved.get("name") + ":required="
					+ Boolean.TRUE.equals(resolved.get("required")));
		}
		return names;
	}

	private static Map<String, Object> requestSchema(Map<String, Object> operation, Map<String, Object> document) {
		Object body = operation.get("requestBody");
		return body == null ? null : jsonSchema(resolve(map(body), document), document);
	}

	private static Map<String, Object> successSchema(Map<String, Object> operation, Map<String, Object> document) {
		for (Map.Entry<String, Object> response : map(operation.get("responses")).entrySet()) {
			if (response.getKey().startsWith("2")) {
				return jsonSchema(resolve(map(response.getValue()), document), document);
			}
		}
		return null;
	}

	private static Map<String, Object> jsonSchema(Map<String, Object> holder, Map<String, Object> document) {
		Map<String, Object> content = map(holder.get("content"));
		if (content == null) {
			return null;
		}
		Map<String, Object> media = map(content.containsKey("application/json") ? content.get("application/json")
				: content.get("*/*"));
		return media == null ? null : resolve(map(media.get("schema")), document);
	}

	/** Field names, each marked "*" when required; the parts of an {@code allOf} are merged. */
	private static Set<String> fields(Map<String, Object> schema, Map<String, Object> document) {
		if (schema == null) {
			return Set.of();
		}
		Set<String> required = new TreeSet<>();
		Set<String> names = new TreeSet<>();
		collect(schema, document, required, names);
		Set<String> fields = new TreeSet<>();
		for (String name : names) {
			fields.add(required.contains(name) ? name + "*" : name);
		}
		return fields;
	}

	private static void collect(Map<String, Object> schema, Map<String, Object> document, Set<String> required,
			Set<String> names) {
		for (Object part : list(schema.get("allOf"))) {
			collect(resolve(map(part), document), document, required, names);
		}
		for (Object name : list(schema.get("required"))) {
			required.add((String) name);
		}
		Map<String, Object> properties = map(schema.get("properties"));
		if (properties != null) {
			names.addAll(properties.keySet());
		}
	}

	private static Map<String, Object> resolve(Map<String, Object> node, Map<String, Object> document) {
		while (node != null && node.get("$ref") instanceof String ref) {
			Map<String, Object> target = document;
			for (String part : ref.substring(2).split("/")) {
				target = map(target.get(part));
			}
			node = target;
		}
		return node;
	}

	private static Map<String, Object> load(Path path) throws Exception {
		try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
			return new Yaml().load(reader); // JSON is valid YAML
		}
	}

	@SuppressWarnings("unchecked")
	private static Map<String, Object> map(Object value) {
		return (Map<String, Object>) value;
	}

	private static List<?> list(Object value) {
		return value == null ? List.of() : (List<?>) value;
	}
}
