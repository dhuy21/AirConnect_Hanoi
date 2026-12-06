# API contract — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.0 | Product owner | 2026-12-06 |

Item **D-4** of the design phase (`DEC-195`): the HTTP API of phase P1, written
**before** its code. The machine-readable contract is
[`p1.openapi.yaml`](p1.openapi.yaml) (OpenAPI 3.1); this page summarises it for
review. When a package is built, the `openapi.json` generated from the code must
describe the same endpoints, fields and responses; later phases get their
contract one phase ahead.

It follows the [user flows](../product/user-flows.md), the
[physical schema](../architecture/database-schema.md) and ADRs 0002, 0003 and 0009.

| Batch | Content | State |
|---|---|---|
| **1** | Conventions; R-05 registration and email verification | **Approved** (2026-12-06) |
| **2** | R-06 sign-in, sessions, password reset | **Approved** (2026-12-06) |
| **3** | R-07 My account, email settings, unsubscribe, notifications | **Approved** (2026-12-06) |
| **4** | R-08 staff roles, account administration, audit log, test accounts | **Approved** (2026-12-06) |

---

## 1. Conventions

| # | Rule | Example / reason |
|---|---|---|
| A-1 | All endpoints are under `/api`, on the platform's own origin (ADR 0003). No version in the path: frontend and backend are released together (ADR 0002). | `/api/registrations` |
| A-2 | Paths are nouns in the plural, lower case with hyphens; an action that is not a plain create / read / update / delete is a sub-resource. | `POST /api/email-verifications`, `POST /api/email-verifications/resend` |
| A-3 | JSON bodies; field names in `camelCase`; identifiers are UUID strings; instants are ISO 8601 in UTC (`2026-12-06T08:30:00Z`); calendar dates are `YYYY-MM-DD`. Hanoi time is applied by the frontend (NFR-049). | `"dateOfBirth": "2008-05-14"` |
| A-4 | Sign-in uses the cookies of ADR 0009; nothing is sent in an `Authorization` header. Every request that changes data carries the `X-XSRF-TOKEN` header, copied by Angular from the `XSRF-TOKEN` cookie. | ADR 0009 |
| A-5 | Errors use **Problem Details** (RFC 9457), `application/problem+json`, with a stable `code` the frontend translates into the screen's wording, and `errors` per field for validation. | See §2 |
| A-6 | Status codes: `200` read or changed, `201` created, `202` accepted (also for answers that must stay neutral), `204` done without content, `400` invalid input, `401` not signed in, `403` not allowed, `404` not found or not visible, `409` conflicting state, `429` too many requests (with `Retry-After`). | — |
| A-7 | **Neutral answers.** An endpoint that would reveal whether an email address has an account answers the same way in every case, and never with `429` per address. | UF-07 E3, UF-08, `DEC-183` (5), `DEC-184` (2) |
| A-8 | Lists are paged: `?page=0&size=20` (size at most 100); the answer is `{ "items": [...], "page": 0, "size": 20, "totalItems": 135 }`. | Batches 3 and 4 |
| A-9 | Link tokens (verification, reset, invitation, unsubscribe) travel in the link's URL to an Angular page, which sends them to the API in a `POST` body; the API never takes a token in a query string. | Tokens stay out of server logs. |
| A-10 | Demonstrator mode is read from the page (meta tag, R-03); an endpoint limited in demonstrator mode answers `403` with code `DEMONSTRATOR_FORMS_LIMITED`. | NFR-001 |
| A-11 | Every text field is normalised to NFC and its length counted in characters (NFR-047); the limits are those of the [physical schema](../architecture/database-schema.md). | `displayName`: 1 to 50 |

## 2. Error format

```json
{
  "type": "/problems/validation",
  "title": "Invalid input",
  "status": 400,
  "code": "VALIDATION_FAILED",
  "errors": [
    { "field": "password", "code": "PASSWORD_TOO_COMMON" },
    { "field": "displayName", "code": "LENGTH_OUT_OF_RANGE" }
  ]
}
```

`code` values are listed in the OpenAPI file (`ProblemCode`). The text shown
to the person is the frontend's, in English (NFR-045); the API's `title` is for
developers.

---

## 3. R-05 — Registration and email verification (UF-07)

| Endpoint | Purpose | Answers | Rows |
|---|---|---|---|
| `GET /api/registrations/settings` | What the registration form needs: current privacy-notice version, minimum age, password lengths (P-A3) | `200` | FR-ACC-003, NFR-006, NFR-017 |
| `POST /api/registrations` | Create an unverified account and send the verification email | `202` neutral, also when the address already has an account (nothing is sent then); `400` invalid input or under 16; `403` `DEMONSTRATOR_FORMS_LIMITED`; `429` per network address | FR-ACC-003 to FR-ACC-009, NFR-006, NFR-017 |
| `POST /api/email-verifications` | Confirm the address with the link's token | `204`; `400` `LINK_INVALID` (expired, used or replaced: one code for all) | FR-ACC-006, NFR-020 |
| `POST /api/email-verifications/resend` | Ask for a new link ("Send a new link") | Always `202` neutral; over 3 an hour per account nothing is sent (P-A2) | NFR-020, NFR-021 |

**`POST /api/registrations`** body:

```json
{
  "email": "lan@example.org",
  "password": "a long passphrase of my own",
  "displayName": "Nguyễn Thị Lan",
  "dateOfBirth": "2008-05-14",
  "privacyNoticeVersion": "2026-12-draft-1",
  "privacyNoticeAccepted": true
}
```

- `dateOfBirth` is checked (16 or older) and **never stored**; only the date of
  the confirmation is (FR-ACC-005).
- `privacyNoticeAccepted` must be `true` and is never pre-set by the form; the
  version is recorded in the consent record (NFR-006).
- Password: 8 to 128 characters (P-A1), no composition rules, refused if common
  or known to be breached (list bundled with the backend, `DEC-194` Q-14).
- Codes in `400`: `EMAIL_INVALID`, `PASSWORD_TOO_SHORT`, `PASSWORD_TOO_LONG`,
  `PASSWORD_TOO_COMMON`, `LENGTH_OUT_OF_RANGE`, `PRIVACY_NOTICE_NOT_ACCEPTED`,
  `PRIVACY_NOTICE_OUTDATED`, `UNDER_16` (the short refusal of UF-07 E1).
- In demonstrator mode, an allow-listed address registers and the account is
  labelled a test account (FR-ACC-036); any other address gets `403`
  `DEMONSTRATOR_FORMS_LIMITED`.

Writes, in one transaction: `account` (state `unverified`), `email_settings`,
`consent_record` (`privacy_notice`, channel `registration_form`),
`email_link_token` (`email_verification`, 48 hours) and the email in
`email_outbox`.

**`POST /api/email-verifications`** body `{ "token": "…" }`: sets the account to
`active`, marks the token used. It does not sign the person in (UF-07 step 6).

**`POST /api/email-verifications/resend`** body `{ "email": "…" }`: if the
address belongs to an unverified account and fewer than 3 links were sent in
the last hour, a new link replaces the old one; in every case the answer is the
same `202`.

---

## 4. Decisions of batch 1

Approved by the product owner on 2026-12-06.

| # | Decision | Reason |
|---|---|---|
| P-A1 | Passwords of **8 to 128 characters**. | NFR-017 asks to allow at least 64; 128 allows passphrases and keeps hashing cost bounded. |
| P-A2 | Over the resend limit, the API still answers `202` and sends nothing; it never answers `429` for an address. | A `429` would reveal that the address has an unverified account (A-7). A general limit per network address still answers `429`. |
| P-A3 | A small settings endpoint gives the form the privacy-notice version and the limits, instead of writing them twice. | One source for the notice version recorded in consents (NFR-006). |
| P-A4 | Conventions A-1 to A-11 and the error format of §2 apply to every endpoint of every phase. | One style for the whole API. |

---

## 5. R-06 — Sign-in, sessions, password reset (UF-08)

The refresh cookie `__Secure-REFRESH` is sent only to paths under `/api/auth`
(ADR 0009), so the session endpoints live there (P-A5).

| Endpoint | Purpose | Answers | Rows |
|---|---|---|---|
| `GET /api/auth/csrf` | Sets the `XSRF-TOKEN` cookie before the first form is sent (P-A8) | `204` | NFR-025, ADR 0009 |
| `POST /api/auth/session` | Sign in: sets `__Host-ACCESS` and `__Secure-REFRESH` | `200` session info; `400`; `401` `INVALID_CREDENTIALS`; `403` (see below); `429` per network address | FR-ACC-012, NFR-018, NFR-021 |
| `GET /api/auth/session` | Who is signed in (read by Angular at start) | `200` session info; `401` `NOT_SIGNED_IN` | NFR-018, NFR-019 |
| `POST /api/auth/session/refresh` | New access token from the refresh token (rotation, reuse detection, 10-second grace) | `200` session info, new cookies; `401` `REFRESH_INVALID` (cookies cleared) | NFR-018, ADR 0009 |
| `DELETE /api/auth/session` | Sign out: revokes the token family, clears both cookies | `204` | FR-ACC-013 |
| `POST /api/password-resets` | Ask for a reset link | Always `202` neutral; 3 an hour per address, silently (as P-A2) | FR-ACC-014, NFR-020, NFR-021 |
| `POST /api/password-resets/confirm` | Set a new password with the link's token | `204`; `400` `LINK_INVALID` or password codes | FR-ACC-014, NFR-017, NFR-019 |

**Sign-in** body `{ "email": "…", "password": "…", "rememberMe": true }`.
Session info (also returned by refresh and by `GET`):

```json
{
  "accountId": "0193a5b2-…",
  "displayName": "Nguyễn Thị Lan",
  "roles": ["moderator"],
  "representedSchoolId": null,
  "isTestAccount": false,
  "accessExpiresAt": "2026-12-06T08:45:00Z",
  "unreadNotifications": 3
}
```

The roles are for showing the right navigation only; every permission is
checked again on the server (NFR-019).

**What a failed sign-in reveals** (P-A6): an unknown address and a wrong
password give the same `401` `INVALID_CREDENTIALS`, and the failure is counted
for the account if there is one. Only **after a correct password** does the
answer say why the person cannot enter:

| Situation (correct password) | Answer |
|---|---|
| Email not verified | `403` `EMAIL_NOT_VERIFIED` — the screen offers "Send a new link" (UF-08 E3) |
| Account suspended | `403` `ACCOUNT_SUSPENDED`, with the reason (`DEC-185` (4)) |
| Temporarily locked (10 failures, 15 minutes) | `403` `ACCOUNT_LOCKED`, with `lockedUntil` |
| Demonstrator mode, not a test account | `403` `DEMONSTRATOR_FORMS_LIMITED` |

While an account is locked, a wrong password still gets `401`
`INVALID_CREDENTIALS`, so nothing is learned about the account.

**Password reset confirm** body `{ "token": "…", "newPassword": "…" }`: sets the
password, ends every session of the account (token version and refresh
families), lifts a temporary lock, sends the "password changed" email, and does
not sign the person in (UF-08 A1, `DEC-183`).

---

## 6. Decisions of batch 2

Approved by the product owner on 2026-12-06.

| # | Decision | Reason |
|---|---|---|
| P-A5 | Session endpoints under `/api/auth/session` (sign in `POST`, sign out `DELETE`, refresh `POST …/refresh`). | The refresh cookie only reaches `/api/auth` (ADR 0009). |
| P-A6 | The reason a person cannot enter (unverified, suspended, locked, demonstrator) is given **only after a correct password**; otherwise always `INVALID_CREDENTIALS`. | Nobody learns whether an address has an account by trying it (`DEC-183` (5)). |
| P-A7 | Sign-in, refresh and `GET /api/auth/session` return the same session info, including the roles and the number of unread notifications for the bell. | One call at start shows the right header (wireframe shell, FR-NOTIF-045). |
| P-A8 | `GET /api/auth/csrf` sets the CSRF cookie before the first form. | Registration and sign-in are the first requests that change data. |

---

## 7. R-07 — My account, notifications, email settings, unsubscribe (UF-09, UF-10)

All endpoints except unsubscribe need a signed-in account and act on that
account only (`/api/me`).

| Endpoint | Purpose | Answers | Rows |
|---|---|---|---|
| `GET /api/me` | All data held about the account: email, pending email, display name, age-confirmation date, linked school, creation date, roles, represented school | `200` | FR-ACC-034, FR-ACC-009 |
| `PATCH /api/me` | Change the display name | `200`; `400` | FR-ACC-034 |
| `POST /api/me/password` | Change the password with the current one; this session kept with new cookies, every other session ended; "password changed" email | `204`; `400` `CURRENT_PASSWORD_WRONG` or password codes | FR-ACC-034, NFR-017, NFR-019 |
| `POST /api/me/email-change` | Ask to change the address, **with the current password** (P-A9); a 48-hour link goes to the new address; confirmed through `POST /api/email-verifications` | `202`; `400`; `409` `EMAIL_IN_USE` | FR-ACC-034, FR-ACC-006 |
| `POST /api/me/deletion` | Delete the account, with the password | `204` (cookies cleared, deletion email sent); `400` `CURRENT_PASSWORD_WRONG`; `409` `LAST_ADMINISTRATOR` | FR-ACC-029, FR-NOTIF-015 |
| `GET /api/me/notifications?page&size` | The notification list, newest first | `200` page | FR-DASH-020, FR-NOTIF-001 |
| `POST /api/me/notifications/{id}/read` | Mark one item read (when it is opened) | `204`; `404` | FR-NOTIF-045 |
| `POST /api/me/notifications/read-all` | "Mark all as read" | `204` | FR-NOTIF-045 |
| `GET /api/me/email-settings` | The four workflow groups, the alert email, and the alert-consent wording version | `200` | FR-NOTIF-004 |
| `PUT /api/me/email-settings` | Save the settings; an alert opt-in or withdrawal writes a consent record | `200` | FR-NOTIF-004, FR-NOTIF-006, NFR-006 |
| `POST /api/unsubscribe` | The **Unsubscribe page**: token in the body, no sign-in | `200` with the group switched off; `400` `LINK_INVALID` | FR-NOTIF-005, FR-NOTIF-006 |
| `POST /api/unsubscribe/one-click?token=…` | Mailbox providers' one-click unsubscribe (RFC 8058), body `List-Unsubscribe=One-Click`; token in the URL and no CSRF header, as the standard requires (P-A11) | `200` | FR-NOTIF-005 |

A notification item:

```json
{
  "id": "0193a5c0-…",
  "eventType": "review_changes_requested",
  "text": "Changes were requested on the update of “Adapted facilities”.",
  "relatedItemType": "group_update",
  "relatedItemId": "0193a5b9-…",
  "createdAt": "2026-12-06T02:15:00Z",
  "isRead": false
}
```

The `text` is written by the backend from the event's template (P-A10), in
English, without quoting user-written text (FR-NOTIF-007) and without another
user's personal information (FR-NOTIF-040). Opening an item whose content no
longer exists shows "This content is no longer available" (UF-10 E1).

---

## 8. Decisions of batch 3

Approved by the product owner on 2026-12-06. P-A9 adds the current password to
the email change of the user flow UF-09 step 4; it is recorded with the decision
that approves D-4 as a whole.

| # | Decision | Reason |
|---|---|---|
| P-A9 | Changing the email address requires the **current password**. | The register does not say; without it, anyone using an unlocked phone could take over the account by changing its address. |
| P-A10 | Notification texts are written by the backend from templates (one place for the list and the emails). | Same wording everywhere; FR-NOTIF-007 and FR-NOTIF-040 enforced in one place. |
| P-A11 | One exception to A-4 and A-9: the one-click unsubscribe endpoint takes its token in the URL and no CSRF header. | Required by RFC 8058, used by Gmail and Yahoo; the token only switches off one email group and does nothing else. |

---

## 9. R-08 — Staff roles, account administration, audit log, test accounts (UF-30)

Endpoints under `/api/admin` are for administrators only: every other account
gets `403` (FR-ADM-021). Each change is written to the audit log (FR-ADM-040).
The first administrator is created by an installation command with a one-time
password, never through the API (NFR-026).

| Endpoint | Purpose | Answers | Rows |
|---|---|---|---|
| `GET /api/admin/accounts?email=&page&size` | Search accounts by email: part of the address, at least 3 characters, ignoring case (P-A12) | `200` page of display name, roles, state, creation date, last sign-in | FR-ADM-022 |
| `GET /api/admin/accounts/{id}` | One account (same fields plus suspension reason and test-account label); never the age-confirmation and consent records (P-A13) | `200`; `404` | FR-ADM-022, FR-ACC-011 |
| `PUT /api/admin/accounts/{id}/roles/{role}` | Grant a staff role | `204` (person notified) | FR-ACC-017, FR-ACC-018 |
| `DELETE /api/admin/accounts/{id}/roles/{role}` | Remove a staff role: sessions refused at once, taken queue items returned | `204`; `409` `LAST_ADMINISTRATOR` | FR-ACC-017, FR-ACC-020, NFR-019 |
| `POST /api/admin/accounts/{id}/suspension` | Suspend, with a reason | `204`; `400` | FR-ACC-030, FR-ADM-023, FR-NOTIF-014 |
| `DELETE /api/admin/accounts/{id}/suspension` | Reinstate | `204` | FR-ACC-035 |
| `POST /api/admin/accounts/{id}/deletion` | Delete, with a reason category (`at_request`, `rule_breach`, `under_16`, `other`) | `204`; `409` `LAST_ADMINISTRATOR` | FR-ACC-030, FR-ADM-023 |
| `POST /api/admin/test-accounts` | Create a labelled test account (email, display name); it receives a "set your password" link valid 48 hours, which also confirms the address (P-A14) | `201`; `409` `EMAIL_IN_USE` | FR-ACC-032, FR-ACC-036 |
| `GET /api/admin/audit-log?from&to&actorRole&action&page&size` | Read the audit log, newest first, with filters | `200` page | FR-ADM-040, FR-ADM-041, FR-ADM-042 |
| `DELETE /api/me/roles/{role}` | A staff member gives up their own role (from **My account**) | `204`; `409` `LAST_ADMINISTRATOR` | FR-ACC-033 |

An audit entry, as returned:

```json
{
  "id": "0193a5d1-…",
  "actorRef": "0193a4f0-…",
  "actorRole": "administrator",
  "action": "role_grant",
  "itemType": "account",
  "itemRef": "0193a5b2-…",
  "relatedRef": null,
  "deletionReason": null,
  "occurredAt": "2026-12-06T09:02:00Z"
}
```

No name or email appears in the log, also after an account's deletion
(FR-ADM-042); no entry can be changed or deleted (FR-ADM-041, schema P-18).

---

## 10. Decisions of batch 4

Approved by the product owner on 2026-12-06. The whole contract of P1 is
approved as version 1.0 (`DEC-198`).

| # | Decision | Reason |
|---|---|---|
| P-A12 | Account search matches part of the email, at least 3 characters, ignoring case, paged. | Finds an account from a partial address without listing every account at once. |
| P-A13 | Age-confirmation and consent records are not returned by these endpoints; they come with the answer to a data request (contact messages, R-32). | FR-ADM-022: "opened only to answer a request about the person's data". |
| P-A14 | A test account created by an administrator receives a "set your password" link (48 hours) that also confirms its address. | Nobody sends or knows the password of another person's test account (NFR-026). |
| P-A15 | Administrator-only endpoints live under `/api/admin`; a role is granted with `PUT` and removed with `DELETE` on `…/roles/{role}`. | One visible boundary for the most powerful actions; granting twice changes nothing. |

