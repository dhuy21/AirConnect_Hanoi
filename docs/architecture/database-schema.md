# Physical database schema — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.2 | Product owner | 2026-12-07 |

This document turns the logical [domain model](../product/domain-model.md) (v2.2)
into the tables of the PostgreSQL 18 database (ADR 0004). It is item **D-1** of
the design phase (`DEC-195`). Code follows it: each package writes the Flyway
migrations of its tables exactly as described here. A change to a table
described here is made in this document first.

It was written and approved **in batches**, one area of the domain model at a
time, and approved as a whole as version 1.0 (`DEC-196`). The SQL of every
batch was run on PostgreSQL 18 with checks of its rules before approval:
58 tables in all.

| Batch | Content | Needed by | State |
|---|---|---|---|
| **1** | Conventions; accounts, roles, sign-in tokens, email settings, consent | P1 | **Approved** (2026-12-05) |
| **2** | Schools, wards / communes, representatives and invitations, school-record proposals, school situation | P1 (invitations), P2 | **Approved** (2026-12-05) |
| **3** | Notifications, email outbox and send log, blocked addresses; work queue, audit log, job runs, demonstration sessions | P1 | **Approved** (2026-12-05) |
| **4** | Air quality: sources, stations, readings, pollution levels | P2 | **Approved** (2026-12-05) |
| **5** | Solution groups, submissions, group updates, difficulty reports, reviews, uploaded files | P3 | **Approved** (2026-12-05) |
| **6** | Handbook, success stories, content versions, home blocks, guidance texts, alerts | P4, P5 | **Approved** (2026-12-05) |
| **7** | Feedback board, opinions, connections, flags, contact messages | P6 | **Approved** (2026-12-05) |
| **8** | School-to-school help | P7 | **Approved** (2026-12-05) |

---

## 1. Conventions (apply to every table)

| # | Rule | Why |
|---|---|---|
| C-1 | Table and column names in English, `snake_case`, **singular** (`account`, `role_grant`). | One readable style; matches the entity names of the domain model. |
| C-2 | Every table has a primary key `id uuid DEFAULT uuidv7()`, unless it is a pure link table. UUID version 7 is built into PostgreSQL 18; values are time-ordered, so indexes stay compact, and they reveal no count or sequence in URLs. | The account's `id` is also its pseudonymous **internal identifier** (E01): audit entries, consent records and session logs keep it after the account is deleted (`DEC-159`). |
| C-3 | Every table has `created_at` and `updated_at`, `timestamptz NOT NULL DEFAULT now()`, stored in UTC. Hanoi time is applied when a value is shown (NFR-049, ADR 0004). | One time rule everywhere. |
| C-4 | Text is `text` with a `CHECK (char_length(col) BETWEEN …)` where a limit exists. Text is stored in NFC by the backend, so `char_length` counts characters (NFR-047). | Limits count characters, as the register says. |
| C-5 | A closed list of values (an *enum* of the domain model) is `text` with a `CHECK (col IN (…))`, not a PostgreSQL enum type. | Adding a value later is a simple migration. |
| C-6 | A date-time attribute is `timestamptz`; a calendar date is `date`. A boolean is `boolean NOT NULL` with its default. | — |
| C-7 | Email addresses are stored as typed (≤ 254 characters); uniqueness ignores letter case: a unique index on `lower(email)`. | `A@x.org` and `a@x.org` are the same person (FR-ACC-007). |
| C-8 | Rows are **deleted for real** when the domain model says *erased* or *deleted*; there is no "deleted" flag. Foreign keys say what happens to dependent rows: `ON DELETE CASCADE` for rows owned by the parent, `ON DELETE SET NULL` for items that survive without their author (FR-ACC-031, `DEC-159`). | Deletion and retention rules of NFR-012 and FR-ACC-031 are then enforced by the database. |
| C-9 | A reference to an account that must survive the account's deletion (audit entry, consent record, session log) is a `uuid` column **without** a foreign key, named `…_ref`. | The internal identifier stays after the row is gone (`DEC-159`). |
| C-10 | Shared attribute groups of the domain model become the same columns in every table that includes them: **SG-1** `demonstration_session_id uuid NULL` (foreign key to `demonstration_session`, batch 3) with a partial index `WHERE demonstration_session_id IS NOT NULL`; **SG-2** `is_sample boolean NOT NULL DEFAULT false`; **SG-3** `draft_label_shown`, `expert_name`, `expert_qualification`, `expert_consent_on`, `expert_reviewed_on`; **SG-4** `review_state`, `sent_at`, `withdrawal_cause`, `withdrawn_at`, `submitting_account_id` (`SET NULL`), `school_id`. | "End and delete" removes every row of a session with one query per table (FR-ADM-034). |
| C-11 | Names that are sorted use the Vietnamese collation: `COLLATE "vi-x-icu"` (NFR-048). Text searched without diacritics has a companion column `…_search`, filled by the backend (lower case, no diacritics, đ → d) and indexed (ADR 0004). | Đ after D; "truong" finds "Trường". |
| C-12 | Secrets are never stored in clear: passwords as Argon2id hashes (NFR-017), link and refresh tokens as SHA-256 hashes of a random value. | A database leak reveals no usable secret. |
| C-13 | Each migration file is named `V<n>__<area>_<what>.sql` and belongs to one roadmap package. A foreign key to a table of a later batch is added by the migration that creates that table. | Migrations follow the roadmap order. |
| C-14 | Each table lists its **personal columns** (classification of the domain model), so that data requests (NFR-010) and account deletion can be checked against this document. | Privacy by design (CON-001). |

---

## 2. Batch 1 — Accounts, roles, sign-in tokens, email settings, consent

Domain-model entities: E01 Account, E02 Role grant, E05 Email settings,
E06 Security token, E48 Consent record. E03 School representative assignment
and E04 Representative invitation need the `school` table and come in batch 2.

```mermaid
erDiagram
  account ||--o{ role_grant : "holds 0..4"
  account ||--|| email_settings : "has"
  account ||--o{ email_link_token : "receives"
  account ||--o{ refresh_token : "signs in with"
  account ||..o{ consent_record : "subject_ref (no foreign key)"
  account }o--o| school : "linked school (batch 2)"
```

### 2.1 `account` (E01)

| Column | Type | Null | Default / rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | `uuidv7()`; the internal identifier | FR-ADM-042, `DEC-159` |
| `email` | text | no | ≤ 254; unique on `lower(email)` | FR-ACC-003, FR-ACC-007 |
| `pending_email` | text | yes | ≤ 254; replaces `email` once verified (48 h link) | FR-ACC-034, NFR-020 |
| `password_hash` | text | no | Argon2id encoded hash (19 MiB, t = 2, p = 1) | NFR-017 |
| `display_name` | text | no | 1 to **50** characters (P-1) | FR-ACC-003 |
| `age_confirmed_on` | date | no | Date of birth checked, not stored | FR-ACC-004, FR-ACC-005 |
| `linked_school_id` | uuid | yes | Foreign key to `school` (batch 2), `ON DELETE SET NULL` | FR-ACC-010 |
| `state` | text | no | `unverified` · `active` · `suspended` | FR-ACC-006, FR-ACC-030 |
| `suspension_reason` | text | yes | Required exactly when `state = 'suspended'` | FR-ADM-023 |
| `is_test_account` | boolean | no | `false` | FR-ACC-032, FR-ACC-036 |
| `last_sign_in_at` | timestamptz | yes | | FR-ADM-022 |
| `token_version` | integer | no | `0`; +1 on password change, role removal, suspension, deletion | NFR-019, ADR 0009 |
| `failed_sign_in_count` | integer | no | `0`; reset by a successful sign-in | NFR-021 |
| `locked_until` | timestamptz | yes | 15 minutes after the 10th failure; cleared by a password reset | NFR-021 |
| `created_at`, `updated_at` | timestamptz | no | C-3; unverified accounts are deleted 7 days after `created_at` | NFR-012 |

Constraints and indexes:
- `CHECK (state IN ('unverified', 'active', 'suspended'))`
- `CHECK ((state = 'suspended') = (suspension_reason IS NOT NULL))`
- `UNIQUE INDEX ON account (lower(email))`
- `INDEX ON account (state, created_at)` — daily deletion of unverified accounts (NFR-012).

Personal columns: `email`, `pending_email`, `password_hash`, `display_name`,
`age_confirmed_on`, `linked_school_id`, `suspension_reason`, `last_sign_in_at`,
`created_at`. No health, category, sex, date of birth or phone column, by design
(FR-ACC-009, NFR-007).

On deletion of the account row: role grants, email settings and tokens go with
it (`CASCADE`); consent records and audit entries keep `subject_ref` /
`actor_ref` (C-9). Effects on items of later batches are described with them.

### 2.2 `role_grant` (E02)

| Column | Type | Null | Default / rule | Source |
|---|---|---|---|---|
| `account_id` | uuid | no | Foreign key to `account`, `ON DELETE CASCADE` | FR-ACC-017 |
| `role` | text | no | `editor` · `moderator` · `operator` · `administrator` | `DEC-015` |
| `granted_at` | timestamptz | no | `now()` | FR-ADM-040 |

Primary key `(account_id, role)`: a role is held once (FR-ACC-018). The general
user role is implicit and the school-representative role is a separate table
(batch 2). "The last administrator cannot lose the role" (FR-ACC-020) is checked
by the backend, inside the transaction that removes the grant.

### 2.3 `email_settings` (E05)

| Column | Type | Null | Default | Source |
|---|---|---|---|---|
| `account_id` | uuid | no | Primary key; foreign key to `account`, `ON DELETE CASCADE` | FR-NOTIF-004 |
| `review_emails` | boolean | no | `true` | `DEC-166` |
| `help_emails` | boolean | no | `true` | `DEC-166` |
| `report_emails` | boolean | no | `true` | `DEC-166` |
| `staff_emails` | boolean | no | `true` | `DEC-166` |
| `alert_opt_in` | boolean | no | `false`; each change also writes a consent record | FR-NOTIF-006, NFR-006 |

Created with the account, in the same transaction.

### 2.4 `email_link_token` (E06, email links)

The domain model's *Security token* covers two different things: single-use
email links and sign-in refresh tokens. They have different columns and rules
(ADR 0009), so they are two tables (P-2).

| Column | Type | Null | Default / rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `account_id` | uuid | no | Foreign key to `account`, `ON DELETE CASCADE` | NFR-020 |
| `purpose` | text | no | `email_verification` · `email_change_verification` · `password_reset` · `unsubscribe` | FR-ACC-006, FR-ACC-014, FR-ACC-034, FR-NOTIF-005 |
| `email_group` | text | yes | For `unsubscribe` only: `review` · `help` · `report` · `staff` · `alert` (P-3) | FR-NOTIF-005 |
| `token_hash` | text | no | SHA-256 of the random value in the link; unique | C-12 |
| `expires_at` | timestamptz | yes | Verification 48 h, reset 1 h; null for unsubscribe | NFR-020 |
| `used_at` | timestamptz | yes | Set when used or replaced by a newer link; unsubscribe links stay reusable | NFR-020, `DEC-160` |
| `created_at` | timestamptz | no | C-3 | — |

Constraints and indexes:
- `CHECK ((purpose = 'unsubscribe') = (email_group IS NOT NULL))`
- `CHECK ((purpose = 'unsubscribe') = (expires_at IS NULL))`
- `UNIQUE INDEX ON email_link_token (token_hash)`
- `UNIQUE INDEX ON email_link_token (account_id, email_group) WHERE purpose = 'unsubscribe'` — one unsubscribe link per group, kept until the account is deleted (`DEC-160`).
- Rows of the other purposes are deleted once used or expired (NFR-012).

The rate limits (3 verification resends an hour, 3 reset requests an hour,
NFR-021) count these rows by `account_id` and `created_at`.

### 2.5 `refresh_token` (E06, sign-in, ADR 0009)

| Column | Type | Null | Default / rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `account_id` | uuid | no | Foreign key to `account`, `ON DELETE CASCADE` | NFR-018 |
| `family_id` | uuid | no | One family per sign-in | ADR 0009 |
| `token_hash` | text | no | SHA-256 of the opaque token; unique | C-12 |
| `remember_me` | boolean | no | | NFR-018 |
| `signed_in_at` | timestamptz | no | Start of the family: 30 days (remember me) or 12 hours (staff) are counted from it | NFR-018, `DEC-193` |
| `last_used_at` | timestamptz | no | Inactivity: 24 hours without remember me, 2 hours for staff | NFR-018, `DEC-193` |
| `state` | text | no | `current` · `used` · `revoked` | ADR 0009 |
| `used_at` | timestamptz | yes | When replaced; reuse within 10 seconds is a concurrent tab, later reuse revokes the family | ADR 0009 |
| `created_at` | timestamptz | no | C-3 | — |

Indexes: `UNIQUE (token_hash)`, `INDEX (family_id)`, `INDEX (account_id)`.
Expired and revoked rows are deleted by the daily retention job (ADR 0006,
ADR 0009).

### 2.6 `consent_record` (E48)

| Column | Type | Null | Default / rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `subject_ref` | uuid | no | The account's internal identifier, **no foreign key** (C-9) | NFR-015, `DEC-159` |
| `subject_email` | text | no | The account's address when recorded | NFR-015 |
| `consent_type` | text | no | `privacy_notice` · `alert_opt_in` · `alert_withdrawal` · `help_request_acceptance` · `need_support_agreement` | NFR-006, `DEC-166` |
| `recorded_at` | timestamptz | no | When given or withdrawn | NFR-006 |
| `wording_version` | text | no | Wording or notice version, ≤ 100 | NFR-006 |
| `channel` | text | no | `registration_form` · `email_settings` · `unsubscribe_link` · `notification` · `my_school` | NFR-006 |
| `help_request_id` | uuid | yes | Foreign key to `help_request` (batch 8), `ON DELETE SET NULL` | NFR-006 |
| `connection_request_id` | uuid | yes | Foreign key to `connection_request` (batch 7), `ON DELETE SET NULL` | NFR-006 |
| `demonstration_session_id` | uuid | yes | SG-1 (C-10) | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Constraints and indexes:
- `CHECK` of the two lists above.
- `CHECK ((consent_type = 'help_request_acceptance') = (help_request_id IS NOT NULL))` and the same for `need_support_agreement` with `connection_request_id`.
- `INDEX (subject_ref)` — answering a data request (NFR-010).

Kept 1 year after withdrawal or account deletion, then deleted by the retention
job (NFR-015); test accounts' records go with their demonstration session
(`DEC-161`). Personal columns: `subject_ref`, `subject_email`.

---

## 3. Decisions of batch 1

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-1 | Display name of **1 to 50 characters**. The register sets no limit. | A limit is needed for storage and screens; 50 fits a full Vietnamese name. |
| P-2 | The domain model's *Security token* (E06) becomes **two tables**, `email_link_token` and `refresh_token`. | Different columns and rules (ADR 0009); one table would need many optional columns. |
| P-3 | **One unsubscribe link per account and email group**, reusable until the account is deleted. | FR-NOTIF-005 switches off "the group of the email it came in"; the link must know the group. |
| P-4 | Keys are **UUID v7** (C-2) and the account `id` is the internal identifier. | No extra identifier column; nothing guessable in URLs. |
| P-5 | Email uniqueness **ignores letter case** (C-7). | One account per person (FR-ACC-007). |

---

## 4. Batch 2 — Schools, representatives, school situation

Domain-model entities: E07 School, E08 Ward / commune, E03 School
representative assignment, E04 Representative invitation, E09 School-record
proposal, E10 School situation, E11 School-situation change.

```mermaid
erDiagram
  ward_commune ||--o{ school : "located in"
  school ||--o{ school_representative_assignment : "0..1 current"
  account |o--o{ school_representative_assignment : "0..1 current"
  school ||--o{ representative_invitation : "0..1 pending"
  representative_invitation |o--o| school_representative_assignment : "accepted as"
  school ||--o{ school_record_proposal : "0..1 open"
  school ||--o| school_situation : "current"
  school ||--o{ school_situation_change : "0..1 open"
  school_situation_change |o--o| school_situation : "approved as"
  account }o--o| school : "linked school"
```

### 4.1 Columns shared by reviewable items (SG-4, convention C-10)

`school_record_proposal`, `school_situation_change` and, in later batches,
group updates, success stories, help offers and representatives' articles carry
these columns:

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `review_state` | text | no | `pending` · `approved` · `changes_requested` · `rejected` · `withdrawn` | `DEC-029`, `DEC-157` |
| `sent_at` | timestamptz | no | Latest sending or resending | FR-SUB-011 |
| `withdrawal_cause` | text | yes | `by_representative` · `group_retired` · `group_no_longer_verified` · `record_edited_directly`; required exactly when withdrawn | `DEC-165` |
| `withdrawn_at` | timestamptz | yes | Required exactly when withdrawn; starts the 30-day deletion | `DEC-160` |
| `submitting_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL`; never shown | `DEC-159` |
| `school_id` | uuid | no | Foreign key to `school` | FR-ACC-028 |

The decisions themselves (who, when, outcome, reason) are rows of the `review`
table, in batch 5.

### 4.2 `ward_commune` (E08)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `name` | text | no | Vietnamese form, `COLLATE "vi-x-icu"`, unique, ≤ 100 | FR-SCH-005, NFR-048 |
| `name_search` | text | no | C-11 | NFR-048 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

The 126 wards and communes in force since 2025-07-01 are loaded by a migration
from an official public list, with its source (P-11). Nobody edits the list
(FR-ADM-031).

### 4.3 `school` (E07)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `official_name` | text | no | ≤ 200 (P-6), `COLLATE "vi-x-icu"` | FR-SCH-001, FR-SCH-005 |
| `official_name_search` | text | no | C-11 | FR-MAP-013 |
| `full_address` | text | no | ≤ 300 (P-6) | FR-SCH-001 |
| `full_address_search` | text | no | C-11 | FR-MAP-013 |
| `ward_commune_id` | uuid | no | Foreign key to `ward_commune` | FR-SCH-004 |
| `level` | text | no | `primary` · `lower_secondary` · `upper_secondary` | FR-SCH-002 |
| `ownership` | text | no | `public` · `private` · `international` | FR-SCH-003 |
| `latitude`, `longitude` | numeric(9,6) | yes | Both or neither; inside Hanoi's bounding box (P-7) | FR-SCH-001, FR-SCH-015 |
| `general_email` | text | yes | ≤ 254; the school's own address | FR-SCH-022 |
| `phone` | text | yes | ≤ 30 (P-6) | FR-SCH-022 |
| `school_code` | text | yes | ≤ 20 (P-6); unique when present | FR-SCH-006 |
| `source_note` | text | no | ≤ 500 (P-6) | FR-SCH-027 |
| `is_active` | boolean | no | `true` | FR-SCH-011 |
| `participating_since` | timestamptz | yes | Set at the first accepted invitation; never cleared | FR-SCH-009 |
| `nearest_station_id` | uuid | yes | Foreign key to `monitoring_station` (batch 4), `ON DELETE SET NULL` | FR-AQ-014, FR-AQ-016 |
| `nearest_station_km` | numeric(6,2) | yes | Both or neither with `nearest_station_id` | FR-AQ-015 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Constraints and indexes:
- `UNIQUE (school_code) WHERE school_code IS NOT NULL`
- `UNIQUE (lower(official_name), ward_commune_id, level) WHERE school_code IS NULL` — the duplicate rule of `DEC-158`, enforced by the database (P-8).
- `CHECK ((latitude IS NULL) = (longitude IS NULL))`, the Hanoi box of P-7, and the same pairing for the nearest station.
- Indexes on `ward_commune_id`, `official_name_search`, and `(is_active, participating_since)` for the map.

No personal column: the contacts are the school's own (FR-SCH-022). Not
session-tagged, never sample (`DEC-025`). The foreign key
`account.linked_school_id → school` (batch 1) is added here (C-13).

### 4.4 `school_representative_assignment` (E03)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-ACC-022, `DEC-159` |
| `school_id` | uuid | no | Foreign key to `school` | FR-ACC-022 |
| `origin` | text | no | `invitation` · `demonstration_session` | FR-ADM-035 |
| `invitation_id` | uuid | yes | Foreign key to `representative_invitation`; required exactly when origin is `invitation` | FR-ACC-022 |
| `started_at` | timestamptz | no | | FR-ACC-022 |
| `ended_at` | timestamptz | yes | | FR-ACC-026 |
| `end_cause` | text | yes | `removed_by_administrator` · `account_deleted`; required exactly when ended | FR-ACC-026, FR-ACC-031 |
| `demonstration_session_id` | uuid | yes | SG-1; required exactly when origin is `demonstration_session` | FR-ADM-035 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Indexes enforcing one current representative (FR-ACC-025):
- `UNIQUE (school_id) WHERE ended_at IS NULL`
- `UNIQUE (account_id) WHERE ended_at IS NULL AND account_id IS NOT NULL`

When an account is deleted, the backend ends its current assignment (cause
`account_deleted`) before the row goes; the database then clears `account_id`.
Personal column: `account_id`.

### 4.5 `representative_invitation` (E04)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `school_id` | uuid | no | Foreign key to `school` | FR-ACC-021 |
| `invited_email` | text | no | ≤ 254 | FR-ACC-021 |
| `inviting_admin_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-NOTIF-013 |
| `confirmation_method` | text | no | `phone_call` · `school_email` · `official_letter` · `in_person` · `other` | FR-ACC-024, FR-ADM-026 |
| `confirmation_date` | date | no | | FR-ADM-026 |
| `confirmation_note` | text | yes | ≤ 1,000; required when the method is `other` | FR-ADM-026, `DEC-181` |
| `state` | text | no | `pending` · `accepted` · `expired` · `revoked` | FR-ADM-025, `DEC-165` |
| `token_hash` | text | yes | SHA-256 of the link; unique; replaced on resend, cleared once no longer pending (P-10) | NFR-020 |
| `sent_at` | timestamptz | no | Latest (re)send; valid 14 days | NFR-020 |
| `accepted_at` | timestamptz | yes | Required exactly when accepted | FR-ACC-022 |
| `accepting_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-ACC-022 |
| `revocation_cause` | text | yes | `by_administrator` · `school_deactivated`; required exactly when revoked | FR-ADM-025 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Indexes: `UNIQUE (school_id) WHERE state = 'pending'` (one pending invitation
per school), `UNIQUE (token_hash)`, and `(inviting_admin_id, created_at)` for
the limit of 20 invitations a day (NFR-021). Personal columns: `invited_email`,
`inviting_admin_id`, `accepting_account_id`.

### 4.6 `school_record_proposal` (E09)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| SG-4 columns | | | §4.1 | FR-SUB-028 |
| `proposed_official_name`, `proposed_full_address`, `proposed_ward_commune_id`, `proposed_level`, `proposed_ownership`, `proposed_latitude`, `proposed_longitude`, `proposed_general_email`, `proposed_phone` | as on `school` | yes | At least one is set; same rules as on `school` | FR-SCH-013, FR-SCH-015 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Index: `UNIQUE (school_id) WHERE review_state IN ('pending', 'changes_requested')`
— one open proposal per school (`DEC-165`).

### 4.7 `school_situation` (E10) and `school_situation_change` (E11)

Both hold the six items; the change also holds the SG-4 columns.

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `purifier_classrooms` | integer | no | ≥ 0 | FR-SCH-016 |
| `monitors_on_site` | boolean | no | | FR-SCH-016, `DEC-165` |
| `monitors_online` | boolean | no | Both false means *none* (P-9) | FR-SCH-016, `DEC-165` |
| `indoor_exercise` | boolean | no | | FR-SCH-016 |
| `written_policy` | boolean | no | | FR-SCH-016 |
| `sensitive_pupils` | integer | no | ≥ 0; an anonymous aggregate | FR-SCH-016, FR-SCH-020 |
| `difficulties` | text | no | 1 to 2,000 (P-6) | FR-SCH-016 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |

`school_situation` also has `id`, `school_id` (foreign key) and
`approved_from_change_id` (foreign key to `school_situation_change`); indexes
`UNIQUE (school_id) WHERE demonstration_session_id IS NULL` and
`UNIQUE (school_id, demonstration_session_id)`: one current situation per
school, and one per school inside a session.

`school_situation_change` also has `id`, the SG-4 columns and
`UNIQUE (school_id) WHERE review_state IN ('pending', 'changes_requested')`.

Neither table is ever public (FR-SCH-019); no personal column by design
(FR-SCH-020).

### 4.8 Decisions of batch 2

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-6 | Lengths, since the register sets none: official name ≤ 200, address ≤ 300, phone ≤ 30, school code ≤ 20, source note ≤ 500, difficulties and support needs 1 to 2,000 characters. | Storage and screens need limits; these fit Vietnamese school names and addresses. |
| P-7 | Location as two decimal columns (6 decimals ≈ 10 cm), refused outside Hanoi's box: latitude 20.50 to 21.40, longitude 105.25 to 106.05. | Catches swapped or mistyped coordinates; no geographic extension needed (ADR 0004). |
| P-8 | The duplicate rule (same code, or same name + ward + level without code) is **enforced by the database**, not only flagged at import. | It is an invariant of the domain model (`DEC-158`). |
| P-9 | Monitoring method as two yes / no columns (on-site, online); both *no* means *none*. | Same meaning as the multiple choice with *none* alone (`DEC-165`), with no invalid combination possible. |
| P-10 | The invitation link is stored in the invitation itself (hash only). | The domain model puts invitation links in E04, not in the security tokens (E06). |
| P-11 | The 126 wards / communes are loaded by a migration from an official public list, with its source. | Fixed reference list (FR-SCH-004); the list is needed before P2 (roadmap, Q-05). |

---

## 5. Batch 3 — Notifications and email, staff work, demonstration sessions

Domain-model entities: E41 Notification, E42 Email send log entry, E43 Blocked
email address, E44 Work-queue item, E45 Audit log entry, E46 Scheduled job run,
E47 Demonstration session; plus two technical tables required by the ADRs: the
email outbox (ADR 0008) and the job lock (ADR 0006).

```mermaid
erDiagram
  account ||--o{ notification : "receives"
  account |o--o{ email_outbox : "recipient (checked at send)"
  email_outbox ||..o| email_send_log : "final state recorded as"
  email_send_log ||..o| blocked_email_address : "bounce or complaint (by hash)"
  account |o--o{ work_queue_item : "assignee"
  school |o--o{ work_queue_item : "school concerned"
  account ||..o{ audit_log_entry : "actor_ref (no foreign key)"
  demonstration_session ||--o{ demonstration_session_school : "chosen schools"
  demonstration_session ||--o{ demonstration_session_account : "chosen test accounts"
  demonstration_session |o--o{ audit_log_entry : "actions inside"
```

### 5.1 `notification` (E41)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `recipient_account_id` | uuid | no | Foreign key to `account`, `ON DELETE CASCADE` (erased with the account) | FR-NOTIF-015 |
| `event_type` | text | no | A code of the catalogue (§5.9); each package adds its codes to the `CHECK` | FR-NOTIF-002 |
| `related_item_type`, `related_item_id` | text, uuid | yes | The item the link opens; both or neither; no foreign key, since it can be any item (P-16) | FR-NOTIF-045 |
| `is_read` | boolean | no | `false`; "Mark all as read" | FR-DASH-020 |
| `emailed` | boolean | no | `false` | FR-NOTIF-002 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-NOTIF-047 |
| `created_at`, `updated_at` | timestamptz | no | C-3; deleted after 12 months | NFR-012 |

Index `(recipient_account_id, is_read, created_at DESC)` for the bell and the
list. Personal column: `recipient_account_id`.

### 5.2 `email_outbox` (ADR 0008)

Every email is written here in the same transaction as the event that causes
it, then sent by the dispatcher every minute.

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `recipient_email` | text | no | ≤ 254; the address in clear, needed to send | ADR 0008 |
| `recipient_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE CASCADE`: nothing is sent to a deleted account (FR-NOTIF-015); null for visitors | FR-NOTIF-015 |
| `email_kind` | text | no | `account_security` · `workflow` · `alert` | FR-NOTIF-003 |
| `email_group` | text | yes | `review` · `help` · `report` · `staff` · `alert`; null for account and security emails and visitors | FR-NOTIF-004 |
| `event_type` | text | no | Catalogue code (§5.9) | FR-NOTIF-002 |
| `subject`, `body_text` | text | no | Rendered from the template when queued | FR-NOTIF-009 |
| `not_after` | timestamptz | yes | Alert emails: 18:00 Hanoi time the same day; dropped after it | FR-NOTIF-033 |
| `state` | text | no | `queued` · `sending` · `retry` | ADR 0008 |
| `attempts` | integer | no | `0` | ADR 0008 |
| `next_attempt_at` | timestamptz | no | `now()`; increasing delay after a failure | ADR 0008 |
| `demonstration_session_id` | uuid | yes | SG-1 | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Index `(state, next_attempt_at)`. **A row is deleted as soon as its email
reaches a final outcome** (sent, failed for good, refused, dropped); the outcome
is written to `email_send_log` (P-12). Personal columns: `recipient_email`,
`recipient_account_id`, `body_text`.

### 5.3 `email_send_log` (E42)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `recipient_masked` | text | no | Partly masked, as shown on the status page (e.g. `ng•••@ex•••.org`) | FR-ADM-048, `DEC-160` |
| `recipient_hash` | text | no | Keyed hash of the address (P-15), to block it after a bounce (P-13) | NFR-028 |
| `email_kind`, `event_type` | text | no | As in the outbox | FR-NOTIF-003 |
| `outcome` | text | no | `sent` · `failed` · `hard_bounce` · `spam_complaint` · `refused` · `dropped` (P-14) | NFR-028, NFR-029, ADR 0008 |
| `provider_message_id` | text | yes | The provider's identifier, to read the delivery status (ADR 0008) | ADR 0008 |
| `sent_at` | timestamptz | no | | NFR-029 |
| `demonstration_session_id` | uuid | yes | SG-1 | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3; deleted after 30 days | NFR-012 |

Index `(sent_at)` for "5 failures in 1 hour or more than 10 % in 24 hours"
(NFR-029) and `(provider_message_id)`. Personal columns: `recipient_masked`,
`recipient_hash` (pseudonymised).

### 5.4 `blocked_email_address` (E43)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `address_hash` | text | no | Primary key; keyed hash of the lower-case address (P-15); the address itself is not stored | NFR-028, `DEC-166` |
| `reason` | text | no | `hard_bounce` · `spam_complaint` | NFR-028 |
| `marked_at` | timestamptz | no | | NFR-028 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

No link to an account (kept after deletion, `DEC-160`).

### 5.5 `work_queue_item` (E44)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `item_type` | text | no | `submission` · `school_record_proposal` · `school_situation_change` · `success_story` · `help_offer` · `representative_article` · `operator_draft` · `report_to_moderate` · `report_to_follow_up` · `flagged_report` · `difficulty_report` · `escalated_help_request` · `contact_message` · `abuse_case` | `DEC-157`, `DEC-185` |
| one foreign key per handled table (`submission_id`, `school_record_proposal_id`, `school_situation_change_id`, `success_story_id`, `help_offer_id`, `article_id`, `feedback_report_id`, `difficulty_report_id`, `help_request_id`, `contact_message_id`) | uuid | yes | **Exactly one** is set, matching `item_type`; `ON DELETE CASCADE`; the keys to tables of later batches are added with them (C-13, P-16) | `DEC-157` |
| `queue_role` | text | no | `moderator` · `editor` · `operator` · `administrator` | FR-NOTIF-035 |
| `school_id` | uuid | yes | Foreign key to `school`; conflict-of-interest exclusion | FR-ADM-004 |
| `entered_queue_at` | timestamptz | no | Oldest first; overdue after 7 days | FR-ADM-007 |
| `assignee_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` (the item returns to the queue) | FR-ADM-003 |
| `taken_at` | timestamptz | yes | Set exactly when there is an assignee | FR-ADM-003 |
| `left_queue_at` | timestamptz | yes | Exit rule of the item type (§4.20 of the domain model) | `DEC-157` |
| `version` | integer | no | `0`; incremented on each change, so two staff members cannot take the same item at once (P-17) | FR-ADM-003 |
| `demonstration_session_id` | uuid | yes | SG-1 | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Index `(queue_role, entered_queue_at) WHERE left_queue_at IS NULL` for the open
queues. Personal column: `assignee_account_id`.

### 5.6 `audit_log_entry` (E45)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `actor_ref` | uuid | no | Internal identifier, no foreign key (C-9) | FR-ADM-042 |
| `actor_role` | text | no | `editor` · `moderator` · `operator` · `administrator` | FR-ADM-042 |
| `action` | text | no | `role_grant` · `role_removal` · `invitation` · `suspension` · `reinstatement` · `account_deletion` · `school_record_change` · `solution_group_change` · `review_decision` · `report_moderation` · `label_change` · `featuring` · `status_change` · `connection` · `demonstration_session` · `export` · `submitter_access` · `reference_list_change` · `station_visibility` · `home_content_change` · `abuse_case_outcome` · `sample_removal` | FR-ADM-040 |
| `item_type`, `item_ref` | text, uuid | no | The item acted on; no foreign key, so the entry outlives the item | FR-ADM-040 |
| `related_ref` | uuid | yes | Second identifier where needed (a connection: report + connection) | `DEC-142` |
| `deletion_reason` | text | yes | `at_request` · `rule_breach` · `under_16` · `other`; only for `account_deletion` | FR-ADM-023, `DEC-159` |
| `demonstration_session_id` | uuid | yes | Foreign key to `demonstration_session`; kept by "End and delete" | `DEC-133` |
| `occurred_at` | timestamptz | no | | FR-ADM-040 |
| `created_at` | timestamptz | no | C-3 (no `updated_at`: never changed) | — |

A database trigger **refuses any update or delete** of an entry (P-18):
nobody, administrators included, can change the log (FR-ADM-041). No
user-written text, visitor email or Need / Support identity is ever stored
(`DEC-142`). Index `(occurred_at)`.

### 5.7 `scheduled_job_run` (E46, ADR 0006) and `shedlock`

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `job` | text | no | `air_quality_fetch` · `alert_check` · `failure_check` · `help_reminder` · `retention` · `bounce_check` (P-19) | ADR 0006, FR-ADM-048 |
| `started_at`, `ended_at` | timestamptz | no, yes | | ADR 0006 |
| `outcome` | text | yes | `success` · `failure`; set when the run ends | FR-ADM-049 |
| `message` | text | yes | ≤ 500; no personal data | ADR 0006 |

Index `(job, started_at DESC)` for the status page. `shedlock` is the lock
table of the ShedLock library (ADR 0006), in the shape the library defines
(`name`, `lock_until`, `locked_at`, `locked_by`).

### 5.8 `demonstration_session` (E47)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `opened_by_ref` | uuid | no | Internal identifier (C-9) | FR-ADM-033 |
| `opened_at` | timestamptz | no | Reminder after 24 hours | FR-ADM-034 |
| `state` | text | no | `open` · `ended` | FR-ADM-034 |
| `ended_by_ref`, `ended_at` | uuid, timestamptz | yes | Required exactly when ended | FR-ADM-034 |

`UNIQUE ((true)) WHERE state = 'open'`: one open session at a time (`DEC-161`).
The chosen schools and test accounts are two link tables,
`demonstration_session_school (demonstration_session_id, school_id)` and
`demonstration_session_account (demonstration_session_id, account_id)`; their
rows are deleted by "End and delete", which keeps only the session row and the
audit entries (FR-ADM-034). The foreign keys of every SG-1 column of batches 1
and 2 point to this table (C-13), without cascade: "End and delete" deletes the
tagged rows itself, table by table.

### 5.9 Event codes of notifications and emails

One code per row of the catalogue of the domain model (§2.9): `email_verification`,
`email_changed` (to the former address, R-07), `invitation`, `password_reset`, `password_changed`, `temporary_lock`,
`account_deleted`, `role_granted`, `role_removed`, `account_suspended`,
`account_reinstated`, `invitation_accepted`, `invitation_expired`,
`review_approved`, `review_changes_requested`, `review_rejected`,
`article_unpublished`, `item_withdrawn_by_system`, `proposal_outdated`,
`pending_items_passed_on`, `help_request_new`, `help_request_outcome`,
`help_contact_exchange`, `help_request_withdrawn`, `help_request_expired`,
`help_request_unanswered`, `help_operator_reminder`, `help_request_escalated`,
`report_published`, `report_featured`, `report_rejected`,
`report_private_reply`, `report_status_changed`, `visitor_report_update`,
`connection_request`, `connection_agreed`, `air_quality_alert`,
`staff_item_new`, `first_reply_reminder`, `submission_withdrawn`,
`report_flagged`, `linked_school_deactivated`, `feed_failed`,
`email_failures_frequent`, `session_open_24h`.

### 5.10 Decisions of batch 3

Approved by the product owner on 2026-12-05. The audit-log trigger was checked:
an update or delete is refused and the entry stays unchanged.

| # | Decision | Reason |
|---|---|---|
| P-12 | An outbox row (address and content in clear) is **deleted as soon as the email reaches a final outcome**; only the masked send-log entry stays, 30 days. | Keeps clear addresses and email content for minutes, not days (NFR-012, CON-001). |
| P-13 | The send log also stores a **keyed hash** of the address. | After a bounce, the address must be blocked, but the log keeps only a masked address (`DEC-160`). |
| P-14 | Two outcomes added to the domain model's list: `refused` (allow-list or blocked address) and `dropped` (alert past 18:00). | ADR 0008 logs both; they are not failures and must not count as "frequent failures". |
| P-15 | Address hashes use **HMAC-SHA-256 with a server secret**, not a plain hash. | A plain hash of an email can be reversed by trying known addresses; the secret prevents it. |
| P-16 | A queue item points to its handled item through **one foreign key per item table, exactly one set**; a notification's link stays a free reference (type + id). | The queue is core workflow: the database guarantees the item exists and removes the queue item with it. A notification link may point to any item and is only a link. |
| P-17 | Queue items carry a `version` for **optimistic locking**. | Two operators clicking "Take" at the same moment: the second one is told the item was taken. |
| P-18 | The audit log is **append-only, enforced by a database trigger**. | FR-ADM-041: nobody edits or deletes an entry, not even through a coding mistake. The retention period decided at the pilot (NFR-016) will need a deliberate change of this rule. |
| P-19 | Job runs are recorded for every scheduled job except the email dispatcher, whose result is in the send log. | The dispatcher runs every minute; its runs would bury the useful ones. |

---

## 6. Batch 4 — Air quality

Domain-model entities: E19 Air-quality source, E20 Monitoring station,
E21 Air-quality reading, E22 Pollution level. No personal data in this batch.

```mermaid
erDiagram
  air_quality_source ||--o{ monitoring_station : "provides"
  air_quality_source ||--o{ air_quality_reading : "provides"
  monitoring_station ||--o{ air_quality_reading : "hourly values"
  monitoring_station |o--o{ school : "nearest station of"
  pollution_level }o..o{ air_quality_reading : "level found by index and value"
```

### 6.1 `air_quality_source` (E19)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `name` | text | no | ≤ 50, unique (for example "AQICN") | FR-AQ-002 |
| `kind` | text | no | `official` · `interim` | FR-AQ-001, FR-AQ-002 |
| `aq_index` | text | no | `vn_aqi` · `us_aqi` | FR-AQ-001, FR-AQ-003 |
| `attribution` | text | no | ≤ 500; shown wherever the data is shown | FR-AQ-006 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Loaded by migration (AQICN as interim source, US AQI). The official source is
added the same way when it exists, without a new release of the code (`DEC-157`).

### 6.2 `monitoring_station` (E20)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `source_id` | uuid | no | Foreign key to `air_quality_source` | FR-ADM-032 |
| `source_station_ref` | text | no | ≤ 100; the source's identifier; unique with `source_id` | FR-AQ-009 |
| `name` | text | no | ≤ 200 | FR-AQ-014 |
| `station_type` | text | no | `reference_station` · `sensor` · `community_station` | FR-AQ-014, `DEC-048` |
| `latitude`, `longitude` | numeric(9,6) | no | Valid coordinates; no Hanoi box (P-22) | FR-AQ-016 |
| `is_hidden` | boolean | no | `false`; set by an administrator for a faulty station | FR-ADM-032 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Stations are created and updated by the fetch job only; nobody edits them
(FR-ADM-032). The foreign key `school.nearest_station_id → monitoring_station`
(batch 2) is added here (C-13).

### 6.3 `air_quality_reading` (E21)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `station_id` | uuid | no | Foreign key to `monitoring_station` | FR-AQ-009 |
| `source_id` | uuid | no | Foreign key to `air_quality_source` | FR-AQ-009 |
| `aq_index` | text | no | `vn_aqi` · `us_aqi`; never converted | FR-AQ-003 |
| `station_type_at_reading` | text | no | As `monitoring_station.station_type` | FR-AQ-009 |
| `latitude_at_reading`, `longitude_at_reading` | numeric(9,6) | no | Station location at reading time | FR-AQ-009 |
| `measured_at` | timestamptz | no | The source's time of measurement | FR-AQ-009, FR-AQ-012 |
| `averaging_period` | text | yes | ≤ 50, when the source gives it | FR-AQ-012 |
| `aqi` | integer | no | ≥ 0; a reading without AQI is not stored | FR-AQ-010 |
| `pm25`, `pm10`, `o3`, `no2`, `so2`, `co` | numeric(8,2) | yes | **As the source gives them** (P-21) | FR-AQ-010 |
| `temperature`, `humidity` | numeric(5,2) | yes | | FR-AQ-010 |
| `dominant_pollutant` | text | yes | ≤ 20 | FR-AQ-011 |
| `created_at` | timestamptz | no | C-3 (no `updated_at`: a reading is never changed) | — |

Indexes:
- `UNIQUE (station_id, measured_at)`: storing the same reading twice is impossible, so a fetch can be run again safely (P-20, ADR 0006).
- The same unique index serves "latest value per station" (`ORDER BY measured_at DESC`).

About 50 stations × 24 readings a day over the 2 years of NFR-014 is under one
million rows, well within one table. Readings older than 2 years are deleted by
the retention job, until WAQI answers (NFR-014, `DEC-129`).

### 6.4 `pollution_level` (E22)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `aq_index` | text | no | `vn_aqi` · `us_aqi` | FR-AQ-004 |
| `position` | smallint | no | 1 to 6; unique with `aq_index` | `DEC-078` |
| `label` | text | no | ≤ 50 (for example "Xấu", "Unhealthy") | FR-AQ-004 |
| `colour` | text | no | `#rrggbb`; the official code (Decision 1459 for VN_AQI, US EPA for US AQI); made readable by the design system (`DEC-201`) | FR-AQ-004, NFR-042 |
| `lower_bound` | integer | no | Position 4 starts at 151, position 6 at 301 | FR-DASH-016, CON-008 |
| `upper_bound` | integer | yes | Empty only for position 6; greater than `lower_bound` | FR-AQ-004 |
| `epa_description` | text | yes | Required exactly for US AQI levels; the official EPA text | FR-AQ-026 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Loaded by migration, never edited in the interface (P-23).

### 6.5 Decisions of batch 4

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-20 | A reading is unique per station and time of measurement. | Running the fetch twice cannot duplicate values (ADR 0006); "latest value" stays exact. |
| P-21 | Parameter values are stored **exactly as the source gives them**. For the interim source (AQICN / WAQI), PM2.5, PM10 and the gases are **sub-indices on the US AQI scale, not concentrations in µg/m³**; the interface must label them as such (for example "PM2.5 index"). | Never convert values (FR-AQ-003); avoid showing an index as if it were a concentration. |
| P-22 | Station coordinates are not limited to the Hanoi box of P-7. | The nearest station of a school near the city edge may stand just outside it. |
| P-23 | Pollution levels are loaded by migration: US AQI bands from the US EPA now; the six VN_AQI bands of Decision 1459 (roadmap Q-07, decided by `DEC-201`); colours as the official codes, made readable by the design system (`DEC-201`). | The levels are reference data, never edited in the interface (FR-AQ-004). |

---

## 7. Batch 5 — Solution groups, submissions, review, files

Domain-model entities: E12 Solution group, E13 Submission, E14 Group update,
E15 Difficulty report, E16 Difficulty category, E17 Review, E18 Uploaded file.
Group statuses, the completion score and the submission state are **derived
when shown, never stored** (domain model §5).

```mermaid
erDiagram
  school ||--o{ submission : "sends"
  submission ||--|{ group_update : "1..n groups"
  solution_group ||--o{ group_update : "declared for"
  group_update ||--o| difficulty_report : "if not yet implemented"
  difficulty_report }o--|{ difficulty_category : "reasons"
  difficulty_report ||--o{ difficulty_follow_up_note : "operator log"
  group_update ||--o{ review : "decisions"
  group_update ||--o{ uploaded_file : "attachments"
  uploaded_file ||--|| uploaded_file_content : "bytes (ADR 0005)"
```

### 7.1 `solution_group` (E12)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `name` | text | no | ≤ 100, unique | FR-SUB-001 |
| `description` | text | yes | ≤ 1,000 | FR-SUB-001 |
| `display_order` | smallint | no | Order on the school page, map filter and form | FR-SUB-001 |
| `is_response_scenario` | boolean | no | True for **exactly one** group: `UNIQUE ((true)) WHERE is_response_scenario` (P-28) | FR-SUB-031, `DEC-157` |
| `state` | text | no | `current` · `retired`; never deleted | FR-SUB-002, `DEC-165` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

The six initial groups are loaded by migration (`DEC-007`).

### 7.2 `submission` (E13)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `school_id` | uuid | no | Foreign key to `school` | FR-SUB-004 |
| `submitting_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL`; never shown | FR-ACC-028, `DEC-159` |
| `sent_at` | timestamptz | no | First sending | FR-SUB-011 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-SUB-034 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

The foreign keys `work_queue_item.submission_id` and
`work_queue_item.difficulty_report_id` (batch 3) are added with these tables
(C-13).

### 7.3 `group_update` (E14)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `submission_id` | uuid | no | Foreign key to `submission`, `ON DELETE CASCADE` | `DEC-028` |
| `solution_group_id` | uuid | no | Foreign key to `solution_group` | FR-SUB-004 |
| `review_state`, `sent_at`, `withdrawal_cause`, `withdrawn_at` | | | SG-4 columns (§4.1); school and submitting account are those of the submission (P-25) | FR-SUB-024 |
| `declared_status` | text | no | `implemented` · `not_yet_implemented` | FR-SUB-005 |
| `note` | text | yes | ≤ 2,000 (P-24) | FR-SUB-005 |
| `internal_directives_note` | text | yes | ≤ 2,000; moderators only; response-scenario group only | FR-SUB-031 |
| `external_check_method` | text | yes | ≤ 200; moderators only | FR-SUB-032 |
| `external_check_date` | date | yes | Both or neither with the method | FR-SUB-032 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`UNIQUE (submission_id, solution_group_id)`: a group appears at most once in a
submission (`DEC-158`). Index `(solution_group_id, review_state)` for the
derived statuses.

### 7.4 `difficulty_report` (E15), `difficulty_category` (E16) and their links

`difficulty_report`: `id`; `group_update_id` (foreign key, unique, `ON DELETE
CASCADE`); `description` (≤ 2,000, optional); `follow_up_state` (`open` ·
`contacted` · `closed`, default `open`); `demonstration_session_id` (SG-1);
`created_at`, `updated_at`.

`difficulty_report_category (difficulty_report_id, difficulty_category_id)`:
the reasons, at least one per report (checked by the backend).

`difficulty_follow_up_note`: `id`; `difficulty_report_id` (`ON DELETE CASCADE`);
`written_at`; `operator_account_id` (`ON DELETE SET NULL`); `text` (1 to 2,000);
`demonstration_session_id`; `created_at`. The dated log of `DEC-165`.

`difficulty_category`: `id`; `name` (≤ 100, unique); `is_retired` (default
`false`); `created_at`, `updated_at`. The six initial categories (finance,
staffing, information, time, facilities, permits) are loaded by migration;
never deleted (FR-ADM-031).

Never public (FR-SUB-020). Personal column: `operator_account_id`.

### 7.5 `review` (E17)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| one foreign key per reviewable table: `group_update_id`, `school_record_proposal_id`, `school_situation_change_id`, `success_story_id`, `help_offer_id`, `article_id` | uuid | yes | **Exactly one** is set; `ON DELETE CASCADE` (deleted with its item); keys to later batches added with them (P-26) | `DEC-157` |
| `decision` | text | no | `approved` · `changes_requested` · `rejected` | FR-SUB-024 |
| `reason` | text | yes | 1 to 2,000; required exactly when not approved | FR-SUB-024 |
| `reviewer_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL`; shown to schools as the role name only | FR-SUB-029, `DEC-159` |
| `reviewed_at` | timestamptz | no | | FR-SUB-029 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |
| `created_at` | timestamptz | no | C-3 (a decision is never changed) | — |

Index per foreign key, ordered by `reviewed_at`, for the review history.
Personal column: `reviewer_account_id`.

### 7.6 `uploaded_file` (E18) and `uploaded_file_content` (ADR 0005)

The description of a file and its bytes are two tables (P-27): lists and pages
read the description only; the bytes are read only when the file itself is
downloaded.

`uploaded_file`:

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| one foreign key per owner table: `group_update_id`, `feedback_report_id`, `success_story_id`, `article_id` | uuid | yes | **Exactly one** is set; `ON DELETE CASCADE` | FR-SUB-007, FR-FBK-003, FR-HBK-016 |
| `file_kind` | text | no | `image` · `pdf`; PDF only on group updates | NFR-023 |
| `media_type` | text | no | `image/jpeg` · `image/png` · `image/webp` · `application/pdf`, from the content, not the name | NFR-023, ADR 0005 |
| `size_bytes` | integer | no | Image ≤ 5 MB, PDF ≤ 10 MB (after re-encoding) | NFR-023 |
| `sha256` | text | no | Checksum of the content | ADR 0005 |
| `position` | smallint | no | Order among the owner's files | — |
| `alt_text` | text | yes | ≤ 250; required before an image is shown publicly (checked at publication) | NFR-042 |
| `licence_note` | text | yes | ≤ 500; handbook images | NFR-054 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`uploaded_file_content`: `uploaded_file_id` (primary key, foreign key,
`ON DELETE CASCADE`) and `content` (`bytea`). No original file name is kept: it
may contain a person's name and is not needed.

### 7.7 Decisions of batch 5

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-24 | Lengths: group name ≤ 100, group description ≤ 1,000, update note, internal note, difficulty description, follow-up note and review reason ≤ 2,000, external-check method ≤ 200, category name ≤ 100, alternative text ≤ 250, licence note ≤ 500. | The register sets none; 2,000 characters fits a detailed note on a phone. |
| P-25 | A group update does not repeat the school and submitting account: they are read from its submission. | One place for each fact (domain model: "A group update takes its school and submitting account from its submission"). |
| P-26 | Reviews and uploaded files point to their item through one foreign key per item table, exactly one set, as the work queue (P-16). | The database guarantees the item exists and deletes reviews and files with it (30-day deletions of NFR-012). |
| P-27 | File description and file bytes in two tables; the original file name is not kept. | Lists never load file bytes (ADR 0005); a file name can hold personal data. |
| P-28 | The response-scenario group is marked by a flag that the database keeps unique. | Renaming the group never breaks the rules tied to it (`DEC-157`). |
| P-29 | Group statuses and completion scores are computed when shown, not stored. | Domain model §5; the map shows a few dozen schools in the demonstrator. A stored copy can be added later if the pilot needs speed. |

---

## 8. Batch 6 — Handbook, editorial content, dashboard alerts

Domain-model entities: E23 Article, E24 Content version, E25 Article rating,
E26 Success story, E27 Home content block, E37 Guidance text, E38 Alert log
entry; plus `alert_state`, required by `DEC-168` (P-35).

```mermaid
erDiagram
  school |o--o{ article : "author school"
  article }o--o{ solution_group : "related groups"
  article ||--o{ article_rating : "1 to 5 stars"
  article ||--o{ content_version : "previous texts"
  guidance_text ||--o{ content_version : "previous texts"
  home_content_block ||--o{ content_version : "infographic versions"
  school ||--o{ success_story : "tells"
  solution_group ||--o{ success_story : "about"
  account ||--o{ alert_log_entry : "alerted"
  account ||--o{ alert_state : "per threshold"
  monitoring_station ||--o{ alert_log_entry : "station"
```

Rich text (article bodies, home blocks) is stored as **Markdown** with a
limited set of elements — headings, paragraphs, lists, links, bold, italic and
images that are uploaded files — and rendered through a sanitiser; raw HTML is
never stored or rendered (P-31). Short ordered lists of text (references, cited
sources, video links) are `text[]` arrays (P-32).

### 8.1 `article` (E23)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `title` | text | no | 1 to 200 (P-30) | FR-HBK-003 |
| `summary` | text | no | 1 to 500 | FR-HBK-003 |
| `body` | text | no | Markdown (P-31), 1 to 50,000 | FR-HBK-003 |
| `article_type` | text | no | `implementation_guide` · `research_summary` · `policy_summary` · `faq` · `checklist` | FR-HBK-001 |
| `credit` | text | no | ≤ 200; a person's name only with consent | FR-HBK-008, FR-HBK-009 |
| `named_person_consent_note` | text | yes | ≤ 500; who agreed, when, how | FR-HBK-009, `DEC-162` |
| `origin` | text | no | `editor` · `school_representative` · `operator_draft` · `external_material` | FR-HBK-006 to FR-HBK-012 |
| `author_school_id` | uuid | yes | Foreign key to `school`; required exactly when origin is `school_representative` | FR-HBK-007, FR-HBK-010 |
| `submitting_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-HBK-007, `DEC-159` |
| `editorial_state` | text | no | `draft` · `submitted` · `published` · `unpublished` | FR-HBK-006, FR-ADM-020 |
| `review_state`, `sent_at`, `withdrawal_cause`, `withdrawn_at` | | yes | SG-4 (§4.1), **only for representatives' articles**: set exactly when origin is `school_representative` | FR-HBK-007, `DEC-066` |
| `published_at`, `last_updated_at` | timestamptz | yes | First publication; last edit shown on the page | FR-HBK-003 |
| `reference_list` | text[] | no | `{}` by default (`references` is a reserved word in SQL) | FR-HBK-003 |
| `original_text_url` | text | yes | ≤ 500; required for research and policy summaries | FR-HBK-004 |
| `translated_from_vietnamese` | boolean | no | `false` | FR-HBK-004 |
| `health_related` | boolean | no | `false`; set by an editor | FR-HBK-013 |
| `licence_note` | text | yes | ≤ 500 | NFR-054 |
| SG-3 columns, `is_sample`, `demonstration_session_id` | | | C-10 | FR-HBK-013, FR-HBK-014 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`article_solution_group (article_id, solution_group_id)` links articles to
groups (FR-HBK-002). Index `(editorial_state, published_at DESC)` for the
handbook list and the 3 latest articles of the home (FR-HOME-019). Personal
columns: `submitting_account_id`, `named_person_consent_note`.

### 8.2 `content_version` (E24)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `article_id`, `guidance_text_id`, `home_content_block_id` | uuid | yes | **Exactly one** set; `ON DELETE CASCADE` | FR-ADM-016 |
| `content` | jsonb | no | Snapshot of the item's editable fields and SG-3 values before the edit (P-33) | FR-ADM-016, `DEC-162` |
| `saved_at` | timestamptz | no | | FR-ADM-016 |
| `saved_by_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | `DEC-159` |
| `created_at` | timestamptz | no | C-3 (read-only) | — |

### 8.3 `article_rating` (E25)

`id`; `account_id` (foreign key, `ON DELETE SET NULL`: the rating stays,
anonymous, so averages do not change — P-34); `article_id` (`ON DELETE
CASCADE`); `stars` (1 to 5); `demonstration_session_id`; `created_at`,
`updated_at`. `UNIQUE (account_id, article_id) WHERE account_id IS NOT NULL`:
one rating per person and article, changeable. Individual ratings are never
shown (FR-ACC-011). Personal column: `account_id`.

### 8.4 `success_story` (E26)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| SG-4 columns | | | §4.1 | FR-HBK-016 |
| `solution_group_id` | uuid | no | Foreign key to `solution_group` | FR-HBK-017 |
| `title` | text | no | 1 to 120 | FR-HBK-016, `DEC-164` |
| `text` | text | no | 1 to 5,000 | FR-HBK-016, `DEC-164` |
| `video_urls` | text[] | no | At most 2 links to a video platform | FR-HBK-016, NFR-023 |
| `published_at` | timestamptz | yes | Set on approval | FR-HBK-018 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-ADM-033 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Images (0 to 5) are `uploaded_file` rows (batch 5). Whether a story is shown is
derived (domain model §5).

### 8.5 `home_content_block` (E27)

`id`; `kind` (`about` · `infographic`, unique: one of each); `content`
(Markdown, ≤ 10,000); `cited_sources` (`text[]`); SG-3 columns (infographic
only); `created_at`, `updated_at`. Both rows are created by migration with
draft wording from the content track (roadmap §3).

### 8.6 `guidance_text` (E37)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `kind` | text | no | `response_scenario` · `daily_recommendation` · `health_advice` | `DEC-113` |
| `level_position` | smallint | yes | 1 to 6; required exactly for scenarios and health advice | FR-DASH-010 |
| `recommendation_key` | text | yes | ≤ 50; required exactly for daily recommendations; fixed by the rule table in code | FR-ADM-019, `DEC-167` |
| `text` | text | no | 1 to 3,000 | FR-DASH-008 |
| `cited_sources` | text[] | no | At least one source | FR-AQ-025 |
| SG-3 columns, `is_sample` | | | C-10 | FR-AQ-025, FR-DASH-011 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`UNIQUE (kind, level_position) WHERE recommendation_key IS NULL` and
`UNIQUE (recommendation_key)`. Editors change the text only; rows are created
by migration (FR-ADM-019).

### 8.7 `alert_log_entry` (E38) and `alert_state`

`alert_log_entry`: `id`; `account_id` (`ON DELETE CASCADE`); `threshold`
(`4` or `6`, the level positions 151 and 301); `station_id`; `reading_id`;
`crossed_at`; `email_sent_at` (optional); `demonstration_session_id`;
`created_at`. Index `(account_id, threshold, crossed_at)`: at most one alert
email per threshold per day (FR-NOTIF-031). Deleted after 30 days (NFR-012).

`alert_state` (P-35): `account_id` (`ON DELETE CASCADE`), `threshold`, primary
key on both; `is_above` (boolean); `changed_at`. It holds the state of the
lifecycle §4.17 of the domain model — *below* or *at or above* the threshold —
so that one alert is given per crossing, a period of out-of-date data does not
reset it, and a change of nearest station does not create an alert
(`DEC-168`).

Foreign keys added with this batch (C-13): `work_queue_item.success_story_id`
and `.article_id`, `review.success_story_id` and `.article_id`,
`uploaded_file.success_story_id` and `.article_id`.

### 8.8 Decisions of batch 6

Approved by the product owner on 2026-12-05. `alert_state` (P-35) adds to the
domain model; it is recorded with the decision that approves D-1 as a whole.

| # | Decision | Reason |
|---|---|---|
| P-30 | Lengths: article title ≤ 200, summary ≤ 500, body ≤ 50,000, credit ≤ 200, consent note, licence note and links ≤ 500, home block ≤ 10,000, guidance text ≤ 3,000. Success-story limits come from `DEC-164`. | The register sets limits for success stories only. |
| P-31 | Rich text stored as **Markdown** with a limited set of elements, rendered through a sanitiser; never raw HTML. | Safe against script injection (NFR-025), readable in versions, simple editor; the editor screen of the wireframes needs nothing more. |
| P-32 | Short lists (references, cited sources, video links) as text arrays. | No extra table for a few lines of text. |
| P-33 | A content version keeps a JSON snapshot of the item's fields. | One table serves articles, guidance texts and the infographic. |
| P-34 | A rating stays, anonymous, after its author's account is deleted. | Domain model: the account link is required only while the account exists; averages do not jump. |
| P-35 | **New table `alert_state`** (per account and threshold). | `DEC-168` keeps the alert state per account and threshold, but the domain model has no entity to hold it; without it, one alert per crossing cannot be guaranteed. |

---

## 9. Batch 7 — Feedback board and contact

Domain-model entities: E28 Feedback report, E29 Pollution-cause type,
E30 Forwarded-to unit, E31 Private reply, E32 Opinion, E33 Connection request,
E34 Flag, E35 Contact message, E36 Contact reply.

```mermaid
erDiagram
  ward_commune ||--o{ feedback_report : "where"
  school |o--o{ feedback_report : "related school"
  pollution_cause_type |o--o{ feedback_report : "cause"
  forwarded_to_unit |o--o{ feedback_report : "forwarded to"
  feedback_report ||--o{ private_reply : "to the submitter"
  feedback_report ||--o{ opinion : "reactions"
  feedback_report ||--o{ connection_request : "Need and Support"
  feedback_report ||--o{ flag : "flags"
  contact_message ||--o{ contact_reply : "replies"
```

### 9.1 `feedback_report` (E28)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `title` | text | no | 1 to 150 (P-36) | FR-FBK-003 |
| `description` | text | no | 1 to 5,000; shown as written, never edited | FR-FBK-003, `DEC-147` |
| `category` | text | no | `pollution_cause` · `implementation_difficulty` | FR-FBK-002 |
| `pollution_cause_type_id` | uuid | yes | Foreign key; required exactly when the category is `pollution_cause` | FR-FBK-002 |
| `ward_commune_id` | uuid | no | Foreign key to `ward_commune` | FR-FBK-003 |
| `school_id` | uuid | yes | Foreign key to `school` (related school) | FR-FBK-003 |
| `observed_on` | date | yes | | FR-FBK-003 |
| `visitor_contact_email` | text | yes | ≤ 254; operators only; **empty once the report is closed** (P-39) | FR-FBK-004 |
| `submitter_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` (shown as "Former user") | FR-FBK-024, NFR-059 |
| `moderation_state` | text | no | `pending` · `published` · `rejected` · `unpublished` | FR-ADM-009 |
| `rejection_reason` | text | yes | 1 to 1,000; required exactly when rejected | FR-ADM-010 |
| `rejected_at` | timestamptz | yes | Required exactly when rejected; starts the 30-day deletion | NFR-012 |
| `unpublish_reason` | text | yes | 1 to 1,000; required exactly when unpublished | FR-ADM-053 |
| `follow_up_status` | text | yes | `received` · `forwarded` · `in_progress` · `resolved` · `cannot_resolve_now`; set from publication | FR-FBK-020 |
| `facts_checked` | boolean | no | `false` | FR-FBK-009 |
| `progress_summary` | text | yes | ≤ 2,000 | FR-FBK-020 |
| `forwarded_to_unit_id` | uuid | yes | Foreign key to `forwarded_to_unit` | FR-ADM-013 |
| `expected_timing` | text | yes | ≤ 200 | FR-FBK-020 |
| `internal_notes`, `unresolved_parts` | text | yes | ≤ 5,000 each; operators | FR-FBK-019, FR-FBK-025 |
| `received_at` | timestamptz | no | | FR-FBK-023 |
| `published_at` | timestamptz | yes | Start of the 7-day first-reply target | FR-FBK-022 |
| `first_replied_at` | timestamptz | yes | Set once | FR-FBK-023 |
| `closed_at` | timestamptz | yes | Set on rejection, unpublishing, *resolved*, *cannot be resolved now*; cleared on reopening | FR-ADM-012 |
| `featured_at` | timestamptz | yes | At most 3 featured, checked by the backend | FR-HOME-020 |
| `is_sample`, `demonstration_session_id` | | | C-10 | FR-FBK-031 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Indexes: `(moderation_state, published_at DESC)` for the board, `(ward_commune_id)`,
`(school_id)`. Personal columns: `visitor_contact_email`, `submitter_account_id`.
Photos (0 to 3) are `uploaded_file` rows (batch 5).

### 9.2 Reference lists: `pollution_cause_type` (E29) and `forwarded_to_unit` (E30)

Both: `id`; `name` (≤ 100, unique; Vietnamese form for authorities);
`is_retired` (default `false`); `created_at`, `updated_at`. The initial cause
types (construction site, traffic, waste burning, industry, other) are loaded by
migration; never deleted (FR-ADM-031).

### 9.3 `private_reply` (E31)

`id`; `feedback_report_id` (`ON DELETE CASCADE`); `text` (1 to 2,000); `sent_at`;
`author_account_id` (`ON DELETE SET NULL`; shown as "AirConnect Hanoi
operators"); `delivery` (`visitor_email` · `my_reports`); `demonstration_session_id`;
`created_at`. Personal: addressed to the submitter.

### 9.4 `opinion` (E32)

`id`; `account_id` (`ON DELETE SET NULL`: the opinion stays in the counts,
NFR-059); `feedback_report_id` (`ON DELETE CASCADE`); `opinion_type` (`support`
· `need` · `innovate` · `seen_too`); `demonstration_session_id`; `created_at`,
`updated_at`. `UNIQUE (account_id, feedback_report_id) WHERE account_id IS NOT
NULL`: one opinion per person and report. Personal column: `account_id`.

### 9.5 `connection_request` (E33)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2; **also the connection identifier written in the audit log** (P-37) | `DEC-142` |
| `feedback_report_id` | uuid | no | `ON DELETE CASCADE` | FR-FBK-018 |
| `operator_account_id`, `need_account_id`, `support_account_id` | uuid | yes | Foreign keys to `account`, `ON DELETE SET NULL`; a *pending* request is deleted by the backend when one of the two users deletes the account | FR-FBK-018, `DEC-159` |
| `need_answer`, `support_answer` | text | no | `no_answer` · `agree` · `decline` | FR-NOTIF-051 |
| `state` | text | no | `pending` · `connected` · `declined` · `cancelled` | `DEC-163` |
| `connected_at` | timestamptz | yes | Required exactly when connected | FR-NOTIF-029 |
| `cancellation_cause` | text | yes | `opinion_changed` · `report_unpublished`; required exactly when cancelled | `DEC-163` |
| `demonstration_session_id` | uuid | yes | SG-1 | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

The foreign key `consent_record.connection_request_id` (batch 1) is added here
(C-13). Personal columns: the three account links.

### 9.6 `flag` (E34)

`id`; `feedback_report_id` (`ON DELETE CASCADE`); `flagging_account_id`
(`ON DELETE SET NULL`; never shown to moderators); `flagged_at`; `decision`
(`kept` · `unpublished`), `decision_reason` (1 to 1,000), `decided_at` and
`deciding_moderator_id` (`ON DELETE SET NULL`) — all four set together;
`demonstration_session_id`; `created_at`, `updated_at`. `UNIQUE
(flagging_account_id, feedback_report_id) WHERE flagging_account_id IS NOT
NULL`. Personal column: `flagging_account_id`.

### 9.7 `contact_message` (E35) and `contact_reply` (E36)

`contact_message`:

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `request_type` | text | no | `website_problem` · `school_wishing_to_take_part` · `general_question` · `account_or_data_request` · `other` | FR-FBK-027 |
| `message` | text | no | 1 to 5,000 | FR-FBK-028 |
| `reply_email` | text | no | ≤ 254; never shown to handlers | `DEC-144` |
| `school_name` | text | yes | ≤ 200; required exactly for `school_wishing_to_take_part` | FR-FBK-028 |
| `ward_commune_id` | uuid | yes | Foreign key; required exactly for `school_wishing_to_take_part` | FR-FBK-028 |
| `sender_account_id` | uuid | yes | Foreign key to `account`, **`ON DELETE CASCADE`**: an account's messages are deleted with it (P-38) | `DEC-159` |
| `received_by_email` | boolean | no | `false`; true when an administrator entered it | NFR-010 |
| `state` | text | no | `new` · `answered` · `closed`; never reopened | FR-ADM-015 |
| `current_queue` | text | no | `administrators` · `operators` · `moderators` · `editors`; `account_or_data_request` always `administrators` | FR-ADM-015, `DEC-144` |
| `received_at` | timestamptz | no | A data request is answered within 15 days | NFR-010 |
| `demonstration_session_id` | uuid | yes | SG-1 | `DEC-161` |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`contact_reply`: `id`; `contact_message_id` (`ON DELETE CASCADE`); `text` (1 to
5,000); `handler_account_id` (`ON DELETE SET NULL`); `sent_at`;
`demonstration_session_id`; `created_at`. Personal columns: `reply_email`,
`message`, `sender_account_id`.

Foreign keys added with this batch (C-13): `uploaded_file.feedback_report_id`,
`work_queue_item.feedback_report_id` and `.contact_message_id`,
`consent_record.connection_request_id`.

### 9.8 Decisions of batch 7

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-36 | Lengths: report title ≤ 150, description ≤ 5,000, rejection and unpublish reasons and flag decision reason ≤ 1,000, progress summary ≤ 2,000, expected timing ≤ 200, internal notes and unresolved parts ≤ 5,000, private reply ≤ 2,000, contact message and reply ≤ 5,000, school name ≤ 200, reference-list names ≤ 100. | The register sets none; a description of a page or two, reasons of a paragraph. |
| P-37 | The connection identifier in the audit log is the connection request's own `id`. | No extra column; the audit entry still holds no identity (`DEC-142`). |
| P-38 | Contact messages of a deleted account are deleted by the database, with their replies. | Domain model: "messages linked to the account are deleted with their replies" (`DEC-159`). |
| P-39 | The visitor's email must be empty once a report is closed, enforced by the database. | FR-FBK-004: "deleted when the report is closed". A forgotten deletion becomes impossible. |

---

## 10. Batch 8 — School-to-school help

Domain-model entities: E39 Help offer, E40 Help request. An escalation is part
of the request (`DEC-157`).

```mermaid
erDiagram
  school ||--o{ help_offer : "offers"
  solution_group ||--o{ help_offer : "on"
  school ||--o{ help_request : "requests (requesting school)"
  school ||--o{ help_request : "receives (target school)"
  solution_group ||--o{ help_request : "about"
  help_request |o--o| consent_record : "acceptance"
```

### 10.1 `help_offer` (E39)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| SG-4 columns | | | §4.1 | FR-HELP-002 |
| `solution_group_id` | uuid | no | Foreign key to `solution_group` | FR-HELP-001 |
| `text` | text | no | 1 to 500 | FR-HELP-001, `DEC-164` |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-HELP-018 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

`UNIQUE (school_id, solution_group_id) WHERE review_state <> 'withdrawn'`: at
most one offer per school and group; editing changes it (`DEC-164`). Whether an
offer is shown is derived (domain model §5).

### 10.2 `help_request` (E40)

| Column | Type | Null | Rule | Source |
|---|---|---|---|---|
| `id` | uuid | no | C-2 | — |
| `requesting_school_id`, `target_school_id` | uuid | no | Foreign keys to `school`; **different** | FR-HELP-004, FR-HELP-005 |
| `solution_group_id` | uuid | no | Foreign key to `solution_group` | FR-HELP-005 |
| `note` | text | no | 1 to 1,000 | FR-HELP-006 |
| `sending_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-HELP-004, `DEC-159` |
| `sent_at` | timestamptz | no | Starts the 14-day and 30-day periods | FR-HELP-011, FR-HELP-012 |
| `state` | text | no | `pending` · `escalated` · `accepted` · `refused` · `withdrawn` · `expired` · `closed` | FR-HELP-010, `DEC-164` |
| `answer_reason` | text | yes | ≤ 1,000 (P-40) | FR-HELP-008 |
| `answered_at` | timestamptz | yes | Required exactly when accepted or refused | FR-HELP-008 |
| `answering_account_id` | uuid | yes | Foreign key to `account`, `ON DELETE SET NULL` | FR-HELP-009, `DEC-159` |
| `withdrawal_cause` | text | yes | `by_requester` · `school_deactivated`; required exactly when withdrawn | FR-HELP-010, `DEC-165`, `DEC-189` |
| `reminder_sent_at` | timestamptz | yes | The 14-day reminder, the only automatic one | FR-NOTIF-023 |
| `escalated_at` | timestamptz | yes | Required when escalated; kept afterwards | FR-HELP-011 |
| `operator_reminders` | timestamptz[] | no | `{}`; dates of the operators' reminders (P-41) | FR-HELP-011, FR-NOTIF-024 |
| `escalation_outcome` | text | yes | `answered` · `no_response` | FR-HELP-011, `DEC-164` |
| `escalation_closed_at` | timestamptz | yes | Both or neither with the outcome | FR-HELP-011 |
| `demonstration_session_id` | uuid | yes | SG-1 | FR-HELP-018 |
| `created_at`, `updated_at` | timestamptz | no | C-3 | — |

Constraints and indexes:
- `CHECK (requesting_school_id <> target_school_id)`.
- `CHECK (state <> 'escalated' OR escalated_at IS NOT NULL)` and `CHECK (state <> 'closed' OR escalation_outcome IS NOT DISTINCT FROM 'no_response')` — written this way because a comparison with an empty (NULL) value would let the row pass.
- `UNIQUE (requesting_school_id, target_school_id, solution_group_id) WHERE state IN ('pending', 'escalated')`: one open request per pair of schools and group (FR-HELP-007).
- The limit of five open requests per requesting school is checked by the backend (P-42).
- Indexes on `target_school_id` and `(state, sent_at)` for the 14-day and 30-day jobs.

Personal columns: `sending_account_id`, `answering_account_id`. The exchanged
emails are never stored: they are read from the two accounts when shown
(`DEC-158`).

Foreign keys added with this batch (C-13): `work_queue_item.help_offer_id` and
`.help_request_id`, `review.help_offer_id`, `consent_record.help_request_id`.

### 10.3 Decisions of batch 8

Approved by the product owner on 2026-12-05.

| # | Decision | Reason |
|---|---|---|
| P-40 | The optional reason given when accepting or refusing a request is ≤ 1,000 characters. | Same limit as the request's note (`DEC-164`). |
| P-41 | The operators' reminders are a list of dates in the request. | A few dates; no separate table needed (same rule as P-32). |
| P-42 | "At most five open requests per requesting school" is checked by the backend; the database enforces the one-per-group rule. | The database cannot count rows in a constraint simply; the backend checks in the same transaction. |

---

## 11. Additions to the domain model

Tables that have no entity of their own in the domain model, recorded by
`DEC-196`:

| Table | Why |
|---|---|
| `refresh_token` (E06 split in two, P-2) | Sign-in tokens of ADR 0009 differ from email links. |
| `email_outbox` | Reliable sending through an outbox (ADR 0008). |
| `alert_state` (P-35) | The alert state per account and threshold of `DEC-168`. |
| `shedlock` | One instance runs each scheduled job (ADR 0006). |
| `uploaded_file_content` (P-27) | File bytes apart from their description (ADR 0005). |
| Link tables (`article_solution_group`, `difficulty_report_category`, `demonstration_session_school`, `demonstration_session_account`) | Many-to-many relationships of the domain model. |
