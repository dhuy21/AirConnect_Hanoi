# Gap analysis — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.0 | Product owner | 2026-11-27 |

> **Superseded** (`DEC-170`): describes the discarded code; kept for traceability.

This document is a snapshot. It compares the code at commit `a105153` (staging)
with [`requirements-register.md`](requirements-register.md) v1.2,
[`roles-and-permissions.md`](roles-and-permissions.md) v1.0 and
[`domain-model.md`](domain-model.md) v1.0, using the decisions in
[`decision-log.md`](decision-log.md) v1.2 and the terms in
[`glossary.md`](glossary.md) v2.0. It was a read-only review: no code was
changed, built or run. Evidence is given as `path:line`, relative to the
repository root. No password, secret, token or credential value is reproduced
here; credentials are referred to by file, line and commit only.

Scope: every register row with Priority Must, Should or Could (423 rows). The
20 Won't rows (Agreed or Deferred) were not assessed as requirements; code that
implements one of them is listed in §6.

**Status values**

| Status | Meaning |
|---|---|
| Done | The code meets the requirement. |
| Done (vacuous) | A prohibition ("shall not", "never") that the code meets only because the feature it constrains does not exist yet. Re-check when the feature is built (§9). |
| Partial | Some of the requirement is built; the cell says what is missing. |
| Wrong | The code does something the requirement or a decision excludes, or builds the rejected model. It must be changed, not only extended. |
| Missing | Nothing in the code implements it. |
| Not code | An organisational, legal, editorial or operations duty; checked for evidence in the repository only. |

## 1. Summary

| Area | Rows | Done | Partial | Wrong | Missing | Not code |
|---|---|---|---|---|---|---|
| ACC | 37 | 2 (1 vacuous) | 10 | 8 | 17 | 0 |
| SCH | 27 | 4 | 5 | 6 | 12 | 0 |
| SUB | 33 | 1 | 7 | 7 | 18 | 0 |
| MAP | 27 | 2 (1 vacuous) | 5 | 2 | 18 | 0 |
| AQ | 25 | 1 (1 vacuous) | 3 | 9 | 12 | 0 |
| HOME | 24 | 4 (1 vacuous) | 5 | 2 | 13 | 0 |
| HBK | 23 | 2 (1 vacuous) | 4 | 5 | 12 | 0 |
| FBK | 32 | 1 | 6 | 3 | 22 | 0 |
| DASH | 22 | 0 | 2 | 3 | 17 | 0 |
| HELP | 18 | 0 | 3 | 5 | 10 | 0 |
| NOTIF | 48 | 0 | 0 | 0 | 48 | 0 |
| ADM | 51 | 0 | 4 | 5 | 42 | 0 |
| NFR | 56 | 1 | 10 | 12 | 24 | 9 |
| **Total** | **423** | **18 (5 vacuous)** | **64** | **67** | **265** | **9** |

Of the 217 Must rows: 11 Done (4 of them vacuous), 40 Partial, 52 Wrong, 109
Missing, 5 Not code.

| Other measures | Count |
|---|---|
| HTTP endpoints (§4) | 42: 15 OK · 19 too open · 1 too closed · 7 with no matrix row |
| Code entities (§5) | 12: 11 mapped to a model entity, 1 unmapped (`Apply`) |
| Domain-model entities (§5) | 48: 10 present (with large attribute gaps) · 4 only as a stray column or merged · 34 missing |
| Urgent actions (§2) | 10 (3 Critical, 6 High, 1 Medium) |
| Findings (§7) | 46 (3 Critical, 12 High, 17 Medium, 14 Low) |
| Work packages (§8) | 35 (7 P0, 11 P1, 16 P2, 1 P3) |

**Overall picture.** The code implements the earlier model that the decisions
replaced. There are three account types (student, school, admin), each with its
own table and sign-in, and one role per token. The school record is itself a
login account with a shared password, so there are no personal representative
accounts, invitations or assignments. Student profiles hold health status, sex,
birth date and phone, and a mandatory school. Progress is five numeric scores per
school (`score_1..5`), seeded with invented values on 92 real schools and graded
"bad … excellent" on the public map; a "submission" is one free-text item that an
administrator approves or rejects as a whole, so there are no solution groups,
group updates, group statuses, completion score or moderator role. Air quality
is a reading per school, entered by hand, with home-made bands and no source,
station or index. There is no notification or email system, no scheduler and no
staff tools (queues, audit log, demonstration sessions). The infrastructure
(monorepo, Railway environments, migrations, typed SDK, CI) is sound; most of
the product must be rebuilt on the new account, school and review model rather
than patched (§8).

## 2. Urgent actions (before any further deployment)

These are independent of feature work and should be done before anything else is
deployed, on staging as well as production. Severity follows §7.

**Exposure confirmed by the product owner (2026-11-27):** staging and production
are publicly reachable and were seeded from `apps/data`, and the GitHub
repository is public. U-01 to U-03 are therefore live exposures, not
hypotheses: every committed or historical credential must be treated as
disclosed and rotated (rewriting git history does not undo the disclosure),
public registration and the `/students` endpoints should be closed until fixed,
and both databases should be checked for accounts created by real people. If
real people's health or other personal data was collected or exposed, the
obligations of Decree 356/2025 (notably breach notification) must be assessed
with Vietnamese legal advice without delay.

| ID | Severity | Issue | Evidence | Rule violated | Action |
|---|---|---|---|---|---|
| U-01 | Critical | Plain-text passwords of every seeded account are committed (one shared value per file), and credentials are in git history. Gitleaks is configured to ignore the seed files. Anyone with repository access can sign in as an administrator or as any of the 92 real schools in every environment seeded from these files; school login emails are public (`GET /schools`), and a school account can publish to the handbook at once (F-14). | `apps/data/admins_data.json:6` (5 admins), `apps/data/schools_data.json:9` (92 schools, repeated per record), `apps/data/students_data.json:10` (25 students); allowlist `.gitleaks.toml:10`; seeded to staging by `package.json:27-28`. History: commits `cd9c285` and `9fd0549` (`apps/data/*_data.json`), `c07fc36` (`backend/scripts/*_data.json`, and a database password in `backend/README.md:66,106`, branch `origin/feature`). CI throwaway values inline in `.github/workflows/ci.yml:80,91,92`. | NFR-026, FR-ACC-020; `DEC-131` | (1) Rotate or disable every seeded account in every environment seeded from these files (staging; production if the seed was ever run there); rotate the database password from `c07fc36` if it was used outside local development. (2) Delete the `password` keys from the fixtures; generate test passwords at seed time from environment secrets. (3) Remove the `apps/data` allowlist from `.gitleaks.toml` and scan the full history. (4) Decide on a history purge, or record the accepted risk. (5) Move the CI values to `secrets.*` or generate them per run. |
| U-02 | Critical | Open self-registration collects health status, birth date, sex and phone (possibly of minors), with no notice, consent, email verification or age check, and issues a token at once. | `apps/backend/src/modules/auth/auth.controller.ts:41-46`; `apps/backend/src/modules/auth/auth.service.ts:128-164`; `apps/backend/src/modules/auth/dto/index.ts:33-37`; `apps/backend/src/entities/student.entity.ts:25-38`; `apps/frontend/src/components/pages/AuthPage.tsx:156-162`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36`; `apps/data/students_data.json` | NFR-001, NFR-006, NFR-007, FR-ACC-004, FR-ACC-005, FR-ACC-009, FR-DASH-021; `DEC-011`, `DEC-019`, `DEC-020`, `DEC-118`; `CON-001` | Close public registration now (test accounts only). Migration dropping the four columns; purge existing values in every environment and in the seed; remove the fields from the DTO and form. |
| U-03 | Critical | Any school-account token lists every user of every school with email, phone, birth date, sex and health status (`GET /students`, `/students/school/:id`, `/students/:id`; `limit` unbounded). | `apps/backend/src/modules/student/student.controller.ts:19-41`; `apps/backend/src/modules/student/student.service.ts:13-45` | FR-ACC-011, FR-ACC-027, FR-SCH-020, NFR-019; `DEC-011`; matrix "Other accounts — view account data" (administrator only) | Delete the `/students` routes. The administrator account search comes later (FR-ADM-022). |
| U-04 | High | Any signed-in account (a general user included) can accept or refuse any help request; a school can create a request in another school's name and already "accepted". The frontend never calls these endpoints. | `apps/backend/src/modules/help/help.controller.ts:21,26-31,40-48`; `apps/backend/src/modules/help/dto/index.ts:12,16-19`; `apps/backend/src/modules/help/help.service.ts:14-36` | FR-HELP-004, FR-HELP-008, FR-ACC-027, NFR-019 | Disable the help module until W-30, or at least: sender from the token, no `status` on create, status changes only by the target school. |
| U-05 | High | The internal school situation, unverified scores and the school login email are returned by the public school list. | `apps/backend/src/modules/school/school.service.ts:12-54`; `apps/backend/src/modules/school/dto/school-response.dto.ts:11-18` | FR-SCH-019, FR-SCH-021, FR-MAP-025; `DEC-024`, `DEC-139` | Public DTO limited to the FR-SCH-021 fields: no `situation`, no `score_*`, no login identifier. |
| U-06 | High | Other broken access control on existing endpoints: any signed-in account reads all submissions and reviews (with reviewer id); schools and admins write air-quality readings shown as "the school's"; school accounts publish handbook posts at once with a chosen date; ratings are made in another user's name. | `apps/backend/src/modules/submission/submission.controller.ts:31-48`; `apps/backend/src/modules/review/review.controller.ts:32-39`; `apps/backend/src/modules/air-quality/air-quality.controller.ts:48-65`; `apps/backend/src/modules/post/post.controller.ts:53-64`; `apps/backend/src/modules/rating/dto/index.ts:7` | FR-SUB-015, FR-SUB-027, FR-ADM-043, FR-AQ-018, FR-HBK-007, FR-HBK-020, NFR-019 | Scope submission and review reads to the own school; remove `POST /air-quality`; disable `POST /posts` until editor review exists; take the rater from the token (F-06, F-13, F-14, F-15). |
| U-07 | High | Invented data is attached to real, named schools and shown publicly: progress scores on all 92 schools, submissions, reviews, help, posts and air-quality readings; seeded posts invent Ministry regulations, grants and a certification. The only documented production bootstrap loads all of it. | `apps/data/schools_data.json:13-17` (per record); `apps/data/posts_data.json:43,187,286,385`; `apps/data/air_qualities_data.json`; `apps/backend/src/seed.ts:256-476`; production option `apps/backend/src/seed.ts:32-33,167-174`, `CONTRIBUTING.md:53` | FR-SCH-023, FR-ADM-039, FR-HBK-014, FR-HBK-015, FR-MAP-025, NFR-036; `DEC-025`, `DEC-065`; `CON-004` | Remove the fixtures tied to real schools (all groups *not reported*); remove `--allow-production`; check whether production holds seed data and purge it. |
| U-08 | High | Session tokens last 7 days, are kept in `localStorage` and copied into a JavaScript-readable cookie, are never checked against the database (no revocation), and the frontend has no CSP or HSTS. | `apps/frontend/src/lib/auth.ts:42-47`; `apps/backend/src/modules/auth/auth.module.ts:26`; `apps/backend/src/config/env.validation.ts:31`; `apps/backend/src/modules/auth/jwt.strategy.ts:15,24-39`; `apps/frontend/next.config.ts:4-9` | NFR-018, NFR-019, NFR-025, FR-ACC-013; `DEC-124` | Short-lived access token plus rotating refresh token in HttpOnly, Secure, SameSite cookies; token version checked per request; CSP and HSTS on the frontend (W-05). |
| U-09 | High | No legal pages (privacy notice, terms, data sources, about/disclaimer); footer legal links are dead and say "All rights reserved"; no demonstrator band; no independence statement; air-quality values and the map lack attributions; the OpenStreetMap tile URL breaches the tile policy; post images come from picsum and Unsplash with no licence record. | `apps/frontend/src/components/layout/Footer.tsx:15-17,28`; `apps/frontend/src/lib/routes.ts:1-11`; `apps/frontend/src/components/map/SchoolMap.tsx:23`; `apps/frontend/src/components/ui/AirQualityCard.tsx`; `apps/frontend/src/app/layout.tsx`; `apps/data/posts_data.json`; `apps/frontend/src/components/pages/FeedbackPage.tsx:67` | NFR-005, NFR-052, NFR-054, NFR-055, NFR-056, NFR-057, FR-MAP-002, FR-AQ-006; `DEC-129`, `DEC-131` | Publish the legal pages, demonstrator band and footer with real links and attributions; use the policy tile URL with a linked attribution; remove unlicensed images (W-06). |
| U-10 | Medium | The site invites search-engine indexing, so sample data could be indexed as facts about real schools. | `apps/frontend/public/robots.txt:2`; `apps/frontend/src/app/sitemap.ts:1-13`; no `robots` metadata in `apps/frontend/src/app/layout.tsx:4-7` | NFR-002; `DEC-118` | `Disallow: /`, `noindex` (meta or `X-Robots-Tag`), remove the sitemap. |

## 3. Requirements by area

Rows are in register order. "Done (vacuous)" rows are listed in §9 for re-checking.

### 3.1 ACC — Accounts, registration, sign-in, roles and access

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-ACC-001 | Must | Partial | Public routes `apps/frontend/src/lib/routes.ts:14-20`; `GET /schools` unguarded `apps/backend/src/modules/school/school.controller.ts:16-21`; `POST /feedback` public `apps/backend/src/modules/feedback/feedback.controller.ts:33-38` | M1–M3 open to visitors. M4 "feedback" is a contact-style form (name/email/subject) `apps/backend/src/entities/feedback.entity.ts:13-26`, not a feedback report (FBK). |
| FR-ACC-002 | Must | Partial | Rating needs JWT + `student` role `apps/backend/src/modules/rating/rating.controller.ts:35-42`; help needs `school` `apps/backend/src/modules/help/help.controller.ts:26-32`; dashboard gated client-side only `apps/frontend/src/app/(dashboard)/layout.tsx:13-26` | Reactions limited to the `student` role (school/admin accounts can't react). `student_id` taken from the request body. No opinions (FBK) exist. |
| FR-ACC-003 | Must | Partial | `apps/backend/src/modules/auth/auth.controller.ts:41-46`; DTO `apps/backend/src/modules/auth/dto/index.ts:28-38`; form `apps/frontend/src/components/pages/AuthPage.tsx:149-170` | No display name: requires first/last name, phone, sex, birth date, health status and school. Make it email + password + display name only. |
| FR-ACC-004 | Must | Partial | `birth_date` asked, `@IsDateString` only `apps/backend/src/modules/auth/dto/index.ts:34`; `apps/frontend/src/components/pages/AuthPage.tsx:157` | No under-16 refusal anywhere in `apps/backend/src/modules/auth/auth.service.ts:128-164`. Add the age check server-side. |
| FR-ACC-005 | Must | Wrong | Column `apps/backend/src/entities/student.entity.ts:28-29`; stored via spread `apps/backend/src/modules/auth/auth.service.ts:148-152` | Date of birth is stored. Drop the column. Store only `age_confirmed_at`. |
| FR-ACC-006 | Must | Wrong | Token issued right after insert `apps/backend/src/modules/auth/auth.service.ts:152-163`; FE stores it and redirects `apps/frontend/src/components/pages/AuthPage.tsx:95-96` | Account usable with no email confirmation. Add pending state, verification link, and block sign-in until verified. |
| FR-ACC-007 | Must | Partial | Unique per table: `apps/backend/src/entities/student.entity.ts:31`, `apps/backend/src/entities/school.entity.ts:49`, `apps/backend/src/entities/admin.entity.ts:28` | Same email can exist as student, school and admin. Matching is case-sensitive (`apps/backend/src/modules/auth/auth.service.ts:140-145`). Needs one `accounts` table with a normalised unique email, plus a test-account label. |
| FR-ACC-008 | Must | Partial | Registration always yields role `student` `apps/backend/src/modules/auth/auth.service.ts:154-163`; `packages/shared-types/src/enums.ts:78-82` | Default exists but is an account type named "Student" (a "Do not use" term). It needs to be a `general user` role that other roles add to. |
| FR-ACC-009 | Must | Wrong | `apps/backend/src/entities/student.entity.ts:19-38` (first/last name, sex, birth_date, phone, health_status); `apps/backend/src/modules/auth/dto/index.ts:29-37` | Profile holds forbidden personal and health fields. Reduce it to email, password hash, display name, age record and an optional linked school, plus the NFR technical fields. |
| FR-ACC-010 | Must | Wrong | `school_id` NOT NULL `apps/backend/src/entities/student.entity.ts:46-47`, `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36`; required `apps/backend/src/modules/auth/auth.service.ts:129-138`, `apps/frontend/src/components/pages/AuthPage.tsx:78,163` | Linked school is mandatory and cannot be changed or removed (no endpoint). Make it nullable and add set/clear endpoints and UI. |
| FR-ACC-011 | Must | Wrong | `apps/backend/src/modules/student/student.controller.ts:19-41` gives role SCHOOL list/get of any students; fields `apps/backend/src/modules/student/student.service.ts:13-24` | Representatives can read users' names, emails, phones, birth dates and health. Remove the endpoint. Only administrators should see account data. |
| FR-ACC-034 | Should | Missing | — (would belong in `apps/backend/src/modules/auth` or `account`) | No "my data" view. No display-name, password or email change. |
| FR-ACC-012 | Must | Wrong | Three logins `apps/backend/src/modules/auth/auth.controller.ts:20-39`; role tabs `apps/frontend/src/components/pages/AuthPage.tsx:120-127`; admin by username `apps/backend/src/modules/auth/auth.service.ts:87-92` | Separate portals and credentials per account type. Replace them with one email+password sign-in that loads all roles. |
| FR-ACC-013 | Must | Partial | `apps/frontend/src/lib/auth.ts:50-59`; buttons `apps/frontend/src/components/layout/DashboardSidebar.tsx:63-64`, `apps/frontend/src/components/layout/Header.tsx:69,84` | Sign-out only clears localStorage and the cookie. The JWT stays valid for 7 days (`apps/backend/src/modules/auth/auth.module.ts:26`). Needs server-side revocation (DEC-124). |
| FR-ACC-014 | Must | Missing | — | No password-reset request, token or email. |
| FR-ACC-015 | Should | Done | `@MinLength(8)` `apps/backend/src/modules/auth/dto/index.ts:32` | Min 8 enforced at registration. The DEC-122 extras (Argon2id, breached list) are in NFR scope: bcrypt cost 10 at `apps/backend/src/modules/auth/auth.service.ts:16`. |
| FR-ACC-016 | Must | Wrong | Single `role` in JWT `apps/backend/src/modules/auth/auth.service.ts:42-49`, `apps/backend/src/common/interfaces/jwt-payload.interface.ts:3-8`; exclusive tables | A school or admin account has no general-user capabilities (e.g. rating is student-only). Roles must add to the general user. |
| FR-ACC-017 | Must | Missing | `AdminType` super/normal unused `apps/backend/src/entities/admin.entity.ts:16-17` | No editor/moderator/operator/administrator roles. No grant or remove. |
| FR-ACC-018 | Should | Missing | One role per token `apps/backend/src/modules/auth/guards/roles.guard.ts:15-16` | No multi-role holding. |
| FR-ACC-019 | Should | Missing | Any admin reviews any submission `apps/backend/src/modules/review/review.controller.ts:41-56` | No moderator role and no conflict-of-interest check. |
| FR-ACC-020 | Must | Partial | Admins come only from seed JSON `apps/backend/src/seed.ts:241-251`; no public admin sign-up | First admin is not created through the UI. But it comes from committed seed data (F-01). `SEED_ADMIN_*` in `.env.example:92-93` is unused. There is no last-admin protection because role removal does not exist. |
| FR-ACC-033 | Should | Missing | — | No self-removal of staff roles, self-grant or logging. |
| FR-ACC-021 | Must | Missing | — | No invitations. Schools log in with a seeded password `apps/backend/src/modules/auth/auth.service.ts:108-126`. |
| FR-ACC-022 | Must | Missing | — | No accept-invitation flow. |
| FR-ACC-023 | Must | Done (vacuous) | Registration accepts no role field (whitelist `apps/backend/src/main.ts:36-42`, DTO `apps/backend/src/modules/auth/dto/index.ts:28-38`); no role-assignment endpoint | Holds only because no assignment path exists at all. Recheck once invitations are built. |
| FR-ACC-024 | Should | Missing | — | No invitation, so no confirmation record. |
| FR-ACC-025 | Must | Missing | — | No person-to-school assignment. The school login (`apps/backend/src/entities/school.entity.ts:43-44`) is a shared credential that any number of people can use. |
| FR-ACC-026 | Must | Missing | — | No removal of the role and no assignment history with start/end dates. |
| FR-ACC-027 | Must | Wrong | SCHOOL can list all students `apps/backend/src/modules/student/student.controller.ts:19-35`; help as any school `apps/backend/src/modules/help/help.controller.ts:26-31` + `apps/backend/src/modules/help/dto/index.ts:12`; any user can update help status `apps/backend/src/modules/help/help.controller.ts:40-48` | Representatives can see individual users and act for other schools. Scope every write to the token's school and remove user listings. |
| FR-ACC-028 | Must | Partial | Submissions keyed to school `apps/backend/src/entities/submission.entity.ts:28-33`, set from token `apps/backend/src/modules/submission/submission.controller.ts:59` | Stays with the school, but no submitting account is recorded (the school is the account). Add `submitted_by_account_id`. |
| FR-ACC-037 | Should | Missing | — | No role removal. No "submitted by the school's representative" display. |
| FR-ACC-029 | Should | Missing | — | No self-deletion. |
| FR-ACC-030 | Should | Missing | — | No suspend, delete or reinstate. |
| FR-ACC-035 | Should | Missing | — | No suspended state or message. |
| FR-ACC-031 | Should | Missing | FKs are `NO ACTION` `apps/backend/src/migrations/1776375713795-InitialSchema.ts:93-126` | No deletion or anonymisation logic. Current FKs would block a delete. |
| FR-ACC-032 | Must | Partial | Seed accounts per type `apps/data/students_data.json`, `apps/data/schools_data.json`, `apps/data/admins_data.json` | Accounts exist only for 3 types, are not labelled as test accounts, and there are no editor/moderator/operator accounts. Rep accounts are seeded on all 92 real schools, which contradicts "rep role only in a demonstration session". |
| FR-ACC-036 | Must | Missing | — | No admin creation of test accounts, no test label, no Sample marking. |

### 3.2 SCH — School records

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-SCH-001 | Must | Partial | `apps/backend/src/entities/school.entity.ts:22-53` (name, address, location, email, phone, type) | No ward/commune and no ownership type. `district` is used instead. |
| FR-SCH-002 | Must | Wrong | `packages/shared-types/src/enums.ts:5-10` includes `university`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:63` | Universities can be recorded. Restrict to primary / lower-secondary / upper-secondary. |
| FR-SCH-003 | Must | Missing | — | No ownership-type field (public/private/international). |
| FR-SCH-004 | Must | Wrong | `district` column `apps/backend/src/entities/school.entity.ts:40-41`; seed values "Unknown"/"Quận Tây Hồ" `apps/data/schools_data.json:6`; shown `apps/frontend/src/components/map/SchoolMap.tsx:30` | District recorded and shown. Replace it with a reference list of the 126 wards/communes. |
| FR-SCH-005 | Must | Done | Seed names in Vietnamese, e.g. `apps/data/schools_data.json` (names "Trường Trung học phổ thông …") | — |
| FR-SCH-006 | Should | Missing | — | No `school_code` (unique when present). |
| FR-SCH-007 | Should | Missing | — | Depends on the ownership type (FR-SCH-003). |
| FR-SCH-008 | Should | Done | Single-valued level `apps/backend/src/entities/school.entity.ts:22-23` | Holds structurally: one record carries one level. |
| FR-SCH-009 | Must | Missing | — | No participating flag or date. No deactivation. |
| FR-SCH-010 | Must | Wrong | School record holds login credentials, `password` NOT NULL `apps/backend/src/entities/school.entity.ts:43-44`, `apps/backend/src/migrations/1776375713795-InitialSchema.ts:66` | The school record is the representative's account. Separate the school from the accounts. |
| FR-SCH-011 | Must | Missing | School controller is read-only `apps/backend/src/modules/school/school.controller.ts:16-35` | No admin create/edit/deactivate/reactivate. No cascade rules. |
| FR-SCH-013 | Must | Missing | — | No proposed record changes, withdraw or review. |
| FR-SCH-014 | Must | Missing | — | No admin direct edit. |
| FR-SCH-015 | Must | Partial | Location only from seed `apps/backend/src/seed.ts:266,274-275`; no Google Geocoding in code | No representative pin placement (proposed change). Source of the seed coordinates not recorded. |
| FR-SCH-016 | Must | Missing | Only `situation varchar(255)` `apps/backend/src/entities/school.entity.ts:46-47` (all null in seed) | No six-item school situation. Replace the free-text column with a structured entity. |
| FR-SCH-017 | Must | Missing | Submission create has no precondition `apps/backend/src/modules/submission/submission.service.ts:25-28` | No "situation before first submission" rule. |
| FR-SCH-018 | Must | Missing | — | No school-situation change item or review. |
| FR-SCH-019 | Must | Wrong | `situation` selected and returned by public `GET /schools` `apps/backend/src/modules/school/school.service.ts:20,43`, `apps/backend/src/modules/school/dto/school-response.dto.ts:11` | The school situation is exposed publicly. Remove it from the public DTO. Restrict it to moderators, operators and the school's own reps. |
| FR-SCH-020 | Must | Wrong | Per-pupil `health_status` linked to school `apps/backend/src/entities/student.entity.ts:37-38,46`; readable by school role `apps/backend/src/modules/student/student.service.ts:13-31` | Individual health data per school instead of anonymous aggregates. Remove it and add an aggregate count in the situation. |
| FR-SCH-021 | Must | Partial | Public DTO `apps/backend/src/modules/school/dto/school-response.dto.ts:3-20`; popup `apps/frontend/src/components/map/SchoolMap.tsx:26-31` | Ward and ownership type missing. DTO also leaks `situation`, `score_1..5` and `created_at`. |
| FR-SCH-022 | Must | Partial | Seed emails look like generic school mailboxes; no rule in code | The school email is also the school's login identifier `apps/backend/src/modules/auth/auth.service.ts:108-113`. Decouple it from login. Note the rule in the admin form. |
| FR-SCH-023 | Must | Wrong | Random `score_1..5` for all 92 real schools `apps/data/schools_data.json:13` (+ `apps/backend/src/seed.ts:282-286`); seed submissions, reviews, help and posts tied to real school ids `apps/data/submissions_data.json:5`, `apps/backend/src/seed.ts:370-462` | Sample progress is attached to real schools and shown on the public map. Seed real schools with no progress and keep sample data off them. |
| FR-SCH-024 | Must | Done | All schools returned `apps/backend/src/modules/school/school.service.ts:56-59` and drawn `apps/frontend/src/components/map/SchoolMap.tsx:24-34` | — (must become a demonstrator-only exception once FR-SCH-009 exists). |
| FR-SCH-025 | Must | Missing | — | No demonstration session, test-rep assignment or "end and delete". |
| FR-SCH-026 | Must | Missing | — | No sample label on live-demo data. |
| FR-SCH-027 | Must | Partial | Real school names and coordinates in `apps/data/schools_data.json` | No per-record source field. 28 records have address "N/A". Unknown whether the emails are published by the schools. |
| FR-SCH-028 | Should | Done | No crawler/scraper code or dependency in repo (grep) | Seed provenance is undocumented. |

### 3.3 SUB — School progress submission and review

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-SUB-001 | Must | Wrong | "Solutions" with an importance status, linked to AQ rows (`apps/backend/src/entities/solution.entity.ts:16-32`, `apps/backend/src/entities/apply.entity.ts`); groups hard-coded as `score_1..5` (`apps/backend/src/entities/school.entity.ts:55-68`); 4 criteria in `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:12-17`, 5 in `apps/frontend/src/components/pages/MapPage.tsx:12-17` | No solution-group list (name, description, order, group-1 marker, retire/reinstate). Replace it with a `solution_groups` table seeded with the six DEC-007 groups. |
| FR-SUB-002 | Should | Missing | — | No retire semantics. |
| FR-SUB-004 | Must | Partial | `POST /submissions` (role school) `apps/backend/src/modules/submission/submission.controller.ts:50-60` | Submits one free-text blob for the school (account = school), not "one or more groups". |
| FR-SUB-005 | Must | Wrong | FE blocks submit unless required criteria are "Done" `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:46-54`; serialised into text `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:59-62`; `type` request/offer/other `packages/shared-types/src/enums.ts:31-35` | "Not yet implemented" cannot be declared for 3 groups. No structured group update (status + note), no one-per-group rule. |
| FR-SUB-006 | Must | Missing | — | No difficulty report. |
| FR-SUB-007 | Should | Missing | — | No attachments. |
| FR-SUB-008 | Must | Missing | — | No situation-change gate. |
| FR-SUB-009 | Must | Partial | Rep dashboard `apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx:35-37,50-69,126-136` | Shows only the first review (`data?.[0]`, line 57), the review date and note. No per-group state, no "changes requested", no sent date. |
| FR-SUB-010 | Could | Missing | — | No withdraw. |
| FR-SUB-011 | Must | Done | `created_at` `apps/backend/src/entities/submission.entity.ts:25-26` | Recorded but not shown to the rep (UI shows the review date). |
| FR-SUB-012 | Must | Wrong | Public numeric scores `apps/backend/src/entities/school.entity.ts:55-68` seeded with random values `apps/data/schools_data.json:13`; reviews never update them (`apps/backend/src/modules/review/review.service.ts:17-29`) | No group status. Public values not set by approvals. Derive implemented / not yet / not reported from approved group updates. |
| FR-SUB-013 | Must | Wrong | Default `0` `apps/backend/src/entities/school.entity.ts:55-68`; FE grades `apps/frontend/src/components/pages/MapPage.tsx:20-25` | A school without data shows 0 = "bad", not *not reported*. |
| FR-SUB-014 | Must | Missing | — | No last-verified status. |
| FR-SUB-015 | Must | Wrong | Any authenticated user can read all submissions `apps/backend/src/modules/submission/submission.controller.ts:31,36-48` and their reviews `apps/backend/src/modules/review/review.controller.ts:32-39` | "Not yet" notes and reviewer notes are visible to every signed-in user. Restrict them to own-school reps and moderators. Expose only approved "implemented" notes publicly. |
| FR-SUB-016 | Must | Missing | — | No completion score. `score_1..5` are not it (see §6). |
| FR-SUB-017 | Should | Missing | — | No public date of last approved update. |
| FR-SUB-018 | Should | Partial | Submissions and reviews kept (no delete endpoints) | Review PK `(submission_id, admin_id)` `apps/backend/src/entities/review.entity.ts:8-12` means a second decision by the same reviewer overwrites the first. No past group statuses. No staff history view. |
| FR-SUB-019 | Must | Missing | — | No categories or description. |
| FR-SUB-020 | Must | Missing | — | — |
| FR-SUB-021 | Should | Missing | — | No operator follow-up. |
| FR-SUB-022 | Should | Missing | — | — |
| FR-SUB-023 | Should | Missing | Placeholder invites "success stories or challenges" `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:136` | No personal-data reminder. |
| FR-SUB-024 | Must | Partial | Admin approve/reject `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:63-77,119-127`; `apps/backend/src/modules/review/review.controller.ts:41-56` | Whole submission, not per group. No "changes requested". Reason optional (`apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:121`). Reviewer is any admin, not a moderator. |
| FR-SUB-025 | Must | Wrong | `ReviewDecision` pending/accepted/rejected/other `packages/shared-types/src/enums.ts:37-42` | Missing *changes requested*. Extra *other*. Use exactly pending / approved / changes requested / rejected. |
| FR-SUB-026 | Must | Missing | — | No edit/resend. PK prevents keeping successive reviews by the same reviewer. |
| FR-SUB-027 | Must | Wrong | Seeded public scores with no approval `apps/data/schools_data.json:13`; unreviewed submissions readable `apps/backend/src/modules/submission/submission.controller.ts:36-48` | Declarations are visible before or without approval. |
| FR-SUB-028 | Must | Partial | Review exists only for submissions `apps/backend/src/entities/review.entity.ts` | No review item for school-situation or school-record changes. Review is not per group update. |
| FR-SUB-029 | Must | Partial | `admin_id` from token, `date` `apps/backend/src/modules/review/review.controller.ts:51-55` | `date` can be supplied by the client (`apps/backend/src/modules/review/dto/index.ts:25-28`), so it can be backdated. Set it server-side. |
| FR-SUB-030 | Must | Partial | Review UI `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:116` | Moderator sees only the first 200 characters of the content before approving. No attachment view. |
| FR-SUB-031 | Should | Missing | — | No internal group-1 consistency note. |
| FR-SUB-032 | Could | Missing | — | No off-platform check note. |
| FR-SUB-033 | Must | Missing | No "verified" label anywhere (FE says "Approved") | Nothing to check yet. Add the wording rule when the group status is built. |
| FR-SUB-034 | Must | Missing | — | No demonstration session flow or cleanup. |

### 3.4 MAP — School map and school page

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-MAP-001 | Must | Partial | `apps/backend/src/modules/school/school.service.ts:56-59`; `apps/frontend/src/components/map/SchoolMap.tsx:24-34` | Markers are shown for every row of `schools`. There is no participating or deactivated state to filter on. Add the state and filter the public query by it. |
| FR-MAP-002 | Must | Done | `apps/frontend/src/components/map/SchoolMap.tsx:23` | OSM tiles with "© OpenStreetMap contributors". The attribution has no link and the URL uses `{s}`. Tile URL and attribution breach NFR-052 (F-27). |
| FR-MAP-003 | Should | Missing | `apps/frontend/package.json:12-21` (no cluster library) | Add marker clustering (e.g. leaflet.markercluster). |
| FR-MAP-004 | Must | Missing | `apps/frontend/src/components/pages/MapPage.tsx` | Add the notice: "participating schools only, not complete, independent platform". |
| FR-MAP-005 | Must | Missing | — | Add the per-school label "Public information only — this school does not report on the platform". |
| FR-MAP-006 | Should | Missing | `apps/frontend/src/components/map/SchoolMap.tsx:8-12,25` (default blue Leaflet icon) | Colour markers by completion score. The score must first be computed from verified groups. |
| FR-MAP-007 | Should | Missing | — | Add a palette different from the AQ colours and a distinct "No verified group yet" marker. |
| FR-MAP-008 | Must | Missing | — | Add a legend for colours, the three group statuses, the score and "verified". |
| FR-MAP-009 | Must | Partial | `apps/frontend/src/components/pages/MapPage.tsx:59,74-78` | The list and count exist, but cards show the name only and the list is hidden below `md`. Add ward/commune, level, ownership type and score. |
| FR-MAP-010 | Should | Missing | `apps/frontend/src/components/pages/MapPage.tsx:77` (no handler) | Highlight the card and the marker in both directions. |
| FR-MAP-011 | Must | Missing | `apps/backend/src/modules/school/school.service.ts:56-58` (no ORDER BY) | Sort by name A→Z (Vietnamese collation), or by distance after a search or locate. |
| FR-MAP-012 | Must | Done (vacuous) | — | Nothing sorts by score. The rejected score-level filter is reported under MAP-015. |
| FR-MAP-013 | Must | Partial | `apps/frontend/src/components/pages/MapPage.tsx:46-48` | Search covers the name only, ignores case but not diacritics. Add address and ward/commune and fold diacritics (`unaccent` or NFD). |
| FR-MAP-014 | Could | Missing | `apps/frontend/next.config.ts:8` already allows `geolocation=(self)` | Add a browser-only "locate me". |
| FR-MAP-015 | Must | Wrong | `apps/frontend/src/components/pages/MapPage.tsx:12-25,49-52,60-72` | Filters use five fixed criteria × "bad/moyen/good/excellent", which `DEC-008` rejects. Replace them with a solution-group × group-status filter. |
| FR-MAP-016 | Should | Missing | (`apps/frontend/src/components/pages/MapPage.tsx:49-52` ANDs criteria, one value each) | Combine groups with AND and statuses within a group with OR. |
| FR-MAP-017 | Should | Missing | `apps/backend/src/entities/school.entity.ts:22-23,40-41` (`type`, `district`; no ownership or ward) | Add ownership type and ward/commune fields and filters by level, ownership and ward. |
| FR-MAP-018 | Should | Missing | — | Add a score-range filter. |
| FR-MAP-019 | Must | Missing | no `apps/frontend/src/app/(main)/schools/[id]`; no `GET /schools/:id` in `apps/backend/src/modules/school/school.controller.ts` | Add a public school page with its own URL. |
| FR-MAP-020 | Must | Missing | — | Show the FR-SCH-021 information and "x of y groups verified (z %)" or "No verified group yet". |
| FR-MAP-021 | Must | Missing | — | Show each group's status, the date of its last approved update, and its approved note and attachments. |
| FR-MAP-022 | Must | Missing | — | Show the nearest station, its distance and its latest hourly value, with source, index and time. Depends on AQ-014. |
| FR-MAP-023 | Should | Partial | `apps/frontend/src/components/map/SchoolMap.tsx:26-32` | The popup shows name, address and district. Add level, ownership, score and a page link, and drop district. |
| FR-MAP-024 | Could | Missing | — | Make a group on the school page link to the map filtered on that group. |
| FR-MAP-025 | Must | Wrong | `apps/backend/src/modules/school/school.service.ts:20,22-26,43-49`; `apps/backend/src/modules/school/dto/school-response.dto.ts:11,14-18`; `apps/data/schools_data.json:13-17` | The public API returns raw unverified `score_1..5` and the internal `situation`. The seed puts made-up scores on real schools. Expose verified data only. |
| FR-MAP-026 | Should | Missing | linked school only set at registration (`apps/frontend/src/components/pages/AuthPage.tsx:77-91`) | Add "set as my linked school" on the school page and highlight that school on the map for the user only. |
| FR-MAP-027 | Must | Partial | `apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx`; `apps/frontend/src/app/(dashboard)/dashboard/school/sidebar-items.ts:4-9` | A school dashboard has submissions and a review tracker. It lacks school-situation entry, record and map-pin proposals, and a shortcut from the school page. |

### 3.5 AQ — Air-quality data

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-AQ-001 | Must | Missing | `apps/backend/src/entities/air-quality.entity.ts` (no index field) | Add an index attribute and make VN_AQI the reference index. |
| FR-AQ-002 | Must | Missing | no AQICN client; only manual `POST /air-quality` | Add AQICN as the interim source (E19/E20/E21 in the domain model). |
| FR-AQ-003 | Must | Wrong | `apps/frontend/src/components/ui/AirQualityCard.tsx:45-51`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:78-79` | Values show as a bare "AQI". Label them "US AQI — AQICN" and never call them VN_AQI. |
| FR-AQ-004 | Must | Wrong | `apps/frontend/src/components/ui/AirQualityCard.tsx:10-26`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:79` | Uses three made-up bands (<50/<100/else). Replace with the six VN_AQI bands and the US EPA categories, taken from reference data. |
| FR-AQ-005 | Must | Done (vacuous) | — | No code averages or fuses sources. |
| FR-AQ-006 | Must | Missing | `apps/frontend/src/components/ui/AirQualityCard.tsx`; `apps/frontend/src/components/layout/Footer.tsx` | Add WAQI and originating-agency attribution wherever values are shown, and in the footer (NFR-056). |
| FR-AQ-007 | Must | Missing | (process) | No record that WAQI was notified. This blocks going online (NFR-037). |
| FR-AQ-008 | Must | Missing | no scheduler (`apps/backend/package.json`, no `@nestjs/schedule`) | Add an hourly fetch job. |
| FR-AQ-009 | Must | Wrong | `apps/backend/src/entities/air-quality.entity.ts:39-47`; levels hard-coded in `apps/frontend/src/components/ui/AirQualityCard.tsx:10-26` | Readings belong to a school, not a station. Source, index, station type and location, and averaging period are missing. Levels are in code. Remodel as Reading → Station + Source, with levels as reference data. |
| FR-AQ-010 | Should | Partial | `apps/backend/src/entities/air-quality.entity.ts:18-37` | Stores aqi, pm25, pm10, temp and humidity. O3, NO2, SO2, CO and the dominant pollutant are missing. `co2` and `wind_speed` are not source fields. |
| FR-AQ-011 | Should | Partial | `apps/frontend/src/components/ui/AirQualityCard.tsx:45-67` | Shows AQI, a wrong level, PM2.5 and PM10 (dashboards only). Add the dominant pollutant. |
| FR-AQ-012 | Must | Wrong | `apps/backend/src/entities/air-quality.entity.ts:39-40` (`@CreateDateColumn`); `apps/frontend/src/components/ui/AirQualityCard.tsx:34-36` (`toLocaleString()`) | `measured_at` is the insert time, not the source's time, and is shown in the browser's time zone. Store the source time and show it in Asia/Ho_Chi_Minh with the averaging period. |
| FR-AQ-013 | Should | Wrong | `apps/frontend/src/components/ui/AirQualityCard.tsx:32`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:71`; `apps/frontend/src/components/pages/HomePage.tsx:13` | Says "Live Air Quality" and "real-time". Change to "hourly" plus the time. |
| FR-AQ-014 | Must | Missing | — | Determine and show each school's nearest station with name, type and distance (PostGIS is already available). |
| FR-AQ-015 | Should | Missing | — | Warn when the station is more than 10 km away. |
| FR-AQ-016 | Should | Missing | — | Store the nearest station. Recompute it when stations or the school location change. |
| FR-AQ-017 | Must | Wrong | `apps/backend/src/entities/air-quality.entity.ts:42-47`; `apps/backend/src/modules/air-quality/air-quality.controller.ts:41-46` ("latest air quality for a school") | Values are presented as measured at the school. Remove the per-school readings. |
| FR-AQ-018 | Should | Wrong | `apps/backend/src/modules/air-quality/air-quality.controller.ts:48-65` | School and admin accounts can enter their own readings (register §5.7: not carried over). Remove the endpoint. |
| FR-AQ-019 | Must | Missing | — | Build the city headline (highest up-to-date station, named) and the station list. |
| FR-AQ-020 | Should | Missing | — | Grey out values older than 2 h, with no level colour or health text. |
| FR-AQ-021 | Must | Wrong | `apps/data/air_qualities_data.json` (2024 sample readings); `apps/frontend/src/components/ui/AirQualityCard.tsx:43-71` (no age check) | Sample values are seeded and shown as current. Show "No recent data" instead, and do not seed sample readings. |
| FR-AQ-022 | Should | Partial | `apps/backend/src/modules/air-quality/air-quality.service.ts:14-19` | Rows are kept, but nothing ingests hourly and `GET /air-quality` is public, not staff-only. |
| FR-AQ-025 | Should | Missing | — | Add child-focused VN_AQI advice (Ministry of Health, CV 5095), cited and labelled "Draft — not yet reviewed by experts". |
| FR-AQ-026 | Should | Wrong | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:100-108` | Advice is made up and uncited, and >100 is called "Unhealthy" (EPA: 101-150 = USG). Use the cited EPA category texts. |
| FR-AQ-027 | Must | Missing | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:100-108` (no ≥151 / ≥301 rules) | Health texts must follow CON-008: ≥151 limit outdoor activities, ≥301 suspend or adjust teaching. |

### 3.6 HOME — Public home

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-HOME-001 | Must | Done | `apps/frontend/src/app/(main)/page.tsx`; `apps/frontend/src/lib/routes.ts:14-20`; `apps/frontend/src/middleware.ts:28` | Public and needs no account. The content is wrong, see 005-010. |
| FR-HOME-002 | Must | Partial | `apps/frontend/src/components/pages/AuthPage.tsx:64`; `apps/frontend/src/app/(dashboard)/layout.tsx:19-23` | Sign-in lands on one dashboard per account type. There is no single personal dashboard linking to "My school" and staff tools by role. |
| FR-HOME-003 | Must | Partial | `apps/frontend/src/components/layout/Header.tsx:28,51` | Signed in, the "Home" item becomes "Dashboard". Only the logo still links to `/`. Keep "Home" in the nav. |
| FR-HOME-004 | Should | Done | `apps/frontend/src/components/pages/HomePage.tsx` (static, not personalised) | — |
| FR-HOME-005 | Should | Partial | `apps/frontend/src/components/pages/HomePage.tsx:22-99` (hero, mission, features, CTA) | The AQ, infographic and highlights sections are missing. Reorder to about, AQ, infographic, highlights, CTA. |
| FR-HOME-006 | Must | Partial | `apps/frontend/src/components/layout/Header.tsx:27-32` | Items are Home/Dashboard, Map, "Resources", Feedback. Rename to "Handbook", add Sign in / Join for visitors, and add My school and staff links under Dashboard. |
| FR-HOME-007 | Must | Wrong | `apps/frontend/src/components/pages/HomePage.tsx:56-65` | The "Mission" text addresses facility managers. Add the independent student team, the UNDP/UNV origin without a partnership claim, and the demonstrator label. |
| FR-HOME-008 | Should | Partial | `apps/frontend/src/components/pages/HomePage.tsx:43,96` | "Join us" goes to registration but does not say that accounts are for people aged 16+. |
| FR-HOME-009 | Should | Missing | — | Add the "Your school wants to take part?" CTA leading to the contact form. |
| FR-HOME-010 | Must | Wrong | `apps/frontend/src/components/pages/HomePage.tsx:13-14,30,40,62,71-72`; `apps/frontend/src/app/layout.tsx:6`; `apps/frontend/src/app/(main)/page.tsx:6` | The copy says "facility managers", "Live … real-time", "forums" and "Expert Network". Rewrite it for schools, pupils, parents and staff. |
| FR-HOME-011 | Must | Missing | — | Add the city AQ display (FR-AQ-019). |
| FR-HOME-012 | Should | Missing | — | Add the health text for the headline and order the list high to low. |
| FR-HOME-013 | Should | Missing | — | Add the rule that an out-of-date station is not the headline. |
| FR-HOME-014 | Should | Missing | — | Add the top banner at level 4 or worse, not shown on stale data. |
| FR-HOME-015 | Should | Missing | — | Add the station list; the home has no station map, which is correct. |
| FR-HOME-016 | Should | Missing | — | Add the infographic block with sources and a handbook link. |
| FR-HOME-017 | Must | Missing | — | Label the infographic "Draft …" and keep it consistent with CON-008. |
| FR-HOME-018 | Should | Missing | — | Add highlights of groups newly verified in the last 30 days (empty in the demonstrator). |
| FR-HOME-019 | Should | Missing | — | Add the 3 latest articles, without provider content. |
| FR-HOME-020 | Should | Missing | — | Add 3 featured feedback reports. |
| FR-HOME-021 | Must | Done (vacuous) | — | No highlights exist yet. |
| FR-HOME-022 | Must | Missing | — | Add empty-state messages. |
| FR-HOME-023 | Should | Missing | `apps/frontend/src/components/pages/HomePage.tsx:11-15,56-65` hard-coded | Make the about and infographic blocks editable in the platform; the about block is admin-only. |
| FR-HOME-024 | Could | Done | `apps/frontend/src/components/pages/HomePage.tsx` (no statistics) | — |

### 3.7 HBK — Handbook

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-HBK-001 | Must | Wrong | `packages/shared-types/src/enums.ts:22-29`; `apps/frontend/src/components/pages/ResourcesPage.tsx:7-14` | Types are case_study, best_practice, research, news, guide and other. Replace with guide, research summary, policy summary, FAQ and checklist, and add a "Success stories" list. |
| FR-HBK-002 | Should | Missing | `apps/backend/src/entities/post.entity.ts` | Add an article ↔ solution-group link and links from the school page and the map. |
| FR-HBK-003 | Must | Partial | `apps/backend/src/modules/post/post.controller.ts:46-51`; `apps/frontend/src/components/pages/ResourcesPage.tsx:69` (card, no link) | The API returns one post, but there is no article page. Groups, credit, updated date, references and label are missing. |
| FR-HBK-004 | Should | Missing | — | Add a link to the original text, Vietnamese titles with an English description, and a "translated" notice. |
| FR-HBK-005 | Should | Partial | `apps/frontend/src/components/pages/ResourcesPage.tsx:29-37`; `apps/backend/src/modules/post/post.service.ts:13-15` | Client-side text search and type filter exist, newest first. The group filter and diacritic folding are missing. |
| FR-HBK-006 | Must | Missing | `packages/shared-types/src/enums.ts:78-82` (no editor role); no update, unpublish or draft endpoints | Add editor authoring: draft, publish, unpublish, versions. |
| FR-HBK-007 | Should | Wrong | `apps/backend/src/modules/post/post.controller.ts:53-64`; `apps/backend/src/modules/post/post.service.ts:30-36` | School accounts publish at once, with no review and with a client-chosen `published_at`. Send their articles to an editor review queue. |
| FR-HBK-008 | Should | Missing | — | Let an editor publish external material, crediting the source. |
| FR-HBK-009 | Must | Wrong | `apps/frontend/src/components/pages/ResourcesPage.tsx:78` ("School ID: n") | Register §7.7 drops this. Show the school name, "Editorial team" or the source organisation. A person's name needs consent. |
| FR-HBK-010 | Should | Partial | `apps/backend/src/entities/post.entity.ts:36-41` | The post is tied to `school_id`, not to a person, but the school name is never shown and representatives are not modelled. |
| FR-HBK-011 | Must | Missing | — | Add a pre-publish personal-data check (checkbox or step for the editor). |
| FR-HBK-012 | Could | Missing | — | Let operators draft articles into the editors' queue. |
| FR-HBK-013 | Must | Missing | — | Add the health-related flag and the expert-review label, which comes back after any edit. |
| FR-HBK-014 | Must | Wrong | `apps/data/posts_data.json:2-9` ff. (`school_id` 1..n = real schools, `apps/data/schools_data.json:4`); no label field | Made-up case studies are credited to real schools. Remove them, or relabel them as "Sample" and not tied to a school. Add a label attribute. |
| FR-HBK-015 | Must | Wrong | `apps/data/posts_data.json:25,52` (AQI thresholds, no index); `:43,187,286,385` (invented Ministry rules, grants, certification) | The content breaks CON-004 and CON-008. Remove it, and state the index. |
| FR-HBK-016 | Should | Missing | — | Add success-story submission (≤120 / ≤5,000 characters, ≤5 images, ≤2 videos) through the submission workflow. |
| FR-HBK-017 | Should | Missing | — | Allow it only for groups that are *implemented (verified)*. |
| FR-HBK-018 | Should | Missing | — | Show stories on the school page and in the handbook list while the group is current and verified. |
| FR-HBK-019 | Must | Missing | — | Remove stories when a demonstration session ends. |
| FR-HBK-020 | Should | Partial | `apps/backend/src/modules/rating/rating.service.ts:20-43`; `apps/backend/src/entities/rating.entity.ts:15-19` | The backend has a 1–5 upsert and an average/count endpoint. The rater id comes from the request body (F-15), only the `student` role may rate, and there is no FE rating UI or average display. |
| FR-HBK-021 | Should | Done (vacuous) | — | No success stories, so nothing rates them. |
| FR-HBK-022 | Must | Done | no comment entity or endpoint (`apps/backend/src/entities/index.ts`) | — |
| FR-HBK-023 | Should | Missing | — | Give each article and story a URL, plus copy-link, Facebook and Zalo share as plain links (NFR-009). |

### 3.8 FBK — Feedback board

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-FBK-001 | Must | Wrong | `apps/backend/src/modules/feedback/feedback.controller.ts:33-38` (public POST); `apps/backend/src/entities/feedback.entity.ts:8-33` | The only "feedback" is a private message (name, email, subject, message, phone). There is no feedback-report entity. Build a `FeedbackReport` entity and endpoint. Restrict to test accounts in the demonstrator (DEC-118). |
| FR-FBK-002 | Must | Missing | — | No category or pollution-cause type. Add the 2 fixed categories plus the admin-managed cause types (FR-ADM-031). |
| FR-FBK-003 | Must | Partial | `apps/backend/src/entities/feedback.entity.ts:19-23` (subject, message) | Only a title and description exist (subject/message). Missing: category, ward/commune, optional school, date observed, up to 3 photos. Remove `full_name`/`phone` (`apps/backend/src/entities/feedback.entity.ts:13-14,25-26`). |
| FR-FBK-004 | Should | Wrong | `apps/backend/src/modules/feedback/dto/index.ts:10-12` (`@IsEmail` required); `apps/frontend/src/components/pages/FeedbackPage.tsx:24-25,79-80` | Email and full name are mandatory (rejected by DEC-067). Make email optional and visible to operators only. Delete it when the report closes. Add the under-16 advice. |
| FR-FBK-005 | Must | Missing | `apps/frontend/src/components/pages/FeedbackPage.tsx:76-87` | The form has no reminder about personal data or naming people. |
| FR-FBK-006 | Should | Missing | — | No photos and no moderator photo check. |
| FR-FBK-007 | Must | Partial | `apps/backend/src/modules/feedback/dto/index.ts:14-22` (free text, any language) | Text in any language is accepted, but nothing is ever shown publicly. |
| FR-FBK-008 | Must | Missing | `apps/backend/src/modules/feedback/feedback.service.ts:40-44` (only `is_read`) | No moderation states (pending / published / rejected / unpublished) and no community-standards check. No moderator role. |
| FR-FBK-009 | Must | Missing | — | No "Unverified report" or "Facts checked…" label. |
| FR-FBK-010 | Should | Missing | — | No rejection reason and no routing to the submitter. |
| FR-FBK-011 | Should | Missing | `apps/frontend/src/app/(main)/feedback/page.tsx:9-11` renders a contact form | No public board: no list, filters or statuses. |
| FR-FBK-012 | Must | Missing | — | No published reports exist yet. When they do, the public DTOs must carry no submitter or reactor data. |
| FR-FBK-033 | Must | Wrong | `apps/backend/src/modules/feedback/feedback.controller.ts:40-71` (admin GET all / unread / by id return `full_name`, `email`, `phone`) | The submitter's identity is fully visible to admins. Hide the report submitter from all staff. Allow logged break-glass access for abuse cases only. |
| FR-FBK-013 | Should | Missing | — | No per-report page and no sharing. |
| FR-FBK-014 | Must | Done | No comment entity or endpoint (all modules checked) | Keep it that way. |
| FR-FBK-015 | Must | Missing | — | No opinions (Support / Need / Innovate / "I have seen this too"). |
| FR-FBK-016 | Should | Missing | — | No public opinion counts. |
| FR-FBK-017 | Must | Missing | — | No operator role and no visibility of who chose an opinion. |
| FR-FBK-018 | Should | Missing | — | No connection requests. |
| FR-FBK-019 | Must | Missing | — | No classify, forwarded-to, internal notes or assignment. |
| FR-FBK-020 | Must | Missing | — | No follow-up status and no progress summary (text, unit, timing). |
| FR-FBK-021 | Should | Missing | — | No private replies by email or in "My reports". |
| FR-FBK-022 | Should | Missing | — | No first-reply tracking against the 7-day target. |
| FR-FBK-023 | Should | Partial | `apps/backend/src/entities/feedback.entity.ts:31-32` (`created_at`) | Only "sent" is recorded. Add published, first-replied and closed timestamps. |
| FR-FBK-024 | Should | Missing | — | No "My reports". Reports are not linked to accounts. |
| FR-FBK-025 | Could | Missing | — | No research notes on unresolved parts. |
| FR-FBK-026 | Must | Missing | — | No replies or summaries yet. Add wording rules when they are built. |
| FR-FBK-027 | Should | Partial | Public POST `apps/backend/src/modules/feedback/feedback.controller.ts:33-38`; admin queue `:40-90`; UI `apps/frontend/src/components/pages/FeedbackPage.tsx:47-49` | A private form and an admin read queue exist. Missing: the 5 message types; states new / answered / closed (only `is_read`, `apps/backend/src/entities/feedback.entity.ts:28-29`); replies; passing messages to other roles; test-account restriction. The admin sidebar "Feedback" link opens the public form (`apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:22`), so there is no admin queue UI. |
| FR-FBK-028 | Should | Partial | `apps/backend/src/modules/feedback/dto/index.ts:4-28` | Email and message are asked. Missing: type; school name and ward for "school wishing to take part"; link to the sender's account (the POST is anonymous, with no account FK). Drop the mandatory `full_name` and the `phone` field. |
| FR-FBK-029 | Must | Missing | — | No partner export or aggregation exists (nothing violates this today). |
| FR-FBK-030 | Should | Partial | Global throttle only: `apps/backend/src/app.module.ts:39-51,72` (default 100/60 s) | Add a strict per-route limit on report and contact POSTs. Flags are missing: one per account per report, flagger hidden from moderators, one moderation item per report. |
| FR-FBK-031 | Must | Missing | `apps/backend/src/seed.ts:228` (table only reset, no feedback seed in `apps/data/`) | No fictitious sample reports labelled "Sample". |

### 3.9 DASH — Personal dashboard

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-DASH-001 | Must | Partial | `apps/frontend/src/components/pages/AuthPage.tsx:64,96`; `apps/frontend/src/app/(dashboard)/layout.tsx:19-23`; `apps/frontend/src/lib/routes.ts:22-26` | Only general users land on `/dashboard/user`. School and admin logins go to role pages, and the layout forbids them the personal dashboard. Every account needs one personal dashboard. |
| FR-DASH-002 | Must | Missing | Sidebar `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:14-19` (Dashboard, Map, Resource Hub, "Settings" pointing to the dashboard itself) | No "My reports", no "My school" and no staff-tool links by role. The "Share your feedback" button has no handler (`apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:62-64`). |
| FR-DASH-003 | Should | Wrong | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:67-138` | The layout is AQ → placeholders → "Activities to Note" → profile → school → placeholders. Required order: linked school, AQ + health text, scenario, daily recommendation, notifications. |
| FR-DASH-004 | Should | Partial | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:38-45,126-129` | Only the school name is shown, as plain text (no link, and there is no school page). No solution-group statuses or completion score. |
| FR-DASH-005 | Must | Wrong | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:35,69-89`; `apps/backend/src/modules/air-quality/air-quality.service.ts:21-28` | Presents a value stored per school as "Live Air Quality" (contradicts DEC-009: nearest station, hourly, never "at the school"). No station, distance, index label, source or time rule. Own bands (<50 / <100 / else "Unhealthy", line 79). No health text (FR-AQ-025). |
| FR-DASH-006 | Should | Missing | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:49-51,88` ("No air quality data") | No city headline, general scenario or invitation to link a school. Registration forces a school anyway (`apps/backend/src/modules/auth/auth.service.ts:129-138`). |
| FR-DASH-007 | Should | Missing | No endpoint updates `students.school_id` | Add change/remove linked school (dashboard and school page). |
| FR-DASH-008 | Should | Missing | — | No editor-written general scenario and no draft label. |
| FR-DASH-009 | Should | Missing | — | No link to the school's published scenario. |
| FR-DASH-010 | Should | Missing | — | No US AQI → level-position mapping or note. |
| FR-DASH-011 | Should | Missing | Placeholder "Recommended for You" `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:130-133` | No rule-based daily recommendation and no "Sample" label. |
| FR-DASH-012 | Must | Missing | — | No recommendation exists. When it is built, never reveal school-situation items. Note: `situation` is already public via `GET /schools` (`apps/backend/src/modules/school/school.service.ts:20,43`; area SCH). |
| FR-DASH-013 | Should | Missing | — | No out-of-date check, so nothing is suppressed. |
| FR-DASH-014 | Should | Missing | Hard-coded advice `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:100-108` | No editor-managed scenario or recommendation texts and no research-team credit. |
| FR-DASH-015 | Must | Missing | — | No "for reference / not official" statement. |
| FR-DASH-016 | Should | Missing | Pseudo-banner at AQI > 100 `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:101-102` | No alert banner at ≥ 151 / ≥ 301 tied to the nearest station. |
| FR-DASH-017 | Should | Missing | — | No alert email and no opt-in or opt-out. |
| FR-DASH-018 | Should | Missing | — | No hourly check, crossing state, 06:00–18:00 window or out-of-date rule. |
| FR-DASH-019 | Should | Missing | — | No alert content (station, distance, index, value, level, time, health text). |
| FR-DASH-020 | Should | Missing | Decorative bell `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:122` | No notification list and no read/unread state. |
| FR-DASH-021 | Must | Wrong | `apps/backend/src/modules/auth/dto/index.ts:36`; `apps/backend/src/entities/student.entity.ts:37-38`; `apps/frontend/src/components/pages/AuthPage.tsx:162`; seed `apps/data/students_data.json:22` ("Asthma") | A required per-user `health_status` is collected and stored, and is served by `/students` (`apps/backend/src/modules/student/student.service.ts:13-24`). Remove the field, column and seed data (DEC-011). |
| FR-DASH-024 | Must | Missing | Seeded students linked to seeded schools only | No test general user showing AQ, health text, scenario, sample recommendation and alert. |

### 3.10 HELP — School-to-school help

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-HELP-001 | Must | Missing | (`HelpType.OFFER` `packages/shared-types/src/enums.ts:57-61` is a pairwise row, not a help offer) | Add a `HelpOffer` entity: ≤ 500 chars, on a verified group, one active per school and group. |
| FR-HELP-002 | Must | Missing | — | No moderation of offers and no display on the school page (no school page exists). |
| FR-HELP-003 | Could | Missing | — | No edit or withdraw of offers, and no re-moderation. |
| FR-HELP-004 | Must | Wrong | `apps/backend/src/modules/help/help.controller.ts:26-31`; `apps/backend/src/modules/help/dto/index.ts:12`; `apps/backend/src/modules/help/help.service.ts:14-19` | The role is checked (SCHOOL), but the sender school comes from the request body, so any school can send as another school. Take the sender from the representative's JWT (register §10.5 "Replaced"). |
| FR-HELP-005 | Must | Missing | `apps/backend/src/entities/help.entity.ts:12-39` (no group link) | A request is not tied to a solution group, a verified status or participation. No "Ask for help" UI. |
| FR-HELP-006 | Should | Partial | `apps/backend/src/modules/help/dto/index.ts:15` (`content` required) | No 1,000-char limit, no personal-data reminder, no UI. |
| FR-HELP-007 | Should | Wrong | Composite PK `apps/backend/src/entities/help.entity.ts:14-18`; `apps/backend/src/modules/help/help.service.ts:15-19` (`save` upserts) | One row per school pair, ever: a new request overwrites the old one. Needed: at most one *pending* request per target and group, and at most 5 pending in total. |
| FR-HELP-008 | Must | Wrong | `apps/backend/src/modules/help/help.controller.ts:21,40-48`; `apps/backend/src/modules/help/help.service.ts:29-36` | Any authenticated user (including general users) can set any status on any request. Restrict accept/refuse to the receiving representative. Add an optional reason and notify the requester. |
| FR-HELP-009 | Must | Missing | — | No account-email exchange on acceptance, no record of who accepted and when, no "My school" display. |
| FR-HELP-010 | Should | Wrong | `packages/shared-types/src/enums.ts:63-68` (pending / accepted / rejected / other); `apps/backend/src/modules/help/dto/index.ts:16-19` (client may set status on create) | Replace with pending / accepted / refused / escalated / closed / expired / withdrawn, with guarded transitions. Requester can withdraw (except escalated). |
| FR-HELP-011 | Should | Missing | — | No 14-day escalation to operators. No operator role. |
| FR-HELP-012 | Could | Missing | — | No 30-day expiry job. |
| FR-HELP-013 | Should | Missing | Schools are login accounts (`apps/backend/src/modules/auth/auth.service.ts:108-126`) | No representative concept, so nothing passes to a new representative. |
| FR-HELP-014 | Should | Partial | `apps/backend/src/modules/help/help.service.ts:22-27` (sent + received by school) | Listing exists in the API only. Offers are missing, no "My school" UI uses it, and access is not limited to that school. |
| FR-HELP-015 | Should | Missing | — | No notifications for new request, outcome or escalation. |
| FR-HELP-016 | Should | Wrong | `apps/backend/src/modules/help/help.controller.ts:34-38` (any JWT reads full requests of any school) | Operators should see escalated requests in full and counts only otherwise. Everyone else sees counts only or their own school. |
| FR-HELP-017 | Should | Partial | No public UI or badge; but `GET /helps/school/:id` is open to any self-registered account | Any account can enumerate which schools ask for help. Restrict the endpoint. |
| FR-HELP-018 | Must | Missing | `apps/data/help_data.json` (static pairwise rows) | No live-demonstration flow and no tagged-data deletion. |

### 3.11 NOTIF — Notifications

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-NOTIF-001 | Must | Missing | — | Build the list and email channels (Notification entity + mail service). |
| FR-NOTIF-002 | Must | Missing | — | Every event goes to the list; email only for actionable or addressed items; no digest. |
| FR-NOTIF-003 | Must | Missing | — | Three email kinds: account and security / workflow / alert. |
| FR-NOTIF-004 | Should | Missing | Sidebar "Settings" is a dead link (`apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:18`) | Settings page with 4 workflow groups and the alert opt-in. |
| FR-NOTIF-005 | Should | Missing | — | One-click unsubscribe tokens. |
| FR-NOTIF-006 | Must | Missing | — | Consent records for the alert opt-in and its withdrawal. |
| FR-NOTIF-007 | Must | Missing | — | Templates must not quote user text (visitor exception). |
| FR-NOTIF-008 | Must | Missing | — | "AirConnect Hanoi" no-reply sender on the platform domain. |
| FR-NOTIF-009 | Must | Missing | — | English templates; Vietnamese proper names kept. |
| FR-NOTIF-010 | Should | Missing | — | Sending window for alert emails (06:00–18:00). |
| FR-NOTIF-011 | Must | Missing | `apps/backend/src/modules/auth/auth.service.ts:128-164` (registration with no verification) | Verification, invitation, reset, password-changed, lock and deletion emails. |
| FR-NOTIF-012 | Should | Missing | — | Role granted/removed, suspension and reinstatement notices. |
| FR-NOTIF-013 | Could | Missing | — | Invitation accepted/expired notice to the inviting administrator. |
| FR-NOTIF-014 | Should | Missing | — | Suspended accounts receive only account and security emails. |
| FR-NOTIF-015 | Should | Missing | — | Erase notifications and settings on account deletion. |
| FR-NOTIF-016 | Must | Missing | `apps/backend/src/modules/review/review.service.ts:17-29` (no side effect) | Review outcomes go to the list, plus email for changes requested and rejected. |
| FR-NOTIF-017 | Should | Missing | — | Article review outcomes. |
| FR-NOTIF-018 | Could | Missing | — | Article unpublished or group retired notices. |
| FR-NOTIF-019 | Should | Missing | — | Route to the current representative; hand-over notice. |
| FR-NOTIF-020 | Must | Missing | `apps/backend/src/modules/help/help.service.ts:14-20` (no side effect) | New help request notice to the receiving representative. |
| FR-NOTIF-021 | Must | Missing | `apps/backend/src/modules/help/help.service.ts:29-36` | Outcome notice and account-email exchange on acceptance. |
| FR-NOTIF-022 | Could | Missing | — | Withdrawn and expired request notices. |
| FR-NOTIF-023 | Should | Missing | — | 14-day reminder. |
| FR-NOTIF-024 | Should | Missing | — | Escalation notice and operator reminder. |
| FR-NOTIF-025 | Should | Missing | — | Visitor acknowledgment, publication/rejection, replies, closing message. |
| FR-NOTIF-026 | Must | Missing | — | Visitor address used only for that report; nothing sent after the final message. |
| FR-NOTIF-027 | Should | Missing | — | Notices to submitters with an account. |
| FR-NOTIF-028 | Could | Missing | — | Status or progress-summary change notice in the list. |
| FR-NOTIF-029 | Should | Missing | — | Connection request without contact details; exchange after both agree. |
| FR-NOTIF-051 | Should | Missing | — | Agree/Decline answer flow, consent record, cancellation rules. |
| FR-NOTIF-030 | Must | Missing | — | Alert email content and attribution. |
| FR-NOTIF-031 | Should | Missing | — | At most one alert email per threshold per day. |
| FR-NOTIF-032 | Should | Missing | — | Banner hidden and no email when the level falls below the threshold. |
| FR-NOTIF-033 | Should | Missing | — | Drop alert emails that cannot go out before 18:00. |
| FR-NOTIF-034 | Should | Missing | — | Staff-item fan-out, then to the assignee only. |
| FR-NOTIF-035 | Should | Missing | — | Routing table per staff role (no such roles yet). |
| FR-NOTIF-036 | Should | Missing | — | Moderator not notified of their own school's items. |
| FR-NOTIF-037 | Could | Missing | — | One notification per item for multi-role staff. |
| FR-NOTIF-038 | Should | Missing | — | Day-5 and missed first-reply reminders. |
| FR-NOTIF-039 | Could | Missing | — | Submission-withdrawn notice to moderators. |
| FR-NOTIF-040 | Must | Missing | — | Privacy rule to enforce in templates (no other users' personal data). |
| FR-NOTIF-041 | Must | Missing | — | Never tell schools who, or how many, linked them. |
| FR-NOTIF-042 | Must | Missing | — | Restrict recipients of difficulty-report and situation notices. |
| FR-NOTIF-043 | Could | Missing | — | Notice to linked users when a school is deactivated. |
| FR-NOTIF-044 | Should | Missing | School `email` doubles as the login address (`apps/backend/src/entities/school.entity.ts:49-50`; `apps/backend/src/modules/auth/auth.service.ts:108-113`) | Separate the school's public email from account emails; never send to it. |
| FR-NOTIF-045 | Should | Missing | Fake unread dot `apps/frontend/src/components/layout/DashboardSidebar.tsx:98-101`, `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:122` | Unread count, mark all as read, item links, sign-in first for email links. |
| FR-NOTIF-046 | Must | Missing | — | Allow-list sending and the "[Demonstrator]" tag. |
| FR-NOTIF-047 | Must | Missing | — | Delete live-demonstration notifications with the session. |

### 3.12 ADM — Staff tools, administration and analytics

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| FR-ADM-001 | Must | Wrong | Separate staff sign-in: `apps/backend/src/modules/auth/auth.controller.ts:27-32`, `apps/backend/src/modules/auth/auth.service.ts:87-106`, `apps/frontend/src/components/pages/AuthPage.tsx:121,138-139`. Separate admin dashboard at `apps/frontend/src/lib/routes.ts:8,23` | Use one sign-in and one account model. Build the Staff area inside the personal dashboard, with one section per role held |
| FR-ADM-002 | Must | Partial | `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:41-56,106-137` lists 20 submissions. `apps/backend/src/modules/submission/submission.service.ts:15` sorts **newest first**. Reviewed items stay in the list | Build queues per role, oldest first, with counts, filters (type, school, overdue, mine), notification deep links, and items leaving the queue on decision |
| FR-ADM-003 | Must | Missing | No assignee field or endpoint | Add take, release and reassign, and return the item to the queue on role loss, suspension or deletion |
| FR-ADM-051 | Should | Missing | — | Acting on an item takes it; only the assignee can act on a taken item |
| FR-ADM-004 | Should | Missing | No representative link on accounts | Exclude own-school items; show each item once to multi-role staff |
| FR-ADM-005 | Should | Missing | — | Conflict-of-interest rule for editors and operators |
| FR-ADM-052 | Should | Missing | — | Admin-representative edits go to review; no handling of own-school reports |
| FR-ADM-006 | Should | Missing | Review UI shows only type, school id and content (`apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:114-116`) | Show the item next to the current verified status and the review history |
| FR-ADM-007 | Could | Missing | — | Mark items as overdue after 7 days |
| FR-ADM-008 | Must | Partial | Only approve/reject of whole submissions: `apps/backend/src/modules/review/review.controller.ts:41-56`, `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:63-77`. No effect on the map or scores | Per-group review (FR-SUB-024..032), school-record and situation changes, success stories, help offers, feedback moderation, flags, featuring |
| FR-ADM-009 | Should | Missing | No feedback reports or flags exist | One keep/unpublish decision per flagged report, with reason |
| FR-ADM-010 | Should | Missing | — | Reject with reason; no text editing |
| FR-ADM-053 | Should | Missing | — | Moderator-only unpublish, with reason, which closes the report |
| FR-ADM-011 | Must | Missing | No operator role or tools | Triage, status, replies, facts-checked, Need/Support, difficulty follow-up, escalations, featuring |
| FR-ADM-012 | Must | Missing | — | Close/reopen rules, final email, deletion of the visitor's address |
| FR-ADM-013 | Should | Missing | — | "Forwarded to" chosen from the managed unit list |
| FR-ADM-014 | Should | Missing | — | Featuring rules (max 3, oldest dropped) |
| FR-ADM-015 | Should | Wrong | `apps/backend/src/modules/feedback/feedback.controller.ts:40-90` returns full rows with **email and phone** to admins (`apps/backend/src/entities/feedback.entity.ts:16-26`). Hard delete at `:83-90`. Only an `is_read` flag (`:73-81`) | Hide the sender's address from handlers (DEC-144). Add states new/answered/closed, passing to other queues, in-platform replies emailed from no-reply. Drop phone. Remove hard delete |
| FR-ADM-016 | Should | Missing | Posts have no versions or editor role (`apps/backend/src/entities/post.entity.ts`) | Editorial tools and version history |
| FR-ADM-017 | Must | Missing | No draft label or expert-review fields | Admin-only label removal with expert name, qualification and date; label returns on any edit |
| FR-ADM-018 | Should | Missing | About text is hard-coded in `apps/frontend/src/components/pages/HomePage.tsx` | About block editable by admins |
| FR-ADM-019 | Should | Missing | No daily recommendations | Fixed rule table in code, with editable wording per key |
| FR-ADM-020 | Should | Missing | — | Unpublish keeps content; delete reserved to admins and audited |
| FR-ADM-021 | Must | Missing | No role, suspend or delete endpoints | Grant/remove staff roles; suspend, reinstate and delete accounts |
| FR-ADM-022 | Should | Missing | — | Account search by email, with name, roles, school, created and last sign-in |
| FR-ADM-023 | Should | Missing | — | Reason required; suspension reason stored; deletion category in the audit log |
| FR-ADM-024 | Must | Missing | Schools are login accounts with a shared password (`apps/backend/src/entities/school.entity.ts:43-44`, `apps/backend/src/modules/auth/auth.service.ts:108-126`). No invitations | Per-school view of representative, invitation state and confirmation of the person in charge |
| FR-ADM-025 | Should | Missing | — | Resend/revoke invitation, at most one pending invitation per school |
| FR-ADM-026 | Should | Missing | — | Confirmation method from a fixed list, with date and note |
| FR-ADM-027 | Must | Missing | `apps/backend/src/modules/school/school.controller.ts:16-35` has GET only. Schools come only from the seed | Spreadsheet template import with validation and duplicate preview; single add and edit |
| FR-ADM-028 | Must | Wrong | `apps/data/schools_data.json`: 92 schools, all `high_school`, grouped by `district`. Enum includes `university` (`apps/backend/src/migrations/1776375713795-InitialSchema.ts:63`) | Replace with every primary-to-upper-secondary school of 2–3 wards/communes (~30–60). Drop `university` |
| FR-ADM-029 | Could | Missing | — | Close a pending proposal as outdated when an admin edits directly |
| FR-ADM-030 | Could | Missing | `apps/backend/src/modules/solution/solution.controller.ts:36-50` creates "solutions" with no warning (not solution groups) | Warn that adding a group lowers completion scores |
| FR-ADM-031 | Should | Missing | Categories are code enums (`packages/shared-types/src/enums.ts`) | Admin-managed difficulty categories, cause types and units, retired rather than deleted |
| FR-ADM-032 | Should | Wrong | Admins and schools can **create** readings by hand: `apps/backend/src/modules/air-quality/air-quality.controller.ts:48-65`. No stations | Stations from the data source; admin can only hide a station. Remove the manual POST |
| FR-ADM-033 | Must | Missing | — | Demonstration sessions, with tagging of every listed entity |
| FR-ADM-034 | Must | Missing | — | "End and delete", 24-hour reminder, session log kept |
| FR-ADM-035 | Must | Missing | — | Session-scoped representative role for test accounts |
| FR-ADM-036 | Must | Missing | — | Session data visible only to chosen test accounts and staff, labelled "Live demonstration — Sample" |
| FR-ADM-037 | Should | Missing | No test-account flag | Labelled non-staff test accounts for partner reviewers |
| FR-ADM-038 | Could | Missing | — | "Sample" flag on items, with list and bulk removal |
| FR-ADM-039 | Must | Wrong | `apps/backend/src/seed.ts:256-476` attaches fictitious scores (all 92 schools have non-zero `score_1..5`), 12 submissions, 12 reviews, 50 posts, 10 helps and 93 AQ readings to the listed schools. Shown publicly on the map (`apps/frontend/src/components/pages/MapPage.tsx:12-25,49-52`) | Remove this fixture data before going online. Keep schools without scores |
| FR-ADM-040 | Should | Missing | No audit table | Audit log of every staff action, without user text or visitor emails |
| FR-ADM-041 | Should | Missing | — | Admin read-only, append-only |
| FR-ADM-042 | Should | Missing | — | Keep role and internal id when a staff account is deleted |
| FR-ADM-043 | Should | Partial | UI shows no reviewer name (`apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx:78-79,132`). The API returns `admin_id` to any signed-in user (`apps/backend/src/modules/review/review.controller.ts:32-39`) | Show "Moderator", "Editor" or "AirConnect Hanoi operators". Do not return staff ids |
| FR-ADM-044 | Should | Partial | `apps/backend/src/modules/stats/stats.service.ts:22-44` returns totals of schools, students and submissions plus review counts, for admins only (`apps/backend/src/modules/stats/stats.controller.ts:17-18`) | Build the defined figures (participation, verified shares, monthly updates, pending per role, reports, help, difficulty, AQ). Open to operators. Label "Sample" |
| FR-ADM-046 | Should | Missing | — | CSV export by month and ward, cells under 5 suppressed, export logged, no AQ figures (DEC-129) |
| FR-ADM-047 | Could | Missing | — | Workload per role; schools without an update for 6 months |
| FR-ADM-048 | Should | Missing | Only `GET /api/health` (DB and Redis ping), `apps/backend/src/modules/health/health.controller.ts:21-29` | Status page: last AQ fetch, stale stations, alert-job state, failed emails (masked) |
| FR-ADM-049 | Should | Missing | No AQ feed and no email | Notify admins when the feed has failed for more than 3 h or email failures are frequent (NFR-029) |

### 3.13 NFR — Non-functional requirements

| ID | Pri | Status | Evidence | Gap / what to change |
|---|---|---|---|---|
| NFR-001 | Must | Wrong | Anyone can register and gets a token at once: `apps/backend/src/modules/auth/auth.controller.ts:41-46`, `apps/backend/src/modules/auth/auth.service.ts:128-164`. Public contact form with no allow-list: `apps/backend/src/modules/feedback/feedback.controller.ts:33-38`. No limitation notice | Restrict registration and forms to test accounts. Check no-account forms against the email allow-list (DEC-101). Show the notice |
| NFR-002 | Should | Wrong | `apps/frontend/public/robots.txt:2` `Allow: /`. `apps/frontend/src/app/sitemap.ts:1-13` advertises the pages. No `robots` metadata in `apps/frontend/src/app/layout.tsx:4-7` | `Disallow: /`, `noindex` meta or `X-Robots-Tag`, remove the sitemap |
| NFR-004 | Must | Not code | Organisational and legal fact | State it in the privacy notice (needs NFR-057 page) |
| NFR-005 | Must | Not code | Notice wording is a document | Page missing (see NFR-057). Footer "Privacy Policy" is a dead `<span>` (`apps/frontend/src/components/layout/Footer.tsx:15`) |
| NFR-006 | Must | Missing | No consent entity. Registration form has no privacy checkbox (`apps/frontend/src/components/pages/AuthPage.tsx:35-36,150-165`) | Consent records with date, wording/version and channel |
| NFR-007 | Must | Wrong | `apps/backend/src/entities/student.entity.ts:25-38` (sex, birth_date, phone, health_status). `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36`. `apps/backend/src/modules/auth/dto/index.ts:33-36`. `apps/frontend/src/components/pages/AuthPage.tsx:35-36,156-162`. `apps/data/students_data.json` (25 rows). Exposed by `apps/backend/src/modules/student/student.service.ts:13-24`. Also `apps/backend/src/entities/admin.entity.ts:25-26` and `apps/backend/src/entities/feedback.entity.ts:25-26` (phone) | New migration dropping the columns. Remove them from the DTO, form, seed and the students endpoint |
| NFR-008 | Must | Missing | No upload pipeline. `post.image` is a free URL string (`apps/backend/src/modules/post/dto/index.ts:27-30`) | Strip EXIF and GPS from every uploaded image (with NFR-023) |
| NFR-009 | Should | Wrong | Browser loads marker icons from cdnjs (`apps/frontend/src/components/map/SchoolMap.tsx:9-11`). Raw `<img>` of DB URLs (`apps/frontend/src/components/pages/ResourcesPage.tsx:71`) pointing to `picsum.photos` (all 50 rows of `apps/data/posts_data.json`). Remote image hosts allowed in `apps/frontend/next.config.ts:15-20` | Serve icons, fonts and images from the platform. Only the tile host stays third-party |
| NFR-010 | Should | Missing | — | Data-request contact type, admin-only, 15-day handling, email entry by an admin |
| NFR-011 | Should | Not code | Procedure document | Write the one-page breach procedure (A05, 72 h) |
| NFR-012 | Must | Missing | No scheduler or retention jobs. No token or session store. No send log | Retention jobs per the row. Masked send logs. Hashed blocked list |
| NFR-013 | Should | Missing | No daily recommendations exist | Compute on display when built |
| NFR-014 | Should | Missing | Only fictitious per-school readings (`apps/data/air_qualities_data.json`). No WAQI history | Store WAQI history for 2 years, or as WAQI allows |
| NFR-015 | Must | Missing | — | Minimal consent records kept 1 year after withdrawal or deletion; session ones deleted |
| NFR-059 | Should | Missing | No account deletion | Anonymise kept reports and opinions as "Former user" |
| NFR-060 | Should | Done | `apps/backend/src/modules/stats/stats.service.ts:22-44` counts live on each request. Nothing stored | Keep the same approach for FR-ADM-044 and the CSV export |
| NFR-017 | Must | Wrong | bcrypt cost 10: `apps/backend/src/modules/auth/auth.service.ts:16,147`, `apps/backend/src/seed.ts:59`. Only `@MinLength(8)` at registration (`apps/backend/src/modules/auth/dto/index.ts:32`). No max-64 rule, no breached-password check, no rehash | Argon2id (19 MiB, t=2, p=1), common and breached-password check, 8–64 rule, rehash at sign-in |
| NFR-018 | Must | Wrong | 7-day JWT: `apps/backend/src/modules/auth/auth.module.ts:26`, `apps/backend/src/config/env.validation.ts:31`, `.env.example:55`, `docker-compose.yml:51`. Stored in `localStorage` (`apps/frontend/src/lib/auth.ts:42`) and in a JS-set, non-HttpOnly, non-Secure cookie (`apps/frontend/src/lib/auth.ts:47`). Bearer header (`apps/backend/src/modules/auth/jwt.strategy.ts:15`, `apps/frontend/src/lib/api-client.ts:19-25`). No refresh token | 15-min access token plus rotating refresh token in HttpOnly, Secure, SameSite cookies. User 30 d with remember-me; staff 12 h with 2 h idle timeout |
| NFR-019 | Must | Partial | `RolesGuard` on some routes only; no token version (`apps/backend/src/modules/auth/jwt.strategy.ts:24-39`); missing ownership or role checks (see §4, F-03, F-04, F-06), e.g. `apps/backend/src/modules/help/help.controller.ts:40-48`, `apps/backend/src/modules/student/student.controller.ts:19-41`; frontend role gate client-side only (`apps/frontend/src/app/(dashboard)/layout.tsx:13-26`) | Per-account token version checked on every request. Ownership and permission checks on every endpoint |
| NFR-020 | Must | Missing | No verification, reset or invitation links | One-time links with 48 h / 1 h / 14 d lifetimes, invalidated by a newer one |
| NFR-021 | Should | Partial | Global 100 req/60 s (`apps/backend/src/app.module.ts:39-51,72`). Auth endpoints 5/min (`apps/backend/src/common/constants.ts:8`, `apps/backend/src/modules/auth/auth.controller.ts:16`) | Per-row limits (resends, resets, invitations, reports, contact). 15-min lock after 10 failures, with email. Honeypot fields |
| NFR-023 | Should | Missing | No uploads | Type and size limits, re-encoding, private storage outside the container until approved |
| NFR-024 | Should | Missing | No CSV export | On-demand generation with formula-injection escaping |
| NFR-025 | Must | Partial | `helmet()` and whitelisting `ValidationPipe` on the API (`apps/backend/src/main.ts:16,36-42`); **no CSP, no HSTS** on the frontend (`apps/frontend/next.config.ts:4-9`); unbounded `limit`/`skip`/`radius` query params (F-19); no `@MaxLength` in any DTO; HTTPS left to Railway | Add CSP and HSTS on Next. Validate query params with bounds. Add length limits. Force HTTPS |
| NFR-026 | Must | Wrong | Plain-text passwords, one shared value per file: `apps/data/admins_data.json:6` (5 admins), `apps/data/schools_data.json:9` (92), `apps/data/students_data.json:10` (25). Hidden from scanning by `.gitleaks.toml:6-11`. Present in history (U-01). No one-time first-admin flow. `SEED_ADMIN_*` (`.env.example:92-93`) is unused by `apps/backend/src/seed.ts` | Remove passwords from the seed, rotate in every environment, drop the gitleaks allowlist, add an install-time first admin with a one-time password |
| NFR-027 | Must | Missing | No email dependency or module | Transactional provider, team domain, SPF/DKIM/DMARC |
| NFR-028 | Should | Missing | — | Bounce and complaint handling, hashed blocked list |
| NFR-029 | Should | Missing | — | "Frequent" thresholds: 5 per hour or more than 10 % in 24 h |
| NFR-030 | Should | Missing | — | Footer on every email |
| NFR-031 | Must | Missing | — | Technical allow-list (configuration) blocking every non-team recipient |
| NFR-032 | Must | Partial | Railway config-as-code (`apps/backend/railway.toml`, `apps/frontend/railway.toml`). Region is not in code. Fallback domain `*.up.railway.app` (`apps/frontend/src/app/sitemap.ts:3`, `apps/frontend/public/robots.txt:5`) | Team .org/.com domain. Record the Singapore region (ADR) |
| NFR-033 | Must | Not code | Railway backups and the restore test are operations work. No evidence in the repo | Enable backups, test one restore, record it |
| NFR-034 | Should | Not code | Operations | Pre-review checklist, deploy freeze, on-call |
| NFR-035 | Should | Partial | Uptime check via `/api/health` and the Railway healthcheck (`apps/backend/railway.toml:19`). No error tracking (Sentry vars `.env.example:80-83` unused; no SDK in deps) | Add error monitoring and an external uptime monitor |
| NFR-036 | Must | Wrong | Environments separate (`apps/backend/railway.toml:28-37`, `APP_ENV` in `apps/backend/src/config/env.validation.ts`, guard at `apps/backend/src/seed.ts:167-174`). The only documented production bootstrap is `--allow-production`, which loads all fictitious fixtures (`apps/backend/src/seed.ts:32-33`, `CONTRIBUTING.md:53`) | Remove the production override. Production gets only reference data and the first-admin bootstrap |
| NFR-037 | Must | Not code | Go-live gate (operations). None of its items is done (§7.1, DEC-131 table) | Write and run the checklist |
| NFR-038 | Should | Missing | No alert job | When built, do not send missed alerts late |
| NFR-039 | Should | Missing | No `*.spec.ts`. `jest --passWithNoTests` (`apps/backend/package.json:19`). Stale e2e expects `GET /` "Hello World!" (`apps/backend/test/app.e2e-spec.ts:19-24`) and is not run. CI test step runs nothing (`.github/workflows/ci.yml:59-70`) | Tests for permissions, review states, score, thresholds and retention, run in CI |
| NFR-040 | Should | Not code | Billing setting | 20 USD ceiling, 80 % alert |
| NFR-041 | Should | Partial | `lang="en"` (`apps/frontend/src/app/layout.tsx:15`), alt text on images. Many failures under NFR-042 | Fix NFR-042, then audit at the pilot |
| NFR-042 | Must | Partial | AQ value has a text label as well as colour (`apps/frontend/src/components/ui/AirQualityCard.tsx:45-51`). Not keyboard-usable: school list items are `<div>` (`apps/frontend/src/components/pages/MapPage.tsx:77`), footer links are `<span>` (`apps/frontend/src/components/layout/Footer.tsx:15-17`), icon `<div>`s (`apps/frontend/src/components/layout/Footer.tsx:23-27`). Markers are default only | Use real links and buttons, a keyboard-usable list as the map alternative, and a contrast check |
| NFR-043 | Must | Wrong | List and filters are **hidden below md** (`apps/frontend/src/components/pages/MapPage.tsx:59` `hidden md:block`) | Keep list and filters on phones from 360 px |
| NFR-044 | Should | Partial | Leaflet loaded only on the map page (`apps/frontend/src/components/pages/MapPage.tsx:8`). Unbounded list endpoints (see NFR-025). No measurement | Bound queries. Measure CWV and API p95 at the pilot |
| NFR-045 | Must | Partial | UI is in English, but filter level "moyen" is French (`apps/frontend/src/components/pages/MapPage.tsx:22,65`). No emails or legal pages yet | Fix the labels. Write emails and legal pages in English |
| NFR-046 | Could | Missing | Strings are inline in components | One strings module |
| NFR-047 | Must | Missing | No `normalize('NFC')` anywhere. No length limits. `Inter` declared (`apps/frontend/src/app/globals.css:10`) but never loaded (no `next/font` or `@font-face`) | NFC on input, character-based limits, self-hosted font with Vietnamese subset |
| NFR-048 | Should | Missing | `apps/frontend/src/components/pages/MapPage.tsx:47` uses plain `toLowerCase().includes`. No `vi` collation | Diacritic-insensitive search. `Intl.Collator('vi')` sort |
| NFR-049 | Should | Wrong | `apps/frontend/src/components/pages/ResourcesPage.tsx:78` uses `'en-US'` (month-first). `apps/frontend/src/components/ui/AirQualityCard.tsx:35` and `apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx:132` use the browser locale and time zone | dd/mm/yyyy, 24 h, `timeZone: 'Asia/Ho_Chi_Minh'` |
| NFR-050 | Should | Not code | Editorial | Plain-language review before partner reviews |
| NFR-052 | Must | Wrong | `apps/frontend/src/components/map/SchoolMap.tsx:23`: `https://{s}.tile.openstreetmap.org/...` and an unlinked attribution | `https://tile.openstreetmap.org/{z}/{x}/{y}.png` with a linked "© OpenStreetMap contributors" |
| NFR-053 | Must | Not code | WAQI notification is an email or letter. No WAQI integration in the code | Send it. Keep AQ figures out of CSV until WAQI answers |
| NFR-054 | Should | Wrong | 50 post images from `picsum.photos` with no licence or credit (`apps/data/posts_data.json`, `apps/frontend/src/components/pages/ResourcesPage.tsx:71`). Uncredited Unsplash image (`apps/frontend/src/components/pages/FeedbackPage.tsx:67`). No licence or credit field (`apps/backend/src/entities/post.entity.ts:27-28`) | Record licence or permission and credit for each image, or remove the images |
| NFR-055 | Must | Missing | No band in `apps/frontend/src/app/layout.tsx` or `apps/frontend/src/components/layout/DefaultLayout.tsx` | Band "Demonstrator — sample content, forms limited to test accounts" on every page |
| NFR-056 | Must | Partial | A footer exists (`apps/frontend/src/components/layout/Footer.tsx`), but its legal and contact items are dead `<span>`s (`:15-17`). No "Independent platform — not an official portal", no map or AQ attribution. Shows "All rights reserved" (`:28`) | Real links, independence statement, attributions |
| NFR-057 | Must | Missing | No legal pages (routes: `apps/frontend/src/lib/routes.ts:1-11`) | Privacy notice, terms, community standards, data sources, about/disclaimer, accessibility statement |
| NFR-058 | Should | Missing | No OG metadata label, no CSV, no email | Demonstrator label in link previews, CSV and emails |

## 4. API permissions

Compared with [`roles-and-permissions.md`](roles-and-permissions.md) v1.0. All
routes have the global prefix `/api` (`apps/backend/src/main.ts:33`).

**How access control works today**

- **Authentication.** `JwtAuthGuard` (`apps/backend/src/modules/auth/guards/jwt-auth.guard.ts:5`) uses passport-jwt. `JwtStrategy.validate` (`apps/backend/src/modules/auth/jwt.strategy.ts:24-39`) only checks the signature and `sub` and returns the claims; it never reads the database, so there is no token version, account state or existence check. Tokens last 7 days.
- **Authorization.** `RolesGuard` (`apps/backend/src/modules/auth/guards/roles.guard.ts:9-17`) compares the token's single `role` with `@Roles(...)`. There is no global auth guard (the only `APP_GUARD` is the throttler, `apps/backend/src/app.module.ts:72`), so every new route is public unless it is decorated.
- **Roles.** `UserRole = {student, admin, school}` (`packages/shared-types/src/enums.ts:78-82`), one per token. `AdminType = {super, normal}` (`packages/shared-types/src/enums.ts:12-15`) is stored but never read. Mapping used below: student ≈ general user; school ≈ school representative (a shared account); admin ≈ administrator. Editor, moderator and operator do not exist.
- **Ownership.** Only four handlers take the school or reviewer id from the token (`POST /submissions`, `POST /posts`, `POST /air-quality` for schools, `POST /reviews`). No read or update handler checks ownership.
- **Mass assignment.** The global `ValidationPipe({whitelist, forbidNonWhitelisted})` (`apps/backend/src/main.ts:36-42`) rejects undeclared fields, but several declared fields should be server-controlled: `CreateHelpDto.from_school_id` and `.status` (`apps/backend/src/modules/help/dto/index.ts:12-19`), `CreateRatingDto.student_id` (`apps/backend/src/modules/rating/dto/index.ts:7`), `CreateReviewDto.date` (`apps/backend/src/modules/review/dto/index.ts:25-28`), `CreatePostDto.published_at` (`apps/backend/src/modules/post/dto/index.ts:41-44`), `CreateAirQualityDto.school_id` for admins (`apps/backend/src/modules/air-quality/dto/index.ts:39-41`). `Help` and `Review` are saved with `repo.save()` on a composite key, so a second request or review silently overwrites the first. No DTO accepts a role, so self-registration cannot escalate privileges.
- **Password hashes** are `select: false` and never returned. **Rate limits**: 100 requests per 60 s globally (`apps/backend/src/app.module.ts:45-46`), 5 per minute on `/auth/*` (`apps/backend/src/common/constants.ts:8`); no per-form limits and no account lockout.

### 4.1 Endpoint inventory

Auth legend: `public` = no guard · `JWT` = any signed-in token of any type · `JWT+R(x)` = `JwtAuthGuard` + `RolesGuard` with `@Roles(x)`.

| # | Endpoint | Auth in code | Returns | Matrix: who may | Status | Evidence | Fix |
|---|---|---|---|---|---|---|---|
| 1 | `POST /api/auth/login/student` | public, 5/min | token and own profile | ACC sign-in: visitor (not if suspended) | OK — structural gap | `apps/backend/src/modules/auth/auth.controller.ts:20-25`, `apps/backend/src/modules/auth/auth.service.ts:66-85` | One `POST /auth/login` against Account; refuse suspended or unverified accounts; lockout (NFR-021) |
| 2 | `POST /api/auth/login/admin` | public, 5/min | token, username | same | OK — structural gap | `apps/backend/src/modules/auth/auth.controller.ts:27-32`, `apps/backend/src/modules/auth/auth.service.ts:87-106` | Same; staff are ordinary accounts with role grants (`DEC-010`) |
| 3 | `POST /api/auth/login/school` | public, 5/min | token for a shared school account | none (school account rejected, `DEC-010`) | No matrix row | `apps/backend/src/modules/auth/auth.controller.ts:34-39`, `apps/backend/src/modules/auth/auth.service.ts:108-126` | Remove; representative = assignment on a personal account (E03) |
| 4 | `POST /api/auth/register/student` | public, 5/min | token, own profile | ACC register: visitor (16+, email confirmed, test accounts only in the demonstrator) | OK — data violations | `apps/backend/src/modules/auth/auth.controller.ts:41-46`, `apps/backend/src/modules/auth/auth.service.ts:128-164`, `apps/backend/src/modules/auth/dto/index.ts:28-38` | Email, password, display name, age confirmation, optional school; verification; allow-list |
| 5 | `GET /api/schools` | public | incl. email, phone, `situation`, `score_1..5`, `created_at` | SCH public information: everyone, FR-SCH-021 fields only | Too open | `apps/backend/src/modules/school/school.service.ts:12-54`, `apps/backend/src/modules/school/dto/school-response.dto.ts:11-18` | Drop `situation`; replace scores with the derived score; school email as contact only |
| 6 | `GET /api/schools/nearby` | public, `radius` unbounded | as #5 | same | Too open | `apps/backend/src/modules/school/school.controller.ts:23-35`, `apps/backend/src/modules/school/school.service.ts:61-69` | As #5; validate `radius` |
| 7 | `GET /api/students` | JWT+R(school, admin) | all users with phone, birth date, sex, health status; `limit` unbounded | ACC other accounts: administrator only, minimal fields | Too open | `apps/backend/src/modules/student/student.controller.ts:19-29`, `apps/backend/src/modules/student/student.service.ts:13-24,40-45` | Remove for schools; admin search returns minimal fields only |
| 8 | `GET /api/students/school/:schoolId` | JWT+R(school, admin) | as #7, any school | administrator only | Too open (IDOR) | `apps/backend/src/modules/student/student.controller.ts:31-35`, `apps/backend/src/modules/student/student.service.ts:26-31` | Remove (FR-ADM-022 replaces it) |
| 9 | `GET /api/students/:id` | JWT+R(school, admin) | as #7, any id | administrator only | Too open (IDOR) | `apps/backend/src/modules/student/student.controller.ts:37-41`, `apps/backend/src/modules/student/student.service.ts:33-38` | Remove |
| 10 | `GET /api/air-quality` | public, `limit` unbounded | full reading history | AQ history: editor, moderator, operator, administrator | Too open | `apps/backend/src/modules/air-quality/air-quality.controller.ts:34-39`, `apps/backend/src/modules/air-quality/air-quality.service.ts:14-19` | Public = latest per station; history behind a staff guard (FR-AQ-022, `DEC-141`) |
| 11 | `GET /api/air-quality/school/:schoolId` | public | latest reading "of the school" | AQ latest, nearest station: everyone | OK — wrong model | `apps/backend/src/modules/air-quality/air-quality.controller.ts:41-46` | Serve the nearest station's reading with source, index, station type |
| 12 | `POST /api/air-quality` | JWT+R(school, admin) | created reading | none (readings come from the source only) | No matrix row | `apps/backend/src/modules/air-quality/air-quality.controller.ts:48-65`, `apps/backend/src/modules/air-quality/dto/index.ts:39-41` | Remove; ingestion job (E19–E21) |
| 13 | `GET /api/posts` | public | all posts, no state filter | HBK article read: everyone (published only) | OK | `apps/backend/src/modules/post/post.controller.ts:32-37`, `apps/backend/src/modules/post/post.service.ts:13-15` | Filter on editorial state once it exists |
| 14 | `GET /api/posts/school/:schoolId` | public | posts of one school | same | OK | `apps/backend/src/modules/post/post.controller.ts:39-44` | Same filter |
| 15 | `GET /api/posts/:id` | public | one post | same | OK | `apps/backend/src/modules/post/post.controller.ts:46-51` | Same filter |
| 16 | `POST /api/posts` | JWT+R(school); `published_at` from body | post published at once | Rep: submit for editor review; Editor: write and publish | Too open (and too closed for editors) | `apps/backend/src/modules/post/post.controller.ts:53-64`, `apps/backend/src/modules/post/dto/index.ts:37-44`, `apps/backend/src/modules/post/post.service.ts:30-36` | Rep submission enters the editors' queue; only editors publish; server sets `published_at` |
| 17 | `GET /api/submissions` | JWT | all submissions of all schools | SUB submission view: rep own, moderator | Too open | `apps/backend/src/modules/submission/submission.controller.ts:31-41`, `apps/backend/src/modules/submission/submission.service.ts:14-16` | Moderator queue route; "My school" route scoped by assignment |
| 18 | `GET /api/submissions/school/:schoolId` | JWT | any school's submissions | same | Too open (IDOR) | `apps/backend/src/modules/submission/submission.controller.ts:43-48` | School from the assignment, not the path |
| 19 | `POST /api/submissions` | JWT+R(school) | created submission | SUB send: rep own | OK — prerequisites missing | `apps/backend/src/modules/submission/submission.controller.ts:50-60` | Situation gate (FR-SUB-008); per-group updates (E14) |
| 20 | `GET /api/reviews/submission/:submissionId` | JWT | decision, note, date, reviewer id | SUB review history: rep own (reviewer as "Moderator"), moderator, administrator read-only | Too open | `apps/backend/src/modules/review/review.controller.ts:32-39`, `apps/backend/src/modules/review/review.service.ts:13-15` | Scope by role and school; mask the reviewer (FR-ADM-043) |
| 21 | `POST /api/reviews` | JWT+R(admin); `date` from body | created or overwritten review | SUB review each group: moderator only (`DEC-136`) | Too open (and too closed for moderators) | `apps/backend/src/modules/review/review.controller.ts:41-56`, `apps/backend/src/modules/review/dto/index.ts:25-28`, `apps/backend/src/modules/review/review.service.ts:17-29` | Moderator grant; conflict-of-interest check; server `reviewed_at`; append-only |
| 22 | `POST /api/feedback` | public, global throttle | created row echoed back | FBK contact form: visitor, general user | OK — data and limits wrong | `apps/backend/src/modules/feedback/feedback.controller.ts:33-38`, `apps/backend/src/modules/feedback/dto/index.ts:4-28` | Drop name and phone; request type; 3/h/IP + honeypot; allow-list; no echo |
| 23 | `GET /api/feedback` | JWT+R(admin) | name, email, phone, subject, message | FBK contact handle: admin sees text; sender email visible to nobody | Too open (fields) | `apps/backend/src/modules/feedback/feedback.controller.ts:40-51`, `apps/backend/src/modules/feedback/feedback.service.ts:19-25` | Omit email and phone; system sends replies (`DEC-144`) |
| 24 | `GET /api/feedback/unread` | JWT+R(admin) | as #23 | same | Too open (fields) | `apps/backend/src/modules/feedback/feedback.controller.ts:53-61` | As #23 |
| 25 | `GET /api/feedback/:id` | JWT+R(admin) | as #23 | same | Too open (fields) | `apps/backend/src/modules/feedback/feedback.controller.ts:63-71` | As #23 |
| 26 | `PATCH /api/feedback/:id/read` | JWT+R(admin) | updated row incl. email, phone | FBK contact states: administrator | OK — field leak | `apps/backend/src/modules/feedback/feedback.controller.ts:73-81` | States new / answered / closed; strip the email |
| 27 | `DELETE /api/feedback/:id` | JWT+R(admin) | hard delete | none | No matrix row | `apps/backend/src/modules/feedback/feedback.controller.ts:83-90`, `apps/backend/src/modules/feedback/feedback.service.ts:46-49` | Remove, or limit to data-request erasure (NFR-010) |
| 28 | `GET /api/stats` | JWT+R(admin) | counts of schools, students, submissions, reviews | ADM analytics: operator, administrator | Too closed | `apps/backend/src/modules/stats/stats.controller.ts:17-28`, `apps/backend/src/modules/stats/stats.service.ts:22-44` | Allow operators; FR-ADM-044 figures computed on display |
| 29 | `POST /api/helps` | JWT+R(school); sender, target, status from body | created or overwritten help | HELP send / offer: rep own | Too open | `apps/backend/src/modules/help/help.controller.ts:26-31`, `apps/backend/src/modules/help/dto/index.ts:11-20`, `apps/backend/src/modules/help/help.service.ts:14-19` | Requester from assignment; no `status`; refuse own school; group and limits |
| 30 | `GET /api/helps/school/:schoolId` | JWT | every help to or from any school | HELP view: rep own; operator escalated only | Too open (IDOR) | `apps/backend/src/modules/help/help.controller.ts:34-37`, `apps/backend/src/modules/help/help.service.ts:22-27` | Scope to the caller's school; separate operator route |
| 31 | `PATCH /api/helps/:fromId/:toId/status` | JWT, no role, no ownership | updated help | HELP accept/refuse: target rep; withdraw: requester rep | Too open | `apps/backend/src/modules/help/help.controller.ts:40-48`, `apps/backend/src/modules/help/help.service.ts:29-36` | Target rep only; state machine (domain model §4.19) |
| 32 | `GET /api/solutions` | public | type, content, note, status | SUB solution-group list: everyone | OK | `apps/backend/src/modules/solution/solution.controller.ts:24-28` | — |
| 33 | `GET /api/solutions/:id` | public | one solution | same | OK | `apps/backend/src/modules/solution/solution.controller.ts:30-34` | — |
| 34 | `POST /api/solutions` | JWT+R(admin) | created solution | SUB solution groups manage: administrator | OK | `apps/backend/src/modules/solution/solution.controller.ts:36-43` | Align fields with E12 |
| 35 | `PATCH /api/solutions/:id` | JWT+R(admin) | updated solution | same | OK | `apps/backend/src/modules/solution/solution.controller.ts:45-55` | Same; retiring withdraws pending items |
| 36 | `GET /api/ratings/post/:postId` | public | individual ratings with `student_id` | E25: individual ratings never shown | Too open | `apps/backend/src/modules/rating/rating.controller.ts:23-27`, `apps/backend/src/modules/rating/rating.service.ts:13-18` | Remove; keep average and count |
| 37 | `GET /api/ratings/post/:postId/average` | public | average and count | HBK rate (shown average): everyone | OK | `apps/backend/src/modules/rating/rating.controller.ts:29-33`, `apps/backend/src/modules/rating/rating.service.ts:32-43` | — |
| 38 | `POST /api/ratings` | JWT+R(student); `student_id` from body | created or updated rating | HBK rate: general user and every role | Too open (and too closed for other roles) | `apps/backend/src/modules/rating/rating.controller.ts:35-42`, `apps/backend/src/modules/rating/dto/index.ts:5-9`, `apps/backend/src/modules/rating/rating.service.ts:20-30` | Account from the token; every signed-in account |
| 39 | `POST /api/applies` | JWT | solution–AQ link | none | No matrix row | `apps/backend/src/modules/apply/apply.controller.ts:17-26` | Remove with `Apply` |
| 40 | `GET /api/applies/solution/:solutionId` | JWT | links | none | No matrix row | `apps/backend/src/modules/apply/apply.controller.ts:28-32` | Remove |
| 41 | `GET /api/applies/air-quality/:aqId` | JWT | links | none | No matrix row | `apps/backend/src/modules/apply/apply.controller.ts:34-38` | Remove |
| 42 | `GET /api/health` | public, no throttle | database and Redis status | none (status page is administrator-only) | No matrix row (probe) | `apps/backend/src/modules/health/health.controller.ts:11-29` | Keep as liveness probe returning up/down only |

Not counted: `GET /api/docs` (Swagger UI), served only when `NODE_ENV !== 'production'` (`apps/backend/src/main.ts:44-56`).

**Counts:** 42 endpoints = 15 OK (#1, 2, 4, 11, 13–15, 19, 22, 26, 32–35, 37) · 19 too open (#5–10, 16–18, 20, 21, 23–25, 29–31, 36, 38) · 1 too closed (#28) · 7 with no matrix row (#3, 12, 27, 39–42). Several OK rows are OK only for *who may call* and still carry data or model gaps (#1, 2, 4, 11, 19, 22, 26); #16, 21 and 38 are too open for one role and too closed for another.

**Frontend-only protection.** `apps/frontend/src/middleware.ts:12-21` only checks that a token cookie or header is present; dashboards are routed by role in the browser (`apps/frontend/src/app/(dashboard)/layout.tsx:19-21`, `apps/frontend/src/lib/auth.ts:26-28`). APIs that only the admin or school pages call (`GET /submissions`, `GET /submissions/school/:id`, `GET /reviews/submission/:id`, `/helps…`, `/applies…`) accept any token.

### 4.2 Matrix actions with no endpoint

| Area | Missing endpoints |
|---|---|
| ACC | Email verification; password reset; password, email and display-name change; own-data view and deletion; link, change or remove a school; server-side sign-out and revocation; admin account search; staff-role grant, removal and give-up; representative invitation (send, resend, revoke, accept, state per school) and removal; suspend, reinstate and delete another account; test accounts. Nothing exists beyond the three sign-ins and the student registration. |
| SCH | Create, edit, deactivate and import schools; school-record proposals and their review; school situation complete, change, review and view. |
| SUB | Per-group updates (declared status, notes), attachments, withdraw, edit and resend, group-1 directives note, external-check note, review history with role-name masking, difficulty reports with operator follow-up, derived group status, completion score and last-approved date. |
| MAP | "My school" endpoints scoped by the representative assignment. |
| AQ | Sources, stations, nearest station, ingestion job, hiding a faulty station, staff-only history. |
| HOME | About block, infographic, expert-review label removal, featured reports in the highlights. |
| HBK | Editor write, publish and unpublish; editor review of representatives' articles; operator drafts; credited external material; guidance texts; take-down deletion; success stories (submit and review); content versions. |
| FBK | The whole feedback-report board (submit with photos, moderation, public board, opinions, Need / Support identities and connection requests, classification, status and progress summary, facts checked, private reply, close and reopen, unresolved parts, flags, abuse case, "My reports"); contact-message pass-to-queue, reply and data requests. |
| DASH | Personal dashboard data (latest AQ, scenario, daily recommendation, alert banner) and alerts. |
| HELP | Help offers and their review; request withdrawal and 14-day escalation; operator handling of escalations; email exchange on acceptance; counts for operators and administrators. |
| NOTIF | Notification list and read state, email settings, one-click unsubscribe, staff-item notifications. |
| ADM | Work queues (view, take, release, reassign), CSV export, audit log, status page, failure alerts, reference lists, sample items, demonstration sessions and their log. |
| NFR | Data requests (send and answer); server-side token-version check (NFR-019, `DEC-124`). |

## 5. Entities vs domain model

Migrations: `apps/backend/src/migrations/1776375713794-CreatePostgisExtension.ts` (PostGIS only) and `apps/backend/src/migrations/1776375713795-InitialSchema.ts`, which matches the 12 code entities. Every foreign key is `ON DELETE NO ACTION` (`apps/backend/src/migrations/1776375713795-InitialSchema.ts:93-126`), so deleting an account or a school is blocked, whereas the model removes the link and keeps the item (`DEC-159`).

### 5.1 Code entity → domain-model entity

| Code entity | Model entity | Extra fields (remove) | Missing fields | Other mismatches | Evidence |
|---|---|---|---|---|---|
| `School` (`schools`) | E07 School (also absorbs E01/E03 credentials and E10 situation) | `password` (`DEC-010`); `situation` (belongs to E10, never public); `score_1..score_5` (derived, model §5); `district` (FR-SCH-004) | ward/commune ref (E08); ownership type; official school code (unique); source note; active; participating since; nearest station and distance | `type` allows `university` and does not separate lower- from upper-secondary; `email` is unique and is the login id, whereas the model's general email never receives notifications; 5 score columns for 6 groups, graded bad … excellent in the UI (`DEC-033`) | `apps/backend/src/entities/school.entity.ts:22-68`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:66` |
| `Student` (`students`) | E01 Account (general user) | `first_name`, `last_name` (one display name); `sex`, `birth_date`, `phone`, `health_status` (`DEC-011`, `DEC-020`, NFR-007) | display name; pending new email; age-confirmation date; account state {unverified, active, suspended}; suspension reason; test-account flag; last sign-in; token version; failed sign-in count; locked until | `school_id` NOT NULL (optional in the model, FR-ACC-010); bcrypt cost 10 instead of Argon2id (NFR-017); rating FK blocks deletion | `apps/backend/src/entities/student.entity.ts:19-47`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36` |
| `Admin` (`admins`) | E01 Account + E02 Role grant | `type` {super, normal}; `username` (sign-in is by email); `phone` (`DEC-020`) | every E01 attribute; role grants {editor, moderator, operator, administrator} with granted-at | A separate staff table breaks one account per person (`DEC-010`); `Review.admin_id` ties reviews to admins, not moderators | `apps/backend/src/entities/admin.entity.ts:16-35`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:75` |
| `AirQuality` (`air_qualities`) | E21 Air-quality reading | `school_id` (readings belong to stations, `DEC-009`); `co2` (not a listed parameter); `wind_speed` (keep only if the source provides it) | station ref (E20); source ref (E19); index {VN_AQI, US AQI}; station type and location at reading time; averaging period; O3, NO2, SO2, CO; dominant pollutant | `measured_at` is the insert time, not the source time (FR-AQ-009, FR-AQ-012) | `apps/backend/src/entities/air-quality.entity.ts:18-47`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:51` |
| `Apply` (`applies`) | none | whole entity | — | Served by 3 endpoints with no matrix row | `apps/backend/src/entities/apply.entity.ts:11-29` |
| `Solution` (`solutions`) | E12 Solution group (partial) | `type` {improving_facilities, research_and_development, other}; `status` {normal, important, critical, other} (a priority, not a lifecycle) | name; display order; response-scenario flag; state {current, retired} | `content` / `note` instead of name / description; not linked to submissions, help or stories; the six groups are hard-coded as school score columns instead | `apps/backend/src/entities/solution.entity.ts:16-29` |
| `Submission` (`submissions`) | E13 Submission (+ E14 Group update merged into `content`) | `type` {request, offer, other} | submitting account; per-group updates (E14: group ref, declared status, note, directives note, external-check method and date, SG-4 review state, withdrawal cause and date); SG-1 session tag | Free text, so no per-group review (`DEC-028`); submission state not derived from group updates | `apps/backend/src/entities/submission.entity.ts:19-33`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:87` |
| `Review` (`reviews`) | E17 Review | — | reviewed item as a polymorphic ref (group update, proposal, situation change, story, offer, article); SG-1 | PK `(submission_id, admin_id)`: re-reviews overwrite (FR-SUB-018); `decision` {pending, accepted, rejected, other} vs {approved, changes requested, rejected} (*pending* is an item state); `note` optional, but a reason is required when not approved (FR-SUB-024); reviewer ref points to `admins` | `apps/backend/src/entities/review.entity.ts:8-29`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:81` |
| `Post` (`posts`) | E23 Article | `image` varchar (should be an E18 uploaded file with alt text and licence) | credit; consent note; origin; submitting account; editorial state {draft, submitted, published, unpublished}; SG-4 review state; last updated at; references; original-text link; translated flag; health-related flag; licence; SG-3 expert label; SG-2 sample; solution-group links | `type` list differs from `DEC-063`; `school_id` NOT NULL (required only for representative articles); `description` varchar(255) vs long-text summary | `apps/backend/src/entities/post.entity.ts:18-41`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:24` |
| `Rating` (`ratings`) | E25 Article rating | — | SG-1 | `rate` is a string enum `'1'..'5'` (number in the model); `student_id` should be an account ref removed on deletion (FK is NO ACTION); per-account uniqueness matches | `apps/backend/src/entities/rating.entity.ts:15-33`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:30` |
| `Help` (`helps`) | E40 Help request (+ E39 Help offer through `type`) | `type` {request, offer, other} (offers are a separate reviewable entity) | solution group; sending account; answer reason; answered at; answering account; withdrawal cause; 14-day reminder; escalated at; operator reminders; escalation outcome and closed at | PK `(from_school_id, to_school_id)`: one row per school pair ever (FR-HELP-007); `status` {pending, accepted, rejected, other} vs {pending, escalated, accepted, refused, withdrawn, expired, closed}; no own-school check; no 1,000-character limit | `apps/backend/src/entities/help.entity.ts:14-38`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:60` |
| `Feedback` (`feedbacks`) | E35 Contact message (closest; no code entity for E28 Feedback report) | `full_name`, `phone`; `subject` | request type; school name and ward (school-join requests); sender account; received-by-email flag; state {new, answered, closed}; current queue | `is_read` instead of state; the reply email is returned to handlers (`DEC-144`) | `apps/backend/src/entities/feedback.entity.ts:13-32`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:90` |

**Stored values the model says must be derived:** `School.score_1..5` (group status from the latest approved group update, and the completion score). `School.situation` is shown publicly, but the model keeps it internal and uses it only for daily recommendations. Analytics figures and the rating average are already computed on read, as required.

**Shared attribute groups missing everywhere:** SG-1 session tag, SG-2 sample label, SG-3 expert-review label and SG-4 reviewable-item fields (review state, sent at, withdrawal cause and date, submitting account).

### 5.2 Model entities with no code entity

| Group | Entities |
|---|---|
| Missing (34) | E03 School representative assignment, E04 Representative invitation, E05 Email settings, E06 Security token, E08 Ward / commune, E09 School-record proposal, E11 School-situation change, E15 Difficulty report, E16 Difficulty category, E18 Uploaded file, E19 Air-quality source, E20 Monitoring station, E22 Pollution level, E24 Content version, E26 Success story, E27 Home content block, E28 Feedback report, E29 Pollution-cause type, E30 Forwarded-to unit, E31 Private reply, E32 Opinion, E33 Connection request, E34 Flag, E36 Contact reply, E37 Guidance text, E38 Alert log entry, E41 Notification, E42 Email send log entry, E43 Blocked email address, E44 Work-queue item, E45 Audit log entry, E46 Scheduled job run, E47 Demonstration session, E48 Consent record |
| Only as a stray column or merged (4) | E02 Role grant (`admins.type`), E10 School situation (`schools.situation`), E14 Group update (`submissions.content`), E39 Help offer (`helps.type = offer`) |
| Present (10) | E01, E07, E12, E13, E17, E21, E23, E25, E35, E40 — each with the attribute gaps in §5.1 |

## 6. Code to remove or change

Code that implements something a decision or requirement excludes, or the
rejected earlier model. Each item names the work package (§8) that removes it.

| ID | Code | What it does | Excluded / changed by | WP |
|---|---|---|---|---|
| X-01 | `apps/backend/src/modules/auth/auth.controller.ts:20-46`; `apps/backend/src/modules/auth/auth.service.ts:66-126`; `LoginAdminDto` `apps/backend/src/modules/auth/dto/index.ts:18-21`; `packages/shared-types/src/enums.ts:12-15,78-82`; `apps/backend/src/entities/admin.entity.ts:16-26`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:72`; `apps/frontend/src/components/pages/AuthPage.tsx:120-127,138-139`; `apps/frontend/src/lib/auth.ts:4-15` | Three account types with three tables and three sign-ins; admin sign-in by username; admin `super`/`normal` sub-types (never read); one role per token | `DEC-010`, `DEC-015`, `DEC-102`; FR-ACC-012, FR-ACC-016, FR-ADM-001 | W-10 |
| X-02 | `apps/backend/src/entities/school.entity.ts:43-50`; `apps/backend/src/modules/auth/auth.service.ts:108-126`; `apps/backend/src/seed.ts:259` | School record is a login account with a shared password; the school email is its login id | `DEC-010`, `DEC-016`, `DEC-017`; FR-SCH-010, FR-SCH-022, FR-ACC-021, FR-ADM-024, FR-NOTIF-044 | W-10, W-13 |
| X-03 | `apps/backend/src/modules/auth/auth.service.ts:128-164` | Open self-registration that issues a token with no verification, age check or consent | `DEC-118`; NFR-001, NFR-006, NFR-020, FR-ACC-004, FR-ACC-006 | W-02, W-10 |
| X-04 | `apps/backend/src/entities/student.entity.ts:19-38,46-51`; `apps/backend/src/modules/auth/dto/index.ts:29-37`; `apps/frontend/src/components/pages/AuthPage.tsx:34-37,151-166`; `apps/data/students_data.json`; phone also on `apps/backend/src/entities/admin.entity.ts:25-26` and `apps/backend/src/entities/feedback.entity.ts:25-26` | First/last name, sex, birth date, phone, mandatory health status and mandatory school | `DEC-011`, `DEC-019`, `DEC-020`; FR-ACC-005, FR-ACC-009, FR-ACC-010, FR-DASH-021, NFR-007 | W-02 |
| X-05 | `apps/backend/src/modules/student/student.controller.ts:19-41`; `apps/backend/src/modules/student/student.service.ts:13-45` | School and admin accounts list users (all, or by school) with health data | `DEC-011`; glossary *linked school*; register §9.7 "School dashboard lists linked students — Rejected"; FR-ACC-011, FR-ACC-027, FR-NOTIF-041, NFR-019 | W-03 |
| X-06 | `apps/backend/src/modules/stats/stats.service.ts:23-27`; `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:81` | "Total Students" count of individual accounts | Glossary "Do not use: Student (account)"; `DEC-010`; FR-ADM-044 | W-32 |
| X-07 | `apps/backend/src/entities/school.entity.ts:55-68`; `apps/backend/src/modules/school/school.service.ts:22-26`; `apps/frontend/src/components/pages/MapPage.tsx:10-25,49-52,60-72` | Five fixed 0–100 "criteria" scores, graded bad / moyen / good / excellent (French "moyen") and used as public map filters | `DEC-007`, `DEC-008`, `DEC-030`, `DEC-033`, `DEC-012`; FR-SUB-012, FR-SUB-013, FR-MAP-015, NFR-045 | W-20, W-22 |
| X-08 | `packages/shared-types/src/enums.ts:9`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:63`; all-`high_school` seed | `university` school type | `DEC-005`; FR-SCH-002, FR-ADM-028 | W-12 |
| X-09 | `apps/backend/src/entities/school.entity.ts:40-41`; `apps/frontend/src/components/map/SchoolMap.tsx:30`; `apps/frontend/src/components/pages/AuthPage.tsx:165`; `apps/data/schools_data.json` (`district`, mostly "Unknown") | District attribute, shown in the popup | `CON-003`; FR-SCH-004; register §4.7 "district filter rejected" | W-12 |
| X-10 | `apps/backend/src/modules/school/school.service.ts:20,43`; `apps/backend/src/modules/school/dto/school-response.dto.ts:11` | Internal `situation` on the public school list | `DEC-024`; FR-SCH-019, FR-MAP-025 | W-03, W-19 |
| X-11 | `packages/shared-types/src/enums.ts:31-35`; `apps/data/submissions_data.json` | Submission typed request / offer / other; help requests and offers stored as admin-reviewed submissions | Glossary *submission*, *help request*, *help offer*; `DEC-028`, `DEC-083`, `DEC-084`, `DEC-088` | W-20, W-30 |
| X-12 | `packages/shared-types/src/enums.ts:37-42`; `apps/backend/src/entities/review.entity.ts:8-12`; `apps/backend/src/modules/review/dto/index.ts:25-28` | Review decision `other`, no *changes requested*; composite PK that overwrites re-reviews; client-set date | `DEC-029`; FR-SUB-018, FR-SUB-025, FR-SUB-026, FR-SUB-029 | W-15 |
| X-13 | `apps/backend/src/entities/solution.entity.ts`; `apps/backend/src/entities/apply.entity.ts`; `apps/backend/src/modules/solution/`; `apps/backend/src/modules/apply/`; `apps/data/solutions_data.json`; `apps/data/apply_data.json` | "Solutions" catalogue with importance normal / important / critical, applied to air-quality readings by any signed-in account | `DEC-007` (admin-editable solution groups), domain model E12; FR-SUB-001; no matrix row | W-03 (applies), W-12 |
| X-14 | `apps/backend/src/modules/review/review.controller.ts:41-56`; `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:63-77,119-127` | Administrators review submissions | `DEC-135`, `DEC-136` (moderators review; administrators have no implicit moderator powers); FR-SUB-024 | W-15 |
| X-15 | `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:46-54` | Groups 1–3 must be "Done" before submitting | `DEC-027`, `DEC-030`; FR-SUB-005 | W-20 |
| X-16 | `apps/frontend/src/app/(dashboard)/dashboard/school/submission/page.tsx:122-128` | Per-criterion "Pollution Level" select with US-AQI bands; questionnaire-like fields | FR-SUB-003 (Deferred), `DEC-027`; `DEC-009` | W-20 |
| X-17 | `apps/frontend/src/components/pages/HomePage.tsx:13-14,30,40,62,71-72`; `apps/frontend/src/app/layout.tsx:6`; `apps/frontend/src/components/pages/AuthPage.tsx:131`; `apps/frontend/src/components/pages/ResourcesPage.tsx:43-44` | Facility-manager audience, "forums", "Expert Network", "Knowledge Hub … central repository" | `DEC-001`, `DEC-004`; glossary "Do not use"; FR-HOME-007, FR-HOME-010; register §7.7 "cross-sector knowledge repository" rejected | W-23, W-24 |
| X-18 | `apps/backend/src/modules/air-quality/air-quality.controller.ts:41-65`; `apps/backend/src/entities/air-quality.entity.ts:42-47`; `apps/backend/src/modules/air-quality/air-quality.service.ts:21-28`; `apps/data/air_qualities_data.json` | Air-quality readings per school, entered by hand by school and admin accounts, presented as "the school's" air quality | `DEC-009`, `DEC-048`, `DEC-112`; FR-AQ-017, FR-AQ-018, FR-ADM-032 | W-03, W-17 |
| X-19 | `apps/backend/src/modules/air-quality/air-quality.controller.ts:34-39` | Public dump of the air-quality history | FR-AQ-022, FR-AQ-023 (Deferred); `DEC-046`; `CON-002` | W-03 |
| X-20 | `apps/frontend/src/components/ui/AirQualityCard.tsx:32`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:71`; `apps/frontend/src/components/pages/HomePage.tsx:13` | "Live", "real-time" wording | FR-AQ-013, FR-HOME-010; `DEC-009` | W-17 |
| X-21 | `apps/frontend/src/components/ui/AirQualityCard.tsx:10-26`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:79,100-108` | Unlabelled "AQI" with home-made bands (<50 / <100 / else "Unhealthy") and uncited health advice | `DEC-044`, `DEC-047`, `DEC-051`, `DEC-113`; `CON-008`; FR-AQ-003, FR-AQ-004, FR-AQ-025, FR-AQ-026, FR-DASH-014 | W-17, W-28 |
| X-22 | `packages/shared-types/src/enums.ts:22-29`; `apps/frontend/src/components/pages/ResourcesPage.tsx:7-14` | Post types case_study, best_practice, research, news, guide, other | `DEC-063`; FR-HBK-001 | W-24 |
| X-23 | `apps/backend/src/modules/post/post.controller.ts:53-64`; `apps/backend/src/modules/post/dto/index.ts:41-44` | School-only, unreviewed, immediate publishing with a client-chosen `published_at` | `DEC-060`, `DEC-066`; FR-HBK-006, FR-HBK-007 | W-03, W-24 |
| X-24 | `apps/frontend/src/components/pages/ResourcesPage.tsx:78` | "School ID: n" shown as the credit | Register §7.7; `DEC-060`; FR-HBK-009 | W-24 |
| X-25 | `apps/backend/src/seed.ts:241-476`; `apps/data/schools_data.json:13-17`; `apps/data/submissions_data.json`; `apps/data/posts_data.json`; `apps/data/ratings_data.json`; `apps/data/help_data.json`; `apps/data/apply_data.json`; `apps/data/air_qualities_data.json` | Invented scores, submissions, reviews, help, posts (with invented official rules), ratings, applies and readings attached to real school ids | `DEC-025`, `DEC-065`; `CON-004`; FR-SCH-023, FR-ADM-039, FR-HBK-014, FR-HBK-015, FR-AQ-021 | W-04 |
| X-26 | `apps/backend/src/seed.ts:32-33,167-174`; `CONTRIBUTING.md:53` | Production seeding override `--allow-production` that loads every fixture | NFR-036, NFR-026 | W-04 |
| X-27 | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:90-94,110-113,130-133,134-137` | Placeholder blocks "My Contributions", "Trending Topics", "Recommended for You", "My Bookmarks" | FR-DASH-022 (Won't); `DEC-081` | W-28 |
| X-28 | `apps/frontend/src/components/layout/DashboardSidebar.tsx:96-101`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:122` | Bell with a permanent "unread" dot and no data | FR-NOTIF-045 | W-11 |
| X-29 | `apps/backend/src/entities/feedback.entity.ts:13-26`; `apps/backend/src/modules/feedback/dto/index.ts:4-28`; `apps/backend/src/modules/feedback/feedback.controller.ts:40-90`; `apps/frontend/src/components/pages/FeedbackPage.tsx:24-25,47-49,79-81`; `apps/frontend/src/app/(main)/feedback/page.tsx:4-11` | "Feedback" is a private "Connect With Us" form with mandatory name and email and a phone field; admins read the sender's identity and hard-delete messages | `DEC-067`, `DEC-068`, `DEC-143`, `DEC-144`; FR-FBK-001, FR-FBK-004, FR-FBK-033, FR-ADM-015; NFR-016 (Deferred retention) | W-26, W-27 |
| X-30 | `apps/frontend/src/components/pages/FeedbackPage.tsx:91-102` | Hard-coded contact email, phone and street address shown as real | `CON-004` (no source; may look like an official office) | W-06 |
| X-31 | `apps/backend/src/entities/help.entity.ts:14-18`; `apps/backend/src/modules/help/dto/index.ts:12,16-19`; `apps/backend/src/modules/help/help.controller.ts:40-48`; `packages/shared-types/src/enums.ts:57-68`; `apps/data/help_data.json` | Pairwise help rows (requests and "offers" addressed to one school), sender and status from the client, anyone changes the status | Register §10.5 "Replaced"; `DEC-083`–`DEC-088`; FR-HELP-001, FR-HELP-004, FR-HELP-007, FR-HELP-008, FR-HELP-010 | W-03, W-30 |
| X-32 | `apps/backend/src/modules/submission/submission.service.ts:15` | Submissions listed newest first | FR-ADM-002 (oldest first) | W-16 |
| X-33 | `apps/backend/src/modules/review/review.controller.ts:32-39` | Reviews returned with `admin_id` to any signed-in account | FR-ADM-043; `DEC-141` | W-03, W-15 |
| X-34 | `apps/backend/src/config/env.validation.ts:31`; `apps/backend/src/modules/auth/auth.module.ts:26`; `.env.example:55`; `docker-compose.yml:51`; `apps/frontend/src/lib/auth.ts:42-47` | 7-day token default; token in `localStorage` and a JavaScript cookie | NFR-018; `DEC-124` | W-05 |
| X-35 | `apps/backend/src/modules/auth/auth.service.ts:16`; `apps/backend/src/seed.ts:59` | bcrypt cost 10 | NFR-017; `DEC-122` | W-10 |
| X-36 | `.gitleaks.toml:10` | Gitleaks allowlist of the seed JSON files | NFR-026; `DEC-131` | W-01 |
| X-37 | `apps/frontend/public/robots.txt:2`; `apps/frontend/src/app/sitemap.ts:1-13` | `Allow: /` and a sitemap | NFR-002; `DEC-118` | W-06 |
| X-38 | `apps/frontend/src/components/map/SchoolMap.tsx:9-11`; `apps/frontend/next.config.ts:15-20`; `apps/frontend/src/components/pages/ResourcesPage.tsx:71`; `apps/frontend/src/components/pages/FeedbackPage.tsx:67` | Marker icons from cdnjs; post images from picsum and any URL; an Unsplash image | NFR-009, NFR-054 | W-06 |
| X-39 | `apps/frontend/src/components/map/SchoolMap.tsx:23` | `{s}` tile subdomains and an unlinked attribution | NFR-052, FR-MAP-002; `DEC-129` | W-06 |
| X-40 | `apps/frontend/src/components/pages/MapPage.tsx:59` | School list and filters hidden below `md` | NFR-043; `DEC-128` | W-34 |
| X-41 | `apps/frontend/src/components/pages/ResourcesPage.tsx:78`; `apps/frontend/src/components/ui/AirQualityCard.tsx:35`; `apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx:132` | `en-US` dates and browser time zone | NFR-049, FR-AQ-012 | W-34 |
| X-42 | `apps/frontend/src/components/layout/Footer.tsx:15-17,28` | Footer "All rights reserved" with dead legal links | NFR-056, NFR-057 | W-06 |
| X-43 | `apps/backend/src/modules/rating/rating.controller.ts:23-27` | Public list of individual ratings with the rater's id | Domain model E25 ("individual ratings never shown"); FR-HBK-020 | W-03 |
| X-44 | `.env.example:80-86,92-93` | Unused `SEED_ADMIN_*`, Sentry, Logtail and `LOG_LEVEL` variables | NFR-026 (bootstrap not implemented), NFR-035. Dead configuration: mention only | W-07, W-10 |

No code was found for the other Won't or Deferred rows: testimonials (FR-HOME-025), provider content (FR-HBK-024), handbook questions (FR-HBK-026), comments, forecasts or history charts (FR-DASH-023), push / Zalo / SMS (FR-NOTIF-048), digests (FR-NOTIF-049), follows (FR-NOTIF-050), surveys (FR-FBK-032), ranking or behaviour tracking (FR-ADM-045), a public feedback summary (FR-ADM-050), two-factor authentication (NFR-022) or the official-list import (FR-SCH-012). NFR-003 and NFR-051 are not code duties; NFR-003 assumes that no real personal data is collected before the pilot, which U-02 restores.

## 7. Findings

Security, privacy, licensing and data-integrity findings, merged across areas
and sorted by severity. Where reviewers rated the same issue differently, the
higher severity is kept.

| ID | Sev | Finding | Evidence | Violates | Fix | WP |
|---|---|---|---|---|---|---|
| F-01 | Critical | Plain-text passwords for every seeded admin (5), school (92) and student (25) account are committed, one shared value per file (the admin one is 8 characters), and present in history. Gitleaks ignores the files. Any environment seeded from them can be entered as administrator or as any real school by anyone with repository access. | `apps/data/admins_data.json:6`; `apps/data/schools_data.json:9`; `apps/data/students_data.json:10`; `.gitleaks.toml:10`; `package.json:27-28`; commits `cd9c285`, `9fd0549`, `c07fc36` | NFR-026, FR-ACC-020; `DEC-131` | Remove the passwords, rotate every seeded account in every environment, drop the allowlist, one-time first-administrator bootstrap (U-01) | W-01 |
| F-02 | Critical | Open self-registration collects health status, birth date, sex and phone (possibly of minors), with no notice, consent, email verification or age check; under-16s are accepted and anyone can register with someone else's address. Seed rows hold health statuses. | `apps/backend/src/modules/auth/auth.service.ts:128-164`; `apps/backend/src/modules/auth/dto/index.ts:33-37`; `apps/backend/src/entities/student.entity.ts:25-38,46`; `apps/frontend/src/components/pages/AuthPage.tsx:156-162`; `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36`; `apps/data/students_data.json` | NFR-001, NFR-006, NFR-007, FR-ACC-004, FR-ACC-005, FR-ACC-006, FR-ACC-009, FR-DASH-021; `DEC-011`, `DEC-019`, `DEC-020`; `CON-001` | Close registration; drop the columns by migration and purge; verified email and age check without storing the date (U-02) | W-02, W-10 |
| F-03 | Critical | Any school token lists every user of every school with name, email, phone, birth date, sex and health status; `limit` is unbounded (IDOR plus health data). | `apps/backend/src/modules/student/student.controller.ts:19-41`; `apps/backend/src/modules/student/student.service.ts:13-45` | FR-ACC-011, FR-ACC-027, FR-SCH-020, FR-NOTIF-041, NFR-019; `DEC-011`, `DEC-020` | Delete the routes; administrator-only account view with minimal fields (U-03) | W-03 |
| F-04 | High | Help requests: any signed-in account (a general user included) accepts or refuses any request; `from_school_id` and `status` come from the body, so a school can act as another school and create a request already *accepted*. | `apps/backend/src/modules/help/help.controller.ts:21,26-31,40-48`; `apps/backend/src/modules/help/dto/index.ts:12,16-19`; `apps/backend/src/modules/help/help.service.ts:14-36` | FR-HELP-004, FR-HELP-008, FR-HELP-010, FR-ACC-027, NFR-019 | Sender from the token; no `status` on create; target representative only; state machine (U-04) | W-03, W-30 |
| F-05 | High | 7-day bearer token in `localStorage` and in a JavaScript-set cookie (not HttpOnly, not Secure); no CSP; no token version, so deleted, suspended or demoted accounts keep access for 7 days. One XSS gives a 7-day administrator session. | `apps/frontend/src/lib/auth.ts:39-48`; `apps/backend/src/modules/auth/auth.module.ts:26`; `apps/backend/src/config/env.validation.ts:31`; `apps/backend/src/modules/auth/jwt.strategy.ts:15,24-39`; `apps/frontend/next.config.ts:4-9` | NFR-018, NFR-019, NFR-025, FR-ACC-013; `DEC-124` | 15-minute access and rotating refresh tokens in HttpOnly cookies; token version per request; CSP and HSTS (U-08) | W-05 |
| F-06 | High | Any signed-in account reads every school's submissions (pending items, *not yet implemented* notes) and every review with the reviewer's id. | `apps/backend/src/modules/submission/submission.controller.ts:31-48`; `apps/backend/src/modules/review/review.controller.ts:32-39`; `apps/backend/src/modules/review/review.service.ts:13-15` | FR-SUB-015, FR-SUB-020, FR-SUB-027, FR-ADM-043; `DEC-139`, `DEC-141` | Own-school and moderator routes only; mask the reviewer as "Moderator" | W-03, W-15 |
| F-07 | High | Reviews are made by any administrator, with no conflict-of-interest check and a client-set date; moderators cannot review. | `apps/backend/src/modules/review/review.controller.ts:41-56`; `apps/backend/src/modules/review/dto/index.ts:25-28` | FR-SUB-024, FR-SUB-029, FR-ACC-019; `DEC-135`, `DEC-136` | Moderator grant, representative-of-school check, server-side `reviewed_at` | W-15 |
| F-08 | High | The public school list returns the internal school situation, unverified scores and the school account's login email (so every school username is public; only 5/min/IP and no lockout protect it). | `apps/backend/src/modules/school/school.service.ts:12-54`; `apps/backend/src/modules/school/dto/school-response.dto.ts:11-18`; `apps/backend/src/modules/auth/auth.service.ts:108-113`; `apps/backend/src/common/constants.ts:8` | FR-SCH-019, FR-SCH-021, FR-SCH-022, FR-MAP-025, NFR-021; `DEC-024`, `DEC-139` | Public DTO with FR-SCH-021 fields only; remove school logins; lockout (U-05) | W-03, W-10 |
| F-09 | High | Invented progress scores (all 92 schools non-zero), submissions, reviews, help exchanges, posts, ratings and air-quality readings are attached to real Hanoi schools and shown on the public map, filterable as "bad" or "moyen". This misrepresents real institutions. | `apps/backend/src/seed.ts:241-476`; `apps/data/schools_data.json:13-17`; `apps/data/posts_data.json`; `apps/data/air_qualities_data.json`; `apps/frontend/src/components/pages/MapPage.tsx:12-25,49-52` | FR-SCH-023, FR-ADM-039, FR-MAP-025, FR-HBK-014; `DEC-025`, `DEC-065`, `DEC-008`; `CON-004` | Remove the fixtures; real schools start with all groups *not reported* (U-07) | W-04 |
| F-10 | High | Seeded handbook posts invent Ministry of Education regulations, an app, grants and a certification, and present them as news. | `apps/data/posts_data.json:43,187,286,385` | FR-HBK-015; `DEC-003`; `CON-004`, `CON-008` | Delete them; publish only real, cited sources (U-07) | W-04 |
| F-11 | High | The only documented production bootstrap (`--allow-production`) loads every fixture, including the shared administrator password. | `apps/backend/src/seed.ts:32-33,167-174`; `CONTRIBUTING.md:53` | NFR-036, NFR-026 | Remove the override; production bootstrap creates reference data and the first administrator only (U-07) | W-04 |
| F-12 | High | Role model: three account types with separate tables and sign-ins, a shared password per school, no editor, moderator or operator, one role per token, `super`/`normal` unused. Anyone holding a school password acts for that school. | `packages/shared-types/src/enums.ts:12-15,78-82`; `apps/backend/src/modules/auth/auth.controller.ts:20-46`; `apps/backend/src/entities/school.entity.ts:43-50` | FR-ACC-012, FR-ACC-016, FR-ACC-017, FR-ACC-018, FR-ACC-025; `DEC-010`; domain model E01–E03 | One Account table, E02 role grants, E03 representative assignment, one sign-in | W-10, W-13 |
| F-13 | High | School and admin accounts write arbitrary air-quality readings, which dashboards then show as that school's air quality. | `apps/backend/src/modules/air-quality/air-quality.controller.ts:48-65`; `apps/backend/src/entities/air-quality.entity.ts:42-47` | FR-AQ-017, FR-AQ-018, FR-ADM-032; `DEC-009` | Remove the POST; only the ingestion job writes readings (U-06) | W-03, W-17 |
| F-14 | High | Any school account publishes to the public handbook at once, with any image URL and a chosen (back-datable) `published_at`; editors cannot write. With F-01 this lets anyone publish as a real school. | `apps/backend/src/modules/post/post.controller.ts:53-64`; `apps/backend/src/modules/post/dto/index.ts:27-30,41-44` | FR-HBK-006, FR-HBK-007, FR-HBK-011; `DEC-060`, `DEC-066` | Disable now; later draft → editor review, server-set date, uploaded media only (U-06) | W-03, W-24 |
| F-15 | High | `POST /ratings` takes `student_id` from the body: any student creates or overwrites ratings as any other student and skews averages; other roles cannot rate. | `apps/backend/src/modules/rating/rating.controller.ts:35-42`; `apps/backend/src/modules/rating/dto/index.ts:7`; `apps/backend/src/modules/rating/rating.service.ts:20-30` | FR-HBK-020, FR-ACC-002 | Account from the token; every signed-in account may rate (U-06) | W-03 |
| F-16 | Medium | Contact form: name and email mandatory, phone collected, from anyone (possibly under-16s); kept indefinitely; admins see name, email and phone and can hard-delete with no trace; no allow-list, no honeypot, only the global limit; no `@MaxLength` (a long subject causes a 500). | `apps/backend/src/entities/feedback.entity.ts:13-26`; `apps/backend/src/modules/feedback/dto/index.ts:4-28`; `apps/backend/src/modules/feedback/feedback.controller.ts:33-90`; `apps/backend/src/modules/feedback/feedback.service.ts:46-49`; `apps/frontend/src/components/pages/FeedbackPage.tsx:9,81` | FR-FBK-004, FR-FBK-027, FR-FBK-030, FR-FBK-033, FR-ADM-015, NFR-001, NFR-007, NFR-021; `DEC-067`, `DEC-143`, `DEC-144`; `CON-001` | Split report and contact message; no name or phone; address hidden from handlers; states instead of delete; per-route limit, honeypot, allow-list | W-26, W-27 |
| F-17 | Medium | Any signed-in account reads the full content of every school's help requests and can enumerate which schools ask for help. | `apps/backend/src/modules/help/help.controller.ts:34-38`; `apps/backend/src/modules/help/help.service.ts:22-27` | FR-HELP-016, FR-HELP-017; `DEC-142` | Own school only; operators see escalated requests | W-03, W-30 |
| F-18 | Medium | The full air-quality history is public with an unbounded `limit` (whole-table dump; archive redistribution once on AQICN). | `apps/backend/src/modules/air-quality/air-quality.controller.ts:34-39`; `apps/backend/src/modules/air-quality/air-quality.service.ts:14-19` | FR-AQ-022, NFR-014; `DEC-141`; `CON-002` | Public = latest per station; history staff-only, capped | W-03, W-17 |
| F-19 | Medium | Unbounded, unvalidated `limit`, `skip` and `radius` query parameters (table dumps, NaN → 500, full spatial scans); no length limits in any DTO. | `apps/backend/src/modules/submission/submission.controller.ts:39`; `apps/backend/src/modules/student/student.controller.ts:27`; `apps/backend/src/modules/air-quality/air-quality.controller.ts:37`; `apps/backend/src/modules/feedback/feedback.controller.ts:47-48`; `apps/backend/src/modules/school/school.controller.ts:32-34` | NFR-025, NFR-044, NFR-047 | Typed query DTOs with `@Max`; `@MaxLength` on every string | W-03 |
| F-20 | Medium | Upsert on composite keys loses history: a new help request between the same two schools overwrites the earlier one and its status; a second review by the same admin overwrites the first. | `apps/backend/src/entities/help.entity.ts:14-18`; `apps/backend/src/modules/help/help.service.ts:15-19`; `apps/backend/src/entities/review.entity.ts:8-12`; `apps/backend/src/modules/review/review.service.ts:24-28` | FR-HELP-007, FR-SUB-018, FR-SUB-026 | Surrogate ids; append-only reviews; partial unique index on pending requests | W-15, W-30 |
| F-21 | Medium | Individual ratings with the rater's id are public. | `apps/backend/src/modules/rating/rating.controller.ts:23-27`; `apps/backend/src/modules/rating/rating.service.ts:13-18` | FR-HBK-020; domain model E25; `CON-001` | Expose only average and count | W-03 |
| F-22 | Medium | The stored measurement time is the insert time, and times are shown in the browser's time zone, so "Updated …" is wrong. | `apps/backend/src/entities/air-quality.entity.ts:39-40`; `apps/backend/src/modules/air-quality/dto/index.ts`; `apps/frontend/src/components/ui/AirQualityCard.tsx:34-36`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:72` | FR-AQ-009, FR-AQ-012, NFR-049 | Source `measured_at`; format in Asia/Ho_Chi_Minh | W-17, W-34 |
| F-23 | Medium | Health guidance on made-up AQI bands ("Unhealthy" above 100), with no index label, source, station or time, shown as "Live". Misleading health information. | `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:79,100-108`; `apps/frontend/src/components/ui/AirQualityCard.tsx:10-26,45-51` | FR-AQ-003, FR-AQ-004, FR-AQ-025, FR-AQ-026, FR-AQ-027, FR-DASH-005; `DEC-009`; `CON-002`, `CON-008` | VN_AQI or labelled US AQI levels from reference data; editor texts with draft label, source and time | W-17, W-28 |
| F-24 | Medium | Per-group scores are stored on the school and graded bad … excellent; 5 columns for 6 groups; a school with no data shows 0 = "bad" instead of *not reported*. | `apps/backend/src/entities/school.entity.ts:55-68`; `apps/frontend/src/components/pages/MapPage.tsx:10-25` | FR-SUB-012, FR-SUB-013, FR-SUB-016; `DEC-033` | Drop `score_*`; derive group status and completion score from approved group updates | W-20 |
| F-25 | Medium | Weak password hashing and policy: bcrypt cost 10, no common or breached-password check, no rehash; the JWT signing secret may be 8 characters. | `apps/backend/src/modules/auth/auth.service.ts:16,147`; `apps/backend/src/modules/auth/dto/index.ts:32`; `apps/backend/src/config/env.validation.ts:30` | NFR-017; `DEC-122` | Argon2id (19 MiB, t=2, p=1), breached-password list, secret of at least 32 random bytes | W-05, W-10 |
| F-26 | Medium | The site invites indexing (robots allow, sitemap), so sample data could be indexed as real information about real schools. | `apps/frontend/public/robots.txt:1-5`; `apps/frontend/src/app/sitemap.ts:1-13` | NFR-002; `DEC-118` | Disallow all, `noindex`, remove the sitemap (U-10) | W-06 |
| F-27 | Medium | Licensing and attribution: OSM `{s}` tile subdomains and an unlinked attribution (risk of being blocked); 50 picsum images and one Unsplash image with no licence or credit; air-quality values with no source, index or WAQI/agency attribution; footer legal links dead. | `apps/frontend/src/components/map/SchoolMap.tsx:23`; `apps/data/posts_data.json`; `apps/frontend/src/components/pages/ResourcesPage.tsx:71`; `apps/frontend/src/components/pages/FeedbackPage.tsx:67`; `apps/frontend/src/components/ui/AirQualityCard.tsx`; `apps/frontend/src/components/layout/Footer.tsx:15-17` | NFR-052, NFR-054, NFR-056, FR-MAP-002, FR-AQ-003, FR-AQ-006; `DEC-129`; `CON-002` | Policy tile URL with linked attribution; record licences or remove images; label and attribute every value (U-09) | W-06, W-17 |
| F-28 | Medium | Seed school emails look like official school addresses and are attached to login accounts; any future email feature without the allow-list could mail real schools. | `apps/data/schools_data.json` (email field) | NFR-031, FR-NOTIF-044; `DEC-130` | Team-controlled test addresses; allow-list before any email | W-04, W-09 |
| F-29 | Medium | No automated tests: `jest --passWithNoTests`, a stale e2e test, and a CI test step that runs nothing. Permission rules have no regression protection. | `apps/backend/package.json:19`; `apps/backend/test/app.e2e-spec.ts:19-24`; `.github/workflows/ci.yml:59-70` | NFR-039 | Tests for permissions, review states, score, thresholds and retention; CI fails when none run | W-08 |
| F-30 | Medium | Credentials in old history: a database user password in a SQL example and a database URL, on branch `origin/feature`. | commit `c07fc36`, `backend/README.md:66,106` | NFR-026 | Rotate if ever used outside local development; purge history or record acceptance (U-01) | W-01 |
| F-31 | Medium | A throwaway CI database password and JWT secret are inline in the workflow. Low risk (ephemeral container), but committed secrets in principle. | `.github/workflows/ci.yml:80,91,92` | NFR-026 | Move to `secrets.*` or generate per run (U-01) | W-01 |
| F-32 | Medium | Dashboards are role-gated only in the browser; the middleware accepts any cookie value; APIs used only by admin or school pages accept any token. | `apps/frontend/src/middleware.ts:12-22`; `apps/frontend/src/app/(dashboard)/layout.tsx:13-26`; `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:46` | NFR-019 | Treat the UI gate as cosmetic; fix server guards; verify the session server-side for staff pages once cookies are HttpOnly | W-03, W-16 |
| F-33 | Low | Sign-in runs bcrypt only when the account exists, so response time reveals registered emails and usernames. | `apps/backend/src/modules/auth/auth.service.ts:72,93,114` | NFR-019 (security, general) | Compare against a dummy hash when there is no account | W-10 |
| F-34 | Low | Email uniqueness is case-sensitive and per table; check-then-insert race returns a 500 from the constraint. | `apps/backend/src/modules/auth/auth.service.ts:140-145`; `apps/backend/src/entities/student.entity.ts:31`; `apps/backend/src/entities/school.entity.ts:49`; `apps/backend/src/entities/admin.entity.ts:28` | FR-ACC-007 | Normalise on write; one accounts table with a unique index; map the constraint error to 409 | W-10 |
| F-35 | Low | The reviewer approves after seeing only the first 200 characters of the content. | `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx:116` | FR-SUB-030 | Show the full item and its attachments | W-15 |
| F-36 | Low | `/applies` lets any signed-in account create and read solution–AQ links with no domain meaning. | `apps/backend/src/modules/apply/apply.controller.ts:17-38`; `apps/backend/src/entities/apply.entity.ts` | No matrix row; no model entity | Remove the module, entity and table | W-03 |
| F-37 | Low | The browser loads marker icons from cdnjs and post images from picsum or any URL, leaking visitor IPs to third parties. | `apps/frontend/src/components/map/SchoolMap.tsx:8-12`; `apps/frontend/next.config.ts:15-20`; `apps/frontend/src/components/pages/ResourcesPage.tsx:71` | NFR-009 | Bundle the icons; serve images from the platform | W-06 |
| F-38 | Low | Permanent fake "unread" indicator on the notification bell. | `apps/frontend/src/components/layout/DashboardSidebar.tsx:98-101`; `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx:122` | FR-NOTIF-045 | Hide the bell until the notification list exists | W-11 |
| F-39 | Low | Database TLS without certificate verification, including seed runs from laptops over the public Railway proxy. | `apps/backend/src/config/database.config.ts:49`; `apps/backend/src/config/typeorm-cli.config.ts`; `apps/backend/src/seed.ts:153` | NFR-025 | Pin the Railway CA or verify certificates on public-proxy connections | W-05 |
| F-40 | Low | No error monitoring; Sentry and Logtail variables are declared but unused. | `.env.example:80-86` | NFR-035 | Error monitoring and an external uptime check | W-07 |
| F-41 | Low | Gitleaks and CodeQL workflow actions are pinned by tag, not by commit SHA (CI uses SHAs). | `.github/workflows/gitleaks.yml:16,19`; `.github/workflows/codeql.yml:66,69,79` | NFR-025 (supply chain) | Pin to commit SHAs | W-01 |
| F-42 | Low | No evidence in the repository of backups, a restore test, the cost ceiling or a breach procedure. | — | NFR-011, NFR-033, NFR-040 | Record them in an operations runbook | W-07 |
| F-43 | Low | `/stats` excludes operators and counts individual "students" instead of the FR-ADM-044 figures. | `apps/backend/src/modules/stats/stats.controller.ts:17-18`; `apps/backend/src/modules/stats/stats.service.ts:22-44` | FR-ADM-044; `DEC-148` | Allow operators; compute the defined figures on display | W-32 |
| F-44 | Low | All foreign keys are `ON DELETE NO ACTION`, so deleting an account or school is blocked instead of unlinking. | `apps/backend/src/migrations/1776375713795-InitialSchema.ts:93-126` | FR-ACC-031; `DEC-159` | Nullable account refs with `ON DELETE SET NULL` where the model removes the link | W-10, W-31 |
| F-45 | Low | The public, unthrottled `/health` endpoint reveals database and Redis status. | `apps/backend/src/modules/health/health.controller.ts:11-29` | FR-ADM-048 (status page is administrator-only) | Return up/down only; details on the status page | W-33 |
| F-46 | Low | The schema accepts out-of-scope values: `university` as a school level, a stored district, a post type list that differs from `DEC-063`, no editorial state on posts. | `apps/backend/src/entities/school.entity.ts:22-41`; `packages/shared-types/src/enums.ts:5-10,22-29`; `apps/backend/src/entities/post.entity.ts:18-41` | FR-SCH-002, FR-SCH-004, FR-HBK-001, FR-HBK-003; `DEC-063` | Rebuild per E07 and E23 (§5) | W-12, W-24 |

**By severity:** Critical 3 · High 12 · Medium 17 · Low 14 (46 findings).

### 7.1 DEC-131 / NFR-037 go-live checklist — current state

| Item | State | Evidence |
|---|---|---|
| Committed secrets and plain-text seed passwords removed; history credentials rotated | Not done | F-01, F-30, F-31; `.gitleaks.toml:10` still allowlists the seed |
| Old sensitive fields (health status, birth date, sex, phone) removed from schema and seed | Not done | `apps/backend/src/entities/student.entity.ts:25-38`, `apps/backend/src/migrations/1776375713795-InitialSchema.ts:36`, `apps/data/students_data.json`, `apps/backend/src/entities/admin.entity.ts:25-26`, `apps/backend/src/entities/feedback.entity.ts:25-26` |
| WAQI notification sent | Not evidenced (not code). No WAQI integration exists; air-quality data is fictitious | `apps/data/air_qualities_data.json`; `apps/backend/src/modules/air-quality/air-quality.service.ts` |
| Legal pages published | Not done | `apps/frontend/src/components/layout/Footer.tsx:15-17` dead spans; no routes in `apps/frontend/src/lib/routes.ts` |
| Email allow-list in place | Not done (no email at all; forms not limited) | No email dependency; `apps/backend/src/modules/feedback/feedback.controller.ts:33-38`; `apps/backend/src/modules/auth/auth.controller.ts:41-46` |
| Related: production holds no fictitious seed (NFR-036) | At risk | `apps/backend/src/seed.ts:32-33,167-174`; `CONTRIBUTING.md:53` |
| Related: backups enabled and one restore tested (NFR-033) | Not evidenced (operations) | — |

## 8. Work list

Priorities: **P0** urgent security and legal work, independent of features;
**P1** foundations that other work depends on; **P2** module features; **P3**
later or Could items. Sizes: **S** up to a few days · **M** about one to two
weeks · **L** several weeks · **XL** a large rebuild across backend, frontend and
data. "Covers" lists the register rows the package closes (ranges are
inclusive and follow the ID numbers); a row may appear in a P0 package for an
interim fix and in a later package for the full one.

| ID | Work package | Pri | Covers | Depends on | Size | Why this size |
|---|---|---|---|---|---|---|
| W-01 | Remove committed credentials and rotate (U-01) | P0 | NFR-026; FR-ACC-020 (seed part) | — | S | Fixture edits, rotation, gitleaks config, CI secrets; no feature code. |
| W-02 | Close registration and purge sensitive personal data (U-02) | P0 | NFR-001 (registration), NFR-007; FR-ACC-005, FR-ACC-009; FR-SCH-020; FR-DASH-021 | — | M | One migration and data purge in every environment, plus DTO, form and seed changes. |
| W-03 | Fix broken access control on existing endpoints (U-03 to U-06) | P0 | FR-ACC-011, FR-ACC-027; FR-SCH-019; FR-SUB-015, FR-SUB-027 (reads); FR-AQ-018, FR-AQ-022; FR-HBK-007 (disable), FR-HBK-020 (rater from token); FR-HELP-004, FR-HELP-008, FR-HELP-016, FR-HELP-017; FR-ADM-043 (reviewer id); NFR-019 (ownership checks), NFR-025 (query bounds, lengths) | — | M | About 20 handlers to remove, scope or guard, with tests (W-08) for each. |
| W-04 | Remove invented data from real schools; safe production bootstrap (U-07) | P0 | FR-SCH-023; FR-SUB-027 (seeded scores); FR-MAP-025 (seed part); FR-AQ-021; FR-HBK-014, FR-HBK-015; FR-ADM-039; NFR-036 | — | M | Seed rewrite, a production bootstrap with reference data and first administrator, and a check of the production database. |
| W-05 | Session and header hardening (U-08) | P0 | NFR-018; FR-ACC-013; NFR-025 (CSP, HSTS, TLS verification); NFR-017 (secret length) | — | M | HttpOnly cookie flow with refresh rotation and token version on the current auth module; carried into W-10. |
| W-06 | Legal pages, labels, attributions and no-indexing (U-09, U-10) | P0 | NFR-002, NFR-005 (page), NFR-009, NFR-052, NFR-054, NFR-055, NFR-056, NFR-057, NFR-058 (link previews); FR-MAP-002; FR-AQ-006 (footer) | — | M | Mostly frontend and copy: six legal pages, band, footer, tile URL, asset bundling, image clean-up. |
| W-07 | Go-live gate and operations | P0 | NFR-004, NFR-005 (wording), NFR-011, NFR-032, NFR-033, NFR-034, NFR-035, NFR-037, NFR-040, NFR-050, NFR-053; FR-AQ-007 | — (closes after W-01 to W-06) | M | Mostly documents and settings: notice wording, WAQI letter, backups and restore test, domain and region record, monitoring, cost ceiling, checklist run. |
| W-08 | Automated tests and CI gate | P1 | NFR-039 | — | M | Test harness, permission and state-machine tests, CI that fails with no tests; then extended by every package. |
| W-09 | Email delivery and background jobs | P1 | NFR-027, NFR-028, NFR-029 (thresholds), NFR-030, NFR-031, NFR-058 (emails); FR-NOTIF-003, FR-NOTIF-007, FR-NOTIF-008, FR-NOTIF-009, FR-NOTIF-046 | W-01 | M | Provider, domain authentication, allow-list, templates, send log and blocked list; a scheduler (E46) for later jobs. |
| W-10 | Account and role model, single sign-in | P1 | FR-ACC-001–010, FR-ACC-012–020, FR-ACC-033, FR-ACC-034; FR-ADM-021 (grant, remove), FR-ADM-022; FR-NOTIF-011, FR-NOTIF-012; NFR-006 (registration consent), NFR-017, NFR-019, NFR-020, NFR-021 | W-02, W-05, W-09 | XL | Replaces three tables and sign-ins with E01/E02/E06, email verification, reset, age gate, lockout, Argon2id, first-admin bootstrap and test-account flag; touches every guard and the frontend auth. |
| W-11 | Notification list, settings and routing | P1 | FR-NOTIF-001, FR-NOTIF-002, FR-NOTIF-004–006, FR-NOTIF-014, FR-NOTIF-015, FR-NOTIF-019, FR-NOTIF-034–036, FR-NOTIF-040–042, FR-NOTIF-044, FR-NOTIF-045, FR-NOTIF-047; FR-DASH-020 | W-09, W-10 | L | E05/E41 entities, list UI, settings page, unsubscribe tokens, consent records, routing table per role and privacy rules. |
| W-12 | School and solution-group model | P1 | FR-SCH-001–004, FR-SCH-006, FR-SCH-007, FR-SCH-009–011, FR-SCH-014, FR-SCH-021, FR-SCH-022, FR-SCH-027; FR-SUB-001, FR-SUB-002; FR-ADM-027, FR-ADM-028, FR-ADM-031 | W-04, W-10 | L | E07/E08/E12/E16/E29/E30 reference data, 126 wards, admin create, edit, import and deactivate, the six groups, new school list for 2–3 wards. |
| W-13 | Representative invitations and assignment | P1 | FR-ACC-021–028, FR-ACC-037; FR-ADM-024–026; FR-HELP-013 | W-10, W-11, W-12 | L | E03/E04 with invitation emails, accept flow, history, removal and hand-over; replaces school logins. |
| W-14 | File uploads | P1 | NFR-008, NFR-023 | W-10 | M | E18 with type and size limits, re-encoding, EXIF stripping and private storage until approval; used by SUB, HBK and FBK. |
| W-15 | Review workflow (reviewable items, moderator review, history) | P1 | FR-SUB-018, FR-SUB-024–030; FR-ACC-019; FR-ADM-006, FR-ADM-008, FR-ADM-043; FR-NOTIF-016, FR-NOTIF-017 | W-10, W-11, W-12 | L | Generic SG-4 reviewable item and append-only E17 review for six item types, decision rules, conflict-of-interest check, outcome notices. |
| W-16 | Staff area, work queues and audit log | P1 | FR-ADM-001–005, FR-ADM-051, FR-ADM-052, FR-ADM-040–042; FR-NOTIF-038 | W-10, W-11, W-15 | L | E44/E45, per-role queues (oldest first, take, release, reassign), Staff area in the personal dashboard, append-only audit log. |
| W-17 | Air-quality ingestion (sources, stations, readings, nearest station) | P1 | FR-AQ-001–004, FR-AQ-006, FR-AQ-008–022; FR-ADM-032; NFR-014 | W-09, W-12 | L | E19–E22 remodel, hourly AQICN job, levels as reference data, nearest-station computation in PostGIS, labelling and staleness rules. |
| W-18 | Demonstration sessions, test accounts and sample labels | P1 | FR-ADM-033–038; FR-ACC-032, FR-ACC-036; FR-SCH-024 (exception), FR-SCH-025, FR-SCH-026; FR-SUB-034; FR-HBK-019; FR-HELP-018; FR-FBK-031; FR-DASH-024; FR-NOTIF-047 | W-10, W-13, W-16 | L | E47 with SG-1 tagging, session-scoped representative role, "end and delete", reminders and log; each module's package then tags its own entities. |
| W-19 | School situation and school-record proposals | P2 | FR-SCH-013, FR-SCH-015–018; FR-SUB-008 | W-13, W-15 | M | E09/E10/E11 with review, the situation gate before a first submission, pin proposals. |
| W-20 | Group updates, group status and completion score | P2 | FR-SUB-004, FR-SUB-005, FR-SUB-007, FR-SUB-009, FR-SUB-011–017, FR-SUB-023, FR-SUB-031, FR-SUB-033 | W-12, W-13, W-14, W-15, W-19 | L | E13/E14 per-group updates with attachments, derived status, completion score, last-verified date, My school view; replaces `score_*`. |
| W-21 | Difficulty reports and operator follow-up | P2 | FR-SUB-006, FR-SUB-019–022; FR-ADM-011 (difficulty part) | W-16, W-20 | M | E15/E16 with categories and operator follow-up states. |
| W-22 | Public map and school page | P2 | FR-MAP-001, FR-MAP-003–011, FR-MAP-013, FR-MAP-015–023, FR-MAP-025–027 | W-12, W-17, W-20 | L | Filters by group and status, legend, clustering, list, search with diacritic folding, new school page with group statuses and nearest station. |
| W-23 | Public home | P2 | FR-HOME-002, FR-HOME-003, FR-HOME-005–020, FR-HOME-022, FR-HOME-023 | W-17, W-20, W-24, W-26 | M | City AQ headline and banner, infographic, highlights, editable about block, copy rewrite. |
| W-24 | Handbook editorial workflow | P2 | FR-HBK-001–011, FR-HBK-013, FR-HBK-023; FR-ADM-016–018, FR-ADM-020 | W-10, W-14, W-15, W-16 | L | E23/E24 rebuild with editorial states, versions, editor review of representatives' articles, expert-review label, article pages and sharing. |
| W-25 | Success stories and article ratings | P2 | FR-HBK-016–020 | W-20, W-24 | M | E26 through the review workflow, shown while the group is verified; ratings for every signed-in account with public average only. |
| W-26 | Feedback board | P2 | FR-FBK-001–003, FR-FBK-005–013, FR-FBK-015–024, FR-FBK-026, FR-FBK-029, FR-FBK-030, FR-FBK-033; FR-FBK-004; FR-ADM-009–014, FR-ADM-053; FR-NOTIF-025–027, FR-NOTIF-029, FR-NOTIF-051 | W-10, W-11, W-14, W-15, W-16 | XL | Whole module is new: E28/E31–E34 with photos, moderation, public board, opinions, connection requests, operator follow-up, visitor emails and flags. |
| W-27 | Contact messages and data requests | P2 | FR-FBK-027, FR-FBK-028; FR-ADM-015; NFR-010 | W-09, W-16 | M | E35/E36 with typed requests, states, replies from no-reply, hidden sender address, data-request handling. |
| W-28 | Personal dashboard, guidance texts and daily recommendations | P2 | FR-DASH-001–015; FR-ADM-019; FR-AQ-025–027; NFR-013 | W-10, W-17, W-19, W-24 | L | One dashboard for every account, E37 editor-managed texts, rule table for recommendations, linked-school handling. |
| W-29 | Air-quality alerts | P2 | FR-DASH-016–019; FR-NOTIF-010, FR-NOTIF-030–033; NFR-038 | W-11, W-17, W-28 | M | Hourly crossing check, banner, opt-in emails in the 06:00–18:00 window, E38 alert log. |
| W-30 | School-to-school help | P2 | FR-HELP-001, FR-HELP-002, FR-HELP-004–011, FR-HELP-013–018; FR-ADM-011 (escalations); FR-NOTIF-020, FR-NOTIF-021, FR-NOTIF-023, FR-NOTIF-024 | W-13, W-15, W-16, W-20 | L | E39/E40 replace the pairwise table: reviewed offers, requests per group with limits, state machine, 14-day escalation, email exchange. |
| W-31 | Account lifecycle, retention and consent | P2 | FR-ACC-029–031, FR-ACC-035; FR-ADM-021 (suspend, delete), FR-ADM-023; NFR-006, NFR-012, NFR-015, NFR-059 | W-09, W-10, W-11 | M | Self-deletion, suspension, anonymisation as "Former user", FK changes, E48 consent records and retention jobs. |
| W-32 | Analytics and CSV export | P2 | FR-ADM-044, FR-ADM-046; NFR-024, NFR-060 | W-16, W-20, W-26, W-30 | M | Defined figures computed on display, small-cell suppression, logged export with formula escaping. |
| W-33 | Status page and failure alerts | P2 | FR-ADM-048, FR-ADM-049; NFR-029 (alerts) | W-09, W-17 | S | Reads job runs and send logs that W-09 and W-17 already write. |
| W-34 | Accessibility, phone layout and Vietnamese text handling | P2 | NFR-041–045, NFR-047–049 | — (applies to all new UI) | M | Keyboard-usable lists and links, contrast, 360 px layout, NFC, character limits, self-hosted Vietnamese font, `vi` collation, dd/mm/yyyy in Hanoi time. |
| W-35 | Could items | P3 | FR-SUB-010, FR-SUB-032; FR-MAP-014, FR-MAP-024; FR-HBK-012; FR-FBK-025; FR-HELP-003, FR-HELP-012; FR-NOTIF-013, FR-NOTIF-018, FR-NOTIF-022, FR-NOTIF-028, FR-NOTIF-037, FR-NOTIF-039, FR-NOTIF-043; FR-ADM-007, FR-ADM-029, FR-ADM-030, FR-ADM-047; NFR-046 | the package of each item's module | M | 20 small, independent additions to modules built above. |

**Dependency order**

1. **Now, in parallel:** W-01, W-02, W-03, W-04, W-05, W-06. W-07 runs alongside and closes the go-live gate once these are done. Nothing is deployed online before W-07 closes.
2. **Then, in parallel:** W-08 (tests, extended by every later package) and W-09 (email and jobs).
3. **W-10** (account and role model). Everything below depends on it.
4. **In parallel:** W-11 (notifications), W-12 (school and solution groups), W-14 (uploads).
5. **In parallel:** W-13 (representatives; needs W-11, W-12), W-15 (review workflow; needs W-11, W-12), W-17 (air quality; needs W-09, W-12).
6. **W-16** (staff area and queues; needs W-15), then **W-18** (demonstration sessions; needs W-13, W-16).
7. **Module features:** W-19 → W-20 → (W-21, W-22, W-25, W-30); W-24 → (W-25, W-28) → W-29; W-26, W-27, W-31, W-33 as capacity allows; W-32 after W-20, W-26 and W-30; W-23 last (needs W-17, W-20, W-24, W-26). W-34 applies to every UI package.
8. **W-35** after the module each item belongs to.

**Coverage check.** Every Partial, Wrong or Missing Must row in §3 (201 rows) is
covered by at least one work package above, and so are all Should and Could rows
that are not Done and the 9 Not-code rows. No row is uncovered.

## 9. Limits of this review

- **Static review only.** Nothing was built, run or tested; no request was sent to any environment. Behaviour is inferred from the code at `a105153`.
- **Exposure stated by the product owner, not inspected.** The owner confirmed that staging and production are public and seeded, and that the repository is public; the databases themselves were not inspected.
- **Railway settings not checked.** `CONTRIBUTING.md:58-59` states that `main` auto-deploys to production and `staging` to staging, but the Railway dashboard was not inspected: it is not confirmed whether production is deployed from `main`, which environments were seeded, or whether `--allow-production` was ever run.
- **Data state unknown.** The contents of the staging and production databases were not inspected. Whether real people registered (with health data), whether seeded credentials are still valid, and whether fictitious data is online all need checking before U-01, U-02 and U-07 can be closed.
- **History scan partial.** Credentials in history are reported from the commits named in U-01; a full-history secret scan (without the allowlist) has not been run.
- **Vacuous Done rows to re-check** when the feature is built: FR-ACC-023 (no role assignment path yet), FR-MAP-012 (no score sorting yet), FR-AQ-005 (one source only), FR-HOME-021 (no highlights yet), FR-HBK-021 (no success stories yet). Also re-check FR-SCH-024 once participation states exist, and NFR-060 once FR-ADM-044 is built.
- **Not-code rows** (NFR-004, NFR-005, NFR-011, NFR-033, NFR-034, NFR-037, NFR-040, NFR-050, NFR-053) were checked for evidence in the repository only; they may be done outside it.
- **Line numbers** refer to `a105153` and will drift as the P0 work lands.
- **Frontend behaviour** (accessibility, layout at 360 px, contrast) was judged from the source, not measured.
- **Licences** of the seeded images and school data were not researched; only the absence of a licence record was noted.
