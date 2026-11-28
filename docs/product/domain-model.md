# Domain model — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 2.2 | Product owner | 2026-11-28 |

**Changes in 2.2** (`DEC-189`): school location optional; audit actions completed; an escalated help request can be withdrawn (§4.19, §4.20).

**Changes in 2.1** (`DEC-185`): work-queue item type *abuse case*, routed to administrators (§4.20).

**Changes in 2.0** (`DEC-181`): merged confirmation methods and note rule (E04); about block without partner organisation (E27); step-down and deletion requests received by email entered as contact messages (E35, §4.16); "in demonstrator mode" for switchable behaviour; backup retention set in the hosting ADR; the model is the basis of the rewrite (`DEC-170`).

This document is the *logical* domain model of the platform: the entities, their
attributes, relationships, invariants, lifecycles and data classification. It is
technology-independent: it names no database, table, framework or API. It was
built from [`requirements-register.md`](requirements-register.md) v1.2,
[`roles-and-permissions.md`](roles-and-permissions.md) v1.0 and
[`decision-log.md`](decision-log.md) (`DEC-157`…`DEC-168` record the decisions
this model needed). Terms are used as defined in [`glossary.md`](glossary.md).
Who may do and see what is stated in `roles-and-permissions.md`; each entity
below links to the rows that govern it. The model is the basis of the new
implementation (Angular and Spring Boot rewrite, `DEC-170`).

**Conventions.**

- **Types.** `text`, `long text`, `rich text` (text with illustrations),
  `number`, `boolean`, `date`, `date-time`, `enum{…}`, `geo point` (latitude,
  longitude), `file`, `URL`, `email address`, `secret hash`, `ref → Entity`
  (reference to another entity), `list of …`. Lengths are in characters.
- **Req.** `Req` required · `Opt` optional · `Cond` required when the condition
  in the rules column holds.
- **Technical attributes.** Every entity has an identifier and created / updated
  date-times. They are not listed unless a requirement gives them a business
  use; then the row is marked *(technical)*. An attribute marked *(technical)*
  is never shown to users unless its row says so.
- **Shared attribute groups** (SG-1 … SG-4, §2.0) are listed once; an entity
  that uses one has a row "includes SG-n".
- **Derived values** are not attributes; they are listed in §5 with their rule.
- **Classification levels.** *Public* — shown to everyone. *Internal* — staff
  and / or the school concerned; no personal data. *Personal* — identifies a
  person, directly or through an account. *Sensitive personal* — health or
  location data about an identifiable person (glossary *Sensitive personal
  data*). By design no entity stores sensitive personal data (FR-ACC-009,
  FR-DASH-021, FR-SCH-020, NFR-007, NFR-008); the classification line says where
  it could leak in and what prevents it.
- **Sources.** Requirement IDs (FR-…, NFR-…) refer to the register, constraint
  IDs (CON-…) to [`vision-and-scope.md`](vision-and-scope.md); decision IDs are in back-quotes (`DEC-…`). A rule taken from a decision of this
  model cites `DEC-157`…`DEC-168`; §7 lists them.
- **Lifecycles** (§4) draw every allowed transition; a transition that is not
  drawn is not allowed.

---

## 1. Overview

```mermaid
flowchart LR
  ACC["Accounts and roles"]
  SCH["Schools"]
  SUB["Solution groups, submissions and review"]
  AQ["Air quality"]
  HBK["Handbook and editorial content"]
  FBK["Feedback board and contact"]
  DASH["Dashboard and alerts"]
  HELP["School-to-school help"]
  NOTIF["Notifications and email"]
  ADM["Staff work, audit and analytics"]
  DEMO["Demonstration sessions"]
  LEGAL["Consent"]
  ACC -->|represents, links| SCH
  SCH -->|sends| SUB
  SUB -->|verified groups enable| HELP
  SUB -->|verified groups enable| HBK
  AQ -->|nearest station| SCH
  AQ -->|levels and readings| DASH
  ACC -->|submits, reacts| FBK
  FBK -->|related school| SCH
  DASH -->|alerts| NOTIF
  SUB -->|items to handle| ADM
  FBK -->|items to handle| ADM
  HELP -->|escalations| ADM
  ADM -->|events| NOTIF
  DEMO -->|tags items of| SCH
  ACC -->|gives| LEGAL
  HELP -->|acceptance| LEGAL
  FBK -->|connection| LEGAL
```

| Area | Entities |
|---|---|
| [2.1 Accounts and roles](#21-accounts-and-roles) | Account, Role grant, School representative assignment, Representative invitation, Email settings, Security token |
| [2.2 Schools](#22-schools) | School, Ward / commune, School-record proposal, School situation, School-situation change |
| [2.3 Solution groups, submissions and review](#23-solution-groups-submissions-and-review) | Solution group, Submission, Group update, Difficulty report, Difficulty category, Review, Uploaded file |
| [2.4 Air quality](#24-air-quality) | Air-quality source, Monitoring station, Air-quality reading, Pollution level |
| [2.5 Handbook and editorial content](#25-handbook-and-editorial-content) | Article, Content version, Article rating, Success story, Home content block |
| [2.6 Feedback board and contact](#26-feedback-board-and-contact) | Feedback report, Pollution-cause type, Forwarded-to unit, Private reply, Opinion, Connection request, Flag, Contact message, Contact reply |
| [2.7 Dashboard and alerts](#27-dashboard-and-alerts) | Guidance text, Alert log entry |
| [2.8 School-to-school help](#28-school-to-school-help) | Help offer, Help request |
| [2.9 Notifications and email](#29-notifications-and-email) | Notification, Email send log entry, Blocked email address |
| [2.10 Staff work, audit and analytics](#210-staff-work-audit-and-analytics) | Work-queue item, Audit log entry, Scheduled job run |
| [2.11 Demonstration sessions](#211-demonstration-sessions) | Demonstration session |
| [2.12 Consent](#212-consent) | Consent record |

Entity names are glossary terms. *Group update*, *guidance text*, *contact
message* and *flag* appear in the interface and are added to the glossary;
the other names without a glossary entry (security token, uploaded file,
content version, article rating, home content block, forwarded-to unit,
private reply, contact reply, alert log entry, email send log entry, blocked
email address, work-queue item, audit log entry, scheduled job run) are
technical names used in documents and code only (`DEC-157`).

---

## 2. Entities

### 2.0 Shared attribute groups

**SG-1 Session tag** — on every item created inside a demonstration session.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Demonstration session | ref → Demonstration session | Cond | Set on every item created while a session is open by one of its test accounts, and on every item staff or the system create about a tagged item (reviews, files, notifications, queue items, consent records, email send log entries). The item is shown only to the session's test accounts and to staff within their role's limits, labelled "Live demonstration — Sample"; "End and delete" deletes it. | FR-ADM-033, FR-ADM-034, FR-ADM-036, FR-SCH-026, `DEC-146`, `DEC-161` |

**SG-2 Sample label** — on items staff create as fictitious sample content.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Sample | boolean | Req | Default false. Set only by staff when creating the item; shown as "Sample"; administrators list and remove sample items together. A sample item is never attributed to a real school. | FR-ADM-038, FR-ACC-036, FR-HBK-014, FR-FBK-031, `DEC-153` |

**SG-3 Expert-review label** — on health-related content (CON-007).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Draft label shown | boolean | Req | "Draft — not yet reviewed by experts". True when the content is created; only an administrator sets it to false; any later edit sets it back to true. | FR-ADM-017, FR-HBK-013, FR-HOME-017, FR-AQ-025, FR-DASH-008, `DEC-113` |
| Reviewing expert name | text | Cond | Required to remove the label. Recorded with the expert's consent and shown publicly next to the content while the label is off. | FR-ADM-017, `DEC-162` |
| Reviewing expert qualification | text | Cond | As the name. | FR-ADM-017, `DEC-162` |
| Expert consent date | date | Cond | Date the expert agreed to be named; required to remove the label. | NFR-006, `DEC-162` |
| Expert review date | date | Cond | Required to remove the label; shown with the name. | FR-ADM-017 |

When an edit brings the label back, the three expert fields and the review date
are cleared; the reviewed text stays in its content version (`DEC-162`).

**SG-4 Reviewable item** — items that go through the review workflow
(`DEC-029`): group updates, school-record proposals, school-situation changes,
success stories, help offers and representatives' articles. Each decision is a
Review (§2.3).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Review state | enum{pending, approved, changes requested, rejected, withdrawn} | Req | *pending* when sent; back to *pending* when edited and resent — the same item is edited, and the next decision adds a new Review. | FR-SUB-024, FR-SUB-026, FR-SUB-028, FR-HBK-007, FR-HBK-016, FR-HELP-002, `DEC-029`, `DEC-157` |
| Sent at | date-time | Req | Latest sending or resending. | FR-SUB-011, `DEC-157` |
| Withdrawal cause | enum{by the representative, solution group retired, group no longer verified, record edited directly} | Cond | When withdrawn. The three last causes are set by the system. | FR-SUB-010, FR-HELP-003, FR-ADM-029, `DEC-165` |
| Withdrawn at | date-time | Cond | When withdrawn; starts the 30-day deletion where it applies. | `DEC-160` |
| Submitting account | ref → Account | Req | Recorded; never shown to the next representative ("submitted by the school's representative") nor to administrators; removed when the account is deleted. | FR-ACC-028, FR-ACC-037, `DEC-149`, `DEC-156`, `DEC-159` |
| School | ref → School | Req | The item stays with the school after a change of representative or the account's deletion. | FR-ACC-028, FR-ACC-031, FR-HBK-010 |

A group update takes its school and submitting account from its submission.

### 2.1 Accounts and roles

#### E01 Account

*Definition.* A personal sign-in for one person aged 16 or older (glossary
*Account*). Every account has the general-user capabilities; the general-user
role is implicit and not stored (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Internal identifier *(technical)* | text | Req | Pseudonymous; the only residue kept after deletion, in audit entries, consent records and session logs. Never shown to users. | FR-ADM-042, NFR-015, `DEC-159` |
| Email address | email address | Req | Unique: at most one account per address. | FR-ACC-003, FR-ACC-007 |
| Pending new email address | email address | Opt | Replaces the email address once verified; dropped when its verification link expires (48 h). | FR-ACC-034, FR-ACC-006, NFR-020 |
| Password | secret hash | Req | 8 to at least 64 characters, no composition rules, common and breached passwords refused; Argon2id (19 MiB, t = 2, p = 1); older hashes re-hashed at the next sign-in. | FR-ACC-015, NFR-017 |
| Display name | text | Req | Shown to the person and to administrators only. | FR-ACC-003, FR-ACC-009, FR-ACC-011 |
| Age confirmation date | date | Req | Date the person confirmed the age condition; the date of birth is checked at registration (refused under 16) and not stored. | FR-ACC-004, FR-ACC-005, `DEC-019` |
| Linked school | ref → School | Opt | At most one; set, changed or removed at any time. | FR-ACC-009, FR-ACC-010, FR-MAP-026, FR-DASH-007 |
| Account state | enum{unverified, active, suspended} | Req | Unusable until the email is verified; suspension lasts until lifted. Deletion erases the account (no *deleted* state). | FR-ACC-006, FR-ACC-030, FR-ACC-035, FR-ADM-023, `DEC-159` |
| Suspension reason | long text | Cond | Required while suspended; erased with the account. | FR-ADM-023, `DEC-159` |
| Test account | boolean | Req | Default false; set only by administrators when creating the account; shown as a label. | FR-ACC-032, FR-ACC-036, `DEC-153` |
| Created at *(technical)* | date-time | Req | Shown to administrators; unverified accounts are deleted 7 days after it. | FR-ADM-022, NFR-012 |
| Last sign-in *(technical)* | date-time | Opt | Account-security data, not behaviour tracking; shown to administrators. | FR-ADM-022, `DEC-133` |
| Token version *(technical)* | number | Req | Incremented on password change, role removal, suspension or deletion; checked on every request. | NFR-019, `DEC-124` |
| Failed sign-in count *(technical)* | number | Req | Reset by a successful sign-in; the 10th consecutive failure locks the account. | NFR-021 |
| Locked until *(technical)* | date-time | Opt | Set to 15 minutes after the 10th failure, with a notice email; cleared at once by a password reset. | NFR-021, FR-NOTIF-011, `DEC-166` |

*Relationships.*
- Role grant: 1 account — 0..4 grants (FR-ACC-017, FR-ACC-018).
- School representative assignment: 1 account — 0..1 current, 0..n ended (FR-ACC-025, `DEC-158`).
- School (linked school): 0..n accounts — 0..1 school (FR-ACC-010).
- Email settings: 1 — 1 (FR-NOTIF-004). Security token: 1 — 0..n (NFR-018, NFR-020).
- Consent record: 1 data subject — 0..n records (NFR-006).
- Notification: 1 recipient — 0..n (FR-DASH-020). Alert log entry: 1 — 0..n (FR-DASH-016).
- Opinion, Article rating, Flag: 1 — 0..n each (FR-FBK-015, FR-HBK-020, FR-FBK-030).
- Feedback report (submitter): 0..1 — 0..n (FR-FBK-024).
- Demonstration session (chosen test account): 0..n — 0..n (FR-ADM-033).

*Invariants.*
- One account per person (FR-ACC-007, `DEC-010`); exception: team members also hold labelled test accounts, one per role they test (FR-ACC-032, FR-ADM-037, `DEC-166`).
- The profile holds only email address, password, display name, age-confirmation record and an optional linked school; the other attributes above are the technical and security records of area NFR (FR-ACC-009 as extended by `DEC-166`). No health data, no category (parent, teacher, pupil), no sex, date of birth or phone (FR-ACC-009, FR-DASH-021, NFR-007, `DEC-020`).
- Usable only after email verification, without staff approval (FR-ACC-006, `DEC-018`); self-registration gives only the general-user role (FR-ACC-008).
- The first administrator is created at installation; the last administrator can neither lose the role nor delete their own account (FR-ACC-020, FR-ACC-033, NFR-026).
- A suspended account cannot sign in, keeps its roles and published content, and receives only account-and-security emails and the suspension notice (FR-ACC-035, FR-NOTIF-014, `DEC-151`).
- In demonstrator mode only test accounts register and sign in (NFR-001, `DEC-118`).

*Data.*
- **Classification:** Personal — email address, pending email address, display name, password hash, linked school, age confirmation date, created at, last sign-in, suspension reason.
- **Retention:** unverified accounts deleted after 7 days (NFR-012); accounts without sign-in decided at the pilot (NFR-016); backups keep deleted data for the backup retention of the host, set in the hosting ADR (NFR-005).
- **On account deletion:** erased; only the internal identifier survives, in audit entries, consent records and session logs (FR-ACC-031, FR-ADM-042, `DEC-159`). Effects on linked items are stated on each entity.
- **On "End and delete":** test accounts are kept; their session items are deleted and the test representative role removed (FR-ADM-034).
- **Sample:** no (test accounts carry the test-account label instead, FR-ACC-032).
- **Visibility:** [ACC][rp-acc] "Own account data — view", "Other accounts — view account data", "Accounts — search by email"; [§4][rp-4] "Account email (another person's)", "Display name", "Linked school", "Creation date / last sign-in", "Age-confirmation record".

#### E02 Role grant

*Definition.* A staff role granted to an account by an administrator, on top of
general user (glossary *Role*, *Staff*). The school-representative role is E03.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Req | | FR-ACC-017 |
| Role | enum{editor, moderator, operator, administrator} | Req | | FR-ACC-017, `DEC-015` |
| Granted at | date-time | Req | Also logged in the audit log. | FR-ADM-040 |

*Relationships.* Account: 0..4 grants — 1 account.

*Invariants.*
- Unique per (account, role); a person may hold several staff roles (FR-ACC-018).
- Granted and removed by administrators only; an administrator may grant themselves a role (logged); a staff member may give up their own role, except the last administrator (FR-ACC-017, FR-ACC-033, `DEC-136`, `DEC-137`).
- Removal deletes the grant, increments the token version and returns the person's queue items to the queue (NFR-019, FR-ADM-003); the audit log keeps the event (FR-ADM-040).
- The person is notified on grant and removal (FR-NOTIF-012).
- A duty belongs only to the role a matrix row names; administrators have no implicit powers of other roles (`DEC-135`, `DEC-136`).

*Data.*
- **Classification:** Personal (links a person to a duty).
- **Retention:** while the role is held.
- **On account deletion:** erased; audit entries keep the role and the internal identifier (FR-ADM-042).
- **On "End and delete":** not applicable (staff roles are not granted in sessions).
- **Sample:** no.
- **Visibility:** [ACC][rp-acc] "Staff roles — grant to another person", "Staff roles — remove from another person", "Own staff role — give up"; [§4][rp-4] "Roles of an account".

#### E03 School representative assignment

*Definition.* The school-representative role held by one account for one school
(glossary *School representative*). Ended assignments are kept with their dates
(`DEC-158`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Cond | Required while the account exists; removed when it is deleted. | FR-ACC-022, `DEC-159` |
| School | ref → School | Req | | FR-ACC-022 |
| Origin | enum{invitation, demonstration session} | Req | Real accounts by invitation only; labelled test accounts only by direct assignment in an open session. | FR-ACC-022, FR-ADM-035, `DEC-115` |
| Invitation | ref → Representative invitation | Cond | Origin = invitation. | FR-ACC-022 |
| Started at | date-time | Req | | FR-ACC-022 |
| Ended at | date-time | Opt | Set when the assignment ends. | FR-ACC-026, `DEC-158` |
| End cause | enum{removed by an administrator, account deleted} | Cond | When ended. A step-down request is handled as a removal. | FR-ACC-026, FR-ACC-031, FR-ACC-037 |
| *(includes SG-1 Session tag)* | | Cond | Origin = demonstration session. | FR-ADM-035 |

*Relationships.* Account: 0..1 current — 1. School: 0..1 current — 1
(FR-ACC-025). Representative invitation: 0..1 — 0..1. Demonstration session:
0..n — 0..1.

*Invariants.*
- A school has at most one current representative; a person represents at most one school at a time (FR-ACC-025, `DEC-017`).
- Nobody requests or assigns the role to themselves (FR-ACC-023).
- Access to "My school" ends at once when the assignment ends (FR-ACC-037, NFR-019); it is blocked while the school is deactivated (`DEC-165`).
- A suspended representative keeps the assignment (FR-ACC-035); an administrator may remove it.
- On a change of representative, pending help requests and offers pass to the new one and notifications follow the current one (FR-HELP-013, FR-NOTIF-019); the school stays participating (FR-SCH-009).
- The representative acts only for their own school and never sees individual users (FR-ACC-027).
- Conflict of interest: the person does not review, moderate or follow up this school's items in any staff role (FR-ACC-019, FR-ADM-004, FR-ADM-005, FR-ADM-052).

*Data.*
- **Classification:** Personal (links a person to a school).
- **Retention:** current and ended assignments kept; period decided at the pilot (`DEC-160`).
- **On account deletion:** the assignment ends (end cause *account deleted*) and the account link is removed; the school's items stay (FR-ACC-031, `DEC-159`).
- **On "End and delete":** session assignments are deleted, which removes the test representative role (FR-ADM-034).
- **Sample:** no (session tag instead).
- **Visibility:** [ACC][rp-acc] "Representative role — remove", "Representative and invitation per school — view state"; [§4][rp-4] "Identity of a school's representative".

#### E04 Representative invitation

*Definition.* An administrator's invitation, by email address, for a person to
become the representative of a given school. It carries the confirmation of the
person in charge (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| School | ref → School | Req | | FR-ACC-021 |
| Invited email address | email address | Req | May belong to no account yet. | FR-ACC-021, FR-NOTIF-011 |
| Inviting administrator | ref → Account | Cond | Required while the account exists. Told in the list when the invitation is accepted or expires. | FR-NOTIF-013, `DEC-159` |
| Confirmation method | enum{phone call to the school's public number, email from the school's general address or official domain, official letter or letter from the head of school, meeting in person, other} | Req | Recorded before inviting; a new invitation needs a new confirmation. | FR-ACC-024, FR-ADM-026, `DEC-157`, `DEC-179` |
| Confirmation date | date | Req | | FR-ADM-026 |
| Confirmation note | long text | Cond | Optional; required when the confirmation method is *other*. | FR-ADM-026, `DEC-181` |
| State | enum{pending, accepted, expired, revoked} | Req | | FR-ADM-024, FR-ADM-025, `DEC-165` |
| Sent at | date-time | Req | Latest (re)send; the link is valid 14 days from it. | NFR-020 |
| Accepted at | date-time | Cond | State = accepted. | FR-ACC-022 |
| Accepting account | ref → Account | Cond | State = accepted, while the account exists; may be created during acceptance. | FR-ACC-022, `DEC-159` |
| Revocation cause | enum{by an administrator, school deactivated} | Cond | State = revoked. | FR-ADM-025, `DEC-165` |

*Relationships.* School: 0..n — 1 (at most one pending). Account (inviting
administrator): 0..n — 0..1. School representative assignment: 0..1 — 0..1 (on
acceptance).

*Invariants.*
- At most one pending invitation per school; inviting for a school that has a current representative is refused (FR-ADM-025).
- Accepting is refused when the person already represents a school; the invitation stays pending (FR-ACC-025).
- Resending (while pending) issues a new link and invalidates the old one; an expired invitation is not resent — the administrator sends a new invitation (NFR-020, `DEC-165`).
- There is no *declined* state: an invitee who does not want the role ignores it (`DEC-165`).
- 20 invitations per day per administrator (NFR-021); the invitation email is an account-and-security email (FR-NOTIF-011).

*Data.*
- **Classification:** Personal — invited email address, inviting administrator, accepting account.
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** the links to the inviting and accepting accounts are removed; the invitation is kept (`DEC-159`).
- **On "End and delete":** not applicable (sessions use direct assignment, FR-ADM-035).
- **Sample:** no.
- **Visibility:** [ACC][rp-acc] "Representative — invite a person for a school", "Representative invitation — resend / revoke", "Representative invitation — accept"; [§4][rp-4] "Invitation records and confirmation of the person in charge".

#### E05 Email settings

*Definition.* An account's choice of the workflow and alert emails it receives.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Req | One per account. | FR-NOTIF-004 |
| Review emails | boolean | Req | Default on. Review outcomes and other items about the school's items. | FR-NOTIF-003, FR-NOTIF-004, `DEC-166` |
| Help emails | boolean | Req | Default on. School-to-school help. | FR-NOTIF-004, `DEC-166` |
| Report emails | boolean | Req | Default on. Own feedback reports and connection requests. | FR-NOTIF-004, `DEC-166` |
| Staff emails | boolean | Req | Default on. New staff items, reminders and administrator alerts; meaningful only for staff. | FR-NOTIF-004, `DEC-166` |
| Alert email opt-in | boolean | Req | Default off. Each opt-in and withdrawal creates a Consent record. | FR-DASH-017, FR-NOTIF-006, NFR-006, `DEC-166` |

The group each email belongs to is in the notification catalogue (§2.9).

*Relationships.* Account: 1 — 1. Consent record: alert opt-in changes create
0..n records.

*Invariants.*
- Account-and-security emails cannot be switched off (FR-NOTIF-003).
- Workflow emails are not consent-based; switching a group on or off is not recorded as consent. Only the alert opt-in is (FR-NOTIF-006, NFR-006, `DEC-166`).
- Switching an email off never removes the item from the notification list (FR-NOTIF-004).
- A one-click unsubscribe link, working without signing in, switches off the group of the email it came in, or the alert opt-in (FR-NOTIF-005).

*Data.*
- **Classification:** Personal.
- **Retention:** life of the account.
- **On account deletion:** erased (FR-NOTIF-015).
- **On "End and delete":** not tagged (it belongs to the test account, which is kept) (`DEC-161`).
- **Sample:** no.
- **Visibility:** [NOTIF][rp-notif] "Own email settings (workflow types, alert opt-in) — change", "Workflow / alert email — one-click unsubscribe without signing in".

#### E06 Security token *(technical)*

*Definition.* A single-use email link or a sign-in refresh token (FR-ACC-009
"token version"; NFR-018, NFR-020). Invitation links belong to E04.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Req | | NFR-020 |
| Purpose | enum{email verification, email change verification, password reset, unsubscribe, refresh token} | Req | | FR-ACC-006, FR-ACC-014, FR-ACC-034, FR-NOTIF-005, NFR-018 |
| Expires at | date-time | Cond | Verification 48 h; reset 1 h; refresh 30 days for general users with "remember me", 12 h for staff, ending after 2 h of inactivity. Unsubscribe tokens do not expire. | NFR-018, NFR-020 |
| Used or invalidated at | date-time | Opt | Each link works once and is invalidated by a newer one; refresh tokens rotate. Unsubscribe tokens are reusable. | NFR-018, NFR-020, `DEC-160` |

*Invariants.* 3 verification resends per hour per account; 3 reset requests per
hour per address, with a neutral answer (NFR-021).

*Data.*
- **Classification:** Personal (security).
- **Retention:** deleted at use or expiry (NFR-012); unsubscribe tokens kept until the account is deleted (`DEC-160`).
- **On account deletion:** erased.
- **On "End and delete":** not tagged (`DEC-161`).
- **Sample:** no.
- **Visibility:** nobody; the server checks it (NFR-019).

### 2.2 Schools

#### E07 School

*Definition.* A primary, lower-secondary or upper-secondary school in Hanoi
(glossary *School*); the record exists independently of any representative.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Official name | text | Req | Vietnamese form kept; searchable without diacritics. | FR-SCH-001, FR-SCH-005, FR-MAP-013 |
| Full address | text | Req | | FR-SCH-001 |
| Ward / commune | ref → Ward / commune | Req | No district recorded. | FR-SCH-001, FR-SCH-004 |
| School level | enum{primary (tiểu học), lower-secondary (THCS), upper-secondary (THPT)} | Req | Preschools, universities and vocational schools cannot be recorded; a multi-level school is one record per level. | FR-SCH-002, FR-SCH-008 |
| Ownership type | enum{public (công lập), private (tư thục), international (quốc tế)} | Req | Separate from level; "dân lập" is recorded as private. | FR-SCH-003, FR-SCH-007 |
| Location | geo point | Opt | From official data or the representative's pin, through an approved proposal; no Google Geocoding. Without it, the school is listed but not on the map and has no nearest station (`DEC-183`, `DEC-189`). | FR-SCH-001, FR-SCH-015 |
| General email | email address | Opt | The school's own address, never a named person's; only if the school publishes it; never receives notifications. | FR-SCH-001, FR-SCH-022, FR-SCH-027, FR-NOTIF-044 |
| Phone number | text | Opt | Same rules as the general email. | FR-SCH-001, FR-SCH-022, FR-SCH-027 |
| Official school code (mã trường) | text | Opt | Unique when present. | FR-SCH-006, `DEC-158` |
| Source note | text | Req | The publicly available source the record was compiled from; no automated crawling. | FR-SCH-027, FR-SCH-028 |
| Active | boolean | Req | False after deactivation; true again after reactivation. | FR-SCH-011, `DEC-165` |
| Participating since | date-time | Opt | Set when an invitation for the school is first accepted; never cleared. | FR-SCH-009, `DEC-023`, `DEC-134`, `DEC-158` |
| Nearest monitoring station | ref → Monitoring station | Opt | Stored result: the visible station at the shortest straight-line distance, any station type. Recomputed when the station list changes, a station is hidden or the school's location changes. | FR-AQ-014, FR-AQ-016, FR-ADM-032, `DEC-158` |
| Distance to nearest station | number (km) | Opt | Stored with the station; a warning is shown above 10 km. | FR-AQ-014, FR-AQ-015, `DEC-158` |

*Relationships.*
- Ward / commune: 0..n — 1 (FR-SCH-004).
- School representative assignment: 1 — 0..1 current, 0..n ended (FR-ACC-025).
- Representative invitation: 1 — 0..1 pending, 0..n in total (FR-ADM-025).
- School-record proposal: 1 — 0..n (FR-SCH-013). School situation: 1 — 0..1 (FR-SCH-016). School-situation change: 1 — 0..n (FR-SCH-018).
- Submission: 1 — 0..n (FR-SUB-004). Success story, Help offer: 1 — 0..n each (FR-HBK-016, FR-HELP-001).
- Help request: 1 — 0..n as requester and 0..n as target (FR-HELP-004, FR-HELP-005).
- Article (author school): 1 — 0..n (FR-HBK-007, FR-HBK-010). Feedback report (related school): 0..1 — 0..n (FR-FBK-003).
- Account (linked school): 0..1 — 0..n (FR-ACC-010). Monitoring station (nearest): 0..n — 0..1.
- Demonstration session (chosen school): 0..n — 0..n (FR-ADM-033).

*Invariants.*
- No two schools with the same official school code; without a code, no two schools with the same official name, ward / commune and level. The spreadsheet import preview flags such records as duplicates (FR-ADM-027, FR-SCH-008, `DEC-158`).
- A school is *participating* while it has a participating-since date and is active; it stays participating without a representative (FR-SCH-009, `DEC-134`, `DEC-158`).
- Outside demonstrator mode only participating, active schools appear on the map; in demonstrator mode real active schools without a representative appear, labelled "Public information only — this school does not report on the platform" (FR-SCH-009, FR-SCH-024, FR-MAP-001, FR-MAP-005).
- Public fields are exactly: official name, address, ward / commune, level, ownership type, location, and the general email and phone when available (FR-SCH-021).
- A representative's changes become public only after a moderator approves a proposal; administrators edit directly, except for a school they represent (FR-SCH-013, FR-SCH-014, FR-ADM-052).
- Deactivation: the school leaves the map; its items are kept; its representative keeps the assignment but cannot use "My school"; pending invitations are revoked; pending help requests to or from it are withdrawn; linked users keep the link but receive no content or alerts for it, and are told (FR-SCH-011, FR-NOTIF-043, `DEC-075`, `DEC-165`). Reactivation restores all of this except the revoked invitations and withdrawn requests.
- Demonstrator mode: real schools with public information only; every group *not reported*; no situation, progress or difficulty outside a session (FR-SCH-023, FR-ADM-039); about 30–60 schools of 2–3 wards / communes (FR-ADM-028).
- Never sorted or ranked by completion score in any public view (FR-MAP-012, FR-HOME-021).

*Data.*
- **Classification:** Public (the public fields); Internal (source note, active, participating since). No personal data: contacts are the school's own (FR-SCH-022).
- **Retention:** permanent; deactivated schools decided at the pilot (`DEC-160`).
- **On account deletion:** kept.
- **On "End and delete":** kept; its session items are deleted, so its groups return to *not reported* (FR-ADM-034).
- **Sample:** no (schools are never sample, `DEC-025`).
- **Visibility:** [SCH][rp-sch] "School public information — view", "School record — create", "School record — edit directly, without review", "School record — deactivate", "Schools — load from spreadsheet / add single schools".

#### E08 Ward / commune

*Definition.* The lowest administrative unit of Hanoi (phường / xã), 126 since
2025-07-01 (glossary *Ward / commune*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | Vietnamese form; sorted in Vietnamese order; searchable without diacritics. | FR-SCH-005, NFR-048 |

*Relationships.* School, Feedback report: 1 — 0..n each (FR-SCH-004,
FR-FBK-003). Contact message (school request): 1 — 0..n (FR-FBK-028).

*Invariants.* Fixed list of 126 units; nobody edits it (FR-SCH-004, FR-ADM-031).

*Data.*
- **Classification:** Public reference data; no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone; [ADM][rp-adm] "Reference list entry — delete; article types, wards / communes — edit" (nobody).

#### E09 School-record proposal

*Definition.* A representative's proposed change to their school's record,
including the map pin, applied only after a moderator approves it
(FR-SCH-013).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| *(includes SG-4 Reviewable item)* | | | | FR-SUB-028 |
| Proposed values | subset of {official name, full address, ward / commune, school level, ownership type, location, general email, phone number} | Req | At least one field; same rules as on School. | FR-SCH-013, FR-SCH-015, `DEC-022` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..n — 1. Review: 1 — 0..n. Work-queue item: 1 — 1
per sending (FR-NOTIF-035).

*Invariants.*
- At most one proposal per school is *pending* or *changes requested* at a time; it is reviewed as a whole (`DEC-165`).
- Approval applies the proposed values to the school record (FR-SCH-013). Inside a demonstration session the approved values are shown only within the session; the public record is unchanged (FR-ADM-036).
- An administrator's direct edit of the record while the proposal is pending withdraws it with cause *record edited directly*; it is shown as "Outdated", the representative is told and must propose again (FR-ADM-029, `DEC-165`).
- The representative may withdraw it while pending (`DEC-165`).
- The moderator does not represent the school (FR-ACC-019).

*Data.*
- **Classification:** Internal until approved; its values are then public on the School. No personal data expected.
- **Retention:** rejected or withdrawn proposals deleted 30 days after the decision, unless resent; others decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; the submitting-account link is removed (FR-ACC-031, `DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no (session tag only).
- **Visibility:** [SCH][rp-sch] "School record — propose a change (incl. map pin)", "School-record proposal — review"; [§4][rp-4] "Pending items and attachments before approval", "Review history / reasons / dates".

#### E10 School situation

*Definition.* The currently approved baseline facts about a school's conditions,
in six items; never public (glossary *School situation*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| School | ref → School | Req | At most one current situation per school. | FR-SCH-016 |
| Classrooms with an air purifier | number | Req | Whole number, 0 or more. | FR-SCH-016, `DEC-165` |
| Air-quality monitoring method | list of enum{on-site, online, none} | Req | Multiple choice; *none* is chosen alone. | FR-SCH-016, `DEC-165` |
| Indoor exercise facilities | boolean | Req | Yes / no. | FR-SCH-016, `DEC-165` |
| Written air-quality policy | boolean | Req | Yes / no. | FR-SCH-016, `DEC-165` |
| Pupils sensitive to air pollution | number | Req | Whole number, 0 or more: an anonymous aggregate figure, never linked to a person. | FR-SCH-016, FR-SCH-020, `DEC-165` |
| Difficulties and support needs | long text | Req | Reminder not to include personal data. | FR-SCH-016, FR-SUB-023, `DEC-165` |
| Approved from | ref → School-situation change | Req | The change whose approval produced these values. | FR-SCH-018 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..1 — 1. School-situation change: 0..1 — 1 (the
approved one).

*Invariants.*
- Never public; visible only to moderators, operators and the school's own representative (FR-SCH-019, `DEC-139`).
- Used only for daily recommendations, which never reveal an item; not an input to the completion score (FR-SCH-019, FR-DASH-011, FR-DASH-012).
- Demonstrator mode: no situation on a real school outside a session (FR-SCH-023, FR-DASH-024).

*Data.*
- **Classification:** Internal (restricted). No personal data by design; the number of sensitive pupils is health-related and stays an aggregate (FR-SCH-020).
- **Retention:** the current situation is kept; earlier situations remain as approved changes (E11).
- **On account deletion:** stays with the school.
- **On "End and delete":** deleted; the school returns to having no situation (FR-ADM-033).
- **Sample:** no (session tag only).
- **Visibility:** [SCH][rp-sch] "School situation — view"; [§4][rp-4] "School situation (6 items)".

#### E11 School-situation change

*Definition.* A representative's completed or changed school situation, sent
for a moderator's review before it is used. It is not part of a submission
(FR-SUB-028, `DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| *(includes SG-4 Reviewable item)* | | | | FR-SUB-028 |
| Six item values | the six School-situation items, same types and rules | Req | Always the full set of six, also for a change. | FR-SCH-016, FR-SCH-018, `DEC-157` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..n — 1. Review: 1 — 0..n. Work-queue item: 1 — 1
per sending. School situation: 0..1 — 0..1 (on approval).

*Invariants.*
- The first completion is reviewed like any later change (FR-SCH-018, `DEC-165`).
- At most one change per school is *pending* or *changes requested* at a time (`DEC-165`).
- A school's first submission is possible only while one of its changes is *pending* or *approved* (FR-SUB-008, `DEC-165`).
- Values are used only after approval; approval replaces the school's situation (FR-SCH-018).
- The moderator does not represent the school; notifications about it go only to moderators, operators and the school (FR-ACC-019, FR-NOTIF-042).

*Data.*
- **Classification:** Internal (restricted), as E10.
- **Retention:** rejected changes deleted 30 days after the decision, unless resent; approved changes decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; the submitting-account link is removed (`DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no (session tag only).
- **Visibility:** [SCH][rp-sch] "School situation — complete / change (sent for review)", "School situation — review a change"; [§4][rp-4] "School situation (6 items)", "Pending items and attachments before approval".

### 2.3 Solution groups, submissions and review

#### E12 Solution group

*Definition.* One of the measures schools report on, managed by administrators
(glossary *Solution group*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | Initial six: pollution-level response scenario; adapted facilities; air-quality monitoring; periodic respiratory check-ups; mask-use guidance; ENT-hygiene guidance. | FR-SUB-001, `DEC-007`, `DEC-157` |
| Description | long text | Opt | Shown with the group. | FR-SUB-001, `DEC-157` |
| Display order | number | Req | Order on the school page, map filter and submission form. | FR-SUB-001, `DEC-157` |
| Response-scenario group | boolean | Req | True for exactly one group (initially group 1); fixed, so that renaming never breaks the rules tied to it (internal directives note, dashboard link). | FR-SUB-031, FR-DASH-009, `DEC-157` |
| State | enum{current, retired} | Req | Retired: out of new submissions, the map and the score; history kept. | FR-SUB-001, FR-SUB-002, `DEC-165` |

*Relationships.* Group update, Success story, Help offer, Help request: 1 —
0..n each (FR-SUB-005, FR-HBK-017, FR-HELP-001, FR-HELP-005). Article: 0..n —
0..n (FR-HBK-002).

*Invariants.*
- Administrators add, rename, edit, retire and un-retire groups; groups are never deleted (FR-SUB-001, `DEC-165`).
- Adding a group warns that every completion score drops (FR-ADM-030).
- Retiring a group withdraws its pending group updates, help offers and success stories (cause *solution group retired*) and tells the representatives; approved offers and stories on it are no longer shown; open help requests stay (FR-NOTIF-018, `DEC-165`).

*Data.*
- **Classification:** Public reference data; no personal data.
- **Retention:** retired groups and their history kept (FR-SUB-002).
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** [SUB][rp-sub] "Solution groups — add / rename / edit / retire", "Group status, completion score, last approved date — view".

#### E13 Submission

*Definition.* A school representative's update of one or more solution groups,
sent for review (glossary *Submission*). Each group is a group update (E14),
reviewed separately; the submission's own state is derived (§5).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| School | ref → School | Req | The representative's own school. | FR-SUB-004, FR-ACC-027 |
| Submitting account | ref → Account | Cond | Required while the account exists; hidden from later representatives and administrators. | FR-ACC-028, FR-ACC-037, `DEC-156`, `DEC-159` |
| Sent at | date-time | Req | First sending. | FR-SUB-011 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033, FR-SUB-034 |

*Relationships.* School: 0..n — 1. Group update: 1 — 1..n (FR-SUB-004,
`DEC-028`). Work-queue item: 1 — 1..n, one per sending and per resending
(FR-NOTIF-035, `DEC-157`).

*Invariants.*
- Covers one or more *current* groups, each at most once (FR-SUB-004, FR-SUB-002, `DEC-158`).
- The school's first submission requires a school-situation change that is pending or approved (FR-SUB-008, `DEC-165`).
- Withdrawing a submission withdraws its group updates that are still *pending*; decided ones are not changed (FR-SUB-010, `DEC-165`).
- Stays with the school after a change of representative or the account's deletion (FR-ACC-028, FR-ACC-031).
- Moderators are notified of new submissions, resubmissions and withdrawals (FR-NOTIF-035, FR-NOTIF-039).

*Data.*
- **Classification:** Internal; Personal through the submitting-account link. Approved group updates become public (E14).
- **Retention:** kept as history (FR-SUB-018); period decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; the submitting-account link is removed (FR-ACC-031, `DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033, FR-SUB-034).
- **Sample:** no (session tag only).
- **Visibility:** [SUB][rp-sub] "Submission — send", "Submission — withdraw while pending", "Submission (pending or reviewed) — view"; [§4][rp-4] "Account that submitted a school item".

#### E14 Group update

*Definition.* The declaration for one solution group inside a submission, with
its own review state (glossary *Review state*, `DEC-028`; term *group update*,
`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| *(includes SG-4 Reviewable item)* | | | Review state per group update. | `DEC-028`, FR-SUB-024 |
| Submission | ref → Submission | Req | | `DEC-028` |
| Solution group | ref → Solution group | Req | A current group when sent. | FR-SUB-004, FR-SUB-002 |
| Declared status | enum{implemented, not yet implemented} | Req | | FR-SUB-005, `DEC-027` |
| Note | long text | Opt | Advice, lessons learned; reminder not to include personal data. | FR-SUB-005, FR-SUB-023 |
| Internal directives note | long text | Opt | Moderators only, for the response-scenario group: consistency with CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV; never public, never shown to the school, not certification. | FR-SUB-031, `DEC-032`, `DEC-141` |
| External check method | text | Opt | Moderators: a check done outside the platform (phone call, school visit); never shown to the school. | FR-SUB-032, `DEC-141` |
| External check date | date | Cond | With the method. | FR-SUB-032 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Submission: 1..n — 1. Solution group: 0..n — 1. Uploaded file:
1 — 0..n (documents or images, FR-SUB-007). Difficulty report: 1 — 0..1.
Review: 1 — 0..n.

*Invariants.*
- Public only after approval, both *implemented* and *not yet implemented* (FR-SUB-027, FR-MAP-025). Once approved, an *implemented* update's note and attachments are public with the status; a *not yet implemented* update's note stays visible to moderators and the school's representative only (FR-SUB-015, `DEC-139`).
- While a newer update for the group is not approved, the last verified status stays public (FR-SUB-014).
- A difficulty report only on a *not yet implemented* update (FR-SUB-006).
- Reviewed by a moderator who does not represent the school; *changes requested* and *rejected* need a reason; editing and resending returns it to *pending* (FR-SUB-024, FR-SUB-026, FR-ACC-019).
- A *rejected* update can be resent until its attachments are deleted, 30 days after the decision; after that the rejection is final and the update stays in the history (NFR-012, FR-SUB-018, `DEC-160`).
- Moderators check plausibility, abuse and the absence of personal data in notes and attachments (FR-SUB-030); "verified" means approved in the platform's review, never certification (FR-SUB-033).

*Data.*
- **Classification:** Public once approved: the status always; the note and attachments only for *implemented*. Internal before approval and for the note of a *not yet implemented* update. No personal data expected (moderated, FR-SUB-030).
- **Retention:** kept as history (FR-SUB-018); attachments of rejected or withdrawn updates deleted 30 days after the decision (NFR-012); period for the rest decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school.
- **On "End and delete":** deleted; the group returns to *not reported* (FR-ADM-034).
- **Sample:** no (session tag only).
- **Visibility:** [SUB][rp-sub] "Submission — review each group", "Group 1 — record internal note…", "Submission review — note a check done outside the platform", "Review history — view"; [§4][rp-4] "Notes of *not yet implemented* groups", "Internal group-1 note (Hanoi directives)", "Note of a check done outside the platform", "Pending items and attachments before approval".

#### E15 Difficulty report

*Definition.* Part of a group update declared *not yet implemented*: the reasons
(categories) and an optional description (glossary *Difficulty report*).
Distinct from a feedback report.

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Group update | ref → Group update | Req | Declared *not yet implemented*. | FR-SUB-006 |
| Description | long text | Opt | Reminder not to include personal data. | FR-SUB-019, FR-SUB-023 |
| Follow-up state | enum{open, contacted, closed} | Req | Set by operators. | FR-SUB-021 |
| Follow-up notes | list of (written at: date-time, operator: ref → Account, text: long text) | Opt | Dated log; each note added by an operator. | FR-SUB-021, `DEC-165` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Group update: 0..1 — 1. Difficulty category: 0..n — 1..n.
Work-queue item (operators): 1 — 1 (FR-NOTIF-035).

*Invariants.*
- Reaches the operators when the submission is sent, before review, and lives on whatever the review decides; editing and resending the group update updates it (FR-SUB-022, `DEC-165`).
- Never public; visible to operators, moderators and the school's representative; administrators see counts only (FR-SUB-020, `DEC-139`).
- Exported only as counts by category and solution group, never by school, cells under 5 suppressed (FR-ADM-046).
- An operator who represents the school does not handle it (FR-ADM-005).

*Data.*
- **Classification:** Internal (restricted); Personal only through the operator link in notes. No personal data by design (FR-SUB-023).
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; an operator's link in notes is removed (`DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no (session tag only).
- **Visibility:** [SUB][rp-sub] "Difficulty report — add", "Difficulty report — view", "Difficulty report — record follow-up"; [§4][rp-4] "Difficulty reports".

#### E16 Difficulty category

*Definition.* Reference list of difficulty reasons, initially finance, staffing,
information, time, facilities, permits (glossary *Difficulty report*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | | FR-SUB-019, FR-ADM-031 |
| Retired | boolean | Req | A retired category is not offered on new reports and stays on existing ones. | FR-ADM-031, `DEC-112` |

*Relationships.* Difficulty report: 1..n — 0..n.

*Invariants.* Administrators add, rename and retire; never delete (FR-ADM-031).

*Data.*
- **Classification:** Internal reference data; no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** [ADM][rp-adm] "Reference lists (difficulty categories, pollution-cause types, forwarded-to units) — add / rename / retire".

#### E17 Review

*Definition.* The record of one review decision on a reviewable item (glossary
*Review*): by a moderator for group updates, school-record proposals,
school-situation changes, success stories and help offers; by an editor for
representatives' articles. One generic record for all of them (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Reviewed item | ref → one of {Group update, School-record proposal, School-situation change, Success story, Help offer, Article} | Req | | FR-SUB-028, FR-HBK-007, FR-HBK-016, FR-HELP-002, `DEC-157` |
| Decision | enum{approved, changes requested, rejected} | Req | | FR-SUB-024, `DEC-029` |
| Reason | long text | Cond | Decision = changes requested or rejected. | FR-SUB-024, FR-HBK-007 |
| Reviewer | ref → Account | Cond | Required while the account exists; shown to schools as "Moderator" or "Editor" only. | FR-SUB-029, FR-ADM-043, `DEC-159` |
| Reviewed at | date-time | Req | | FR-SUB-029 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Reviewed item: 0..n — 1. Account (reviewer): 0..n — 0..1.
Each decision is also an audit log entry (FR-ADM-040).

*Invariants.*
- The reviewer does not represent the item's school (FR-ACC-019, FR-ADM-005).
- The history of reviews is kept and visible to the reviewing role, read-only for administrators; the school sees decisions, reasons and dates with the role name only (FR-SUB-018, FR-SUB-009, `DEC-141`).
- The moderator sees the item next to the school's current verified status and its review history (FR-ADM-006).

*Data.*
- **Classification:** Internal; Personal through the reviewer link (staff).
- **Retention:** as its item; deleted with it.
- **On account deletion:** kept; the reviewer link is removed (`DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no.
- **Visibility:** [§4][rp-4] "Review history / reasons / dates", "Reviewer / handler identity".

#### E18 Uploaded file

*Definition.* A document or image uploaded with a group update, feedback report,
success story or article (FR-SUB-007, FR-FBK-003, FR-HBK-016, FR-HBK-003).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Owner item | ref → one of {Group update, Feedback report, Success story, Article} | Req | | FR-SUB-007, FR-FBK-003, FR-HBK-016, FR-HBK-003 |
| Content | file | Req | JPEG, PNG or WebP image up to 5 MB, or PDF up to 10 MB; images re-encoded, metadata including location removed; stored outside the application container; no video files (videos are links). | NFR-023, NFR-008 |
| File kind | enum{image, PDF document} | Req | PDF only on group updates; reports, success stories and articles take images. | NFR-023, FR-SUB-007, FR-FBK-003, FR-HBK-016 |
| Alternative text | text | Cond | Images shown publicly. | NFR-042 |
| Licence or permission | text | Cond | Images used in the handbook: recorded licence or permission and credit. | NFR-054 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Owner item: 0..n — 1 (feedback report 0..3, success story
0..5).

*Invariants.*
- Private until its owner is approved or published, then public with it (NFR-023, `DEC-034`).
- Checked for faces, licence plates, names and other personal data before publication (FR-FBK-006, FR-SUB-030, FR-HBK-011); backed up (NFR-033).

*Data.*
- **Classification:** Public once its owner is published; Internal before. Personal data possible (faces, names) until moderated; location metadata removed on upload (NFR-008).
- **Retention:** attachments of rejected or withdrawn group updates and photos of rejected reports deleted 30 days after the decision (NFR-012); otherwise as its owner.
- **On account deletion:** follows its owner; report photos are kept unchanged (NFR-059).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** follows its owner.
- **Visibility:** follows its owner; [§4][rp-4] "Pending items and attachments before approval".

### 2.4 Air quality

Pollution levels and air-quality sources are stored reference data, so the
official feed can be added without a new release (`DEC-157`).

#### E19 Air-quality source

*Definition.* Where readings come from: the *official source* (VN_AQI from
moitruongthudo.vn, not yet available) or an *interim source* (AQICN / WAQI)
(glossary *Official source*, *Interim source*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | For example "AQICN". | FR-AQ-002, `DEC-043` |
| Kind | enum{official, interim} | Req | | FR-AQ-001, FR-AQ-002 |
| Index | enum{VN_AQI, US AQI} | Req | Interim values are US AQI, labelled "US AQI — AQICN", never converted. | FR-AQ-001, FR-AQ-003 |
| Attribution | text | Req | WAQI and the originating agency; shown wherever the source's data is shown. | FR-AQ-006, FR-NOTIF-030 |

*Relationships.* Monitoring station, Air-quality reading: 1 — 0..n each.

*Invariants.* Values of different sources are never combined (FR-AQ-005); WAQI
is told before the platform goes online (FR-AQ-007, NFR-053).

*Data.*
- **Classification:** Public; no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone ([AQ][rp-aq]).

#### E20 Monitoring station

*Definition.* A place where air quality is measured: reference station, sensor
or community station (glossary *Monitoring station*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | | FR-AQ-014 |
| Station type | enum{reference station, sensor, community station} | Req | Always shown with the value. | FR-AQ-014, `DEC-048` |
| Location | geo point | Req | Basis of the nearest-station distance. | FR-AQ-009, FR-AQ-016 |
| Source | ref → Air-quality source | Req | Stations come from the data source only. | FR-ADM-032, `DEC-112` |
| Source station identifier *(technical)* | text | Req | Matches incoming data. | FR-AQ-009 |
| Hidden | boolean | Req | Set by an administrator for a faulty station; schools' nearest stations are then recomputed. | FR-ADM-032 |

*Relationships.* Air-quality source: 0..n — 1. Air-quality reading: 1 — 0..n.
School (nearest station): 0..1 — 0..n. Alert log entry: 1 — 0..n.

*Invariants.* Outdoor stations only; schools' own monitors are not ingested
(FR-AQ-018); nobody adds or edits stations (FR-ADM-032).

*Data.*
- **Classification:** Public; no personal data.
- **Retention:** kept while its readings are kept (NFR-014).
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone; [AQ][rp-aq] "Monitoring station — hide a faulty station", "Monitoring station — add / edit".

#### E21 Air-quality reading

*Definition.* One hourly value of one station from one source, with every
parameter the source provides (FR-AQ-008 to FR-AQ-010).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Station | ref → Monitoring station | Req | | FR-AQ-009 |
| Source | ref → Air-quality source | Req | | FR-AQ-009 |
| Index | enum{VN_AQI, US AQI} | Req | Never converted. | FR-AQ-009, FR-AQ-003 |
| Station type at reading time | enum{reference station, sensor, community station} | Req | Stored on the reading so the official feed can replace the interim one without rework. | FR-AQ-009 |
| Station location at reading time | geo point | Req | Same reason. | FR-AQ-009 |
| Time of measurement | date-time | Req | The source's time; shown in Hanoi time. | FR-AQ-009, FR-AQ-012 |
| Averaging period | text | Opt | When the source gives it. | FR-AQ-009, FR-AQ-012 |
| AQI value | number | Req | A reading without an AQI value is not stored. | FR-AQ-010 |
| PM2.5, PM10, O3, NO2, SO2, CO | number each | Opt | Every parameter the source provides. | FR-AQ-010 |
| Temperature, humidity | number each | Opt | | FR-AQ-010 |
| Dominant pollutant | text | Opt | | FR-AQ-010, FR-AQ-011 |

*Relationships.* Monitoring station: 0..n — 1. Air-quality source: 0..n — 1.
Alert log entry: 1 — 0..n.

*Invariants.*
- Fetched at least hourly; the latest value per station is shown (FR-AQ-008).
- A reading older than 2 hours is out of date: greyed, no level colour, no health text, no alert, no banner, no recommendation (FR-AQ-020, FR-HOME-014, FR-DASH-013, FR-DASH-018).
- Never presented as measured at a school, never interpolated, never averaged across sources, never called "live" or "real-time" (FR-AQ-005, FR-AQ-013, FR-AQ-017).
- History kept for staff and analytics; no air-quality figures in the CSV export until WAQI answers (FR-AQ-022, NFR-053, `DEC-129`).

*Data.*
- **Classification:** Public (latest value); Internal (history). No personal data.
- **Retention:** as WAQI allows; 2 years until WAQI answers (NFR-014).
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no; never sample values ("No recent data", FR-AQ-021).
- **Visibility:** [AQ][rp-aq] "Air quality (latest hourly values, nearest station, health text) — view", "Air-quality hourly history — view"; [§4][rp-4] "Air-quality hourly history".

#### E22 Pollution level

*Definition.* A category of an index with its colour: the six VN_AQI levels of
Decision 1459 or the six US EPA categories (glossary *Pollution level*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Index | enum{VN_AQI, US AQI} | Req | | FR-AQ-004 |
| Position | number 1–6 | Req | A US AQI level uses the VN_AQI scenario and recommendation of the same position. | FR-DASH-010, `DEC-078` |
| Label | text | Req | For example VN_AQI "Xấu", US AQI "Unhealthy". | FR-AQ-004, `DEC-057` |
| Colour | colour value | Req | Distinct from the school-marker palette; never the only cue. | FR-AQ-004, FR-MAP-007, NFR-042 |
| Lower bound | number | Req | From Decision 1459 (VN_AQI) or US EPA (US AQI); position 4 starts at 151 and position 6 at 301 — the alert and banner thresholds. | FR-DASH-016, FR-HOME-014, CON-008 |
| Upper bound | number | Opt | Empty for position 6. | FR-AQ-004 |
| US EPA health description | text | Cond | US AQI levels only: the official EPA text, citing EPA; editors do not edit it. | FR-AQ-026, `DEC-051` |

*Relationships.* Guidance text (per position): 1 — 0..n.

*Invariants.* One level per (index, position); bands of an index do not overlap.

*Data.*
- **Classification:** Public; no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone.

### 2.5 Handbook and editorial content

#### E23 Article

*Definition.* One piece of handbook content, written by an editor, a school
representative or (as a draft) an operator; editors also publish credited
material from providers, experts or the research team (glossary *Article*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Title | text | Req | | FR-HBK-003 |
| Summary | long text | Req | | FR-HBK-003 |
| Body | rich text | Req | Illustrations are uploaded files. | FR-HBK-003 |
| Article type | enum{implementation guide, research summary, policy summary, FAQ, checklist} | Req | Fixed list; no tags. | FR-HBK-001, FR-ADM-031, `DEC-063` |
| Credit | text | Req | The school's name, "Editorial team" or the source organisation; a person's name only with consent. | FR-HBK-008, FR-HBK-009 |
| Named person's consent note | text | Cond | When the credit or content names a person: who agreed, when, how. | FR-HBK-009, FR-HBK-011, `DEC-162` |
| Origin | enum{editor, school representative, operator draft, external material} | Req | Drives the workflow (§4.10) and the credit. | FR-HBK-006, FR-HBK-007, FR-HBK-008, FR-HBK-012 |
| Author school | ref → School | Cond | Origin = school representative; stays credited after a change of representative or the account's deletion. | FR-HBK-007, FR-HBK-010 |
| Submitting account | ref → Account | Cond | Origin = school representative or operator draft, while the account exists. | FR-HBK-007, FR-HBK-012, FR-ACC-028, `DEC-159` |
| Editorial state | enum{draft, submitted, published, unpublished} | Req | *submitted*: in the editors' queue (operator draft or representative's article). Unpublishing hides and keeps. | FR-HBK-006, FR-HBK-007, FR-HBK-012, FR-ADM-020 |
| *(includes SG-4 Reviewable item)* | | Cond | Origin = school representative; reviewed by an editor. | FR-HBK-007, `DEC-066` |
| Published at | date-time | Cond | First publication. | FR-HBK-003 |
| Last updated at | date-time | Cond | Shown on the page. | FR-HBK-003 |
| References | list of text | Opt | | FR-HBK-003 |
| Original text link | URL | Cond | Required for research and policy summaries. | FR-HBK-004 |
| Translated from Vietnamese | boolean | Req | Said on the page. | FR-HBK-004 |
| Health-related | boolean | Req | Set by an editor (also on a representative's article during review). | FR-HBK-013, `DEC-162` |
| Licence or permission | text | Cond | Summaries of third-party texts. | NFR-054 |
| *(includes SG-3 Expert-review label)* | | Cond | Health-related articles; in demonstrator mode also research and policy summaries. | FR-HBK-013, FR-HBK-014 |
| *(includes SG-2 Sample label)* | | | Fictitious examples. | FR-HBK-014 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Solution group: 0..n — 0..n (FR-HBK-002). School (author):
0..n — 0..1. Uploaded file: 1 — 0..n. Article rating: 1 — 0..n. Review:
1 — 0..n (representatives' articles). Content version: 1 — 0..n (`DEC-162`).
Work-queue item (editors): 1 — 0..n, one per sending.

*Invariants.*
- An editor's own article is published without a second review (FR-HBK-006, `DEC-066`).
- A representative's article is reviewed by an editor who does not represent the school; approval publishes it (FR-HBK-007, FR-ADM-005, `DEC-162`). An operator's draft goes to the editors' queue and is published by an editor (FR-HBK-012).
- Editors edit published articles: the article stays published, the previous text becomes a content version, and the draft label returns if SG-3 applies (FR-ADM-016, FR-ADM-017, `DEC-162`).
- No personal data (faces, names, health details) without consent; no fictitious content attributed to a real school (FR-HBK-011, FR-HBK-014).
- Does not contradict the Hanoi directives; states the index of any air-quality value; not presented as official (FR-HBK-015).
- No comments; shareable link (FR-HBK-022, FR-HBK-023). The home shows the 3 latest published articles (FR-HOME-019).

*Data.*
- **Classification:** Public when published; Internal while draft, submitted or unpublished. Personal: submitting-account link; a consented person's name in the credit or content.
- **Retention:** unpublished articles kept (FR-ADM-020); rejected representatives' articles deleted 30 days after the decision, unless resent; period for the rest decided at the pilot (`DEC-160`).
- **On account deletion:** stays credited to the school; the submitting-account link is removed (FR-HBK-010, `DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** possible.
- **Visibility:** [HBK][rp-hbk] article rows, "Published content — delete (e.g. take-down request)"; [§4][rp-4] "Pending items and attachments before approval", "Review history / reasons / dates".

#### E24 Content version

*Definition.* A kept previous version of editorial content: articles, guidance
texts and the home infographic (FR-ADM-016, `DEC-113`, `DEC-162`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Versioned item | ref → one of {Article, Guidance text, Home content block} | Req | Home content block: the infographic only. | FR-ADM-016, `DEC-162` |
| Content | the item's editable fields | Req | Snapshot as it was before the edit. | FR-ADM-016 |
| Draft label state | the item's SG-3 values | Cond | When SG-3 applies: the label and expert fields at that time. | FR-ADM-017, `DEC-162` |
| Saved at | date-time | Req | | FR-ADM-016 |
| Saved by | ref → Account | Cond | The editor who made the edit, while the account exists. | FR-ADM-016, `DEC-159` |

*Relationships.* Versioned item: 0..n — 1. Account: 0..n — 0..1.

*Invariants.* Versions are read-only. Each save of an edit creates one version
(FR-ADM-016).

*Data.*
- **Classification:** Internal; Personal through the editor link.
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** kept; the editor link is removed (`DEC-159`).
- **On "End and delete":** deleted with a session article (FR-ADM-033, `DEC-161`).
- **Sample:** no.
- **Visibility:** editors; administrators read-only (`DEC-162`).

#### E25 Article rating

*Definition.* A signed-in user's 1–5 star rating of a published article
(FR-HBK-020).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Cond | Required while the account exists. | FR-HBK-020, FR-ACC-002, `DEC-159` |
| Article | ref → Article | Req | Published articles only. | FR-HBK-020 |
| Stars | number 1–5 | Req | Changeable. | FR-HBK-020, `DEC-062` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Account: 0..n — 0..1. Article: 0..n — 1.

*Invariants.* One rating per (account, article); the average and number are
shown, individual ratings never (FR-HBK-020, FR-ACC-011); success stories are
not rated (FR-HBK-021).

*Data.*
- **Classification:** Personal (links a person to an opinion).
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** kept in the average; the account link is removed (`DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no.
- **Visibility:** [HBK][rp-hbk] "Article — rate 1–5 stars (once, changeable)".

#### E26 Success story

*Definition.* A school's account of implementing a solution group, published
after a moderator's review; shown on the school page and listed in the handbook
(glossary *Success story*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| *(includes SG-4 Reviewable item)* | | | | FR-HBK-016, `DEC-061` |
| Solution group | ref → Solution group | Req | *Implemented (verified)* for the school when sent. | FR-HBK-017 |
| Title | text | Req | Up to 120 characters. | FR-HBK-016, `DEC-164` |
| Text | long text | Req | Up to 5,000 characters. | FR-HBK-016, `DEC-164` |
| Video links | list of URL | Opt | Up to 2 links to a video platform. | FR-HBK-016, NFR-023, `DEC-164` |
| Published at | date-time | Cond | Set on approval. | FR-HBK-018 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..n — 1. Solution group: 0..n — 1. Uploaded file
(images): 1 — 0..5 (`DEC-164`). Review: 1 — 0..n. Work-queue item
(moderators): 1 — 1 per sending.

*Invariants.*
- Shown only while its group is current and *implemented (verified)* for the school (§5); a pending story is withdrawn by the system when the group is retired or stops being verified (`DEC-165`).
- No comments, no star ratings; shareable link (FR-HBK-021, FR-HBK-022, FR-HBK-023).
- The moderator does not represent the school (FR-ADM-004); in demonstrator mode stories exist only inside a session (FR-HBK-019).

*Data.*
- **Classification:** Public when approved and shown; Internal before. Personal: submitting-account link; possible faces in images (moderated).
- **Retention:** rejected or withdrawn stories deleted 30 days after the decision, unless resent; others decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; the submitting-account link is removed (FR-ACC-028, `DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033, FR-HBK-019).
- **Sample:** no (session tag only).
- **Visibility:** [HBK][rp-hbk] "Success story — submit", "Success story — review"; [MAP][rp-map] "School page — view…".

#### E27 Home content block

*Definition.* An editable text block of the public home: the about block or the
infographic (FR-HOME-007, FR-HOME-016, FR-HOME-023).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Kind | enum{about block, infographic} | Req | One of each. | FR-HOME-007, FR-HOME-016 |
| Content | rich text | Req | Infographic: three points, illustrations, "read more" link to the handbook. About: independent student platform that grew out of research on air pollution in Hanoi carried out in 2025, naming no partner organisation; in demonstrator mode also "Demonstrator — some content is sample or draft". | FR-HOME-007, FR-HOME-016, `DEC-058`, `DEC-178` |
| Cited sources | list of text | Cond | Infographic. | FR-HOME-016 |
| *(includes SG-3 Expert-review label)* | | Cond | Infographic only. | FR-HOME-017 |

*Relationships.* Content version: 1 — 0..n (infographic only, `DEC-162`).

*Invariants.* The infographic is edited by editors, the about block by
administrators only (FR-HOME-023, FR-ADM-018); the infographic is consistent
with the directives' thresholds (FR-HOME-017).

*Data.*
- **Classification:** Public; no personal data except the consented expert name (SG-3).
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone; [HOME][rp-home] "About block — edit", "Infographic — edit", "“Draft — not yet reviewed by experts” label — remove (record expert and date)".

### 2.6 Feedback board and contact

#### E28 Feedback report

*Definition.* A report submitted by anyone on the feedback board about a
pollution cause around a school or a difficulty in implementing a solution
(glossary *Feedback report*). Distinct from a difficulty report; not linked to
a solution group or a difficulty category (`DEC-163`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Title | text | Req | | FR-FBK-003 |
| Description | long text | Req | Vietnamese or English, shown as written; nobody edits it. | FR-FBK-003, FR-FBK-007, FR-ADM-053, `DEC-147` |
| Category | enum{pollution cause around a school, difficulty in implementing a solution} | Req | Fixed list. Operators may correct it ("classify"). | FR-FBK-002, FR-FBK-019, `DEC-068`, `DEC-163`, `DEC-167` |
| Pollution-cause type | ref → Pollution-cause type | Cond | Category = pollution cause. Operators may correct it. | FR-FBK-002, FR-FBK-019, FR-ADM-031, `DEC-163` |
| Ward / commune | ref → Ward / commune | Req | | FR-FBK-003 |
| Related school | ref → School | Opt | Drives the conflict-of-interest rule. | FR-FBK-003, FR-ADM-052 |
| Date observed | date | Opt | | FR-FBK-003 |
| Visitor contact email | email address | Opt | Visitors only; visible to operators only; deleted when the report is closed; in demonstrator mode: allow-listed addresses only. | FR-FBK-004, FR-ADM-012, NFR-001 |
| Submitter account | ref → Account | Opt | Hidden from all staff (administrators: moderator-raised abuse case only, logged); removed on account deletion. | FR-FBK-024, FR-FBK-033, NFR-059, `DEC-143` |
| Moderation state | enum{pending, published, rejected, unpublished} | Req | | `DEC-069`, FR-FBK-008, FR-ADM-009, FR-ADM-053, `DEC-163` |
| Rejection reason | long text | Cond | When rejected; sent to the submitter (by email to a visitor). | FR-FBK-010, FR-ADM-010, FR-NOTIF-025 |
| Unpublish reason | long text | Cond | When unpublished. | FR-ADM-009, FR-ADM-053 |
| Follow-up status | enum{received, forwarded, in progress, resolved, cannot be resolved now} | Cond | From publication; set to *received* at publication; public. | FR-FBK-020, `DEC-114`, `DEC-163` |
| Facts checked | boolean | Req | Default false ("Unverified report"); set by an operator ("Facts checked by the platform team"). | FR-FBK-009 |
| Progress summary | long text | Opt | One current text, in English, written by operators; public. | FR-FBK-020, `DEC-074`, `DEC-163` |
| Forwarded-to unit | ref → Forwarded-to unit | Opt | Named in the summary; not presented as the unit's acceptance. | FR-FBK-019, FR-ADM-013, FR-FBK-026 |
| Expected timing | text | Opt | Free text shown with the summary. | FR-FBK-020, `DEC-163` |
| Internal notes | long text | Opt | Operators; administrators read-only. | FR-FBK-019, `DEC-141` |
| Unresolved parts | long text | Opt | For research; operators; administrators read-only. | FR-FBK-025, `DEC-141` |
| Received at | date-time | Req | | FR-FBK-023 |
| Published at | date-time | Cond | Start of the 7-day first-reply target. | FR-FBK-022 |
| First replied at | date-time | Opt | Set once, by the first private reply or the first change of the progress summary or follow-up status after publication. | FR-FBK-023, `DEC-163` |
| Rejected at | date-time | Cond | Starts the 30-day deletion. | NFR-012 |
| Closed at | date-time | Cond | Set on rejection, unpublishing, or status *resolved* / *cannot be resolved now*; cleared on reopening. | FR-FBK-023, FR-ADM-012, `DEC-163` |
| Featured at | date-time | Opt | Set while featured in the home highlights. | FR-HOME-020, FR-ADM-014 |
| *(includes SG-2 Sample label)* | | | In demonstrator mode reports are samples naming no real school. | FR-FBK-031 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Pollution-cause type: 0..n — 0..1. Ward / commune: 0..n — 1.
School: 0..n — 0..1. Forwarded-to unit: 0..n — 0..1. Uploaded file (photos):
1 — 0..3. Account (submitter): 0..n — 0..1. Opinion, Flag, Private reply,
Connection request: 1 — 0..n each. Work-queue item: 1 — 0..n (to moderate, to
follow up, flagged).

*Invariants.*
- Anyone may submit (in demonstrator mode: test accounts or allow-listed emails); 5 per hour per IP; the form asks for no pupil or teacher capacity and reminds not to include personal data (FR-FBK-001, FR-FBK-003, FR-FBK-005, NFR-001, NFR-021).
- The visitor's receipt acknowledgment is an email, not a follow-up status (FR-NOTIF-025, `DEC-163`).
- Published only after a moderator's check against the community standards; photos checked for faces, plates and names (FR-FBK-006, FR-FBK-008).
- Public views show no personal information about the submitter or about people who reacted (FR-FBK-012); no comments; shareable link (FR-FBK-013, FR-FBK-014).
- A rejected report is closed and never reopened; sending it again creates a new report, which may be prefilled from it (FR-ADM-010, FR-ADM-012, `DEC-147`, `DEC-163`).
- Unpublishing closes the report for good and removes it from the highlights (FR-ADM-014, FR-ADM-053, `DEC-163`).
- Closing sends the visitor's final email and deletes the visitor's address; reopening is possible only from *resolved* or *cannot be resolved now*, without the address, and sets the status to *in progress* (FR-ADM-012, `DEC-147`, `DEC-163`).
- At most 3 reports are featured; featuring a 4th removes the oldest (FR-HOME-020).
- Moderators and operators who represent the related school do not handle it (FR-ADM-052); data shared with partners only aggregated or anonymised (FR-FBK-029).

*Data.*
- **Classification:** Public (published content); Personal (visitor email, submitter-account link, photos before moderation); Internal (internal notes, unresolved parts).
- **Retention:** rejected reports and their photos deleted 30 days after rejection (NFR-012); visitor email deleted on closing (FR-FBK-004); other reports decided at the pilot (NFR-016).
- **On account deletion:** kept; the account link is removed, the author shown as "Former user", text and photos unchanged (NFR-059, FR-ACC-031).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** possible.
- **Visibility:** [FBK][rp-fbk] report rows; [§4][rp-4] "Visitor email on a feedback report", "Account that submitted a feedback report", "Report internal notes, classification, assignee", "Unresolved parts of a report (research)".

#### E29 Pollution-cause type

*Definition.* Reference list for pollution-cause reports: initially
construction site, traffic, waste burning, industry, other (FR-FBK-002).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | | FR-FBK-002, FR-ADM-031 |
| Retired | boolean | Req | Not offered on new reports; stays on existing ones. | FR-ADM-031, `DEC-112` |

*Relationships.* Feedback report: 0..1 — 0..n.

*Invariants.* Administrators add, rename and retire; never delete. The two
report categories are fixed; only cause types are managed (FR-ADM-031,
`DEC-167`).

*Data.*
- **Classification:** Public reference data; no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone; [ADM][rp-adm] "Reference lists … — add / rename / retire".

#### E30 Forwarded-to unit

*Definition.* Reference list of the units a report can be forwarded to
(FR-ADM-013).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Name | text | Req | Vietnamese form for authorities. | FR-ADM-013, FR-ADM-031, NFR-045 |
| Retired | boolean | Req | Not offered for new forwarding; stays on existing reports. | FR-ADM-031 |

*Relationships.* Feedback report: 0..1 — 0..n.

*Invariants.* Administrators add, rename and retire; never delete (FR-ADM-031).

*Data.*
- **Classification:** Public (named in progress summaries); no personal data.
- **Retention:** permanent.
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** everyone; [ADM][rp-adm] "Reference lists … — add / rename / retire".

#### E31 Private reply

*Definition.* An operator's private reply to the submitter of a report, by
email to a visitor who left an address or in "My reports" (FR-FBK-021).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Feedback report | ref → Feedback report | Req | | FR-FBK-021 |
| Text | long text | Req | Included in the email to a visitor; account holders get a link. | FR-NOTIF-007, FR-NOTIF-025, FR-NOTIF-027 |
| Sent at | date-time | Req | The first one may set the report's first-reply time. | FR-FBK-023, `DEC-163` |
| Author | ref → Account | Cond | The operator, while the account exists; shown as "AirConnect Hanoi operators". | FR-ADM-043, `DEC-159` |
| Delivery | enum{visitor email, My reports} | Req | Routed by the system; the operator never sees the submitter's account. | FR-FBK-021, `DEC-143` |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Feedback report: 0..n — 1. Account (author): 0..n — 0..1.

*Invariants.* Possible only when the report has a visitor email or a submitter
account (FR-FBK-021).

*Data.*
- **Classification:** Personal (addressed to an identifiable submitter).
- **Retention:** as its report; decided at the pilot (`DEC-160`).
- **On account deletion:** kept with the report; the author link is removed; a deleted submitter no longer has "My reports" (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [FBK][rp-fbk] "Report — private reply to the submitter", "“My reports” — view own reports, statuses, private replies"; [§4][rp-4] "Private replies on a report".

#### E32 Opinion

*Definition.* The reaction a signed-in user gives to a published report:
Support, Need, Innovate or "I have seen this too" (glossary *Opinion*). One
entity with four types (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Cond | Required while the account exists. | FR-FBK-015, NFR-059 |
| Feedback report | ref → Feedback report | Req | Published reports. | FR-FBK-015 |
| Opinion type | enum{Support, Need, Innovate, I have seen this too} | Req | Changeable or removable. | FR-FBK-015, `DEC-070` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* Account: 0..n — 0..1. Feedback report: 0..n — 1. A *Need* and
a *Support* opinion are the basis of a connection request.

*Invariants.* One opinion per (account, report) (FR-FBK-015, `DEC-071`); counts
per type are public (FR-FBK-016); only operators see who chose *Need* or
*Support* (FR-FBK-017); never in the audit log (`DEC-142`). Removing or
changing a *Need* or *Support* opinion cancels the open connection requests
based on it (`DEC-163`).

*Data.*
- **Classification:** Personal (who reacted).
- **Retention:** decided at the pilot (NFR-016).
- **On account deletion:** kept in the counts; the account link is removed (NFR-059).
- **On "End and delete":** deleted (FR-ADM-033).
- **Sample:** no.
- **Visibility:** [FBK][rp-fbk] "Opinion … — give, change, remove", "Opinion counts — view", "Need / Support choosers — see who they are"; [§4][rp-4] "Need / Support identities".

#### E33 Connection request

*Definition.* An operator's proposal to connect one user who chose *Need* and
one who chose *Support* on a report; their emails are exchanged only when both
agree (FR-FBK-018, FR-NOTIF-051, `DEC-158`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Feedback report | ref → Feedback report | Req | | FR-FBK-018 |
| Operator | ref → Account | Cond | While the account exists; told in the list when both agree. | FR-NOTIF-029, `DEC-159` |
| Need user | ref → Account | Cond | A user whose opinion on the report is *Need*; while the account exists. | FR-FBK-018, `DEC-158` |
| Support user | ref → Account | Cond | A user whose opinion on the report is *Support*; while the account exists. | FR-FBK-018, `DEC-158` |
| Need user's answer | enum{no answer, agree, decline} | Req | Answered in the notification; no reminder; a decline is final. | FR-NOTIF-051, `DEC-154` |
| Support user's answer | enum{no answer, agree, decline} | Req | As above. | FR-NOTIF-051, `DEC-154` |
| State | enum{pending, connected, declined, cancelled} | Req | | FR-NOTIF-051, `DEC-163` |
| Connected at | date-time | Cond | State = connected: each user receives the other's account email by email; each agreement is a consent record. | FR-NOTIF-029, NFR-006 |
| Cancellation cause | enum{opinion removed or changed, report unpublished} | Cond | State = cancelled. | `DEC-163` |
| Connection identifier *(technical)* | text | Req | Used in the audit entry instead of identities. | FR-ADM-040, `DEC-142` |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Feedback report: 0..n — 1. Account: as operator 0..n — 0..1,
as Need user 0..n — 0..1, as Support user 0..n — 0..1. Consent record: 1 —
0..2. Notification: 1 — 2..n.

*Invariants.*
- No expiry (`DEC-163`).
- No contact detail in the request; operators never see the exchanged emails; the audit entry holds operator, report and connection identifier only (FR-NOTIF-029, `DEC-142`, `DEC-156`). One of only two exchanges that reveal an email (FR-NOTIF-040).

*Data.*
- **Classification:** Personal.
- **Retention:** decided at the pilot (NFR-016).
- **On account deletion:** a pending request is deleted; a connected, declined or cancelled one is kept without the account link (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [FBK][rp-fbk] "Need / Support users — send connection request, record connection", "Connection request — answer Agree / Decline"; [§4][rp-4] "Need / Support connection records and exchanged emails".

#### E34 Flag

*Definition.* A signed-in user's flag of a published report to the moderators
(FR-FBK-030; term *flag*, `DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Feedback report | ref → Feedback report | Req | Published reports only. | FR-FBK-030 |
| Flagging account | ref → Account | Cond | While the account exists; never shown to moderators; the flagger is not told the outcome. | FR-FBK-030, FR-ADM-009, `DEC-145` |
| Flagged at | date-time | Req | | FR-FBK-030 |
| Decision | enum{kept, unpublished} | Cond | Set by the moderator's decision on the report. | FR-ADM-009, `DEC-163` |
| Decision reason | long text | Cond | Required with the decision, for both outcomes. | FR-ADM-009, FR-ADM-053, `DEC-163` |
| Decided at | date-time | Cond | With the decision. | FR-ADM-009 |
| Deciding moderator | ref → Account | Cond | With the decision, while the account exists. | FR-ADM-040, `DEC-159` |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Feedback report: 0..n — 1. Account (flagger): 0..n — 0..1.
Work-queue item: the report's open flags share one item (moderators).

*Invariants.*
- One flag per (account, report) (FR-FBK-030).
- One moderation item per report collects its open flags; the moderator takes one decision, with a reason, which is recorded on every open flag of the report (`DEC-163`).

*Data.*
- **Classification:** Personal (flagger).
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** kept; the account links are removed (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [FBK][rp-fbk] "Published report — flag to moderators", "Flagged report — keep or unpublish (reason recorded)"; [§4][rp-4] "Flags on reports (flag, decision, flagger identity)".

#### E35 Contact message

*Definition.* A message sent through the private contact form, or a request
received by email and entered by an administrator — about one's own data, to
step down as representative, or to delete a suspended account (FR-FBK-027,
NFR-010, FR-ACC-035, FR-ACC-037; term *contact message*, `DEC-157`, `DEC-181`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Request type | enum{website problem, school wishing to take part, general question, request about my account or data, other} | Req | Chosen by the sender. | FR-FBK-027, FR-FBK-028, `DEC-163` |
| Message | long text | Req | | FR-FBK-028 |
| Reply email address | email address | Req | Never shown to handlers; replies are sent by the system; in demonstrator mode: allow-listed or a test account's. | FR-FBK-028, FR-ADM-015, `DEC-144`, NFR-001 |
| School name | text | Cond | Request type = school wishing to take part. | FR-FBK-028, `DEC-163` |
| Ward / commune | ref → Ward / commune | Cond | As the school name. | FR-FBK-028 |
| Sender account | ref → Account | Opt | Linked when the sender is signed in. | `DEC-163` |
| Received by email | boolean | Req | True when an administrator entered a request received by email (data, step-down or suspended-account deletion request). | NFR-010, FR-ACC-035, FR-ACC-037, `DEC-156`, `DEC-163`, `DEC-181` |
| State | enum{new, answered, closed} | Req | | FR-ADM-015, `DEC-111` |
| Current queue | enum{administrators, operators, moderators, editors} | Req | Starts with administrators; only administrators pass it on; *request about my account or data* is never passed. | FR-ADM-015, `DEC-111`, `DEC-144` |
| Received at | date-time | Req | A data request is answered within 15 days of it. | NFR-010 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Contact reply: 1 — 0..n. Work-queue item: 1 — 1. Ward /
commune: 0..n — 0..1. Account (sender): 0..n — 0..1. A school's request may
lead to a representative invitation; this is not a stored link (FR-FBK-027).

*Invariants.*
- 3 messages per hour per IP; honeypot field (NFR-021).
- A handler of the current queue may reply several times and may close it, with or without a reply; a closed message is not reopened — the sender writes again (FR-ADM-015, `DEC-111`, `DEC-163`).
- Step-down and account-deletion requests of suspended accounts are sent with this form, or by email to the team's contact address and entered by an administrator as a contact message of the matching type (FR-ACC-035, FR-ACC-037, `DEC-171`, `DEC-181`); they stay with administrators unless passed on.

*Data.*
- **Classification:** Personal (reply email; the text may contain personal data).
- **Retention:** decided at the pilot (NFR-016).
- **On account deletion:** messages linked to the account are deleted with their replies (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [FBK][rp-fbk] "Contact form — send a message", "Contact message — handle", "Contact message — pass to the operators', moderators' or editors' queue"; [NFR][rp-nfr] "Request about one's own data — answer"; [§4][rp-4] "Contact-form message text", "Contact-form sender email".

#### E36 Contact reply

*Definition.* A handler's reply to a contact message, emailed from the no-reply
address to the address the sender gave (FR-ADM-015).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Contact message | ref → Contact message | Req | | FR-ADM-015 |
| Text | long text | Req | | FR-ADM-015 |
| Handler | ref → Account | Cond | A holder of the message's current queue role, while the account exists. | FR-ADM-015, `DEC-159` |
| Sent at | date-time | Req | The first reply sets the message to *answered*. | FR-ADM-015 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Contact message: 0..n — 1. Account (handler): 0..n — 0..1.

*Invariants.* The sender answers by using the form again (`DEC-111`).

*Data.*
- **Classification:** Personal (addressed to a person).
- **Retention:** as its message (NFR-016).
- **On account deletion:** deleted with a message of the deleted account; otherwise kept without the handler link (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** as its message.

### 2.7 Dashboard and alerts

The *linked school* is an attribute of Account (E01). The *daily
recommendation* and the alert *banner* are computed on display (§5). An alert
is an alert log entry, a notification-list item and the banner (`DEC-157`).

#### E37 Guidance text

*Definition.* Editor-written reference texts: the general response scenario per
pollution level, the daily-recommendation texts and the health advice per
VN_AQI level (glossary *Editor*, *Response scenario*; FR-ADM-016). One entity
with a kind (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Kind | enum{general response scenario, daily-recommendation text, VN_AQI health advice} | Req | | FR-ADM-016, `DEC-113` |
| Level position | number 1–6 | Cond | Scenario and health advice: one text per position. US AQI values use the text of the same position, with a note. | FR-DASH-008, FR-DASH-010, FR-AQ-025 |
| Recommendation key | text | Cond | Daily-recommendation texts: a fixed key defined by the rule table in code; editors change the wording only. | FR-DASH-011, FR-ADM-019, `DEC-167` |
| Text | long text | Req | Child-focused; consistent with the VN_AQI 151 and 301 directives. | FR-AQ-025, FR-AQ-027, FR-DASH-008 |
| Cited sources | list of text | Req | Ministry of Health advice (December 2025), CV 5095/SGDĐT; research-team material credited when entered. | FR-AQ-025, FR-DASH-008, FR-DASH-014 |
| *(includes SG-3 Expert-review label)* | | Req | | FR-AQ-025, FR-DASH-008 |
| *(includes SG-2 Sample label)* | | | Daily-recommendation texts are "Sample" in demonstrator mode. | FR-DASH-011 |

*Relationships.* Pollution level (by position): 0..n — 0..1. Content version:
1 — 0..n.

*Invariants.*
- Written by editors only; there is no research-team role (FR-DASH-014).
- Editors neither create nor delete daily-recommendation texts: the coded rule table defines the set of keys (FR-ADM-019, `DEC-167`).
- A recommendation never reveals a school-situation item (FR-DASH-012); presented as reference, not official (FR-DASH-015).

*Data.*
- **Classification:** Public; no personal data except the consented expert name (SG-3).
- **Retention:** current texts permanent; previous versions kept (FR-ADM-016).
- **On account deletion / "End and delete":** not applicable.
- **Sample:** possible.
- **Visibility:** everyone (health text), signed-in users (dashboard); [HBK][rp-hbk] "Guidance texts … — edit", "Daily-recommendation rule table — edit" (nobody).

#### E38 Alert log entry

*Definition.* The record of one alert: the nearest station of a user's linked
school reaching the fourth (151) or sixth (301) level of its index (glossary
*Alert*; NFR-012 "alert logs").

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Account | ref → Account | Req | Users with a linked school. | FR-DASH-016, FR-DASH-006 |
| Threshold | enum{level 4 (151), level 6 (301)} | Req | For both indices. | FR-DASH-016, FR-DASH-018 |
| Station | ref → Monitoring station | Req | The linked school's nearest station. | FR-DASH-016, FR-DASH-019 |
| Reading | ref → Air-quality reading | Req | An up-to-date reading. | FR-DASH-018, FR-DASH-019 |
| Crossed at | date-time | Req | One alert per crossing, checked at each hourly update. | FR-DASH-018 |
| Email sent at | date-time | Opt | Only if opted in, between 06:00 and 18:00 Hanoi time, at most one per threshold per day; otherwise dropped, never sent late. | FR-DASH-017, FR-NOTIF-010, FR-NOTIF-031, FR-NOTIF-033, NFR-038 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Account: 0..n — 1. Monitoring station: 0..n — 1.
Air-quality reading: 0..n — 1. Notification: 1 — 1 (FR-DASH-020).

*Invariants.* No alert on out-of-date data; no "back to normal" email
(FR-DASH-018, FR-NOTIF-032); no alert email to a suspended account
(FR-NOTIF-014); no alert for a deactivated linked school (`DEC-165`); email
content per FR-NOTIF-030.

*Data.*
- **Classification:** Personal (links a person to a school's location context).
- **Retention:** 30 days (NFR-012).
- **On account deletion:** deleted (`DEC-159`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** the user, as the banner and the list item ([DASH][rp-dash] "Personal dashboard … — use"); no staff access.

### 2.8 School-to-school help

#### E39 Help offer

*Definition.* A short, moderated statement by a school representative, on one
of the school's *implemented (verified)* groups, of the help the school can
give (glossary *Help offer*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| *(includes SG-4 Reviewable item)* | | | | FR-HELP-002, `DEC-117` |
| Solution group | ref → Solution group | Req | The school's own *implemented (verified)* group when sent. | FR-HELP-001 |
| Text | long text | Req | Up to 500 characters; no advertising, no personal data. | FR-HELP-001, FR-HELP-002, `DEC-164` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..n — 1. Solution group: 0..n — 1. Review: 1 — 0..n.
Work-queue item (moderators): 1 — 1 per sending.

*Invariants.*
- At most one offer per (school, group) that is not withdrawn; editing changes that offer (`DEC-164`).
- Shown on the school page next to its group only while approved and while the group is current and *implemented (verified)* for the school (§5); a pending offer is withdrawn by the system when the group is retired or stops being verified (`DEC-165`).
- An edited approved offer goes back to *pending* and is not shown until approved again (FR-HELP-003).
- Passes to the new representative; no public badge or count of help (FR-HELP-013, FR-HELP-017).

*Data.*
- **Classification:** Public when approved and shown; Internal before. No personal data (moderated).
- **Retention:** rejected or withdrawn offers deleted 30 days after the decision, unless resent; others decided at the pilot (`DEC-160`).
- **On account deletion:** stays with the school; the submitting-account link is removed (`DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033, FR-HELP-018).
- **Sample:** no (session tag only).
- **Visibility:** [HELP][rp-help] "Help offer — write, edit, withdraw", "Help offer — review", "Approved help offer — view on school page".

#### E40 Help request

*Definition.* A request from a school representative, on behalf of their
school, to another school about one of its *implemented (verified)* groups;
accepted or refused; on acceptance both representatives receive each other's
email (glossary *Help request*). An escalation is part of the request, not a
separate entity (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Requesting school | ref → School | Req | Shown as coming from that school. | FR-HELP-004 |
| Target school | ref → School | Req | Another participating school (in a session: one with a test representative). | FR-HELP-005 |
| Solution group | ref → Solution group | Req | The target's *implemented (verified)* group when sent. | FR-HELP-005, `DEC-087` |
| Note | long text | Req | Up to 1,000 characters, Vietnamese or English; reminder not to include personal data. | FR-HELP-006 |
| Sending account | ref → Account | Cond | The requesting representative, while the account exists. | FR-HELP-004, FR-ACC-028, `DEC-159` |
| Sent at | date-time | Req | Starts the 14-day and 30-day periods. | FR-HELP-011, FR-HELP-012 |
| State | enum{pending, escalated, accepted, refused, withdrawn, expired, closed} | Req | *closed*: an escalated request the operator closed with outcome *no response*. | FR-HELP-010, `DEC-164` |
| Answer reason | long text | Opt | Optional, on acceptance or refusal. | FR-HELP-008 |
| Answered at | date-time | Cond | On acceptance or refusal. | FR-HELP-008, FR-HELP-009 |
| Answering account | ref → Account | Cond | On acceptance or refusal, while the account exists. | FR-HELP-009, `DEC-159` |
| Withdrawal cause | enum{by the requesting representative, school deactivated} | Cond | State = withdrawn. | FR-HELP-010, `DEC-165` |
| 14-day reminder sent at | date-time | Opt | The only automatic reminder. | FR-NOTIF-023 |
| Escalated at | date-time | Cond | Only 14 days or more after sending, without an answer. | FR-HELP-011, `DEC-086` |
| Operator reminders | list of date-time | Opt | The operator reminds the school but cannot force it. | FR-HELP-011, FR-NOTIF-024 |
| Escalation outcome | enum{answered, no response} | Cond | Recorded by the operator to close the escalation. | FR-HELP-011, `DEC-164` |
| Escalation closed at | date-time | Cond | With the outcome. | FR-HELP-011, `DEC-164` |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033 |

*Relationships.* School: 0..n — 1 as requester, 0..n — 1 as target. Solution
group: 0..n — 1. Account: as sender 0..n — 0..1, as answerer 0..n — 0..1.
Consent record: 1 — 0..1 (acceptance). Work-queue item (operators): 1 — 0..1
(when escalated). Notification: 1 — 0..n.

*Invariants.*
- Only school representatives send, never to their own school (FR-HELP-004, FR-HELP-005).
- At most one pending or escalated request per (requesting school, target school, group); at most five pending or escalated in total per requesting school (FR-HELP-007).
- A pending request expires after 30 days; an escalated one does not expire (FR-HELP-012).
- An escalated request can still be accepted or refused by the target school; the operator then records outcome *answered*. If the school does not answer, the operator records *no response* and the request is *closed* (FR-HELP-011, `DEC-164`).
- On acceptance each of the two accounts (sending and answering) receives the other's current account email, by email and in "My school"; acceptance is recorded as consent (FR-HELP-009, FR-NOTIF-021, NFR-006, `DEC-085`). The email shown is always the account's current one, and is hidden once either account is deleted (`DEC-158`).
- Pending requests pass to the new representative (FR-HELP-013); open requests stay when the group is retired or stops being verified (`DEC-165`).
- Operators see escalated requests in full, without the emails; others see counts only; no public list (FR-HELP-016, FR-HELP-017, `DEC-142`).

*Data.*
- **Classification:** Internal (school to school); Personal through the account links and the exchanged emails.
- **Retention:** decided at the pilot (NFR-016).
- **On account deletion:** stays with the schools; the sending and answering account links are removed and the exchanged email is no longer shown (FR-ACC-028, `DEC-158`, `DEC-159`).
- **On "End and delete":** deleted (FR-ADM-033, FR-HELP-018).
- **Sample:** no (session tag only).
- **Visibility:** [HELP][rp-help] request rows; [§4][rp-4] "Help-request note and states", "Help-request email exchange (on acceptance)".

### 2.9 Notifications and email

The allow-list of team-controlled addresses — the only addresses the
platform may email in demonstrator mode and the only addresses accepted on forms used without
signing in — is configuration maintained by the team outside the interface,
not a domain entity (NFR-001, NFR-031, FR-NOTIF-046, `DEC-166`).

#### E41 Notification

*Definition.* A message to an account about an event that concerns it, in the
notification list with a read / unread state, and emailed when the event's rule
says so (glossary *Notification*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Recipient | ref → Account | Req | Staff items: every holder of the role, then the assignee only; one notification per item for multi-role holders. | FR-NOTIF-002, FR-NOTIF-034, FR-NOTIF-037 |
| Event type | enum (catalogue below) | Req | | FR-NOTIF-011 to FR-NOTIF-051 |
| Related item | ref → any item | Opt | The link opens the item, after sign-in. | FR-NOTIF-045, FR-ADM-002 |
| Read | boolean | Req | "Mark all as read". | FR-DASH-020, FR-NOTIF-045 |
| Emailed | boolean | Req | Per the event's rule and the recipient's email settings; subject marked "[Demonstrator]" in demonstrator mode. | FR-NOTIF-002, FR-NOTIF-004, FR-NOTIF-046 |
| *(includes SG-1 Session tag)* | | | | FR-ADM-033, FR-NOTIF-047 |

*Event catalogue.* "Group" is the email-settings group that can switch the
email off (E05); *account and security* emails are always sent.

| Event | Recipient | List | Email | Group | Source |
|---|---|---|---|---|---|
| Email verification, invitation, password reset, password changed, temporary lock, account deleted | person concerned | only when the recipient has an active account | ✓ | account and security | FR-NOTIF-011, `DEC-166` |
| Staff or representative role granted or removed; account suspended or reinstated | person concerned | ✓ | ✓ | account and security | FR-NOTIF-012, FR-NOTIF-014 |
| Invitation accepted or expired | inviting administrator | ✓ | — | — | FR-NOTIF-013 |
| Review outcome *approved* (group update, record change, situation change, success story, help offer, article) | representative | ✓ | — | — | FR-NOTIF-016, FR-NOTIF-017 |
| Review outcome *changes requested* or *rejected* | representative | ✓ | ✓ | reviews | FR-NOTIF-016, FR-NOTIF-017 |
| Article unpublished; pending item withdrawn because its group was retired or is no longer verified; proposal outdated | representative | ✓ | — | — | FR-NOTIF-018, FR-ADM-029, `DEC-165` |
| Pending items passed on | new representative | ✓ | — | — | FR-NOTIF-019 |
| New help request | receiving representative | ✓ | ✓ | help | FR-NOTIF-020 |
| Help-request outcome; email exchange on acceptance | requester; both | ✓ | ✓ | help | FR-NOTIF-021 |
| Help request withdrawn or expired | receiver; both | ✓ | — | — | FR-NOTIF-022 |
| 14 days without answer (requester may ask the operators; reminder to the receiver) | requester; receiver | ✓ | ✓ | help | FR-NOTIF-023 |
| Operator's reminder | receiving representative | ✓ | ✓ | help | FR-NOTIF-024 |
| Request escalated | operators | ✓ | ✓ | staff | FR-NOTIF-024, FR-NOTIF-035 |
| Report published or featured | account submitter | ✓ | — | — | FR-NOTIF-027 |
| Report rejected; private reply | account submitter | ✓ | ✓ | reports | FR-NOTIF-027 |
| Report status or progress summary changed | account submitter | ✓ | — | — | FR-NOTIF-028 |
| Visitor: receipt, publication or rejection with reason, private reply, closed | visitor email | — | ✓ (text included) | — (no account) | FR-NOTIF-025, FR-NOTIF-007 |
| Connection request (Agree / Decline in the notification) | Need and Support users | ✓ | ✓ | reports | FR-NOTIF-029, FR-NOTIF-051 |
| Connection agreed: emails exchanged; operator told | both users; operator | ✓ | users only | reports | FR-NOTIF-029 |
| Air-quality alert | user with a linked school | ✓ | if opted in | alert opt-in | FR-DASH-017, FR-DASH-020 |
| New staff item (per routing) | role holders, then the assignee | ✓ | ✓ | staff | FR-NOTIF-034, FR-NOTIF-035 |
| First-reply reminder (day 5, then missed target) | assigned operator, otherwise all operators | ✓ | ✓ | staff | FR-NOTIF-038, `DEC-163` |
| Submission withdrawn | moderators | ✓ | — | — | FR-NOTIF-039 |
| Report flagged | moderators | ✓ | ✓ | staff | `DEC-098`, FR-NOTIF-035 |
| Linked school deactivated | linked users | ✓ | — | — | FR-NOTIF-043 |
| Feed failed for more than 3 h; frequent email failures | administrators | ✓ | ✓ | staff | FR-ADM-049 |
| Demonstration session still open after 24 h | administrator who opened it | ✓ | ✓ | staff | FR-ADM-034 |

*Invariants.*
- Only two channels, list and email; no digest (FR-NOTIF-001, FR-NOTIF-002, FR-NOTIF-049).
- First-reply reminders are notifications, not work-queue items (FR-NOTIF-038, `DEC-163`).
- Emails quote no user-written text, except to visitors (FR-NOTIF-007); never reveal another user's personal information except the two consented exchanges (FR-NOTIF-040); never tell a representative who or how many linked the school (FR-NOTIF-041).
- Difficulty, situation and *not yet implemented* notes only to the roles allowed to see them (FR-NOTIF-042); a staff member is not notified of their own school's items (FR-NOTIF-036); never sent to a school's public email (FR-NOTIF-044).

*Data.*
- **Classification:** Personal.
- **Retention:** 12 months (NFR-012).
- **On account deletion:** erased (FR-NOTIF-015).
- **On "End and delete":** deleted (FR-NOTIF-047); emails already sent cannot be recalled.
- **Sample:** no.
- **Visibility:** [NOTIF][rp-notif] "Own notification list — view, mark read", "New staff item — be notified".

#### E42 Email send log entry

*Definition.* The record of one email sent (NFR-012 "email send logs").

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Recipient address (masked) | text | Req | Stored partly masked only, as shown on the status page. | FR-ADM-048, `DEC-133`, `DEC-160` |
| Email kind | enum{account and security, workflow, alert} | Req | | FR-NOTIF-003 |
| Event type | as the notification catalogue | Req | | FR-NOTIF-002 |
| Sent at | date-time | Req | | NFR-029 |
| Delivery outcome | enum{sent, failed, hard bounce, spam complaint} | Req | Drives "frequent failures": 5 in 1 h or more than 10 % in 24 h. | NFR-028, NFR-029, FR-ADM-048 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Invariants.* In demonstrator mode it is technically impossible to send outside
the allow-list (NFR-031, FR-NOTIF-046).

*Data.*
- **Classification:** Personal (masked address).
- **Retention:** 30 days (NFR-012).
- **On account deletion:** kept until the 30 days end; the address is already masked (`DEC-160`).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [ADM][rp-adm] "Status page — view"; [§4][rp-4] "Status page (incl. partly masked failed emails)".

#### E43 Blocked email address

*Definition.* An address marked invalid after a hard bounce or spam complaint,
to which nothing more is sent (NFR-028). Covers account, visitor and contact
addresses (`DEC-166`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Address hash | secret hash | Req | One-way hash of the address; unique; the address itself is not stored. | NFR-028, `DEC-160`, `DEC-166` |
| Reason | enum{hard bounce, spam complaint} | Req | | NFR-028 |
| Marked at | date-time | Req | | NFR-028 |

*Invariants.* Before sending, the system checks the hash of the address; an
account's "email delivery status" is derived from it (FR-ACC-009, §5).

*Data.*
- **Classification:** Personal (pseudonymised).
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** kept (no link to the account).
- **On "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** nobody; used by the system only.

### 2.10 Staff work, audit and analytics

#### E44 Work-queue item

*Definition.* A staff item in the work queue of the role that handles it, which
a holder of the role can take, release or reassign (glossary *Staff area*;
FR-ADM-002, FR-ADM-003). One entity referencing the handled item (`DEC-157`).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Item | ref → one of {Submission, School-record proposal, School-situation change, Success story, Help offer, Article, Feedback report, Difficulty report, Help request, Contact message} | Req | | FR-NOTIF-035, `DEC-111`, `DEC-117` |
| Item type | enum{submission, school-record proposal, school-situation change, success story, help offer, representative's article, operator's draft, report to moderate, report to follow up, flagged report, difficulty report, escalated help request, contact message, abuse case} | Req | Queue filter; decides when the item leaves the queue (§4.20). | FR-ADM-002, `DEC-157` |
| Queue role | enum{moderator, editor, operator, administrator} | Req | Per the routing of FR-NOTIF-035; for contact messages, the message's current queue. | FR-NOTIF-035, FR-ADM-015 |
| School | ref → School | Opt | Filter and conflict-of-interest exclusion; for a report, its related school. | FR-ADM-002, FR-ADM-004, FR-ADM-052 |
| Entered queue at | date-time | Req | Oldest first; overdue after 7 days. | FR-ADM-002, FR-ADM-007 |
| Assignee | ref → Account | Opt | Holds the queue role. | FR-ADM-003 |
| Taken at | date-time | Cond | With the assignee. | FR-ADM-003 |
| Left queue at | date-time | Opt | Set by the exit rule of its item type. | `DEC-157` |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Handled item: 0..n — 1. Account (assignee): 0..n — 0..1.
School: 0..n — 0..1.

*Invariants.*
- One item per submission sending and per resending; one per sending of the other reviewable items; one per report to moderate, one per publication or reopening of a report to follow up, one per report with open flags (`DEC-157`, `DEC-163`).
- Acting on an unassigned item takes it; only the assignee acts on a taken item; a holder of the same role releases or reassigns it; no automatic rotation (FR-ADM-003, FR-ADM-051, `DEC-103`, `DEC-152`).
- The item returns to the queue, unassigned, when the assignee loses the role, is suspended or is deleted, and when an administrator passes a contact message to another queue (FR-ADM-003, FR-ADM-015).
- Not shown to a person who represents the item's school; one notification per item for multi-role holders (FR-ADM-004, FR-ADM-005, FR-ADM-052, FR-NOTIF-037).

*Data.*
- **Classification:** Internal; Personal through the assignee.
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion:** the assignee is cleared and the item returns to the queue (FR-ADM-003).
- **On "End and delete":** deleted (`DEC-161`).
- **Sample:** no.
- **Visibility:** [ADM][rp-adm] "Work queue of own role — view", "Queue item — take", "Queue item — release / reassign"; [§4][rp-4] "Reviewer / handler identity".

#### E45 Audit log entry

*Definition.* An unchangeable record of a staff or administrator action that
changes data or records a decision (FR-ADM-040).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Actor | account internal identifier | Req | Pseudonymous; no name or email, also after the account's deletion. | FR-ADM-040, FR-ADM-042, `DEC-159` |
| Actor role | enum{editor, moderator, operator, administrator} | Req | The role the action was taken in. | FR-ADM-042 |
| Action | enum{role grant, role removal, invitation, suspension, reinstatement, account deletion, school-record change, solution-group change, review decision, report moderation, label change, featuring, status change, connection, demonstration session, export, access to a feedback submitter, reference-list change, station hidden or shown, home content change, abuse-case outcome, sample removal} | Req | | FR-ADM-040, FR-FBK-033, FR-ACC-033 |
| Item | item type + identifier | Req | A connection is logged as operator + report + connection identifier. | FR-ADM-040, `DEC-142` |
| Deletion reason category | enum{at the person's request, breach of the platform's rules, under 16, other} | Cond | Action = account deletion by an administrator; replaces the free-text reason. | FR-ADM-023, `DEC-159` |
| Demonstration session | ref → Demonstration session | Opt | Set for actions inside a session; the entry is kept by "End and delete". | `DEC-133` |
| At | date-time | Req | | FR-ADM-040 |

*Invariants.* No user-written text, no visitor emails, no Need / Support
identities (FR-ADM-040, `DEC-142`); only administrators read it; nobody edits
or deletes an entry (FR-ADM-041).

*Data.*
- **Classification:** Internal; Personal (pseudonymous actor).
- **Retention:** decided at the pilot (NFR-016).
- **On account deletion:** kept with role and internal identifier (FR-ADM-042).
- **On "End and delete":** kept (`DEC-133`).
- **Sample:** no.
- **Visibility:** [ADM][rp-adm] "Audit log — read", "Audit log — edit / delete entries"; [§4][rp-4] "Audit log".

#### E46 Scheduled job run *(technical)*

*Definition.* The record of an air-quality fetch or an hourly alert check,
needed for the status page and the feed-failure alert (FR-ADM-048, FR-ADM-049).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Job | enum{air-quality fetch, hourly alert check} | Req | There is no recommendation job (`DEC-134`). | FR-ADM-048 |
| Ran at | date-time | Req | | FR-ADM-048 |
| Outcome | enum{success, failure} | Req | Fetch failing for more than 3 h: administrators are notified. | FR-ADM-048, FR-ADM-049 |

*Data.*
- **Classification:** Internal; no personal data.
- **Retention:** decided at the pilot (`DEC-160`).
- **On account deletion / "End and delete":** not applicable.
- **Sample:** no.
- **Visibility:** [ADM][rp-adm] "Status page — view".

### 2.11 Demonstration sessions

*Test account* is an Account attribute; a *partner reviewer* is a person
holding a non-staff test account (FR-ADM-037) — neither is a separate entity.

#### E47 Demonstration session

*Definition.* A period opened by an administrator in which test accounts act
on chosen real schools; everything created in it is tagged (SG-1), shown only
to its test accounts and to staff, and deleted by "End and delete" except the
session log and the audit entries (glossary *Demonstration session*).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Opened by | account internal identifier | Req | An administrator; part of the kept log. | FR-ADM-033, FR-ADM-034, `DEC-159` |
| Opened at | date-time | Req | Kept; an administrator is reminded after 24 h open. | FR-ADM-034 |
| State | enum{open, ended} | Req | | FR-ADM-034 |
| Ended by | account internal identifier | Cond | State = ended; kept. | FR-ADM-034 |
| Ended at | date-time | Cond | State = ended; kept. | FR-ADM-034 |

*Relationships.* School (chosen): 0..n — 1..n. Account (chosen test account):
0..n — 1..n. School representative assignment: 1 — 0..n. Every SG-1 item: 1 —
0..n. Audit log entry: 1 — 0..n.

*Invariants.*
- At most one open session at a time (`DEC-161`).
- Chosen schools are real schools; chosen accounts are labelled test accounts; both are chosen when opening (FR-ADM-033, FR-ADM-035).
- Inside a session every role keeps its limits; only the chosen test accounts and staff see its data; visitors and other users see the schools as before (FR-ADM-036, `DEC-146`). Session data never appears on the home (FR-HOME-018).
- In demonstrator mode the representative role exists only inside a session, on a labelled test account; a school with a test representative counts as participating within the session (FR-ADM-035, FR-HELP-005, `DEC-134`).
- "End and delete" deletes every SG-1 item, including the test accounts' consent records — an exception to NFR-015 for test data — removes the test representatives' role, returns the schools to *not reported*, and keeps only the session log (opened by / at, ended by / at) and the audit entries (FR-ADM-034, `DEC-133`, `DEC-161`).

*Data.*
- **Classification:** Internal; Personal (pseudonymous administrator identifiers).
- **Retention:** the session log follows the audit log, decided at the pilot (NFR-016).
- **On account deletion:** kept; it holds only internal identifiers (`DEC-159`).
- **On "End and delete":** reduced to its log; the chosen schools and test accounts are no longer recorded (FR-ADM-034).
- **Sample:** not applicable.
- **Visibility:** [ADM][rp-adm] "Demonstration session — open…", "Demonstration session — “End and delete” (reminded after 24 h)", "Demonstration-session data — view", "Demonstration-session log — read"; [§4][rp-4] "Demonstration-session data", "Demonstration-session log".

### 2.12 Consent

The legal pages (NFR-057) are static content. Requests about one's own data are
contact messages of type *request about my account or data* (E35, `DEC-163`).

#### E48 Consent record

*Definition.* The record of a consent given or withdrawn, with its date,
wording or notice version and channel (NFR-006).

| Attribute | Type | Req. | Rules | Source |
|---|---|---|---|---|
| Data subject | account internal identifier | Req | Survives the account's deletion. | NFR-006, NFR-015, `DEC-159` |
| Data subject email address | email address | Req | The account's address when recorded; kept so the person can be recognised in a later request. | NFR-015, `DEC-159` |
| Consent type | enum{privacy notice accepted at registration, alert-email opt-in, alert-email withdrawal, help-request acceptance, Need / Support agreement} | Req | Workflow-email switches are not consents. | NFR-006, FR-NOTIF-006, `DEC-166` |
| Given or withdrawn at | date-time | Req | | NFR-006, FR-NOTIF-006 |
| Wording or notice version | text | Req | Never pre-ticked at registration. | NFR-006 |
| Channel | enum{registration form, email settings, unsubscribe link, notification, My school} | Req | Where the person acted. | NFR-006, FR-NOTIF-006 |
| Related item | ref → one of {Help request, Connection request} | Cond | For the two exchange consents. | NFR-006, `DEC-085`, FR-NOTIF-051 |
| *(includes SG-1 Session tag)* | | | | `DEC-161` |

*Relationships.* Account (data subject, by internal identifier): 0..n — 1. Help
request: 0..1 — 0..1. Connection request: 0..2 — 0..1.

*Invariants.* Opened by administrators only when answering a request about the
person's data (FR-ADM-022, `DEC-140`).

*Data.*
- **Classification:** Personal.
- **Retention:** a minimal record until 1 year after withdrawal or account deletion (NFR-015).
- **On account deletion:** kept for 1 year, with the internal identifier and email address only (NFR-015, `DEC-159`).
- **On "End and delete":** deleted with the session — exception to NFR-015 for test accounts (`DEC-161`).
- **Sample:** no.
- **Visibility:** [§4][rp-4] "Consent records".

---

## 3. Relationship diagrams

One diagram per area; entities of other areas appear where they are
referenced, with the same relationship line. Key attributes only. A
"0..1" end on an account (`|o`) means the link is removed when the account is
deleted.

### 3.1 Accounts and roles

```mermaid
erDiagram
  ACCOUNT {
    text internal_identifier
    email email_address UK
    text display_name
    enum account_state
    boolean test_account
  }
  ROLE_GRANT {
    enum role
    date_time granted_at
  }
  SCHOOL_REPRESENTATIVE_ASSIGNMENT {
    enum origin
    date_time started_at
    date_time ended_at
  }
  REPRESENTATIVE_INVITATION {
    email invited_email_address
    enum confirmation_method
    enum state
  }
  EMAIL_SETTINGS {
    boolean review_emails
    boolean help_emails
    boolean report_emails
    boolean staff_emails
    boolean alert_email_opt_in
  }
  SECURITY_TOKEN {
    enum purpose
    date_time expires_at
  }
  ACCOUNT ||--o{ ROLE_GRANT : "holds"
  ACCOUNT |o--o{ SCHOOL_REPRESENTATIVE_ASSIGNMENT : "represents through"
  SCHOOL ||--o{ SCHOOL_REPRESENTATIVE_ASSIGNMENT : "is represented through"
  SCHOOL ||--o{ REPRESENTATIVE_INVITATION : "is subject of"
  ACCOUNT |o--o{ REPRESENTATIVE_INVITATION : "invites as administrator"
  ACCOUNT |o--o{ REPRESENTATIVE_INVITATION : "accepts"
  REPRESENTATIVE_INVITATION |o--o| SCHOOL_REPRESENTATIVE_ASSIGNMENT : "is accepted into"
  DEMONSTRATION_SESSION |o--o{ SCHOOL_REPRESENTATIVE_ASSIGNMENT : "assigns test representative"
  ACCOUNT }o--o| SCHOOL : "links as linked school"
  ACCOUNT ||--|| EMAIL_SETTINGS : "has"
  ACCOUNT ||--o{ SECURITY_TOKEN : "uses"
```

### 3.2 Schools

```mermaid
erDiagram
  SCHOOL {
    text official_name
    enum school_level
    enum ownership_type
    geo_point location
    text official_school_code UK
    boolean active
    date_time participating_since
  }
  WARD_COMMUNE {
    text name
  }
  SCHOOL_RECORD_PROPOSAL {
    enum review_state
    text proposed_values
  }
  SCHOOL_SITUATION {
    number classrooms_with_air_purifier
    list monitoring_method
    boolean indoor_exercise_facilities
    boolean written_air_quality_policy
    number sensitive_pupils_aggregate
    long_text difficulties_and_support_needs
  }
  SCHOOL_SITUATION_CHANGE {
    enum review_state
    date_time sent_at
  }
  WARD_COMMUNE ||--o{ SCHOOL : "contains"
  SCHOOL ||--o{ SCHOOL_RECORD_PROPOSAL : "receives"
  SCHOOL ||--o| SCHOOL_SITUATION : "has current"
  SCHOOL ||--o{ SCHOOL_SITUATION_CHANGE : "receives"
  SCHOOL_SITUATION_CHANGE ||--o| SCHOOL_SITUATION : "is approved into"
  ACCOUNT |o--o{ SCHOOL_RECORD_PROPOSAL : "submits"
  ACCOUNT |o--o{ SCHOOL_SITUATION_CHANGE : "submits"
  SCHOOL_RECORD_PROPOSAL ||--o{ REVIEW : "is decided in"
  SCHOOL_SITUATION_CHANGE ||--o{ REVIEW : "is decided in"
  MONITORING_STATION |o--o{ SCHOOL : "is nearest station of"
  SCHOOL ||--o{ SCHOOL_REPRESENTATIVE_ASSIGNMENT : "is represented through"
```

### 3.3 Solution groups, submissions and review

```mermaid
erDiagram
  SOLUTION_GROUP {
    text name
    number display_order
    boolean response_scenario_group
    enum state
  }
  SUBMISSION {
    date_time sent_at
  }
  GROUP_UPDATE {
    enum declared_status
    enum review_state
    long_text note
  }
  DIFFICULTY_REPORT {
    enum follow_up_state
  }
  DIFFICULTY_CATEGORY {
    text name
    boolean retired
  }
  REVIEW {
    enum decision
    long_text reason
    date_time reviewed_at
  }
  UPLOADED_FILE {
    enum file_kind
    file content
  }
  SCHOOL ||--o{ SUBMISSION : "sends"
  ACCOUNT |o--o{ SUBMISSION : "submits"
  SUBMISSION ||--|{ GROUP_UPDATE : "contains"
  SOLUTION_GROUP ||--o{ GROUP_UPDATE : "is declared in"
  GROUP_UPDATE ||--o| DIFFICULTY_REPORT : "carries"
  DIFFICULTY_REPORT }o--|{ DIFFICULTY_CATEGORY : "is classified by"
  GROUP_UPDATE ||--o{ UPLOADED_FILE : "attaches"
  GROUP_UPDATE ||--o{ REVIEW : "is decided in"
  ACCOUNT |o--o{ REVIEW : "reviews"
  SUBMISSION ||--|{ WORK_QUEUE_ITEM : "is queued as"
  DIFFICULTY_REPORT ||--|| WORK_QUEUE_ITEM : "is queued as"
```

Reviews of the other reviewable items appear in the diagrams of their areas.

### 3.4 Air quality

```mermaid
erDiagram
  AIR_QUALITY_SOURCE {
    text name
    enum kind
    enum aq_index
    text attribution
  }
  MONITORING_STATION {
    text name
    enum station_type
    geo_point location
    boolean hidden
  }
  AIR_QUALITY_READING {
    enum aq_index
    number aqi_value
    date_time time_of_measurement
  }
  POLLUTION_LEVEL {
    enum aq_index
    number position
    text label
    number lower_bound
  }
  AIR_QUALITY_SOURCE ||--o{ MONITORING_STATION : "provides"
  AIR_QUALITY_SOURCE ||--o{ AIR_QUALITY_READING : "publishes"
  MONITORING_STATION ||--o{ AIR_QUALITY_READING : "measures"
  MONITORING_STATION |o--o{ SCHOOL : "is nearest station of"
  POLLUTION_LEVEL |o--o{ GUIDANCE_TEXT : "is the level of"
  MONITORING_STATION ||--o{ ALERT_LOG_ENTRY : "triggers"
  AIR_QUALITY_READING ||--o{ ALERT_LOG_ENTRY : "evidences"
```

### 3.5 Handbook and editorial content

```mermaid
erDiagram
  ARTICLE {
    text title
    enum article_type
    enum origin
    enum editorial_state
    boolean health_related
    boolean draft_label_shown
    boolean sample
  }
  CONTENT_VERSION {
    date_time saved_at
  }
  ARTICLE_RATING {
    number stars
  }
  SUCCESS_STORY {
    text title
    enum review_state
  }
  HOME_CONTENT_BLOCK {
    enum kind
  }
  ARTICLE }o--o{ SOLUTION_GROUP : "relates to"
  SCHOOL |o--o{ ARTICLE : "is credited author of"
  ACCOUNT |o--o{ ARTICLE : "submits"
  ARTICLE ||--o{ ARTICLE_RATING : "is rated in"
  ACCOUNT |o--o{ ARTICLE_RATING : "gives"
  ARTICLE ||--o{ UPLOADED_FILE : "is illustrated by"
  ARTICLE ||--o{ REVIEW : "is decided in"
  ARTICLE ||--o{ CONTENT_VERSION : "keeps"
  ARTICLE ||--o{ WORK_QUEUE_ITEM : "is queued as"
  SCHOOL ||--o{ SUCCESS_STORY : "tells"
  SOLUTION_GROUP ||--o{ SUCCESS_STORY : "is the subject of"
  ACCOUNT |o--o{ SUCCESS_STORY : "submits"
  SUCCESS_STORY ||--o{ UPLOADED_FILE : "shows"
  SUCCESS_STORY ||--o{ REVIEW : "is decided in"
  SUCCESS_STORY ||--|{ WORK_QUEUE_ITEM : "is queued as"
  HOME_CONTENT_BLOCK ||--o{ CONTENT_VERSION : "keeps"
  GUIDANCE_TEXT ||--o{ CONTENT_VERSION : "keeps"
  ACCOUNT |o--o{ CONTENT_VERSION : "saves"
```

### 3.6 Feedback board and contact

```mermaid
erDiagram
  FEEDBACK_REPORT {
    text title
    enum category
    enum moderation_state
    enum follow_up_status
    boolean facts_checked
    date_time featured_at
    email visitor_contact_email
  }
  POLLUTION_CAUSE_TYPE {
    text name
    boolean retired
  }
  FORWARDED_TO_UNIT {
    text name
    boolean retired
  }
  PRIVATE_REPLY {
    enum delivery
    date_time sent_at
  }
  OPINION {
    enum opinion_type
  }
  CONNECTION_REQUEST {
    enum state
    text connection_identifier
  }
  FLAG {
    enum decision
    date_time flagged_at
  }
  CONTACT_MESSAGE {
    enum request_type
    enum state
    enum current_queue
  }
  CONTACT_REPLY {
    date_time sent_at
  }
  FEEDBACK_REPORT }o--o| POLLUTION_CAUSE_TYPE : "has cause type"
  FEEDBACK_REPORT }o--|| WARD_COMMUNE : "is located in"
  FEEDBACK_REPORT }o--o| SCHOOL : "relates to"
  FEEDBACK_REPORT }o--o| FORWARDED_TO_UNIT : "is forwarded to"
  FEEDBACK_REPORT ||--o{ UPLOADED_FILE : "has photos"
  ACCOUNT |o--o{ FEEDBACK_REPORT : "submits"
  FEEDBACK_REPORT ||--o{ OPINION : "receives"
  ACCOUNT |o--o{ OPINION : "gives"
  FEEDBACK_REPORT ||--o{ FLAG : "is flagged in"
  ACCOUNT |o--o{ FLAG : "raises"
  FEEDBACK_REPORT ||--o{ PRIVATE_REPLY : "gets"
  ACCOUNT |o--o{ PRIVATE_REPLY : "writes as operator"
  FEEDBACK_REPORT ||--o{ CONNECTION_REQUEST : "leads to"
  ACCOUNT |o--o{ CONNECTION_REQUEST : "sends as operator"
  ACCOUNT |o--o{ CONNECTION_REQUEST : "is Need user of"
  ACCOUNT |o--o{ CONNECTION_REQUEST : "is Support user of"
  CONNECTION_REQUEST |o--o{ CONSENT_RECORD : "records agreement as"
  FEEDBACK_REPORT ||--|{ WORK_QUEUE_ITEM : "is queued as"
  ACCOUNT |o--o{ CONTACT_MESSAGE : "sends"
  CONTACT_MESSAGE }o--o| WARD_COMMUNE : "names for a school request"
  CONTACT_MESSAGE ||--o{ CONTACT_REPLY : "is answered by"
  ACCOUNT |o--o{ CONTACT_REPLY : "writes as handler"
  CONTACT_MESSAGE ||--|| WORK_QUEUE_ITEM : "is queued as"
```

### 3.7 Dashboard and alerts

```mermaid
erDiagram
  GUIDANCE_TEXT {
    enum kind
    number level_position
    text recommendation_key
    boolean draft_label_shown
  }
  ALERT_LOG_ENTRY {
    enum threshold
    date_time crossed_at
    date_time email_sent_at
  }
  ACCOUNT }o--o| SCHOOL : "links as linked school"
  MONITORING_STATION |o--o{ SCHOOL : "is nearest station of"
  ACCOUNT ||--o{ ALERT_LOG_ENTRY : "receives"
  MONITORING_STATION ||--o{ ALERT_LOG_ENTRY : "triggers"
  AIR_QUALITY_READING ||--o{ ALERT_LOG_ENTRY : "evidences"
  ALERT_LOG_ENTRY ||--|| NOTIFICATION : "is listed as"
  POLLUTION_LEVEL |o--o{ GUIDANCE_TEXT : "is the level of"
  GUIDANCE_TEXT ||--o{ CONTENT_VERSION : "keeps"
```

### 3.8 School-to-school help

```mermaid
erDiagram
  HELP_OFFER {
    long_text text
    enum review_state
  }
  HELP_REQUEST {
    long_text note
    enum state
    date_time sent_at
    enum escalation_outcome
  }
  SCHOOL ||--o{ HELP_OFFER : "publishes"
  SOLUTION_GROUP ||--o{ HELP_OFFER : "is offered on"
  ACCOUNT |o--o{ HELP_OFFER : "submits"
  HELP_OFFER ||--o{ REVIEW : "is decided in"
  HELP_OFFER ||--|{ WORK_QUEUE_ITEM : "is queued as"
  SCHOOL ||--o{ HELP_REQUEST : "sends as requesting school"
  SCHOOL ||--o{ HELP_REQUEST : "receives as target school"
  SOLUTION_GROUP ||--o{ HELP_REQUEST : "is asked about"
  ACCOUNT |o--o{ HELP_REQUEST : "sends"
  ACCOUNT |o--o{ HELP_REQUEST : "answers"
  HELP_REQUEST |o--o| CONSENT_RECORD : "records acceptance as"
  HELP_REQUEST ||--o| WORK_QUEUE_ITEM : "is queued when escalated as"
  HELP_REQUEST ||--o{ NOTIFICATION : "is notified in"
```

### 3.9 Notifications and email

```mermaid
erDiagram
  NOTIFICATION {
    enum event_type
    boolean read
    boolean emailed
  }
  EMAIL_SEND_LOG_ENTRY {
    text recipient_address_masked
    enum email_kind
    enum delivery_outcome
  }
  BLOCKED_EMAIL_ADDRESS {
    hash address_hash UK
    enum reason
  }
  ACCOUNT ||--o{ NOTIFICATION : "receives"
  ACCOUNT ||--|| EMAIL_SETTINGS : "has"
  ALERT_LOG_ENTRY ||--|| NOTIFICATION : "is listed as"
  HELP_REQUEST ||--o{ NOTIFICATION : "is notified in"
  CONNECTION_REQUEST ||--|{ NOTIFICATION : "is answered in"
```

Email send log entries and blocked addresses hold no link to an account: the
address is masked or hashed (`DEC-160`).

### 3.10 Staff work, audit and analytics

```mermaid
erDiagram
  WORK_QUEUE_ITEM {
    enum item_type
    enum queue_role
    date_time entered_queue_at
    date_time left_queue_at
  }
  AUDIT_LOG_ENTRY {
    text actor_internal_identifier
    enum actor_role
    enum action
    date_time at
  }
  SCHEDULED_JOB_RUN {
    enum job
    enum outcome
    date_time ran_at
  }
  ACCOUNT |o--o{ WORK_QUEUE_ITEM : "is assignee of"
  SCHOOL |o--o{ WORK_QUEUE_ITEM : "is concerned by"
  SUBMISSION ||--|{ WORK_QUEUE_ITEM : "is queued as"
  SCHOOL_RECORD_PROPOSAL ||--|{ WORK_QUEUE_ITEM : "is queued as"
  SCHOOL_SITUATION_CHANGE ||--|{ WORK_QUEUE_ITEM : "is queued as"
  SUCCESS_STORY ||--|{ WORK_QUEUE_ITEM : "is queued as"
  HELP_OFFER ||--|{ WORK_QUEUE_ITEM : "is queued as"
  ARTICLE ||--o{ WORK_QUEUE_ITEM : "is queued as"
  FEEDBACK_REPORT ||--|{ WORK_QUEUE_ITEM : "is queued as"
  DIFFICULTY_REPORT ||--|| WORK_QUEUE_ITEM : "is queued as"
  HELP_REQUEST ||--o| WORK_QUEUE_ITEM : "is queued when escalated as"
  CONTACT_MESSAGE ||--|| WORK_QUEUE_ITEM : "is queued as"
  DEMONSTRATION_SESSION |o--o{ AUDIT_LOG_ENTRY : "is logged in"
```

Audit entries identify the actor by the account's internal identifier only, so
they hold no link that account deletion would remove (FR-ADM-042).

### 3.11 Demonstration sessions

```mermaid
erDiagram
  DEMONSTRATION_SESSION {
    enum state
    text opened_by_internal_identifier
    date_time opened_at
    date_time ended_at
  }
  DEMONSTRATION_SESSION }o--|{ SCHOOL : "chooses"
  DEMONSTRATION_SESSION }o--|{ ACCOUNT : "chooses as test account"
  DEMONSTRATION_SESSION |o--o{ SCHOOL_REPRESENTATIVE_ASSIGNMENT : "assigns test representative"
  DEMONSTRATION_SESSION |o--o{ AUDIT_LOG_ENTRY : "is logged in"
  DEMONSTRATION_SESSION |o--o{ SUBMISSION : "tags"
  DEMONSTRATION_SESSION |o--o{ SCHOOL_SITUATION_CHANGE : "tags"
  DEMONSTRATION_SESSION |o--o{ FEEDBACK_REPORT : "tags"
  DEMONSTRATION_SESSION |o--o{ HELP_REQUEST : "tags"
  DEMONSTRATION_SESSION |o--o{ NOTIFICATION : "tags"
  DEMONSTRATION_SESSION |o--o{ CONSENT_RECORD : "tags"
```

Every entity that includes SG-1 is tagged the same way; the diagram shows a
sample of them.

### 3.12 Consent

```mermaid
erDiagram
  CONSENT_RECORD {
    text data_subject_internal_identifier
    email data_subject_email_address
    enum consent_type
    date_time given_or_withdrawn_at
    text wording_or_notice_version
    enum channel
  }
  ACCOUNT |o--o{ CONSENT_RECORD : "is data subject of"
  EMAIL_SETTINGS ||--o{ CONSENT_RECORD : "records alert opt-in changes as"
  HELP_REQUEST |o--o| CONSENT_RECORD : "records acceptance as"
  CONNECTION_REQUEST |o--o{ CONSENT_RECORD : "records agreement as"
```

---

## 4. Lifecycles

Each transition names its actor and source. A transition that is not drawn is
not allowed. Changes of content that do not change the state (for example
editing a draft) are drawn only where a rule depends on them.

### 4.1 Account

```mermaid
stateDiagram-v2
  [*] --> Unverified : Visitor registers, aged 16 or older (FR-ACC-003, FR-ACC-004)
  [*] --> Unverified : Invited person creates an account to accept an invitation (FR-ACC-022)
  [*] --> Unverified : Administrator creates a labelled test account (FR-ACC-036, DEC-153)
  Unverified --> Active : Person opens the verification link within 48 h (FR-ACC-006, NFR-020)
  Unverified --> [*] : System deletes it 7 days after creation (NFR-012)
  state Active {
    [*] --> Unlocked
    Unlocked --> Locked : System, 10th failed sign-in, notice email (NFR-021, FR-NOTIF-011)
    Locked --> Unlocked : System, 15 minutes later (DEC-166)
    Locked --> Unlocked : Person resets the password (FR-ACC-014, DEC-166)
  }
  Active --> Suspended : Administrator suspends with a reason (FR-ACC-030, FR-ADM-023)
  Suspended --> Active : Administrator reinstates (FR-ACC-035, DEC-151)
  Active --> [*] : Person deletes own account, not the last administrator (FR-ACC-029, FR-ACC-020)
  Active --> [*] : Administrator deletes it, reason category logged (FR-ACC-030, DEC-159)
  Suspended --> [*] : Administrator deletes it, for example on request (FR-ACC-035, DEC-159)
```

*Locked* is stored as *Locked until*. A pending email change is not a state: it
ends when the new address is verified or its link expires (FR-ACC-034).

### 4.2 Representative invitation

```mermaid
stateDiagram-v2
  [*] --> Pending : Administrator invites after recording the confirmation (FR-ACC-021, FR-ACC-024, FR-ADM-026)
  Pending --> Pending : Administrator resends, the old link stops working (FR-ADM-025, NFR-020)
  Pending --> Accepted : Invited person accepts through the link, not already a representative (FR-ACC-022, FR-ACC-025)
  Pending --> Expired : System, 14 days after the last sending (NFR-020, FR-ADM-024)
  Pending --> Revoked : Administrator revokes (FR-ADM-025, DEC-165)
  Pending --> Revoked : System, the school is deactivated (DEC-165)
  Accepted --> [*]
  Expired --> [*]
  Revoked --> [*]
```

### 4.3 School representative assignment

```mermaid
stateDiagram-v2
  [*] --> Current : Invited person accepts the invitation (FR-ACC-022)
  [*] --> Current : Administrator assigns a chosen test account in the open session (FR-ADM-035)
  Current --> Ended : Administrator removes the role, also after a step-down request (FR-ACC-026, FR-ACC-037)
  Current --> Ended : System, the account is deleted (FR-ACC-031, DEC-159)
  Current --> [*] : System deletes a session assignment at End and delete (FR-ADM-034, DEC-161)
```

Ended assignments are kept (`DEC-158`).

### 4.4 School

```mermaid
stateDiagram-v2
  state "Not participating" as NotParticipating
  [*] --> NotParticipating : Administrator creates or loads the record (FR-SCH-011, FR-ADM-027)
  NotParticipating --> Participating : System, first invitation accepted, participating since set (FR-SCH-009, DEC-158)
  Participating --> Participating : Representative leaves, the school stays participating (FR-SCH-009, DEC-134)
  NotParticipating --> Deactivated : Administrator deactivates (FR-SCH-011)
  Participating --> Deactivated : Administrator deactivates (FR-SCH-011, DEC-165)
  Deactivated --> NotParticipating : Administrator reactivates a school never participating (DEC-165)
  Deactivated --> Participating : Administrator reactivates a school with a participating-since date (DEC-165)
```

The effects of deactivation are listed under School (E07). In demonstrator mode,
real schools appear on the map while *not participating* (FR-SCH-024); inside a
session a school with a test representative counts as participating
(`DEC-134`).

### 4.5 School-record proposal

```mermaid
stateDiagram-v2
  state "Changes requested" as ChangesRequested
  [*] --> Pending : Representative proposes a change, map pin included (FR-SCH-013, FR-SCH-015)
  Pending --> Approved : Moderator approves, values applied to the record (FR-SCH-013, FR-SUB-028)
  Pending --> ChangesRequested : Moderator requests changes with a reason (FR-SUB-024, FR-SUB-028)
  Pending --> Rejected : Moderator rejects with a reason (FR-SUB-024, FR-SUB-028)
  ChangesRequested --> Pending : Representative edits and resends (FR-SUB-026)
  Rejected --> Pending : Representative edits and resends within 30 days (FR-SUB-026, DEC-160)
  Pending --> Withdrawn : Representative withdraws (DEC-165)
  Pending --> Withdrawn : System, an administrator edited the record directly, shown as Outdated (FR-ADM-029, DEC-165)
  Rejected --> [*] : System deletes it 30 days after the decision (DEC-160)
  Withdrawn --> [*] : System deletes it 30 days after withdrawal (DEC-160)
```

### 4.6 School-situation change

```mermaid
stateDiagram-v2
  state "Changes requested" as ChangesRequested
  [*] --> Pending : Representative completes or changes the situation, all six items (FR-SCH-016, FR-SCH-017, DEC-157)
  Pending --> Approved : Moderator approves, it becomes the school situation (FR-SCH-018, FR-SUB-028)
  Pending --> ChangesRequested : Moderator requests changes with a reason (FR-SUB-024, FR-SUB-028)
  Pending --> Rejected : Moderator rejects with a reason (FR-SUB-024, FR-SUB-028)
  ChangesRequested --> Pending : Representative edits and resends (FR-SUB-026)
  Rejected --> Pending : Representative edits and resends within 30 days (FR-SUB-026, DEC-160)
  Rejected --> [*] : System deletes it 30 days after the decision (DEC-160)
```

A school's first submission is possible while one of its changes is *Pending*
or *Approved* (FR-SUB-008, `DEC-165`).

### 4.7 Solution group

```mermaid
stateDiagram-v2
  [*] --> Current : Administrator adds a group after the score warning, or one of the initial six (FR-SUB-001, FR-ADM-030)
  Current --> Current : Administrator renames or edits it (FR-SUB-001)
  Current --> Retired : Administrator retires it, its pending items are withdrawn (FR-SUB-002, DEC-165)
  Retired --> Current : Administrator un-retires it (DEC-165)
```

### 4.8 Group update

```mermaid
stateDiagram-v2
  state "Changes requested" as ChangesRequested
  [*] --> Pending : Representative sends the submission (FR-SUB-004, FR-SUB-005)
  Pending --> Approved : Moderator approves, it becomes the group status (FR-SUB-024, FR-SUB-012)
  Pending --> ChangesRequested : Moderator requests changes with a reason (FR-SUB-024)
  Pending --> Rejected : Moderator rejects with a reason (FR-SUB-024)
  ChangesRequested --> Pending : Representative edits and resends the same update (FR-SUB-026, DEC-157)
  Rejected --> Pending : Representative edits and resends within 30 days (FR-SUB-026, DEC-160)
  Rejected --> Rejected : System deletes the attachments 30 days after the decision, no resend after that (NFR-012, DEC-160)
  Pending --> Withdrawn : Representative withdraws the submission (FR-SUB-010, DEC-165)
  Pending --> Withdrawn : System, the group is retired (FR-NOTIF-018, DEC-165)
  Withdrawn --> Withdrawn : System deletes the attachments 30 days after withdrawal (NFR-012)
```

Approved, rejected and withdrawn group updates stay in the history
(FR-SUB-018). The submission's state is derived from its group updates (§5).

### 4.9 Difficulty report

```mermaid
stateDiagram-v2
  [*] --> Open : Representative sends a not yet implemented group update with a difficulty report (FR-SUB-006, FR-SUB-022)
  Open --> Contacted : Operator records the contact with the school, with a note (FR-SUB-021)
  Open --> Closed : Operator closes it with a note (FR-SUB-021)
  Contacted --> Closed : Operator closes it with a note (FR-SUB-021)
```

The review of the group update does not change this state; resending the group
update updates the report's content (`DEC-165`).

### 4.10 Article

```mermaid
stateDiagram-v2
  state "Representative's article in review" as RepReview
  [*] --> Draft : Editor writes and saves a draft (FR-HBK-006)
  Draft --> Published : Editor publishes, no second review (FR-HBK-006, DEC-066)
  [*] --> Submitted : Operator writes an anonymised draft for the editors' queue (FR-HBK-012, DEC-117)
  Submitted --> Published : Editor publishes it (FR-HBK-012)
  [*] --> RepReview : Representative submits from My school (FR-HBK-007)
  state RepReview {
    state "Changes requested" as ChangesRequested
    [*] --> Pending
    Pending --> ChangesRequested : Editor requests changes with a reason (FR-HBK-007)
    Pending --> Rejected : Editor rejects with a reason (FR-HBK-007)
    ChangesRequested --> Pending : Representative edits and resends (FR-HBK-007)
    Rejected --> Pending : Representative edits and resends within 30 days (FR-HBK-007, DEC-160)
  }
  RepReview --> Published : Editor approves the pending article, approval publishes it (FR-HBK-007, DEC-162)
  RepReview --> [*] : System deletes a rejected article 30 days after the decision (DEC-160)
  Published --> Published : Editor edits it, new version, draft label back if it applies (FR-ADM-016, FR-ADM-017, DEC-162)
  Published --> Unpublished : Editor unpublishes, content kept (FR-HBK-006, FR-ADM-020)
  Unpublished --> Published : Editor publishes it again (FR-HBK-006, FR-ADM-020)
  Published --> [*] : Administrator deletes it, for example after a take-down request (FR-ADM-020)
  Unpublished --> [*] : Administrator deletes it (FR-ADM-020)
```

*Draft* and *Submitted* are editorial states; inside *Representative's article
in review* the editorial state is *submitted* and the review state (SG-4) is
the inner state.

### 4.11 Expert-review label (SG-3)

```mermaid
stateDiagram-v2
  state "Draft label shown" as Labelled
  state "Expert reviewed" as Reviewed
  [*] --> Labelled : Editor creates the content or marks an article health-related (FR-ADM-017, FR-HBK-013, DEC-162)
  Labelled --> Labelled : Editor edits the content (FR-ADM-017)
  Labelled --> Reviewed : Administrator removes the label, recording expert name, qualification, consent and date (FR-ADM-017, DEC-162)
  Reviewed --> Labelled : Editor edits the content, label back, expert fields cleared (FR-ADM-017, DEC-162)
```

Applies to health-related articles (in demonstrator mode also research and
policy summaries), guidance texts and the infographic.

### 4.12 Success story

```mermaid
stateDiagram-v2
  state "Changes requested" as ChangesRequested
  [*] --> Pending : Representative submits from My school on a verified group (FR-HBK-016, FR-HBK-017)
  Pending --> Approved : Moderator approves, published on the school page and in the handbook (FR-HBK-016, FR-HBK-018)
  Pending --> ChangesRequested : Moderator requests changes with a reason (FR-HBK-016, FR-SUB-024)
  Pending --> Rejected : Moderator rejects with a reason (FR-HBK-016, FR-SUB-024)
  ChangesRequested --> Pending : Representative edits and resends (FR-SUB-026)
  Rejected --> Pending : Representative edits and resends within 30 days (FR-SUB-026, DEC-160)
  Pending --> Withdrawn : System, the group is retired or no longer verified (DEC-165)
  Rejected --> [*] : System deletes it 30 days after the decision (DEC-160)
  Withdrawn --> [*] : System deletes it 30 days after withdrawal (DEC-160)
  Approved --> [*] : Administrator deletes it (FR-ADM-020)
```

An approved story is shown only while its group is current and *implemented
(verified)* for the school (§5).

### 4.13 Feedback report

```mermaid
stateDiagram-v2
  state "Cannot be resolved now" as CannotResolve
  state "In progress" as InProgress
  [*] --> Pending : Anyone submits, receipt acknowledged by email (FR-FBK-001, FR-NOTIF-025)
  Pending --> Rejected : Moderator rejects with a reason, the report is closed (FR-FBK-008, FR-FBK-010, FR-ADM-012)
  Pending --> Published : Moderator publishes (FR-FBK-008)
  Rejected --> [*] : System deletes it 30 days after rejection (NFR-012)
  state Published {
    [*] --> Received : System, at publication (DEC-163)
    Received --> Forwarded : Operator sets the status (FR-FBK-020, DEC-163)
    Received --> InProgress : Operator sets the status (FR-FBK-020, DEC-163)
    Forwarded --> Received : Operator sets the status (FR-FBK-020, DEC-163)
    Forwarded --> InProgress : Operator sets the status (FR-FBK-020, DEC-163)
    InProgress --> Received : Operator sets the status (FR-FBK-020, DEC-163)
    InProgress --> Forwarded : Operator sets the status (FR-FBK-020, DEC-163)
    Received --> Resolved : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    Forwarded --> Resolved : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    InProgress --> Resolved : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    Received --> CannotResolve : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    Forwarded --> CannotResolve : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    InProgress --> CannotResolve : Operator closes, visitor email deleted (FR-FBK-020, FR-ADM-012)
    Resolved --> InProgress : Operator reopens, without the visitor address (FR-ADM-012, DEC-147, DEC-163)
    CannotResolve --> InProgress : Operator reopens, without the visitor address (FR-ADM-012, DEC-147, DEC-163)
  }
  Published --> Unpublished : Moderator unpublishes with a reason, the report is closed for good (FR-ADM-009, FR-ADM-053, DEC-163)
```

Independent of these states: *Facts checked* goes from false to true when an
operator checks the facts, and is not reset (FR-FBK-009); *Featured* is set
and removed by operators or moderators and removed by unpublishing
(FR-HOME-020, FR-ADM-014). Sending a rejected report again creates a new
report (`DEC-163`).

### 4.14 Flag

```mermaid
stateDiagram-v2
  state "Report unpublished" as ReportUnpublished
  [*] --> Open : Signed-in user flags a published report (FR-FBK-030, DEC-145)
  Open --> Kept : Moderator keeps the report with a reason, for all its open flags (FR-ADM-009, DEC-163)
  Open --> ReportUnpublished : Moderator unpublishes the report with a reason, for all its open flags (FR-ADM-009, FR-ADM-053, DEC-163)
```

### 4.15 Connection request

```mermaid
stateDiagram-v2
  [*] --> Pending : Operator sends it to one Need user and one Support user (FR-FBK-018, FR-NOTIF-029, DEC-158)
  Pending --> Pending : One user answers Agree in the notification (FR-NOTIF-051)
  Pending --> Connected : The second user agrees, emails exchanged, consents recorded (FR-NOTIF-051, NFR-006)
  Pending --> Declined : A user answers Decline, final (FR-NOTIF-051, DEC-154)
  Pending --> Cancelled : System, a user removes or changes the opinion (DEC-163)
  Pending --> Cancelled : System, the report is unpublished (DEC-163)
  Pending --> [*] : System deletes it, a user's account is deleted (DEC-159)
```

### 4.16 Contact message

```mermaid
stateDiagram-v2
  [*] --> New : Sender submits the contact form (FR-FBK-027, FR-FBK-028)
  [*] --> New : Administrator enters a data, step-down or suspended-account deletion request received by email (NFR-010, FR-ACC-035, FR-ACC-037, DEC-163, DEC-181)
  New --> New : Administrator passes it to another queue (FR-ADM-015, DEC-111)
  New --> Answered : Handler replies, the reply is emailed (FR-ADM-015)
  Answered --> Answered : Handler replies again (DEC-163)
  Answered --> Answered : Administrator passes it to another queue (FR-ADM-015, DEC-111)
  New --> Closed : Handler closes it without a reply (DEC-163)
  Answered --> Closed : Handler closes it (FR-ADM-015, DEC-163)
```

Passing never applies to a request about one's own data (`DEC-144`).

### 4.17 Air-quality alert (per account and threshold)

```mermaid
stateDiagram-v2
  state "Below threshold" as Below
  state "At or above threshold" as Above
  [*] --> Below : User sets a linked school (FR-ACC-010)
  Below --> Above : System hourly check, up-to-date value of the nearest station reaches the threshold (FR-DASH-016, FR-DASH-018)
  Above --> Below : System hourly check, up-to-date value below the threshold, banner gone, no email (FR-NOTIF-032)
  Below --> [*] : User removes the linked school (FR-ACC-010, DEC-075)
  Above --> [*] : User removes the linked school (FR-ACC-010, DEC-075)
```

Entering *Above* creates an alert log entry and a list item; the email is sent
only if opted in, between 06:00 and 18:00 Hanoi time and not yet sent for that
threshold that day (FR-DASH-017, FR-NOTIF-031, FR-NOTIF-033). An update that
passes both thresholds gives one alert, at the higher one; a period of
out-of-date data does not leave *Above*; the state is kept per account and
threshold, not per station, so a change of nearest station does not by itself
create an alert (`DEC-168`).

### 4.18 Help offer

```mermaid
stateDiagram-v2
  state "Changes requested" as ChangesRequested
  [*] --> Pending : Representative writes an offer on a verified group (FR-HELP-001)
  Pending --> Approved : Moderator approves, shown on the school page (FR-HELP-002, DEC-117)
  Pending --> ChangesRequested : Moderator requests changes with a reason (DEC-117, DEC-029)
  Pending --> Rejected : Moderator rejects with a reason (DEC-117, DEC-029)
  ChangesRequested --> Pending : Representative edits and resends (DEC-029)
  Rejected --> Pending : Representative edits and resends within 30 days (DEC-029, DEC-160)
  Approved --> Pending : Representative edits it, moderated again (FR-HELP-003)
  Pending --> Withdrawn : Representative withdraws (FR-HELP-003)
  Approved --> Withdrawn : Representative withdraws (FR-HELP-003)
  ChangesRequested --> Withdrawn : Representative withdraws (FR-HELP-003)
  Rejected --> Withdrawn : Representative withdraws (FR-HELP-003)
  Pending --> Withdrawn : System, the group is retired or no longer verified (DEC-165)
  Rejected --> [*] : System deletes it 30 days after the decision (DEC-160)
  Withdrawn --> [*] : System deletes it 30 days after withdrawal (DEC-160)
```

### 4.19 Help request

```mermaid
stateDiagram-v2
  [*] --> Pending : Representative sends Ask for help on another school's verified group (FR-HELP-004, FR-HELP-005)
  Pending --> Accepted : Receiving representative accepts, emails exchanged, consent recorded (FR-HELP-008, FR-HELP-009)
  Pending --> Refused : Receiving representative refuses, optional reason (FR-HELP-008)
  Pending --> Withdrawn : Requesting representative withdraws (FR-HELP-010)
  Pending --> Withdrawn : System, one of the two schools is deactivated (DEC-165)
  Pending --> Escalated : Requesting representative asks the operators, 14 days or more without answer (FR-HELP-011, DEC-086)
  Pending --> Expired : System, 30 days without answer or escalation (FR-HELP-012)
  Escalated --> Escalated : Operator reminds the school (FR-HELP-011, FR-NOTIF-024)
  Escalated --> Accepted : Receiving representative accepts, the operator then records outcome answered (FR-HELP-011, DEC-164)
  Escalated --> Refused : Receiving representative refuses, the operator then records outcome answered (FR-HELP-011, DEC-164)
  Escalated --> Closed : Operator records outcome no response (FR-HELP-011, DEC-164)
  Escalated --> Withdrawn : Requesting representative withdraws, the escalation closes (DEC-188, DEC-189)
```

### 4.20 Work-queue item

```mermaid
stateDiagram-v2
  state "Left the queue" as Left
  [*] --> Unassigned : System routes the item to the role's queue (FR-NOTIF-035, FR-ADM-002)
  Unassigned --> Assigned : Role holder takes it or acts on it (FR-ADM-003, FR-ADM-051)
  Assigned --> Unassigned : Holder of the role releases it (FR-ADM-003)
  Assigned --> Assigned : Holder of the role reassigns it (FR-ADM-003)
  Assigned --> Unassigned : System, the assignee loses the role, is suspended or is deleted (FR-ADM-003)
  Unassigned --> Unassigned : Administrator passes a contact message to another queue (FR-ADM-015)
  Assigned --> Unassigned : Administrator passes a contact message to another queue (FR-ADM-015)
  Unassigned --> Left : System, exit event of the item type (DEC-157)
  Assigned --> Left : System, exit event of the item type (DEC-157)
```

*Exit events* (`DEC-157`):

| Item type | Leaves the queue when |
|---|---|
| Submission | every group update of that sending is decided or withdrawn |
| School-record proposal, school-situation change, success story, help offer, representative's article | it is decided or withdrawn |
| Operator's draft | an editor publishes it |
| Report to moderate | it is published or rejected |
| Report to follow up | the report is closed (resolved, cannot be resolved now, unpublished); reopening creates a new item |
| Flagged report | the moderator decides on its open flags |
| Difficulty report | it is closed |
| Escalated help request | the operator records the escalation outcome, or the request is withdrawn (`DEC-189`) |
| Abuse case | the administrator records the outcome (`DEC-185`) |
| Contact message | it is closed |

### 4.21 Demonstration session

```mermaid
stateDiagram-v2
  [*] --> Open : Administrator opens it, choosing real schools and test accounts, no other session open (FR-ADM-033, DEC-161)
  Open --> Open : Administrator assigns the representative role to a chosen test account for a chosen school (FR-ADM-035)
  Open --> Open : System reminds the administrator who opened it after 24 h (FR-ADM-034)
  Open --> Ended : Administrator runs End and delete, only the log and audit entries are kept (FR-ADM-034, DEC-133, DEC-161)
```

---

## 5. Derived values (not stored)

Computed when shown or exported. Values marked **must not be stored** are
required to be computed (NFR-013, NFR-060).

| Value | Rule | Source |
|---|---|---|
| Group status per (school, current group) | Declared status of the latest approved group update for the group, shown as *implemented (verified)* or *not yet implemented (verified)*; otherwise *not reported*. Session-tagged updates count only for viewers of that session. | FR-SUB-012, FR-SUB-013, FR-SUB-014, FR-ADM-036, `DEC-158` |
| Date of the last approved update per group | Review date of that approved group update. | FR-SUB-017 |
| Past group statuses | From the kept group updates and their reviews. | FR-SUB-018 |
| Completion score | Current groups *implemented (verified)* ÷ current groups × 100; shown "x of y groups verified (z %)" or "No verified group yet". | FR-SUB-016, FR-MAP-020, `DEC-033` |
| Map marker colour | From the completion score. | FR-MAP-006, FR-MAP-007 |
| Submission state | *Pending* while any of its group updates is pending; otherwise *reviewed*. | `DEC-028`, `DEC-165` |
| Participating | Participating-since date set and school active. | FR-SCH-009, `DEC-158` |
| Help offer or success story shown | Approved, and its group current and *implemented (verified)* for the school. | FR-HELP-002, FR-HBK-018, `DEC-165` |
| Account locked | *Locked until* later than now. | NFR-021, `DEC-166` |
| Account email delivery status | Hash of the account's address found in the blocked list. | FR-ACC-009, NFR-028, `DEC-166` |
| Invitation expiry date | Sent at + 14 days. | NFR-020 |
| Feedback report closed | Rejected, unpublished, or status *resolved* / *cannot be resolved now*. | FR-ADM-012, `DEC-163` |
| "Unverified report" / "Facts checked by the platform team" | From *Facts checked*. | FR-FBK-009 |
| First-reply deadline; day-5 reminder date | Published at + 7 days; + 5 days. | FR-FBK-022, FR-NOTIF-038 |
| Opinion counts per type | Count of opinions per type. | FR-FBK-016 |
| Average rating and number of ratings | Over the article's ratings. | FR-HBK-020 |
| Help request 14-day escalation eligibility; 30-day expiry date | Sent at + 14 days; + 30 days (the resulting state change is stored). | FR-HELP-011, FR-HELP-012 |
| Data-request answer deadline | Received at + 15 days. | NFR-010, `DEC-163` |
| Pollution level of a value | Value and the index's bands. | FR-AQ-004 |
| Out of date | Now − time of measurement > 2 h. | FR-AQ-020 |
| City headline station | Highest up-to-date value. | FR-AQ-019 |
| Dashboard alert banner; home pollution banner | Up-to-date level at position 4 or above. | FR-DASH-016, FR-DASH-018, FR-HOME-014 |
| Daily recommendation — **must not be stored** | The coded rule table selects a daily-recommendation text from the current level and the linked school's situation. | NFR-013, FR-DASH-011, FR-ADM-019, `DEC-134` |
| Home highlights: newly verified groups (30 days), 3 latest articles | From approvals and publication dates. | FR-HOME-018, FR-HOME-019 |
| "Live demonstration — Sample" label | From the session tag. | FR-ADM-036 |
| "Public information only — this school does not report on the platform" | Demonstrator mode, real school shown without representative. | FR-MAP-005 |
| Overdue flag; pending counts per queue | Entered queue more than 7 days ago; count of items not yet left. | FR-ADM-007, FR-ADM-002 |
| Unread count | Unread notifications. | FR-NOTIF-045 |
| Analytics figures — **must not be stored** | The FR-ADM-044 list, including difficulty reports by category and solution group, and help requests, acceptances and connections; "Sample" in demonstrator mode. | NFR-060, FR-ADM-044, FR-ADM-047, FR-HELP-016, `DEC-167` |
| CSV export — **must not be stored** | Generated on demand; cells under 5 suppressed; no contact details. | NFR-024, FR-ADM-046 |
| Spreadsheet import preview (new and duplicate records) | Transient. | FR-ADM-027, `DEC-158` |
| Status page: feed freshness, frequent email failures | From job runs, readings and email send log entries. | FR-ADM-048 |

**Stored values that look derived.**

| Value | Why it is stored | Source |
|---|---|---|
| School: participating since | Cannot be derived once the representative has left. | FR-SCH-009, `DEC-158` |
| School: nearest station and distance | Kept result, recomputed when the station list changes, a station is hidden or the school's location changes. | FR-AQ-016, FR-ADM-032, `DEC-158` |
| Reading: station type and location at reading time | The official feed must replace the interim one without rework. | FR-AQ-009 |
| Feedback report: first replied at | The time of the first reply must survive later replies. | FR-FBK-023, `DEC-163` |
| Feedback report: closed at; featured at | Recorded events; the oldest featured report is removed when a 4th is featured. | FR-ADM-012, FR-HOME-020 |
| Alert log entry | Needed for "one alert per crossing" and "one email per threshold per day". | FR-DASH-018, FR-NOTIF-031 |
| Flag decision on each open flag | Copied from the one decision on the report. | `DEC-163` |
| Help request state *expired* | Set by the system when the 30 days end. | FR-HELP-012 |

---

## 6. Out of scope for the first release

No entity or attribute is modelled for:

| Excluded | Rows / decisions |
|---|---|
| Import of the official school list; official-list batches | FR-SCH-012 (Deferred) |
| Detailed per-group questionnaires; scenario templates | FR-SUB-003, FR-HBK-025 (Deferred) |
| Public air-quality history charts; forecasts | FR-AQ-023, FR-AQ-024 (Deferred); FR-DASH-023 (Won't) |
| Provider content and solution-provider accounts | FR-HBK-024 (Deferred), `DEC-064` |
| Funding opportunities | FR-HBK-025 (Deferred) |
| Periodic surveys | FR-FBK-032 (Deferred) |
| Web push, Zalo, SMS and mobile-app notifications; push subscriptions | FR-NOTIF-048 (Deferred) |
| Pilot data-controller organisation and its dossiers | NFR-003 (Deferred) |
| Retention periods of published reports, opinions, connections, help requests, contact messages, the audit log, accounts without sign-in and the other items marked "decided at the pilot" | NFR-016 (Deferred), `DEC-160` — the entities exist, the period is open |
| Two-factor sign-in (second factor, recovery codes) | NFR-022 (Deferred) |
| Assignment of Vietnamese-reading moderators | NFR-051 (Deferred) |
| Links from a feedback report to a solution group or a difficulty category | `DEC-163` (revisit at the pilot) |
| Comments (articles, stories, reports); testimonials; questions in the handbook; "My Contributions / Trending / Recommended / Bookmarks"; digests; following and subscriptions; rankings, article views, behaviour tracking; periodic public summary | FR-HBK-022, FR-FBK-014, FR-HOME-025, FR-HBK-026, FR-DASH-022, FR-NOTIF-049, FR-NOTIF-050, FR-ADM-045, FR-ADM-050 (`Won't`) |
| Per-user health or sensitivity setting; user category (parent, teacher, pupil); date of birth, sex, phone | FR-DASH-021, FR-ACC-009, FR-ACC-005, NFR-007 |
| Generic "facility" model, cross-sector data | `DEC-001` |
| Rejected source models: three account types, school account, per-school AQI, school situation on the map, grades bad … excellent, staff approval of accounts | `DEC-008`, `DEC-009`, `DEC-010`, `DEC-018`, `DEC-024` |
| Research-team role | FR-DASH-014 |
| Administrator screen for the email allow-list | `DEC-166` (configuration maintained by the team) |

---

## 7. Decisions raised by this document

The questions (DQ-nn) and contradictions between documents (C-nn) found while
building the model, with the decision that settled each.

| Question | Decision | Decision in one line |
|---|---|---|
| DQ-01 | `DEC-157` | The school situation is a current record plus a reviewed school-situation change that always carries all six items. |
| DQ-02, C-01 | `DEC-157` | A school-situation change is a separate reviewable item, not part of a submission; the glossary *Submission* is amended. |
| DQ-03 | `DEC-157` | The per-group element of a submission is a *group update*. |
| DQ-04 | `DEC-157` | One generic Review record; a resend edits the same item and the next decision adds a new Review. |
| DQ-05 | `DEC-157` | Opinion is one entity with four types. |
| DQ-06 | `DEC-163` | A feedback report is not linked to a solution group or difficulty category; revisit at the pilot. |
| DQ-07 | `DEC-157` | An escalation is part of the help request, with a work-queue item. |
| DQ-08 | `DEC-157` | Guidance texts are one entity with a kind. |
| DQ-09, C-16 | `DEC-157`, `DEC-163` | One work-queue entity; one item per submission sending and resending; first-reply reminders are notifications. |
| DQ-10 | `DEC-157` | The general-user role is implicit and not stored. |
| DQ-11 | `DEC-157` | The confirmation of the person in charge is part of the invitation; a new invitation needs a new one. |
| DQ-12 | `DEC-163` | Data requests are contact messages of type *request about my account or data*; requests received by email are entered by an administrator. |
| DQ-13 | `DEC-157` | Pollution levels, US EPA descriptions and air-quality sources are stored reference data. |
| DQ-14 | `DEC-157` | *Group update*, *guidance text*, *contact message* and *flag* join the glossary; the other entity names are technical. |
| DQ-15 | `DEC-166` | The allow-list is configuration kept by the team; blocked addresses are a stored list covering every kind of address. |
| DQ-16 | `DEC-158` | Participation is a participating-since date set on the first acceptance, ended only by deactivation. |
| DQ-17 | `DEC-158` | The nearest station is stored and recomputed on station-list, hidden-station or school-location change. |
| DQ-18 | `DEC-158` | The group status is derived from the latest approved group update. |
| DQ-19 | `DEC-165` | School-situation items: purifier classrooms (number), monitoring method (multiple choice on-site / online / none), indoor exercise facilities (yes / no), written policy (yes / no), sensitive pupils (aggregate number), difficulties and support needs (long text). |
| DQ-20 | `DEC-157` | A solution group has name, description, display order and a fixed response-scenario marker. |
| DQ-21 | `DEC-163` | "Classify a report" means correcting its category and pollution-cause type. |
| DQ-22 | `DEC-163` | One current progress summary, with forwarded-to unit and expected timing (free text) as separate fields. |
| DQ-23 | `DEC-163` | The first reply is the first private reply or the first public progress-summary or status change. |
| DQ-24 | `DEC-163` | Contact messages have a request type; the sender account is linked when signed in. |
| DQ-25 | `DEC-164` | Success story: title up to 120, text up to 5,000 characters, up to 5 images and 2 video links; help offer up to 500 characters. |
| DQ-26 | `DEC-162` | An editor marks articles health-related; a named person's consent is noted on the article. |
| DQ-27 | `DEC-162` | The reviewing expert's name and qualification are recorded with consent and shown next to the content. |
| DQ-28 | `DEC-158` | School code unique when present, otherwise name + ward / commune + level. |
| DQ-29 | `DEC-166` | Workflow emails switch off in four groups (reviews, help, reports, staff), on by default and not consents; only the alert opt-in is a consent; account and security emails always sent. |
| DQ-30 | `DEC-166` | The sign-in lock lasts 15 minutes; a password reset unlocks at once. |
| DQ-31, C-12 | `DEC-159` | The suspension reason stays on the account; a deletion reason is a category in the audit entry. |
| DQ-32 | `DEC-163` | One moderation item per flagged report; one decision for its open flags, with a reason for both outcomes. |
| DQ-33 | `DEC-158` | A connection request links one Need user and one Support user. |
| DQ-34 | `DEC-164` | At most one help offer per school and group; editing changes it. |
| DQ-35 | `DEC-158` | A group appears at most once in a submission. |
| DQ-36 | `DEC-161` | One open demonstration session at a time. |
| DQ-37 | `DEC-158` | Ended representative assignments are kept with their dates. |
| DQ-38 | `DEC-158` | An accepted help request shows the current emails of the two accounts involved, hidden once one is deleted. |
| DQ-39, C-04, C-18 | `DEC-163` | Moderation state {pending, published, rejected, unpublished} plus a follow-up status set to *received* at publication, changed in any order, reopened to *in progress*; unpublishing closes the report. |
| DQ-40 | `DEC-163` | Sending a rejected report again creates a new report. |
| DQ-41, C-17 | `DEC-164` | An escalated request can still be accepted or refused; the operator closes the escalation with outcome *answered* or *no response*. |
| DQ-42 | `DEC-163` | Connection requests do not expire; cancelled when an opinion is removed or the report unpublished. |
| DQ-43 | `DEC-162` | An editor's approval publishes a representative's article; editing a published article keeps it published, creates a version and brings back the draft label. |
| DQ-44, C-19 | `DEC-165` | Withdrawing a submission withdraws its pending group updates only; the submission state is derived. |
| DQ-45 | `DEC-165` | When a group is retired or no longer verified, pending items on it are withdrawn by the system, offers and stories are hidden, open help requests stay. |
| DQ-46, C-21 | `DEC-165` | Invitations add *revoked*, have no *declined*, are replaced by a new one after expiry and are revoked when the school is deactivated. |
| DQ-47 | `DEC-165` | Deactivation keeps the representative but blocks "My school", revokes pending invitations, withdraws pending help requests, keeps users' links inactive; schools can be reactivated and groups un-retired. |
| DQ-48 | `DEC-157` | Each work-queue item type leaves the queue on its own exit event (§4.20). |
| DQ-49 | `DEC-163` | A contact-message handler may reply several times and close, also without a reply; no reopening. |
| DQ-50 | `DEC-165` | One open school-record proposal per school, reviewed as a whole; an administrator's direct edit withdraws it as outdated; the representative may withdraw it. |
| DQ-51 | `DEC-165` | The first submission needs a school-situation change that is pending or approved. |
| DQ-52 | `DEC-165` | A difficulty report lives on whatever the review decides; follow-up is a dated log of notes. |
| DQ-53 | `DEC-159` | Account deletion removes every account link and keeps the items; it deletes pending connection requests, the account's contact messages and alert log entries. |
| DQ-54 | `DEC-159` | A pseudonymous internal identifier is the only residue of a deleted account; consent records also keep the email address. |
| DQ-55 | `DEC-160` | Rejected or withdrawn reviewable items are deleted 30 days after the decision; other periods are decided at the pilot. |
| DQ-56, C-10, C-15 | `DEC-161` | "End and delete" deletes everything created in the session, including test accounts' consent records (exception to NFR-015); only the session log and audit entries are kept. |
| DQ-57, C-09 | `DEC-160` | Unsubscribe tokens are kept until the account is deleted and can be reused. |
| DQ-58 | `DEC-160` | Email send logs store the address masked; the blocked list stores a one-way hash. |
| DQ-59, C-20 | `DEC-162` | Articles, guidance texts and the infographic keep versions, visible to editors and read-only to administrators. |
| DQ-60, C-06, C-22 | `DEC-167` | The analytics page adds difficulty reports by category and solution group, and help-request acceptances and connections. |
| DQ-61 | `DEC-167` | Daily-recommendation texts have fixed keys defined by the coded rules; editors change wording only. |
| DQ-62, C-13 | `DEC-166` | Account-and-security events also appear in the notification list when the recipient has an active account. |
| C-02, C-03, C-05 | `DEC-167` | The later decisions apply: school situation and difficulty reports per `DEC-139`; reopening per `DEC-147`. |
| C-07 | `DEC-166` | FR-ACC-009's list of technical and security records is extended to the account fields of E01. |
| C-08 | `DEC-166` | Labelled test accounts held by team members are an exception to one account per person. |
| C-11 | `DEC-167` | The two report categories are fixed; administrators manage pollution-cause types only. |
| C-14 | `DEC-157` | An alert is an alert log entry, a notification-list item and the derived banner. |
| — | `DEC-157` | This domain model adopted at the logical level, with Mermaid diagrams and per-entity data classification; not compared with the code. |
| Interpretations, alert edge cases | `DEC-168` | Eleven interpretations confirmed (e.g. resend within 30 days, unpublishing final, one flag per account, deletion-reason categories); one alert per update at the higher threshold, alert state per account and threshold. |

## Remaining gaps

None.

[rp-acc]: roles-and-permissions.md#acc--accounts-roles-access
[rp-sch]: roles-and-permissions.md#sch--school-records-and-school-situation
[rp-sub]: roles-and-permissions.md#sub--submissions-difficulty-reports-review
[rp-map]: roles-and-permissions.md#map--school-map-and-school-page
[rp-aq]: roles-and-permissions.md#aq--air-quality-data
[rp-home]: roles-and-permissions.md#home--public-home
[rp-hbk]: roles-and-permissions.md#hbk--handbook
[rp-fbk]: roles-and-permissions.md#fbk--feedback-board-and-contact-form
[rp-dash]: roles-and-permissions.md#dash--personal-dashboard
[rp-help]: roles-and-permissions.md#help--school-to-school-help
[rp-notif]: roles-and-permissions.md#notif--notifications
[rp-adm]: roles-and-permissions.md#adm--staff-area-administration-analytics
[rp-nfr]: roles-and-permissions.md#nfr--only-where-it-grants-or-limits-access
[rp-4]: roles-and-permissions.md#4-visibility-of-sensitive-data
