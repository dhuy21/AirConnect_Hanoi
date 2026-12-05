---
status: accepted (DEC-192); under revision (DEC-195): hosting moves to Google Cloud Platform, a new ADR supersedes this one before phase P1
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0007 — Hosting provider, region, environments and backups

## Context and Problem Statement

The platform runs on a .org or .com domain controlled by the team, on a
managed host in the Singapore region (NFR-032, `DEC-120` as amended by
`DEC-180`). Batch A fixed what is hosted:

- one container image: the Spring Boot backend serving the Angular
  application ([ADR 0003](0003-frontend-rendering-and-delivery.md));
- one PostgreSQL database built with ICU ([ADR 0004](0004-database.md)),
  which may also hold uploaded files ([ADR 0005](0005-file-storage.md));
- scheduled jobs inside the backend, so the backend must be **always on**
  ([ADR 0006](0006-scheduled-jobs.md)).

Which provider hosts it, how are environments, backups, deployments, secrets
and monitoring organised, and what goes into the privacy notice?

## Decision Drivers

- Application and database in **Singapore** (NFR-032).
- Backend always on; no sleeping when idle (ADR 0006).
- Backups of database and files, at most 24 hours of data loss, restore within
  1 working day, one restore tested (NFR-033); the backup retention is stated
  in the privacy notice (NFR-005, `DEC-126` as amended by `DEC-180`).
- Cost: target about 10 USD a month; ceiling 20 USD a month with an alert at
  80 % (NFR-040; product owner, 2026-11-28).
- Staging, production and pull-request environments stay separate (NFR-036).
- Small team that knows Docker and does not want to manage a server (OS
  patches, hand-made backups).
- Errors and uptime monitored (NFR-035); no secret in the repository, secrets
  scanned in CI (NFR-026); HTTPS only (NFR-025).

## Considered Options

Researched on 2026-11-28 from the providers' own pages.

| Provider | Outcome |
|---|---|
| **Railway** (Hobby plan) | Finalist |
| **Render** | Finalist |
| **Northflank** | Finalist |
| DigitalOcean App Platform + Managed PostgreSQL | Out: about 20.15 USD a month at the smallest sizes, over the ceiling |
| Fly.io | Out: production PostgreSQL plan 38 USD a month |
| AWS Lightsail (containers + database) | Out: about 22 USD a month |
| Koyeb | Out: 29 USD a month plan; sign-ups restricted |
| Google Cloud Run + Cloud SQL | Out: an always-on instance plus Cloud SQL exceeds the ceiling |
| Heroku | Out: Singapore only in enterprise Private Spaces |

## Decision Outcome

Chosen option: **Railway, Hobby plan, region Southeast Asia (Singapore,
`asia-southeast1-eqsg3a`)**, because it is the only finalist that meets every
hard requirement within the target cost, with room for a JVM of about 1 GB,
and it is the only one with both a spending alert and a hard spending limit.

### Set-up

- **Project and environments (NFR-036)**: one Railway project with two
  environments, `production` and `staging`, each with its own backend service
  and its own PostgreSQL service and volume. Railway's per-pull-request
  environments are switched off. Pull requests are checked in CI only
  (GitHub Actions, tests against a throw-away PostgreSQL container), and are
  never deployed. Staging is deployed when needed and its deployment is
  removed afterwards; only its volume is then billed.
- **Database**: Railway's PostgreSQL service in the same region, version fixed
  with the skeleton. Before the first migration, the team checks that the
  ICU collation exists:
  `SELECT collname FROM pg_collation WHERE collname = 'vi-x-icu';`.
  If it is missing, sorting uses the fallback of [ADR 0004](0004-database.md).
- **Backups (NFR-033, NFR-005)**: Railway volume backups of the production
  database, **daily (kept 6 days) and weekly (kept 27 days)**. Since files are
  stored in PostgreSQL ([ADR 0005](0005-file-storage.md)), these backups cover
  them too. The privacy notice states that backups at the host are kept for
  **up to 27 days**. One restore is tested before go-live and recorded in the
  go-live checklist (NFR-037). The production volume is never wiped: wiping a
  volume deletes its backups.
- **Deployment**: GitHub Actions builds and tests every pull request. A merge
  to the release branch deploys the image to production once CI has passed;
  the exact mechanism (Railway's GitHub integration or the Railway command-line
  tool from GitHub Actions) is fixed with the skeleton. No deployment during
  the 24 hours before a partner review (NFR-034).
- **Secrets (NFR-026)**: database credentials, email credentials and the
  allow-list (NFR-031) are Railway environment variables per environment,
  never in the repository.
- **Domain and HTTPS (NFR-032, NFR-025)**: the team's domain (written
  `example.org` in this public repository) points to the production service;
  Railway issues and renews the TLS certificate. Staging uses Railway's own
  subdomain and is never indexed (demonstrator mode is on in every
  environment during the demonstrator).
- **Cost control (NFR-040)**: an email alert at **16 USD** and a hard limit at
  **20 USD** of monthly usage. Reaching the hard limit takes all services
  offline, so the alert must be acted on before.
- **Monitoring (NFR-035)**:
  - errors are logged by the backend and visible in Railway's logs; a serious
    error (failed job, failed start-up checks) notifies administrators by the
    platform's own email and notification list, like FR-ADM-049;
  - an external uptime service on a free plan calls only a public health
    endpoint every few minutes and emails the team when it fails. It receives
    no personal data. The service is named when it is set up, in the go-live
    checklist;
  - no third-party error-tracking service.
- **Memory**: the JVM is limited to a share of the container memory, aiming at
  about 0.6–1 GB in total; measured on staging before go-live.

### Cost estimate (2026-11-28)

| Item | Monthly cost |
|---|---|
| Hobby plan (includes 5 USD of usage) | 5 USD |
| Production backend, 0.6–1 GB RAM, low CPU | about 6.6–10.6 USD of usage |
| Production PostgreSQL, about 0.15 GB RAM, volume and backups of a few GB | about 2 USD of usage |
| Staging, deployment removed when unused | about 0.3 USD |
| **Total** | **about 9–13 USD** (usage is billed beyond the 5 USD included) |

The domain (a few USD a year) and email ([ADR 0008](0008-email.md)) come on top.

### Consequences

- Good, because application, database and backups stay in Singapore, under one
  provider to name in the privacy notice.
- Good, because cost is capped by the provider, not only watched.
- Good, because the team deploys containers without managing servers.
- Bad, because Railway presents the Hobby plan as meant for personal projects
  and the Pro plan (20 USD a month) for production. Moving to Pro at the pilot
  would reach the current ceiling; this is revisited at the pilot gate.
- Bad, because Railway's PostgreSQL is a service template that Railway
  maintains, not a fully managed database: upgrades of major versions are the
  team's job.
- Bad, because backups can only be restored inside the same project and
  environment, and are lost if the volume is wiped.
- Neutral, because Railway's data processing agreement says its primary
  processing operations take place in the United States: the privacy notice
  names Railway as a processor and states that data is stored in Singapore
  and the provider is based in the United States (NFR-005).

### Confirmation

- The skeleton is deployed to `staging` in Singapore (roadmap R-02). Production
  is deployed once, at the end of the roadmap (R-41), when the ICU query
  returns `vi-x-icu`, the spending alert and hard limit are set, a backup
  restore has been tested and the uptime check is active. Each is a line in
  the go-live checklist (NFR-037). *Amended by `DEC-194`.*

## Pros and Cons of the Options

### Railway (Hobby)

- Good, because Singapore covers application, database volume and backups.
- Good, because the cost is usage-based, about 9–13 USD a month here, with an
  alert and a hard limit.
- Good, because sleeping is opt-in, so the backend stays on.
- Neutral, because S3-compatible buckets exist in Singapore if files move out
  of PostgreSQL later.
- Bad, because of the Hobby positioning, template PostgreSQL and the backup
  limits above.

### Render

- Good, because its PostgreSQL is fully managed, with point-in-time recovery,
  and Singapore is documented for databases.
- Good, because prices are fixed: about 13.30–14.50 USD a month.
- Bad, because the affordable web size has 512 MB of memory, tight for a JVM
  receiving 10 MB uploads, and the next size (2 GB, 25 USD) breaks the
  ceiling.
- Bad, because point-in-time recovery covers only 3 days on the Hobby
  workspace, and there is no spending alert in US dollars.

### Northflank

- Good, because it is the cheapest (about 8.70 USD with 512 MB, 15.30 USD with
  1 GB), backup retention is set in exact days, and a free sandbox suits
  staging.
- Bad, because its documentation does not confirm that databases run in
  Singapore, does not publish the price of backup storage, and no data
  processing agreement was found.

## More Information

- Sources (read 2026-11-28): railway.com/pricing; docs.railway.com reference
  pages on deployment regions, backups, usage limits, pricing plans and
  volumes; railway.com/legal/dpa; render.com/pricing and its PostgreSQL docs;
  northflank.com/pricing and its region and backup docs; the pricing pages of
  the eliminated providers.
- Not verified before acceptance, checked at set-up: availability of the
  Singapore region on a Hobby account, the `vi-x-icu` collation, and how long
  Railway keeps service logs (server logs must be deleted after 30 days,
  NFR-012).
- Related: [ADR 0005](0005-file-storage.md), [ADR 0006](0006-scheduled-jobs.md),
  [ADR 0008](0008-email.md), [ADR 0009](0009-sessions-and-cookies.md).
