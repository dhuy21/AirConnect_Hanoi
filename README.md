# AirConnect Hanoi

A web platform that links Hanoi schools so they can reduce the impact of air
pollution on children: a public school map with hourly air quality, a
handbook, a moderated feedback board, school progress updates reviewed by
staff, a personal dashboard with alerts, and school-to-school help.

This branch is the **rewrite** in Angular and Spring Boot (`DEC-170`). What the
platform must do, and in which order it is built, is in [`docs/`](docs/):

- product documents: [`docs/product/`](docs/product/README.md) — requirements
  register, PRD, user flows, wireframes, decision log;
- architecture decision records: [`docs/adr/`](docs/adr/README.md);
- the [roadmap](docs/product/roadmap.md): phases P0–P8 and work packages R-01 to R-41.

## Layout

| Folder | Content |
|---|---|
| `backend/` | Spring Boot application (Java 25, Maven): the API under `/api`, and the Angular build served on the same origin (ADR 0002, ADR 0003) |
| `frontend/` | Angular application; its API client is generated from `backend/openapi.json` |
| `docs/` | Product documents and ADRs |
| `.github/` | CI: backend and frontend tests, OpenAPI drift check, module-boundary test, secret scan, image build |

## Run locally

Requirements: JDK 25, Node 22.22 or later, Docker.

```bash
docker compose up -d db mail            # PostgreSQL 18 and the Mailpit mail catcher (http://localhost:8025)
cd backend && ./mvnw spring-boot:run    # API on http://localhost:8080
cd frontend && npm ci && npm start      # Angular on http://localhost:4200, /api proxied to the backend
```

Without the compose database, `./mvnw spring-boot:test-run` starts the backend
with a throw-away PostgreSQL container.

The whole platform as one image: `docker compose --profile app up --build`
(http://localhost:8080).

## Tests

```bash
cd backend && ./mvnw verify     # tests, OpenAPI drift check, architecture test
cd frontend && npm test         # unit tests (Vitest)
```

After changing the API, regenerate the contract and commit it:
`./mvnw test -Dtest=OpenApiContractTest -Dopenapi.write=true`.
