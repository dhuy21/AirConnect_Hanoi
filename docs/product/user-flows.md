# User flows — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.4 | Product owner | 2026-11-28 |

This document describes, step by step, how people use AirConnect Hanoi to
reach their goals: 33 flows covering every MVP user story of the PRD. It turns the user stories of the [PRD](prd.md) (v1.1) into
flows that design and development can follow. Sources: the PRD, the
[requirements register](requirements-register.md) (v2.10), the
[roles and permissions](roles-and-permissions.md) matrix (v2.0) and the
[domain model](domain-model.md) (v2.2). The register is the source of truth:
every step cites the rows it follows, and a flow never adds behaviour that the
register does not state, except behaviour fixed by the product owner in the
[decision log](decision-log.md) (v2.13), cited as `DEC-nnn`. Where a flow needs
something the documents leave open, it is listed under "Points to confirm".

**Conventions**

- Flows are numbered UF-01 to UF-33. They were written in four batches and
  approved with `DEC-183` to `DEC-186` (amended by `DEC-187` to `DEC-189`); UF-32 and UF-33 exist only in
  demonstrator mode.
- The main path describes the real product, with demonstrator mode off
  (SC-6, FR-ACC-038). Steps that differ in demonstrator mode are listed
  under "In demonstrator mode".
- Screen names are in **bold**. A step that happens outside a screen names
  *Email* (a message the person receives) or *System* (work done without a
  screen, or by another actor).
- "Rep" means school representative.
- The "Rows" column cites register rows. Main-path steps cite Must rows only;
  a row marked "(Later)" is a Should or Could row, shown for information.
- Diagrams show the main path and the main decisions only.

---

## 1. Flow index

| ID | Flow | Actor | PRD stories | Status |
|---|---|---|---|---|
| UF-01 | Check the city's air quality on the home | Visitor | M1 1–5; AQ 1–4 | Approved |
| UF-02 | Find a school on the map and open its page | Visitor | M2 1–7; M7 2 | Approved |
| UF-03 | Read and share a handbook article | Visitor | M3 1, 2, 8 | Approved |
| UF-04 | Submit a feedback report and follow it | Visitor / general user | M4 1, 7 | Approved |
| UF-05 | Browse published feedback reports | Visitor | M4 3 | Approved |
| UF-06 | Send a contact message, including "school wishing to take part" | Anyone | M4 9; M1 6 | Approved |
| UF-07 | Register and verify the email address (16+) | Person | ACC 1 | Approved |
| UF-08 | Sign in, sign out, reset a forgotten password | User | ACC 2; M1 7; M6 1; NOTIF 2 | Approved |
| UF-09 | View my data, change email or password, delete my account | User | ACC 3; NOTIF 2 | Approved |
| UF-10 | Read notifications and set email preferences | User | NOTIF 1, 4, 6; M6 9 | Approved |
| UF-11 | Link a school and follow it on the dashboard | General user | M2 8; M6 2–8 | Approved |
| UF-12 | Give an opinion or flag a report; rate an article | User | M4 4; M3 7 | Approved |
| UF-13 | Invite and onboard a school representative | Administrator → Rep | ACC 5; ADM 4 | Approved |
| UF-14 | Complete the school situation and send a submission | Rep | M5 1–3 | Approved |
| UF-15 | Follow review outcomes, edit and resend | Rep | M5 4; NOTIF 3 | Approved |
| UF-16 | Propose a change to the school record | Rep | M5 7 | Approved |
| UF-17 | Submit an article or a success story | Rep | M3 5, 6 | Approved |
| UF-18 | Publish a help offer | Rep | M7 1 | Approved |
| UF-19 | Ask for help, answer a request, exchange contacts | Rep ↔ Rep | M7 3–5, 7 | Approved |
| UF-20 | Step down as representative / suspended user asks for deletion | Rep or user → Administrator | ACC 6 | Approved |
| UF-21 | Moderate a feedback report and handle flags | Moderator | M4 2; ADM 2 | Approved |
| UF-22 | Review submissions, record changes and success stories | Moderator | M5 5, 6 | Approved |
| UF-23 | Follow up a feedback report until it is closed | Operator | M4 5, 6; ADM 2 | Approved |
| UF-24 | Connect a "Need" user with a "Support" user | Operator | M4 8 | Approved |
| UF-25 | Follow up difficulty reports | Operator | M5 8 | Approved |
| UF-26 | Handle a help escalation | Rep → Operator | M7 6 | Approved |
| UF-27 | Write, publish and update articles and the infographic; expert-review label | Editor / Administrator | M3 3, 4; ADM 7; M1 8 | Approved |
| UF-28 | Manage accounts and staff roles; suspend, reinstate, delete | Administrator | ACC 4; ADM 3; NOTIF 2 | Approved |
| UF-29 | Manage school records, spreadsheet import, reference lists, about block | Administrator | SCH 1–2; ADM 5 | Approved |
| UF-30 | Monitor: analytics, CSV export, status page, audit log | Administrator / Operator | ADM 8, 9 | Approved |
| UF-31 | Work through my staff queue | Staff | ADM 1; NOTIF 5 | Approved |
| UF-32 | Prepare the demonstrator: test accounts, sample set | Administrator | ACC 7, 8 | Approved |
| UF-33 | Run a live demonstration session and end it | Administrator + partner reviewer | ADM 6; SCH 3; M7 8; M6 10; NOTIF 7 | Approved |

There is no flow for the hourly air-quality fetch (AQ 5): it is a system
process, shown as notes inside the flows that display air quality.
Switching demonstrator mode (ACC 8) is a configuration setting: it is the
first step of UF-32, and its effects appear as "In demonstrator mode" notes
in each flow. Every MVP user story of the PRD (v1.1) belongs to at least one
flow in this index.

---

## 2. UF-01 — Check the city's air quality on the home

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Visitor (also any signed-in person) | Know today's air quality in Hanoi and what it means for children | Site address; "Home" in the navigation; a shared link | None; no account needed | FR-HOME-001, FR-HOME-011, FR-HOME-012, FR-HOME-014, FR-AQ-019, FR-AQ-020, FR-AQ-021, FR-AQ-025, FR-AQ-026, FR-HOME-016, FR-HOME-018 to FR-HOME-020 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Home** | Opens the site. | Shows the home, the same for everyone except that "Join" is shown to visitors only, without sign-in. The navigation offers Home, School map, Handbook, Feedback board, "Sign in" and "Join". Sections appear in this order: banner when shown, air quality, infographic, highlights, about, calls to action (the steps below follow the blocks, not their order). | FR-HOME-001, FR-HOME-004, FR-HOME-005, FR-HOME-006, DEC-187 |
| 2 | **Home** | — | If the headline station is at the fourth level of its index or worse (VN_AQI ≥ 151, US AQI ≥ 151), shows a banner at the top of the home, above all other content, with that index's health text. | FR-HOME-014 |
| 3 | **Home** | Reads the about block. | Presents an independent platform developed by a student team, grown out of research on air pollution in Hanoi in 2025, without naming any partner. | FR-HOME-007, FR-HOME-010 |
| 4 | **Home** | Reads the air-quality block. | Shows as headline the named station with the highest up-to-date value, with its level (label and colour in its own index), source, index, time of measurement in Hanoi time and health text; then the list of stations, highest to lowest. | FR-AQ-019, FR-HOME-011, FR-HOME-012, FR-AQ-004, FR-AQ-012, FR-AQ-025, FR-AQ-026, NFR-049 |
| 5 | **Home** | — | Labels values from the interim source "US AQI — AQICN", never converted, with the attribution of WAQI and the originating agency. | FR-AQ-002, FR-AQ-003, FR-AQ-006 |
| 6 | **Home** | Reads the infographic; may follow "read more". | Shows one infographic block on three points, with its sources, labelled "Draft — not yet reviewed by experts" until reviewed, linking to the **Handbook**. | FR-HOME-016, FR-HOME-017 |
| 7 | **Home** | Reads the highlights. | Shows up to three solution groups newly *implemented (verified)* in the last 30 days, up to three latest articles and up to three featured feedback reports; never selects or orders schools by completion score. | FR-HOME-018, FR-HOME-019, FR-HOME-020, FR-HOME-021 |
| 8 | **School page**, **Article page** or **Feedback report page** | Opens a highlight or a navigation entry. | Opens the item; the flow continues in UF-02, UF-03 or UF-05. | FR-HOME-018, FR-HOME-019, FR-HOME-020 |

*System note.* Air-quality data is fetched at least hourly; each station shows
its latest hourly value (FR-AQ-008). Values from different sources are never
combined (FR-AQ-005). The home does not refresh by itself: a new value appears
when the page is opened again, and the time of measurement is always shown
(FR-AQ-012, DEC-183 (4)).

**Alternative and error paths**

- **A1** (step 4) The highest station's value is out of date (older than
  2 hours): the headline is the highest up-to-date station; out-of-date
  stations stay greyed in the list, with their time and without level colour
  or health text (FR-AQ-019, FR-AQ-020, FR-HOME-013). Rejoins step 6.
- **A2** (steps 2 and 4) No recent data at all: the block shows "No recent
  data" instead of values, and no banner is shown (FR-AQ-021, FR-HOME-014).
  Rejoins step 6.
- **A3** (step 7) A highlights section has nothing to show: it shows a short
  empty-state message (FR-HOME-022). Rejoins step 8.
- **A4** (step 8) The visitor wants to react to a featured report: they must
  sign in first (FR-HOME-020, FR-ACC-002); continues in UF-08, then UF-12.
- **A5** (step 1) A signed-in person opens the home from the navigation: the
  same home is shown; the navigation offers "Dashboard" instead of "Sign in"
  and "Join" (FR-HOME-003, FR-HOME-006).

**In demonstrator mode**

- Every page shows the band "Demonstrator — sample content, forms limited to
  test accounts" (NFR-055).
- The about block also shows "Demonstrator — some content is sample or
  draft" (FR-HOME-007).
- The school highlights are always empty, also during a live demonstration,
  and show the empty-state message (FR-HOME-018, FR-HOME-022).
- No statistics are shown (FR-HOME-024, Later).

**End states**

- The visitor knows the current level and its meaning for children.
- The visitor moves on to the map, the handbook or the feedback board.

```mermaid
flowchart TD
  A["Visitor opens the Home"] --> B{"Headline at fourth level or worse?"}
  B -->|"yes"| C["Banner with health text at top"]
  B -->|"no"| D["About block"]
  C --> D
  D --> E{"Up-to-date data available?"}
  E -->|"yes"| F["Headline station, level, source, index, time, health text"]
  E -->|"no"| G["No recent data"]
  F --> H["Station list, out-of-date values greyed"]
  G --> I["Infographic with draft label"]
  H --> I
  I --> J{"Highlights to show?"}
  J -->|"yes"| K["Up to three items per highlight"]
  J -->|"no"| L["Empty-state message"]
  K --> M["Opens school page, article or report"]
  L --> M
```

---

## 3. UF-02 — Find a school on the map and open its page

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Visitor | Find a school and see which solution groups it has implemented, its completion score and the air quality near it | "School map" in the navigation; a highlight on the **Home**; a shared school address | None | FR-MAP-001, FR-MAP-004, FR-MAP-006 to FR-MAP-009, FR-MAP-011, FR-MAP-013, FR-MAP-015, FR-MAP-019 to FR-MAP-022, FR-MAP-025, FR-HELP-002 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **School map** | Opens the school map. | Shows each participating school as a marker at its location (deactivated schools are not shown), the map attribution, the notice that the map shows participating schools only, is not a complete list and is run by an independent platform, and a legend. Next to the map, a list of the matching schools with the number of results, sorted by name (A→Z). | FR-MAP-001, FR-MAP-002, FR-MAP-004, FR-MAP-008, FR-MAP-009, FR-MAP-011, FR-SCH-009, DEC-183 |
| 2 | **School map** | Reads the markers and the legend. | Colours each marker by completion score, with a distinct "No verified group yet" marker, in a palette clearly different from the pollution-level colours; colour is never the only signal. | FR-MAP-006, FR-MAP-007, FR-MAP-008, NFR-042 |
| 3 | **School map** | Searches by name, address or ward / commune, with or without diacritics. | Narrows the list and the markers to the matching schools. | FR-MAP-013, NFR-048 |
| 4 | **School map** | Filters by solution group and group status, possibly several groups. | Updates the list, its count and the markers; with several groups, a school must match every selected group, and several statuses of one group match any of them. | FR-MAP-015, FR-MAP-016 |
| 5 | **School page** | Selects a school in the list or on the map. | Opens the school's public page, which has its own shareable address. | FR-MAP-019 |
| 6 | **School page** | Reads the school's information. | Shows name, address, ward / commune, level, ownership type, location and, when available, the school's general email and phone, and the completion score "x of y groups verified (z %)", or "No verified group yet" when x is 0. | FR-MAP-020, FR-SCH-021, FR-SCH-022 |
| 7 | **School page** | Reads each solution group. | Shows, for each current group, its group status, the date of its last approved update and, for *implemented (verified)* groups, the approved note and attachments, with links to related handbook articles; shows only verified information. | FR-MAP-021, FR-SUB-015, FR-SUB-017, FR-HBK-002, FR-MAP-025 |
| 8 | **School page** | Reads help offers and success stories. | Shows each approved help offer next to its group, and the school's approved success stories, while the group is current and verified. | FR-HELP-002, FR-HBK-018 |
| 9 | **School page** | Reads the air-quality block. | Shows the nearest monitoring station (name, type, distance) and its latest hourly value, labelled with source, index and time, with the health text of its index; never presented as measured at the school. | FR-MAP-022, FR-AQ-014, FR-AQ-017, FR-AQ-025, FR-AQ-026 |
| 10 | **School page** or **Article page** | Copies the page address, or opens a related article. | Keeps the address stable for sharing; an article opens as in UF-03. | FR-MAP-019, FR-HBK-002 |

**Alternative and error paths**

- **A1** (steps 3–4) No school matches: the list shows zero results
  (FR-MAP-009); the wording is set with the wireframes (DEC-183 (5)). Rejoins step 3.
- **A2** (step 9) The nearest station is more than 10 km away: a warning
  says it may not reflect conditions at the school (FR-AQ-015). Rejoins
  step 10.
- **A3** (step 9) The station's value is older than 2 hours: it is greyed,
  with its time, without level colour or health text; no other station
  replaces it (FR-AQ-020). With no recent data: "No recent data"
  (FR-AQ-021). Rejoins step 10.
- **A4** (step 5) A signed-in general user can set this school as their
  linked school from the page (FR-MAP-026); continues in UF-11.
- **A5** (step 5) The school's own representative sees a shortcut to "My
  school" (FR-MAP-027); continues in UF-14. A representative of another
  school sees "Ask for help" on verified groups (FR-HELP-005); continues in
  UF-19.
- **A6** (step 1) On a phone the map page keeps its list and filters; with
  a keyboard, the list is the alternative to the map (NFR-043, NFR-042).
- **A7** (steps 1 and 9) The school has no location: it is listed but has no
  marker on the map; its page shows "Location not available" and no nearest
  station (DEC-183 (4), FR-AQ-014).
- **E1** (step 5) The address of a deactivated school is opened: the page
  shows "This content is no longer available" with a link to the list, without a reason (DEC-183 (4)).

**In demonstrator mode**

- The map shows the real schools of the selected wards / communes although
  they have no representative (FR-SCH-024, FR-ADM-028); every solution group
  shows *not reported*, so every school shows "No verified group yet"
  (FR-SCH-023).
- Each real school is labelled "Public information only — this school does
  not report on the platform" (FR-MAP-005).
- Data of a live demonstration is shown only to the session's test accounts
  and to staff; visitors see the school as before (FR-ADM-036).

**End states**

- The visitor has seen the school's verified progress and the air quality
  near it.
- The person continues to link the school (UF-11), work on it (UF-14) or ask
  it for help (UF-19).

*Later:* sorting the list by distance from the shared location, once
"locate me" is built (FR-MAP-011, FR-MAP-014); further filters,
marker clusters, popups,
card and marker highlighting, "locate me" and a group link that opens the
filtered map (FR-MAP-003, FR-MAP-010, FR-MAP-014, FR-MAP-017, FR-MAP-018,
FR-MAP-023, FR-MAP-024).

```mermaid
flowchart TD
  A["Visitor opens the School map"] --> B["Markers, legend, notice, list A to Z"]
  B --> C["Search or filter by group and status"]
  C --> D{"Any school matches?"}
  D -->|"no"| E["Zero results"]
  E --> C
  D -->|"yes"| F["Selects a school"]
  F --> G["School page: information and completion score"]
  G --> H["Groups, verified notes, help offers, success stories"]
  H --> I{"Recent value at nearest station?"}
  I -->|"yes"| J["Value, level, source, index, time, health text"]
  I -->|"no"| K["Greyed value or No recent data"]
  J --> L{"Station farther than 10 km?"}
  L -->|"yes"| M["Distance warning"]
  L -->|"no"| N["Shares the page or opens an article"]
  M --> N
  K --> N
```

---

## 4. UF-03 — Read and share a handbook article

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Visitor | Read clear guidance and share it | "Handbook" in the navigation; "read more" on the infographic; a highlight on the **Home**; a related-article link on a **School page**; a shared link | None | FR-HBK-001, FR-HBK-003, FR-HBK-009, FR-HBK-013, FR-HBK-018, FR-HBK-023 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Handbook** | Opens the handbook. | Shows the published articles of the five types — implementation guide, research summary, policy summary, FAQ, checklist — newest first, and the "Success stories" list. | FR-HBK-001, DEC-183 |
| 2 | **Article page** | Opens an article. | Shows title, summary, body with illustrations, type, related solution groups, credit (school name, "Editorial team" or source organisation), published and last-updated dates, references and its label when applicable. | FR-HBK-003, FR-HBK-009, FR-HBK-002 |
| 3 | **Article page** | — | For a health-related article, shows "Draft — not yet reviewed by experts" until an administrator records the expert review; then shows the expert's name, qualification and the date. | FR-HBK-013, FR-ADM-017 |
| 4 | **Article page** | Reads the rating. | Shows the average rating and the number of ratings. | FR-HBK-020 |
| 5 | **Article page** | Shares the article by copying the link, or to Facebook or Zalo. | Gives the article's own address; share buttons are plain links with no third-party scripts. | FR-HBK-023, NFR-009 |
| 6 | **Success story page** | Opens a story from the "Success stories" list. | Shows the school's story, with its own shareable address, without star ratings or comments. | FR-HBK-018, FR-HBK-021, FR-HBK-022, FR-HBK-023 |

There are no comments on articles or success stories (FR-HBK-022).

**Alternative and error paths**

- **A1** (step 4) The visitor wants to rate the article: they must sign in
  (FR-ACC-002, FR-HBK-020); continues in UF-08, then UF-12.
- **A2** (step 1) A type has no published article yet: an empty-state
  message is shown; its wording is set with the wireframes (DEC-183 (5)).
- **E1** (step 2) The address of an unpublished article is opened: the page
  shows "This content is no longer available" with a link to the list, without a reason (DEC-183 (4)).

**In demonstrator mode**

- Summaries of real sources are labelled "Draft — not yet reviewed by
  experts" and fictitious examples "Sample"; no fictitious content is
  attributed to a real school (FR-HBK-014).
- Success stories exist only during a live demonstration and are deleted
  afterwards (FR-HBK-019).

**End states**

- The visitor has read the article or story and may have shared it.

*Later:* searching and filtering articles, and links from research and
policy summaries to their original text (FR-HBK-004, FR-HBK-005).

```mermaid
flowchart TD
  A["Visitor opens the Handbook"] --> B["Articles by type and Success stories list"]
  B --> C{"Article or success story?"}
  C -->|"article"| D["Article page with credit and dates"]
  C -->|"story"| E["Success story page"]
  D --> F{"Health-related and not reviewed?"}
  F -->|"yes"| G["Draft label shown"]
  F -->|"no"| H["Rating average and count"]
  G --> H
  H --> I{"Wants to rate?"}
  I -->|"yes"| J["Sign in, then rate"]
  I -->|"no"| K["Shares by link, Facebook or Zalo"]
  E --> K
```

---

## 5. UF-04 — Submit a feedback report and follow it

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Visitor or general user | Report a pollution cause around a school or a difficulty, and know what happens to it | **Feedback board**; "My reports" on the **Personal dashboard** | None; an account is optional | FR-FBK-001 to FR-FBK-005, FR-FBK-008 to FR-FBK-010, FR-FBK-021, FR-FBK-024, FR-NOTIF-025, FR-NOTIF-027, FR-ADM-012 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Feedback report form** | Opens the form from the **Feedback board**. | Shows the fields: category (pollution cause around a school, with its type, or difficulty in implementing a solution), title, description, ward / commune, and optionally a related school, the date observed and up to three photos; reminds not to name individuals or include personal data; asks for no "pupil / teacher / admin" capacity. | FR-FBK-001, FR-FBK-002, FR-FBK-003, FR-FBK-005 |
| 2 | **Feedback report form** | A visitor may enter an email address. | Shows that the address is optional and visible to operators only, and advises people under 16 to ask a parent or teacher to submit, or to leave no contact. | FR-FBK-004 |
| 3 | **Feedback report form** | Writes in Vietnamese or English and adds photos. | Accepts JPEG, PNG and WebP images up to 5 MB; removes image metadata, including location; keeps photos private until approved. | FR-FBK-007, NFR-023, NFR-008 |
| 4 | **Feedback report form** | Sends the report. | Validates the input on the server, applies the rate limit and the honeypot field, stores the report as pending with the time sent, and links it to the account when signed in; the account stays hidden from staff. | NFR-025, NFR-021, FR-FBK-030, FR-FBK-023, FR-FBK-033 |
| 5 | *Email* | — | A visitor who left an email receives an acknowledgment of receipt, before moderation. | FR-NOTIF-025 |
| 6 | *System* | A moderator checks the report (UF-21). | Publishes it, or rejects it with a reason. | FR-FBK-006, FR-FBK-008 |
| 7 | **Feedback report page** | — | Publishes the report labelled "Unverified report", with the follow-up status *received*. A visitor is emailed the publication notice, which links to the report; an account submitter is told in the list. | FR-FBK-009, FR-FBK-020, FR-NOTIF-025, FR-NOTIF-027, DEC-183 |
| 8 | **My reports** | A signed-in submitter opens "My reports" from the dashboard. | Shows the person's own reports, their follow-up statuses and private replies. | FR-FBK-024, FR-DASH-002 |
| 9 | *Email* or **My reports** | An operator sends a private reply (UF-23). | A visitor receives the reply by email (text included); an account submitter is told in the list and by email and reads it in "My reports". | FR-FBK-021, FR-NOTIF-007, FR-NOTIF-025, FR-NOTIF-027 |
| 10 | *Email* | An operator closes the report as resolved or cannot be resolved now. | A visitor receives a final message saying the report is closed and the address will be deleted; the address is deleted and nothing more is sent to it. | FR-ADM-012, FR-NOTIF-025, FR-NOTIF-026 |

**Alternative and error paths**

- **A1** (step 2) The visitor leaves no email: no message is sent; the
  visitor can follow the report only on the public board (FR-FBK-004,
  FR-FBK-011). After sending, every submitter sees on screen that the report
  will be checked before publication (DEC-183 (4)).
- **A2** (step 6) The report is rejected: a visitor who left an email
  receives the reason by email; an account submitter is told in the list and
  by email, with a link to the reason; the report is closed. The person may
  send it again as a new report, which may be prefilled (FR-FBK-010,
  FR-NOTIF-025, FR-NOTIF-027, FR-ADM-010, FR-ADM-012). Ends.
- **A3** (step 7) The report is featured in the home highlights: an account
  submitter is told in the list (FR-NOTIF-027). Rejoins step 8.
- **A4** (step 9) The visitor wants to answer a reply: they use the contact
  form (FR-NOTIF-025); continues in UF-06.
- **A5** (after step 7) A moderator unpublishes the report: it is closed for
  good (FR-ADM-053). The submitter is not told (DEC-183 (4)).
- **E1** (step 4) A required field is missing, or a photo has a wrong type or
  size: the report is not sent (NFR-025, NFR-023); the wording is set with the wireframes (DEC-183 (5)).
  Rejoins step 1.
- **E2** (step 4) More than 5 reports in one hour from the same network
  address: the report is refused (NFR-021); the wording is set with the wireframes (DEC-183 (5)). Ends.
- **E3** (steps 5, 7, 9, 10) An email to the visitor bounces or is marked as
  spam: the address is blocked and nothing more is sent to it (NFR-028).

**In demonstrator mode**

- The form is usable by test accounts only; without signing in, a report is
  accepted only with an email address on the team's allow-list; anyone else
  sees "Demonstrator — forms are limited to test accounts" (NFR-001).
- Emails go only to addresses controlled by the team and are marked
  "[Demonstrator]" (FR-NOTIF-046, NFR-031).
- Published reports shown on the board are fictitious samples labelled
  "Sample" that name no real school (FR-FBK-031).

**End states**

- The report is pending, published (and followed up), rejected, or closed.
- The submitter knows the outcome by email or in "My reports".

*Later:* an account submitter is told in the list when the follow-up status
or progress summary changes (FR-NOTIF-028).

```mermaid
flowchart TD
  A["Opens the Feedback report form"] --> B["Fills category, title, description, ward"]
  B --> C{"Signed in?"}
  C -->|"no"| D["Optional email, under-16 advice"]
  C -->|"yes"| E["Report linked to the account"]
  D --> F{"Valid and within the rate limit?"}
  E --> F
  F -->|"no"| G["Not sent"]
  F -->|"yes"| H["Stored as pending, receipt email to visitor"]
  H --> I{"Moderator decision?"}
  I -->|"reject"| J["Reason sent, report closed"]
  I -->|"publish"| K["Published as Unverified report"]
  K --> L["Private replies by email or in My reports"]
  L --> M["Closed, visitor address deleted"]
```

---

## 6. UF-05 — Browse published feedback reports

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Visitor | See what is reported around schools and what is being done | "Feedback board" in the navigation; a featured report on the **Home**; a shared link | None | FR-FBK-009, FR-FBK-011 to FR-FBK-014, FR-FBK-016, FR-FBK-020 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Feedback board** | Opens the board. | Lists published reports newest first; resolved reports stay listed. | FR-FBK-011 |
| 2 | **Feedback board** | Filters by category, ward / commune and follow-up status. | Updates the list. | FR-FBK-011 |
| 3 | **Feedback report page** | Opens a report. | Shows the report as written, its label ("Unverified report" or "Facts checked by the platform team"), its follow-up status, the progress summary with the unit it was forwarded to and the expected timing, and the public opinion counts; shows no personal information about the submitter or about who reacted, and no comments. | FR-FBK-007, FR-FBK-009, FR-FBK-012, FR-FBK-014, FR-FBK-016, FR-FBK-020, FR-FBK-026 |
| 4 | **Feedback report page** | Shares the report by copying the link, or to Facebook or Zalo. | Gives the report's own address; share buttons are plain links. | FR-FBK-013, NFR-009 |
| 5 | **Sign-in** | Wants to give an opinion or flag the report. | Asks the visitor to sign in first; continues in UF-08, then UF-12. | FR-ACC-002, FR-FBK-015, FR-FBK-030 |

**Alternative and error paths**

- **A1** (step 2) No report matches the filters: an empty-state message is
  shown; its wording is set with the wireframes (DEC-183 (5)). Rejoins step 2.
- **E1** (step 3) The address of an unpublished report is opened: the page
  shows "This content is no longer available" with a link to the list, without a reason (DEC-183 (4)).

**In demonstrator mode**

- The reports shown are fictitious samples labelled "Sample" that name no
  real school (FR-FBK-031).

**End states**

- The visitor has read the reports and their follow-up, and may have shared
  one or moved on to sign in.

```mermaid
flowchart TD
  A["Visitor opens the Feedback board"] --> B["Published reports, newest first"]
  B --> C["Filters by category, ward, follow-up status"]
  C --> D{"Any report matches?"}
  D -->|"no"| C
  D -->|"yes"| E["Feedback report page"]
  E --> F["Label, follow-up status, progress summary, opinion counts"]
  F --> G{"Wants to react or flag?"}
  G -->|"yes"| H["Sign in first"]
  G -->|"no"| I["Shares by link, Facebook or Zalo"]
```

---

## 7. UF-06 — Send a contact message, including "school wishing to take part"

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Anyone (visitor or signed-in person) | Reach the team privately: a website problem, a school that wishes to take part, a general question, a request about one's account or data, or another subject | The footer of every page; "Your school wants to take part?" on the **Home**; the link in a visitor's report emails | None | FR-FBK-027, FR-FBK-028, FR-HOME-009, FR-ADM-015, NFR-010 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Contact form** | Opens the contact form. | Shows a private form, separate from the feedback board, with five types: website problem, school wishing to take part, general question, request about my account or data, other. | FR-FBK-027, NFR-056, FR-HOME-009 |
| 2 | **Contact form** | Chooses a type, writes a message and gives an email address for the reply. | Prefills the email address of a signed-in sender. | FR-FBK-028, DEC-183 |
| 3 | **Contact form** | For "school wishing to take part", also gives the school's name and ward / commune. | — | FR-FBK-028, FR-HOME-009 |
| 4 | **Contact form** | Sends the message. | Validates it on the server, applies the rate limit and the honeypot field, links it to the account when signed in, and places it in the administrators' queue as *new*. Shows a confirmation on screen; no acknowledgment email is sent. | NFR-025, NFR-021, FR-FBK-028, FR-ADM-015, DEC-183 |
| 5 | *System* | An administrator handles the message (UF-31). | May pass it to the operators', moderators' or editors' queue, except a request about one's own account or data; a handler replies in the platform, possibly several times, and closes it. | FR-ADM-015 |
| 6 | *Email* | Reads the reply. | Each reply is emailed from the no-reply address to the address given; handlers never see that address. To answer, the sender uses the form again. | FR-ADM-015, FR-NOTIF-008 |

**Alternative and error paths**

- **A1** (step 3) A school's request may lead to an administrator inviting a
  school representative (FR-FBK-027, FR-ACC-021); continues in UF-13.
- **A2** (step 2) A request about one's own account or data — access,
  correction, deletion, withdrawal, stepping down as representative, or
  deletion of a suspended account — stays with administrators and is
  answered within 15 days. It can also be sent by email to the address given
  in the privacy notice; an administrator enters it as a contact message of
  this type (NFR-010, FR-ACC-035, FR-ACC-037).
- **A3** (step 5) The message is closed without a reply (FR-ADM-015). Ends.
- **E1** (step 4) A required field is missing: the message is not sent
  (NFR-025); the wording is set with the wireframes (DEC-183 (5)). Rejoins step 2.
- **E2** (step 4) More than 3 messages in one hour from the same network
  address: refused (NFR-021); the wording is set with the wireframes (DEC-183 (5)). Ends.
- **E3** (step 6) The reply bounces or is marked as spam: the address is
  blocked (NFR-028). Ends.

**In demonstrator mode**

- The form is open but accepts only test accounts and email addresses on the
  team's allow-list; anyone else sees "Demonstrator — forms are limited to
  test accounts" (NFR-001).
- Replies are sent only to addresses on the team's list (NFR-031).
- The email channel for requests about one's data, given in the privacy
  notice, is not limited to test accounts (NFR-010).

**End states**

- The message is *new*, *answered* or *closed*.
- A school's request may lead to an invitation (UF-13).

```mermaid
flowchart TD
  A["Opens the Contact form"] --> B["Chooses a type, writes, gives reply email"]
  B --> C{"School wishing to take part?"}
  C -->|"yes"| D["Adds school name and ward"]
  C -->|"no"| E{"Valid and within the rate limit?"}
  D --> E
  E -->|"no"| F["Not sent"]
  E -->|"yes"| G["New message in the administrators queue"]
  G --> H{"Request about account or data?"}
  H -->|"yes"| I["Stays with administrators, answer within 15 days"]
  H -->|"no"| J["May be passed to another staff queue"]
  I --> K["Reply emailed, message closed"]
  J --> K
```

---

## 8. UF-07 — Register and verify the email address (16+)

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| A person aged 16 or older | Get a general-user account | "Join" in the navigation; the "Join" call to action on the **Home** | Not signed in | FR-ACC-003 to FR-ACC-008, FR-HOME-008, NFR-006, NFR-017, NFR-020, NFR-021 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Registration** | Opens "Join". | States that accounts are for people aged 16 or older. | FR-HOME-008, FR-HOME-006 |
| 2 | **Registration** | Enters an email address, a password, a display name and the date of birth, and accepts the privacy notice (never pre-ticked), which can be read on the **Legal pages**. | — | FR-ACC-003, FR-ACC-004, NFR-006, NFR-057 |
| 3 | **Registration** | Sends the form. | Checks the password (at least 8 characters, at least 64 allowed, no composition rules, common and breached passwords refused), the age and that no account has this address. Records only that the age condition was confirmed and its date, not the date of birth. Creates an unverified account with the general-user role and records the consent. | NFR-017, FR-ACC-004, FR-ACC-005, FR-ACC-007, FR-ACC-008, FR-ACC-009, NFR-006 |
| 4 | *Email* | — | Sends a verification email; the link lasts 48 hours, works once and is replaced by a newer one. | FR-ACC-006, FR-NOTIF-011, NFR-020 |
| 5 | **Email verification** | Opens the link. | Makes the account usable, without any staff approval. | FR-ACC-006 |
| 6 | **Sign-in** | Continues. | Verification does not sign the person in; they sign in as in UF-08. | FR-ACC-012, DEC-183 |

**Alternative and error paths**

- **E1** (step 3) The person is under 16: a short refusal is shown and
  nothing is stored, not even the date of birth (FR-ACC-004, FR-ACC-005,
  DEC-183 (4)). Ends.
- **E2** (step 3) The password does not meet the rules: the account is not
  created (NFR-017). Rejoins step 2.
- **E3** (step 3) The address already belongs to an account: the account is
  not created (FR-ACC-007). The message never reveals whether the address
  has an account: the person sees the same "check your email" screen as
  after a successful registration, and nothing is sent (DEC-183 (5),
  DEC-184 (2)). Ends.
- **E4** (step 5) The link has expired, was already used or was replaced:
  the person asks for a new link, at most 3 times per hour (NFR-020,
  NFR-021). The link is asked for with "Send a new link", shown with "Verify
  your email" when the unverified account tries to sign in (DEC-183 (4)).
  Rejoins step 4.
- **E5** (step 5) The address is never verified: the unverified account is
  deleted 7 days after creation (NFR-012). Ends.
- **E6** (step 4) The verification email bounces: the address is blocked
  (NFR-028). Ends.

**In demonstrator mode**

- Registration accepts only email addresses on the team's allow-list; anyone
  else sees "Demonstrator — forms are limited to test accounts". An account
  registered this way is labelled as a test account automatically (NFR-001,
  FR-ACC-036, DEC-183 (2)).
- Emails go only to addresses on the team's list and are marked
  "[Demonstrator]" (NFR-031, FR-NOTIF-046).

**End states**

- An active general-user account, or no account (refused, or deleted
  unverified).

```mermaid
flowchart TD
  A["Opens Join"] --> B["Registration: email, password, name, date of birth, privacy notice"]
  B --> C{"Aged 16 or older?"}
  C -->|"no"| D["Refused, date of birth not stored"]
  C -->|"yes"| E{"Password valid and address unused?"}
  E -->|"no"| B
  E -->|"yes"| F["Unverified account, consent recorded"]
  F --> G["Verification email, link valid 48 hours"]
  G --> H{"Link opened in time?"}
  H -->|"yes"| I["Account active, general user"]
  H -->|"no"| J{"New link asked?"}
  J -->|"yes"| G
  J -->|"no"| K["Deleted after 7 days"]
```

---

## 9. UF-08 — Sign in, sign out, reset a forgotten password

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| A person with an account (user) | Use the platform with every role they hold, end the session, or regain access | "Sign in" in the navigation; a link in a notification email; a page that needs sign-in | An account exists | FR-ACC-012 to FR-ACC-014, FR-HOME-002, FR-HOME-003, FR-DASH-001, FR-DASH-002, NFR-018 to NFR-021 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Sign-in** | Opens "Sign in", or follows a link from an email. | Shows the sign-in form; a link from an email asks the person to sign in first. | FR-HOME-006, FR-NOTIF-045 |
| 2 | **Sign-in** | Enters email and password; a general user may choose "remember me". | — | FR-ACC-012, NFR-018 |
| 3 | *System* | — | Checks the credentials and permissions on the server. Opens one session for every role the person holds: a short-lived session renewed for up to 30 days for a general user with "remember me", or 12 hours for staff, ending after 2 hours of inactivity; nothing is kept in browser storage. | FR-ACC-012, FR-ACC-016, NFR-018, NFR-019 |
| 4 | **Personal dashboard** | — | Lands on the dashboard, which links to "My reports" and, according to roles, to "My school" and the staff tools; or opens the item the email link pointed to. | FR-HOME-002, FR-DASH-001, FR-DASH-002, FR-NOTIF-045 |
| 5 | Any page | Uses the navigation, including Home. | The navigation shows "Dashboard" with "My school" and staff tools by role. | FR-HOME-003, FR-HOME-006 |
| 6 | Any page | Signs out. | Ends the session. | FR-ACC-013 |

**Alternative and error paths**

- **A1** (step 2) Forgotten password:
  1. **Password reset request** — the person enters their email; the answer
     is neutral; at most 3 requests per hour per address; a reset link valid
     1 hour, single use, is emailed (FR-ACC-014, NFR-020, NFR-021,
     FR-NOTIF-011).
  2. **Set new password** — the person opens the link and sets a new
     password that meets the rules; a "password changed" email is sent;
     existing sessions are refused at once; a temporary lock is lifted
     (NFR-017, NFR-019, NFR-021, FR-NOTIF-011).
  3. The reset does not sign the person in (DEC-183 (4)). Rejoins step 1.
- **E1** (step 3) Wrong email or password: sign-in is refused and the failure
  is counted (NFR-021). The message never reveals whether the address has
  an account; its wording is set with the wireframes (DEC-183 (5)). Rejoins
  step 2.
- **E2** (step 3) Tenth failed attempt in a row: the account is locked for
  15 minutes and a notice email is sent; a password reset lifts the lock at
  once (NFR-021, FR-NOTIF-011). Continues in A1 or ends.
- **E3** (step 3) The account is not yet verified: it cannot be used
  (FR-ACC-006). The screen shows "Verify your email" with "Send a new link",
  within the link and rate limits (NFR-020, NFR-021, DEC-183 (4)). Ends, or
  continues in UF-07 step 4.
- **E4** (step 3) The account is suspended: sign-in is refused with a
  suspension message that states the reason (DEC-185 (4)); the person may ask for deletion through the contact
  form or the team's contact address (FR-ACC-035); continues in UF-20.
- **E5** (A1 step 2) The reset link has expired, was used or was replaced:
  the person asks for a new one (NFR-020). Rejoins A1 step 1.
- **E6** (any step after 3) The session ends — inactivity, end of lifetime,
  or a password change, role removal, suspension or deletion elsewhere: the
  next request is refused and the person signs in again (NFR-018, NFR-019).
  Rejoins step 1.

**In demonstrator mode**

- Only test accounts use the platform's forms and sign-in (NFR-001,
  DEC-118, DEC-183 (2)).
- Reset and notice emails go only to addresses on the team's list
  (NFR-031, FR-NOTIF-046).

**End states**

- Signed in on the dashboard or on the item requested.
- Signed out.
- Password reset; or sign-in refused (locked, unverified, suspended).

```mermaid
flowchart TD
  A["Opens Sign in"] --> B{"Remembers the password?"}
  B -->|"no"| C["Password reset request, neutral answer"]
  C --> D["Set new password from the emailed link"]
  D --> A
  B -->|"yes"| E["Enters email and password"]
  E --> F{"Credentials valid?"}
  F -->|"no"| G{"Tenth failure?"}
  G -->|"yes"| H["Locked 15 minutes, notice email"]
  G -->|"no"| E
  F -->|"yes"| I{"Account state?"}
  I -->|"suspended"| J["Suspension message"]
  I -->|"unverified"| K["Account not usable yet"]
  I -->|"active"| L["Personal dashboard or requested item"]
  L --> M["Signs out"]
```

---

## 10. UF-09 — View my data, change email or password, delete my account

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| User | See what the platform holds about them, keep it correct, or leave | The user menu (DEC-183 (4)) | Signed in | FR-ACC-029, FR-ACC-031, FR-ACC-034, FR-ACC-007, NFR-017, NFR-019, NFR-020, NFR-059, FR-NOTIF-011 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **My account** | Opens "My account" from the user menu. | Shows all the data of the account and its activity: email address, display name, age-confirmation record, linked school if any. Technical records are requested through the contact form. | FR-ACC-034, FR-ACC-009, DEC-183 |
| 2 | **My account** | Changes the display name. | Saves it; it is shown only to the person and to administrators. | FR-ACC-034, FR-ACC-011 |
| 3 | **My account** | Changes the password, giving the current one. | Checks the current password and the rules for the new one; sends a "password changed" email; refuses every other session at once. | FR-ACC-034, NFR-017, NFR-019, FR-NOTIF-011 |
| 4 | **My account**, then **Email verification** | Changes the email address and opens the link sent to the new address. | Refuses an address that belongs to another account; keeps the new address as pending and sends a verification link valid 48 hours to it; when the link is opened, the new address replaces the old one, and the former address receives an "email address changed" email. | FR-ACC-034, FR-ACC-007, FR-ACC-006, NFR-020, FR-NOTIF-011 |
| 5 | **My account** | Deletes the account, giving the password again and confirming. | Erases the profile; keeps the person's published feedback reports and opinions, shown with "Former user"; keeps ratings, flags and other contributions without any link to the account; deletes pending connection requests, the contact messages sent and alert log entries; keeps only a pseudonymous identifier in audit entries and consent records (for 1 year); sends an "account deleted" email, then nothing more. | FR-ACC-029, FR-ACC-031, NFR-059, NFR-015, FR-NOTIF-011, FR-NOTIF-015, DEC-183 |

**Alternative and error paths**

- **A1** (step 5) The person is a school representative: the school's
  submissions and other school content stay with the school (FR-ACC-028,
  FR-ACC-031).
- **A2** (step 1) The person wants a copy, a correction or a withdrawal not
  offered on this screen: they send a request about their account or data
  through the contact form or by email (NFR-010); continues in UF-06.
- **E1** (step 3) The current password is wrong, or the new one breaks the
  rules: the password is not changed (FR-ACC-034, NFR-017); the wording is set with the wireframes (DEC-183 (5)).
  Rejoins step 3.
- **E2** (step 4) The new address belongs to another account: refused
  (FR-ACC-007). Rejoins step 4.
- **E3** (step 4) The verification link expires after 48 hours: the pending
  address is dropped and the old one stays (FR-ACC-034, NFR-020). Ends.
- **E4** (step 5) The person is the last administrator: they cannot delete
  their own account (FR-ACC-020, FR-ACC-033). Ends.

**In demonstrator mode**

- Emails go only to addresses on the team's list (NFR-031).

**End states**

- Data viewed or corrected; email or password changed; or account deleted.

```mermaid
flowchart TD
  A["Opens My account"] --> B["Sees all data held"]
  B --> C{"What to do?"}
  C -->|"name"| D["Display name saved"]
  C -->|"password"| E{"Current password right and new one valid?"}
  E -->|"no"| B
  E -->|"yes"| F["Changed, notice email, other sessions ended"]
  C -->|"email"| G{"Address free?"}
  G -->|"no"| B
  G -->|"yes"| H["Link to the new address, valid 48 hours"]
  C -->|"delete"| I{"Last administrator?"}
  I -->|"yes"| J["Deletion refused"]
  I -->|"no"| K["Profile erased, contributions anonymised, notice email"]
```

---

## 11. UF-10 — Read notifications and set email preferences

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| User | See what concerns them and choose which emails they receive | The bell icon; the **Personal dashboard**; a notification email; an unsubscribe link | Signed in, except for the unsubscribe link | FR-NOTIF-001 to FR-NOTIF-006, FR-NOTIF-045, FR-DASH-020, NFR-006 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | Any page | Sees the bell icon. | Shows the number of unread notifications. | FR-NOTIF-045 |
| 2 | **Personal dashboard** | Opens the notification list. | Lists every notified event that concerns the person, with read / unread state. | FR-DASH-020, FR-NOTIF-001, FR-NOTIF-002 |
| 3 | The item's page | Opens a notification. | Marks it read and opens the page of the item it concerns. | FR-NOTIF-045, DEC-183 |
| 4 | **Personal dashboard** | Chooses "mark all as read". | Marks every item as read. | FR-NOTIF-045 |
| 5 | **Email settings** | Opens the email settings. | Shows the four groups of workflow emails — reviews, help, reports, staff — on by default, and the alert email, off by default; states that account and security emails are always sent. | FR-NOTIF-003, FR-NOTIF-004 |
| 6 | **Email settings** | Switches a group off or on. | Saves the setting; items stay in the notification list. | FR-NOTIF-004 |
| 7 | **Email settings** | Opts in to, or out of, alert emails. | Records the opt-in or withdrawal as a consent, with the date, the wording and the channel. | FR-NOTIF-006, NFR-006, FR-DASH-017 |
| 8 | *Email*, then **Unsubscribe page** | Clicks the one-click unsubscribe link in a workflow or alert email. | Without sign-in, switches off that email's group, or the alert opt-in, recording the withdrawal as a consent. | FR-NOTIF-005, FR-NOTIF-006 |

*System note.* Every notified event appears in the list; it is also emailed
at once when the person has something to do or receives something addressed
to them; there is no digest. Emails state the event and link to the
platform, in English with Vietnamese names kept, and do not quote
user-written text (FR-NOTIF-002, FR-NOTIF-007, FR-NOTIF-009).

**Alternative and error paths**

- **A1** (step 2) There are no notifications: an empty-state message is
  shown; its wording is set with the wireframes (DEC-183 (5)).
- **A2** (step 2) Items older than 12 months have been deleted (NFR-012).
- **A3** (step 3) The notification came by email and the person is not
  signed in: they sign in first, then the item opens (FR-NOTIF-045); see
  UF-08.
- **A4** (step 7) The person has no linked school: no alerts are sent
  (FR-DASH-006), so the alert email cannot be switched on; the setting
  invites the person to link a school (DEC-183 (4)); continues in UF-11.
- **E1** (step 3) The item no longer exists: the page shows "This content is no longer available" with a link to the list, without a reason (DEC-183 (4)).

**In demonstrator mode**

- Emails are really sent, but only to addresses controlled by the team, and
  are marked "[Demonstrator]" (FR-NOTIF-046, NFR-031).

**End states**

- Notifications read; email settings saved; consent recorded for the alert
  email.

```mermaid
flowchart TD
  A["Bell shows unread count"] --> B["Notification list on the dashboard"]
  B --> C{"Open an item or mark all read?"}
  C -->|"open"| D["Item page"]
  C -->|"mark"| E["All items read"]
  B --> F["Email settings"]
  F --> G{"Change a workflow group or the alert email?"}
  G -->|"workflow"| H["Setting saved, list unchanged"]
  G -->|"alert"| I["Opt-in or withdrawal recorded as consent"]
  J["Unsubscribe link in an email"] --> K["Unsubscribe page, no sign-in"]
  K --> L["Group or alert email switched off"]
```

---

## 12. UF-11 — Link a school and follow it on the dashboard

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| General user (any signed-in person) | Follow one school: its progress, the air quality near it, guidance for the day and alerts | "Link this school" on a **School page**; the invitation on the **Personal dashboard**; the invitation in **Email settings** | Signed in | FR-ACC-010, FR-MAP-026, FR-DASH-004 to FR-DASH-019, FR-NOTIF-030 to FR-NOTIF-033 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **School page** | Chooses "Link this school". | Sets it as the person's linked school (at most one); the link is not shown to other users or to schools. | FR-MAP-026, FR-ACC-010, FR-ACC-011 |
| 2 | **School map** | Opens the map. | Highlights the linked school for this person only. | FR-MAP-026 |
| 3 | **Personal dashboard** | Opens the dashboard. | Shows the linked school's name (linking to its page), its group statuses and completion score, verified information only. | FR-DASH-001, FR-DASH-004 |
| 4 | **Personal dashboard** | Reads the air-quality block. | Shows the nearest station's latest hourly value with level, source, index, time and the health text of its index; warns when the station is more than 10 km away. | FR-DASH-005, FR-AQ-014, FR-AQ-015 |
| 5 | **Personal dashboard** | Reads the response scenario. | Shows the general response scenario for the current level, labelled "Draft — not yet reviewed by experts"; for a US AQI value, uses the level in the same position, with the note "Based on the US AQI level; Hanoi's thresholds apply to VN_AQI"; links to the school's own scenario when solution group 1 is *implemented (verified)*. | FR-DASH-008, FR-DASH-009, FR-DASH-010 |
| 6 | **Personal dashboard** | Reads the daily recommendation. | Shows a short text selected by fixed rules from the current level and, when available, the school situation, computed on display and never revealing any school-situation item. | FR-DASH-011, FR-DASH-012, FR-ADM-019, NFR-013 |
| 7 | **Personal dashboard** | — | States that scenarios and recommendations are for reference: they do not replace school rules, staff may adapt them, and they are not an official notice. | FR-DASH-015 |
| 8 | **Personal dashboard** | — | At each hourly update, when the nearest station reaches the fourth level (≥ 151) or the sixth level (≥ 301) of its index, shows an alert banner with station, distance, index, value, level, time and health text, and adds an item to the notification list; one alert per crossing. | FR-DASH-016, FR-DASH-018, FR-DASH-019, FR-DASH-020 |
| 9 | **Email settings** | Opts in to alert emails (as in UF-10). | Records the opt-in as a consent. | FR-DASH-017, FR-NOTIF-006 |
| 10 | *Email* | Reads an alert email. | Sends it only between 06:00 and 18:00 Hanoi time, at most one per threshold per day, with the index label, attribution and health text, not presented as official; an email that cannot go before 18:00 is dropped. | FR-NOTIF-010, FR-NOTIF-030, FR-NOTIF-031, FR-NOTIF-033 |
| 11 | **Personal dashboard** or **School page** | Changes or removes the linked school. | Saves the change; alerts follow the new school, or stop. | FR-DASH-007, FR-ACC-010 |

**Alternative and error paths**

- **A1** (step 3) No linked school: the dashboard shows the city headline
  station with its health text and the general scenario for its level, and
  invites the person to link a school from the map; no alerts are sent
  (FR-DASH-006). Continues at step 1.
- **A2** (steps 4, 6, 8) The value is out of date or missing: it is greyed or
  shown as "No recent data"; no daily recommendation is shown and no alert is
  raised (FR-AQ-020, FR-AQ-021, FR-DASH-013, FR-DASH-018).
- **A3** (step 8) The level falls below the threshold: the banner disappears
  and no email is sent (FR-NOTIF-032).
- **A4** (step 6) The school has no approved school situation: the
  recommendation uses the current level only (FR-DASH-011).
- **A5** (step 1) A school is already linked: the new school replaces it at
  once, and the dashboard shows which school is now linked (FR-ACC-010,
  DEC-184 (2)).
- **E1** (step 3) The linked school is deactivated, or has no location and so
  no nearest station: the link becomes inactive (FR-SCH-011, DEC-183 (4)).
  The dashboard shows it as having no linked school (A1), with a short note
  on why (DEC-184 (2)).

**In demonstrator mode**

- The dashboard is shown with a test general user linked to a real school;
  the daily recommendation is labelled "Sample"; recommendations based on the
  school situation appear only during a live demonstration (FR-DASH-024,
  FR-DASH-011).
- Alert emails go only to addresses on the team's list (FR-NOTIF-046,
  NFR-031).

**End states**

- A school is linked and followed on the dashboard, with or without alert
  emails; or the link is removed.

*Order:* the dashboard blocks follow FR-DASH-003 as amended by DEC-188.
*Later:* a list notice when
the linked school is deactivated (FR-NOTIF-043).

```mermaid
flowchart TD
  A["Links a school from its page"] --> B["Linked school highlighted on the map"]
  B --> C["Personal dashboard"]
  C --> D["School name, group statuses, completion score"]
  D --> E{"Recent value at nearest station?"}
  E -->|"no"| F["Greyed or No recent data, no recommendation"]
  E -->|"yes"| G["Value, health text, scenario, daily recommendation"]
  G --> H{"Fourth or sixth level reached?"}
  H -->|"yes"| I["Alert banner and list item"]
  H -->|"no"| J["No alert"]
  I --> K{"Opted in to alert email?"}
  K -->|"yes"| L["Alert email between 06:00 and 18:00"]
  K -->|"no"| J
```

---

## 13. UF-12 — Give an opinion or flag a report; rate an article

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| User | React to a feedback report, signal a breach of the community standards, or rate an article | **Feedback report page**; **Article page**; a featured report on the **Home** | Signed in (UF-08) | FR-ACC-002, FR-FBK-015 to FR-FBK-017, FR-FBK-030, FR-HBK-020 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Feedback report page** | Chooses one opinion: Support, Need, Innovate or "I have seen this too". | Records one opinion per person and report and updates the public counts; shows nobody who reacted; only operators see who chose Need or Support. | FR-ACC-002, FR-FBK-015, FR-FBK-016, FR-FBK-012, FR-FBK-017 |
| 2 | **Feedback report page** | Changes or removes the opinion. | Saves the change; removing or changing a Need or Support opinion cancels the open connection requests based on it. | FR-FBK-015, FR-NOTIF-051 |
| 3 | **Feedback report page** | Flags the report, naming one community standard from the list, without free text. | Records one flag per person and report; the flagger is not shown to moderators; the report's open flags reach the moderators as one item. | FR-FBK-030, FR-NOTIF-035, DEC-184 |
| 4 | *System* | Handed to UF-21. | A moderator keeps the report or unpublishes it, with a reason; the flaggers are not told. | FR-ADM-009 |
| 5 | **Article page** | Rates the article from 1 to 5 stars. | Records one rating per person and article; shows the average and the number of ratings, never individual ratings. | FR-HBK-020, FR-ACC-011 |
| 6 | **Article page** | Changes the rating. | Replaces the earlier rating and updates the average; a rating can be changed but not removed. | FR-HBK-020, DEC-184 |

**Alternative and error paths**

- **A1** (steps 1, 3, 5) The person is not signed in: they sign in first
  (FR-ACC-002); continues in UF-08, then returns here.
- **A2** (step 1) The person chose Need or Support: an operator may later
  send them a connection request (FR-FBK-018); continues in UF-24.
- **A3** (step 5) The item is a success story: it cannot be rated
  (FR-HBK-021).
- **E1** (step 3) The person has already flagged this report: a second flag
  is not recorded; the page shows "You have flagged this report" (FR-FBK-030,
  DEC-184 (2)).
- **E2** (any step) The report or article is no longer published: the page
  shows "This content is no longer available" with a link to the list
  (DEC-183 (4)).

**In demonstrator mode**

- Opinions, flags and ratings are given by test accounts; reports shown are
  samples (NFR-001, FR-FBK-031).

**End states**

- An opinion, a flag or a rating is recorded, changed or removed.

```mermaid
flowchart TD
  A{"Signed in?"} -->|"no"| B["Sign in first"]
  B --> A
  A -->|"yes"| C{"Report or article?"}
  C -->|"report"| D{"Opinion or flag?"}
  D -->|"opinion"| E["One opinion, public counts updated"]
  D -->|"flag"| F{"Already flagged?"}
  F -->|"no"| G["Flag recorded, moderators get one item"]
  F -->|"yes"| H["Second flag not recorded"]
  C -->|"article"| I["Rating 1 to 5 stars, average updated"]
```

---

## 14. UF-13 — Invite and onboard a school representative

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Administrator, then the invited person | Give one confirmed person the school-representative role for a school | A contact message "school wishing to take part" (UF-06); the administrator's own initiative | The school record exists and is active; it has no current representative and no pending invitation | FR-ACC-021 to FR-ACC-026, FR-ADM-024 to FR-ADM-026, FR-SCH-009, NFR-020, NFR-021 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **School administration** | The administrator opens the school. | Shows its representative, its pending invitation and the invitation's state, and the recorded confirmation of the person in charge. | FR-ADM-024 |
| 2 | *Outside the platform* | The administrator confirms that the person is the school's person in charge. | — | FR-ACC-024 |
| 3 | **School administration** | Records the confirmation: one method from the list — phone call to the school's public number; email from the school's general address or official domain; official letter or letter from the head of school; meeting in person; other — with the date and a note, required only for "other". | Stores the confirmation on the invitation. | FR-ACC-024, FR-ADM-026 |
| 4 | **School administration** | Enters the person's email address and sends the invitation. | Refuses it if the school has a current representative or a pending invitation; applies the limit of 20 invitations per day per administrator; creates a *pending* invitation and sends the invitation email (always sent), whose link lasts 14 days and works once. | FR-ACC-021, FR-ADM-025, NFR-021, NFR-020, FR-NOTIF-011 |
| 5 | *Email* | The invited person opens the link. | — | FR-ACC-022 |
| 6 | **Registration** | If the person has no account, creates one first, aged 16 or older, and verifies the address (UF-07). | — | FR-ACC-022, FR-ACC-003 to FR-ACC-006 |
| 7 | **Invitation acceptance** | Signs in with the invited address and accepts. | Refuses if the account's address is not the invited one, or the person already represents a school; otherwise grants the school-representative role for this school, records the assignment with its start date, marks the invitation *accepted*, and makes the school participating if it was not; notifies the person (list and email). | FR-ACC-022, FR-ACC-025, FR-SCH-009, FR-NOTIF-012, DEC-184 |
| 8 | **My school** | Opens "My school" from the dashboard or the school's page. | Shows the school's work area; pending items left by a former representative have passed to the new one, who is told in the list. | FR-MAP-027, FR-DASH-002, FR-HELP-013, FR-NOTIF-019 |

*Invitation lifecycle.* *Pending* → *accepted* (step 7); *pending* →
*expired* 14 days after the last sending; *pending* → *revoked* by an
administrator or when the school is deactivated. There is no *declined*
state: a person who does not want the role ignores the email (FR-ADM-024,
FR-ADM-025, NFR-020, FR-SCH-011).

**Alternative and error paths**

- **A1** (step 4) The administrator resends a pending invitation: a new link
  is sent for the same invitation, the old one stops working, and no new
  confirmation is recorded (FR-ADM-025, NFR-020, DEC-184 (1)). Rejoins
  step 5.
- **A2** (step 4) The administrator revokes the invitation, or deactivates
  the school: the invitation is *revoked* (FR-ADM-025, FR-SCH-011). Ends.
- **A3** (step 5) The invitation expires: the administrator sends a new
  invitation with a new confirmation; an expired invitation is never resent
  (FR-ACC-024, FR-ADM-025, DEC-184 (1)). Rejoins step 2.
- **A4** (step 1) The school already has a representative who is to be
  replaced: the administrator first removes that role (FR-ACC-026); the
  ended assignment is kept and the school stays participating
  (FR-SCH-009). Rejoins step 2.
- **E1** (step 4) The school has a current representative or a pending
  invitation, or the daily limit is reached: refused (FR-ADM-025,
  NFR-021). Ends.
- **E2** (step 7) The person already represents another school: acceptance
  is refused and the invitation stays pending (FR-ACC-025). Ends.
- **E3** (step 7) The person is signed in with an account whose address is
  not the invited one: acceptance is refused; only the invited address can
  accept (DEC-184 (2)). Ends.
- Nobody can ask for, or give themselves, the representative role
  (FR-ACC-023).

**In demonstrator mode**

- The school-representative role exists only inside a demonstration
  session: an administrator assigns it directly to a labelled test account,
  and it ends with the session; real accounts obtain it only by invitation
  (FR-ADM-035, FR-ACC-032). See UF-33.
- Invitation emails go only to addresses on the team's list (NFR-031).

**End states**

- The person represents the school and works in "My school"; or the
  invitation is pending, expired or revoked.

*Later:* the inviting administrator is told in the list when an invitation
is accepted or expires (FR-NOTIF-013).

```mermaid
flowchart TD
  A["Administrator opens the school"] --> B{"Current representative or pending invitation?"}
  B -->|"yes"| C["Invitation refused"]
  B -->|"no"| D["Confirms the person in charge outside the platform"]
  D --> E["Records method, date, note"]
  E --> F["Sends invitation, link valid 14 days"]
  F --> G{"Opened in time?"}
  G -->|"no"| H["Expired, new invitation needed"]
  G -->|"yes"| I{"Has an account?"}
  I -->|"yes"| K{"Already represents a school?"}
  I -->|"no"| J["Registers and verifies the email"]
  J --> K
  K -->|"yes"| L["Acceptance refused"]
  K -->|"no"| M["Role granted, school participating, My school"]
```

---

## 15. UF-14 — Complete the school situation and send a submission

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep | Record the school's baseline and report progress on its solution groups | "My school" on the **Personal dashboard**; the shortcut on the school's **School page** | Holds the representative role for an active school | FR-MAP-027, FR-SCH-016 to FR-SCH-018, FR-SUB-004 to FR-SUB-008, FR-SUB-011, FR-SUB-019, FR-SUB-022 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **My school** | Opens "My school". | Shows the school's work area: school situation, submissions, record proposals, articles, success stories and help. | FR-MAP-027, FR-DASH-002, FR-ACC-027 |
| 2 | **School situation form** | Fills the six items: classrooms with an air purifier (number); monitoring method (on-site, online, none); indoor exercise facilities (yes / no); written air-quality policy (yes / no); number of pupils sensitive to air pollution (aggregate number); difficulties and support needs (text). | — | FR-SCH-016, FR-SCH-020 |
| 3 | **School situation form** | Sends it. | Creates a *pending* school-situation change holding all six items, separate from any submission; places it in the moderators' queue; notifications about it go only to moderators, operators and the school. | FR-SCH-018, FR-SUB-028, FR-NOTIF-035, FR-NOTIF-042 |
| 4 | *System* | Handed to UF-22. | A moderator reviews the change. | FR-SUB-024 |
| 5 | **Submission form** | Starts a submission. | Allows the school's first submission only once a school-situation change is pending or approved. | FR-SCH-017, FR-SUB-008 |
| 6 | **Submission form** | Chooses one or more current solution groups and, for each group update, states *implemented* or *not yet implemented*, with an optional note. | — | FR-SUB-004, FR-SUB-005 |
| 7 | **Submission form** | Attaches documents or images to a group. | Accepts JPEG, PNG and WebP images up to 5 MB and PDF documents up to 10 MB; removes image metadata; keeps files private until approved. | FR-SUB-007, NFR-023, NFR-008 |
| 8 | **Submission form** | For a group *not yet implemented*, may add a difficulty report: one or more categories and a description. | — | FR-SUB-006, FR-SUB-019 |
| 9 | **Submission form** | Sends the submission in one go; there are no drafts. | Records the date and the submitting account; sets each group update to *pending*; notifies the moderators who do not represent the school; sends each difficulty report to the operators at once, without waiting for review. | FR-SUB-011, FR-ACC-028, FR-SUB-025, FR-NOTIF-035, FR-NOTIF-036, FR-SUB-022, DEC-184 |
| 10 | *System* | Handed to UF-22 (review) and UF-25 (difficulty reports). | — | FR-SUB-024, FR-SUB-021 |
| 11 | **My school** | Follows the submission. | Shows each group's review state; continues in UF-15. | FR-SUB-009 |

**Alternative and error paths**

- **A1** (step 2) The school situation is already approved: the
  representative may send a new school-situation change at any time; it is
  used only once approved (FR-SCH-018).
- **A2** (step 3) A school-situation change is already pending or has
  changes requested: no other can be sent; the representative edits that one
  (FR-SCH-018, UF-15).
- **A3** (step 6) A group already has a pending update (or one with changes
  requested): it cannot be added to a new submission; the representative
  edits the pending update instead (DEC-184 (2)), as in UF-15.
- **A4** (step 9) A solution group is retired while its update is pending:
  the update is closed as *withdrawn by the system* (FR-SUB-002).
- **E1** (step 5) No school-situation change is pending or approved (none
  sent, or the only one was rejected): the first submission cannot be sent
  (FR-SUB-008). Rejoins step 2.
- **E2** (step 7) A file has a wrong type or size: refused (NFR-023).
  Rejoins step 7.
- **E3** (any step) The school is deactivated: the representative keeps the
  role but cannot use "My school" (FR-SCH-011). Ends.

**In demonstrator mode**

- No school situation, progress or difficulty is attached to a real school
  outside a live demonstration (FR-SCH-023). During a session, a test
  representative sends them; they are labelled as sample and deleted at the
  end (FR-SUB-034, FR-SCH-025, FR-SCH-026). See UF-33.

**End states**

- A school-situation change and a submission are *pending* review; difficulty
  reports are with the operators.

*Later:* withdrawing a pending submission (FR-SUB-010); a reminder not to
include personal data in notes (FR-SUB-023).

```mermaid
flowchart TD
  A["Opens My school"] --> B{"Situation change pending or approved?"}
  B -->|"no"| C["School situation form, six items"]
  C --> D["Change sent, pending, moderators queue"]
  D --> E["Submission form"]
  B -->|"yes"| E
  E --> F["One or more groups: implemented or not yet"]
  F --> G{"Not yet implemented?"}
  G -->|"yes"| H["Optional difficulty report"]
  G -->|"no"| I["Optional note and attachments"]
  H --> I
  I --> J["Sends: group updates pending"]
  J --> K["Moderators notified, difficulty reports to operators"]
```

---

## 16. UF-15 — Follow review outcomes, edit and resend

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep | Know the outcome of each reviewed item and fix those that were not approved | A notification on the **Personal dashboard**; a review email; **My school** | Holds the representative role; at least one item was sent for review | FR-SUB-009, FR-SUB-026, FR-NOTIF-016, FR-NOTIF-017, FR-NOTIF-019 |

The same steps apply to group updates, school-situation changes and
school-record proposals (reviewed by a moderator), success stories and help
offers (moderator), and the representative's handbook articles (editor)
(FR-SUB-028, FR-HBK-007, FR-HBK-016, FR-HELP-002).

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Personal dashboard** or *Email* | Receives the outcome. | *Approved*: an item in the list. *Changes requested* or *rejected*: an item in the list and an email linking to the reason. The reviewer is shown as "Moderator" or "Editor", not by name. | FR-NOTIF-016, FR-NOTIF-017, FR-ADM-043 |
| 2 | **My school** | Opens the item. | Shows, for each group update, its review state, the reviewer's reason if any, and the dates of sending and review. | FR-SUB-009 |
| 3 | **School page** | (Approved group update.) | Updates the public group status, the date of the last approved update and the completion score; an approved *not yet implemented* note stays private. | FR-SUB-012, FR-SUB-015, FR-SUB-016, FR-SUB-017 |
| 4 | **Submission form** (or the item's own form) | For *changes requested* or *rejected*: edits the same item and resends it. | Returns it to *pending*; the next decision is a new review, earlier reviews are kept; a resent group update also updates its difficulty report. | FR-SUB-026, FR-SUB-018, FR-SUB-022 |
| 5 | *System* | Handed to UF-22, or to UF-27 for an article. | The item is reviewed again. | FR-SUB-024, FR-HBK-007 |

**Alternative and error paths**

- **A1** (step 3) While a newer group update is not approved, the group's
  last verified status stays public (FR-SUB-014).
- **A2** (step 4) A rejected item is not resent within 30 days: it is
  deleted (a rejected group update stays in the history, without its
  attachments) and can no longer be resent (NFR-012, FR-SUB-018). Ends.
- **A3** (step 1) The representative switched off review emails: the items
  still appear in the list (FR-NOTIF-004).
- **A4** (step 1) The representative has changed: notifications go to the
  current representative, who is told of the pending items passed on;
  earlier items show as "submitted by the school's representative"
  (FR-NOTIF-019, FR-ACC-037).

**In demonstrator mode**

- Outcomes exist only inside a live demonstration session and are deleted
  with it; emails go only to team addresses (FR-SUB-034, FR-NOTIF-046,
  FR-NOTIF-047).

**End states**

- The item is approved and public, or resent and *pending*, or rejected and
  left.

*Later:* a list notice when a pending item is withdrawn because its group was
retired, or when an editor unpublishes the representative's article
(FR-NOTIF-018).

```mermaid
flowchart TD
  A["Outcome received"] --> B{"Outcome?"}
  B -->|"approved"| C["List item only"]
  C --> D["Public status, date and completion score updated"]
  B -->|"changes requested or rejected"| E["List item and email with link to reason"]
  E --> F["Opens the item in My school"]
  F --> G{"Resend?"}
  G -->|"yes"| H["Edits and resends, back to pending"]
  H --> I["Reviewed again"]
  G -->|"no"| J["Rejected item deleted after 30 days"]
```

---

## 17. UF-16 — Propose a change to the school record

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep | Correct the school's public information, including its location | **My school** | Holds the representative role for an active school | FR-SCH-013, FR-SCH-015, FR-SCH-021, FR-SCH-022, FR-SUB-028 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **My school** | Chooses to propose a change to the school record. | Shows the current record. | FR-MAP-027, FR-SCH-013 |
| 2 | **School record proposal form** | Edits the fields of the record — name, address, ward / commune, level, ownership type, the school's general email and phone — and places the pin on the map for the location. | Accepts only the school's own contacts, never a named person's; uses no geocoding service. | FR-SCH-001, FR-SCH-013, FR-SCH-015, FR-SCH-022 |
| 3 | **School record proposal form** | Sends the proposal. | Creates one *pending* proposal, reviewed as a whole, and places it in the moderators' queue. | FR-SCH-013, FR-SUB-028, FR-NOTIF-035 |
| 4 | *System* | Handed to UF-22. | A moderator reviews it. | FR-SUB-024 |
| 5 | **School page** | (Approved.) | Applies the values to the public record; if the location changed, recomputes the nearest station; notifies the representative in the list. | FR-SCH-013, FR-AQ-016, FR-NOTIF-016 |

**Alternative and error paths**

- **A1** (step 3) The representative withdraws the pending proposal
  (FR-SCH-013). Ends.
- **A2** (step 4) Changes requested or rejected: continues in UF-15.
- **E1** (step 1) A proposal is already pending: no second one can be sent
  (FR-SCH-013). Ends, or the representative withdraws it first.
- **E2** (step 1) The representative is also an administrator: they cannot
  edit their school's record directly; the change goes to moderator review
  like any proposal (FR-ADM-052).

**In demonstrator mode**

- Proposals exist only inside a live demonstration session; approved values
  are shown only within the session, and the public record is unchanged
  (FR-ADM-036, FR-ADM-033).

**End states**

- The record is updated, or the proposal is pending, withdrawn or rejected.

*Later:* when an administrator edits the record directly while a proposal is
pending, the proposal is closed as outdated and the representative is told
(FR-ADM-029).

```mermaid
flowchart TD
  A["My school"] --> B{"Proposal already pending?"}
  B -->|"yes"| C["Withdraw it or wait"]
  B -->|"no"| D["Edits fields and places the map pin"]
  D --> E["Sends one pending proposal"]
  E --> F{"Moderator decision?"}
  F -->|"approve"| G["Public record updated, nearest station recomputed"]
  F -->|"changes or reject"| H["Follow in UF-15"]
```

---

## 18. UF-17 — Submit an article or a success story

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep | Share the school's knowledge in the handbook, or tell how it implemented a solution group | **My school** | Holds the representative role; for a success story, the group is *implemented (verified)* at the school | FR-HBK-007, FR-HBK-009, FR-HBK-010, FR-HBK-016 to FR-HBK-018, NFR-023 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **My school** | Chooses "Submit an article". | — | FR-HBK-007 |
| 2 | **Article submission form** | Writes the article — the fields of FR-HBK-003 except credit and dates, which the system sets — and sends it. | Sets it *pending* and places it in the editors' queue, excluding an editor who represents the school. | FR-HBK-007, FR-HBK-003, FR-NOTIF-035, FR-ADM-005, DEC-184 |
| 3 | *System* | Handed to UF-27. | An editor reviews it; approval publishes it. | FR-HBK-007 |
| 4 | **Article page** | (Approved.) | Publishes the article credited to the school; the credit stays with the school after a change of representative or deletion of the account; notifies the representative in the list. | FR-HBK-009, FR-HBK-010, FR-NOTIF-017 |
| 5 | **My school** | Chooses "Submit a success story" on a verified solution group. | Offers it only for groups that are *implemented (verified)*. | FR-HBK-017 |
| 6 | **Success story form** | Writes a title (up to 120 characters) and a text (up to 5,000), adds up to 5 images and up to 2 video links, and sends it. | Accepts images of the allowed types and sizes, removes metadata, takes videos as links only; sets the story *pending* in the moderators' queue. | FR-HBK-016, NFR-023, NFR-008, FR-NOTIF-035 |
| 7 | *System* | Handed to UF-22. | A moderator reviews it through the submission workflow. | FR-HBK-016 |
| 8 | **Success story page** | (Approved.) | Shows the story on the school page and in the handbook's "Success stories" list while the group is current and verified; no stars, no comments; notifies the representative in the list. | FR-HBK-018, FR-HBK-021, FR-HBK-022, FR-NOTIF-016 |

**Alternative and error paths**

- **A1** (steps 3, 7) Changes requested or rejected: continues in UF-15.
- **A2** (step 7) The group is retired or stops being verified while the
  story is pending: the story is withdrawn by the system; an approved story
  is hidden (FR-SUB-002, FR-HBK-018).
- **E1** (step 6) Too long a text, too many images, or a file of the wrong
  type or size: refused (FR-HBK-016, NFR-023). Rejoins step 6.

**In demonstrator mode**

- Representatives exist only in a live demonstration session, so articles
  and stories are created there, labelled as sample and deleted at the end;
  success stories exist only during a live demonstration (FR-HBK-019,
  FR-ADM-033, FR-ADM-034).

**End states**

- The article or story is published, pending, or rejected.

```mermaid
flowchart TD
  A["My school"] --> B{"Article or success story?"}
  B -->|"article"| C["Article submission form"]
  C --> D["Pending in the editors queue"]
  D --> E{"Editor decision?"}
  E -->|"approve"| F["Published, credited to the school"]
  B -->|"story"| G{"Group verified?"}
  G -->|"no"| H["Not offered"]
  G -->|"yes"| I["Success story form"]
  I --> J["Pending in the moderators queue"]
  J --> K{"Moderator decision?"}
  K -->|"approve"| L["On the school page and in Success stories"]
  E -->|"changes or reject"| M["Follow in UF-15"]
  K -->|"changes or reject"| M
```

---

## 19. UF-18 — Publish a help offer

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep | Tell other schools what help the school can give on a group it has implemented | **My school**; the school's **School page** | Holds the representative role; the group is *implemented (verified)* at the school | FR-HELP-001 to FR-HELP-003, FR-HELP-013, FR-HELP-014 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **My school** | Chooses "Offer help" on a verified solution group. | Offers it only for *implemented (verified)* groups that have no active offer. | FR-HELP-001 |
| 2 | **Help offer form** | Writes the offer (up to 500 characters) and sends it. | Sets it *pending* in the moderators' queue. | FR-HELP-001, FR-NOTIF-035 |
| 3 | *System* | Handed to UF-22. | A moderator checks for advertising and personal data. | FR-HELP-002 |
| 4 | **School page** | (Approved.) | Shows the offer next to its group while the group is current and verified; notifies the representative in the list. | FR-HELP-002, FR-NOTIF-016 |
| 5 | **My school** | Follows the school's offers. | Lists the offers with their states. | FR-HELP-014 |
| 6 | **Help offer form** | Edits or withdraws the offer. | An edited offer goes back to *pending* and is hidden until approved again; a withdrawn offer is no longer shown. | FR-HELP-003 |

**Alternative and error paths**

- **A1** (step 3) Changes requested or rejected: continues in UF-15.
- **A2** (step 4) The group is retired or stops being verified: the offer is
  hidden; a pending offer is withdrawn by the system (FR-HELP-002,
  FR-SUB-002).
- **A3** (any step) The representative changes: the offer passes to the new
  representative (FR-HELP-013).
- **E1** (step 1) The group is not verified, or already has an active offer:
  "Offer help" is not available; the representative edits the existing offer
  (FR-HELP-001). Ends.

**In demonstrator mode**

- Offers are created only in a live demonstration session, on a verified
  group, and deleted at the end (FR-HELP-018).

**End states**

- An offer is shown on the school page, pending, or withdrawn.

```mermaid
flowchart TD
  A["My school"] --> B{"Group verified and no active offer?"}
  B -->|"no"| C["Offer help not available"]
  B -->|"yes"| D["Writes up to 500 characters"]
  D --> E["Pending in the moderators queue"]
  E --> F{"Moderator decision?"}
  F -->|"approve"| G["Shown on the school page"]
  F -->|"changes or reject"| H["Follow in UF-15"]
  G --> I{"Edit or withdraw?"}
  I -->|"edit"| E
  I -->|"withdraw"| J["No longer shown"]
```

---

## 20. UF-19 — Ask for help, answer a request, exchange contacts

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Requesting rep and receiving rep | Reach a school that has implemented a solution group, and exchange contacts if it agrees | "Ask for help" on another school's **School page**; **My school** | Both hold the representative role for different participating schools; the target group is *implemented (verified)* at the target school | FR-HELP-004 to FR-HELP-011, FR-HELP-013 to FR-HELP-017, FR-NOTIF-020, FR-NOTIF-021, FR-NOTIF-023 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **School page** | The requesting representative chooses "Ask for help" on a verified group of another participating school. | Shows the action only to representatives of other schools. | FR-HELP-004, FR-HELP-005 |
| 2 | **Help request form** | Writes a note explaining the need (up to 1,000 characters, Vietnamese or English), with a reminder not to include personal data, and sends it. | Checks the limits — at most one pending request per target school and group, at most five pending in total — and creates a *pending* request shown as coming from the requesting school. | FR-HELP-006, FR-HELP-007, FR-HELP-004 |
| 3 | **Personal dashboard** and *Email* | The receiving representative is notified. | Adds a list item and sends an email, without quoting the note. | FR-NOTIF-020, FR-HELP-015, FR-NOTIF-007 |
| 4 | **My school** | The receiving representative opens the received requests and reads the note. | Lists the requests sent and received, with their states. | FR-HELP-014 |
| 5 | **My school** | Accepts the request (or refuses it, with an optional reason). | Records who accepted and when, and records the acceptance as a consent. | FR-HELP-008, FR-HELP-009, NFR-006 |
| 6 | *Email* and **My school** | Both representatives read the other's contact. | Sends each representative the other's current account email by email, and shows it in "My school"; notifies the requester of the outcome (list and email). | FR-HELP-009, FR-NOTIF-021 |
| 7 | *Outside the platform* | The two schools talk directly. | — | FR-HELP-009 |

**Alternative and error paths**

- **A1** (step 5) The request is refused: the requester is notified (list
  and email); the requesting school sees the optional reason in "My school",
  not in the email (FR-HELP-008, FR-NOTIF-007, DEC-184 (2)). Ends.
- **A2** (step 4) The requester withdraws the pending request (FR-HELP-010).
  Ends.
- **A3** (step 4) No answer after 14 days: the requester is told they can ask
  the operators, and the receiving representative is reminded (list and
  email); this is the only automatic reminder (FR-NOTIF-023). If the
  requester asks, the request is *escalated*; handed to UF-26
  (FR-HELP-011).
- **A4** (any step) One of the two schools is deactivated: its pending
  requests are withdrawn (FR-SCH-011). Ends.
- **A5** (any step) A representative changes: pending requests pass to the
  new representative; "My school" shows the current account email, hidden
  once that account is deleted (FR-HELP-013, FR-HELP-009).
- **E1** (step 2) A limit is reached: the request is not sent (FR-HELP-007).
  Ends.
- **E2** (step 1) A general user, or the school's own representative, sees
  no "Ask for help" action (FR-HELP-004, FR-HELP-005).

Privacy: the exchange of account emails on acceptance is one of the two
consented exceptions; operators never see the exchanged emails; there is no
public list of schools needing help and no badge or count of help given
(FR-NOTIF-040, FR-HELP-016, FR-HELP-017).

**In demonstrator mode**

- The flow is shown in a live demonstration with test representatives on two
  real schools — verified group with a help offer, request, acceptance — and
  everything is deleted afterwards (FR-HELP-018). Emails go only to team
  addresses (NFR-031).

**End states**

- *Accepted* with contacts exchanged; *refused*; *withdrawn*; or *escalated*
  (UF-26).

*Later:* expiry after 30 days without answer or escalation, the state
*expired*, and list notices of withdrawn and expired requests (FR-HELP-010,
FR-HELP-012, FR-NOTIF-022).

```mermaid
flowchart TD
  A["Ask for help on a verified group"] --> B["Note up to 1000 characters"]
  B --> C{"Within the limits?"}
  C -->|"no"| D["Not sent"]
  C -->|"yes"| E["Pending, receiver notified"]
  E --> F{"Answer within 14 days?"}
  F -->|"no"| G["Requester may ask the operators"]
  G --> H["Escalated, UF-26"]
  F -->|"yes"| I{"Accept or refuse?"}
  I -->|"refuse"| J["Requester notified"]
  I -->|"accept"| K["Consent recorded, emails exchanged"]
  K --> L["Schools talk directly"]
```

---

## 21. UF-20 — Step down as representative / suspended user asks for deletion

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Rep who wants to step down, or a suspended user; then an administrator | End the representative role, or have a suspended account deleted | The **Contact form**; an email to the team's contact address given in the privacy notice; the suspension message on **Sign-in** | Holds the representative role; or the account is suspended | FR-ACC-026, FR-ACC-035, FR-ACC-037, FR-FBK-027, NFR-010 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Contact form** or *Email* | The representative asks to step down, through the contact form (type "request about my account or data") or by writing to the team's contact address. | A form message goes to the administrators' queue; an emailed request is entered by an administrator as a contact message of that type. | FR-ACC-037, FR-FBK-027, FR-ADM-015, NFR-010 |
| 2 | *System* | Handed to UF-28. | An administrator confirms the request through the account's own email address, then removes the representative role. | FR-ACC-026, DEC-184 |
| 3 | **Personal dashboard** and *Email* | The former representative is told. | Ends access to "My school" at once (existing sessions are refused after a role removal); keeps the ended assignment with its dates; notifies the person (list and email). | FR-ACC-037, FR-ACC-026, NFR-019, FR-NOTIF-012 |
| 4 | *System* | — | The school stays participating; its content stays with it; later representatives see earlier items as "submitted by the school's representative"; pending requests and offers pass to the next representative. | FR-SCH-009, FR-ACC-028, FR-ACC-037, FR-HELP-013 |
| 5 | **Sign-in** | A suspended user tries to sign in. | Refuses sign-in and shows the suspension message. | FR-ACC-035 |
| 6 | **Contact form** or *Email* | Asks for the account's deletion, without signing in, through the contact form or by writing to the team's contact address. | Places it in the administrators' queue as a request about one's account or data, to be answered within 15 days. | FR-ACC-035, NFR-010, FR-ADM-015 |
| 7 | *System* | Handed to UF-28. | An administrator confirms the request through the account's own email address, then deletes the account. | FR-ACC-030, DEC-184 |
| 8 | *Email* | The person reads the deletion email. | Sends "account deleted", then nothing more; applies the deletion effects of FR-ACC-031. | FR-NOTIF-011, FR-NOTIF-015, FR-ACC-031 |

**Alternative and error paths**

- **A1** (step 1) The representative deletes their own account instead
  (UF-09): the assignment ends with the account (FR-ACC-029, FR-ACC-031).
- **A2** (step 5) An administrator reinstates the account instead:
  everything is restored (FR-ACC-035).
- **A3** (steps 2, 7) The request is not confirmed from the account's own
  email address: the administrator does not act on it (DEC-184 (2)). Ends.
- **E1** (steps 1, 6) Contact-form validation or rate limit (NFR-021,
  NFR-025), as in UF-06.

**In demonstrator mode**

- The contact form accepts only test accounts and allow-listed addresses;
  the team's contact address is not limited (NFR-001, NFR-010).
- The representative role exists only inside a demonstration session and
  ends with it, so stepping down is not used there (FR-ADM-035).

**End states**

- The role is removed and the school keeps its content; or the suspended
  account is deleted.

```mermaid
flowchart TD
  A{"Who asks?"} -->|"representative"| B["Contact form or email to the team"]
  A -->|"suspended user"| C["Suspension message at sign-in"]
  C --> D["Contact form or email, not signed in"]
  B --> E["Request about account or data in administrators queue"]
  D --> E
  E --> F{"Request type?"}
  F -->|"step down"| G["Administrator removes the role"]
  G --> H["My school closed, person notified, school keeps content"]
  F -->|"delete account"| I["Administrator deletes the account"]
  I --> J["Account deleted email, then nothing"]
```

---

## 22. UF-21 — Moderate a feedback report and handle flags

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Moderator | Publish only reports that respect the community standards, and decide on flagged reports | The moderators' **Work queue** (UF-31); a staff notification | Holds the moderator role; the report's related school is not the one the moderator represents | FR-FBK-006, FR-FBK-008, FR-FBK-010, FR-ADM-008 to FR-ADM-010, FR-ADM-053, FR-ADM-014, FR-HOME-020 |

The duties below belong to moderators only; administrators have no implicit
moderator powers (DEC-135, DEC-136; roles-and-permissions §3 FBK).

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Work queue** | Opens a new report from the moderators' queue (UF-31). | Takes the item for the moderator if nobody has it. | FR-ADM-002, FR-ADM-051, FR-NOTIF-035 |
| 2 | **Report moderation** | Reads the report and checks it against the community standards: no personal data, no insults, no naming of individuals, no advertising, on topic, not a duplicate. | Shows the report as written; never shows the account that submitted it. | FR-FBK-008, FR-FBK-007, FR-FBK-033 |
| 3 | **Report moderation** | Checks each photo for faces, licence plates and names. | — | FR-FBK-006 |
| 4 | **Report moderation** | Publishes the report. | Publishes it labelled "Unverified report" with the follow-up status *received*; makes its photos public; notifies the submitter (UF-04); places it in the operators' queue to triage. | FR-FBK-008, FR-FBK-009, FR-FBK-020, FR-NOTIF-025, FR-NOTIF-027, FR-NOTIF-035 |
| 5 | **Work queue** | Opens a flagged report: one item per report, collecting its open flags. | Shows the standards named by the flaggers, never who flagged. | FR-FBK-030, FR-ADM-009, DEC-184 |
| 6 | **Report moderation** | Keeps the report, or unpublishes it, writing a reason in both cases. | Records one decision for all open flags; the flaggers are not told. Unpublishing hides the report, closes it for good and removes it from the home highlights. | FR-ADM-009, FR-ADM-053, FR-ADM-012, FR-ADM-014 |
| 7 | **Report moderation** | May feature a published report in the home highlights, or remove it. | Featuring a fourth report removes the oldest. | FR-HOME-020, FR-ADM-014 |
| 8 | *System* | — | Logs each decision in the audit log, without the report's text; the item leaves the queue. | FR-ADM-040, FR-ADM-002 |

**Alternative and error paths**

- **A1** (step 4) The report breaks a standard: the moderator rejects it with
  a reason; nobody edits a report's text. The report is closed; the
  submitter receives the reason and may send it again as a new report,
  which may be prefilled (FR-FBK-010, FR-ADM-010, FR-ADM-012). A single
  photo cannot be removed: a report with a photo that breaks the standards is
  rejected, and the submitter sends it again without it (DEC-185 (4)). Ends.
- **A2** (any time) The moderator unpublishes a published report that is not
  flagged, with a reason (FR-ADM-053). Ends.
- **A3** (step 2) The report suggests abuse by its submitter: the moderator
  chooses "Raise abuse case" on **Report moderation** and writes a reason; the
  case becomes an item in the administrators' queue. Only administrators may
  then see the account behind the report, and each viewing is logged
  (FR-FBK-033, FR-NOTIF-035, DEC-185 (1)); continues in UF-28, steps 10–12.
  The moderator still publishes or rejects the report (step 4).
- **E1** (step 1) The report's related school is the one the moderator
  represents: the item is not in their queue and they are not notified
  (FR-ADM-052, FR-NOTIF-036).
- **E2** (step 1) The item is taken by another moderator: it can be acted on
  only after it is reassigned (FR-ADM-051).

**In demonstrator mode**

- Reports are fictitious samples labelled "Sample", or created during a live
  demonstration; staff see session data within their role's permissions
  (FR-FBK-031, FR-ADM-036). Staff roles are shown to partner reviewers in
  guided demonstrations (FR-ADM-037).

**End states**

- The report is published, rejected, kept after flags, or unpublished.

```mermaid
flowchart TD
  A["Moderators work queue"] --> B{"New report or flagged report?"}
  B -->|"new"| C["Check standards and photos"]
  C --> D{"Respects the standards?"}
  D -->|"yes"| E["Published as Unverified report"]
  E --> F["Submitter notified, operators queue"]
  D -->|"no"| G["Rejected with reason, closed"]
  B -->|"flagged"| H["One item for all open flags"]
  H --> I{"Keep or unpublish?"}
  I -->|"keep"| J["Kept, reason recorded"]
  I -->|"unpublish"| K["Unpublished and closed, reason recorded"]
  C --> L{"Abuse by the submitter suspected?"}
  L -->|"yes"| M["Raise abuse case with a reason, administrators queue"]
```

---

## 23. UF-22 — Review submissions, record changes and success stories

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Moderator | Verify school items before they become public or are used | The moderators' **Work queue** (UF-31); a staff notification | Holds the moderator role and does not represent the school concerned | FR-SUB-024 to FR-SUB-030, FR-SUB-033, FR-SCH-013, FR-SCH-018, FR-HBK-016, FR-HELP-002, FR-ADM-006, FR-ACC-019 |

The same steps apply to every item moderators review: the group updates of
a submission, school-situation changes, school-record proposals, success
stories and help offers (FR-SUB-028, FR-HBK-016, FR-HELP-002, FR-ADM-008;
roles-and-permissions §3 SUB, SCH, HBK, HELP).

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Work queue** | Opens a submission, a resubmission or another school item. | A submission and each resubmission is one item; takes it for the moderator if nobody has it. | FR-ADM-002, FR-ADM-051 |
| 2 | **Review item** | Reads the item. | Shows it next to the school's current verified status and its review history; for a submission, shows each group update separately with its note, attachments and any difficulty report. | FR-ADM-006, FR-SUB-018, FR-SUB-020 |
| 3 | **Review item** | Checks each group update: plausible, no serious error or abuse, no personal data in notes and attachments. | — | FR-SUB-030 |
| 4 | **Review item** | Decides each group update separately: approve, request changes or reject, writing a reason for *changes requested* and *rejected*. | Records each review with the moderator and the date. | FR-SUB-024, FR-SUB-025, FR-SUB-029 |
| 5 | *System* | — | An approved group update sets the public group status, its date and the completion score; an approved *implemented* update makes its note and attachments public; the last verified status stays public until a newer update is approved. | FR-SUB-012, FR-SUB-014, FR-SUB-015, FR-SUB-016, FR-SUB-017, NFR-023 |
| 6 | *System* | — | Notifies the representative of each outcome (approved in the list; changes requested or rejected in the list and by email), shown as made by "Moderator"; logs the decision. | FR-NOTIF-016, FR-ADM-043, FR-ADM-040 |
| 7 | **Work queue** | — | The item leaves the queue when its decision is recorded; a submission leaves it when every group update in it is decided. | FR-ADM-002, DEC-185 |

What an approval does for the other items:

- *School-situation change*: it becomes the school's situation, used for
  daily recommendations and never public (FR-SCH-018, FR-SCH-019).
- *School-record proposal*: reviewed as a whole; the values become the
  public record (FR-SCH-013).
- *Success story*: shown on the school page and in the handbook while the
  group is current and verified (FR-HBK-018).
- *Help offer*: checked for advertising and personal data; shown next to its
  group (FR-HELP-002).

**Alternative and error paths**

- **A1** (step 4) A resubmitted item returns as a new review; earlier reviews
  are kept (FR-SUB-026).
- **A2** (step 2) An item's solution group was retired while it was pending:
  it is closed as *withdrawn by the system* (FR-SUB-002).
- **E1** (step 1) The moderator represents the school: the item is not in
  their queue and they are not notified (FR-ACC-019, FR-ADM-004,
  FR-NOTIF-036).
- **E2** (step 1) The item is taken by another moderator: reassign it first
  (FR-ADM-051).

"Verified" means approved in this review; it is never presented as
certification by an authority (FR-SUB-033).

**In demonstrator mode**

- School items exist only in a live demonstration session, where a test
  moderator approves them so the map shows the verified status to the
  session's test accounts; everything is deleted at the end (FR-SUB-034,
  FR-ADM-036).

**End states**

- Each reviewed part is *approved*, *changes requested* or *rejected*.

*Later:* an internal note on group 1 against the Hanoi directives, and a note
of checks done outside the platform (FR-SUB-031, FR-SUB-032); moderators told
when a submission is withdrawn (FR-NOTIF-039).

```mermaid
flowchart TD
  A["Moderators work queue"] --> B{"Represents the school?"}
  B -->|"yes"| C["Item not shown"]
  B -->|"no"| D["Review item with verified status and history"]
  D --> E["Checks each part: plausible, no abuse, no personal data"]
  E --> F{"Decision per part?"}
  F -->|"approve"| G["Public status, date and score updated"]
  F -->|"changes requested"| H["Reason written"]
  F -->|"reject"| H
  G --> I["Representative notified, decision logged"]
  H --> I
```

---

## 24. UF-23 — Follow up a feedback report until it is closed

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Operator | Triage a published report, keep the public informed, reply to the submitter and close the report | The operators' **Work queue** (UF-31); a staff notification | Holds the operator role; the report's related school is not the one the operator represents | FR-FBK-009, FR-FBK-019 to FR-FBK-023, FR-FBK-026, FR-ADM-011 to FR-ADM-013 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Work queue** | Opens a published report to triage. | Takes the item for the operator if nobody has it; shows it overdue when the 7-day first-reply target is missed. | FR-NOTIF-035, FR-ADM-051, FR-ADM-007, FR-FBK-022 |
| 2 | **Report follow-up** | Classifies the report (corrects its category and pollution-cause type), adds internal notes, and assigns it to an operator. | Never shows the submitting account. | FR-FBK-019, FR-FBK-033 |
| 3 | **Report follow-up** | Records the unit it was forwarded to, chosen from the managed list. | — | FR-FBK-019, FR-ADM-013 |
| 4 | **Report follow-up** | Sets the public follow-up status — *received*, *forwarded*, *in progress* — and writes one current progress summary, with the unit and the expected timing as separate fields. | Shows them publicly; "forwarded to" is never presented as that unit's acceptance; records the first reply when this is the first change. | FR-FBK-020, FR-FBK-026, FR-FBK-023 |
| 5 | **Report follow-up** | Sends a private reply to the submitter. | Routes it by the system: by email to a visitor who left an address, or to "My reports" with a list item and an email; records the first reply if it is the first; shown as from "AirConnect Hanoi operators". | FR-FBK-021, FR-NOTIF-025, FR-NOTIF-027, FR-FBK-023, FR-ADM-043 |
| 6 | **Report follow-up** | Sets "Facts checked by the platform team" once the facts are checked. | Replaces the "Unverified report" label. | FR-FBK-009 |
| 7 | **Report follow-up** | Closes the report as *resolved* or *cannot be resolved now*. | Sends the visitor's final email, deletes the visitor's address, records the closing time; the item leaves the queue; the actions are logged. | FR-ADM-012, FR-NOTIF-025, FR-FBK-023, FR-ADM-002, FR-ADM-040 |

**Alternative and error paths**

- **A1** (after step 7) The operator reopens a report closed as *resolved*
  or *cannot be resolved now* (never a rejected one): it returns to *in
  progress*, without the visitor's address (FR-ADM-012). Rejoins step 4.
- **A2** (step 4) The operator features the report in the home highlights,
  or removes it (FR-HOME-020, FR-ADM-014).
- **A3** (any step) The report has Need and Support opinions: the operator
  may connect two users; continues in UF-24.
- **E1** (step 1) The operator represents the report's related school: the
  item is not in their queue (FR-ADM-052).
- **E2** (step 1) The item is taken by another operator: reassign it first
  (FR-ADM-051).

**In demonstrator mode**

- Reports are samples or session data; replies to visitors go only to
  allow-listed addresses (FR-FBK-031, NFR-031).

**End states**

- The report is closed, with its public follow-up status and summary, and
  the visitor's address deleted.

*Later:* reminders on day 5 of the first-reply target and when it is missed
(FR-NOTIF-038); recording unresolved parts for research (FR-FBK-025).

```mermaid
flowchart TD
  A["Operators work queue"] --> B["Report follow-up"]
  B --> C["Classify, internal notes, assign"]
  C --> D["Forwarded-to unit from the list"]
  D --> E["Public follow-up status and progress summary"]
  E --> F["Private reply to the submitter"]
  F --> G{"Facts checked?"}
  G -->|"yes"| H["Facts checked label"]
  G -->|"no"| I{"Ready to close?"}
  H --> I
  I -->|"no"| E
  I -->|"yes"| J["Closed, visitor address deleted"]
  J --> K{"Reopen?"}
  K -->|"yes"| E
```

---

## 25. UF-24 — Connect a "Need" user with a "Support" user

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Operator, then two users | Put a user who needs help in touch with a user who can help, with both agreeing | **Report follow-up** (UF-23) | Holds the operator role; the report is published; one user chose Need and another chose Support | FR-FBK-017, FR-FBK-018, FR-NOTIF-029, FR-NOTIF-051, NFR-006 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Report follow-up** | Sees who chose Need and who chose Support. | Shows these identities to operators only. | FR-FBK-017 |
| 2 | **Report follow-up** | Sends a connection request to one Need user and one Support user. | Sends both a list item and an email, without any contact detail; records the request. | FR-FBK-018, FR-NOTIF-029 |
| 3 | **Personal dashboard** | Each user answers *Agree* or *Decline* in the notification. | — | FR-NOTIF-051 |
| 4 | *Email* | (Both agreed.) | Sends each user the other's account email by email; records both agreements as consents; records the connection; tells the operator in the list. | FR-NOTIF-029, FR-NOTIF-051, NFR-006, FR-FBK-018 |
| 5 | *System* | — | Logs the connection as operator, report and connection identifier, without the users' identities. | FR-ADM-040 |

**Alternative and error paths**

- **A1** (step 3) A user declines: the decline is final; there is no
  reminder and no expiry (FR-NOTIF-051). The operator is told in the list
  (DEC-185 (4)). Ends.
- **A2** (step 3) A user removes or changes the Need or Support opinion, a
  user's account is deleted, or the report is unpublished: the request is
  cancelled; the operator is told in the list (FR-NOTIF-051, FR-ACC-031,
  DEC-185 (4)). Ends.
- **E1** (step 1) The operator represents the report's related school: the
  report is not theirs to handle (FR-ADM-052).

This exchange is one of the two consented exceptions to the rule that no user
sees another's personal information (FR-NOTIF-040, SC-4).

**In demonstrator mode**

- Only test accounts give opinions and answer; emails go only to team
  addresses (NFR-001, NFR-031).

**End states**

- *Connected* with emails exchanged; *declined*; or *cancelled*.

```mermaid
flowchart TD
  A["Operator sees Need and Support users"] --> B["Connection request to both, no contact details"]
  B --> C{"Both agree?"}
  C -->|"yes"| D["Emails exchanged, consents recorded"]
  D --> E["Operator told, connection logged"]
  C -->|"one declines"| F["Declined, final"]
  C -->|"opinion removed or report unpublished"| G["Cancelled"]
```

---

## 26. UF-25 — Follow up difficulty reports

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Operator | Support schools that report difficulties with a solution group | The operators' **Work queue** (UF-31); a staff notification | Holds the operator role and does not represent the school | FR-SUB-020 to FR-SUB-022, FR-ADM-005, FR-ADM-011 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Work queue** | Opens a new difficulty report. | It arrived when the submission was sent, before review; takes the item for the operator if nobody has it. | FR-SUB-022, FR-NOTIF-035, FR-ADM-051 |
| 2 | **Difficulty report follow-up** | Reads the categories, the description, the group and the school. | Shows it to operators, moderators and the school's representative only, never publicly. | FR-SUB-019, FR-SUB-020 |
| 3 | *Outside the platform* | Contacts the school through its public contacts. | — | FR-SUB-021, FR-SCH-021, DEC-185 |
| 4 | **Difficulty report follow-up** | Records the follow-up: *contacted*, with a dated note. | Keeps a dated log of notes. | FR-SUB-021 |
| 5 | **Difficulty report follow-up** | Closes the report with a note. | The item leaves the queue; the action is logged. | FR-SUB-021, FR-ADM-002, FR-ADM-040 |

**Alternative and error paths**

- **A1** (any step) The representative resends the group update with
  changes: the difficulty report is updated; the review outcome does not
  change it (FR-SUB-022). A closed report returns to *open* (DEC-185 (4)).
- **A2** (step 4) The operator closes the report without the *contacted*
  step (FR-SUB-021).
- **E1** (step 1) The operator represents the school: the item is not in
  their queue (FR-ADM-005).

Administrators see difficulty reports only as counts on the analytics page
(FR-SUB-020, FR-ADM-044).

**In demonstrator mode**

- Difficulty reports exist only in a live demonstration session and are
  deleted at its end (FR-SUB-034, FR-ADM-034).

**End states**

- The difficulty report is *contacted* or *closed*, with its log of notes.

```mermaid
flowchart TD
  A["Operators work queue"] --> B{"Represents the school?"}
  B -->|"yes"| C["Item not shown"]
  B -->|"no"| D["Difficulty report: categories, description, group"]
  D --> E["Contacts the school outside the platform"]
  E --> F["Records contacted with a dated note"]
  F --> G["Closes with a note"]
  D --> G
```

---

## 27. UF-26 — Handle a help escalation

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Requesting rep, then an operator | Get an answer to a help request left without one for 14 days | **My school** (requester); the operators' **Work queue** (UF-31) | A pending help request has had no answer for 14 days; the operator does not represent either school | FR-HELP-011, FR-HELP-016, FR-NOTIF-023, FR-NOTIF-024, FR-ADM-005 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | *Email* and **Personal dashboard** | After 14 days, the requester is told they can ask the operators; the receiving representative is reminded. | This is the only automatic reminder. | FR-NOTIF-023 |
| 2 | **My school** | The requester asks the operators privately. | Sets the request to *escalated*, which no longer expires; notifies the operators (list and email) and places the escalation in their queue. | FR-HELP-011, FR-NOTIF-024, FR-NOTIF-035 |
| 3 | **Help escalation** | An operator opens the escalation. | Shows the request in full, without the representatives' email addresses. | FR-HELP-016 |
| 4 | **Help escalation** | Sends a reminder to the receiving school. | Delivers it to the receiving representative in the list and by email; the operator cannot force an answer. | FR-HELP-011, FR-NOTIF-024 |
| 5 | **My school** | The receiving representative accepts or refuses. | Proceeds as in UF-19 (emails exchanged on acceptance). | FR-HELP-008, FR-HELP-009 |
| 6 | **Help escalation** | The operator records the outcome *answered*. | The item leaves the queue; the action is logged. | FR-HELP-011, FR-ADM-002, FR-ADM-040 |

**Alternative and error paths**

- **A1** (step 5) The receiving school does not answer: the operator records
  *no response* and the request is *closed* (FR-HELP-011). There is no fixed
  delay; the 7-day overdue mark guides the operator (FR-ADM-007,
  DEC-185 (4)). Ends.
- **A2** (step 5) When the school answers, the operator is told in the list
  and records *answered* (DEC-185 (4)).
- **A3** (any step) The requesting representative withdraws the request: the
  escalation closes and the item leaves the operators' queue (DEC-188, DEC-189 (2)). Ends.
- **E1** (step 3) The operator represents one of the two schools: the item is
  not theirs to handle (FR-ADM-005).

Escalation is private: it never goes through the public feedback board
(FR-HELP-011, DEC-086). Operators see other help requests only as counts
(FR-HELP-016).

**In demonstrator mode**

- Help requests exist only in a live demonstration session; emails go only
  to team addresses (FR-HELP-018, NFR-031).

**End states**

- The escalation is closed as *answered* (accepted or refused) or *no
  response*.

```mermaid
flowchart TD
  A["14 days without answer"] --> B["Requester told, receiver reminded"]
  B --> C{"Requester asks the operators?"}
  C -->|"no"| D["Request stays pending"]
  C -->|"yes"| E["Escalated, operators notified"]
  E --> F["Operator reminds the receiving school"]
  F --> G{"School answers?"}
  G -->|"yes"| H["Outcome answered"]
  G -->|"no"| I["Outcome no response, closed"]
```

---

## 28. UF-27 — Write, publish and update articles and the infographic; expert-review label

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Editor; administrator for the expert-review label | Publish clear, correctly labelled guidance, including articles sent by schools | The editors' section of the **Staff area**; the editors' **Work queue** (UF-31) for representatives' articles | Holds the editor role (the administrator role for the label) | FR-HBK-006, FR-HBK-007, FR-HBK-009, FR-HBK-011, FR-HBK-013, FR-HBK-015, FR-HOME-023, FR-ADM-016, FR-ADM-017, FR-ADM-019 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Article editor** | The editor writes an article: title, summary, body with illustrations, type, related solution groups, credit, references. | — | FR-HBK-006, FR-HBK-003, FR-HBK-002 |
| 2 | **Article editor** | Sets the credit — "Editorial team", a school's name or the source organisation — and notes a person's consent if a name is shown. | — | FR-HBK-009 |
| 3 | **Article editor** | Checks that text and images contain no personal data without consent, that nothing contradicts the Hanoi directives' thresholds, and that any air-quality value names its index. | — | FR-HBK-011, FR-HBK-015 |
| 4 | **Article editor** | Marks the article as health-related when it is. | Labels it "Draft — not yet reviewed by experts". | FR-HBK-013 |
| 5 | **Article editor** | Saves a draft, then publishes it. | Publishes without a second review. | FR-HBK-006 |
| 6 | **Article editor** | Edits a published article later. | Keeps it published and adds a version; brings back the draft label if it applies. | FR-HBK-006, FR-ADM-016, FR-ADM-017 |
| 7 | **Home content editor** and **Guidance texts** | Edits the infographic and the guidance texts: general response scenarios, daily-recommendation texts (wording only, under fixed keys) and health advice per VN_AQI level. | Keeps previous versions; labels the content "Draft — not yet reviewed by experts" until reviewed. | FR-HOME-023, FR-ADM-016, FR-ADM-019, FR-HOME-017, FR-DASH-008, FR-AQ-025 |
| 8 | **Expert review** | An administrator removes the draft label, recording the reviewing expert's name and qualification, with the expert's consent, and the date. | Shows them publicly with the content; any later edit brings the label back. | FR-ADM-017 |

*Review of a representative's article.*

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 9 | **Work queue** | The editor opens a representative's article. | Excludes articles from the school the editor represents. | FR-HBK-007, FR-ADM-005, FR-NOTIF-035 |
| 10 | **Article editor** | Reviews it without editing it, and approves it, requests changes or rejects it, with a reason. | Approval publishes it credited to the school; the representative is notified as in UF-15, the reviewer shown as "Editor"; the decision is logged. An editor who wants changes requests them (DEC-185 (4)). | FR-HBK-007, FR-HBK-010, FR-NOTIF-017, FR-ADM-043, FR-ADM-040, DEC-185 |

**Alternative and error paths**

- **A1** (step 6) The editor unpublishes an article: it is hidden and kept,
  and can be published again (FR-HBK-006, FR-ADM-020).
- **A2** (after A1) Published content must be deleted, for example after a
  take-down request: only an administrator deletes it, and this is logged
  (FR-ADM-020, FR-ADM-040).
- **A3** (step 7) The rules that select daily recommendations cannot be
  edited by anyone in the platform (FR-ADM-019).
- **E1** (step 9) The editor represents the school: the article is not in
  their queue (FR-ADM-005).

The about block is edited by administrators only (UF-29, FR-ADM-018).

**In demonstrator mode**

- Summaries of real sources are labelled "Draft — not yet reviewed by
  experts" and fictitious examples "Sample"; staff mark sample items when
  creating them (FR-HBK-014, FR-ADM-038).

**End states**

- Articles, the infographic and guidance texts are published with their
  versions and labels; a representative's article is published or sent back.

*Later:* publishing material from providers, experts or the research team
(FR-HBK-008) and operators' anonymised drafts (FR-HBK-012).

```mermaid
flowchart TD
  A{"Own article or a representatives article?"} -->|"own"| B["Write, credit, check personal data"]
  B --> C{"Health-related?"}
  C -->|"yes"| D["Draft label"]
  C -->|"no"| E["Save draft, publish"]
  D --> E
  E --> F["Later edits add versions, label back"]
  A -->|"representative"| G["Review: approve, changes or reject"]
  G --> H{"Approved?"}
  H -->|"yes"| I["Published, credited to the school"]
  H -->|"no"| J["Representative notified with reason"]
  D --> K["Administrator records the expert review"]
```

---

## 29. UF-28 — Manage accounts and staff roles; suspend, reinstate, delete

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Administrator | Keep access under control and answer requests about accounts and data | The administrators' section of the **Staff area**; a contact message of type "request about my account or data" in the administrators' **Work queue** (UF-31) | Holds the administrator role | FR-ACC-017, FR-ACC-020, FR-ACC-026, FR-ACC-030, FR-ACC-033, FR-ADM-021 to FR-ADM-023, FR-ADM-040, NFR-010 |

Only administrators see account data (DEC-140; roles-and-permissions §3 ACC).

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Account administration** | Searches an account by email. | Shows its display name, roles, linked school, creation date and last sign-in; never the age-confirmation and consent records, except to answer a request about the person's data. | FR-ADM-022 |
| 2 | **Account administration** | Grants or removes a staff role (editor, moderator, operator, administrator). | Refuses to remove the administrator role from the last administrator; notifies the person (list and email); a removal refuses existing sessions at once and returns the person's taken queue items to the queue; logs the change. | FR-ACC-017, FR-ACC-020, FR-NOTIF-012, NFR-019, FR-ADM-003, FR-ADM-040 |
| 3 | **Account administration** | Suspends an account, writing a reason. | Keeps the reason on the account; refuses sign-in with a suspension message that states the reason (not the email); keeps roles and content; notifies the person; sends only account and security emails from now on; logs it. | FR-ADM-023, FR-ACC-035, FR-NOTIF-012, FR-NOTIF-014, NFR-019, FR-ADM-040, DEC-185 |
| 4 | **Account administration** | Reinstates a suspended account. | Restores everything; notifies the person; logs it. | FR-ACC-035, FR-NOTIF-012, FR-ADM-040 |
| 5 | **Account administration** | Deletes an account, choosing a reason category: at the person's request, breach of the platform's rules, under 16, other. | Records the category in the audit entry, without free text; applies the effects of FR-ACC-031; sends "account deleted", then nothing. | FR-ADM-023, FR-ACC-030, FR-ACC-031, FR-NOTIF-011, FR-NOTIF-015, DEC-159 |

*Requests about an account or data* (contact messages of that type, which
stay with administrators):

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 6 | **Contact message** | Opens the request; enters it first as a contact message if it came by email to the team's contact address. | Keeps the sender's address hidden; the answer is due within 15 days. | NFR-010, FR-ADM-015 |
| 7 | *Email* | Confirms the request through the account's own email address before acting. | — | DEC-184 |
| 8 | **Account administration** | Acts on it: shows the data held, including age-confirmation and consent records, without correcting it (DEC-156, DEC-189 (7)); removes the representative role of a person stepping down (UF-20); or deletes a suspended account on request (step 5). | Removing the representative role ends access to "My school" at once and keeps the ended assignment; logs the action. | FR-ADM-022, FR-ACC-026, FR-ACC-037, FR-ACC-035, FR-ADM-040 |
| 9 | **Contact message** | Replies and closes the message. | Emails the reply from the no-reply address. | FR-ADM-015 |

*Abuse cases* raised by moderators (UF-21):

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 10 | **Work queue** | Opens an abuse case from the administrators' queue. | Shows the report and the moderator's reason. | FR-NOTIF-035, FR-FBK-033, DEC-185 |
| 11 | **Account administration** | Views the account that submitted the report, only to handle the case. | Logs each viewing in the audit log. | FR-FBK-033, FR-ADM-040 |
| 12 | **Account administration** | Takes the action the case calls for — for example suspending (step 3) or deleting (step 5) the account — and records the outcome. | The item leaves the queue when the outcome is recorded. | FR-ACC-030, FR-ADM-002, DEC-185 |

**Alternative and error paths**

- **A1** (step 2) An administrator grants a staff role to themselves, for
  example to act as moderator: allowed and logged; administrators have no
  implicit powers of other roles (FR-ACC-033, DEC-136).
- **A2** (step 2) A staff member gives up their own role; the last
  administrator cannot give up the administrator role or delete their own
  account (FR-ACC-033, FR-ACC-020).
- **A4** (step 7) The request is not confirmed from the account's own
  address: the administrator does not act on it (DEC-184 (2)). Ends.
- **A5** (step 12) The outcome is chosen from a fixed list: no action, account
  suspended, account deleted (DEC-186 (2)).
- **E1** (step 2) Removing the administrator role from the last
  administrator: refused (FR-ACC-020).

The audit log records who did what, when and on which item, never
user-written text, visitor emails or Need / Support identities
(FR-ADM-040).

**In demonstrator mode**

- Administrators create and label test accounts (UF-32, FR-ACC-036).

**End states**

- Roles granted or removed; an account suspended, reinstated or deleted; a
  request answered and closed.

```mermaid
flowchart TD
  A["Account administration: search by email"] --> B{"Action?"}
  B -->|"role"| C{"Last administrator losing the role?"}
  C -->|"yes"| D["Refused"]
  C -->|"no"| E["Role changed, person notified, logged"]
  B -->|"suspend"| F["Reason kept, sign-in refused, logged"]
  B -->|"delete"| G["Reason category logged, account erased"]
  H["Request about account or data"] --> I{"Confirmed from the account address?"}
  I -->|"no"| J["No action"]
  I -->|"yes"| K["Data shown, role removed or account deleted"]
  K --> L["Reply emailed, message closed"]
  M["Abuse case from a moderator"] --> N["Submitter account viewed, viewing logged"]
  N --> O["Outcome recorded, item leaves the queue"]
```

---

## 30. UF-29 — Manage school records, spreadsheet import, reference lists, about block

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Administrator | Keep the school list, solution groups and reference lists correct, and maintain the about block | The administrators' section of the **Staff area** | Holds the administrator role | FR-SCH-011, FR-SCH-014, FR-SCH-027, FR-ADM-027, FR-SUB-001, FR-SUB-002, FR-ADM-031, FR-ADM-032, FR-ADM-018 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **School import** | Uploads a spreadsheet prepared from the template, compiled from public sources. | Validates it and previews new and duplicate records (same school code or, without a code, same name, ward / commune and level) before import. | FR-ADM-027, FR-SCH-027 |
| 2 | **School import** | Confirms the import. | Creates the records, each noting its source; the schools are not participating until a representative accepts an invitation; the action is logged. | FR-ADM-027, FR-SCH-027, FR-SCH-009, FR-ADM-040 |
| 3 | **School administration** | Adds or edits a single school directly, without review. | Uses the levels, ownership types and 126 wards / communes; keeps Vietnamese names; logs the change. | FR-SCH-001 to FR-SCH-005, FR-SCH-014, FR-ADM-040 |
| 4 | **School administration** | Deactivates or reactivates a school. | Deactivation removes it from the map, keeps its submissions, blocks "My school", revokes its pending invitation, withdraws its pending help requests and makes users' links inactive; reactivation restores access and links. | FR-SCH-011 |
| 5 | **Solution groups** | Adds, renames, edits, retires or reinstates a solution group. | A retired group leaves submissions, the map and the score; its history is kept; pending items on it are withdrawn by the system. | FR-SUB-001, FR-SUB-002 |
| 6 | **Reference lists** | Adds, renames or retires (never deletes) a difficulty category, a pollution-cause type or a forwarded-to unit. | Article types and wards / communes cannot be changed. | FR-ADM-031 |
| 7 | **Monitoring stations** | Hides a faulty station. | Recomputes the nearest stations; stations themselves come from the data source. | FR-ADM-032, FR-AQ-016 |
| 8 | **Home content editor** | Edits the about block. | Only administrators edit it. | FR-ADM-018, FR-HOME-007 |

**Alternative and error paths**

- **A1** (step 1) Duplicate records are found: they are skipped and listed;
  the administrator edits existing schools one by one (DEC-185 (4)).
- **A2** (step 3) The administrator represents the school: they cannot edit
  its record directly; the change goes to moderator review (FR-ADM-052,
  UF-16).
- **E1** (step 1) The spreadsheet fails validation: nothing is imported
  (FR-ADM-027). Rejoins step 1.

**In demonstrator mode**

- The platform holds every primary-to-upper-secondary school of two or three
  selected wards / communes (FR-ADM-028); no fictitious data is attached to
  a real school (FR-ADM-039).

**End states**

- School records, solution groups, reference lists, stations and the about
  block are up to date, and every change is logged.

*Later:* closing a pending proposal as outdated after a direct edit
(FR-ADM-029); a warning before adding a solution group (FR-ADM-030); no
automated crawling of school data (FR-SCH-028).

```mermaid
flowchart TD
  A["Administrators section"] --> B{"Task?"}
  B -->|"import"| C["Upload template spreadsheet"]
  C --> D{"Valid?"}
  D -->|"no"| C
  D -->|"yes"| E["Preview new and duplicate records, import"]
  B -->|"school"| F["Add, edit, deactivate or reactivate"]
  B -->|"lists"| G["Solution groups and reference lists"]
  B -->|"stations"| H["Hide a faulty station, nearest recomputed"]
  B -->|"about"| I["Edit the about block"]
```

---

## 31. UF-30 — Monitor: analytics, CSV export, status page, audit log

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Administrator; operator for the analytics page | Follow how the platform is used, report to partners and keep it running | The **Staff area**; a failure alert | Analytics page: administrator or operator; export, status page, audit log: administrator | FR-ADM-041, FR-ADM-044, FR-ADM-046, FR-ADM-048, FR-ADM-049, NFR-024, NFR-053 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Analytics** | Opens the analytics page. | Computes on display: participating schools; share with at least one verified group; share with groups 2 and 3 verified; verified updates per month; pending items per role; reports handled and time to first reply; articles published; help requests, acceptances and connections; difficulty reports by category and group; 7-day average AQI per station. | FR-ADM-044, NFR-060 |
| 2 | **Analytics** | An administrator exports the figures as CSV, by month and by ward / commune. | Generates the file on demand without storing it; suppresses cells counting fewer than 5; gives difficulty reports only as counts by category and group, never by school; includes no contact detail and no air-quality figures until WAQI answers; protects cells against formula injection; logs the export. | FR-ADM-046, NFR-024, NFR-053, FR-ADM-040 |
| 3 | **Status page** | Opens the status page. | Shows the last successful air-quality fetch, stations reporting and stations older than 2 hours, the state of the hourly alert check, and failed emails with addresses partly masked. | FR-ADM-048 |
| 4 | *Email* and **Personal dashboard** | Receives a failure alert. | Notifies administrators when the air-quality feed has failed for more than 3 hours or email failures are frequent. | FR-ADM-049 |
| 5 | **Audit log** | Reads the audit log. | Shows entries to administrators only; nobody can edit or delete them; deleted staff appear by role and internal identifier. | FR-ADM-041, FR-ADM-042, FR-ADM-040 |

Analytics never rank schools, count article views or track behaviour
(FR-ADM-045, a Won't row that states this exclusion).

**Alternative and error paths**

- **A1** (step 1) An operator opens the page: same figures; no export, status
  page or audit log (roles-and-permissions §3 ADM).
- **A2** (steps 1, 5) The analytics page shows figures by month; the audit
  log is filtered by date, role, action and item (DEC-185 (4)).

**In demonstrator mode**

- Analytics figures are labelled "Sample" (FR-ADM-044).

**End states**

- Figures read or exported; failures seen; actions traced.

*Later:* workload per role and schools without a verified update for
6 months (FR-ADM-047); the demonstrator label in CSV exports (NFR-058); the
threshold for "frequent" email failures (NFR-029).

```mermaid
flowchart TD
  A["Staff area"] --> B{"Page?"}
  B -->|"analytics"| C["Figures computed on display"]
  C --> D{"Administrator exports?"}
  D -->|"yes"| E["CSV by month and ward, small cells suppressed, logged"]
  B -->|"status"| F["Feed, stations, alert check, failed emails"]
  B -->|"audit"| G["Read-only audit log"]
  H["Feed or email failure"] --> I["Administrators notified"]
```

---

## 32. UF-31 — Work through my staff queue

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Staff (editor, moderator, operator, administrator) | Find, take and complete the items routed to one's role; the entry flow for UF-21 to UF-30 | "Staff area" on the **Personal dashboard**; a staff notification | Holds at least one staff role | FR-ADM-001 to FR-ADM-005, FR-ADM-007, FR-ADM-051, FR-ADM-052, FR-NOTIF-034 to FR-NOTIF-036 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | *Email* and **Personal dashboard** | Receives a staff notification. | Notifies every holder of the role of a new item (list and email); once the item is assigned, only the assignee. | FR-NOTIF-034 |
| 2 | **Staff area** | Opens the Staff area from the dashboard. | Shows one section per staff role held; no separate staff sign-in. | FR-ADM-001 |
| 3 | **Work queue** | Opens the queue of a role. | Lists the items routed to it, oldest first, with pending counts and filters by item type, school, overdue and "mine"; marks overdue items (7-day first-reply target, for a report only while its first reply is missing; otherwise 7 days waiting); the 14-day help escalation is a reminder, not a queue mark (DEC-189 (7), (8)); a person with several roles sees each item once. | FR-ADM-002, FR-ADM-004, FR-ADM-007, FR-FBK-022, FR-NOTIF-035 |
| 4 | **Work queue** | Takes an item, or acts on an unassigned one. | Shows who handles it. | FR-ADM-003, FR-ADM-051 |
| 5 | The item's screen | Handles it in the role's flow: UF-21 or UF-22 (moderators), UF-23, UF-25 or UF-26 (operators), UF-27 (editors), UF-28 or contact messages (administrators), including abuse cases. | — | FR-ADM-008, FR-ADM-011, FR-ADM-016 |
| 6 | **Work queue** | Records the decision or follow-up. | The item leaves the queue: review or moderation decision, report closed, difficulty report closed, escalation outcome, contact message closed, abuse-case outcome; a submission leaves when every group update is decided. | FR-ADM-002, DEC-185 |

Routing: moderators receive submissions and resubmissions, school-record and
school-situation changes, success stories, help offers, and new and flagged
feedback reports; editors receive representatives' articles; operators
receive difficulty reports, published reports to triage and help
escalations; administrators receive contact messages and abuse cases raised
by moderators (FR-NOTIF-035).

*Contact messages* (administrators' queue):

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 7 | **Contact message** | An administrator reads a message (*new*). | Never shows the sender's address. | FR-ADM-015 |
| 8 | **Contact message** | Passes it to the operators', moderators' or editors' queue, except a request about one's account or data, which stays with administrators (UF-28). | Moves the item to that queue, whose holders then handle it. | FR-ADM-015 |
| 9 | **Contact message** | A handler of the current queue replies, possibly several times, and closes it, also straight from *new*. | Emails each reply from the no-reply address to the sender's address; the first reply sets *answered*; a closed message is not reopened. | FR-ADM-015 |

**Alternative and error paths**

- **A1** (step 4) A holder of the same role releases or reassigns an item;
  an item taken by someone else can be acted on only after reassignment
  (FR-ADM-003, FR-ADM-051).
- **A2** (step 4) The assignee loses the role, is suspended or deleted: the
  item returns to the queue (FR-ADM-003).
- **A3** (step 3) An item concerns the school the staff member represents
  (or a feedback report whose related school it is): it is not in their
  queue and they are not notified (FR-ADM-004, FR-ADM-005, FR-ADM-052,
  FR-NOTIF-036).
- **A4** (step 2) An administrator has no section for other roles; to act as
  one, they grant themselves the role, which is logged (FR-ACC-033, DEC-136).
- **A5** (step 1) A staff member switched off staff emails: items still
  appear in the list (FR-NOTIF-004).
- **A6** (step 8) A school's request to take part may lead to an invitation
  (UF-13).

**In demonstrator mode**

- Staff see demonstration-session data within their role's permissions,
  labelled "Live demonstration — Sample" (FR-ADM-036).

**End states**

- Every item is decided, or taken and in progress.

*Later:* one notification per item for people holding several roles
(FR-NOTIF-037); first-reply reminders to operators (FR-NOTIF-038).

```mermaid
flowchart TD
  A["Staff notification"] --> B["Staff area, one section per role held"]
  B --> C["Work queue: oldest first, counts, overdue marks"]
  C --> D{"Item from own school?"}
  D -->|"yes"| E["Not shown"]
  D -->|"no"| F{"Taken by someone else?"}
  F -->|"yes"| G["Reassign first"]
  G --> H
  F -->|"no"| H["Take and handle in the role flow"]
  H --> I["Decision recorded, item leaves the queue"]
```

---

## 33. UF-32 — Prepare the demonstrator: test accounts and sample set

*This flow exists only in demonstrator mode.* It is the exception to the
main-path rule: every step below applies only while demonstrator mode is on
(FR-ACC-038).

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| The team, then an administrator | Make the online demonstrator ready to be shown: test accounts, real schools, labelled sample content, and the protections of demonstrator mode | The platform's configuration; the administrators' section of the **Staff area** | The platform is installed with its first administrator (FR-ACC-020) | FR-ACC-038, FR-ACC-032, FR-ACC-036, NFR-001, NFR-002, NFR-031, NFR-036, NFR-037, NFR-055, FR-ADM-028, FR-ADM-037 to FR-ADM-039 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | *System* (configuration) | The team switches demonstrator mode on. | Turns on every demonstrator-only mechanism together: test accounts, demonstration sessions, Sample labels, the demonstrator band, forms limited to test accounts and allow-listed addresses, the email allow-list and the request not to be indexed. | FR-ACC-038 |
| 2 | *System* (configuration) | The team keeps the email allow-list as configuration, outside the interface. | Makes it impossible to send email to any address outside the team's list; emails are marked "[Demonstrator]". | NFR-031, FR-NOTIF-046 |
| 3 | Every page | — | Shows the band "Demonstrator — sample content, forms limited to test accounts"; asks search engines not to index the site; keeps it readable by everyone. | NFR-055, NFR-002, NFR-001 |
| 4 | **Account administration** | An administrator creates labelled test accounts for the roles general user, editor, moderator, operator and administrator, each with its own email address, and grants the staff roles. | Labels them as test accounts; each account verifies its address before use. The school-representative role is not granted here: it exists only inside a demonstration session (UF-33). | FR-ACC-032, FR-ACC-036, FR-ACC-007, FR-ACC-006, FR-ACC-017, FR-ADM-035 |
| 5 | **Registration** | A team member or partner reviewer with an allow-listed address registers. | Accepts only allow-listed addresses and labels the account as a test account automatically; anyone else sees "Demonstrator — forms are limited to test accounts". | NFR-001, FR-ACC-036, DEC-183 |
| 6 | **Account administration** | Gives each partner reviewer a labelled non-staff test account (general user). | — | FR-ADM-037 |
| 7 | **School import** | Loads every primary-to-upper-secondary school of the two or three selected wards / communes, as in UF-29. | Every solution group shows *not reported*; no fictitious data is attached to a real school. | FR-ADM-028, FR-ADM-027, FR-SCH-023, FR-ADM-039 |
| 8 | **Sample items** | Loads a labelled sample set (sample articles, feedback reports, recommendations). | Labels each item "Sample"; attaches none to a real school. | NFR-036, FR-ADM-038, FR-ADM-039, DEC-182 |
| 9 | Any staff screen | Staff create further sample items by hand, marking them "Sample" when creating them. | — | FR-ADM-038, FR-ACC-036 |
| 10 | **Personal dashboard** | A test general user links a real school. | Shows the dashboard for the demonstration: air quality, health text, scenario, sample recommendation and, when the level reaches a threshold, an alert. | FR-DASH-024, FR-DASH-011 |
| 11 | *System* | Before going online, the team completes the go-live checklist. | Checks: no secret in the repository, no fictitious seed data, WAQI notified, legal pages published, email allow-list configured, demonstrator mode on. | NFR-037, FR-AQ-007, NFR-057 |

**Alternative and error paths**

- **A1** (step 8) An administrator lists the sample items and removes them
  together (FR-ADM-038).
- **A2** (any time) A person asks for their data to be deleted: demonstrator
  data is deleted on request and when the demonstrator ends; the retention
  periods of NFR-012 apply once real users are admitted (NFR-012, DEC-169).
- **A3** (step 1) Switching demonstrator mode off makes the platform serve
  real users without code changes; opening to real users needs a new
  decision at the pilot (FR-ACC-038, NFR-001, SC-6).
- **E1** (step 5) The address is not on the allow-list: registration is
  refused with the demonstrator notice (NFR-001).
- **E2** (step 8) A sample item would be attached to a real school: not
  allowed (FR-ADM-039).
- A sample set is prepared from a template file, validated and previewed
  before loading, like the school import (DEC-186 (2)).

**End states**

- The demonstrator is online, labelled, not indexed, with test accounts, real
  schools showing *not reported*, and a removable sample set.

*Later:* the demonstrator label in link previews, exports and emails
(NFR-058); the checklist before each partner review (NFR-034); the monthly
cost ceiling (NFR-040).

```mermaid
flowchart TD
  A["Team switches demonstrator mode on"] --> B["Email allow-list, band, no indexing"]
  B --> C["Administrator creates labelled test accounts"]
  C --> D{"Partner reviewer?"}
  D -->|"yes"| E["Non-staff test account"]
  D -->|"no"| F["Staff roles granted to test accounts"]
  E --> G["Real schools of the selected wards loaded"]
  F --> G
  G --> H["Labelled sample set loaded"]
  H --> I["Go-live checklist completed"]
  I --> J{"Remove the sample set?"}
  J -->|"yes"| K["Sample items removed together"]
```

---

## 34. UF-33 — Run a live demonstration session and end it

*This flow exists only in demonstrator mode.* It is the exception to the
main-path rule: every step below applies only while demonstrator mode is on
(FR-ACC-038).

| Actor | Goal | Entry points | Preconditions | Requirements |
|---|---|---|---|---|
| Administrator, test accounts of the team, partner reviewer | Show every module end to end on real schools, then leave no trace | The administrators' section of the **Staff area** | Demonstrator mode is on (UF-32); no other session is open | FR-ADM-033 to FR-ADM-037, FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HELP-018, FR-DASH-024, FR-NOTIF-046, FR-NOTIF-047, SC-1 |

| # | Screen | Actor does | System does | Rows |
|---|---|---|---|---|
| 1 | **Demonstration session** | The administrator opens a session, choosing real schools and labelled test accounts. | Refuses if another session is open; starts tagging everything created in the session. | FR-ADM-033 |
| 2 | **Demonstration session** | Assigns the school-representative role directly to chosen test accounts, each for a chosen school. | The role holds only within the session; real accounts obtain it only by invitation; a school with a test representative counts as participating within the session. | FR-ADM-035, FR-SCH-025, FR-HELP-005 |
| 3 | *System* | — | Labels session data "Live demonstration — Sample" and shows it only to the session's test accounts and to signed-in staff within their role's permissions; visitors and other users see the schools as before; session data never appears on the home. | FR-ADM-036, FR-SCH-026, FR-MAP-005, FR-HOME-018 |
| 4 | **My school**, then **Review item** | A test representative completes the school situation and sends a submission (UF-14); a test moderator approves it (UF-22). | The map shows the verified status to the session's accounts. | FR-SUB-034 |
| 5 | **My school**, **Help offer form**, **Help request form** | Test representatives on two real schools show the help flow: a verified group with a help offer, a request, an acceptance (UF-18, UF-19). | — | FR-HELP-018 |
| 6 | **Personal dashboard** | A test general user linked to a session school shows the dashboard, including a recommendation based on the school situation. | — | FR-DASH-024 |
| 7 | *Email* | — | Sends the session's emails for real, only to addresses controlled by the team, marked "[Demonstrator]". | FR-NOTIF-046, NFR-031 |
| 8 | Public screens and **Personal dashboard** | The partner reviewer explores on their own with a non-staff test account; the team shows the representative and staff roles in a guided demonstration. | — | FR-ADM-037 |
| 9 | **Demonstration session** | The administrator runs "End and delete". | Deletes everything tagged with the session, including notifications and the test accounts' consent records; removes the test representatives' role; returns the schools to *not reported*; keeps only the session log and the session's audit entries. | FR-ADM-034, FR-NOTIF-047, FR-SCH-025 |

**Alternative and error paths**

- **A1** (step 9) The session is still open after 24 hours: the
  administrator who opened it is reminded (list and email) (FR-ADM-034).
- **A2** (step 4) Success stories, articles, feedback reports, flags and
  other items created in the session are tagged and deleted with it
  (FR-ADM-033, FR-HBK-019).
- **A3** (step 9) Emails already sent cannot be recalled (FR-NOTIF-047).
- **A4** (after step 9) Administrators read the session log (FR-ADM-034,
  FR-ADM-036).
- **E1** (step 1) Another session is open: the new one cannot be opened
  (FR-ADM-033).
- **E2** (step 2) The account chosen is not a labelled test account: the role
  cannot be assigned (FR-ADM-035).
- **E3** (step 6) The air quality is below the alert thresholds during the
  session: no alert is shown; the team explains the alert in the guided
  demonstration (FR-DASH-024, DEC-186 (1)).
- "End and delete" asks for a confirmation naming the schools and the number
  of items to be deleted (DEC-186 (2)).

**End states**

- Every module was shown on real schools; after "End and delete" the schools
  show *not reported* again and only the session log and audit entries
  remain.

*Later:* within 24 hours before a scheduled partner review, a production
checklist, no deployment, and one team member on call (NFR-034).

```mermaid
flowchart TD
  A{"Another session open?"} -->|"yes"| B["Cannot open"]
  A -->|"no"| C["Open session: real schools and test accounts"]
  C --> D["Test representatives assigned within the session"]
  D --> E["Submission sent and approved, map verified for the session"]
  E --> F["Help offer, request and acceptance"]
  F --> G["Dashboard of a test general user"]
  G --> H["Partner reviewer explores alone"]
  H --> I{"Open more than 24 hours?"}
  I -->|"yes"| J["Administrator reminded"]
  I -->|"no"| K["End and delete"]
  J --> K
  K --> L["Schools back to not reported, log and audit kept"]
```

---

## 35. Screen inventory

Every screen named in the flows, once each.

| Screen | Purpose | Who can open it | Flows |
|---|---|---|---|
| **Home** | Entry page: about block, city air quality, infographic, highlights, calls to action | Everyone | UF-01, UF-02, UF-03, UF-05, UF-06, UF-07, UF-08, UF-12 |
| **School map** | Map and list of participating schools, with search, filters and legend | Everyone | UF-02, UF-11 |
| **School page** | One school's public information, group statuses, completion score, help offers, success stories and nearest-station air quality; "Link this school", "Ask for help" and the "My school" shortcut by role | Everyone | UF-01, UF-02, UF-11, UF-14, UF-15, UF-16, UF-18, UF-19 |
| **Handbook** | Published articles by type, newest first, and the "Success stories" list | Everyone | UF-01, UF-03 |
| **Article page** | One article with credit, dates, labels, rating and sharing | Everyone (rating: signed-in users) | UF-01, UF-02, UF-03, UF-12, UF-17 |
| **Success story page** | One school's success story, with sharing | Everyone | UF-03, UF-17 |
| **Feedback board** | List of published feedback reports, with filters | Everyone | UF-04, UF-05 |
| **Feedback report page** | One published report with its label, follow-up status, progress summary and opinion counts; opinions and flags | Everyone (opinions and flags: signed-in users) | UF-01, UF-04, UF-05, UF-12 |
| **Feedback report form** | Submit a feedback report | Everyone (in demonstrator mode: test accounts and allow-listed addresses) | UF-04 |
| **My reports** | The person's own reports, follow-up statuses and private replies | Signed-in users | UF-04 |
| **Contact form** | Private message to the team, five types | Everyone (in demonstrator mode: test accounts and allow-listed addresses) | UF-04, UF-06, UF-20 |
| **Legal pages** | Privacy notice, terms of use, community standards, data sources and attribution, about and disclaimer, accessibility statement | Everyone | UF-07 |
| **Registration** | Create a general-user account (16+) | Visitors (in demonstrator mode: allow-listed addresses) | UF-07, UF-13, UF-32 |
| **Email verification** | Confirm an email address from the emailed link | Holder of the link | UF-07, UF-09 |
| **Sign-in** | Sign in; "Verify your email" and the suspension message | Visitors | UF-03, UF-05, UF-07, UF-08, UF-12, UF-20 |
| **Password reset request** | Ask for a reset link | Visitors | UF-08 |
| **Set new password** | Choose a new password from the reset link | Holder of the link | UF-08 |
| **Personal dashboard** | Landing page after sign-in: linked school, air quality, scenario, daily recommendation, alert banner, notification list, links by role | Signed-in users | UF-04, UF-08, UF-09, UF-10, UF-11, UF-13, UF-14, UF-15, UF-19, UF-20, UF-24, UF-26, UF-30, UF-31, UF-32, UF-33 |
| **My account** | View the data held; change name, password, email; delete the account | Signed-in users, from the user menu | UF-09 |
| **Email settings** | Switch workflow email groups and the alert email | Signed-in users | UF-10, UF-11 |
| **Unsubscribe page** | Result of a one-click unsubscribe link, without sign-in | Holder of the link | UF-10 |
| **School administration** | A school's record, representative, invitation and confirmation; send, resend or revoke an invitation; edit, deactivate or reactivate the school | Administrators | UF-13, UF-29 |
| **Invitation acceptance** | Accept the school-representative role from the invitation link | Holder of the link, signed in | UF-13 |
| **My school** | The representative's work area: school situation, submissions and review states, record proposal, articles, success stories, help offers and requests | The school's representative | UF-13 to UF-20, UF-26, UF-33 |
| **School situation form** | Complete or change the six items of the school situation | The school's representative | UF-14 |
| **Submission form** | Send, edit and resend group updates with notes, attachments and difficulty reports | The school's representative | UF-14, UF-15 |
| **School record proposal form** | Propose changes to the school record, including the map pin | The school's representative | UF-16 |
| **Article submission form** | Submit a handbook article for an editor's review | The school's representative | UF-17 |
| **Success story form** | Submit a success story on a verified group | The school's representative | UF-17 |
| **Help offer form** | Write, edit or withdraw a help offer on a verified group | The school's representative | UF-18, UF-33 |
| **Help request form** | Send a help request to another school | Representatives of other schools | UF-19, UF-33 |
| **Staff area** | Entry to staff work, with one section per staff role held | Staff | UF-27 to UF-31, UF-32, UF-33 |
| **Work queue** | A role's items, oldest first, with counts, filters, overdue marks and assignment | Holders of that staff role | UF-21 to UF-23, UF-25 to UF-28, UF-31 |
| **Report moderation** | Check a new report and its photos, publish or reject; decide on flags; feature | Moderators | UF-21 |
| **Review item** | Review a submission's group updates, a school-situation change, a record proposal, a success story or a help offer | Moderators | UF-22, UF-33 |
| **Report follow-up** | Classify, assign, forward, set follow-up status and summary, reply privately, check facts, close or reopen; Need / Support connections | Operators | UF-23, UF-24 |
| **Difficulty report follow-up** | Read a difficulty report and record contacted / closed with dated notes | Operators | UF-25 |
| **Help escalation** | Read an escalated help request, remind the school, record the outcome | Operators | UF-26 |
| **Article editor** | Write, publish, edit and unpublish articles; review representatives' articles | Editors | UF-27 |
| **Home content editor** | Edit the infographic (editors) and the about block (administrators) | Editors; administrators for the about block | UF-27, UF-29 |
| **Guidance texts** | Edit response scenarios, daily-recommendation texts and health advice per level | Editors | UF-27 |
| **Expert review** | Record an expert review and remove the draft label | Administrators | UF-27 |
| **Account administration** | Search accounts; grant and remove roles; suspend, reinstate, delete | Administrators | UF-28, UF-32 |
| **Contact message** | Read, pass on, reply to and close a contact message | Administrators; holders of the queue it was passed to | UF-28, UF-31 |
| **School import** | Upload and preview a school spreadsheet, then import it | Administrators | UF-29, UF-32 |
| **Solution groups** | Add, rename, edit, retire and reinstate solution groups | Administrators | UF-29 |
| **Reference lists** | Manage difficulty categories, pollution-cause types and forwarded-to units | Administrators | UF-29 |
| **Monitoring stations** | Hide a faulty station | Administrators | UF-29 |
| **Analytics** | Usage figures computed on display; CSV export for administrators | Administrators and operators | UF-30 |
| **Status page** | Air-quality feed, stations, alert check and failed emails | Administrators | UF-30 |
| **Audit log** | Read-only log of staff actions | Administrators | UF-30 |
| **Demonstration session** | Open a live demonstration session, assign test representatives, run "End and delete" | Administrators (demonstrator mode only) | UF-33 |
| **Sample items** | Load a labelled sample set, list sample items and remove them together | Administrators (demonstrator mode only) | UF-32 |

---

## 36. Points to confirm

Every point was decided by the product owner in DEC-183 to DEC-186; the list
is kept for traceability. New points found later start at PC-49.

| ID | Flow and step | Point | Status or recommendation |
|---|---|---|---|
| PC-01 | UF-01 | Refresh of the home | Decided by DEC-183 (4) |
| PC-02 | UF-02, UF-03, UF-05, UF-10 | Wording of empty states | Decided by DEC-183 (5): set with the wireframes |
| PC-03 | UF-02 | Distance sorting of the school list | Decided by DEC-183 (1) |
| PC-04 | UF-02, UF-03, UF-05 | Address of removed content | Decided by DEC-183 (4) |
| PC-05 | UF-02 | School without a location | Decided by DEC-183 (4) |
| PC-06 | UF-03 | Order of handbook articles | Decided by DEC-183 (4) |
| PC-07 | UF-04, UF-06 to UF-09 | Wording of validation, rate-limit and sign-in errors | Decided by DEC-183 (5): set with the wireframes; messages never reveal whether an address has an account |
| PC-08 | UF-04 | Screen after sending; link in the publication email | Decided by DEC-183 (4) |
| PC-09 | UF-04 | Submitter told of unpublishing | Decided by DEC-183 (4) |
| PC-10 | UF-06 | Contact-form confirmation and prefill | Decided by DEC-183 (4) |
| PC-11 | UF-07, UF-08 | Signed in after verification or reset | Decided by DEC-183 (4) |
| PC-12 | UF-07 | Under-16 refusal | Decided by DEC-183 (4) |
| PC-13 | UF-07, UF-08 | New verification link | Decided by DEC-183 (4) |
| PC-14 | UF-07 | Registration in demonstrator mode | Decided by DEC-183 (2) |
| PC-15 | UF-09 | Entry and content of "My account" | Decided by DEC-183 (4) |
| PC-16 | UF-09 | Deletion confirmation; email-change notice | Decided by DEC-183 (3), (4) |
| PC-17 | UF-10 | Notification read state; item gone | Decided by DEC-183 (4) |
| PC-18 | UF-10 | Alert opt-in without a linked school | Decided by DEC-183 (4) |
| PC-19 | UF-07 | Registration with an address that already has an account | Decided by DEC-184 (2) |
| PC-20 | UF-11 | Linking another school | Decided by DEC-184 (2) |
| PC-21 | UF-11 | Linked school deactivated or without location | Decided by DEC-184 (2) |
| PC-22 | UF-12 | Flagging a report again | Decided by DEC-184 (2) |
| PC-23 | UF-12 | Removing a rating | Decided by DEC-184 (2) |
| PC-24 | UF-12 | Reason on a flag | Decided by DEC-184 (2) |
| PC-25 | UF-13 | Accepting an invitation from another address | Decided by DEC-184 (2) |
| PC-26 | UF-14 | New update for a group with a pending one | Decided by DEC-184 (2) |
| PC-27 | UF-17 | Fields of a representative's article | Decided by DEC-184 (2) |
| PC-28 | UF-19 | Refusal reason shown to the requester | Decided by DEC-184 (2) |
| PC-29 | UF-20, UF-28 | Checking that an emailed request comes from the account holder | Decided by DEC-184 (2) |
| PC-30 | UF-14 | Drafts of submissions | Decided by DEC-184 (2) |
| PC-31 | UF-13 | Confirmation on resending an invitation | Decided by DEC-184 (1); FR-ADM-025 amended |
| PC-32 | UF-21 | Removing a single photo | Decided by DEC-185 (4) |
| PC-33 | UF-21, UF-28 | Raising an abuse case | Decided by DEC-185 (1); FR-NOTIF-035 amended |
| PC-34 | UF-22, UF-31 | When a submission leaves the queue | Decided by DEC-185 (4) |
| PC-35 | UF-24 | Operator told of a declined or cancelled connection | Decided by DEC-185 (4) |
| PC-36 | UF-25 | How operators contact a school | Decided by DEC-185 (4) |
| PC-37 | UF-25 | Reopening a closed difficulty report | Decided by DEC-185 (4) |
| PC-38 | UF-26 | Operator told when the school answers | Decided by DEC-185 (4) |
| PC-39 | UF-26 | Delay before "no response" | Decided by DEC-185 (4) |
| PC-40 | UF-27 | Editing a representative's article | Decided by DEC-185 (4) |
| PC-41 | UF-28 | Deletion reason categories | Decided by DEC-185 (3): the categories of DEC-159 |
| PC-42 | UF-08, UF-28 | Suspension reason shown | Decided by DEC-185 (4) |
| PC-43 | UF-29 | Duplicates in a spreadsheet import | Decided by DEC-185 (4) |
| PC-44 | UF-30 | Audit-log filters and analytics periods | Decided by DEC-185 (4) |
| PC-45 | UF-28 A5 | Outcomes of an abuse case | Decided by DEC-186 (2) |
| PC-46 | UF-32, step 8 | Preparing and loading a sample set | Decided by DEC-186 (2) |
| PC-47 | UF-33 E3 | Alert in the demonstration when real data is below the thresholds | Decided by DEC-186 (1) |
| PC-48 | UF-33, step 9 | Confirmation before "End and delete" | Decided by DEC-186 (2) |
