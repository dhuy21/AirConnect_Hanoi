# MAP — Requirement candidates: school map and school page (M2)

Working input for the requirements register (area `MAP`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.2
(*school map*, *participating school*, *visitor*, *general user*, *school
representative*, *moderator*, *operator*, *administrator*, *staff*, *solution
group*, *group status* with the values *implemented (verified)* / *not yet
implemented* / *not reported*, *submission*, *review state*, *verified*,
*completion score*, *difficulty report*, *school situation*, *school level*,
*ownership type*, *ward / commune*, *nearest station*, *monitoring station*,
*interim source*, *VN_AQI*, *US AQI*, *pollution level*, *success story*,
*help request*, *help offer*, *linked school*, *sample data*). "School page"
is the term of Vision & Scope §4.1 M2. Source terms such as "Trang 2",
"tài khoản School / Student", "BQL", "Ban Điều hành", "admin", "Đã" / "Chưa",
"bad / moyen / good / excellent", "quận/huyện" are quoted only where the
statement is about that source term.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §3); D2 Part A (`L0001–L0064`) is the earliest version; D2 Part B
(`L0065–L0273`) is intermediate; D3 is the baseline for data and its
yellow/red highlights mean important / priority; D4 is a superseded
cross-sector vision; the v0 prototype (linked at `D4:L0003`) and the two
embedded images (Mondial Relay screenshot at `D2:L0011`, prototype home at
`D4:L0002`) are UI references only.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*. Where no DEC applies but an
approved constraint does (`CON-003`, `CON-005`), the constraint is named in
the same pattern. "V&S" = Vision & Scope v1.2 (approved).

Agreed requirements of areas `ACC`, `SCH` and `SUB` are referenced by ID
(`FR-ACC-…`, `FR-SCH-…`, `FR-SUB-…`) and not restated. Overlaps with the
candidate files are marked "= ACC-Cnn / SCH-Cnn / SUB-Cnn".

For the Page 2 text in D1 (`D1:L0063–L0091`, `L0132–L0133`, `L0149–L0153`,
`L0178–L0183`), every cited D1 line is identical in content to its D2 Part C
counterpart (`D2:L0330–L0358`, `L0397–L0398`, `L0414–L0418`, `L0443–L0448`).
The only D1 yellow edits touching this area are the clause "đã được ban quản
lý phê duyệt" in `D1:L0031`, the role dashboard `D1:L0027` / `D1:L0029`, and
"dựa trên chỉ số AQI hiện tại" in `D1:L0044` (`A3` §3 rows 7, 9, 11, 13);
they are marked **D1 proposal**.

---

## 1. Candidates

### 1a. Map content and demonstrator

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C01 | The school-community page (Page 2) is the "heart" of the website, embodying "no school has to cope alone"; the map connecting schools is the heart, the feedback function (Page 4) the "brain"; the operations team runs both. | `D2:L0331` (baseline), `D1:L0064`, `D2:L0118` (B), `D2:L0383`, `D1:L0118`, `D1:L0193`; A1 `D1-062`, `D1-167` | Consistent with DEC-004 | Context. M2 is core (V&S §4.1). |
| MAP-C02 | Objective 2: share Hanoi schools' good practices, presented as a map, to strengthen connection and information sharing between schools. | `D2:L0292` (baseline), `D1:L0021`, `D2:L0083` (B); A1 `D1-020` | Consistent with DEC-004 | = BR-002. |
| MAP-C03 | The interactive facility map is one of the two most critical functions; if resources are limited, build the knowledge repository and the map first. | `D4:L0039`, `D4:L0023`; A5 §4 | Consistent with DEC-004 | **D4 only.** Supports `Must` for M2. |
| MAP-C04 | On opening Page 2, users see the schools registered with the Hanoi Department of Education and Training (Sở GD&ĐT), each shown as one point on the map; the earliest draft: "a map of Hanoi marking the schools registered with the Sở GD&ĐT". | `D2:L0343` (baseline), `D1:L0076`, `D2:L0129` (B), `D2:L0010` (A); A1 §8 #13; A2 §8 #15 | Superseded by DEC-006 | = SCH-C03. DEC-023: participating schools only (FR-SCH-009); demonstrator exception (FR-SCH-024). "One point per school" itself is not contradicted. |
| MAP-C05 | The map shows all participating facilities across Hanoi. | `D4:L0023–L0024`; A5 `D4-030` | Consistent with DEC-023 | **D4 only.** "Participating" matches the glossary; "facilities" superseded by DEC-001. = SCH-C06. |
| MAP-C06 | Page 2 shows each school's implementation status of the solutions; D1 adds "as approved by the management board". | `D2:L0298` (baseline), `D1:L0031`, `D2:L0089` (B); A3 §3 row 11, R14 | Consistent with DEC-008 | The approval clause is a **D1 proposal** restating the baseline rule (`D2:L0347`). = SCH-C63, SUB-C42. |
| MAP-C07 | Schools update their progress; after sending, staff are notified and must approve before the information is published; process "school submits dossier → admin reviews → published publicly on the map"; earliest draft: verified by phone call or site survey before publication. | `D2:L0347` (baseline), `D1:L0080`, `D2:L0133` (B), `D3:L0053–L0054`, `D2:L0022` (A) | Consistent with DEC-008 | = SUB-C26. Agreed as FR-SUB-024, FR-SUB-027; reviewer = moderator (DEC-015). Notification → `NOTIF`. |
| MAP-C08 | If a solution group has been implemented, this is shown on the map to visitors and general users. | `D2:L0443` (baseline), `D1:L0178`, `D2:L0219` (B); A1 `D1-155` | Consistent with DEC-008 | = SUB-C41. Only once verified. |
| MAP-C09 | The system lets users see the schools that have implemented a solution, or have not implemented it or not updated it. | `D2:L0349–L0351` (baseline), `D1:L0082–L0084`, `D2:L0135–L0137` (B) | Superseded by DEC-008 | = SUB-C38 (classified Superseded there; SCH-C64 had Consistent). The source lumps "not implemented" and "not updated" in one bullet; DEC-008 / DEC-030 keep *not yet implemented* and *not reported* apart. |
| MAP-C10 | Each school point carries items (1)–(6), each phrased "has or has not" (Đã hoặc chưa) done the measure. | `D2:L0013–L0019` (A); A2 `D2A-017`…`D2A-023` | Consistent with DEC-008 | **Part A only.** Binary; DEC-030 adds *not reported*. |
| MAP-C11 | Each school point also shows the school situation (*) next to items (1)–(6). | `D2:L0013`, `D2:L0020` (A); A2 `D2A-024` | Superseded by DEC-024 | **Part A only.** = SCH-C43. Already "Rejected" in SCH §2.7. |
| MAP-C12 | The school record must include coordinates (latitude, longitude) so the school can be shown on the map. | `D3:L0010–L0011`; A4 `D3-009` | Consistent with DEC-006 | = SCH-C15. Agreed: FR-SCH-001, FR-SCH-015. A school without valid coordinates cannot be placed (Q22). |
| MAP-C13 | The platform needs the Hanoi school list, each school's location on the map and, long term, the minimum information needed for display and connection. | `D2:L0474` (baseline), `D1:L0209`; A1 `D1-182` | Consistent with DEC-006 | = SCH-C10. "Minimum information for display" = FR-SCH-021 (public school information). |
| MAP-C14 | Moderation of school updates matters because the school map is a public display that affects the credibility and reputation of the website and of the participating schools. | `D2:L0460` (baseline), `D1:L0195`; A1 `D1-170` | Consistent with DEC-008 | = SCH-C40, SUB-C61. Rationale for "verified only" on the map. |
| MAP-C15 | The school map, the progress-update mechanism and the coordination role need institutional trust (sponsorship or endorsement by a reputable organisation). | `D2:L0507` (baseline), `D1:L0242`; A1 `D1-203` | Consistent with DEC-003 | = SCH-C29. Context. |
| MAP-C16 | Information from the schools themselves (progress, difficulties, lessons learned, real stories) is the "soul" of Pages 2 and 3; without incentives and trust, schools will not update. | `D2:L0475` (baseline), `D1:L0210` | No decision yet | = SUB-C33. Context for the sparse-map risk (DEC-006 Option B). |
| MAP-C17 | Pupils, parents and staff lack one place to see what other schools have done; the platform should become a place where schools find each other. | `D2:L0587`, `D2:L0598` (baseline), `D1:L0323`, `D1:L0334` | Consistent with DEC-004 | Context for BR-002. |
| MAP-C18 | The interactive map is one of the system components that must run reliably for a large number of users, given the aim of covering all Hanoi schools (infrastructure cost). | `D2:L0466` (baseline), `D1:L0201`; A1 `D1-175`; A3 §5 | No decision yet | Borderline → NFR. Long-term scale ≈ 2,954 schools (`A6` Item 6, medium confidence). |

### 1b. Map display: page structure, list, markers, clusters, legend, colours, technology

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C19 | On entering Page 2, users first see the proposed solution groups (the six groups), introduced as an initial hypothesis built on the UNDP / UNV research that may change after consultation and is easily edited on the website. | `D2:L0332–L0341` (baseline), `D1:L0065–L0074`, `D2:L0118–L0127` (B) | Consistent with DEC-007 | Page structure: (1) groups, (2) map, (3) "how to use". Groups shown = current list (FR-SUB-001, FR-SUB-002). Whether the intro text stays: Q23. |
| MAP-C20 | Page 2 has a section "Additional information: how to make use of this system?" (implemented / not implemented or not updated; read stories; request help). | `D2:L0348` (baseline), `D1:L0081`, `D2:L0134` (B) | No decision yet | Explanatory content on the map page (Q23). |
| MAP-C21 | Users have two main ways to interact with the map: click a school point, or use the filter. | `D2:L0344` (baseline), `D1:L0077`, `D2:L0130` (B); A1 `D1-067` | Consistent with DEC-004 | V&S §4.1 M2: "filters by group and status; school page". |
| MAP-C22 | Beside the map there is a filter "to show the list and the map like this" (followed by the screenshot). | `D2:L0011` (A); A2 `D2A-015` | No decision yet | **Part A only.** Implies a list of schools next to the map (Q05). |
| MAP-C23 | Reference layout: a results list panel and a map panel side by side; list entries correspond to map markers. | `D2:L0011` (A, image); A2 §7, `D2A-087` | No decision yet | **Embedded image only (Mondial Relay; layout reference).** = SCH-C76. Existing code shows a list inside the filter panel, hidden on small screens. |
| MAP-C24 | The list shows a result count (e.g. "181 Résultats"). | `D2:L0011` (A, image); A2 `D2A-088` | No decision yet | **Image only.** Existing code shows "N schools found". |
| MAP-C25 | List cards show a pin icon, the name, the address, a short descriptor line, an info (i) button for details, and a selection control. | `D2:L0011` (A, image); A2 `D2A-091` | No decision yet | **Image only.** = SCH-C76. Descriptor line could carry a status summary (A2 §7); price badges, QR line and amount are irrelevant (A2 §7). Q05. |
| MAP-C26 | The map clusters markers with counts at low zoom levels, shows individual pins at higher zoom, and has +/− zoom controls. | `D2:L0011` (A, image); A2 `D2A-089` | No decision yet | **Image only.** Not in any text. Q09. |
| MAP-C27 | No legend is visible in the reference layout. | `D2:L0011` (A, image); A2 §7 | No decision yet | **Image only.** Legend: Q10. |
| MAP-C28 | Map markers are colour-classified; classifying marker colours is listed as a purpose of the school situation data. | `D3:L0066`; A4 `D3-060`, §5, §8 | Conflicts with DEC-024 | = SCH-C54, SUB-C88. The school situation is staff-only (DEC-024, FR-SCH-019); colours derived from it would publish it indirectly. DEC-008 left marker colours "for later". Palette, thresholds and basis unstated (A4 §5). Q01. |
| MAP-C29 | Completion score (0–100 %) is computed (listed as a purpose of the school situation data). | `D3:L0065` (yellow = priority); A4 §5 | Consistent with DEC-033 | Formula now = share of verified groups, public (FR-SUB-016, "Display → MAP"). Where it is shown (marker, list, school page): Q02. |
| MAP-C30 | Colours for the home AQI: green = good air; yellow–orange = caution; red–purple = harmful, especially for children; D1 adds "based on the current AQI". | `D2:L0311–L0314` (baseline), `D1:L0044–L0047`; A3 §3 row 13 | No decision yet | Borderline → AQ / HOME. Relevant to MAP only as a colour vocabulary that marker colours must not collide with (Q01). "Based on current AQI" = **D1 proposal**. Bands per VN_AQI *to be specified* (glossary *pollution level*; DEC-009). |
| MAP-C31 | The reference map is drawn with Leaflet and OpenStreetMap tiles, with the attribution "Leaflet \| © OpenStreetMap" shown; the v0 prototype map also loads Leaflet 1.9.4. | `D2:L0011` (A, image); A2 `D2A-092`; `D4:L0003` (prototype); A5 §9 | Consistent with CON-005 | **Image / prototype only.** CON-005 presupposes "the OpenStreetMap map". Existing code: react-leaflet + OSM tiles with attribution. Tile provider and its usage terms: Q22. |
| MAP-C32 | Google Geocoding results may be cached only 30 days and must be shown on a Google map; Nominatim (OSM) allows only light, cached, one-off use with ODbL attribution; coordinates should come from official GIS data, school self-pinning with verification, or a one-off Nominatim run. | `D3:L0040`; A6 Item 12, §4 #8 | Consistent with CON-005 | = SCH-C22 (part). Agreed: FR-SCH-015 (no Google Geocoding). For MAP: OSM / ODbL attribution if OSM data or geocoding is used; place search on the map (MAP-C36) would also be geocoding (Q07). |
| MAP-C33 | To do: list the pros and cons of the map. | `D3:L0041` (yellow = priority); A4 `D3-040` | No decision yet | = SCH-C23. Meaning unclear: which map solution, or a map at all (A4). Q26. |

### 1c. Search and location

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C34 | Clicking a school point is especially suited to users who want to look up the exact situation of one specific school. | `D2:L0345` (baseline), `D1:L0078`, `D2:L0131` (B) | No decision yet | Implies finding a given school; no text source names a search box. Q07. |
| MAP-C35 | Reference layout has a location search (postal code, city, country) with a "Find" button. | `D2:L0011` (A, image); A2 `D2A-090` | No decision yet | **Image only.** Postal code / country are meaningless here; ward/commune or address search instead (`CON-003`). Q07. |
| MAP-C36 | Reference layout has a "Locate me" (Se localiser) geolocation button. | `D2:L0011` (A, image); A2 `D2A-090` | No decision yet | **Image only.** User location is personal data if stored or sent (`CON-001`): Q08. |
| MAP-C37 | Prototype map has a search box "Search schools or locations". | `D4:L0003` (prototype); A5 §9 `/map` | No decision yet | **Prototype only.** Existing code searches school names only. |
| MAP-C38 | Schools can request support from nearby (lân cận) schools that have successfully implemented any solution. | `D2:L0298` (baseline), `D1:L0031`, `D2:L0089` (B) | No decision yet | Borderline → HELP. Implies proximity ("schools near my school") on the map (Q08). |
| MAP-C39 | The full address is needed so users can read and grasp a school's location, since coordinates are not easy to read. | `D3:L0031`; A4 §2 | Consistent with DEC-026 | Address is public (FR-SCH-021); shown on list cards / school page. |

### 1d. Filters

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C40 | Beside the map is a checklist filter: users can choose to see only schools that have completed one or more solution groups, selecting several groups at once. | `D2:L0346` (baseline), `D1:L0079`, `D2:L0132` (B, "nhóm nội dung" without "một hoặc nhiều"); A3 §4 | Consistent with DEC-008 | = SUB-C40 (first half). V&S §4.1 M2: "filters by group and status". "Completed" undefined (A1 §8 #10) → *implemented (verified)*. Combination logic: Q03. |
| MAP-C41 | … at the progress level wanted, including several groups with several different progress levels at the same time. | `D2:L0346` (baseline), `D1:L0079`, `D2:L0132` (B) | Superseded by DEC-008 | = SUB-C40. Levels "bad … excellent" rejected; a filter by group status remains (Q04). Existing code filters by these four levels. |
| MAP-C42 | The filter is especially useful for schools that want to learn from suitable models; research groups and partners can also identify support needs with it. | `D2:L0346` (baseline), `D1:L0079`; A1 `D1-070` | No decision yet | Difficulty reports are staff-only (DEC-031, FR-SUB-020), so "support needs" can only be read publicly from *not yet implemented* statuses; staff analytics → `ADM`. |
| MAP-C43 | The earliest draft's filter is a checklist of "has / has not" (có hoặc không) for each item (1)–(6). | `D2:L0012` (A); A2 `D2A-016` | No decision yet | **Part A only.** With three status values (DEC-030), "has not" is ambiguous (Q04). |
| MAP-C44 | The map can be filtered by facility type and by implemented strategies. | `D4:L0026`; A5 `D4-033`, `D4-034` | Superseded by DEC-001 | **D4 only.** = SCH-C70, SUB-C93. "Implemented strategies" ≈ filter by group status (MAP-C40). AQ metrics: MAP-C74. |
| MAP-C45 | Replace "quận/huyện" with ward/commune (126) in the data model, forms, filters and per-district reporting. | `D3:L0033`, `D3:L0091`; A6 §4 P0 #3 | Consistent with CON-003 | Any area filter uses wards/communes (FR-SCH-004). Whether there is an area filter: Q03. |

Filters by *school level* or by *ownership type* appear in no text source;
ownership type appears only in the prototype (MAP-C84).

### 1e. School page (what clicking a school shows)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C46 | Clicking a school point shows the school's progress on each solution group on four levels: bad, moyen, good, excellent. | `D2:L0345` (baseline), `D1:L0078`, `D2:L0131` (B); A1 §8 #10–11 | Superseded by DEC-008 | = SUB-C39. Replaced by *group status* (FR-SUB-012). The "click a point → per-group view of one school" interaction itself stands (MAP-C21). |
| MAP-C47 | If a school has done well on an item, users can click to read its story, see the practical experience and learn a suitable way of doing it. | `D2:L0352–L0355` (baseline), `D1:L0085–L0088`, `D2:L0138–L0141` (B) | No decision yet | = SUB-C81. Borderline → HBK. Story source (approved note FR-SUB-015, success story, handbook) not stated (Q12). |
| MAP-C48 | For each item there is a function to click and follow (theo dõi) the story or achievement of any school that has implemented it (if any). | `D2:L0021` (A); A2 `D2A-025`, §8 #17 | No decision yet | **Part A only.** = SUB-C80. Borderline → HBK / NOTIF. Reading 1: from a group, list the schools that implemented it (Q13). Reading 2: "follow" = subscribe (Q12). |
| MAP-C49 | When a group is implemented, the school may add advice in the note field (optional). | `D2:L0443` (baseline), `D1:L0178`, `D2:L0219` (B) | Consistent with DEC-027 | = SUB-C28. Agreed: approved note and attachments of an *implemented* group are public (FR-SUB-015, DEC-034) → shown on the school page. |
| MAP-C50 | Once a school appears on the map as implemented, interested schools usually contact it themselves; the operations team may also interview it about lessons learned, success factors and advice, to be compiled into the handbook. | `D2:L0444–L0448` (baseline), `D1:L0179–L0183`, `D2:L0219` (B); A1 `D1-157` | No decision yet | = SUB-C36, SCH-C66. Borderline → HELP / HBK. Assumes a reachable contact on the school page (DEC-026, FR-SCH-021). |
| MAP-C51 | Sharing on the map is in practice "mandatory" for schools, but not every school can write a full analysis, and a school that did well should not receive many similar emails — hence the handbook. | `D2:L0358` (baseline), `D1:L0091`, `D2:L0144` (B); A1 §8 #12 | No decision yet | = SUB-C83. Borderline → HBK. Suggests the school page links to handbook content (Q12). |
| MAP-C52 | Success stories: schools share implementation experience with images and video; admin approves before publication; likes and comments. | `D3:L0101–L0106`; A4 §2 | No decision yet | Borderline → HBK. Whether a school page lists the school's stories: Q12. Glossary *success story*: location (handbook or school page) *to be specified*. |
| MAP-C53 | Minimum school information: official name, full address, coordinates, district, ownership type (public / private / international), phone (optional), email. | `D3:L0029–L0036`; A4 §2 | Consistent with DEC-026 | = SCH. The public subset is agreed as FR-SCH-021 (ward/commune instead of district, `CON-003`; school level added, DEC-005). School-page layout and order → Q11. |
| MAP-C54 | Prototype map has a "View School Profile" control. | `D4:L0003` (prototype); A5 §9 `/map` | Consistent with DEC-004 | **Prototype only.** V&S §4.1 M2 names a "school page". Popup, side panel or own page: Q11. |

### 1f. Visitors vs signed-in users

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C55 | The website can be used without signing in; for a school representative, signing in helps to update information and get more suitable support. | `D2:L0303` (baseline), `D1:L0035–L0036`, `D2:L0092` (B) | Consistent with DEC-013 | = ACC-C02. Agreed: FR-ACC-001 (visitors use the map). |
| MAP-C56 | The solution groups in "New Submission" are the same groups shown on the map to general users and to visitors. | `D2:L0418` (baseline), `D1:L0153`, `D2:L0197` (B) | Consistent with DEC-007 | = SUB-C03. Implies visitors and general users see the same group statuses. |
| MAP-C57 | For a signed-in general user, Page 2 is almost identical; the difference is that a user who sees a school that has implemented an interesting solution can request the representative's email, explaining the reason in a note; the representative may accept or refuse; if there is no contact after some time, the user may ask the operations team via Page 4, which can only help send the request. | `D2:L0397–L0398` (baseline), `D1:L0132–L0133`, `D2:L0181` (B); A1 `D1-120` | Consistent with DEC-013 | Borderline → HELP. Agreed: help requests need sign-in (FR-ACC-002). Mechanism (email reveal vs relayed request) → HELP (DEC-026 consequence). Entry point on the school page: Q14. |
| MAP-C58 | Only a user signed in with a "Student" account can ask to see the email of the person in charge, and only of a "School" account, never of another "Student" account. | `D2:L0357` (baseline), `D1:L0090`, `D2:L0143` (B) | Consistent with DEC-013 | Borderline → HELP. Account types replaced by roles (DEC-010): any signed-in person; only school contacts (FR-ACC-011). |
| MAP-C59 | A user with an account can request support from that school by clicking the published email address of the person in charge of air pollution at the school; email encryption against spam could come later. | `D2:L0356` (baseline), `D1:L0089`, `D2:L0142` (B); A1 §8 #6 | Superseded by DEC-026 | Borderline → HELP / NFR. The public school page shows only the school's own general contacts, never a named person's (FR-SCH-022). Anti-spam → NFR. |
| MAP-C60 | After signing in, users are redirected to a dashboard specific to their role. | `D1:L0027`; A3 §3 row 7 | No decision yet | **D1 proposal.** Borderline → DASH / HOME. Affects how a representative reaches "New Submission" (Q16). |

### 1g. Entry points: submission, help, stories, home

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C61 | After signing in, the school clicks "New Submission" on Page 2 (the map module) to update its progress. | `D2:L0414` (baseline), `D1:L0149`, `D2:L0193` (B); A1 `D1-139` | No decision yet | = SUB-C20 (actor consistent with DEC-010). Location map module vs dashboard was sent to MAP / DASH (SUB §3.8). Q16. |
| MAP-C62 | The school-level access has only two functions on two pages: self-update progress on Page 2; track approval of updates on Page 1 (dashboard). | `D2:L0407–L0409` (baseline), `D1:L0142–L0144`, `D2:L0186–L0188` (B) | Superseded by DEC-022 | = SUB-C30, ACC-C23. DEC-022 adds proposed school-record changes. Retains: update entry on the map module (Q16). |
| MAP-C63 | The school dashboard lets the school track, update and propose the status of its measures and results. | `D1:L0029`; A3 §3 row 9, R4 | No decision yet | **D1 proposal.** = SUB-C31 ("linked students" part rejected, DEC-011). Conflicts with MAP-C61 / C62 on where updating happens (A3 R4). Q16. |
| MAP-C64 | For an item with status "Đã", the school can press a button to offer help on that item only to schools whose status is "Chưa". | `D2:L0026` (A); A2 W3 | No decision yet | **Part A only.** Borderline → HELP (*help offer*). Would appear on the map / school page? Q14. |
| MAP-C65 | Help offers: a school that meets a criterion (approved) offers help to others; system connects School A (needs help) ↔ School B (offers); help via a form rather than messaging, to avoid spam; "help offer bo[x]: school leaves an email to help". | `D3:L0087–L0090`, `D3:L0135`; A4 §8 | No decision yet | Borderline → HELP. Yellow = priority (L0087–L0090). |
| MAP-C66 | Home "key news": shortcuts to Page 2 showing schools that have just (vừa) successfully implemented a new solution; clicking opens Page 2. | `D2:L0324–L0326` (baseline), `D1:L0057–L0059`, `D2:L0112–L0113` (B, "đã" instead of "vừa"); A1 `D1-057` | No decision yet | = SUB-C92. Borderline → HOME. "Just implemented" = recently verified group (FR-SUB-017 date). Landing on the school page or the map: Q24. |
| MAP-C67 | Earliest home: a résumé of new policies being applied by schools, leading to Page 2. | `D2:L0007` (A); A2 §3 | No decision yet | **Part A only.** Borderline → HOME. |
| MAP-C68 | Prototype home: nav item "Map" and a "Key Features" card "Interactive Map — View Map". | `D4:L0002` (image), `D4:L0003` (prototype); A5 §8, §9 | No decision yet | **Image / prototype only.** Borderline → HOME. |
| MAP-C69 | Reference layout has a floating "Need help?" chat button. | `D2:L0011` (A, image); A2 `D2A-093` | No decision yet | **Image only.** Site support, not *help request* between schools. Borderline → NFR / FBK. |

### 1h. Ordering and ranking

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C70 | Updating on the website is not meant to assess or rank schools, but to understand their actual situation in order to plan support for one or several schools. | `D2:L0425` (baseline), `D1:L0160`, `D2:L0204` (B) | Consistent with DEC-008 | Basis of V&S §7 risk 6 mitigation: "schools are not listed in score order" (DEC-033). No source states any list order (Q06). |
| MAP-C71 | Admin dashboard shows "Top active schools". | `D3:L0130`; A4 §2 | No decision yet | Borderline → ADM. Staff-only ranking by activity; must not reach the public map (risk 6). |
| MAP-C72 | Automated impact reports with cross-facility benchmarking; the prototype shows "Top 15 %" and "Top Performer" badges. | `D4:L0038`; `D4:L0003` (prototype); A5 §9 | Superseded by DEC-004 | **D4 / prototype only.** AI insights are M8, `Won't` (DEC-004); public rank badges also contradict DEC-008. |

### 1i. Air quality on the map (borderline → AQ)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C73 | The map has a real-time air-quality data overlay with facility-specific insights. | `D4:L0025`; A5 `D4-031`, `D4-032` | No decision yet | **D4 only.** Borderline → AQ. "Real-time" → hourly (DEC-009); "facility-specific" AQ would contradict "never measured at a school" (DEC-009). Whether any AQ layer exists: Q17. |
| MAP-C74 | The map can be filtered by air-quality metrics. | `D4:L0026`; A5 `D4-035` | No decision yet | **D4 only.** Borderline → AQ. Filtering schools by AQ suggests a per-school value (DEC-009 risk). Q17. |
| MAP-C75 | Reference page: the IQAir air-quality map, centred on Hanoi. | `D4:L0094–L0095`; A5 `D4-094`, §11 #20 | No decision yet | **D4 only.** Borderline → AQ. Role unclear (design reference, data source or competitor). |
| MAP-C76 | The earliest home includes an "Actif carte": an interactive map of the current air-pollution situation in Hanoi. | `D2:L0005` (A); A2 `D2A-007` | No decision yet | **Part A only.** Borderline → AQ / HOME. A separate AQ map, or an AQ layer of the school map? Q17. |
| MAP-C77 | Prototype map: "Explore schools and air quality data across Hanoi"; banner "Current average AQI in Hanoi is 142 (Unhealthy for Sensitive Groups). Data updated every hour from monitoring stations"; a "Map Layers" control. | `D4:L0003` (prototype); A5 §9 `/map` | No decision yet | **Prototype only.** Borderline → AQ. Hourly matches DEC-009; the value shows no source or index (SC-3); "average" over stations not addressed by DEC-009. |
| MAP-C78 | Personalising at school level or for the area around a school needs more data; this is the basis of the home and the personal dashboard. | `D2:L0473` (baseline), `D1:L0208` | Consistent with DEC-009 | Borderline → AQ / DASH. |
| MAP-C79 | Per-school AQI is not feasible with 2–5 reference stations; show "nearest station X km away (type: reference / sensor / community)" or a ward-level value with an uncertainty badge; never present an interpolated value as a school measurement. | `D1:L0135`, `D1:L0208`; A6 Item 5, §4 #6 | Consistent with DEC-009 | Borderline → AQ. Whether the school page shows the nearest station: Q18. |

### 1j. Superseded and UI-reference items (prototype, image, D4)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-C80 | The prototype map shows five mock schools with real names (e.g. Chu Van An High School, Hanoi Amsterdam High School) with coordinates, district, a per-school AQI and best practices. | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-025 | **Prototype only.** = SCH-C74. DEC-025 forbids fictitious progress on real schools; per-school AQI rejected (DEC-009). |
| MAP-C81 | Prototype map gives each school its own AQI value. | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-009 | **Prototype only.** Nearest station instead (glossary). |
| MAP-C82 | Prototype AQI colour scale: ≤ 50 green, ≤ 100 yellow, ≤ 150 orange, ≤ 200 red, > 200 purple. | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-009 | **Prototype only.** US AQI bands; VN_AQI bands *to be specified* (CON-002). Borderline → AQ. |
| MAP-C83 | Prototype map filter "District" (Ba Dinh, Hoan Kiem, Dong Da, Cau Giay, Tay Ho, all). | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by CON-003 | **Prototype only.** Existing code shows a district in the popup. |
| MAP-C84 | Prototype map filter "School Type": Public / Private / International. | `D4:L0003` (prototype); A5 §9 `/map` | No decision yet | **Prototype only.** Values = *ownership type* (DEC-005, FR-SCH-003); whether it is a filter: Q03. |
| MAP-C85 | Prototype map filter "Best Practices" (Air Filtration, Green Barriers, Monitoring, Community Engagement…). | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-007 | **Prototype only.** = SUB-C97. Not the six solution groups. |
| MAP-C86 | The platform offers user-friendly web and mobile interfaces. | `D4:L0060`; A5 `D4-063`, §11 #11 | No decision yet | **D4 only.** Borderline → NFR. Responsive web vs native app unclear (A5). Only source for mobile behaviour (Q19). |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| MAP-D01 | The map shows only participating schools; a deactivated school disappears; in the demonstrator, real schools appear without a representative. | Sources: all registered schools (MAP-C04). | Implied by DEC-023 (not in sources) | Already agreed: FR-SCH-009, FR-SCH-011, FR-SCH-024. Not restated as MAP rows. |
| MAP-D02 | On the map, the school page and in filters, each solution group shows exactly one of *implemented (verified)*, *not yet implemented*, *not reported*; no level, grade, stars or "bad … excellent" anywhere (markers, legend, filters). | Contradicts `D1:L0078`, `D1:L0079` (MAP-C41, C46). | Implied by DEC-008 (not in sources) | Display of FR-SUB-012 / FR-SUB-013. Existing code uses the four levels. |
| MAP-D03 | *Not reported* is displayed and filterable separately from *not yet implemented*. | Sources merge them (MAP-C09, C43). | Implied by DEC-030 (not in sources) | — |
| MAP-D04 | The groups shown are the current, administrator-editable list; a retired group is not shown; groups added later show *not reported* until a submission is approved. | Sources: six fixed groups. | Implied by DEC-007 (not in sources) | FR-SUB-001, FR-SUB-002. Display order of groups: Q11. |
| MAP-D05 | Each school's completion score is shown publicly (at least on the school page). | `D3:L0065` (no visibility rule). | Implied by DEC-033 (not in sources) | FR-SUB-016 "Display → MAP". Placement and format: Q02. |
| MAP-D06 | The completion score is presented as a plain share of verified groups (e.g. "3 of 6 groups verified"), never as a grade, medal, rank or quality colour scale. | None. | Implied by DEC-033 (not in sources) | Glossary: "Not a grade or a ranking"; DEC-008 "no grades". |
| MAP-D07 | Schools are never listed, sorted or highlighted in completion-score order in public views (list, search results, home highlights); there is no public "top schools" view. | None (V&S §7 risk 6 mitigation). | Implied by DEC-033 (not in sources) | Default list order: Q06. Contrast MAP-C71, C72. |
| MAP-D08 | Filters by solution group and group status are offered. | Sources filter by progress level (MAP-C41). | Implied by DEC-008 (not in sources) | V&S §4.1 M2. Exact dimensions and logic: Q03, Q04. |
| MAP-D09 | Only verified information appears on the map and the school page; *pending*, *changes requested* and *rejected* items are never shown; while a new submission is not approved, the last verified status stays. | `D2:L0347` states publication after approval only. | Implied by DEC-029 (not in sources) | FR-SUB-014, FR-SUB-027. |
| MAP-D10 | The school page shows the public school information (name, address, ward/commune, school level, ownership type, location; general email and phone when available) and no representative's name or personal contact. | Sources: "published email of the person in charge" (MAP-C59). | Implied by DEC-026 (not in sources) | FR-SCH-021, FR-SCH-022, FR-ACC-011. |
| MAP-D11 | For each group, the school page shows the date of its last approved update. | `D1:L0059` "recently implemented" only. | Implied by DEC-029 (not in sources) | Agreed as FR-SUB-017 (New, confirmed). |
| MAP-D12 | For an *implemented (verified)* group, the school page shows the approved note and attachments; it never shows notes of *not yet implemented* groups, difficulty reports, the school situation or moderators' internal notes. | None. | Implied by DEC-034 (not in sources) | FR-SUB-015, FR-SUB-020, FR-SUB-031, FR-SCH-019; DEC-024, DEC-031, DEC-032. |
| MAP-D13 | Wording of "verified" on the map, legend and school page never suggests certification by an authority. | None. | Implied by DEC-003 (not in sources) | FR-SUB-033; `CON-004`. |
| MAP-D14 | No air-quality value on the map or the school page is presented as measured at a school; any value shown is for the nearest station, with distance, source, index and time of measurement. | Contradicts `D4:L0025`, prototype (MAP-C73, C81). | Implied by DEC-009 (not in sources) | SC-3. Whether AQ appears at all: Q17, Q18. |
| MAP-D15 | The map, search, filters and school pages work fully without an account; actions needing an account (help request) are only available after sign-in. | `D1:L0036`, `D1:L0090`. | Implied by DEC-013 (not in sources) | FR-ACC-001, FR-ACC-002. Visitors' view of the help entry: Q14. |
| MAP-D16 | In the demonstrator every real school shows *not reported* for every group (completion score 0 %); data created during a live demonstration is labelled as sample on the map and school page and disappears afterwards. | None. | Implied by DEC-025 (not in sources) | FR-SCH-023, FR-SCH-025, FR-SCH-026, FR-SUB-034. Presentation of "0 %": Q02, Q20. |
| MAP-D17 | Locations on list cards, the school page and any area filter use the ward/commune; no district is shown. | Sources: district (`D3:L0033`, prototype). | Implied by CON-003 (not in sources) | FR-SCH-004. Existing code shows `district`. |
| MAP-D18 | The map interface is in English; school and ward/commune names keep their Vietnamese form. | None. | Implied by DEC-012 (not in sources) | FR-SCH-005. Consequence for search: Q07. |
| MAP-D19 | The "New Submission" entry (wherever it lives) is available only to the representative of that school and acts only for their own school. | Sources: "School account" (MAP-C61). | Implied by DEC-016 (not in sources) | FR-ACC-027, FR-SUB-004; DEC-017. Location: Q16. |

---

## 3. Open questions / gaps

| Q | Question | Refs |
|---|---|---|
| Q01 | **Marker colours.** What do they encode: nothing (one colour for every participating school); a count or share of verified groups; "at least one verified group"; the status of one group selected in the filter? The only source (`D3:L0066`) derives colours from the school situation, which is staff-only (DEC-024). Colours graded by score would read as a public grade (DEC-008, risk 6). Must the palette avoid the green → purple pollution-level colours (`D1:L0044–L0047`) so school markers are not confused with air quality? | `D3:L0066`; A4 §5; DEC-008, DEC-024, DEC-033; MAP-C28, C30 |
| Q02 | **Completion score display.** Shown on the school page only, or also in the marker popup, the list card or the marker itself? Format: "3 of 6 groups verified", a percentage, or both? A school with every group *not reported* and one with every group *not yet implemented* both score 0 %: show "0 %" or "no verified group yet"? In the demonstrator every real school is 0 % (DEC-025): show the score at all? | FR-SUB-016; DEC-033, DEC-025; `D3:L0065`; MAP-D05, D06, D16 |
| Q03 | **Filter dimensions and logic.** Beyond solution group × group status (V&S §4.1): filter by school level (no source), ownership type (prototype only), ward/commune (prototype district, `CON-003`), "has at least one verified group", completion score (risk 6)? Combination: several groups = AND (school meets all) or OR? Several statuses within one group = OR? | `D1:L0079`; `D4:L0026`; A5 §9; A6 §4 P0 #3; MAP-C40, C44, C45, C84 |
| Q04 | **Status values offered in the filter.** All three (*implemented (verified)*, *not yet implemented*, *not reported*) or only *implemented (verified)* (purpose: learn from models, `D1:L0079`)? Is a public filter "not yet implemented" acceptable, given that "support needs" are staff-only (DEC-031)? | `D1:L0079`, `D2:L0012` (A); DEC-030, DEC-031; MAP-C41–C43 |
| Q05 | **List next to the map.** Is there a list of schools (Part A + image)? Content of a card: name, address, ward/commune, level, ownership type, a status summary, the score? Result count? Does selecting a card highlight the marker and vice versa? Does the list show only schools in the visible map area or all filtered schools? | `D2:L0011` (A, image); A2 §7; MAP-C22–C25 |
| Q06 | **Order of the list and of search results.** Alphabetical, by ward/commune, by distance from a searched place or "my location", by date of last verified update? Not by score (risk 6, MAP-D07). Is "most recently verified" also too close to a ranking? | V&S §7 risk 6; `D1:L0160`; MAP-C70, D07 |
| Q07 | **Search scope.** By school name only (existing code), also by address and ward/commune, or by any place (requires a geocoding service for the user's query; which one, given `CON-005` and Nominatim's usage limits)? Insensitive to Vietnamese diacritics (English interface, Vietnamese names, DEC-012)? Does search include schools outside the current filter? | `D1:L0078`; `D2:L0011` (image); prototype; A6 Item 12; DEC-012; MAP-C34–C37, D18 |
| Q08 | **"Locate me" and proximity.** Include a "locate me" button (image only)? The user's position is used in the browser only and never stored or sent (`CON-001`)? Show "schools near me" / distance, to support "nearby schools" (`D1:L0031`)? | `D2:L0011` (image); `D2:L0298`; MAP-C36, C38 |
| Q09 | **Clustering.** Needed in the demonstrator (how many real schools are loaded?) and for the long-term ~2,954 schools? What does a cluster show (count only)? | `D2:L0011` (image); A6 Item 6; DEC-025; MAP-C26 |
| Q10 | **Legend.** Is there a legend explaining markers, the three group statuses, the score and what "verified" means (FR-SUB-033)? Where (always visible, collapsible)? | A2 §7 (no legend in image); MAP-C27, D13 |
| Q11 | **School page form and contents.** Marker popup, side panel, or its own shareable page (URL)? Content and order: public school information (FR-SCH-021); completion score (FR-SUB-016); per group, status and date of last approved update (FR-SUB-012, FR-SUB-017); approved notes and attachments (FR-SUB-015); links to stories / handbook; help-request entry; nearest station? Group order = administrator's list order? Does a *not yet implemented* group show anything beyond its status? | V&S §4.1 M2; FR-SCH-021 note "School page layout → MAP"; MAP-C46–C54 |
| Q12 | **Stories and handbook from the school page.** Which content is linked: the school's success stories (`D3:L0101–L0106`), handbook articles about the group, articles compiled from interviews (`D1:L0183`)? Does "theo dõi" (`D2:L0021`) mean read or subscribe (→ NOTIF)? | `D1:L0085–L0088`, `D2:L0021` (A), `D1:L0091`; A2 §8 #17; glossary *success story*; MAP-C47, C48, C51, C52 |
| Q13 | **From a solution group to schools.** In the groups block of the page (MAP-C19), can a user click a group to list the schools that have it *implemented (verified)* (one reading of `D2:L0021`), i.e. a shortcut to the filter? | `D2:L0021` (A); MAP-C19, C48 |
| Q14 | **Help-request entry on the school page.** Shown to visitors with a "sign in to ask for help" prompt, or hidden? Only on *implemented (verified)* groups (`D1:L0133`), per group or per school? Only for schools with a representative — in the demonstrator real schools have none (DEC-025), so help requests are possible only during a live demonstration? Is a school's *help offer* (`D2:L0026`, `D3:L0087`) shown on its page? Mechanism → HELP. | `D1:L0089–L0090`, `D1:L0133`; FR-ACC-002; DEC-025, DEC-026; MAP-C57–C59, C64, C65 |
| Q15 | **What signed-in users see in addition.** Sources: "almost identical" plus contact request (`D1:L0133`). Also: own linked school highlighted; "link this school" from its school page (DEC-020, FR-ACC-010)? A representative sees their own school's pending items or a shortcut to submit? Staff see anything extra on the public map (e.g. schools with pending reviews)? | `D1:L0132–L0133`; DEC-020; FR-ACC-010, FR-SUB-009; MAP-C57 |
| Q16 | **Where "New Submission" lives.** On the map module (baseline `D2:L0414`), on the representative's dashboard (D1 proposal `L0027`, `L0029`), on their own school page, or several? Where are proposed school-record changes and the school-situation form entered (DEC-022, DEC-024)? Pin-setting for location (FR-SCH-015) on the map? | `D2:L0407–L0414`; `D1:L0027`, `D1:L0029`; A3 R4; SUB §3.8; MAP-C60–C63, D19 |
| Q17 | **Air quality on the map.** Any AQ layer at all (D4 overlay, Part A "Actif carte", prototype), or AQ only on home and dashboard? If yes: monitoring stations as their own markers with the latest hourly value, labelled with source and index (DEC-009, SC-3), interim-source attribution (AQICN terms, `CON-002`); colours per VN_AQI pollution level; can schools be filtered by AQ (`D4:L0026`) without implying a per-school value? | `D4:L0025–L0026`, `D4:L0095`, `D2:L0005` (A); A4 §8 ("is AQ shown on the map?"); A6 Item 5; DEC-009; MAP-C73–C77 |
| Q18 | **Nearest station on the school page.** Show the nearest monitoring station with distance, type and latest hourly value on each school page, or only on the personal dashboard? | DEC-009; glossary *nearest station*; FR-SCH-015 note; A6 Item 5; MAP-C79 |
| Q19 | **Mobile behaviour.** Responsive web only (D4 "web and mobile interfaces")? On small screens, how are the map, the list and the filters arranged (existing code hides the list and filters below the `md` breakpoint)? Native app out of scope? → NFR. | `D4:L0060`; A5 §11 #11; MAP-C86 |
| Q20 | **Coverage notice and demonstrator labelling.** Because only participating schools appear (DEC-023) and the platform is not official (DEC-003), should the map say it is not a complete list of Hanoi schools? In the demonstrator, should real schools without a representative be marked (e.g. "information from public sources; not yet reporting") so that "not reported" is not read as a judgement (`CON-004`)? | DEC-003, DEC-023, DEC-025; FR-SCH-027; MAP-C04, D16 |
| Q21 | **Which real schools in the demonstrator, and how many?** All three levels and several wards/communes, enough to show filters and clustering? | DEC-025; FR-SCH-023, FR-SCH-027 |
| Q22 | **Base map and initial view.** Initial centre and zoom (Hanoi's 126 wards/communes include rural communes far from the centre); tile provider and its usage terms (the existing code calls the public OSM tile server directly; its usage policy is not covered by A6); behaviour for a school without valid coordinates. → NFR. | `CON-005`; A2 `D2A-092`; MAP-C12, C31 |
| Q23 | **Page structure of the map module.** Keep the source structure — (1) solution groups with their intro, (2) map, (3) "how to use this system" — or map first with a short explanation of statuses and score? | `D1:L0065–L0081`; MAP-C19, C20 |
| Q24 | **Home highlights → map.** Which event qualifies as "just implemented a new solution" (a group newly *implemented (verified)*, by FR-SUB-017 date)? How many, for how long? Does a click open that school's page or the map? → HOME. | `D1:L0059`, `D2:L0326`; MAP-C66, D07 |
| Q25 | **Sharing and deep links.** Can a school page, or a filtered map view, be shared by URL or to social networks (sharing exists in the sources only for Pages 3 and 4, `D1:L0061`, `D1:L0098`)? | Not in sources for Page 2 |
| Q26 | **"Pros and cons of the map" (`D3:L0041`).** Is this closed by `CON-005` (OpenStreetMap map) and the existing Leaflet implementation, or does the owner expect a comparison of map providers / of map vs list? | `D3:L0041`; A4 `D3-040`; MAP-C33 |
| Q27 | **Accessibility of statuses.** Group statuses and any marker colours conveyed by text or icon as well as colour? Keyboard access to the list as an alternative to the map? → NFR. | Not in sources |
| Q28 | **Performance and loading.** Expected number of schools and markers, and acceptable load time on mobile networks. → NFR. | `D1:L0201`; A6 Item 6; MAP-C18 |
| Q29 | **Site help widget.** The reference layout has a "Need help?" chat; is any site-wide help or contact needed (not school-to-school help)? → NFR / FBK. | `D2:L0011` (image); MAP-C69 |

---

## 4. Coverage note

**Read in full:** `decision-log.md` (ISS-001…014, DEC-001…034),
`glossary.md` v1.2, `vision-and-scope.md` v1.2, `requirements-register.md`
(areas ACC, SCH, SUB, incl. "Questions moved to other areas" — MAP items:
marker colours, date of last verified update, school page layout, display of
group status and completion score, where the representative submits),
`sources/README.md`; MAP-relevant rows of `ACC_candidates.md`,
`SCH_candidates.md`, `SUB_candidates.md` (format from SUB / SCH).

**Extractions:** `D1_proposal_latest.txt` L0001–L0197 and L0199–L0334
(MAP-relevant lines checked, incl. L0201, L0208–L0210, L0242, L0321–L0334);
`D2_proposal_drafts.txt` Part A L0001–L0030 and L0057–L0064, Part B
L0086–L0145, L0181–L0204, Part C L0294–L0358, L0390–L0420, L0425,
L0443–L0444, L0460, L0466, L0473–L0475, L0507, L0587, L0598;
`D3_data_web.txt` L0001–L0135; `D4_ai_platform.txt` L0001–L0101.

**Analysis reports, sections read:** A1 §2 map rows, §3.3 Page 2, §8
inconsistencies 1–27; A2 §3 pages, §7 image analysis (full), §8; A3 §3 D1
edits table, §4 Home and Page 2 diffs, §7 R4 / R14, §8; A4 §1 highlights,
§2 rows `D3-009`, `D3-040`, `D3-050`, `D3-060`, §3 integrations, §4 derived
attributes and status machines, §5 computations, §8 ambiguities and gaps;
A5 §4, §8 image, §9 prototype (all routes incl. `/map`), §11; A6 Items 5, 6,
12, §4 implications.

**Search terms (grep over the extractions):** bản đồ, map, Trang 2, lọc,
filter, tìm kiếm, search, tra cứu, lân cận, khu vực, vị trí, tọa độ, marker,
màu, chú giải, legend, cluster, zoom, Leaflet, OpenStreetMap, mobile, di
động, responsive, xếp hạng, sắp xếp, điểm hoàn thiện, completion, quận,
phường, cấp học, tiểu học, THCS, THPT, chia sẻ.

**Absences confirmed by search:** no text source mentions a search box on
the school map (only the image and the prototype), sorting or ordering of
schools, a legend, clustering, zoom (except the IQAir URL), Leaflet or
OpenStreetMap (only the image, the prototype and A6), a school-level filter
(no occurrence of cấp học / tiểu học / THCS / THPT), an ownership-type or
ward filter (prototype only), showing the completion score on the map,
responsive or mobile behaviour (only `D4:L0060`), or sharing a school page.
Marker colours occur once (`D3:L0066`). No source states whether air quality
is shown on the school map (D4 and the prototype aside; A4 §8 records the
same gap).

**Source-standing flags:** Part A only — MAP-C10, C11, C22, C43, C48, C64,
C67, C76; D1 yellow proposals — MAP-C06 (clause), C30 (clause), C60, C63;
D4 only — MAP-C03, C05, C44, C73–C75, C86; prototype only — MAP-C37, C54,
C68, C72, C77, C80–C85; embedded image only — MAP-C23–C27, C31 (with
prototype), C35, C36, C69.

**Existing code (context only, not a source):**
`apps/frontend/src/components/pages/MapPage.tsx` and
`components/map/SchoolMap.tsx`. Divergences from decisions: filters on five
groups `score_1…score_5` with levels bad / moyen / good / excellent derived
from numeric scores (rejected by DEC-008; six groups and admin-editable list
per DEC-007; three status values per DEC-030); search by school name only;
the filter panel and list are hidden on small screens (`hidden md:block`);
no clustering, legend, marker colours, school page or completion score;
popup shows name, address and `district` (ward/commune per CON-003); no
"New Submission" entry; no visitor / signed-in difference; OSM tiles from
the public tile server with "© OpenStreetMap contributors" attribution
(consistent with CON-005; tile usage terms open, Q22). Read only to write
this note.

**Not repeated here (covered by agreed rows):** participating schools and
demonstrator exception (FR-SCH-009, FR-SCH-011, FR-SCH-023…026), public
school information and contacts (FR-SCH-021, FR-SCH-022), location setting
and no Google Geocoding (FR-SCH-015), group status, score, dates, notes and
attachments (FR-SUB-012…017), verified wording (FR-SUB-033), visitor and
signed-in access (FR-ACC-001, FR-ACC-002), personal data never shown
(FR-ACC-011).

**Counts:** Section 1 — 86 candidates (18 map content, 15 display, 6
search and location, 6 filters, 9 school page, 6 visitor vs signed-in, 9
entry points, 3 ordering / ranking, 7 air quality, 7 superseded /
UI-reference). Of these: 31 Consistent (28 with a DEC, 1 with CON-003,
2 with CON-005), 14 Superseded (13 by DEC, 1 by CON-003), 1 Conflicts
(DEC-024), 40 No decision yet. Section 2 — 19 decision-implied candidates. Section 3 —
29 open questions.
