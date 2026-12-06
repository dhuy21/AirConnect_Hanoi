---
status: accepted (DEC-191); amended by ADR 0010
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0006 — Scheduled jobs

## Amendment (2026-12-06, ADR 0010)

On Cloud Run with request-based billing (ADR 0010), CPU is allocated only while
a request is processed, so a scheduler inside the backend would not run. The
jobs are therefore **triggered by Cloud Scheduler**, which calls three job
endpoints of the backend in each environment, authenticated with an OIDC token
of a dedicated service account (the backend checks the token; the endpoints are
not part of the public API):

| Call | Runs | Work |
|---|---|---|
| Every 5 minutes | Outbox retries (ADR 0008) | Sends emails whose first attempt failed; also keeps an instance warm most of the time |
| Every hour | Air-quality fetch, alert check, failure check (FR-ADM-049), reading bounces (ADR 0008) | As before, in that order |
| Every day (night, Hanoi time) | Retention deletions (NFR-012), 14-day help reminder (FR-NOTIF-023) | As before |

Everything else in this ADR stays: each run is recorded (`scheduled_job_run`),
missed runs are never replayed, every job is idempotent and safe if called
twice, the PostgreSQL lock (ShedLock) prevents two instances from running the
same job, and each job's logic is a service method that tests call directly.
The in-process Spring scheduler is not used in deployed environments.

## Context and Problem Statement

Several requirements need work that runs on a schedule rather than in answer
to a user's request:

| Job | When | Requirements |
|---|---|---|
| Fetch air-quality data and store the readings | Every hour | FR-AQ-008, FR-AQ-022 |
| Check alert thresholds for linked schools, create alerts, send alert emails in the 06:00–18:00 window | After each fetch | FR-DASH-016 to FR-DASH-018, FR-NOTIF-031 to FR-NOTIF-033 |
| Notify administrators when the feed has failed for more than 3 hours or email failures are frequent | Every hour | FR-ADM-049, NFR-029 |
| 14-day reminder of an unanswered help request | Daily | FR-NOTIF-023 |
| Deletions on retention periods (unverified accounts, rejected items, notification-list items, logs…) | Daily | NFR-012 |

The status page shows the last successful fetch and the state of the hourly
alert check (FR-ADM-048). After downtime, missed alerts are not sent late
(NFR-038), and an alert email that cannot go out before 18:00 is dropped
(FR-NOTIF-033).

How are these jobs run?

## Decision Drivers

- Each job must run once per schedule, even if two backend instances overlap
  for a moment during a deployment.
- Each run is recorded, so the status page can show it (FR-ADM-048) and
  failures can be detected (FR-ADM-049).
- No catching up after downtime: a missed run is skipped, not replayed
  (NFR-038, FR-NOTIF-033).
- Schedules are expressed in Hanoi time (`Asia/Ho_Chi_Minh`).
- The retention jobs are covered by automated tests (NFR-039).
- No extra service to run or pay for.

## Considered Options

1. **Scheduler inside the backend** (Spring scheduling) with a lock in
   PostgreSQL so that one instance runs each job.
2. **External cron** (a cron feature of the host or a CI schedule) calling a
   protected backend endpoint.
3. **Job framework with persistent queue** (Quartz with a database store, or
   similar).

## Decision Outcome

Chosen option: **1. Scheduler inside the backend**, because it needs nothing
besides the backend and its database, and the jobs are few, short and
idempotent.

- Jobs are Spring scheduled methods with cron expressions in the
  `Asia/Ho_Chi_Minh` zone.
- A lock row in PostgreSQL (ShedLock or an equivalent) ensures one instance
  runs a job at a time.
- Each run writes a job-run record (job, start, end, outcome, short message).
  The status page reads these records (FR-ADM-048); the hourly check of
  FR-ADM-049 also reads them.
- Missed runs are never replayed. The alert check only looks at the readings
  of the current fetch and the current hour; outside the email window it
  updates alerts and banners but sends no email (FR-DASH-018, FR-NOTIF-033).
- The air-quality fetch is idempotent: a reading already stored for a station
  and time is not stored twice, so a manual re-run is safe.
- Each job's logic is a plain service method, called by the schedule and by
  tests, so retention rules are tested without waiting for the clock
  (NFR-039).
- Daily jobs run at night (around 02:00 Hanoi time), when nobody is expected
  to use the platform.

### Consequences

- Good, because there is nothing to deploy besides the backend.
- Good, because job history is in the database and visible on the status page.
- Bad, because jobs only run while the backend is running: **the host must
  keep the backend always on**, not sleep it when idle. This is a requirement
  for [ADR 0007](0007-hosting.md).
- Bad, because a long job shares the backend's resources with user requests;
  acceptable for jobs of a few seconds.

### Confirmation

- Tests call each job's service method; one test shows that a job holding the
  lock is not started twice.
- The status page shows the last run of the fetch job once the fetch job is
  built (roadmap R-10; amended by `DEC-194`).

## Pros and Cons of the Options

### 1. Scheduler inside the backend

- Good, because it is built into Spring and needs no new service.
- Bad, because it depends on the backend being always on.

### 2. External cron

- Good, because the schedule survives a sleeping backend, by waking it.
- Bad, because the schedule lives outside the code, on a provider's settings
  page, and a protected endpoint with its own secret is needed.
- Bad, because a cold start can delay the hourly fetch.

### 3. Job framework with persistent queue

- Good, because of retries, history and clustering out of the box.
- Bad, because it adds many tables and concepts for five short jobs; its
  catch-up of missed runs would have to be switched off to respect NFR-038.

## More Information

- Emails triggered by user actions (verification, review outcomes…) are not
  scheduled jobs; how they are queued and retried is decided in
  [ADR 0008](0008-email.md).
- Related: [ADR 0004](0004-database.md).
