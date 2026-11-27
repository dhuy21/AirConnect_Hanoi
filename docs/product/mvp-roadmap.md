# MVP and roadmap — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.0 | Product owner | 2026-11-27 |

> **Superseded** (`DEC-170`): describes the discarded code; kept for traceability.

What the first complete demonstrator (the **MVP**) contains, and the order in
which it is built. Built from
[`requirements-register.md`](requirements-register.md) v1.2 (priorities),
[`gap-analysis.md`](gap-analysis.md) v1.0 (status of the code and work
packages W-01…W-35) and [`domain-model.md`](domain-model.md) v1.0. The roadmap
is ordered by dependencies only: it carries no dates and no capacity
assumptions. Sizes are the relative sizes of the gap analysis: **S** a few
days · **M** one to two weeks · **L** several weeks · **XL** a large rebuild,
for one developer.

## 1. MVP scope

**The MVP is the demonstrator with all seven modules (M1–M7) at the Must level
of the register:** every register row with priority *Must* and status *Agreed*
— **217 rows** — is implemented and verified. Should and Could rows are not part
of the MVP; they follow in Release 2 (section 4), unless a Must row needs them.

| Module | Must rows |
|---|---|
| M1 Public home (`HOME`) | 10 |
| M2 School map and school page (`MAP`) | 16 |
| M3 Handbook (`HBK`) | 10 |
| M4 Feedback board (`FBK`) | 17 |
| M5 School progress submission and review (`SUB`) | 23 |
| M6 Personal dashboard (`DASH`) | 7 |
| M7 School-to-school help (`HELP`) | 7 |
| Shared: accounts (`ACC`) 26 · schools (`SCH`) 23 · air quality (`AQ`) 15 · notifications (`NOTIF`) 18 · staff tools (`ADM`) 16 · non-functional (`NFR`) 29 | 127 |
| **Total** | **217** |

At the code snapshot `a105153`, 7 of these rows were done, 4 done only because
the feature was absent, 5 are met outside the code, and 201 were partial, wrong
or missing. The P0 hotfixes (pull requests #55–#58) close part of them; their
statuses are updated when the gap analysis is refreshed.

Every Must row that is not done is covered by at least one work package; the
traceability is in the appendix. The 7 Must rows without a package were
already met at `a105153`: four are done (FR-SCH-005, FR-HOME-001, FR-HBK-022,
FR-FBK-014), and three hold only because the feature did not exist yet; these
three are re-checked in their module's package: FR-MAP-012 (W-22), FR-AQ-005
(W-17), FR-HOME-021 (W-23).

## 2. Phases

Each phase ends with a milestone that can be shown. A phase starts when the
packages it depends on are done; packages inside a phase can run in parallel.

| Phase | Packages | Size | Milestone (what can be shown) |
|---|---|---|---|
| **0. Urgent fixes** | W-01 credentials · W-02 registration and sensitive data · W-03 endpoint access · W-04 invented data · W-05 sessions and headers · W-06 legal pages · W-07 go-live gate | code done (PRs #55–#58); operations per the [go-live runbook](../operations/go-live-runbook.md) | The current site is safe to show: no disclosed credentials, no sensitive data, no invented facts about real schools, legal pages, not indexed. |
| **1. Engineering base** | W-08 automated tests and CI gate · W-09 email delivery and background jobs | M · M | Tests run in CI and block a failing pull request; the platform can send an email and run a scheduled job. |
| **2. Accounts** | W-10 account and role model, single sign-in | XL | One account per person with granted roles (general user, school representative, editor, moderator, operator, administrator); refresh tokens in HttpOnly cookies and token versions (NFR-018, NFR-019); server-side checks from [`roles-and-permissions.md`](roles-and-permissions.md). |
| **3. Platform core** | W-11 notifications · W-12 schools and solution groups · W-14 file uploads | L · L · M | Notification list and settings; school records with ward/commune and ownership type; the six solution groups managed by administrators; private uploads. |
| **4. Workflows and data** | W-13 representative invitations · W-15 review workflow · W-17 air-quality ingestion | L · L · L | An administrator invites a representative for a school; moderators review items with history; live AQICN readings per station with the nearest station of each school (after the WAQI notification, FR-AQ-007). |
| **5. Staff and demonstration** | W-16 Staff area, work queues and audit log · W-18 demonstration sessions, test accounts and sample labels | L · L | Staff work from per-role queues with take / release / reassign; an administrator runs a live demonstration session on real schools with test accounts and ends it with "End and delete". |
| **6. School loop** (M5, M2) | W-19 school situation and record proposals · W-20 group updates, group status and completion score · W-21 difficulty reports · W-22 public map and school page | M · L · M · L | **Core demonstration:** a representative sends group updates, a moderator verifies them, and the map and school page show verified statuses and the completion score. |
| **7. Knowledge and dashboard** (M3, M6) | W-24 handbook editorial workflow · W-25 success stories and article ratings · W-28 personal dashboard, guidance texts and daily recommendations · W-29 air-quality alerts | L · M · L · M | Editors publish handbook articles and guidance texts; signed-in users get a dashboard for their linked school with daily recommendations and alerts. |
| **8. Community** (M4, M7) | W-26 feedback board · W-30 school-to-school help · W-31 account lifecycle, retention and consent | XL · L · M | Moderated public feedback board with operator follow-up; help offers and help requests between schools; account deletion, retention jobs and consent records. |
| **9. Home and acceptance** (M1) | W-23 public home · W-34 accessibility, phone layout and Vietnamese text (applied in every phase, closed here) | M · M | **MVP complete:** the public home brings together air quality, highlights and the handbook; the acceptance checks of section 3 pass. |

Dependency order inside the phases (from the gap analysis): W-19 → W-20 →
(W-21, W-22, W-25, W-30); W-24 → (W-25, W-28) → W-29; W-23 last, after W-17,
W-20, W-24 and W-26.

The longest dependency chain, weighted by size, is W-09 → W-10 → W-11 →
W-15 → W-16 → W-26 → W-23: it runs through the two largest packages, the
account model and the feedback board (both XL).

## 3. MVP acceptance

The MVP is accepted when all of the following hold:

1. All 217 Must rows are *Done*, each checked by a test or a recorded manual
   check, and the gap analysis has been refreshed to show it.
2. The API enforces [`roles-and-permissions.md`](roles-and-permissions.md):
   automated tests cover the action matrix for every role, including the
   refusals.
3. The data model follows [`domain-model.md`](domain-model.md); the old tables
   and fields the model excludes are removed by migrations.
4. The go-live checklist of `DEC-131` is complete (backups with one restore
   tested, monitoring, domain and region, cost ceiling, breach procedure, WAQI
   notification, email allow-list).
5. The demonstrator meets the accessibility, device and performance
   requirements of the register (NFR-042 to NFR-044; `DEC-127`, `DEC-128`).
6. A live demonstration session can be run end to end on real schools with
   test accounts and deleted afterwards.

## 4. After the MVP

- **Release 2 — Should rows** of every package, and the packages that hold no
  Must row: W-27 contact messages and data requests in the platform, W-32
  analytics and CSV export, W-33 status page and failure alerts.
- **Release 3 — Could rows** (W-35), each after the package of its module.
- **Pilot gate** — deferred register rows and the decisions reserved for the
  pilot: an organisation as data controller, the impact-assessment and
  cross-border dossiers, Decree 147/2024, two-factor sign-in for staff, the
  remaining retention periods, Vietnamese legal review of the legal pages.

## 5. Risks to the plan

| Risk | Effect | Response |
|---|---|---|
| The account model (W-10, XL) is a rebuild of authentication | Every later package waits for it | Start it first after phase 1; keep the P0 interim session hardening until it lands |
| Frontend and backend on two `*.up.railway.app` subdomains are cross-site | HttpOnly session cookies are blocked by browsers | Decide in W-10: a proxy through Next.js or the team's own domain (`DEC-120`) |
| WAQI answers late or refuses | No live air quality in M1, M2, M6 | Send the notification now; build W-17 behind the source abstraction (FR-AQ-009) |
| No automated tests today | Regressions in permissions and data rules | W-08 before W-10; every package adds its tests |
| The feedback board (W-26, XL) is large | Phase 8 is long | It depends only on phases 2–5, so it can start in parallel with phases 6–7 if there is a second developer |

## Appendix — Must rows per work package

A row listed under several packages is first fixed in its P0 package and
completed in the later one.

| Package | Must rows (status at `a105153`: Mi missing · W wrong · P partial · D done · Dv done, vacuous · NC not code) |
|---|---|
| W-01 | FR-ACC-020 (P), NFR-026 (W) |
| W-02 | FR-ACC-005 (W), FR-ACC-009 (W), FR-SCH-020 (W), FR-DASH-021 (W), NFR-001 (W), NFR-007 (W) |
| W-03 | FR-ACC-011 (W), FR-ACC-027 (W), FR-SCH-019 (W), FR-SUB-015 (W), FR-SUB-027 (W), FR-HELP-004 (W), FR-HELP-008 (W), NFR-019 (P), NFR-025 (P) |
| W-04 | FR-SCH-023 (W), FR-SUB-027 (W), FR-MAP-025 (W), FR-AQ-021 (W), FR-HBK-014 (W), FR-HBK-015 (W), FR-ADM-039 (W), NFR-036 (W) |
| W-05 | FR-ACC-013 (P), NFR-017 (W), NFR-018 (W), NFR-025 (P) |
| W-06 | FR-MAP-002 (D), FR-AQ-006 (Mi), NFR-005 (NC), NFR-052 (W), NFR-055 (Mi), NFR-056 (P), NFR-057 (Mi) |
| W-07 | FR-AQ-007 (Mi), NFR-004 (NC), NFR-005 (NC), NFR-032 (P), NFR-033 (NC), NFR-037 (NC), NFR-053 (NC) |
| W-09 | FR-NOTIF-003 (Mi), FR-NOTIF-007 (Mi), FR-NOTIF-008 (Mi), FR-NOTIF-009 (Mi), FR-NOTIF-046 (Mi), NFR-027 (Mi), NFR-031 (Mi) |
| W-10 | FR-ACC-001 (P), FR-ACC-002 (P), FR-ACC-003 (P), FR-ACC-004 (P), FR-ACC-005 (W), FR-ACC-006 (W), FR-ACC-007 (P), FR-ACC-008 (P), FR-ACC-009 (W), FR-ACC-010 (W), FR-ACC-012 (W), FR-ACC-013 (P), FR-ACC-014 (Mi), FR-ACC-016 (W), FR-ACC-017 (Mi), FR-ACC-020 (P), FR-NOTIF-011 (Mi), FR-ADM-021 (Mi), NFR-006 (Mi), NFR-017 (W), NFR-019 (P), NFR-020 (Mi) |
| W-11 | FR-NOTIF-001 (Mi), FR-NOTIF-002 (Mi), FR-NOTIF-006 (Mi), FR-NOTIF-040 (Mi), FR-NOTIF-041 (Mi), FR-NOTIF-042 (Mi), FR-NOTIF-047 (Mi) |
| W-12 | FR-SCH-001 (P), FR-SCH-002 (W), FR-SCH-003 (Mi), FR-SCH-004 (W), FR-SCH-009 (Mi), FR-SCH-010 (W), FR-SCH-011 (Mi), FR-SCH-014 (Mi), FR-SCH-021 (P), FR-SCH-022 (P), FR-SCH-027 (P), FR-SUB-001 (W), FR-ADM-027 (Mi), FR-ADM-028 (W) |
| W-13 | FR-ACC-021 (Mi), FR-ACC-022 (Mi), FR-ACC-023 (Dv), FR-ACC-025 (Mi), FR-ACC-026 (Mi), FR-ACC-027 (W), FR-ACC-028 (P), FR-ADM-024 (Mi) |
| W-14 | NFR-008 (Mi) |
| W-15 | FR-SUB-024 (P), FR-SUB-025 (W), FR-SUB-026 (Mi), FR-SUB-027 (W), FR-SUB-028 (P), FR-SUB-029 (P), FR-SUB-030 (P), FR-NOTIF-016 (Mi), FR-ADM-008 (P) |
| W-16 | FR-ADM-001 (W), FR-ADM-002 (P), FR-ADM-003 (Mi) |
| W-17 | FR-AQ-001 (Mi), FR-AQ-002 (Mi), FR-AQ-003 (W), FR-AQ-004 (W), FR-AQ-006 (Mi), FR-AQ-008 (Mi), FR-AQ-009 (W), FR-AQ-012 (W), FR-AQ-014 (Mi), FR-AQ-017 (W), FR-AQ-019 (Mi), FR-AQ-021 (W) |
| W-18 | FR-ACC-032 (P), FR-ACC-036 (Mi), FR-SCH-024 (D), FR-SCH-025 (Mi), FR-SCH-026 (Mi), FR-SUB-034 (Mi), FR-HBK-019 (Mi), FR-FBK-031 (Mi), FR-DASH-024 (Mi), FR-HELP-018 (Mi), FR-NOTIF-047 (Mi), FR-ADM-033 (Mi), FR-ADM-034 (Mi), FR-ADM-035 (Mi), FR-ADM-036 (Mi) |
| W-19 | FR-SCH-013 (Mi), FR-SCH-015 (P), FR-SCH-016 (Mi), FR-SCH-017 (Mi), FR-SCH-018 (Mi), FR-SUB-008 (Mi) |
| W-20 | FR-SUB-004 (P), FR-SUB-005 (W), FR-SUB-009 (P), FR-SUB-011 (D), FR-SUB-012 (W), FR-SUB-013 (W), FR-SUB-014 (Mi), FR-SUB-015 (W), FR-SUB-016 (Mi), FR-SUB-033 (Mi) |
| W-21 | FR-SUB-006 (Mi), FR-SUB-019 (Mi), FR-SUB-020 (Mi), FR-ADM-011 (Mi) |
| W-22 | FR-MAP-001 (P), FR-MAP-004 (Mi), FR-MAP-005 (Mi), FR-MAP-008 (Mi), FR-MAP-009 (P), FR-MAP-011 (Mi), FR-MAP-013 (P), FR-MAP-015 (W), FR-MAP-019 (Mi), FR-MAP-020 (Mi), FR-MAP-021 (Mi), FR-MAP-022 (Mi), FR-MAP-025 (W), FR-MAP-027 (P) |
| W-23 | FR-HOME-002 (P), FR-HOME-003 (P), FR-HOME-006 (P), FR-HOME-007 (W), FR-HOME-010 (W), FR-HOME-011 (Mi), FR-HOME-017 (Mi), FR-HOME-022 (Mi) |
| W-24 | FR-HBK-001 (W), FR-HBK-003 (P), FR-HBK-006 (Mi), FR-HBK-009 (W), FR-HBK-011 (Mi), FR-HBK-013 (Mi), FR-ADM-017 (Mi) |
| W-25 | FR-HBK-019 (Mi) |
| W-26 | FR-FBK-001 (W), FR-FBK-002 (Mi), FR-FBK-003 (P), FR-FBK-005 (Mi), FR-FBK-007 (P), FR-FBK-008 (Mi), FR-FBK-009 (Mi), FR-FBK-012 (Mi), FR-FBK-033 (W), FR-FBK-015 (Mi), FR-FBK-017 (Mi), FR-FBK-019 (Mi), FR-FBK-020 (Mi), FR-FBK-026 (Mi), FR-FBK-029 (Mi), FR-NOTIF-026 (Mi), FR-ADM-011 (Mi), FR-ADM-012 (Mi) |
| W-28 | FR-AQ-027 (Mi), FR-DASH-001 (P), FR-DASH-002 (Mi), FR-DASH-005 (W), FR-DASH-012 (Mi), FR-DASH-015 (Mi) |
| W-29 | FR-NOTIF-030 (Mi) |
| W-30 | FR-HELP-001 (Mi), FR-HELP-002 (Mi), FR-HELP-004 (W), FR-HELP-005 (Mi), FR-HELP-008 (W), FR-HELP-009 (Mi), FR-HELP-018 (Mi), FR-NOTIF-020 (Mi), FR-NOTIF-021 (Mi), FR-ADM-011 (Mi) |
| W-31 | FR-ADM-021 (Mi), NFR-006 (Mi), NFR-012 (Mi), NFR-015 (Mi) |
| W-34 | NFR-042 (P), NFR-043 (W), NFR-045 (P), NFR-047 (Mi) |
