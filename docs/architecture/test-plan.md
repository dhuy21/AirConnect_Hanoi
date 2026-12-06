# Test plan — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.0 | Product owner | 2026-12-06 |

Item **D-3** of the design phase (`DEC-195`). It says how every work package
of the [roadmap](../product/roadmap.md) proves that it works: which tests,
with which tools, at which moment, and how the product owner accepts a package.
It makes the Definition of Done (roadmap §2.5) and NFR-039 measurable.

Choices of the product owner (2026-12-05): end-to-end tests with **Playwright**;
**every Must row has at least one check**; code coverage is **reported, not a
gate**; devices are checked **by hand** by the product owner with a checklist.

---

## 1. Test levels

| Level | What it proves | Tools | Runs |
|---|---|---|---|
| **Unit** | One rule in isolation: a calculation, a state change, a validation (for example the completion score, the alert window 06:00–18:00) | Backend: JUnit 5, AssertJ. Frontend: Vitest | Every pull request |
| **Integration** | A use case through the real stack below the browser: HTTP request → Spring → PostgreSQL 18 (Flyway migrations, constraints, transactions) | Spring Boot tests, MockMvc, Testcontainers | Every pull request |
| **Contract** | The API matches its approved contract (D-4) and the committed `openapi.json` | `OpenApiContractTest` (drift), contract comparison added with D-4 | Every pull request |
| **Architecture** | Module boundaries (ADR 0002) | ArchUnit | Every pull request |
| **Permissions** | Every action of the [roles and permissions](../product/roles-and-permissions.md) matrix: allowed for the roles it names, refused (403) for every other role and for visitors | Parameterised integration tests, one table per package | Every pull request |
| **Accessibility** | WCAG 2.2 AA rules a machine can check (NFR-041, NFR-042) | axe-core in Vitest (structure) and in Playwright (real rendering, colour contrast); token contrast script | Every pull request |
| **End-to-end** | A user flow (UF-nn) in a real browser, against the running image | Playwright: Chromium, Firefox and WebKit, at 360 × 800 and 1280 × 800 | Every pull request (P-T2) |
| **Manual** | What machines cannot judge: real devices and in-app browsers (NFR-043), screen-reader spot checks, wording, the "Done when" demonstration | Checklists (§6) | At each package acceptance and before go-live |
| **Security** | No secret committed, headers present, input refused when invalid | gitleaks, header tests (R-02), validation tests | Every pull request |

Performance targets (NFR-044) are *Should* and measured at the pilot; they are
not a gate of the MVP.

---

## 2. Traceability: every Must row has a check

- A test names the register rows it checks:
  - backend: the annotation `@Covers({"FR-ACC-006", "NFR-020"})` on the test method or class;
  - frontend and Playwright: the row IDs in square brackets at the start of the test name, e.g. `it('[FR-ACC-006] refuses an expired link', …)`.
- A row that cannot be checked automatically (for example "the privacy notice is reviewed", NFR-043 on a real phone) has a line in
  [`docs/qa/manual-checks.md`](../qa/manual-checks.md): row, check, who, date, result.
- A script, `scripts/traceability.py`, reads the register (Must rows), the test
  sources and the manual-check file, and prints every Must row with its checks.
  **CI fails if a row of a package marked *Done* in the roadmap has no check**
  (P-T1); rows of packages not yet done are reported only.
- The report is attached to each package's pull request, so the owner sees
  which rows are covered and how.

---

## 3. Rules every package follows

| # | Rule | Why |
|---|---|---|
| T-1 | **Permissions first.** For each new endpoint, the permission table lists every role; tests check the refusals as well as the allowed cases. | The roles matrix is the most sensitive part of the product (NFR-019). |
| T-2 | **Both modes.** A row tagged "Applies when demonstrator mode is on" is tested with the mode on and off; behaviour that differs between modes is tested in both. | FR-ACC-038: the same code serves the demonstrator and real users. |
| T-3 | **Time is controlled.** Code reads the time from an injected clock; tests set it. Hanoi-time edges are tested: 05:59 / 06:00 / 17:59 / 18:00, midnight in Hanoi versus UTC, the 2-hour out-of-date limit, 7, 14 and 30-day periods. | Alerts, retention and deadlines depend on time (NFR-049, FR-NOTIF-033). |
| T-4 | **Real database.** Integration tests run on PostgreSQL 18 with the real migrations; no in-memory substitute. Each test starts from a clean state. | The schema (D-1) enforces many rules itself. |
| T-5 | **Fictitious data only.** Test data uses invented names ("Trường THCS An Ví Dụ", `…@example.org`); never a real school's data (FR-ADM-039). Vietnamese cases are always included: diacritics, Đ, decomposed (NFD) input, long names, emoji. | Privacy and NFR-047 / NFR-048. |
| T-6 | **Emails are caught, never sent.** Tests and local runs send to Mailpit; tests read the caught email (subject, link, footer, no user text). The allow-list refusal is tested (NFR-031). | ADR 0008. |
| T-7 | **Jobs are called directly.** A scheduled job's service method is called by the test with a set clock; one test checks the lock (ADR 0006). | No waiting for the clock. |
| T-8 | **A bug gets a test.** Every fixed bug gets a test that failed before the fix. | No regression. |
| T-9 | **Flaky tests are fixed or removed the same day**, never retried silently. | A red CI must mean a real problem. |

---

## 4. Continuous integration

On every pull request into `rewrite` (all must pass before merge):

1. Backend: unit, integration, contract, architecture and permission tests (`./mvnw verify`).
2. Frontend: contrast check, unit and accessibility tests, build.
3. Image build, then the end-to-end tests against the image with PostgreSQL 18 and Mailpit (Playwright, three browsers, two viewports) (P-T2).
4. Secret scan.
5. Traceability report (§2), failing only for rows of packages marked *Done*.

Coverage (JaCoCo for the backend, Vitest for the frontend) is published with
the run for information; there is no threshold.

---

## 5. Acceptance of a package

A package is accepted when the Definition of Done (roadmap §2.5) holds:

1. CI is green, including the traceability report for the package's rows.
2. The **"Done when"** of the package is demonstrated to the product owner on
   staging — locally from the image until staging exists (`DEC-195`) — following
   a short script in the pull request: the steps and what should be seen.
3. The manual checks of the package (§6) are recorded in `docs/qa/manual-checks.md`.
4. The product owner approves; the package is merged and marked *Done* in the
   roadmap with its date.

---

## 6. Manual checklists

**Device check** (NFR-043), by the product owner, at each phase milestone and
before go-live, on the screens of the phase:

| Device / browser | Checks |
|---|---|
| iPhone, Safari | Pages load; text readable at 360 px; menu opens and closes; forms usable; no horizontal scrolling |
| Android, Chrome and Samsung Internet | Same |
| A link opened from Zalo and from Facebook (in-app browsers) | Same; sign-in and its cookies work; the link preview shows the demonstrator label (NFR-058) |
| Desktop: Chrome, Firefox, Edge, Safari | Same at 1200 px |

**Accessibility spot check** (NFR-041), at each phase milestone: the phase's
main flow with the keyboard only and with a screen reader (NVDA or VoiceOver);
zoom to 200 %; one result line per screen.

Results go to `docs/qa/manual-checks.md` (date, device, screen, result, issue
number if any).

---

## 7. Defects

A defect is a GitHub issue labelled `bug`, with the steps, what was expected and
what happened, and the register row concerned. A defect found during the
acceptance of a package blocks it until fixed; its fix comes with a test (T-8).

---

## 8. Decisions

Approved by the product owner (`DEC-197`).

| # | Decision | Reason |
|---|---|---|
| P-T1 | Rows are marked in tests (`@Covers`, `[ROW-ID]`); a script reports coverage of the Must rows; CI fails only for rows of packages marked *Done*. | "Every Must row has a check" becomes measurable without blocking work in progress. |
| P-T2 | End-to-end tests run on **every pull request**, against the built image. | Few flows at first, a few minutes; problems are found before merge, not at acceptance. |
| P-T3 | Manual checks are recorded in `docs/qa/manual-checks.md`, in the repository. | Durable, reviewable, linked to rows like the automated tests. |
| P-T4 | Code reads time through an injected clock (T-3) and every package follows rules T-1 to T-9. | Makes the time rules, permissions and both modes testable. |
