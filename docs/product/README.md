# Product documentation

Single source of truth for **what** AirConnect Hanoi must do and **why**.
It is written and approved before the corresponding code is built; code that
disagrees with an approved document is a bug in one of the two, and the
conflict is raised in the decision log.

> Technical decisions (architecture, libraries, infrastructure) belong in
> [`docs/adr/`](../adr/). This folder holds **product** decisions only.

## Documents

| Document | Purpose | Status |
|---|---|---|
| [`sources/`](sources/README.md) | Original requirement documents (line-numbered extractions) and their analysis. Evidence only, not requirements. | Complete |
| [`decision-log.md`](decision-log.md) | Open issues (`ISS-`) and the decisions that close them (`DEC-`). Started first and kept up to date throughout. | Approved v2.20 |
| [`vision-and-scope.md`](vision-and-scope.md) | Problem, goals and success metrics, users, scope (in / out / later), constraints, risks. | Approved v2.0 |
| [`glossary.md`](glossary.md) | One agreed meaning per term. | Approved v3.0 |
| [`requirements-register.md`](requirements-register.md) | Every consolidated requirement with its status, priority and sources. | Approved v2.11 |
| [`roles-and-permissions.md`](roles-and-permissions.md) | Who may do and see what, by role: general rules, action matrix, visibility of sensitive data. | Approved v2.0 |
| [`domain-model.md`](domain-model.md) | Entities, attributes, relationships, lifecycles and data classification (logical). | Approved v2.2 |
| [`prd.md`](prd.md) | Product requirements: product overview, users and personas, user stories per module (MVP / Later), release scope, open questions. Summarises the register; adds no requirement. | Approved v1.6 |
| [`user-flows.md`](user-flows.md) | 33 user flows (UF-01 to UF-33): steps with screens and register rows, error paths, demonstrator-mode differences, diagrams; screen inventory. | Approved v1.4 |
| [`wireframes/`](wireframes/README.md) | Low-fidelity HTML wireframes of the 53 screens of the user flows, at 360 px and 1200 px, with states and notes citing the register. | Approved v1.0 |
| [`gap-analysis.md`](gap-analysis.md) | Snapshot of the code at `a105153` against the register, the roles matrix and the domain model; urgent actions and prioritised work list. | Superseded — describes the discarded code (`DEC-170`) |
| [`roadmap.md`](roadmap.md) | Roadmap of the rewrite: phase P0, design phase D (`DEC-195`), phases P1–P8 and 41 work packages R-01 to R-41 covering the 377 Must rows, Definition of Done, go-live checklist. | Approved v1.7 |
| [`../architecture/database-schema.md`](../architecture/database-schema.md) | Physical database schema (D-1): conventions and the 58 PostgreSQL tables, with their constraints and personal columns. | Approved v1.2 |
| [`../architecture/test-plan.md`](../architecture/test-plan.md) | Test plan (D-3): test levels and tools, traceability of the Must rows, rules for every package, acceptance, manual checklists. | Approved v1.0 |
| [`../api/README.md`](../api/README.md) | API contract of phase P1 (D-4): conventions, endpoints, error codes; machine-readable in `p1.openapi.yaml`. | Approved v1.0 |
| [`../api/p2.md`](../api/p2.md) | API contract of phase P2 (schools and air quality, R-09 to R-12); machine-readable in `p2.openapi.yaml`. | Approved v1.0 |
| [`mvp-roadmap.md`](mvp-roadmap.md) | MVP scope (all Must rows, modules M1–M7), phases ordered by dependencies, acceptance criteria, later releases. | Superseded — describes the discarded code (`DEC-170`) |
| [`../operations/`](../operations/) | Operations documents: [go-live runbook](../operations/go-live-runbook.md) for the P0 hotfixes; [WAQI notification draft](../operations/waqi-notification.md). | Runbook: Superseded — describes the discarded code (`DEC-170`); WAQI notification draft: still valid |

Architecture decision records: [`docs/adr/`](../adr/README.md), ADRs 0002 to 0009
accepted (`DEC-191` to `DEC-193`).

Next: phase D of the [roadmap](roadmap.md) (`DEC-195`): D-1 schema, D-3 test plan
and D-4 API contract are approved (`DEC-196` to `DEC-198`); D-2, the design system
and mockups, waits for the product owner's designs. Hosting is Google Cloud Platform
(ADR 0010, `DEC-199`); no hosting work until its phase. The backend of phase P1 is
coded now, locally, one package at a time, starting with R-04 (`DEC-200`).

## Order of work

1. **Strategic decisions** — the few choices Vision & Scope cannot be written
   without, recorded in `decision-log.md`.
2. **Vision & Scope** → 3. **Glossary** → 4. **Requirements register**.
5. **Detailed decisions** — remaining conflicts, resolved module by module.

Each document goes through the approval gate below before the next starts.

## Identifiers

| Prefix | Meaning | Example |
|---|---|---|
| `BR-nnn` | Business requirement — goal or outcome the product exists for | `BR-003` |
| `FR-<AREA>-nnn` | Functional requirement — behaviour of the system | `FR-MAP-012` |
| `NFR-nnn` | Non-functional requirement — quality attribute (security, privacy, performance, accessibility, language…) | `NFR-007` |
| `CON-nnn` | Constraint — imposed from outside (law, data availability, budget, partner) | `CON-002` |
| `ASM-nnn` | Assumption — believed true but not verified; must be checked | `ASM-004` |
| `ISS-nnn` | Issue — conflict, gap, ambiguity or open question | `ISS-015` |
| `DEC-nnn` | Decision — closes one or more issues | `DEC-006` |

- `<AREA>` codes (e.g. `MAP`, `AQ`, `ACC`) are defined in the requirements
  register once the scope is decided.
- IDs are never reused or renumbered. A removed item keeps its ID with status
  `Rejected`.
- `D1`–`D4` are reserved for source documents (see
  [`sources/README.md`](sources/README.md)) — hence `DEC`, not `D`, for decisions.

## Statuses

**Requirement / issue status**

| Status | Meaning |
|---|---|
| `Proposed` | Written down, not yet agreed by the product owner. |
| `Conflict` | Sources disagree; linked to an open `ISS`. |
| `Agreed` | Accepted by the product owner. |
| `Deferred` | Agreed as valid but out of the current scope (kept for later). |
| `Rejected` | Will not be done; the reason is recorded in a `DEC`. |
| `Open` / `Closed` | For `ISS` entries only. A closed issue names the `DEC` that closed it. |

**Document status** — shown in each document's header:
`Draft` → `In review` → `Approved vX.Y` → `Superseded`.

**Priority** (requirements register only, MoSCoW): `Must` · `Should` · `Could` · `Won't (this release)`.

## Writing rules

1. **English.** Vietnamese terms are kept in parentheses on first use, e.g.
   *response scenario (kịch bản ứng phó)*.
2. **One requirement per row.** Phrase it as "The system shall …" (or
   "<Role> shall be able to …"), so it can be tested.
3. **Every requirement cites its origin**: a source line (`D2:L0410`), a
   decision (`DEC-004`), or `New — proposed by <who>` when it has no source.
4. **Never resolve a conflict silently.** Open an `ISS`, propose options, let
   the product owner decide, record the `DEC`.
5. **Glossary terms are used exactly as defined.**

## Approval gate

1. Draft written (AI-assisted) and marked `Draft`.
2. Questions that need a decision are put to the product owner; answers are
   recorded as `DEC` entries.
3. Draft revised and marked `In review`.
4. Product owner approves → marked `Approved v1.0`; merged via pull request
   into `staging`.
5. After approval, any change requires a new `DEC` and a version bump
   (`v1.1`, `v2.0`). Git history is the change log.

The **product owner is the sole approver** of every document in this folder.

## Document header

Every document starts with:

```markdown
| Status | Version | Owner | Last updated |
|---|---|---|---|
| Draft | 0.1 | Product owner | YYYY-MM-DD |
```
