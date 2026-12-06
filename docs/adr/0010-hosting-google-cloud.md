---
status: accepted (DEC-199)
date: 2026-12-06
decision-makers: Product owner
---

# ADR 0010 — Hosting on Google Cloud Platform

Supersedes [ADR 0007](0007-hosting.md) (Railway).

## Context and Problem Statement

On 2026-12-05 the product owner moved hosting to Google Cloud Platform (GCP),
where the team has a free trial of 300 USD for 90 days (`DEC-195`). After the
trial the platform must cost at most 20 USD a month (NFR-040, kept by the
product owner on 2026-12-06), in the Singapore region (NFR-032), with backups
(NFR-033), monitoring (NFR-035) and separate environments (NFR-036).

What is hosted is unchanged: one container image with the Spring Boot backend
serving the Angular application (ADR 0003), and PostgreSQL 18 (ADR 0004) holding
the data and the uploaded files (ADR 0005).

Which GCP services run it, how much does it cost, and what changes in the
earlier ADRs?

## Decision Drivers

- Singapore (`asia-southeast1`) for the application, the database and its backups (NFR-032).
- At most 20 USD a month after the trial, target about 10 to 15 (NFR-040).
- Managed backups with a retention that can be stated in the privacy notice (NFR-005, NFR-033).
- No server to patch by the team (product owner, 2026-11-28).
- Two separate environments, staging and production (NFR-036); production
  created only at go-live (roadmap R-41).
- Infrastructure described in Terraform (product owner, 2026-11-28).

## Considered Options

Researched on 2026-12-06 from Google's pricing pages and documentation (costs
in USD a month, after the trial, for production):

| Option | Cost | Backups and operations | Fits 20 USD |
|---|---|---|---|
| **A. Cloud Run (scales to zero) + Cloud SQL Enterprise `db-f1-micro` + Cloud Scheduler** | **about 13 to 14.5** | Managed by Google: daily backups, point-in-time recovery, patching, TLS | Yes |
| B. Cloud Run always on (instance-based billing) + Cloud SQL | about 72 | Managed | No |
| C. One Compute Engine VM with Docker Compose (application and PostgreSQL) | about 21 to 22 | The team runs the OS, database, backups and TLS | No |
| D. Cloud Run + PostgreSQL on a small VM | about 10 to 13.5 | The team runs the database | Yes, with operations the team declined |

## Decision Outcome

Chosen option: **A. Cloud Run + Cloud SQL for PostgreSQL (Enterprise edition,
shared core) + Cloud Scheduler**, because it is the only option within the
budget where Google runs the database, its backups and the certificates.

### Set-up

- **Projects (NFR-036)**: one GCP project per environment, `staging` and
  `production`, described by the same Terraform module (official `google`
  provider); production is created at go-live (R-41). The Terraform state stays
  on the product owner's machine, as decided for Railway (it holds the database
  password).
- **Application**: a Cloud Run service in `asia-southeast1`, request-based
  billing, minimum 0 instances, at most 2 instances, 1 vCPU and 1 GiB, startup
  CPU boost on. The image is built by GitHub Actions and stored in Artifact
  Registry in the same region; deployment from GitHub Actions after CI passes,
  authenticated with Workload Identity Federation (no long-lived key).
- **Database**: Cloud SQL for PostgreSQL 18, **edition `ENTERPRISE`** (the
  default for PostgreSQL 18 is Enterprise Plus, which costs far more), machine
  `db-f1-micro`, 10 GB SSD, reached from Cloud Run through the built-in Cloud SQL
  connection. The connection pool is small (Cloud Run may run two instances). The
  `vi-x-icu` collation is checked before the first migration (ADR 0004).
- **Backups (NFR-033, NFR-005)**: **7 automated daily backups and 7 days of
  point-in-time recovery, stored in `asia-southeast1`** (the backup location is
  set explicitly; point-in-time recovery is switched on explicitly, as Terraform
  leaves it off). The privacy notice states that backups at the host are kept for
  **up to 7 days**. One restore is tested before go-live.
- **Scheduled work**: Cloud Scheduler calls the backend's job endpoints, which
  amends [ADR 0006](0006-scheduled-jobs.md): with request-based billing, Cloud Run
  allocates CPU only while a request is processed, so an in-process scheduler
  would not run.
- **Domain (NFR-032)**: the team's domain is mapped to the production service
  with **Cloud Run domain mapping**, which issues and renews the certificate. It is
  a Preview feature that Google does not recommend for production; it is accepted
  for the demonstrator and revisited at the pilot (a load balancer adds about
  18 USD a month). Staging uses its `*.run.app` address. Both keep the single
  origin of ADR 0003, so the cookies of ADR 0009 are unchanged.
- **Secrets (NFR-026)**: Secret Manager (database password, JWT signing secret,
  address-hash key, email credentials, allow-list), read by the service at start.
- **Staging between demonstrations**: the staging database is deleted and
  re-created empty by Terraform when needed (its data is fictitious); the
  service scales to zero. Staging then costs almost nothing.
- **Monitoring (NFR-035)**: Cloud Logging (its default bucket keeps logs
  30 days, as NFR-012 requires for server logs) and Error Reporting for
  application errors; a free uptime check of Cloud Monitoring on the health
  endpoint, alerting the team by email. No third-party monitoring service.
- **Cost control (NFR-040)**: a budget on the billing account with an email
  alert at 16 USD (80 % of 20); a Cloud Run spend cap. Cloud SQL cannot be capped:
  its cost is fixed and known.
- **Trial**: the billing account is upgraded to a paid account before day 90,
  otherwise Google stops the resources and deletes them 30 days later.

### Cost estimate after the trial (2026-12-06)

| Item | Monthly cost |
|---|---|
| Cloud SQL `db-f1-micro` (Singapore) | about 9.2 to 10.7 |
| 10 GB SSD storage | about 2.4 |
| Backups (incremental, small database) | about 0.3 |
| Cloud Run at demonstrator traffic | within the monthly free allowance |
| Scheduler (6 jobs, 3 free), Secret Manager, Artifact Registry, outbound traffic | about 0.9 |
| **Production** | **about 13 to 14.5** |
| Staging (database deleted between demonstrations) | about 0 to 1 |

### Consequences

- Good, because Google runs the database, backups, point-in-time recovery,
  patching and certificates, within the budget.
- Good, because the application costs nothing when nobody uses it.
- Bad, because the first visit after a quiet period may wait several seconds
  while the Java application starts; the 5-minute scheduler call keeps an
  instance warm most of the time, and the startup is measured on staging.
- Bad, because `db-f1-micro` has no SLA and 0.6 GB of memory; acceptable for a
  demonstrator, to be resized at the pilot.
- Bad, because domain mapping is a Preview feature.
- Neutral, because Google is named in the privacy notice as host, with data in
  Singapore; its Cloud Data Processing Addendum applies.

### Confirmation

- On staging: the image runs on Cloud Run in `asia-southeast1`; the ICU query
  returns `vi-x-icu`; a scheduled call is refused without its token and accepted
  with it; the cold start is measured. Before go-live: backups and point-in-time
  recovery on with the Singapore location, one restore tested, budget alert and
  spend cap set, uptime check active, the domain mapped. Each is a line of the
  go-live checklist (NFR-037).

## More Information

- Sources (read 2026-12-06): cloud.google.com pricing pages for Cloud Run, Cloud
  SQL, Compute Engine, networking, load balancing, Scheduler, Secret Manager and
  Artifact Registry; Cloud Run documentation on billing settings, custom-domain
  mapping and Java tips; Cloud SQL documentation on editions, backups and
  point-in-time recovery; Google Cloud billing documentation on budgets and spend
  caps; the free-trial terms; the Cloud Data Processing Addendum.
- Not verified before acceptance, checked on staging: the `vi-x-icu` collation
  on Cloud SQL, the Java cold-start time, the exact Singapore price of
  `db-f1-micro` (the pricing page shows two figures).
- Related: [ADR 0005](0005-file-storage.md), [ADR 0006](0006-scheduled-jobs.md),
  [ADR 0008](0008-email.md), [ADR 0009](0009-sessions-and-cookies.md).
