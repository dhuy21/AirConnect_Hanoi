# Decision log

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 2.20 | Product owner | 2026-12-07 |

Open issues (`ISS`) and the product decisions (`DEC`) that close them.
Conventions are in [`README.md`](README.md); source references
(`D1:L0078`…) point to [`sources/extracted/`](sources/extracted/).

`(D1 proposal)` marks text that exists only in D1's yellow-highlighted edits.
These are proposals, not agreed requirements (see
[`sources/README.md`](sources/README.md#how-sources-are-weighed)).

"Recommendation" is an AI-assisted suggestion. Only the product owner decides.

---

## Index

| ID | Topic | Round | Status | Closed by |
|---|---|---|---|---|
| [ISS-001](#iss-001--sector-scope) | Sector scope: schools only or cross-sector | 1 — Purpose & scope | Closed | [DEC-001](#dec-001--schools-only) |
| [ISS-002](#iss-002--purpose-of-the-first-release) | Purpose of the first release | 1 — Purpose & scope | Closed | [DEC-002](#dec-002--first-release-is-an-upgradable-demonstrator) |
| [ISS-003](#iss-003--positioning-and-operator) | Positioning and operator ("official portal"?) | 1 — Purpose & scope | Closed | [DEC-003](#dec-003--independent-platform-aiming-for-a-partner-mandate) |
| [ISS-004](#iss-004--modules-in-the-first-release) | Modules in the first release | 1 — Purpose & scope | Closed | [DEC-004](#dec-004--first-release-covers-modules-m1m7) |
| [ISS-005](#iss-005--school-levels-and-ownership-types) | School levels and ownership types | 2 — Schools & criteria | Closed | [DEC-005](#dec-005--primary-to-upper-secondary-schools) |
| [ISS-006](#iss-006--which-schools-appear-on-the-map) | Which schools appear on the map, and from what list | 2 — Schools & criteria | Closed | [DEC-006](#dec-006--participating-schools-first-official-list-later) |
| [ISS-007](#iss-007--solution-groups-criteria) | Solution groups (criteria) | 2 — Schools & criteria | Closed | [DEC-007](#dec-007--six-solution-groups-admin-editable) |
| [ISS-008](#iss-008--public-presentation-of-school-progress) | Public presentation of school progress (rating or not) | 2 — Schools & criteria | Closed | [DEC-008](#dec-008--factual-status-in-public-score-internal-only) |
| [ISS-009](#iss-009--air-quality-data) | Air-quality index, source, granularity, refresh | 3 — Data, accounts, privacy | Closed | [DEC-009](#dec-009--official-vn_aqi-with-a-labelled-interim-source) |
| [ISS-010](#iss-010--account-model) | Account model | 3 — Data, accounts, privacy | Closed | [DEC-010](#dec-010--one-account-per-person-with-granted-roles) |
| [ISS-011](#iss-011--personal-data) | Personal data collected and shown | 3 — Data, accounts, privacy | Closed | [DEC-011](#dec-011--no-individual-health-data) |
| [ISS-012](#iss-012--interface-language) | Interface language | 3 — Data, accounts, privacy | Closed | [DEC-012](#dec-012--english-only-interface) |
| [ISS-013](#iss-013--accounts-for-children) | Accounts for children: allowed, from what age | Raised by Vision & Scope | Closed | [DEC-013](#dec-013--accounts-from-16-years) |
| [ISS-014](#iss-014--product-name) | Product name | Raised by Vision & Scope | Closed | [DEC-014](#dec-014--product-name-airconnect-hanoi) |

These twelve are the **strategic** issues: Vision & Scope cannot be written
without them. Detailed conflicts (page numbering, approval workflow, reaction
semantics, notification triggers…) are logged later, module by module.

---

## Issues

### ISS-001 — Sector scope

**Question.** Is the platform for schools only, or for all facility types
(schools, shopping malls, public buildings)?

**Blocks.** Users, data model, map, every feature definition.

**What the sources say.**
- D4 (earliest vision): connects facility managers across "schools, shopping
  malls, and public spaces" (`D4:L0003`); five user segments incl. commercial
  and public facilities (`D4:L0005–L0009`).
- D1/D2/D3 (all later documents): a school-community platform
  (`D1:L0002`, `D1:L0016`; `D2:L0010`; `D3:L0011`).
- The v0 prototype mixes both ("AirConnect Hanoi" home, "SchoolAirConnect"
  sub-pages) — UI reference only.

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Schools only | Matches every later document. Simplest model. |
| B | Schools now, generic "facility" model to extend later | Extra abstraction cost now for a future that is not planned. |
| C | Cross-sector from the start | Contradicts D1–D3; needs new users, content and partners. |

**Recommendation.** A. Record cross-sector as `Deferred`.

**Status.** Closed by DEC-001.

---

### ISS-002 — Purpose of the first release

**Question.** What is the first release for?

**Blocks.** Required level of data quality, legal compliance, security,
content and operations staffing; timeline.

**What the sources say.**
- D1 is a proposal seeking UNDP support; scope is a pilot in Hanoi
  (`D1:L0006`), UNDP to help design the pilot phase (`D1:L0292–L0294`).
- Home AQI and health infographic "not yet published" for lack of official
  data and expert advice (`D1:L0041`).
- Resource allocation awaits confirmation; phasing is an open question
  (`D4:L0093`, `D4:L0100–L0101`).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Demonstrator for the UNDP proposal (sample data, no real users) | Fast; no personal-data obligations; cannot prove real use. |
| B | Pilot with a small group of real, volunteer schools | Real accounts and data → personal-data law, moderation and support staff needed (`A6` Item 8). |
| C | Public city-wide launch | Requires the official school list, data agreements and legal standing the team does not have (`D1:L0237–L0241`). |

**Recommendation.** A, built so that it can become B without rework (real
workflows, real constraints, sample data). Needs the owner's knowledge of the
UNDP timeline.

**Status.** Closed by DEC-002.

---

### ISS-003 — Positioning and operator

**Question.** How does the platform present itself, and who operates it?

**Blocks.** Wording on every page, legal pages, admin roles, partner
dependencies.

**What the sources say.**
- Objective 4: "become Hanoi's official portal" for pollution reports around
  schools (`D1:L0023`).
- The same document says the team cannot work officially with the
  Departments or validate school information (`D1:L0237–L0241`) and lacks
  legal standing (`D1:L0230–L0234`).
- An operations board (Ban Điều hành) moderates feedback and contacts
  authorities (`D1:L0101`).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Independent community platform run by the project team; no "official" claim | Honest and legally safe; trust built through partners. |
| B | A, aiming to operate under a partner's mandate (e.g. UNDP) once agreed | Same as A now; wording changes only after a formal agreement. |
| C | Present it as Hanoi's official portal | Misleading without a mandate; legal and reputational risk. |

**Recommendation.** B.

**Status.** Closed by DEC-003.

---

### ISS-004 — Modules in the first release

**Question.** Which modules are in the first release, and which are later?

**Blocks.** Scope section of Vision & Scope; everything after.

**Candidate modules (from the sources).**
| # | Module | Sources | Notes |
|---|---|---|---|
| M1 | Public home: today's air quality + health awareness | `D1:L0026` (D1 proposal), `D1:L0043`, `D1:L0041` | Depends on ISS-009. |
| M2 | School map with solution-group progress (Page 2) | `D1:L0064` "heart of the website", `D4:L0023`, `D4:L0039` | Core. |
| M3 | Handbook / knowledge base (Page 3) | `D1:L0032`, `D4:L0019`, `D4:L0039` | Core per D4. |
| M4 | Public feedback board with reactions (Page 4) | `D1:L0033`, `D1:L0101` | Needs moderators. |
| M5 | School progress submission + admin review | `D1:L0080`, `D3:L0045–L0055` | M2 cannot work without it. |
| M6 | Personal dashboard: daily recommendations and alerts | `D1:L0134–L0137`, `D3:L0095–L0100` | Needs research-team recommendations that do not exist yet (`D2:L0064`). |
| M7 | School-to-school help / contact | `D1:L0089–L0090`, `D3:L0087` | Several conflicting mechanisms. |
| M8 | Forums, marketplace, AI insights | `D4:L0035` and around | Cross-sector vision. |

**Recommendation.** Must: M2 + M5, M3, M1 (with ISS-009 constraints).
Should: M4. Later: M6, M7. Won't: M8.

**Status.** Closed by DEC-004 (product owner chose M1–M7).

---

### ISS-005 — School levels and ownership types

**Question.** Which kinds of school does the platform cover?

**Blocks.** School data model, map filters, school list to obtain.

**What the sources say.**
- Map shows schools "registered with the Hanoi Department of Education and
  Training" — implies all levels (`D1:L0076`).
- Ownership type: public / private / international (`D3:L0034`).
- D4 lists primary → university and vocational (`D4:L0005`).
- Beneficiaries are children and pupils (`D1:L0007`).
- About 2,954 preschool + general schools in Hanoi for 2025–26
  (`A6` Item 6, medium confidence).
- Existing seed data: 92 upper-secondary schools only.

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Preschool + primary + lower + upper secondary (all children) | Matches "children" focus; largest list. |
| B | Primary → upper secondary only | Excludes the most vulnerable age group. |
| C | Upper secondary only (as seed data) | Smallest; contradicts `D1:L0076`. |
| D | A + universities / vocational | Beyond "children"; from the superseded D4. |

Ownership type (public / private / international) is recorded in every option.

**Recommendation.** A as the model; how many schools are actually loaded is
ISS-006.

**Status.** Closed by DEC-005 (product owner chose B).

---

### ISS-006 — Which schools appear on the map

**Question.** Does the map show every school, or only participating ones —
and where does the school list (with coordinates) come from?

**Blocks.** Base map, onboarding, data partnerships.

**What the sources say.**
- All schools registered with the Department (`D1:L0076`, `D2:L0010`).
- The team cannot obtain the official list (`D1:L0209`, `D1:L0240`).
- Data source left as an open question: Department website, crawling,
  Google Geocoding (`D3:L0028–L0041`).
- No public school list with coordinates was found; Google Geocoding terms
  conflict with an OpenStreetMap map (`A6` Items 6 and 12).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Pre-load every school from an official list | Complete map; blocked until the list is obtained. |
| B | Only schools that join the platform | Works now; map looks sparse. |
| C | B now, import the official list when a partner provides it | Starts now, grows to A. |

**Recommendation.** C. Coordinates: official data or the school pins itself
(details later).

**Status.** Closed by DEC-006.

---

### ISS-007 — Solution groups (criteria)

**Question.** Which solution groups does a school report progress on?

**Blocks.** Submission form, map filters, review workflow.

**What the sources say.**
- Six groups, editable after consultation (`D1:L0068–L0074`):
  response scenario, adapted facilities, air-quality monitoring, periodic
  respiratory check-ups, mask guidance, ENT-hygiene guidance.
- Same six plus a mandatory "school status" item (`D2:L0014–L0020`,
  `D2:L0023`); same six as data tables (`D3:L0045–L0051`, highlighted =
  priority).
- Detail exists for groups 1–4 only: group 5 is cut off (`D2:L0060`),
  group 6 and "school status" are empty (`D2:L0019`, `D2:L0062`).
- Existing code: 5 groups on the map, 4 in the submission form.
- Group 1 can be anchored to Hanoi directives CV 6356/UBND-NNMT and
  CV 5095/SGDĐT (Dec 2025) (`A6` Item 9).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | The six groups, as an admin-editable list | Matches all sources and `D1:L0068`. |
| B | The six groups, fixed in code | Simpler; contradicts `D1:L0068`. |
| C | Fewer groups for the first release | Diverges from every source. |

The questions inside each group, and the "school status" profile, are
detailed issues for later.

**Recommendation.** A.

**Status.** Closed by DEC-007.

---

### ISS-008 — Public presentation of school progress

**Question.** What does the public see about a school's progress on each
group?

**Blocks.** Map markers, filters, school page, review workflow.

**What the sources say.**
- Four levels "bad, moyen, good, excellent" per group (`D1:L0078`).
- But: updates are "not to assess or rank schools" (`D1:L0160`).
- Binary done / not yet, default "not yet" (`D2:L0014–L0026`);
  "implemented / not implemented or not updated" (`D1:L0083–L0084`).
- Workflow states not_submitted → pending → approved / rejected
  (`D3:L0045–L0055`); completion score 0–100 % and marker colours
  (`D3:L0065–L0066`, highlighted = priority).
- Only approved information is public (`D1:L0031`, `D1:L0080`).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Factual status per group: *implemented (verified)* / *not yet* / *not reported*; no grades, no score shown | Consistent with "not ranking"; least sensitive. |
| B | A + public completion share (e.g. "4 of 6 groups") | Easy to compare schools, close to a ranking. |
| C | Four quality levels bad → excellent | Public grading of schools; contradicts `D1:L0160`. |
| D | A in public; completion score kept for admins and analytics | Keeps D3's score without public ranking. |

**Recommendation.** D.

**Status.** Closed by DEC-008.

---

### ISS-009 — Air-quality data

**Question.** Which air-quality index is shown, from which source, at what
granularity and refresh rate?

**Blocks.** Home, dashboard, alerts, integrations, partner requests.

**What the sources say.**
- IQAir primary, AQICN backup, refresh 10–15 min (`D3:L0014–L0017`); combine
  several sources statistically (`D3:L0018`, red "attention"); store history
  for charts and forecasts (`D3:L0027`).
- Real-time (`D1:L0019`, D1 proposal); daily (`D1:L0043`); hourly at the
  linked school (`D1:L0135`).
- Not yet published for lack of official data (`D1:L0041`).
- Fact-check (`A6` Items 1–5): Vietnam's official index is VN_AQI;
  IQAir/AQICN use US EPA AQI; averaging different indices is unsound; IQAir
  free tier is city-level and non-commercial; AQICN requires attribution and
  forbids redistributing archives; moitruongthudo.vn (official, hourly
  VN_AQI) has no public API; per-school values are not feasible with ~2–5
  reference stations.

**Options.**
| | Option | Consequence |
|---|---|---|
| A | VN_AQI from the official source, nearest station + distance, hourly; until a data agreement exists, an interim source clearly labelled with its own index | Correct and honest; needs a data-sharing request (via partner). |
| B | US AQI from AQICN / IQAir, city or station level | Available now; differs from the official Vietnamese index. |
| C | As D3: IQAir + AQICN statistically combined, every 10–15 min | Methodologically unsound (`A6` Item 4); terms risk. |

In every option: no per-school value is claimed; forecasting is later.

**Recommendation.** A.

**Status.** Closed by DEC-009.

---

### ISS-010 — Account model

**Question.** What account types exist?

**Blocks.** Authentication, permissions matrix, onboarding.

**What the sources say.**
- "Student" account is in fact for everyone (pupils, staff, parents)
  (`D1:L0127`).
- One School account per school, issued, not self-created (`D1:L0128`); the
  person in charge gets both a School and a Student account (`D1:L0129`)
  and may use the same email and password on both portals (`D1:L0141`).
- Roles student / school / admin (`D3:L0007–L0009`); several human boards
  approve and moderate (editors, operations, moderators — see `A1` §7).
- Existing code: three separate tables and logins (students, schools,
  admins).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | One personal account per person. Admins can grant a person the role "school representative" for a given school; staff roles (editor, moderator, operator) are also granted | Solves shared credentials and change of person in charge; one login. |
| B | Three account types as in the documents (Student, School, Admin) | Matches the text; keeps its ambiguities. |
| C | B, renaming "Student" to "Member" | Removes the naming confusion only. |

**Recommendation.** A.

**Status.** Closed by DEC-010.

---

### ISS-011 — Personal data

**Question.** What personal and health data does the platform collect, and
who can see it?

**Blocks.** Registration form, school dashboard, legal obligations.

**What the sources say.**
- Users' personal information is never displayed or searchable
  (`D1:L0127`).
- The school dashboard lists all linked students (`D1:L0029`, D1 proposal)
  — contradicts the line above.
- Number of pollution-sensitive pupils (`D3:L0062`); classification of
  pupils' health (`D2:L0056`).
- Existing code: a mandatory health status for every student.
- Law 91/2025 + Decree 356/2025: health data is sensitive; children aged
  7 to under 16 need their own and a parent's consent; impact assessment;
  cross-border rules if hosted abroad; sanctions under Decree 330/2026
  (`A6` Item 8).

**Options.**
| | Option | Consequence |
|---|---|---|
| A | No individual health data. Schools report anonymous aggregate figures only. Schools never see individual users. Minimal user profile | Lowest legal burden; matches `D1:L0127`. |
| B | A, but schools may see a consented list of linked users (names only) | Some engagement value; consent management needed. |
| C | Individual health status per user (as existing code) | Sensitive data about children; heaviest obligations. |

**Recommendation.** A.

**Status.** Closed by DEC-011.

---

### ISS-012 — Interface language

**Question.** In which language(s) is the interface?

**Blocks.** Content production, UI text, Glossary.

**What the sources say.**
- All requirement documents for the school platform are in Vietnamese and
  address Hanoi schools and parents (D1–D3).
- D4 and the existing UI are in English. UNDP is the targeted partner.

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Vietnamese only | Fits users; English-speaking partners cannot review. |
| B | Vietnamese primary, English secondary | Fits users and partner; double content effort. |
| C | English only | Does not fit the users. |

**Recommendation.** B if the first release must be reviewed by UNDP
(see ISS-002); otherwise A.

**Status.** Closed by DEC-012 (product owner chose C, long-term).

---

### ISS-013 — Accounts for children

**Question.** Can children hold a general-user account, and from what age?

**Blocks.** Registration flow, consent handling, M6 personal dashboard.

**What the sources say.**
- General users include pupils (`D1:L0127`); the scope covers primary to
  upper-secondary schools, i.e. pupils aged about 6 to 18 (`DEC-005`).
- Children aged 7 to under 16 need their own and a parent's consent for the
  processing of their personal data (`A6` Item 8; `CON-001`).
- The first release has test accounts only (`DEC-002`), but the rule must be
  designed now.

**Options.**
| | Option | Consequence |
|---|---|---|
| A | Accounts from 16 years; younger pupils use the platform without an account | No child-consent flow; under-16 pupils have no personal dashboard. |
| B | Accounts for under-16 with verified parental consent | Full access for pupils; consent collection and verification needed. |
| C | Accounts for adults only (18+) | Simplest; pupils are visitors only. |

**Recommendation.** A — the public modules do not need an account.

**Status.** Closed by DEC-013.

---

### ISS-014 — Product name

**Question.** Which product name is used?

**Blocks.** All documents and the interface.

**What the sources say.** "AirConnect Hanoi" in the repository, `D3:L0001`
and `D4:L0001`; "Hanoi Airconnect" in the proposal (`D1:L0009`), described
as a provisional name ("tạm gọi là").

**Options.** A "AirConnect Hanoi" · B "Hanoi Airconnect" · C another name.

**Recommendation.** A — already used in code, repository and two sources.

**Status.** Closed by DEC-014.

---

## Decisions

### DEC-001 — Schools only
- **Date:** 2026-11-24
- **Closes:** ISS-001
- **Decision:** The platform serves schools in Hanoi only.
- **Rationale:** Every later source (D1, D2, D3) describes a school-community
  platform; the cross-sector scope comes only from the earliest vision (D4).
- **Consequences:** Shopping malls, public facilities, cross-sector features
  and their user segments (`D4:L0005–L0009`) are `Deferred`. No generic
  "facility" abstraction is built.

### DEC-002 — First release is an upgradable demonstrator
- **Date:** 2026-11-24
- **Closes:** ISS-002
- **Decision:** The first release is a demonstrator supporting the proposal to
  UNDP Vietnam: sample data, no real end users. It is built with real
  workflows and real constraints so it can become a pilot with volunteer
  schools without rework.
- **Rationale:** Funding and resources are not yet confirmed
  (`D4:L0100–L0101`); official data and expert review are missing
  (`D1:L0041`).
- **Consequences:** Sample data must be clearly marked as sample. Legal and
  privacy rules are designed in now (see ISS-011) even though no real
  personal data is processed yet. Moving to a pilot is a later decision.
  - *Refined by `DEC-118`: the online demonstrator is readable by everyone; writing is limited to test accounts.*

### DEC-003 — Independent platform aiming for a partner mandate
- **Date:** 2026-11-24
- **Closes:** ISS-003
- **Decision:** The platform presents itself as an independent community
  platform run by the project team. It does not claim to be an official
  portal. Wording changes only after a formal agreement with a partner
  (e.g. UNDP Vietnam or a public authority).
- **Rationale:** The team has no mandate or legal standing
  (`D1:L0230–L0234`, `D1:L0237–L0241`).
- **Consequences:** Objective "become Hanoi's official portal" (`D1:L0023`)
  is reworded as a long-term aim conditional on a partner mandate.

### DEC-004 — First release covers modules M1–M7
- **Date:** 2026-11-24
- **Closes:** ISS-004
- **Decision:** The first release covers M1 public home (air quality +
  health awareness), M2 school map with progress, M3 handbook, M4 public
  feedback board, M5 school submission and admin review, M6 personal
  dashboard with daily recommendations and alerts, M7 school-to-school help.
  M8 (forums, marketplace, AI insights) is `Won't (this release)`.
- **Rationale:** Product owner's choice: the first release demonstrates the
  full proposal (D1) to the partner.
- **Consequences:**
  - M6 needs research-team recommendations that do not exist yet
    (`D2:L0064`) and health content needing expert review (`D1:L0041`);
    for the demonstrator they must be sample content, clearly marked.
  - M7 has several conflicting mechanisms in the sources
    (`D1:L0089–L0090`, `D3:L0087–L0090`, `D3:L0135`); to be resolved in the
    detailed decisions.
  - This is a larger scope than recommended; module priorities (MoSCoW)
    inside the release are set in the requirements register.

### DEC-005 — Primary to upper-secondary schools
- **Date:** 2026-11-24
- **Closes:** ISS-005
- **Decision:** The platform covers primary (tiểu học), lower-secondary
  (THCS) and upper-secondary (THPT) schools. Every school also records its
  ownership type: public, private or international (`D3:L0034`).
- **Rationale:** Product owner's choice.
- **Consequences:** Preschools (mầm non) are `Deferred`; universities and
  vocational schools (`D4:L0005`) are out of scope. The school level and the
  ownership type are two separate attributes. The existing seed data
  (upper-secondary only) does not cover the agreed scope.

### DEC-006 — Participating schools first, official list later
- **Date:** 2026-11-24
- **Closes:** ISS-006
- **Decision:** The map shows the schools that take part in the platform
  (in the demonstrator: sample schools, marked as sample — *amended by
  `DEC-025`: real schools with public information only*). The official list
  of schools registered with the Hanoi Department of Education and Training
  is imported when a partner provides it.
- **Rationale:** The team cannot obtain the official list (`D1:L0209`,
  `D1:L0240`); no public list with coordinates exists (`A6` Item 6).
- **Consequences:** The target in `D1:L0076` (all registered schools) becomes
  a later milestone that depends on a data partnership. School coordinates
  come from official data or are set by the school; Google Geocoding is not
  used with the OpenStreetMap map (`A6` Item 12). Detailed onboarding is a
  later issue.

### DEC-007 — Six solution groups, admin-editable
- **Date:** 2026-11-24
- **Closes:** ISS-007
- **Decision:** Schools report progress on six solution groups:
  (1) pollution-level response scenario, (2) adapted facilities,
  (3) air-quality monitoring, (4) periodic respiratory check-ups,
  (5) mask-use guidance, (6) ENT-hygiene guidance (`D1:L0068–L0074`).
  Administrators can edit the list.
- **Rationale:** Same six groups in D1, D2 and D3; the list is meant to change
  after expert consultation (`D1:L0068`).
- **Consequences:** The existing code (five groups on the map, four in the
  form) does not match. The questions inside each group are still
  incomplete (groups 5 and 6, `D2:L0060`, `D2:L0019`) and are a later detailed
  issue. Group 1 can be checked against Hanoi directives CV 6356/UBND-NNMT
  and CV 5095/SGDĐT (`A6` Item 9).

### DEC-008 — Factual status in public, score internal only
- **Date:** 2026-11-24
- **Closes:** ISS-008
- **Decision:** For each solution group the public sees only a factual,
  verified status: *implemented (verified)*, *not yet implemented* or
  *not reported*. No grades or rankings are shown. A completion score
  (0–100 %) is computed for administrators and analytics only — *amended by
  `DEC-033`: the completion score is public*.
- **Rationale:** Updates are "not to assess or rank schools" (`D1:L0160`);
  D3 marks the completion score as a priority (`D3:L0065`).
- **Consequences:** The four public levels "bad, moyen, good, excellent"
  (`D1:L0078`) are `Rejected`, and so are the existing map filters built on
  them. Only approved information is published (`D1:L0031`, `D1:L0080`).
  The score formula and the map marker colours (`D3:L0066`) are detailed
  issues for later.

### DEC-009 — Official VN_AQI, with a labelled interim source
- **Date:** 2026-11-24
- **Closes:** ISS-009
- **Decision:** The target index is Vietnam's official VN_AQI
  (Decision 1459/QĐ-TCMT), from the official Hanoi source, shown for the
  nearest monitoring station with its distance, refreshed hourly. Until a
  data-sharing agreement exists, an interim source may be used, always
  labelled with its name and its own index (e.g. "US AQI — AQICN"). Data from
  different sources is never combined into one value. No air-quality value is
  presented as measured at a school. Forecasting is `Deferred`.
- **Rationale:** VN_AQI is the official index; averaging indices on different
  scales is unsound; per-school values are not feasible with the existing
  stations (`A6` Items 1–5).
- **Consequences:** The following are `Rejected`: IQAir as primary source with
  statistical multi-source fusion (`D3:L0014–L0018`), and "hourly level at the
  linked school" in the literal sense (`D1:L0135`). The refresh target
  becomes hourly instead of 10–15 min (`D3:L0017`) or daily (`D1:L0043`).
  A data-sharing request to the Hanoi Department of Agriculture and
  Environment (operator of moitruongthudo.vn) is needed, likely through a
  partner. Interim sources' terms apply: attribution, no redistribution of
  archives (AQICN), non-commercial use (IQAir) (`A6` Items 1–2).

### DEC-010 — One account per person, with granted roles
- **Date:** 2026-11-24
- **Closes:** ISS-010
- **Decision:** Each person has one account. By default it is a general user
  account (replacing the "Student" account of `D1:L0127`, which was meant for
  everyone). An administrator can grant roles on top of it: *school
  representative* for a given school, and staff roles (e.g. editor,
  moderator, operator). A school can have more than one representative over
  time.
- **Rationale:** Removes the duplicated School + Student accounts and shared
  credentials (`D1:L0129`, `D1:L0141`), handles a change of the person in
  charge, and gives the several operating boards their own permissions.
- **Consequences:** The account types of `D3:L0007–L0009` become roles. The
  existing code (three separate tables and three logins) does not match.
  The exact list of staff roles and their permissions belongs to the roles
  and permissions matrix.
  - *Amended by `DEC-166`: team members also hold labelled test accounts, each with its own email address (FR-ACC-007, FR-ACC-032).*

### DEC-011 — No individual health data
- **Date:** 2026-11-24
- **Closes:** ISS-011
- **Decision:** The platform does not collect health data about individuals.
  Schools may report anonymous, aggregate figures only (e.g. how many pupils
  are considered sensitive). Schools never see the list or the details of
  individual users. User profiles hold the minimum needed to use the
  platform.
- **Rationale:** Health data is sensitive personal data and children's data
  needs double consent under Law 91/2025/QH15 and Decree 356/2025/NĐ-CP
  (`A6` Item 8); personal information is never displayed (`D1:L0127`).
- **Consequences:** "School dashboard lists all linked students"
  (`D1:L0029`, D1 proposal) is `Rejected`. The existing mandatory health
  status per student is to be removed. Aggregate figures (`D3:L0062`) and the
  health questions of group 4 (`D2:L0056`) are kept at school level only.
  The exact minimum profile and consent wording are detailed issues for
  later.

### DEC-012 — English-only interface
- **Date:** 2026-11-24
- **Closes:** ISS-012
- **Decision:** The interface and platform content are in English only. This
  applies to the demonstrator and to later releases. Proper names (schools,
  wards and communes, Vietnamese authorities, legal texts) keep their
  Vietnamese names.
- **Rationale:** Product owner's choice.
- **Consequences:**
  - No multi-language support is built.
  - Content drawn from Vietnamese sources (handbook articles, official
    directives, health advice) is published in English.
  - Risk to record in Vision & Scope: most end users (pupils, parents and
    school staff in Hanoi) read Vietnamese, which may limit adoption in a
    pilot. Revisiting this needs a new decision.
  - *Refined by `DEC-074`: text written by users (feedback reports) may be
    in Vietnamese.*

### DEC-013 — Accounts from 16 years
- **Date:** 2026-11-24
- **Closes:** ISS-013
- **Decision:** A person must be at least 16 years old to create an account.
  Younger pupils use the public modules (M1 home, M2 map, M3 handbook,
  submitting feedback in M4) without an account.
- **Rationale:** Avoids processing the personal data of children aged 7 to
  under 16, which needs both the child's and a parent's consent (`CON-001`,
  `A6` Item 8).
- **Consequences:** Registration asks the user to confirm they are 16 or
  older. Pupils under 16 have no personal dashboard (M6), reactions or
  contact requests (M7). No parental-consent flow is built. How the age is
  confirmed is a detailed issue for later.

### DEC-014 — Product name "AirConnect Hanoi"
- **Date:** 2026-11-24
- **Closes:** ISS-014
- **Decision:** The product is named **AirConnect Hanoi** everywhere.
- **Rationale:** Already used in the repository, the code, `D3:L0001` and
  `D4:L0001`; "Hanoi Airconnect" was a provisional name (`D1:L0009`).
- **Consequences:** None for existing code.

### DEC-015 — Default role and four staff roles
- **Date:** 2026-11-24
- **Closes:** — (refines `DEC-010`; confirmed while drafting the glossary)
- **Decision:** The default role of every account is named **general user**.
  There are four staff roles: **editor** (handbook content), **moderator**
  (review of submissions, moderation of feedback), **operator** (follow-up of
  feedback, contact with authorities and schools, matching needs and offers)
  and **administrator** (accounts, roles, schools, list of solution groups).
- **Rationale:** Matches the operating boards described in
  `D1:L0186–L0197`; "Student" was misleading (`D1:L0127`).
- **Consequences:** Used as defined in [`glossary.md`](glossary.md). Detailed
  permissions belong to the roles and permissions matrix.

### DEC-016 — School representatives are invited by an administrator
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `ACC`)
- **Decision:** The *school representative* role is obtained only by
  invitation. An administrator invites a person by email for a given school;
  the person accepts through the invitation (creating an account if they do
  not have one) and then holds the role. People cannot request the role
  themselves.
- **Rationale:** Product owner's choice. Matches the sources: the school-level
  access is issued, not self-created (`D1:L0129`, `D2:L0394`).
- **Consequences:** How the administrator checks that the invited person is
  the school's person in charge is done outside the platform and is
  *to be specified* (`CON-004`). Invitation emails are needed (area `NOTIF`).
  - *Exception by `DEC-115`: test accounts are assigned the role directly within a demonstration session.*

### DEC-017 — One representative per school, one school per representative
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `ACC`)
- **Decision:** A school has at most one school representative at a time,
  and a person is the representative of at most one school.
- **Rationale:** Product owner's choice; follows "one School account per
  school" (`D1:L0128`) while keeping one account per person (`DEC-010`).
- **Consequences:** Changing the representative means removing the role from
  the current person and inviting the new one. Schools run jointly (e.g.
  primary + lower-secondary) need one representative per school.

### DEC-018 — Accounts are activated by email verification
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `ACC`)
- **Decision:** A new account can be used once the person confirms their email
  address through a link. No staff approval is needed.
- **Rationale:** Prevents false or mistyped email addresses without staff
  workload.
- **Consequences:** Staff approval of new accounts (v0 prototype) is
  `Rejected`. A verification email is needed (area `NOTIF`).

### DEC-019 — Age checked from the date of birth, which is not stored
- **Date:** 2026-11-24
- **Closes:** — (refines `DEC-013`)
- **Decision:** At registration the person enters their date of birth; the
  platform refuses registration under 16. The date of birth is used only for
  this check and is not stored: the platform records only that the age
  condition was confirmed, and when.
- **Rationale:** Product owner chose the date of birth over a self-declaration
  checkbox; not storing it keeps personal data to the minimum (`DEC-011`,
  `CON-001`).
- **Consequences:** The age cannot be checked again later from stored data.

### DEC-020 — Minimal profile, one optional linked school
- **Date:** 2026-11-24
- **Closes:** — (refines `DEC-011`)
- **Decision:** An account holds an email address, a password, a display name
  and the age-confirmation record. A general user may link at most one
  school; linking is optional and can be changed at any time. The platform
  does not ask whether the person is a parent, teacher, staff member or
  pupil.
- **Rationale:** Minimum data needed to use the platform (`DEC-011`).
- **Consequences:** The existing code (mandatory school, names, sex, birth
  date, phone, health status per student) does not match. Users without a
  linked school have a personal dashboard without school-specific content
  (area `DASH`).

### DEC-021 — Account deletion and suspension
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `ACC`)
- **Decision:** A user can delete their own account. An administrator can
  suspend or delete an account (e.g. abuse, or a person found to be under
  16). On deletion the personal profile is erased; published feedback
  reports and opinions are kept but anonymised; a school's submissions remain
  with the school.
- **Rationale:** People have the right to have their data deleted
  (`CON-001`); public content and school records stay meaningful.
- **Consequences:** Retention periods and the exact anonymisation rule are
  *to be specified* (area `NFR`).
  - *Extended by `DEC-117`: administrators can reinstate a suspended account.*
  - *Consent records are kept as a minimal record until 1 year after withdrawal or deletion (`DEC-126`).*
  - *Anonymisation rule defined by `DEC-134` (NFR-059).*
  - *Amended by `DEC-159`: ratings, flags, reviews, help-request answers and content versions are kept without a link to the account; pending connection requests, contact messages sent and alert logs are deleted; only a pseudonymous internal identifier remains.*

### DEC-022 — School records: representatives propose, moderators approve
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SCH`)
- **Decision:** An administrator creates school records. The school
  representative can propose changes to their school's basic record (name,
  address, ward/commune, level, ownership type, location, contact); a change
  becomes public only after a moderator approves it. An administrator can
  edit a school record directly.
- **Rationale:** Reconciles "the school account officially updates the
  school's information" (`D1:L0128`) with publication only after review
  (`D1:L0080`, `DEC-008`).
- **Consequences:** Basic-record changes are a review type alongside
  progress submissions (area `SUB`).
  - *Amended by `DEC-165`: one pending proposal per school, reviewed as a whole and withdrawable; an outdated proposal is closed.*

### DEC-023 — A participating school is a school with a representative
- **Date:** 2026-11-24
- **Closes:** — (refines `DEC-006`)
- **Decision:** A school is a *participating school* once a school
  representative has accepted an invitation for it. Only participating
  schools appear on the school map; school records without a representative
  (e.g. from an imported official list) do not. The demonstrator has an
  exception (`DEC-025`).
- **Rationale:** Product owner's choice; the map shows the schools that take
  part (`DEC-006`).
- **Consequences:** Glossary *participating school* refined (v1.1).
  - *Refined by `DEC-134`: a school stays participating while it temporarily has no representative; within a demonstration session a school with a test representative counts as participating.*
  - *Amended by `DEC-158`: the date a school becomes participating is recorded; it stays participating until deactivated.*

### DEC-024 — School situation: six items, mandatory, reviewed, internal
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SCH`)
- **Decision:** The school situation has the six items of `D3:L0057–L0063`:
  number of classrooms with an air purifier; air-quality monitoring method
  (on-site, online, none); indoor exercise facilities; written air-quality
  policy; number of pupils sensitive to air pollution (aggregate figure);
  difficulties and support needs. The school representative must complete
  it before sending the school's first progress submission. Changes are
  reviewed by a moderator. It is visible to staff only and used for the
  completion score and daily recommendations; it is never public. — *Amended
  by `DEC-033`: no longer an input to the completion score.*
- **Rationale:** D3 is the only source defining the school situation
  (`D2:L0062` is empty); it holds sensitive aggregate data (`DEC-011`) and
  must not become a public ranking (`DEC-008`).
- **Consequences:** Value types of each item are *to be specified*. The
  earlier draft showing the school situation at each map point
  (`D2:L0013–L0020`) is `Rejected`.
  - *Amended by `DEC-139` (applied by `DEC-167`): visible to moderators and operators and the school's own representatives; editors and administrators do not see it.*
  - *Amended by `DEC-157`: each change is a school-situation change holding all six items, not part of a submission.*
  - *Amended by `DEC-165`: value types set (number; multiple choice; yes / no; yes / no; number; long text); a rejected change does not unlock submissions.*

### DEC-025 — Demonstrator uses real schools with public information only
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SCH`; amends `DEC-006`)
- **Decision:** The demonstrator shows real Hanoi schools with publicly
  available information only (name, address, ward/commune, level, ownership
  type, location, public school contact). Every solution group is
  *not reported*; no sample progress, school situation or difficulties are
  attached to a real school. In the demonstrator these schools appear on the
  map although they have no representative. To demonstrate the workflows, a
  test school representative is assigned to a real school during a live
  presentation, and the data created is deleted afterwards.
- **Rationale:** Product owner's choice; avoids presenting fictitious
  progress as the situation of a real school (`CON-004`).
- **Consequences:**
  - Replaces "sample schools" in `DEC-006` and in Vision & Scope §4.2
    (amended to v1.1). SC-1 is met by the live demonstration.
  - An administrator needs a way to delete everything created during a
    live demonstration.
  - Public information about real schools must be compiled from public
    sources (area `SCH`).

### DEC-026 — Public school contact: address, general email and phone
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SCH`)
- **Decision:** The public school page shows the school's address and, when
  available, its general email address and phone number. These are the
  school's own contacts, never a named person's.
- **Rationale:** Product owner's choice; sharing a representative's personal
  email stays the school's decision (area `HELP`, `D1:L0128`).
- **Consequences:** The source rule "click the published email of the person
  in charge" (`D1:L0089`) is handled in area `HELP`.

### DEC-027 — A submission states status and notes; detailed questionnaires later
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** For each solution group, a submission states *implemented*
  or *not yet implemented*, with an optional note (advice, lessons learned);
  for a group not yet implemented it may include a difficulty report. The
  detailed per-group questionnaires of the earliest draft
  (`D2:L0027–L0061`) are `Deferred` until experts complete them.
- **Rationale:** The baseline keeps updates "very simple" (`D2:L0413–L0417`);
  the questionnaires are incomplete (group 1 template missing, group 5 cut
  off, group 6 empty).
- **Consequences:** Questionnaires, the group 1 scenario template and the
  questions for groups 5 and 6 are a later item needing expert review
  (`CON-007`).

### DEC-028 — One submission, several groups, each reviewed separately
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** A submission can cover one or more solution groups. A
  moderator reviews each group of a submission separately.
- **Rationale:** Matches "update one item at a time, no need to fill every
  item" (`D2:L0415–L0416`) without forcing one submission per group.
- **Consequences:** A review state is held per group within a submission.
  - *Amended by `DEC-157`: each group of a submission is a group update, at most one per group (`DEC-158`).*

### DEC-029 — Review states and resubmission
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** Review states are *pending*, *approved*, *changes requested*
  and *rejected*. For *changes requested* and *rejected* the moderator writes
  a reason that the school representative sees; the representative can edit
  and resend, which returns the item to *pending*. While a new submission is
  not approved, the group's last verified status stays public.
- **Rationale:** Resolves the two conflicting state lists of D3
  (`D3:L0055`, `D3:L0074`) and gives a state to "request more information"
  (`D3:L0079`).
- **Consequences:** Glossary *review state* list fixed (v1.2).

### DEC-030 — "Not reported" by default; every declaration is reviewed
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`; resolves the conflict
  between the sources' "Chưa" default and `DEC-008`)
- **Decision:** A solution group with no approved submission shows *not
  reported*. Both *implemented* and *not yet implemented* become public only
  after a moderator approves them.
- **Rationale:** Keeps "not done" separate from "not reported" (`DEC-008`).
- **Consequences:** The default "Chưa" (`D2:L0024`, `D2:L0417`) is
  `Rejected`.

### DEC-031 — Difficulty reports: categories and description, staff only
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** For a group not yet implemented, a difficulty report holds one
  or more of six categories (staffing, information, time, facilities,
  permits, finance) and an optional description. Difficulty reports are
  visible to staff only; operators follow them up with the school.
- **Rationale:** The categories exist in every source (`D2:L0429–L0435`,
  `D3:L0085`); the "button" is brought forward from "future"
  (`D2:L0437`). Difficulties are for support, not inspection (`D1:L0172`).
- **Consequences:** Never public, so they create no ranking.
  - *Refined by `DEC-112`: the categories are an initial list managed by administrators. Refined by `DEC-134`: also visible to the school's own representatives.*
  - *Amended by `DEC-139` (applied by `DEC-167`): visible to operators, moderators and own representatives; administrators see counts only.*
  - *Amended by `DEC-165`: a difficulty report stays with operators whatever the review outcome; its follow-up is a dated log of notes.*

### DEC-032 — Group 1 check: internal note against the Hanoi directives
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** When reviewing solution group 1, a moderator may record an
  internal note on whether the school's response scenario is consistent
  with Hanoi directives CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV
  (Dec 2025). The note is not public and is not presented as certification.
- **Rationale:** The "city minimum standard" of `D2:L0031` does not exist;
  the directives are the official reference (`A6` Item 9, `CON-008`); a
  public mark would be a grade (`DEC-008`) and the team cannot certify
  (`CON-004`).
- **Consequences:** —

### DEC-033 — Public completion score (amends DEC-008)
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`; amends `DEC-008`)
- **Decision:** A school's completion score is the share of current solution
  groups whose status is *implemented (verified)*, as a percentage. It is
  shown publicly. Grades such as "bad … excellent" remain rejected.
- **Rationale:** Product owner's choice, confirmed after the conflict with
  `DEC-008` and Vision & Scope v1.1 was pointed out.
- **Consequences:**
  - `DEC-008` ("score internal only") is amended; Vision & Scope v1.2 and
    Glossary v1.2 updated.
  - The school situation is no longer an input to the score; `DEC-024` and
    FR-SCH-019 amended accordingly.
  - Risk 6 of Vision & Scope (school status perceived as a ranking)
    increases.

### DEC-034 — Attachments allowed, public once approved
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `SUB`)
- **Decision:** A school representative may attach documents or images to a
  solution group in a submission. Attachments are published with the
  group's status once the moderator approves it.
- **Rationale:** Product owner's choice; gives evidence and practical
  examples to other schools.
- **Consequences:** Moderators must check attachments for personal data
  (e.g. pupils' faces or names) before approval (`CON-001`). Allowed file
  types, size limits and storage are *to be specified* (area `NFR`).

### DEC-035 — Marker colour shows the completion score
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`; resolves the conflict
  with `D3:L0066`, which derived colours from the staff-only school
  situation)
- **Decision:** The colour of a school's marker on the map reflects its
  completion score.
- **Rationale:** Product owner's choice; makes progress visible at a glance.
- **Consequences:** Increases the ranking risk (Vision & Scope v1.3, risk 6).
  The palette must not be confused with air-quality colours.

### DEC-036 — Completion score shown on school page, popup and list
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** The completion score appears on the school page, in the
  marker popup and on the school's card in the list.
- **Rationale:** Product owner's choice.
- **Consequences:** Exact wording, including for schools with no verified
  group (all real schools in the demonstrator), is a proposed default
  (FR-MAP-020).

### DEC-037 — Map filters
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** Besides solution group × group status, the map can be
  filtered by school level, ownership type, ward/commune and completion
  score range.
- **Rationale:** Product owner's choice.
- **Consequences:** The completion-score filter increases the ranking risk
  (risk 6).

### DEC-038 — Air quality on the school page only
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** The school page shows the nearest monitoring station, its
  distance and its latest hourly value, labelled with source, index and
  time. The school map has no air-quality layer.
- **Rationale:** Per-school values are not feasible (`DEC-009`); keeps school
  markers distinct from air-quality information.
- **Consequences:** The "real-time air-quality overlay" (`D4:L0025`) and
  "filter by air-quality metrics" (`D4:L0026`) are `Rejected`.

### DEC-039 — Lists are never ordered by score
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** The school list is sorted by name (A→Z), or by distance when
  the user has searched a place or used their location. No public view
  sorts or ranks schools by completion score.
- **Rationale:** Mitigation of risk 6 kept by the product owner.
- **Consequences:** No "top schools" view in public.

### DEC-040 — "My school" area for the school representative
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** The school representative has a "My school" area to send
  submissions, track reviews, complete the school situation and propose
  changes to the school record (including the map pin). Their school's
  public page has a shortcut to it.
- **Rationale:** Groups the representative's tasks in one place, combining
  the baseline (submission from the map module, `D2:L0414`) and the D1
  proposal (role dashboard, `D1:L0027`).
- **Consequences:** —

### DEC-041 — "Link this school" from the school page
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** A signed-in general user can set a school as their linked
  school from its page. Their linked school is highlighted on the map for
  them only.
- **Rationale:** Simplest path to the personal dashboard (`DEC-020`).
- **Consequences:** —

### DEC-042 — Coverage notice and demonstrator label
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `MAP`)
- **Decision:** The map states that it shows participating schools only, is
  not a complete list of Hanoi schools, and is run by an independent
  platform. In the demonstrator, each real school is labelled "Public
  information only — this school does not report on the platform".
- **Rationale:** Avoids reading *not reported* as a judgement on a real school
  (`CON-004`, `DEC-003`, `DEC-025`).
- **Consequences:** —
  - *Refined by `DEC-107`: live-demonstration data is visible to test accounts and staff only.*

### DEC-043 — Interim air-quality source: AQICN
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Until an official data agreement exists, the interim source is AQICN (WAQI), used within its terms.
- **Rationale:** It is free and gives station-level data, needed for the nearest station (`DEC-009`); IQAir's free tier is city-level only and non-commercial (`A6` Items 1–2).
- **Consequences:** Attribution to WAQI and the originating agency; no redistribution of archived data (`CON-002`).

### DEC-044 — US AQI shown as is, clearly labelled
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Values from AQICN are shown in US AQI, labelled "US AQI — AQICN", with the US EPA categories and colours. They are never presented as VN_AQI and not converted by the platform.
- **Rationale:** AQICN does not provide the raw concentrations needed to compute VN_AQI correctly (`A6` Item 2); keeps the wording of `DEC-009`.
- **Consequences:** Two category scales exist side by side (VN_AQI for official data, US EPA for interim data).

### DEC-045 — City headline: highest station plus station list
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** The public home headline shows the monitoring station with the highest latest value, named, followed by the list of stations with their latest values.
- **Rationale:** Precautionary for children; avoids a derived city average.
- **Consequences:** Not a combination of sources (`DEC-009`): values come from one source and are shown per station.

### DEC-046 — Air-quality history stored internally; public charts later
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Hourly air-quality history is stored for staff and analytics. Public history charts are `Deferred` until official data is available or AQICN permits it.
- **Rationale:** Data web asks for history and charts (`D3:L0027`); AQICN forbids redistributing archived data (`A6` Item 2).
- **Consequences:** —

### DEC-047 — Health advice per VN_AQI level, labelled draft
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Each VN_AQI pollution level has a short child-focused advice text based on the Ministry of Health advice of Dec 2025 and CV 5095/SGDĐT, citing them, and labelled "Draft — not yet reviewed by experts" until reviewed.
- **Rationale:** Answers "what should children be careful about at this level?" (`D1:L0048`) within `CON-007`.
- **Consequences:** Appears only next to VN_AQI values (see `DEC-051`).

### DEC-048 — Nearest station of any type, with type and distance warning
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** The nearest monitoring station of a school may be of any type (reference, sensor, community); its type and distance are always shown, and a warning is added when it is more than 10 km away.
- **Rationale:** Few reference stations exist (`A6` Items 3, 5); showing type and distance keeps the information honest.
- **Consequences:** —

### DEC-049 — Official data requested through UNDP after the demonstrator
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** The request for official VN_AQI data to the Hanoi Department of Agriculture and Environment is made through UNDP Vietnam after the demonstrator.
- **Rationale:** The team has no mandate (`CON-004`); depends on `ASM-001`, `ASM-002`.
- **Consequences:** Until then the interim source stays (`DEC-043`).

### DEC-050 — WAQI notified before the demonstrator goes online
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Before AQICN data is shown on an online demonstrator, WAQI is notified, and asked about storing history.
- **Rationale:** AQICN terms require prior notification for public non-profit use (`A6` Item 2).
- **Consequences:** A precondition for putting the demonstrator online.

### DEC-051 — Health text for US AQI values uses the US EPA descriptions
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `AQ`)
- **Decision:** Next to a US AQI value, the platform shows the official US EPA health description of its category, citing EPA. The Ministry of Health / CV 5095 advice (`DEC-047`) appears only next to VN_AQI values.
- **Rationale:** The Vietnamese advice is written for VN_AQI bands, which differ from US AQI bands.
- **Consequences:** In the demonstrator (US AQI only) users see the US EPA descriptions.

### DEC-052 — After sign-in: dashboard; the public home stays reachable
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** After signing in, a person lands on their personal dashboard, which links to "My school" and staff tools according to their roles. The public home remains reachable from the navigation.
- **Rationale:** Combines the baseline (dashboard after sign-in, `D1:L0134`) with access to public information for signed-in users.
- **Consequences:** "Home shown only when not signed in" (`D1:L0038`) is replaced; the home is not personalised (`D2:L0297` replaced).

### DEC-053 — Infographic: one block of three points, labelled draft
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** The home has one infographic block covering the three points of `D1:L0051–L0054` (effects on children's breathing, why children are more sensitive, groups needing special care), in text with illustrations, summarised from handbook articles with a "read more" link, citing its sources and labelled "Draft — not yet reviewed by experts" until reviewed.
- **Rationale:** Matches the proposal; the larger set of 5–10 infographics (`D3:L0110`) is not needed for the demonstrator; `CON-007`.
- **Consequences:** Written by an editor.

### DEC-054 — Highlights: automatic, featured feedback chosen by staff
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** Home highlights show automatically up to three solution groups newly *implemented (verified)* in the last 30 days and up to three latest handbook articles (provider content excluded); up to three feedback reports are featured by operators or moderators.
- **Rationale:** Keeps highlights current without staff work, while staff control which public feedback is put forward.
- **Consequences:** In the demonstrator, school highlights are empty except during a live demonstration (`DEC-025`).
  - *Refined by `DEC-117`: featured reports can be removed by those roles; a fourth replaces the oldest.*
  - *Amended by `DEC-134`: in the demonstrator school highlights stay empty, also during a live demonstration (`DEC-107`).*

### DEC-055 — Research and policy summaries in the handbook; no testimonials
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** Research papers and policy summaries (`D3:L0111–L0112`) are handbook articles, not home sections. There are no testimonials in the first release.
- **Rationale:** The handbook is the place for structured knowledge (`D1:L0092`); there are no real users to quote yet (`DEC-002`).
- **Consequences:** —

### DEC-056 — Home content edited with the platform's own tools
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** Editors edit the home text blocks (about, infographic) with the same tools as handbook articles; no external CMS is used.
- **Rationale:** Avoids running a second system (`D3:L0114`, `A6` Item 11).
- **Consequences:** Editing tools → areas `HBK`, `ADM`.
  - *Amended by `DEC-113`: the about block is edited by administrators only.*

### DEC-057 — Pollution banner from the fourth level
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** When the headline station is at the fourth level of its index or worse (VN_AQI "Xấu" ≥ 151; US AQI "Unhealthy" ≥ 151), the home shows a prominent banner with the health text of that index. No banner on out-of-date data.
- **Rationale:** Aligns with the Hanoi directives' first action threshold (`CON-008`).
- **Consequences:** —

### DEC-058 — About block with a cautious statement of origin
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** The home has a short about block: an independent platform developed by a student team, which grew out of research on air pollution with UNDP Vietnam and UN Volunteers in 2025 — stated as a fact, without claiming a partnership — and the line "Demonstrator — some content is sample or draft".
- **Rationale:** `DEC-003`; the research origin is stated in `D1:L0009` but could not be publicly verified (`A6`).
- **Consequences:** Wording changes only after a formal partner agreement.
  - *Amended by `DEC-178`: the about block names no partner organisation (FR-HOME-007); this replaces the consequence "wording changes only after a formal partner agreement".*

### DEC-059 — Calls to action: join, and a contact for schools
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HOME`)
- **Decision:** The home offers "Join" (general-user registration, stating 16 or older) and "Your school wants to take part?", leading to a contact form handled by staff, who invite a representative.
- **Rationale:** Schools join by invitation only (`DEC-016`); people under 16 cannot register (`DEC-013`).
- **Consequences:** Contact form → area `FBK`.

### DEC-060 — Handbook authors: editors and school representatives
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** Editors write and publish handbook articles. A school representative can submit an article from "My school" for an editor to review. Solution providers, experts and the research team send material outside the platform; an editor publishes it, crediting the source. No new role is created.
- **Rationale:** Covers the three content origins of `D1:L0093–L0096` within the roles of `DEC-015`.
- **Consequences:** —

### DEC-061 — Success stories on the school page, listed in the handbook
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** A school representative submits a success story from "My school"; a moderator reviews it through the submission workflow. Approved success stories appear on the school page and in a "Success stories" list in the handbook. They have no comments.
- **Rationale:** Product owner's choice; reuses the review workflow (`DEC-029`); the no-comment rule of the baseline (`D1:L0098`) is kept.
- **Consequences:** The like-and-comment model of `D3:L0106` is `Rejected`.
  - *Amended by `DEC-164`: title up to 120 characters, text up to 5,000, up to 5 images and 2 video links. Amended by `DEC-165`: hidden while its group is retired or no longer verified.*

### DEC-062 — Handbook articles are rated with 1–5 stars
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** Signed-in users can rate handbook articles from 1 to 5 stars.
- **Rationale:** Product owner's choice.
- **Consequences:** Rating details and whether success stories can be rated are proposed defaults (FR-HBK-020, FR-HBK-021).

### DEC-063 — Article types of the first release
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** The first release has implementation guides, research summaries, policy summaries, FAQs and checklists, plus the success-stories list. Response-scenario templates and funding opportunities are `Deferred`.
- **Rationale:** Templates need expert design (`DEC-027`); funding information must be kept current.
- **Consequences:** —

### DEC-064 — Provider content deferred
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** The separate, moderated section for solution-provider content, with its warning (`D1:L0095`), is not in the first release.
- **Rationale:** Product owner's choice.
- **Consequences:** Its rules are kept for when it is built.

### DEC-065 — Demonstrator labels: real content draft, fictitious content sample
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** In the demonstrator, summaries of real sources (e.g. CV 5095, Ministry of Health advice, WHO research) are published labelled "Draft — not yet reviewed by experts"; fictitious examples are labelled "Sample". Success stories exist only during a live demonstration and are deleted afterwards.
- **Rationale:** `SC-2`, `CON-007`, `DEC-025`.
- **Consequences:** —

### DEC-066 — Handbook review workflow
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `HBK`)
- **Decision:** Articles submitted by a school representative are reviewed by an editor with the states *pending*, *approved*, *changes requested* and *rejected* (as `DEC-029`). Articles written by an editor are saved as drafts and published by that editor without a second review.
- **Rationale:** Simple for a small editorial team.
- **Consequences:** —
  - *Amended by `DEC-162`: an editor's approval publishes the article; editing a published article keeps it published and adds a version.*

### DEC-067 — Visitors may leave an optional email
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** A visitor submitting a feedback report may leave an email address so that operators can reply privately; it is optional, visible to operators only, and deleted when the report is closed. The form advises people under 16 to ask a parent or teacher to submit, or to leave no contact. Visitors without an email follow their report through its public progress summary.
- **Rationale:** The proposal requires a reply to the submitter (`D1:L0121`); visitors may be under 16 (`DEC-013`, `CON-001`).
- **Consequences:** The existing form's mandatory name and email are `Rejected`.

### DEC-068 — Two public report categories and a private contact form
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** The public feedback board accepts two categories: (1) pollution causes around a school (construction site, traffic, waste burning, industry, other) and (2) difficulties in implementing a solution. Problems with the website, requests from schools wishing to take part (`DEC-059`) and general questions go through a separate private contact form handled by staff.
- **Rationale:** Keeps the public board on its purpose (`D1:L0023`); website issues need no public visibility (`D1:L0033`, D1 proposal).
- **Consequences:** —
  - *Amended by `DEC-163`: contact messages have a type, including "request about my data".*

### DEC-069 — Moderation before publication; published reports labelled unverified
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** A moderator checks each report before publication against the community standards: no personal data, no insults, no naming of individuals, no advertising, on topic, not a duplicate. A published report is labelled "Unverified report" until operators have checked the facts.
- **Rationale:** "Accepted if it does not break community standards" (`D1:L0101`); the team cannot certify facts (`CON-004`).
- **Consequences:** Report states: *pending*, *published*, *rejected*.
  - *Amended by `DEC-163`: moderation states are pending, published, rejected and unpublished (`DEC-147`); an unpublished report is closed.*

### DEC-070 — Opinion options: Support, Need, Innovate, "I have seen this too"
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** The fourth opinion "Verify" (`D1:L0111`) becomes "I have seen this too".
- **Rationale:** Anyone could press "Verify", which made it look like an official check and clashed with *verified* (approved in review).
- **Consequences:** Glossary v1.3.

### DEC-071 — One opinion per user, public counts
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** A signed-in user gives at most one opinion per report and can change or remove it. The count of each opinion is public. Only operators see who chose *Need* or *Support*, to connect them.
- **Rationale:** Opinions raise the weight of an issue (`D1:L0113`) without exposing users (FR-ACC-011).
- **Consequences:** —

### DEC-072 — Operators connect Need and Support users with consent
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** Operators contact users who chose *Need* and *Support*; contact details are exchanged only when both agree; connections are recorded.
- **Rationale:** `D1:L0115`; personal data shared only with consent (`CON-001`).
- **Consequences:** —

### DEC-073 — Report follow-up: public statuses, summaries, 7-day target
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** Each published report has a public status — *received*, *forwarded*, *in progress*, *resolved*, *cannot be resolved now* — and an operator-written progress summary naming the unit it was forwarded to and the expected timing. Private replies go by email (visitors who left one) or to "My reports" (signed-in users). The target for a first reply is 7 days.
- **Rationale:** `D1:L0121–L0124`.
- **Consequences:** —
  - *Refined by `DEC-114`: *resolved* and *cannot be resolved now* close a report.*
  - *Amended by `DEC-163`: the first reply is the first private reply or the first public progress summary or status change; the status "received" is set at publication.*

### DEC-074 — User-written content may be Vietnamese
- **Date:** 2026-11-24
- **Closes:** — (requirements register, area `FBK`)
- **Decision:** Feedback reports may be written in Vietnamese or English and are shown as written; operators write progress summaries in English. The interface stays English only.
- **Rationale:** Most submitters in Hanoi write Vietnamese (Vision & Scope risk 1).
- **Consequences:** Refines `DEC-012`: it governs the interface and platform content, not text written by users.

### DEC-075 — Dashboard without a linked school
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** A signed-in user without a linked school sees the city headline station (FR-AQ-019) with its health text and the general response scenario for its level, and an invitation to link a school from the map. They receive no alerts.
- **Rationale:** Useful from the first sign-in; alerts need a nearby station (`DEC-048`).
- **Consequences:** —

### DEC-076 — Linked school summary on the dashboard
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** With a linked school, the dashboard shows the school's name (linking to its page), its solution-group statuses and its completion score — verified public information only.
- **Rationale:** Keeps the user informed without repeating the school page.
- **Consequences:** —

### DEC-077 — Response scenarios: general, plus the school's own when available
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** The dashboard shows the general response scenario for the current pollution level, written by editors from CV 5095/SGDĐT and the Ministry of Health advice and labelled draft; if the linked school has solution group 1 *implemented (verified)*, it also links to the school's published scenario.
- **Rationale:** `D1:L0137`; no school has a verified scenario in the demonstrator (`DEC-025`).
- **Consequences:** —

### DEC-078 — Scenarios for US AQI values chosen by level position
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** For a US AQI value, the scenario and recommendation of the level in the same position (1 to 6) are used, with the note "Based on the US AQI level; Hanoi's thresholds apply to VN_AQI".
- **Rationale:** Both indices use the same index breakpoints (0–50 … 301–500) though computed differently; the demonstrator has US AQI only (`DEC-044`).
- **Consequences:** Complements `DEC-051` (health text).

### DEC-079 — Daily recommendation: rule-based, school situation used internally
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** The daily recommendation is a short text selected by rules from the current pollution level and, when the linked school has one, its school situation, without ever revealing a school-situation item. It is computed at 06:00 Hanoi time and updated when the level changes. In the demonstrator the content is sample, labelled.
- **Rationale:** Follows `D3:L0095` within `DEC-011` and `DEC-024` (school situation staff-only).
- **Consequences:** Forecast input (`D3:L0098`) stays `Deferred`.
  - *Amended by `DEC-134`: computed on display from the current level, with no 06:00 job (`DEC-126`).*

### DEC-080 — Alerts: dashboard banner and optional email
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** When the nearest station of a user's linked school reaches the fourth level (≥ 151) or the sixth level (≥ 301) of its index, the dashboard shows a banner and, if the user has opted in, an email is sent. Checked at each hourly update between 06:00 and 18:00 Hanoi time; one alert per crossing; none on out-of-date data; applies to US AQI values too.
- **Rationale:** `D3:L0100`; thresholds of `CON-008`.
- **Consequences:** Email sending → area `NOTIF`.
  - *Refined by `DEC-099`: at most one alert email per threshold per day; no "back to normal" email.*
  - *Amended by `DEC-134`: the banner follows the current level at any hour; only emails are limited to 06:00–18:00.*
  - *Amended by `DEC-157`: an alert also appears as an item in the notification list.*

### DEC-081 — No placeholder blocks on the dashboard
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** The existing "My Contributions", "Trending Topics", "Recommended for You" and "My Bookmarks" blocks are dropped.
- **Rationale:** No source asks for them; the daily recommendation covers "recommended".
- **Consequences:** —

### DEC-082 — Notification list on the dashboard
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `DASH`)
- **Decision:** The dashboard has a list of notifications with read/unread state: alerts, replies to "My reports", operators' connection requests, help-request outcomes and, for school representatives, review outcomes.
- **Rationale:** `D1:L0028` (D1 proposal: "follow notifications").
- **Consequences:** Delivery rules → area `NOTIF`.
  - *Extended by `DEC-091`: every notified event appears in the list, including new help requests and staff items.*

### DEC-083 — School-to-school help: help requests and help offers
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** M7 combines help requests (a school asks a school that has implemented a solution group; the other school accepts or refuses) and help offers (a school states, on a verified group, what help it can give). There is no automatic matching; operators may suggest contacts.
- **Rationale:** Keeps the baseline contact-request flow (`D1:L0089–L0091`, `D1:L0133`) and the offers of `D2:L0026` and `D3:L0087–L0089` without system matching.
- **Consequences:** Closes the open point on the M7 mechanism (`DEC-004`).

### DEC-084 — Only school representatives send help requests
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** Help requests are sent only by school representatives, on behalf of their school, and are shown as coming from that school.
- **Rationale:** Product owner's choice: M7 is help between schools (`D1:L0031`).
- **Consequences:** General users can no longer request contact details (`D1:L0090` replaced). Vision & Scope v1.4 and Glossary v1.4 updated; FR-ACC-002 and FR-DASH-020 annotated.

### DEC-085 — On acceptance, both representatives' emails are exchanged
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** When a request is accepted, each representative receives the other's account email address; they continue outside the platform.
- **Rationale:** The proposal's consent-based email sharing (`D1:L0128`), made symmetric.
- **Consequences:** The acceptance is the consent; it is recorded.
  - *Amended by `DEC-158`: "My school" shows the current emails of the two accounts, hidden once an account is deleted.*

### DEC-086 — Private escalation to operators after 14 days
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** If a request has no answer after 14 days, the requesting representative can ask the operators privately ("Ask the operators"); an operator reminds the school but cannot force it to help.
- **Rationale:** `D1:L0133` without making the request public on the feedback board.
- **Consequences:** Escalation through the public feedback board is `Rejected`.
  - *Amended by `DEC-164`: the school can still accept or refuse an escalated request; the operator closes the escalation as answered or no response.*

### DEC-087 — A help request targets one verified solution group
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** A help request concerns one solution group of the other school whose status is *implemented (verified)*; the "Ask for help" action appears on that group on the school page.
- **Rationale:** The receiving school knows what the request is about (`D1:L0133`: interesting implemented solution).
- **Consequences:** —

### DEC-088 — Help offers are moderated
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** A help offer is shown on the school page only after a moderator approves it (no advertising, no personal data).
- **Rationale:** Same rule as other public school content (`DEC-030`).
- **Consequences:** —
  - *Refined by `DEC-117`: help offers use the review states of `DEC-029`.*
  - *Amended by `DEC-164`: at most one active offer per school and group, up to 500 characters. Amended by `DEC-165`: hidden while its group is retired or no longer verified.*

### DEC-089 — M7 in the demonstrator: live, then deleted
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `HELP`)
- **Decision:** During a live demonstration, test school representatives are assigned to two real schools; one has a verified group and a help offer, the other sends a request that is accepted. Everything created is deleted afterwards.
- **Rationale:** `DEC-025`; SC-1.
- **Consequences:** —

### DEC-090 — Notification channels: in-app list and email
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** The first release notifies through two channels only: the notification list on the dashboard (`DEC-082`) and email. Web push, Zalo (OA / ZNS), SMS and native mobile-app notifications are `Deferred`; Zalo and SMS need a registered legal entity or partner, a budget and approved templates.
- **Rationale:** `D1:L0025` (D1 proposal: "by email or messages"), `D4:L0091`; external fact-check A6 Item 7 (Zalo OA paid package and ZNS templates, SMS brandname); `DEC-002`.
- **Consequences:** Banners (`DEC-057`, `DEC-080`) are page elements, not channels.

### DEC-091 — Email at once for events that need action; every notified event is in the list
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** Every notified event appears in the recipient's notification list. An event is also emailed at once when the recipient has something to do or to read that concerns them (for example: new help request, *changes requested* or *rejected*, a new item waiting for staff, an operator's reply); other events are in the list only. There is no digest.
- **Rationale:** `D2:L0296` ("automatic per-account notifications"), `D1:L0080` ("admin receives a notification").
- **Consequences:** Extends the list of `DEC-082`: it now also holds new help requests (FR-HELP-015) and staff items. FR-DASH-020 annotated.
  - *Amended by `DEC-166`: account and security events appear in the list only when the recipient has an active account.*

### DEC-092 — Three kinds of email; one-click unsubscribe; consent recorded
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** (1) *Account and security* emails (verification, invitation, password reset, password changed, account deleted) are always sent and have no unsubscribe link. (2) *Workflow* emails are on by default and can be switched off per type in the user's settings. (3) *Alert* emails are sent only to users who opted in (`DEC-080`). Every workflow and alert email has a one-click unsubscribe link that works without signing in. The date, channel and wording of each opt-in and withdrawal are recorded. Switching off an email never removes the item from the notification list.
- **Rationale:** `CON-001`; external fact-check A6 Item 7 (consent).
- **Consequences:** —
  - *Amended by `DEC-166`: workflow emails are switched in four groups (reviews, help, reports, staff), not recorded as consent; only the alert opt-in and its withdrawal are consents.*

### DEC-093 — Staff notifications: all holders of the role, then the assignee
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** A new staff item is notified to every holder of the role that handles it (moderator, editor or operator). Once the item is assigned to one person, later notifications about it go to that person only. Contact-form messages go to administrators.
- **Rationale:** `D1:L0080`, `D1:L0119`; `D1:L0030` (D1 proposal: review "in rotation" — not adopted).
- **Consequences:** A moderator is not notified of items from the school they represent (FR-ACC-019). Rotation and workload → area `ADM`.
  - *Allocation and rotation: `DEC-103` (take / release / reassign, no rotation). Contact-form handling: `DEC-111`.*

### DEC-094 — Short notices with a link
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** Emails state the kind of event and the school or item concerned and link to the platform, where the person signs in to see the details. They do not quote user-written text (report descriptions, help-request notes, reasons). Exception: emails to visitors without an account (`DEC-067`) include the rejection reason or the reply, since they cannot sign in.
- **Rationale:** `DEC-011`; `CON-001`.
- **Consequences:** —

### DEC-095 — Account and role notifications
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** The person concerned is notified (list and email) when a staff role or the representative role is granted or removed and when the account is suspended or reinstated. "Password changed" and "account deleted" are account and security emails, always sent. The inviting administrator is told in the list when an invitation is accepted or expires.
- **Rationale:** New — proposed by Claude.
- **Consequences:** —

### DEC-096 — Emails to visitors who left an address
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** A visitor who left an email address with a report (`DEC-067`) receives: an acknowledgment of receipt, the publication notice or the rejection reason, operators' private replies, and a final message saying the report is closed and the address will be deleted. Status changes are not emailed. Visitor emails come from a no-reply address; to answer, the visitor uses the contact form.
- **Rationale:** `D1:L0121`; `DEC-067`, `DEC-073`.
- **Consequences:** —

### DEC-097 — Help-request lifecycle notices
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** New request → receiving representative (list and email). Outcome → requester (list and email). On acceptance, both representatives receive the other's account email by email, also shown in "My school". Withdrawn → receiving representative (list). After 14 days without answer → the requester is told they can ask the operators, and the receiving representative is reminded (list and email); this is the only automatic reminder. Escalation → operators (list and email); an operator's reminder to the school goes through the list and email. Expired after 30 days → both (list). Pending items passed to a new representative → that representative (list).
- **Rationale:** `D1:L0128`, `D1:L0133`; `DEC-083`–`DEC-086`.
- **Consequences:** —

### DEC-098 — Feedback and staff-work notices
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** A submitter with an account is told in the list when their report is published or featured in the home highlights. The assigned operator, or all operators if the report is not assigned, is reminded on day 5 of the 7-day first-reply target and when it is missed (list and email). A flagged report is notified to moderators (list and email). Users linked to a school that is deactivated are told in the list.
- **Rationale:** `D1:L0101`; `DEC-073`; FR-FBK-022, FR-FBK-030, FR-SCH-011.
- **Consequences:** —

### DEC-099 — Alert emails: no "back to normal"; at most one per threshold per day
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** When the level falls below the threshold the banner disappears and no email is sent. A user receives at most one alert email per threshold (≥ 151, ≥ 301) per day, even if the level falls and rises again. An alert email that cannot be sent before 18:00 Hanoi time is dropped, not sent late.
- **Rationale:** `DEC-080`; New — proposed by Claude.
- **Consequences:** Refines "one alert per crossing" of `DEC-080` for email.

### DEC-100 — Sender identity and sending hours
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** Emails are sent under the name "AirConnect Hanoi" from a no-reply address on the platform's domain; replies go through links to the platform or the contact form. Messages are in English (`DEC-012`). Workflow and account emails are sent at any hour; only alerts are limited to 06:00–18:00 (`DEC-080`).
- **Rationale:** `DEC-003`, `DEC-012`, `DEC-014`.
- **Consequences:** Domain, email provider, the legal entity named as sender and the privacy notice → area `NFR`.

### DEC-101 — Emails in the demonstrator
- **Date:** 2026-11-25
- **Closes:** — (requirements register, area `NOTIF`)
- **Decision:** In the demonstrator and during live demonstrations emails are really sent, but only to addresses controlled by the team (the test accounts). No email is ever sent to a real school, including its public general email, or to any other person. Every demonstrator email is marked "[Demonstrator]".
- **Rationale:** `DEC-025`; Vision & Scope §4.2 (test accounts only).
- **Consequences:** —

### DEC-102 — One staff area with a work queue per role
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Staff work in one "Staff" area with a section for each role the person holds. Each role has a work queue of its items, oldest first, with pending counts and filters (type, school, overdue, "mine"). Notifications link to the item in its queue. After signing in, staff still land on their personal dashboard, which links to the Staff area.
- **Rationale:** `D1:L0027`, `D1:L0030` (D1 proposal: management-board pages); `D3:L0128`; `DEC-052`, `DEC-091`, `DEC-093`.
- **Consequences:** —

### DEC-103 — Work allocation: take, release, reassign; no rotation
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Queues are shared by the holders of a role. Any holder can take an item; a taken item shows who is handling it. A holder of the same role can release or reassign it. When the assignee loses the role, is suspended or deleted, the item returns to the queue. This applies to every kind of staff item. There is no automatic rotation.
- **Rationale:** `D1:L0030` (D1 proposal: review "in rotation" — not adopted); FR-FBK-019.
- **Consequences:** Gives every staff item the assignment presupposed by FR-NOTIF-034.

### DEC-104 — Compact staff analytics page
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Release 1 has an analytics page (Should) for administrators and operators: number of participating schools; share of schools with at least one verified solution group; share with groups 2 and 3 verified (from public statuses, not the internal school situation); verified updates per month; pending items per role; reports handled and time to first reply; articles published; help requests; 7-day average AQI per station. "Top active schools", article views and tracking of user behaviour are not provided. In the demonstrator the figures are labelled "Sample".
- **Rationale:** `D3:L0124–L0131`; Vision & Scope §2.2 (pilot metrics); `DEC-039` (schools are never ranked), `DEC-011`.
- **Consequences:** The pilot metric "articles … read" has no data; Vision & Scope v1.5 updated.
  - *Amended by `DEC-167`: also difficulty reports by category and solution group, help-request acceptances and connections.*

### DEC-105 — Partner reports: aggregate CSV export by administrators
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Administrators can export the analytics figures as CSV, by month and by ward / commune. Cells counting fewer than 5 items are suppressed. Difficulty reports are exported only as counts by difficulty category and solution group, never by school. No contact detail is ever exported. Every export is logged. Written reports to partners are prepared by the team.
- **Rationale:** `D1:L0300–L0307`; FR-FBK-029; `CON-001`; external fact-check A6 Item 8 (suppress small counts).
- **Consequences:** —
  - *Refined by `DEC-129`: no air-quality figures in CSV exports until WAQI answers.*

### DEC-106 — Live demonstration sessions
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** An administrator opens a demonstration session, choosing the real schools and the test accounts. Everything created in the session is tagged with it (submissions, files, success stories, help offers and requests, ratings, opinions, notifications). "End and delete" removes all of it, removes the test representatives' role and returns the schools to *not reported*. Only the log of the session is kept (who opened and closed it, when). An administrator is reminded of a session still open after 24 hours.
- **Rationale:** `DEC-025`, `DEC-089`; FR-SCH-025.
- **Consequences:** —
  - *Amended by `DEC-133`: "End and delete" keeps the session's audit-log entries.*
  - *Amended by `DEC-161`: the tagged items are those of FR-ADM-033 (completed by `DEC-134` and `DEC-161`); one open session at a time; the test accounts' consent records are deleted too.*

### DEC-107 — Live-demonstration data is visible to test accounts and staff only
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** During a session its data is shown only to the test accounts and signed-in staff, labelled "Live demonstration — Sample". Visitors and other users still see the school as before ("Public information only — this school does not report on the platform").
- **Rationale:** `DEC-025`, `DEC-042`; FR-MAP-005, FR-SCH-026.
- **Consequences:** —

### DEC-108 — Partner reviewers
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Partner reviewers receive labelled non-staff test accounts (general user) to explore on their own. The school-representative and staff roles are shown by the team in guided demonstrations, because staff tools act on real data.
- **Rationale:** `DEC-002`; FR-ACC-032 ("to be specified").
- **Consequences:** —

### DEC-109 — Loading real schools for the demonstrator
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** The team prepares a spreadsheet from a template. An administrator uploads it; the system validates it and previews new and duplicate records before import. Administrators can also add and edit single schools. Scope: every primary-to-upper-secondary school of two or three sample wards / communes (about 30–60 schools).
- **Rationale:** `D3:L0037–L0040`; `DEC-025`; FR-SCH-027, FR-SCH-028.
- **Consequences:** —
  - *Wording by `DEC-134`: "selected" wards / communes (they hold real schools, not sample data).*

### DEC-110 — Audit log of staff actions
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Every staff and administrator action that changes data or records a decision is logged with who, what, when and which item: role grants and removals, invitations, suspensions, reinstatements, deletions, school-record and solution-group changes, review decisions, report moderation, labels, featuring, status changes, connections, demonstration sessions, exports. User-written text is not copied into the log. Only administrators can read it; nobody can edit or delete entries.
- **Rationale:** New — proposed by Claude; `CON-001`, `CON-004`.
- **Consequences:** Retention → area `NFR`.

### DEC-111 — Contact-form messages
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Contact-form messages go to the administrators' queue, with states *new*, *answered*, *closed*. An administrator can pass a message to the operators', moderators' or editors' queue. The handler replies in the platform; the reply is emailed from the no-reply address to the address the sender entered. To continue, the sender uses the form again.
- **Rationale:** `D1:L0033`; `DEC-068`, `DEC-093`, `DEC-100`.
- **Consequences:** Clarifies "staff handle them" in FR-FBK-027.
  - *Amended by `DEC-163`: any handler of the current queue may reply several times and close; new may go straight to closed; no reopening; data requests stay with administrators.*

### DEC-112 — Reference lists
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Administrators can add, rename and retire (never delete) difficulty categories, pollution-cause types and the list of units used in "forwarded to". Handbook article types are fixed (`DEC-063`) and there are no tags. The 126 wards / communes are fixed. Monitoring stations come from the data source; administrators can only hide a faulty station.
- **Rationale:** `DEC-031`, `DEC-063`, `DEC-068`, `DEC-048`; `CON-003`.
- **Consequences:** —

### DEC-113 — Guidance texts and expert review
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Editors edit in the platform the health advice per VN_AQI level, the general response scenarios and the daily-recommendation texts; previous versions are kept. Only an administrator can remove the "Draft — not yet reviewed by experts" label, by recording the reviewing expert and the date; any later edit brings the label back. The about block is edited by administrators only (`DEC-058`). In the demonstrator, the rule table that selects recommendations is fixed in code.
- **Rationale:** `D1:L0041`; `CON-007`; `DEC-047`, `DEC-056`, `DEC-058`, `DEC-077`, `DEC-079`.
- **Consequences:** Amends `DEC-056` for the about block.
  - *Amended by `DEC-162`: versions of articles are kept too; the expert's name and qualification are recorded with consent and shown publicly.*
  - *Amended by `DEC-167`: daily-recommendation texts have fixed keys from the coded rules; editors change their wording only.*
  - *Amended by `DEC-176`: the rule table is fixed in code in every mode.*

### DEC-114 — Closing a feedback report
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** *Resolved* and *cannot be resolved now* are closing states, and a rejected report is also closed. On closing, the visitor's final email is sent, the visitor's address is deleted and the closing time is recorded. An operator can reopen a report, but the visitor's address is no longer available.
- **Rationale:** `DEC-067`, `DEC-073`, `DEC-096`; FR-FBK-004, FR-FBK-023.
- **Consequences:** —
  - *Amended by `DEC-147` (applied by `DEC-167`): operators reopen only reports closed as resolved or cannot be resolved now, never rejected ones.*
  - *Amended by `DEC-163`: reopening returns the report to in progress.*

### DEC-115 — Test representatives are assigned directly within a session
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** As the only exception to `DEC-016`, within an open demonstration session an administrator assigns the school-representative role directly to a labelled test account; the role ends when the session closes. Real accounts obtain the role only by invitation.
- **Rationale:** `DEC-016`, `DEC-106`; FR-SCH-025.
- **Consequences:** —

### DEC-116 — Operational status page for administrators
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** Administrators have a status page: last successful air-quality fetch; stations reporting and stations older than 2 hours; state of the 06:00 recommendation job and of the hourly alert check; failed emails (addresses partly masked). Administrators are notified (list and email) when the air-quality feed has failed for more than 3 hours or when email failures are frequent.
- **Rationale:** `D1:L0019` (D1 proposal); `DEC-043`, `DEC-079`, `DEC-080`, `DEC-092`; FR-AQ-020, FR-AQ-021.
- **Consequences:** Technical monitoring (servers, errors) → area `NFR`.
  - *Amended by `DEC-134`: no recommendation job to report.*

### DEC-117 — Consistency corrections from the ADM review
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `ADM`)
- **Decision:** (1) Administrators can reinstate a suspended account. (2) Help offers use the review states of `DEC-029`. (3) Operators' article drafts go to the editors' queue. (4) A featured report can be removed by any holder of the roles that feature it; featuring a fourth report removes the oldest from the home. (5) Vision & Scope v1.5: SC-2 no longer lists schools as sample, provider content shown as deferred, role duties updated. (6) Glossary v1.6: *demonstrator*, *editor*, *moderator*, *operator*, *administrator* and *provider content* updated. (7) Headers of the register and the decision log updated.
- **Rationale:** Inconsistencies found while gathering `ADM` candidates (`sources/register/ADM_candidates.md` §7).
- **Consequences:** Amends `DEC-021`, `DEC-054`, `DEC-088`.


### DEC-118 — Online demonstrator: public reading, writing by test accounts only
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Everyone can read the online demonstrator (home, map, handbook, feedback board with sample reports). Registration, the feedback form and the contact form are built in full and demonstrated with test accounts, but are closed to anyone else, with the notice "Demonstrator — forms are limited to test accounts". The site asks search engines not to index it. Opening it to real users requires a new decision at the pilot.
- **Rationale:** `DEC-002` ("no real end users"); Vision & Scope §4.2 (test accounts only); external fact-check (`sources/register/NFR_candidates.md` §5): Law 91/2025/QH15 and Decree 356/2025 duties when real personal data is processed; Decree 147/2024 licensing of social networks.
- **Consequences:** No impact-assessment or cross-border dossier is filed for the demonstrator; they are prepared with Vietnamese legal advice before the pilot, as is the Decree 147 question. FR-ACC-003, FR-FBK-001 and FR-FBK-027 annotated.

### DEC-119 — Data controller
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** For the demonstrator, the named team members are the data controllers, reachable through one shared contact address (not a personal email). Before a pilot, an organisation (university, NGO, UNDP or a company) must take this role.
- **Rationale:** Law 91/2025/QH15 applies to individuals; no exemption was found for an informal group (fact-check, medium confidence); `DEC-003`.
- **Consequences:** Named in the privacy notice.

### DEC-120 — Domain and hosting
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** The team buys a neutral .org or .com domain it controls, used for the site and for sending email. The platform stays on Railway, in the Singapore region. The privacy notice states that data is stored and processed outside Vietnam. A .vn domain and hosting in Vietnam are reconsidered at the pilot.
- **Rationale:** FR-NOTIF-008; Railway regions and DPA (fact-check).
- **Consequences:** Region recorded in an architecture decision record (ADR).
  - *Amended by `DEC-180`: a provider-neutral managed host in the Singapore region; the provider is chosen in an ADR (NFR-032).*
  - *Applied by `DEC-192`: Railway, Singapore region (ADR 0007).*
  - *Amended by `DEC-195`: hosting moves to Google Cloud Platform; a new ADR supersedes ADR 0007 before phase P1.*
  - *Amended by `DEC-199`: Google Cloud Platform, Singapore (ADR 0010); backups kept up to 7 days.*

### DEC-121 — Legal pages in English only
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** The privacy notice, terms of use and other legal pages are in English only, like the interface (`DEC-012`).
- **Rationale:** `DEC-012`.
- **Consequences:** To revisit if legal advice before the pilot requires Vietnamese.

### DEC-122 — Passwords
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Passwords keep a minimum of 8 characters (FR-ACC-015) and allow at least 64; no composition rules; common and known-breached passwords are refused. Passwords are hashed with Argon2id (19 MiB, t = 2, p = 1); existing hashes are re-hashed at the next sign-in.
- **Rationale:** OWASP Password Storage guidance; NIST SP 800-63B-4 (fact-check). Existing code uses bcrypt cost 10.
- **Consequences:** —

### DEC-123 — No two-factor sign-in in the demonstrator
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** The demonstrator has no two-factor sign-in, including for staff. Two-factor sign-in for staff is decided at the pilot.
- **Rationale:** Writing is limited to test accounts (`DEC-118`).
- **Consequences:** —

### DEC-124 — Sessions with short JWTs and immediate revocation
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Sign-in issues a JWT access token valid 15 minutes and a rotating refresh token, both in HttpOnly, Secure, SameSite cookies, never in browser storage. Refresh lifetime: general users 30 days with "remember me"; staff 12 hours, ending after 2 hours of inactivity. Each account has a token version checked on every request (cached in Redis); changing the password, removing a role, suspending or deleting the account increments it, so all existing tokens are refused at once.
- **Rationale:** Existing code: 7-day token in `localStorage` and a non-HttpOnly cookie, carrying the role.
- **Consequences:** —
  - *Amended by `DEC-180`: where the token version is stored is decided in the session ADR, instead of "cached in Redis".*
  - *Amended by `DEC-191`: no Redis; the token version lives in PostgreSQL (ADR 0004); the session design is decided in ADR 0009.*
  - *Applied by `DEC-193`: ADR 0009 keeps the JWT design; the 30 days are counted from sign-in; without "remember me", the session ends after 24 hours without activity.*

### DEC-125 — Link lifetimes and rate limits
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Verification links last 48 hours, password-reset links 1 hour, invitations 14 days; each link works once and is invalidated when a new one is sent; unsubscribe links do not expire. Limits: 3 verification resends per hour per account; 3 reset requests per hour per address, with a neutral answer; 20 invitations per day per administrator; 5 feedback reports per hour per IP; 3 contact messages per hour per IP. An account is temporarily locked after 10 failed sign-ins, with a notice email. Public forms have a honeypot field; no CAPTCHA unless abuse appears.
- **Rationale:** New — proposed by Claude; NIST SP 800-63B-4 (failed-attempt limits).
- **Consequences:** —
  - *Amended by `DEC-166`: the temporary lock lasts 15 minutes; a password reset lifts it at once.*
  - *Amended by `DEC-160`: unsubscribe tokens are kept and reusable until the account is deleted.*

### DEC-126 — Retention decided now
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Unverified accounts are deleted after 7 days; rejected reports and their photos 30 days after rejection; attachments of rejected or withdrawn submissions 30 days after the decision; notification-list items after 12 months; alert logs after 30 days; email send logs after 30 days; server logs after 30 days. Daily recommendations are computed on display, not stored. Tokens and sessions are purged at use or expiry. Air-quality history follows WAQI's answer (`DEC-050`), 2 years meanwhile. Consent records are kept as a minimal record until 1 year after withdrawal or account deletion. Other periods (published reports, audit log, contact messages, help requests, connections, accounts without sign-in) are decided at the pilot. The privacy notice states that backups keep deleted data up to 89 days.
- **Rationale:** `CON-001`; Railway backup retention (fact-check).
- **Consequences:** Amends FR-NOTIF-015 for consent records.
  - *Amended by `DEC-160`: rejected or withdrawn reviewable items deleted 30 days after the decision; unsubscribe tokens kept until account deletion; masked addresses in send logs; blocked addresses hashed.*
  - *Amended by `DEC-161`: the test accounts' consent records are deleted by "End and delete".*
  - *Refined by `DEC-169`: in the demonstrator, data is deleted on request and when the demonstrator ends; these periods apply once real users are admitted.*
  - *Amended by `DEC-180`, `DEC-181`: backup retention follows the host chosen in the hosting ADR, not the 89 days of the former host.*
  - *Applied by `DEC-192`: backups at the host kept up to 27 days (ADR 0007).*
  - *Amended by `DEC-199`: Google Cloud Platform, Singapore (ADR 0010); backups kept up to 7 days.*

### DEC-127 — Accessibility
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** The target is WCAG 2.2 AA. Required in the demonstrator: colour is never the only means of conveying information (statuses, markers, pollution levels); full keyboard use, with the school list as the alternative to the map; alternative text for images; sufficient contrast. A full audit is done at the pilot.
- **Rationale:** WCAG 2.2 (W3C Recommendation, ISO/IEC 40500:2025); the UN requires WCAG 2.1 AA for its own sites (fact-check).
- **Consequences:** —

### DEC-128 — Devices and performance
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Supported: the last two versions of Chrome, Safari on iOS, Firefox, Edge and Samsung Internet, and the in-app browsers of Zalo and Facebook; minimum width 360 px; mobile first, with the map page keeping its list and filters on phones. Targets: Core Web Vitals "good" on a mid-range phone over 4G; Leaflet loaded on the map page only; API p95 under 500 ms. Performance is measured at the pilot.
- **Rationale:** New — proposed by Claude.
- **Consequences:** —

### DEC-129 — Map tiles and the WAQI notification
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** The demonstrator uses `tile.openstreetmap.org` with the exact URL from the OSM tile policy, a linked attribution and no prefetching, accepting that it may be blocked; another provider or self-hosted tiles are chosen before the pilot. The notification to WAQI (`DEC-050`) describes the project exactly (independent, non-profit student team, not a registered organisation) and asks about storing history and about including AQ averages in CSV exports. Until WAQI answers, CSV exports contain no air-quality figures.
- **Rationale:** OSM tile usage policy; AQICN terms (fact-check); `CON-002`.
- **Consequences:** Refines `DEC-105`.

### DEC-130 — Email delivery
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** A transactional email service with a Singapore or EU region if offered, on a free tier sufficient for under 100 emails a day, sends from the team's domain with SPF, DKIM and DMARC. A hard bounce or spam complaint marks the address invalid and stops sending to it. "Frequent failures" (FR-ADM-049) means 5 failures in one hour or more than 10 % of emails in 24 hours. Every email footer reads "AirConnect Hanoi — independent student project" with a link to the contact form. In the demonstrator, a technical allow-list makes it impossible to send to any address outside the team's list (FR-NOTIF-046).
- **Rationale:** Gmail and Yahoo sender requirements (fact-check); `DEC-092`, `DEC-100`, `DEC-101`.
- **Consequences:** The provider is chosen during development and recorded in an ADR.
  - *Amended by `DEC-166`: bounced addresses of accounts, visitors and contact-form senders go to a blocked-address list, stored as a hash (`DEC-160`); the allow-list is configuration outside the interface.*
  - *Applied by `DEC-192`: Scaleway Transactional Email, Paris region (ADR 0008).*

### DEC-131 — Operations
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Railway Postgres backups are enabled and uploaded files are backed up; one restore is tested. Data loss at most 24 hours; restore within 1 working day. The demonstrator runs best effort but is guaranteed during scheduled partner reviews; maintenance happens outside 06:00–18:00 Hanoi time. Application errors and uptime are monitored. Staging, production and pr-* environments stay separate, and production holds no fictitious seed data. A go-live checklist covers: removal of committed secrets and plain-text seed passwords, removal of the old sensitive fields (health status, birth date, sex, phone), the WAQI notification, the legal pages and the email allow-list.
- **Rationale:** Existing code and Railway configuration; `DEC-011`, `DEC-050`.
- **Consequences:** —
  - *Refined by `DEC-134`: "guaranteed during partner reviews" means a production checklist within 24 hours before, no deployment in those 24 hours, one team member on call.*
  - *Amended by `DEC-180`: backups and the go-live checklist are rewritten provider-neutral; no old fields to remove — the rewrite starts from an empty database (NFR-037, `DEC-181`).*
  - *Amended by `DEC-199`: Google Cloud Platform, Singapore (ADR 0010); backups kept up to 7 days.*

### DEC-132 — Demonstrator banner, footer and legal pages
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** Every page shows a small band "Demonstrator — sample content, forms limited to test accounts". Every page has a footer with the legal pages, the contact form, "Independent platform — not an official portal" and the map and air-quality attributions. Six legal pages, in English: privacy notice, terms of use, community standards, data sources and attribution, about and disclaimer (not medical advice, not official), accessibility statement. There is no cookie banner, since no non-essential cookies are used. The demonstrator label also appears in shared-link previews, CSV exports and emails.
- **Rationale:** `DEC-002`, `DEC-003`, `DEC-042`; `CON-002`, `CON-004`.
- **Consequences:** Extends FR-HOME-007.

### DEC-133 — Consistency corrections from the NFR review
- **Date:** 2026-11-26
- **Closes:** — (requirements register, area `NFR`)
- **Decision:** (1) Vision & Scope SC-4 excepts the email exchange on an accepted help request and Need / Support connections that the users agree to. (2) Glossary: *sample data* excepts the data of a live-demonstration session; *sensitive personal data* includes location data. (3) "End and delete" keeps the audit-log entries of the session, which hold no user-written text. (4) The last sign-in date is account-security data, not tracking of user behaviour. (5) A partly masked email address on the status page does not make a visitor's email visible. (6) The register's scope line for `NFR` is updated. Vision & Scope v1.6 and Glossary v1.7.
- **Rationale:** Inconsistencies found while gathering `NFR` candidates (`sources/register/NFR_candidates.md` §7).
- **Consequences:** Amends `DEC-106`.

### DEC-134 — Consistency corrections from the whole-register review
- **Date:** 2026-11-27
- **Closes:** — (whole-register consistency review)
- **Decision:** (1) Daily recommendations are computed on display; there is no 06:00 job. (2) In the demonstrator, school highlights on the home stay empty, also during a live demonstration. (3) `FR-ACC-009` limits the personal profile; technical and security records are kept as stated in `NFR`. (4) Forms used without signing in accept a submission only with an email address on the team's allow-list. (5) Anonymisation: the author link is removed and shown as "Former user"; text and photos are kept. Analytics figures are computed on display and not stored; demonstration-session logs follow the audit log (retention at the pilot). (6) The alert banner follows the current level at any hour; only alert emails are limited to 06:00–18:00. (7) A school stays participating while it temporarily has no representative; within a demonstration session a school with a test representative counts as participating. (8) `FR-SUB-016`, `FR-HELP-001`, `FR-HELP-002` and `FR-ACC-014` are raised to Must. (9) The zero-score wording is "No verified group yet". (10) The monthly cost ceiling is 20 USD, with an alert at 80 %. (11) Plain language means sentences of at most 25 words, technical terms explained where first used, and each public page read by one person outside the team before a partner review. (12) Before each scheduled partner review: a production checklist within 24 hours, no deployment in those 24 hours, one team member on call during the review. (13) Older rows, Glossary and Vision & Scope are aligned with later decisions (findings C-04 to C-30 of the review). Vision & Scope v1.7 and Glossary v1.8.
- **Rationale:** Whole-register consistency review after all 13 areas were agreed; later decisions take precedence over earlier text.
- **Consequences:** Amends `DEC-021`, `DEC-023`, `DEC-031`, `DEC-054`, `DEC-079`, `DEC-080`, `DEC-109`, `DEC-116`, `DEC-131`. Requirements register and decision log approved as v1.0.

### DEC-135 — Duties are exclusive to the role named
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-01)
- **Decision:** A duty a register row gives to one staff role belongs to that role alone, unless the row names another role.
- **Rationale:** Least privilege; matches the per-role sections of the Staff area (FR-ADM-001).
- **Consequences:** Register intro rule; closes most open cells of the matrix.

### DEC-136 — No implicit administrator powers
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-02)
- **Decision:** Administrators have only the administrator duties. An administrator who needs another staff role grants it to themselves, which is logged.
- **Rationale:** Consistent with the explicit exclusions of FR-FBK-004 and FR-FBK-017; keeps the audit trail meaningful.
- **Consequences:** —

### DEC-137 — Self-actions on roles and accounts
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-03)
- **Decision:** A staff member can give up their own staff role, except the last administrator. The last administrator cannot delete their own account. An administrator can grant staff roles to themselves; every change is logged.
- **Rationale:** Closes the gap between FR-ACC-020 and FR-ACC-029 with the smallest rule.
- **Consequences:** New FR-ACC-033.

### DEC-138 — Conflict of interest extended
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-04)
- **Decision:** An administrator who represents a school does not edit that school's record directly; the change goes to moderator review. Moderators and operators do not handle feedback reports whose related school is the one they represent.
- **Rationale:** Same reason as FR-ADM-005; applied through queue filters.
- **Consequences:** New FR-ADM-052.

### DEC-139 — Staff access to school situation, difficulty reports and notes
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-05, Q-06)
- **Decision:** The school situation is visible to moderators and operators (and the school's own representatives); editors and administrators do not see it. Difficulty reports are visible to operators and moderators (and own representatives); administrators see counts only. Notes of *not yet implemented* groups are visible to moderators and own representatives.
- **Rationale:** Need to know: moderators review, operators support; moderators check user text for personal data.
- **Consequences:** Amends FR-SCH-019, FR-SUB-015, FR-SUB-020, FR-NOTIF-042; Glossary v1.9.

### DEC-140 — Account data visible to administrators only
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-07)
- **Decision:** Only administrators see account data: email, display name, roles, linked school, creation date, last sign-in. Age-confirmation and consent records are opened only to answer a request about the person's data. Other staff see no account data.
- **Rationale:** FR-NOTIF-029 shows operators can work without contact details; `DEC-011`.
- **Consequences:** Amends FR-ACC-011 note, FR-ADM-022.

### DEC-141 — Internal records: writing role, administrators read-only
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-08)
- **Decision:** Review history, reviewer identity, the internal group-1 note, external-check notes, report internal notes and unresolved parts are seen and edited by the role that writes them and read by administrators. The internal group-1 note and external-check notes are never shown to the school. The hourly air-quality history is visible to all staff.
- **Rationale:** Need to know; administrators already see decisions in the audit log.
- **Consequences:** Notes on FR-SUB-018, FR-FBK-025, FR-AQ-022.

### DEC-142 — Identities kept out of the audit log; help-request emails
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-09, Q-10)
- **Decision:** Audit entries never hold visitor emails or Need / Support identities; a connection is logged as operator, report and connection identifier. Only the two representatives see the emails exchanged on a help request; operators see escalated requests without emails; administrators and other staff see counts only.
- **Rationale:** Keeps FR-FBK-017 and FR-NOTIF-040 true without losing the audit trail.
- **Consequences:** Notes on FR-ADM-040, FR-HELP-016.

### DEC-143 — Feedback submitter hidden from staff
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-11)
- **Decision:** The account that submitted a feedback report is hidden from all staff; the system routes reasons and replies. An administrator may see it only to handle an abuse case raised by a moderator, and this is logged.
- **Rationale:** Routing needs no human to know the identity; abuse can still lead to suspension (FR-ACC-030).
- **Consequences:** New FR-FBK-033.

### DEC-144 — Contact-form addresses and data requests
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-12)
- **Decision:** Contact-form handlers reply in the platform and never see the sender's address. Requests about one's own data (NFR-010) are handled by administrators only.
- **Rationale:** Address use is automated; data requests need account access, which only administrators have (`DEC-140`).
- **Consequences:** Notes on FR-ADM-015, NFR-010.

### DEC-145 — Flags by signed-in users
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-13)
- **Decision:** Only signed-in users can flag a published report. The flagger is recorded against duplicate flags but not shown to moderators.
- **Rationale:** Avoids anonymous abuse; keeps FR-ACC-011 for flaggers.
- **Consequences:** Amends FR-FBK-030.

### DEC-146 — Role limits apply inside demonstration sessions
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-14)
- **Decision:** Inside a demonstration session every role keeps its permissions. Only the test accounts chosen for the session see its data. Administrators read the session log.
- **Rationale:** Sessions should demonstrate the real permissions (SC-1).
- **Consequences:** Amends FR-ADM-036.

### DEC-147 — Unpublishing, reopening and editing reports
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-15, Q-16)
- **Decision:** Only moderators unpublish a published report, flagged or not. Operators reopen only reports closed as *resolved* or *cannot be resolved now*, never rejected ones. Nobody edits the text of a report.
- **Rationale:** Publication decisions stay with moderators (FR-FBK-008); consistent with FR-ADM-010.
- **Consequences:** Amends FR-ADM-012; new FR-ADM-053.

### DEC-148 — Analytics page and export
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-17)
- **Decision:** The analytics page is for administrators and operators; the CSV export is for administrators only.
- **Rationale:** As written in FR-ADM-044 and FR-ADM-046 and the Glossary.
- **Consequences:** —

### DEC-149 — Representative stepping down; earlier submitters
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-18)
- **Decision:** A representative asks to step down through the contact form and an administrator removes the role; access ends at once with the role. The current representative sees earlier items as "submitted by the school's representative", without the account.
- **Rationale:** One path for role changes (FR-ACC-026); keeps FR-ACC-011.
- **Consequences:** New FR-ACC-037.
  - *Amended by `DEC-171`: the request is written to the team's contact address given in the privacy notice, or sent through the contact form; a request received by email is entered by an administrator as a contact message (`DEC-181`).*

### DEC-150 — Managing one's own account
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-19)
- **Decision:** Every user can view all the data held about their account and change their display name, password (current password required) and email address (new address verified).
- **Rationale:** Needed for access and correction rights (NFR-010).
- **Consequences:** New FR-ACC-034.

### DEC-151 — Suspended accounts
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-20)
- **Decision:** A suspended account cannot sign in and sees a suspension message. It keeps its roles and published content and may request deletion through the contact form. Reinstatement restores everything.
- **Rationale:** Matches the immediate refusal of tokens (NFR-019) and keeps reinstatement simple.
- **Consequences:** New FR-ACC-035.
  - *Amended by `DEC-171`: deletion is requested by writing to the team's contact address given in the privacy notice, or through the contact form; a request received by email is entered by an administrator as a contact message (`DEC-181`).*

### DEC-152 — Acting on queue items
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-21)
- **Decision:** Acting on an item nobody has taken takes it. An item already taken can be acted on only by its assignee; another holder reassigns it first.
- **Rationale:** Avoids double handling without an extra step.
- **Consequences:** New FR-ADM-051.

### DEC-153 — Test accounts and Sample marking
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-22)
- **Decision:** Administrators create and label the test accounts. Only staff mark items as Sample.
- **Rationale:** Administrators already manage accounts (FR-ADM-021); FR-ADM-038.
- **Consequences:** New FR-ACC-036; Glossary v1.9.

### DEC-154 — Need / Support answer flow
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix, Q-23)
- **Decision:** Each user who receives a connection request answers *Agree* or *Decline* in the notification. When both agree, the emails are exchanged and the agreement is recorded as consent. There is no reminder; a decline is final.
- **Rationale:** Simplest flow that records consent (NFR-006).
- **Consequences:** New FR-NOTIF-051.
  - *Amended by `DEC-163`: a connection request links one Need and one Support user (`DEC-158`), has no expiry and is cancelled if either user no longer holds that opinion or is deleted, or the report is unpublished.*

### DEC-155 — Roles and permissions matrix adopted
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix)
- **Decision:** The roles and permissions matrix has seven role columns (visitor, general user, school representative, editor, moderator, operator, administrator), general rules, an action matrix by area and a table of who sees each sensitive field. Test accounts, partner reviewers and demonstration sessions are covered by rules, not columns. Requirements register v1.1.
- **Rationale:** Product owner's choices on the form of the matrix; questions moved from the register (§12.11, FR-ACC-011, FR-ADM-022).
- **Consequences:** New document `roles-and-permissions.md`.

### DEC-156 — Data requests by email; matrix interpretations confirmed
- **Date:** 2026-11-27
- **Closes:** — (roles and permissions matrix)
- **Decision:** (1) Requests about one's own data can also be sent by email to an address of the team given in the privacy notice; this channel is not limited to test accounts, and administrators answer within 15 days. (2) Interpretations made while writing the matrix are confirmed: administrators do not see which account submitted a school's items; administrators view but do not edit other people's email address and linked school; operators do not see the emails exchanged in a Need / Support connection.
- **Rationale:** In the online demonstrator the contact form accepts only test accounts and allow-listed addresses (`DEC-118`), so people outside the team need another channel (`CON-001`). Least privilege (`DEC-140`, `DEC-142`, FR-NOTIF-040).
- **Consequences:** Amends NFR-010; the privacy notice (`DEC-132`) gives the address.

### DEC-157 — Domain model adopted; entity boundaries and naming
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-01–DQ-05, DQ-07–DQ-11, DQ-13, DQ-14, DQ-20, DQ-48; C-01, C-14)
- **Decision:** (1) The domain model is logical: entities, attributes, relationships and lifecycles, drawn as Mermaid diagrams, with a data classification for each entity (public, internal, personal, sensitive personal). It is built from the approved product documents only and is not compared with the existing code. (2) The school situation is kept apart from the school record; each change, including the first completion, is a *school-situation change* holding all six items, reviewed like a submission but not part of one. (3) The part of a submission about one solution group is a *group update*. (4) One kind of review record serves every reviewable item (group updates, school-record proposals, school-situation changes, success stories, help offers, representatives' articles); a resend edits the same item and the next decision adds a new review, so earlier reviews are kept. (5) An opinion is one record per user and report, holding one of the four values. (6) A help escalation is part of its help request (at most one per request) and is handled as a work-queue item. (7) Health advice per VN_AQI level, general response scenarios and daily-recommendation texts are one kind of content, *guidance text*, with a kind. (8) Work-queue items are one kind of record pointing to the staff item: one per submission and one per resubmission; first-reply reminders are notifications, not items. An item leaves the queue when the decision or follow-up it calls for is recorded (review or moderation decision, report closed, difficulty report closed, escalation outcome, contact message closed). (9) The general-user role is implicit for every account and is not stored as a grant. (10) The confirmation of the person in charge is recorded on each invitation; a new invitation needs a new confirmation. (11) Pollution levels, US EPA category descriptions and air-quality sources are stored reference data, not fixed in code. (12) The interface terms *group update*, *guidance text*, *contact message* and *flag* are added to the glossary; the other provisional names (uploaded file, content version, article rating, home content block, forwarded-to unit, private reply, contact reply, email send log entry, blocked and allow-listed email address) stay technical names of the domain model. (13) A solution group has a name, a description, a display order and a fixed marker for the response-scenario group (group 1), so a rename does not break the group-1 rules. (14) An alert is recorded per user and threshold crossing and appears as an item in the notification list; the dashboard banner is derived from the current level.
- **Rationale:** Product owner's choices on the open questions of the domain-model candidates: one record and one rule set per concept, matching the glossary; FR-SUB-008 needs the school situation to be sent before, and apart from, the first submission.
- **Consequences:** New document `domain-model.md` (Draft 0.1). Amends FR-ACC-024, FR-SCH-018, FR-SUB-001, FR-SUB-005, FR-SUB-026, FR-SUB-028, FR-AQ-009, FR-ADM-002. Glossary v2.0: *submission* and *alert* amended; *group update*, *guidance text*, *contact message* and *flag* added. Annotates `DEC-024`, `DEC-028`, `DEC-080`.

### DEC-158 — Stored and derived values; cardinalities
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-16–DQ-18, DQ-28, DQ-33–DQ-35, DQ-37, DQ-38)
- **Decision:** (1) A school records the date it became participating (first accepted invitation) and stays participating until it is deactivated. (2) A school's nearest station is stored and recomputed when the station list changes, a station is hidden or the school's location changes. (3) A group status is not stored: it is derived from the latest approved group update of that group, so deleting a session's group updates returns the school to *not reported*. (4) A school code is unique when present; without a code, records with the same name, ward / commune and school level are duplicates on import. (5) A connection request links exactly two users of a report: one who chose *Need* and one who chose *Support*. (6) A school has at most one active help offer per solution group (`DEC-164`). (7) A solution group appears at most once in a submission. (8) Ended representative assignments are kept with their start and end dates. (9) After a help request is accepted, "My school" shows the current account emails of the two representatives who requested and accepted it; an email is hidden once its account is deleted.
- **Rationale:** One source of truth per value; the only reading of "participating" consistent with `DEC-134`; the cardinalities follow the wording of the rows ("both agree", "for each group in a submission"); the consent was given by those two people, so no extra copy of their emails is kept.
- **Consequences:** Amends FR-ACC-026, FR-SCH-006, FR-SCH-009, FR-SUB-005, FR-AQ-016, FR-FBK-018, FR-HELP-009, FR-ADM-027. Annotates `DEC-023`, `DEC-028`, `DEC-085`.

### DEC-159 — Account deletion: effects and residues
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-31, DQ-53, DQ-54; C-12)
- **Decision:** (1) A suspension reason is kept on the account. A deletion reason is recorded as a category (at the person's request, breach of the platform's rules, under 16, other) in the audit entry, without free text. (2) On deletion every link from kept items to the account is removed: feedback reports and opinions (shown as "Former user", NFR-059), article ratings, flags, reviews, help-request answers, content versions, and the school's submissions and other school content. Pending connection requests involving the account, the contact messages it sent and its alert log entries are deleted, with its notifications and settings (FR-NOTIF-015). (3) The only residue of a deleted account is a pseudonymous internal identifier, kept in audit entries (FR-ADM-042) and consent records; consent records also keep the email address so that the person can be recognised in a later request. The privacy notice says so.
- **Rationale:** Keeps the erasure promise (FR-ACC-031) and the rule that the audit log copies no user-written text (FR-ADM-040), while school history and averages stay meaningful and no kept item points to the person.
- **Consequences:** Amends FR-ACC-031, FR-ADM-023, NFR-005, NFR-015. Annotates `DEC-021`.

### DEC-160 — Retention additions
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-55, DQ-57, DQ-58; C-09)
- **Decision:** (1) Rejected or withdrawn reviewable items — group updates with their attachments, school-record proposals, school-situation changes, success stories, help offers and representatives' articles — are deleted 30 days after the decision. Retention of the other records with no period (school-situation history, difficulty reports, reviews, representative assignments and invitations, private replies, flags, content versions, work-queue items, job runs, blocked addresses, deactivated schools) is decided at the pilot with NFR-016. (2) Unsubscribe tokens are kept and reusable until the account is deleted; other tokens are purged at use or expiry. (3) Email send logs store addresses masked, and the blocked-address list stores a one-way hash, so a visitor's address is really deleted when the report is closed.
- **Rationale:** Reuses the agreed 30-day period for the same kind of data (`DEC-126`); a one-click unsubscribe link from an old email must still work (NFR-020); the promise that a visitor's address is deleted (FR-FBK-004) stays true. Review decisions stay in the audit log (FR-ADM-040).
- **Consequences:** Amends NFR-012, NFR-016, NFR-028. Annotates `DEC-125`, `DEC-126`, `DEC-130`.

### DEC-161 — Demonstration sessions: one at a time, everything deleted
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-36, DQ-56; C-10, C-15)
- **Decision:** (1) At most one demonstration session is open at a time. (2) Everything created in a session is tagged with it: the items listed in FR-ADM-033 and also feedback reports, flags, connection requests, the test accounts' consent records, alert log entries, work-queue items, email send log entries and contact messages. "End and delete" deletes all of it, including the test accounts' consent records — test data, not real consent — as an exception to NFR-015. Only the session log and the session's audit entries are kept. (3) The tagged list of FR-ADM-033 replaces the shorter list of `DEC-106`.
- **Rationale:** Simplest deletion and visibility, enough for partner reviews; test accounts belong to the team.
- **Consequences:** Amends FR-ADM-033, FR-ADM-034, NFR-015. Annotates `DEC-106`, `DEC-126`.

### DEC-162 — Editorial content: health-related flag, expert review, publication, versions
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-26, DQ-27, DQ-43, DQ-59; C-20)
- **Decision:** (1) The editor marks an article as health-related; health-related articles carry the draft-expert label (FR-HBK-013). A named person's consent to be credited is noted on the article as text. (2) To remove the draft-expert label, the administrator records the reviewing expert's name and qualification, with the expert's consent, and the date; the name and qualification are shown publicly with the content. (3) An editor's approval of a representative's article publishes it. Editing a published article keeps it published, adds a version and, for a health-related article, brings back the draft-expert label. (4) Previous versions are kept for guidance texts, the home infographic and articles; editors see them and administrators read them.
- **Rationale:** The label's value comes from showing who reviewed; the expert's identity is personal data, hence consent. Fewest steps for a small editorial team; the rule "any later edit brings the label back" needs to know what changed. The person named is not an account holder, so no new consent-record type.
- **Consequences:** Amends FR-HBK-006, FR-HBK-007, FR-HBK-009, FR-HBK-013, FR-ADM-016, FR-ADM-017. Annotates `DEC-066`, `DEC-113`.

### DEC-163 — Feedback reports, flags, connections and contact messages
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-06, DQ-12, DQ-21–DQ-24, DQ-32, DQ-39, DQ-40, DQ-42, DQ-49; C-04, C-16, C-18)
- **Decision:** (1) A "difficulty in implementing a solution" feedback report has no link to a solution group or a difficulty category in the demonstrator; to revisit at the pilot. (2) Requests about one's own data are contact messages of the type "request about my data"; an administrator enters those received by email. (3) Classifying a report means correcting its category and pollution-cause type. (4) The progress summary is one current text, with the forwarded-to unit and the expected timing (free text) as separate fields; changes are traced in the audit log. (5) The first reply is the first private reply or the first public progress summary or status change, whichever comes first. (6) A contact message has a type — website problem, school wishing to take part, general question, request about my data, other — and is linked to the sender's account when sent signed in; the school's name and ward / commune are asked for the type "school wishing to take part". (7) A report's open flags are decided together: one moderation decision per report, keep or unpublish, with a reason for both outcomes. (8) A report has a moderation state (*pending*, *published*, *rejected*, *unpublished*) and, once published, a follow-up status that starts at *received* and may change in any order; reopening returns it to *in progress*; an unpublished report is closed. The acknowledgment of receipt sent to a visitor concerns the report before moderation and is not the public status *received*. (9) Sending a rejected report again creates a new report, which may be prefilled. (10) A connection request has no expiry; it is cancelled if either user no longer holds the *Need* or *Support* opinion or is deleted, or if the report is unpublished. (11) Any handler of the current queue may reply to a contact message several times and close it; *new* may go straight to *closed*; a closed message is not reopened; requests about one's own data stay with administrators (`DEC-144`). (12) First-reply reminders are notifications about the report's queue item, not separate staff items.
- **Rationale:** Keeps moderators' and operators' decisions apart, as the matrix does; visitors without an email see only the public summary; one decision per report avoids contradictory outcomes; data requests get the 15-day deadline and the administrators-only rule without a new record type; consent stays meaningful without a timer.
- **Consequences:** Amends FR-FBK-019, FR-FBK-020, FR-FBK-022, FR-FBK-023, FR-FBK-027, FR-FBK-028, FR-FBK-030, FR-NOTIF-025, FR-NOTIF-051, FR-NOTIF-035, FR-NOTIF-038, FR-ADM-009, FR-ADM-010, FR-ADM-053, FR-ADM-012, FR-ADM-015, NFR-010. Glossary v2.0: *contact message* and *flag* added. Annotates `DEC-068`, `DEC-069`, `DEC-073`, `DEC-111`, `DEC-114`, `DEC-154`.

### DEC-164 — Help offers, help requests and success stories
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-25, DQ-34, DQ-41; C-17)
- **Decision:** (1) A success story has a title of up to 120 characters, a text of up to 5,000 characters, up to 5 images and up to 2 video links. (2) A help offer is a text of up to 500 characters; a school has at most one active offer per solution group, and editing replaces it. (3) An escalated help request can still be accepted or refused by the receiving school. The operator closes the escalation with the outcome *answered* or *no response*; with *no response* the request ends as *closed*. An escalated request does not expire.
- **Rationale:** Shareable pages need a title, and "short" needs a number for the form; one statement per group on the school page; the operator's reminder only makes sense if the school can still answer.
- **Consequences:** Amends FR-HBK-016, FR-HELP-001, FR-HELP-010, FR-HELP-011, FR-HELP-012. Annotates `DEC-061`, `DEC-086`, `DEC-088`.

### DEC-165 — Schools, school situation, submissions and invitations
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-19, DQ-44–DQ-47, DQ-50–DQ-52; C-19, C-21)
- **Decision:** (1) Value types of the school situation: classrooms with an air purifier — number; monitoring method — multiple choice among on-site, online, none; indoor exercise facilities — yes / no; written air-quality policy — yes / no; aggregate number of sensitive pupils — number; difficulties and support needs — long text. (2) Withdrawing a submission withdraws only its group updates still *pending*; decided ones are kept. A submission's state is derived: *pending* while any of its group updates is pending. (3) When a solution group is retired, pending group updates on it are closed as *withdrawn by the system*; help offers and success stories on a group that is retired, or no longer *implemented (verified)* at the school, are hidden; open help requests on it stay open. (4) Invitation states are *pending*, *accepted*, *expired* and *revoked*; there is no *declined* state; an expired invitation is replaced by a new one. (5) Deactivating a school keeps its representative but blocks "My school", revokes its pending invitation, withdraws its pending help requests and makes its users' links inactive; an administrator can reactivate it, which restores the representative's access and the links. A retired solution group can be reinstated. (6) A school has at most one pending school-record proposal, reviewed as a whole; the representative may withdraw it; a proposal made outdated by an administrator's direct edit is closed and must be proposed again. (7) The first completion of the school situation is reviewed like any change; FR-SUB-008's "sent" means a school-situation change that is pending or approved, so a rejected one does not unlock submissions. (8) A difficulty report stays with operators whatever the review of its group update; resending the group update with changes updates it; its follow-up is a dated log of notes.
- **Rationale:** Needed by the recommendation rules; never undoes a moderator's decision; the public page must not show offers on groups it no longer shows; deactivation stays reversible and loses nothing personal; mirrors one pending invitation per school; operators' support does not depend on the moderator's decision.
- **Consequences:** Amends FR-SCH-011, FR-SCH-013, FR-SCH-016, FR-SCH-018, FR-SUB-001, FR-SUB-002, FR-SUB-008, FR-SUB-010, FR-SUB-021, FR-SUB-022, FR-HBK-018, FR-HELP-002, FR-NOTIF-018, FR-ADM-024, FR-ADM-025, FR-ADM-029. Annotates `DEC-022`, `DEC-024`, `DEC-031`, `DEC-061`, `DEC-088`.

### DEC-166 — Account security, email settings and email addresses
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-15, DQ-29, DQ-30, DQ-62; C-07, C-08, C-13)
- **Decision:** (1) The demonstrator's email allow-list is technical configuration kept by the team outside the interface. A bounced or complained address — of an account, a visitor or a contact-form sender — goes to a stored blocked-address list. (2) Workflow emails are set in four groups — reviews, help, reports, staff — each on by default and switchable; these switches are settings, not consents. Only the alert-email opt-in and its withdrawal are recorded as consent. Account and security emails cannot be switched off. (3) A temporary sign-in lock lasts 15 minutes; a password reset unlocks the account at once. (4) Account and security events also appear in the notification list when the recipient has an active account (for example password changed, temporary lock). (5) Besides the profile, an account holds the test-account label, its state (unverified, active, suspended) and suspension reason, a pending new email address and the failed sign-in count. (6) Exception to one account per person: team members also hold labelled test accounts, one per role demonstrated, each with its own email address.
- **Rationale:** Workflow emails are not consent-based (FR-NOTIF-003); no staff workload for locks; a useful security trace where a list exists; covers visitor and contact addresses without a new administrator screen; several rows needed account data that FR-ACC-009 did not list, and team members hold one test account per role (FR-ACC-032).
- **Consequences:** Amends FR-ACC-007, FR-ACC-009, FR-ACC-032, FR-NOTIF-002, FR-NOTIF-003, FR-NOTIF-004, FR-NOTIF-006, FR-NOTIF-011, NFR-021, NFR-028, NFR-031. Glossary v2.0: *account* amended. Annotates `DEC-010`, `DEC-091`, `DEC-092`, `DEC-125`, `DEC-130`.

### DEC-167 — Analytics, recommendation texts and consistency fixes
- **Date:** 2026-11-27
- **Closes:** — (domain model, DQ-60, DQ-61; C-02, C-03, C-05, C-06, C-11, C-22)
- **Decision:** (1) The analytics page also shows difficulty reports by difficulty category and solution group (counts only) and help-request acceptances and connections, as the export and FR-HELP-016 already do. (2) Daily-recommendation texts have fixed keys defined by the rule table in code; editors change their wording only. (3) Older text is aligned with later decisions: `DEC-024` and `DEC-031` follow `DEC-139` for visibility; `DEC-114` follows `DEC-147` for reopening; the note of FR-FBK-002 states that the two report categories are fixed and only pollution-cause types are managed by administrators (`DEC-112`).
- **Rationale:** Aligns the analytics page with the CSV export and the matrix (`DEC-105`, `DEC-139`, `DEC-148`); the only reading compatible with FR-ADM-019; later decisions take precedence over earlier text.
- **Consequences:** Amends FR-FBK-002 (note), FR-HELP-016, FR-ADM-019, FR-ADM-044. Annotates `DEC-024`, `DEC-031`, `DEC-104`, `DEC-113`, `DEC-114`.

### DEC-168 — Domain-model interpretations and air-quality alert edge cases
- **Date:** 2026-11-27
- **Closes:** — (domain model, remaining gaps)
- **Decision:** (1) A rejected reviewable item can be resent only within the 30 days before it is deleted. (2) Unpublishing a feedback report is final (no republishing or reopening), and the "Facts checked by the platform team" label cannot be removed. (3) Each account can flag a report once, ever; after a "keep" decision it cannot flag that report again. (4) An escalated help request cannot be withdrawn; the operator closes it without a fixed delay. (5) Changing as well as removing a *Need* or *Support* opinion cancels a pending connection request. (6) An approved help offer that is edited is hidden until it is approved again. (7) An editor can republish an unpublished article; an administrator can delete an unpublished article. (8) Deletion-reason categories: at the person's request, breach of the platform's rules, under 16, other. (9) Notices of a role granted or removed and of a suspension or reinstatement are account and security emails and cannot be switched off. (10) PDF documents are accepted only on group updates. (11) When an edit brings back the draft-expert label, the recorded expert details are cleared. (12) Air-quality alerts: one hourly update that goes from below 151 to 301 or above gives one alert, at the highest threshold reached; a period of out-of-date data does not end the "at or above" state, so fresh data still above is not a new crossing; the alert state is kept per account and threshold, not per station, so a change of nearest station does not by itself create an alert.
- **Rationale:** Direct consequences of `DEC-157`–`DEC-167` (30-day deletion, "nobody edits", "a decline is final", least privilege); fewest alert emails within `DEC-099`.
- **Consequences:** Notes on FR-ADM-053, FR-FBK-030, FR-HELP-002, FR-HELP-010, FR-NOTIF-051, FR-HBK-006, FR-ADM-017, FR-ADM-023, FR-NOTIF-012, NFR-012, NFR-023; FR-DASH-018 amended; domain model has no remaining gaps.
  - *Amended by `DEC-188`, `DEC-189`: (4) an escalated help request can be withdrawn, which closes the escalation.*

### DEC-169 — Demonstrator data: deleted on request and when the demonstrator ends
- **Date:** 2026-11-27
- **Closes:** — (legal pages, W-06)
- **Decision:** While the platform is a demonstrator, the privacy notice describes the processing that actually takes place (test accounts, technical logs, map tiles, no tracking cookies) rather than the retention periods of `DEC-126`, whose automatic deletion jobs are not built yet. Data is deleted within 15 days on request (`DEC-156`), and all demonstrator data is deleted when the demonstrator ends. The detailed periods of `DEC-126` apply once the platform opens to real users, and the notice is updated first. The public contact form is closed in the online demonstrator (`CONTACT_FORM_ENABLED`, default off), like registration (`DEC-118`).
- **Rationale:** A privacy notice must not promise deletions that the system does not perform; the demonstrator holds only test accounts and sample content.
- **Consequences:** Privacy notice wording (W-06); `DEC-126` applies from the opening to real users.
  - *Amended by `DEC-181`: the contact form is open in demonstrator mode, limited to test accounts and allow-listed addresses (`DEC-175`); there is no separate switch.*

### DEC-170 — Baseline validation for the rewrite: vision and scope confirmed
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 1: Vision & Scope)
- **Decision:** The platform is rewritten from scratch (Angular with TypeScript for the frontend, Spring Boot for the backend) on a new branch; the current code is discarded, and technology choices are recorded in architecture decision records. Before design, the product documents are validated with the product owner, module by module, and baselined as version 2.0. Round 1 confirms Vision & Scope: the first release remains a demonstrator for UNDP Vietnam (`DEC-002`), built as the base of the real product so that opening it to real users needs no rebuild (new SC-6); all seven modules M1–M7 stay in the first release (`DEC-004`); the interface stays English only (`DEC-012`); schools from primary to upper secondary in Hanoi (`DEC-001`, `DEC-005`), accounts from 16 years (`DEC-013`), the public completion score (`DEC-033`) and the six solution groups (`DEC-007`) are kept.
- **Rationale:** The product owner judged the documents not yet fully consistent; validating the requirements before architecture is the least costly point to correct them.
- **Consequences:** Vision & Scope SC-6. The gap analysis, the work packages W-xx and the go-live runbook describe the discarded code and do not apply to the rewrite; the MVP and roadmap are redone after the baseline.

### DEC-171 — Baseline validation, round 2: accounts and roles
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 2: `ACC` and the roles and permissions matrix)
- **Decision:** (1) The rights of a person over their own account and data are Must, since the demonstrator is the base of the real product (SC-6, `CON-001`): own deletion and its effects (FR-ACC-029, FR-ACC-031), viewing and correcting one's data (FR-ACC-034), suspension behaviour (FR-ACC-035). (2) The rules the roles matrix relies on are Must: several staff roles (FR-ACC-018), conflict of interest (FR-ACC-019), confirmation of the person in charge (FR-ACC-024), self-actions and the last administrator (FR-ACC-033), stepping down (FR-ACC-037). (3) FR-ACC-030 duplicates FR-ADM-021 and FR-ACC-015 is covered by NFR-017; both are kept for traceability. (4) Stepping down and deletion requests of suspended accounts go to the team's contact address given in the privacy notice, or through the contact form when it is open (`DEC-156`, `DEC-169`). (5) The administrator records the confirmation method: call to the school's public phone number, email from the school's official domain, letter from the head of school, or other, with a note. (6) One representative per school is kept (`DEC-017`). (7) The roles and permissions matrix v1.0 is kept unchanged; its per-module details are rechecked in each module's round. (8) The demonstrator-only mechanisms form one demonstrator mode switched by configuration (new FR-ACC-038).
- **Rationale:** Validation with the product owner; consistency with SC-6.
- **Consequences:** Register `ACC` amended (Changes in 2.0).
  - *Amended by `DEC-179`, `DEC-181`: one merged method list (FR-ADM-026); the note is required only for "other".*
  - *Amended by `DEC-181`: point (4) amends the roles and permissions matrix (rule 10, the stepping-down and suspended-account rows, Q-18, Q-20), contrary to point (7); requests received by email are entered by an administrator as contact messages.*
  - *Amended by `DEC-182`: "when it is open" removed from FR-ACC-035 and FR-ACC-037.*

### DEC-172 — Baseline validation, round 3: school records, submission and review
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 3: `SCH`, `SUB`)
- **Decision:** (1) Rows that Must rows already rely on are raised to Must: attachments (FR-SUB-007), the public date of the last approved update (FR-SUB-017, approved during the PRD review), review history (FR-SUB-018), the effects of retiring a solution group (FR-SUB-002), and operators' follow-up of difficulty reports (FR-SUB-021, FR-SUB-022). (2) The demonstrator rows FR-SCH-023 to FR-SCH-026 and FR-SUB-034 apply when demonstrator mode is on (FR-ACC-038); with it off, only participating schools appear on the map (FR-SCH-009, `DEC-023` confirmed). (3) All other rules of school records, school situation, submissions, group status, the public completion score and per-group review are confirmed unchanged.
- **Rationale:** Validation with the product owner; the core loop of M5 must be complete in the MVP.
- **Consequences:** Register `SCH` and `SUB` amended (Changes in 2.0).

### DEC-173 — Baseline validation, round 4: school map, school page and air quality
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 4: `MAP`, `AQ`)
- **Decision:** (1) Rows that Must rows rely on are raised to Must: marker colour by completion score (FR-MAP-006) and its distinct palette with the "No verified group yet" marker (FR-MAP-007), explained by the legend (FR-MAP-008); the nearest-station rule (FR-AQ-016) and the distance warning (FR-AQ-015); the out-of-date rule (FR-AQ-020) used by the city headline (FR-AQ-019); the health texts next to VN_AQI and US AQI values (FR-AQ-025, FR-AQ-026). FR-MAP-006, FR-AQ-015, FR-AQ-020, FR-AQ-025 and FR-AQ-026 had been approved during the PRD review. (2) FR-MAP-005 applies when demonstrator mode is on (FR-ACC-038). (3) AQICN stays the interim source until an official VN_AQI feed is obtained through a partner (`DEC-043`, `DEC-009`); WAQI is notified before its data is shown (FR-AQ-007). (4) All other rules of the map, the school page and air quality are confirmed unchanged.
- **Rationale:** Validation with the product owner.
- **Consequences:** Register `MAP` and `AQ` amended (Changes in 2.0).

### DEC-174 — Baseline validation, round 5: handbook
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 5: `HBK`)
- **Decision:** (1) Success stories are Must as a whole: submission (FR-HBK-016, approved during the PRD review), only for verified groups (FR-HBK-017), display on the school page and in the handbook (FR-HBK-018), no star ratings (FR-HBK-021); FR-HBK-001 and FR-HBK-019 rely on them. (2) The MVP handbook matches the scope of M3 in Vision & Scope §4.1: articles linked to solution groups (FR-HBK-002, needed by the article page FR-HBK-003), articles submitted by school representatives and reviewed by editors (FR-HBK-007) and their credit after a change of representative (FR-HBK-010), star ratings of articles (FR-HBK-020) and sharing (FR-HBK-023) are Must. (3) FR-HBK-014 and FR-HBK-019 apply when demonstrator mode is on (FR-ACC-038). (4) All other handbook rules are confirmed unchanged.
- **Rationale:** Validation with the product owner; register priorities aligned with Vision & Scope.
- **Consequences:** Register `HBK` amended (Changes in 2.0).

### DEC-175 — Baseline validation, round 6: feedback board and contact form
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 6: `FBK`)
- **Decision:** (1) The core of M4 is Must: the public board list (FR-FBK-011), public opinion counts (FR-FBK-016), the moderator's photo check (FR-FBK-006), rate limits and flags with one decision per flagged report (FR-FBK-030, FR-ADM-009), the visitor's optional email and the emails it receives (FR-FBK-004, FR-NOTIF-025, approved during the PRD review), rejection reasons, private replies and "My reports" (FR-FBK-010, FR-FBK-021, FR-FBK-024), which FR-FBK-033 and FR-ADM-012 rely on. (2) Need / Support connections are kept and Must (FR-FBK-018, FR-NOTIF-029, FR-NOTIF-051), so that FR-FBK-017 has its purpose. (3) The private contact form is Must (FR-FBK-027, FR-FBK-028, FR-ADM-015, FR-HOME-009) as the channel for schools wishing to take part; in demonstrator mode it stays limited by NFR-001. (4) Sharing of reports is Must, like articles (FR-FBK-013, FR-HBK-023). (5) FR-FBK-031 applies when demonstrator mode is on (FR-ACC-038). (6) All other rules are confirmed: reports without an account, moderation before publication, the "Unverified report" label, four opinions, no comments, public follow-up statuses; the 7-day first-reply target stays Should.
- **Rationale:** Validation with the product owner; the public board, the submitter's feedback loop and the protection of personal data in photos must be complete in the MVP.
- **Consequences:** Register `FBK`, `ADM`, `HOME` and `NOTIF` rows amended (Changes in 2.0).

### DEC-176 — Baseline validation, round 7: personal dashboard
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 7: `DASH`)
- **Decision:** (1) The content of M6 described in Vision & Scope §4.1 is Must: the linked-school block and the dashboard without a linked school (FR-DASH-004, FR-DASH-006, FR-DASH-007); response scenarios (FR-DASH-008, FR-DASH-009, FR-DASH-010, FR-DASH-014) and the editorial tools for guidance texts (FR-ADM-016); the daily recommendation (FR-DASH-011, FR-DASH-013, FR-ADM-019); alerts (FR-DASH-016 to FR-DASH-019, FR-NOTIF-031 to FR-NOTIF-033) with email settings (FR-NOTIF-004); the notification list (FR-DASH-020), which FR-NOTIF-002 and FR-NOTIF-030 rely on. The block order (FR-DASH-003) stays Should and is settled in the wireframes. (2) The rule table selecting daily recommendations stays fixed in code in every mode; editors change the wording only (FR-ADM-019, `DEC-167`); revisited at the pilot. (3) FR-DASH-024 applies when demonstrator mode is on (FR-ACC-038). (4) All other dashboard rules are confirmed unchanged.
- **Rationale:** Validation with the product owner; register priorities aligned with Vision & Scope and FR-DASH-024.
- **Consequences:** Register `DASH`, `ADM` and `NOTIF` rows amended (Changes in 2.0).

### DEC-177 — Baseline validation, round 8: school-to-school help
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 8: `HELP`)
- **Decision:** (1) The core of the help-request flow is Must: the note explaining the need (FR-HELP-006), the limits on pending requests (FR-HELP-007), the request states (FR-HELP-010), the transfer to a new representative (FR-HELP-013), the list in "My school" where the receiving school answers (FR-HELP-014), the notifications (FR-HELP-015) and the absence of any public list or badge (FR-HELP-017). (2) Escalation to operators after 14 days without an answer is Must (FR-HELP-011, FR-HELP-016, FR-NOTIF-023, FR-NOTIF-024), as Vision & Scope §3.1 gives operators this duty. (3) Editing and withdrawing a help offer is Must (FR-HELP-003). Expiry after 30 days (FR-HELP-012) and the withdrawal and expiry notices (FR-NOTIF-022) stay Could. (4) FR-HELP-018 applies when demonstrator mode is on (FR-ACC-038). (5) All other rules are confirmed: requests by representatives only, on verified groups, email exchange on acceptance only, operators never see the emails, no automatic matching.
- **Rationale:** Validation with the product owner; the M7 flow must be complete in the MVP.
- **Consequences:** Register `HELP` and `NOTIF` rows amended (Changes in 2.0).

### DEC-178 — Baseline validation, round 9: public home
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 9: `HOME`)
- **Decision:** (1) The content of M1 described in Vision & Scope §4.1 is Must: the health text of the headline station (FR-HOME-012) and the pollution banner (FR-HOME-014), the infographic (FR-HOME-016, approved during the PRD review), the three highlights (FR-HOME-018 to FR-HOME-020), the editing tools for the home text blocks (FR-HOME-023), the "Join" call to action (FR-HOME-008), and the rules that the home is the same for everyone (FR-HOME-004) and lists stations without a station map (FR-HOME-015). The section order (FR-HOME-005) stays Should and is settled in the wireframes. FR-HOME-013 is covered by FR-AQ-019. (2) The about block names no partner organisation: the platform "grew out of research on air pollution in Hanoi carried out in 2025", consistent with the legal About page; Vision & Scope keeps the background as an internal document. (3) The demonstrator sentence of FR-HOME-007, the empty highlights of FR-HOME-018 and FR-HOME-024 apply when demonstrator mode is on (FR-ACC-038). (4) All other home rules are confirmed unchanged.
- **Rationale:** Validation with the product owner; avoid implying an affiliation before any agreement (`DEC-003`, CON-004).
- **Consequences:** Register `HOME` amended (Changes in 2.0).

### DEC-179 — Baseline validation, round 10: notifications and staff tools
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 10: `NOTIF`, `ADM`)
- **Decision:** (1) Raised to Must: the rows Must rows rely on — audit log (FR-ADM-040 to FR-ADM-042), routing and notification of staff items (FR-NOTIF-034 to FR-NOTIF-036, FR-ADM-051), conflict of interest in queues (FR-ADM-004, FR-ADM-005, FR-ADM-052), Sample marking (FR-ADM-038); privacy and legal rows — unsubscribe links (FR-NOTIF-005), suspended and deleted accounts (FR-NOTIF-014, FR-NOTIF-015), no notifications to a school's general email (FR-NOTIF-044), staff shown by role name (FR-ADM-043), account search and reasons (FR-ADM-022, FR-ADM-023); workflow notifications (FR-NOTIF-010, FR-NOTIF-012, FR-NOTIF-017, FR-NOTIF-019, FR-NOTIF-027, FR-NOTIF-045); staff tools (FR-ADM-006, FR-ADM-010, FR-ADM-013, FR-ADM-014, FR-ADM-018, FR-ADM-020, FR-ADM-025, FR-ADM-026, FR-ADM-031, FR-ADM-032, FR-ADM-037, FR-ADM-053); the analytics page, CSV export, status page and failure alerts (FR-ADM-044, FR-ADM-046, FR-ADM-048, FR-ADM-049). (2) Could rows stay Could; the umbrella rows FR-ADM-008 and FR-ADM-016 cover the actions of the rows included in the release. (3) The confirmation methods of FR-ACC-024 (round 2) and FR-ADM-026 are merged into one list: phone call to the school's public number, email from the school's general address or official domain, official letter or letter from the head of school, meeting in person, other. (4) FR-ADM-037 applies when demonstrator mode is on (FR-ACC-038). The operators' first-reply reminders (FR-NOTIF-038) stay Should, like the 7-day target (`DEC-175`).
- **Rationale:** Validation with the product owner; the modules already in the MVP need these tools and notifications to run; the round-2 list had been written without checking FR-ADM-026.
- **Consequences:** Register `NOTIF`, `ADM` and FR-ACC-024 amended (Changes in 2.0).

### DEC-180 — Baseline validation, round 11: non-functional requirements
- **Date:** 2026-11-27
- **Closes:** — (requirements validation, round 11: `NFR`)
- **Decision:** (1) The rewrite starts from an empty database; no data is migrated from the discarded code (the school list is imported again, FR-ADM-027). Rows written for the old code become general rules: the schema never holds users' health status, birth date, sex or phone (NFR-007); no hash migration (NFR-017); no secret in the repository, secret scanning in CI, first administrator with a one-time password (NFR-026); "the map library" instead of a named library (NFR-044); no fictitious data attached to real schools in any environment (FR-ADM-039); notes about the existing code removed. (2) Hosting is written provider-neutral: a managed host in the Singapore region on the team's .org or .com domain (NFR-032, amends `DEC-120`); the provider, and the cookie set-up across the frontend and backend domains (NFR-018), are chosen in ADRs. (3) Raised to Must: data requests (NFR-010), rate limits (NFR-021), uploads (NFR-023), CSV safety (NFR-024), no third-party hosts (NFR-009), breach procedure (NFR-011), blocked addresses (NFR-028), anonymisation (NFR-059), monitoring (NFR-035), automated tests in CI (NFR-039), WCAG 2.2 AA target (NFR-041), Vietnamese sorting and date formats (NFR-048, NFR-049), values computed on display (NFR-013, NFR-060) and air-quality history (NFR-014). Performance targets (NFR-044) stay Should and are measured at the pilot. (4) NFR-001, NFR-002, NFR-031, NFR-034, NFR-055 and NFR-058 apply when demonstrator mode is on (FR-ACC-038); NFR-042 applies in every mode. (5) NFR-001 and NFR-012 are annotated with `DEC-169` (approved during the PRD review).
- **Rationale:** Validation with the product owner; requirements made independent of the discarded code and of a hosting provider.
- **Consequences:** Register `NFR` amended (Changes in 2.0); ADRs to write: hosting provider, session cookies across domains, email provider.

### DEC-181 — Consistency corrections before baseline 2.0
- **Date:** 2026-11-27
- **Closes:** — (baseline 2.0 consistency review)
- **Decision:** (1) In demonstrator mode the contact form is open but accepts only test accounts and allow-listed email addresses (NFR-001, `DEC-175`); FR-ACC-038 is the only switch — the closed-by-default form of `DEC-169` belonged to the discarded code. (2) Raised to Must: the linked school set from the school page (FR-MAP-026), the recorded dates of feedback reports, which now define the first reply (FR-FBK-023; the 7-day target FR-FBK-022 stays Should), the hourly air-quality history (FR-AQ-022) and overdue marks in queues (FR-ADM-007). The state *expired* of FR-HELP-010 exists only when FR-HELP-012 is built; FR-HELP-012 and FR-NOTIF-022 stay Could. (3) FR-ACC-032, FR-ACC-036, FR-ADM-028, FR-ADM-033 to FR-ADM-036, FR-ADM-038, FR-NOTIF-046 and FR-NOTIF-047 apply when demonstrator mode is on; FR-DASH-011 and FR-ADM-044 say "in demonstrator mode". NFR-004, NFR-037 and NFR-040 are rules of the demonstrator phase, not of the mode; NFR-004 holds until an organisation takes the data-controller role at the pilot gate, and NFR-037 lists the go-live checks of the rewrite (`DEC-180`). (4) FR-ACC-038 names the main mechanisms; the rows tagged "Applies when demonstrator mode is on" form the complete set. (5) One confirmation-method list everywhere (FR-ACC-024, FR-ADM-026, domain model E04, `DEC-179`): phone call to the school's public number, email from the school's general address or official domain, official letter or letter from the head of school, meeting in person, other; the note is optional and required when the method is "other". (6) Stepping down and deletion requests of suspended accounts go to the team's contact address given in the privacy notice, or through the contact form (`DEC-171`); a request received by email is entered by an administrator as a contact message of the matching type, like data requests (NFR-010); the roles and permissions matrix and the domain model (E35, §4.16) are amended. (7) The about block in the domain model (E27) names no partner organisation and shows the demonstrator sentence only in demonstrator mode (`DEC-178`). (8) *Demonstrator mode* is defined in the glossary and in Vision & Scope §4.2; wording that describes switchable behaviour says "in demonstrator mode" in the register, the roles and permissions matrix and the domain model. (9) Earlier decisions changed by later ones carry an "Amended by" line (`DEC-058`, `DEC-113`, `DEC-120`, `DEC-124`, `DEC-131`, `DEC-149`, `DEC-151`, `DEC-169`, `DEC-171`). (10) The privacy notice states the backup retention of the host, set in the hosting ADR, instead of 89 days (NFR-005). (11) The home shows no statistics in demonstrator mode and only real counts in every mode (FR-HOME-024); the maintenance window of NFR-034 applies in every mode. (12) References to the discarded code are removed from FR-HOME-010, the introductions of areas `NOTIF` and `ADM`, the domain model and the README; the "Source statements not carried over" tables are kept as history. (13) Versions: glossary Draft 3.0; roles and permissions and domain model Draft 2.0; the gap analysis, the MVP and roadmap v1.0 and the go-live runbook are marked Superseded (`DEC-170`).
  (14) The contact-message type "request about my data" becomes "request about my account or data": it also covers stepping down as representative and deletion requests of suspended accounts, and stays handled by administrators only (`DEC-144`). (15) The documents are approved as baseline 2.0 (glossary 3.0).
- **Rationale:** Consistency review before baselining the documents as version 2.0 (findings V-01 to V-21); each finding decided by the product owner.
- **Consequences:** Register, glossary, Vision & Scope, roles and permissions, domain model and README amended (Changes in 2.0 / 3.0); `DEC-058`, `DEC-113`, `DEC-120`, `DEC-124`, `DEC-131`, `DEC-149`, `DEC-151`, `DEC-169` and `DEC-171` annotated.
  - *Amended by `DEC-182`: FR-FBK-022 raised to Must, contrary to point (2).*

### DEC-182 — Errata to baseline 2.0 (found while updating the PRD)
- **Date:** 2026-11-28
- **Closes:** — (consistency findings of the PRD update)
- **Decision:** (1) NFR-002 (the demonstrator asks search engines not to index it) is raised to Must, since FR-ACC-038 names it as part of demonstrator mode. (2) FR-FBK-022 (7-day target for a first reply) is raised to Must, since FR-ADM-007 cites it; this replaces the "stays Should" of `DEC-181` (2). (3) "When it is open" is removed from FR-ACC-035 and FR-ACC-037: the contact form has no separate switch (`DEC-181` (1)). (4) NFR-048 says that diacritics are ignored by school search (FR-MAP-013) and, once built, by article search (FR-HBK-005). (5) In demonstrator mode, sample items may be loaded as a set as well as created by staff; each is labelled Sample, none is attached to a real school (FR-ADM-039) and administrators remove them together (FR-ADM-038); with demonstrator mode off, production holds no fictitious data (NFR-036). (6) The PRD names UNDP Vietnam as the origin of the research, as Vision & Scope §1.1 does; `DEC-178` governs only the about block of the site. (7) The tag "Applies when demonstrator mode is on" shows that a row belongs to demonstrator mode, whatever its priority: NFR-034 and NFR-058 stay Should and apply in demonstrator mode once built (FR-ACC-038).
- **Rationale:** While updating the PRD to baseline 2.0, five rows were found to contradict others or to make a Must row depend on a non-Must row; each correction decided by the product owner.
- **Consequences:** Register v2.1 (Changes in 2.1): FR-ACC-038, NFR-002, FR-FBK-022, FR-ACC-035, FR-ACC-037, NFR-048, NFR-036, FR-ADM-038. Must rows: 374. `DEC-171` and `DEC-181` annotated.

### DEC-183 — Findings of user flows batch 1 (UF-01 to UF-10)
- **Date:** 2026-11-28
- **Closes:** — (points to confirm PC-01 to PC-18 of the user flows, batch 1)
- **Decision:** (1) The school list is sorted A→Z; distance sorting exists only once "locate me" (FR-MAP-014) is built, since no place search is used (CON-005); FR-MAP-011 amended (PC-03). (2) In demonstrator mode, registration accepts only addresses on the team's allow-list, and an account registered this way is a labelled test account; NFR-001 and FR-ACC-036 amended (PC-14). (3) When a user changes their email address, the former address receives an "email address changed" email; FR-NOTIF-011 amended (PC-16). (4) Behaviour fixed for the flows, within existing rows: the home does not refresh by itself and always shows the time of measurement (PC-01); the address of a deactivated school, unpublished article or report, or a notification whose item is gone, shows "This content is no longer available" with a link to the list, without a reason (PC-04, PC-17); a school without a location shows "Location not available", has no nearest station and is listed but not on the map (PC-05); handbook articles are listed newest first (PC-06); after sending a report, a visitor sees that it will be checked before publication, and the publication email links to the report (PC-08); the submitter is not told when a report is unpublished (PC-09); the contact form shows an on-screen confirmation, sends no acknowledgment email, and prefills a signed-in sender's email (PC-10); neither email verification nor password reset signs the person in (PC-11); a person under 16 sees a short refusal and nothing is stored (PC-12); signing in with an unverified account shows "Verify your email" with "Send a new link", within NFR-020 and NFR-021 (PC-13); "My account" is reached from the user menu and shows all the data of the account and its activity, and technical records are requested through the contact form (PC-15); deleting an account needs the password again and a confirmation (PC-16); opening a notification marks it read (PC-17); without a linked school, the alert email cannot be switched on and the setting invites the user to link a school (PC-18). (5) Wording of empty states, validation, rate-limit and sign-in errors is set with the wireframes; sign-in, registration and reset messages never reveal whether an address has an account (PC-02, PC-07).
- **Rationale:** Points raised while writing user flows batch 1; each decided by the product owner.
- **Consequences:** Register v2.2 (Changes in 2.2): FR-MAP-011, NFR-001, FR-ACC-036, FR-NOTIF-011. PRD v1.1 (M2 story 3, notifications story 2). User flows batch 1 updated.
  - *Amended by `DEC-198`: the email change of UF-09 step 4 also requires the current password (API contract P-A9).*

### DEC-184 — Findings of user flows batch 2 (UF-11 to UF-20)
- **Date:** 2026-11-28
- **Closes:** — (points to confirm PC-19 to PC-31 of the user flows, batch 2)
- **Decision:** (1) Resending a pending representative invitation keeps the same invitation: a new link is issued, the previous one stops working, and no new confirmation is recorded; an expired invitation is not resent, and a new invitation needs a new confirmation (FR-ACC-024); FR-ADM-025 amended, in line with the domain model (E04, `DEC-165`) (PC-31). (2) Behaviour fixed for the flows, within existing rows: registering with an address that already has an account shows the same "check your email" screen and sends nothing (PC-19); linking another school replaces the linked school at once and shows which school is now linked (PC-20); a linked school that is deactivated or has no location is shown as no linked school, with a short note (PC-21); flagging a report again shows "You have flagged this report" (PC-22); an article rating can be changed, not removed (PC-23); a flag names one community standard from the list, without free text (PC-24); only the invited address can accept an invitation (PC-25); a group with a pending update cannot get another one, the pending one is edited (PC-26); a representative submitting an article fills the fields of FR-HBK-003 except credit and dates (PC-27); the requesting school sees a refusal reason in "My school" (PC-28); an administrator confirms an emailed request through the account's own email address before acting on it (PC-29); submissions have no drafts in the MVP (PC-30).
- **Rationale:** Points raised while writing user flows batch 2; each decided by the product owner.
- **Consequences:** Register v2.3 (Changes in 2.3): FR-ADM-025. User flows batch 2 updated.

### DEC-185 — Findings of user flows batch 3 (UF-21 to UF-31)
- **Date:** 2026-11-28
- **Closes:** — (points to confirm PC-32 to PC-44 of the user flows, batch 3)
- **Decision:** (1) A moderator raises an abuse case on a feedback report with a reason; it becomes an item in the administrators' queue, which leaves the queue when the administrator records the outcome; viewing the submitter account stays logged (FR-FBK-033); FR-NOTIF-035 and the domain model (§4.20) amended (PC-33). (2) FR-HOME-023 reworded: editors edit the infographic, administrators the about block, as FR-ADM-018 already said. (3) Deletion reason categories are those of `DEC-159` (PC-41). (4) Behaviour fixed for the flows, within existing rows: a moderator cannot remove a single photo, the report is rejected with a reason and resent without it (PC-32); a submission leaves the queue when every group update is decided, as in §4.20 (PC-34); the operator is notified in the notification list when a connection is declined or cancelled (PC-35) and when the school answers an escalation (PC-38); operators contact a school about a difficulty report outside the platform, through its public contacts (PC-36); resending a group update reopens a closed difficulty report (PC-37); "no response" has no fixed delay, the 7-day overdue mark guides it (PC-39); an editor does not edit a representative's article but requests changes (PC-40); a suspended person sees the reason in the sign-in message, not in the email (PC-42); duplicate rows in a spreadsheet import are skipped and listed (PC-43); the audit log is filtered by date, role, action and item, and analytics are shown by month (PC-44).
- **Rationale:** Points raised while writing user flows batch 3; each decided by the product owner.
- **Consequences:** Register v2.4 (Changes in 2.4): FR-HOME-023, FR-NOTIF-035, FR-FBK-033 note. Domain model v2.1. User flows batch 3 updated.

### DEC-186 — Findings of user flows batch 4 (UF-32, UF-33) and approval of the user flows
- **Date:** 2026-11-28
- **Closes:** — (points to confirm PC-45 to PC-48 of the user flows, batch 4)
- **Decision:** (1) The demonstration dashboard shows an alert only when real air-quality data reaches a threshold; otherwise the team explains the alert in the guided demonstration, since sample or fictitious air-quality values are not allowed (FR-AQ-021, FR-ADM-039); FR-DASH-024 amended (PC-47). (2) Behaviour fixed for the flows, within existing rows: an administrator records the outcome of an abuse case from a fixed list — no action, account suspended, account deleted (PC-45); a sample set is prepared from a template file, validated and previewed before loading, like the school import (PC-46); "End and delete" asks for a confirmation naming the schools and the number of items to be deleted (PC-48). (3) The user flows (`user-flows.md`, 33 flows, 53 screens) are approved as version 1.0.
- **Rationale:** Points raised while writing user flows batch 4; each decided by the product owner.
- **Consequences:** Register v2.5 (Changes in 2.5): FR-DASH-024. User flows v1.0 added to the product documents.

### DEC-187 — Wireframes batches 0 and 1 (shell, school page, public and account screens)
- **Date:** 2026-11-28
- **Closes:** — (findings of the wireframes, batches 0 and 1)
- **Decision:** (1) Wireframes are low-fidelity HTML pages in `docs/product/wireframes/`, drawn at 360 px and 1200 px in a shared shell (band, navigation, user menu, footer); the shell, the school page (including the small location map) and the 19 screens of batch 1 are approved, and every note marked as a layout proposal in them becomes an approved layout. (2) Home order: the pollution banner when shown, air quality, infographic, highlights, about, calls to action; FR-HOME-005 amended. (3) The "Join" call to action is shown to visitors only; FR-HOME-004 amended. (4) Marker colours use four bands of the completion score (1–33 %, 34–66 %, 67–99 %, 100 %), the marker also shows the percentage as text, and a school with no verified group keeps its distinct marker; FR-MAP-006 amended. (5) FR-MAP-016 (several groups: a school must match every selected group; several statuses of one group: any of them) is raised to Must, since FR-MAP-015 needs it. (6) Behaviour fixed within existing rows: a report unpublished by a moderator shows "Unpublished" in "My reports", without a reason or notification; the submitter cannot answer a private reply in the MVP and is pointed to the contact form; a hidden success story shows "This content is no longer available"; resending a rejected report prefills the form and keeps its photos; a hint next to Need and Support says that operators may offer to connect the user with another user; sharing to Zalo without third-party scripts is checked in development, with "Copy link" as the fallback (NFR-009). (7) Account messages stay neutral: after 10 failed sign-ins for an address, the same "too many attempts" message is shown whether or not an account exists, and only a real account receives the notice email; a password reset always gives the same answer, the limit included; changing the email to an address that has an account shows the same neutral answer and sends nothing (NFR-021, `DEC-183` (5)). (8) "My account" shows the account data, roles, linked school, consents (type, date, notice version), the person's own opinions and article ratings, and links to "My reports", "My school" and "Email settings" (FR-ACC-034). (9) When the linked school is removed or deactivated, the alert email opt-in is switched off. (10) In demonstrator mode every existing account can sign in, including team members' own accounts (FR-ACC-032). (11) The sections of the terms of use stay placeholders until the legal text is drafted.
- **Rationale:** Points raised while drawing the wireframes; each decided by the product owner. PRD open question 17 is answered for the home.
- **Consequences:** Register v2.6 (Changes in 2.6): FR-HOME-004, FR-HOME-005, FR-MAP-006, FR-MAP-016; 375 Must rows. PRD v1.3; user flows v1.1 (UF-01, UF-02). Wireframes batches 0 and 1 updated.

### DEC-188 — Wireframes batch 2 (dashboard, "My school" and representative forms)
- **Date:** 2026-11-28
- **Closes:** — (findings of the wireframes, batch 2; two points left from batch 1)
- **Decision:** (1) The 10 screens of batch 2 are approved; their layout proposals become approved layouts; the shared shell gains the notification bell with the unread count (FR-NOTIF-045). (2) Dashboard order: alert banner when shown, links by role, air quality with health text, daily recommendation, response scenario, notifications, linked school; FR-DASH-003 amended; PRD open question 17 is closed. (3) The air-quality monitoring method of the school situation allows on-site, online or both, or none; FR-SCH-016 clarified. (4) Behaviour fixed within existing rows: without a linked school, the daily recommendation is selected from the level of the city headline station (FR-DASH-006, FR-DASH-011); when the value is out of date or missing, the response scenario and the recommendation are hidden and only "No recent data" is shown; an escalated help request can still be withdrawn, which closes the escalation; editing a pending item keeps its place in the review queue (`DEC-157`); article length limits are set in development; the no-personal-data reminder (FR-SUB-023) stays Should, the moderator check (FR-SUB-030) covers the MVP. (5) "My account" always shows a pending new address as "Waiting for confirmation at [address]", even when that address has an account, so the answer stays neutral (FR-ACC-009, `DEC-187` (7)). (6) On phones the filters of the school map are collapsed by default; on wider screens they are open.
- **Rationale:** Points raised while drawing the wireframes; each decided by the product owner.
- **Consequences:** Register v2.7 (Changes in 2.7): FR-DASH-003, FR-SCH-016. PRD v1.4; user flows v1.2 (UF-11). Wireframes batches 1 and 2 updated.

### DEC-189 — Wireframes batch 3 (staff screens)
- **Date:** 2026-11-28
- **Closes:** — (findings of the wireframes, batch 3)
- **Decision:** (1) The 21 staff screens of batch 3 are approved; their layout proposals become approved layouts; staff screens are desktop-first and stay usable at 360 px. (2) An escalated help request can be withdrawn by the requesting representative, which closes the escalation and removes it from the operators' queue; this amends `DEC-168` (4), as `DEC-188` already said; domain model §4.19 and §4.20 amended. (3) FR-SCH-006 (official school code, optional, unique when present) is raised to Must, since the duplicate rule of FR-ADM-027 uses it. (4) NFR-029 (frequent email failures: 5 in one hour or more than 10 % in 24 hours) is raised to Must, since the alert of FR-ADM-049 uses it. (5) Group 1, the response-scenario group, cannot be retired; a reinstated group shows each school's last approved status again; FR-SUB-001 amended. (6) A hidden station can be shown again; while hidden it leaves the public lists and cannot be the headline station; FR-ADM-032 amended. (7) Errata: the school location is optional in the domain model (`DEC-183`); the audit actions include reference-list changes, stations hidden or shown, home content changes, abuse-case outcomes and sample removals; in UF-28 an administrator views but does not correct another person's data (`DEC-156`); UF-31 counts the 14-day help escalation as a reminder, not as a queue mark. (8) Behaviour fixed within existing rows: retired reference-list entries can be reinstated; analytics count help connections as accepted requests, reports handled as reports closed in the month, and the first-reply time as the median number of days from publication to first reply, with snapshot figures taken at the end of the month; a report to follow up is marked overdue only while its first reply is missing; a reopened difficulty report creates a new queue item; staff members who are not the last administrator give up their role from "My account" (FR-ACC-033); in demonstrator mode the representative invitation is hidden, since the role exists only within demonstration sessions (`DEC-115`); an administrator passes on only contact messages in the administrators' queue; an abuse case on a report sent without an account can only end with "No action"; editors see the condition of each recommendation key, read-only; the confirmation through the account's own address is made by email outside the platform and is not recorded; administrators may read review histories and report notes, but the MVP has no dedicated screen for it; Need and Support users are shown to operators by display name; backups and uptime are watched in the host's tools.
- **Rationale:** Points raised while drawing the staff wireframes; each decided by the product owner. Point (2) corrects a proposal made without checking `DEC-168`.
- **Consequences:** Register v2.8 (Changes in 2.8): FR-SCH-006, NFR-029, FR-SUB-001, FR-ADM-032; 377 Must rows. Domain model v2.2. PRD v1.5; user flows v1.3 (UF-26, UF-28, UF-31). `DEC-168` annotated. Wireframes batches 1 to 3 updated.

### DEC-190 — Wireframes batch 4 (demonstrator mode) and approval of the wireframes
- **Date:** 2026-11-28
- **Closes:** — (findings of the wireframes, batch 4)
- **Decision:** (1) The two screens of batch 4 (Demonstration session, Sample items) are approved; they exist only in demonstrator mode, and their layout proposals become approved layouts. (2) Sample recommendations are sample wordings, labelled "Sample", for the existing recommendation keys fixed in the software (FR-ADM-019); no key is added. (3) Removing sample items together removes every item labelled Sample, whether loaded as a set or created by staff (FR-ADM-038). (4) A test representative is not removed during a demonstration session; the role ends with the session (FR-ADM-034, FR-ADM-035). (5) The wireframes of the 53 screens (`docs/product/wireframes/`) are approved as version 1.0.
- **Rationale:** Points raised while drawing the last batch; each decided by the product owner.
- **Consequences:** Wireframes v1.0; README updated. No register change.

### DEC-191 — Architecture decision records, batch A (foundations)
- **Date:** 2026-11-28
- **Closes:** — (architecture decision records, batch A)
- **Decision:** (1) ADR 0002: one Spring Boot backend organised as a modular monolith, one package per functional area of the register; a monorepo with `backend/`, `frontend/`, `docs/` and `.github/`; a JSON API under `/api` whose OpenAPI description is generated from the backend, committed and checked for drift in CI, and from which the frontend client is generated. The code of the discarded implementation is not carried over to the rewrite branch; it stays in the git history. ADR 0001 is superseded. (2) ADR 0003: the Angular application is a single-page application served by the backend on the same origin as the API, in one container image; `X-Robots-Tag: noindex` follows demonstrator mode at runtime; shared-link previews are generic and carry the demonstrator label; server-side rendering is revisited at the pilot. (3) ADR 0004: PostgreSQL with Flyway migrations, no Redis; Vietnamese order through the ICU collation, diacritic-free search through normalised copies computed in Java, nearest station computed in Java without PostGIS, instants stored in UTC and shown in Hanoi time. (4) ADR 0006: scheduled jobs run inside the backend with a lock in PostgreSQL and a recorded run per execution; missed runs are not replayed; the host must keep the backend always on. (5) ADR 0005 (storage of uploaded files) stays proposed and is decided with the hosting ADR (0007), once the host's storage prices are known.
- **Rationale:** Small team and a budget of about 5–10 USD a month: one service, one database, one backup; requirements NFR-023, NFR-033, NFR-048, FR-AQ-016, FR-ADM-048 and NFR-038 met without extra services.
- **Consequences:** ADRs 0002, 0003, 0004 and 0006 accepted; `DEC-124` annotated (no Redis). No register change. Requirements for the hosting ADR: an always-on backend, a managed PostgreSQL with ICU collations, in the Singapore region.

### DEC-192 — Architecture decision records, batch B (hosting and email)
- **Date:** 2026-11-28
- **Closes:** — (architecture decision records, batch B; ADR 0005 left open by `DEC-191`)
- **Decision:** (1) ADR 0007: the platform is hosted on Railway (Hobby plan), region Southeast Asia (Singapore), in one project with a `production` and a `staging` environment, each with its own database; staging is deployed when needed; pull-request environments are CI checks against a throw-away database and are not deployed (clarifies NFR-036). Daily backups (kept 6 days) and weekly backups (kept 27 days); the privacy notice states backups kept up to 27 days; one restore tested before go-live. Spending alert at 16 USD and hard limit at 20 USD a month (NFR-040). Monitoring by the platform's own notifications and an external uptime check of a health endpoint, with no third-party error tracking. (2) ADR 0005: uploaded files are stored in PostgreSQL during the demonstrator, revisited at the pilot or above 2 GB. (3) ADR 0008: email is sent by Scaleway Transactional Email (Paris), from a no-reply address on the team's domain with SPF, DKIM and DMARC, through an outbox and one email component that applies the blocked list, the allow-list and the recipient's settings; bounces and spam reports are read from the provider's API every 15 minutes.
- **Rationale:** Research of providers on 2026-11-28 (sources in the ADRs): Railway is the only finalist meeting Singapore, always-on, backups and the budget (about 9–13 USD a month) with a spending limit; Scaleway keeps all data in the EU, adds no tracking and is free at the demonstrator's volume.
- **Consequences:** ADRs 0005, 0007 and 0008 accepted; `DEC-120`, `DEC-126` and `DEC-130` annotated; register 2.9 (notes on NFR-005, NFR-032, NFR-036). To check at set-up: Singapore on a Hobby account, the `vi-x-icu` collation, Railway's log retention (NFR-012), Scaleway's bounce fields.

### DEC-193 — Architecture decision records, batch C (sessions and cookies)
- **Date:** 2026-11-28
- **Closes:** — (architecture decision records, batch C; cookie set-up left open by `DEC-180`)
- **Decision:** (1) ADR 0009: sessions keep the JWT design of NFR-018 — a 15-minute JWT access token and a rotating, opaque refresh token stored as a hash in PostgreSQL, both in HttpOnly, Secure, `SameSite=Lax` cookies on the platform's single origin, with CSRF protection and no cross-origin requests; the token version is checked against PostgreSQL on every request (NFR-019). Server-side sessions were compared and not chosen. (2) Lifetimes: with "remember me" a session ends 30 days after sign-in; without it, the cookies end with the browser and the session ends after 24 hours without activity; staff sessions end 12 hours after sign-in or after 2 hours without activity. (3) The ADR step is complete: ADRs 0002 to 0009 accepted.
- **Rationale:** The product owner kept the agreed requirement; the 30 days counted from sign-in limit the life of a stolen refresh token; the 24-hour limit covers phone browsers that are rarely closed.
- **Consequences:** ADR 0009 accepted; register 2.10 (NFR-018 clarified); `DEC-124` annotated. Next: a new MVP and roadmap for the rewrite (`DEC-170`).

### DEC-194 — Roadmap of the rewrite
- **Date:** 2026-11-28
- **Closes:** — (new MVP and roadmap for the rewrite, `DEC-170`)
- **Decision:** (1) The roadmap (`docs/product/roadmap.md`) is approved as version 1.0: nine phases P0 to P8 ordered by dependencies, 41 work packages R-01 to R-41, every one of the 377 Must rows assigned to exactly one package, no dates; every phase is deployed to staging and shown to the product owner; production is deployed once, at the end of P8 (R-41), after the go-live checklist (NFR-037); a full Definition of Done applies to every package. It replaces `mvp-roadmap.md`. (2) The points Q-01 to Q-18 are decided as written in the roadmap's last section, in particular: demonstrations of P3 to P7 on staging run with demonstrator mode off, on fictitious schools with clearly invented names and team addresses only (Q-01); the team domain is registered at the start of P1 (Q-15); the WAQI notification is updated for the rewrite and sent before air-quality data reaches staging (Q-02, FR-AQ-007); the demonstrator wards / communes and the six VN_AQI bands of Decision 1459 are decided before P2 (Q-05, Q-07) and the daily-recommendation rule table before P4 (Q-08); real texts follow a content track kept by the product owner (Q-09); a draft privacy notice on staging, the final one before production (Q-11); token, email-log, alert-log and server-log clean-up run in every mode, content retention periods only with demonstrator mode off (Q-10); breached passwords are checked against a list bundled with the backend (Q-14). (3) The rewrite is built on a branch `rewrite` created from the documentation branch, with Maven and Java 25 (LTS) for the backend; the branches are pushed to GitHub when the first package (R-01) is built.
- **Rationale:** Owner's choices of 2026-11-28 (phases by dependencies, staging per phase, production once, full traceability, development mostly by the owner with Claude).
- **Consequences:** Roadmap 1.0; the Confirmation lines of ADR 0006 and ADR 0007 amended (Q-06); PRD 1.6 and user flows 1.4 cite register 2.10 (Q-17); PRD open question 10 closed. Next: P0, package R-01.

### DEC-195 — Design completion before phase P1; hosting reopened
- **Date:** 2026-12-05
- **Closes:** — (review of the process against the plan agreed on 2026-11-27)
- **Decision:** (1) Coding stops after phase P0 until a design phase **D** is complete. The plan of 2026-11-27 included the API contract (OpenAPI) and the physical schema; the plan of 2026-11-23 included a test plan; none was written, and no visual design step existed. Phase D, in this order: **D-1** physical database schema for the whole domain model; **D-2** design system and high-fidelity mockups of the key screens (Home, School map, School page, Personal dashboard and one form), at 360 px and 1200 px; **D-3** test plan; **D-4** API contract (OpenAPI) for phase P1, after which each phase's contract is designed one phase ahead. (2) The product owner reviews and approves the mockups; no review by outside users is planned, which is recorded as a risk. (3) The MVP stays the 377 Must rows (`DEC-170`, `DEC-194`). (4) Hosting moves to Google Cloud Platform (the product owner has credits); a new ADR superseding ADR 0007 is written and accepted before phase P1 is coded; until then packages are shown to the product owner locally. The Railway set-up of R-02 was removed. (5) R-03 keeps its structure and accessibility; its colours and font are replaced by the outcome of D-2. (6) Packages are built one at a time: a package is merged before the next one starts. Pull requests are merged by rebase, since the repository allows no merge commits.
- **Rationale:** Review with the product owner of the process followed since 2026-11-23: database, API and visual design are the foundations most costly to change once code depends on them.
- **Consequences:** Roadmap 1.1 (phase D, §2.2 and §3); ADR 0007 marked under revision. Next: D-1.

### DEC-196 — Physical database schema approved (D-1)
- **Date:** 2026-12-05
- **Closes:** — (design phase D, item D-1, `DEC-195`)
- **Decision:** (1) The physical schema (`docs/architecture/database-schema.md`) is approved as version 1.0: 14 conventions and 58 PostgreSQL 18 tables, written and approved in eight batches, each run on PostgreSQL 18 with checks of its rules. (2) The proposals P-1 to P-42 are decided as written in the document, among them: display names of 1 to 50 characters; UUID v7 keys, the account key being its internal identifier; email uniqueness ignoring case; one unsubscribe link per email group; the Hanoi box for school locations; the school duplicate rule enforced by the database; outbox rows deleted at their final outcome and addresses kept as keyed hashes; one foreign key per item table for queue items, reviews and files; an append-only audit log enforced by a trigger; interim air-quality parameters stored and labelled as US AQI sub-indices; rich text as limited Markdown; statuses and scores computed when shown. (3) Tables added to the domain model: `refresh_token`, `email_outbox`, `alert_state` (for `DEC-168`), `shedlock`, `uploaded_file_content` and four link tables (§11 of the document). (4) Each package writes the Flyway migrations of its tables exactly as described; a change to a table is made in the document first.
- **Rationale:** Item D-1 of `DEC-195`; review batch by batch with the product owner.
- **Consequences:** Schema 1.0; roadmap item D-1 done. Next: D-2, the design system and mockups.

### DEC-197 — Test plan approved (D-3)
- **Date:** 2026-12-06
- **Closes:** — (design phase D, item D-3, `DEC-195`)
- **Decision:** (1) The test plan (`docs/architecture/test-plan.md`) is approved as version 1.0. Its levels are unit, integration (on PostgreSQL 18), contract, architecture, permissions, accessibility, end-to-end, manual and security; its rules T-1 to T-9 apply to every package. (2) End-to-end tests use Playwright on Chromium, Firefox and WebKit, at 360 px and 1280 px, on every pull request. (3) Every Must row has at least one check. Tests name their rows (`@Covers`, `[ROW-ID]`), and manual checks are recorded in `docs/qa/manual-checks.md`. A script reports the coverage of the rows; CI fails only for rows of packages marked *Done*. (4) Code coverage is reported, not a gate. (5) The product owner checks real devices and in-app browsers by hand with a checklist (NFR-043). (6) Order inside phase D: D-3 came before D-2 while the product owner prepares the designs (Stitch, Figma); the three images of the discarded code are not used, only its logo.
- **Rationale:** Item D-3 of `DEC-195`; choices of the product owner.
- **Consequences:** Test plan 1.0; roadmap item D-3 done. Next: D-2 once the designs are received.

### DEC-198 — API contract of phase P1 approved (D-4)
- **Date:** 2026-12-06
- **Closes:** — (design phase D, item D-4, `DEC-195`)
- **Decision:** (1) The API contract of phase P1 is approved as version 1.0. It has two parts: `docs/api/README.md` for review and `docs/api/p1.openapi.yaml` for machines. It covers 33 operations in four batches: R-05 registration, R-06 sign-in and sessions, R-07 My account and notifications, R-08 account administration and audit log. (2) Conventions A-1 to A-11 apply to every endpoint of every phase. These include JSON under `/api`, instants in UTC, cookies with CSRF, Problem Details with stable codes, answers that never reveal whether an address has an account, paging, and tokens sent only in request bodies. The one exception is the RFC 8058 one-click unsubscribe. (3) Proposals P-A1 to P-A15 are decided as written, in particular: passwords of 8 to 128 characters; session endpoints under `/api/auth`; the reason for a refused sign-in given only after a correct password; notification texts written by the backend; administrator-only endpoints under `/api/admin`; a test account sets its own password from an emailed link. (4) The email change of the user flow UF-09 step 4 requires the current password (P-A9). (5) When a package is built, the `openapi.json` generated from the code must match this contract. The contract of each later phase is written one phase ahead.
- **Rationale:** Item D-4 of `DEC-195`; review batch by batch with the product owner.
- **Consequences:** API contract 1.0; roadmap item D-4 done. Phase D now waits only for D-2, which needs the product owner's designs. The hosting ADR for Google Cloud Platform comes before P1 is coded.

### DEC-199 — Hosting on Google Cloud Platform (ADR 0010)
- **Date:** 2026-12-06
- **Closes:** — (hosting reopened by `DEC-195`)
- **Decision:** (1) ADR 0010 is accepted and supersedes ADR 0007 (Railway): Cloud Run in `asia-southeast1` scaling to zero, Cloud SQL for PostgreSQL 18 (Enterprise edition, `db-f1-micro`), Cloud Scheduler, Secret Manager, Artifact Registry; one GCP project for staging and one for production (created at go-live); Terraform with its state on the product owner's machine. (2) Backups: 7 automated daily backups and 7 days of point-in-time recovery, stored in Singapore; the privacy notice states backups kept up to 7 days (replaces the 27 days of `DEC-192`). (3) Scheduled work is triggered by Cloud Scheduler through three authenticated job endpoints (every 5 minutes, every hour, every day), amending ADR 0006; emails are sent right after their transaction commits, with retries every 5 minutes and bounces read every hour, amending ADR 0008. (4) The production domain uses Cloud Run domain mapping (Preview), accepted for the demonstrator and revisited at the pilot. (5) The staging database is deleted between demonstrations and re-created empty by Terraform. (6) Monitoring with Cloud Logging (30 days), Error Reporting and a Cloud Monitoring uptime check; a budget alert at 16 USD and a Cloud Run spend cap; deployment from GitHub Actions with Workload Identity Federation. (7) The billing account is upgraded to a paid account before the 90-day trial ends. The cost after the trial is about 13 to 14.5 USD a month, within NFR-040.
- **Rationale:** Research of 2026-12-06 (sources in ADR 0010): the only option within 20 USD a month where Google runs the database, backups and certificates.
- **Consequences:** ADR 0010 accepted, ADR 0007 superseded, ADR 0006 and ADR 0008 amended; register 2.11 (notes on NFR-005 and NFR-032); roadmap: R-02's staging and R-41's production on GCP. To check on staging: the `vi-x-icu` collation, the Java cold start, the price of `db-f1-micro`.

### DEC-200 — Backend of phase P1 before the designs; hosting work paused
- **Date:** 2026-12-06
- **Closes:** — (amends `DEC-195`)
- **Decision:** (1) The backend of phase P1 (R-04 to R-08: migrations, services, API, tests) is coded now, from the approved schema (D-1), API contract (D-4) and test plan (D-3), one package at a time. The screens of these packages, and the colours and font of R-03, are built when the designs of D-2 are approved. (2) Hosting is Google Cloud Platform; no further hosting work (set-up, checks, research) is done until the product owner opens that phase. Packages are run and shown locally (Docker image, Mailpit for emails); the set-up checks that need the cloud, a domain or an email provider are done in that phase. The staging infrastructure already merged (R-02, `infra/gcp`) stays in the repository unused. (3) A package whose backend is built shows "Backend done; screens wait for D-2" in the roadmap; it is *Done* when its screens are built and its "Done when" is shown.
- **Rationale:** The product owner, 2026-12-05 and 2026-12-06: code comes first; the hosting platform is known (GCP) and is not studied further before its phase. The backend depends only on documents already approved.
- **Consequences:** `DEC-195` (1) and (4) amended; roadmap 1.6 (phase D note, §2.2). Next: R-04 backend.

### DEC-201 — API contract of phase P2 approved; VN_AQI levels (Q-07)
- **Date:** 2026-12-07
- **Closes:** — (roadmap Q-07; contract of phase P2, `DEC-195` "one phase ahead")
- **Decision:** (1) The API contract of phase P2 (`docs/api/p2.md`, `docs/api/p2.openapi.yaml`) is approved as version 1.0: 20 operations for R-09 to R-12, written and approved in three batches, decisions P-B1 to P-B19 as written there — among them a CSV (UTF-8) school import in two calls, preview then import, all or nothing for invalid rows and duplicates skipped; one air-quality value shape decided by the server; every map school returned at once; public levels, map and school page. (2) **Q-07:** the six VN_AQI levels are those of Table 1 of Decision 1459/QĐ-TCMT (12 November 2019, §1.4): 0–50 Tốt, 51–100 Trung bình, 101–150 Kém, 151–200 Xấu, 201–300 Rất xấu, 301–500 Nguy hại, with the RGB codes of the decision (0;228;0, 255;255;0, 255;126;0, 255;0;0, 143;63;151, 126;0;35); the US AQI categories are those of the US EPA. (3) Level colours are the official codes; the design system (D-2) makes them readable (level name always written, dark text on light colours, borders) instead of changing them (P-B19). The table is checked against the official PDF of the Vietnam Environment Administration before R-10 is coded.
- **Rationale:** `DEC-195`: each phase's contract before its code; Q-07 had to be decided before P2. The levels come from the decision itself.
- **Consequences:** Schema 1.2 (§6.4 colour rule, P-23); roadmap 1.7 (Q-07 decided). Still needed before P2 is coded: the demonstrator wards / communes and the school spreadsheet (Q-05, product owner); the WAQI notification before R-10 reaches staging (Q-02).

---

*Template:*

```markdown
### DEC-nnn — <title>
- **Date:** YYYY-MM-DD
- **Closes:** ISS-nnn
- **Decision:** …
- **Rationale:** …
- **Consequences:** …
```
