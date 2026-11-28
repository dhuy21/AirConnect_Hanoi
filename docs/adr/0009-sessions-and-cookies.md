---
status: accepted (DEC-193)
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0009 — Sessions and cookies

## Context and Problem Statement

NFR-018 (`DEC-124`) says: sign-in issues a 15-minute JWT access token and a
rotating refresh token in HttpOnly, Secure, SameSite cookies, never in
browser storage; refresh lifetime is 30 days with "remember me" for general
users, and 12 hours for staff, ending after 2 hours of inactivity. NFR-019
says a per-account token version is checked on every request, and a password
change, role removal, suspension or deletion increments it so that existing
tokens are refused at once; permissions are checked on the server for every
request. People can sign out (FR-ACC-013).

`DEC-180` left the cookie set-up across the frontend and backend domains to
this ADR, and the product owner allowed the comparison of JWTs with
server-side sessions (2026-11-28). [ADR 0003](0003-frontend-rendering-and-delivery.md)
already serves the frontend and the API **from one origin**, and
[ADR 0004](0004-database.md) keeps all state in PostgreSQL, without Redis.

How are the tokens issued, stored, refreshed, revoked and protected?

## Decision Drivers

- No token in browser storage; cookies HttpOnly and Secure (NFR-018).
- Immediate revocation on password change, role removal, suspension or
  deletion; permissions checked on the server for every request (NFR-019).
- Lifetimes of NFR-018: 30 days with "remember me" for general users; 12 hours
  for staff, ending after 2 hours of inactivity.
- Sign-out ends the session (FR-ACC-013).
- Protection against cross-site request forgery for every request that
  changes data.
- One origin; PostgreSQL only; a small team.

## Considered Options

1. **JWT access token and rotating refresh token**, as NFR-018 is written.
2. **Server-side session** in PostgreSQL, identified by a random value in a
   cookie (Spring Session JDBC).

## Decision Outcome

Chosen option: **1. JWT access token and rotating refresh token**, as NFR-018
requires, decided by the product owner (2026-11-28). It keeps the agreed
requirement unchanged and leaves the API ready for other clients later.

### Tokens and cookies

- **Access token**: a JWT valid 15 minutes, signed with HMAC-SHA256 using a
  secret of at least 256 bits kept as an environment variable at the host
  ([ADR 0007](0007-hosting.md)). It carries the account identifier, the
  account's token version and its expiry, and **no role**: roles are read on
  every request.
- **Refresh token**: an opaque random value (not a JWT). Only its hash is
  stored in PostgreSQL, with its token family (one family per sign-in), the
  sign-in time, the time of last use, the "remember me" choice and its state
  (current, used, revoked).
- **Cookies**, set by the backend only, on the platform's own origin:
  - `__Host-ACCESS`: `HttpOnly`, `Secure`, `SameSite=Lax`, `Path=/`, no
    `Domain`;
  - `__Secure-REFRESH`: `HttpOnly`, `Secure`, `SameSite=Lax`,
    `Path=/api/auth`, no `Domain`, so it is sent only to the refresh and
    sign-out endpoints.
  - `Lax` rather than `Strict`, so that a person following a link from an
    email arrives signed in.

### Lifetimes (NFR-018)

- General user **with "remember me"**: the refresh family ends **30 days after
  sign-in**, whatever the activity; the cookies are persistent until then.
- General user **without "remember me"**: browser-session cookies, ended when
  the browser closes; the server also ends the family after **24 hours
  without a refresh**, since phone browsers are rarely closed.
- An account that **holds a staff role**: the family ends **12 hours after
  sign-in**, or after **2 hours without a refresh**, whichever comes first.
  The role is checked at each refresh, so these limits apply as soon as a
  role is granted.
- Inactivity is measured by refreshes: while the person uses the platform the
  access token is refreshed at least every 15 minutes, so the 2-hour and
  24-hour limits are accurate to about 15 minutes.

### Requests, refresh and revocation

- **Every request**: the backend checks the access token's signature and
  expiry, then reads the account in PostgreSQL (one indexed read): status,
  token version and current roles. A token whose version differs is refused;
  permissions are checked on the server (NFR-019).
- **Refresh** (`POST /api/auth/refresh`): a current refresh token is marked
  used and replaced by a new one in the same family, with a new access token.
  The reuse of an already-used token is treated as theft and revokes the whole
  family, except within 10 seconds of its rotation, when it is treated as a
  concurrent refresh from another tab and answered with a new pair.
- **Frontend**: an Angular HTTP interceptor refreshes once when a request is
  refused because the access token expired, sharing one refresh between
  concurrent requests, and retries; if the refresh fails, the application
  shows the signed-out state (UF-08 E6).
- **Revocation (NFR-019)**: a password change, role removal, suspension or
  deletion increments the account's token version and revokes its refresh
  families, so existing tokens are refused at once. A password change on
  "My account" then issues new tokens to the browser that made it, keeping
  that session and ending every other one (UF-09 step 3); a password reset
  ends all sessions and does not sign the person in (UF-08 A1, `DEC-183`).
- **Sign-out (FR-ACC-013)** revokes the family and clears both cookies.
- **Signing secret rotation**: replacing the secret invalidates all access
  tokens at once; refresh tokens are unaffected, so people get new access
  tokens without signing in again.
- **Clean-up**: expired and revoked refresh tokens are deleted by the daily
  retention job ([ADR 0006](0006-scheduled-jobs.md)).

### Cross-site requests

- Besides `SameSite=Lax`, Spring Security's CSRF protection is on for every
  request that changes data, with the pattern Angular supports natively (a
  readable `XSRF-TOKEN` cookie echoed in the `X-XSRF-TOKEN` header).
- No cross-origin request is allowed and no CORS is configured: the browser
  talks only to its own origin (ADR 0003). This settles the cookie set-up
  across domains left open by `DEC-180`.

### Consequences

- Good, because NFR-018 and NFR-019 stay as agreed, and the token version
  lives in PostgreSQL as `DEC-191` decided.
- Good, because the access token can later serve a client other than the
  browser.
- Bad, because the backend still reads PostgreSQL on every request (NFR-019),
  so JWTs bring no saving there.
- Bad, because rotation, reuse detection, the tab grace period, the
  interceptor and the signing secret are extra code and configuration to test
  and keep secret.
- Neutral, because a stolen access token is refused at the next version
  change and expires within 15 minutes otherwise.

### Confirmation

- Tests show: the cookie attributes; a request without the CSRF header is
  refused; after a password change or suspension, another browser's tokens
  are refused at once; a reused refresh token revokes its family, except
  within the 10-second window; a staff family ends after 2 hours without a
  refresh and 12 hours in total; a "remember me" family ends 30 days after
  sign-in; sign-out makes both cookies useless.

## Pros and Cons of the Options

### 1. JWT access token and rotating refresh token

- Good, because it is the agreed requirement, and suits other clients later.
- Bad, because NFR-019 requires a database read on every request anyway.
- Bad, because rotating refresh tokens need storage, reuse detection and care
  with several open tabs, and a signing secret must be protected.

### 2. Server-side session

- Good, because revocation and sign-out are a deletion of the session rows,
  with no signing secret, refresh endpoint or tab race.
- Good, because it is Spring Security's default model.
- Bad, because it changes NFR-018 and NFR-019 and is not suited to clients
  other than the browser.

## More Information

- Clarifies NFR-018 (how the 30 days are counted; the 24-hour limit without
  "remember me") through the decision that accepts this ADR.
- Related: [ADR 0003](0003-frontend-rendering-and-delivery.md),
  [ADR 0004](0004-database.md), [ADR 0006](0006-scheduled-jobs.md),
  [ADR 0007](0007-hosting.md).
