---
status: accepted (DEC-191)
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0004 — Database

## Context and Problem Statement

The domain model (v2.2) is strongly relational: accounts, roles, schools,
representative assignments, reviewable items with their reviews, work-queue
items, consents, audit entries and their links. The rewrite starts from an
empty database (`DEC-180`).

Which database is used, how its schema evolves, and how are the specific
needs of the register met: Vietnamese sorting, search without diacritics,
nearest station, Hanoi time? The session ADR also needs to know where the
per-account token version can live (`DEC-124` as amended by `DEC-180`).

## Decision Drivers

- Relational data with many constraints (uniqueness of school codes, one open
  school-record proposal per school, one help offer per school and group).
- Lists sorted in Vietnamese order, Đ after D (NFR-048).
- School search by name, address and ward / commune without diacritics
  (FR-MAP-013, NFR-048).
- Text stored in Unicode NFC; limits count characters (NFR-047).
- Nearest monitoring station by straight-line distance, stored and recomputed
  when stations or the school's location change (FR-AQ-014, FR-AQ-016).
- Dates shown in 24-hour Hanoi time (NFR-049); alert emails only between 06:00
  and 18:00 Hanoi time (FR-NOTIF-010).
- Backups with at most 24 hours of data loss (NFR-033), on a managed host.
- Few services to run and pay for.
- Automated tests against the real database engine in CI (NFR-039).

## Considered Options

Engine:

1. **PostgreSQL** (managed).
2. **MySQL** (managed).
3. **MongoDB** (document database).

Additional store for sessions and token versions:

- **a. None**: the database is the only store.
- **b. Redis** next to the database.

## Decision Outcome

Chosen options: **1. PostgreSQL** and **a. None**, because PostgreSQL fits the
relational model, is offered by every managed host considered for
[ADR 0007](0007-hosting.md), and has the collation support needed for Vietnamese;
at the demonstrator's scale a second store would add cost without need.

- **Schema changes** are versioned migration scripts (Flyway), run at
  application start-up and reviewed in pull requests. Hibernate never creates
  or alters tables.
- **Data access**: Spring Data JPA for most of the model; plain SQL where a
  query is easier to read that way (lists, analytics computed on display,
  NFR-060).
- **Vietnamese order (NFR-048)**: name columns that are sorted use the ICU
  collation for Vietnamese (`vi-x-icu`). The managed host must provide a
  PostgreSQL built with ICU; this is checked in [ADR 0007](0007-hosting.md).
- **Search without diacritics (FR-MAP-013, NFR-048)**: the backend stores, next
  to each searchable text, a normalised copy (lower case, diacritics removed,
  đ → d) and searches that copy. The normalisation is Java code with unit
  tests, so it does not depend on a database extension. The few thousand
  schools of Hanoi at most fit a simple indexed search; no search engine is added.
- **Nearest station (FR-AQ-016)**: computed in Java with the haversine
  formula over the station list (a few dozen stations) and stored on the
  school. No geographic extension (PostGIS) is needed.
- **Text (NFR-047)**: the backend normalises all input to NFC before storage;
  the database uses UTF-8.
- **Time (NFR-049)**: instants are stored as `timestamptz` (UTC). Conversion to
  Hanoi time (`Asia/Ho_Chi_Minh`) happens when a value is displayed or when a
  rule needs the local hour or day (alert window, one alert email per day).
- **No Redis**: the per-account token version (NFR-019) and any session data
  live in PostgreSQL. A short in-memory cache may be added inside the backend
  if measurements show the need. [ADR 0009](0009-sessions-and-cookies.md) confirms this.
- **Tests** run against the same PostgreSQL major version in a container
  (Testcontainers), including one test of Vietnamese order and one of
  diacritic-free search.

### Consequences

- Good, because one managed database holds all data, so one backup covers it
  (see also [ADR 0005](0005-file-storage.md)).
- Good, because foreign keys and unique constraints enforce many rules of the
  domain model directly.
- Bad, because the Vietnamese collation depends on ICU support at the host;
  if a host lacks it, sorting falls back to a sort key computed in Java, at
  the cost of extra code.
- Bad, because the normalised search copies must be kept up to date on every
  write; this is done in one place per entity and tested.

### Confirmation

- CI tests show "Đ" sorted after "D" and a search for `truong thcs` finding
  "Trường THCS"; the schema is created only by Flyway migrations.

## Pros and Cons of the Options

### 1. PostgreSQL

- Good, because of transactions, constraints, ICU collations and
  `timestamptz`.
- Good, because Spring Boot, Flyway and Testcontainers support it well, and
  managed offers are common and cheap.
- Neutral, because full-text and geographic extensions exist if the pilot
  needs them, but are not used now.

### 2. MySQL

- Good, because it is also relational and widely hosted.
- Bad, because its Vietnamese collation (`utf8mb4_vi_0900_ai_ci`) mixes
  accent-insensitive comparison into equality, which complicates exact
  uniqueness rules, and some of the small hosts considered offer only
  PostgreSQL.

### 3. MongoDB

- Good, because documents are flexible.
- Bad, because the model relies on relations and uniqueness across
  documents; enforcing them in code is error-prone.

### a. No additional store

- Good, because nothing more to run, back up or pay for.
- Bad, because every request reads the token version from PostgreSQL; at the
  demonstrator's traffic this is one indexed read.

### b. Redis

- Good, because it is fast for sessions and counters.
- Bad, because it is one more service and cost, and what it stores must also
  be reliable for revocation (NFR-019).

## More Information

- Amends the wording of `DEC-124` ("cached in Redis"), as `DEC-180` foresaw; the
  final session design is in [ADR 0009](0009-sessions-and-cookies.md).
- Rate limits (NFR-021) are counted in PostgreSQL or in memory; decided with
  the skeleton.
