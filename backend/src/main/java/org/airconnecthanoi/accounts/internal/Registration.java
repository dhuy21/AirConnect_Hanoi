package org.airconnecthanoi.accounts.internal;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

import org.airconnecthanoi.notifications.EmailKind;
import org.airconnecthanoi.notifications.Emails;
import org.airconnecthanoi.notifications.OutgoingEmail;
import org.airconnecthanoi.shared.DemonstratorMode;
import org.airconnecthanoi.shared.web.problem.ApiException;
import org.airconnecthanoi.shared.web.problem.FieldError;
import org.airconnecthanoi.shared.web.problem.ProblemCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

/** Registration and email verification (UF-07; API contract §3). */
@Service
public class Registration {

	public static final int MINIMUM_AGE = 16;

	public static final int DISPLAY_NAME_MAX_LENGTH = 50;

	static final Duration LINK_LIFETIME = Duration.ofHours(48);

	static final int RESENDS_PER_HOUR = 3;

	private static final ZoneId HANOI = ZoneId.of("Asia/Ho_Chi_Minh");

	private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

	private final AccountStore store;

	private final PasswordPolicy passwordPolicy;

	private final PasswordEncoder passwordEncoder;

	private final Emails emails;

	private final DemonstratorMode demonstratorMode;

	private final TransactionTemplate transaction;

	private final Clock clock;

	private final String privacyNoticeVersion;

	private final String verificationUrl;

	public Registration(AccountStore store, PasswordPolicy passwordPolicy, PasswordEncoder passwordEncoder,
			Emails emails, DemonstratorMode demonstratorMode, TransactionTemplate transaction, Clock clock,
			@Value("${airconnect.privacy-notice.version}") String privacyNoticeVersion,
			@Value("${airconnect.public-url}") String publicUrl) {
		this.store = store;
		this.passwordPolicy = passwordPolicy;
		this.passwordEncoder = passwordEncoder;
		this.emails = emails;
		this.demonstratorMode = demonstratorMode;
		this.transaction = transaction;
		this.clock = clock;
		this.privacyNoticeVersion = privacyNoticeVersion;
		// The token follows '#': browsers never send it to a server, so it stays out of every log.
		this.verificationUrl = publicUrl.replaceAll("/+$", "") + "/email-verification#token=";
	}

	public String privacyNoticeVersion() {
		return privacyNoticeVersion;
	}

	/**
	 * Creates an unverified account and sends its verification link. When the
	 * address already has an account nothing happens, and the caller answers the
	 * same way (A-7, UF-07 E3). The date of birth is checked and never stored (FR-ACC-005).
	 */
	public void register(RegistrationController.RegistrationRequest request) {
		LocalDate today = LocalDate.now(clock.withZone(HANOI));
		List<FieldError> errors = new ArrayList<>();
		String email = request.email() == null ? null : request.email().strip();
		if (email == null || email.length() > 254 || !EMAIL.matcher(email).matches()) {
			errors.add(new FieldError("email", ProblemCode.EMAIL_INVALID));
		}
		ProblemCode password = passwordPolicy.check(request.password());
		if (password != null) {
			errors.add(new FieldError("password", password));
		}
		String displayName = request.displayName() == null ? "" : request.displayName().strip();
		long nameLength = displayName.codePoints().count();
		if (nameLength < 1 || nameLength > DISPLAY_NAME_MAX_LENGTH) {
			errors.add(new FieldError("displayName", ProblemCode.LENGTH_OUT_OF_RANGE));
		}
		if (request.dateOfBirth() == null) {
			errors.add(new FieldError("dateOfBirth", ProblemCode.VALIDATION_FAILED));
		}
		else if (request.dateOfBirth().plusYears(MINIMUM_AGE).isAfter(today)) {
			errors.add(new FieldError("dateOfBirth", ProblemCode.UNDER_16));
		}
		if (!Boolean.TRUE.equals(request.privacyNoticeAccepted())) {
			errors.add(new FieldError("privacyNoticeAccepted", ProblemCode.PRIVACY_NOTICE_NOT_ACCEPTED));
		}
		if (!privacyNoticeVersion.equals(request.privacyNoticeVersion())) {
			errors.add(new FieldError("privacyNoticeVersion", ProblemCode.PRIVACY_NOTICE_OUTDATED));
		}
		if (!errors.isEmpty()) {
			throw ApiException.invalid(errors);
		}
		if (demonstratorMode.isOn() && !demonstratorMode.isAllowListed(email)) {
			throw new ApiException(HttpStatus.FORBIDDEN, ProblemCode.DEMONSTRATOR_FORMS_LIMITED);
		}
		// Hashed in every case, so that the answer takes as long whether or not the address has an account.
		String passwordHash = passwordEncoder.encode(request.password());
		Instant now = clock.instant();
		try {
			transaction.executeWithoutResult((status) -> {
				if (store.emailTaken(email)) {
					return;
				}
				UUID id = store.createUnverified(email, passwordHash, displayName, today, demonstratorMode.isOn(),
						now);
				store.recordPrivacyNoticeConsent(id, email, privacyNoticeVersion, now);
				sendVerificationLink(id, email, now);
			});
		}
		catch (DuplicateKeyException ex) {
			// The same address registered at the same moment: the neutral answer stands.
		}
	}

	/** "Send a new link": at most 3 an hour per account; silent in every other case (P-A2). */
	public void resend(String email) {
		if (email == null || !EMAIL.matcher(email.strip()).matches()) {
			throw ApiException.invalid(List.of(new FieldError("email", ProblemCode.EMAIL_INVALID)));
		}
		Instant now = clock.instant();
		transaction.executeWithoutResult((status) -> store.findUnverified(email.strip()).ifPresent((account) -> {
			if (store.resendsSince(account, now.minus(Duration.ofHours(1))) < RESENDS_PER_HOUR) {
				sendVerificationLink(account.id(), account.email(), now);
			}
		}));
	}

	/**
	 * Uses the link's token: confirms a new account's address, or a change of
	 * address (UF-09 step 4); one refusal for an expired, used or replaced link (NFR-020).
	 */
	public void verify(String token) {
		boolean verified = false;
		if (token != null && token.length() >= 20 && token.length() <= 200) {
			try {
				verified = Boolean.TRUE.equals(transaction.execute((status) -> {
					Instant now = clock.instant();
					return store.useAddressLink(LinkTokens.hash(token), now).map((link) -> {
						if ("email_verification".equals(link.purpose())) {
							store.activate(link.accountId(), now);
							return true;
						}
						return store.applyPendingEmail(link.accountId(), now).map((former) -> {
							emails.queue(new OutgoingEmail(former, null, EmailKind.ACCOUNT_SECURITY, null,
									"email_changed", "Your email address was changed", """
											The email address of your AirConnect Hanoi account was changed to a new address.

											If you did not change it, tell the team at once through the contact form.""",
									null));
							return true;
						}).orElse(false);
					}).orElse(false);
				}));
			}
			catch (DuplicateKeyException ex) {
				verified = false; // the new address was taken by another account in the meantime
			}
		}
		if (!verified) {
			throw ApiException.invalid(List.of(new FieldError("token", ProblemCode.LINK_INVALID)));
		}
	}

	private void sendVerificationLink(UUID accountId, String email, Instant now) {
		String token = LinkTokens.newToken();
		store.newLink(accountId, "email_verification", LinkTokens.hash(token), now, LINK_LIFETIME);
		emails.queue(new OutgoingEmail(email, accountId, EmailKind.ACCOUNT_SECURITY, null, "email_verification",
				"Confirm your email address", """
						An AirConnect Hanoi account was created with this email address.

						To confirm the address, open this link within 48 hours:
						%s

						The link works once. If you did not create this account, ignore this email:
						an account that is never confirmed is deleted after 7 days.""".formatted(verificationUrl + token),
				null));
	}
}
