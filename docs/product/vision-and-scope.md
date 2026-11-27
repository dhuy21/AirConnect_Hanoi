# Vision and scope — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 2.0 | Product owner | 2026-11-27 |

**Changes in 2.0** (baseline validation for the rewrite, in progress; last approved version 1.7): SC-6 added (`DEC-170`); demonstrator mode named in §4.2 and link to the roles and permissions matrix (§3.1) (`DEC-181`).

**Changes in 1.7** (`DEC-134`): moderator and operator duties completed (§3.1); solution providers send material to editors (§3.2); risk 6 uses the wording "No verified group yet".

**Changes in 1.6** (`DEC-118`, `DEC-133`): SC-4 states its two consented exceptions; the online demonstrator is readable by everyone, with writing limited to test accounts (§4.2).

**Changes in 1.5** (`DEC-104`, `DEC-117`): SC-2 no longer lists schools as sample; the pilot metric on articles no longer counts reads; staff duties updated (§3.1); provider content shown as deferred (§4.1 M3).

**Changes in 1.4** (`DEC-083`, `DEC-084`): help requests are sent only by school representatives; M7 has help requests and help offers (§3.1, §4.1).

**Changes in 1.3** (`DEC-035`, `DEC-037`, `DEC-039`): marker colours and a map filter use the completion score; risk 6 updated.

**Changes in 1.2** (`DEC-033`): a school's completion score (share of verified
solution groups) is public (§4.1 M2, §4.4, §7 risk 6).

**Changes in 1.1** (`DEC-025`): the demonstrator shows real schools with
public information only, instead of sample schools (§2.2 SC-1, §4.2).

What the product is for, who it serves, what the first release contains and
what it does not. Built on the decisions `DEC-001` to `DEC-014` in
[`decision-log.md`](decision-log.md). Conventions:
[`README.md`](README.md). Source references (`D1:L0020`…):
[`sources/`](sources/README.md).

---

## 1. Background and problem

### 1.1 Background

The project continues research on air pollution in Hanoi carried out by
UNDP Vietnam with UN Volunteers in July 2025, in which the proposing student
team took part (`D1:L0004`, `D1:L0009`). Children are the group most exposed:
their respiratory system is still developing, they spend time outdoors, and
they depend on decisions made by their school (`D1:L0010`).

### 1.2 Problem statement

Many Hanoi schools already act against air pollution: response scenarios by
pollution level, air purifiers, air-quality monitoring, respiratory
check-ups, mask and ENT-hygiene guidance (`D1:L0011`). But:

- these efforts are **fragmented** — not linked, standardised or shared
  (`D1:L0011`);
- they are visible mainly in international and private schools; public
  schools mostly have short-term measures and no systematic strategy
  (`D1:L0012`);
- schools that want to act lack **reliable, easy-to-understand information**
  and face barriers of finance, staffing, information, facilities and
  procedures (`D1:L0012`);
- pupils, parents and staff lack one place to find trustworthy information,
  see what other schools do, and report problems (`D1:L0320–L0325`).

### 1.3 Vision

> A place where every school in Hanoi can see what other schools do to
> protect children from air pollution, learn how to do it, and ask for help —
> and where pupils, parents and staff find clear air-quality information and
> can report what affects their school.

AirConnect Hanoi connects schools that have working clean-air measures with
schools that still lack reliable information, and turns scattered experience
into shared knowledge (`D1:L0013`, `D1:L0331`).

---

## 2. Business requirements

### 2.1 Objectives

| ID | Objective | Sources | Module |
|---|---|---|---|
| BR-001 | Make current air-quality information for Hanoi easy to read and to act on, so that it is checked as routinely as the weather. | `D1:L0020`, `D1:L0042–L0049`; `DEC-009` | M1, M6 |
| BR-002 | Show, on a map, which solution groups each participating school has implemented, so that schools can learn from each other. | `D1:L0021`, `D1:L0063–L0091`; `DEC-007`, `DEC-008` | M2 |
| BR-003 | Give schools a simple way to report their progress and their difficulties, verified before publication. | `D1:L0140–L0176`, `D3:L0068–L0080` | M5 |
| BR-004 | Provide a structured handbook that turns scientific and practical knowledge into clear guidance. | `D1:L0022`, `D1:L0092–L0098` | M3 |
| BR-005 | Collect, moderate and follow up reports on pollution causes around schools and on implementation difficulties, and refer them to those who can act. | `D1:L0023`, `D1:L0099–L0124`; `DEC-003` | M4 |
| BR-006 | Give each user daily guidance adapted to the current air quality and to their school's situation. | `D1:L0134–L0139`, `D3:L0093–L0100` | M6 |
| BR-007 | Help schools that need support reach schools that can offer it. | `D1:L0089–L0090`, `D1:L0133`, `D3:L0087–L0090` | M7 |
| BR-008 | Demonstrate the full proposal to UNDP Vietnam in order to secure a partnership for a pilot. | `D1:L0334`; `DEC-002` | all |

Notes:
- BR-005 records and refers reports; it does not make the platform an
  official channel of the city (`DEC-003`). The aim of becoming one is
  long-term and conditional on a partner mandate.
- Updates by schools are not used to assess or rank schools (`D1:L0160`,
  `DEC-008`).

### 2.2 Success criteria

**First release (demonstrator, `DEC-002`).**

| # | Criterion |
|---|---|
| SC-1 | Each module M1–M7 can be shown end to end, following the real workflow (e.g. a school submits progress → a moderator approves → the map shows the verified status). For school progress this is shown live, with a test representative on a real school, and the data created is deleted afterwards (`DEC-025`). |
| SC-2 | Every sample item (figures, recommendations, articles, feedback reports) is visibly labelled as sample; real schools carry public information only (`DEC-025`). |
| SC-3 | Every air-quality value shows its source, its index and its time of measurement (`DEC-009`). |
| SC-4 | No personal health data is collected and no individual user data is shown to schools (`DEC-011`), except the email exchange on an accepted help request and Need / Support connections that the people concerned agree to (`DEC-085`, `DEC-072`). |
| SC-5 | The product owner and the partner can review it in English (`DEC-012`). |
| SC-6 | The demonstrator is built as the base of the real product: opening it to real users requires configuration, content and the pilot-gate decisions, not a rebuild (`DEC-002`, `DEC-170`). |

**Later pilot (proposed, targets not set).** Number of participating
schools; share of schools with at least one verified solution group;
number of verified updates per month; number of feedback reports handled
and time to first reply; handbook articles published (`DEC-104`). Targets are
set when the pilot is decided.

---

## 3. Users and stakeholders

### 3.1 User classes

| User class | Who | Main needs | Account |
|---|---|---|---|
| Visitor | Anyone, not signed in | Today's air quality, health awareness, school map, handbook, submit feedback | None |
| General user | Pupils aged 16 or older, parents, teachers and school staff (`D1:L0127`, `DEC-013`) | Everything a visitor has, plus a personal dashboard for a linked school, reactions and opinions | Personal account (`DEC-010`) |
| School representative | The person in charge of air pollution at a school | Report the school's progress and difficulties, track approval, send and answer help requests, offer help | General user account + granted role (`DEC-010`) |
| Editor | Editorial team (Ban Biên tập) | Write, review and publish handbook articles; edit guidance texts — response scenarios, daily-recommendation texts, health advice (`D1:L0095`, `DEC-113`) | Staff role |
| Moderator | Review and moderation team | Verify school updates, school-record and school-situation changes, success stories and help offers before publication; moderate public feedback and handle flags; feature reports (`D1:L0194–L0195`, `DEC-054`, `DEC-061`, `DEC-088`) | Staff role |
| Operator | Operations board (Ban Điều hành) | Triage and follow up feedback, contact authorities and schools, follow up difficulty reports and help escalations, connect users who need and offer support, feature reports, read the analytics page (`D1:L0119`, `D1:L0193`, `DEC-054`, `DEC-072`, `DEC-086`, `DEC-104`) | Staff role |
| Administrator | Platform administrators | Manage accounts, roles, representative invitations, schools, solution groups and reference lists; handle contact-form messages; run live demonstrations; analytics export, audit log and status page (`DEC-007`, `DEC-016`, `DEC-104`–`DEC-116`) | Staff role |

Accounts are for people aged 16 or older; younger pupils use the public
modules as visitors (`DEC-013`). The exact staff roles and permissions are
defined in [`roles-and-permissions.md`](roles-and-permissions.md).

### 3.2 Stakeholders

| Stakeholder | Interest | Role |
|---|---|---|
| Product owner | Product direction | Sole approver of product documents |
| UNDP Vietnam | Children's health, evidence for policy | Targeted partner; reviewer of the demonstrator (`DEC-002`) |
| Hanoi Department of Education and Training (Sở GD&ĐT) | Schools | Source of the official school list (`DEC-006`) |
| Hanoi Department of Agriculture and Environment (Sở Nông nghiệp và Môi trường) | Air-quality monitoring | Operator of moitruongthudo.vn; source of official VN_AQI (`DEC-009`) |
| Schools | Protect pupils, share experience, get support | Participants |
| Experts (child respiratory health, air quality, school adaptation, law) | Correct, safe content | Reviewers of handbook and health content (`D1:L0213–L0218`) |
| Solution providers (purifiers, monitoring) | Visibility | Send material to editors outside the platform; their own section is deferred (`D1:L0095`, `DEC-060`, `DEC-064`) |

---

## 4. Scope

### 4.1 Modules of the first release (`DEC-004`)

| Module | Description | Key decisions |
|---|---|---|
| **M1** Public home | Today's air quality in plain language with what it means for children; health-awareness infographic; highlights from the other modules. | `DEC-009` |
| **M2** School map | Map of participating schools; for each solution group a factual status: *implemented (verified)*, *not yet implemented*, *not reported*; the school's completion score (share of verified groups); filters by group and status; school page. | `DEC-006`, `DEC-007`, `DEC-008`, `DEC-033` |
| **M3** Handbook | Articles by the editorial team and by schools; success stories; ratings and sharing, no comments. Provider content is deferred. | `D1:L0092–L0098`, `DEC-064` |
| **M4** Feedback board | Anyone can report pollution causes around schools or difficulties; accepted reports are public with functional reactions and a public progress summary; operators follow up. | `D1:L0099–L0124` |
| **M5** School submission and review | A school representative updates each solution group and reports difficulties; staff review before publication; the representative tracks approval. | `D1:L0140–L0176`, `DEC-008` |
| **M6** Personal dashboard | For a signed-in user linked to a school: air quality near the school, health advice and response scenarios by pollution level, alerts. Uses sample recommendations in this release. | `DEC-004`, `DEC-009` |
| **M7** School-to-school help | A school representative can ask another school for help on a solution group it has implemented; the other school accepts or refuses, and on acceptance both exchange contact emails. Schools can publish moderated help offers on their verified groups. | `DEC-083`–`DEC-089` |

The six solution groups are: (1) pollution-level response scenario,
(2) adapted facilities, (3) air-quality monitoring, (4) periodic respiratory
check-ups, (5) mask-use guidance, (6) ENT-hygiene guidance — editable by
administrators (`DEC-007`).

### 4.2 What is real and what is sample in the first release

| Element | First release |
|---|---|
| Workflows, roles, permissions, privacy rules | Real |
| Schools on the map | Real Hanoi schools, public information only, shown although they have no representative (`DEC-025`) |
| School progress, school situation and difficulties | None attached to real schools: every solution group is *not reported*; created only during a live demonstration and deleted afterwards (`DEC-025`) |
| Air quality | Interim source, labelled with source and index (`DEC-009`) |
| Handbook articles and health advice | Sample or draft, labelled; not presented as expert advice until reviewed |
| Daily recommendations (M6) | Sample, labelled |
| Users | Test accounts only: the online demonstrator is readable by everyone, but registration and forms are limited to test accounts (`DEC-118`) |

These demonstrator-only mechanisms — test accounts, demonstration sessions,
Sample labels, the demonstrator band, forms limited to test accounts and
allow-listed addresses — form *demonstrator mode* (FR-ACC-038), switched off
by configuration when the platform opens to real users (SC-6).

### 4.3 Later releases

| Item | Condition |
|---|---|
| Pilot with volunteer schools and real users | New decision after the demonstrator (`DEC-002`) |
| Official school list on the map | Data provided by a partner (`DEC-006`) |
| Official VN_AQI feed | Data-sharing agreement (`DEC-009`) |
| Expert-reviewed handbook and health advice | Experts available (`D1:L0041`) |
| Research-team recommendations for M6 | Content defined and reviewed (`D2:L0064`) |

### 4.4 Out of scope

| Item | Status | Decision |
|---|---|---|
| Shopping malls, public facilities, cross-sector features | Deferred | `DEC-001` |
| Preschools | Deferred | `DEC-005` |
| Universities and vocational schools | Out of scope | `DEC-005` |
| Forums, marketplace, AI insights | Won't (this release) | `DEC-004` |
| Air-quality forecasting | Deferred | `DEC-009` |
| Statistical fusion of several air-quality sources | Rejected | `DEC-009` |
| Air-quality value "measured at" each school | Rejected | `DEC-009` |
| Public grades of schools (e.g. "bad … excellent") | Rejected | `DEC-008` |
| Keeping the completion score internal | Replaced: the score is public | `DEC-033` |
| Individual health data; schools seeing individual users | Rejected | `DEC-011` |
| Claiming to be an official city portal | Rejected (until a mandate exists) | `DEC-003` |
| Languages other than English | Out of scope | `DEC-012` |

---

## 5. Constraints

| ID | Constraint | Source |
|---|---|---|
| CON-001 | Personal data is processed under Law 91/2025/QH15, Decree 356/2025/NĐ-CP and sanctions Decree 330/2026/NĐ-CP. Health data is sensitive; children aged 7 to under 16 need their own and a parent's consent; an impact assessment is required; hosting abroad needs a cross-border transfer assessment. | `A6` Item 8; `DEC-011` |
| CON-002 | The reference air-quality index is VN_AQI (Decision 1459/QĐ-TCMT). Interim sources are used only within their terms: attribution and no redistribution of archived data (AQICN); non-commercial use (IQAir). | `A6` Items 1–4; `DEC-009` |
| CON-003 | Hanoi has had two-tier local government since 2025-07-01: 126 wards and communes, no districts. Locations use the current units. | `A6`; `D3:L0033` ("Quận/huyện") is outdated |
| CON-004 | The team has no mandate or legal standing: the platform does not claim to be official, and does not certify school information on behalf of an authority. | `D1:L0230–L0241`; `DEC-003` |
| CON-005 | No public official school list with coordinates is available. Google Geocoding is not used with the OpenStreetMap map. | `A6` Items 6, 12; `DEC-006` |
| CON-006 | The interface and content are in English; proper names stay in Vietnamese. | `DEC-012` |
| CON-007 | Health-related content is presented as advice only after review by qualified experts; until then it is labelled as sample or draft. | `D1:L0041`, `D1:L0213–L0218` |
| CON-008 | Platform guidance must not contradict Hanoi's school directives on air pollution: CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (Dec 2025) — limit outdoor activities at VN_AQI ≥ 151, suspend or adjust at ≥ 301. | `A6` Item 9 |

## 6. Assumptions and dependencies

| ID | Assumption | If false |
|---|---|---|
| ASM-001 | UNDP Vietnam is willing to review the demonstrator and discuss a partnership. | No pilot path; the demonstrator remains a prototype. |
| ASM-002 | An official VN_AQI feed can be obtained through a partner. | The interim, labelled source stays. |
| ASM-003 | The official school list with coordinates can be obtained through a partner. | The map shows participating schools only. |
| ASM-004 | Qualified experts can review handbook and health content before a pilot. | Health content stays labelled as unreviewed; M6 advice cannot go live. |
| ASM-005 | People are available for the editor, moderator and operator roles during a pilot (`D1:L0186–L0197`). | Submissions and feedback cannot be reviewed; M4 and M5 cannot run. |
| ASM-006 | Volunteer schools will take part in a pilot. | No real data for M2 and M5. |

## 7. Risks

| # | Risk | Impact | Mitigation |
|---|---|---|---|
| 1 | Most end users read Vietnamese; the interface is English only (`DEC-012`). | Low adoption by pupils, parents and staff in a pilot. | Revisit with a new decision before a pilot. |
| 2 | Scope M1–M7 is large, and M6 and M7 are not fully defined (`DEC-004`). | Delays; inconsistent features. | Priorities inside the release (MoSCoW) set in the requirements register; M7 mechanism decided early. |
| 3 | No official data access (air quality, school list). | Demonstrator relies on interim and sample data. | Clear labelling; data requests through the partner. |
| 4 | Health advice without expert review. | Wrong or harmful advice; loss of trust. | CON-007; labelled sample content only. |
| 5 | Partnership and resources not confirmed (`D4:L0100–L0101`). | No pilot. | Demonstrator designed to convince (BR-008). |
| 6 | Public school status, the public completion score (`DEC-033`), marker colours by score (`DEC-035`) and a score filter (`DEC-037`) perceived as a ranking. | Schools refuse to take part. | Factual statuses, no grades (`DEC-008`); the score is a plain share of verified groups; schools are never sorted or ranked by score (`DEC-039`); schools with no verified group are shown as "No verified group yet", not as a low score. |
| 7 | Personal-data obligations when real users join, especially children. | Legal sanctions (CON-001). | Data minimisation (`DEC-011`); accounts from 16 years only (`DEC-013`). |
| 8 | Most pupils (under 16) cannot have an account (`DEC-013`). | Pupils get no personal dashboard or alerts. | Public modules stay fully usable without an account. |

## 8. Decisions raised by this document

| Issue | Decision |
|---|---|
| ISS-013 — accounts for children | `DEC-013`: accounts from 16 years; younger pupils are visitors. |
| ISS-014 — product name | `DEC-014`: **AirConnect Hanoi**. |

Both are recorded in [`decision-log.md`](decision-log.md).
