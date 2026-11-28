---
status: accepted (DEC-191)
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0002 — Application architecture and repository layout

## Context and Problem Statement

The platform is rewritten from scratch with Angular (TypeScript) for the
frontend and Spring Boot for the backend (`DEC-170`). The first release is a
demonstrator, built as the base of the real product, so that opening it to
real users needs no rebuild (Vision & Scope SC-6). A small team builds and runs
it, on a budget of about 5–10 USD a month.

How should the backend be split, how should the repository be organised, and
how do the frontend and the backend share the API contract?

## Decision Drivers

- Small team: one thing to build, test, deploy and monitor where possible.
- Low cost: each extra running service adds to the monthly bill
  (NFR-040; the product owner's ceiling is about 5–10 USD a month).
- Base of the real product (SC-6): the code must be able to grow to the pilot
  without a rebuild.
- Automated tests of the core rules run in CI (NFR-039); secrets are scanned in
  CI (NFR-026).
- The previous code redeclared backend types by hand in the frontend, and
  contract drift broke production (ADR 0001).
- The register is organised by functional area (ACC, SCH, SUB, MAP, AQ, HOME,
  HBK, FBK, DASH, HELP, NOTIF, ADM), and the domain model by the same areas.

## Considered Options

Backend structure:

1. **Modular monolith**: one Spring Boot application, one package per
   functional area, with enforced boundaries.
2. **Microservices**: one service per area or group of areas.
3. **Layered monolith**: one application organised by technical layer
   (controllers, services, repositories) rather than by area.

Repository:

- **a. Monorepo**: `frontend/` and `backend/` in this repository.
- **b. Two repositories**, one per application.

## Decision Outcome

Chosen options: **1. Modular monolith** and **a. Monorepo**, because they give
one deployable backend and one place for documents, code and CI, which is what
a small team on a small budget can run, while the area packages keep the code
ready to grow.

### Repository layout

```text
backend/     Spring Boot application (one deployable)
frontend/    Angular application
docs/        product documents and ADRs (this folder)
.github/     CI workflows
```

The code of the discarded implementation (`apps/`, `packages/`, the pnpm and
Turborepo files) is not carried over to the rewrite branch; it stays in the
git history. The build tool and the exact versions of Java, Spring Boot and
Angular are set when the project skeleton is created.

### Backend modules

- One top-level package per functional area of the register: `accounts` (ACC),
  `schools` (SCH), `submissions` (SUB), `airquality` (AQ), `handbook` (HBK),
  `feedback` (FBK), `dashboard` (DASH, alerts included), `help` (HELP),
  `notifications` (NOTIF), `staff` (ADM: work queue, audit, analytics,
  administration), plus `shared` for cross-cutting code. The map (MAP) and the
  home (HOME) are read views served by the modules that own the data.
- Demonstrator mode (FR-ACC-038) is one configuration value read through one
  shared component; no module reads it directly from the environment.
- A module uses another module only through that module's public service
  classes, never through its repositories or entities. One architecture test
  in CI checks this rule.

### API contract

- The backend exposes a JSON REST API under `/api`. The frontend and the
  backend are deployed together, so the API is not versioned.
- The backend generates its OpenAPI description from the code. The file is
  committed as `backend/openapi.json`, and CI fails when it differs from what
  the code generates.
- The frontend's TypeScript client and types are generated from that file
  during the frontend build; nobody writes API types by hand. The generator is
  chosen with the skeleton.

### Consequences

- Good, because there is one backend to deploy, monitor and pay for.
- Good, because a change to the API shows up as a compile error in the
  frontend, as ADR 0001 intended.
- Good, because a module boundary that is respected now can become a separate
  service later if the pilot ever needs it.
- Bad, because a fault in one module can stop the whole backend; acceptable
  for a best-effort demonstrator (NFR-034).
- Bad, because the boundary rule needs discipline and an architecture test.

### Confirmation

- The skeleton has the layout above, and CI runs the backend tests, the
  frontend tests, the OpenAPI drift check, the architecture test and the
  secret scan on every pull request.

## Pros and Cons of the Options

### 1. Modular monolith

- Good, because it is one deployable with in-process calls and one database
  transaction where a workflow touches several areas (for example a review
  decision that also writes a notification and an audit entry).
- Good, because the packages follow the register areas, so a requirement is
  easy to locate in the code.
- Bad, because the boundaries are enforced by a test, not by the network.

### 2. Microservices

- Good, because each service can be deployed and scaled alone.
- Bad, because a small team would run several services, databases or schemas,
  and service-to-service authentication, at a cost the budget does not allow.
- Bad, because many workflows cross areas (review → notification → audit) and
  would need distributed transactions or events.

### 3. Layered monolith

- Good, because it is the default tutorial structure.
- Bad, because the code of one area is spread over every layer, and the areas
  grow into each other with no visible boundary.

### a. Monorepo

- Good, because one pull request can change the API and its use in the
  frontend together, and CI checks both.
- Good, because the documents stay next to the code they describe.
- Neutral, because the CI has to build two toolchains (Java and Node).

### b. Two repositories

- Good, because each application has its own history.
- Bad, because an API change needs two coordinated pull requests and the
  contract can drift between them.

## More Information

- Supersedes [ADR 0001](0001-shared-types-from-openapi.md), which described
  the discarded NestJS and Next.js code. Its principle (one contract generated
  from the backend, a drift check in CI) is kept.
- Related: [ADR 0003](0003-frontend-rendering-and-delivery.md) (how the
  frontend is delivered), [ADR 0004](0004-database.md).
