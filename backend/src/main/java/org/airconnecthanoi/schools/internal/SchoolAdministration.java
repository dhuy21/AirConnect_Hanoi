package org.airconnecthanoi.schools.internal;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

import org.airconnecthanoi.shared.audit.AuditLog;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/**
 * School records kept by administrators (UF-29; FR-SCH-014, FR-ADM-027). Every
 * change is an audit entry {@code school_record_change} (P-B6). A school's own
 * email and phone are never passed to the email component (FR-NOTIF-044).
 */
@Service
class SchoolAdministration {

	private final SchoolStore store;

	private final AuditLog auditLog;

	private final TransactionTemplate transaction;

	private final Clock clock;

	SchoolAdministration(SchoolStore store, AuditLog auditLog, TransactionTemplate transaction, Clock clock) {
		this.store = store;
		this.auditLog = auditLog;
		this.transaction = transaction;
		this.clock = clock;
	}

	SchoolStore.School get(UUID id) {
		return store.find(id).orElseThrow(SchoolAdministration::notFound);
	}

	SchoolStore.School create(UUID admin, SchoolValidation.Raw raw) {
		SchoolStore.Fields fields = valid(raw);
		UUID id = saveRefusingDuplicates(() -> transaction.execute((status) -> {
			checkDuplicate(fields, null);
			UUID created = store.insert(fields, clock.instant());
			auditLog.record(admin, "administrator", "school_record_change", "school", created, null, null);
			return created;
		}));
		return get(id);
	}

	SchoolStore.School update(UUID admin, UUID id, SchoolValidation.Raw raw) {
		SchoolStore.Fields fields = valid(raw);
		saveRefusingDuplicates(() -> transaction.execute((status) -> {
			get(id);
			checkDuplicate(fields, id);
			store.update(id, fields, clock.instant());
			auditLog.record(admin, "administrator", "school_record_change", "school", id, null, null);
			return id;
		}));
		return get(id);
	}

	/** Record level only: the effects on later modules come with their packages (FR-SCH-011, R-34). */
	void setActive(UUID admin, UUID id, boolean active) {
		transaction.executeWithoutResult((status) -> {
			get(id);
			Instant now = clock.instant();
			if (store.setActive(id, active, now)) {
				auditLog.record(admin, "administrator", "school_record_change", "school", id, null, null);
			}
		});
	}

	private SchoolStore.Fields valid(SchoolValidation.Raw raw) {
		SchoolValidation.Result result = SchoolValidation.check(raw, SchoolValidation.Names.API, store::wardExists);
		if (!result.errors().isEmpty()) {
			throw ApiException.invalid(result.errors());
		}
		return result.fields();
	}

	private void checkDuplicate(SchoolStore.Fields fields, UUID except) {
		if (store.duplicateOf(fields, except).isPresent()) {
			throw duplicate();
		}
	}

	private static UUID saveRefusingDuplicates(java.util.function.Supplier<UUID> save) {
		try {
			return save.get();
		}
		catch (DuplicateKeyException ex) {
			throw duplicate(); // the same school saved at the same moment
		}
	}

	private static ApiException duplicate() {
		return new ApiException(HttpStatus.CONFLICT, ProblemCode.SCHOOL_DUPLICATE);
	}

	private static ApiException notFound() {
		return new ApiException(HttpStatus.NOT_FOUND, ProblemCode.NOT_FOUND);
	}
}
