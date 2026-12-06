# Requirements register — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 2.11 | Product owner | 2026-12-06 |

**Changes in 2.11** (`DEC-199`, ADR 0010): notes only — NFR-005 (host Google Cloud Platform, data in Singapore, backups kept up to 7 days), NFR-032 (Google Cloud Platform, Singapore).

**Changes in 2.10** (`DEC-193`, ADR 0009): NFR-018 clarified — "remember me" sessions end 30 days after sign-in; without it, browser-session cookies and an end after 24 hours without activity; one origin, no cross-origin cookies.

**Changes in 2.9** (`DEC-192`, ADRs batch B): notes only, no priority or wording change — NFR-005 (host and email processors, backup retention up to 27 days), NFR-032 (Railway, Singapore), NFR-036 (pull-request environments are CI checks, not deployments).

**Changes in 2.8** (`DEC-189`, wireframes batch 3): FR-SCH-006 and NFR-029 raised to Must; FR-SUB-001 (group 1 cannot be retired; a reinstated group shows its last approved statuses); FR-ADM-032 (a hidden station can be shown again).

**Changes in 2.7** (`DEC-188`, wireframes batch 2): FR-DASH-003 new block order; FR-SCH-016 monitoring method allows several choices.

**Changes in 2.6** (`DEC-187`, wireframes batch 1): FR-HOME-004 shows "Join" to visitors only; FR-HOME-005 new section order; FR-MAP-006 colour bands; FR-MAP-016 raised to Must.

**Changes in 2.5** (`DEC-186`, findings of user flows batch 4): FR-DASH-024 shows an alert only when real data reaches a threshold.

**Changes in 2.4** (`DEC-185`, findings of user flows batch 3): FR-HOME-023 reworded (editors edit the infographic, administrators the about block); FR-NOTIF-035 routes abuse cases raised by moderators to administrators.

**Changes in 2.3** (`DEC-184`, findings of user flows batch 2): FR-ADM-025 says that resending keeps the same invitation with a new link, so no new confirmation is needed.

**Changes in 2.2** (`DEC-183`, findings of user flows batch 1): FR-MAP-011 sorts by distance only once "locate me" (FR-MAP-014) is built; NFR-001 and FR-ACC-036 let registration in demonstrator mode accept allow-listed addresses, whose accounts are labelled test accounts; FR-NOTIF-011 adds the "email address changed" email to the former address.

**Changes in 2.1** (`DEC-182`, errata found while updating the PRD): NFR-002 and FR-FBK-022 raised to Must, so that no Must row depends on a non-Must row; "when it is open" removed from FR-ACC-035 and FR-ACC-037; NFR-048 reworded; NFR-036 and FR-ADM-038 allow a labelled sample set in demonstrator mode; FR-ACC-038 says the tagged rows belong to the mode whatever their priority.

**Changes in 2.0** (baseline validation for the rewrite, in progress; last approved version 1.2): `ACC` — FR-ACC-018, 019, 024, 029, 031, 033, 034, 035, 037 raised to Must; FR-ACC-015 and FR-ACC-030 marked as duplicates; FR-ACC-024, 035, 037 amended; new FR-ACC-038 demonstrator mode (`DEC-171`). `SCH`/`SUB` — FR-SUB-002, 007, 017, 018, 021, 022 raised to Must; demonstrator rows tied to demonstrator mode (`DEC-172`). `MAP`/`AQ` — FR-MAP-006, 007, FR-AQ-015, 016, 020, 025, 026 raised to Must; FR-MAP-005 tied to demonstrator mode (`DEC-173`). `HBK` — FR-HBK-002, 007, 010, 016, 017, 018, 020, 021, 023 raised to Must; FR-HBK-014, 019 tied to demonstrator mode (`DEC-174`). `FBK` — FR-FBK-004, 006, 010, 011, 013, 016, 018, 021, 024, 027, 028, 030 and FR-ADM-009, FR-ADM-015, FR-HOME-009, FR-NOTIF-025, FR-NOTIF-029, FR-NOTIF-051 raised to Must; FR-FBK-031 tied to demonstrator mode (`DEC-175`). `DASH` — FR-DASH-004, 006–011, 013, 014, 016–020 and FR-ADM-016, FR-ADM-019, FR-NOTIF-004, FR-NOTIF-031–033 raised to Must; FR-ADM-019 amended; FR-DASH-024 tied to demonstrator mode (`DEC-176`). `HELP` — FR-HELP-003, 006, 007, 010, 011, 013–017 and FR-NOTIF-023, FR-NOTIF-024 raised to Must; FR-HELP-018 tied to demonstrator mode (`DEC-177`). `HOME` — FR-HOME-004, 008, 012–016, 018–020, 023 raised to Must (013 marked as covered by FR-AQ-019); FR-HOME-007 amended; FR-HOME-018, 024 tied to demonstrator mode (`DEC-178`). `NOTIF`/`ADM` — staff queues, audit log, privacy, workflow notifications, staff tools, analytics, CSV export and status page raised to Must; FR-ADM-008, 016 annotated; FR-ACC-024 and FR-ADM-026 method list merged; FR-ADM-037 tied to demonstrator mode (`DEC-179`). `NFR` — NFR-007, 017, 026, 032, 044 rewritten for the rewrite from scratch; NFR-009–011, 013, 014, 021, 023, 024, 028, 035, 039, 041, 048, 049, 059, 060 raised to Must; NFR-042 applies in every mode; demonstrator rows tied to demonstrator mode; NFR-001, 012 annotated; FR-ADM-039 rewritten (`DEC-169`, `DEC-180`). Consistency review — contact form open in demonstrator mode, no separate switch (NFR-001); FR-MAP-026, FR-FBK-023, FR-AQ-022, FR-ADM-007 raised to Must, first-reply definition moved to FR-FBK-023, *expired* qualified in FR-HELP-010; FR-ACC-032, 036, FR-ADM-028, 033–036, 038, FR-NOTIF-046, 047 tied to demonstrator mode, FR-DASH-011, FR-ADM-044, FR-SCH-009 reworded; NFR-004, NFR-037 rephrased as rules of the demonstrator phase; FR-ACC-038 names the complete set; confirmation note required for "other" (FR-ACC-024, FR-ADM-026); NFR-005 backup retention set in the hosting ADR; FR-HOME-024 and NFR-034 split by mode; references to the discarded code removed (`DEC-181`).

**Changes in 1.2** (`DEC-157`–`DEC-168`, domain model): amended FR-ACC-007, FR-ACC-009, FR-ACC-024, FR-ACC-026, FR-ACC-031, FR-ACC-032, FR-SCH-006, FR-SCH-009, FR-SCH-011, FR-SCH-013, FR-SCH-016, FR-SCH-018, FR-SUB-001, FR-SUB-002, FR-SUB-005, FR-SUB-008, FR-SUB-010, FR-SUB-021, FR-SUB-022, FR-SUB-026, FR-SUB-028, FR-AQ-009, FR-AQ-016, FR-HBK-006, FR-HBK-007, FR-HBK-009, FR-HBK-013, FR-HBK-016, FR-HBK-018, FR-FBK-002 (note), FR-FBK-018, FR-FBK-019, FR-FBK-020, FR-FBK-022, FR-FBK-023, FR-FBK-027, FR-FBK-028, FR-FBK-030, FR-HELP-001, FR-HELP-002, FR-HELP-009, FR-HELP-010, FR-HELP-011, FR-HELP-012, FR-HELP-016, FR-NOTIF-002, FR-NOTIF-003, FR-NOTIF-004, FR-NOTIF-006, FR-NOTIF-011, FR-NOTIF-018, FR-NOTIF-025, FR-NOTIF-051, FR-NOTIF-035, FR-NOTIF-038, FR-ADM-002, FR-ADM-009, FR-ADM-010, FR-ADM-053, FR-ADM-012, FR-ADM-015, FR-ADM-016, FR-ADM-017, FR-ADM-019, FR-ADM-023, FR-ADM-024, FR-ADM-025, FR-ADM-027, FR-ADM-029, FR-ADM-033, FR-ADM-034, FR-ADM-044, NFR-005, NFR-010, NFR-012, NFR-015, NFR-016, NFR-021, NFR-028, NFR-031; no new rows. The domain model is in [`domain-model.md`](domain-model.md).

**Changes in 1.1** (`DEC-135`–`DEC-156`, roles and permissions): rule on role exclusivity; amended FR-ACC-011, FR-ACC-017, FR-ADM-012, FR-ADM-015, FR-ADM-022, FR-ADM-036, FR-ADM-040, FR-FBK-030, FR-HELP-016, FR-NOTIF-029, FR-NOTIF-042, FR-SCH-019, FR-SUB-015, FR-SUB-020, NFR-010 and notes of FR-SUB-018, FR-FBK-025, FR-AQ-022; new FR-ACC-033 to FR-ACC-037, FR-FBK-033, FR-ADM-051 to FR-ADM-053, FR-NOTIF-051 (`DEC-156`: data requests also by email).

Every consolidated requirement of the product, with its priority, status and
sources. Business requirements (`BR-`), constraints (`CON-`) and assumptions
(`ASM-`) are in [`vision-and-scope.md`](vision-and-scope.md); terms are used
as defined in [`glossary.md`](glossary.md); conflicts and decisions are in
[`decision-log.md`](decision-log.md); entities, attributes, relationships and
lifecycles are in [`domain-model.md`](domain-model.md). Conventions:
[`README.md`](README.md).

## How to read this register

Each row is one requirement:

| Column | Meaning |
|---|---|
| **ID** | `FR-<AREA>-nnn` (functional) or `NFR-nnn` (non-functional). Never reused. |
| **Requirement** | One testable statement ("The system shall …", "<Role> shall be able to …"). |
| **Priority** | MoSCoW for the first release (the demonstrator, `DEC-002`): `Must` · `Should` · `Could` · `Won't`. |
| **Status** | `Agreed` (follows from an approved decision or confirmed by the product owner) · `Proposed` (from the sources, awaiting confirmation) · `Conflict` (open `ISS`) · `Deferred` · `Rejected`. |
| **BR** | Business requirement(s) it serves. |
| **Sources** | Source lines (`D1:L0127`), decisions (`DEC-010`), or `New — proposed by <who>`. |
| **Notes** | Linked issue, dependency, or clarification. |

A duty a row gives to one staff role belongs to that role alone unless the row
names another (`DEC-135`); administrators have no implicit powers of the other
staff roles (`DEC-136`). Who may do and see what is consolidated in
[`roles-and-permissions.md`](roles-and-permissions.md).

## Areas

Seven areas match the modules of the first release (`DEC-004`); six are
shared by several modules. Areas are written and approved one at a time, in
the order below.

| # | Area | Scope | Module | Status |
|---|---|---|---|---|
| 1 | [`ACC`](#1-acc--accounts-registration-sign-in-roles-and-access) | Accounts, registration (16+), sign-in, roles and access | shared | Agreed |
| 2 | [`SCH`](#2-sch--school-records) | School records: level, ownership type, location, ward/commune, school situation, import of the official list | shared | Agreed |
| 3 | [`SUB`](#3-sub--school-progress-submission-and-review) | Solution groups, submissions, difficulty reports, review workflow, completion score | M5 | Agreed |
| 4 | [`MAP`](#4-map--school-map-and-school-page) | School map, filters, school page, group statuses | M2 | Agreed |
| 5 | [`AQ`](#5-aq--air-quality-data) | Air-quality data: VN_AQI, sources, nearest station, refresh, labelling, history | shared | Agreed |
| 6 | [`HOME`](#6-home--public-home) | Public home: today's air quality, infographic, highlights | M1 | Agreed |
| 7 | [`HBK`](#7-hbk--handbook) | Handbook: articles, provider content, success stories, reactions | M3 | Agreed |
| 8 | [`FBK`](#8-fbk--feedback-board) | Feedback board: reports, moderation, opinions, progress summary | M4 | Agreed |
| 9 | [`DASH`](#9-dash--personal-dashboard) | Personal dashboard: linked school, daily recommendations, alerts | M6 | Agreed |
| 10 | [`HELP`](#10-help--school-to-school-help) | School-to-school help: help requests and offers | M7 | Agreed |
| 11 | [`NOTIF`](#11-notif--notifications) | Notifications, for all modules | shared | Agreed |
| 12 | [`ADM`](#12-adm--staff-tools-administration-and-analytics) | Staff tools, administration, analytics | shared | Agreed |
| 13 | [`NFR`](#13-nfr--non-functional-requirements) | Online demonstrator status, privacy and legal, retention, security, email delivery, hosting and operations, accessibility, devices and performance, language, third-party terms, labels and legal pages | shared | Agreed |

---

## 1. ACC — Accounts, registration, sign-in, roles and access

Decisions: `DEC-010`, `DEC-011`, `DEC-013`, `DEC-015`–`DEC-021`.
Candidates gathered from all sources (61 source statements, 17
decision-implied, 23 questions):
[`sources/register/ACC_candidates.md`](sources/register/ACC_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24.**

### 1.1 Visitors and access without an account

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-001 | A visitor shall be able to use the public home (M1), the school map (M2), read the handbook (M3) and submit a feedback report (M4) without an account. | Must | Agreed | BR-001, BR-002, BR-004, BR-005 | `D2:L0303`, `D1:L0035–L0036`, `D2:L0300`; `DEC-013` | Feedback contact details → area `FBK`. *In the online demonstrator, registration and forms are limited to test accounts (`DEC-118`, NFR-001).* |
| FR-ACC-002 | Only signed-in users shall be able to give reactions or opinions, use a personal dashboard (M6) and send help requests (M7). | Must | Agreed | BR-005, BR-006, BR-007 | `D1:L0090`, `D1:L0134`; `DEC-013` | Replaces "signed-in use is almost the same as visitor use" (`D1:L0132`) for reactions. *Help requests: school representatives only (`DEC-084`).* |

### 1.2 Registration and profile

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-003 | A person shall be able to create an account with an email address, a password and a display name. | Must | Agreed | BR-006 | `D2:L0394`, `D1:L0129`; `DEC-010`, `DEC-020` | Self-registration gives the *general user* role only (FR-ACC-008). *In the online demonstrator, registration is limited to test accounts (`DEC-118`).* |
| FR-ACC-004 | Registration shall ask for the date of birth and refuse the registration if the person is under 16. | Must | Agreed | — | `DEC-013`, `DEC-019` | `CON-001`. |
| FR-ACC-005 | The system shall not store the date of birth; it shall record only that the age condition was confirmed and the date of confirmation. | Must | Agreed | — | `DEC-019` | `CON-001`. |
| FR-ACC-006 | A new account shall become usable only after the person confirms their email address through a link sent to it. | Must | Agreed | — | `DEC-018` | Email → area `NOTIF`. Staff approval of accounts is `Rejected` (`DEC-018`). |
| FR-ACC-007 | An email address shall belong to at most one account. Each person has one account, except team members, who may also hold labelled test accounts (FR-ACC-032), each with its own address. | Must | Agreed | — | New — proposed by Claude, to enforce one account per person (`DEC-010`) | *Amended by `DEC-166`.* |
| FR-ACC-008 | Every new account shall receive the *general user* role. | Must | Agreed | — | `DEC-010`, `DEC-015` | — |
| FR-ACC-009 | An account's personal profile shall hold only: email address, password, display name, age-confirmation record and, optionally, one linked school. It shall hold no health data and no category such as parent, teacher or pupil. Technical and security records (creation date, last sign-in, token version, email settings, consent records, email delivery status, test-account label, account state, suspension reason, pending new email address, failed sign-in count) are kept as stated in area `NFR`. | Must | Agreed | — | `DEC-011`, `DEC-020`; `D1:L0127` | *Amended by `DEC-134`.* *Amended by `DEC-166`.* |
| FR-ACC-010 | A general user shall be able to link at most one school, optionally, and change or remove it at any time. | Must | Agreed | BR-006 | `D1:L0135`; `DEC-020` | Used by area `DASH`. |
| FR-ACC-011 | No user's personal information (including display name, email and linked school) shall be shown to other users or to school representatives. | Must | Agreed | — | `D1:L0127`, `D2:L0392`; `DEC-011` | Staff: only administrators see account data (`DEC-140`). |
| FR-ACC-034 | A user shall be able to view all the data held about their own account and change their display name, their password (current password required) and their email address (the new address is verified as in FR-ACC-006). | Must | Agreed | — | `DEC-150`; NFR-010 | *Raised to Must by `DEC-171`.* |

### 1.3 Sign-in and credentials

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-012 | A person shall sign in once, with email and password, to use every role they hold; there are no separate school and user portals. | Must | Agreed | — | `DEC-010` | Replaces the two portals with shared credentials (`D1:L0141`). |
| FR-ACC-013 | A signed-in person shall be able to sign out. | Must | Agreed | — | New — proposed by Claude | — |
| FR-ACC-014 | A person shall be able to reset a forgotten password through a link sent to their email address. | Must | Agreed | — | New — proposed by Claude; v0 prototype shows "Forgot password?" (`A5` §9) | Email → area `NOTIF`. *Raised to Must by `DEC-134` (needed by FR-NOTIF-011).* |
| FR-ACC-015 | Passwords shall be at least 8 characters long. | Must | Agreed | — | New — proposed by Claude; v0 prototype (`A5` §9) | Password storage and session security → area `NFR`. *Also: at least 64 allowed, no composition rules, common and breached passwords refused, Argon2id (`DEC-122`).* *Covered by NFR-017; kept for traceability (`DEC-171`).* |

### 1.4 Roles

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-016 | Roles shall add to the *general user* role: a person with any role keeps all general-user capabilities. | Must | Agreed | — | `DEC-010` | — |
| FR-ACC-017 | An administrator shall be able to grant and remove the staff roles *editor*, *moderator*, *operator* and *administrator*. | Must | Agreed | — | `DEC-015` | Permissions of each role: roles and permissions matrix (`DEC-155`). |
| FR-ACC-018 | A person may hold several staff roles at the same time. | Must | Agreed | — | New — proposed by Claude; moderation "may overlap" with other teams early on (`D1:L0195`) | *Raised to Must by `DEC-171`.* |
| FR-ACC-019 | A moderator shall not be able to review a submission from the school they represent. | Must | Agreed | BR-003 | New — proposed by Claude (conflict of interest) | Applies to area `SUB`. *Raised to Must by `DEC-171`.* |
| FR-ACC-020 | The first administrator shall be created when the platform is installed, not through the public interface; the administrator role cannot be removed from the last remaining administrator. | Must | Agreed | — | New — proposed by Claude | — |
| FR-ACC-033 | A staff member shall be able to give up their own staff role, except the last administrator; the last administrator cannot delete their own account; an administrator can grant staff roles to themselves, and every such change is logged (FR-ADM-040). | Must | Agreed | — | `DEC-137`; FR-ACC-020, FR-ACC-029 | *Raised to Must by `DEC-171`.* |

### 1.5 School representatives

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-021 | An administrator shall be able to invite a person, by email address, to become the representative of a given school. | Must | Agreed | BR-003 | `D2:L0394`, `D1:L0129`; `DEC-016` | Invitation email → area `NOTIF`. |
| FR-ACC-022 | The invited person shall accept the invitation through a link; if they have no account they shall create one first (FR-ACC-003 to FR-ACC-006 apply). On acceptance they hold the *school representative* role for that school. | Must | Agreed | BR-003 | `DEC-016` | — |
| FR-ACC-023 | A person shall not be able to request or assign the *school representative* role to themselves. | Must | Agreed | BR-003 | `D1:L0129`; `DEC-016` | — |
| FR-ACC-024 | Before inviting a person, the administrator shall record on the invitation how they confirmed that the person is the school's person in charge — a method from the list of FR-ADM-026, the date and a note, optional except for the method "other"; each new invitation needs a new confirmation. | Must | Agreed | BR-003 | New — proposed by Claude; `CON-004` | The confirmation procedure itself happens outside the platform. *Methods set by `DEC-171`; raised to Must.* *Amended by `DEC-157`.* *Method list aligned with FR-ADM-026 by `DEC-179`.* *Note rule aligned with FR-ADM-026 by `DEC-181`.* |
| FR-ACC-025 | A school shall have at most one representative at a time, and a person shall represent at most one school. | Must | Agreed | — | `D1:L0128`; `DEC-017` | — |
| FR-ACC-026 | An administrator shall be able to remove the *school representative* role; to change representative, the administrator removes it from the current person and invites the new one. The ended assignment is kept with its start and end dates. | Must | Agreed | — | `DEC-010`, `DEC-017` | *Amended by `DEC-158`.* |
| FR-ACC-027 | A school representative shall act only for their own school and shall not see the list or details of individual users, including users linked to that school. | Must | Agreed | — | `D1:L0127`; `DEC-010`, `DEC-011` | Replaces "the school sees the list of linked students" (`D1:L0029`), `Rejected` by `DEC-011`. |
| FR-ACC-028 | After a change of representative, the school's submissions and other school content shall remain with the school and shall record which account submitted them. | Must | Agreed | BR-003 | New — proposed by Claude, following `DEC-017` | Applies to area `SUB`. |
| FR-ACC-037 | A representative who wants to step down shall ask by writing to the team's contact address given in the privacy notice or through the contact form, and an administrator removes the role (FR-ACC-026); access to "My school" ends at once with the role. The current representative sees earlier items as "submitted by the school's representative", without the account. | Must | Agreed | BR-002 | `DEC-149`; FR-ACC-011 | *Raised to Must and channel amended by `DEC-171`.* *"When it is open" removed by `DEC-182`.* |

### 1.6 Deletion and suspension

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-029 | A user shall be able to delete their own account. | Must | Agreed | — | `DEC-021`; `CON-001` | *Raised to Must by `DEC-171`.* |
| FR-ACC-030 | An administrator shall be able to suspend or delete an account. | Must | Agreed | — | `DEC-021` | E.g. abuse, or a person found to be under 16. *Administrators can also reinstate a suspended account (`DEC-117`).* *Same capability as FR-ADM-021; kept for traceability (`DEC-171`).* |
| FR-ACC-035 | A suspended account shall not be able to sign in and shall see a suspension message; it keeps its roles and published content and may request deletion by writing to the team's contact address given in the privacy notice or through the contact form; reinstatement restores everything. | Must | Agreed | — | `DEC-151`; FR-ADM-023, NFR-019 | *Raised to Must and channel amended by `DEC-171`.* *"When it is open" removed by `DEC-182`.* |
| FR-ACC-031 | When an account is deleted, its profile data shall be erased; its published feedback reports and opinions shall be kept but anonymised; its school's submissions shall remain with the school; its article ratings, flags, reviews, help-request answers and content versions are kept without any link to the account; its pending connection requests, the contact messages it sent and its alert log entries are deleted; only a pseudonymous internal identifier remains, in audit entries and consent records (FR-ADM-042, NFR-015). | Must | Agreed | — | `DEC-021` | Retention and anonymisation rule → area `NFR`. *Anonymisation rule: NFR-059 (`DEC-134`).* *Amended by `DEC-159`.* *Raised to Must by `DEC-171`.* |

### 1.7 Demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ACC-032 | The demonstrator shall provide labelled test accounts for each role: general user, school representative, editor, moderator, operator and administrator; a team member may hold several of them besides their own account (exception to one account per person, FR-ACC-007). | Must | Agreed | BR-008 | `DEC-002`; Vision & Scope §4.2 | *Partner reviewers: non-staff test accounts plus guided demonstrations (`DEC-108`).* *The school-representative role is held only within a demonstration session (`DEC-115`, FR-ADM-035).* *Amended by `DEC-166`.* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ACC-036 | Administrators shall create and label the test accounts; an account registered in demonstrator mode with an allow-listed address is labelled as a test account automatically (NFR-001); only staff mark items as Sample (FR-ADM-038). | Must | Agreed | BR-008 | `DEC-153` | *Applies when demonstrator mode is on (FR-ACC-038).* *Amended by `DEC-183`.* |
| FR-ACC-038 | The demonstrator-only mechanisms shall form one *demonstrator mode*, switched on or off by configuration; with it off, the platform serves real users without code changes. They include labelled test accounts, demonstration sessions, Sample labels, the demonstrator band, forms limited to test accounts and allow-listed addresses, the email allow-list and the request not to be indexed; the rows tagged "Applies when demonstrator mode is on" form the complete set, whatever their priority (a tagged row that is not Must applies in demonstrator mode once it is built). | Must | Agreed | BR-008 | `DEC-171`; SC-6, `DEC-170` | *Amended by `DEC-181`, `DEC-182`.* |

### 1.8 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Three account types: School, Student, Admin (`D1:L0025`, `D3:L0007–L0009`) | Replaced by one account + roles | `DEC-010` |
| One School account per school, plus a Student account for the person in charge on the same email (`D1:L0128–L0129`) | Replaced by one personal account + representative role | `DEC-010`, `DEC-017` |
| School and Student portals with the same email and password (`D1:L0141`) | Replaced by one sign-in | `DEC-010` |
| School dashboard lists linked students (`D1:L0029`, D1 proposal) | Rejected | `DEC-011` |
| Facility-based registration with contact person (v0 prototype) | Rejected | `DEC-001`, `DEC-010` |
| New accounts wait for staff approval (v0 prototype) | Rejected | `DEC-018` |

### 1.9 Questions moved to other areas

| Question | Area |
|---|---|
| Does the feedback form collect a visitor's contact details; what is "as a pupil, teacher or admin" (`D1:L0033`)? | `FBK` |
| Which email is shown when a school accepts a help request (`D1:L0089–L0090`, `D3:L0135`)? | `HELP` |
| Do schools, providers, experts and the research team author content through an account (`D1:L0094–L0096`)? | `HBK` |
| Where does a person land after sign-in; can they still open the public home (`D1:L0026–L0027`, `D1:L0038`)? | `HOME`, `DASH` |
| Do reactions on handbook articles also require an account (`D1:L0098`)? | `HBK` |
| Account-related emails (verification, invitation, password reset) and their channel | `NOTIF` |
| Data controller, impact assessment, hosting location, retention, password storage, staff account protection, expected number of users (`D4:L0089`) | `NFR` |
| Meaning of review "in rotation" (`D1:L0030`) | `ADM` |

---

## 2. SCH — School records

Decisions: `DEC-005`, `DEC-006`, `DEC-008`, `DEC-011`, `DEC-012`,
`DEC-022`–`DEC-026`; constraints `CON-003`, `CON-004`, `CON-005`.
Candidates gathered from all sources (76 source statements, 17
decision-implied, 24 questions):
[`sources/register/SCH_candidates.md`](sources/register/SCH_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24** (FR-SCH-012 is agreed but `Deferred`).

### 2.1 School record

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-001 | Each school record shall hold: official name, full address, ward/commune, school level, ownership type and location (latitude, longitude); and, optionally, the school's general email address and phone number. | Must | Agreed | BR-002 | `D3:L0029–L0036`, `D3:L0010–L0011`; `DEC-005`, `DEC-026` | — |
| FR-SCH-002 | The school level shall be one of primary (tiểu học), lower-secondary (THCS) or upper-secondary (THPT); preschools, universities and vocational schools cannot be recorded. | Must | Agreed | BR-002 | `DEC-005` | Preschools `Deferred`. |
| FR-SCH-003 | The ownership type shall be one of public (công lập), private (tư thục) or international (quốc tế), recorded separately from the school level. | Must | Agreed | BR-002 | `D3:L0034`; `DEC-005` | — |
| FR-SCH-004 | The ward/commune shall be one of Hanoi's 126 units in force since 2025-07-01; no district is recorded. | Must | Agreed | — | `CON-003` | Replaces "Quận/huyện" (`D3:L0033`). |
| FR-SCH-005 | School names and ward/commune names shall keep their Vietnamese form. | Must | Agreed | — | `DEC-012` | — |
| FR-SCH-006 | A school record may hold the official school code (mã trường), unique when present, used to match records when the official list is imported. | Must | Agreed | — | New — proposed by Claude; `A6` Item 6 | *Amended by `DEC-158`.* *Raised to Must by `DEC-189` (used by FR-ADM-027).* |
| FR-SCH-007 | Schools of the "dân lập" type shall be recorded with the ownership type *private*. | Should | Agreed | — | New — proposed by Claude; `D1:L0012`, `A6` Item 6 | — |
| FR-SCH-008 | A school teaching several levels (trường liên cấp) shall be recorded as one school record per level. | Should | Agreed | — | New — proposed by Claude, following `DEC-017` (one representative per school) | — |

### 2.2 Participating schools and the official list

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-009 | A school shall become a *participating school* when a school representative first accepts an invitation for it; the date is recorded and the school stays participating until it is deactivated. Outside demonstrator mode, only participating schools appear on the school map. | Must | Agreed | BR-002 | `DEC-006`, `DEC-023` | Demonstrator exception: FR-SCH-024. *A school stays participating while it temporarily has no representative, e.g. during a change of representative (FR-ACC-026; `DEC-134`).* *Amended by `DEC-158`.* *Wording aligned with demonstrator mode by `DEC-181`.* |
| FR-SCH-010 | A school record shall exist independently of any representative: it is created before a representative is invited and remains when the representative changes. | Must | Agreed | — | `DEC-016`, `DEC-017` | — |
| FR-SCH-011 | An administrator shall be able to create, edit, deactivate and reactivate school records. A deactivated school disappears from the map; its submissions are kept; its representative keeps the role but cannot use "My school"; its pending invitation is revoked, its pending help requests are withdrawn and its users' links become inactive. Reactivation restores the representative's access and the links. | Must | Agreed | — | `DEC-015`, `DEC-022`; deactivation is New — proposed by Claude | *Amended by `DEC-165`.* |
| FR-SCH-012 | An administrator shall be able to import the official school list when a partner provides it; imported schools are not participating until they have a representative. | Won't | Deferred | BR-002 | `D1:L0076`; `DEC-006`, `DEC-023` | Later milestone, depends on `ASM-003`. |

### 2.3 Editing and review

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-013 | A school representative shall be able to propose changes to their school's record (FR-SCH-001) and withdraw a pending proposal; a school has at most one pending proposal, reviewed as a whole, and a proposed change becomes public only after a moderator approves it. | Must | Agreed | BR-003 | `D1:L0128`, `D1:L0080`; `DEC-022` | Review workflow → area `SUB`. *Amended by `DEC-165`.* |
| FR-SCH-014 | An administrator shall be able to change a school record directly, without review. | Must | Agreed | — | `DEC-022` | — |
| FR-SCH-015 | A school's location shall come from official data or be set by the school representative placing a pin on the map (a proposed change under FR-SCH-013). Google Geocoding shall not be used. | Must | Agreed | — | `D3:L0040`; `DEC-006`, `CON-005` | The location also gives the nearest monitoring station → area `AQ`. |

### 2.4 School situation

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-016 | Each school shall have a school situation with six items: number of classrooms with an air purifier (number); air-quality monitoring method (one or both of on-site and online, or none); indoor exercise facilities (yes / no); written air-quality policy (yes / no); number of pupils sensitive to air pollution (aggregate number); difficulties and support needs (long text). | Must | Agreed | BR-003, BR-006 | `D3:L0056–L0063`; `DEC-024` | *Amended by `DEC-165`.* *Monitoring method clarified by `DEC-188`.* |
| FR-SCH-017 | A school representative shall complete the school situation before sending the school's first progress submission. | Must | Agreed | BR-003 | `D2:L0023`, `D3:L0056`; `DEC-024` | — |
| FR-SCH-018 | Each change to the school situation, including its first completion, shall be sent as a *school-situation change* holding all six items, separate from any submission, and reviewed by a moderator before it is used. | Must | Agreed | BR-003 | `D3:L0072`; `DEC-024` | Review workflow → area `SUB`. *Amended by `DEC-157`, `DEC-165`.* |
| FR-SCH-019 | The school situation shall be visible only to moderators, operators and the school's own representatives; it is used for daily recommendations and is never public. *(Amended by `DEC-033`: no longer an input to the completion score.)* | Must | Agreed | BR-006 | `D3:L0064–L0067`; `DEC-024`, `DEC-008` | *Amended by `DEC-139`.* |
| FR-SCH-020 | Figures about pupils in the school situation shall be anonymous aggregate figures only. | Must | Agreed | — | `D3:L0062`; `DEC-011` | — |

### 2.5 Public school information

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-021 | The public school information shall be: name, address, ward/commune, school level, ownership type, location and, when available, the school's general email address and phone number. | Must | Agreed | BR-002 | `DEC-026` | School page layout → area `MAP`. |
| FR-SCH-022 | A school's general email and phone shall be the school's own contacts, never a named person's. | Must | Agreed | — | `DEC-026`; `CON-001` | — |

### 2.6 Demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SCH-023 | The demonstrator shall use real Hanoi schools with publicly available information only; every solution group shows *not reported*, and no sample progress, school situation or difficulty is attached to a real school. | Must | Agreed | BR-008 | `DEC-025`; `CON-004` | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-SCH-024 | In the demonstrator, real schools shall appear on the school map although they have no representative. | Must | Agreed | BR-008 | `DEC-025` | Exception to FR-SCH-009. *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-SCH-025 | For a live demonstration, an administrator shall be able to assign a test school representative to a real school, and afterwards delete everything created during the session, returning the school to *not reported*. | Must | Agreed | BR-008 | `DEC-025` | *Through a demonstration session; test accounts receive the role directly (`DEC-106`, `DEC-115`).* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-SCH-026 | While it exists, data created during a live demonstration shall be labelled as sample. | Must | Agreed | BR-008 | New — proposed by Claude; `DEC-002` (SC-2) | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-SCH-027 | Each real school's public information shall be compiled from publicly available sources, and each record shall note its source; a general email or phone is included only if the school itself publishes it. | Must | Agreed | BR-008 | New — proposed by Claude; `CON-004`, `CON-005` | — |
| FR-SCH-028 | School data shall not be collected by automated crawling of websites. | Should | Agreed | — | New — proposed by Claude; `D3:L0038`, `A6` Item 6 (legal and quality risk) | Manual compilation (FR-SCH-027) remains allowed. |

### 2.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| The map shows every school registered with the Sở GD&ĐT (`D1:L0076`) | Later milestone, after import | `DEC-006`, `DEC-023` |
| District (quận/huyện) as a school attribute (`D3:L0033`) | Replaced by ward/commune | `CON-003` |
| Google Geocoding to obtain coordinates (`D3:L0040`) | Rejected | `DEC-006`, `CON-005` |
| Universities and vocational schools (`D4:L0005`) | Out of scope | `DEC-005` |
| School situation shown at each map point (`D2:L0013–L0020`) | Rejected; internal only | `DEC-024` |
| Air quality "at the linked school" (`D1:L0135`) | Replaced by nearest station | `DEC-009` |
| Facility size, daily occupancy, description (v0 prototype) | Not carried over | `DEC-001` |
| Sample schools in the demonstrator (`DEC-006` as first written) | Replaced by real schools, public information only | `DEC-025` |

### 2.8 Questions moved to other areas

| Question | Area |
|---|---|
| Which inputs and formula for the completion score (`D3:L0065`)? | `SUB`, `ADM` |
| What do map marker colours encode (`D3:L0066`)? | `MAP` |
| Show the date of the last verified update; keep a history of the school situation? | `SUB`, `MAP` |
| Which schools can a general user choose as linked school? | `DASH` |
| Which contact is used when a school accepts a help request (`D1:L0089`)? | `HELP` |
| KPIs "registered schools", "share with purifiers/monitoring" (`D3:L0126–L0127`) | `ADM` |

---

## 3. SUB — School progress submission and review

Decisions: `DEC-007`, `DEC-008`, `DEC-011`, `DEC-015`, `DEC-022`, `DEC-024`,
`DEC-025`, `DEC-027`–`DEC-034`; constraints `CON-001`, `CON-004`, `CON-007`,
`CON-008`. Candidates gathered from all sources (97 source statements, the
full per-group questionnaire inventory of the earliest draft, 21
decision-implied, 29 questions):
[`sources/register/SUB_candidates.md`](sources/register/SUB_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24** (FR-SUB-003 is agreed but `Deferred`).

### 3.1 Solution groups

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-001 | The system shall hold the list of solution groups, initially the six groups of `DEC-007`, each with a name, a description and a display order, group 1 keeping a fixed marker as the response-scenario group; an administrator shall be able to add, rename, edit, retire and reinstate groups, except that group 1 cannot be retired; a reinstated group shows each school's last approved status again. | Must | Agreed | BR-002, BR-003 | `D1:L0068–L0074`; `DEC-007` | *Amended by `DEC-157`, `DEC-165`.* *Group 1 and reinstatement amended by `DEC-189`.* |
| FR-SUB-002 | A retired solution group shall no longer appear in submissions, on the map or in the completion score; its past submissions and history are kept; pending group updates on it are closed as *withdrawn by the system*, its help offers and success stories are hidden, and open help requests on it stay open. | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-165`.* *Raised to Must by `DEC-172` (needed by Must rows).* |
| FR-SUB-003 | The detailed per-group questionnaires of the earliest draft (including the group 1 scenario template and questions for groups 5 and 6) are postponed until experts complete them. | Won't | Deferred | BR-003 | `D2:L0027–L0061`; `DEC-027`; `CON-007` | Inventory kept in the candidates file. |

### 3.2 Submission

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-004 | A school representative shall be able to send a submission for their own school covering one or more solution groups. | Must | Agreed | BR-003 | `D2:L0414–L0416`; `DEC-028`; FR-ACC-027 | — |
| FR-SUB-005 | For each group in a submission — a *group update*, at most one per group — the representative shall state *implemented* or *not yet implemented* and may add a note (advice, lessons learned). | Must | Agreed | BR-003 | `D2:L0417`, `D2:L0443`; `DEC-027` | *Amended by `DEC-157`, `DEC-158`.* |
| FR-SUB-006 | For a group stated *not yet implemented*, the representative may add a difficulty report (FR-SUB-019). | Must | Agreed | BR-003 | `D2:L0427–L0436`; `DEC-031` | — |
| FR-SUB-007 | The representative may attach documents or images to a group in a submission. | Must | Agreed | BR-002, BR-003 | `DEC-034` | File types, size, storage → area `NFR`. *Raised to Must by `DEC-172` (needed by Must rows).* |
| FR-SUB-008 | A school's first progress submission shall be possible only once a school-situation change is pending or approved (it need not yet be approved); a rejected school-situation change does not unlock it. | Must | Agreed | BR-003 | `DEC-024`, FR-SCH-017; "sent, not approved" is New — proposed by Claude | Avoids blocking the school on review delays. *Amended by `DEC-165`.* |
| FR-SUB-009 | The representative shall see every submission of the school with, for each group, its review state, the moderator's reason (if any) and the dates of sending and review. | Must | Agreed | BR-003 | `D2:L0410–L0411`; `DEC-029` | — |
| FR-SUB-010 | The representative shall be able to withdraw a submission while it is *pending* (while any of its group updates is pending); only the group updates still pending are withdrawn, and decided ones are kept. | Could | Agreed | — | New — proposed by Claude | *Amended by `DEC-165`.* |
| FR-SUB-011 | Each submission shall record the date it was sent. | Must | Agreed | — | `D3:L0073` | Submitting account: FR-ACC-028. |

### 3.3 Group status and completion score

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-012 | For each current solution group, each school shall have a public group status — *implemented (verified)*, *not yet implemented* or *not reported* — set only by approved submissions. | Must | Agreed | BR-002 | `D1:L0083–L0084`; `DEC-008`, `DEC-030` | Display → area `MAP`. |
| FR-SUB-013 | A group with no approved submission shall show *not reported*. | Must | Agreed | BR-002 | `DEC-030` | Replaces the default "Chưa" (`D2:L0024`, `D2:L0417`). |
| FR-SUB-014 | While a new submission for a group is not approved, the group's last verified status shall stay public. | Must | Agreed | BR-002 | `DEC-029` | — |
| FR-SUB-015 | The approved note and attachments of an *implemented* group shall be public with its status; notes of a *not yet implemented* group shall be visible only to moderators and the school's own representatives, and its difficulty reports as FR-SUB-020. | Must | Agreed | BR-002 | `D2:L0443`; `DEC-031`, `DEC-034`; visibility split is New — proposed by Claude | *Amended by `DEC-139`.* |
| FR-SUB-016 | A school's completion score shall be the number of current groups with *implemented (verified)* status divided by the number of current groups, as a percentage, shown publicly. | Must | Agreed | BR-002 | `D3:L0065`; `DEC-033` | Display → area `MAP`. *Raised to Must by `DEC-134` (needed by FR-MAP-008, FR-MAP-009, FR-MAP-020).* |
| FR-SUB-017 | The public shall see, for each group, the date of its last approved update. | Must | Agreed | BR-002 | New — proposed by Claude; `D1:L0059` ("recently implemented") | *Raised to Must by `DEC-172` (needed by Must rows).* |
| FR-SUB-018 | The system shall keep the history of submissions, reviews and past group statuses, visible to staff. | Must | Agreed | — | New — proposed by Claude | *Which staff: roles and permissions matrix (`DEC-141`).* *Raised to Must by `DEC-172` (needed by Must rows).* |

### 3.4 Difficulty reports

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-019 | A difficulty report shall hold one or more of the categories staffing, information, time, facilities, permits, finance, and an optional description. | Must | Agreed | BR-003 | `D2:L0429–L0436`, `D3:L0085`; `DEC-031` | *Initial list; administrators manage it (`DEC-112`, FR-ADM-031).* |
| FR-SUB-020 | Difficulty reports shall be visible only to operators, moderators and the school's own representatives, and never public; administrators see only counts (FR-ADM-044). | Must | Agreed | — | `D1:L0172`; `DEC-031` | *Amended by `DEC-139`.* |
| FR-SUB-021 | Operators shall be able to see all difficulty reports and record their follow-up with the school (open, contacted, closed), with a dated log of notes. | Must | Agreed | BR-003 | `D1:L0172`, `D1:L0193`; `DEC-031`; follow-up states are New — proposed by Claude | *Amended by `DEC-165`.* *Raised to Must by `DEC-172` (needed by Must rows).* |
| FR-SUB-022 | A difficulty report shall reach operators when the submission is sent, without waiting for review, and stays with them whatever the outcome of the review; resending the group update with changes updates it. | Must | Agreed | BR-003 | New — proposed by Claude | It is staff-only, so review adds nothing. *Amended by `DEC-165`.* *Raised to Must by `DEC-172` (needed by Must rows).* |
| FR-SUB-023 | The form shall remind the representative not to include personal data in notes and descriptions. | Should | Agreed | — | New — proposed by Claude; `DEC-011`, `CON-001` | — |

### 3.5 Review

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-024 | A moderator shall review each group of a submission separately and either approve it, request changes or reject it; for *changes requested* and *rejected* the moderator writes a reason. | Must | Agreed | BR-003 | `D1:L0080`, `D3:L0079`; `DEC-028`, `DEC-029` | Conflict of interest: FR-ACC-019. |
| FR-SUB-025 | Review states shall be *pending*, *approved*, *changes requested* and *rejected*. | Must | Agreed | — | `D3:L0055`, `D3:L0074`; `DEC-029` | — |
| FR-SUB-026 | After *changes requested* or *rejected*, the representative shall be able to edit and resend the same item; it returns to *pending*, and the next decision is recorded as a new review, keeping the earlier ones. | Must | Agreed | BR-003 | `DEC-029` | *Amended by `DEC-157`.* |
| FR-SUB-027 | Every declaration — *implemented* and *not yet implemented* — shall become public only after approval. | Must | Agreed | BR-002 | `D2:L0026`; `DEC-030` | — |
| FR-SUB-028 | The same review workflow shall apply to the group updates of a submission, to school-situation changes (FR-SCH-018), which are separate review items and not part of a submission, and to proposed school-record changes (FR-SCH-013). | Must | Agreed | BR-003 | `D3:L0072`; `DEC-022`, `DEC-024` | Success stories → area `HBK`. *Amended by `DEC-157`.* |
| FR-SUB-029 | Each review shall record the moderator and the date. | Must | Agreed | — | `D3:L0075–L0076` | — |
| FR-SUB-030 | Moderators shall check that an item is plausible, contains no serious error or abuse, and that notes and attachments contain no personal data. | Must | Agreed | BR-003 | `D1:L0195`; `DEC-011`, `DEC-034` | — |
| FR-SUB-031 | For solution group 1, a moderator may record an internal note on whether the response scenario is consistent with CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV; the note is never public and is not presented as certification. | Should | Agreed | BR-003 | `D2:L0031`; `DEC-032`; `CON-004`, `CON-008` | — |
| FR-SUB-032 | Checks done outside the platform (phone call, school visit) may be noted by the moderator with method and date. | Could | Agreed | — | `D2:L0022`, `D1:L0203`; New — proposed by Claude | — |
| FR-SUB-033 | "Verified" shall mean approved in the platform's review; it is never presented as certification by an authority. | Must | Agreed | — | `D1:L0241`; `DEC-003` | `CON-004`. |

### 3.6 Demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-SUB-034 | In a live demonstration, a test representative on a real school shall be able to send a submission and a test moderator approve it, so the map shows the verified status; afterwards every submission, review, difficulty report and attachment created is deleted (FR-SCH-025) and labelled as sample while it exists (FR-SCH-026). | Must | Agreed | BR-008 | `DEC-025`; SC-1 | *Applies when demonstrator mode is on (FR-ACC-038).* |

### 3.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Default "Chưa" for groups with no update (`D2:L0024`, `D2:L0417`) | Rejected; *not reported* | `DEC-030` |
| Per-criterion status not_submitted / pending / approved / rejected (`D3:L0045–L0055`) | Split into group status and review state | `DEC-029`, `DEC-030` |
| Review queue pending / in_review / approved / rejected (`D3:L0074`) | Replaced | `DEC-029` |
| Four levels bad / moyen / good / excellent (`D1:L0078`) | Rejected | `DEC-008` |
| Operations board approves updates (`D1:L0144`, `D1:L0147`) | Moderator reviews | `DEC-015` |
| BQL marks "meets the city minimum standard" (`D2:L0031`) | Internal note against Hanoi directives | `DEC-032` |
| "No mandatory regulation or minimum standard exists" (`D1:L0138`) | Outdated since Dec 2025 | `CON-008` |
| Lessons learned required when "Đã" (`D2:L0026`) | Optional note | `DEC-027` |
| One data table per criterion (`D3:L0046–L0051`) | Administrator-editable list of groups | `DEC-007` |
| Detailed per-group questionnaires (`D2:L0027–L0061`) | Deferred | `DEC-027` |
| Completion score internal only (`DEC-008` as first written) | Public | `DEC-033` |

### 3.8 Questions moved to other areas

| Question | Area |
|---|---|
| Help offers from schools with an implemented group (`D2:L0026`, `D3:L0087–L0089`) | `HELP` |
| Success stories: content, review by moderator or editor, comments (`D3:L0101–L0106`) | `HBK` |
| Where the representative submits and tracks (map module vs dashboard, `D1:L0027–L0029`) | `MAP`, `DASH` |
| Notifications: new submission to moderators; approval, changes requested or rejection to the school | `NOTIF` |
| Review "in rotation"; staff dashboard of pending submissions; KPIs (`D1:L0030`, `D3:L0128–L0130`) | `ADM` |
| Which school-situation and group data feed KPIs ("share with purifiers / monitoring") | `ADM` |

---

## 4. MAP — School map and school page

Decisions: `DEC-006`–`DEC-009`, `DEC-013`, `DEC-020`, `DEC-023`, `DEC-025`,
`DEC-026`, `DEC-029`, `DEC-030`, `DEC-033`, `DEC-035`–`DEC-042`;
constraints `CON-003`, `CON-004`, `CON-005`. Candidates gathered from all
sources (86 source statements, 19 decision-implied, 29 questions):
[`sources/register/MAP_candidates.md`](sources/register/MAP_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24.**

### 4.1 Map content

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-001 | The school map shall show each participating school as a marker at its location; deactivated schools are not shown. | Must | Agreed | BR-002 | `D1:L0076`, `D1:L0031`; `DEC-023`; FR-SCH-011 | Demonstrator: real schools without representative (FR-SCH-024). |
| FR-MAP-002 | The map shall use OpenStreetMap data and display its attribution. | Must | Agreed | — | `D2:L0011` (reference layout); `CON-005` | Tile provider and its usage terms → area `NFR`. |
| FR-MAP-003 | At low zoom levels, nearby markers shall be grouped into clusters showing their count. | Should | Agreed | — | `D2:L0011` (reference layout, `A2` §7) | — |
| FR-MAP-004 | The map shall state that it shows participating schools only, is not a complete list of Hanoi schools, and is run by an independent platform. | Must | Agreed | — | `DEC-042`; `DEC-003`, `DEC-023` | — |
| FR-MAP-005 | In the demonstrator, each real school shall be labelled "Public information only — this school does not report on the platform". | Must | Agreed | BR-008 | `DEC-042`, `DEC-025` | *During a live demonstration, session data is visible to test accounts and staff only (`DEC-107`).* *Applies when demonstrator mode is on (FR-ACC-038).* |

### 4.2 Markers and legend

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-006 | A school's marker colour shall reflect its completion score in four bands (1–33 %, 34–66 %, 67–99 %, 100 %), and the marker also shows the percentage as text; a school with no verified group uses the marker of FR-MAP-007. | Must | Agreed | BR-002 | `D3:L0066`; `DEC-035` | *Raised to Must by `DEC-173` (needed by Must rows).* *Bands set by `DEC-187` (wireframes).* |
| FR-MAP-007 | The marker palette shall be clearly different from the air-quality (pollution level) colours, and a school with no verified group shall use a distinct "No verified group yet" marker rather than the lowest-score colour. | Must | Agreed | — | New — proposed by Claude; `D1:L0044–L0047`; Vision & Scope risk 6 | *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-MAP-008 | A legend shall explain the marker colours, the three group statuses, the completion score and what "verified" means. | Must | Agreed | BR-002 | New — proposed by Claude; FR-SUB-033 | — |

### 4.3 List, search and location

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-009 | Next to the map, a list shall show the schools matching the current filters, with the number of results; each card shows name, ward/commune, school level, ownership type and completion score. | Must | Agreed | BR-002 | `D2:L0011` (reference layout); `DEC-036`, `DEC-039` | — |
| FR-MAP-010 | Selecting a card shall highlight its marker, and selecting a marker shall highlight its card. | Should | Agreed | — | `D2:L0011` (reference layout, `A2` §7) | — |
| FR-MAP-011 | The list shall be sorted by school name (A→Z); once "locate me" (FR-MAP-014) is built, it can also be sorted by distance from the shared location. | Must | Agreed | — | `DEC-039` | *Amended by `DEC-183`: no place search (CON-005), so distance sorting depends on FR-MAP-014.* |
| FR-MAP-012 | No public view shall sort or rank schools by completion score. | Must | Agreed | — | `DEC-039`; Vision & Scope risk 6 | — |
| FR-MAP-013 | Users shall be able to search schools by name, address and ward/commune, without needing Vietnamese diacritics. | Must | Agreed | BR-002 | `D1:L0078`; New — proposed by Claude (fields, diacritics); `DEC-012` | Searching any place would need a geocoding service (`CON-005`). |
| FR-MAP-014 | A "locate me" control may centre the map on the user's position; the position is used only in the browser and never stored or sent. | Could | Agreed | — | `D2:L0011` (reference layout); New — proposed by Claude; `CON-001` | — |

### 4.4 Filters

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-015 | Users shall be able to filter schools by solution group and group status (*implemented (verified)*, *not yet implemented*, *not reported*), combining several groups. | Must | Agreed | BR-002 | `D1:L0079`; `DEC-008`, `DEC-030` | — |
| FR-MAP-016 | When several groups are selected, a school matches only if it matches every selected group; several statuses selected for one group match any of them. | Must | Agreed | — | New — proposed by Claude | "Schools that completed one or more groups" (`D1:L0079`). *Raised to Must by `DEC-187` (needed by FR-MAP-015).* |
| FR-MAP-017 | Users shall be able to filter by school level, ownership type and ward/commune. | Should | Agreed | BR-002 | `DEC-037`; `CON-003` | — |
| FR-MAP-018 | Users shall be able to filter by completion score range. | Should | Agreed | BR-002 | `DEC-037` | — |

### 4.5 School page

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-019 | Each school shall have a public page with its own shareable address (URL). | Must | Agreed | BR-002 | `D1:L0078`; URL is New — proposed by Claude | — |
| FR-MAP-020 | The school page shall show the public school information (FR-SCH-021) and the completion score written as "x of y groups verified (z %)", or "No verified group yet" when x is 0. | Must | Agreed | BR-002 | `DEC-033`, `DEC-036`; wording is New — proposed by Claude | — |
| FR-MAP-021 | For each current solution group, the school page shall show its group status, the date of its last approved update and, for *implemented (verified)* groups, the approved note and attachments. | Must | Agreed | BR-002 | FR-SUB-012, FR-SUB-015, FR-SUB-017 | — |
| FR-MAP-022 | The school page shall show the nearest monitoring station, its distance and its latest hourly value, labelled with source, index and time. | Must | Agreed | BR-001 | `DEC-038`, `DEC-009` | Data → area `AQ`. |
| FR-MAP-023 | Clicking a marker shall open a popup with the school's name, level, ownership type, completion score and a link to its page. | Should | Agreed | BR-002 | `DEC-036` | — |
| FR-MAP-024 | Clicking a solution group on a school page may open the map filtered to schools where that group is *implemented (verified)*. | Could | Agreed | BR-002 | `D2:L0021` (A); New — proposed by Claude | — |
| FR-MAP-025 | The map and school pages shall show only verified information; pending, changes-requested and rejected items are never shown. | Must | Agreed | BR-002 | `D1:L0031`; `DEC-029` | — |

### 4.6 Signed-in users and representatives

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-MAP-026 | A signed-in general user shall be able to set a school as their linked school from its page; their linked school is highlighted on the map for them only. | Must | Agreed | BR-006 | `DEC-041`, `DEC-020` | *Raised to Must by `DEC-181` (consistency review).* |
| FR-MAP-027 | A school representative shall have a "My school" area to send submissions, track reviews, complete the school situation and propose changes to the school record including the map pin; their school's page shows a shortcut to it. | Must | Agreed | BR-003 | `D2:L0414`, `D1:L0027`; `DEC-040` | — |

### 4.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Progress on four levels bad / moyen / good / excellent; filter by level (`D1:L0078–L0079`) | Rejected | `DEC-008` |
| Marker colours from the school situation (`D3:L0066`) | Replaced by completion score | `DEC-035`, `DEC-024` |
| Every school registered with the Sở GD&ĐT on the map (`D1:L0076`) | Later milestone | `DEC-006`, `DEC-023` |
| School situation shown at each school point (`D2:L0013–L0020`) | Rejected | `DEC-024` |
| Real-time air-quality overlay; filter by air-quality metrics (`D4:L0025–L0026`) | Rejected | `DEC-038` |
| Per-school AQI, district filter, "best practices" filter (v0 prototype) | Rejected | `DEC-009`, `CON-003`, `DEC-007` |
| Click the published email of the person in charge (`D1:L0089`) | Replaced | `DEC-026`, area `HELP` |
| "List the pros and cons of the map" (`D3:L0041`) | Closed: OpenStreetMap map | `CON-005` |

### 4.8 Questions moved to other areas

| Question | Area |
|---|---|
| Help-request entry on the school page; who can see it; help offers shown on the page (`D1:L0089–L0090`, `D1:L0133`) | `HELP` |
| Links from a school page to its success stories and to handbook articles (`D1:L0085–L0088`) | `HBK` |
| Home highlights of schools that "just implemented" a solution (`D1:L0059`) | `HOME` |
| Mobile layout, accessibility of colours and statuses, performance, map tile provider terms | `NFR` |
| Site-wide help or contact widget (`D2:L0011` reference layout) | `FBK`, `NFR` |

---

## 5. AQ — Air-quality data

Shared by the public home (M1), school pages (M2) and the personal dashboard
(M6). Decisions: `DEC-002`, `DEC-003`, `DEC-009`, `DEC-012`, `DEC-038`,
`DEC-043`–`DEC-051`; constraints `CON-002`, `CON-007`, `CON-008`.
Candidates gathered from all sources (99 source statements, 21
decision-implied, 30 questions):
[`sources/register/AQ_candidates.md`](sources/register/AQ_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24** (FR-AQ-023 and FR-AQ-024 are agreed but
`Deferred`).

### 5.1 Index, levels and sources

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-AQ-001 | VN_AQI (Decision 1459/QĐ-TCMT) shall be the reference index; data from the official source is shown in VN_AQI. | Must | Agreed | BR-001 | `DEC-009`; `CON-002` | — |
| FR-AQ-002 | Until an official data agreement exists, the system shall use AQICN as interim source. | Must | Agreed | BR-001, BR-008 | `D3:L0016`; `DEC-043` | IQAir as primary source is `Rejected`. |
| FR-AQ-003 | Values from the interim source shall be shown in US AQI, labelled "US AQI — AQICN", never presented as VN_AQI and never converted. | Must | Agreed | BR-001 | `DEC-044` | — |
| FR-AQ-004 | Each value shall show its pollution level (label and colour) in its own index: the six VN_AQI bands of Decision 1459 for VN_AQI; the US EPA categories for US AQI. | Must | Agreed | BR-001 | `D1:L0044–L0047`; `DEC-044` | Colours differ from the school-marker palette (FR-MAP-007). |
| FR-AQ-005 | Values from different sources shall never be combined (averaged, fused or weighted) into one value. | Must | Agreed | — | `D3:L0018`; `DEC-009` | Statistical fusion is `Rejected`. |
| FR-AQ-006 | Wherever interim data is shown, the attribution required by its provider (WAQI and the originating agency) shall be displayed. | Must | Agreed | — | `CON-002`; `A6` Item 2 | — |
| FR-AQ-007 | Before AQICN data appears on an online demonstrator, WAQI shall have been notified. | Must | Agreed | BR-008 | `DEC-050` | Precondition for going online. |

### 5.2 Readings and refresh

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-AQ-008 | The system shall fetch air-quality data at least hourly and show the latest hourly value of each station. | Must | Agreed | BR-001 | `D1:L0135`; `DEC-009` | Replaces 10–15 min (`D3:L0017`), daily (`D1:L0043`), "real-time" (`D1:L0019`). |
| FR-AQ-009 | Each stored reading shall record its source, index, station, station type, station location, time of measurement and averaging period (when known), and pollution levels, US EPA category descriptions and air-quality sources shall be stored reference data, not fixed in code, so that the official feed can replace the interim source without rework. | Must | Agreed | BR-001 | New — proposed by Claude; `DEC-002`, `DEC-009` | *Amended by `DEC-157`.* |
| FR-AQ-010 | The system shall store every parameter the source provides (AQI, PM2.5, PM10, O3, NO2, SO2, CO, temperature, humidity, dominant pollutant); a reading without an AQI value is not used. | Should | Agreed | BR-001 | `D3:L0019–L0025` | — |
| FR-AQ-011 | Displays shall show the AQI, its level, the dominant pollutant and, where available, PM2.5 and PM10. | Should | Agreed | BR-001 | `D3:L0020–L0021`; New — proposed by Claude (selection) | — |
| FR-AQ-012 | Each value shall show the source's time of measurement, in Hanoi time, and the averaging period when known. | Must | Agreed | BR-001 | Vision & Scope SC-3; `A6` Item 4; New — proposed by Claude (format) | — |
| FR-AQ-013 | The interface shall not describe air-quality values as "live" or "real-time"; it states "hourly" and the time. | Should | Agreed | — | New — proposed by Claude, following `DEC-009` | — |

### 5.3 Stations and nearest station

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-AQ-014 | For each school with a location, the system shall determine its nearest monitoring station of any type, and show the station's name, type and distance. | Must | Agreed | BR-001 | `DEC-009`, `DEC-048`; FR-MAP-022 | — |
| FR-AQ-015 | When the nearest station is more than 10 km away, a warning shall state that it may not reflect conditions at the school. | Must | Agreed | BR-001 | `DEC-048` | *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-AQ-016 | The nearest station shall be the one at the shortest straight-line distance from the school's location; it is stored and recomputed when the station list changes or the school's location changes. | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-158`.* *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-AQ-017 | No air-quality value shall be presented as measured at a school, and no value shall be interpolated between stations. | Must | Agreed | BR-001 | `D1:L0135`; `DEC-009` | — |
| FR-AQ-018 | The system shall use outdoor monitoring data only; indoor data and schools' own monitors are not ingested. | Should | Agreed | — | `D4:L0078`, `D2:L0043` (A); New — proposed by Claude, following `DEC-009` | — |

### 5.4 City headline, stale data and history

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-AQ-019 | The city-level display shall show, as headline, the station with the highest latest up-to-date value (named), followed by the list of stations and their latest values; out-of-date values are not used for the headline. | Must | Agreed | BR-001 | `D1:L0043`; `DEC-045` | Used by area `HOME`. *Includes the rule of FR-HOME-013 (`DEC-134`).* |
| FR-AQ-020 | A value older than 2 hours shall be shown as out of date: greyed, with its time, without level colour or health text; a school's nearest station is not replaced by another station. | Must | Agreed | BR-001 | New — proposed by Claude | *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-AQ-021 | When no recent data is available (including in the demonstrator), the system shall show "No recent data" rather than sample values. | Must | Agreed | BR-001, BR-008 | New — proposed by Claude; `DEC-002` | — |
| FR-AQ-022 | The system shall keep the hourly history of readings for staff and analytics. | Must | Agreed | — | `D3:L0027`; `DEC-046` | Retention period → area `NFR`. *All staff (`DEC-141`).* *Raised to Must by `DEC-181` (consistency review).* |
| FR-AQ-023 | Public history charts are postponed until official data is available or the interim provider permits them. | Won't | Deferred | BR-001 | `D3:L0027`; `DEC-046`; `CON-002` | — |
| FR-AQ-024 | Forecasting is postponed. | Won't | Deferred | — | `D3:L0027`, `D3:L0098`; `DEC-009` | — |

### 5.5 Health text per level

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-AQ-025 | Next to a VN_AQI value, the system shall show a short child-focused advice for its level, based on the Ministry of Health advice (Dec 2025) and CV 5095/SGDĐT, citing them and labelled "Draft — not yet reviewed by experts" until reviewed. | Must | Agreed | BR-001, BR-006 | `D1:L0048`; `DEC-047`; `CON-007` | *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-AQ-026 | Next to a US AQI value, the system shall show the US EPA health description of its category, citing EPA. | Must | Agreed | BR-001 | `DEC-051` | All values in the demonstrator. *Raised to Must by `DEC-173` (needed by Must rows).* |
| FR-AQ-027 | Health texts shall be consistent with the Hanoi directives: VN_AQI ≥ 151 limit outdoor activities, ≥ 301 suspend or adjust teaching. | Must | Agreed | — | `CON-008` | — |

### 5.6 Dependency (not a system requirement)

| Item | Decision |
|---|---|
| Official VN_AQI data is requested from the Hanoi Department of Agriculture and Environment through UNDP Vietnam after the demonstrator. | `DEC-049`; `ASM-002` |

### 5.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| IQAir as primary source (`D3:L0014`) | Replaced by AQICN (interim) | `DEC-043` |
| Combine several sources statistically (`D3:L0018`) | Rejected | `DEC-009` |
| Refresh every 10–15 min (`D3:L0017`); daily (`D1:L0043`); "real-time" (`D1:L0019`) | Hourly | `DEC-009` |
| Air quality at the linked school (`D1:L0135`); ward-level value | Nearest station | `DEC-009` |
| A school station's data merged into the system (`D2:L0043`, A) | Not ingested | `DEC-009` |
| Public history charts (`D3:L0027`) | Deferred | `DEC-046` |
| Forecast collected by the daily job (`D3:L0098`) | Deferred | `DEC-009` |
| "No mandatory regulation exists" (`D1:L0138`) | Outdated | `CON-008` |
| Manual entry of air quality per school by school or admin accounts (existing code) | Not carried over | `DEC-009` |

### 5.8 Questions moved to other areas

| Question | Area |
|---|---|
| Alert thresholds, channel, repeat rules; the 06:00 daily job (`D3:L0097–L0100`) | `DASH`, `NOTIF` |
| What a signed-in user without a linked school sees | `DASH` |
| Home for signed-in users; personalisation (`D2:L0297`, `D1:L0026–L0028`) | `HOME` |
| KPI "7-day average AQI" (`D3:L0129`) | `ADM` |
| Fetch strategy, quotas, API keys, history retention (`D3:L0015`, `D4:L0088`) | `NFR` |
| Levels used in schools' response scenarios (`D2:L0030`) | Deferred with the questionnaires (`DEC-027`) |

---

## 6. HOME — Public home

Decisions: `DEC-001`–`DEC-004`, `DEC-009`, `DEC-012`, `DEC-013`, `DEC-016`,
`DEC-025`, `DEC-039`, `DEC-045`, `DEC-047`, `DEC-051`–`DEC-059`;
constraints `CON-007`, `CON-008`. Candidates gathered from all sources (79
source statements, 17 decision-implied, 25 questions):
[`sources/register/HOME_candidates.md`](sources/register/HOME_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24.**

### 6.1 Access and structure

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-001 | The public home shall be the site's entry page and fully usable without an account. | Must | Agreed | BR-001 | `D1:L0036–L0040`; FR-ACC-001 | — |
| FR-HOME-002 | After signing in, a person shall land on their personal dashboard, which links to "My school" and staff tools according to their roles. | Must | Agreed | BR-006 | `D1:L0027`, `D1:L0134`; `DEC-052` | Dashboard → area `DASH`. |
| FR-HOME-003 | A signed-in person shall still be able to open the public home from the navigation. | Must | Agreed | — | `DEC-052` | Replaces "home shown only when not signed in" (`D1:L0038`). |
| FR-HOME-004 | The home shall be the same for everyone, except that the "Join" call to action is shown to visitors only; personalised content is on the dashboard. | Must | Agreed | — | `D1:L0026`, `D1:L0049`; New — proposed by Claude, following `DEC-052` | Replaces the personalised home of `D2:L0297`. *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* *Amended by `DEC-187` ("Join" for visitors only).* |
| FR-HOME-005 | Home sections shall appear in this order: the pollution banner when shown, air quality, infographic, highlights, about, calls to action. | Should | Agreed | — | `D1:L0042–L0062`; New — proposed by Claude (about and calls to action) | — *Order amended by `DEC-187` (wireframes).* |
| FR-HOME-006 | The main navigation shall offer Home, School map, Handbook and Feedback board, plus "Sign in" / "Join" for visitors, or "Dashboard" (with "My school" and staff tools according to roles) for signed-in people. | Must | Agreed | — | `D1:L0057–L0061`; New — proposed by Claude; glossary | — |

### 6.2 About and calls to action

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-007 | An about block shall present AirConnect Hanoi as an independent platform developed by a student team, which grew out of research on air pollution in Hanoi carried out in 2025, without naming or implying any partner organisation; in demonstrator mode it also shows "Demonstrator — some content is sample or draft". | Must | Agreed | BR-008 | `D1:L0009`, `D1:L0026`; `DEC-058`, `DEC-003` | *A demonstrator band also appears on every page (`DEC-132`).* *Amended by `DEC-178`: no partner organisation named, consistent with the legal About page; the demonstrator sentence applies in demonstrator mode (FR-ACC-038).* |
| FR-HOME-008 | A "Join" call to action shall lead to general-user registration and state that accounts are for people aged 16 or older. | Must | Agreed | — | `D1:L0036`; `DEC-059`, `DEC-013` | *In the online demonstrator, registration and forms are limited to test accounts (`DEC-118`, NFR-001).* *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-009 | A "Your school wants to take part?" call to action shall lead to a contact form handled by administrators, who may invite a school representative. | Must | Agreed | BR-002 | `DEC-059`, `DEC-016` | Contact form → area `FBK`. *In the online demonstrator, registration and forms are limited to test accounts (`DEC-118`, NFR-001).* *Raised to Must by `DEC-175` (contact form; limited by NFR-001 in demonstrator mode).* |
| FR-HOME-010 | Home text shall address Hanoi schools, pupils, parents and school staff, and shall not describe air quality as "live" or "real-time" nor promote forums, a marketplace or AI insights. | Must | Agreed | — | `D1:L0040`; `DEC-001`, `DEC-004`, `DEC-009` | — |

### 6.3 Air-quality block

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-011 | The home shall show the city-level air-quality display of FR-AQ-019, with levels, source, index and time (FR-AQ-004, FR-AQ-012). | Must | Agreed | BR-001 | `D1:L0042–L0049`; `DEC-045` | — |
| FR-HOME-012 | The health text (FR-AQ-025, FR-AQ-026) shall appear for the headline station; the station list is ordered from highest to lowest value. | Must | Agreed | BR-001 | `D1:L0048`; New — proposed by Claude | *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-013 | If the highest station's value is out of date, the headline shall be the highest up-to-date station; out-of-date stations stay greyed in the list (FR-AQ-020). | Must | Agreed | BR-001 | New — proposed by Claude | *Now part of FR-AQ-019 (`DEC-134`).* *Covered by FR-AQ-019; kept for traceability (`DEC-178`).* |
| FR-HOME-014 | When the headline station is at the fourth level of its index or worse (VN_AQI ≥ 151, US AQI ≥ 151), the home shall show a banner at the top of the home, above all other content with that index's health text; no banner on out-of-date data. | Must | Agreed | BR-001 | `D3:L0100`; `DEC-057`; `CON-008` | *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-015 | The home shall list stations; it has no map of stations. | Must | Agreed | — | `D2:L0005` (A, "Actif carte"); New — proposed by Claude, following `DEC-045` | *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |

### 6.4 Infographic

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-016 | The home shall have one infographic block on (1) how air pollution affects children's breathing, (2) why children are more sensitive than adults, (3) groups needing special care (e.g. asthma, allergic rhinitis), in text with illustrations, citing its sources, with a "read more" link to the handbook. | Must | Agreed | BR-001, BR-004 | `D1:L0050–L0055`; `DEC-053` | *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-017 | The infographic shall be labelled "Draft — not yet reviewed by experts" until reviewed, and its statements shall be consistent with the Hanoi directives' thresholds. | Must | Agreed | — | `D1:L0041`; `DEC-053`; `CON-007`, `CON-008` | — |

### 6.5 Highlights

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-018 | Highlights shall show up to three solution groups newly *implemented (verified)* in the last 30 days, newest first, each linking to its school page. | Must | Agreed | BR-002 | `D1:L0059`; `DEC-054`; FR-SUB-017 | *In the demonstrator this section is always empty (FR-HOME-022), also during a live demonstration: session data never appears on the home (`DEC-134`, `DEC-107`).* *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* *The empty-state rule applies when demonstrator mode is on (FR-ACC-038).* |
| FR-HOME-019 | Highlights shall show up to three latest handbook articles, excluding provider content. | Must | Agreed | BR-004 | `D1:L0060`; `DEC-054` | *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-020 | Highlights shall show up to three published feedback reports featured by operators or moderators; a visitor can open and share them but must sign in to react. | Must | Agreed | BR-005 | `D1:L0061`; `DEC-054`; FR-ACC-002 | *Removal and replacement of featured reports: `DEC-117`.* *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* |
| FR-HOME-021 | Highlights shall never select or order schools by completion score and shall show only verified statuses. | Must | Agreed | — | `DEC-030`, `DEC-039` | — |
| FR-HOME-022 | When a highlights section has nothing to show (e.g. schools in the demonstrator), it shall show a short empty-state message. | Must | Agreed | — | New — proposed by Claude; `DEC-025` | — |

### 6.6 Content management

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HOME-023 | The home text blocks shall be edited with the platform's own editing tools, the infographic by editors and the about block by administrators (FR-ADM-018); no external CMS is used. | Must | Agreed | — | `D3:L0114`; `DEC-056` | Tools → areas `HBK`, `ADM`. *The about block is edited by administrators only (`DEC-113`).* *Raised to Must by `DEC-178` (scope of M1 in Vision & Scope §4.1).* *Reworded by `DEC-185`.* |
| FR-HOME-024 | The home shall show no statistics in demonstrator mode; outside it, only real counts. | Could | Agreed | — | New — proposed by Claude; `DEC-002` (SC-2) | *The first clause applies when demonstrator mode is on (FR-ACC-038); "only real counts" applies in every mode (`DEC-181`).* |
| FR-HOME-025 | No testimonials in the first release. | Won't | Agreed | — | `D3:L0113`; `DEC-055` | — |

### 6.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Page numbers "Trang 0 / Trang 1" (`D1:L0026`, `D1:L0037`) | Module names | Glossary |
| Home shown only when not signed in (`D1:L0038`) | Home stays reachable | `DEC-052` |
| Home personalised to the linked school (`D2:L0297`) | Personalisation on the dashboard | `DEC-052` |
| Air quality "updated daily" (`D1:L0043`) | Hourly | `DEC-009` |
| "Actif carte" map of air quality (`D2:L0005`, A) | Station list | `DEC-045` |
| 5–10 infographics (`D3:L0110`) | One block | `DEC-053` |
| Research papers, policy summaries on the home (`D3:L0111–L0112`) | In the handbook | `DEC-055` |
| Testimonials (`D3:L0113`) | Not in first release | `DEC-055` |
| Facility managers, cross-sector hero, AI banner, mock statistics (D4, prototype, existing code) | Rejected | `DEC-001`, `DEC-004`, `DEC-009` |

### 6.8 Questions moved to other areas

| Question | Area |
|---|---|
| Research papers and policy summaries as handbook articles; editing tools | `HBK` |
| Contact form for schools wanting to take part | `FBK` |
| Dashboard content, alerts | `DASH`, `NOTIF` |
| Footer, privacy notice, terms of use, data attribution on every page | `NFR` |

---

## 7. HBK — Handbook

Decisions: `DEC-002`, `DEC-003`, `DEC-007`, `DEC-011`, `DEC-012`, `DEC-013`,
`DEC-015`, `DEC-025`, `DEC-029`, `DEC-053`–`DEC-056`, `DEC-060`–`DEC-066`;
constraints `CON-001`, `CON-007`, `CON-008`. Candidates gathered from all
sources (89 source statements, 19 decision-implied, 28 questions):
[`sources/register/HBK_candidates.md`](sources/register/HBK_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24** (FR-HBK-024 and FR-HBK-025 are agreed but
`Deferred`).

### 7.1 Content

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-001 | The handbook shall hold articles of these types: implementation guide, research summary, policy summary, FAQ, checklist; and a "Success stories" list (FR-HBK-018). | Must | Agreed | BR-004 | `D1:L0092–L0097`, `D3:L0111–L0121`; `DEC-055`, `DEC-063` | — |
| FR-HBK-002 | An article may be linked to one or more solution groups; a school page's group rows and the map filter can lead to related articles. | Must | Agreed | BR-002, BR-004 | `D2:L0021` (A), `D1:L0085–L0088`; New — proposed by Claude | *Raised to Must by `DEC-174` (scope of M3 in Vision & Scope §4.1).* |
| FR-HBK-003 | An article page shall show title, summary, body (text with illustrations), type, related solution groups, credit, published and last-updated dates, a list of references, and its label (draft or sample) when applicable. | Must | Agreed | BR-004 | `D1:L0055`; New — proposed by Claude | — |
| FR-HBK-004 | Research and policy summaries shall link to the original text; Vietnamese legal and official titles keep their Vietnamese form with an English description; content translated from Vietnamese says so. | Should | Agreed | BR-004 | `D1:L0096`; `DEC-012`, `DEC-055` | — |
| FR-HBK-005 | Users shall be able to search articles by text and filter them by type and solution group, newest first, without needing Vietnamese diacritics. | Should | Agreed | BR-004 | New — proposed by Claude | — |

### 7.2 Authors and workflow

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-006 | Editors shall write, edit, publish and unpublish articles with the platform's editing tools; an article can be saved as a draft before publishing; an editor's own article is published without a second review; editing a published article keeps it published and adds a version. | Must | Agreed | BR-004 | `D1:L0191`; `DEC-056`, `DEC-060`, `DEC-066` | *Amended by `DEC-162`.* *Detail: `DEC-168`.* |
| FR-HBK-007 | A school representative shall be able to submit an article from "My school"; an editor reviews it (pending, approved, changes requested, rejected, with a reason) and the representative can edit and resend; the editor's approval publishes it. | Must | Agreed | BR-004 | `D1:L0094`; `DEC-060`, `DEC-066` | *Amended by `DEC-162`.* *Raised to Must by `DEC-174` (scope of M3 in Vision & Scope §4.1).* |
| FR-HBK-008 | Material from solution providers, experts and the research team shall be sent outside the platform; an editor publishes it, crediting the source. | Should | Agreed | BR-004 | `D1:L0095–L0096`; `DEC-060` | — |
| FR-HBK-009 | The credit shown on an article shall be the school's name, "Editorial team" or the source organisation; a person's name appears only with their consent, which the editor notes on the article. | Must | Agreed | — | New — proposed by Claude; FR-ACC-011, `CON-001` | *Amended by `DEC-162`.* |
| FR-HBK-010 | An article submitted by a school representative stays credited to the school after a change of representative or deletion of the account. | Must | Agreed | — | New — proposed by Claude, following FR-ACC-028 | *Raised to Must by `DEC-174` (scope of M3 in Vision & Scope §4.1).* |
| FR-HBK-011 | Before publishing, editors shall check that articles and images contain no personal data (faces, names, health details) without consent. | Must | Agreed | — | New — proposed by Claude; `DEC-011`, `CON-001` | — |
| FR-HBK-012 | Operators may draft articles compiled from feedback reports or school interviews, anonymised; an editor publishes them. | Could | Agreed | BR-004, BR-005 | `D1:L0116`, `D1:L0179–L0183` | *Drafts go to the editors' queue (`DEC-117`).* |

### 7.3 Labels and quality

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-013 | Editors shall mark health-related articles; a health-related article is labelled "Draft — not yet reviewed by experts" until reviewed by qualified experts (FR-ADM-017), and any later edit brings the label back. | Must | Agreed | — | `D1:L0041`, `D1:L0215`; `CON-007` | *Amended by `DEC-162`.* |
| FR-HBK-014 | In the demonstrator, summaries of real sources shall be labelled "Draft — not yet reviewed by experts" and fictitious examples "Sample"; no fictitious content is attributed to a real school. | Must | Agreed | BR-008 | `DEC-065`, `DEC-025` | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-HBK-015 | Handbook content shall not contradict the Hanoi directives' thresholds, shall state which index any air-quality value uses, and shall not present the platform as an official body. | Must | Agreed | — | `CON-008`; `DEC-003`, `DEC-009` | — |

### 7.4 Success stories

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-016 | A school representative shall be able to submit a success story from "My school" — a title (up to 120 characters), a text (up to 5,000 characters), up to 5 images and up to 2 video links; a moderator reviews it through the submission workflow (FR-SUB-024 to FR-SUB-026). | Must | Agreed | BR-002, BR-004 | `D3:L0101–L0105`, `D1:L0177`; `DEC-061` | *Amended by `DEC-164`.* *Raised to Must by `DEC-174` (success stories, needed by FR-HBK-001 and FR-HBK-019).* |
| FR-HBK-017 | A success story can be submitted only for a solution group whose status is *implemented (verified)*. | Must | Agreed | BR-002 | New — proposed by Claude; `D1:L0177–L0178` | *Raised to Must by `DEC-174` (success stories, needed by FR-HBK-001 and FR-HBK-019).* |
| FR-HBK-018 | Approved success stories shall appear on the school page and in the handbook's "Success stories" list while their solution group is current and *implemented (verified)* at the school. | Must | Agreed | BR-002, BR-004 | `D1:L0085–L0088`; `DEC-061` | *Amended by `DEC-165`.* *Raised to Must by `DEC-174` (success stories, needed by FR-HBK-001 and FR-HBK-019).* |
| FR-HBK-019 | In the demonstrator, success stories exist only during a live demonstration and are deleted afterwards. | Must | Agreed | BR-008 | `DEC-065`, `DEC-025`; FR-SCH-025 | *Applies when demonstrator mode is on (FR-ACC-038).* |

### 7.5 Ratings, comments and sharing

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-020 | A signed-in user shall be able to rate a handbook article from 1 to 5 stars, once per article and changeable; the average and the number of ratings are shown. | Must | Agreed | BR-004 | `D1:L0098`; `DEC-062`; FR-ACC-002; once / changeable / average shown are New — proposed by Claude | *Raised to Must by `DEC-174` (scope of M3 in Vision & Scope §4.1).* |
| FR-HBK-021 | Success stories shall not be rated with stars. | Must | Agreed | — | New — proposed by Claude; `DEC-008` (no public grading of schools) | *Raised to Must by `DEC-174` (success stories, needed by FR-HBK-001 and FR-HBK-019).* |
| FR-HBK-022 | There shall be no comments on articles or success stories. | Must | Agreed | — | `D1:L0098`, `D1:L0114`; `DEC-061` | — |
| FR-HBK-023 | Each article and success story shall have its own shareable address and can be shared by copying the link, to Facebook or to Zalo. | Must | Agreed | BR-004 | `D1:L0098`; New — proposed by Claude (channels) | *Raised to Must by `DEC-174` (scope of M3 in Vision & Scope §4.1).* |

### 7.6 Deferred and excluded

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HBK-024 | A separate, moderated section for solution-provider content, shown with a warning. | Won't | Deferred | BR-004 | `D1:L0095`; `DEC-064` | — |
| FR-HBK-025 | Response-scenario templates and funding opportunities. | Won't | Deferred | BR-004 | `D3:L0118`, `D3:L0122–L0123`; `DEC-063` | — |
| FR-HBK-026 | Questions from users are not part of the handbook; they go to the private contact form (FR-FBK-027). | Won't | Agreed | — | v0 prototype "Question" category; New — proposed by Claude; `DEC-004` | *Amended by `DEC-134`.* |

### 7.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Comments on articles (`D2:L0150`, B) and on success stories (`D3:L0106`) | Rejected | `DEC-061` |
| "Like" on success stories (`D3:L0106`); four opinions or emoji on articles | Replaced by 1–5 stars on articles | `DEC-062` |
| Posts written only by schools; "School ID" shown (existing code) | Replaced | `DEC-060` |
| Seed posts attributing fictitious stories, rules and grants to real schools (existing data) | Not carried over | `DEC-025`, `DEC-065` |
| Cross-sector knowledge repository (`D4:L0019–L0022`) | Rejected | `DEC-001` |

### 7.8 Questions moved to other areas

| Question | Area |
|---|---|
| Notify authors of review outcomes; notify editors of new submissions; "follow" new stories (`D2:L0021`) | `NOTIF` |
| Media types, sizes, video hosting, alt text | `NFR` |
| Who manages categories, tags and handbook structure | `ADM` |
| Anonymising feedback reports reused in articles | `FBK` |

---

## 8. FBK — Feedback board

Decisions: `DEC-003`, `DEC-011`, `DEC-013`, `DEC-015`, `DEC-021`, `DEC-025`,
`DEC-054`, `DEC-059`, `DEC-067`–`DEC-074`; constraints `CON-001`, `CON-003`,
`CON-004`. Candidates gathered from all sources (71 source statements, 19
decision-implied, 36 questions):
[`sources/register/FBK_candidates.md`](sources/register/FBK_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-24.**

### 8.1 Submitting a report

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-001 | Anyone, with or without an account, shall be able to submit a feedback report. | Must | Agreed | BR-005 | `D1:L0033`, `D1:L0100`; FR-ACC-001 | *In the online demonstrator, the form is limited to test accounts (`DEC-118`).* |
| FR-FBK-002 | A report shall have one of two categories: (1) pollution cause around a school — construction site, traffic, waste burning, industry, other; (2) difficulty in implementing a solution. | Must | Agreed | BR-005 | `D1:L0023`, `D1:L0100`; `DEC-068` | *The two categories are fixed; only the pollution-cause types are managed by administrators (`DEC-112`, FR-ADM-031).* *Amended by `DEC-167`.* |
| FR-FBK-003 | A report shall hold a title, a description, its category and ward/commune, and optionally a related school, the date observed and up to three photos. No "pupil / teacher / admin" capacity is asked. | Must | Agreed | BR-005 | `D1:L0033`; New — proposed by Claude; `CON-003`, `DEC-020` | — |
| FR-FBK-004 | A visitor may leave an optional email address, visible to operators only and deleted when the report is closed; the form advises people under 16 to ask a parent or teacher to submit, or to leave no contact. | Must | Agreed | BR-005 | `D1:L0121`; `DEC-067` | *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-005 | The form shall remind submitters not to name individuals or include personal data. | Must | Agreed | — | New — proposed by Claude; `DEC-011`, `CON-001` | — |
| FR-FBK-006 | Photos shall be checked by the moderator for faces, licence plates and names before publication. | Must | Agreed | — | New — proposed by Claude; `CON-001` | Types and sizes → area `NFR`. *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-007 | Reports may be written in Vietnamese or English and are shown as written. | Must | Agreed | BR-005 | `DEC-074` | — |

### 8.2 Moderation and the public board

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-008 | A moderator shall check each report before publication against the community standards — no personal data, no insults, no naming of individuals, no advertising, on topic, not a duplicate — and publish or reject it. | Must | Agreed | BR-005 | `D1:L0101`; `DEC-069`, `DEC-015` | — |
| FR-FBK-009 | A published report shall be labelled "Unverified report" until operators have checked the facts, then "Facts checked by the platform team". | Must | Agreed | BR-005 | `DEC-069`; second label wording is New — proposed by Claude | Not presented as official verification (`CON-004`). |
| FR-FBK-010 | When a report is rejected, a submitter who left an email or has an account receives the reason. | Must | Agreed | — | New — proposed by Claude | *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-011 | The board shall list published reports newest first, filterable by category, ward/commune and status; resolved reports stay listed. | Must | Agreed | BR-005 | `D1:L0103`; New — proposed by Claude | *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-012 | Published reports, progress summaries and opinion counts shall show no personal information about the submitter or about who reacted. | Must | Agreed | — | `DEC-011`; FR-ACC-011 | — |
| FR-FBK-033 | The account that submitted a feedback report shall be hidden from all staff; reasons and replies are routed by the system. An administrator may see it only to handle an abuse case raised by a moderator, and this is logged. | Must | Agreed | BR-005 | `DEC-143`; FR-ACC-011, FR-ACC-030 | — *Route to administrators: FR-NOTIF-035 (`DEC-185`).* |
| FR-FBK-013 | Each published report shall have its own shareable address and can be shared by copying the link, to Facebook or to Zalo. | Must | Agreed | BR-005 | `D1:L0106`, `D1:L0113`; New — proposed by Claude (channels) | Same as FR-HBK-023. *Raised to Must by `DEC-175` (consistent with FR-HBK-023).* |
| FR-FBK-014 | There shall be no comments on reports. | Must | Agreed | — | `D1:L0114` | — |

### 8.3 Opinions

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-015 | A signed-in user shall be able to give one opinion per report — Support, Need, Innovate or "I have seen this too" — and change or remove it. | Must | Agreed | BR-005 | `D1:L0107–L0111`; `DEC-070`, `DEC-071`; FR-ACC-002 | — |
| FR-FBK-016 | The count of each opinion shall be public. | Must | Agreed | BR-005 | `D1:L0113`; `DEC-071` | *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-017 | Only operators shall see who chose *Need* or *Support*. | Must | Agreed | — | `DEC-071` | — |
| FR-FBK-018 | Operators shall be able to send a connection request to two users of a report, one who chose *Need* and one who chose *Support*, and exchange their contact details only when both agree; connections are recorded. | Must | Agreed | BR-005, BR-007 | `D1:L0115`; `DEC-072` | *Amended by `DEC-158`.* *Raised to Must by `DEC-175` (Need / Support connections).* |

### 8.4 Follow-up

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-019 | Operators shall be able to classify a report (correct its category and pollution-cause type), record which unit it was forwarded to, add internal notes and assign it to an operator. | Must | Agreed | BR-005 | `D1:L0119`; New — proposed by Claude (fields) | *Amended by `DEC-163`.* |
| FR-FBK-020 | Each published report shall show its status — received (set at publication), forwarded, in progress, resolved, cannot be resolved now, in any order — and an operator's progress summary: one current text, with the unit it was forwarded to and the expected timing (free text) as separate fields. | Must | Agreed | BR-005 | `D1:L0121–L0124`; `DEC-073` | *Resolved and cannot be resolved now close the report (`DEC-114`).* *Amended by `DEC-163`.* |
| FR-FBK-021 | The submitter shall receive private replies by email (visitors who left one) or in "My reports" (signed-in users). | Must | Agreed | BR-005 | `D1:L0121`; `DEC-073` | Email → area `NOTIF`. *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-022 | The target for a first reply (FR-FBK-023) shall be 7 days after publication. | Must | Agreed | BR-005 | `D1:L0101`; `DEC-073` | *Amended by `DEC-163`.* *Definition of the first reply moved to FR-FBK-023 by `DEC-181`.* *Raised to Must by `DEC-182` (cited by FR-ADM-007).* |
| FR-FBK-023 | The system shall record when each report was sent, published, first replied to — the first private reply or the first public progress summary or status change, whichever comes first — and closed. | Must | Agreed | BR-005 | New — proposed by Claude; Vision & Scope §2.2 (pilot metrics) | *Amended by `DEC-163`.* *Raised to Must by `DEC-181`; definition of the first reply moved here from FR-FBK-022.* |
| FR-FBK-024 | A signed-in user shall see their own reports, statuses and private replies in "My reports". | Must | Agreed | BR-005 | New — proposed by Claude | *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-025 | Operators may record the unresolved parts of a report for research, visible to staff only. | Could | Agreed | BR-005 | `D1:L0123` | *Which staff: roles and permissions matrix (`DEC-141`).* |
| FR-FBK-026 | Replies and progress summaries shall not claim official status; "forwarded to <unit>" is not presented as that unit's acceptance. | Must | Agreed | — | `DEC-003`; `CON-004` | — |

### 8.5 Private contact form

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-027 | A private contact form, separate from the board, shall receive messages of five types — website problem, school wishing to take part, general question, request about my account or data, other; staff handle them, and a school's request may lead to an administrator's invitation. | Must | Agreed | BR-002 | `D1:L0033`; `DEC-068`, `DEC-059` | *Handled in the administrators' queue, who may pass messages to other roles (`DEC-111`).* *In the online demonstrator, the form is limited to test accounts (`DEC-118`).* *Amended by `DEC-163`.* *Raised to Must by `DEC-175` (contact form; limited by NFR-001 in demonstrator mode).* |
| FR-FBK-028 | The contact form shall ask for the type, a message and an email address for the reply, and, for the type "school wishing to take part", the school's name and ward/commune; a message sent while signed in is linked to the sender's account. | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-163`.* *Raised to Must by `DEC-175` (contact form; limited by NFR-001 in demonstrator mode).* |

### 8.6 Data and safety

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-FBK-029 | Feedback data shared with partners shall be aggregated or anonymised; no submitter identity or contact detail is shared. | Must | Agreed | — | `D1:L0300–L0307`; New — proposed by Claude; `CON-001` | — |
| FR-FBK-030 | Submissions shall be rate-limited, and signed-in users shall be able to flag a published report to moderators; the flagger is recorded against duplicate flags but not shown to moderators; a report's open flags reach moderators as one item (FR-ADM-009). | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-145`.* *Amended by `DEC-163`.* *Detail: `DEC-168`.* *Raised to Must by `DEC-175` (core of M4).* |
| FR-FBK-031 | In the demonstrator, reports shown are fictitious samples, labelled "Sample", and name no real school. | Must | Agreed | BR-008 | `DEC-002`, `DEC-025` | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-FBK-032 | Periodic surveys of users and schools are postponed. | Won't | Deferred | — | `D3:L0091`; New — proposed by Claude | Grouping by ward/commune if built (`CON-003`). |

### 8.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| "Verify = information is verified" (`D1:L0111`) | Renamed "I have seen this too" | `DEC-070` |
| Submitting "as a pupil, teacher or admin" (`D1:L0033`) | Not asked | FR-FBK-003 |
| Website problems on the public board (`D1:L0033`, D1 proposal) | Private contact form | `DEC-068` |
| Progress summary "in the comments" (`D2:L0172`, B) | Public status and summary | `DEC-073` |
| "Official portal of Hanoi" for reports (`D1:L0023`) | Independent platform | `DEC-003` |
| Mandatory name and email; private-only form (existing code) | Replaced | `DEC-067` |
| Forums, expert Q&A (`D4:L0027–L0030`) | Won't | `DEC-004` |

### 8.8 Questions moved to other areas

| Question | Area |
|---|---|
| Escalation of unanswered help requests through the board (`D1:L0133`) | `HELP` |
| Notifications to submitters, moderators and operators | `NOTIF` |
| Staff inbox, periodic aggregation of reports, reports to partners | `ADM` |
| Photo types and sizes; retention of reports, emails and opinions | `NFR` |

---

## 9. DASH — Personal dashboard

Decisions: `DEC-004`, `DEC-009`, `DEC-011`, `DEC-013`, `DEC-020`, `DEC-024`,
`DEC-025`, `DEC-044`, `DEC-046`, `DEC-048`, `DEC-051`, `DEC-052`,
`DEC-075`–`DEC-082`; constraints `CON-007`, `CON-008`. Candidates gathered
from all sources (79 source statements, 24 decision-implied, 32 questions):
[`sources/register/DASH_candidates.md`](sources/register/DASH_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-25.**

### 9.1 Access and layout

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-001 | Every signed-in user shall have a personal dashboard, where they land after signing in. | Must | Agreed | BR-006 | `D1:L0134`; `DEC-052` | People under 16 have no account (`DEC-013`). |
| FR-DASH-002 | The dashboard shall link to "My reports", and to "My school" and staff tools according to the person's roles. | Must | Agreed | — | `D1:L0027`; `DEC-052`; FR-FBK-024, FR-MAP-027 | — |
| FR-DASH-003 | Dashboard blocks shall appear in this order: alert banner when shown, links by role, air quality with health text, daily recommendation, response scenario, notifications, linked school. | Should | Agreed | BR-006 | `D1:L0135–L0137`; New — proposed by Claude | — *Order amended by `DEC-188` (wireframes).* |

### 9.2 Linked school and air quality

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-004 | With a linked school, the dashboard shall show the school's name (linking to its page), its solution-group statuses and its completion score. | Must | Agreed | BR-002, BR-006 | `D1:L0028`; `DEC-076` | Verified information only. *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-005 | With a linked school, the dashboard shall show its nearest station's latest hourly value as specified in area `AQ` (FR-AQ-014, FR-AQ-015, FR-AQ-020, FR-AQ-021), with the health text of its index (FR-AQ-025, FR-AQ-026). | Must | Agreed | BR-001, BR-006 | `D1:L0135–L0136`; `DEC-009`, `DEC-048` | — |
| FR-DASH-006 | Without a linked school, the dashboard shall show the city headline station (FR-AQ-019) with its health text and the general scenario for its level, and an invitation to link a school from the map; no alerts are sent. | Must | Agreed | BR-001 | `DEC-075` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-007 | The user shall be able to change or remove the linked school from the dashboard as well as from a school page. | Must | Agreed | — | New — proposed by Claude; FR-ACC-010, FR-MAP-026 | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |

### 9.3 Response scenarios and daily recommendation

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-008 | The dashboard shall show the general response scenario for the current pollution level, written by editors from CV 5095/SGDĐT and the Ministry of Health advice, labelled "Draft — not yet reviewed by experts". | Must | Agreed | BR-006 | `D1:L0137`; `DEC-077`; `CON-007`, `CON-008` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-009 | If the linked school has solution group 1 *implemented (verified)*, the dashboard shall also link to the school's published scenario. | Must | Agreed | BR-002, BR-006 | `DEC-077` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-010 | For a US AQI value, the scenario and recommendation of the level in the same position shall be used, with the note "Based on the US AQI level; Hanoi's thresholds apply to VN_AQI". | Must | Agreed | BR-006 | `DEC-078` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-011 | The dashboard shall show a daily recommendation: a short text selected by rules from the current level and, when available, the linked school's school situation; computed on display from the current level, so it changes when the level changes; labelled "Sample" in demonstrator mode. | Must | Agreed | BR-006 | `D3:L0093–L0099`; `DEC-079` | *Amended by `DEC-134`: no 06:00 job (NFR-013).* *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* *Wording aligned with demonstrator mode by `DEC-181`.* |
| FR-DASH-012 | A daily recommendation shall never reveal any school-situation item. | Must | Agreed | — | `DEC-079`, `DEC-024` | — |
| FR-DASH-013 | When the value is out of date or missing, no daily recommendation is shown. | Must | Agreed | — | New — proposed by Claude; FR-AQ-020, FR-AQ-021 | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-014 | Scenario and recommendation texts shall be written by editors; research-team material is sent outside the platform and entered by an editor, crediting it. | Must | Agreed | — | `D2:L0064`, `D3:L0095`; New — proposed by Claude, following `DEC-060` | No research-team role. *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-015 | The dashboard shall state that scenarios and recommendations are for reference: they do not replace school rules, staff may adapt them, and they are not an official notice. | Must | Agreed | — | `D1:L0138–L0139`; `DEC-003` | — |

### 9.4 Alerts

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-016 | When the nearest station of a user's linked school reaches the fourth level (≥ 151) or the sixth level (≥ 301) of its index, the dashboard shall show an alert banner. | Must | Agreed | BR-006 | `D3:L0100`; `DEC-080`; `CON-008` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-017 | If the user has opted in, the alert shall also be sent by email; email alerts can be switched off at any time. | Must | Agreed | BR-006 | `DEC-080`; `CON-001` | Delivery → area `NOTIF`. *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-018 | Alert conditions shall be checked at each hourly update; the dashboard banner follows the current level at any hour, while alert emails are sent only between 06:00 and 18:00 Hanoi time; one alert per crossing (an update that passes both thresholds gives one alert, at the higher one; out-of-date periods and a change of nearest station do not create a new crossing); none on out-of-date data; US AQI values included. | Must | Agreed | BR-006 | `DEC-080` | *Amended by `DEC-134`: the 06:00–18:00 window applies to emails only.* *Amended by `DEC-168`.* *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-DASH-019 | An alert shall state the station, its distance, the index, value, level, time of measurement and the health text. | Must | Agreed | — | New — proposed by Claude; `DEC-048`, `DEC-051` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |

### 9.5 Notifications

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-020 | The dashboard shall list the user's notifications with read/unread state: alerts, replies to "My reports", operators' connection requests, help-request outcomes and, for school representatives, review outcomes. | Must | Agreed | BR-005, BR-006 | `D1:L0028`; `DEC-082` | *Help-request outcomes concern school representatives only (`DEC-084`).* *Extended by `DEC-091`: every notified event appears in the list (see area `NOTIF`).* *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |

### 9.6 Excluded and demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-DASH-021 | The dashboard shall hold no per-user health or sensitivity setting. | Must | Agreed | — | `DEC-011` | — |
| FR-DASH-022 | "My Contributions", "Trending Topics", "Recommended for You" and "My Bookmarks" blocks are not provided. | Won't | Agreed | — | `DEC-081` | — |
| FR-DASH-023 | No forecast-based recommendation or alert and no history chart on the dashboard. | Won't | Agreed | — | `DEC-009`, `DEC-046` | — |
| FR-DASH-024 | The demonstrator shall show the dashboard with a test general user linked to a real school (air quality, health text, scenario, sample recommendation, and an alert only when real data reaches a threshold, FR-AQ-021, FR-ADM-039); school-situation-based recommendations appear only during a live demonstration. | Must | Agreed | BR-008 | New — proposed by Claude; `DEC-025`, SC-1 | *Applies when demonstrator mode is on (FR-ACC-038).* *Alert wording amended by `DEC-186`.* |

### 9.7 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Recommendations as an "indirect official notice" schools may follow (`D2:L0064`, A) | Reference only | `DEC-003` |
| Indices "reported daily" for the linked school (`D1:L0028`); hourly "at the school" (`D1:L0135`) | Hourly, nearest station | `DEC-009` |
| Forecast collected by the 06:00 job (`D3:L0098`); AI predictive alerts (`D4:L0036`) | Deferred / Won't | `DEC-009`, `DEC-004` |
| School dashboard lists linked students (`D1:L0029`) | Rejected | `DEC-011` |
| "No mandatory regulation or minimum standard" (`D1:L0138`) | Outdated | `CON-008` |
| Placeholder blocks; "Live Air Quality" (existing code) | Not carried over | `DEC-081`, `DEC-009` |

### 9.8 Questions moved to other areas

| Question | Area |
|---|---|
| Email sending, sender identity, unsubscribe, consent records | `NOTIF` |
| The user's help requests and their outcomes | `HELP` |
| Staff and admin dashboards (`D1:L0030`) | `ADM` |
| Retention of recommendations, alerts and notifications | `NFR` |

---

## 10. HELP — School-to-school help

Decisions: `DEC-004`, `DEC-011`, `DEC-015`, `DEC-017`, `DEC-025`, `DEC-026`,
`DEC-040`, `DEC-082`, `DEC-083`–`DEC-089`; constraint `CON-001`. Candidates
gathered from all sources (62 source statements, a comparison of the four
source mechanisms, 19 decision-implied, 28 questions):
[`sources/register/HELP_candidates.md`](sources/register/HELP_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and
confirmed by the product owner. **All rows of this area were agreed by the
product owner on 2026-11-25.**

### 10.1 Help offers

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HELP-001 | A school representative shall be able to write a help offer (up to 500 characters) on one of their school's *implemented (verified)* solution groups; a school has at most one active offer per group. | Must | Agreed | BR-007 | `D2:L0026` (A), `D3:L0087–L0088`; `DEC-083` | *Raised to Must by `DEC-134` (needed by FR-HELP-018).* *Amended by `DEC-164`.* |
| FR-HELP-002 | A help offer shall be shown on the school page, next to its group, only after a moderator approves it (no advertising, no personal data) and while the group is current and *implemented (verified)* at the school. | Must | Agreed | BR-007 | `DEC-088` | *Review states of `DEC-029` apply (`DEC-117`).* *Raised to Must by `DEC-134` (needed by FR-HELP-018).* *Amended by `DEC-165`.* *Detail: `DEC-168`.* |
| FR-HELP-003 | The representative shall be able to edit or withdraw an offer; an edited offer is moderated again. | Must | Agreed | — | New — proposed by Claude | *Raised to Must by `DEC-177`: a representative must be able to stop an offer.* |

### 10.2 Help requests

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HELP-004 | Only school representatives shall be able to send help requests, on behalf of their school; a request is shown as coming from that school. | Must | Agreed | BR-007 | `D1:L0031`; `DEC-084` | Replaces requests by general users (`D1:L0090`). |
| FR-HELP-005 | A help request shall concern one *implemented (verified)* solution group of another participating school; an "Ask for help" action appears on that group on the school page, for representatives of other schools only. | Must | Agreed | BR-007 | `D1:L0133`; `DEC-087` | *Within a demonstration session, a school with a test representative counts as participating (`DEC-134`).* |
| FR-HELP-006 | A request shall include a note explaining the need (up to 1,000 characters, Vietnamese or English), with a reminder not to include personal data. | Must | Agreed | BR-007 | `D1:L0133` ("explain the reason"); New — proposed by Claude (length, language) | *Raised to Must by `DEC-177` (core of M7).* |
| FR-HELP-007 | A school shall have at most one pending request per target school and group, and at most five pending requests in total. | Must | Agreed | — | New — proposed by Claude (spam limit) | *Raised to Must by `DEC-177` (core of M7).* |
| FR-HELP-008 | The receiving representative shall accept or refuse a request; a reason is optional; the requester is notified of the outcome. | Must | Agreed | BR-007 | `D1:L0128`, `D1:L0133`; `DEC-083`, `DEC-082` | — |
| FR-HELP-009 | When a request is accepted, each representative shall receive the other's account email address, and the acceptance (who, when) is recorded; "My school" shows the current email of each of the two accounts, hidden once that account is deleted. | Must | Agreed | BR-007 | `D1:L0128`; `DEC-085`; `CON-001` | *Amended by `DEC-158`.* |
| FR-HELP-010 | A request's states shall be pending, accepted, refused, escalated, closed (escalation without response), expired (only when FR-HELP-012 is built) and withdrawn; the requester can withdraw a pending request. | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-164`.* *Detail: `DEC-168`.* *Raised to Must by `DEC-177` (core of M7).* *State "expired" qualified by `DEC-181`.* |
| FR-HELP-011 | If a request has no answer after 14 days, the requester shall be able to ask the operators privately; an operator reminds the school but cannot force it; the school can still accept or refuse, and the operator closes the escalation with the outcome *answered* or *no response*. | Must | Agreed | BR-007 | `D1:L0133`; `DEC-086` | Not through the public feedback board. *Amended by `DEC-164`.* *Raised to Must by `DEC-177` (escalation to operators, Vision & Scope §3.1).* |
| FR-HELP-012 | A request that is neither answered nor escalated shall expire after 30 days; an escalated request does not expire. | Could | Agreed | — | New — proposed by Claude | *Amended by `DEC-164`.* |
| FR-HELP-013 | When the school representative changes, pending requests and offers shall pass to the new representative. | Must | Agreed | — | New — proposed by Claude, following FR-ACC-026 | *Raised to Must by `DEC-177` (core of M7).* |

### 10.3 Tracking and staff

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HELP-014 | "My school" shall list the requests sent and received and the school's offers, with their states. | Must | Agreed | BR-007 | New — proposed by Claude; `DEC-040` | *Raised to Must by `DEC-177` (core of M7).* |
| FR-HELP-015 | The receiving representative shall be notified of a new request; the requester of its outcome; operators of an escalation. | Must | Agreed | BR-007 | New — proposed by Claude; `DEC-082` | Delivery → area `NOTIF`. *Raised to Must by `DEC-177` (core of M7).* |
| FR-HELP-016 | Operators shall see escalated requests in full and, for all requests, only counts of requests, acceptances and connections (FR-ADM-044). | Must | Agreed | — | `D3:L0092` ("admin can see the connections"); New — proposed by Claude | *Operators do not see the exchanged emails; administrators and other staff see counts only (`DEC-142`).* *Amended by `DEC-167`.* *Raised to Must by `DEC-177` (escalation to operators, Vision & Scope §3.1).* |
| FR-HELP-017 | There shall be no public list of schools needing help and no public badge or count of help given. | Must | Agreed | — | New — proposed by Claude; Vision & Scope risk 6 | *Raised to Must by `DEC-177` (core of M7).* |

### 10.4 Demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-HELP-018 | In a live demonstration, test representatives on two real schools shall show the flow (verified group with a help offer, request, acceptance); everything created is deleted afterwards. | Must | Agreed | BR-008 | `DEC-089`, `DEC-025` | *Applies when demonstrator mode is on (FR-ACC-038).* |

### 10.5 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| General ("Student") users request the email of a school's person in charge (`D1:L0090`) | School representatives only | `DEC-084` |
| "Click the published email of the person in charge" (`D1:L0089`) | Emails exchanged on acceptance | `DEC-085`, `DEC-026` |
| Escalation through the public feedback board (`D1:L0133`) | Private escalation to operators | `DEC-086` |
| System connects School A ↔ School B (`D3:L0089`) | No automatic matching | `DEC-083` |
| Marketplace, equipment lending, bulk purchasing, emergency partnerships (`D4:L0031–L0034`, `D4:L0043`) | Won't | `DEC-001`, `DEC-004` |
| One help record per pair of schools; sender school taken from the request body; anyone can change status (existing code) | Replaced | `DEC-083`–`DEC-087` |

### 10.6 Questions moved to other areas

| Question | Area |
|---|---|
| Email and in-app delivery of request notifications | `NOTIF` |
| Reports on help requests and connections for partners | `ADM` |
| Retention of requests, notes and acceptance records | `NFR` |

---

## 11. NOTIF — Notifications

Decisions: `DEC-003`, `DEC-011`, `DEC-012`, `DEC-017`, `DEC-025`, `DEC-067`,
`DEC-072`, `DEC-080`, `DEC-082`, `DEC-085`, `DEC-090`–`DEC-101`; constraint
`CON-001`. Candidates gathered from all sources (52 events, 33 source
statements, 24 decision-implied, 33 questions):
[`sources/register/NOTIF_candidates.md`](sources/register/NOTIF_candidates.md).
Rows marked *New* have no source; they were proposed as defaults and confirmed by the product owner.
**All rows of this area were agreed by the product owner on 2026-11-26.**

### 11.1 Channels and kinds of email

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-001 | The system shall notify users through two channels only: the notification list on the dashboard and email. | Must | Agreed | BR-005, BR-006, BR-007 | `D2:L0296`, `D1:L0025`, `D4:L0091`; `DEC-090` | Banners (FR-HOME-014, FR-DASH-016) are page elements, not channels. |
| FR-NOTIF-002 | Every notified event shall appear in the recipient's notification list (FR-DASH-020); an account and security event appears there only when the recipient has an active account. It shall also be emailed at once when the recipient has something to do or receives something addressed to them, as stated in each row below. There shall be no digest email. | Must | Agreed | — | `D1:L0080`; `DEC-091` | Extends `DEC-082`. *Amended by `DEC-166`.* |
| FR-NOTIF-003 | Emails shall be of three kinds: *account and security* (always sent, no unsubscribe link), *workflow* (on by default, can be switched off per group, FR-NOTIF-004) and *alert* (sent only after the user opts in). | Must | Agreed | — | `DEC-092`, `DEC-080` | *Amended by `DEC-166`.* |
| FR-NOTIF-004 | A user shall be able to switch on or off in their settings each of the four groups of workflow emails — reviews, help, reports, staff — and the alert email; account and security emails cannot be switched off. Switching an email off never removes the item from the notification list. | Must | Agreed | BR-006 | `DEC-092`; FR-DASH-017 | v0 prototype "Manage Alerts" card (`A5` §9). *Amended by `DEC-166`.* *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-NOTIF-005 | Every workflow and alert email shall carry a one-click unsubscribe link that works without signing in. | Must | Agreed | — | `DEC-092` | *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |
| FR-NOTIF-006 | The system shall record as consent the date, channel and wording of each alert-email opt-in and of its withdrawal; switching workflow emails on or off is a setting, not a consent. | Must | Agreed | — | `DEC-092`; `CON-001` | Retention → area `NFR`. *Amended by `DEC-166`.* |

### 11.2 Content, sender and timing

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-007 | An email shall state the kind of event and the school or item concerned and link to the platform, where the person signs in to see the details. It shall not quote user-written text (report descriptions, help-request notes, reasons). Exception: emails to visitors without an account include the rejection reason or the reply (FR-NOTIF-025). | Must | Agreed | — | `DEC-094`; `DEC-011`, `CON-001` | — |
| FR-NOTIF-008 | Emails shall be sent under the name "AirConnect Hanoi" from a no-reply address on the platform's domain. No message shall suggest that it comes from UNDP, the Department of Education and Training or another authority. | Must | Agreed | — | `DEC-100`, `DEC-003`, `DEC-014`; `CON-004` | Domain, provider and legal sender → area `NFR`. |
| FR-NOTIF-009 | Message templates shall be in English; names of schools, wards / communes and authorities keep their Vietnamese form. | Must | Agreed | — | `DEC-012`, `DEC-100` | — |
| FR-NOTIF-010 | Account, security and workflow emails shall be sent at any hour; alert emails only between 06:00 and 18:00 Hanoi time. | Must | Agreed | — | `DEC-100`, `DEC-080` | *Raised to Must by `DEC-179` (notifications of Must workflows).* |

### 11.3 Accounts and roles

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-011 | The system shall send account and security emails for: email verification (FR-ACC-006), invitation to become a school representative (FR-ACC-021, also to an address without an account), password reset (FR-ACC-014), password changed, email address changed (sent to the former address), temporary lock after failed sign-ins (NFR-021), and account deleted; when the recipient has an active account, the event also appears in the notification list (for example password changed, temporary lock). | Must | Agreed | — | `DEC-018`, `DEC-016`, `DEC-092`, `DEC-095` | Link lifetime and single use → area `NFR`. *Amended by `DEC-166`.* *"Email address changed" added by `DEC-183`.* |
| FR-NOTIF-012 | The person concerned shall be notified (list and email) when a staff role or the school-representative role is granted or removed, and when their account is suspended or reinstated. | Must | Agreed | — | `DEC-095`; FR-ACC-017, FR-ACC-026, FR-ACC-030 | *Detail: `DEC-168`.* *Raised to Must by `DEC-179` (notifications of Must workflows).* |
| FR-NOTIF-013 | The inviting administrator shall be told in the list when an invitation is accepted or expires. | Could | Agreed | — | `DEC-095`; FR-ACC-022 | — |
| FR-NOTIF-014 | A suspended account shall receive only account and security emails and the suspension notice, no workflow or alert email. | Must | Agreed | — | New — proposed by Claude | *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |
| FR-NOTIF-015 | When an account is deleted, its notifications and notification settings shall be erased with the profile, and nothing is sent to its address after the deletion email. | Must | Agreed | — | `DEC-021`, `DEC-095`; FR-ACC-031 | *Except consent records, kept until 1 year after deletion (`DEC-126`).* *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |

### 11.4 School representatives: reviews

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-016 | The school representative shall be notified of the review outcome of each solution group, school-record change, school-situation change, success story and help offer: *approved* in the list; *changes requested* and *rejected* in the list and by email, linking to the moderator's reason. | Must | Agreed | BR-003 | `DEC-082`, `DEC-091`, `DEC-029`; FR-SUB-024 | — |
| FR-NOTIF-017 | The same rule shall apply to the editor's review of a representative's handbook article. | Must | Agreed | BR-004 | `DEC-091`, `DEC-066` | *Raised to Must by `DEC-179` (notifications of Must workflows).* |
| FR-NOTIF-018 | The representative shall be told in the list when an editor unpublishes their article, or when a solution group on which they have a pending item is retired (the item is closed as *withdrawn by the system*). | Could | Agreed | — | New — proposed by Claude; FR-HBK-006, FR-SUB-002 | *Amended by `DEC-165`.* |
| FR-NOTIF-019 | Notifications about a school's items shall go to its current representative. After a change of representative, the former one stops receiving them, and the new one is told in the list of the pending items passed on. | Must | Agreed | — | `DEC-017`, `DEC-097`; FR-ACC-026, FR-HELP-013 | *Raised to Must by `DEC-179` (notifications of Must workflows).* |

### 11.5 Help requests

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-020 | A new help request shall be notified to the receiving representative (list and email). | Must | Agreed | BR-007 | `DEC-097`; FR-HELP-015 | — |
| FR-NOTIF-021 | The outcome shall be notified to the requester (list and email). On acceptance, each representative shall receive the other's account email by email; it is also shown in "My school". | Must | Agreed | BR-007 | `D1:L0128`; `DEC-085`, `DEC-097`; FR-HELP-009 | The only message that reveals an account email (with FR-NOTIF-040). |
| FR-NOTIF-022 | A withdrawn request shall be notified to the receiving representative, and an expired request to both representatives (list). | Could | Agreed | — | `DEC-097`; FR-HELP-010, FR-HELP-012 | — |
| FR-NOTIF-023 | After 14 days without an answer, the requester shall be told they can ask the operators, and the receiving representative shall be reminded (list and email). This is the only automatic reminder. | Must | Agreed | BR-007 | `D1:L0133`; `DEC-086`, `DEC-097` | *Raised to Must by `DEC-177` (escalation to operators, Vision & Scope §3.1).* |
| FR-NOTIF-024 | An escalation shall be notified to operators (list and email); an operator's reminder to the school shall be delivered through the list and email. | Must | Agreed | BR-007 | `DEC-086`, `DEC-097`; FR-HELP-011 | *Raised to Must by `DEC-177` (escalation to operators, Vision & Scope §3.1).* |

### 11.6 Feedback reports

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-025 | A visitor who left an email address shall receive: an acknowledgment of receipt when the report is sent (before moderation, not the public status *received*); the publication notice or the rejection reason; operators' private replies; and a final message saying the report is closed and the address will be deleted. Status changes are not emailed. To answer, the visitor uses the contact form. | Must | Agreed | BR-005 | `D1:L0121`; `DEC-067`, `DEC-096`; FR-FBK-004, FR-FBK-021 | *Amended by `DEC-163`.* *Raised to Must by `DEC-175` (core of M4).* |
| FR-NOTIF-026 | A visitor's address shall be used only for messages about that report, and nothing is sent to it after the final message. | Must | Agreed | — | `DEC-067`, `DEC-096`; `CON-001` | — |
| FR-NOTIF-027 | A submitter with an account shall be told in the list when their report is published or featured in the home highlights, and in the list and by email when it is rejected (with a link to the reason) or receives an operator's private reply. | Must | Agreed | BR-005 | `DEC-091`, `DEC-098`; FR-FBK-008, FR-FBK-021, FR-HOME-020 | *Raised to Must by `DEC-179` (notifications of Must workflows).* |
| FR-NOTIF-028 | A submitter with an account shall be told in the list when the report's status or progress summary changes. | Could | Agreed | BR-005 | New — proposed by Claude; FR-FBK-020 | Visitors are not (FR-NOTIF-025). |
| FR-NOTIF-029 | An operator's connection request shall reach the users who chose *Need* or *Support* in the list and by email, without any contact detail. When both agree, each shall receive the other's account email by email, and the operator is told in the list. | Must | Agreed | BR-005, BR-007 | `D1:L0115`; `DEC-072`; FR-FBK-018 | Answer flow: FR-NOTIF-051 (`DEC-154`). *Raised to Must by `DEC-175` (Need / Support connections).* |
| FR-NOTIF-051 | Each user who receives a connection request shall answer *Agree* or *Decline* in the notification; when both agree, the emails are exchanged and the agreement is recorded as consent (NFR-006); there is no reminder and no expiry, a decline is final, and the request is cancelled if either user no longer holds that opinion or is deleted, or the report is unpublished. | Must | Agreed | BR-005 | `DEC-154`; FR-FBK-018 | *Amended by `DEC-163`.* *Detail: `DEC-168`.* *Raised to Must by `DEC-175` (Need / Support connections).* |

### 11.7 Air-quality alerts

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-030 | An alert email shall carry the content of the dashboard alert (FR-DASH-019): the index label ("US AQI — AQICN" for interim values, never VN_AQI), the attribution required by the data source, and the health text of that index (VN_AQI advice labelled draft). It shall not present the platform or the alert as official. | Must | Agreed | BR-006 | `DEC-044`, `DEC-047`, `DEC-051`, `DEC-003`; `CON-002`, `CON-008` | — |
| FR-NOTIF-031 | A user shall receive at most one alert email per threshold (≥ 151, ≥ 301) per day, even if the level falls and rises again. | Must | Agreed | BR-006 | `DEC-099` | Refines FR-DASH-018 for email. *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-NOTIF-032 | When the level falls below the threshold, the banner shall disappear and no email is sent. | Must | Agreed | — | `DEC-099` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |
| FR-NOTIF-033 | An alert email that cannot be sent before 18:00 Hanoi time shall be dropped, not sent late. | Must | Agreed | — | `DEC-099` | *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* |

### 11.8 Staff

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-034 | A new staff item shall be notified (list and email) to every holder of the role that handles it; once the item is assigned to one person, later notifications about it go to that person only. | Must | Agreed | BR-003, BR-005 | `D1:L0080`, `D1:L0119`; `DEC-093` | *Every staff item can be taken or assigned (`DEC-103`).* *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-NOTIF-035 | Staff items shall be routed as follows: *moderators* ← submissions and resubmissions, school-record and school-situation changes, success stories, help offers, new and flagged feedback reports; *editors* ← representatives' handbook articles; *operators* ← difficulty reports (when the submission is sent), published reports to triage, help escalations; *administrators* ← contact-form messages and abuse cases raised by moderators (FR-FBK-033). First-reply reminders are notifications (FR-NOTIF-038), not staff items. | Must | Agreed | BR-003, BR-005 | `DEC-093`, `DEC-015`, `DEC-098`; FR-SUB-022, FR-FBK-030 | *Also: operators' article drafts → editors (`DEC-117`); contact-form messages may be passed to other roles (`DEC-111`).* *Amended by `DEC-163`.* *Raised to Must by `DEC-179` (needed by Must rows).* *Abuse cases added by `DEC-185`.* |
| FR-NOTIF-036 | A moderator shall not be notified of review items from the school they represent. | Must | Agreed | BR-003 | FR-ACC-019; `DEC-093` | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-NOTIF-037 | A person holding several staff roles shall receive one notification per item, not one per role. | Could | Agreed | — | New — proposed by Claude; FR-ACC-018 | — |
| FR-NOTIF-038 | The assigned operator, or all operators if the report is not assigned, shall be reminded by notification (list and email) on day 5 of the 7-day first-reply target and when it is missed; the reminder concerns the report's queue item and is not a separate staff item. | Should | Agreed | BR-005 | `DEC-098`; FR-FBK-022 | *Amended by `DEC-163`.* |
| FR-NOTIF-039 | Moderators shall be told in the list when a representative withdraws a pending submission. | Could | Agreed | — | New — proposed by Claude; FR-SUB-010 | — |

### 11.9 Privacy rules for all notifications

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-040 | No notification shall reveal another user's personal information. Exceptions: the account emails exchanged on a help-request acceptance and, after both agree, a Need / Support connection. | Must | Agreed | — | `D1:L0127`; `DEC-011`, `DEC-085`, `DEC-072` | — |
| FR-NOTIF-041 | No notification to a school representative shall tell which users, or how many, linked that school. | Must | Agreed | — | `DEC-011`; FR-ACC-027 | — |
| FR-NOTIF-042 | Notifications about difficulty reports, the school situation and notes of *not yet implemented* groups shall go only to the staff roles allowed to see them (`DEC-139`) and the school concerned. | Must | Agreed | — | `DEC-031`, `DEC-024` | — |
| FR-NOTIF-043 | Users linked to a school that is deactivated shall be told in the list. | Could | Agreed | — | `DEC-098`; FR-SCH-011 | They lose its content and alerts (`DEC-075`). |
| FR-NOTIF-044 | A school's public general email (FR-SCH-022) shall never receive platform notifications. | Must | Agreed | — | New — proposed by Claude; `DEC-026` | Already true in the demonstrator (`DEC-101`). *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |

### 11.10 Notification list

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-045 | The notification list shall show an unread count on the bell icon and offer "mark all as read"; each item links to its page, and a link opened from an email asks the person to sign in first. | Must | Agreed | BR-006 | New — proposed by Claude; existing code (decorative bell icon) | Retention of items → area `NFR`. *Raised to Must by `DEC-179` (notifications of Must workflows).* |

### 11.11 Demonstrator

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-046 | In the demonstrator and during live demonstrations, emails shall be really sent, but only to addresses controlled by the team (the test accounts), never to a real school or any other person; each is marked "[Demonstrator]". | Must | Agreed | BR-008 | `DEC-101`, `DEC-025`; FR-ACC-032 | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-NOTIF-047 | Notifications created during a live demonstration shall be deleted with the other data it created. | Must | Agreed | BR-008 | `DEC-025`, `DEC-089` | Emails already sent cannot be recalled. *Applies when demonstrator mode is on (FR-ACC-038).* |

### 11.12 Deferred and excluded

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-NOTIF-048 | Web push, Zalo (OA / ZNS), SMS and native mobile-app notifications. | Won't | Deferred | — | `D1:L0025`, `D4:L0060`, `D4:L0091`; `DEC-090` | Zalo and SMS need a legal entity or partner, budget and approved templates (A6 Item 7). |
| FR-NOTIF-049 | Digest emails, including a daily email of the daily recommendation. | Won't | Agreed | — | `DEC-091` | The recommendation stays on the dashboard (FR-DASH-011). |
| FR-NOTIF-050 | Following ("subscribing to") a school, a solution group or success stories to be notified of news. | Won't | Agreed | — | `D2:L0021` (A); New — proposed by Claude | No decision covers it; `DEC-083` has no automatic matching. |

### 11.13 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Notifications "by email or messages, .." (`D1:L0025`, D1 proposal) | Email and the in-app list; Zalo / SMS deferred | `DEC-090` |
| Notification channel: email, Zalo, phone or a mobile app? (`D4:L0091`) | Email and the in-app list | `DEC-090` |
| Daily cron at 6:00 sends notifications when the AQI exceeds a threshold (`D3:L0100`) | Hourly checks 06:00–18:00, thresholds ≥ 151 / ≥ 301, at most one email per threshold per day | `DEC-080`, `DEC-099` |
| Review by the management boards "in rotation" (`D1:L0030`, D1 proposal) | All holders of the role, then the assignee | `DEC-093` |
| Daily recommendation as an "indirect official notice" (`D2:L0064`, A) | Never presented as official | `DEC-003` |
| AI predictive alerts by facility type (`D4:L0036`); prototype "AI-Enhanced" alert banner | Won't | `DEC-004`, `DEC-009`, `DEC-001` |
| Prototype: "pending approval … you'll receive an email once your account is approved" | Email verification, no staff approval | `DEC-018` |

### 11.14 Questions moved to other areas

| Question | Area |
|---|---|
| Domain, email provider, legal entity named as sender, hosting and cross-border transfer, privacy notice | `NFR` |
| Lifetime and single use of verification, invitation and reset links; neutral answer to a reset request | `NFR` |
| Rate limits on resends, resets, invitations and alert emails; protection against mail-bombing | `NFR` |
| Bounces, retries, logs of sent messages; retention of notifications and consent records; volume and cost | `NFR` |
| Staff inbox and pending counts, rotation and workload, view of delivery failures, notices when the air-quality feed or email delivery fails | `ADM` |

---

## 12. ADM — Staff tools, administration and analytics

Decisions: `DEC-007`, `DEC-011`, `DEC-015`, `DEC-016`, `DEC-021`, `DEC-025`,
`DEC-039`, `DEC-052`, `DEC-058`, `DEC-089`, `DEC-093`, `DEC-102`–`DEC-117`;
constraints `CON-001`, `CON-004`, `CON-007`. Candidates gathered from all
sources (48 staff actions required by agreed rows, 88 source statements, 28
decision-implied, 59 questions, 18 inconsistencies):
[`sources/register/ADM_candidates.md`](sources/register/ADM_candidates.md).
This area defines the tools; the staff actions themselves are in the areas
that require them. Rows marked *New* have no source; they were proposed as defaults and confirmed by the product owner. **All
rows of this area were agreed by the product owner on 2026-11-26.**

### 12.1 Staff area and work queues

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-001 | Staff shall work in one "Staff" area, reached from the personal dashboard, with a section for each role the person holds; there is no separate staff sign-in. | Must | Agreed | BR-003, BR-005 | `D1:L0027`, `D1:L0030` (D1 proposal); `DEC-102`, `DEC-052`; FR-ACC-012, FR-HOME-002 | — |
| FR-ADM-002 | Each role shall have a work queue of the items routed to it (FR-NOTIF-035), oldest first, with pending counts and filters by item type, school, overdue and "mine"; a submission, and each resubmission, is one item. A notification links to its item in the queue. An item leaves the queue when the decision or follow-up it calls for is recorded: review or moderation decision, report closed, difficulty report closed, escalation outcome, contact message closed. | Must | Agreed | BR-003, BR-005 | `D3:L0128`; `DEC-102` | *Amended by `DEC-157`.* |
| FR-ADM-003 | Any holder of the role shall be able to take an item, which then shows who is handling it; a holder of the same role can release or reassign it. When the assignee loses the role, is suspended or deleted, the item returns to the queue. This applies to every kind of staff item; there is no automatic rotation. | Must | Agreed | — | `D1:L0030` (D1 proposal, not adopted); `DEC-103`; FR-FBK-019 | — |
| FR-ADM-051 | Acting on an item nobody has taken shall take it; an item already taken can be acted on only by its assignee, and another holder must reassign it first. | Must | Agreed | — | `DEC-152`; FR-ADM-003 | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-004 | A moderator's queue shall exclude items from the school they represent, and a person holding several roles shall see each item once. | Must | Agreed | BR-003 | FR-ACC-019, FR-NOTIF-036, FR-NOTIF-037 | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-005 | The conflict-of-interest rule shall also apply to an editor reviewing an article from the school they represent and to an operator handling a difficulty report or escalation of that school. | Must | Agreed | BR-003 | New — proposed by Claude; FR-ACC-019 | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-052 | An administrator who represents a school shall not edit that school's record directly (the change goes to moderator review); moderators and operators shall not handle feedback reports whose related school is the one they represent. | Must | Agreed | — | `DEC-138`; FR-ACC-019, FR-ADM-004, FR-ADM-005 | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-006 | When reviewing, a moderator shall see the item next to the school's current verified status and its review history. | Must | Agreed | BR-003 | New — proposed by Claude; FR-SUB-018 | *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-007 | Besides the agreed targets (7 days for a first reply, 14 days before a help escalation), queues shall mark items waiting more than 7 days as overdue; there is no other target or reminder. | Must | Agreed | — | New — proposed by Claude; FR-FBK-022, FR-HELP-011 | *Raised to Must by `DEC-181` (consistency review).* |

### 12.2 Moderation and operations tools

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-008 | Moderation tools shall cover every moderator action of agreed rows: per-group review of submissions (FR-SUB-024 to FR-SUB-032), school-record and school-situation changes (FR-SUB-028), success stories (FR-HBK-016), help offers with the review states of `DEC-029`, feedback moderation (FR-FBK-006, FR-FBK-008), flags (FR-FBK-030) and featuring of reports (FR-HOME-020). | Must | Agreed | BR-003, BR-005 | `D1:L0080`; `DEC-102`, `DEC-117` | *Covers the actions of the rows included in the release; Could rows are covered when they are built (`DEC-179`).* |
| FR-ADM-009 | For a flagged report, the moderator shall take one decision for all its open flags — keep it or unpublish it — with a recorded reason in both cases; the readers who flagged it are not told. | Must | Agreed | BR-005 | New — proposed by Claude; FR-FBK-030 | *Amended by `DEC-163`.* *Raised to Must by `DEC-175` (core of M4).* |
| FR-ADM-010 | A moderator shall not edit the text of a report; a report that breaks the standards is rejected with its reason, so the submitter can send it again as a new report, which may be prefilled. | Must | Agreed | — | New — proposed by Claude; FR-FBK-008 | *Amended by `DEC-163`.* *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-053 | Only moderators shall unpublish a published report, flagged or not, with a recorded reason, and an unpublished report is closed (FR-ADM-012); nobody edits the text of a report. | Must | Agreed | BR-005 | `DEC-147`; FR-ADM-009, FR-ADM-010 | *Amended by `DEC-163`.* *Detail: `DEC-168`.* *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-011 | Operations tools shall cover every operator action of agreed rows: triage and assignment (FR-FBK-019), status and progress summary (FR-FBK-020), private replies (FR-FBK-021), the "facts checked" label (FR-FBK-009), Need / Support connections (FR-FBK-017, FR-FBK-018), difficulty-report follow-up (FR-SUB-021), help escalations (FR-HELP-011, FR-HELP-016) and featuring (FR-HOME-020). | Must | Agreed | BR-003, BR-005, BR-007 | `D1:L0119`; `DEC-102` | — |
| FR-ADM-012 | *Resolved* and *cannot be resolved now* shall close a report, and a rejected report is also closed. On closing, the visitor's final email is sent, the visitor's address is deleted and the closing time is recorded. An operator can reopen a report closed as *resolved* or *cannot be resolved now*, never a rejected one; it returns to *in progress*, without the visitor's address. | Must | Agreed | BR-005 | `DEC-114`; FR-FBK-004, FR-FBK-023, FR-NOTIF-025 | *Amended by `DEC-147`.* *Amended by `DEC-163`.* |
| FR-ADM-013 | The unit in "forwarded to" shall be chosen from the list managed by administrators (FR-ADM-031). | Must | Agreed | BR-005 | `D1:L0121`; `DEC-112` | *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-014 | A featured report shall be removable by any holder of the roles that feature reports; featuring a fourth report removes the oldest; an unpublished report leaves the highlights. | Must | Agreed | BR-005 | `DEC-117`, `DEC-054` | *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-015 | Contact-form messages shall go to the administrators' queue with states *new*, *answered*, *closed*; an administrator can pass a message to the operators', moderators' or editors' queue, except requests about one's own data; any handler of the current queue can reply in the platform, several times, and close the message, also straight from *new*; a closed message is not reopened; each reply is emailed from the no-reply address to the address the sender entered. | Must | Agreed | BR-002 | `D1:L0033`; `DEC-111`; FR-FBK-027 | *Handlers never see the sender's address (`DEC-144`).* *Amended by `DEC-163`.* *Raised to Must by `DEC-175` (contact form; limited by NFR-001 in demonstrator mode).* |

### 12.3 Editorial tools

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-016 | Editorial tools shall cover: articles (FR-HBK-006), representatives' articles and operators' drafts in the editors' queue (FR-HBK-007, FR-HBK-012), the home infographic, the general response scenarios, the daily-recommendation texts and the health advice per VN_AQI level. Previous versions of articles, the infographic and guidance texts are kept; editors see them and administrators read them. | Must | Agreed | BR-001, BR-004, BR-006 | `DEC-113`, `DEC-056`, `DEC-117` | *Amended by `DEC-162`.* *Raised to Must by `DEC-176` (scope of M6 in Vision & Scope §4.1).* *Covers the actions of the rows included in the release; Could rows are covered when they are built (`DEC-179`).* |
| FR-ADM-017 | Only an administrator shall be able to remove the "Draft — not yet reviewed by experts" label, by recording the reviewing expert's name and qualification (with the expert's consent) and the date, which are shown publicly with the content; any later edit brings the label back. | Must | Agreed | — | `D1:L0041`; `DEC-113`; `CON-007` | *Amended by `DEC-162`.* *Detail: `DEC-168`.* |
| FR-ADM-018 | The about block shall be edited by administrators only. | Must | Agreed | — | `DEC-113`, `DEC-058` | Amends FR-HOME-023. *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-019 | The rule table that selects daily recommendations shall be fixed in code, in every mode; each daily-recommendation text has a fixed key defined by the rules, and editors change only its wording. | Must | Agreed | — | `DEC-113`; FR-DASH-011 | *Amended by `DEC-167`.* *Raised to Must and amended by `DEC-176`: fixed in code also outside the demonstrator; revisited at the pilot.* |
| FR-ADM-020 | Unpublishing shall hide content and keep it; deleting published content (for example after a take-down request) shall be reserved to administrators. | Must | Agreed | — | New — proposed by Claude; FR-HBK-006 | Recorded in the audit log. *Raised to Must by `DEC-179` (staff tools of Must modules).* |

### 12.4 Administration

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-021 | Administrators shall be able to grant and remove staff roles and suspend, reinstate and delete accounts. | Must | Agreed | — | `DEC-015`, `DEC-021`, `DEC-117`; FR-ACC-017, FR-ACC-030 | — |
| FR-ADM-022 | Administrators shall be able to search accounts by email and see, for each, its display name, roles, linked school, creation date and last sign-in; age-confirmation and consent records are opened only to answer a request about the person's data (NFR-010). | Must | Agreed | — | New — proposed by Claude | *Amended by `DEC-140`.* *Last sign-in is account-security data, not behaviour tracking (`DEC-133`).* *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |
| FR-ADM-023 | Suspending or deleting an account shall require a reason: the suspension reason is kept on the account; the deletion reason is recorded as a category in the audit entry, without free text; a suspension lasts until it is lifted. | Must | Agreed | — | New — proposed by Claude; `DEC-021` | *Amended by `DEC-159`.* *Detail: `DEC-168`.* *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |
| FR-ADM-024 | Administrators shall see, per school, its representative, its pending invitation and the invitation's state (pending, accepted, expired, revoked), and the recorded confirmation of the person in charge. | Must | Agreed | BR-003 | `DEC-016`, `DEC-095`; FR-ACC-021, FR-ACC-024 | *Amended by `DEC-165`.* |
| FR-ADM-025 | Administrators shall be able to resend a pending invitation (the same invitation gets a new link and the previous link stops working, with no new confirmation; an expired invitation is not resent, a new invitation is sent with a new confirmation, FR-ACC-024) or revoke it; there is no *declined* state; a school has at most one pending invitation, deactivating the school revokes it, and inviting for a school that has a representative is refused. | Must | Agreed | BR-003 | New — proposed by Claude; FR-ACC-025 | *Amended by `DEC-165`.* *Raised to Must by `DEC-179` (staff tools of Must modules).* *Resend wording amended by `DEC-184`.* |
| FR-ADM-026 | The confirmation of the person in charge (FR-ACC-024) shall be recorded as a method from a fixed list — phone call to the school's public number, email from the school's general address or official domain, official letter or letter from the head of school, meeting in person, other — with the date and a note, optional except for the method "other". | Must | Agreed | BR-003 | New — proposed by Claude; `CON-004` | *Raised to Must by `DEC-179` (staff tools of Must modules).* *List merged with FR-ACC-024 by `DEC-179`.* *Note required for "other" (`DEC-181`).* |
| FR-ADM-027 | Administrators shall load real schools by uploading a spreadsheet prepared from a template; the system validates it and previews new and duplicate records before import (a duplicate has the same school code or, without a code, the same name, ward / commune and school level). They can also add and edit single schools. | Must | Agreed | BR-008 | `D3:L0037–L0040`; `DEC-109`; FR-SCH-027, FR-SCH-028 | *Amended by `DEC-158`.* |
| FR-ADM-028 | The demonstrator shall hold every primary-to-upper-secondary school of two or three selected wards / communes (about 30–60 schools). | Must | Agreed | BR-008 | `DEC-109`, `DEC-005` | *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-029 | When an administrator edits a record directly while a representative's proposal is pending, the proposal shall be closed as outdated and the representative told in the list; they propose again if needed. | Could | Agreed | — | New — proposed by Claude; FR-SCH-013, FR-SCH-014 | *Amended by `DEC-165`.* |
| FR-ADM-030 | Before adding a solution group, the administrator shall be warned that it lowers every school's completion score until schools report on it. | Could | Agreed | BR-003 | New — proposed by Claude; `DEC-033`; FR-SUB-001 | — |
| FR-ADM-031 | Administrators shall be able to add, rename and retire (never delete) difficulty categories, pollution-cause types and the units used in "forwarded to". Handbook article types and the 126 wards / communes are fixed; there are no tags. | Must | Agreed | — | `DEC-112`; `DEC-063`; `CON-003` | *Raised to Must by `DEC-179` (staff tools of Must modules).* |
| FR-ADM-032 | Monitoring stations shall come from the data source; administrators can only hide a faulty station and show it again; a hidden station leaves the public lists and cannot be the headline station, and nearest stations are recomputed (FR-AQ-016). | Must | Agreed | BR-001 | `DEC-112`, `DEC-048` | *Raised to Must by `DEC-179` (staff tools of Must modules).* *Showing again added by `DEC-189`.* |

### 12.5 Demonstrator and sample data

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-033 | An administrator shall be able to open a demonstration session, choosing real schools and test accounts, while no other session is open; everything created in it is tagged with the session (school situation, school-record proposals, submissions, difficulty reports, reviews, files, success stories, articles, help offers and requests, ratings, opinions, notifications, feedback reports, flags, connection requests, test accounts' consent records, alert log entries, work-queue items, email send log entries, contact messages). | Must | Agreed | BR-008 | `DEC-106`, `DEC-089`; FR-SCH-025 | *List completed by `DEC-134`.* *Amended by `DEC-161`.* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-034 | "End and delete" shall remove everything tagged with the session, including the test accounts' consent records (exception to NFR-015), remove the test representatives' role and return the schools to *not reported*; only the session log (who opened and closed it, when) and the session's audit-log entries are kept. An administrator is reminded of a session still open after 24 hours. | Must | Agreed | BR-008 | `DEC-106`, `DEC-025` | Emails already sent cannot be recalled (FR-NOTIF-047). *The session's audit-log entries are kept (`DEC-133`).* *Amended by `DEC-161`.* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-035 | Within an open session, an administrator shall assign the school-representative role directly to a labelled test account; the role ends with the session. Real accounts obtain it only by invitation. | Must | Agreed | BR-008 | `DEC-115`, `DEC-016` | Only exception to FR-ACC-022. *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-036 | Session data shall be shown only to the test accounts chosen for the session and to signed-in staff within their role's permissions, labelled "Live demonstration — Sample"; visitors and other users still see the school as before (FR-MAP-005). | Must | Agreed | BR-008 | `DEC-107`, `DEC-042` | *Amended by `DEC-146`; the session log is read by administrators.* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-037 | Partner reviewers shall receive labelled non-staff test accounts (general user); the school-representative and staff roles are shown by the team in guided demonstrations. | Must | Agreed | BR-008 | `DEC-108`; FR-ACC-032 | *Raised to Must by `DEC-179` (staff tools of Must modules).* *Applies when demonstrator mode is on (FR-ACC-038).* |
| FR-ADM-038 | Staff shall be able to mark an item as "Sample" when creating it (sample reports, fictitious articles, sample recommendations), sample items may also be loaded as a labelled set (NFR-036), and administrators can list sample items and remove them together. | Must | Agreed | BR-008 | New — proposed by Claude; `DEC-002`, `DEC-065` | *Raised to Must by `DEC-179` (needed by Must rows).* *Applies when demonstrator mode is on (FR-ACC-038).* *Sample sets added by `DEC-182`.* |
| FR-ADM-039 | No environment shall attach fictitious scores, reviews, submissions, help exchanges, posts or air-quality readings to real schools; sample data exists only in demonstrator mode and is labelled (FR-SCH-023, NFR-036). | Must | Agreed | BR-008 | `DEC-025`; FR-SCH-023 | *Rewritten by `DEC-180` for the rewrite from scratch.* |

### 12.6 Audit

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-040 | Every staff and administrator action that changes data or records a decision shall be logged with who, what, when and which item — role grants and removals, invitations, suspensions, reinstatements, deletions, school-record and solution-group changes, review decisions, report moderation, labels, featuring, status changes, connections, demonstration sessions, exports. User-written text is not copied into the log. | Must | Agreed | — | `DEC-110`; `CON-001`, `CON-004` | Retention → area `NFR`. *Entries never hold visitor emails or the identities of users who chose Need or Support; a connection is logged as operator, report and connection identifier (`DEC-142`).* *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-041 | Only administrators shall read the audit log; nobody can edit or delete entries. | Must | Agreed | — | `DEC-110` | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-042 | When a staff account is deleted, its audit entries shall keep its role and an internal identifier, without its name or email. | Must | Agreed | — | New — proposed by Claude; `DEC-021` | *Raised to Must by `DEC-179` (needed by Must rows).* |
| FR-ADM-043 | Reviews and replies shall be shown to school representatives and submitters as made by "Moderator", "Editor" or "AirConnect Hanoi operators", not by a person's name. | Must | Agreed | — | New — proposed by Claude; FR-ACC-011, FR-SUB-029 | *Raised to Must by `DEC-179` (privacy and legal, SC-6).* |

### 12.7 Analytics and partner reports

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-044 | An analytics page for administrators and operators shall show: participating schools; share with at least one verified group; share with groups 2 and 3 verified (from public statuses, not the school situation); verified updates per month; pending items per role; reports handled and time to first reply; articles published; help requests, acceptances and connections; difficulty reports by difficulty category and solution group; 7-day average AQI per station. In demonstrator mode the figures are labelled "Sample". | Must | Agreed | BR-008 | `D3:L0124–L0131`; Vision & Scope §2.2; `DEC-104` | *Amended by `DEC-167`.* *Raised to Must by `DEC-179` (analytics and operations in the MVP).* *Wording aligned with demonstrator mode by `DEC-181`.* |
| FR-ADM-045 | Analytics shall not rank schools ("top active schools") and shall not count article views or track user behaviour. | Won't | Agreed | — | `D3:L0130–L0131`; `DEC-104`, `DEC-039`, `DEC-011` | — |
| FR-ADM-046 | Administrators shall be able to export the analytics figures as CSV, by month and by ward / commune; cells counting fewer than 5 items are suppressed; difficulty reports appear only as counts by difficulty category and solution group, never by school; no contact detail is exported; each export is logged. | Must | Agreed | BR-008 | `D1:L0300–L0307`; `DEC-105`; FR-FBK-029 | Written partner reports are prepared by the team. *No air-quality figures until WAQI answers (`DEC-129`).* *Raised to Must by `DEC-179` (analytics and operations in the MVP).* |
| FR-ADM-047 | The analytics page shall show workload per role (queue size, overdue items, median time to review and to first reply), not per person, and list for operators the participating schools with no verified update for 6 months. | Could | Agreed | BR-003 | New — proposed by Claude | — |

### 12.8 Operational monitoring

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-048 | Administrators shall have a status page: last successful air-quality fetch; stations reporting and stations older than 2 hours; state of the hourly alert check; failed emails, with addresses partly masked. | Must | Agreed | BR-001 | `D1:L0019` (D1 proposal); `DEC-116`; FR-AQ-020, FR-AQ-021 | *A masked address does not make a visitor's email visible (`DEC-133`).* *No recommendation job (`DEC-134`).* *Raised to Must by `DEC-179` (analytics and operations in the MVP).* |
| FR-ADM-049 | Administrators shall be notified (list and email) when the air-quality feed has failed for more than 3 hours or when email failures are frequent. | Must | Agreed | BR-001 | `DEC-116` | "Frequent" → area `NFR`. *Raised to Must by `DEC-179` (analytics and operations in the MVP).* |

### 12.9 Excluded

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| FR-ADM-050 | A periodic public summary of feedback reports produced by the platform. | Won't | Agreed | — | `D1:L0033` (D1 proposal: "tổng hợp lại định kỳ"); New — proposed by Claude | Reports already show status and progress summaries (FR-FBK-020); partners get CSV figures. |

### 12.10 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Management boards review "in rotation" (`D1:L0030`, D1 proposal) | Shared queues with take / release / reassign | `DEC-103` |
| Admin KPIs "Top active schools", "User engagement metrics" (`D3:L0130–L0131`) | Won't | `DEC-104`, `DEC-039` |
| "Registered schools", "share with purifiers / monitoring" (`D3:L0126–L0127`) | Participating schools; share from verified groups 2 and 3 | `DEC-104` |
| Admin can see the connections (`D3:L0092`) | Counts of help requests only; escalations in full for operators | `DEC-104`; FR-HELP-016 |
| School data from the Department's website or crawling (`D3:L0038`) | Spreadsheet compiled by the team from public sources | `DEC-109`; FR-SCH-028 |
| One "admin" role with super / normal sub-types (existing code) | Four staff roles | `DEC-015` |

### 12.11 Questions moved to other areas

| Question | Area |
|---|---|
| What each staff role may see (school situation, difficulty reports, histories, visitor emails, Need / Support identities) | Roles and permissions matrix |
| Retention of the audit log, analytics data, contact-form messages, closed reports and demonstration remnants | `NFR` |
| Staff account protection (two-factor sign-in, sessions, sign-out on role removal); plain-text passwords in the existing seed | `NFR` |
| Technical monitoring (servers, errors); bounce handling; threshold for "frequent" email failures; security of CSV exports | `NFR` |

---

## 13. NFR — Non-functional requirements

Decisions: `DEC-002`, `DEC-003`, `DEC-011`, `DEC-012`, `DEC-050`,
`DEC-092`, `DEC-100`, `DEC-101`, `DEC-118`–`DEC-133`; constraints `CON-001`,
`CON-002`, `CON-004`, `CON-007`. Candidates gathered from all sources and
from areas 1–12 (29 questions moved in, 49 source statements, 32 implied
requirements, 46 facts about the existing code, 22 external fact-checks, 71
questions, 11 inconsistencies):
[`sources/register/NFR_candidates.md`](sources/register/NFR_candidates.md).
Legal facts come from secondary sources (official Vietnamese databases
refused automated access); they must be checked with Vietnamese legal advice
before a pilot. Rows marked *New* have no source; they were proposed as
defaults and confirmed by the product owner. **All rows of this area were
agreed by the product owner on 2026-11-26.**

### 13.1 Online demonstrator and legal status

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-001 | The online demonstrator shall be readable by everyone. Registration, the feedback form and the contact form shall be built in full and usable by test accounts only, showing "Demonstrator — forms are limited to test accounts" to anyone else. Registration and a form used without signing in (feedback report, contact form) are accepted only with an email address on the team's allow-list (`DEC-101`); an account registered this way is a labelled test account (FR-ACC-036). | Must | Agreed | BR-008 | `DEC-118`, `DEC-002` | Opening to real users needs a new decision. *No-account flows: `DEC-134`.* *Applies when demonstrator mode is on (FR-ACC-038).* *Amended by `DEC-181`: the contact form is open in demonstrator mode within these limits; there is no separate switch.* *Amended by `DEC-183`: registration with allow-listed addresses.* |
| NFR-002 | The online demonstrator shall ask search engines not to index it. | Must | Agreed | BR-008 | `DEC-118` | *Applies when demonstrator mode is on (FR-ACC-038).* *Raised to Must by `DEC-182` (named in FR-ACC-038).* |
| NFR-003 | Before any real personal data is collected (pilot), an organisation shall act as data controller, and the impact-assessment and cross-border-transfer dossiers and the Decree 147/2024 status shall be settled with Vietnamese legal advice. | Won't | Deferred | — | `DEC-118`, `DEC-119`; `CON-001` | Pilot gate. *Must at the pilot.* |
| NFR-004 | Until an organisation takes the data-controller role at the pilot gate (NFR-003), the named team members shall be the data controllers, reachable through one shared contact address. | Must | Agreed | — | `DEC-119` | *Rephrased by `DEC-181`: a rule of the demonstrator phase, not of demonstrator mode.* |

### 13.2 Privacy and personal data

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-005 | The privacy notice shall state the controllers and contact, the purposes, the data collected by each form, consent as legal basis, the processors (hosting, email, map tiles), storage and processing outside Vietnam, retention periods including the backup retention of the host (set in the hosting ADR), what is kept after an account is deleted (an internal identifier, and the email address in consent records), and people's rights. | Must | Agreed | — | `DEC-119`, `DEC-120`, `DEC-126`; `CON-001` | *Amended by `DEC-159`.* *In demonstrator mode the privacy notice describes the processing that actually takes place (`DEC-169`).* *Backup retention amended by `DEC-181`.* *`DEC-192`: host Railway (data in Singapore, provider based in the United States), backups kept up to 27 days (ADR 0007); email processor Scaleway, France (ADR 0008).* *`DEC-199`: host Google Cloud Platform (data in Singapore), backups kept up to 7 days (ADR 0010); replaces the Railway note of `DEC-192`.* |
| NFR-006 | The system shall record each consent (privacy notice accepted at registration — never pre-ticked —, alert-email opt-in and withdrawal, help-request acceptance, Need / Support agreement) with the date, the wording or notice version, and the channel. | Must | Agreed | — | `DEC-092`, `DEC-126`; FR-NOTIF-006 | — |
| NFR-007 | The schema shall never hold the health status, birth date, sex or phone number of users. | Must | Agreed | — | `DEC-011`, `DEC-020`, `DEC-131` | *Rewritten by `DEC-180`: the rewrite starts from an empty database (no data migrated from the discarded code).* |
| NFR-008 | Metadata (EXIF, including GPS location) shall be stripped from every uploaded image. | Must | Agreed | — | New — proposed by Claude; location is sensitive data (fact-check) | — |
| NFR-009 | The browser shall contact no third-party host other than the map-tile server: marker icons, fonts and images are served by the platform, and share buttons are plain links without third-party scripts. | Must | Agreed | — | New — proposed by Claude; FR-HBK-023, FR-FBK-013 | *Raised to Must by `DEC-180`.* |
| NFR-010 | Requests from people about their data (access, correction, deletion, withdrawal) shall be received through the contact form or by email to the address given in the privacy notice, which is not limited to test accounts, and answered within 15 days; a request received by email is entered by an administrator as a contact message of the type "request about my account or data". | Must | Agreed | — | New — proposed by Claude; `CON-001` | Legal deadlines to check before the pilot. *Handled by administrators only (`DEC-144`); email channel `DEC-156`.* *Amended by `DEC-163`.* *Raised to Must by `DEC-180`.* |
| NFR-011 | A one-page breach procedure shall name who decides, and require notifying A05 (Ministry of Public Security) within 72 hours of a breach involving real personal data. | Must | Agreed | — | Law 91/2025 (fact-check) | *Raised to Must by `DEC-180`.* |

### 13.3 Retention

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-012 | The system shall delete: unverified accounts after 7 days; rejected reports and their photos 30 days after rejection; rejected or withdrawn reviewable items (group updates with their attachments, school-record proposals, school-situation changes, success stories, help offers, representatives' articles) 30 days after the decision; notification-list items after 12 months; alert logs, email send logs and server logs after 30 days; tokens and sessions at use or expiry, except unsubscribe tokens, kept until the account is deleted. Email send logs store addresses masked, and blocked addresses are stored only as a one-way hash. | Must | Agreed | — | `DEC-126`; `CON-001` | *Amended by `DEC-160`.* *Detail: `DEC-168`.* *In demonstrator mode, data is deleted on request and when the demonstrator ends; these periods apply once real users are admitted (`DEC-169`).* |
| NFR-013 | Daily recommendations shall be computed on display and not stored. | Must | Agreed | — | `DEC-126`; FR-DASH-011 | *Raised to Must by `DEC-180`.* |
| NFR-014 | Air-quality history shall be kept as WAQI allows, and 2 years until WAQI answers. | Must | Agreed | — | `DEC-126`, `DEC-050`; FR-AQ-022 | *Raised to Must by `DEC-180`.* |
| NFR-015 | Consent records shall be kept as a minimal record, with the account's internal identifier and email address, until 1 year after withdrawal or account deletion; consent records of test accounts created in a demonstration session are deleted by "End and delete" (FR-ADM-034). | Must | Agreed | — | `DEC-126` | Exception to FR-NOTIF-015. *Amended by `DEC-159`, `DEC-161`.* |
| NFR-016 | Retention of published reports, opinions, connections, help requests, contact messages, the audit log (including demonstration-session logs), accounts without sign-in, school-situation history, difficulty reports, reviews, representative assignments and invitations, private replies, flags, content versions, work-queue items, job runs, blocked addresses and deactivated schools. | Won't | Deferred | — | `DEC-126` | Decided at the pilot. *Amended by `DEC-160`.* |
| NFR-059 | When an account is deleted, its kept feedback reports and opinions shall lose every link to the account and show "Former user" as author; their text and photos are kept unchanged. | Must | Agreed | — | `DEC-134`, `DEC-021`; FR-ACC-031 | *Raised to Must by `DEC-180`.* |
| NFR-060 | Analytics figures shall be computed on display (and on CSV export) and not stored separately. | Must | Agreed | — | `DEC-134`; FR-ADM-044, NFR-024 | *Raised to Must by `DEC-180`.* |

### 13.4 Security

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-017 | Passwords shall be at least 8 characters, allow at least 64, have no composition rules, refuse common and known-breached passwords, and be hashed with Argon2id (19 MiB, t = 2, p = 1). | Must | Agreed | — | `DEC-122`; FR-ACC-015 | *Amended by `DEC-180`: no existing hashes to migrate.* |
| NFR-018 | Sign-in shall issue a 15-minute JWT access token and a rotating refresh token in HttpOnly, Secure, SameSite cookies, never in browser storage. Refresh lifetime: general users 30 days with "remember me"; staff 12 hours, ending after 2 hours of inactivity. | Must | Agreed | — | `DEC-124` | *The cookie set-up across the frontend and backend domains is decided in an ADR (`DEC-180`).* *Clarified by `DEC-193` (ADR 0009): the 30 days are counted from sign-in; without "remember me" the cookies end with the browser and the session after 24 hours without activity; frontend and API share one origin.* |
| NFR-019 | A per-account token version shall be checked on every request; a password change, role removal, suspension or deletion increments it, so existing tokens are refused at once. Permissions are checked on the server for every request. | Must | Agreed | — | `DEC-124` | — |
| NFR-020 | Verification links shall last 48 hours, reset links 1 hour and invitations 14 days; each works once and is invalidated by a newer one; unsubscribe links do not expire. | Must | Agreed | — | `DEC-125`; FR-ACC-006, FR-ACC-014, FR-ACC-022 | — |
| NFR-021 | Rate limits: 3 verification resends per hour per account; 3 reset requests per hour per address with a neutral answer; 20 invitations per day per administrator; 5 feedback reports and 3 contact messages per hour per IP; temporary lock of 15 minutes after 10 failed sign-ins, with a notice email, lifted at once by a password reset; honeypot field on public forms; no CAPTCHA unless abuse appears. | Must | Agreed | — | `DEC-125` | *Amended by `DEC-166`.* *Raised to Must by `DEC-180`.* |
| NFR-022 | Two-factor sign-in for staff. | Won't | Deferred | — | `DEC-123` | Decided at the pilot. |
| NFR-023 | Uploads shall accept JPEG, PNG and WebP images up to 5 MB and PDF documents up to 10 MB; images are re-encoded; files are stored outside the application container and stay private until approved; videos are links to a video platform, not uploads. | Must | Agreed | — | New — proposed by Claude; FR-SUB-007, FR-FBK-003, FR-HBK-016 | *Detail: `DEC-168`.* *Raised to Must by `DEC-180`.* |
| NFR-024 | CSV exports shall be generated on demand and not stored, and cells shall be protected against spreadsheet formula injection. | Must | Agreed | — | New — proposed by Claude; FR-ADM-046 | *Raised to Must by `DEC-180`.* |
| NFR-025 | The platform shall send standard security headers (content security policy, HSTS, frame protection), use HTTPS only and validate all input on the server. | Must | Agreed | — | New — proposed by Claude | — |
| NFR-026 | No secret or password shall be committed to the repository; secrets are scanned in CI; the first administrator is created at installation with a one-time password. | Must | Agreed | — | `DEC-131`; FR-ACC-020 | *Rewritten by `DEC-180`.* |

### 13.5 Email delivery

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-027 | Emails shall be sent by a transactional email service (Singapore or EU region if offered, free tier) from the team's domain with SPF, DKIM and DMARC. | Must | Agreed | — | `DEC-130`, `DEC-120` | Provider recorded in an ADR. |
| NFR-028 | A hard bounce or spam complaint shall put the address — of an account, a visitor or a contact-form sender — on the blocked-address list, stored as a one-way hash, and stop sending to it. | Must | Agreed | — | `DEC-130` | *Amended by `DEC-160`, `DEC-166`.* *Raised to Must by `DEC-180`.* |
| NFR-029 | Email failures shall count as "frequent" (FR-ADM-049) at 5 failures in one hour or more than 10 % of emails in 24 hours. | Must | Agreed | — | `DEC-130` | — *Raised to Must by `DEC-189` (used by FR-ADM-049).* |
| NFR-030 | Every email footer shall read "AirConnect Hanoi — independent student project" and link to the contact form. | Should | Agreed | — | `DEC-130`, `DEC-100` | — |
| NFR-031 | In the demonstrator, a technical allow-list, kept by the team as configuration outside the interface, shall make it impossible to send email to any address outside the team's list. | Must | Agreed | BR-008 | `DEC-130`; FR-NOTIF-046 | *Amended by `DEC-166`.* *Applies when demonstrator mode is on (FR-ACC-038).* |

### 13.6 Hosting and operations

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-032 | The platform shall run on a .org or .com domain controlled by the team, on a managed host in the Singapore region. | Must | Agreed | — | `DEC-120` | Region recorded in an ADR. *Amended by `DEC-180`: the provider is chosen in an ADR with the Angular and Spring Boot architecture.* *Provider: Railway, Singapore region (`DEC-192`, ADR 0007).* *Provider: Google Cloud Platform, Singapore (`DEC-199`, ADR 0010); replaces Railway.* |
| NFR-033 | Database and uploaded files shall be backed up, and one restore tested; data loss at most 24 hours; restore within 1 working day. | Must | Agreed | — | `DEC-131` | — |
| NFR-034 | The demonstrator shall run best effort. Within 24 hours before each scheduled partner review the team runs a production checklist of the main demonstration flows and deploys nothing; during the review one team member is on call. Maintenance happens outside 06:00–18:00 Hanoi time. | Should | Agreed | BR-008 | `DEC-131`; FR-DASH-018 | *Measure: `DEC-134`.* *Applies when demonstrator mode is on (FR-ACC-038).* *The maintenance window (outside 06:00–18:00 Hanoi time) applies in every mode (`DEC-181`).* |
| NFR-035 | Application errors and uptime shall be monitored. | Must | Agreed | — | `DEC-131`, `DEC-116` | *Raised to Must by `DEC-180`.* |
| NFR-036 | Staging, production and pull-request environments shall stay separate. Production shall hold no fictitious data except sample items in demonstrator mode, which may be loaded as a set: each is labelled Sample, none is attached to a real school (FR-ADM-039) and administrators can remove them together (FR-ADM-038); with demonstrator mode off, production holds none. | Must | Agreed | — | `DEC-131`, `DEC-025` | *Sample sets allowed in demonstrator mode by `DEC-182`.* *Clarified by `DEC-192`: production always on; staging deployed when needed; pull-request environments are CI checks against a throw-away database, not deployments (ADR 0007).* |
| NFR-037 | A go-live checklist shall be completed before the platform goes online: no secret in the repository, no fictitious seed data, WAQI notified, legal pages published, email allow-list configured, demonstrator mode on. | Must | Agreed | BR-008 | `DEC-131`, `DEC-050` | *Rewritten by `DEC-181` for the rewrite from scratch (`DEC-180`): empty database, no old fields to remove; a rule of the demonstrator phase.* |
| NFR-038 | After downtime, missed alerts shall not be sent late. | Should | Agreed | — | New — proposed by Claude; `DEC-099` | *Amended by `DEC-134`: there is no 06:00 job.* |
| NFR-039 | Automated tests shall cover the core rules (permissions, review states, completion score, alert thresholds, retention jobs) and run in CI. | Must | Agreed | — | New — proposed by Claude | *Raised to Must by `DEC-180`.* |
| NFR-040 | The demonstrator shall use free tiers wherever possible, within a monthly cost ceiling of 20 USD, with an alert at 80 % of it. | Should | Agreed | — | New — proposed by Claude | *Ceiling set by the product owner (`DEC-134`).* |

### 13.7 Accessibility, devices and performance

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-041 | The platform shall target WCAG 2.2 AA. | Must | Agreed | — | `DEC-127` | Full audit at the pilot. *Raised to Must by `DEC-180`.* |
| NFR-042 | Colour shall never be the only means of conveying information (statuses, markers, pollution levels); every function shall work with a keyboard, with the school list as the alternative to the map; images have alternative text; contrast meets WCAG 2.2 success criteria 1.4.3 (text) and 1.4.11 (non-text). | Must | Agreed | — | `DEC-127` | *Applies in every mode (`DEC-180`).* |
| NFR-043 | The platform shall support the last two versions of Chrome, Safari on iOS, Firefox, Edge and Samsung Internet, and the in-app browsers of Zalo and Facebook, from 360 px wide, mobile first; the map page keeps its list and filters on phones. | Must | Agreed | — | `DEC-128` | — |
| NFR-044 | Targets: Core Web Vitals "good" on a mid-range phone over 4G; the map library loaded on the map page only; API p95 under 500 ms. | Should | Agreed | — | `DEC-128` | Measured at the pilot. *Amended by `DEC-180`.* |

### 13.8 Language and content

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-045 | The interface, emails and legal pages shall be in English; names of schools, wards / communes and authorities keep their Vietnamese form. | Must | Agreed | — | `DEC-012`, `DEC-121`; FR-NOTIF-009 | — |
| NFR-046 | Interface strings shall be kept in one place so that a later translation is possible, without building a multi-language feature. | Could | Agreed | — | New — proposed by Claude; `DEC-012` | — |
| NFR-047 | Text input shall be stored in Unicode NFC; length limits count characters; fonts shall include Vietnamese glyphs. | Must | Agreed | — | New — proposed by Claude; `DEC-074` | — |
| NFR-048 | Lists shall sort Vietnamese names by Vietnamese order (Đ after D), and every text search shall ignore diacritics: school search (FR-MAP-013) and, once built, article search (FR-HBK-005). | Must | Agreed | — | New — proposed by Claude; FR-MAP-011, FR-MAP-013, FR-HBK-005 | *Raised to Must by `DEC-180`.* *Reworded by `DEC-182`.* |
| NFR-049 | Dates shall be shown as day / month / year and times in 24-hour Hanoi time. | Must | Agreed | — | New — proposed by Claude | *Raised to Must by `DEC-180`.* |
| NFR-050 | Public texts shall use plain language suited to parents and teachers: sentences of at most 25 words, technical terms explained where first used, and each public page read by one person outside the team before a partner review. | Should | Agreed | — | New — proposed by Claude | *Measure: `DEC-134`.* |
| NFR-051 | Moderators able to read Vietnamese for reports written in Vietnamese. | Won't | Deferred | — | `DEC-074` | Staffing at the pilot. |

### 13.9 Third-party terms and attribution

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-052 | Map tiles shall be loaded from `tile.openstreetmap.org` with the URL of the OSM tile policy (no `{s}` subdomains), a linked attribution and no prefetching; another provider or self-hosted tiles are chosen before the pilot. | Must | Agreed | — | `DEC-129` | — |
| NFR-053 | The WAQI notification shall describe the project exactly and ask about storing history and including AQ averages in exports; until WAQI answers, CSV exports contain no air-quality figures. | Must | Agreed | — | `DEC-129`, `DEC-050`; `CON-002` | — |
| NFR-054 | Handbook images and summaries shall be used only with a recorded licence or permission, and credited. | Should | Agreed | BR-004 | New — proposed by Claude | — |

### 13.10 Labels and legal pages

| ID | Requirement | Priority | Status | BR | Sources | Notes |
|---|---|---|---|---|---|---|
| NFR-055 | Every page shall show a small band "Demonstrator — sample content, forms limited to test accounts". | Must | Agreed | BR-008 | `DEC-132` | *Applies when demonstrator mode is on (FR-ACC-038).* |
| NFR-056 | Every page shall have a footer with the legal pages, the contact form, "Independent platform — not an official portal" and the map and air-quality attributions. | Must | Agreed | — | `DEC-132`; `CON-002`, `CON-004` | — |
| NFR-057 | The platform shall publish, in English: privacy notice, terms of use, community standards, data sources and attribution, about and disclaimer (not medical advice, not official), accessibility statement. | Must | Agreed | — | `DEC-132`, `DEC-121` | No cookie banner: no non-essential cookies. |
| NFR-058 | The demonstrator label shall also appear in shared-link previews, CSV exports and emails. | Should | Agreed | BR-008 | `DEC-132` | *Applies when demonstrator mode is on (FR-ACC-038).* |

### 13.11 Source statements not carried over

| Source statement | Outcome | Decision |
|---|---|---|
| Users register freely in the first release (prototype; existing code) | Writing limited to test accounts in the online demonstrator | `DEC-118` |
| Plain-text shared passwords in the seed (existing code) | Removed; first administrator at installation | `DEC-131` |
| 7-day token in browser storage (existing code) | 15-minute JWT and refresh token in HttpOnly cookies | `DEC-124` |
| `{s}.tile.openstreetmap.org` with unlinked attribution (existing code) | OSM policy URL and linked attribution | `DEC-129` |

### 13.12 Questions moved to later documents

| Question | Document |
|---|---|
| Email provider; hosting provider and region; session cookies across the frontend and backend domains | Architecture decision records |
| Wording of the privacy notice, terms and community standards | Legal pages (drafted before go-live) |
| Who may see which staff-only data | Roles and permissions matrix |
| Pilot gate: controller organisation, dossiers to A05, Decree 147 status, .vn and hosting in Vietnam, staff two-factor sign-in, remaining retention periods | Pilot plan |

---
