# Physical database schema — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Draft | 0.2 (batch 1 approved) | Product owner | 2026-12-05 |

This document turns the logical [domain model](../product/domain-model.md) (v2.2)
into the tables of the PostgreSQL 18 database (ADR 0004). It is item **D-1** of
the design phase (`DEC-195`). Code follows it: each package writes the Flyway
migrations of its tables exactly as described here. A change to a table
described here is made in this document first.

It is written and approved **in batches**, one area of the domain model at a
time:

| Batch | Content | Needed by | State |
|---|---|---|---|
| **1** | Conventions; accounts, roles, sign-in tokens, email settings, consent | P1 | **Approved** (2026-12-05) |
| 2 | Schools, wards / communes, representatives and invitations, school situation | P1 (invitations), P2 | To write |
| 3 | Notifications, email outbox and send log, blocked addresses; work queue, audit log, job runs, demonstration sessions | P1 | To write |
| 4 | Air quality: sources, stations, readings, pollution levels | P2 | To write |
| 5 | Solution groups, submissions, group updates, difficulty reports, reviews, uploaded files | P3 | To write |
| 6 | Handbook, success stories, content versions, home blocks, guidance texts, alerts | P4, P5 | To write |
| 7 | Feedback board, opinions, connections, flags, contact messages | P6 | To write |
| 8 | School-to-school help | P7 | To write |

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
