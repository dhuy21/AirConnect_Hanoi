# API contract — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Draft | 0.2 (batch 1 approved) | Product owner | 2026-12-06 |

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
| 2 | R-06 sign-in, sessions, password reset | To write |
| 3 | R-07 My account, email settings, unsubscribe, notifications | To write |
| 4 | R-08 staff roles, account administration, audit log, test accounts | To write |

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
