# A2 — Earliest brainstorm draft (D2 Part A, L0001–L0064)

Source: `src/D2_proposal_drafts.txt`, lines L0001–L0064 (Part A of "Air pollution for schools in Hanoi (website proposal) (1).docx") + embedded image `D2_proposal_drafts__image1.png` (referenced at L0011).
Scope: Part A only. Parts B (L0065–L0273) and C (L0274–end) were glanced at for context only and are NOT extracted here; any mention of them is flagged "[context only]".
Every one of L0001–L0064 was read in full. Statement IDs use prefix `D2A-`.

---

## 1. Document profile

**Purpose.** An early, informal brainstorm (Vietnamese, with some French words: "Actif carte", "Résumé") describing a 3-page website that (a) popularizes information on air pollution (ô nhiễm không khí, ÔNKK) and its effects on children's health, (b) maps Hanoi schools and their status on six air-pollution-adaptation criteria, with a school-update → admin-verification → publication workflow, a difficulty-reporting mechanism and peer help offers, and (c) produces daily, per-school adaptation recommendations. It is mostly a spec of the per-criterion questionnaire that schools fill in.

**Structure outline.**

| Section | Lines |
|---|---|
| Overall: 3 main pages, login, per-account notifications | L0001 |
| Page 1 (Home) — topics, info sources (blank) | L0002–L0008 |
| Page 2 — school community map: structure, filter, image, criteria list (1)–(6), (*) | L0009–L0020 |
| Page 2 — general rules: follow stories, school updates & BQL verification, mandatory (*), default "Chưa", difficulty report, "Đã" lessons + help offer | L0021–L0026 |
| Criterion (1) questionnaire + admin note column | L0027–L0031 |
| Criterion (2) questionnaire | L0032–L0039 |
| Criterion (3) questionnaire | L0040–L0051 |
| Criterion (4) questionnaire | L0052–L0056 |
| Criterion (5) questionnaire — TRUNCATED mid-sentence | L0057–L0060 |
| Criterion (6) — heading only, EMPTY | L0061 |
| (*) School's current status — heading only, EMPTY | L0062 |
| Page 3 — daily adaptation recommendations from (*) × (**) | L0063–L0064 |

**Version clues (why this is the earliest draft).**
- Describes **3** main pages (L0001); the later drafts describe **4** pages incl. a feedback/complaint page [context only: L0087, L0091].
- Placeholders left blank: "Nguồn dữ liệu: )" (L0004), "Nguồn thông tin:" (L0008).
- Sections unfinished: criterion (5) breaks off mid-sentence (L0060), (6) and (*) are bare headings (L0061, L0062); (**) is referenced (L0064) but never defined.
- Reference to "this template" (như mẫu này, L0030) whose template is absent — verified in the .docx: Part A contains 0 tables, 1 drawing (the image at L0011), no hyperlinks, no comments, no tracked changes. The .docx has no `docProps/core.xml` (no author/date metadata).
- Mixed-language shorthand (French "Actif carte", "Résumé"), typos ("các thức" for "cách thức", L0048; stray "]" at L0046/L0051), and a garbled last sentence (L0064) — typical of a brainstorm.
- The illustration (L0011) is a screenshot of a French parcel-locker locator (mondialrelay.fr) used as UI inspiration, taken in a macOS Safari window that also has a Google Docs tab "Air pollution for…" open — the author was drafting this doc in Google Docs while browsing.

---

## 2. Statement catalog

Priority/status signal legend: **Must** = explicitly mandatory ("bắt buộc", "cần", "yêu cầu"); **Stated** = stated as design without priority; **Tech-note** = flagged "[note kỹ thuật]"; **Optional** = "có thể", "nếu muốn", "nếu được"; **Placeholder/Incomplete** = blank or truncated in source; **Implied** = inferred only from image/context (not text).

| ID | Ref | Type | Statement | Priority/status signal |
|---|---|---|---|---|
| D2A-001 | L0001 | Functional | The website has 3 main pages. | Stated |
| D2A-002 | L0001 | Functional | The website has a login function (account-based). | Stated |
| D2A-003 | L0001 | Functional | Users receive notifications per account (nhận thông báo theo tài khoản). Content/channel of notifications not specified. | Stated |
| D2A-004 | L0002 | Goal | Page 1 (Home, trang chủ) popularizes (phổ cập) information on air pollution (ÔNKK) and its effects on children's health. | Stated |
| D2A-005 | L0004 | Functional | Page 1 shows the live (trực tiếp) daily air pollution level. | Stated |
| D2A-006 | L0004 | Data / Open-question | The data source for the live daily pollution level is left blank ("Nguồn dữ liệu: "). | Placeholder |
| D2A-007 | L0005 | Functional | Page 1 includes an "Actif carte" (active/interactive map) of the current air pollution situation in Hanoi. | Stated |
| D2A-008 | L0006 | Content/Editorial | Page 1 includes an infographic on the effects of air pollution on children's health. | Stated |
| D2A-009 | L0007 | Content/Editorial | Page 1 includes a "Résumé" (summary) of new policies currently being applied by schools on this issue. | Stated |
| D2A-010 | L0007 | Functional | The policy summary on Page 1 leads (navigation link/CTA) to Page 2. | Stated |
| D2A-011 | L0008 | Open-question | Page 1 information sources ("Nguồn thông tin:") are left blank. | Placeholder |
| D2A-012 | L0009 | Goal | Page 2 = "Community of schools joining hands to push back the impact of air pollution on children" (Cộng đồng các trường chung tay đẩy lùi ảnh hưởng của ÔNKK tới trẻ em). | Stated |
| D2A-013 | L0010 | Functional | Page 2 structure: a map of Hanoi marking schools. | Stated |
| D2A-014 | L0010 | Data / Constraint | The schools marked are those "registered with the Hanoi Department of Education and Training" (có đăng ký với Sở Giáo dục Đào tạo thành phố Hà Nội). | Stated (ambiguous — see §8) |
| D2A-015 | L0011 | Functional | Alongside the map there is a filter that displays a list and the map, in the style of the embedded screenshot. | Stated |
| D2A-016 | L0012 | Functional | The filter consists of a checklist of yes/no ("có hoặc không") for each of the listed criteria. | Stated |
| D2A-017 | L0013 | Data | Each school point (điểm trường) on the map carries the following content items (criteria (1)–(6) and (*)). | Stated |
| D2A-018 | L0014 | Data | Criterion (1): has / has not published a proactive response [plan] for each air pollution level. | Stated |
| D2A-019 | L0015 | Data | Criterion (2): has / has not got facilities (cơ sở vật chất) adapted to responding to the harms of air pollution. | Stated |
| D2A-020 | L0016 | Data | Criterion (3): has / has not got an air-quality monitoring station (trạm quan trắc) or an online (qua mạng) air-quality monitoring process at the school. | Stated |
| D2A-021 | L0017 | Data | Criterion (4): has / has not got a periodic respiratory health check process. | Stated |
| D2A-022 | L0018 | Data | Criterion (5): has / has not got guidance for students on using standard-compliant masks correctly. | Stated |
| D2A-023 | L0019 | Data | Criterion (6): has / has not got guidance for students on proper ear-nose-throat (tai mũi họng) hygiene. | Stated |
| D2A-024 | L0020 | Data | Item (*): the school's current status (Hiện trạng của trường). | Stated |
| D2A-025 | L0021 | Functional | For each content item, there is a function to click and follow (ấn và theo dõi) the story or achievement that any school has implemented (if any). | Stated |
| D2A-026 | L0022 | Role/Permission | A school account holder (chủ tài khoản là nhà trường) can update the above items. | Stated |
| D2A-027 | L0022 | Ops/Process | School updates are sent to a pending-confirmation queue (mục chờ xác nhận) of the Website Management Board (BQL Website). | Stated |
| D2A-028 | L0022 | Ops/Process | BQL confirms the information by phone call, on-site survey, etc. (gọi điện thoại, khảo sát thực tế, etc). | Stated |
| D2A-029 | L0022 | Functional | Information is officially published on the website only after BQL confirmation. | Stated |
| D2A-030 | L0023 | Functional / Constraint | Item (*) School's current status is mandatory input if the account holder is a school. | Must ("Bắt buộc") |
| D2A-031 | L0024 | Functional | Other items are optional inputs (Các mục nhập tùy chọn). | Stated |
| D2A-032 | L0024 | Functional | If the school account has made no new update, items default to "Chưa" (Not yet). | Stated |
| D2A-033 | L0025 | Role/Permission | When an item's status is "Chưa", school accounts have the right to "Report" (Báo cáo) difficulties to BQL. | Stated |
| D2A-034 | L0025 | Data | Difficulty reports are categorized into 6 categories: Finance (tài chính), Personnel (nhân sự), Information (thông tin), Time (thời gian), Facilities (cơ sở vật chất), Permits/licences (giấy phép). | Stated |
| D2A-035 | L0025 | Ops/Process | After a difficulty report reaches BQL, the research team (nhóm nghiên cứu) will contact the school to support it. | Stated |
| D2A-036 | L0025 | Functional | The difficulty report can be made simple as a button. | Tech-note, Optional ("có thể") |
| D2A-037 | L0025 | Functional | The difficulty report may optionally include a detailed description. | Tech-note, Optional ("nếu muốn") |
| D2A-038 | L0026 | Ops/Process | When status is "Đã" (Done), the item also awaits BQL approval before publication. | Stated |
| D2A-039 | L0026 | Functional / Content | When status is "Đã", schools need to fill in information about lessons learned (bài học) to inspire and spread information to other schools. | Must ("cần") |
| D2A-040 | L0026 | Role/Permission | For items with status "Đã", that school account may click a button to offer help (đề nghị trợ giúp) — for that item only — to schools whose status is "Chưa". | Stated |
| D2A-041 | L0027–L0028 | Functional | Criterion (1) question: "Has the school published or not a proactive response for each air pollution level?" | Stated |
| D2A-042 | L0029–L0030 | Functional | If published: the school is required to enter its response scenario (kịch bản) into the system following a template ("như mẫu này"). | Must ("Yêu cầu") |
| D2A-043 | L0030 | Open-question | The template referenced ("mẫu này") is not present in the document. | Placeholder |
| D2A-044 | L0030 | Functional | The school may adjust the number of pollution levels in its scenario. | Tech-note |
| D2A-045 | L0030 | Functional | The school may edit the content of each response action per level. | Tech-note |
| D2A-046 | L0031 | Functional / Role | For criterion (1) only, there is an additional note column filled by BQL Website. | Stated |
| D2A-047 | L0031 | Ops/Process | For criterion (1), in addition to confirm-then-publish, BQL marks whether the school's actions do / do not meet the city's minimum standard (tiêu chuẩn tối thiểu của thành phố). | Stated |
| D2A-048 | L0031 | Functional | For criterion (1), BQL also records a solution (giải pháp) if any. | Stated |
| D2A-049 | L0033 | Functional | Criterion (2) Q1: Does the school have air purifiers (máy lọc không khí) in enclosed spaces? | Stated |
| D2A-050 | L0034 | Functional | Criterion (2) Q2: Does the school have an air-quality monitoring station? | Stated |
| D2A-051 | L0035–L0036 | Functional | If yes: follow-up Q1 — main source of funding for these facilities. | Stated |
| D2A-052 | L0037 | Functional | If yes: follow-up Q2 — has the school ever received support from government agencies or international organizations for these facilities? | Stated |
| D2A-053 | L0038 | Functional | If yes: follow-up Q3 — key motivation or approach that enabled the school to successfully mobilize finance for these facilities. | Stated |
| D2A-054 | L0039 | Functional | If yes: follow-up Q4 (main question; may be split into sub-questions) — technical info, investment capital (if shareable), distributor info, construction time / per square metre, construction difficulties and solutions, advice on installation/construction. | Stated (marked "câu hỏi chính") |
| D2A-055 | L0041 | Functional | Criterion (3) question: how does the school monitor air quality — 3 options: (a) on-site monitoring station; (b) online air monitoring process via internet; (c) no monitoring or irregular monitoring. | Stated |
| D2A-056 | L0042–L0043 | Functional | Option 1 follow-up: monitoring process — how data is pulled from the station; how each of students, teachers, parents receives data; data update frequency; feasibility of merging data with the city's or the website's common data system; staff needed to maintain the system. | Stated |
| D2A-057 | L0044 | Functional | Option 1 follow-up: benefits and difficulties of direct monitoring (with advice if any). | Stated |
| D2A-058 | L0045 | Functional | Option 1 follow-up: what purpose the collected data usually serves next. | Stated |
| D2A-059 | L0043 | Assumption / Data | Implied intent: school station data might be integrated ("hoà dữ liệu") into a city-wide or website data system. | Stated as a question (feasibility) |
| D2A-060 | L0046, L0051 | Non-functional (UX) | Questions should, if possible, be split as small as possible so schools can answer in detail. | Tech-note, Optional ("nếu được") |
| D2A-061 | L0047–L0048 | Functional | Option 2 follow-up: monitoring process — which website(s) the school takes data from; how information is published to teachers, parents and students; data update frequency; staff needed to maintain it. | Stated |
| D2A-062 | L0049 | Functional | Option 2 follow-up: benefits and difficulties of monitoring via website (with advice if any). | Stated |
| D2A-063 | L0050 | Functional | Option 2 follow-up: what purpose the collected data usually serves next. | Stated |
| D2A-064 | L0041 | Open-question | No follow-up specified for option 3 (no/irregular monitoring). | Gap |
| D2A-065 | L0053 | Functional | Criterion (4) question: does the school have any plan for periodic respiratory health monitoring for students, or for classifying children at high risk of being affected by air pollution? | Stated |
| D2A-066 | L0054–L0055 | Functional | If yes: health-check session info — combined with or separate from the regular health check; health-check provider; cost and budget source; arrangement of time, venue and organizing staff. | Stated |
| D2A-067 | L0056 | Functional | If yes: classification of student health information — how the school defines the group of students sensitive to air pollution, per which organization's standard/recommendation. | Stated |
| D2A-068 | L0056 | Functional | If yes: whether the school's response scenario (if any) includes adaptive solutions for this sensitive group. | Stated |
| D2A-069 | L0056 | Functional | If yes: whether parents or responsible teachers know about this sensitive group, and how. | Stated |
| D2A-070 | L0056 | Data / Constraint | Implied: the platform would collect information about classification of students' health (sensitive data category) — no privacy rule stated. | Implied (gap) |
| D2A-071 | L0058 | Functional | Criterion (5) question: does the school have any regulation or guidance for students on using standard masks and wearing them correctly? | Stated |
| D2A-072 | L0059–L0060 | Functional | If yes: mask standard — against which organization's/unit's medical recommendation the school benchmarks "standard" masks. | Stated |
| D2A-073 | L0060 | Functional | If yes: whether the school recommends a specific mask brand to students. | Stated |
| D2A-074 | L0060 | Open-question | Criterion (5) follow-up is truncated mid-sentence ("nhà trường " …). Remaining questions unknown. | Incomplete |
| D2A-075 | L0061 | Open-question | Criterion (6) (ENT hygiene guidance) has a heading but no questionnaire. | Incomplete (empty) |
| D2A-076 | L0062 | Open-question | Item (*) School's current status has a heading but no definition of content/fields. | Incomplete (empty) |
| D2A-077 | L0063 | Goal | Page 3 = "Individuals and schools adapt to each air pollution response scenario" (Cá nhân và nhà trường thích ứng với từng kịch bản ứng phó với ÔNKK). | Stated |
| D2A-078 | L0063 | Stakeholder/User | "Individuals" (cá nhân) are named as an audience of Page 3 (no individual account type defined). | Stated |
| D2A-079 | L0064 | Data | Page 3 data is taken from (*) School's current status. | Stated |
| D2A-080 | L0064 | Data | (*) is compared against (**) Recommendations from the research team (Khuyến nghị từ nhóm nghiên cứu). | Stated |
| D2A-081 | L0064 | Functional | Combining (*) and (**) produces daily adaptation recommendations matched to each day's air pollution level, for each school. | Stated |
| D2A-082 | L0064 | Constraint / Role | These recommendations are regarded as an "indirect official notice" (thông báo chính thức gián tiếp). | Stated |
| D2A-083 | L0064 | Role/Permission | Schools have the right (garbled sentence) to agree to follow the recommendations without needing further permission. | Stated (garbled) |
| D2A-084 | L0064 | Open-question | (**) Research-team recommendations are never defined (no list, format, or authoring process). | Gap |
| D2A-085 | L0022, L0025, L0064 | Stakeholder/User | Actors named: school (nhà trường) account holders; BQL Website (Website Management Board); research team (nhóm nghiên cứu); other schools; individuals (cá nhân); Hanoi Department of Education and Training (Sở GD&ĐT) as source of school registry. | Stated |
| D2A-086 | L0021, L0026 | Content/Editorial | Published stories/achievements/lessons of "Đã" schools form the shareable content on Page 2. | Stated |
| D2A-087 | L0010, L0011 | Functional | Map and list are presented together (split view) — per image. | Stated + Implied by image |
| D2A-088 | Image | Functional | List panel shows a result count (cf. "181 Résultats"). | Implied (image) |
| D2A-089 | Image | Functional | Map clusters markers with counts at lower zoom levels; individual pins at higher zoom; zoom +/- control. | Implied (image) |
| D2A-090 | Image | Functional | Location search (postal code / city / country) plus "locate me" geolocation button. | Implied (image) |
| D2A-091 | Image | Functional | Each list entry has a pin icon, name, address, short descriptor line and an info (i) button for details; list entries are selectable (radio). | Implied (image) |
| D2A-092 | Image | Non-functional (tech) | Map rendered with Leaflet + OpenStreetMap tiles (attribution shown). | Implied (image) — candidate tech only |
| D2A-093 | Image | Functional | A "Need help?" chat/help widget floats over the page. | Implied (image) |
| D2A-094 | L0001–L0064 | Out-of-scope/Deferred | No feedback/complaint page, no handbook, no parent/student accounts in this draft (these appear only later [context only]). | Absence noted |

Total catalog rows: **94**.

---

## 3. Pages/modules

### Global (L0001)
- 3 main pages; login; account-based notifications.
- Account types implied: school (nhà trường); BQL Website (admin/verifier). Research team acts on reports and authors (**). No explicit public/visitor, parent, student or "individual" account, though Page 3 mentions "individuals".

### Page 1 — Home (trang chủ) (L0002–L0008)
- **Audience:** general public (implied; no login requirement stated).
- **Goal:** popularize info on ÔNKK and its effects on children's health.
- **Features/topics:**
  1. Live daily air pollution level — data source blank (L0004).
  2. "Actif carte" — interactive map of current Hanoi air pollution (L0005).
  3. Infographic — effects of air pollution on children's health (L0006).
  4. "Résumé" — summary of new policies schools are applying, with a link to Page 2 (L0007).
- **Info sources:** blank (L0008).
- **Rules:** none stated.

### Page 2 — School community map (L0009–L0062)
- **Audience:** public viewers (browsing/filtering/following stories); school account holders (updating, reporting, offering help); BQL (verifying, annotating).
- **Features:**
  - Map of Hanoi marking schools registered with Hanoi DOET (L0010).
  - Filter beside the map showing list + map (L0011, image); filter = yes/no checklist per criterion (L0012).
  - Each school point holds criteria (1)–(6) + (*) (L0013–L0020).
  - Per criterion: click to follow the story/achievement of any school that implemented it (L0021).
  - School update → BQL pending queue → verification (phone/site survey/etc.) → official publication (L0022).
  - (*) mandatory for schools (L0023); others optional, default "Chưa" (L0024).
  - "Chưa" → "Báo cáo" difficulty report in 6 categories; research team contacts (L0025).
  - "Đã" → lessons-learned entry; "offer help" button per item to "Chưa" schools (L0026).
  - Per-criterion questionnaires (§4), incl. admin note column + city-minimum-standard flag for (1) (L0031).
- **Rules:** all school info is published only after BQL confirmation (L0022, L0026); (*) mandatory (L0023); default "Chưa" (L0024); help offers scoped to the specific "Đã" item (L0026).

### Page 3 — Adaptation per scenario (L0063–L0064)
- **Audience:** individuals and schools.
- **Features:** daily, per-school adaptation recommendations matching the day's air pollution level, derived from (*) × (**).
- **Rules:** recommendations count as an "indirect official notice"; schools may follow them without further permission (garbled wording). Link to per-account notifications (L0001) is plausible but not stated.

---

## 4. Criterion questionnaires

General rules applying to every criterion (L0021–L0026): binary status "Đã"/"Chưa"; default "Chưa" when not updated; every update goes to BQL pending queue; publication after verification; "Chưa" → difficulty report (6 categories); "Đã" → lessons learned + offer-help button for that item; viewers can follow stories per item.

### Criterion (1) — Proactive response per air pollution level (L0014, L0027–L0031)
- **Heading/trigger question (L0028):** "Has [the school] published or not a proactive response to each level of air pollution?" (Đã hoặc chưa xuất bản chủ động ứng phó với từng mức độ ÔNKK). Wording likely omits the noun "kịch bản" (scenario) — see §8.
- **Branch "if published" (L0029–L0030):** the school is required to enter its response scenario (kịch bản) into the system "following this template" (như mẫu này) — template missing.
  - [note kỹ thuật] The school may adjust the **number of levels** as well as the **content of each response action for each level** (L0030).
- **Branch "if not published":** not specified (falls under general "Chưa" rules).
- **Special admin rules (L0031):** for this item only:
  - an extra **note column by BQL Website**;
  - besides confirm-then-publish, BQL **marks whether the school's action meets or does not meet the city's minimum standard** (tiêu chuẩn tối thiểu của thành phố);
  - and a **solution (giải pháp), if any**.
- **Data produced:** scenario = variable list of levels (count adjustable), each with response-action text; BQL note; BQL flag meets/does-not-meet city minimum standard; BQL solution text.
- **Completeness:** Partial — template absent; level definitions (scale, e.g. AQI bands) not given; source of "city minimum standard" not given.

### Criterion (2) — Adapted facilities (L0015, L0032–L0039)
- **Trigger questions:**
  - Q1 (L0033): "Does the school have air purifiers in enclosed spaces?"
  - Q2 (L0034): "Does the school have an air-quality monitoring station?"
- **Branch "if the answers are yes" (L0035):** ask further:
  - Q1 (L0036): "What is the main source of funding for these facilities?"
  - Q2 (L0037): "Has the school ever received support from government agencies or international organizations for these facilities?"
  - Q3 (L0038): "What was the key motivation or approach that made the school successful in mobilizing finance for these facilities?"
  - Q4 (L0039) (main question; split into several sub-questions if needed): ask about technical information of the facility; investment capital (if possible); distributor information; construction time / per square metre; difficulties in construction and solutions; advice on installation and construction.
- **Branch "no":** not specified.
- **Data produced:** purifier yes/no; station yes/no; funding source; government/international support received (y/n + details); fundraising success factors; technical specs; investment cost; distributor; construction time / m²; difficulties + solutions; advice.
- **Completeness:** Questions present; ambiguous whether follow-ups trigger when both or either answer is yes; whether follow-ups are asked per facility type; overlap of Q2 with criterion (3).

### Criterion (3) — Monitoring station or online monitoring process (L0016, L0040–L0051)
- **Trigger question (L0041):** "In what form does the school monitor air quality?" — 3 options:
  1. Has a monitoring station at school (Có trạm quan trắc tại trường);
  2. Air monitoring process via internet (Quy trình quan trắc không khí qua internet);
  3. Does not monitor air quality, or monitors irregularly.
- **Option 1 follow-ups (L0042–L0045):**
  - + Monitoring process, including: method of retrieving data from the station; each channel by which students – teachers – parents receive the data; data update frequency/freshness; feasibility of merging the data with the city's common data system or the website's; staffing needed to maintain this monitoring system.
  - + Benefits of monitoring and difficulties of direct monitoring (with advice if any).
  - + What purpose this data usually serves after collection.
  - [note kỹ thuật] (L0046): if possible, split questions as small as possible so the school can answer in detail.
- **Option 2 follow-ups (L0047–L0050):**
  - + Monitoring process, including: the website(s) the school takes data from; how information is published to each audience — teachers, parents and students; data update frequency; staffing needed to maintain this monitoring system.
  - + Benefits of monitoring and difficulties of monitoring via website (with advice if any).
  - + What purpose this data usually serves after collection.
  - [note kỹ thuật] (L0051): same as L0046.
- **Option 3:** no follow-up specified.
- **Data produced:** monitoring mode (enum of 3); per mode: data-retrieval method / source website(s); dissemination channels per audience (students/teachers/parents); update frequency; integration feasibility (option 1 only); staffing; benefits; difficulties; advice; downstream data use.
- **Completeness:** Complete for options 1–2; option 3 has no branch; mapping of the 3-option answer to the binary Đã/Chưa status is unspecified.

### Criterion (4) — Periodic respiratory health check (L0017, L0052–L0056)
- **Trigger question (L0053):** "Does the school have any plan for periodic respiratory health monitoring for students, or for classifying the children at high risk of being affected by air pollution?"
- **Branch "if yes" (L0054):**
  - + Health-check session information (L0055): is this respiratory check combined with or separate from the regular health check; the health-check provider (đơn vị khám); cost of the sessions and budget source; arrangement of time + venue + organizing staff.
  - + Classification of student health information (L0056): how the school defines the group of students sensitive to air-pollution impacts; according to which organization's standard or recommendation; whether the school's response scenario (if any) already includes adaptive solutions for this group; whether parents or responsible teachers know about this sensitive group, and by what means.
- **Branch "no":** not specified.
- **Data produced:** combined/separate flag; provider; cost; budget source; logistics (time/venue/staff); sensitive-group definition; reference standard/organization; scenario-covers-sensitive-group flag; awareness of parents/teachers + channel.
- **Completeness:** Complete as written. Note the question is broader than the heading (adds high-risk classification). Cross-link to criterion (1) scenario.

### Criterion (5) — Standard mask use guidance (L0018, L0057–L0060)
- **Trigger question (L0058):** "Does the school have any regulation or guidance for students on using standard masks and wearing masks correctly?"
- **Branch "if yes" (L0059–L0060):**
  - + Mask standard: against which organization's/unit's medical recommendation does the school benchmark standard masks; does the school recommend that students use a specific mask brand; "the school …" — **TRUNCATED** mid-sentence.
- **Branch "no":** not specified.
- **Data produced (as far as written):** reference organization for mask standard; recommended brand (if any).
- **Completeness:** INCOMPLETE — cut off at L0060; no questions about "wearing correctly" (the second half of the criterion) appear.

### Criterion (6) — ENT hygiene guidance (L0019, L0061)
- Heading only: "Has or has not got guidance for students on proper ear-nose-throat hygiene."
- **Completeness:** EMPTY — no question, branches or data.

### (*) School's current status — Hiện trạng của trường (L0020, L0023, L0062, L0064)
- Mandatory input for school accounts (L0023).
- Feeds Page 3 recommendations (L0064).
- **Completeness:** EMPTY at L0062 — no fields defined. Relationship to criteria (1)–(6) (is (*) a summary of them, or separate data such as location/size/facilities?) not stated.

### (**) Research-team recommendations — Khuyến nghị từ nhóm nghiên cứu (L0064)
- Mentioned only at L0064 as the dataset against which (*) is compared to produce daily per-school recommendations.
- Not listed among the per-school items (L0014–L0020); no section heading; no content, format, authoring or update process.
- **Completeness:** UNDEFINED.

---

## 5. Workflows

### W1 — School submission → BQL verification → publication (L0022, L0026, L0031)
1. School account holder logs in (L0001) and updates one or more items (1)–(6), (*) (L0022). (*) is mandatory (L0023); other items optional, default "Chưa" (L0024).
2. Update enters BQL Website's pending-confirmation queue (L0022).
3. BQL verifies via phone call, on-site survey, etc. (L0022).
4. For criterion (1) only: BQL adds a note, flags whether the actions meet the city's minimum standard, and a solution if any (L0031).
5. After confirmation, information is officially published on the website (L0022, L0026).
- Not stated: rejection path, edit/resubmission, notification of outcome, SLA, audit trail.

### W2 — "Chưa" → difficulty report → research-team support (L0025)
1. Item status is "Chưa" (default or declared).
2. School clicks "Báo cáo" (Report) — may be a single button (tech note) — selecting among 6 difficulty categories: Finance, Personnel, Information, Time, Facilities, Permits.
3. Optional detailed description.
4. Report goes to BQL Website.
5. Research team contacts the school to support.
- Not stated: multi-select of categories, tracking/status of reports, visibility of reports (private vs public).

### W3 — "Đã" → share lessons + offer help (L0021, L0026)
1. Item status "Đã" submitted; awaits BQL approval for publication.
2. School must fill in lessons learned to inspire/spread to other schools.
3. Published stories/achievements become followable from each criterion (L0021).
4. For each "Đã" item, the school can click "đề nghị trợ giúp" (offer help) to schools with "Chưa" on that same item only.
- Not stated: whether help offer is broadcast to all "Chưa" schools or targeted; how the matching/contact happens; whether it requires BQL mediation; whether "Đã" must be verified before offering help.

### W4 — Daily recommendations (L0063–L0064, L0001)
1. Inputs: (*) School's current status + (**) research-team recommendations + that day's air pollution level (implied by L0004 live data).
2. System combines them to produce an adaptation recommendation for each school for each day.
3. Recommendation is an "indirect official notice"; schools may follow without further permission.
4. Delivery: on Page 3; likely via per-account notifications (L0001) — not explicitly linked.
- Not stated: algorithm/rules, timing, channel, audience "individuals".

---

## 6. Entities & data fields implied

| Entity | Fields (refs) |
|---|---|
| **Account / User** | account type (school; BQL implied; research team implied); login credentials (L0001); notification subscription (L0001) |
| **School (điểm trường)** | name/location for map (L0010); DOET registration (L0010); account owner (L0022); (*) current status — mandatory (L0023, fields undefined L0062) |
| **CriterionStatus** (per school × criterion 1–6) | status Đã/Chưa, default Chưa (L0024); verification state pending/confirmed/published (L0022); lessons learned text (L0026); story/achievement (L0021) |
| **ResponseScenario** (criterion 1) | levels[] (count adjustable), each with response actions text (L0030); BQL note (L0031); meets city minimum standard flag (L0031); BQL solution (L0031) |
| **FacilityInfo** (criterion 2) | has purifiers in enclosed spaces (L0033); has monitoring station (L0034); main funding source (L0036); govt/intl support received (L0037); fundraising success factors (L0038); technical specs, investment, distributor, construction time per m², difficulties & solutions, advice (L0039) |
| **MonitoringInfo** (criterion 3) | mode ∈ {on-site station, online via internet, none/irregular} (L0041); data retrieval method / source website(s) (L0043, L0048); dissemination per audience (students, teachers, parents) (L0043, L0048); update frequency (L0043, L0048); integration feasibility (L0043); staffing (L0043, L0048); benefits; difficulties; advice (L0044, L0049); downstream data use (L0045, L0050) |
| **RespiratoryHealthCheck** (criterion 4) | combined/separate with regular check; provider; cost; budget source; time/venue/staff (L0055); sensitive-group definition; reference standard organization; scenario covers group; parents/teachers aware + how (L0056) |
| **MaskGuidance** (criterion 5) | reference organization for mask standard; recommended brand (L0060); … truncated |
| **ENTHygieneGuidance** (criterion 6) | undefined (L0061) |
| **DifficultyReport** | school; criterion (implied: per "Chưa" item); category ∈ {Finance, Personnel, Information, Time, Facilities, Permits} (L0025); optional description (L0025); handled by BQL / research team |
| **HelpOffer** | offering school; criterion (only that item); target "Chưa" schools (L0026) |
| **Follow** | user; school story/achievement; criterion (L0021) — "theo dõi" may mean view or subscribe |
| **ResearchRecommendation (**)** | undefined (L0064) |
| **DailyRecommendation** | school; date; air pollution level; recommendation text; official-notice status (L0064) |
| **AirQualityReading** | daily/live pollution level for Hanoi (L0004, L0005); source TBD |
| **PolicySummary / Infographic content** | Page 1 editorial content (L0006, L0007) |

---

## 7. Image analysis (D2_proposal_drafts__image1.png, referenced at L0011)

### Full description
A screenshot (approx. 1700×1800 px) of a desktop web page in **macOS Safari**, from the French parcel-delivery site **mondialrelay.fr** (Mondial Relay pick-up point / locker locator), used by the author as a UI reference for "filter + list + map".

**Browser chrome (top):** sidebar toggle, back arrow; pinned-tab favicons (a Notion "N" icon, a green circular icon, a small figure icon, a UN-emblem-like icon, a multicolour circular icon); "»"; a tab with a Google Docs icon titled **"Air pollution for…"**; the active tab **"mondialrelay.fr"** with a padlock and "…" button; download, share, "+" and tab-overview icons.

**Search/filter bar (top of page):**
- Text field labelled **"Code postal :"** containing **"31400"**.
- Text field labelled **"Ville :"** (empty).
- Dropdown showing **"France"**.
- Filled maroon button **"Trouver"** (Find).
- Outlined maroon button **"Se localiser"** (Locate me) with a crosshair/target icon.

**Left panel — results list (scrollable, grey background):** each entry has a grey radio circle (select), a pink map-pin icon containing a locker glyph, a bold maroon uppercase name (truncated), a grey price badge, address lines, a QR-code icon with text, and a circled "i" info icon. Transcription:
1. **LOCKER LAVERIE GTI 31400 TOULOU** — badge **6,99 €** — 13 RUE DU GENERAL BARES / 31400 TOULOUSE — "Plus besoin d'imprimer l'étiquette, le QR code suffit" (No need to print the label, the QR code is enough).
2. **LOCKER LA BALEINE BLEUE 31400 T** — **6,99 €** — 72 ROUTE DE NARBONNE / 31400 TOULOUSE — same QR line.
3. **LOCKER LAVERIE WASHOUSE 31400 T** — **6,99 €** — 86 BIS ROUTE DE NARBONNE / 31400 TOULOUSE (QR line cut off).
- Footer of list: **"181 Résultats"** (181 results).

**Right panel — map:** OpenStreetMap tiles of Toulouse and suburbs, with a **"+" / "−" zoom control** (top-left). **Cluster markers** (maroon circles with white counts): 4, 7, 11, 2, 29 (city centre), 4, 6, 10, 4, 6, 4, 5, 4, 2, 2 and a partial 2 at the left edge. **Individual pink pin markers** with locker glyph near Balma and Saint-Orens-de-Gameville. Place labels visible: Toulouse, Blagnac, Lalande, Ginestous, Les Izards, (Croix-Daurade, partial "Co…"), Sept Deniers, Matabiau, Faubourg Bonnefoy, Soupetard (partially obscured), Vidailhan, Balma, Pin-Balma, Montrabé, Saint-Cyprien, Arènes, Côte Pavée, Croix de Pierre, Le Mirail, Saint-Agne (partial), Rangueil, Montaudran, Quint-Fonsegrives, Ramonville-Saint-Agne, Saint-Orens-de-Gameville (partly hidden by a pin), Auzeville-Tolosane, Vieille-Toulouse, Portet-sur-Garonne, Castanet-Tolosan, Labège, Vigoulet-Auzil, Lacroix-Falgarde, Péchabou (partial); road labels "M 4", "D 4", ring-road exit numbers (12–38, "31a", "19a"); an airplane icon. Attribution: **"Leaflet | © OpenStreetMap"** (rest cut off, presumably "contributors").
- Floating help bubble: **"Avez-vous besoin d'aide?"** (Do you need help?) and a pink round chat button.

**Bottom bar:** **"Montant"** (Amount) on the left and **"6,99"** (cut off) on the right.

**Legend:** none visible. **Checklist / yes-no filter:** none visible.

### Implied requirements (from image; not stated in text)
- Split layout: filterable **list panel + map panel** side by side, list items ↔ map markers (D2A-087).
- **Result count** displayed (D2A-088).
- **Marker clustering** with counts at low zoom; individual pins at high zoom; zoom controls (D2A-089).
- **Location search** (postal code / city / country) and **"locate me"** geolocation (D2A-090).
- List cards with icon, name, address, short descriptor (cf. QR line → could be status/achievement line), **info/details button**, selection control (D2A-091).
- Candidate map stack: **Leaflet + OSM** (D2A-092) — with OSM attribution obligation.
- Optional **help/chat widget** (D2A-093).
- Elements irrelevant to AirConnect: price badges, "Montant" total, QR/label text, country dropdown "France".
- Important mismatch: the text says the filter is a **yes/no checklist on criteria (1)–(6)** (L0012), but the image shows only a **geographic search**, so the image illustrates layout, not filter content.

---

## 8. Internal inconsistencies, ambiguities, gaps, truncations

1. **Criterion (5) truncated** mid-sentence at L0060 ("…nhà trường "); the "wearing correctly" part of the criterion has no question.
2. **Criterion (6) empty** (L0061) — heading only.
3. **(*) empty** (L0062) although it is the only mandatory item (L0023) and the main input to Page 3 (L0064).
4. **(**) undefined** — referenced only at L0064; not in the criteria list (L0014–L0020) and has no section.
5. **Template missing** — "như mẫu này" (L0030); confirmed no table/image in the .docx Part A.
6. **Blank sources** — Page 1 live-data source (L0004) and information sources (L0008).
7. **Criterion (1) wording** — "xuất bản chủ động ứng phó" lacks an object (likely "kịch bản"); L0030 confirms it is a scenario (kịch bản). Pollution "levels" (mức độ) are not defined (scale/thresholds), and schools may change the number of levels (L0030), making cross-school comparison and the "city minimum standard" check (L0031) harder.
8. **"City minimum standard"** (L0031) — no reference to which standard exists or who sets it.
9. **Binary status vs richer answers** — status is Đã/Chưa (L0024–L0026) and the filter is yes/no (L0012), but criterion (2) has two sub-questions and criterion (3) has three options; mapping to Đã/Chawa is not defined (e.g. is option 3 = "Chưa"? is one of purifier/station enough for "Đã"?).
10. **Criterion (2) trigger ambiguity** — "Nếu các câu trả lời là có" (L0035): all answers yes, or any yes? Follow-ups refer to "these facilities" jointly.
11. **Overlap (2) vs (3)** — monitoring station asked in criterion (2) Q2 (L0034) and in criterion (3) option 1 (L0041).
12. **Criterion (3) heading vs options** — heading (L0016) lists station or online process; question adds third option (none/irregular) with no follow-up.
13. **Criterion (4) heading vs question** — heading is "periodic respiratory health check"; question also covers classifying high-risk children (L0053, L0056).
14. **Default "Chưa" conflates "not done" with "not reported"** (L0024); this affects map filters, difficulty-report eligibility and help offers. [Context only: later drafts distinguish "chưa triển khai hoặc chưa cập nhật", L0137.]
15. **Scope of map (L0010)** — "schools registered with Hanoi DOET" could mean all officially registered schools (pre-populated) or only schools that registered on the platform; source of school list/coordinates not given.
16. **"Đề nghị trợ giúp" (L0026)** — Vietnamese can mean "offer help" or "request help"; context (a "Đã" school toward "Chưa" schools) suggests offering help — mechanism unspecified.
17. **"Theo dõi" (L0021)** — could mean "view/read" or "subscribe/follow" (with notifications) — unclear.
18. **Verification path** — no rejection/correction path; unclear whether "Chưa" updates and difficulty reports also need verification; L0026 says "Đã" items wait for approval.
19. **Garbled final sentence (L0064)** — "và các quyền có trường đồng thuận làm theo mà không phải xin phép thêm" — likely "the schools have the right to agree to follow without further permission"; legal meaning of "indirect official notice" unclear (who issues it, authority).
20. **"Individuals" (cá nhân) on Page 3 (L0063)** but no individual account type or individual-facing feature is defined; recommendations are "for each school".
21. **Notifications (L0001)** — what triggers them (verification result, help offer, daily recommendation, research-team contact) is not stated.
22. **Roles** — "BQL Website" and "research team" (nhóm nghiên cứu) are both named; whether they are the same group is unclear (L0025).
23. **Sensitive data** — criterion (4) collects health-classification info about students (L0056); no privacy/consent/visibility rule (public publication rule of L0022 would apply by default).
24. **Image vs text** — image shows geographic search, not a criteria checklist (L0011 vs L0012); no legend for status colours.
25. **Typos/artefacts** — "các thức" (L0048); stray "]" (L0046, L0051); French "Actif carte", "Résumé" (L0005, L0007); trailing space at L0018.
26. **Page count** — 3 pages here (L0001) vs 4 pages in later drafts [context only: L0087].

---

## 9. Claims to verify externally (list only)

1. Whether Hanoi DOET (Sở GD&ĐT Hà Nội) publishes a usable school registry (names, addresses, coordinates) (L0010).
2. Existence and content of a "city minimum standard" (tiêu chuẩn tối thiểu của thành phố) for school responses to air-pollution levels in Hanoi (L0031).
3. The official air-pollution level scale(s) applicable in Vietnam/Hanoi (e.g. VN_AQI bands) to define "mức độ ÔNKK" (L0014, L0030, L0064).
4. Available live air-quality data sources for Hanoi suitable for Page 1 (L0004) and feasibility of integrating school station data into a city data system (L0043).
5. Medical/organizational standards for "standard-compliant masks" for children (L0060).
6. Standards/recommendations for defining students sensitive to air pollution (L0056).
7. Medical basis for ENT hygiene guidance as an air-pollution adaptation measure (L0019).
8. Effectiveness of air purifiers in enclosed school spaces (L0033).
9. Whether a non-governmental platform's recommendations can legitimately be described as an "indirect official notice" that schools may follow without permission (L0064).
10. Whether schools in Hanoi actually receive government or international-organization support for such facilities (L0037).
11. Licensing/attribution requirements for Leaflet + OpenStreetMap if used (image).

---

## 10. Glossary

| Term (VN / other) | Meaning |
|---|---|
| ÔNKK (ô nhiễm không khí) | Air pollution |
| Trang chủ | Home page (Page 1) |
| Actif carte (FR) | "Active map" — interactive map |
| Résumé (FR) | Summary |
| Sở Giáo dục Đào tạo (Sở GD&ĐT) Hà Nội | Hanoi Department of Education and Training |
| Điểm trường | School point/location on the map |
| BQL Website (Ban quản lý Website) | Website Management Board — admin/verifier |
| Nhóm nghiên cứu | Research team (provides support and (**) recommendations) |
| Chủ tài khoản là nhà trường | School account holder |
| Mục chờ xác nhận | Pending-confirmation queue |
| Khảo sát thực tế | On-site (field) survey |
| Công bố chính thức | Official publication |
| Đã / Chưa | Done (yes) / Not yet (no) — item status |
| Báo cáo (khó khăn) | Report (difficulties) |
| Tài chính, nhân sự, thông tin, thời gian, cơ sở vật chất, giấy phép | Finance, personnel, information, time, facilities, permits — the 6 difficulty categories |
| Đề nghị trợ giúp | Offer (or request) help — here: offer help to "Chưa" schools |
| [note kỹ thuật] | Technical note (author's note to developers) |
| Kịch bản ứng phó | Response scenario/plan |
| Mức độ ÔNKK | Air pollution level |
| Tiêu chuẩn tối thiểu của thành phố | City's minimum standard |
| Cơ sở vật chất | Facilities/infrastructure |
| Máy lọc không khí | Air purifier |
| Trạm quan trắc (chất lượng không khí) | (Air-quality) monitoring station |
| Quan trắc qua mạng / qua internet | Online monitoring (using data from websites) |
| Hoà dữ liệu | Merge/integrate data |
| Kiểm tra sức khỏe hô hấp định kỳ | Periodic respiratory health check |
| Nhóm (học sinh) nhạy cảm | Sensitive (high-risk) student group |
| Khẩu trang đạt chuẩn | Standard-compliant mask |
| Vệ sinh tai mũi họng | Ear-nose-throat (ENT) hygiene |
| (*) Hiện trạng của trường | School's current status (mandatory) |
| (**) Khuyến nghị từ nhóm nghiên cứu | Research-team recommendations |
| Thông báo chính thức gián tiếp | Indirect official notice |
| Cá nhân | Individuals |
| Bài học | Lessons learned |
