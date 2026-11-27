# ADM — Requirement candidates: staff tools, administration, analytics

Working input for the requirements register (area `ADM`, area 12). Candidates
only: nothing here is an agreed requirement and nothing here decides between
options. The collector gathers, cites and asks; the product owner decides.

**Purpose.** Areas 1–11 (`ACC` … `NOTIF`) are Agreed. Every staff action they
define — by a *moderator*, *editor*, *operator* or *administrator* — needs a
staff tool. This file (1) inventories those actions, (2) lists every source
statement about staff pages, review queues, administration, content
management, analytics, partner reporting and operational monitoring, (3)
lists what the decisions imply but the sources do not say, (4) records what the
existing code does, (5) carries every question routed to `ADM` by the agreed
areas, (6) asks the open questions, and (7) lists inconsistencies found
between the agreed documents.

**Terms** follow `glossary.md` v1.5 (Approved): *staff*, *editor*,
*moderator*, *operator*, *administrator*, *role*, *account*, *general user*,
*school representative*, *participating school*, *school record* (FR-SCH-001),
*official school list*, *school situation*, *solution group*, *group status*,
*submission*, *review*, *review state*, *verified*, *completion score*,
*difficulty report*, *feedback report*, *community standards*, *opinion*,
*progress summary*, *article*, *success story*, *provider content*,
*help request*, *help offer*, *notification*, *alert*, *demonstrator*,
*pilot*, *sample data*, *aggregate figure*, *partner*, *research team*,
*interim source*, *nearest station*, *ward / commune*. Glossary "Do not use"
is respected: "admin / BQL / ban quản lý / Ban Điều hành" in the sources →
*staff* or the precise role; "Student / School account" → *general user* /
*school representative*; "tiêu chí / criterion" → *solution group*;
"hiện trạng" → *school situation*; "Trang 0–4" → module names; "quận /
huyện / district" → *ward / commune*; "real-time" → *hourly*. Source terms are
quoted only where the wording matters: "xét duyệt luân phiên" (review "in
rotation"), "tổng hợp lại định kỳ" (periodic aggregation), "Ban quản lý
website (BQL)" (website management board), "Ban Điều hành / Nhóm Điều hành"
(operations board → *operator*), "Ban Biên tập / Nhóm Biên tập" (editorial
board → *editor*), "Nhóm quản trị duyệt nội dung và kiểm duyệt cập nhật"
(moderation team → *moderator*), "Nhóm hỗ trợ nghiên cứu, khảo sát…"
(research support team), "admin_review_queue", "Admin Dashboard".

**Source standing** (`sources/README.md`, owner rulings 2026-11-23):
- **D2 Part C** (`D2:L0274–end`) is the **baseline**. D1 = Part C + yellow
  edits; D1 lines equal to Part C are cited as "D1:Lnnnn = D2:Lmmmm
  (baseline)". From D1:L0041 onward the offset is +265 lines (e.g.
  `D1:L0080` = `D2:L0347`, `D1:L0195` = `D2:L0460`), verified by text match.
- **D1 yellow edits are proposals only**, marked **(D1 proposal)**. For this
  area they are `D1:L0025` (role labels "school / admin / student"),
  `D1:L0027` (role dashboards), **`D1:L0030` (management boards' page,
  review "in rotation")**, the clause "đã được ban quản lý phê duyệt" in
  `D1:L0031`, and "và tổng hợp lại định kỳ" / "hoặc hệ thống web" in
  `D1:L0033` (`A3` §2, §3 rows 5, 7, 10–12). "bằng email hoặc tin nhắn,.."
  in `D1:L0025` is a D1-only **unshaded** addition. `D1:L0019` (objective 0,
  real-time data) is a D1 proposal.
- **D2 Part A** (`L0001–L0064`) earliest brainstorm; **Part B**
  (`L0065–L0273`) intermediate — Part B lists only three staff teams
  (`D2:L0228–L0230`: developers, editors, operations); the moderation team and
  the research support team appear only from Part C.
- **D3** is the baseline for data; its yellow/red highlights mean
  important / priority (owner ruling). **None of D3's ADM-relevant lines are
  highlighted except `D3:L0091` and `D3:L0092` (yellow)** (`A4` §1). The
  review queue (`D3:L0068–L0080`) is Group 2 = Priority 2; the Admin Dashboard
  KPIs (`D3:L0124–L0131`) are Group 4 = **Priority 4, not highlighted**;
  `D3:L0114` (CMS) is an italic aside; `D3:L0132–L0135` are trailing loose
  notes, not KPIs (`A4` §1, §7).
- **D4** is a superseded cross-sector vision (DEC-001); the **v0 prototype**
  (described in `A5` §9) is a UI / idea reference only, never a requirement.
- **Decisions override sources.** "V&S" = `vision-and-scope.md` Approved v1.4.

Column "Versus decisions" uses: *Consistent with DEC-x* / *Superseded by
DEC-x* / *No decision yet* (an approved constraint `CON-x` or an agreed
`FR-x` is named the same way when no DEC applies). "→ NFR" marks items out of
ADM scope (privacy law, retention, security, performance, accessibility,
hosting) that are listed only so they are not lost. Overlaps with earlier
candidate files are marked "= ACC-Cnn / SUB-Cnn / …".

Agreed requirements are referenced by ID and not restated. **Bold
Inference** marks a statement that rests on reasoning, not on a source or a
decision text.

---

## 1. Staff-work inventory (actions already required by Agreed FRs / DECs)

Every row is an action that some staff role must be able to perform because an
Agreed requirement or a decision says so. "Implies" is the tool the action
needs (inference about the shape, not a decision). "Undecided" points to §6.

### 1a. Moderator

| ID | Staff action | Role | FR / DEC | Implies (tool / screen) | Undecided |
|---|---|---|---|---|---|
| ADM-W01 | Review each solution group of a submission separately: approve, request changes or reject, writing a reason for the last two; the item returns to *pending* when resent. Review records moderator and date. | Moderator | FR-SUB-024, FR-SUB-025, FR-SUB-026, FR-SUB-029; DEC-028, DEC-029 | Queue of pending submissions; per-group decision form with reason; view of the group's current verified status (FR-SUB-014) | Queue order, claim/assignment, target time, bulk decisions, locking (Q03–Q09) |
| ADM-W02 | Check plausibility, serious error, abuse, and that notes and attachments contain no personal data (faces, names). | Moderator | FR-SUB-030; DEC-034; CON-001 | Attachment viewer inside the review | Whether a moderator may redact instead of rejecting (Q10) |
| ADM-W03 | Record an internal note on group 1 versus CV 6356 / CV 5095 (never public, not certification). | Moderator | FR-SUB-031; DEC-032 | Internal-note field on group-1 reviews | Which staff see the note (Q09) |
| ADM-W04 | Note checks done outside the platform (phone, visit) with method and date. | Moderator | FR-SUB-032 (Could) | Note fields on a review | — |
| ADM-W05 | Review proposed school-record changes, including the map pin. | Moderator | FR-SCH-013, FR-SCH-015, FR-SUB-028; DEC-022 | Queue item type "record change": current vs proposed values, map preview | Conflict with an administrator's direct edit (Q26) |
| ADM-W06 | Review school-situation changes before they are used. | Moderator | FR-SCH-018, FR-SUB-028, FR-SUB-008; DEC-024 | Queue item type "school situation" | — |
| ADM-W07 | Review success stories (text, images, video) through the submission workflow. | Moderator | FR-HBK-016, FR-HBK-017; DEC-061 | Queue item type "success story" with media viewer | Later unpublishing / takedown (Q36) |
| ADM-W08 | Review help offers, and edited offers again (no advertising, no personal data). | Moderator | FR-HELP-002, FR-HELP-003; DEC-088; FR-NOTIF-016 | Queue item type "help offer" | Review states for offers (see §7 I19) |
| ADM-W09 | Moderate each new feedback report against the community standards; publish or reject; check photos for faces, licence plates, names; give the reason on rejection. | Moderator | FR-FBK-006, FR-FBK-008, FR-FBK-010; DEC-069 | Report-moderation queue; photo viewer; reason picker | Redaction, duplicates, reason list (Q10) |
| ADM-W10 | Handle published reports flagged by readers. | Moderator | FR-FBK-030; FR-NOTIF-035; DEC-098 | Flag queue | Flag reasons and actions (Q11) |
| ADM-W11 | Not see / not review items from the school they represent; not be notified of them. | Moderator | FR-ACC-019, FR-NOTIF-036; DEC-093 | Queue filter by conflict of interest | Extension to other roles (Q07) |
| ADM-W12 | Be told when a representative withdraws a pending submission. | Moderator | FR-NOTIF-039 (Could); FR-SUB-010 | Queue updates | — |

### 1b. Operator

| ID | Staff action | Role | FR / DEC | Implies (tool / screen) | Undecided |
|---|---|---|---|---|---|
| ADM-W13 | Triage published reports: classify, record the unit forwarded to, add internal notes, assign to an operator. | Operator | FR-FBK-019; FR-NOTIF-035 | Operator report inbox with assignment and notes | Unit list (Q14), internal forwarding (Q12) |
| ADM-W14 | Set each published report's public status (received, forwarded, in progress, resolved, cannot be resolved now) and write the progress summary (English) naming unit and expected timing. | Operator | FR-FBK-020, FR-FBK-026; DEC-073, DEC-074 | Status and summary editor | When a report is "closed" (Q15; §7 I05) |
| ADM-W15 | Send private replies: by email to visitors who left one, to "My reports" for signed-in users. | Operator | FR-FBK-021, FR-NOTIF-025, FR-NOTIF-027; DEC-073, DEC-096 | Reply composer with channel chosen by submitter type | — |
| ADM-W16 | Meet the 7-day first-reply target; reminded on day 5 and when missed. | Operator | FR-FBK-022, FR-FBK-023, FR-NOTIF-038; DEC-073, DEC-098 | Due date / overdue indicator per report | Escalation beyond a missed target (Q06) |
| ADM-W17 | Switch the label "Unverified report" to "Facts checked by the platform team". | Operator | FR-FBK-009; DEC-069 | Label action | Evidence of the check recorded? (Q43) |
| ADM-W18 | Record unresolved parts of a report for research, staff only. | Operator | FR-FBK-025 (Could) | Staff-only field | Use in partner reports (Q50) |
| ADM-W19 | See who chose *Need* / *Support*; contact them; exchange details only when both agree; record connections. | Operator | FR-FBK-017, FR-FBK-018, FR-NOTIF-029; DEC-071, DEC-072 | Per-report list of Need / Support users; connection request; connection log | Answer flow (Q16) |
| ADM-W20 | See all difficulty reports from the moment the submission is sent; record follow-up (open, contacted, closed, with a note). | Operator | FR-SUB-021, FR-SUB-022; DEC-031; FR-NOTIF-035 | Difficulty-report inbox (filters by category, group, school, ward / commune) | Assignment (Q04); combined view with reports (Q13) |
| ADM-W21 | Handle help escalations: see the escalated request in full, remind the school (list + email), record the outcome. | Operator | FR-HELP-011, FR-HELP-016, FR-NOTIF-024; DEC-086 | Escalation inbox with reminder action | Outcome values (Q17) |
| ADM-W22 | See, for all help requests, only counts of requests, acceptances and connections. | Operator | FR-HELP-016 | Aggregate panel | Period and breakdowns (Q49) |
| ADM-W23 | Feature up to three published reports in the home highlights (operators **or** moderators). | Operator, Moderator | FR-HOME-020; DEC-054; FR-NOTIF-027 | Featured-highlights picker | Unfeature, expiry (Q35) |
| ADM-W24 | Draft articles compiled from reports or school interviews, anonymised, for an editor to publish. | Operator | FR-HBK-012 (Could) | Draft hand-over to editors | Routing of the draft (§7 I16) |

### 1c. Editor

| ID | Staff action | Role | FR / DEC | Implies (tool / screen) | Undecided |
|---|---|---|---|---|---|
| ADM-W25 | Write, edit, save as draft, publish and unpublish articles; own articles published without a second review. | Editor | FR-HBK-006; DEC-056, DEC-060, DEC-066 | Article editor and article list | Versioning, scheduling (Q34) |
| ADM-W26 | Review articles submitted by representatives (pending, approved, changes requested, rejected, with reason). | Editor | FR-HBK-007, FR-NOTIF-017; DEC-066 | Editor review queue | Conflict of interest (Q07) |
| ADM-W27 | Publish material sent outside the platform by providers, experts, research team, crediting the source; check for personal data. | Editor | FR-HBK-008, FR-HBK-009, FR-HBK-011; DEC-060 | Credit and reference fields | — |
| ADM-W28 | Apply labels "Draft — not yet reviewed by experts" / "Sample". | Editor | FR-HBK-013, FR-HBK-014; DEC-065; CON-007 | Label field per article | Who lifts the draft label after expert review (Q32) |
| ADM-W29 | Edit the home text blocks (about, infographic) with the platform's own tools. | Editor | FR-HOME-016, FR-HOME-017, FR-HOME-023; DEC-053, DEC-056 | Home-content editor | Edit rights on the about wording fixed by DEC-058 (Q31) |
| ADM-W30 | Write the general response scenarios per level and the daily-recommendation texts; enter research-team material, crediting it. | Editor | FR-DASH-008, FR-DASH-011, FR-DASH-014; DEC-077, DEC-079 | Per-level content editor; recommendation rule table | Who maintains the rules (Q33) |
| ADM-W31 | Health advice text per VN_AQI level (MoH Dec 2025 / CV 5095), labelled draft; US EPA descriptions for US AQI. | Not stated (editor by **Inference**) | FR-AQ-025, FR-AQ-026; DEC-047, DEC-051 | Per-level text store | Owner role and edit tool (Q33) |

### 1d. Administrator

| ID | Staff action | Role | FR / DEC | Implies (tool / screen) | Undecided |
|---|---|---|---|---|---|
| ADM-W32 | Grant and remove the staff roles editor, moderator, operator, administrator; a person may hold several; the last administrator keeps the role; first administrator created at installation. | Administrator | FR-ACC-017, FR-ACC-018, FR-ACC-020; DEC-015; FR-NOTIF-012 | Account list with role editor | Account view contents (Q19), safeguards (Q24) |
| ADM-W33 | Invite a person by email to represent a given school; record how the person in charge was confirmed; see when the invitation is accepted or expires. | Administrator | FR-ACC-021, FR-ACC-022, FR-ACC-024, FR-NOTIF-011, FR-NOTIF-013; DEC-016, DEC-095 | Invitation manager per school | Resend, revoke, expiry (Q22), confirmation format (Q23) |
| ADM-W34 | Remove the representative role; change representative (remove, then invite); pending requests and offers pass on. | Administrator | FR-ACC-025, FR-ACC-026, FR-HELP-013, FR-NOTIF-019; DEC-017 | Representative panel on the school record | — |
| ADM-W35 | Suspend or delete an account (abuse, under 16); suspended accounts get only account/security emails; reinstatement notified. | Administrator | FR-ACC-030, FR-ACC-031, FR-NOTIF-012, FR-NOTIF-014, FR-NOTIF-015; DEC-021, DEC-095 | Account detail with actions | Reason, reinstatement (Q20, §7 I04), deletion effects (Q21) |
| ADM-W36 | Create, edit and deactivate school records; edit directly without review; record the official school code and the public source of each record. | Administrator | FR-SCH-001, FR-SCH-006, FR-SCH-010, FR-SCH-011, FR-SCH-014, FR-SCH-027, FR-SCH-028; DEC-022, DEC-025; FR-NOTIF-043 | School-record manager | Bulk load (Q25), conflicts and reactivation (Q26) |
| ADM-W37 | Import the official school list when a partner provides it (Won't / Deferred). | Administrator | FR-SCH-012; DEC-006, DEC-023 | Import tool (later) | — |
| ADM-W38 | Add, rename, edit and retire solution groups; retired groups leave submissions, map and score; history kept; representatives with pending items told. | Administrator | FR-SUB-001, FR-SUB-002, FR-NOTIF-018; DEC-007 | Solution-group editor | Retire / add semantics (Q27) |
| ADM-W39 | Receive contact-form messages (website problems, schools wishing to take part, general questions); a school's request may lead to an invitation. | Administrator (FR-NOTIF-035) — "staff" in FR-FBK-027 | FR-FBK-027, FR-FBK-028, FR-HOME-009; DEC-059, DEC-068, DEC-093 | Contact inbox with reply and "invite" shortcut | Handler and reply channel (Q18; §7 I03) |
| ADM-W40 | For a live demonstration, assign a test representative to a real school; afterwards delete everything created (submissions, reviews, difficulty reports, attachments, success stories, help offers / requests, notifications), returning the school to *not reported*; label the data sample while it exists. | Administrator | FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HBK-019, FR-HELP-018, FR-NOTIF-047, FR-DASH-024; DEC-025, DEC-065, DEC-089 | Demo-session tool | Identification, scope, trigger (Q37–Q39) |
| ADM-W41 | Provide labelled test accounts for each role; emails only to team-controlled addresses, marked "[Demonstrator]". | Administrator (**Inference**: not named) | FR-ACC-032, FR-NOTIF-046; DEC-101 | Test-account set | Partner reviewers' access (Q41) |

### 1e. All staff / unassigned

| ID | Staff action | Role | FR / DEC | Implies (tool / screen) | Undecided |
|---|---|---|---|---|---|
| ADM-W42 | Reach staff tools from the dashboard according to roles held. | All staff | FR-HOME-002, FR-HOME-006, FR-DASH-002; DEC-052 | Staff area entry point | Form of the staff area (Q01) |
| ADM-W43 | Receive new staff items (list + email) as every holder of the handling role; after assignment only the assignee; one notification per item for multi-role people. | All staff | FR-NOTIF-034, FR-NOTIF-035, FR-NOTIF-037; DEC-091, DEC-093 | Staff inbox / pending counts | Queue vs list, rotation, assignment (Q02–Q04) |
| ADM-W44 | See history of submissions, reviews and past group statuses. | "Staff" | FR-SUB-018 | History view per school | Which roles (Q09) |
| ADM-W45 | See the school situation (staff only). | "Staff" | FR-SCH-019; DEC-024 | Staff school profile | Which roles (Q09) |
| ADM-W46 | Use the hourly air-quality history "for staff and analytics". | "Staff" | FR-AQ-022; DEC-046 | Staff AQ history view | Which roles, what view (Q47, Q54) |
| ADM-W47 | Share feedback data with partners only aggregated or anonymised. | Not stated | FR-FBK-029 | Aggregate report / export | Who, how, format (Q50) |
| ADM-W48 | Notify WAQI before AQICN data appears online (a process step, not a system feature). | Project team | FR-AQ-007; DEC-050 | None (checklist) — **Inference** | Whether the platform records it (Q54) |

---

## 2. Source candidates

### 2a. Context, governance and staffing

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C01 | The platform is meant as a direct support channel on information and administrative procedures, connecting schools with available financial, staffing and facility resources when needed. | `D1:L0013` = `D2:L0286` (baseline), `D2:L0077` (B) | Consistent with DEC-015 | The connecting work is the *operator*'s (glossary). No tool is described. = HELP-C01. |
| ADM-C02 | The website has sign-in by account type — school, website management board, public user — and an automatic per-account notification system. D1 adds code labels "school / admin / student" and "by email or messages". | `D2:L0296` (baseline), `D1:L0025` (labels = **D1 proposal**; "bằng email hoặc tin nhắn" D1-only unshaded), `D2:L0087` (B), `D2:L0001` (A) | Superseded by DEC-010, DEC-015 | "Ban quản lý website" becomes four staff roles on a personal account (FR-ACC-016, FR-ACC-017). Channels: DEC-090. |
| ADM-C03 | A development team of 1–3 people builds the interface and database, maintains and upgrades the system and fixes bugs; it needs security awareness and must react quickly when the system fails. | `D1:L0188–L0189` = `D2:L0453–L0454` (baseline), `D2:L0228` (B) | No decision yet | Not a platform role (DEC-015 has none). "React quickly when the system fails" → operational monitoring (§6 G) / → NFR. |
| ADM-C04 | An editorial team of 1–2 full-time people, preferably in Hanoi, is responsible for expert content, the handbook, experience articles, syntheses and plain-language explanations. | `D1:L0190–L0191` = `D2:L0455–L0456` (baseline), `D2:L0229` (B) | Consistent with DEC-015 | *Editor*. Team size bears on queue design (small team, Q03). |
| ADM-C05 | An operations team handles policy, solutions and connections: it knows schools' difficulties and strengths and connects needs with resources; it receives, classifies, verifies and forwards Page 4 feedback; it may work with UNDP Vietnam's Environment unit on research and projects. | `D1:L0192–L0193` = `D2:L0457–L0458` (baseline), `D2:L0230` (B) | Consistent with DEC-015 | *Operator*. Work with UNDP → partner reports (C70). |
| ADM-C06 | A moderation team reviews progress updates from schools, checks plausibility and prevents serious errors or abuse; it may overlap with the editorial or operations team at first but is a separate function in the long term, because the public map affects the credibility of the platform and of schools. | `D1:L0194–L0195` = `D2:L0459–L0460` (baseline); absent from Part B (`D2:L0228–L0230`) | Consistent with DEC-015 | *Moderator*; overlap = FR-ACC-018 (several roles). Basis of FR-SUB-030. |
| ADM-C07 | A research, survey and field-data support team (not needed in full at the start) aggregates feedback, carries out field surveys, supports school interviews, records unresolved difficulties and turns observations into policy recommendations; it may draw on volunteers, research collaborators, interns or academic partners if run with UNDP. | `D1:L0196–L0197` = `D2:L0461–L0462` (baseline) | No decision yet | No matching staff role (DEC-015; DEC-060 "no new role"); glossary *research team* "to be specified". Its data needs → analytics (Q46–Q51). = SUB-C56. |
| ADM-C08 | Staffing is not only to "keep the site running" but to make the platform responsive, verified, selective and able to create real connections. | `D1:L0198` = `D2:L0463` (baseline) | Consistent with DEC-015 | Context. ASM-005 (staff available for a pilot). |
| ADM-C09 | Many functions need people to verify, reply, edit and connect directly; without basic funding the site cannot keep its quality. | `D1:L0202` = `D2:L0467` (baseline) | No decision yet | Workload argument for queues, targets and workload views (Q06, Q53). |
| ADM-C10 | Surveys, interviews and field verification cost money: understanding a school's solution or difficulty often needs calls, interviews, surveys or visits, not only online updates. | `D1:L0203` = `D2:L0468`, `D1:L0253` = `D2:L0518` (baseline) | Consistent with FR-SUB-032 | Offline checks noted by moderators (FR-SUB-032, Could). |
| ADM-C11 | Server and operating costs: the site has sign-in, data updates, content review (duyệt nội dung), an interactive map, feedback and notifications, for a large user base. | `D1:L0201` = `D2:L0466` (baseline), `D2:L0233` (B), `D1:L0251` = `D2:L0516` | No decision yet | → NFR (hosting, performance). |
| ADM-C12 | Data safety, maintenance, backup and technical-risk handling are needed because the platform holds feedback, accounts and school data; Part B: "operating the notification system and data security" exceed a student team's means. | `D1:L0205` = `D2:L0470`, `D1:L0255` = `D2:L0520` (baseline), `D2:L0254` (B) | No decision yet | → NFR (backup, security). |
| ADM-C13 | Receiving public feedback, handling sensitive information, working with authorities and coordinating need legal standing; the team cannot set up an official operating mechanism or bear legal liability for data and public content. | `D1:L0232`, `D1:L0265–L0270` = `D2:L0530–L0535` (baseline) | Consistent with DEC-003 | CON-004. Data controller → NFR. |
| ADM-C14 | The team has no authority to confirm, certify or standardise information supplied by schools. | `D1:L0241` = `D2:L0506` (baseline), `D2:L0245` (B) | Consistent with CON-004 | FR-SUB-033 ("verified" ≠ certification); bears on labels and on what reports to partners may claim (Q50). |

### 2b. Staff pages, review queues and "rotation"

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C15 | After signing in, users are redirected to a personalised dashboard matching their role. | `D1:L0027` (**D1 proposal**); A3 §3 row 7 | Consistent with DEC-052 | FR-HOME-002 / FR-DASH-002: the dashboard links to staff tools by role. No separate staff landing page decided (Q01). = HOME-C24. |
| ADM-C16 | On the management boards' page, the boards **monitor the whole system** and **review "in rotation"** (xét duyệt luân phiên) user opinions and schools' proposals about results and response measures, so that they can be published to the whole system. | `D1:L0030` (**D1 proposal**); A1 `D1-033`, `D1-034`, §4 "Admin", §8 #9; A3 §3 row 10 | No decision yet | DEC-093 rationale: rotation "not adopted" **for notification routing** (register §11.13); DEC-093 consequences and register line 1119 route "rotation and workload" to ADM (§7 I02). "Monitor the whole system" → administrator oversight / monitoring (§6 G). "User opinions" may mean feedback reports or *opinions* (A3; FBK-C24, HBK-C41). Only source of a staff page. = ACC-C39, SUB-C76, DASH-C67, NOTIF-C08. Q03. |
| ADM-C17 | The map shows each school's status only once approved by the management board. | `D1:L0031` (clause = **D1 proposal**; rule already baseline in `D2:L0347`) | Consistent with DEC-030 | FR-MAP-025. |
| ADM-C18 | After a school sends an update, "admin" receives a notification and must click to approve it before it is published. | `D1:L0080` = `D2:L0347` (baseline), `D2:L0133` (B) | Consistent with DEC-093 | FR-NOTIF-034, FR-NOTIF-035 (moderators). Click-to-approve = W01. |
| ADM-C19 | A school's updates go to the management board's "pending confirmation" section (mục chờ xác nhận); once confirmed (by phone call, field survey, etc.) they are published. | `D2:L0022` (A); A2 `D2A-038`, W1 | Consistent with DEC-030 | The earliest description of a moderation **queue**. Offline confirmation: FR-SUB-032. |
| ADM-C20 | Approval of school updates is done by the operations board; the approval mechanism "will be explained" in the staffing section (it never is). The school sees the number of updates sent, approval states and unapproved updates. | `D1:L0144`, `D1:L0146–L0147` = `D2:L0409`, `D2:L0411–L0412` (baseline), `D2:L0188`, `D2:L0190–L0191` (B); A1 §8 #7, #8 | Superseded by DEC-015 | Moderator reviews (SUB §3.7). The missing mechanism (steps, criteria, target time, rejection) is what ADM must state (Q05, Q06). Representative side = FR-SUB-009. |
| ADM-C21 | One review queue `admin_review_queue` holds every review type: solution groups 1–6, school situation, success story; fields submission_id, school_id, submission_type, submitted_at, reviewer_id. | `D3:L0069–L0073`, `D3:L0076` (Priority 2); A4 `D3-065`, `D3-066`, `D3-069` | Consistent with DEC-061 | FR-SUB-028 (same workflow for groups, situation, record changes), FR-HBK-016 (success stories). Agreed FRs add record changes and help offers, and a separate editor queue (FR-HBK-007) and report moderation (FR-FBK-008). One queue or several: Q02. |
| ADM-C22 | Queue review states pending / **in_review** / approved / rejected, with an `admin_feedback` field. | `D3:L0074–L0075`; A4 `D3-067`, `D3-068`, §4 status machines, §8 #1 | Superseded by DEC-029 | DEC-029 has no *in_review*. *in_review* could carry the "claimed / being reviewed" idea needed for assignment or locking (Q04, Q08) — not a review state but a queue state. `admin_feedback` = reason (FR-SUB-024). |
| ADM-C23 | A dashboard to manage submissions, with approve / reject / request-additional-information tools; verification before publication. | `D3:L0077–L0080` (Priority 2); A4 `D3-070`, `D3-071`, `D3-072` | Consistent with DEC-029 | "Request additional information" = *changes requested*. = SUB-C70, DASH-C68. |
| ADM-C24 | Workflow: the school submits → admin approves → published on the map; status flow not_submitted → pending → approved / rejected. | `D3:L0053–L0055` (table yellow; the workflow lines are not) | Consistent with DEC-030 | Status list replaced (DEC-029, DEC-030). |
| ADM-C25 | Admin approves success stories before publication. | `D3:L0105`; A4 `D3-092` | Consistent with DEC-061 | Moderator (FR-HBK-016). |
| ADM-C26 | Admin Dashboard KPI: number of submissions awaiting review. | `D3:L0128` (Priority 4); A4 `D3-111` | No decision yet | A pending count (NOTIF §11.14 "staff inbox and pending counts"). = SUB-C89, NOTIF-C22. Q02, Q47. |

### 2c. Feedback moderation and operators' follow-up

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C27 | If a report does not break the community standards, the operations board accepts it and publishes it at the top of the board; the board must also contact the relevant agencies or resources to reply quickly. | `D1:L0101` = `D2:L0367` (baseline), `D2:L0153` (B) | Superseded by DEC-069 | Moderation passes to *moderators* (FR-FBK-008); follow-up stays with *operators* (FR-FBK-019–FR-FBK-022). |
| ADM-C28 | On receiving a report, the operations board aggregates and verifies the information, classifies it and **forwards it to the relevant groups** (chuyển tiếp sang các nhóm có liên quan); it contacts agencies or schools that solved a similar problem. The function is the "brain" connecting the public with authorities and organisations. | `D1:L0119` = `D2:L0384` (baseline), `D1:L0118`, `D2:L0167` (B) | Consistent with DEC-073 | FR-FBK-019. "Groups" may be internal teams (editor, research) or outside units: internal hand-over between roles is undecided (Q12). |
| ADM-C29 | For problems not solvable at once, the submitter must receive a reply confirming the platform knows the problem, which unit it was sent to (named) and the plan with an estimated time. | `D1:L0121` = `D2:L0386` (baseline), `D2:L0169` (B) | Consistent with DEC-073 | FR-FBK-020, FR-FBK-021. |
| ADM-C30 | Problems solvable at once (fully or partly) are acted on immediately (e.g. asking a construction site to put up tarpaulins); the rest still gets a transparent reply. | `D1:L0122` = `D2:L0387` (baseline), `D2:L0170` (B) | Consistent with DEC-073 | Offline action; recorded through statuses and summaries. |
| ADM-C31 | For unresolved parts, the operations board always records the information and may compile it into research, to propose evidence-based measures to public bodies. | `D1:L0123` = `D2:L0388` (baseline), `D2:L0171` (B) | Consistent with FR-FBK-025 | Research use → analytics / partner reports (Q50). |
| ADM-C32 | Replies sent privately must also be summarised as progress in the public display of the board. | `D1:L0124` = `D2:L0389` (baseline); `D2:L0172` (B: "in the comments") | Consistent with DEC-073 | FR-FBK-020. |
| ADM-C33 | For *Need*, the operations board aggregates similar needs and suggests connections or solutions; for *Support*, it consults the user and, after verification, connects them with the person in need. | `D1:L0115` = `D2:L0380` (baseline), `D2:L0163` (B) | Consistent with DEC-072 | FR-FBK-017, FR-FBK-018. "Aggregate similar needs" implies a staff view across reports (by category, ward / commune, Need count) — Q13. |
| ADM-C34 | From the feedback data the operations board may compile expert articles for the community. | `D1:L0116` = `D2:L0381` (baseline), `D2:L0164` (B) | Consistent with FR-HBK-012 | Hand-over to editors (§7 I16). |
| ADM-C35 | The board records **and periodically aggregates** (tổng hợp lại định kỳ) users' feedback, including difficulties "with the website". | `D1:L0033` (both clauses = **D1 proposal**); baseline `D2:L0300` (record only); A3 §3 row 12 | No decision yet | Periodic aggregation → FBK §8.8 → ADM (Q51). Website problems → private contact form (DEC-068). = NOTIF coverage note. |
| ADM-C36 | If a contact request gets no answer, the requester may contact the operations board through the board; after verification it only commits to forwarding the request, without forcing the other school. | `D1:L0133` = `D2:L0398` (baseline), `D2:L0181` (B) | Superseded by DEC-086 | Private "Ask the operators" (FR-HELP-011); operator action W21. |
| ADM-C37 | Admin can see the connections ("between the connections", read as between schools). | `D3:L0092` (**yellow = important**, Priority 3, note); A4 `D3-083` | No decision yet | FR-HELP-016 gives *operators* escalations + counts only; what *administrators* see is undecided (Q17). = ACC-C49, HELP-C26. |
| ADM-C38 | Periodically collect opinions from users and schools, possibly by district rather than all at once. | `D3:L0091` (**yellow**, note); A4 `D3-081`, `D3-082` | Superseded by FR-FBK-032 | Surveys `Won't`; "by district" → ward / commune (CON-003). = SCH-C69, HELP-C25. |

### 2d. Difficulty follow-up and staff outreach

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C39 | Difficulty information lets the management board and the research team contact schools to help, not to inspect or criticise; a future difficulty button will be more convenient "for the admin side" and for schools' data entry. | `D1:L0172` = `D2:L0437` (baseline), `D2:L0216` (B) | Consistent with DEC-031 | FR-SUB-021 (operators). "Convenient for admin" → structured categories usable in filters and counts. |
| ADM-C40 | Researchers and the operations board must integrate difficulty reports (passive, larger volume) and feedback reports (active, deliberate) to plan support for each school or long-term solutions for many schools. | `D1:L0176` = `D2:L0441` (baseline), `D1:L0173–L0175`, `D2:L0217` (B); A1 `D1-154` | No decision yet | Combined staff view and aggregate analysis (Q13, Q47). Difficulty reports are staff-only (FR-SUB-020). = SUB-C52, FBK-C50. |
| ADM-C41 | A school whose item is "not yet" may report difficulties in six categories to the management board, after which the research team contacts it. | `D2:L0025` (A); A2 `D2A-033` | Consistent with DEC-031 | Research team → operators (DEC-031). |
| ADM-C42 | The management board (Ban quản lý) contacts the school to support it. | `D3:L0086` (Priority 3); A4 `D3-076` | Consistent with DEC-031 | Operator follow-up states (FR-SUB-021). |
| ADM-C43 | The operations board may consult schools that implemented a solution and invite them to an interview on lessons learned, success factors and advice, compiled into the handbook. | `D1:L0179` = `D2:L0444` (baseline), `D2:L0219` (B); A1 `D1-157` | Consistent with FR-HBK-012 | Outreach is offline; whether it is logged is undecided (Q43). |
| ADM-C44 | The editorial board may ask schools to write, or interview them and rewrite the content. | `D1:L0094` = `D2:L0361` (baseline), `D2:L0147` (B) | Consistent with DEC-060 | — |
| ADM-C45 | Articles by solution providers go in a separate section moderated by the editorial board, with a warning to readers. | `D1:L0095` = `D2:L0362` (baseline), `D2:L0148` (B) | Superseded by DEC-064 | Deferred (FR-HBK-024). V&S §3.1 / §4.1 not updated (§7 I13). |
| ADM-C46 | For solution group 1, the management board has an extra note column marking whether the school's actions meet the city's minimum standard. | `D2:L0031` (A); A6 Item 9 | Superseded by DEC-032 | Internal note (FR-SUB-031, W03). |

### 2e. Administration: accounts, schools, solution groups

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C47 | School-level access must be issued, not self-created; at first the system usually creates both a school-level and a personal account for the school's person in charge. | `D1:L0129` = `D2:L0394` (baseline), `D2:L0177` (B); A1 W6 | Superseded by DEC-016 | Invitation by an administrator (FR-ACC-021). |
| ADM-C48 | Users' personal information (name, email, linked school…) is never displayed, and cannot be requested or looked up in any form. | `D1:L0127` = `D2:L0392` (baseline), `D2:L0175` (B); A1 `D1-112` | Consistent with DEC-011 | What an *administrator* or *operator* may see of an account → roles matrix (FR-ACC-011 note); Q19. |
| ADM-C49 | User permissions: student, school, admin. | `D3:L0005–L0009` (Priority 1; green = code identifiers, A4 §1) | Superseded by DEC-010 | Roles on one account (DEC-015). |
| ADM-C50 | The solution groups may change after deeper consultation and can be easily edited on the website. | `D1:L0068` = `D2:L0335` (baseline), `D2:L0121` (B) | Consistent with DEC-007 | FR-SUB-001 (administrator). = ACC-C51. |
| ADM-C51 | The map shows the schools registered with the Hanoi Department of Education and Training. | `D1:L0076` = `D2:L0343` (baseline), `D2:L0010` (A), `D2:L0129` (B) | Superseded by DEC-006 | Official-list import later (FR-SCH-012, Won't). |
| ADM-C52 | The website needs the list of Hanoi schools, their map positions and, later, minimal information for display and connection; a student team cannot build a standard school dataset without a reliable reference. | `D1:L0209` = `D2:L0474` (baseline) | Consistent with DEC-025 | Compilation from public sources with source note (FR-SCH-027); loading procedure undecided (Q25). |
| ADM-C53 | The team cannot access the official school list or internal management data. | `D1:L0240`, `D2:L0244` (B) | Consistent with DEC-006 | — |
| ADM-C54 | Open questions on the school list: data source (Department website, crawling), time needed to collect and verify, need for Google Geocoding. | `D3:L0037–L0040` (Priority 1; not highlighted) | Superseded by DEC-006 | No crawling (FR-SCH-028); no Geocoding (FR-SCH-015, CON-005). "Time to collect and verify" → upkeep of school records (Q25). |
| ADM-C55 | Without incentives and trust, schools will not keep their information updated. | `D1:L0210` = `D2:L0475` (baseline) | No decision yet | Staff view of stale schools (last verified update, FR-SUB-017) and reminders: Q53. |

### 2f. Content management

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C56 | Home content is static / CMS content (5–10 infographics, 10–15 papers, 5–7 policy summaries, testimonials); a CMS (Strapi, Contentful) may be used, or the content hard-coded at first. | `D3:L0108–L0114` (Priority 4; L0114 italic aside); A4 `D3-095`–`D3-100`; A6 Item 11 | Superseded by DEC-056 | Platform's own tools, no external CMS (FR-HOME-023); one infographic block (DEC-053); no testimonials (DEC-055). = HOME-C62. |
| ADM-C57 | Resource centre: guidance documents (PDF, video), response-scenario templates, checklists, case studies, FAQs; funding opportunities for schools. | `D3:L0115–L0123` (Priority 4); A4 `D3-101`–`D3-107` | Consistent with DEC-063 | Types fixed for release 1 (FR-HBK-001); templates and funding Deferred (FR-HBK-025). Who manages the type list: Q28, Q30. |
| ADM-C58 | The home air-quality and infographic sections are not yet published because the team lacks official data and expert advice; they can go online when the conditions are met. | `D1:L0041` = `D2:L0308` (baseline), `D2:L0098` (B) | Consistent with CON-007 | Draft labels (FR-HOME-017, FR-HBK-013); who records expert review and lifts the label: Q32. |

### 2g. Analytics, KPIs, research and partner reporting

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C59 | Analysis and statistics are shown on an **Admin Dashboard**. | `D3:L0124–L0125` (Priority 4, not highlighted); A4 `D3-108`, §7 | No decision yet | Not part of the personal dashboard (DASH-C69). In scope / MoSCoW: Q46. = ACC-C50. |
| ADM-C60 | KPI: total number of registered schools (tổng số trường đăng ký). | `D3:L0126`; A4 `D3-109` | No decision yet | "Registered" = participating (FR-SCH-009) or all school records? = SCH-C09. Q47. |
| ADM-C61 | KPI: share of schools with air purifiers / monitoring stations. | `D3:L0127`; A4 `D3-110`, §8 #3 | No decision yet | Source: school situation (staff-only, FR-SCH-019, purifier count and monitoring method) or verified statuses of groups 2 / 3? One KPI or two (A4 §7). = SCH-C60. SUB §3.8 line 350. Q47. |
| ADM-C62 | KPI: 7-day average AQI. | `D3:L0129`; A4 `D3-112` | No decision yet | Averaging one station over time in one index is not cross-source fusion (DEC-009) but scope (station / city), index (US AQI in the demonstrator) and audience (staff only; AQICN archive terms, DEC-046) are open. = AQ-C73, AQ Q13. Q47. |
| ADM-C63 | KPI: top active schools. | `D3:L0130`; A4 `D3-113` | No decision yet | "Active" undefined. Must never reach a public view (DEC-039, FR-MAP-012); whether even an internal ranking fits "not to assess or rank schools" (C66): Q47. = SUB-C90, MAP-C71. |
| ADM-C64 | KPI: user engagement metrics. | `D3:L0131`; A4 `D3-114` | No decision yet | Undefined; aggregate only (DEC-011); page-view or activity tracking → NFR (privacy). = FBK-C61. Q47, Q48. |
| ADM-C65 | The map filter is especially useful for schools that want to learn from suitable models; research groups and partners can also identify support needs with it. | `D1:L0079` = `D2:L0346` (baseline), `D2:L0132` (B) | Consistent with DEC-008 | Public filter (FR-MAP-015). Support needs in difficulty reports are staff-only, so partners see only public statuses unless reports are aggregated (Q50). = MAP-C42. |
| ADM-C66 | Updates are not meant to assess or rank schools but to understand their real situation, so as to plan support for each school or for many schools together. | `D1:L0160` = `D2:L0425` (baseline), `D2:L0204` (B) | Consistent with DEC-008 | DEC-039 forbids public ranking; internal use of rankings undecided (Q47). |
| ADM-C67 | Information from the feedback board, if well aggregated, becomes research data, not only operational data: a basis to identify trends, hotspots and real policy gaps. | `D1:L0211` = `D2:L0476` (baseline) | No decision yet | Aggregates by category, ward / commune and time (Q47, Q49). |
| ADM-C68 | The information resource is the ability to verify, standardise, re-present and turn data into knowledge useful to each user group. | `D1:L0212` = `D2:L0477` (baseline) | No decision yet | Context for reports. |
| ADM-C69 | UNDP could help design the pilot in Hanoi, **build impact-evaluation criteria**, **monitor the use and usefulness of the platform**, adjust the model from real feedback and build a scaling roadmap. | `D1:L0292–L0298` = `D2:L0557–L0563` (baseline), `D2:L0265` (B) | Consistent with DEC-002 | Pilot is a later decision; V&S §2.2 lists pilot metrics with no targets. Usage monitoring → Q46–Q48. |
| ADM-C70 | The platform records difficulties, needs and grassroots practice; well run, this is valuable social-education-environment data that UNDP can turn into analytical reports, policy proposals, evidence for future interventions and lessons for planning child-protection programmes. | `D1:L0300–L0307` = `D2:L0565–L0571` (baseline) | No decision yet | Partner reports; FR-FBK-029 (aggregated / anonymised for feedback). Difficulty data is staff-only (DEC-031): may aggregates be shared? Q50. = SUB-C55. |
| ADM-C71 | Objective 4: become Hanoi's official portal recording reports on pollution causes around schools and implementation difficulties, as a basis for corresponding support. | `D1:L0023` = `D2:L0294` (baseline); `D2:L0085` (B: "is" the portal) | Superseded by DEC-003 | Reporting to authorities is not "official"; FR-FBK-026. |
| ADM-C72 | The platform reorganises scattered information flows — air quality, schools' good practice, grassroots difficulties, available support — and becomes a place where difficulties are recorded systematically and stakeholders have a tool to act together. | `D1:L0331` = `D2:L0595`, `D1:L0334` = `D2:L0598` (baseline) | Consistent with DEC-004 | Context for analytics. |

### 2h. Operational monitoring

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C73 | Objective 0: deploy a platform that centralises and processes real-time air-pollution data for Hanoi. | `D1:L0019` (**D1 proposal**); A3 §3 row 4 | Superseded by DEC-009 | Hourly (FR-AQ-008). An ingestion backbone implies someone watches it: AQ feed monitoring (NOTIF §11.14 → ADM). Q54. |
| ADM-C74 | Loose note: "moitruongthudo.vn (web api)". | `D3:L0133` (trailing note, not a KPI); A4 `D3-116`; A6 Item 3 | Superseded by DEC-049 | No public API (A6); official data via UNDP later. Switching the source is a configuration change, not a staff tool (**Inference**). |
| ADM-C75 | A scheduled job runs daily at 06:00: collects current AQI and forecast, generates recommendations for all schools, sends notifications above a threshold. | `D3:L0097–L0100` (Priority 3); A4 `D3-086`–`D3-089` | Superseded by DEC-079, DEC-080 | 06:00 computation and hourly alert checks agreed; forecast Deferred. A failed job is an operational notice candidate (Q56). |

### 2i. D4 (superseded vision) and the v0 prototype (UI reference only)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ADM-C76 | Problem: limited data for understanding the effectiveness of different approaches in various contexts. | `D4:L0016` | Superseded by DEC-001 | Effectiveness evidence would be an analytics goal; not in V&S §2.2. |
| ADM-C77 | AI-powered automated impact reports with cross-facility benchmarking. | `D4:L0038`; A5 `D4-045`, `D4-046` | Superseded by DEC-004 | AI `Won't`; benchmarking = ranking (DEC-039). |
| ADM-C78 | Web and mobile interfaces with facility-specific dashboards. | `D4:L0060` | Superseded by DEC-001 | — |
| ADM-C79 | Secure data-sharing protocols between facility types. | `D4:L0061` | Superseded by DEC-001 | → NFR. |
| ADM-C80 | Community building: targeted recruitment, onboarding workshops and training sessions, regular meet-ups. | `D4:L0064–L0066` | Superseded by DEC-001 | Offline. School onboarding is by invitation (DEC-016). |
| ADM-C81 | Continuous improvement: regular user-feedback collection, data-driven enhancements based on usage patterns, research partnerships to evaluate impact. | `D4:L0072–L0074`; A5 `D4-074`, `D4-075` | Superseded by DEC-001 | Usage analytics idea; surveys `Won't` (FR-FBK-032). Q48. |
| ADM-C82 | Success metrics: registered facilities per sector; quantity and quality of knowledge exchanges; indoor air-quality improvements; cost savings; strategy adaptations; community health impacts. No targets or methods. | `D4:L0075–L0081`; A5 `D4-076`–`D4-081`, #16 | Superseded by DEC-001 | Replaced by V&S §2.2 pilot metrics. "Health impacts" would need health data (DEC-011). |
| ADM-C83 | Open question: user types and estimated number of users receiving notifications. | `D4:L0089` | No decision yet | → NFR (volume; ACC §1.9 line 149). |
| ADM-C84 | Open question: split the project into phases. | `D4:L0093` | Consistent with DEC-002 | — |
| ADM-C85 | Meeting 7/8/2025: confirmation needed on resources for platform development; what MZC needs from UNDP. | `D4:L0098–L0101` | Consistent with DEC-002 | ASM-005 (staff for the pilot). |
| ADM-C86 | Prototype: new accounts are "pending approval" and activated by the team within 24 hours, with an email. | A5 §9 (`/register` success message) | Superseded by DEC-018 | **Prototype only.** No staff approval of accounts. |
| ADM-C87 | Prototype: a shared story "will be reviewed by our team"; stories have 3 categories and 12 tags. | A5 §9 (`/stories/create`, `/stories`) | Consistent with DEC-061 | **Prototype only.** Tags idea → Q30. |
| ADM-C88 | Prototype: "Platform Overview" mock statistics (registered facilities 187, stories 342, posts 698, 38 % PM2.5 reduction). | A5 §9 (homepage) | Superseded by FR-HOME-024 | **Prototype only.** No statistics in the demonstrator. |

---

## 3. Decision-implied requirements absent from the sources

| Cand | Statement | Implied by | Notes |
|---|---|---|---|
| ADM-D01 | Staff tools are reached from the personal dashboard; a person sees only the tools of the roles they hold; there is no separate staff sign-in. | DEC-010, DEC-052; FR-ACC-012, FR-ACC-016, FR-HOME-002, FR-HOME-006, FR-DASH-002 | The existing admin login by username (§4) is replaced. |
| ADM-D02 | Each handling role has a list of items waiting for it, by type, as routed by FR-NOTIF-035 (moderators: 7 item types; editors: representatives' articles; operators: difficulty reports, published reports, escalations, first-reply reminders; administrators: contact-form messages), with a count of pending items. | DEC-093; FR-NOTIF-034, FR-NOTIF-035; `D3:L0128` | **Inference**: notifications alone (DEC-091) do not give a work list; the queue form is open (Q02). |
| ADM-D03 | Any staff item can be assigned to one person (or claimed), after which notifications go to that person only. | FR-NOTIF-034; DEC-093 | **Inference**: only FR-FBK-019 defines assignment, for reports (§7 I01; Q04). |
| ADM-D04 | A moderator's queue excludes items from the school they represent. | FR-ACC-019, FR-NOTIF-036 | — |
| ADM-D05 | A person holding several staff roles sees one combined set of items, each once. | FR-ACC-018, FR-NOTIF-037 | — |
| ADM-D06 | Administrators can list and search accounts, see their roles and grant or remove staff roles. | FR-ACC-017, FR-ACC-018, FR-ACC-020 | **Inference** for list / search; contents of the account view → roles matrix (Q19). |
| ADM-D07 | Administrators can reinstate a suspended account. | FR-NOTIF-012; DEC-095 | Not in FR-ACC-030 / DEC-021 (§7 I04). |
| ADM-D08 | Administrators see, per school, its representative, pending invitations and their state (accepted, expired), and the recorded confirmation method. | DEC-016, DEC-095; FR-ACC-021, FR-ACC-024, FR-NOTIF-013 | Resend / revoke / expiry open (Q22). |
| ADM-D09 | School-record management covers create, edit, deactivate (submissions kept), official code and source note; deactivation tells linked users. | DEC-022, DEC-025; FR-SCH-006, FR-SCH-011, FR-SCH-014, FR-SCH-027, FR-NOTIF-043 | Reactivation, duplicates, pending proposals (Q26). |
| ADM-D10 | Solution-group management lets an administrator add, rename, edit and retire a group, with effects on submissions, map, completion score and pending items. | DEC-007; FR-SUB-001, FR-SUB-002, FR-NOTIF-018 | Adding a group lowers every school's score (Q27). |
| ADM-D11 | A live-demonstration tool lets an administrator assign a test representative to a real school, keeps everything created labelled "Sample", and deletes it all in one operation afterwards (submissions, reviews, difficulty reports, attachments, school-situation and record changes, success stories, help offers and requests, notifications), returning the school to *not reported*. | DEC-025, DEC-065, DEC-089; FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HBK-019, FR-HELP-018, FR-NOTIF-047 | **Inference** that session data must be identifiable (tagged) to be deleted reliably (Q37, Q38). |
| ADM-D12 | Persistent sample content (sample feedback reports, fictitious handbook examples, sample recommendations) is created and maintained by staff, labelled "Sample", never attached to a real school. | DEC-002, DEC-025, DEC-065; FR-FBK-031, FR-HBK-014, FR-DASH-011; SC-2 | Who maintains it (Q40). |
| ADM-D13 | The demonstrator has labelled test accounts for each role; all emails go only to team-controlled addresses. | FR-ACC-032, FR-NOTIF-046; DEC-101 | Partner reviewers' access (Q41). |
| ADM-D14 | Records needed for an audit trail already exist in agreed FRs: reviewer and date of each review (FR-SUB-029), review and status history (FR-SUB-018), submitting account (FR-ACC-028), confirmation of the person in charge (FR-ACC-024), acceptance of a help request (FR-HELP-009), escalation outcome (FR-HELP-011), Need / Support connections (FR-FBK-018), report timestamps (FR-FBK-023), email consent records (FR-NOTIF-006). Staff can consult them. | listed FRs | Who may consult them (Q43). |
| ADM-D15 | Administrators' own actions — role grants and removals, invitations, suspensions, deletions, direct school-record edits, solution-group changes, demonstration clean-up — are recorded with who and when. | DEC-021, CON-004 | **Inference**: no FR asks for it (Q43). |
| ADM-D16 | The pilot metrics of V&S §2.2 can be computed from recorded data: participating schools (FR-SCH-009); share with at least one verified group (FR-SUB-012); verified updates per month (FR-SUB-029); reports handled and time to first reply (FR-FBK-023); handbook articles published (FR-HBK-003 dates). | V&S §2.2; DEC-002 | "Articles … read" needs view counting, which no FR provides (**Inference**; Q48; §7 I11). |
| ADM-D17 | Analytics and partner reports use aggregate figures only; no individual user data; help requests as counts only for operators. | DEC-011; FR-ACC-011, FR-FBK-029, FR-HELP-016, FR-NOTIF-041 | Small-count rule open (A6 Item 8: "suppress small counts when publishing"; Q49). |
| ADM-D18 | No analytics output reaches a public view as a ranking or sorting of schools by score or activity. | DEC-039; FR-MAP-012, FR-HOME-021, FR-HELP-017 | Internal ranking open (Q47). |
| ADM-D19 | Public statistics: none in the demonstrator; later only real counts. | FR-HOME-024 | Source for later public counts = analytics. |
| ADM-D20 | Featured highlights are managed by operators or moderators: at most three, published reports only; the submitter is told. | DEC-054; FR-HOME-020, FR-NOTIF-027 | Unfeature / expiry (Q35). |
| ADM-D21 | Editors' tools cover articles, home text blocks, general response scenarios, daily-recommendation texts and the draft / sample labels. | DEC-056, DEC-060, DEC-077, DEC-079; FR-HBK-006, FR-HOME-023, FR-DASH-008, FR-DASH-014 | Health texts per level (W31) and recommendation rules owner open (Q33). |
| ADM-D22 | Staff-only data is visible according to role: school situation (FR-SCH-019), difficulty reports and notes of *not yet implemented* groups (FR-SUB-015, FR-SUB-020), visitor emails (operators only, FR-FBK-004), Need / Support identities (operators only, FR-FBK-017), submission history (FR-SUB-018), AQ history (FR-AQ-022). | DEC-011, DEC-024, DEC-031, DEC-046, DEC-067, DEC-071 | Per-role matrix → roles and permissions matrix (Q09). |
| ADM-D23 | Operators can close a report, which deletes a visitor's email and sends the final message. | DEC-067, DEC-096; FR-FBK-004, FR-NOTIF-025 | "Closed" is not a listed status (§7 I05; Q15). |
| ADM-D24 | Administrators have an inbox of contact-form messages and can reply to the address the sender gave and start an invitation from a school's request. | DEC-059, DEC-068, DEC-093; FR-FBK-027, FR-FBK-028, FR-HOME-009 | Reply channel vs DEC-100 no-reply sender (Q18). |
| ADM-D25 | Administrators see when the air-quality feed is stale or failing and when emails fail to be delivered. | NOTIF §11.14 (register line 1119); FR-AQ-020, FR-AQ-021 | **Inference** on form (view and / or notification); bounces themselves → NFR (line 1118). Q54, Q55. |
| ADM-D26 | The real schools of the demonstrator are loaded by a defined procedure (from the team's compilation of public sources), and the first administrator exists from installation. | DEC-025; FR-SCH-027, FR-ACC-020 | **Inference** that a bulk load is needed; Q25. |
| ADM-D27 | The about block's wording is controlled: it changes only after a formal partner agreement. | DEC-003, DEC-058; FR-HOME-007 | Limits editors' free editing of that block (Q31). |
| ADM-D28 | Staff can switch off staff-item emails like any workflow email, without losing the list item. | DEC-092; FR-NOTIF-004 | **Inference** that staff items are "workflow" emails; Q02. |

---

## 4. Existing code (facts only — not requirements)

Read-only check of `apps/backend/src` (NestJS) and `apps/frontend/src`
(Next.js) on 2026-11-26. Paths relative to the repository root.

### 4a. What exists

| Feature | Existing code | Gap / conflict with Agreed FRs |
|---|---|---|
| **Roles and sign-in** | Three separate account tables and logins: `POST /auth/login/student`, `/auth/login/admin` (by username), `/auth/login/school`, `/auth/register/student` (`apps/backend/src/modules/auth/auth.controller.ts`). `UserRole` = student / admin / school (`packages/shared-types/src/enums.ts`). `RolesGuard` checks one role string from the JWT (`apps/backend/src/modules/auth/guards/roles.guard.ts`); the JWT `sub` is an id in whichever table matches the role (`jwt.strategy.ts`). | No editor / moderator / operator; one role per login; no roles on a personal account (DEC-010, DEC-015; FR-ACC-012, FR-ACC-016, FR-ACC-017). |
| **Admin sub-types** | `Admin.type` ∈ super / normal (`apps/backend/src/entities/admin.entity.ts`, `AdminType` in `packages/shared-types/src/enums.ts`); never used by any guard (grep). | Unused distinction; no mapping to the four staff roles. |
| **Administrator accounts** | Created only by the seed script from `apps/data/admins_data.json` (5 admins: 1 super, 4 normal), passwords stored in plain text in that committed file and hashed at seed time (`apps/backend/src/seed.ts`, admins block). No API to create, list, suspend or delete any account, grant roles or invite. | FR-ACC-017, FR-ACC-020, FR-ACC-021–FR-ACC-026, FR-ACC-030 missing. Plain-text credentials in the repository → NFR (security). |
| **School records** | Read-only `GET /schools` and `GET /schools/nearby` (`apps/backend/src/modules/school/school.controller.ts`); no create / edit / deactivate endpoint. Loaded only by seed from `apps/data/schools_data.json` (92 upper-secondary schools, `district`, per-school `password` for the school login, static `score_1`…`score_5`, e.g. 63.16 / 82.7 / … for THPT Tây Sơn). `GET /schools` returns `situation`, `email`, `phone` and the five scores to anyone (`school.service.ts`, `mapRawSchool`). | FR-SCH-011, FR-SCH-014 missing; `district` (CON-003); fictitious scores on real schools (FR-SCH-023); five scores vs six groups (DEC-007); `situation` exposed publicly would breach FR-SCH-019 (null in the seed); school email doubles as login (FR-SCH-022). |
| **"Solutions"** | `POST /solutions`, `PATCH /solutions/:id` admin only (`apps/backend/src/modules/solution/solution.controller.ts`); entity `solutions` with type improving_facilities / research_and_development / other and status normal / important / critical, linked to air-quality records via `applies` (`apply.entity.ts`). No frontend use. | Not the administrator-editable list of solution groups (FR-SUB-001); no retire (FR-SUB-002). |
| **Submissions** | `POST /submissions` school role; `GET /submissions` and `GET /submissions/school/:id` need only a valid JWT (`apps/backend/src/modules/submission/submission.controller.ts`). Entity: `type` ∈ request / offer / other, free-text `content`, school, created date (`apps/backend/src/entities/submission.entity.ts`). | Any signed-in user (incl. a general user) can read every submission → conflicts FR-SUB-015, FR-SUB-020 (staff-only notes / difficulties). No per-group content, no review state on the submission (DEC-028, DEC-029). |
| **Reviews** | `POST /reviews` admin only; `GET /reviews/submission/:id` any signed-in user (`apps/backend/src/modules/review/review.controller.ts`). Composite key (submission_id, admin_id): one review row per admin per submission (`review.entity.ts`). `ReviewDecision` = pending / accepted / rejected / other. | No *changes requested*; not per group (DEC-029, FR-SUB-024); no conflict-of-interest check (FR-ACC-019); approval never changes school scores or a group status (FR-SUB-012) — scores are static seed data. Reviewer and date are recorded (≈ FR-SUB-029). |
| **Admin statistics** | `GET /stats` admin only (`apps/backend/src/modules/stats/stats.controller.ts`, `stats.service.ts`): total_schools, total_students, total_submissions, pending_reviews, approved_submissions, rejected_submissions. | `pending_reviews` counts review **rows** with decision *pending* (2 in the seed), not submissions waiting for a decision — a submission with no review is not counted. "Students" counts accounts. No KPI of D3:L0126–L0131 beyond school count. |
| **Admin dashboard (UI)** | `apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx`: "Admin Dashboard" with four cards (Total Schools, Total Students, Submissions, Pending Reviews) and "Recent Submissions" (last 20) with Approve / Reject and an optional note; shows "School ID: n", not the school name. Sidebar: Dashboard, Map, Feedback (public page), Resource Hub, Settings (links back to the same dashboard). | No queue by type, no reason on reject, no changes requested, no account / school / group / report / contact management, no settings. |
| **Feedback** | `POST /feedback` public; `GET /feedback`, `/feedback/unread`, `/feedback/:id`, `PATCH /feedback/:id/read`, `DELETE /feedback/:id` admin only (`apps/backend/src/modules/feedback/feedback.controller.ts`). Entity `feedbacks`: mandatory full_name, email, subject, message, optional phone, `is_read` (`apps/backend/src/entities/feedback.entity.ts`). No UI calls the admin endpoints (frontend uses only `feedbackControllerCreate`). | A private inbox with read / unread and hard delete; no moderation states (DEC-069), publication, categories, assignment, statuses, summaries, replies or timestamps (FR-FBK-008–FR-FBK-023); mandatory name / email (`Rejected`, DEC-067). Closest existing thing to the contact-form inbox (FR-FBK-027). |
| **Students (user data)** | `GET /students`, `/students/school/:id`, `/students/:id` for roles SCHOOL and ADMIN (`apps/backend/src/modules/student/student.controller.ts`); entity holds names, sex, birth date, phone, `health_status` (`apps/backend/src/entities/student.entity.ts`). | Any school account can list all students of any school with health status → conflicts FR-ACC-009, FR-ACC-027, DEC-011. What administrators may see is for the roles matrix (Q19). |
| **Air quality** | `POST /air-quality` by SCHOOL or ADMIN — manual per-school entry (`apps/backend/src/modules/air-quality/air-quality.controller.ts`); 93 seeded readings per school (`apps/data/air_qualities_data.json`). No ingestion job, no AQICN client, no feed monitoring (grep: no aqicn / waqi / cron / schedule). | Conflicts DEC-009, DEC-043, FR-AQ-002, FR-AQ-017 (no value "at a school"); AQ §5.7 "not carried over". Nothing to monitor yet (D25). |
| **Other open write endpoints** | `POST /applies` any signed-in user (`apply.controller.ts`); `POST /ratings` student role with `student_id` from the body (`apps/backend/src/modules/rating/dto/index.ts`); `PATCH /helps/:fromId/:toId/status` any signed-in user (`help.controller.ts`); `POST /posts` school role, no editor role or publish states (`post.controller.ts`). | Authorisation holes (impersonation, any user decides help requests); no editor workflow (FR-HBK-006, FR-HBK-007). Detailed in HELP / HBK candidate files. |
| **Demo / seed data management** | `apps/backend/src/seed.ts`: manual script; default idempotent insert; `--reset` truncates every seeded table and re-seeds; blocked on production unless `--allow-production`. Seeds fictitious reviews (12: 10 accepted, 2 pending), submissions in English from real schools, help exchanges, AQ readings. | The only data reset is a developer command; no in-app live-demo assignment or "delete what this session created" (FR-SCH-025). Seeded fictitious progress on real schools conflicts DEC-025 / FR-SCH-023. |
| **Audit** | No audit log; Nest `Logger` only at bootstrap and in `apps/backend/src/common/filters/all-exceptions.filter.ts`. Reviews keep `admin_id` and `date`. | No record of administrator actions (D15). |
| **Monitoring** | `GET /health` checks the database and Redis (`apps/backend/src/modules/health/health.controller.ts`, `redis.health.ts`). Throttling on auth routes 5 / min (`apps/backend/src/common/constants.ts`). No email system (see `NOTIF_candidates.md`). | Infrastructure health only; no AQ-feed or email-delivery view (NOTIF §11.14). |
| **Front-end access control** | `apps/frontend/src/middleware.ts` checks only that a token cookie / header exists for `/dashboard/*`; `apps/frontend/src/app/(dashboard)/layout.tsx` redirects by the role stored in the browser. | Client-side only; real protection is the backend guards above. |

### 4b. Summary of gaps for ADM

1. No staff roles beyond one "admin" type; no account, role, invitation,
   suspension or deletion tools (W32–W35).
2. No school-record or solution-group administration (W36, W38); groups and
   scores are seed data, and review decisions have no effect on the map.
3. One undifferentiated submission list with approve / reject; no queues for
   record changes, school situation, success stories, help offers, reports,
   flags, editor reviews, difficulty reports or escalations (W01–W24).
4. Feedback is a private name-and-email inbox, without moderation or
   follow-up (W09–W19); no UI uses it.
5. Statistics endpoint miscounts pending work and has none of the agreed
   pilot metrics (D16).
6. No live-demo tooling; seed data attaches fictitious progress, help
   exchanges and AQ readings to real schools (W40; FR-SCH-023).
7. No audit trail of staff actions; no AQ-feed or email monitoring.
8. Several read endpoints expose staff-only or personal data to any signed-in
   user (submissions, reviews, students with health status).

---

## 5. Questions moved in from other areas

Every register row whose area column names `ADM` (verified with `grep -n
ADM requirements-register.md`), plus the two decision-log consequences that
route to ADM.

| # | Register line / section | Question as routed | Carried in |
|---|---|---|---|
| M1 | L0150 — ACC §1.9 | Meaning of review "in rotation" (`D1:L0030`) | Q03 (C16) |
| M2 | L0240 — SCH §2.8 (with `SUB`) | Which inputs and formula for the completion score (`D3:L0065`)? | Answered for the public score by DEC-033 / FR-SUB-016; ADM part = KPIs from the score (Q47) |
| M3 | L0245 — SCH §2.8 | KPIs "registered schools", "share with purifiers / monitoring" (`D3:L0126–L0127`) | Q47 (C60, C61) |
| M4 | L0349 — SUB §3.8 | Review "in rotation"; staff dashboard of pending submissions; KPIs (`D1:L0030`, `D3:L0128–L0130`) | Q02, Q03, Q47 (C16, C26, C62, C63) |
| M5 | L0350 — SUB §3.8 | Which school-situation and group data feed KPIs ("share with purifiers / monitoring") | Q47 (C61) |
| M6 | L0539 — AQ §5.8 | KPI "7-day average AQI" (`D3:L0129`) | Q47 (C62; AQ Q13) |
| M7 | L0607 — HOME §6.6, FR-HOME-023 note "Tools → areas `HBK`, `ADM`"; decision-log L1115 (DEC-056 consequences) | Editing tools for home text blocks | Q31, Q34 (W29, D21) |
| M8 | L0720 — HBK §7.8 | Who manages categories, tags and handbook structure | Q30 (HBK Q23) |
| M9 | L0816 — FBK §8.8 | Staff inbox, periodic aggregation of reports, reports to partners | Q02, Q51, Q50 (FBK Q36; C35, C70) |
| M10 | L0903 — DASH §9.8 | Staff and admin dashboards (`D1:L0030`) | Q01, Q02, Q46 (C15, C16, C59) |
| M11 | L0973 — HELP §10.6 | Reports on help requests and connections for partners | Q17, Q50 (HELP Q17, Q27; C37) |
| M12 | L1119 — NOTIF §11.14 | Staff inbox and pending counts, rotation and workload, view of delivery failures, notices when the air-quality feed or email delivery fails | Q02, Q03, Q53, Q54, Q55 (NOTIF Q08, Q24, Q33) |
| M13 | decision-log L1376 — DEC-093 consequences | "Rotation and workload → area `ADM`" | Q03, Q53 |

Related rows routed to `NFR`, not ADM, kept for reference: L0149 (ACC §1.9:
"staff account protection", retention, data controller), L1118 (NOTIF §11.14:
bounces, retries, logs of sent messages, retention of notifications and
consent records).

Earlier candidate-file questions tagged ADM (not register rows): SCH Q18
(score inputs), AQ Q13 (7-day average), HOME Q01 (staff landing) and Q15
(CMS), HBK Q23 (handbook structure), FBK Q36 (staff inbox), HELP Q17 (what
operators / administrators see) and Q27 (metrics, partner reporting), NOTIF
Q08 (staff routing), Q24 (staff inbox vs list), Q33 (operational notices).
All are carried in §6.

---

## 6. Open questions

Phrased for the product owner. Options are suggestions, not
recommendations. "→ NFR" flags items that belong to area 13.

### A. Queues and routing

| # | Question | Refs |
|---|---|---|
| Q01 | **Form of the staff area.** (a) One "Staff" area with a section per role held; (b) separate pages per role (Moderation, Editorial, Operations, Administration); (c) staff items inside the personal dashboard only. Staff still land on the personal dashboard after sign-in (FR-HOME-002)? | `D1:L0027`, `D1:L0030` (D1 proposal); DEC-052; FR-HOME-002, FR-DASH-002; C15, C16; HOME Q01 |
| Q02 | **Work queue vs notification list.** Are staff items shown in work queues with pending counts (D3 "submissions awaiting review"), with notifications linking to them, or only as notifications in the personal list (FR-NOTIF-045)? One queue per role or one per item type? Can staff switch off staff-item emails (D28)? | `D3:L0069–L0076`, `D3:L0128`; DEC-091, DEC-093; FR-NOTIF-034, FR-NOTIF-035; C21, C26; D02, D28; NOTIF Q24 |
| Q03 | **"In rotation" (luân phiên).** DEC-093 did not adopt rotation for notifications. For work allocation: (a) none — shared queue, any role holder takes the next item; (b) automatic round-robin assignment among role holders; (c) a lead per role assigns; (d) periodic review sessions (batches, e.g. twice a week). | `D1:L0030` (D1 proposal); A1 §8 #9; DEC-093; register L0150, L0349, L1119; C16; §7 I02 |
| Q04 | **Assignment for every item type.** FR-FBK-019 assigns reports; FR-NOTIF-034 presumes assignment for all staff items. Self-claim, assignment by another holder, or both? Reassign / release? What happens to assigned items when the assignee loses the role, is suspended or deleted? | FR-FBK-019, FR-NOTIF-034; DEC-093; D03; §7 I01 |
| Q05 | **Queue order and filters.** Oldest first? Filters by type, school, ward / commune, solution group, overdue, assigned to me? Bulk decisions (approve several groups of one submission at once)? | DEC-028; FR-SUB-024; C20, C23 |
| Q06 | **Target times.** The only agreed targets are 7 days for a report's first reply (FR-FBK-022) and 14 days before a help escalation (FR-HELP-011). Is there a target for reviewing submissions, record / situation changes, success stories, help offers, report moderation, representatives' articles, difficulty-report first contact? Overdue indicators and reminders for them? What happens after the 7-day target is missed (only a reminder, FR-NOTIF-038)? | `D1:L0101`, `D1:L0147`; DEC-073, DEC-098; C09, C20 |
| Q07 | **Conflict of interest beyond moderators.** FR-ACC-019 covers moderators only. Should it also cover an editor reviewing their own school's article, an operator handling their own school's difficulty report or escalation, an administrator editing their own school's record directly (FR-SCH-014)? | FR-ACC-019, FR-NOTIF-036; DEC-066 |
| Q08 | **Concurrency.** When two moderators open the same item, is it locked or marked "being reviewed" (D3's *in_review*, C22)? | `D3:L0074`; DEC-029; C22 |
| Q09 | **What each role sees.** Which staff roles see the school situation, difficulty reports, notes of *not yet implemented* groups, the group-1 internal note, submission history, visitor emails, Need / Support identities, AQ history? (Roles and permissions matrix, but ADM screens depend on it.) When reviewing, does the moderator see the school's previous verified status, history, school situation and a map preview of a proposed pin? | FR-SCH-019, FR-SUB-015, FR-SUB-018, FR-SUB-020, FR-SUB-031, FR-FBK-004, FR-FBK-017, FR-AQ-022; DEC-024; D22 |
| Q10 | **Report moderation details.** May a moderator edit or redact a report (remove a name, blur a face or plate) before publishing instead of rejecting? Duplicates: reject, or link to the existing report? A fixed list of rejection reasons (one per community standard)? | FR-FBK-006, FR-FBK-008, FR-FBK-010; DEC-069 |
| Q11 | **Flags.** Flag reasons offered to readers; action options (unpublish, keep, dismiss); is the flagger told the outcome; who can unpublish a published report later? | FR-FBK-030; DEC-098 |
| Q12 | **Internal hand-over between roles.** Can an operator pass an item to another role ("chuyển tiếp sang các nhóm có liên quan") — e.g. a report as an article idea to editors, a contact-form message about a school to an operator, a report wrongly sent to the board into the contact inbox? | `D1:L0119`; FR-HBK-012, FR-FBK-027; C28, C34 |
| Q13 | **Combined views.** Do operators need one view across difficulty reports and feedback reports (by school, ward / commune, category, solution group), to "integrate the two data sets" and "aggregate similar needs"? | `D1:L0115`, `D1:L0176`; C33, C40 |
| Q14 | **Units for "forwarded to".** Free text, or a managed list of authorities and organisations (Vietnamese names), maintained by administrators or operators? | `D1:L0121`; FR-FBK-019, FR-FBK-020; C29 |
| Q15 | **Closing a report.** Which statuses close a report (*resolved*, *cannot be resolved now*, both)? Who closes it; can it be reopened; does closing trigger the visitor-email deletion and final message? | FR-FBK-004, FR-FBK-020, FR-FBK-023, FR-NOTIF-025; DEC-067, DEC-096; D23; §7 I05 |
| Q16 | **Need / Support connection tool.** How do users answer an operator's connection request (accept / decline in the list?), is the consent recorded, does an unanswered request expire? (FR-NOTIF-029 note: "answer flow not decided".) | `D1:L0115`; DEC-072; FR-FBK-018, FR-NOTIF-029; C33 |
| Q17 | **Help oversight.** What do administrators see of help requests and connections (`D3:L0092` "admin can see the connections") compared with operators (escalations in full, counts only)? Do operators have a list of published help offers to suggest contacts (DEC-083)? Outcome values for an escalation (reminded, school answered, closed without answer)? | `D3:L0092`; DEC-083, DEC-086; FR-HELP-011, FR-HELP-016; C37; HELP Q17 |
| Q18 | **Contact-form messages.** Handled by administrators only (FR-NOTIF-035) or by all staff (FR-FBK-027)? States (new, answered, closed)? How does staff reply to a sender who has no account, given that platform emails come from a no-reply address (DEC-100)? Retention → NFR. | DEC-059, DEC-068, DEC-093, DEC-096, DEC-100; FR-FBK-027, FR-FBK-028; D24; §7 I03 |

### B. Administration

| # | Question | Refs |
|---|---|---|
| Q19 | **Account view.** What does an administrator see about an account: email, display name, roles, linked school, creation date, last sign-in, age-confirmation record? Search by email? | `D1:L0127`; DEC-011, DEC-020; FR-ACC-009, FR-ACC-011; C48; D06 |
| Q20 | **Suspension.** Reason required and recorded? Fixed duration or until lifted? Add an agreed "reinstate" action (FR-NOTIF-012 mentions it, FR-ACC-030 does not)? What happens to a suspended representative's pending items and school? | DEC-021, DEC-095; FR-ACC-030, FR-NOTIF-012, FR-NOTIF-014; D07; §7 I04 |
| Q21 | **Deletion by an administrator.** Confirmation step, reason; effect on a deleted representative's pending requests and offers (FR-HELP-013 covers a change of representative only); effect on a deleted staff member's assigned items. | DEC-021; FR-ACC-031, FR-HELP-013 |
| Q22 | **Invitations.** List of pending invitations; resend; revoke; one pending invitation per school; inviting for a school that already has a representative blocked (FR-ACC-025)? Invitation lifetime → NFR. | DEC-016, DEC-017, DEC-095; FR-ACC-021, FR-ACC-025, FR-NOTIF-013; D08 |
| Q23 | **Confirmation of the person in charge** (FR-ACC-024). Free text, or a fixed list of methods (phone call to the school's public number, official letter, meeting in person, reply from the school's general email) with date? | DEC-016; FR-ACC-024; CON-004 |
| Q24 | **Role safeguards.** Should granting the *administrator* role need a second administrator? Any "lead" designation per role (for assignment, Q03–Q04)? Roles stay the fixed four of DEC-015 (no custom roles)? | DEC-015; FR-ACC-017, FR-ACC-020 |
| Q25 | **Loading real schools.** For the demonstrator, are schools entered one by one by administrators, uploaded from a spreadsheet prepared by the team, or loaded by a setup script? How many and which (all levels in a few wards, a sample across Hanoi)? Upkeep cadence ("time to collect and verify", `D3:L0039`)? | `D1:L0209`, `D3:L0037–L0040`; DEC-025; FR-SCH-027, FR-SCH-028; C52, C54; D26 |
| Q26 | **School-record edge cases.** An administrator edits directly while a representative's proposal is pending — which wins, and is the representative told? Reactivating a deactivated school; merging duplicates; deleting (not deactivating) a record created by mistake? | DEC-022; FR-SCH-011, FR-SCH-013, FR-SCH-014; D09 |
| Q27 | **Solution-group changes.** Does retiring a group change past completion scores shown in history? Can a retired group be restored? Adding a group makes it *not reported* everywhere and lowers every score — accepted, or should a new group count only after a start date? Ordering and a short description per group? | DEC-007, DEC-033; FR-SUB-001, FR-SUB-002, FR-SUB-016; D10 |
| Q28 | **Reference lists.** Fixed in the product or editable by administrators: difficulty categories (FR-SUB-019), report categories and pollution-cause types (FR-FBK-002), article types (FR-HBK-001), community-standards text, the 126 wards / communes (FR-SCH-004)? | DEC-031, DEC-063, DEC-068, DEC-069; CON-003; C57 |
| Q29 | **Monitoring stations.** Station list taken automatically from the source, or managed by administrators (hide a faulty station, set its type)? FR-AQ-016 recomputes nearest stations "when the station list changes". | DEC-048; FR-AQ-014, FR-AQ-016 |

### C. Content management

| # | Question | Refs |
|---|---|---|
| Q30 | **Handbook structure.** Besides types and linked solution groups, are there categories or tags (the prototype had 12 tags)? Who manages them — editors or administrators? | HBK §7.8 (register L0720); HBK Q23; DEC-063; FR-HBK-001, FR-HBK-002; C87 |
| Q31 | **Home blocks.** Editors edit the about and infographic blocks (FR-HOME-023). Since the about wording is fixed by DEC-058 and may change only after a partner agreement, may editors edit it, or only administrators, or only by decision? Are the coverage notice (FR-MAP-004), demonstrator labels and call-to-action texts editable or fixed? | DEC-003, DEC-056, DEC-058; FR-HOME-007, FR-HOME-023, FR-MAP-004; D27; register L0607 |
| Q32 | **Expert-review state.** Who records that an article, the infographic or a health text has been reviewed by qualified experts and removes the "Draft — not yet reviewed by experts" label? Record reviewer and date? | `D1:L0041`; CON-007; FR-HBK-013, FR-HOME-017, FR-AQ-025; C58 |
| Q33 | **Per-level texts and rules.** Are health advice per VN_AQI level (FR-AQ-025), US EPA descriptions (FR-AQ-026), general response scenarios (FR-DASH-008) and daily-recommendation texts and rules (FR-DASH-011) edited by editors in the platform, or fixed in code until reviewed? Who owns the rule table? | DEC-047, DEC-051, DEC-077, DEC-079; FR-DASH-014; W30, W31; D21 |
| Q34 | **Versions and publishing.** Keep previous versions of articles, home blocks and scenario texts? Unpublish vs delete? Scheduled publication? | FR-HBK-006, FR-HOME-023; DEC-056 |
| Q35 | **Featured highlights.** How is a featured report removed (by hand, after N days, when resolved, when unpublished)? When a fourth is featured, is the oldest replaced? Can moderators and operators remove each other's choices? | DEC-054; FR-HOME-020, FR-NOTIF-027; D20 |
| Q36 | **Taking down approved content.** Can a moderator unpublish an approved success story, help offer or attachment later (complaint, personal data found)? Can an editor unpublish a representative's article (FR-NOTIF-018 says the representative is told)? Who handles a school's take-down request? | DEC-061, DEC-088; FR-HBK-016, FR-HELP-002, FR-NOTIF-018 |

### D. Demonstrator and sample data

| # | Question | Refs |
|---|---|---|
| Q37 | **Identifying live-demo data.** (a) An administrator starts and ends a "demonstration session"; everything created in it is tagged; (b) everything created by test accounts is demo data; (c) everything created on the chosen real schools after a given time. | DEC-025, DEC-089; FR-SCH-025; D11 |
| Q38 | **Clean-up scope and trigger.** One "end demonstration and delete" action, automatic deletion after N hours, or a checklist? Include notifications (FR-NOTIF-047), audit entries, uploaded files, ratings and opinions given by test users, alerts? Remove the test representative role at the same time? (Emails already sent cannot be recalled.) | DEC-025, DEC-089, DEC-101; FR-SCH-025, FR-SUB-034, FR-HBK-019, FR-HELP-018, FR-NOTIF-047 |
| Q39 | **Live demo on the public demonstrator.** During a session, a real school's verified status, home highlight (FR-HOME-018) and help offer are visible to any visitor of the online demonstrator, while FR-MAP-005 says that school "does not report on the platform". Accept; hide session data from non-test accounts; or run live demos on a separate non-public environment? Which label shows on that school during the session? | DEC-025, DEC-042, DEC-050; FR-MAP-005, FR-SCH-026, FR-HOME-018; §7 I08 |
| Q40 | **Persistent sample content.** Who creates and maintains the sample feedback reports (FR-FBK-031), fictitious handbook examples (FR-HBK-014) and sample recommendations (FR-DASH-011)? Is "Sample" a flag staff can set on any item? Reset to a baseline in the app, or only by a developer script? | DEC-002, DEC-065; SC-2; D12 |
| Q41 | **Partner reviewers.** Shared test accounts handed to UNDP reviewers, guided demonstrations only, or personal reviewer accounts? May reviewers try staff tools (moderation, administration)? (FR-ACC-032 note: "to be specified".) | DEC-002; FR-ACC-032, FR-NOTIF-046; D13 |
| Q42 | **Existing seed data.** Confirm that the seeded fictitious scores, reviews, submissions, help exchanges, posts and per-school AQ readings on real schools are removed for the demonstrator (§4). | DEC-025; FR-SCH-023, FR-HBK-014 |

### E. Audit

| # | Question | Refs |
|---|---|---|
| Q43 | **Audit trail scope.** Which staff actions are logged with who and when: role grants and removals, invitations, suspensions, deletions, school-record edits and deactivations, solution-group edits, review decisions, report moderation, label changes ("facts checked"), featuring, status and summary changes, connections, demo clean-up, exports? Who may read the log (administrators only)? Retention → NFR. | DEC-021; FR-SUB-029, FR-FBK-009, FR-FBK-023; C43; D14, D15 |
| Q44 | **Audit and deletion.** When a staff account is deleted, do its audit entries keep the name, or become "a former moderator" (DEC-021 anonymises published content)? | DEC-021; FR-ACC-031 |
| Q45 | **Reviewer identity towards schools.** The review records the moderator (FR-SUB-029); does the school representative see who reviewed (name, display name, or just "Moderator")? Same for editors' reviews and operators' replies. | FR-SUB-009, FR-SUB-029, FR-HBK-007, FR-FBK-021; FR-ACC-011 |

### F. Analytics, KPIs and partner reports

| # | Question | Refs |
|---|---|---|
| Q46 | **Staff analytics in release 1?** D3 puts the Admin Dashboard in Priority 4 (not highlighted); V&S §2.2 lists pilot metrics "targets not set". MoSCoW: Must / Should / Could / Won't? Visible to administrators only, or to all staff? | `D3:L0124–L0125`; V&S §2.2; DEC-002; C59, C69 |
| Q47 | **Which KPIs, defined how.** (a) V&S §2.2 pilot metrics (participating schools, share with ≥ 1 verified group, verified updates per month, reports handled and time to first reply, articles published and read); (b) D3 KPIs: "registered schools" = participating schools or all records? "share with purifiers / monitoring" from the school situation (staff-only) or from groups 2 / 3 verified statuses? "7-day average AQI": per station, in the station's own index (US AQI in the demonstrator), staff only? "Top active schools": acceptable even internally given "not to rank schools" — and "active" meaning what? "User engagement": accounts created, active accounts per week, opinions, ratings? (c) help counts (FR-HELP-016). | `D3:L0126–L0131`, `D1:L0160`; V&S §2.2; DEC-008, DEC-009, DEC-024, DEC-039, DEC-046; register L0240, L0245, L0349, L0350, L0539; C60–C64, C66; D16, D18; SCH Q18; AQ Q13 |
| Q48 | **"Articles read" and usage.** Count article views (and other page views) — needs view counting, possibly cookies / analytics tooling → NFR (privacy) — or drop "read" from the pilot metrics? | V&S §2.2; `D1:L0296`, `D4:L0073`; C64, C69, C81; D16; §7 I11 |
| Q49 | **Breakdowns and small counts.** Monthly? By ward / commune, school level, ownership type, solution group, report category? Rule to hide small counts (A6 Item 8: "suppress small counts when publishing") in anything shown to partners — threshold? | `D1:L0211`; A6 Item 8; CON-003; DEC-011; C67; D17 |
| Q50 | **Partner reports.** On-screen only, downloadable export (CSV / PDF), or written by the team from the screens? Content: feedback by category and ward / commune, difficulty categories by group (difficulty reports are staff-only — may their aggregates be shared?), help counts, pilot metrics? Who may export (administrators only)? Never contact details (FR-FBK-029). Wording must not suggest certification (CON-004). | `D1:L0123`, `D1:L0300–L0307`, `D1:L0241`; DEC-003, DEC-011, DEC-031; FR-FBK-025, FR-FBK-029, FR-HELP-016; register L0816, L0973; C31, C70; HELP Q27 |
| Q51 | **Periodic aggregation of feedback** (`D1:L0033`, D1 proposal). A periodic summary (e.g. monthly) produced by the platform automatically or written by operators? Internal, for partners, or public on the board? | `D1:L0033`; register L0816; C35 |
| Q52 | **Analytics in the demonstrator.** With test accounts and sample data only, does the staff analytics page show figures (labelled "Sample"), or stay empty like public statistics (FR-HOME-024)? | DEC-002; FR-HOME-024; SC-2 |
| Q53 | **Workload view.** Operational figures for staff work — queue sizes, items overdue, median time to review / first reply, items per person — needed (per role only, or per person)? Stale schools (no verified update for N months, `D1:L0210`) shown to operators / administrators, with a reminder to the representative? | `D1:L0202`, `D1:L0210`; DEC-093; register L1119; decision-log L1376; ASM-005; C09, C55 |

### G. Operational monitoring

| # | Question | Refs |
|---|---|---|
| Q54 | **Air-quality feed.** What do administrators see: last successful fetch, stations reporting, stations out of date (> 2 h, FR-AQ-020)? Are they notified (list / email) when the feed fails for more than N hours? Record the WAQI notification (FR-AQ-007) in the platform? | `D1:L0019` (D1 proposal); DEC-043, DEC-050; FR-AQ-007, FR-AQ-020, FR-AQ-021; register L1119; C73; D25; NOTIF Q33 |
| Q55 | **Email delivery failures.** A view of failed / bounced sends for administrators (bounce handling itself → NFR, register L1118)? Since a visitor's email is "visible to operators only" (DEC-067), may an administrator's failure view show it? Actions: retry, mark an address invalid? | DEC-067, DEC-092; FR-FBK-004; register L1118–L1119; D25 |
| Q56 | **Other operational notices.** 06:00 recommendation job or hourly alert check failed, storage near its limit, error spikes — in ADM (administrator notices) or purely technical monitoring → NFR? | `D3:L0097–L0100`, `D1:L0189`; DEC-079, DEC-080; C03, C75 |
| Q57 | **Platform health page.** Show the existing database / Redis health (`/health`) to administrators, or leave it to the developers (→ NFR / operations)? | `D1:L0189`; §4 |

### H. Flags for NFR

| # | Question | Refs |
|---|---|---|
| Q58 | **Staff account protection** → NFR: two-factor sign-in for staff roles, stricter passwords, shorter sessions, sign-out on role removal, removal of plain-text seed credentials. Confirm it stays in NFR (ACC §1.9 already routes "staff account protection" there). | register L0149; FR-ACC-015; §4 |
| Q59 | **Retention** → NFR: audit log, analytics data, contact-form messages, closed reports, demo data remnants, AQ history (FR-AQ-022). | DEC-021, DEC-046; register L0149, L1118 |

---

## 7. Inconsistencies found between agreed documents

| # | Inconsistency | Refs |
|---|---|---|
| I01 | **Assignment presupposed but defined for one item type only.** FR-NOTIF-034 / DEC-093 say "once the item is assigned to one person, later notifications go to that person only" for every staff item, but only FR-FBK-019 (feedback reports) gives an assignment action. Submissions, record / situation changes, success stories, help offers, flags, editors' reviews, difficulty reports and escalations have none. | FR-NOTIF-034, FR-FBK-019; DEC-093 |
| I02 | **Rotation: rejected or open?** DEC-093 rationale lists `D1:L0030` rotation as "not adopted"; register NOTIF §11.13 records it under "not carried over" (line 1106); yet DEC-093 consequences ("Rotation and workload → area `ADM`", decision-log line 1376) and register line 1119 route rotation to ADM as an open question. The decision appears limited to notification routing, but the text does not say so. | DEC-093; register L1106, L1119; decision-log L1376 |
| I03 | **Who handles contact-form messages.** FR-FBK-027 and FR-HOME-009 / DEC-059 say "staff"; FR-NOTIF-035 / DEC-093 route them to administrators; the glossary *Administrator* (line 56) and V&S §3.1 (line 119) do not list this duty. DEC-096 tells visitors to answer through the contact form, so replies about feedback reports reach administrators rather than operators. DEC-100 says replies "go through links to the platform or the contact form", but staff answering a sender without an account need an outgoing email (FR-FBK-028 asks for an email "for the reply"). | FR-FBK-027, FR-FBK-028, FR-HOME-009, FR-NOTIF-035; DEC-059, DEC-093, DEC-096, DEC-100; glossary L56; V&S L119 |
| I04 | **Reinstatement.** FR-NOTIF-012 / DEC-095 notify when an account is "suspended or reinstated"; FR-ACC-030 / DEC-021 give administrators only "suspend or delete". | FR-ACC-030, FR-NOTIF-012; DEC-021, DEC-095 |
| I05 | **"Closed" report vs status list.** FR-FBK-004 / DEC-067 (email deleted "when the report is closed"), FR-FBK-023 ("closed" timestamp), FR-NOTIF-025 / DEC-096 ("final message saying the report is closed") rely on a closed state; the status list of FR-FBK-020 / DEC-073 (received, forwarded, in progress, resolved, cannot be resolved now) has no "closed". | FR-FBK-004, FR-FBK-020, FR-FBK-023, FR-NOTIF-025; DEC-067, DEC-073, DEC-096 |
| I06 | **SC-2 still lists sample schools.** V&S §2.2 SC-2 (line 94): "Every sample item (schools, figures, recommendations, articles) is visibly labelled as sample", whereas DEC-025 (V&S §4.2 line 163, v1.1; glossary *Sample data* line 41, v1.1: "Never attached to a real school") replaced sample schools by real schools with public information. SC-1 was updated in v1.1, SC-2 was not. | V&S L94, L163; glossary L41; DEC-025 |
| I07 | **Glossary *Demonstrator*** (line 39): "all modules working with sample data and test accounts" — does not reflect real schools (DEC-025). Minor. | glossary L39; DEC-025 |
| I08 | **Demonstrator label during a live demonstration.** FR-MAP-005 / DEC-042 label every real school "Public information only — this school does not report on the platform"; FR-SCH-025 / FR-SUB-034 / FR-HELP-018 have a test representative report for a real school and the map show its verified status (labelled sample, FR-SCH-026). Which label the school shows during the session is not stated. | FR-MAP-005, FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HELP-018; DEC-025, DEC-042 |
| I09 | **Operators "connect needs with offers" without a tool for it.** Glossary *Operator* (line 55) and DEC-015 ("matching needs and offers"); DEC-083 ("operators may suggest contacts"); but FR-HELP-016 lets operators see only escalated requests in full and **counts** for all others. Operators can read public help offers and difficulty reports, but no FR gives them a matching view. | glossary L55; DEC-015, DEC-083; FR-HELP-016, FR-SUB-021 |
| I10 | **Featuring is in neither role definition.** FR-HOME-020 / DEC-054 let "operators or moderators" feature reports; glossary *Operator* / *Moderator* and V&S §3.1 do not mention it; no FR says who removes a featured report. | FR-HOME-020; DEC-054; glossary L54–L55 |
| I11 | **"Articles … read" has no data.** V&S §2.2 (line 102) lists "handbook articles published and read" as a pilot metric; no agreed FR records article views, and FR-HOME-024 bans statistics in the demonstrator. (Gap rather than contradiction.) | V&S L99–L103; FR-HOME-024 |
| I12 | **Role definitions lag the FRs.** Glossary *Administrator* and V&S §3.1 ("accounts, roles, schools and the list of solution groups") omit contact-form messages (FR-NOTIF-035), live-demo assignment and clean-up (FR-SCH-025), representative invitations (FR-ACC-021, arguably "roles"). Glossary *Moderator* ("reviews submissions … moderates public feedback") omits help offers (DEC-088), success stories (DEC-061) and flags (DEC-098). | glossary L54, L56; V&S L118–L119; FR-ACC-021, FR-SCH-025, FR-NOTIF-035; DEC-061, DEC-088, DEC-098 |
| I13 | **Provider content still in V&S and glossary.** V&S §3.1 Editor (line 116: "manage provider-written content separately") and §4.1 M3 (line 147: "in a separate, labelled section — by solution providers") and glossary *Editor* (line 53) / *Provider content* (line 107) describe provider content as current, while DEC-064 / FR-HBK-024 defer it. | V&S L116, L147; glossary L53, L107; DEC-064; FR-HBK-024 |
| I14 | **"Assign" vs invitation-only representative.** FR-SCH-025 lets an administrator "assign a test school representative to a real school"; FR-ACC-021–FR-ACC-023 / DEC-016 make the role obtainable only by email invitation and acceptance (nobody assigns it). Whether demo assignment is an invitation to a team address (DEC-101) or a direct grant is not stated. | FR-SCH-025, FR-ACC-021–FR-ACC-023; DEC-016, DEC-025, DEC-101 |
| I15 | **Help-offer review states.** FR-HELP-002 / DEC-088 say only "after a moderator approves it"; FR-NOTIF-016 notifies "changes requested" and "rejected" outcomes for help offers, implying the DEC-029 states, which no HELP row states. | FR-HELP-002, FR-NOTIF-016; DEC-029, DEC-088 |
| I16 | **Operators' article drafts not routed.** FR-HBK-012 lets operators draft articles for an editor to publish; FR-NOTIF-035 routes to editors only "representatives' handbook articles". | FR-HBK-012, FR-NOTIF-035 |
| I17 | **Staff-only data, unnamed staff.** FR-SCH-019, FR-SUB-018, FR-SUB-020, FR-AQ-022 say "staff" without saying which of the four roles; FR-FBK-004 and FR-FBK-017 say "operators only". Not contradictory, but every ADM screen depends on the roles matrix that V&S §3.1 (lines 122–123) defers. | FR-SCH-019, FR-SUB-018, FR-SUB-020, FR-AQ-022, FR-FBK-004, FR-FBK-017; V&S L122–L123 |
| I18 | **Document headers out of date (housekeeping).** `requirements-register.md` header says Draft 0.1, 2026-11-24 although areas were agreed up to 2026-11-26; `decision-log.md` header says Draft 0.3, 2026-11-24 and its index lists only ISS-001–ISS-014 while decisions run to DEC-101 (dated up to 2026-11-25). | register L3–L5; decision-log L3–L5, L19–L36 |

---

## 8. Coverage note

**Product documents read in full:** `docs/product/README.md`;
`sources/README.md`; `vision-and-scope.md` v1.4 (L1–L243);
`glossary.md` v1.5 (L1–L160); `decision-log.md` (L1–L1445: ISS-001–014,
DEC-001–101); `requirements-register.md` (L1–L1121: all rows of areas 1–11,
every "not carried over" and "Questions moved to other areas" table;
`grep -n ADM` gives lines 46, 150, 240, 245, 349, 350, 539, 607, 720, 816,
903, 973, 1119).

**Candidate files:** `HELP_candidates.md` (header, §1, §4, §5 as format
model); ADM-tagged rows (grep "ADM") of `ACC_candidates.md` (C39, C49, C50,
C51), `SCH_candidates.md` (C09, C60, C69, Q18), `SUB_candidates.md` (C52,
C55, C56, C70, C76, C89, C90), `MAP_candidates.md` (C42, C71),
`AQ_candidates.md` (C73, Q13), `HOME_candidates.md` (C24, C62, Q15),
`HBK_candidates.md` (C41, D11, Q23), `FBK_candidates.md` (C24, C50, C61,
Q36), `DASH_candidates.md` (C67, C68, C69), `HELP_candidates.md` (Q17, Q27),
`NOTIF_candidates.md` (E04, B25, C08, C22, Q08, Q24, Q33; existing-code
note); existing-code section of `SUB_candidates.md`.

**Extractions read:** `D1_proposal_latest.txt` L0001–L0334 (all);
`D2_proposal_drafts.txt` Part A L0001–L0064 (all), Part B L0065–L0273 (all),
Part C L0274–L0303, L0343–L0347, L0384, L0407–L0412, L0437, L0441,
L0452–L0463 read directly, and every other Part C line matched to D1 by a
text-match script (D1:L0013, 0023, 0025, 0031, 0041, 0068, 0076, 0079, 0080,
0094, 0095, 0101, 0115–0129, 0144–0147, 0160, 0172, 0176, 0179, 0186–0212,
0232, 0241, 0251–0255, 0265–0270, 0280–0307, 0331, 0334 → D2 +265 offset;
D1:L0030 and L0033 have no Part C equal); `D3_data_web.txt` L0001–L0135
(all); `D4_ai_platform.txt` L0001–L0101 (all).

**Analysis reports, sections read:** A1 §3.6, §4 (roles), §5 W6–W7, §6,
§7 (operations and governance), §8 #1–#28; A3 §1, §2, §3 (C vs D1 table),
§4 objectives; A4 §1 (highlights), §2 catalog `D3-065`–`D3-118`, §4 status
machines, §5, §6, §7 (KPIs), §8; A5 §5, §9 (prototype: register, stories,
homepage), §11 #10, #16; A6 rows 3, 4, 8a–8c, 11, Item 8 mapping, Item 9,
§4 P0–P2.

**Search terms (grep over extractions):** admin, BQL, ban quản lý, luân
phiên, duyệt, kiểm duyệt, xét duyệt, thống kê, dashboard, tổng hợp, định kỳ,
theo dõi, phân loại, chuyển tiếp, xác minh, ghi nhận, đánh giá tác động,
mức độ sử dụng, báo cáo phân tích, CMS, sao lưu, bảo mật, engagement, top
active, review, queue, reviewer.

**Existing code read:** `apps/backend/src/modules/{auth,stats,submission,
review,school,solution,feedback,student,air-quality,apply,post,rating,help,
health}` controllers (and services where relevant), `apps/backend/src/
entities/{admin,review,submission,school,solution,apply,feedback,student}
.entity.ts`, `apps/backend/src/common/{enums.ts,constants.ts}`,
`packages/shared-types/src/enums.ts`, `apps/backend/src/seed.ts` (header,
admin / school / review blocks), `apps/data/*.json` (counts and fields only;
credentials not reproduced), `apps/frontend/src/middleware.ts`,
`apps/frontend/src/app/(dashboard)/layout.tsx`,
`apps/frontend/src/app/(dashboard)/dashboard/admin/page.tsx`, SDK calls used
by every frontend page (grep).

**Absences confirmed:** no source defines review steps, criteria, target
times or rejection handling for staff (A1 §8 #8); no source defines
assignment, workload or what "in rotation" means; no source mentions an audit
trail, staff-action logging, account administration screens, invitation
management, AQ-feed or email-delivery monitoring, data exports, or small-count
suppression (only A6); no KPI has a definition, period or audience; D3's
KPIs are Priority 4 and not highlighted; no source describes demo data
management.

**Source-standing flags:** D1 proposals — C02 (labels), C15, C16, C17
(clause), C35, C73. Part A only — C19, C41, C46. D3 yellow — C37, C38; D3
Priority 4 not highlighted — C26, C56, C57, C59–C64; D3 loose note — C74.
D4 only — C76–C85. Prototype only — C86–C88. Part B is absent for the
moderation team (C06) and research team (C07). All other candidates are D2
Part C baseline (= D1).

**Counts:** §1 — 48 staff-work rows (ADM-W01–W48: 12 moderator, 12 operator,
7 editor, 10 administrator, 7 all-staff / unassigned). §2 — 88 source
candidates (ADM-C01–C88): 14 context and staffing, 12 staff pages and queues,
12 feedback follow-up, 8 difficulty and outreach, 9 administration, 3 content,
14 analytics and reporting, 3 monitoring, 13 D4 / prototype. Versus
decisions: 41 Consistent (with a DEC, CON or FR), 26 Superseded, 21 No
decision yet. §3 — 28 decision-implied candidates (ADM-D01–D28; D02, D03,
D06, D11, D15, D16 (read metric), D25, D26, D28 rest on **Inference**).
§4 — 17 existing-code rows and 8 gap summaries. §5 — 13 questions moved in
(12 register rows + 1 decision-log consequence). §6 — 59 open questions
(18 queues and routing, 11 administration, 7 content, 6 demo data, 3 audit,
8 analytics, 4 monitoring, 2 NFR flags). §7 — 18 inconsistencies.
