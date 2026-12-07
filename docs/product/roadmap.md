# Roadmap — AirConnect Hanoi (rewrite)

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.7 | Product owner | 2026-12-07 |

This roadmap says in which order the MVP of the rewrite (Angular and Spring
Boot, `DEC-170`) is built, in phases and work packages, and how each package is
accepted. It carries no dates: phases are ordered by dependencies and packages
have relative sizes only. It is built from the
[requirements register](requirements-register.md) v2.10 (the 377 *Must* /
*Agreed* rows), the [PRD](prd.md) v1.6 (user stories and release plan, §6),
the [user flows](user-flows.md) v1.4 (33 flows, 53 screens in §35), the
approved [wireframes](wireframes/) v1.0 (`DEC-190`), the
[domain model](domain-model.md), the
[roles and permissions](roles-and-permissions.md) matrix, the
[decision log](decision-log.md) up to `DEC-193` and the accepted
[architecture decision records](../adr/README.md) 0002 to 0009. It replaces
[`mvp-roadmap.md`](mvp-roadmap.md), which described the discarded code and
stays *Superseded* (`DEC-170`); none of its work packages W-xx or its phase 0
hotfixes are reused.

Register rows are cited by ID, user stories as "M2 #3" (module and story number
in PRD §3) or "§4.1 #5" (shared capability and story number in PRD §4), flows as
UF-nn and screens by their names in user flows §35, in bold. The points raised
while drafting (Q-01 to Q-18) were decided by the product owner on 2026-11-28;
they are listed in the last section, "Decisions on the points raised".

## 1. MVP scope

The MVP is the demonstrator with all seven modules M1–M7 and the shared
capabilities at the Must level of the register: every *Must* / *Agreed* row —
**377 rows** — is implemented, verified and deployed (PRD §6). The rows
annotated "Applies when demonstrator mode is on (FR-ACC-038)" are part of it.
No *Should*, *Could* or *Won't* row is in a package; they are listed in §6.

| Area | Must rows | Packages holding them |
|---|---|---|
| M1 Public home (`HOME`) | 22 | R-14, R-29, R-36 |
| M2 School map and school page (`MAP`) | 20 | R-12, R-18, R-21, R-26 |
| M3 Handbook (`HBK`) | 19 | R-22, R-23, R-24, R-37 |
| M4 Feedback board (`FBK`) | 31 | R-28, R-29, R-30, R-31, R-32, R-37, R-38 |
| M5 School progress submission and review (`SUB`) | 29 | R-15, R-17, R-18, R-19, R-20, R-21, R-34, R-37 |
| M6 Personal dashboard (`DASH`) | 21 | R-07, R-25, R-26, R-27, R-30, R-34, R-37 |
| M7 School-to-school help (`HELP`) | 17 | R-33, R-34, R-35, R-37 |
| Accounts and roles (`ACC`) | 38 | R-05, R-06, R-07, R-08, R-13, R-14, R-15, R-17, R-26, R-32, R-34, R-36, R-37 |
| School records (`SCH`) | 24 | R-09, R-12, R-13, R-14, R-15, R-17, R-18, R-21, R-34, R-37 |
| Air quality (`AQ`) | 21 | R-10, R-11, R-26 |
| Notifications (`NOTIF`) | 40 | R-04, R-07, R-08, R-09, R-13, R-15, R-20, R-23, R-26, R-27, R-30, R-31, R-33, R-34, R-35, R-36, R-37 |
| Staff tools (`ADM`) | 48 | R-08, R-09, R-10, R-11, R-13, R-15, R-18, R-22, R-25, R-26, R-27, R-28, R-29, R-30, R-32, R-33, R-35, R-36, R-37, R-38 |
| Non-functional (`NFR`) | 47 | R-01, R-02, R-03, R-04, R-05, R-06, R-08, R-10, R-12, R-13, R-16, R-26, R-29, R-32, R-34, R-38, R-39, R-40, R-41 |
| **Total** | **377** | R-01 to R-41 |

The few references from Must rows to non-Must rows are conditional ("once
built", "only when …") and need nothing more in the MVP: FR-HELP-010 →
FR-HELP-012, FR-NOTIF-035 → FR-NOTIF-038, FR-ADM-008 → FR-SUB-032,
FR-ADM-016 → FR-HBK-012, FR-MAP-011 → FR-MAP-014, NFR-004 → NFR-003 and
NFR-048 → FR-HBK-005 (PRD §6).

## 2. How the roadmap works

### 2.1 Phases and packages

- **Nine phases, P0 to P8**, in the order approved by the product owner and
  ordered by dependencies. Each ends with a milestone the owner can see on
  staging (§3).
- **41 work packages, R-01 to R-41**, numbered in build order. Each package is
  a *vertical slice*: the backend and the frontend of one feature are built
  together, so the slice can be shown when it is done.
- **One main stream.** The platform is built mostly by the product owner with
  Claude, one package after the other. Parallel work is not planned, but every
  package records the packages it depends on; no package depends on a later
  one.
- **Sizes**, relative and for one developer working with Claude: **S** a few
  days · **M** one to two weeks · **L** several weeks · **XL** more than a
  month (split it if it grows).
- **Status** of a package: *Not started*, *In progress* or *Done* (with the
  date). When a package is *Done*, its rows in Appendix A are done.

### 2.2 Staging and production

- Every phase is deployed to **staging** and ends with its milestone
  demonstration. *Amended by `DEC-195`: hosting moves to Google Cloud
  Platform and is decided in a new ADR before phase P1; until staging exists,
  packages are shown to the product owner locally.*
  *Decided by `DEC-199` (ADR 0010): Google Cloud Platform, Cloud Run and Cloud
  SQL in Singapore; the staging part of R-02 is built on it before P1.*
  *Amended by `DEC-200`: staging is set up only when the product owner opens
  the hosting phase; until then packages are shown locally, and set-up checks
  needing the cloud, a domain or an email provider wait for that phase.*
- **Production is deployed once**, at the end of P8 (R-41), after the go-live
  checklist (NFR-037, §5). Its database starts empty; nothing is copied from
  staging.
- Pull requests are checked in CI only, never deployed (NFR-036, ADR 0007).
- Demonstrator mode is **on** on staging by default, as on production
  (ADR 0007), except as described in §2.4.
- **WAQI is notified before AQICN data appears on staging**: sending the
  notification is a prerequisite of deploying R-10 (P2) to staging
  (FR-AQ-007; §3).

### 2.3 Assignment of rows

Every Must row is assigned to exactly one package (Appendix A). Three rules
decide where:

1. A row goes to the package that builds what it describes.
2. **Cross-cutting rows** — rules that every feature must follow, whatever its
   module — go to the package that first establishes them, and are also part
   of the Definition of Done of every later package (§2.5):

| Row | What every package must respect | Established in |
|---|---|---|
| NFR-039 | Automated tests of its core rules, run in CI | R-01 |
| NFR-009 | The browser contacts no third-party host except the map-tile server | R-02 |
| NFR-025 | Security headers, HTTPS only, all input validated on the server | R-02 |
| NFR-041 | WCAG 2.2 AA as target | R-03 |
| NFR-042 | Colour never alone; keyboard; alternative text; contrast 1.4.3 and 1.4.11 | R-03 |
| NFR-043 | Supported browsers and in-app browsers; from 360 px, mobile first | R-03 |
| NFR-045 | English interface, emails and pages; Vietnamese proper names kept | R-03 |
| NFR-047 | Unicode NFC; lengths in characters; Vietnamese glyphs | R-03 |
| NFR-049 | Dates day / month / year, 24-hour Hanoi time | R-03 |
| NFR-055 | Demonstrator band on every page in demonstrator mode | R-03 |
| FR-NOTIF-003 | Each email is of one of the three kinds, with its rules | R-04 |
| FR-NOTIF-007 | Emails name the event and item, link to the platform, quote no user text | R-04 |
| FR-NOTIF-009 | English templates; Vietnamese names kept | R-04 |
| NFR-007 | The schema never holds health status, birth date, sex or phone of users | R-05 |
| NFR-019 | Token version and permissions checked on the server for every request | R-06 |
| FR-NOTIF-002 | Every notified event in the list; email at once only when the person must act or receives something | R-07 |
| FR-NOTIF-040 | No notification reveals another user's personal information | R-07 |
| FR-ACC-011 | No user's personal information shown to other users or representatives | R-08 |
| FR-ADM-040 | Every staff action that changes data or records a decision is logged | R-08 |
| NFR-048 | Vietnamese sort order; text search without diacritics | R-12 |

3. **Rows that list features of several modules** (a routing table, a list of
   tools, the effects of an event on every module) can only be completed when
   the last listed feature exists. They are assigned to that later package;
   the earlier packages build their own part under their own rows, and the
   later package closes the row with an end-to-end test:

| Row | First built in | Closed in | Why it waits |
|---|---|---|---|
| FR-ADM-032 | R-10 | R-11 | Hiding a station recomputes nearest stations and the headline, built in R-11 |
| FR-NOTIF-011 | R-05, R-06, R-07 | R-13 | Account and security emails include the representative invitation |
| FR-NOTIF-012 | R-08 | R-13 | Role notifications include the school-representative role |
| NFR-020 | R-05, R-06, R-07 | R-13 | Link lifetimes include the 14-day invitation |
| FR-HOME-002 | R-07 | R-14 | The dashboard links to "My school" |
| FR-SUB-001 | R-17 | R-19 | A reinstated group shows the last approved statuses, which come with R-18 |
| FR-MAP-027 | R-14 | R-21 | "My school" offers submissions and record proposals |
| FR-SUB-028 | R-15 | R-21 | The workflow applies to record proposals too |
| FR-ADM-022 | R-08 | R-26 | The account search shows the linked school |
| FR-AQ-019 | R-11 | R-26 | The city display is first shown on the dashboard |
| FR-ADM-048 | R-10 | R-27 | The status page shows the alert check |
| FR-HOME-006 | R-03 | R-29 | The navigation includes Handbook and Feedback board |
| FR-ADM-053 | R-29 | R-30 | An unpublished report is closed; closing comes with operator follow-up |
| FR-DASH-002 | R-07 | R-30 | The dashboard links to "My reports" |
| FR-FBK-004 | R-28 | R-30 | The visitor's address is deleted when the report is closed |
| FR-NOTIF-025 | R-28 | R-30 | Visitor emails include replies and the final message |
| FR-ACC-035 | R-08 | R-32 | A suspended user asks for deletion through the contact form |
| FR-ACC-037 | R-13 | R-32 | A representative steps down through the contact form |
| NFR-001 | R-05 | R-32 | Feedback form and contact form are limited too |
| NFR-021 | R-05, R-06 | R-32 | Rate limits include invitations, reports and contact messages |
| FR-ADM-008 | R-15 | R-33 | Moderation tools include help offers |
| FR-NOTIF-016 | R-15 | R-33 | Review outcomes include success stories and help offers |
| FR-ACC-002 | R-22, R-26, R-29 | R-34 | Help requests are for representatives only |
| FR-ACC-031 | R-07 | R-34 | Deletion effects on reports, opinions, ratings, help answers, contact messages, alert logs |
| FR-DASH-020 | R-07 | R-34 | The list holds help-request outcomes |
| FR-SCH-011 | R-09 | R-34 | Deactivation withdraws pending help requests |
| FR-SUB-002 | R-19 | R-34 | Retirement hides success stories and help offers |
| NFR-006 | R-05, R-07 | R-34 | Consent records include help acceptance and Need / Support agreement |
| FR-ADM-002 | R-15 | R-35 | Every item kind enters and leaves its queue; the last kind is the help escalation |
| FR-ADM-005 | R-20, R-23 | R-35 | Conflict of interest includes help escalations |
| FR-ADM-011 | R-20, R-30 | R-35 | Operations tools include help escalations |
| FR-NOTIF-035 | R-15 | R-35 | Routing includes help escalations and every other staff item |
| FR-ACC-001 | R-12, R-22, R-28 | R-36 | Visitors use the home without an account |
| FR-ADM-016 | R-22, R-25 | R-36 | Editorial tools include the home infographic |
| FR-NOTIF-027 | R-28, R-30 | R-36 | Submitter told when the report is featured on the home |
| FR-ACC-032 | R-08 | R-37 | The representative role of test accounts exists only within a session |
| FR-ACC-038 | R-02 | R-37 | The complete set includes sessions and Sample labels |
| NFR-053 | R-10 | R-38 | No air-quality figures in CSV exports until WAQI answers |
| NFR-012 | R-06 | R-39 | All retention rules, once all data exists |
| NFR-014 | R-10 | R-39 | Deleting history older than 2 years |
| NFR-056 | R-03 | R-40 | The footer links the legal pages and the contact form |

### 2.4 Staging and the school-representative role

In demonstrator mode the school-representative role exists only within a
demonstration session, and the invitation is hidden (`DEC-115`,
FR-ADM-035, `DEC-189` (8)). Demonstration sessions come in P8 (R-37), but P3
to P7 need a representative to be shown. **Decided by the product owner
(2026-11-28, Q-01):** for the packages R-13 to R-35 that need a representative,
the demonstration on staging runs with **demonstrator mode switched off**, on
fictitious schools created for the purpose with clearly invented names, and
with team-controlled addresses only; the mode is switched back on afterwards,
and the staging deployment is removed between demonstrations. No fictitious
data is ever attached to a real school, in any environment (FR-ADM-039).
This also verifies the path "mode off, real users" required by FR-ACC-038,
which demonstrator mode never shows (invitations, participating schools on
the map).

### 2.5 Definition of Done

A package is *Done* when all of the following hold:

1. **Built**: backend and frontend of its features, matching the approved
   wireframes of its screens (deviations recorded as decisions).
2. **Tested**: automated tests for the rules of each of its Must rows, including
   permission refusals for every role of the
   [roles and permissions](roles-and-permissions.md) matrix; rows that behave
   differently with demonstrator mode on and off are tested in both modes.
3. **CI green**: backend and frontend tests, OpenAPI drift check, architecture
   test, secret scan.
4. **Basic accessibility and language checks** on its screens: keyboard only,
   360 px, contrast; Vietnamese text, sorting and diacritic-free search where
   relevant; dates and times in the agreed format.
5. **Cross-cutting rows applied** to what it adds (table in §2.3) — they apply
   to every package.
6. **Shared duties carried forward** for the data it adds, so that the rows
   closed later need no redesign: its staff actions logged (FR-ADM-040); its
   staff items routed (FR-NOTIF-035, R-35); its data handled on account
   deletion, school deactivation and group retirement (FR-ACC-031,
   FR-SCH-011, FR-SUB-002, R-34); its data able to carry a demonstration-session
   tag and, where listed, a Sample label (FR-ADM-033, FR-ADM-038, R-37); its
   retention rule noted (NFR-012, R-39).
7. **Deployed to staging**, and the product owner has reviewed the demonstration
   of its "Done when" and accepted it.
8. **Recorded**: the package status is *Done* with its date; its register rows
   in Appendix A are then done.

## 3. Phases overview

| Phase | Packages | Sizes | Milestone on staging | Prerequisites |
|---|---|---|---|---|
| **P0** Project skeleton | R-01 to R-03 | L, M, M | The empty shell with the shared layout (band, header, footer) runs on staging over HTTPS. | — |
| **D** Design completion (`DEC-195`) | D-1 to D-4 | — | The product owner approves the physical schema, the design system and key-screen mockups, the test plan and the API contract of P1. | Hosting ADR (Google Cloud Platform) accepted before P1 is coded. |
| **P1** Accounts and access | R-04 to R-08 | L, M, L, L, L | A person registers, receives the email, confirms it and signs in; an administrator grants a staff role, which shows in the audit log. | Team domain registered at the start of P1, for sender authentication (R-04, Q-15). |
| **P2** Schools and air quality | R-09 to R-12 | L, L, M, L | The map shows the imported schools; each school page shows its nearest station with hourly air-quality data. | WAQI notification updated for the rewrite (Q-02) and **sent before R-10 is deployed to staging** (FR-AQ-007, owner); demonstrator wards / communes chosen (Q-05); the six VN_AQI bands of Decision 1459 recorded as a decision (Q-07). |
| **P3** School progress loop (M5) | R-13 to R-21 | L, M, L, M, L, L, S, M, M | **Core demonstration:** a school sends updates, a moderator verifies them, and the map and school page show the verified statuses and the completion score. | — (showing the representative role on staging: §2.4, Q-01). |
| **P4** Handbook (M3) | R-22 to R-25 | L, M, M, M | An editor publishes an article, an administrator records the expert review; a representative's article and a success story are reviewed and published; editors edit the guidance texts. | Daily-recommendation rule table (level × situation items → key) written by the owner as a decision (Q-08). |
| **P5** Dashboard and alerts (M6) | R-26, R-27 | L, M | A user links a school; the dashboard shows its statuses, nearest-station value, scenario and daily recommendation; alerts follow real data and alert emails respect the time window. | — |
| **P6** Feedback board (M4) | R-28 to R-32 | L, M, L, M, L | A report goes from the form through moderation to the public board, opinions, operator follow-up and closing; Need / Support connections and contact messages work. | — |
| **P7** School-to-school help (M7) | R-33 to R-35 | M, L, M | A help offer is published; a request between two schools is accepted with the contact exchange; an unanswered request is escalated and closed by an operator. | — |
| **P8** Home, demonstrator tools and go-live | R-36 to R-41 | L, XL, M, M, M, M | **MVP complete on production:** the home brings the modules together, a live demonstration runs end to end, and the go-live checklist is complete. | Content track complete (§3, Q-09); legal pages final before production (Q-11). |

**WAQI notification (prerequisite of P2 on staging).** The draft in
[`../operations/waqi-notification.md`](../operations/waqi-notification.md)
(v0.1, 2026-11-27) is updated for the rewrite and sent by the owner from the
team's shared address before R-10 is deployed to staging (FR-AQ-007,
NFR-053). Updates proposed in Q-02. The sending date and WAQI's answer, when
it comes, are recorded in the go-live checklist (§5.2).

**Content track (Q-09).** Real texts are written by the product owner beside
the packages, not inside them, and are loaded by the package that shows them:
health advice per VN_AQI level and initial health texts (needed by R-11),
general response scenarios and daily-recommendation texts (R-25), infographic
and about block (R-36), legal pages (R-40). Until reviewed, texts carry the
label "Draft — not yet reviewed by experts" where the register provides it.
Reference texts loaded by migration are product content, not fictitious seed
data (NFR-037). On staging, registration records acceptance of a draft privacy
notice marked as draft; the final notice is published in R-40 before
production, so no real consent is recorded against a draft (Q-11).

## 4. Packages

Each package lists: phase; the packages it depends on; size; the PRD stories
it delivers in full or in part; its screens (user flows §35); its flows; the
ADRs that apply; its register Must rows (full list); what it builds; the set-up
checks of the ADRs first needed there; notes on rows built here and closed
elsewhere; and **Done when**, the acceptance check shown to the owner on
staging. All packages start *Not started*.

### 4.0 P0 — Project skeleton

Milestone: The empty shell with the shared layout (band, header, footer) runs on staging over HTTPS.

#### R-01 — Repository, build and CI

| Field | Value |
|---|---|
| Phase | P0 |
| Depends on | — |
| Size | L |
| PRD stories | — |
| Screens | — |
| Flows | — |
| ADRs | 0002, 0003, 0004 |
| Register Must rows (1) | NFR-039 |
| Status | Checks met (2026-11-28): CI green on PR #59; probe PRs #60 to #62 failed as expected (module boundary, API drift, fake secret) and were closed; awaiting the product owner's review and merge |

**Builds.** New layout on the rewrite branch: `backend/`, `frontend/`, `docs/`, `.github/`; the discarded `apps/`, `packages/`, pnpm and Turborepo files are not carried over (they stay in the git history). Spring Boot backend with one top-level package per area (`accounts`, `schools`, `submissions`, `airquality`, `handbook`, `feedback`, `dashboard`, `help`, `notifications`, `staff`, `shared`). Angular frontend with lazy-loaded routes. Multi-stage Docker image: the Angular build is served by Spring Boot; any path that is not `/api/**` or a static file returns `index.html`; hashed assets are cached long, `index.html` is not cached. Flyway with an empty baseline; Hibernate never creates tables. Testcontainers PostgreSQL in tests. OpenAPI generated from the code and committed as `backend/openapi.json`; the TypeScript client is generated during the frontend build. GitHub Actions on every pull request: backend tests, frontend tests, OpenAPI drift check, architecture test of module boundaries, secret scan. A local mail catcher for development.

**Set-up checks.** Choose and record the build tool and the versions of Java, Spring Boot and Angular (ADR 0002); choose the OpenAPI client generator (ADR 0002); fix the PostgreSQL major version used by tests, the same as on Railway (ADR 0004, ADR 0007).

**Notes.** NFR-039 is cross-cutting: every later package adds tests for the rules of its rows (§2.3).

**Set-up record (2026-11-28).** Maven 3.10.2 through the wrapper; Java 25; Spring Boot 4.2.0; springdoc-openapi 3.2.1; ArchUnit 1.5.1; Angular 22.3 with Vitest; OpenAPI client generator ng-openapi-gen 1.1.0; PostgreSQL 18 (tests and Railway); gitleaks 8.30.1, scanning the commits of each change and the current files, not the history before the rewrite (`DEC-194`); Mailpit as local mail catcher. Root package `org.airconnecthanoi`. Locally: the image serves an Angular route on reload; a module reaching into another module's `internal` package, an API change without regenerating `openapi.json` and a fake secret each fail their check; the `vi-x-icu` collation exists in `postgres:18` and sorts Đ after D.

**Done when.** Three test pull requests fail CI: one with a module using another module's repository, one changing the API without regenerating `openapi.json`, one with a fake secret. A clean pull request passes. The Docker image, run locally, serves an Angular route on reload (first part of the ADR 0003 confirmation).

#### R-02 — Staging environment, security headers and demonstrator mode

| Field | Value |
|---|---|
| Phase | P0 |
| Depends on | R-01 |
| Size | M |
| PRD stories | §4.1 #8 |
| Screens | — |
| Flows | — |
| ADRs | 0002, 0003, 0004, 0006, 0010 |
| Register Must rows (3) | NFR-002, NFR-009, NFR-025 |
| Status | In progress: security headers and demonstrator mode built (PR #63); staging on Google Cloud described in Terraform, waiting for the product owner's first apply |

**Builds.** *Amended by `DEC-199` (ADR 0010):* a Google Cloud project for staging, described in Terraform (`infra/gcp`): Cloud Run service and Cloud SQL for PostgreSQL 18 in Singapore, secrets in Secret Manager, Cloud Scheduler calling the job endpoints with an OIDC token, deployment from GitHub Actions after CI passes through Workload Identity Federation, HTTPS on the `*.run.app` address. Security headers: content security policy (own origin plus the map-tile host), HSTS, frame protection, `X-Content-Type-Options: nosniff`. Server-side input validation and one error format. Demonstrator mode as one configuration value read through one shared component (ADR 0002). While the mode is on: `X-Robots-Tag: noindex` on every response and the demonstrator label in the Open Graph tags of `index.html`. A public health endpoint (used by the uptime check in R-41). Fonts, icons and images are served by the platform; no third-party script.

**Set-up checks.** *Amended by `DEC-199`:* the checks of ADR 0010 "Confirmation", listed in `infra/gcp/README.md`: the `vi-x-icu` collation on Cloud SQL (if missing, use the Java sort-key fallback of ADR 0004 and record it); a job call refused without its token and accepted with it; the cold start measured; budget alert at 16 USD and the Cloud Run spend cap set (NFR-040).

**Notes.** The demonstrator-mode switch is built here; FR-ACC-038 (the complete set of demonstrator mechanisms) is closed in R-37. NFR-009 and NFR-025 are cross-cutting (§2.3).

**Set-up record (2026-12-05).** Security headers through Spring Security plus a per-request CSP nonce; demonstrator mode read through `DemonstratorMode`; errors as Problem Details; HTML sent with `charset=UTF-8`. Checked locally: the same image sends `X-Robots-Tag` and the preview label with the mode on and neither with it off; the page renders under the content security policy in Chrome. The Railway staging (Terraform, deployment workflow) prepared on 2026-11-28 was removed on 2026-12-05: the product owner moves hosting to Google Cloud Platform and will decide it in a new ADR before P1; the staging part of this package is done then.

**Done when.** The staging URL answers over HTTPS with the security headers; with demonstrator mode on it sends `X-Robots-Tag: noindex` and the label in the Open Graph tags, with the mode off it does not, without a rebuild (ADR 0003 confirmation). The ICU query result, the region, the log retention and the spending alert and limit are recorded for the go-live checklist (§5.2).

#### R-03 — Shared shell

| Field | Value |
|---|---|
| Phase | P0 |
| Depends on | R-01, R-02 |
| Size | M |
| PRD stories | — |
| Screens | **Home** |
| Flows | — |
| ADRs | 0003, 0004 |
| Register Must rows (7) | NFR-041, NFR-042, NFR-043, NFR-045, NFR-047, NFR-049, NFR-055 |
| Status | Not started |

**Builds.** The shared shell of the approved wireframes: demonstrator band (mode on), header with logo and main navigation (entries appear as their pages are built; complete in R-29), user-menu placeholder, footer frame (final content in R-40), mobile menu. Layout from 360 px, mobile first; focus styles; skip link; keyboard navigation; colour tokens that meet WCAG 1.4.3 and 1.4.11; bundled fonts with Vietnamese glyphs. English interface strings. One date and time format (day / month / year, 24-hour, Asia/Ho_Chi_Minh). Backend: all text input normalised to Unicode NFC; length limits count characters. An automated accessibility check in the frontend tests. Placeholder **Home** page and not-found page.

**Notes.** All rows of this package are cross-cutting (§2.3).

**Done when.** **P0 milestone.** On staging, over HTTPS, the empty shell shows the band, header and footer on the placeholder Home; it works at 360 px and with the keyboard only; contrast is checked; a test date shows as dd/mm/yyyy in Hanoi time; a test text with decomposed Vietnamese characters is stored in NFC.

### 4.0D Phase D — Design completion (`DEC-195`)

Added on 2026-12-05. No register row is built in this phase; it produces the
designs the packages of P1 to P8 follow. Coding resumes with P1 once D-1 to
D-4 are approved and the hosting ADR is accepted. Each item is reviewed and
approved by the product owner before the next starts.
*Amended by `DEC-200`: the backend of P1 (R-04 to R-08) is coded now, locally;
their screens and the R-03 colours and font follow the approved D-2 designs.
No hosting work until the product owner opens that phase.*

| Item | Content | Built from | Approved when |
|---|---|---|---|
| **D-1** Physical database schema — **approved** (`DEC-196`, [schema](../architecture/database-schema.md)) | Tables, columns and types, keys, constraints, indexes and Flyway migration order for the whole domain model; Vietnamese collation and normalised search columns (ADR 0004); files in PostgreSQL (ADR 0005) | Domain model v2.2, roles and permissions, ADR 0004 to 0006 | Every entity and lifecycle of the domain model has its tables and constraints |
| **D-2** Design system and mockups | Colours (including pollution levels), typography, spacing, components (buttons, fields, cards, tables, alerts, navigation); high-fidelity mockups of Home, School map, School page, Personal dashboard and one form, at 360 px and 1200 px | Approved wireframes v1.0, NFR-041 to NFR-049 | The product owner approves the mockups; the R-03 tokens are replaced by the design system |
| **D-3** Test plan — **approved** (`DEC-197`, [test plan](../architecture/test-plan.md)) | Test levels (unit, integration, end-to-end, accessibility), what each package must cover, how acceptance is shown and recorded | Definition of Done (§2.5), NFR-039, NFR-041 | Approved by the product owner |
| **D-4** API contract of P1 — **approved** (`DEC-198`, [API contract](../api/README.md)) | OpenAPI description of the endpoints of R-04 to R-08, written before their code; later phases one phase ahead | PRD, user flows, register rows of P1, ADR 0002, ADR 0009 | Approved by the product owner; the generated `openapi.json` must match it |

Risk: the mockups are reviewed by the product owner only, not by outside
users (`DEC-195`).

### 4.1 P1 — Accounts and access

Milestone: A person registers, receives the email, confirms it and signs in; an administrator grants a staff role, which shows in the audit log.

#### R-04 — Email sending

| Field | Value |
|---|---|
| Phase | P1 |
| Depends on | R-02 |
| Size | L |
| PRD stories | §4.4 #1, §4.4 #7 |
| Screens | — |
| Flows | — |
| ADRs | 0006, 0008, 0010 |
| Register Must rows (8) | FR-NOTIF-003, FR-NOTIF-007, FR-NOTIF-008, FR-NOTIF-009, FR-NOTIF-046, NFR-027, NFR-028, NFR-031 |
| Status | Backend done (2026-12-06), checked locally; the set-up checks and reading bounces from the provider wait for the hosting phase (`DEC-200`) |

**Builds.** The scheduler base of ADR 0006: Spring scheduled methods in the `Asia/Ho_Chi_Minh` zone, a PostgreSQL lock so one instance runs a job at a time, a job-run record per run, no replay of missed runs. One email component: outbox written in the same transaction as the event; dispatcher every minute with retries at increasing delays; email send log with masked addresses. Three kinds of email (account and security, workflow, alert). English templates; Vietnamese names kept. Sender "AirConnect Hanoi" from a no-reply address on the team's domain. Content rule: kind of event, school or item, link to the platform, no user-written text. In demonstrator mode: "[Demonstrator]" mark and the allow-list (environment variable) — any other address is refused and logged. Blocked-address list stored as a one-way hash. Job reading Scaleway's delivery status every 15 minutes and blocking hard-bounced or spam-reported addresses. `List-Unsubscribe` headers are prepared (links in R-07).

*Amended by `DEC-199` and `DEC-200`: emails are sent right after their transaction commits and retried by the 5-minute scheduled call (ADR 0008 as amended); bounces are read every hour, built with the provider in the hosting phase; the scheduler base is the job endpoints of R-02, and locally an in-application scheduler runs the same cadences.*

**Set-up checks.** *Done in the hosting phase (`DEC-200`).* Register the team's .org or .com domain (needed now for sender authentication; it is pointed at production in R-41). Scaleway project in `fr-par`, Essential plan; SMTP and API credentials as environment variables. DNS: SPF and DKIM from Scaleway, DMARC with policy `none`. Check the exact Scaleway API fields that report a hard bounce and a spam complaint, and whether webhooks have left beta (ADR 0008, not verified).

**Notes.** FR-NOTIF-003, FR-NOTIF-007 and FR-NOTIF-009 are cross-cutting (§2.3). The emails of each workflow are built in that workflow's package.

**Set-up record (2026-12-06).** Spring Mail (SMTP), ShedLock 7.12.0 (lock table `shedlock`), Mailpit v1.34.1 in tests. Retries after 5 min, 15 min, 1 h and 4 h, then *failed* (5 attempts, product owner 2026-12-06). Address hashes are HMAC-SHA-256 with the secret `AIRCONNECT_EMAIL_ADDRESS_HASH_KEY`; the application does not start without it. Allow-list in `AIRCONNECT_EMAIL_ALLOW_LIST`. Left to later packages: the check of the recipient's email settings and the `List-Unsubscribe` headers (R-07, with the settings and unsubscribe links; the outbox gets its link column then, schema first); `scheduled_job_run` is filled from R-10. Checked locally with Docker Compose: migrations V2 and V3 applied on PostgreSQL 18; an allow-listed email reached Mailpit as "AirConnect Hanoi" with the "[Demonstrator]" mark and footer; an address outside the allow-list was refused and logged masked.

**Done when.** From staging, a test email reaches a team inbox with SPF, DKIM and DMARC passing and "[Demonstrator]" in the subject; an address not on the allow-list is refused and logged; a test bounce puts the address on the blocked list and later sends to it are refused (ADR 0008 confirmation, first three items). A test shows that a job holding the lock is not started twice (ADR 0006).

#### R-05 — Registration and email verification

| Field | Value |
|---|---|
| Phase | P1 |
| Depends on | R-03, R-04 |
| Size | M |
| PRD stories | §4.1 #1 |
| Screens | **Registration**, **Email verification**, **Sign-in** |
| Flows | UF-07 |
| ADRs | 0004, 0008 |
| Register Must rows (10) | FR-ACC-003, FR-ACC-004, FR-ACC-005, FR-ACC-006, FR-ACC-007, FR-ACC-008, FR-ACC-009, FR-ACC-015, NFR-007, NFR-017 |
| Status | Backend done (2026-12-06), checked locally; screens wait for D-2 (`DEC-200`) |

**Builds.** Account with the profile fields of FR-ACC-009 only. Registration form: email, password, display name, date of birth checked for 16+ and never stored (age-confirmation record with its date), privacy-notice acceptance never pre-ticked and recorded with the notice version (a draft notice on staging; final text in R-40). Password rules (8 characters, at least 64 allowed, no composition rules, common and breached passwords refused from a list bundled with the backend) and Argon2id (19 MiB, t = 2, p = 1). One account per address, with answers that never reveal whether an address has an account. Verification email with a 48-hour single-use link; account usable only after verification; general-user role. Resend limited to 3 per hour per account (first use of the rate-limit mechanism). In demonstrator mode, registration only with an allow-listed address; such accounts are labelled test accounts; anyone else sees "Demonstrator — forms are limited to test accounts".

**Set-up checks.** Decide where rate limits are counted, PostgreSQL or memory (ADR 0004, "decided with the skeleton").

**Notes.** Built here but closed later: link lifetimes NFR-020 (R-13, invitations), rate limits NFR-021 (R-32), the demonstrator limits on forms NFR-001 (R-32), consent records NFR-006 (R-34), automatic test-account label FR-ACC-036 (R-08). NFR-007 is cross-cutting (§2.3).

**Set-up record (2026-12-06).** Decisions of the product owner: rate limits per network address counted in memory by each instance, 10 requests an hour per endpoint (at most doubled with two instances; reviewed in R-32); common passwords from the 100,000 most used passwords of the UK NCSC (SecLists, MIT licence), entries of 8 characters or more, compared ignoring case; the backend text rules built for R-03 (NFC normalisation, `@CharacterLength`) are delivered with this package. Argon2id through Spring Security with Bouncy Castle 1.87. "Send a new link" counts the links of the last hour other than the registration's own (3 at most, NFR-021). The verification link is `/email-verification#token=…`: the token stays in the browser and never reaches a server log. CSRF: the `XSRF-TOKEN` cookie and `X-XSRF-TOKEN` header of ADR 0009 (Spring Security's SPA set-up). The demonstrator allow-list is the email allow-list (`AIRCONNECT_EMAIL_ALLOW_LIST`). A test compares the implemented operations with the approved contract (`docs/api/p1.openapi.yaml`). Checked locally with Docker Compose: registration, neutral second registration, under-16 and common-password refusals, demonstrator refusal, the email in Mailpit, verification, and refusal of a used link.

**Done when.** On staging, an allow-listed address registers, receives the verification email, confirms it and can sign in; a date of birth under 16 is refused and no birth date is in the database; a second registration with the same address gets the neutral answer; a common password is refused; a non-allow-listed address sees the demonstrator message.

#### R-06 — Sign-in, sessions and password reset

| Field | Value |
|---|---|
| Phase | P1 |
| Depends on | R-05 |
| Size | L |
| PRD stories | §4.1 #2, §4.4 #2 |
| Screens | **Sign-in**, **Password reset request**, **Set new password** |
| Flows | UF-08 |
| ADRs | 0004, 0006, 0009 |
| Register Must rows (5) | FR-ACC-012, FR-ACC-013, FR-ACC-014, NFR-018, NFR-019 |
| Status | Backend and the Angular refresh interceptor done (2026-12-06), checked locally; screens wait for D-2 (`DEC-200`) |

**Builds.** Sessions of ADR 0009: 15-minute JWT access token (HMAC-SHA256, secret as environment variable) and an opaque, rotating refresh token stored as a hash with its family; cookies `__Host-ACCESS` and `__Secure-REFRESH` (HttpOnly, Secure, SameSite=Lax); CSRF protection with `XSRF-TOKEN`; lifetimes ("remember me" 30 days from sign-in; without it a browser-session cookie and 24 hours without refresh; staff 12 hours, 2 hours without refresh); reuse detection with the 10-second grace period. Every request checks the token version and reads status and roles from PostgreSQL; permissions checked on the server, denied by default. Angular interceptor sharing one refresh. Sign-out. Password reset: neutral answer, 3 requests per hour per address, 1-hour single-use link, reset ends every session and does not sign in. Temporary lock of 15 minutes after 10 failed sign-ins, with the notice email, lifted by a reset. "Password changed" and "temporary lock" emails. Expired and revoked refresh tokens deleted by a daily job.

**Set-up checks.** Signing secret of at least 256 bits per environment (ADR 0009).

**Notes.** NFR-019 is cross-cutting (§2.3). FR-NOTIF-011 (all account and security emails) is closed in R-13; the retention rules of NFR-012 in R-39.

**Set-up record (2026-12-06).** Decisions of the product owner: limits per network address raised for school networks shared by a class (60 an hour for registration, new links and reset requests; 100 an hour for sign-in); a reset link is sent only to an active account (a temporarily locked one included); the Angular interceptor is built with this package. `role_grant` is created here (staff lifetimes); roles are granted through R-08. The access token also carries its session's refresh family, checked on every request, so that sign-out and a detected reuse end the access token at once (ADR 0009 confirmation "sign-out makes both cookies useless"). Every `/api` path needs a signed-in account unless listed as public (`SecurityConfig`). New secret `AIRCONNECT_JWT_SECRET` (at least 256 bits); the application does not start without it. Until their tables exist, the session info gives `unreadNotifications` 0 (R-07) and `representedSchoolId` null (R-13). The daily clean-up of sessions is the first run recorded in `scheduled_job_run` (job `retention`). Checked locally with Docker Compose: sign-in with "remember me" (cookie attributes), session info, refresh, sign-out refusing both cookies, lock after 10 failures with its email, reset from the emailed link, sign-in with the new password.

**Done when.** The ADR 0009 confirmation tests pass in CI (cookie attributes, CSRF refusal, revocation after password change or suspension, reuse detection and grace period, staff 2-hour and 12-hour limits, 30 days with "remember me", sign-out). On staging: sign in with "remember me", sign out, reset a password from the emailed link; the 11th failed sign-in locks the account for 15 minutes and sends the notice.

#### R-07 — Notification list, dashboard frame and My account

| Field | Value |
|---|---|
| Phase | P1 |
| Depends on | R-06 |
| Size | L |
| PRD stories | M6 #1, M6 #9, §4.1 #3, §4.4 #1, §4.4 #2, §4.4 #4, §4.4 #6 |
| Screens | **Personal dashboard**, **My account**, **Email settings**, **Unsubscribe page**, **Email verification** |
| Flows | UF-08, UF-09, UF-10 |
| ADRs | 0008, 0009 |
| Register Must rows (11) | FR-ACC-029, FR-ACC-034, FR-DASH-001, FR-NOTIF-001, FR-NOTIF-002, FR-NOTIF-004, FR-NOTIF-005, FR-NOTIF-006, FR-NOTIF-015, FR-NOTIF-040, FR-NOTIF-045 |
| Status | Backend done (2026-12-06), checked locally; screens wait for D-2 (`DEC-200`) |

**Builds.** Notification service used by every module: a list item for every notified event, and an email at once when the recipient has something to do (only two channels). Bell with unread count, "mark all as read", each item linking to its page; a link from an email asks the person to sign in first. **Personal dashboard** as the landing page after sign-in, with the notification list and links by role (blocks come in R-26). **My account**: all data held about the account; change display name, password (current password required; this session kept, others ended) and email (new address verified, "email address changed" sent to the former one); delete the account after confirmation (profile, notifications and settings erased; deletion email; nothing sent afterwards). **Email settings**: the four workflow groups and the alert email; consent record (date, channel, wording) for each alert opt-in and withdrawal. **Unsubscribe page**: one-click, no sign-in, token that does not expire; `List-Unsubscribe-Post`.

**Notes.** The effects of deleting an account on the data of later modules are added by each package and closed with FR-ACC-031 in R-34. The full content of the notification list (FR-DASH-020) is closed in R-34. FR-NOTIF-002 and FR-NOTIF-040 are cross-cutting (§2.3).

**Set-up record (2026-12-06).** Decisions of the product owner: the unsubscribe token is computed from the server's key (HMAC of account and group, with `AIRCONNECT_EMAIL_ADDRESS_HASH_KEY` under its own prefix), so every email of a group carries the same link that never expires while only its SHA-256 is stored; in demonstrator mode a change of address outside the allow-list is refused at once (`400`, field `newEmail`, code `DEMONSTRATOR_FORMS_LIMITED`). Also built here, moved from R-04: the `List-Unsubscribe` and `List-Unsubscribe-Post` headers (RFC 8058) on workflow and alert emails, and the check of the recipient's email settings just before sending (an email of a group switched off is recorded as *dropped*). The account and security events of R-06 (password reset, password changed, temporary lock) now appear in the notification list of an active account, as the catalogue says; each package adds its event codes to `notification_event_type_check` and its texts to the backend's templates. The email to the former address after a change of address uses the code `email_changed`, added to the catalogue of the schema (§5.9). The deletion email is queued without a link to the deleted account, so it is not erased with it. Linked and represented schools are null until R-09 and R-13. Checked locally with Docker Compose: "My account" data and display name, alert opt-in and withdrawal with two consent records, demonstrator refusal of a change of address, password change with its email and notification, unread count and "mark all as read", deletion with its email, and a new registration with the same address.

**Done when.** On staging, a test user changes display name, password (another browser is signed out) and email (the new address is verified, the former one notified); switches the alert email on and off, and two consent records show it; uses an unsubscribe link without signing in; sees the unread count and "mark all as read"; deletes the account, receives the deletion email, and the address can register again.

#### R-08 — Staff roles, account administration, audit log and test accounts

| Field | Value |
|---|---|
| Phase | P1 |
| Depends on | R-06, R-07 |
| Size | L |
| PRD stories | §4.1 #4, §4.1 #7, §4.5 #1, §4.5 #3, §4.5 #8 |
| Screens | **Staff area**, **Account administration**, **Audit log**, **My account**, **Registration** |
| Flows | UF-28, UF-30, UF-32 |
| ADRs | 0002, 0007, 0009 |
| Register Must rows (16) | FR-ACC-011, FR-ACC-016, FR-ACC-017, FR-ACC-018, FR-ACC-020, FR-ACC-030, FR-ACC-033, FR-ACC-036, FR-ADM-001, FR-ADM-021, FR-ADM-023, FR-ADM-040, FR-ADM-041, FR-ADM-042, FR-NOTIF-014, NFR-026 |
| Status | Backend done (2026-12-06), checked locally with the P1 milestone scenario; screens wait for D-2 (`DEC-200`) |

**Builds.** Roles: general user plus editor, moderator, operator and administrator, several at once, adding to the general-user role. First administrator created by an installation command with a one-time password, never through the public interface; the last administrator keeps the role and cannot delete their account. **Staff area** reached from the dashboard, one section per role held. **Account administration**: search by email (display name, roles, creation date, last sign-in), grant and remove staff roles, suspend with a kept reason, reinstate, delete with a reason category; token version incremented on role removal, suspension and deletion. A suspended account cannot sign in and receives only account and security emails. Staff give up their own role from **My account**. **Audit log**: append-only entries (who, what, when, which item; no user-written text), read by administrators only, with filters; a deleted staff account keeps its role and an internal identifier in its entries. Test accounts created and labelled by administrators; allow-listed registrations labelled automatically.

**Set-up checks.** NFR-026: the first administrator's one-time password is generated at installation and never committed.

**Notes.** Notifications of role and suspension changes are built here; FR-NOTIF-012 is closed in R-13 with the representative role. The linked-school column of the account search comes with FR-ADM-022 in R-26. The suspension message of FR-ACC-035 is closed in R-32. FR-ACC-011 and FR-ADM-040 are cross-cutting (§2.3): every later package logs its staff actions. FR-ACC-032 (test accounts for every role, including the representative role held within a session) is closed in R-37.

**Set-up record (2026-12-06).** Decisions of the product owner: the installation command (`--airconnect.install.first-admin=<email>`, e.g. through `docker compose run --rm app`) creates the first administrator and prints once a "set your password" link valid 48 hours, so no password exists in clear (NFR-026); it refuses when an administrator exists. A staff member who gives up a role keeps the current session, renewed; the others end. An administrator cannot suspend their own account nor the last administrator (`400`). Test accounts created by an administrator get the same 48-hour link, which also confirms the address; in demonstrator mode their address must be on the allow-list, as decided in R-07. The audit-log writer is shared (`shared.audit.AuditLog`) so that every later package logs its staff actions; a database trigger refuses any change or deletion of an entry. Every `/api/admin` path needs the administrator role. A suspended account receives only account and security emails. Left for the package that creates the first staff queue items: giving back the items taken by a person whose role is removed. Test-account creation is not an audit action of §5.6. With this package every operation of the P1 contract is implemented and compared with it. Checked locally with Docker Compose, following the P1 milestone: installation command (and its refusal the second time), administrator's password from the link, registration and confirmation of a person, `403` on the audit log for a non-administrator, search and grant of the moderator role, the role in the person's session, the grant in the audit log, `409 LAST_ADMINISTRATOR` on giving up the last administrator role, suspension refusing the session at once and blocking sign-in, and the emails of each step.

**Done when.** **P1 milestone.** On staging: a person registers, confirms the email and signs in; the first administrator, created by the installation command, grants the moderator role to that test account; the person sees the Staff area and the grant is in the audit log; suspending the account signs it out at once and blocks sign-in; the last administrator cannot remove their own role; a non-administrator gets 403 on the audit log.

### 4.2 P2 — Schools and air quality

Milestone: The map shows the imported schools; each school page shows its nearest station with hourly air-quality data.

#### R-09 — Reference lists, school records and import

| Field | Value |
|---|---|
| Phase | P2 |
| Depends on | R-08 |
| Size | L |
| PRD stories | §4.2 #1, §4.2 #2, §4.5 #5 |
| Screens | **Reference lists**, **School administration**, **School import** |
| Flows | UF-29 |
| ADRs | 0004 |
| Register Must rows (14) | FR-ADM-027, FR-ADM-028, FR-ADM-031, FR-NOTIF-044, FR-SCH-001, FR-SCH-002, FR-SCH-003, FR-SCH-004, FR-SCH-005, FR-SCH-006, FR-SCH-010, FR-SCH-014, FR-SCH-022, FR-SCH-027 |
| Status | Backend done (2026-12-07), checked locally with fictitious schools; screens wait for D-2 (`DEC-200`); the import of the demonstrator schools waits for Q-05 |

**Builds.** Fixed reference data in migrations: the 126 wards / communes in force since 2025-07-01, three school levels, three ownership types, five article types. Managed lists (**Reference lists**): difficulty categories, pollution-cause types and forwarded-to units — add, rename, retire, reinstate, never delete. School record (FR-SCH-001) with optional official code (unique when present), optional general email and phone (the school's own), optional location and a source note. **School administration**: create, edit directly, deactivate and reactivate (record level; effects on later modules are added by each package and closed with FR-SCH-011 in R-34). **School import**: template, upload, validation, preview of new and duplicate records (same code, or same name, ward / commune and level), import. No path from a school record's email to the email component. Name columns sorted with the Vietnamese collation.

**Set-up checks.** ADR 0004 confirmation, first half: a CI test shows "Đ" sorted after "D" (or the fallback sort key).

**Notes.** Prerequisite: the owner chooses the two or three wards / communes of the demonstrator (Q-05) and prepares the spreadsheet from public sources, noting the source of each record. FR-ADM-031 is complete here: the lists are managed; their use comes with FR-SUB-019 (R-20) and FR-ADM-013 (R-30).

**Set-up record (2026-12-07).** The 126 units come from Resolution 1656/NQ-UBTVQH15 (16 June 2025), Article 1, in the order of its clauses, stored with their type ("Phường …", "Xã …"); clauses 1 to 115 were checked against the text of the resolution, and the product owner checks the names of clauses 116 to 126 against the official text before this package is merged. The import reads CSV with Apache Commons CSV 1.14.1 (product owner, 2026-12-07); the template carries the byte-order mark so that Excel opens it in UTF-8; the import accepts unit names with or without "phường" / "xã" and without diacritics. The six initial difficulty categories and five pollution-cause types are loaded in English, the interface language; the forwarded-to units start empty. The search copies of names and addresses are computed by `SearchText` (lower case, no diacritics, đ → d). Checked: a CI test shows "Đ" sorted after "D" on PostgreSQL 18 (ADR 0004 confirmation, first half); locally with Docker Compose, the 126 units in Vietnamese order, a preview and import of a fictitious spreadsheet with a planted duplicate, a search without diacritics, and the audit entries.

**Done when.** On staging, an administrator imports the demonstrator spreadsheet (30–60 schools of the chosen wards) after a preview that flags a planted duplicate; lists sort Vietnamese names correctly; a retired pollution-cause type leaves the choices and can be reinstated; every school record shows its source; the changes are in the audit log.

#### R-10 — Air-quality ingestion, stations and status page

| Field | Value |
|---|---|
| Phase | P2 |
| Depends on | R-04, R-07, R-08 |
| Size | L |
| PRD stories | §4.3 #3, §4.3 #5, §4.5 #5, §4.5 #9 |
| Screens | **Monitoring stations**, **Status page** |
| Flows | UF-29, UF-30 |
| ADRs | 0004, 0006 |
| Register Must rows (8) | FR-ADM-049, FR-AQ-001, FR-AQ-002, FR-AQ-007, FR-AQ-008, FR-AQ-009, FR-AQ-022, NFR-029 |
| Status | Not started |

**Builds.** AQICN client behind a source abstraction; API token as environment variable. Hourly fetch job, idempotent (a reading already stored for a station and time is not stored twice), with a job-run record. Stations from the source (name, type, location); **Monitoring stations**: administrators hide a faulty station and show it again (logged). Readings stored with source, index, station, type, location, time and averaging period. Reference data: VN_AQI levels, US EPA categories with their descriptions, sources. Hourly history kept. **Status page**, first version: last successful fetch, stations reporting and stations older than 2 hours, failed emails with masked addresses. Hourly check notifying administrators (list and email) when the feed has failed for more than 3 hours or email failures are frequent (5 in one hour or more than 10 % in 24 hours).

**Set-up checks.** ADR 0006 confirmation: the Status page shows the last run of the fetch job.

**Notes.** FR-ADM-032 closes in R-11, where hiding a station removes it from the headline selection and recomputes nearest stations. **Prerequisite (owner):** the WAQI notification is updated for the rewrite and sent before this package is deployed to staging (§3, Q-02). The alert-check line of the Status page is added with FR-ADM-048 in R-27. NFR-014 (keeping history 2 years) is closed by the retention job in R-39; NFR-053 (no air-quality figures in exports) in R-38.

**Done when.** The WAQI notification has been sent and its date is recorded. On staging, readings of the Hanoi stations arrive every hour and the Status page shows the last fetch; a manual re-run stores no duplicate; a simulated feed failure of more than 3 hours notifies administrators by list and email; an administrator hides a station and shows it again, and both actions are in the audit log.

#### R-11 — Air-quality display rules and nearest station

| Field | Value |
|---|---|
| Phase | P2 |
| Depends on | R-09, R-10 |
| Size | M |
| PRD stories | §4.3 #1, §4.3 #2, §4.3 #3, §4.3 #4, M2 #7, §4.5 #5 |
| Screens | **School page**, **Monitoring stations** |
| Flows | UF-01, UF-02, UF-29 |
| ADRs | 0004 |
| Register Must rows (15) | FR-ADM-032, FR-AQ-003, FR-AQ-004, FR-AQ-005, FR-AQ-006, FR-AQ-012, FR-AQ-014, FR-AQ-015, FR-AQ-016, FR-AQ-017, FR-AQ-020, FR-AQ-021, FR-AQ-025, FR-AQ-026, FR-AQ-027 |
| Status | Not started |

**Builds.** One shared air-quality value component used by every screen: value, index label ("US AQI — AQICN" for interim values, never converted or called VN_AQI), level label and colour of its own index, time of measurement in Hanoi time, averaging period when known, attribution of WAQI and the originating agency, and the health text — VN_AQI child-focused advice labelled "Draft — not yet reviewed by experts" citing the Ministry of Health advice and CV 5095/SGDĐT, or the US EPA description citing EPA. A value older than 2 hours is greyed with its time, without colour or health text; "No recent data" when nothing is recent. Sources never combined; no value interpolated or presented as measured at a school. Nearest station by straight-line distance (haversine in Java), stored on the school, recomputed when the station list or the school's location changes; name, type, distance and a warning beyond 10 km. Headline-station selection (highest up-to-date value) as a service, reused by R-26 and R-36. A station hidden on Monitoring stations (R-10) leaves the public lists and the headline selection, and nearest stations are recomputed. Initial health texts loaded as reference content (editable from R-25), consistent with the 151 and 301 thresholds.

**Notes.** The city-level display of FR-AQ-019 is closed where it is first shown, the dashboard without a linked school (R-26); the home uses it in R-36.

**Done when.** Unit tests cover the 2-hour limit, the recomputation of the nearest station and the 10 km warning. On staging, a school page shows its nearest station, distance and latest value labelled "US AQI — AQICN" with level, time, attribution and EPA text; a station without a reading for over 2 hours shows greyed with its time; hiding the nearest station of a school moves the school to its next nearest station, and showing it again moves it back.

#### R-12 — School map and school page (public parts)

| Field | Value |
|---|---|
| Phase | P2 |
| Depends on | R-09, R-11 |
| Size | L |
| PRD stories | M2 #1, M2 #3, M2 #4, M2 #6, M2 #7 |
| Screens | **School map**, **School page** |
| Flows | UF-02 |
| ADRs | 0003, 0004 |
| Register Must rows (12) | FR-MAP-001, FR-MAP-002, FR-MAP-004, FR-MAP-005, FR-MAP-011, FR-MAP-013, FR-MAP-019, FR-MAP-022, FR-SCH-021, FR-SCH-024, NFR-048, NFR-052 |
| Status | Not started |

**Builds.** **School map** with tiles from `tile.openstreetmap.org` under the OSM tile policy (no `{s}` subdomains, linked attribution, no prefetching); the map library loaded only by this page; marker icons served by the platform. Markers of the schools shown (in demonstrator mode the real schools without a representative; with the mode off, participating schools, which come with R-13); the notice "participating schools only, not a complete list, independent platform"; in demonstrator mode each real school labelled "Public information only — this school does not report on the platform". List next to the map with the number of results, sorted by name in Vietnamese order, usable as the keyboard alternative; search by name, address and ward / commune without diacritics (normalised copy). On phones the map keeps its list and search. **School page** with its own URL, the public school information and the nearest-station block of R-11.

**Set-up checks.** ADR 0004 confirmation, second half: a CI test shows a search for `truong thcs` finding "Trường THCS …".

**Notes.** Marker colours, the legend, group filters and the completion score come with R-18. NFR-048 is cross-cutting for sorting and search (§2.3).

**Done when.** **P2 milestone.** On staging, the map shows the imported schools with the notice and the OSM attribution; a search for "truong thcs" finds the matching schools; each school page shows its public information and its nearest station's hourly value with source, index and time; the page works at 360 px and with the keyboard through the list.

### 4.3 P3 — School progress loop (M5)

Milestone: **Core demonstration:** a school sends updates, a moderator verifies them, and the map and school page show the verified statuses and the completion score.

#### R-13 — Representative invitations

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-05, R-08, R-09 |
| Size | L |
| PRD stories | §4.1 #5, §4.4 #2, §4.5 #4 |
| Screens | **School administration**, **Invitation acceptance**, **Registration**, **Sign-in** |
| Flows | UF-13 |
| ADRs | 0008 |
| Register Must rows (13) | FR-ACC-021, FR-ACC-022, FR-ACC-023, FR-ACC-024, FR-ACC-025, FR-ACC-026, FR-ADM-024, FR-ADM-025, FR-ADM-026, FR-NOTIF-011, FR-NOTIF-012, FR-SCH-009, NFR-020 |
| Status | Not started |

**Builds.** On **School administration**: representative, pending invitation and its state, recorded confirmation of the person in charge (method from the fixed list, date, note required for "other"). Invitation by email to any address, also without an account; 14-day single-use link; resend keeps the same invitation with a new link; revoke; expiry; at most one pending invitation per school; inviting for a school that has a representative is refused; 20 invitations per day per administrator. **Invitation acceptance** after sign-in or registration. One representative per school and one school per representative; nobody requests or assigns the role to themselves; removal keeps the ended assignment with its dates. A school becomes participating at the first acceptance (date recorded). Notifications when a staff or representative role is granted or removed and when an account is suspended or reinstated. In demonstrator mode the invitation action is hidden (`DEC-189` (8)).

**Notes.** Closes FR-NOTIF-011 (all account and security emails now exist: verification, invitation, reset, password changed, email changed, lock, account deleted) and NFR-020 (verification, reset, invitation and unsubscribe links). The representative role exists in demonstrator mode only within demonstration sessions (R-37), so this package is shown with demonstrator mode off (§2.4, Q-01).

**Done when.** With demonstrator mode off on staging and a fictitious school (§2.4): an administrator records the confirmation and invites a team address; the person registers from the link, accepts, holds the role; the school becomes participating and appears on the map. Resending makes the old link fail; a second invitation for the same school is refused. With the mode on, the invitation action is hidden.

#### R-14 — My school and school situation

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-13 |
| Size | M |
| PRD stories | M5 #1, M1 #7 |
| Screens | **My school**, **School situation form**, **Personal dashboard**, **School page** |
| Flows | UF-14 |
| ADRs | — |
| Register Must rows (4) | FR-ACC-027, FR-HOME-002, FR-SCH-016, FR-SCH-020 |
| Status | Not started |

**Builds.** **My school** for the current representative of an active school only, reached from the dashboard and from a shortcut on the school page; the dashboard links to My school and staff tools by role. **School situation form** with the six items (pupil figures as anonymous aggregates only); sending a school-situation change holding all six items, shown as pending to the representative. A representative never sees users, including users linked to the school.

**Notes.** The moderator's review of the change (FR-SCH-018) comes in R-15; the rule that the situation must be completed before the first submission (FR-SCH-017) in R-17.

**Done when.** On staging (mode off, fictitious school), the representative opens My school from the dashboard and from the school page, completes the six items and sends the change, which shows as pending; another user gets 403 on the school's situation.

#### R-15 — Work queue and review workflow

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-08, R-14 |
| Size | L |
| PRD stories | M5 #4, M5 #5, §4.4 #5, §4.5 #1 |
| Screens | **Staff area**, **Work queue**, **Review item**, **My school** |
| Flows | UF-15, UF-22, UF-31 |
| ADRs | 0008 |
| Register Must rows (13) | FR-ACC-019, FR-ADM-003, FR-ADM-004, FR-ADM-007, FR-ADM-051, FR-NOTIF-019, FR-NOTIF-034, FR-NOTIF-036, FR-SCH-018, FR-SCH-019, FR-SUB-025, FR-SUB-026, FR-SUB-029 |
| Status | Not started |

**Builds.** Generic staff item and **Work queue** per role: oldest first, pending counts, filters by item type, school, overdue and "mine"; overdue after 7 days; take, release, reassign; acting on an untaken item takes it; an item returns to the queue when its assignee loses the role, is suspended or deleted. Conflict of interest: a moderator never sees or is notified of items from the school they represent; a person with several roles sees each item once. New-item notifications to every holder of the role, then to the assignee only. **Review item**: states pending, approved, changes requested, rejected; a reason for the last two; reviewer and date recorded; edit and resend returns the item to pending and adds a new review, keeping the earlier ones. First item kind: the school-situation change, used only once approved and visible only to moderators, operators and the school's representatives. Notifications about a school's items go to its current representative; after a change the new one is told of the pending items passed on.

**Notes.** The queue is built here for every role; FR-ADM-002 (every item kind entering its queue and leaving it when its decision is recorded) and the routing table FR-NOTIF-035 are closed in R-35, with the last item kind, help escalations. Review-outcome notifications are built here for each item kind; FR-NOTIF-016 is closed with the last kind, help offers, in R-33.

**Done when.** On staging (mode off), the test moderator takes the pending school-situation change in the moderators' queue and requests changes with a reason; the representative is notified by list and email, edits and resends; the moderator approves; the review history shows both reviews; a moderator who represents the school does not see the item.

#### R-16 — File uploads

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-15 |
| Size | M |
| PRD stories | M5 #2 |
| Screens | **Submission form** |
| Flows | UF-14 |
| ADRs | 0005 |
| Register Must rows (2) | NFR-008, NFR-023 |
| Status | Not started |

**Builds.** `stored_file` table and one `FileStore` component. Upload endpoint: type checked from the contents, size checked before the upload is read in full (JPEG, PNG, WebP up to 5 MB; PDF up to 10 MB); images decoded and re-encoded, which drops all metadata. Files private until their item is approved; download endpoint checking permissions, with the stored media type, `nosniff`, PDFs as downloads. Videos are links, not uploads. Stored size visible to administrators, to watch the 2 GB trigger of ADR 0005.

**Set-up checks.** Choose the image output format after checking WebP support on the JVM (ADR 0005, "decided with the skeleton").

**Done when.** The ADR 0005 confirmation tests pass: an unapproved file returns 403 or 404 to a visitor; an uploaded image no longer carries EXIF data. Oversized files and files whose contents do not match their name are refused.

#### R-17 — Submissions and per-group review

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-15, R-16 |
| Size | L |
| PRD stories | M5 #2, M5 #4, M5 #5 |
| Screens | **Submission form**, **My school**, **Review item**, **Work queue** |
| Flows | UF-14, UF-15, UF-22 |
| ADRs | 0005 |
| Register Must rows (10) | FR-ACC-028, FR-SCH-017, FR-SUB-004, FR-SUB-005, FR-SUB-007, FR-SUB-008, FR-SUB-009, FR-SUB-011, FR-SUB-024, FR-SUB-030 |
| Status | Not started |

**Builds.** The list of solution groups with the six groups of `DEC-007` as initial reference content (name, description, display order; group 1 marked as the response-scenario group); their management comes in R-19. **Submission form**: one or more current groups; one group update per group (implemented / not yet implemented, optional note, attachments). The first submission is possible only once a school-situation change is pending or approved; a rejected one does not unlock it. Each submission records its date and submitting account, and stays with the school after a change of representative. **My school** lists every submission with, per group, its review state, reason and dates. The moderator reviews each group update separately (approve, request changes, reject with a reason), with a reminder of the checks of FR-SUB-030; each group update can be edited and resent.

**Notes.** Public statuses and the completion score come in R-18; difficulty reports in R-20.

**Done when.** On staging (mode off), the representative sends a submission with two groups — one implemented with an image, one not yet implemented; the moderator approves the first and requests changes on the second; the representative resends; My school shows each group's state, reason and dates.

#### R-18 — Group statuses and completion score on the map and school page

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-12, R-17 |
| Size | L |
| PRD stories | M5 #5, M5 #6, M2 #2, M2 #3, M2 #5, M2 #6 |
| Screens | **School map**, **School page**, **Review item** |
| Flows | UF-02, UF-22 |
| ADRs | — |
| Register Must rows (20) | FR-ADM-006, FR-MAP-006, FR-MAP-007, FR-MAP-008, FR-MAP-009, FR-MAP-012, FR-MAP-015, FR-MAP-016, FR-MAP-020, FR-MAP-021, FR-MAP-025, FR-SCH-023, FR-SUB-012, FR-SUB-013, FR-SUB-014, FR-SUB-016, FR-SUB-017, FR-SUB-018, FR-SUB-027, FR-SUB-033 |
| Status | Not started |

**Builds.** Public group status per current group, set only by approved updates (*not reported* by default; the last verified status stays while a new update is pending), with the date of the last approved update. Completion score = verified current groups / current groups. Markers in four score bands with the percentage as text, and a distinct "No verified group yet" marker, in a palette distinct from the air-quality colours; legend (colours, three statuses, score, meaning of "verified" — never a certification). List cards show the score; nothing is sorted or ranked by score. Filters by group and status (all selected groups must match; several statuses of one group match any). School page: "x of y groups verified (z %)" or "No verified group yet", and per group its status, date, and for implemented groups the approved note and attachments. Only verified information is public. History of submissions, reviews and past statuses for staff; **Review item** shows the school's current verified status and history. In demonstrator mode real schools show *not reported* for every group.

**Done when.** **Core demonstration of the P3 milestone** (shown again at the end of P3, after R-19 to R-21). On staging (mode off, fictitious school): a representative sends updates, a moderator verifies them, and the map marker changes band and shows the percentage; the school page shows "1 of 6 groups verified (17 %)" with the approved note and image; the filter on that group and status finds the school; a pending update never shows. With the mode back on, real schools show *not reported* for every group.

#### R-19 — Solution groups

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-08, R-18 |
| Size | S |
| PRD stories | §4.5 #5 |
| Screens | **Solution groups** |
| Flows | UF-29 |
| ADRs | — |
| Register Must rows (1) | FR-SUB-001 |
| Status | Not started |

**Builds.** The list of groups and the six groups of `DEC-007` are created in R-17. This package adds **Solution groups**: add, rename, edit (name, description, display order), retire and reinstate; group 1, the response-scenario group, cannot be retired; a reinstated group shows each school's last approved status again. Changes logged.

**Notes.** Placed after R-18 because a reinstated group must show the schools' last approved statuses. The effects of retiring a group on the data of later modules are added by each package and closed with FR-SUB-002 in R-34.

**Done when.** On staging the six groups appear in order; group 1 cannot be retired; a group with a verified status at the fictitious school is retired (it leaves the map and the score) and reinstated (the school's last approved status shows again); each change is in the audit log.

#### R-20 — Difficulty reports and operator follow-up

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-15, R-17 |
| Size | M |
| PRD stories | M5 #3, M5 #8 |
| Screens | **Submission form**, **Difficulty report follow-up**, **Work queue** |
| Flows | UF-25 |
| ADRs | — |
| Register Must rows (7) | FR-NOTIF-042, FR-SUB-006, FR-SUB-015, FR-SUB-019, FR-SUB-020, FR-SUB-021, FR-SUB-022 |
| Status | Not started |

**Builds.** Difficulty report on a group stated *not yet implemented*: one or more categories from the managed list and an optional description. It reaches the operators' queue when the submission is sent, without waiting for review, stays whatever the review outcome, and is updated when the group update is resent. **Difficulty report follow-up**: open, contacted, closed with a dated log of notes; reopening creates a new queue item. Visible only to operators, moderators and the school's representatives; administrators cannot open reports. Notes of *not yet implemented* groups visible only to moderators and the representatives. Notifications about these items go only to those roles and the school.

**Notes.** Counts of difficulty reports for administrators come with the analytics of FR-ADM-044 (R-38). The conflict-of-interest rule for operators (FR-ADM-005) is closed in R-35.

**Done when.** On staging (mode off), a difficulty report sent with a submission is in the operators' queue before the review; an operator records "contacted" with a note, then "closed"; an administrator and a visitor get 403 on it.

#### R-21 — School record proposals

| Field | Value |
|---|---|
| Phase | P3 |
| Depends on | R-12, R-15 |
| Size | M |
| PRD stories | M5 #1, M5 #7 |
| Screens | **School record proposal form**, **Review item**, **My school**, **School page** |
| Flows | UF-16 |
| ADRs | — |
| Register Must rows (4) | FR-MAP-027, FR-SCH-013, FR-SCH-015, FR-SUB-028 |
| Status | Not started |

**Builds.** **School record proposal form**: changes to the record of FR-SCH-001, including a map pin (no geocoding service); one pending proposal per school, reviewed as a whole, withdrawable. Approval makes the change public and recomputes the nearest station. My school now offers every action of FR-MAP-027.

**Notes.** Closes FR-SUB-028: the same review workflow applies to group updates, school-situation changes and record proposals.

**Done when.** On staging (mode off), the representative moves the pin and changes the phone number; after approval the school page shows the new location and a recomputed nearest station; a second proposal while one is pending is refused.

### 4.4 P4 — Handbook (M3)

Milestone: An editor publishes an article, an administrator records the expert review; a representative's article and a success story are reviewed and published; editors edit the guidance texts.

#### R-22 — Articles, handbook and expert review

| Field | Value |
|---|---|
| Phase | P4 |
| Depends on | R-08, R-16, R-18, R-19 |
| Size | L |
| PRD stories | M3 #1, M3 #2, M3 #3, M3 #4, M3 #7, §4.5 #7 |
| Screens | **Handbook**, **Article page**, **Article editor**, **Expert review**, **School page** |
| Flows | UF-03, UF-12, UF-27 |
| ADRs | 0005 |
| Register Must rows (9) | FR-ADM-017, FR-ADM-020, FR-HBK-002, FR-HBK-003, FR-HBK-006, FR-HBK-011, FR-HBK-013, FR-HBK-015, FR-HBK-020 |
| Status | Not started |

**Builds.** Article of one of the five fixed types: title, summary, body with images, related solution groups, credit, published and last-updated dates, references, labels. **Article editor**: draft, publish, unpublish (hidden and kept), edit (stays published, adds a version); previous versions kept (editors see them, administrators read them); a reminder to check for personal data; "health-related" flag giving the "Draft — not yet reviewed by experts" label. **Expert review**: only an administrator removes the label by recording the expert's name, qualification (with consent) and date, shown publicly; any later edit brings the label back. Deleting published content is reserved to administrators. **Handbook** as in the approved wireframe (articles newest first, no search or filter in the MVP); school-page group rows and the map's group filter lead to related articles. Star rating 1–5 by signed-in users, once per article and changeable, with average and count.

**Notes.** Credit rules (FR-HBK-009) close with representatives' articles in R-23; the "Success stories" list (FR-HBK-001) and sharing (FR-HBK-023) in R-24. Articles created on staging for testing are test content; in demonstrator mode fictitious articles must carry the Sample label (R-37).

**Done when.** On staging, an editor publishes a health-related article linked to a group: it shows the draft label; an administrator records an expert review and the label is replaced by the expert's name; a later edit brings the label back and adds a version; a signed-in user rates the article and changes the rating; the school page's group row links to the article.

#### R-23 — Representatives' articles

| Field | Value |
|---|---|
| Phase | P4 |
| Depends on | R-14, R-15, R-22 |
| Size | M |
| PRD stories | M3 #5, §4.4 #3 |
| Screens | **Article submission form**, **Article editor**, **My school**, **Work queue** |
| Flows | UF-17, UF-27 |
| ADRs | — |
| Register Must rows (4) | FR-HBK-007, FR-HBK-009, FR-HBK-010, FR-NOTIF-017 |
| Status | Not started |

**Builds.** **Article submission form** in My school; the article enters the editors' queue; the editor reviews it with the four review states and a reason; the representative edits and resends; approval publishes it. Credit: the school's name, "Editorial team" or the source organisation; a person's name only with consent noted by the editor. The credit stays with the school after a change of representative or deletion of the account. Review outcomes notified as for moderators' reviews (approved in the list; changes requested and rejected in the list and by email).

**Notes.** An editor not reviewing an article from the school they represent is built here; FR-ADM-005 is closed in R-35.

**Done when.** On staging (mode off), the representative submits an article; the editor requests changes; the representative is notified, edits and resends; the editor approves; the article is published and credited to the school; after a change of representative the credit stays.

#### R-24 — Success stories and sharing

| Field | Value |
|---|---|
| Phase | P4 |
| Depends on | R-15, R-16, R-18, R-22 |
| Size | M |
| PRD stories | M3 #1, M3 #6, M3 #8 |
| Screens | **Success story form**, **Success story page**, **Review item**, **School page**, **Handbook**, **Article page** |
| Flows | UF-03, UF-17, UF-22 |
| ADRs | 0005 |
| Register Must rows (7) | FR-HBK-001, FR-HBK-016, FR-HBK-017, FR-HBK-018, FR-HBK-021, FR-HBK-022, FR-HBK-023 |
| Status | Not started |

**Builds.** **Success story form** in My school, only for a group *implemented (verified)* at the school: title up to 120 characters, text up to 5,000, up to 5 images and 2 video links; moderator review through the submission workflow. Approved stories appear on the school page and in the handbook's "Success stories" list while the group is current and verified. **Success story page** with its own address; no stars, no comments on articles or stories. Sharing of articles and stories by copying the link, to Facebook or to Zalo, as plain links without third-party scripts.

**Notes.** In demonstrator mode success stories exist only within a demonstration session (FR-HBK-019, R-37).

**Done when.** On staging (mode off), the representative submits a story on a verified group; the moderator approves it; it appears on the school page and in the Success stories list; a story on a group that is not verified is refused; the share links open correctly in the Zalo and Facebook in-app browsers.

#### R-25 — Guidance texts

| Field | Value |
|---|---|
| Phase | P4 |
| Depends on | R-11, R-22 |
| Size | M |
| PRD stories | M6 #6, M6 #7, §4.5 #7 |
| Screens | **Guidance texts** |
| Flows | UF-27 |
| ADRs | — |
| Register Must rows (2) | FR-ADM-019, FR-DASH-014 |
| Status | Not started |

**Builds.** Guidance text entity (general response scenario per level position, daily-recommendation text per fixed key, VN_AQI health advice per level) with versions and the expert-review label. The rule table that selects daily recommendations is fixed in code and defines the keys; **Guidance texts** shows each key's condition read-only, and editors change only the wording. Research-team material is entered by editors and credited.

**Notes.** Prerequisite: the rule table (conditions and keys) is defined (Q-08). The editorial tools as a whole (FR-ADM-016) close with the infographic in R-36.

**Done when.** On staging, an editor edits the general scenario of level 4 and one recommendation text; earlier versions are listed; each key's condition is shown read-only; the school page shows the edited health advice where a VN_AQI value is shown (unit test, since the interim source gives US AQI).

### 4.5 P5 — Dashboard and alerts (M6)

Milestone: A user links a school; the dashboard shows its statuses, nearest-station value, scenario and daily recommendation; alerts follow real data and alert emails respect the time window.

#### R-26 — Linked school and dashboard blocks

| Field | Value |
|---|---|
| Phase | P5 |
| Depends on | R-07, R-11, R-18, R-25 |
| Size | L |
| PRD stories | M2 #8, M6 #2, M6 #3, M6 #4, M6 #5, M6 #6, M6 #7, §4.5 #3 |
| Screens | **Personal dashboard**, **School page**, **School map**, **Account administration** |
| Flows | UF-11 |
| ADRs | — |
| Register Must rows (18) | FR-ACC-010, FR-ADM-022, FR-AQ-019, FR-DASH-004, FR-DASH-005, FR-DASH-006, FR-DASH-007, FR-DASH-008, FR-DASH-009, FR-DASH-010, FR-DASH-011, FR-DASH-012, FR-DASH-013, FR-DASH-015, FR-DASH-021, FR-MAP-026, FR-NOTIF-041, NFR-013 |
| Status | Not started |

**Builds.** Link at most one school from its page ("Link this school"), highlighted on the map for that user only; change or remove it from the dashboard or the school page. Dashboard blocks of the approved wireframe: linked school (name linking to its page, group statuses, score); its nearest station's value with the health text; without a linked school, the city headline station (highest up-to-date value, named, then the list) with its health text and an invitation to link a school; the general response scenario for the current level, the link to the school's own scenario when group 1 is verified, the US AQI note; the daily recommendation computed on display from the rule table and never stored, never revealing a situation item, absent on out-of-date or missing data, labelled "Sample" in demonstrator mode; the reference disclaimer. No health or sensitivity setting. The account search shows the linked school. No notification tells a representative who linked the school.

**Notes.** FR-AQ-019 is closed here, where the city display is first shown; the home reuses it (R-36).

**Done when.** On staging, a test general user links a school from its page; the dashboard shows the school's statuses and score, its nearest station's value with the health text, the scenario and a daily recommendation; removing the link shows the city headline station and the invitation to link a school; with out-of-date data no recommendation is shown.

#### R-27 — Hourly alert check and alert emails

| Field | Value |
|---|---|
| Phase | P5 |
| Depends on | R-04, R-10, R-26 |
| Size | M |
| PRD stories | M6 #8, §4.4 #4, §4.5 #9 |
| Screens | **Personal dashboard**, **Email settings**, **Status page** |
| Flows | UF-10, UF-11, UF-30 |
| ADRs | 0006, 0008 |
| Register Must rows (10) | FR-ADM-048, FR-DASH-016, FR-DASH-017, FR-DASH-018, FR-DASH-019, FR-NOTIF-010, FR-NOTIF-030, FR-NOTIF-031, FR-NOTIF-032, FR-NOTIF-033 |
| Status | Not started |

**Builds.** Alert check after each hourly fetch, with its job-run record. Banner when the linked school's nearest station is at ≥ 151 or ≥ 301 of its index, following the current level at any hour; one alert per crossing (the higher threshold when both are passed; no new crossing after out-of-date periods or a change of nearest station; none on out-of-date data; US AQI included); alert log entry and notification-list item stating station, distance, index, value, level, time and health text. Alert email for opted-in users only between 06:00 and 18:00 Hanoi time, with an 18:00 deadline after which the dispatcher drops it; at most one per threshold per day; no email when the level falls; content of FR-NOTIF-030 (index label, attribution, health text, not official). The Status page shows the state of the alert check.

**Set-up checks.** ADR 0008 confirmation, last item: an alert email queued after 18:00 is dropped.

**Notes.** Fictitious air-quality readings are not allowed in any environment (FR-ADM-039, `DEC-186` (1)): thresholds are shown with simulated readings in automated tests only, and on staging only when real data reaches a threshold.

**Done when.** Tests with simulated readings cover crossings, the daily cap, the 06:00–18:00 window and the 18:00 drop. On staging, the Status page shows the last alert check; when real data at a linked school's station reaches 151, the banner shows and one email reaches an opted-in test account (otherwise the owner reviews the test report).

### 4.6 P6 — Feedback board (M4)

Milestone: A report goes from the form through moderation to the public board, opinions, operator follow-up and closing; Need / Support connections and contact messages work.

#### R-28 — Feedback report form and moderation

| Field | Value |
|---|---|
| Phase | P6 |
| Depends on | R-04, R-09, R-15, R-16 |
| Size | L |
| PRD stories | M4 #1, M4 #2 |
| Screens | **Feedback report form**, **Report moderation**, **Work queue** |
| Flows | UF-04, UF-21 |
| ADRs | 0005 |
| Register Must rows (9) | FR-ADM-010, FR-FBK-001, FR-FBK-002, FR-FBK-003, FR-FBK-005, FR-FBK-006, FR-FBK-007, FR-FBK-008, FR-FBK-010 |
| Status | Not started |

**Builds.** **Feedback report form** for anyone: category (pollution cause around a school, with its type from the managed list, or difficulty in implementing a solution), title, description, ward / commune, optional school, date observed and up to three photos; optional email for visitors with the advice for people under 16; reminder not to name individuals; no "pupil / teacher" capacity; Vietnamese or English, shown as written. Honeypot field and 5 reports per hour per IP; in demonstrator mode, test accounts and allow-listed addresses only. **Report moderation**: check against the community standards and photos for faces, licence plates and names; publish or reject with a reason; no editing; a rejected report can be sent again as a new, prefilled report. The reason reaches a submitter who left an email or has an account.

**Notes.** Visitor emails (FR-NOTIF-025) and the visitor-address rules (FR-FBK-004) close in R-30; the per-IP limits (NFR-021) and the demonstrator limits on forms (NFR-001) in R-32.

**Done when.** On staging, an allow-listed visitor and a signed-in test user each send a report with a photo; the moderator rejects one with a reason (received by email or in the list) and publishes the other; the published photo has no EXIF data; a sixth report in an hour from one IP is refused.

#### R-29 — Public board, opinions and flags

| Field | Value |
|---|---|
| Phase | P6 |
| Depends on | R-28 |
| Size | M |
| PRD stories | M4 #3, M4 #4, M1 #7, §4.5 #2 |
| Screens | **Feedback board**, **Feedback report page**, **Report moderation** |
| Flows | UF-05, UF-12, UF-21 |
| ADRs | — |
| Register Must rows (10) | FR-ADM-009, FR-FBK-011, FR-FBK-012, FR-FBK-013, FR-FBK-014, FR-FBK-015, FR-FBK-016, FR-FBK-030, FR-HOME-006, NFR-059 |
| Status | Not started |

**Builds.** **Feedback board**: published reports newest first, filters by category, ward / commune and status; resolved reports stay listed. **Feedback report page** with its own address: label, status, progress summary, public opinion counts, share links, no comments, no personal information. Opinions by signed-in users: one per report (Support, Need, Innovate, "I have seen this too"), changeable and removable. Flags by signed-in users: the flagger is recorded against duplicates but never shown; open flags reach moderators as one item; one decision (keep or unpublish) with a recorded reason; only moderators unpublish a report, flagged or not. Reports and opinions of deleted accounts show "Former user". The main navigation is complete (Home, School map, Handbook, Feedback board, "Sign in" / "Join" or "Dashboard" with My school and staff tools by role).

**Notes.** Who chose Need or Support is shown to operators in R-31. An unpublished report is closed (FR-ADM-053) once closing exists, in R-30.

**Done when.** On staging, a visitor browses and filters the board and opens a report by its address; a signed-in user gives "Need", then changes to "Support", and the counts follow; two users flag the report; the moderator sees one item and keeps the report with a reason; a deleted test account's report shows "Former user".

#### R-30 — Operator follow-up and My reports

| Field | Value |
|---|---|
| Phase | P6 |
| Depends on | R-07, R-29 |
| Size | L |
| PRD stories | M4 #5, M4 #6, M4 #7, M6 #1, §4.5 #2 |
| Screens | **Report follow-up**, **My reports**, **Work queue**, **Personal dashboard** |
| Flows | UF-04, UF-23 |
| ADRs | — |
| Register Must rows (17) | FR-ADM-012, FR-ADM-013, FR-ADM-043, FR-ADM-052, FR-ADM-053, FR-DASH-002, FR-FBK-004, FR-FBK-009, FR-FBK-019, FR-FBK-020, FR-FBK-021, FR-FBK-022, FR-FBK-023, FR-FBK-024, FR-FBK-026, FR-NOTIF-025, FR-NOTIF-026 |
| Status | Not started |

**Builds.** Published reports enter the operators' queue. **Report follow-up**: classify (category and pollution-cause type), forwarded unit from the managed list, internal notes, assignment; status (received, forwarded, in progress, resolved, cannot be resolved now) and one current progress summary with unit and expected timing; "Facts checked by the platform team" label; private replies; times of sending, publication, first reply and closing; 7-day first-reply target, overdue only while the first reply is missing; closing sends the visitor's final email and deletes the visitor's address; reopening of resolved or cannot-be-resolved reports, never of rejected ones; a report unpublished by a moderator is closed the same way; nobody edits a report's text. Visitor emails: acknowledgment, publication or rejection, replies, final message; the address used for nothing else. **My reports** for signed-in submitters; the dashboard links to it. Reviews and replies shown as "Moderator", "Editor" or "AirConnect Hanoi operators". Moderators and operators do not handle reports about the school they represent; an administrator who represents a school cannot edit its record directly (the change goes to review). Replies never claim official status.

**Notes.** FR-DASH-002 closes here: the dashboard now links to My reports, My school and staff tools.

**Done when.** On staging, an operator classifies a report, forwards it, writes a summary, replies privately (the visitor receives the email; a signed-in submitter sees it in My reports), marks the facts checked and closes it as resolved; the visitor receives the final email and the address is gone from the database; the first-reply and closing times show; reopening works for the resolved report and not for a rejected one.

#### R-31 — Need / Support connections

| Field | Value |
|---|---|
| Phase | P6 |
| Depends on | R-30 |
| Size | M |
| PRD stories | M4 #8 |
| Screens | **Report follow-up**, **Personal dashboard** |
| Flows | UF-24 |
| ADRs | — |
| Register Must rows (4) | FR-FBK-017, FR-FBK-018, FR-NOTIF-029, FR-NOTIF-051 |
| Status | Not started |

**Builds.** Operators see, by display name, who chose Need or Support (nobody else does). Connection request to one Need user and one Support user, without contact details; each answers Agree or Decline in the notification; when both agree, each receives the other's account email by email, the agreement is recorded as consent, and the operator is told in the list. No reminder or expiry; a decline is final; the request is cancelled if a user removes the opinion or is deleted, or the report is unpublished. The audit entry holds no identities.

**Done when.** On staging, an operator connects two test users; both agree and each receives the other's account email; the consent is recorded; in a second request a decline ends it and the operator is told.

#### R-32 — Contact form, contact messages and abuse cases

| Field | Value |
|---|---|
| Phase | P6 |
| Depends on | R-04, R-08, R-15, R-28 |
| Size | L |
| PRD stories | M4 #9, §4.1 #6 |
| Screens | **Contact form**, **Contact message**, **Account administration**, **Sign-in**, **Work queue** |
| Flows | UF-06, UF-20, UF-28, UF-31 |
| ADRs | 0008 |
| Register Must rows (9) | FR-ACC-035, FR-ACC-037, FR-ADM-015, FR-FBK-027, FR-FBK-028, FR-FBK-033, NFR-001, NFR-010, NFR-021 |
| Status | Not started |

**Builds.** **Contact form**: five types, message, reply address, school name and ward / commune for "school wishing to take part"; linked to the account when signed in; 3 messages per hour per IP and a honeypot; in demonstrator mode limited to test accounts and allow-listed addresses. **Contact message** in the administrators' queue (new, answered, closed): pass to the operators', moderators' or editors' queue (not requests about one's own data); replies in the platform, several times, emailed from the no-reply address; handlers never see the sender's address; a closed message is not reopened. Requests about personal data come through the form or by email (entered by an administrator as a contact message), answered within 15 days. A representative's step-down request and a suspended user's deletion request follow this path; the Sign-in suspension message points to it. Abuse cases: a moderator raises one on a report; administrators see the submitting account only then (logged) and record the outcome (no action, suspended, deleted).

**Notes.** Closes NFR-021 (all rate limits now exist) and NFR-001 (registration, feedback form and contact form all limited in demonstrator mode).

**Done when.** On staging, a test account sends a "request about my account or data"; an administrator answers (the email arrives) and closes it; a "website problem" message is passed to operators and answered there; a suspended account sees the suspension message with the contact path; a representative's step-down request leads to the removal of the role and My school closes at once; an abuse case shows the account to the administrator and creates an audit entry; the fourth message in an hour from one IP is refused.

### 4.7 P7 — School-to-school help (M7)

Milestone: A help offer is published; a request between two schools is accepted with the contact exchange; an unanswered request is escalated and closed by an operator.

#### R-33 — Help offers

| Field | Value |
|---|---|
| Phase | P7 |
| Depends on | R-15, R-18 |
| Size | M |
| PRD stories | M7 #1, M7 #2, §4.4 #3, §4.5 #2 |
| Screens | **Help offer form**, **Review item**, **School page**, **My school** |
| Flows | UF-18, UF-22 |
| ADRs | — |
| Register Must rows (5) | FR-ADM-008, FR-HELP-001, FR-HELP-002, FR-HELP-003, FR-NOTIF-016 |
| Status | Not started |

**Builds.** **Help offer form**: up to 500 characters on one of the school's verified groups; at most one active offer per group; moderator review (no advertising, no personal data); shown on the school page next to its group only while the group is current and verified; edit (moderated again) and withdraw.

**Notes.** Closes FR-NOTIF-016 (review outcomes of group updates, record changes, situation changes, success stories and help offers) and FR-ADM-008 (moderation tools for every moderator action).

**Done when.** On staging (mode off), the representative writes an offer on a verified group; the moderator approves it and it appears on the school page; an edit sends it back to review; withdrawal removes it; tests cover the outcome notifications of every review item kind.

#### R-34 — Help requests

| Field | Value |
|---|---|
| Phase | P7 |
| Depends on | R-24, R-26, R-27, R-31, R-32, R-33 |
| Size | L |
| PRD stories | M7 #3, M7 #4, M7 #5, M7 #7, M6 #9 |
| Screens | **Help request form**, **School page**, **My school**, **Personal dashboard**, **School administration**, **Solution groups**, **My account** |
| Flows | UF-19 |
| ADRs | — |
| Register Must rows (18) | FR-ACC-002, FR-ACC-031, FR-DASH-020, FR-HELP-004, FR-HELP-005, FR-HELP-006, FR-HELP-007, FR-HELP-008, FR-HELP-009, FR-HELP-010, FR-HELP-013, FR-HELP-014, FR-HELP-017, FR-NOTIF-020, FR-NOTIF-021, FR-SCH-011, FR-SUB-002, NFR-006 |
| Status | Not started |

**Builds.** "Ask for help" on a verified group of another participating school, for representatives of other schools only; **Help request form** with a note up to 1,000 characters and the personal-data reminder; at most one pending request per target school and group, five in total. The receiving representative accepts or refuses (optional reason); on acceptance each receives the other's account email by email, shown in My school (hidden once that account is deleted), and the acceptance is recorded with who and when. States pending, accepted, refused, escalated, closed, withdrawn (*expired* only when FR-HELP-012 is built); the requester withdraws a pending request. Pending requests and offers pass to a new representative. My school lists requests sent and received and the offers. No public list or count of help. Notifications of a new request and of the outcome.

**Notes.** This package closes rows that list effects in every module, now that all their data exists (§2.3): FR-ACC-031 (account deletion), FR-SCH-011 (school deactivation), FR-SUB-002 (group retirement), NFR-006 (the four kinds of consent record), FR-DASH-020 (every kind of item in the notification list) and FR-ACC-002 (what only signed-in users and representatives can do). Each gets an end-to-end test across the modules.

**Done when.** On staging (mode off), the representative of school A asks school B for help; B accepts; each receives the other's account email and sees it in My school; the consent is recorded; a sixth pending request is refused. End-to-end tests of account deletion, school deactivation and group retirement pass across all modules.

#### R-35 — Help escalation and 14-day reminder

| Field | Value |
|---|---|
| Phase | P7 |
| Depends on | R-34 |
| Size | M |
| PRD stories | M7 #6, §4.4 #5, §4.5 #2 |
| Screens | **Help escalation**, **Work queue**, **My school**, **Personal dashboard** |
| Flows | UF-26, UF-31 |
| ADRs | 0006 |
| Register Must rows (9) | FR-ADM-002, FR-ADM-005, FR-ADM-011, FR-HELP-011, FR-HELP-015, FR-HELP-016, FR-NOTIF-023, FR-NOTIF-024, FR-NOTIF-035 |
| Status | Not started |

**Builds.** Daily job: after 14 days without an answer, the requester is told they can ask the operators and the receiving representative is reminded (list and email) — the only automatic reminder. Escalation to the operators' queue (list and email). **Help escalation**: the request in full for operators (counts only for other requests); the operator's reminder to the school (list and email); the school can still accept or refuse; the operator closes with *answered* or *no response*; withdrawing an escalated request closes the escalation. Conflict of interest for operators (difficulty reports and escalations of their own school) and editors.

**Notes.** Closes FR-ADM-002 and FR-NOTIF-035 (every staff item kind routed to its role and leaving the queue when its decision is recorded, with one test per kind), FR-ADM-011 (operations tools for every operator action) and FR-ADM-005 (conflict-of-interest rule for editors and operators).

**Done when.** **P7 milestone.** On staging (mode off), with the job run on a test clock, a request unanswered for 14 days produces both notices; the requester escalates; an operator reminds the school, the school accepts, and the operator closes the escalation as *answered*; a routing test shows each staff item kind reaching its role.

### 4.8 P8 — Home, demonstrator tools and go-live

Milestone: **MVP complete on production:** the home brings the modules together, a live demonstration runs end to end, and the go-live checklist is complete.

#### R-36 — Home, highlights and home content editor

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-22, R-24, R-25, R-26, R-29, R-30, R-32 |
| Size | L |
| PRD stories | M1 #1, M1 #2, M1 #3, M1 #4, M1 #5, M1 #6, M1 #7, M1 #8, M3 #1, §4.5 #2, §4.5 #7 |
| Screens | **Home**, **Home content editor**, **Report moderation**, **Report follow-up** |
| Flows | UF-01, UF-06, UF-27, UF-29 |
| ADRs | — |
| Register Must rows (25) | FR-ACC-001, FR-ADM-014, FR-ADM-016, FR-ADM-018, FR-HOME-001, FR-HOME-003, FR-HOME-004, FR-HOME-007, FR-HOME-008, FR-HOME-009, FR-HOME-010, FR-HOME-011, FR-HOME-012, FR-HOME-013, FR-HOME-014, FR-HOME-015, FR-HOME-016, FR-HOME-017, FR-HOME-018, FR-HOME-019, FR-HOME-020, FR-HOME-021, FR-HOME-022, FR-HOME-023, FR-NOTIF-027 |
| Status | Not started |

**Builds.** **Home** in the approved section order: pollution banner when the headline station is at the fourth level or worse (none on out-of-date data); city air quality (headline station with its health text, then the stations from highest to lowest; no map of stations); about block (independent platform by a student team, grown out of 2025 research, no partner named; demonstrator line in the mode); infographic with sources, link to the handbook and the draft label; highlights — groups newly verified in the last 30 days (always empty in demonstrator mode), the three latest articles (no provider content), three reports featured by operators or moderators — never ordered by score, with empty-state messages; "Join" (16+) for visitors only; "Your school wants to take part?" leading to the contact form; no "live" wording. Featuring from Report moderation and Report follow-up: a fourth featured report removes the oldest; any holder of those roles removes one; an unpublished report leaves the highlights; the submitter is told in the list. **Home content editor**: infographic by editors (versions, expert label), about block by administrators only.

**Notes.** Closes FR-ACC-001 (everything a visitor can use without an account), FR-ADM-016 (all editorial tools, now with the infographic) and FR-NOTIF-027 (submitter told of publication, featuring, rejection and replies).

**Done when.** On staging, the home shows the headline station with its health text, the station list, the infographic with its draft label, the latest articles and a featured report, and the empty verified-groups section with its message; a visitor sees "Join", a signed-in user does not; an editor edits the infographic (a version is kept) and an administrator the about block; featuring a fourth report removes the oldest.

#### R-37 — Demonstration sessions and sample items

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-08, R-35, R-36 |
| Size | XL |
| PRD stories | §4.1 #7, §4.1 #8, §4.2 #3, §4.4 #7, §4.5 #6, M6 #10, M7 #8 |
| Screens | **Demonstration session**, **Sample items**, **Account administration** |
| Flows | UF-32, UF-33 |
| ADRs | 0002 |
| Register Must rows (18) | FR-ACC-032, FR-ACC-038, FR-ADM-033, FR-ADM-034, FR-ADM-035, FR-ADM-036, FR-ADM-037, FR-ADM-038, FR-ADM-039, FR-DASH-024, FR-FBK-031, FR-HBK-014, FR-HBK-019, FR-HELP-018, FR-NOTIF-047, FR-SCH-025, FR-SCH-026, FR-SUB-034 |
| Status | Not started |

**Builds.** Labelled test accounts for every role; partner reviewers get non-staff test accounts. **Demonstration session** (demonstrator mode only): open one session at a time on chosen real schools and test accounts; assign the representative role directly to test accounts (it ends with the session); everything created is tagged with the session (the full list of FR-ADM-033); session data shown only to the session's test accounts and to staff, labelled "Live demonstration — Sample", never on the home; "End and delete" with a confirmation naming the schools and the number of items removes every tagged item, including the test accounts' consent records and notifications, ends the roles and returns the schools to *not reported*; only the session log and audit entries remain; reminder after 24 hours. **Sample items**: staff mark items as Sample when creating them (reports, fictitious articles, sample recommendations); a sample set prepared from a template, validated and previewed, then loaded (never attached to a real school); list and remove all Sample items together.

**Notes.** Closes FR-ACC-038: all mechanisms of demonstrator mode now exist; a test runs the tagged rows with the mode on and off.

**Done when.** Rehearsal of UF-33 on staging (mode on): an administrator opens a session on two real schools and assigns test representatives; a submission is approved and the map shows the verified status to the session's accounts only (a visitor still sees "Public information only"); a help offer, request and acceptance pass between the two schools; a success story is published; "End and delete" leaves no tagged row (database check) and both schools show *not reported*. A sample set is loaded and removed together. Switching the mode off hides the band, sessions and sample tools and lifts the form limits without a code change.

#### R-38 — Analytics and CSV export

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-10, R-35 |
| Size | M |
| PRD stories | §4.5 #9 |
| Screens | **Analytics** |
| Flows | UF-30 |
| ADRs | 0004 |
| Register Must rows (6) | FR-ADM-044, FR-ADM-046, FR-FBK-029, NFR-024, NFR-053, NFR-060 |
| Status | Not started |

**Builds.** **Analytics** for administrators and operators, computed on display: participating schools; share with at least one verified group; share with groups 2 and 3 verified; verified updates per month; pending items per role; reports handled and time to first reply; articles published; help requests, acceptances and connections; difficulty reports by category and group (counts only); 7-day average AQI per station; definitions of `DEC-189` (8); "Sample" label in demonstrator mode. CSV export for administrators by month and by ward / commune: generated on demand and not stored; cells under 5 suppressed; difficulty reports only by category and group; no contact detail; formula injection neutralised; no air-quality figures until WAQI answers; each export logged.

**Notes.** Closes NFR-053 (the WAQI notification of R-10 and no air-quality figures in exports) and FR-FBK-029 (feedback data shared with partners aggregated).

**Done when.** On staging, the analytics page shows each figure; an operator sees the page but cannot export; the CSV opens in a spreadsheet with small cells suppressed, a cell starting with "=" neutralised and no air-quality column; the export is in the audit log.

#### R-39 — Retention jobs

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-35 |
| Size | M |
| PRD stories | — |
| Screens | **Status page** |
| Flows | — |
| ADRs | 0006, 0007, 0009 |
| Register Must rows (3) | NFR-012, NFR-014, NFR-015 |
| Status | Not started |

**Builds.** Nightly retention job (around 02:00 Hanoi time), each rule a plain service method with tests: unverified accounts after 7 days; rejected reports and their photos 30 days after rejection; rejected or withdrawn reviewable items with their attachments 30 days after the decision; notification items after 12 months; alert logs and email send logs after 30 days; tokens at use or expiry (unsubscribe tokens until the account is deleted); air-quality history after 2 years until WAQI answers; consent records 1 year after withdrawal or account deletion. Each run shows on the Status page.

**Set-up checks.** Server logs at Railway kept 30 days at most (result of the R-02 check).

**Notes.** In demonstrator mode the periods of NFR-012 apply only once real users are admitted (`DEC-169`); decided (Q-10): token clean-up, email send logs, alert logs and server logs follow their periods in every mode; the content periods apply only with the mode off.

**Done when.** Tests on a test clock show each rule deleting exactly what it should and nothing else; on staging the job runs nightly and its runs show on the Status page.

#### R-40 — Legal pages, footer and accessibility review

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-03, R-32, R-36 |
| Size | M |
| PRD stories | — |
| Screens | **Legal pages** |
| Flows | UF-07 |
| ADRs | 0007, 0008 |
| Register Must rows (5) | NFR-004, NFR-005, NFR-011, NFR-056, NFR-057 |
| Status | Not started |

**Builds.** **Legal pages** in English: privacy notice (the named team members as data controllers with one shared contact address; purposes; data of each form; consent as legal basis; processors — Railway, data stored in Singapore by a provider based in the United States; Scaleway, France, with its retention checked against Scaleway's privacy page; the OSM tile server; storage outside Vietnam; retention periods including backups kept up to 27 days; what is kept after deletion; people's rights), terms of use, community standards, data sources and attribution, about and disclaimer (not medical advice, not official), accessibility statement. Versioned privacy notice, referenced by registration consent. Footer complete on every page: legal pages, contact form, "Independent platform — not an official portal", map and air-quality attributions. One-page breach procedure (who decides; notify A05 within 72 hours for real personal data). Accessibility and device review of the 53 screens: keyboard, 360 px, contrast, colour never alone, alternative text, Zalo and Facebook in-app browsers, last two versions of the listed browsers; findings fixed.

**Set-up checks.** Privacy-notice wording on Railway and Scaleway checked against their current pages (ADR 0007, ADR 0008).

**Notes.** Wording of the legal pages and their review by Vietnamese legal advice is an open question of the PRD (§8 #11).

**Done when.** The legal pages are on staging and linked from the footer of every page; registration records the notice version; the breach procedure is filed in `docs/operations/`; the review checklist of every screen is recorded with no open finding.

#### R-41 — Go-live and production

| Field | Value |
|---|---|
| Phase | P8 |
| Depends on | R-36, R-37, R-38, R-39, R-40 |
| Size | M |
| PRD stories | — |
| Screens | **Status page** |
| Flows | — |
| ADRs | 0005, 0007, 0008 |
| Register Must rows (5) | NFR-032, NFR-033, NFR-035, NFR-036, NFR-037 |
| Status | Not started |

**Builds.** Railway `production` environment in Singapore (backend and PostgreSQL with its volume) with its own secrets; the team's domain with TLS; demonstrator mode on; allow-list configured; empty database created by Flyway; first administrator by the installation command; demonstrator schools imported. Volume backups daily (kept 6 days) and weekly (kept 27 days); one restore tested, restoring one item with its image. External uptime service on a free plan calling only the health endpoint; serious errors notify administrators. JVM memory measured on staging and set. Go-live checklist of §5 completed and recorded. Production holds no fictitious data, except a labelled sample set if the owner chooses to load one.

**Set-up checks.** All remaining set-up checks of §5.2: restore test, uptime service named, backup schedule, production spending, memory, DMARC reports.

**Notes.** Production is deployed only once, here (owner decision); later releases follow the same path.

**Done when.** **P8 milestone — MVP complete on production.** Every line of the go-live checklist (§5) is ticked with its date; the production URL on the team's domain serves the MVP with demonstrator mode on and is not indexed; Appendix A shows all 377 rows done.

## 5. MVP acceptance and go-live

### 5.1 MVP acceptance

The MVP is accepted when all of the following hold:

1. All 377 Must rows are done (Appendix A), each checked by an automated test
   or a recorded manual check.
2. The API enforces the [roles and permissions](roles-and-permissions.md)
   matrix: automated tests cover every role's actions, including the refusals.
3. The schema follows the [domain model](domain-model.md) and is created only
   by Flyway migrations.
4. The 53 screens match the approved wireframes v1.0; the accessibility and
   device review of R-40 is recorded with no open finding.
5. A live demonstration session has been run end to end on real schools with
   test accounts and deleted afterwards (R-37), and demonstrator mode has been
   switched off and on again without a code change (FR-ACC-038).
6. The go-live checklist below is complete.

### 5.2 Go-live checklist

NFR-037 and the set-up checks of the ADRs (their "Confirmation" items and the
items "not verified before acceptance, checked at set-up"). Each line is
prepared in the package named and ticked, with its date, in R-41.

| # | Check | Source | Prepared in |
|---|---|---|---|
| 1 | No secret in the repository: secret scan green on the release commit; no credential of the discarded code reused (Q-12) | NFR-037, NFR-026 | R-01, R-41 |
| 2 | No fictitious seed data: production database empty at start, created by Flyway; a sample set only if chosen, every item labelled Sample and none attached to a real school | NFR-037, NFR-036, FR-ADM-039 | R-37, R-41 |
| 3 | WAQI notified (date recorded; answer recorded when it comes) | NFR-037, FR-AQ-007, NFR-053 | R-10 |
| 4 | Legal pages published and linked from every footer | NFR-037, NFR-057, NFR-056 | R-40 |
| 5 | Email allow-list configured in production; an address outside it is refused and logged | NFR-037, NFR-031, ADR 0008 | R-04, R-41 |
| 6 | Demonstrator mode on; `X-Robots-Tag: noindex` returned | NFR-037, FR-ACC-038, NFR-002, ADR 0003 | R-02, R-41 |
| 7 | Region Singapore available and used on the Hobby plan | NFR-032, ADR 0007 | R-02 |
| 8 | `vi-x-icu` collation present in the production database, or the fallback in place | NFR-048, ADR 0004, ADR 0007 | R-02, R-41 |
| 9 | Spending alert at 16 USD and hard limit at 20 USD a month | ADR 0007 | R-02 |
| 10 | Railway service-log retention checked: server logs deleted after 30 days at most | NFR-012, ADR 0007 | R-02 |
| 11 | Per-pull-request environments off; staging and production separate | NFR-036, ADR 0007 | R-02 |
| 12 | SPF, DKIM and DMARC passing from the team domain; DMARC policy reviewed | NFR-027, ADR 0008 | R-04 |
| 13 | Bounce polling uses the verified Scaleway fields; a test bounce blocks the address; webhook status noted | NFR-028, ADR 0008 | R-04 |
| 14 | An alert email queued after 18:00 is dropped | FR-NOTIF-033, ADR 0008 | R-27 |
| 15 | Volume backups of production: daily kept 6 days, weekly kept 27 days | NFR-033, ADR 0007 | R-41 |
| 16 | One restore tested, restoring one item with its image; result recorded | NFR-033, ADR 0005, ADR 0007 | R-41 |
| 17 | External uptime service named and active on the health endpoint, receiving no personal data | NFR-035, ADR 0007 | R-41 |
| 18 | Serious errors (failed job, failed start-up checks) notify administrators | NFR-035, ADR 0007 | R-10, R-41 |
| 19 | JVM memory measured on staging and set (target 0.6–1 GB in total) | ADR 0007 | R-41 |
| 20 | Team domain (.org or .com) points to production; TLS certificate valid | NFR-032, ADR 0007 | R-04, R-41 |
| 21 | First administrator created by the installation command with a one-time password | FR-ACC-020, NFR-026 | R-08, R-41 |
| 22 | Breach procedure filed | NFR-011 | R-40 |
| 23 | Demonstrator schools imported in production | FR-ADM-028 | R-09, R-41 |
| 24 | All automated tests green on the release commit | NFR-039 | R-01 |

### 5.3 Production deployment (R-41)

1. Create the `production` environment in the Railway project (backend service,
   PostgreSQL service and volume, Singapore), with its own secrets and the
   allow-list; demonstrator mode on.
2. Point the team's domain at the production service; check TLS.
3. Deploy the release commit after CI; Flyway creates the schema in the empty
   database.
4. Create the first administrator with the installation command; import the
   demonstrator schools; load a labelled sample set only if the owner chooses.
5. Enable the backups; run and record the restore test.
6. Activate the uptime check; check the alert and limit on spending.
7. Tick every line of §5.2 with its date and record the go-live as a decision.

## 6. After the MVP

Later releases follow PRD §6, in this order. Each later row is built in the
package of its module, with the same Definition of Done, and deployed to
production after staging.

| Release | Rows | Content |
|---|---|---|
| Release 2 — Should | 28 rows: FR-SCH-007, FR-SCH-008, FR-SCH-028, FR-SUB-023, FR-SUB-031, FR-MAP-003, FR-MAP-010, FR-MAP-017, FR-MAP-018, FR-MAP-023, FR-AQ-010, FR-AQ-011, FR-AQ-013, FR-AQ-018, FR-HOME-005, FR-HBK-004, FR-HBK-005, FR-HBK-008, FR-DASH-003, FR-NOTIF-038, NFR-030, NFR-034, NFR-038, NFR-040, NFR-044, NFR-050, NFR-054, NFR-058 | For example map filters by level, ownership, ward and score range; marker clusters and popups; article search; first-reply reminders; email footer text; performance targets; the demonstrator label in link previews, exports and emails. |
| Release 3 — Could | 19 rows: FR-SUB-010, FR-SUB-032, FR-MAP-014, FR-MAP-024, FR-HOME-024, FR-HBK-012, FR-FBK-025, FR-HELP-012, FR-NOTIF-013, FR-NOTIF-018, FR-NOTIF-022, FR-NOTIF-028, FR-NOTIF-037, FR-NOTIF-039, FR-NOTIF-043, FR-ADM-029, FR-ADM-030, FR-ADM-047, NFR-046 | For example the 30-day expiry of help requests, withdrawing a submission, extra list notices, "locate me", operators' article drafts, workload analytics. |
| Pilot gate | NFR-003, NFR-016, NFR-022, NFR-051 and register §13.12 | An organisation as data controller; impact-assessment and cross-border dossiers; Decree 147/2024; a .vn domain and hosting in Vietnam; two-factor sign-in for staff; the remaining retention periods; moderators who read Vietnamese. |
| Deferred, each with its condition | FR-SCH-012, FR-SUB-003, FR-AQ-023, FR-AQ-024, FR-HBK-024, FR-HBK-025, FR-FBK-032, FR-NOTIF-048 | Official school list, public history charts, forecasting, provider content, scenario templates and funding opportunities, per-group questionnaires, surveys, other notification channels. |

Not planned (*Won't* / *Agreed*, excluded from the first release): FR-HOME-025, FR-HBK-026, FR-DASH-022, FR-DASH-023, FR-NOTIF-049, FR-NOTIF-050, FR-ADM-045, FR-ADM-050.

Two Should rows are already embodied in the approved wireframes — the order of
the home sections (FR-HOME-005) and of the dashboard blocks (FR-DASH-003);
see Q-13. Tagged demonstrator rows that are not Must (NFR-034, NFR-058,
FR-HOME-024) apply in demonstrator mode once they are built (FR-ACC-038).

## 7. Risks to the plan

| Risk | Effect | Response |
|---|---|---|
| AQICN is unavailable, changes its terms, or WAQI answers late or refuses | No air-quality data on staging from P2; M1, M2 and M6 lose their main content | Send the notification early in P2 (it may be sent sooner); source abstraction (R-10); "No recent data" path tested (R-11); the Status page and the 3-hour alert show failures |
| Email deliverability: a new sender on Scaleway starts with stricter limits; messages may land in spam | Registration, reset and workflow emails fail; P1 milestone blocked | Domain and SPF / DKIM / DMARC in R-04, before any flow depends on email; test inboxes of several providers; the allow-list keeps volume low; bounce polling and failure alerts (R-04, R-10) |
| Railway Hobby limits: plan meant for personal projects; about 1 GB for the JVM; the 20 USD hard limit takes all services offline | Out-of-memory restarts; an outage if spending reaches the limit | Memory measured on staging (R-41); staging removed when unused; act on the 16 USD alert; revisit the plan at the pilot gate |
| ADR items not verified before acceptance: Singapore on a Hobby account, `vi-x-icu`, Railway log retention, Scaleway bounce fields and webhooks | A late surprise forces a fallback | Each is checked at the start of the package that first needs it (R-02, R-04), with the fallback of the ADR (Java sort key; polling) |
| Solo capacity: one main stream, several L packages and one XL (R-37) | The plan takes long; motivation and review fatigue | Vertical slices with a visible result per package; strict Definition of Done; Should and Could rows wait; split any package that grows beyond its size |
| Showing the representative role on staging with demonstrator mode off (§2.4) | Without the allow-list and noindex, an email could reach a non-team address or the staging site be indexed | Team addresses only; fictitious schools; staging deployed only during demonstrations; or move the session core earlier (Q-01) |
| Fictitious air-quality readings are not allowed in any environment (FR-ADM-039) | Banners and alerts may not be visible at the P5 and P8 demonstrations if the air is good | Automated tests with simulated readings; the owner reviews the test report; real data shows them in the polluted season (`DEC-186` (1)) |
| Rows closed late (§2.3, rule 3) hide gaps until P7 or P8 | Regressions found late in account deletion, deactivation or routing | Shared duties in the Definition of Done (§2.5, item 6); end-to-end tests in R-34, R-35 and R-37 |
| Content not ready: health advice, response scenarios, recommendation texts, infographic, legal pages | Go-live blocked although the code is done | Content prepared by the owner in parallel from P2; draft labels where the register allows them (Q-09) |

## Appendix A — Must rows by package

Every Must / Agreed row of the register v2.10, sorted by ID, with the one package that delivers it.

| ID | Package | Phase |
|---|---|---|
| FR-ACC-001 | R-36 | P8 |
| FR-ACC-002 | R-34 | P7 |
| FR-ACC-003 | R-05 | P1 |
| FR-ACC-004 | R-05 | P1 |
| FR-ACC-005 | R-05 | P1 |
| FR-ACC-006 | R-05 | P1 |
| FR-ACC-007 | R-05 | P1 |
| FR-ACC-008 | R-05 | P1 |
| FR-ACC-009 | R-05 | P1 |
| FR-ACC-010 | R-26 | P5 |
| FR-ACC-011 | R-08 | P1 |
| FR-ACC-012 | R-06 | P1 |
| FR-ACC-013 | R-06 | P1 |
| FR-ACC-014 | R-06 | P1 |
| FR-ACC-015 | R-05 | P1 |
| FR-ACC-016 | R-08 | P1 |
| FR-ACC-017 | R-08 | P1 |
| FR-ACC-018 | R-08 | P1 |
| FR-ACC-019 | R-15 | P3 |
| FR-ACC-020 | R-08 | P1 |
| FR-ACC-021 | R-13 | P3 |
| FR-ACC-022 | R-13 | P3 |
| FR-ACC-023 | R-13 | P3 |
| FR-ACC-024 | R-13 | P3 |
| FR-ACC-025 | R-13 | P3 |
| FR-ACC-026 | R-13 | P3 |
| FR-ACC-027 | R-14 | P3 |
| FR-ACC-028 | R-17 | P3 |
| FR-ACC-029 | R-07 | P1 |
| FR-ACC-030 | R-08 | P1 |
| FR-ACC-031 | R-34 | P7 |
| FR-ACC-032 | R-37 | P8 |
| FR-ACC-033 | R-08 | P1 |
| FR-ACC-034 | R-07 | P1 |
| FR-ACC-035 | R-32 | P6 |
| FR-ACC-036 | R-08 | P1 |
| FR-ACC-037 | R-32 | P6 |
| FR-ACC-038 | R-37 | P8 |
| FR-ADM-001 | R-08 | P1 |
| FR-ADM-002 | R-35 | P7 |
| FR-ADM-003 | R-15 | P3 |
| FR-ADM-004 | R-15 | P3 |
| FR-ADM-005 | R-35 | P7 |
| FR-ADM-006 | R-18 | P3 |
| FR-ADM-007 | R-15 | P3 |
| FR-ADM-008 | R-33 | P7 |
| FR-ADM-009 | R-29 | P6 |
| FR-ADM-010 | R-28 | P6 |
| FR-ADM-011 | R-35 | P7 |
| FR-ADM-012 | R-30 | P6 |
| FR-ADM-013 | R-30 | P6 |
| FR-ADM-014 | R-36 | P8 |
| FR-ADM-015 | R-32 | P6 |
| FR-ADM-016 | R-36 | P8 |
| FR-ADM-017 | R-22 | P4 |
| FR-ADM-018 | R-36 | P8 |
| FR-ADM-019 | R-25 | P4 |
| FR-ADM-020 | R-22 | P4 |
| FR-ADM-021 | R-08 | P1 |
| FR-ADM-022 | R-26 | P5 |
| FR-ADM-023 | R-08 | P1 |
| FR-ADM-024 | R-13 | P3 |
| FR-ADM-025 | R-13 | P3 |
| FR-ADM-026 | R-13 | P3 |
| FR-ADM-027 | R-09 | P2 |
| FR-ADM-028 | R-09 | P2 |
| FR-ADM-031 | R-09 | P2 |
| FR-ADM-032 | R-11 | P2 |
| FR-ADM-033 | R-37 | P8 |
| FR-ADM-034 | R-37 | P8 |
| FR-ADM-035 | R-37 | P8 |
| FR-ADM-036 | R-37 | P8 |
| FR-ADM-037 | R-37 | P8 |
| FR-ADM-038 | R-37 | P8 |
| FR-ADM-039 | R-37 | P8 |
| FR-ADM-040 | R-08 | P1 |
| FR-ADM-041 | R-08 | P1 |
| FR-ADM-042 | R-08 | P1 |
| FR-ADM-043 | R-30 | P6 |
| FR-ADM-044 | R-38 | P8 |
| FR-ADM-046 | R-38 | P8 |
| FR-ADM-048 | R-27 | P5 |
| FR-ADM-049 | R-10 | P2 |
| FR-ADM-051 | R-15 | P3 |
| FR-ADM-052 | R-30 | P6 |
| FR-ADM-053 | R-30 | P6 |
| FR-AQ-001 | R-10 | P2 |
| FR-AQ-002 | R-10 | P2 |
| FR-AQ-003 | R-11 | P2 |
| FR-AQ-004 | R-11 | P2 |
| FR-AQ-005 | R-11 | P2 |
| FR-AQ-006 | R-11 | P2 |
| FR-AQ-007 | R-10 | P2 |
| FR-AQ-008 | R-10 | P2 |
| FR-AQ-009 | R-10 | P2 |
| FR-AQ-012 | R-11 | P2 |
| FR-AQ-014 | R-11 | P2 |
| FR-AQ-015 | R-11 | P2 |
| FR-AQ-016 | R-11 | P2 |
| FR-AQ-017 | R-11 | P2 |
| FR-AQ-019 | R-26 | P5 |
| FR-AQ-020 | R-11 | P2 |
| FR-AQ-021 | R-11 | P2 |
| FR-AQ-022 | R-10 | P2 |
| FR-AQ-025 | R-11 | P2 |
| FR-AQ-026 | R-11 | P2 |
| FR-AQ-027 | R-11 | P2 |
| FR-DASH-001 | R-07 | P1 |
| FR-DASH-002 | R-30 | P6 |
| FR-DASH-004 | R-26 | P5 |
| FR-DASH-005 | R-26 | P5 |
| FR-DASH-006 | R-26 | P5 |
| FR-DASH-007 | R-26 | P5 |
| FR-DASH-008 | R-26 | P5 |
| FR-DASH-009 | R-26 | P5 |
| FR-DASH-010 | R-26 | P5 |
| FR-DASH-011 | R-26 | P5 |
| FR-DASH-012 | R-26 | P5 |
| FR-DASH-013 | R-26 | P5 |
| FR-DASH-014 | R-25 | P4 |
| FR-DASH-015 | R-26 | P5 |
| FR-DASH-016 | R-27 | P5 |
| FR-DASH-017 | R-27 | P5 |
| FR-DASH-018 | R-27 | P5 |
| FR-DASH-019 | R-27 | P5 |
| FR-DASH-020 | R-34 | P7 |
| FR-DASH-021 | R-26 | P5 |
| FR-DASH-024 | R-37 | P8 |
| FR-FBK-001 | R-28 | P6 |
| FR-FBK-002 | R-28 | P6 |
| FR-FBK-003 | R-28 | P6 |
| FR-FBK-004 | R-30 | P6 |
| FR-FBK-005 | R-28 | P6 |
| FR-FBK-006 | R-28 | P6 |
| FR-FBK-007 | R-28 | P6 |
| FR-FBK-008 | R-28 | P6 |
| FR-FBK-009 | R-30 | P6 |
| FR-FBK-010 | R-28 | P6 |
| FR-FBK-011 | R-29 | P6 |
| FR-FBK-012 | R-29 | P6 |
| FR-FBK-013 | R-29 | P6 |
| FR-FBK-014 | R-29 | P6 |
| FR-FBK-015 | R-29 | P6 |
| FR-FBK-016 | R-29 | P6 |
| FR-FBK-017 | R-31 | P6 |
| FR-FBK-018 | R-31 | P6 |
| FR-FBK-019 | R-30 | P6 |
| FR-FBK-020 | R-30 | P6 |
| FR-FBK-021 | R-30 | P6 |
| FR-FBK-022 | R-30 | P6 |
| FR-FBK-023 | R-30 | P6 |
| FR-FBK-024 | R-30 | P6 |
| FR-FBK-026 | R-30 | P6 |
| FR-FBK-027 | R-32 | P6 |
| FR-FBK-028 | R-32 | P6 |
| FR-FBK-029 | R-38 | P8 |
| FR-FBK-030 | R-29 | P6 |
| FR-FBK-031 | R-37 | P8 |
| FR-FBK-033 | R-32 | P6 |
| FR-HBK-001 | R-24 | P4 |
| FR-HBK-002 | R-22 | P4 |
| FR-HBK-003 | R-22 | P4 |
| FR-HBK-006 | R-22 | P4 |
| FR-HBK-007 | R-23 | P4 |
| FR-HBK-009 | R-23 | P4 |
| FR-HBK-010 | R-23 | P4 |
| FR-HBK-011 | R-22 | P4 |
| FR-HBK-013 | R-22 | P4 |
| FR-HBK-014 | R-37 | P8 |
| FR-HBK-015 | R-22 | P4 |
| FR-HBK-016 | R-24 | P4 |
| FR-HBK-017 | R-24 | P4 |
| FR-HBK-018 | R-24 | P4 |
| FR-HBK-019 | R-37 | P8 |
| FR-HBK-020 | R-22 | P4 |
| FR-HBK-021 | R-24 | P4 |
| FR-HBK-022 | R-24 | P4 |
| FR-HBK-023 | R-24 | P4 |
| FR-HELP-001 | R-33 | P7 |
| FR-HELP-002 | R-33 | P7 |
| FR-HELP-003 | R-33 | P7 |
| FR-HELP-004 | R-34 | P7 |
| FR-HELP-005 | R-34 | P7 |
| FR-HELP-006 | R-34 | P7 |
| FR-HELP-007 | R-34 | P7 |
| FR-HELP-008 | R-34 | P7 |
| FR-HELP-009 | R-34 | P7 |
| FR-HELP-010 | R-34 | P7 |
| FR-HELP-011 | R-35 | P7 |
| FR-HELP-013 | R-34 | P7 |
| FR-HELP-014 | R-34 | P7 |
| FR-HELP-015 | R-35 | P7 |
| FR-HELP-016 | R-35 | P7 |
| FR-HELP-017 | R-34 | P7 |
| FR-HELP-018 | R-37 | P8 |
| FR-HOME-001 | R-36 | P8 |
| FR-HOME-002 | R-14 | P3 |
| FR-HOME-003 | R-36 | P8 |
| FR-HOME-004 | R-36 | P8 |
| FR-HOME-006 | R-29 | P6 |
| FR-HOME-007 | R-36 | P8 |
| FR-HOME-008 | R-36 | P8 |
| FR-HOME-009 | R-36 | P8 |
| FR-HOME-010 | R-36 | P8 |
| FR-HOME-011 | R-36 | P8 |
| FR-HOME-012 | R-36 | P8 |
| FR-HOME-013 | R-36 | P8 |
| FR-HOME-014 | R-36 | P8 |
| FR-HOME-015 | R-36 | P8 |
| FR-HOME-016 | R-36 | P8 |
| FR-HOME-017 | R-36 | P8 |
| FR-HOME-018 | R-36 | P8 |
| FR-HOME-019 | R-36 | P8 |
| FR-HOME-020 | R-36 | P8 |
| FR-HOME-021 | R-36 | P8 |
| FR-HOME-022 | R-36 | P8 |
| FR-HOME-023 | R-36 | P8 |
| FR-MAP-001 | R-12 | P2 |
| FR-MAP-002 | R-12 | P2 |
| FR-MAP-004 | R-12 | P2 |
| FR-MAP-005 | R-12 | P2 |
| FR-MAP-006 | R-18 | P3 |
| FR-MAP-007 | R-18 | P3 |
| FR-MAP-008 | R-18 | P3 |
| FR-MAP-009 | R-18 | P3 |
| FR-MAP-011 | R-12 | P2 |
| FR-MAP-012 | R-18 | P3 |
| FR-MAP-013 | R-12 | P2 |
| FR-MAP-015 | R-18 | P3 |
| FR-MAP-016 | R-18 | P3 |
| FR-MAP-019 | R-12 | P2 |
| FR-MAP-020 | R-18 | P3 |
| FR-MAP-021 | R-18 | P3 |
| FR-MAP-022 | R-12 | P2 |
| FR-MAP-025 | R-18 | P3 |
| FR-MAP-026 | R-26 | P5 |
| FR-MAP-027 | R-21 | P3 |
| FR-NOTIF-001 | R-07 | P1 |
| FR-NOTIF-002 | R-07 | P1 |
| FR-NOTIF-003 | R-04 | P1 |
| FR-NOTIF-004 | R-07 | P1 |
| FR-NOTIF-005 | R-07 | P1 |
| FR-NOTIF-006 | R-07 | P1 |
| FR-NOTIF-007 | R-04 | P1 |
| FR-NOTIF-008 | R-04 | P1 |
| FR-NOTIF-009 | R-04 | P1 |
| FR-NOTIF-010 | R-27 | P5 |
| FR-NOTIF-011 | R-13 | P3 |
| FR-NOTIF-012 | R-13 | P3 |
| FR-NOTIF-014 | R-08 | P1 |
| FR-NOTIF-015 | R-07 | P1 |
| FR-NOTIF-016 | R-33 | P7 |
| FR-NOTIF-017 | R-23 | P4 |
| FR-NOTIF-019 | R-15 | P3 |
| FR-NOTIF-020 | R-34 | P7 |
| FR-NOTIF-021 | R-34 | P7 |
| FR-NOTIF-023 | R-35 | P7 |
| FR-NOTIF-024 | R-35 | P7 |
| FR-NOTIF-025 | R-30 | P6 |
| FR-NOTIF-026 | R-30 | P6 |
| FR-NOTIF-027 | R-36 | P8 |
| FR-NOTIF-029 | R-31 | P6 |
| FR-NOTIF-030 | R-27 | P5 |
| FR-NOTIF-031 | R-27 | P5 |
| FR-NOTIF-032 | R-27 | P5 |
| FR-NOTIF-033 | R-27 | P5 |
| FR-NOTIF-034 | R-15 | P3 |
| FR-NOTIF-035 | R-35 | P7 |
| FR-NOTIF-036 | R-15 | P3 |
| FR-NOTIF-040 | R-07 | P1 |
| FR-NOTIF-041 | R-26 | P5 |
| FR-NOTIF-042 | R-20 | P3 |
| FR-NOTIF-044 | R-09 | P2 |
| FR-NOTIF-045 | R-07 | P1 |
| FR-NOTIF-046 | R-04 | P1 |
| FR-NOTIF-047 | R-37 | P8 |
| FR-NOTIF-051 | R-31 | P6 |
| FR-SCH-001 | R-09 | P2 |
| FR-SCH-002 | R-09 | P2 |
| FR-SCH-003 | R-09 | P2 |
| FR-SCH-004 | R-09 | P2 |
| FR-SCH-005 | R-09 | P2 |
| FR-SCH-006 | R-09 | P2 |
| FR-SCH-009 | R-13 | P3 |
| FR-SCH-010 | R-09 | P2 |
| FR-SCH-011 | R-34 | P7 |
| FR-SCH-013 | R-21 | P3 |
| FR-SCH-014 | R-09 | P2 |
| FR-SCH-015 | R-21 | P3 |
| FR-SCH-016 | R-14 | P3 |
| FR-SCH-017 | R-17 | P3 |
| FR-SCH-018 | R-15 | P3 |
| FR-SCH-019 | R-15 | P3 |
| FR-SCH-020 | R-14 | P3 |
| FR-SCH-021 | R-12 | P2 |
| FR-SCH-022 | R-09 | P2 |
| FR-SCH-023 | R-18 | P3 |
| FR-SCH-024 | R-12 | P2 |
| FR-SCH-025 | R-37 | P8 |
| FR-SCH-026 | R-37 | P8 |
| FR-SCH-027 | R-09 | P2 |
| FR-SUB-001 | R-19 | P3 |
| FR-SUB-002 | R-34 | P7 |
| FR-SUB-004 | R-17 | P3 |
| FR-SUB-005 | R-17 | P3 |
| FR-SUB-006 | R-20 | P3 |
| FR-SUB-007 | R-17 | P3 |
| FR-SUB-008 | R-17 | P3 |
| FR-SUB-009 | R-17 | P3 |
| FR-SUB-011 | R-17 | P3 |
| FR-SUB-012 | R-18 | P3 |
| FR-SUB-013 | R-18 | P3 |
| FR-SUB-014 | R-18 | P3 |
| FR-SUB-015 | R-20 | P3 |
| FR-SUB-016 | R-18 | P3 |
| FR-SUB-017 | R-18 | P3 |
| FR-SUB-018 | R-18 | P3 |
| FR-SUB-019 | R-20 | P3 |
| FR-SUB-020 | R-20 | P3 |
| FR-SUB-021 | R-20 | P3 |
| FR-SUB-022 | R-20 | P3 |
| FR-SUB-024 | R-17 | P3 |
| FR-SUB-025 | R-15 | P3 |
| FR-SUB-026 | R-15 | P3 |
| FR-SUB-027 | R-18 | P3 |
| FR-SUB-028 | R-21 | P3 |
| FR-SUB-029 | R-15 | P3 |
| FR-SUB-030 | R-17 | P3 |
| FR-SUB-033 | R-18 | P3 |
| FR-SUB-034 | R-37 | P8 |
| NFR-001 | R-32 | P6 |
| NFR-002 | R-02 | P0 |
| NFR-004 | R-40 | P8 |
| NFR-005 | R-40 | P8 |
| NFR-006 | R-34 | P7 |
| NFR-007 | R-05 | P1 |
| NFR-008 | R-16 | P3 |
| NFR-009 | R-02 | P0 |
| NFR-010 | R-32 | P6 |
| NFR-011 | R-40 | P8 |
| NFR-012 | R-39 | P8 |
| NFR-013 | R-26 | P5 |
| NFR-014 | R-39 | P8 |
| NFR-015 | R-39 | P8 |
| NFR-017 | R-05 | P1 |
| NFR-018 | R-06 | P1 |
| NFR-019 | R-06 | P1 |
| NFR-020 | R-13 | P3 |
| NFR-021 | R-32 | P6 |
| NFR-023 | R-16 | P3 |
| NFR-024 | R-38 | P8 |
| NFR-025 | R-02 | P0 |
| NFR-026 | R-08 | P1 |
| NFR-027 | R-04 | P1 |
| NFR-028 | R-04 | P1 |
| NFR-029 | R-10 | P2 |
| NFR-031 | R-04 | P1 |
| NFR-032 | R-41 | P8 |
| NFR-033 | R-41 | P8 |
| NFR-035 | R-41 | P8 |
| NFR-036 | R-41 | P8 |
| NFR-037 | R-41 | P8 |
| NFR-039 | R-01 | P0 |
| NFR-041 | R-03 | P0 |
| NFR-042 | R-03 | P0 |
| NFR-043 | R-03 | P0 |
| NFR-045 | R-03 | P0 |
| NFR-047 | R-03 | P0 |
| NFR-048 | R-12 | P2 |
| NFR-049 | R-03 | P0 |
| NFR-052 | R-12 | P2 |
| NFR-053 | R-38 | P8 |
| NFR-055 | R-03 | P0 |
| NFR-056 | R-40 | P8 |
| NFR-057 | R-40 | P8 |
| NFR-059 | R-29 | P6 |
| NFR-060 | R-38 | P8 |

## Appendix B — Counts

### B.1 Rows per package

| Package | Name | Phase | Size | Must rows |
|---|---|---|---|---|
| R-01 | Repository, build and CI | P0 | L | 1 |
| R-02 | Staging environment, security headers and demonstrator mode | P0 | M | 3 |
| R-03 | Shared shell | P0 | M | 7 |
| R-04 | Email sending | P1 | L | 8 |
| R-05 | Registration and email verification | P1 | M | 10 |
| R-06 | Sign-in, sessions and password reset | P1 | L | 5 |
| R-07 | Notification list, dashboard frame and My account | P1 | L | 11 |
| R-08 | Staff roles, account administration, audit log and test accounts | P1 | L | 16 |
| R-09 | Reference lists, school records and import | P2 | L | 14 |
| R-10 | Air-quality ingestion, stations and status page | P2 | L | 8 |
| R-11 | Air-quality display rules and nearest station | P2 | M | 15 |
| R-12 | School map and school page (public parts) | P2 | L | 12 |
| R-13 | Representative invitations | P3 | L | 13 |
| R-14 | My school and school situation | P3 | M | 4 |
| R-15 | Work queue and review workflow | P3 | L | 13 |
| R-16 | File uploads | P3 | M | 2 |
| R-17 | Submissions and per-group review | P3 | L | 10 |
| R-18 | Group statuses and completion score on the map and school page | P3 | L | 20 |
| R-19 | Solution groups | P3 | S | 1 |
| R-20 | Difficulty reports and operator follow-up | P3 | M | 7 |
| R-21 | School record proposals | P3 | M | 4 |
| R-22 | Articles, handbook and expert review | P4 | L | 9 |
| R-23 | Representatives' articles | P4 | M | 4 |
| R-24 | Success stories and sharing | P4 | M | 7 |
| R-25 | Guidance texts | P4 | M | 2 |
| R-26 | Linked school and dashboard blocks | P5 | L | 18 |
| R-27 | Hourly alert check and alert emails | P5 | M | 10 |
| R-28 | Feedback report form and moderation | P6 | L | 9 |
| R-29 | Public board, opinions and flags | P6 | M | 10 |
| R-30 | Operator follow-up and My reports | P6 | L | 17 |
| R-31 | Need / Support connections | P6 | M | 4 |
| R-32 | Contact form, contact messages and abuse cases | P6 | L | 9 |
| R-33 | Help offers | P7 | M | 5 |
| R-34 | Help requests | P7 | L | 18 |
| R-35 | Help escalation and 14-day reminder | P7 | M | 9 |
| R-36 | Home, highlights and home content editor | P8 | L | 25 |
| R-37 | Demonstration sessions and sample items | P8 | XL | 18 |
| R-38 | Analytics and CSV export | P8 | M | 6 |
| R-39 | Retention jobs | P8 | M | 3 |
| R-40 | Legal pages, footer and accessibility review | P8 | M | 5 |
| R-41 | Go-live and production | P8 | M | 5 |
| **Total** | | | | **377** |

### B.2 Rows per phase

| Phase | Packages | Must rows |
|---|---|---|
| P0 Project skeleton | 3 | 11 |
| P1 Accounts and access | 5 | 50 |
| P2 Schools and air quality | 4 | 49 |
| P3 School progress loop (M5) | 9 | 74 |
| P4 Handbook (M3) | 4 | 22 |
| P5 Dashboard and alerts (M6) | 2 | 28 |
| P6 Feedback board (M4) | 5 | 49 |
| P7 School-to-school help (M7) | 3 | 32 |
| P8 Home, demonstrator tools and go-live | 6 | 62 |
| **Total** | **41** | **377** |

### B.3 Rows per area

| Area | Register Must / Agreed | Assigned in this roadmap | Check |
|---|---|---|---|
| M1 Public home (`HOME`) | 22 | 22 | OK |
| M2 School map and school page (`MAP`) | 20 | 20 | OK |
| M3 Handbook (`HBK`) | 19 | 19 | OK |
| M4 Feedback board (`FBK`) | 31 | 31 | OK |
| M5 School progress submission and review (`SUB`) | 29 | 29 | OK |
| M6 Personal dashboard (`DASH`) | 21 | 21 | OK |
| M7 School-to-school help (`HELP`) | 17 | 17 | OK |
| Accounts and roles (`ACC`) | 38 | 38 | OK |
| School records (`SCH`) | 24 | 24 | OK |
| Air quality (`AQ`) | 21 | 21 | OK |
| Notifications (`NOTIF`) | 40 | 40 | OK |
| Staff tools (`ADM`) | 48 | 48 | OK |
| Non-functional (`NFR`) | 47 | 47 | OK |
| **Total** | **377** | **377** | OK |

The total is 377, as in PRD §6; each row is assigned to exactly one package.

## Decisions on the points raised

Points found while drafting; the product owner accepted each recommendation on
2026-11-28. They are recorded in `DEC-194`, which approves this roadmap.

| ID | Point | Decision |
|---|---|---|
| Q-01 | P3 to P7 need a school representative on staging; in demonstrator mode the role exists only within demonstration sessions and the invitation is hidden (`DEC-115`, FR-ADM-035, `DEC-189` (8)); sessions come in P8 (R-37). | Demonstrations of P3–P7 on staging run with demonstrator mode **off**, on fictitious schools with clearly invented names, with team addresses only; the mode is switched back on and the deployment removed afterwards (§2.4). This also tests the "mode off" path of FR-ACC-038. |
| Q-02 | The WAQI draft predates the rewrite (history "to show short trends", superseded runbook, placeholder address). | Update it before P2: latest hourly values on public pages; history kept up to 2 years for staff and analytics, no public charts; aggregated figures in exports only with WAQI's agreement; the planned team domain. |
| Q-03 | Rows that list features of several modules close in the package where the last listed feature is built (§2.3); hence Solution groups (R-19) comes after group statuses (R-18). | Principle confirmed. |
| Q-04 | Cross-cutting rows besides the NFR examples: NFR-007, NFR-009, NFR-019, NFR-039, NFR-048, NFR-055, FR-ACC-011, FR-ADM-040, FR-NOTIF-002, FR-NOTIF-003, FR-NOTIF-007, FR-NOTIF-009, FR-NOTIF-040. | List confirmed. |
| Q-05 | The two or three demonstrator wards / communes are not chosen (FR-ADM-028). | Chosen by the owner before P2; the spreadsheet is prepared from public sources with a source note per school (FR-SCH-027). |
| Q-06 | "Production only at the end of P8" contradicts the Confirmation of ADR 0007; the Confirmation of ADR 0006 expects the fetch job in the skeleton. | Both Confirmation lines are amended with the approval of this roadmap: production checks in R-41, the fetch-job check in R-10. |
| Q-07 | The VN_AQI bands are "to be specified" (glossary, PRD §8 #4). | The six bands of Decision 1459/QĐ-TCMT are recorded as a decision before P2. *Decided by `DEC-201` (Table 1 of the decision, official colours).* |
| Q-08 | The daily-recommendation rule table (FR-ADM-019) is written nowhere. | The owner writes it (level × situation items → key) as a decision before P4. |
| Q-09 | Real content is not planned anywhere. | A content track for the owner (§3). |
| Q-10 | Which retention rules run while demonstrator mode is on (NFR-012 note, `DEC-169`). | Token clean-up, email send logs, alert logs and server logs follow their periods in every mode; content periods only with the mode off (R-39). |
| Q-11 | Registration records acceptance of the privacy notice before the legal pages exist. | A draft notice marked as draft on staging; the final one in R-40 before production. |
| Q-12 | NFR-037 requires no secret in the repository, whose history predates the rewrite. | The secret scan of the release commit is clean and no credential of the discarded code is reused (§5.2 line 1). |
| Q-13 | The wireframes fix the home and dashboard order, Should rows FR-HOME-005 and FR-DASH-003. | Built to the wireframes; both rows recorded as met by R-36 and R-26 in the Release 2 list. |
| Q-14 | Checking breached passwords online would add a processor. | A list bundled with the backend (R-05). |
| Q-15 | The team domain is needed in P1 for SPF, DKIM and DMARC. | Registered at the start of P1. |
| Q-16 | FR-SUB-020 restricts administrators to counts, which come with analytics (R-38). | Kept in R-20, where the restriction is built and tested. |
| Q-17 | The PRD and the user flows cite register v2.8; PRD §8 #10 lists the ADRs as to be written. | Citations refreshed with the approval of this roadmap. |
| Q-18 | The go-live checklist needs a durable home. | `docs/operations/go-live-checklist.md`, created from §5.2 in R-41. |

---

*End of document.*
