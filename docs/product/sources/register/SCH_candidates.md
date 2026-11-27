# SCH — Requirement candidates: school records

Working input for the requirements register (area `SCH`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.0
(*school*, *school level*, *ownership type*, *participating school*,
*official school list*, *ward / commune*, *school situation*, *aggregate
figure*, *completion score*, *school representative*, *administrator*,
*moderator*, *sample data*). Source terms such as "School account", "hồ sơ",
"hiện trạng", "Quận/huyện", "BQL" are quoted only where the statement is about
that source term.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §3); D2 Parts A (`L0001–L0064`) and B (`L0065–L0273`) are earlier
versions; D3 is the baseline for data and its yellow/red highlights mean
important / priority; D4 is a superseded cross-sector vision; the v0 prototype
(linked at `D4:L0003`) is UI reference only.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*. Where no DEC applies but an
approved constraint of Vision & Scope does (`CON-003`, `CON-004`, `CON-005`),
the constraint is named in the same pattern (e.g. *Superseded by CON-003*).

For the school data in D1, every cited D1 line is identical to D2 Part C
(baseline) except `D1:L0007` ("học sinh" added), `D1:L0028`, `D1:L0029` and
the clause "đã được ban quản lý phê duyệt" in `D1:L0031` (yellow edits,
`A3` §3 rows 1, 8, 9, 11). No D1 yellow edit adds a school attribute.

---

## 1. Candidates

### 1a. Which schools are on the platform

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C01 | The platform covers schools in the city of Hanoi (pilot scope). | `D2:L0279` (baseline), `D1:L0006`, `D2:L0070` (B) | Consistent with DEC-001 | — |
| SCH-C02 | The beneficiaries are children, schools, parents and the urban education community; D1 adds "pupils" (học sinh). | `D2:L0280` (baseline), `D1:L0007`; A3 §3 row 1 | Consistent with DEC-005 | "Pupils" is a **D1 yellow-edit proposal** (editorial). "Children" would include preschool children; DEC-005 covers primary → upper-secondary only (preschools `Deferred`). |
| SCH-C03 | On opening the school map, users see the schools registered with the Hanoi Department of Education and Training (Sở GD&ĐT), each shown as one point on the map. | `D2:L0343` (baseline), `D1:L0076`, `D2:L0129` (B), `D2:L0010` (A); A1 `D1-066`; A2 `D2A-013`, `D2A-014`; A6 6a | Superseded by DEC-006 | DEC-006: the map shows *participating schools*; all registered schools becomes a later milestone after the official list is imported. Ambiguity "pre-loaded official list vs schools registered on the platform": A1 §8 #13, A2 §8 #15. Borderline → MAP. |
| SCH-C04 | The project's vision is to reach all schools in Hanoi (server and infrastructure costs must allow it). | `D2:L0466` (baseline), `D1:L0201` | Consistent with DEC-006 | Long-term target only; sizing → NFR. |
| SCH-C05 | Educational facilities include primary schools, secondary schools, high schools, universities and vocational institutions. | `D4:L0005`; A5 `D4-011` | Superseded by DEC-005 | **D4 only.** Universities and vocational schools are out of scope (DEC-005). |
| SCH-C06 | The map shows all participating facilities across Hanoi. | `D4:L0023–L0024`; A5 `D4-030` | Consistent with DEC-006 | **D4 only.** "Participating" matches the glossary term; "facilities" superseded by DEC-001. |
| SCH-C07 | The team cannot work officially with the Sở GD&ĐT and cannot access the official school list or internal management data. | `D2:L0504–L0505` (baseline), `D1:L0239–L0240`, `D2:L0243–L0244` (B); A1 `D1-201`; A6 Item 6 | Consistent with DEC-006 | Rationale of DEC-006 and `CON-005`. A6: an official list with codes and GIS coordinates exists but is not public; request through the partner. |
| SCH-C08 | The team cannot build a standard school dataset without a reliable reference source. | `D2:L0474` (baseline), `D1:L0209`; A1 `D1-183` | Consistent with DEC-006 | — |
| SCH-C09 | Admin dashboard KPI: total number of registered schools (tổng số trường đăng ký). | `D3:L0126`; A4 `D3-109` | No decision yet | Borderline → ADM. "Registered" = participating schools, or all school records (incl. an imported official list)? (Q10). |

### 1b. School attributes

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C10 | The platform needs information on Hanoi schools: the school list, each school's location on the map and, in the long term, the minimum information needed for display and connection. | `D2:L0474` (baseline), `D1:L0209`; A1 `D1-182`; A3 R15 | Consistent with DEC-006 | D1/D2 do not define the "minimum information"; D3 §1.3 does (C12–C19). |
| SCH-C11 | A list of Hanoi schools is basic data, Priority 1 (the highest group). | `D3:L0004`, `D3:L0028`; A4 `D3-003`, `D3-028` | Consistent with DEC-006 | — |
| SCH-C12 | A school record holds the school's official name (minimum information). | `D3:L0029–L0030`; A4 `D3-029` | Consistent with DEC-012 | DEC-012: proper names (schools) keep their Vietnamese names. Short name / abbreviation not mentioned (Q16). |
| SCH-C13 | A school record holds the full address, so that users can read and understand the location (coordinates are not human-readable). | `D3:L0031`; A4 `D3-030`, `D3-031` | No decision yet | Address format after the 2025 reorganisation (new ward/commune names) not stated (`CON-003`, Q16). |
| SCH-C14 | A school record holds geographic coordinates (latitude, longitude). | `D3:L0032`; A4 `D3-032`, §1 (yellow) | Consistent with DEC-006 | **Yellow in D3 = priority.** How coordinates are obtained: §1c. |
| SCH-C15 | The school profile (hồ sơ trường học) must include coordinates so the school can be displayed on the map. | `D3:L0010–L0011`; A4 `D3-008`, `D3-009`, §8 #5 | Consistent with DEC-006 | Priority 1. Stated under "user system" (D3 §1.1), which links the school profile to the school account (A4 §4, implied). Coordinates stated twice in D3. |
| SCH-C16 | A school record holds the district (quận/huyện). | `D3:L0033`; A4 `D3-033`; A6 6b | Superseded by CON-003 | Districts abolished on 2025-07-01; glossary "Do not use: District" → *ward / commune*. A6: optionally keep a "former district" for familiarity (Q16). |
| SCH-C17 | A school record holds the ownership type: public (công lập), private (tư thục) or international (quốc tế). | `D3:L0034`; A4 `D3-034`, §8 Ambiguities; A6 6c | Consistent with DEC-005 | A6 6c: legal ownership types are công lập / dân lập / tư thục; "quốc tế" is not a legal type (usually foreign-invested or private with an international programme) (Q14). |
| SCH-C18 | Clean-air measures are mostly visible in international or private (dân lập) schools with medium-to-high fees; public schools rarely have a systematic strategy. | `D2:L0285` (baseline), `D1:L0012`, `D2:L0076` (B); A1 `D1-011` | Consistent with DEC-005 | Context that makes ownership type meaningful. Uses "dân lập", which is not among D3's values (Q14). |
| SCH-C19 | A school record may hold a phone number (optional). | `D3:L0035`; A4 `D3-035` | No decision yet | Public or internal? (Q09). |
| SCH-C20 | A school record holds an email address (no "optional" marker, so presumably required). | `D3:L0036`; A4 `D3-036`; ACC-C37 | No decision yet | School mailbox or a named person's email (personal data, A6 8c)? Public? Same as ACC-C37 (Q09). |
| SCH-C21 | D3 lists no school level (primary, lower-secondary, upper-secondary) among the school attributes; "type" covers ownership only. | `D3:L0029–L0036`; A4 §8 Ambiguities | No decision yet | Gap in the sources, filled by DEC-005 (see SCH-D01). |

### 1c. Location and coordinates

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C22 | Open question in the sources: whether the Google Geocoding API is needed (to turn addresses into coordinates). | `D3:L0040`; A4 `D3-039`; A6 Item 12 | Superseded by DEC-006 | DEC-006 / `CON-005`: Google Geocoding is not used with the OpenStreetMap map (Google terms: 30-day cache, Google map only). A6 suggests: official GIS coordinates → school self-pinning with admin verification → one-off cached Nominatim as fallback (Q08). |
| SCH-C23 | To do: list the pros and cons of the map. | `D3:L0041`; A4 `D3-040`, §1 (yellow) | No decision yet | Borderline → MAP. Yellow = priority. Meaning unclear (which map solution, or a map at all). |
| SCH-C24 | Personalising air-quality information at school level or near the school needs more demanding data. | `D2:L0473` (baseline), `D1:L0208`; A1 `D1-181` | Consistent with DEC-009 | Borderline → AQ. The school's coordinates are the input for the nearest station (SCH-D10). |
| SCH-C25 | The personal dashboard shows the hourly air-pollution level at the school linked to the account. | `D2:L0400` (baseline), `D1:L0135` | Superseded by DEC-009 | Borderline → AQ / DASH. "At the school" in the literal sense is `Rejected`; nearest station with its distance instead (needs the school's location). |

### 1d. Data sources, collection, verification and import

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C26 | Open question in the sources: the source of the school list — the Sở GD&ĐT website, or crawling. | `D3:L0037–L0038`; A4 `D3-037`, §3; A6 Item 6 | No decision yet | DEC-006: the official list is imported when a partner provides it. Whether crawling is allowed as a fallback is not decided (A6: legal and quality risk; store no personal contact details) (Q17). |
| SCH-C27 | Open question in the sources: how long collecting and verifying the school list takes. | `D3:L0039`; A4 `D3-038` | No decision yet | Depends on the partner (`ASM-003`). |
| SCH-C28 | The team cannot validate, certify or standardise information provided by schools. | `D2:L0506` (baseline), `D1:L0241`, `D2:L0245` (B); A1 `D1-202` | Consistent with DEC-003 | `CON-004`. Affects how far a review of school data can claim to "verify" it. |
| SCH-C29 | The school map, the progress-update mechanism and the coordination role need institutional trust (sponsorship or endorsement by a reputable organisation) for schools to take part fully. | `D2:L0507` (baseline), `D1:L0242`; A1 `D1-203` | Consistent with DEC-003 | Participation depends on a partner (`ASM-006`). |
| SCH-C30 | Understanding a school's real situation may need calls, interviews, surveys or field visits, not only online updates; budget is needed for survey, verification and updating of information. | `D2:L0468`, `D2:L0518` (baseline), `D1:L0203`, `D1:L0253`, `D2:L0254` (B); A1 `D1-177` | No decision yet | Offline verification of school data; done outside the platform? (Q07). |
| SCH-C31 | Information resources include the ability to verify, standardise and re-present data and turn it into useful knowledge. | `D2:L0477` (baseline), `D1:L0212`; A1 `D1-187` | No decision yet | Generic; supports a review step for school data. |
| SCH-C32 | The project needs information from the schools themselves (progress, difficulties, lessons, real stories); without incentives and trust, schools will not update. | `D2:L0475` (baseline), `D1:L0210`; A1 `D1-184`, `D1-185` | Consistent with DEC-004 | Borderline → SUB. |

### 1e. Who creates and edits school records; review

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C33 | Schools with a School account can update their own school's information. | `D2:L0298` (baseline), `D1:L0031`, `D2:L0089` (B); A1 `D1-036` | Consistent with DEC-010 | Via the *school representative* role. Whether "information" covers the basic school record (name, address, coordinates…) or only progress: Q06. |
| SCH-C34 | The School account has the function of officially updating the school's information (cập nhật chính thức thông tin của trường mình). | `D2:L0393` (baseline), `D1:L0128`, `D2:L0176` (B); A1 `D1-113` | Consistent with DEC-010 | The account is superseded (ACC-C13); the function passes to the representative. Q06. |
| SCH-C35 | The School account is used to enter data and manage the school's profile (hồ sơ) on the platform; the person in charge uses it when the school's official information must be updated or changed. | `D2:L0395` (baseline), `D1:L0130`, `D2:L0178` (B); A1 `D1-118` | Consistent with DEC-010 | = ACC-C21 (borderline → SCH). Content of the "profile" is not defined. |
| SCH-C36 | Signing in helps a school representative update the school's information and get better-suited support. | `D2:L0303` (baseline), `D1:L0036`; A1 `D1-043` | Consistent with DEC-010 | = ACC-C07. |
| SCH-C37 | The school-level access has only two main functions: update the school's progress (New Submission) and track the approval of updates. | `D2:L0407–L0409` (baseline), `D1:L0142–L0144`, `D2:L0186–L0188` (B); A1 §8 #5 | No decision yet | Borderline → SUB. Editing the basic school record is not one of the two functions, which conflicts with C33–C35 (Q06). |
| SCH-C38 | A school account holder's updates go to the website management board's pending-confirmation queue; after confirmation (by phone call, field survey, etc.) the information is published. | `D2:L0022` (A); A2 `D2A-026`–`D2A-029` | Consistent with DEC-008 | **Earlier version only** for the verification methods. "The items above" include the school situation (`D2:L0020`). Reviewer = *moderator* (DEC-015). |
| SCH-C39 | When a school sends an update, staff are notified and must approve it before it is published. | `D2:L0347` (baseline), `D1:L0080`, `D2:L0133` (B); A1 `D1-072` | Consistent with DEC-008 | Stated for progress updates; whether changes to the basic record and to the school situation are also reviewed: Q03, Q07. |
| SCH-C40 | A moderation team reviews schools' updates, checks that the information is plausible and prevents serious errors or abuse, because the public map affects the credibility and reputation of the site and of the participating schools. | `D2:L0459–L0460` (baseline), `D1:L0194–L0195`; A1 `D1-169`, `D1-170` | Consistent with DEC-015 | *Moderator*. Source uses "các trường học tham gia" (participating schools). |
| SCH-C41 | Each review-queue entry is linked to a school (`school_id`) and has a type: solution group 1–6, school situation (hiện trạng), or success story. | `D3:L0069–L0072`; A4 `D3-064`, `D3-065`, §4 | No decision yet | Implies the school situation is reviewed like a submission; glossary *submission* covers "solution groups and/or the school situation". Borderline → SUB. Basic school data is **not** a review type (Q07). |
| SCH-C42 | Information is verified before it is published. | `D3:L0080`; A4 `D3-072` | Consistent with DEC-008 | Generic rule of the review system (D3 §2.3). |

### 1f. School situation (hiện trạng trường)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C43 | The school situation (*) is one of the items shown at each school point on the map, next to solution groups (1)–(6). | `D2:L0013`, `D2:L0020` (A); A2 `D2A-017`, `D2A-024` | No decision yet | **Earlier version only.** Suggests the school situation is public; visibility: Q04. Borderline → MAP. |
| SCH-C44 | The school situation is mandatory input if the account holder is a school; the other items are optional and default to "not yet" (Chưa). | `D2:L0023–L0024` (A); A2 `D2A-030`–`D2A-032`; ACC-C29 | No decision yet | **Earlier version only.** = ACC-C29. When it becomes mandatory (before the first submission? before appearing on the map?): Q02. |
| SCH-C45 | The school-situation section of the questionnaire has a heading but no content. | `D2:L0062` (A); A2 `D2A-076`, §4 (*) | No decision yet | Gap; the only field list is in D3 (C47–C52). Relation to groups 1–6 not stated. |
| SCH-C46 | The school situation (Hiện trạng trường học) is mandatory. | `D3:L0056`; A4 `D3-052` | No decision yet | Priority 2. Glossary: content *to be specified*. |
| SCH-C47 | School-situation field: number of classrooms with an air purifier. | `D3:L0058`; A4 `D3-053` | No decision yet | Overlaps group 2 (A4 §8 #3); Part A group 2 asks yes/no "purifiers in enclosed spaces" (`D2:L0033`). |
| SCH-C48 | School-situation field: air-quality monitoring method — on-site, online or none. | `D3:L0059`; A4 `D3-054` | No decision yet | Overlaps group 3; Part A group 3 has the same three options (`D2:L0041`, A2 `D2A-055`). |
| SCH-C49 | School-situation field: indoor exercise-room facilities (cơ sở vật chất phòng tập trong nhà). | `D3:L0060`; A4 `D3-055` | No decision yet | Value type undefined (yes/no, count, description). Overlaps group 2. |
| SCH-C50 | School-situation field: written air-quality (AQI) policy. | `D3:L0061`; A4 `D3-056` | No decision yet | Close to group 1 *response scenario* (A4 §8 #3). |
| SCH-C51 | School-situation field: number of pupils sensitive to air pollution. | `D3:L0062`; A4 `D3-057`; A6 Item 8 | Consistent with DEC-011 | An *aggregate figure* only. A6: suppress small counts if published. No total number of pupils is recorded to give the figure context (Q23). |
| SCH-C52 | School-situation field: difficulties and support needs. | `D3:L0063`; A4 `D3-058`, §8 #4 | No decision yet | Overlaps *difficulty reports* (`D3:L0083–L0085`, `D1:L0161–L0172`). Borderline → SUB (Q05). |
| SCH-C53 | Purpose of the school situation: compute the completion score (0–100 %). | `D3:L0064–L0065`; A4 `D3-059`, §1 (yellow) | Consistent with DEC-008 | **Yellow = priority.** Internal only (DEC-008); formula and inputs later (Q18). |
| SCH-C54 | Purpose of the school situation: classify the colours of map markers. | `D3:L0066`; A4 `D3-060`, §5 | No decision yet | Borderline → MAP. DEC-008 leaves marker colours for later; colours derived from the score would be a public grade (risk against DEC-008) (Q19). |
| SCH-C55 | Purpose of the school situation: generate personalised recommendations. | `D3:L0067`; A4 `D3-061` | Consistent with DEC-004 | Borderline → DASH. |
| SCH-C56 | Daily recommendation = school situation + research-team recommendations + current AQI, generated every day at 06:00 for all schools. | `D3:L0093–L0099`; A4 `D3-084`, `D3-086`, `D3-088` | Consistent with DEC-004 | Borderline → DASH. Sample content in the demonstrator. "All schools" = participating schools only? |
| SCH-C57 | Page 3 (adaptation) data is taken from the school situation and compared with the research-team recommendations, giving each school daily recommendations matched to the day's pollution level. | `D2:L0063–L0064` (A); A2 `D2A-079`–`D2A-081` | Consistent with DEC-004 | **Earlier version only.** Borderline → DASH. |
| SCH-C58 | Health recommendations and response scenarios on the personal dashboard are personalised "fairly closely" from the information the school provides. | `D2:L0404` (baseline), `D1:L0139`; A1 `D1-131`, §8 #22 | Consistent with DEC-004 | A1: no school data entry exists for this beyond the progress form; the school situation is the candidate input. Borderline → DASH. |
| SCH-C59 | Updates are not meant to assess or rank schools, but to understand their real situation (hiện trạng) and plan support for one or many schools. | `D2:L0425` (baseline), `D1:L0160`, `D2:L0204` (B); A1 `D1-144` | Consistent with DEC-008 | Constrains how the completion score and marker colours may be used. |
| SCH-C60 | Admin dashboard KPI: share of schools with air purifiers / monitoring stations. | `D3:L0127`; A4 `D3-110`, §7 | No decision yet | Borderline → ADM. Source of truth: school situation (C47, C48) or groups 2/3 (A4 §8 #3). |
| SCH-C61 | Group 2 asks whether the school has air purifiers in enclosed spaces and a monitoring station; group 3 asks how the school monitors air quality (on-site station / online process / none or irregular). | `D2:L0033–L0034`, `D2:L0041` (A); A2 `D2A-049`, `D2A-050`, `D2A-055`, §8 #11 | No decision yet | Borderline → SUB. Same facts as C47–C48: decide where each fact lives. |
| SCH-C62 | Group 4 asks how the school defines and classifies pupils sensitive to air pollution, by which standard, and whether parents and teachers know this group. | `D2:L0053`, `D2:L0055–L0056` (A); A2 `D2A-065`, `D2A-067`–`D2A-070` | Consistent with DEC-011 | Borderline → SUB. DEC-011: kept at school level only; no individual data. |

### 1g. Public visibility of school data

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C63 | The map shows each school's implementation status only once approved by the management board. | `D1:L0031` (clause), `D2:L0347` (baseline rule); A3 §3 row 11, R14 | Consistent with DEC-008 | The clause is a **D1 yellow-edit proposal** restating the baseline rule. Whether this also covers basic school data and the school situation: Q03, Q04. Borderline → MAP. |
| SCH-C64 | Users can see which schools have implemented a solution and which have not implemented or not updated it. | `D2:L0350–L0351` (baseline), `D1:L0083–L0084`; A1 `D1-073` | Consistent with DEC-008 | Borderline → MAP. |
| SCH-C65 | A signed-in user can ask a school for help by clicking the published email of its person in charge of air pollution. | `D2:L0356` (baseline), `D1:L0089`; A1 `D1-075` | No decision yet | Borderline → HELP (= ACC-C36). Which school contact is public (C19, C20): Q09. |
| SCH-C66 | Once a school's implemented solution is shown on the map, interested schools usually contact it themselves. | `D2:L0444` (baseline), `D1:L0179`; A1 `D1-157` | No decision yet | Assumes some school contact is reachable. Borderline → HELP. |
| SCH-C67 | The team is not a legal entity able to run long-term a platform that displays information per school. | `D2:L0530` (baseline), `D1:L0265`; A1 `D1-208` | Consistent with DEC-003 | Borderline → NFR. |
| SCH-C68 | Data-security, backup and maintenance costs are needed because the platform holds school data. | `D2:L0470` (baseline), `D1:L0205`; A1 `D1-179` | No decision yet | Borderline → NFR. |
| SCH-C69 | User and school opinions may be collected periodically, split by district. | `D3:L0091`; A4 `D3-081`, `D3-082`, §1 (yellow); A6 6b | Superseded by CON-003 | Borderline → ADM. Yellow = priority. Grouping by *ward / commune* instead. |

### 1h. Superseded vision (D4), prototype and image (UI reference only)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-C70 | The map can be filtered by facility type, implemented strategies and air-quality metrics. | `D4:L0026`; A5 `D4-033`–`D4-035` | Superseded by DEC-001 | **D4 only.** Borderline → MAP. A school-level or ownership-type filter is not decided. |
| SCH-C71 | Facilities are recruited across all three sectors with targeted outreach and onboarding workshops. | `D4:L0064–L0065` | Superseded by DEC-001 | **D4 only.** Onboarding of participating schools is a later issue (DEC-006). |
| SCH-C72 | Success metric: number of registered facilities in each sector. | `D4:L0076`; A5 `D4-076` | Superseded by DEC-001 | **D4 only.** Cf. C09. |
| SCH-C73 | Registering a facility collects: name; facility type and sub-type (Primary School, Secondary School, High School, University, Vocational School, Other); address (min. 5 characters); district (required, 30 districts); size band; daily occupancy band; description (optional); current air-quality practices (optional); contact name, position, email, phone. | `D4:L0003` (prototype link); A5 §9 `/register` | Superseded by DEC-010 | **v0 prototype only — UI reference.** Facility-as-account superseded (DEC-010, DEC-001); districts (`CON-003`); universities and vocational schools (DEC-005). Size, occupancy, description and practices appear in no other source (Q23). |
| SCH-C74 | The map page shows five mock schools with coordinates, district, school type and a per-school AQI; filters by district and school type (Public / Private / International); a "View School Profile" control. | `D4:L0003` (prototype link); A5 §9 `/map` | Superseded by DEC-009 | **v0 prototype only — UI reference.** Per-school AQI is `Rejected` (DEC-009); the school-type values match the ownership types of DEC-005; uses real school names as mock data (A5 §9 summary #5) (Q11). |
| SCH-C75 | The stories page can be filtered by School Type (Public / Private / International). | `D4:L0003` (prototype link); A5 §9 `/stories` | Consistent with DEC-005 | **v0 prototype only — UI reference.** Borderline → HBK. |
| SCH-C76 | The map is shown next to a list of schools; list cards show the name and the address. | `D2:L0011` (A, embedded image); A2 `D2A-087`, `D2A-091`, §7 | No decision yet | **Embedded image only (layout reference).** Borderline → MAP. |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SCH-D01 | Each school record holds a school level: primary (tiểu học), lower-secondary (THCS) or upper-secondary (THPT). | None (D3 §1.3 has no level, C21; levels only in the superseded D4, C05). | Implied by DEC-005 (not in sources) | Schools covering several levels: Q15. |
| SCH-D02 | School level and ownership type are two separate attributes. | None. | Implied by DEC-005 (not in sources) | Glossary *ownership type*: "separate from school level". |
| SCH-D03 | Only primary, lower-secondary and upper-secondary schools can be recorded; preschools, universities and vocational schools cannot. | Contradicted by `D4:L0005`. | Implied by DEC-005 (not in sources) | Preschools `Deferred`; universities, vocational `Out of scope`. |
| SCH-D04 | A school's location within Hanoi is recorded by ward / commune (one of the 126 units since 2025-07-01), not by district. | Contradicted by `D3:L0033`, `D3:L0091`, prototype (C73, C74). | Implied by CON-003 (not in sources) | Glossary *ward / commune*. |
| SCH-D05 | Only *participating schools* appear on the school map; the platform distinguishes participating schools from other school records (e.g. from an imported *official school list*). | None (sources: all registered schools, C03). | Implied by DEC-006 (not in sources) | What makes a school "participating" is not defined (Q10). |
| SCH-D06 | An administrator can import the *official school list* when a partner provides it. | None (sources only ask where the list comes from, C26). | Implied by DEC-006, DEC-015 (not in sources) | Format, matching and re-import: Q13. |
| SCH-D07 | An administrator manages school records (create, edit, and deactivate or remove). | None. | Implied by DEC-015 (not in sources) | DEC-015: administrator manages "accounts, roles, schools…". What "manage" covers, and the representative's share of editing: Q06, Q21. |
| SCH-D08 | In the demonstrator every school is a sample school, visibly labelled as sample, together with its progress, school situation and figures. | None. | Implied by DEC-002, DEC-006 (not in sources) | Vision §4.2, SC-2. Glossary *sample data* = fictitious (Q11). |
| SCH-D09 | A school's coordinates come from official data or are set by the school; Google Geocoding is not used. | Contradicts the open option in `D3:L0040` (C22). | Implied by DEC-006 (not in sources) | `CON-005`. Who sets the pin, whether staff verify it, fallback: Q08. |
| SCH-D10 | A school's location is used to find its nearest monitoring station and the distance to it; no air-quality value is presented as measured at the school. | Replaces "hourly level at the linked school" (`D1:L0135`, C25). | Implied by DEC-009 (not in sources) | Borderline → AQ. Coordinates must be precise enough for this. |
| SCH-D11 | The school situation holds no data about individual pupils; pupil-related figures are anonymous *aggregate figures* only. | Partly: `D3:L0062` is already a count; `D2:L0056` asks about classification (C62). | Implied by DEC-011 (not in sources) | Small-count suppression if published (A6 Item 8): Q04. |
| SCH-D12 | The completion score computed from school data is shown only to staff and analytics, never in public. | `D3:L0065` gives the score but no visibility rule. | Implied by DEC-008 (not in sources) | Also excludes public use of school "scores" in the existing code (`score_1`…`score_5` per school). |
| SCH-D13 | A school record exists independently of any representative: it must exist before an administrator can invite a representative for it, and it remains when the representative changes. | None (sources tie the school to one School account, `D1:L0128`). | Implied by DEC-016, DEC-017 (not in sources) | Does not repeat FR-ACC-021 / FR-ACC-025 / FR-ACC-028. Whether a school without a representative appears on the map: Q10. |
| SCH-D14 | Schools run jointly (e.g. primary + lower-secondary) are recorded as separate schools, each able to have its own representative. | None. | Implied by DEC-017 (not in sources) | Inference from DEC-017 consequences ("one representative per school"). Confirm: Q15. |
| SCH-D15 | A general user's optional *linked school* is chosen from the school records. | `D1:L0135` (linked school), no selection rule. | Implied by DEC-020 (not in sources) | Which records are selectable (participating only, or all): Q22. FR-ACC-010. |
| SCH-D16 | School names and ward / commune names keep their Vietnamese form; every other label and value of a school record is in English. | None. | Implied by DEC-012 (not in sources) | `CON-006`. |
| SCH-D17 | The platform does not present school information as certified by an authority, even after review. | Related: `D1:L0241` (C28). | Implied by DEC-003 (not in sources) | `CON-004`. Wording of "verified" on school data. |

---

## 3. Open questions / gaps for this area

| # | Question for the owner | Refs |
|---|---|---|
| Q01 | **Exact school-situation fields.** Keep D3's six fields (purifier classrooms, monitoring method, indoor exercise facilities, written AQI policy, number of sensitive pupils, difficulties and needs)? Value type of each (count, yes/no, choice, free text)? Any field to add (see Q23)? | `D3:L0057–L0063`; `D2:L0062` (empty); glossary *school situation* (to be specified); C45–C52 |
| Q02 | **Mandatory or not, and when.** Which fields are mandatory, and at which point: before the first submission, before the school appears on the map, or never blocking? | `D2:L0023` (A), `D3:L0056`; C44, C46 |
| Q03 | **Does the school situation go through review?** D3 lists it as a review type; D1/D2 Part C never mention it. If reviewed, is it one submission with the solution groups or a separate one? | `D3:L0072`; `D2:L0022` (A); glossary *submission*; C41 |
| Q04 | **Public or internal school situation.** Which school-situation fields are public on the school page (Part A shows (*) at each school point), and which are staff-only? For the number of sensitive pupils: internal only, or published with small-count suppression? | `D2:L0013–L0020` (A); `D3:L0062`; A6 Item 8; DEC-011; C43, C51 |
| Q05 | **"Difficulties and needs" field vs difficulty reports.** Is the school-situation field the same thing as the difficulty reports of the submission (SUB), or a separate general statement? | `D3:L0063`, `D3:L0083–L0086`, `D1:L0161–L0172`; A4 §8 #4; C52 |
| Q06 | **Who edits the basic school record** (name, address, ward/commune, level, ownership type, coordinates, contact): administrator only, the school representative, or both? The sources give the School account "official update of school information" but also "only two functions". | `D1:L0128`, `D1:L0130`, `D1:L0031`, `D1:L0142–L0144`; DEC-015; C33–C37 |
| Q07 | **Review of basic-data edits.** If the representative may edit the basic record, does a moderator review the change before it is public? Is offline confirmation (phone call, field survey) part of it or outside the platform? | `D2:L0022` (A), `D1:L0195`, `D1:L0203`; `D3:L0072` (no "basic data" type); CON-004; C38–C41 |
| Q08 | **How coordinates are set.** In the demonstrator (sample coordinates?) and later: official data first; school self-pins on the map — reviewed by staff? Is a one-off, cached Nominatim run allowed as a fallback? What precision is needed (nearest station, SCH-D10)? | DEC-006; CON-005; `D3:L0032`, `D3:L0040`; A6 Item 12; C22 |
| Q09 | **School contact data: stored and public.** Is the school email required and is it a school / role mailbox or a named person's email? Phone optional — public? Is the address public? Which contact is used for help requests (with HELP)? | `D3:L0035–L0036`, `D1:L0089`, `D1:L0128`, `D3:L0135`; A6 8c ("prefer role mailboxes"); ACC-C37, ACC Q11; C19, C20, C65 |
| Q10 | **What makes a school "participating"**, and does a school without a representative appear on the map? Options: any record created by an administrator; a school with a representative; a school with at least one verified submission; an explicit "participating" flag. What does the KPI "registered schools" count? | DEC-006; glossary *participating school*; `D3:L0126`; SCH-D05, SCH-D13; C09 |
| Q11 | **Sample schools of the demonstrator.** Fictitious schools (glossary: *sample data* = fictitious) or real Hanoi schools labelled as sample? How many, and which mix of levels, ownership types and wards/communes? The existing seed data (`apps/data/schools_data.json`) holds 92 upper-secondary schools only, with real school names, real-looking `@hanoi.edu.vn` emails, "N/A" addresses (28) and district "Unknown" (89) — real names with sample progress could misrepresent real schools (`CON-004`). The prototype also used real school names as mock data. | DEC-002, DEC-005, DEC-006; Vision §4.2, SC-2; A5 §9 summary #5; C74 |
| Q12 | **Identifiers.** Store the official school code (mã trường) from the Sở GD&ĐT? Use it to match records on import and avoid duplicates? Any other identifier? | A6 Item 6 ("request the official dataset: name, code, level, ownership, ward, coordinates"); A6 §5 item 4 |
| Q13 | **Importing the official school list.** Expected format and fields; how imported schools are matched with existing participating schools; re-import and updates; what happens to sample schools; are imported but non-participating schools visible anywhere (map, school search, linked-school choice)? | DEC-006; `D1:L0076` (later milestone); `ASM-003`; A6 Item 6; SCH-D06 |
| Q14 | **Ownership-type mapping.** DEC-005 fixes public / private / international. Where do "dân lập" schools go (private?), and are "international" schools those with an international programme (A6 suggests a separate field)? | `D3:L0034`, `D1:L0012`; A6 6c; C17, C18 |
| Q15 | **Schools with several levels** (trường liên cấp, e.g. primary + lower-secondary under one name and address): one record with several levels, or one record per level? | DEC-005, DEC-017 ("schools run jointly need one representative per school"); SCH-D14 |
| Q16 | **Address and naming details.** Full address format with the new ward/commune names; keep a "former district" for familiarity? Short name or abbreviation? | `D3:L0030–L0033`; CON-003; A6 6b; C12, C13, C16 |
| Q17 | **Crawling** public pages as a fallback to build the school list: allowed or not? | `D3:L0038`; A6 Item 6 (legal and quality risk; store no personal contacts); DEC-006; C26 |
| Q18 | **Completion score inputs.** School situation only, solution groups only, or both? Only verified data? (Formula itself → SUB / ADM.) | `D3:L0065`; A4 §5; DEC-008; C53 |
| Q19 | **Marker colours.** What do they encode (school situation, group statuses, air quality)? Compatible with "no grades" (DEC-008)? Borderline → MAP. | `D3:L0066`; A4 §5; DEC-008; C54 |
| Q20 | **Freshness and history.** How often is the school situation updated; is the date of last update shown; is the history of past situations kept? | Nothing in sources; `D1:L0083–L0084` ("not updated") |
| Q21 | **Removing a school.** Can a school leave the platform, close or merge; who deactivates it; what happens to its submissions, situation and linked users? | DEC-015, DEC-021 (schools' submissions remain with the school); SCH-D07 |
| Q22 | **Which schools a general user can link to** (participating only, or every school record incl. an imported list)? | DEC-020; FR-ACC-010; SCH-D15 |
| Q23 | **Attributes found only in the prototype** — size, daily occupancy (number of pupils), description, current air-quality practices. Is a total number of pupils needed (e.g. to give context to the number of sensitive pupils)? | A5 §9 `/register`; `D3:L0062`; C51, C73 |
| Q24 | **Identity check of a school at onboarding.** How the team confirms that a participating school is real and matches the official list, given it cannot certify school information. | `D1:L0241`; CON-004; A6 Item 6 ("validate with the schools themselves at onboarding"); FR-ACC-024 |

---

## 4. Coverage note

**Read in full:** `decision-log.md` (ISS-001…014, DEC-001…021), `glossary.md`,
`vision-and-scope.md`, `requirements-register.md` (area ACC and format),
`sources/README.md`, `sources/register/ACC_candidates.md`;
`D1_proposal_latest.txt` (L0001–L0334); `D2_proposal_drafts.txt` Part A
(L0001–L0064); `D3_data_web.txt` (L0001–L0135); `D4_ai_platform.txt`
(L0001–L0101).

**D2 Parts B and C:** read through targeted line checks of every Part C / Part B
equivalent of the D1 lines cited (e.g. `L0010`, `L0076`, `L0089`, `L0129`–`L0133`,
`L0176`–`L0178`, `L0204`, `L0243`–`L0245`, `L0254`, `L0277`–`L0280`, `L0285`,
`L0296`–`L0303`, `L0343`–`L0358`, `L0393`–`L0409`, `L0425`, `L0444`, `L0459`–`L0477`,
`L0504`–`L0518`, `L0530`), plus keyword search over the whole file.

**Analysis reports, sections read:**
- A1: catalog rows on schools, map, School account, resources and limits (`D1-011`, `D1-031`…`D1-037`, `D1-043`, `D1-066`…`D1-075`, `D1-113`, `D1-118`, `D1-131`, `D1-144`, `D1-157`, `D1-169`, `D1-170`, `D1-177`, `D1-179`, `D1-181`…`D1-187`, `D1-201`…`D1-203`, `D1-208`); §3.3 Page 2; §4 School account; §6 Entities; §8 Inconsistencies.
- A2: catalog rows `D2A-013`…`D2A-032`, `D2A-049`…`D2A-083`; §4 (*) school situation; §6 Entities; §7 image implications; §8 gaps.
- A3: §3 Part C vs D1 (yellow edits), §4 Page 2 / School / Resources, §7 R1–R16, §8 ambiguities.
- A4: §1 highlight analysis; §2 catalog (all rows, esp. `D3-008`, `D3-028`…`D3-040`, `D3-052`…`D3-072`, `D3-084`…`D3-088`, `D3-109`, `D3-110`); §3 sources; §4 data model; §5 computations; §6 workflows; §8 inconsistencies and gaps.
- A5: catalog rows `D4-011`, `D4-030`…`D4-035`, `D4-064`, `D4-076`; §9 prototype (`/register`, `/map`, `/stories`, `/login`).
- A6: verification table (rows 6a–6c, 8a, 8c, 12); Item 6 (school data); Item 8 (data protection); Item 12 (geocoding); §4 implications; §5 open items.

**Existing code (context only, not a source):** `apps/backend/src/entities/school.entity.ts`
(fields: type, name, location point, address, district, password, situation,
email, phone, score_1…score_5) and `apps/data/schools_data.json` (92 records,
all `high_school`), read to state Q11 and SCH-D12.

**Search terms (grep over the extractions and reports):** trường, Sở Giáo dục,
Sở GD&ĐT, danh sách trường, hồ sơ, hiện trạng, tọa độ, địa chỉ, quận, huyện,
phường, xã, loại hình, công lập, tư thục, dân lập, quốc tế, điện thoại, email,
vị trí, bản đồ, điểm trường, marker, geocoding, crawling, xác thực, xác minh,
xác nhận, đối chiếu, chuẩn hóa, máy lọc, phòng tập, chính sách AQI, nhạy cảm,
khó khăn, điểm hoàn thiện, lân cận, khu vực, trường tham gia, đăng ký;
English: school, facility, register, address, district, coordinate, latitude,
pin, level, type, profile, participating, phone, size, occupancy.

**Absences confirmed by search:** no source line mentions a school level as an
attribute, an official school code, ward/commune, school self-pinning, editing
or removal of a school record by staff, an import procedure, a total number of
pupils, or which school data is public (beyond the progress statuses). Self-
pinning appears only in A6 (recommendation) and DEC-006.

**Counts:** Section 1 — 76 candidates (9 which schools, 12 attributes,
4 location, 7 sources / verification, 10 editing / review, 20 school situation,
7 public visibility, 7 D4 / prototype / image). Of these: 37 Consistent,
11 Superseded (9 by DEC, 2 by CON-003), 0 Conflicts, 28 No decision yet.
Section 2 — 17 decision-implied candidates. Section 3 — 24 open questions.
