# Product requirements (PRD) — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.5 | Product owner | 2026-11-28 |

This document explains what AirConnect Hanoi is, who it serves and what its
first release contains. It is written for partners (for example UNDP Vietnam
staff) and for the development team. It adds nothing to the approved product
documents of baseline 2.0 and their errata (register v2.8); it summarises
them. The [requirements register](requirements-register.md) (v2.8) is the source of
truth for every requirement. Each statement here cites the register IDs it
summarises, in parentheses, for example (FR-MAP-020). Objectives (`BR-`),
success criteria (`SC-`), constraints (`CON-`) and assumptions (`ASM-`) come
from [vision and scope](vision-and-scope.md) (v2.0). Decisions (`DEC-`) come
from the [decision log](decision-log.md) (v2.8, up to DEC-189). Terms
are used exactly as defined in the [glossary](glossary.md) (v3.0). Roles come
from [roles and permissions](roles-and-permissions.md) (v2.0). Entities and
lifecycles are in the [domain model](domain-model.md) (v2.0). If this PRD and
the register differ, the register is right.

**Tags used in this document.** **MVP**: the main register rows of the story
have priority *Must*; they are part of the 377 Must rows that make up the MVP.
**Later**: the main rows are *Should* or *Could* (section 6). In "Key rules",
a rule that rests only on Should or Could rows is also marked Later.

---

## 1. Product overview

### 1.1 Problem

The project continues research on air pollution in Hanoi carried out by
UNDP Vietnam with UN Volunteers in July 2025, in which the proposing student
team took part (V&S §1.1, DEC-182). Children are the group most exposed to
air pollution. Their respiratory
system is still developing, they spend time outdoors, and they depend on
decisions made by their school (V&S §1.1). Many Hanoi schools already act:
response scenarios by pollution level, air purifiers, air-quality monitoring,
respiratory check-ups, mask and ENT-hygiene guidance. But (V&S §1.2):

- these efforts are fragmented: not linked, standardised or shared;
- they are visible mainly in international and private schools; public
  schools mostly have short-term measures and no systematic strategy;
- schools that want to act lack reliable, easy-to-understand information and
  face barriers of finance, staffing, information, facilities and procedures;
- pupils, parents and staff have no single place to find trustworthy
  information, see what other schools do, and report problems.

### 1.2 Vision

> A place where every school in Hanoi can see what other schools do to
> protect children from air pollution, learn how to do it, and ask for help —
> and where pupils, parents and staff find clear air-quality information and
> can report what affects their school. (V&S §1.3)

### 1.3 Objectives

| ID | Objective (short form) | Module |
|---|---|---|
| BR-001 | Make current air-quality information for Hanoi easy to read and act on. | M1, M6 |
| BR-002 | Show on a map which solution groups each participating school has implemented, so schools learn from each other. | M2 |
| BR-003 | Give schools a simple way to report progress and difficulties, verified before publication. | M5 |
| BR-004 | Provide a structured handbook of clear guidance. | M3 |
| BR-005 | Collect, moderate and follow up reports on pollution causes around schools and on difficulties, and refer them to those who can act. | M4 |
| BR-006 | Give each user daily guidance adapted to the current air quality and their school's situation. | M6 |
| BR-007 | Help schools that need support reach schools that can offer it. | M7 |
| BR-008 | Demonstrate the full proposal to UNDP Vietnam to secure a partnership for a pilot. | all |

Two limits apply to these objectives. BR-005 records and refers reports; it
does not make the platform an official channel of the city (DEC-003). School
updates are never used to assess or rank schools (DEC-008).

### 1.4 Success criteria

For the first release (the demonstrator, DEC-002):

| # | Criterion |
|---|---|
| SC-1 | Each module M1–M7 can be shown end to end, following the real workflow. For school progress this is shown live, with a test representative on a real school, and the data is deleted afterwards (DEC-025). |
| SC-2 | Every sample item (figures, recommendations, articles, feedback reports) is visibly labelled as sample; real schools carry public information only. |
| SC-3 | Every air-quality value shows its source, its index and its time of measurement (DEC-009). |
| SC-4 | No personal health data is collected and no individual user data is shown to schools (DEC-011). Two consented exceptions: the email exchange on an accepted help request, and Need / Support connections (DEC-085, DEC-072). |
| SC-5 | The product owner and the partner can review it in English (DEC-012). |
| SC-6 | The demonstrator is built as the base of the real product: opening it to real users requires configuration, content and the pilot-gate decisions, not a rebuild (DEC-002, DEC-170). |

For a later pilot, the proposed measures are: number of participating
schools; share of schools with at least one verified solution group; verified
updates per month; feedback reports handled and time to first reply; handbook
articles published (DEC-104). Their targets are not set (see section 8).

### 1.5 What the demonstrator is

- **A working product shown to a partner.** The first release is a
  demonstrator that supports the proposal to UNDP Vietnam (DEC-002, BR-008).
  It is built as the base of the real product, with real workflows and real
  constraints (SC-6).
- **Independent.** AirConnect Hanoi is an independent platform developed by a
  student team. It grew out of the research of UNDP Vietnam with UN
  Volunteers in July 2025 (V&S §1.1). It claims no partnership and is not an
  official portal (DEC-003). The site's own about block names no partner
  organisation (FR-HOME-007, DEC-178).
- **Real schools, public information only.** In the demonstrator, the map
  shows every primary-to-upper-secondary school of two or three selected
  wards / communes (about 30–60 schools), with public information only. Every
  solution group shows *not reported* (FR-ADM-028, FR-SCH-023, FR-SCH-024).
- **Sample content, clearly labelled.** Handbook articles, health advice,
  daily recommendations and feedback reports are sample or draft, and
  labelled (V&S §4.2, FR-HBK-014, FR-FBK-031). Sample items are created by
  staff or loaded as a labelled set; none is attached to a real school, and
  administrators remove them together. With demonstrator mode off, production
  holds no fictitious data (NFR-036, FR-ADM-038, FR-ADM-039). Air quality comes from an
  interim source, labelled with its source and index (FR-AQ-002, FR-AQ-003).
- **Readable by everyone, writable by test accounts only.** Anyone can read
  the online demonstrator. Registration, the feedback form and the contact
  form are built in full but accept only test accounts and allow-listed email
  addresses; others see "Demonstrator — forms are limited to test accounts"
  (NFR-001, DEC-118, DEC-181). Every page shows the band "Demonstrator —
  sample content, forms limited to test accounts" (NFR-055).
- **Partner reviewers.** A partner reviewer explores with a labelled
  non-staff test account. The team shows the school-representative and staff
  roles in guided demonstrations (FR-ADM-037, DEC-108).
- **Live demonstrations.** An administrator opens a *demonstration session*
  on chosen real schools with test accounts. Data created in it is labelled
  "Live demonstration — Sample", visible only to the session's test accounts
  and staff, and removed by "End and delete" (FR-ADM-033, FR-ADM-034,
  FR-ADM-036).
- **Temporary data.** In demonstrator mode, data is deleted on request and
  when the demonstrator ends; the retention periods of NFR-012 apply once
  real users are admitted (NFR-012, DEC-169).

**Demonstrator mode — one switch to the real product.** All the
demonstrator-only mechanisms above form one *demonstrator mode*, switched on
or off by configuration (FR-ACC-038, V&S §4.2). It includes the labelled test
accounts, demonstration sessions, Sample labels, the demonstrator band, forms
limited to test accounts and allow-listed addresses, the email allow-list and
the request not to be indexed. The register tags every row that "applies
when demonstrator mode is on"; those rows form the complete set
(FR-ACC-038, DEC-181). With the mode off, the platform serves real users
without code changes. Opening to real users then needs configuration,
content and the pilot-gate decisions, not a rebuild (SC-6, DEC-170).

### 1.6 What the demonstrator is not

- **Not official.** The platform does not certify school information for an
  authority. "Verified" means approved in the platform's own review
  (CON-004, FR-SUB-033). Emails never suggest they come from UNDP or an
  authority (FR-NOTIF-008).
- **Not medical advice.** Health texts are labelled "Draft — not yet reviewed
  by experts" until an administrator records an expert review (CON-007,
  FR-HBK-013, FR-ADM-017). The disclaimer page says "not medical advice, not
  official" (NFR-057). Scenarios and recommendations are for reference only
  (FR-DASH-015).
- **Not a ranking.** Schools are never graded, sorted or ranked by their
  completion score (DEC-008, DEC-039, FR-MAP-012).
- **Not a measurement at schools.** Air quality comes from the nearest
  monitoring station; it is never presented as measured at a school
  (FR-AQ-017).
- **Not yet open to real users.** Switching demonstrator mode off for real
  users needs a new decision at the pilot (NFR-001, DEC-118, DEC-002).

---

## 2. Users

### 2.1 User classes

| User class | Who | Main needs | Account |
|---|---|---|---|
| Visitor | Anyone not signed in, including pupils under 16 | Today's air quality, health awareness, school map, handbook, submit feedback | None |
| General user | Pupils aged 16 or older, parents, teachers and school staff | Everything a visitor has, plus a personal dashboard for a linked school, reactions and opinions | Personal account (DEC-010) |
| School representative | The person in charge of air pollution at a school | Report the school's progress and difficulties, track approval, send and answer help requests, offer help | General user account + granted role |
| Editor | Editorial team (Ban Biên tập) | Write, review and publish handbook articles; edit guidance texts | Staff role |
| Moderator | Review and moderation team | Verify school items before publication; moderate feedback reports and flags; feature reports | Staff role |
| Operator | Operations board (Ban Điều hành) | Follow up feedback reports, difficulty reports and help escalations; connect Need and Support users; read the analytics page | Staff role |
| Administrator | Platform administrators | Accounts, roles, invitations, schools, solution groups, reference lists, contact messages, demonstration sessions, audit log, analytics export, status page | Staff role |

Source: V&S §3.1; roles-and-permissions §1.

General rules (roles-and-permissions §2):

- Accounts are for people aged 16 or older. Younger pupils use the public
  modules as visitors (DEC-013, FR-ACC-004).
- Every account is a *general user*. Roles add to it and are granted by an
  administrator only (FR-ACC-008, FR-ACC-016, FR-ACC-017). A person may hold
  several staff roles (FR-ACC-018).
- A duty given to one staff role belongs to that role alone. Administrators
  have no implicit powers of the other staff roles (DEC-135, DEC-136).
- A school has at most one representative, and a person represents at most
  one school (FR-ACC-025).
- Nobody reviews, moderates or follows up items of the school they represent
  (FR-ACC-019, FR-ADM-004, FR-ADM-005, FR-ADM-052).
- In demonstrator mode, the school-representative role exists only inside a
  demonstration session (FR-ADM-035, DEC-115).

### 2.2 Personas

The five personas below are **fictional**. Their names and schools are
invented and do not describe real people or real schools. Each is based on a
user class of V&S §3.1.

#### Persona A — Lan, parent (fictional)

- **User class:** general user.
- **Who:** mother of a pupil at a public primary school in a central ward
  (fictional school).
- **Goal:** know, before school starts, how polluted the air is near her
  child's school and what that means for children; see what the school does
  about it.
- **Frustrations:** information is scattered and hard to understand; she
  cannot see what her child's school or other schools do (V&S §1.2).
- **What she uses:** the public home for today's air quality (M1); the
  school page with group statuses, completion score and nearest station (M2);
  her personal dashboard with a linked school, response scenario, daily
  recommendation and alerts, by email if she opts in (M6); the feedback board
  to report waste burning near the school (M4).

#### Persona B — Mr Đức, school representative (fictional)

- **User class:** school representative.
- **Who:** teacher in charge of air pollution at a public lower-secondary
  school in a suburban commune (fictional school).
- **Goal:** show what the school has done, learn from schools that have
  implemented air-quality monitoring, and ask one of them for help.
- **Frustrations:** public schools mostly have short-term measures and no
  systematic strategy; the school faces barriers of finance, staffing and
  information (V&S §1.2).
- **What he uses:** "My school" to complete the school situation, send group
  updates with difficulty reports and track reviews (M5); help requests and
  help offers (M7); the handbook, including articles and success stories sent
  from "My school" (M3).

#### Persona C — Nam, pupil aged 13 (fictional)

- **User class:** visitor (under 16, so no account; DEC-013).
- **Who:** pupil at a lower-secondary school in an outer ward (fictional
  school).
- **Goal:** understand why bad air matters for him and his classmates, and
  report a construction site that raises dust near the school gate.
- **Frustrations:** he cannot find one trustworthy place to look or report
  (V&S §1.2).
- **What he uses:** the public home, the school map and the handbook without
  signing in (FR-ACC-001). The feedback form advises people under 16 to ask a
  parent or teacher to submit, or to leave no contact (FR-FBK-004). He gets
  no dashboard or alerts (V&S risk 8).

#### Persona D — Thu, moderator (fictional)

- **User class:** moderator (staff).
- **Who:** member of the review and moderation team.
- **Goal:** review each group update and feedback report fairly and in
  order, without publishing personal data.
- **Frustrations:** in the source proposals, the management boards reviewed
  "in rotation"; the platform replaces this with shared queues where each
  item is taken by one person (DEC-103).
- **What she uses:** the Staff area and the moderators' work queue, oldest
  first (FR-ADM-001, FR-ADM-002); per-group review with reasons, next to the
  school's current verified status and history (FR-SUB-024, FR-ADM-006);
  feedback moderation against the community standards, including photos and
  flags (FR-FBK-006, FR-FBK-008, FR-ADM-009); success stories and help offers
  (FR-HBK-016, FR-HELP-002).

#### Persona E — Mai, partner reviewer (fictional)

- **User class:** general user (labelled non-staff test account; DEC-108).
- **Who:** programme officer at a partner organisation (fictional person).
- **Goal:** judge whether the proposal is worth a pilot (BR-008).
- **Frustrations:** a proposal on paper does not show whether the workflows
  hold; sample content can be mistaken for real data (SC-1, SC-2).
- **What she uses:** every public module; a dashboard linked to a real school
  (FR-DASH-024); guided demonstrations of the representative and staff roles
  in a live demonstration session (FR-ADM-037, FR-SUB-034, FR-HELP-018).

---

## 3. Modules

The seven modules of the first release (DEC-004, confirmed by DEC-170). The
number of Must rows per module comes from the register v2.8.

### M1 — Public home (`HOME`, 22 Must rows)

**Purpose.** The site's entry page. It shows today's air quality in plain
language and what it means for children, a health-awareness infographic and
highlights from the other modules (V&S §4.1). It is the same for everyone.

**Who uses it.** Visitors and signed-in people. Editors and administrators
edit its text blocks.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a visitor, I want to open the home without an account and see the city's air quality — the highest up-to-date station, then the list of stations — with level, source, index and time, so that I know the situation at a glance. | MVP | FR-HOME-001, FR-HOME-011, FR-HOME-013, FR-AQ-019, FR-AQ-004, FR-AQ-012 |
| 2 | As a visitor, I want the health text of the headline station, and a banner at the top of the home when it is at the fourth level of its index or worse, so that I know when to protect children. | MVP | FR-HOME-012, FR-HOME-014 |
| 3 | As a visitor, I want an about block that presents the platform as independent, grown out of research on air pollution in Hanoi in 2025, without naming any partner, so that I do not take it for an official portal. | MVP | FR-HOME-007, FR-HOME-010 |
| 4 | As a visitor, I want one infographic on how air pollution affects children, with its sources and a link to the handbook, so that I understand why it matters. | MVP | FR-HOME-016, FR-HOME-017 |
| 5 | As a visitor, I want highlights — newly verified solution groups, latest articles, reports featured by staff — or a short message when a section is empty, so that I see what is new. | MVP | FR-HOME-018, FR-HOME-019, FR-HOME-020, FR-HOME-022 |
| 6 | As a visitor, I want a "Join" call to action (16+, shown to visitors only) and a "Your school wants to take part?" call to action leading to the contact form, so that I can register or my school can contact the team. | MVP | FR-HOME-008, FR-HOME-009 |
| 7 | As a signed-in person, I want to land on my dashboard after signing in and still reach the home from the navigation, so that I can use both. | MVP | FR-HOME-002, FR-HOME-003, FR-HOME-006 |
| 8 | As an editor, I want to edit the infographic with the platform's own tools, and as an administrator the about block, so that home content stays current. | MVP | FR-HOME-023, FR-ADM-018 |

**Key rules**

- The home is the same for everyone; personal content is on the dashboard
  (FR-HOME-004).
- No air-quality wording such as "live" or "real-time"; no promotion of
  forums, a marketplace or AI insights (FR-HOME-010).
- The home lists stations; it has no map of stations (FR-HOME-015).
- Highlights never select or order schools by completion score and show only
  verified statuses (FR-HOME-021). In demonstrator mode, school highlights
  are always empty, also during a live demonstration (FR-HOME-018 note,
  DEC-134).
- The infographic is labelled "Draft — not yet reviewed by experts" until
  reviewed (FR-HOME-017).
- In demonstrator mode the about block also shows "Demonstrator — some
  content is sample or draft" (FR-HOME-007).
- The order of the home sections is set by DEC-187 (FR-HOME-005, Should);
  the statistics rule (FR-HOME-024) is Later.

**Not in this release**

- Testimonials (FR-HOME-025, Won't).
- A home personalised to the linked school; personalisation is on the
  dashboard (DEC-052).
- 5–10 infographics; one block only (DEC-053).
- Cross-sector hero, AI banner, mock statistics (rejected: DEC-001, DEC-004,
  DEC-009).

### M2 — School map and school page (`MAP`, 20 Must rows)

**Purpose.** Show, for each participating school, a factual group status for
each solution group and the school's completion score, so that schools can
learn from each other (BR-002). Each school has a public page.

**Who uses it.** Everyone. General users link a school from its page. School
representatives reach "My school" from their school's page.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a visitor, I want to see participating schools as markers on an OpenStreetMap map, with a notice that it is not a complete list of Hanoi schools and is run by an independent platform, so that I read it correctly. | MVP | FR-MAP-001, FR-MAP-002, FR-MAP-004 |
| 2 | As a visitor, I want marker colours that reflect the completion score, a distinct "No verified group yet" marker, and a legend explaining colours, the three group statuses, the completion score and "verified", so that I read the map at a glance. | MVP | FR-MAP-006, FR-MAP-007, FR-MAP-008 |
| 3 | As a visitor, I want a list next to the map with the number of results, sorted by name (by distance once "locate me" is built), each card showing name, ward / commune, level, ownership type and completion score, so that I can browse schools. | MVP | FR-MAP-009, FR-MAP-011 |
| 4 | As a visitor, I want to search schools by name, address and ward / commune without typing Vietnamese diacritics, so that I find a school quickly. | MVP | FR-MAP-013 |
| 5 | As a visitor, I want to filter schools by solution group and group status, combining several groups (a school must match every selected group), so that I find schools that have implemented a measure. | MVP | FR-MAP-015, FR-MAP-016 |
| 6 | As a visitor, I want a school page with its public information, its completion score ("x of y groups verified (z %)" or "No verified group yet") and, per group, its group status, the date of its last approved update and the approved note and attachments, so that I see what it has done. | MVP | FR-MAP-019, FR-MAP-020, FR-MAP-021 |
| 7 | As a visitor, I want the school page to show the nearest monitoring station, its distance and its latest hourly value with source, index and time, so that I know the air quality near the school. | MVP | FR-MAP-022, FR-AQ-014 |
| 8 | As a general user, I want to set a school as my linked school from its page and see it highlighted on the map for me only, so that I follow it. | MVP | FR-MAP-026 |
| 9 | As a visitor, I want to filter by level, ownership type, ward / commune and completion score range, so that I narrow the list. | Later | FR-MAP-017, FR-MAP-018 |
| 10 | As a visitor on a phone, I want marker clusters, popups, linked card and marker highlighting, a "locate me" control and a group link that opens the filtered map, so that the map is easy to use. | Later | FR-MAP-003, FR-MAP-010, FR-MAP-014, FR-MAP-023, FR-MAP-024 |

**Key rules**

- Only verified information is shown; pending, changes-requested and
  rejected items never appear (FR-MAP-025).
- No public view sorts or ranks schools by completion score (FR-MAP-012).
- The marker palette differs clearly from the pollution-level colours
  (FR-MAP-007).
- In demonstrator mode, each real school is labelled "Public information
  only — this school does not report on the platform" (FR-MAP-005). Outside
  demonstrator mode, only participating schools appear (FR-SCH-009).
- The school situation is never shown (FR-SCH-019).
- Air quality is never presented as measured at the school (FR-AQ-017).
- "Locate me" uses the position in the browser only; it is never stored or
  sent (FR-MAP-014, Later).

**Not in this release**

- Every school registered with the Sở GD&ĐT; import of the official list
  is deferred (FR-SCH-012).
- Grades such as bad / moyen / good / excellent (rejected, DEC-008).
- Real-time air-quality overlay, filter by air-quality metrics (rejected,
  DEC-038); per-school AQI and district filter (rejected, DEC-009, CON-003).
- School situation at each map point (rejected, DEC-024).

### M3 — Handbook (`HBK`, 19 Must rows)

**Purpose.** A structured knowledge base that turns scientific and practical
knowledge into clear guidance (BR-004). It holds articles by editors and by
schools, and success stories. Readers can rate and share articles; there are
no comments (V&S §4.1, DEC-174).

**Who uses it.** Everyone reads. Editors write, review and publish. School
representatives submit articles and success stories. Moderators review
success stories.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a visitor, I want to read articles of five types — implementation guide, research summary, policy summary, FAQ, checklist — and a "Success stories" list, so that I learn what to do. | MVP | FR-HBK-001, FR-ACC-001 |
| 2 | As a visitor, I want each article page to show its summary, body, type, related solution groups, credit, dates, references and draft or sample label, and to reach related articles from a school page's group rows, so that I can judge and find guidance. | MVP | FR-HBK-002, FR-HBK-003, FR-HBK-009, FR-HBK-014 |
| 3 | As an editor, I want to write, save as draft, publish, unpublish and edit articles with the platform's tools, keeping versions, so that the handbook stays current. | MVP | FR-HBK-006 |
| 4 | As an editor, I want to mark health-related articles so they carry "Draft — not yet reviewed by experts" until an administrator records the expert review, so that readers are not misled. | MVP | FR-HBK-013, FR-ADM-017 |
| 5 | As a school representative, I want to submit an article from "My school" for an editor's review, credited to my school even after a change of representative, so that other schools learn from us. | MVP | FR-HBK-007, FR-HBK-010 |
| 6 | As a school representative, I want to submit a success story on a verified solution group, reviewed by a moderator, shown on our school page and in the handbook, so that we share our experience. | MVP | FR-HBK-016, FR-HBK-017, FR-HBK-018 |
| 7 | As a signed-in user, I want to rate an article from 1 to 5 stars, once and changeable, so that useful articles stand out. | MVP | FR-HBK-020 |
| 8 | As a visitor, I want to share an article or success story by link, Facebook or Zalo, so that others read it. | MVP | FR-HBK-023 |
| 9 | As a visitor, I want to search articles by text and filter them by type and solution group, and research and policy summaries to link to their original text, so that I find and check guidance. | Later | FR-HBK-004, FR-HBK-005 |
| 10 | As an editor, I want to publish material sent by providers, experts or the research team, and drafts compiled by operators, with credit, so that the handbook draws on all sources. | Later | FR-HBK-008, FR-HBK-012 |

**Key rules**

- No comments on articles or success stories (FR-HBK-022). No star ratings
  on success stories (FR-HBK-021).
- Credit is the school's name, "Editorial team" or the source organisation;
  a person's name only with consent (FR-HBK-009).
- Editors check that articles and images contain no personal data without
  consent (FR-HBK-011).
- In demonstrator mode, summaries of real sources are labelled "Draft — not
  yet reviewed by experts" and fictitious examples "Sample"; no fictitious
  content is attributed to a real school (FR-HBK-014). Success stories exist
  only during a live demonstration and are deleted afterwards (FR-HBK-019).
- Content does not contradict the Hanoi directives' thresholds, states which
  index any air-quality value uses, and does not present the platform as
  official (FR-HBK-015).
- Handbook images and summaries are used only with a recorded licence
  (NFR-054, Later).

**Not in this release**

- A separate section for solution-provider content (FR-HBK-024, Deferred).
- Response-scenario templates and funding opportunities (FR-HBK-025,
  Deferred).
- User questions in the handbook; they go to the private contact form
  (FR-HBK-026, Won't).
- Comments and "likes" (rejected, DEC-061, DEC-062); cross-sector knowledge
  repository (rejected, DEC-001).

### M4 — Feedback board (`FBK`, 31 Must rows)

**Purpose.** Anyone can report a pollution cause around a school or a
difficulty in implementing a solution. Moderators check reports before
publication. Published reports carry functional opinions and a public
progress summary, and operators follow them up (BR-005). A *feedback report*
is distinct from a school's *difficulty report* (M5). A private contact form,
separate from the board, is the channel for schools wishing to take part
(DEC-175).

**Who uses it.** Visitors and general users submit and read. Signed-in users
give opinions and flag. Moderators publish, reject and decide on flags.
Operators follow up and connect users. Administrators handle contact
messages.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a visitor or general user, I want to submit a feedback report — category, title, description, ward / commune, and optionally a school, a date, up to three photos and, as a visitor, an email address — in Vietnamese or English, so that a problem near a school is known. | MVP | FR-FBK-001, FR-FBK-002, FR-FBK-003, FR-FBK-004, FR-FBK-005, FR-FBK-007 |
| 2 | As a moderator, I want to check each report and its photos against the community standards before publication and publish or reject it with a reason, so that the board stays safe. | MVP | FR-FBK-006, FR-FBK-008, FR-ADM-010 |
| 3 | As a visitor, I want to browse published reports newest first, filter them by category, ward / commune and follow-up status, see their label ("Unverified report" or "Facts checked by the platform team") and opinion counts, and share them, so that I follow local issues. | MVP | FR-FBK-009, FR-FBK-011, FR-FBK-012, FR-FBK-013, FR-FBK-016 |
| 4 | As a signed-in user, I want to give one opinion per report — Support, Need, Innovate or "I have seen this too" — and to flag a report that breaks the standards (reactions need an account), so that I show how it concerns me and keep the board clean. | MVP | FR-ACC-002, FR-FBK-015, FR-FBK-030, FR-ADM-009 |
| 5 | As an operator, I want to classify a report, choose the unit it was forwarded to from a managed list, add internal notes and assign it, so that follow-up is organised. | MVP | FR-FBK-019, FR-ADM-011, FR-ADM-013 |
| 6 | As an operator, I want to set the report's follow-up status and one current progress summary, close it as resolved or cannot be resolved now, and have its key dates recorded against a 7-day target for the first reply, so that the public sees what is done in time. | MVP | FR-FBK-020, FR-FBK-022, FR-FBK-023, FR-ADM-012 |
| 7 | As a submitter, I want the publication notice or rejection reason and private replies — by email if I left one as a visitor (used only for that report), or in "My reports" with an account — so that I know what happened. | MVP | FR-FBK-010, FR-FBK-021, FR-FBK-024, FR-NOTIF-025, FR-NOTIF-026, FR-NOTIF-027 |
| 8 | As an operator, I want to send a connection request to one user who chose Need and one who chose Support, and exchange their account emails only when both agree, so that help can happen. | MVP | FR-FBK-017, FR-FBK-018, FR-NOTIF-029, FR-NOTIF-051 |
| 9 | As anyone, I want a private contact form — website problem, school wishing to take part, general question, request about my account or data, other — answered by email, so that I can reach the team privately. | MVP | FR-FBK-027, FR-FBK-028, FR-ADM-015 |
| 10 | As an operator, I want reminders on day 5 of the first-reply target and when it is missed, and a place to record unresolved parts for research, so that no report is forgotten. | Later | FR-FBK-025, FR-NOTIF-038 |

**Key rules**

- The form reminds people not to name individuals or include personal data
  (FR-FBK-005).
- No personal information about the submitter or about who reacted is shown
  (FR-FBK-012). The submitting account is hidden from all staff (FR-FBK-033).
- Only operators see who chose Need or Support (FR-FBK-017).
- No comments on reports (FR-FBK-014). Nobody edits the text of a report;
  only moderators unpublish (FR-ADM-053).
- Replies and summaries never claim official status; "forwarded to <unit>"
  is not that unit's acceptance (FR-FBK-026).
- Closing a report sends the visitor's final email and deletes the visitor's
  address (FR-ADM-012, FR-NOTIF-025).
- The first reply is the first private reply, public progress summary or
  follow-up status change, whichever comes first; the target is 7 days after
  publication (FR-FBK-022, FR-FBK-023).
- Data shared with partners is aggregated or anonymised (FR-FBK-029).
- Contact messages are handled in the administrators' queue; requests about
  one's own account or data stay with administrators (FR-ADM-015, DEC-144).
- In demonstrator mode, reports are fictitious samples labelled "Sample"
  that name no real school, and the forms are limited to test accounts and
  allow-listed addresses (FR-FBK-031, NFR-001).

**Not in this release**

- Periodic surveys of users and schools (FR-FBK-032, Deferred).
- A periodic public summary of reports (FR-ADM-050, Won't).
- Forums and expert Q&A (Won't, DEC-004).
- Website problems on the public board; they go to the contact form
  (DEC-068).

### M5 — School progress submission and review (`SUB`, 29 Must rows)

**Purpose.** A school representative updates each solution group and reports
difficulties. A moderator reviews each group update before publication. The
representative tracks the review (BR-003). Approved updates set the public
group status and the completion score shown in M2. Operators follow up
difficulty reports.

**Who uses it.** School representatives (in "My school"), moderators and
operators.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a school representative, I want a "My school" area, reachable from my school's page, where I complete the school situation (six items) and send it for review before my first submission, so that the platform knows our baseline. | MVP | FR-MAP-027, FR-SCH-016, FR-SCH-017, FR-SCH-018, FR-SUB-008 |
| 2 | As a school representative, I want to send a submission covering one or more solution groups, stating for each group update *implemented* or *not yet implemented* with an optional note and attachments, so that our progress becomes visible after review. | MVP | FR-SUB-004, FR-SUB-005, FR-SUB-007, FR-SUB-011 |
| 3 | As a school representative, I want to add a difficulty report (one or more categories and a description) to a group not yet implemented, so that operators know what blocks us. | MVP | FR-SUB-006, FR-SUB-019 |
| 4 | As a school representative, I want to see each submission with the review state, reason and dates for each group, and to edit and resend an item after *changes requested* or *rejected*, so that I can fix it. | MVP | FR-SUB-009, FR-SUB-026, FR-NOTIF-016 |
| 5 | As a moderator, I want to review each group update separately — approve, request changes or reject with a reason — next to the school's current verified status and review history, so that only sound information is published. | MVP | FR-SUB-018, FR-SUB-024, FR-SUB-025, FR-SUB-029, FR-SUB-030, FR-ADM-006 |
| 6 | As a visitor, I want each group status set only by approved updates, *not reported* by default, with the date of its last approved update, and the completion score computed from verified groups, so that the map is factual. | MVP | FR-SUB-012, FR-SUB-013, FR-SUB-014, FR-SUB-016, FR-SUB-017, FR-SUB-027 |
| 7 | As a school representative, I want to propose changes to my school's record, including the map pin, for a moderator's review, so that our public information is correct. | MVP | FR-SCH-013, FR-SCH-015, FR-SUB-028 |
| 8 | As an operator, I want to receive difficulty reports when the submission is sent and record follow-up (open, contacted, closed) with dated notes, so that schools get support. | MVP | FR-SUB-020, FR-SUB-021, FR-SUB-022 |
| 9 | As a school representative, I want to withdraw a pending submission and be reminded not to include personal data, so that I can correct what I send. | Later | FR-SUB-010, FR-SUB-023 |
| 10 | As a moderator, I want to record an internal note on whether a group 1 response scenario is consistent with the Hanoi directives, and note checks done outside the platform, so that my review is documented. | Later | FR-SUB-031, FR-SUB-032 |

**Key rules**

- "Verified" means approved in the platform's review; it is never presented
  as certification by an authority (FR-SUB-033).
- Every declaration, *implemented* or *not yet implemented*, becomes public
  only after approval (FR-SUB-027). While a new update is pending, the last
  verified status stays public (FR-SUB-014).
- Approved notes and attachments of *implemented* groups are public; notes of
  *not yet implemented* groups are not (FR-SUB-015).
- Difficulty reports and the school situation are never public; they are
  visible only to operators, moderators and the school's own representatives
  (FR-SUB-020, FR-SCH-019).
- The completion score = verified groups ÷ current groups, as a percentage;
  it is not a grade or a ranking (FR-SUB-016, DEC-033).
- A retired solution group leaves submissions, the map and the score; its
  history is kept (FR-SUB-002).
- A moderator does not review items from the school they represent
  (FR-ACC-019).
- A group 1 internal note is never public and is not certification
  (FR-SUB-031, Later).
- In demonstrator mode, submissions exist only in a live demonstration and
  are deleted afterwards (FR-SUB-034, FR-SCH-023).

**Not in this release**

- Detailed per-group questionnaires, including the group 1 scenario template
  (FR-SUB-003, Deferred).
- Four-level grades bad / moyen / good / excellent (rejected, DEC-008).
- Default "Chưa" for groups never reported (rejected, DEC-030).

### M6 — Personal dashboard (`DASH`, 21 Must rows)

**Purpose.** The page every signed-in user lands on. For a user with a linked
school it shows air quality near the school, health advice, response
scenarios by pollution level, a daily recommendation, alerts and
notifications (BR-006, V&S §4.1, DEC-176).

**Who uses it.** Every signed-in user. Pupils under 16 have no account and no
dashboard (DEC-013). Editors write the guidance texts it shows.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a signed-in user, I want to land on my personal dashboard, with links to "My reports", and to "My school" and staff tools according to my roles, so that I start from one place. | MVP | FR-DASH-001, FR-DASH-002 |
| 2 | As a general user, I want to link at most one school, and change or remove it from the dashboard at any time, so that the dashboard concerns my school. | MVP | FR-ACC-010, FR-DASH-007 |
| 3 | As a general user with a linked school, I want its name, group statuses and completion score, so that I follow its progress. | MVP | FR-DASH-004 |
| 4 | As a general user with a linked school, I want its nearest station's latest hourly value with the health text of its index, so that I know the air near the school. | MVP | FR-DASH-005 |
| 5 | As a general user without a linked school, I want the city headline station with its health text and general scenario, and an invitation to link a school, so that the dashboard is still useful. | MVP | FR-DASH-006 |
| 6 | As a general user, I want the general response scenario for the current level, and a link to my school's own scenario when group 1 is verified, so that I know what to do. | MVP | FR-DASH-008, FR-DASH-009, FR-DASH-010, FR-DASH-014 |
| 7 | As a general user, I want a daily recommendation selected by rules from the current level and, when available, my school's situation, so that I get advice for today. | MVP | FR-DASH-011, FR-DASH-013, FR-ADM-019 |
| 8 | As a general user with a linked school, I want an alert banner when the nearest station reaches ≥ 151 or ≥ 301 on its index and, if I opt in, an alert email that I can switch off, so that I can protect children. | MVP | FR-DASH-016, FR-DASH-017, FR-DASH-018, FR-DASH-019, FR-NOTIF-004, FR-NOTIF-031, FR-NOTIF-032, FR-NOTIF-033 |
| 9 | As a signed-in user, I want my notification list on the dashboard with read / unread state, so that I see what concerns me. | MVP | FR-DASH-020 |
| 10 | As a partner reviewer, I want to see the dashboard of a test general user linked to a real school, so that I can judge the module. | MVP | FR-DASH-024 |

**Key rules**

- Scenarios and recommendations are for reference: they do not replace
  school rules and are not an official notice (FR-DASH-015).
- A daily recommendation never reveals any school-situation item
  (FR-DASH-012). It is computed on display and not stored (NFR-013). It is
  labelled "Sample" in demonstrator mode (FR-DASH-011).
- The rules that select daily recommendations are fixed in the software in
  every mode; editors change only the wording of each text (FR-ADM-019,
  DEC-176).
- The dashboard holds no per-user health or sensitivity setting
  (FR-DASH-021).
- Health texts are consistent with the Hanoi directives: VN_AQI ≥ 151 limit
  outdoor activities, ≥ 301 suspend or adjust teaching (FR-AQ-027, CON-008).
- For a US AQI value, the note "Based on the US AQI level; Hanoi's
  thresholds apply to VN_AQI" is shown (FR-DASH-010).
- Alert emails are sent only 06:00–18:00 Hanoi time, at most one per
  threshold per day; a late one is dropped (FR-NOTIF-010, FR-NOTIF-031,
  FR-NOTIF-033).
- The linked school is not shown to other users or to schools (FR-ACC-011).
- The order of the dashboard blocks is set by DEC-188 (FR-DASH-003, Should).

**Not in this release**

- "My Contributions", "Trending Topics", "Recommended for You", "My
  Bookmarks" blocks (FR-DASH-022, Won't).
- Forecast-based recommendations or alerts and history charts (FR-DASH-023,
  Won't).
- A daily email of the recommendation (FR-NOTIF-049, Won't).
- AI predictive alerts (Won't, DEC-004); a school dashboard listing linked
  pupils (rejected, DEC-011).

### M7 — School-to-school help (`HELP`, 17 Must rows)

**Purpose.** Help schools that need support reach schools that can offer it
(BR-007). A school representative can ask another school for help on a
solution group it has implemented; that school accepts or refuses, and on
acceptance both exchange contact emails. Schools can publish moderated help
offers on their verified groups. Operators handle requests left unanswered
(V&S §4.1, DEC-177).

**Who uses it.** School representatives. Moderators review help offers.
Operators handle escalations.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a school representative, I want to write a help offer (up to 500 characters) on one of our verified solution groups, and edit or withdraw it, so that other schools know we can help. | MVP | FR-HELP-001, FR-HELP-003 |
| 2 | As a visitor, I want to see approved help offers on the school page next to their group, so that I know which school offers what. | MVP | FR-HELP-002 |
| 3 | As a school representative, I want an "Ask for help" action on a verified group of another participating school, with a note explaining the need (up to 1,000 characters), so that I can send a help request on behalf of my school. | MVP | FR-HELP-004, FR-HELP-005, FR-HELP-006, FR-HELP-007 |
| 4 | As a receiving school representative, I want to be notified of a request and accept or refuse it, with an optional reason, so that the requester gets an answer. | MVP | FR-HELP-008, FR-HELP-015, FR-NOTIF-020, FR-NOTIF-021 |
| 5 | As a school representative, I want each side to receive the other's account email when a request is accepted, also shown in "My school", so that we can talk directly. | MVP | FR-HELP-009, FR-NOTIF-021 |
| 6 | As a requesting representative, I want to ask the operators privately when there is no answer after 14 days, so that an operator reminds the other school. | MVP | FR-HELP-011, FR-HELP-016, FR-NOTIF-023, FR-NOTIF-024 |
| 7 | As a school representative, I want "My school" to list requests sent and received and our offers with their states, to withdraw a pending request, and to keep them when the representative changes, so that I keep track. | MVP | FR-HELP-010, FR-HELP-013, FR-HELP-014 |
| 8 | As a partner reviewer, I want to watch the whole flow live on two real schools — verified group with a help offer, request, acceptance — and see it deleted afterwards, so that I understand the mechanism. | MVP | FR-HELP-018 |
| 9 | As a school representative, I want a request that is neither answered nor escalated to expire after 30 days, and to be told of withdrawn and expired requests, so that old requests do not linger. | Later | FR-HELP-012, FR-NOTIF-022 |

**Key rules**

- Only school representatives send help requests, on behalf of their school
  (FR-HELP-004).
- A request concerns one *implemented (verified)* solution group
  (FR-HELP-005). A school has at most one pending request per target school
  and group, and at most five in total (FR-HELP-007).
- A help offer appears only after a moderator approves it, and only while
  the group is current and verified at the school (FR-HELP-002).
- Account emails are revealed only on acceptance; this is one of the two
  consented exceptions to the privacy rule (FR-NOTIF-040, SC-4).
- An operator can remind a school but cannot force it; operators see
  escalated requests in full and otherwise only counts, and never the
  exchanged emails (FR-HELP-011, FR-HELP-016).
- No public list of schools needing help, no public badge or count of help
  given (FR-HELP-017).
- The state *expired* exists only when the 30-day expiry is built
  (FR-HELP-010, FR-HELP-012).
- The platform does not match schools automatically (DEC-083).

**Not in this release**

- Marketplace, equipment lending, bulk purchasing, emergency partnerships
  (Won't, DEC-001, DEC-004).
- Help requests from general users (replaced, DEC-084).
- Escalation through the public feedback board (replaced, DEC-086).

---

## 4. Shared capabilities

These areas serve several modules.

### 4.1 Accounts and roles (`ACC`, 38 Must rows)

**Purpose.** One personal account per person, aged 16 or older, with roles
granted on top of *general user*; every person controls their own data
(DEC-010, DEC-013, DEC-171).

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a person aged 16 or older, I want to register with an email, a password and a display name, confirm my age and my email (one account per email address), so that I get a general-user account. | MVP | FR-ACC-007, FR-ACC-015, FR-ACC-003, FR-ACC-004, FR-ACC-005, FR-ACC-006, FR-ACC-008 |
| 2 | As a person with an account, I want to sign in once for all my roles, sign out, and reset a forgotten password by email, so that access is simple. | MVP | FR-ACC-012, FR-ACC-013, FR-ACC-014 |
| 3 | As a user, I want to view all the data held about me, change my display name, password and email, and delete my account, so that I control my data. | MVP | FR-ACC-029, FR-ACC-031, FR-ACC-034 |
| 4 | As an administrator, I want to grant and remove staff roles, and as a staff member give up my own role (except the last administrator), so that the right people do staff work. | MVP | FR-ACC-017, FR-ACC-018, FR-ACC-020, FR-ACC-033 |
| 5 | As an administrator, I want to invite a person by email to represent a given school, after recording how I confirmed they are the person in charge, so that each school has one confirmed representative. | MVP | FR-ACC-021, FR-ACC-022, FR-ACC-023, FR-ACC-024, FR-ACC-025, FR-ACC-026 |
| 6 | As a school representative who wants to step down, or as a suspended user who wants deletion, I want to write to the team's contact address or use the contact form, so that an administrator acts on my request. | MVP | FR-ACC-035, FR-ACC-037 |
| 7 | As the team, we want labelled test accounts for every role, created by administrators, so that the demonstrator can be shown. | MVP | FR-ACC-032, FR-ACC-036 |
| 8 | As the product owner, I want every demonstrator-only mechanism grouped in one demonstrator mode, switched by configuration, so that the platform can serve real users without code changes. | MVP | FR-ACC-038 |

**Key rules**

- Registration refuses people under 16; the date of birth is not stored
  (FR-ACC-004, FR-ACC-005).
- The profile holds only email, password, display name, age-confirmation
  record and an optional linked school; no health data and no category such
  as parent or pupil (FR-ACC-009).
- No user's personal information is shown to other users or to school
  representatives (FR-ACC-011, FR-ACC-027).
- Nobody can request or assign the school-representative role to
  themselves (FR-ACC-023).
- The confirmation method is chosen from one list — phone call to the
  school's public number, email from the school's general address or official
  domain, official letter or letter from the head of school, meeting in
  person, other — with the date and a note required only for "other"
  (FR-ACC-024, FR-ADM-026).
- A suspended account cannot sign in, keeps its roles and content, and is
  restored in full on reinstatement (FR-ACC-035).
- After a change of representative, the school's content stays with the
  school (FR-ACC-028).
- A request received by email is entered by an administrator as a contact
  message of the type "request about my account or data" (NFR-010, DEC-181).

**Not in this release:** separate School, Student and Admin account types
(replaced, DEC-010); staff approval of new accounts (rejected, DEC-018); two
portals (replaced, DEC-010); two-factor sign-in for staff (NFR-022,
Deferred).

### 4.2 School records (`SCH`, 24 Must rows)

**Purpose.** Hold each school's public record and its internal school
situation. A school record exists independently of any representative
(FR-SCH-010).

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As an administrator, I want to create, edit, deactivate and reactivate school records, and change a record directly without review, so that the list stays correct. | MVP | FR-SCH-001, FR-SCH-011, FR-SCH-014 |
| 2 | As an administrator, I want to load real schools from a spreadsheet template, with validation and a preview of new and duplicate records (matched by the official school code when recorded), so that the platform holds the schools compiled from public sources. | MVP | FR-ADM-027, FR-SCH-027, FR-SCH-006 |
| 3 | As an administrator, I want a live demonstration to return a school to *not reported* afterwards, so that no demonstration data stays on a real school. | MVP | FR-SCH-025, FR-SCH-026 |
| 4 | As an administrator, I want to record "dân lập" schools as private and multi-level schools as one record per level, so that records match the official list later. | Later | FR-SCH-007, FR-SCH-008 |

**Key rules**

- School levels: primary, lower-secondary, upper-secondary only. Ownership
  types: public, private, international (FR-SCH-002, FR-SCH-003).
- Locations use one of Hanoi's 126 wards / communes; no district
  (FR-SCH-004, CON-003). Names keep their Vietnamese form (FR-SCH-005).
- Public information: name, address, ward / commune, level, ownership type,
  location and, when the school publishes them, its general email and phone —
  never a named person's (FR-SCH-021, FR-SCH-022, FR-SCH-027).
- Location comes from official data or the representative's pin; Google
  Geocoding is not used (FR-SCH-015, CON-005).
- Pupil figures in the school situation are anonymous aggregates only
  (FR-SCH-020).
- No environment attaches fictitious data to real schools (FR-ADM-039).
- School data is not collected by automated crawling (FR-SCH-028, Later).

**Not in this release:** import of the official school list (FR-SCH-012,
Deferred); preschools (Deferred, DEC-005); universities and vocational
schools (out of scope, DEC-005).

### 4.3 Air quality (`AQ`, 21 Must rows)

**Purpose.** Provide air-quality values to the home (M1), school pages (M2)
and the dashboard (M6), clearly sourced and never overstated (BR-001,
DEC-009).

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a visitor, I want every value to show its level, source, index and time of measurement in Hanoi time, so that I know what I am reading. | MVP | FR-AQ-004, FR-AQ-012 |
| 2 | As a visitor, I want interim values shown as "US AQI — AQICN", never converted or called VN_AQI, with the provider's attribution, so that the source is honest. | MVP | FR-AQ-002, FR-AQ-003, FR-AQ-006 |
| 3 | As a visitor, I want data fetched at least hourly and "No recent data" when none is available, so that I never see invented values. | MVP | FR-AQ-008, FR-AQ-021 |
| 4 | As a visitor, I want out-of-date values (older than 2 hours) greyed, the nearest station chosen by straight-line distance with a warning beyond 10 km, and a short health text per level, so that I read values safely. | MVP | FR-AQ-015, FR-AQ-016, FR-AQ-020, FR-AQ-025, FR-AQ-026 |
| 5 | As the team, we want readings stored with full metadata, levels and sources kept as reference data, and the hourly history kept for staff, so that the official feed can replace the interim source without rework. | MVP | FR-AQ-001, FR-AQ-009, FR-AQ-022 |
| 6 | As a visitor, I want every parameter the source provides stored, the dominant pollutant and PM2.5 / PM10 shown, outdoor data only, and values described as "hourly", so that displays are complete and accurate. | Later | FR-AQ-010, FR-AQ-011, FR-AQ-013, FR-AQ-018 |

**Key rules**

- VN_AQI is the reference index (FR-AQ-001). Values from different sources
  are never combined (FR-AQ-005).
- No value is presented as measured at a school or interpolated between
  stations (FR-AQ-017).
- Health texts follow the Hanoi directives (FR-AQ-027).
- WAQI is notified before AQICN data appears online (FR-AQ-007).
- Air-quality history is kept as WAQI allows, and 2 years until WAQI answers
  (NFR-014).

**Not in this release:** public history charts (FR-AQ-023, Deferred);
forecasting (FR-AQ-024, Deferred); statistical fusion of sources (rejected,
DEC-009); IQAir as primary source (replaced, DEC-043); manual air-quality
entry per school (not carried over, DEC-009).

### 4.4 Notifications (`NOTIF`, 40 Must rows)

**Purpose.** Tell each account about events that concern it, through two
channels only: the notification list on the dashboard and email
(FR-NOTIF-001). Module-specific notices are listed with each module above.

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a signed-in user, I want every event that concerns me in my notification list, and an email — in English, with Vietnamese names kept — when I have something to do or receive something addressed to me, so that I miss nothing. | MVP | FR-NOTIF-001, FR-NOTIF-002, FR-NOTIF-003, FR-NOTIF-009 |
| 2 | As a person, I want account and security emails — verification, invitation, password reset, password changed, email address changed (to the former address), temporary lock, account deleted — and notices when my roles change or my account is suspended or reinstated, so that my account is safe. | MVP | FR-NOTIF-011, FR-NOTIF-012, FR-NOTIF-014, FR-NOTIF-015 |
| 3 | As a school representative, I want to be told of each review outcome — by email when changes are requested or the item is rejected — and, after a change of representative, of the pending items passed to me, so that I can act. | MVP | FR-NOTIF-016, FR-NOTIF-017, FR-NOTIF-019 |
| 4 | As a user, I want to switch each group of workflow emails and the alert email on or off, with a one-click unsubscribe link, so that I control my inbox. | MVP | FR-NOTIF-004, FR-NOTIF-005, FR-NOTIF-006 |
| 5 | As a staff member, I want to be notified of new items for my role, then only of items assigned to me, and never of items from the school I represent; notices about difficulty reports, the school situation and notes of groups not yet implemented go only to the roles allowed to see them, so that I see my work and nothing more. | MVP | FR-NOTIF-034, FR-NOTIF-035, FR-NOTIF-036, FR-NOTIF-042 |
| 6 | As a signed-in user, I want an unread count and "mark all as read", so that the list is easy to manage. | MVP | FR-NOTIF-045 |
| 7 | As the team, we want emails in demonstrator mode really sent but only to team-controlled addresses, marked "[Demonstrator]", and deleted with a live demonstration, so that no real school or person is contacted. | MVP | FR-NOTIF-046, FR-NOTIF-047, NFR-031 |
| 8 | As a user, I want extra list notices — invitation accepted or expired, article unpublished, report status changed, submission withdrawn, linked school deactivated — and one notification per item when I hold several staff roles, so that I am fully informed. | Later | FR-NOTIF-013, FR-NOTIF-018, FR-NOTIF-028, FR-NOTIF-037, FR-NOTIF-039, FR-NOTIF-043 |

**Key rules**

- Emails state the event and link to the platform; they do not quote
  user-written text (FR-NOTIF-007). They are sent as "AirConnect Hanoi" and
  never suggest they come from UNDP or an authority (FR-NOTIF-008).
- No notification reveals another user's personal information, except the
  two consented email exchanges (FR-NOTIF-040). No notification tells a
  school who linked to it, or how many (FR-NOTIF-041).
- A school's public general email never receives platform notifications
  (FR-NOTIF-044).
- Alert-email opt-ins and withdrawals are recorded as consent
  (FR-NOTIF-006). Alert emails carry the index label and attribution and do
  not present the alert as official (FR-NOTIF-030).
- There is no digest email (FR-NOTIF-002).

**Not in this release:** web push, Zalo, SMS and mobile-app notifications
(FR-NOTIF-048, Deferred); digest emails (FR-NOTIF-049, Won't); following a
school, group or success stories (FR-NOTIF-050, Won't).

### 4.5 Staff tools (`ADM`, 48 Must rows)

**Purpose.** One Staff area where editors, moderators, operators and
administrators work, with a work queue per role, plus administration,
audit, analytics and demonstration tools (DEC-102, DEC-179).

| # | User story | Release | Register IDs |
|---|---|---|---|
| 1 | As a staff member, I want one Staff area, reached from my dashboard, with a work queue per role I hold — oldest first, with counts, filters and overdue marks — where I take, release or reassign items, so that two people do not handle the same item. | MVP | FR-ADM-001, FR-ADM-002, FR-ADM-003, FR-ADM-007, FR-ADM-051 |
| 2 | As a moderator or operator, I want tools for every review, moderation and follow-up action of my role, including featuring reports, so that I can do my duties in the platform. | MVP | FR-ADM-008, FR-ADM-011, FR-ADM-014, FR-ADM-053 |
| 3 | As an administrator, I want to search accounts, grant and remove staff roles, and suspend, reinstate and delete accounts with a reason, so that access stays under control. | MVP | FR-ADM-021, FR-ADM-022, FR-ADM-023, FR-ACC-030 |
| 4 | As an administrator, I want to see each school's representative and invitation, resend or revoke an invitation, and record the confirmation of the person in charge, so that invitations are traceable. | MVP | FR-ADM-024, FR-ADM-025, FR-ADM-026 |
| 5 | As an administrator, I want to manage solution groups and the reference lists (difficulty categories, pollution-cause types, forwarding units) and hide a faulty station, so that the platform's lists stay correct. | MVP | FR-SUB-001, FR-SUB-002, FR-ADM-031, FR-ADM-032 |
| 6 | As an administrator, I want to open a demonstration session on chosen real schools and test accounts, assign test representatives, and "End and delete" it; and to mark items as Sample or load them as a labelled set, never attached to a real school, and remove them together, so that demonstrations leave no trace. | MVP | FR-ADM-033, FR-ADM-034, FR-ADM-035, FR-ADM-036, FR-ADM-038, NFR-036 |
| 7 | As an editor, I want tools for articles and guidance texts with their versions, and as an administrator to remove the expert-review label by recording the expert's name, qualification and date, so that reviewed content is shown as reviewed. | MVP | FR-ADM-016, FR-ADM-017, FR-ADM-020 |
| 8 | As an administrator, I want an audit log of every staff action that changes data, which only administrators read and nobody can edit, so that decisions are traceable. | MVP | FR-ADM-040, FR-ADM-041, FR-ADM-042 |
| 9 | As an administrator or operator, I want an analytics page; as an administrator, a CSV export with small cells suppressed, a status page, and alerts when the air-quality feed or email delivery fails, so that we can report to partners and keep the platform running. | MVP | FR-ADM-044, FR-ADM-046, FR-ADM-048, FR-ADM-049 |
| 10 | As an administrator, I want a pending record proposal closed when I edit the record directly, a warning before adding a solution group, and a workload view per role, so that staff work stays consistent. | Later | FR-ADM-029, FR-ADM-030, FR-ADM-047 |

**Key rules**

- Conflict of interest applies to moderators, editors and operators
  (FR-ADM-004, FR-ADM-005, FR-ADM-052).
- Reviews and replies are shown by role name ("Moderator", "Editor",
  "AirConnect Hanoi operators"), not by a person's name (FR-ADM-043).
- Audit entries never hold user-written text, visitor emails or Need /
  Support identities (FR-ADM-040).
- Analytics never rank schools, count article views or track behaviour
  (FR-ADM-045). Figures are labelled "Sample" in demonstrator mode
  (FR-ADM-044). Exports suppress cells counting fewer than 5 items and hold
  no contact detail (FR-ADM-046).
- Unpublishing hides content and keeps it; only administrators delete
  published content (FR-ADM-020).

**Not in this release:** ranking of "top active schools" and behaviour
tracking (FR-ADM-045, Won't); a periodic public summary of reports
(FR-ADM-050, Won't); review "in rotation" (replaced by shared queues,
DEC-103).

---

## 5. Non-functional requirements

The platform is written so that it does not depend on a named hosting
provider or product; such choices are made later in architecture decision
records (DEC-180).

| Theme | Key commitments | Main IDs |
|---|---|---|
| Demonstrator mode and legal status | In demonstrator mode: readable by everyone; registration and forms limited to test accounts and allow-listed addresses; search engines asked not to index it. Until an organisation takes the role at the pilot gate, the named team members are the data controllers. | NFR-001, NFR-002, NFR-004 (Must); NFR-003 (Deferred) |
| Privacy | Privacy notice with controllers, purposes, processors, storage outside Vietnam, retention (including the host's backup retention) and rights. Each consent recorded with date, wording and channel. The data never holds users' health status, birth date, sex or phone number. Image metadata, including location, is removed. No third-party host except the map-tile server. Data requests answered within 15 days. A one-page breach procedure. | NFR-005 to NFR-011 (Must) |
| Retention | Fixed deletion periods (for example unverified accounts after 7 days; notification items after 12 months; logs after 30 days), applied once real users are admitted. Consent records kept until 1 year after withdrawal or deletion. Deleted users' kept reports show "Former user". Recommendations and analytics computed on display. Other periods decided at the pilot. | NFR-012 to NFR-015, NFR-059, NFR-060 (Must); NFR-016 (Deferred) |
| Security | Passwords of 8 to at least 64 characters, no composition rules, common and breached passwords refused, stored with a strong one-way hash. Short-lived sign-in sessions (15 minutes, renewed for up to 30 days for general users and 12 hours for staff), never kept in browser storage. Every request checked on the server, and access revoked at once after a password change, role removal, suspension or deletion. Single-use links (48 h verification, 1 h reset, 14 days invitation). Rate limits. Private uploads of limited types and sizes. Safe CSV exports. Standard security headers and encrypted connections only. No secret in the repository. | NFR-017 to NFR-021, NFR-023 to NFR-026 (Must); NFR-022 (Deferred) |
| Email delivery | A transactional email service from the team's domain, with sender authentication. In demonstrator mode a technical allow-list blocks any address outside the team's list. Bounces and complaints block an address. | NFR-027 to NFR-029, NFR-031 (Must); NFR-030 (Should) |
| Hosting and operations | A managed host in the Singapore region, on a .org or .com domain controlled by the team; the provider is chosen in an architecture decision record. The platform starts from an empty database. Backups with one restore tested; at most 24 h of data loss; restore within 1 working day. Error and uptime monitoring. Separate environments; production holds no fictitious data, except a labelled sample set in demonstrator mode, never attached to real schools and removable together. A go-live checklist. Automated tests of the core rules on every change. | NFR-032, NFR-033, NFR-035 to NFR-037, NFR-039 (Must); NFR-034, NFR-038, NFR-040 (Should) |
| Accessibility | Target WCAG 2.2 AA. In every mode: colour is never the only signal; keyboard access, with the school list as alternative to the map; alternative text; contrast criteria 1.4.3 and 1.4.11. | NFR-041, NFR-042 (Must) |
| Devices and performance | Last two versions of the main browsers and the Zalo and Facebook in-app browsers, from 360 px wide, mobile first. Performance targets ("good" page-speed measures on a mid-range phone over 4G; server responses under 500 ms for 95 % of requests) stay Should and are measured at the pilot. | NFR-043 (Must); NFR-044 (Should) |
| Language | Interface, emails and legal pages in English; Vietnamese proper names. Text stored in one normalised form, with Vietnamese characters. Vietnamese sort order; school search, and article search once built, ignore diacritics; dates as day / month / year, 24-hour Hanoi time. Plain language: sentences of at most 25 words. | NFR-045, NFR-047 to NFR-049 (Must); NFR-050 (Should); NFR-046 (Could); NFR-051 (Deferred) |
| Third-party terms | OpenStreetMap tiles under the tile policy, with linked attribution, until another provider or self-hosted tiles are chosen before the pilot. WAQI notification sent; no air-quality figures in exports until WAQI answers. Handbook images and summaries used only with a recorded licence. | NFR-052, NFR-053 (Must); NFR-054 (Should) |
| Labels and legal pages | Demonstrator band on every page in demonstrator mode. Footer with legal pages, contact form, "Independent platform — not an official portal" and attributions. Legal pages in English: privacy notice, terms, community standards, data sources, about and disclaimer, accessibility statement. The demonstrator label also in link previews, exports and emails. | NFR-055 to NFR-057 (Must); NFR-058 (Should) |

Constraints behind these commitments: personal-data law (CON-001),
air-quality index and source terms (CON-002), English interface (CON-006),
expert review of health content (CON-007).

---

## 6. Release plan

This section defines scope only (product owner's decision). The phases and
their order will be set in a new roadmap, written after the architecture.

**MVP.** The MVP is the demonstrator with all seven modules M1–M7 and the
shared capabilities at the Must level of the register: every *Must* /
*Agreed* row, **377 rows**, is implemented and verified. The MVP matches the
scope of M1–M7 in vision and scope (register "Changes in 2.0" to "Changes in
2.8", DEC-170 to DEC-189). The few remaining references from Must rows to
non-Must rows are conditional ("once built", "only when …"): FR-HELP-010 →
FR-HELP-012, FR-NOTIF-035 → FR-NOTIF-038, FR-ADM-008 → FR-SUB-032,
FR-ADM-016 → FR-HBK-012, FR-MAP-011 → FR-MAP-014, NFR-004 → NFR-003 and
NFR-048 → FR-HBK-005.

| Area | Must rows |
|---|---|
| M1 Public home (`HOME`) | 22 |
| M2 School map and school page (`MAP`) | 20 |
| M3 Handbook (`HBK`) | 19 |
| M4 Feedback board (`FBK`) | 31 |
| M5 School progress submission and review (`SUB`) | 29 |
| M6 Personal dashboard (`DASH`) | 21 |
| M7 School-to-school help (`HELP`) | 17 |
| Accounts and roles (`ACC`) | 38 |
| School records (`SCH`) | 24 |
| Air quality (`AQ`) | 21 |
| Notifications (`NOTIF`) | 40 |
| Staff tools (`ADM`) | 48 |
| Non-functional (`NFR`) | 47 |
| **Total** | **377** |

**Later releases**, in this order:

1. **Should rows** (28 rows), for example map filters by level and score
   range, article search, the operators' first-reply reminders, performance
   targets.
2. **Could rows** (19 rows), for example the 30-day expiry of help requests,
   withdrawing a submission, extra list notices.
3. **Pilot-gate items**: the deferred rows and the decisions reserved for a
   pilot — an organisation as data controller, the impact-assessment and
   cross-border dossiers, Decree 147/2024, a .vn domain and hosting in
   Vietnam, two-factor sign-in for staff, the remaining retention periods,
   moderators who read Vietnamese (NFR-003, NFR-016, NFR-022, NFR-051,
   register §13.12). Other deferred items wait for their condition: the
   official school list (FR-SCH-012), public history charts (FR-AQ-023),
   forecasting (FR-AQ-024), provider content (FR-HBK-024), scenario templates
   and funding opportunities (FR-HBK-025), per-group questionnaires
   (FR-SUB-003), surveys (FR-FBK-032), other notification channels
   (FR-NOTIF-048).

---

## 7. Out of scope

From vision and scope (V&S §4.4):

| Item | Status | Decision |
|---|---|---|
| Shopping malls, public facilities, cross-sector features | Deferred | DEC-001 |
| Preschools | Deferred | DEC-005 |
| Universities and vocational schools | Out of scope | DEC-005 |
| Forums, marketplace, AI insights | Won't (this release) | DEC-004 |
| Air-quality forecasting | Deferred | DEC-009 |
| Statistical fusion of several air-quality sources | Rejected | DEC-009 |
| Air-quality value "measured at" each school | Rejected | DEC-009 |
| Public grades of schools (e.g. "bad … excellent") | Rejected | DEC-008 |
| Keeping the completion score internal | Replaced: the score is public | DEC-033 |
| Individual health data; schools seeing individual users | Rejected | DEC-011 |
| Claiming to be an official city portal | Rejected (until a mandate exists) | DEC-003 |
| Languages other than English | Out of scope | DEC-012 |

Later releases, each with a condition (V&S §4.3): a pilot with volunteer
schools and real users (new decision, DEC-002); the official school list on
the map (partner data, DEC-006); the official VN_AQI feed (data-sharing
agreement, DEC-009); expert-reviewed handbook and health advice (experts
available); research-team recommendations for M6 (content defined and
reviewed).

Source statements not carried over into the register (selection):

| Not carried over | Outcome | Decision |
|---|---|---|
| Three account types (School, Student, Admin) and two portals | One account with roles, one sign-in | DEC-010 |
| New accounts waiting for staff approval | Email verification instead | DEC-018 |
| A school dashboard listing linked pupils | Rejected | DEC-011 |
| Google Geocoding for school coordinates | Rejected | DEC-006, CON-005 |
| Districts (quận / huyện) | Ward / commune | CON-003 |
| Real-time air-quality overlay on the map | Rejected | DEC-038 |
| Refresh every 10–15 minutes or "real-time" | Hourly | DEC-009 |
| IQAir as primary source | AQICN as interim source | DEC-043 |
| Comments on articles and success stories | Rejected | DEC-061 |
| Testimonials on the home | Not in first release | DEC-055 |
| Automatic matching of schools for help | No automatic matching | DEC-083 |
| AI predictive alerts | Won't | DEC-004, DEC-009 |
| Analytics "top active schools" and engagement metrics | Won't | DEC-104, DEC-039 |
| Review "in rotation" | Shared queues with take / release / reassign | DEC-103 |
| Facility-based registration | Rejected | DEC-001, DEC-010 |

---

## 8. Open questions

The documents leave these points undecided. This PRD does not resolve them.

| # | Question | Where it comes from |
|---|---|---|
| 1 | Will there be a pilot, and when? It needs a new decision after the demonstrator, and depends on UNDP Vietnam's interest. | DEC-002, V&S §4.3, ASM-001 |
| 2 | What are the pilot targets for the success measures? | V&S §2.2 ("targets are set when the pilot is decided"), DEC-104 |
| 3 | Which two or three wards / communes does the demonstrator cover? | FR-ADM-028, DEC-109 |
| 4 | What are the exact VN_AQI pollution-level bands? The glossary marks them "to be specified" from Decision 1459. | Glossary (*pollution level*), FR-AQ-004 |
| 5 | Who is the research team, and what are its recommendations for M6? They are not yet written. | Glossary (*research team*, *research-team recommendations*), V&S §4.3, FR-DASH-014 |
| 6 | What will WAQI allow on storing history and on air-quality averages in exports? | NFR-053, NFR-014, DEC-129 |
| 7 | Can the official VN_AQI feed and the official school list be obtained through a partner? | ASM-002, ASM-003, DEC-049, FR-SCH-012 |
| 8 | Which map-tile provider (or self-hosted tiles) replaces the OpenStreetMap tile server before a pilot? | NFR-052 |
| 9 | Pilot gate: which organisation becomes data controller; impact-assessment and cross-border dossiers; Decree 147/2024 status; a .vn domain and hosting in Vietnam; two-factor sign-in for staff; remaining retention periods. Legal facts must be checked with Vietnamese legal advice. | NFR-003, NFR-016, NFR-022, register §13 intro and §13.12 |
| 10 | Architecture decision records still to write: the hosting provider (and its backup retention, stated in the privacy notice), how sign-in sessions work across the separate frontend and backend addresses, and the email provider. | DEC-180, NFR-005, NFR-018, NFR-027, NFR-032, register §13.12 |
| 11 | What is the wording of the privacy notice, terms of use and community standards, and when are they reviewed by Vietnamese legal advice? | Register §13 intro and §13.12 |
| 12 | Who staffs the editor, moderator and operator roles in a pilot, and can moderators read Vietnamese? Are experts available to review health content? | ASM-004, ASM-005, NFR-051, DEC-074 |
| 13 | When will experts complete the detailed per-group questionnaires? | FR-SUB-003, DEC-027 |
| 14 | Should a "difficulty in implementing a solution" feedback report link to a solution group or difficulty category? To revisit at the pilot. | DEC-163 (1) |
| 15 | Should editors or staff change the rules that select daily recommendations? They stay fixed in every mode, to revisit at the pilot. | FR-ADM-019, DEC-176 (2) |
| 16 | Will the interface stay English-only for a pilot? Most end users read Vietnamese; revisiting needs a new decision. | V&S §7 risk 1, DEC-012 |
| 17 | In which order do the home sections and the dashboard blocks appear? Settled in the wireframes: home by DEC-187, dashboard by DEC-188. | FR-HOME-005, FR-DASH-003, DEC-176, DEC-178 |

### 8.1 Points where the documents seem to disagree

The points found while updating this PRD to baseline 2.0 were resolved by
DEC-182 (register v2.1); those found while writing the user flows by
DEC-183 to DEC-186 (register v2.8). No disagreement is known at this version.

---

*End of document.*
