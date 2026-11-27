# DASH — Requirement candidates: personal dashboard (module M6)

Working input for the requirements register (area `DASH`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.3
(*personal dashboard*, *linked school*, *daily recommendation*,
*research-team recommendations*, *research team*, *alert*, *response
scenario*, *pollution level*, *nearest station*, *VN_AQI*, *US AQI*,
*interim source*, *school situation*, *general user*, *school
representative*, *staff*, *editor*, *moderator*, *operator*, *administrator*,
*demonstrator*, *sample data*). Source terms are quoted only where the
statement is about that term: "Trang 1 (Dashboard) / Dashboard cá nhân hóa"
(→ *personal dashboard*), "trường liên kết / trường mà họ liên kết" (→
*linked school*), "khuyến cáo sức khỏe" (health advice), "kịch bản ứng phó với
từng mức độ ô nhiễm" (response scenario per pollution level), "Khuyến nghị
hàng ngày" (→ *daily recommendation*), "(**) Khuyến nghị từ nhóm nghiên cứu"
(→ *research-team recommendations*), "Hiện trạng trường" (→ *school
situation*), "thông báo" (notification), "cảnh báo / vượt ngưỡng" (alert /
exceeds threshold), "thông báo chính thức gián tiếp" (indirect official
notice), "tài khoản Student / School" (→ *general user* / *school
representative*), "Ban quản lý / admin" (→ precise staff role). Glossary "Do
not use": *Student (account)* → *general user*; *Trang 0–4* → module names;
*real-time air quality* → hourly; *air quality "at the school"* → *nearest
station*; *official portal* → independent platform.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §2). D2 Part A (`L0001–L0064`) is the earliest brainstorm — **its "Page 3"
(`D2:L0063–L0064`) is the daily per-school adaptation page, not the handbook**
(`A2` §3, HBK-C80); D2 Part B (`L0065–L0273`) is intermediate; D3 is the
baseline for data — its §3.2 "Khuyến nghị hàng ngày" (`D3:L0093–L0100`) is
**Group 3 = Priority 3, not highlighted** (`A4` §1); D4 is a superseded
cross-sector vision; the v0 prototype (`D4:L0003`, `A5` §9) is a UI reference
only. A6 facts are external constraints verified 2026-11-23.

**D1 yellow edits touching this area** (`A3` §2, §3 rows 6–10): `D1:L0026`
(Trang 0 = Home), `D1:L0027` (Trang 1 = Dashboard, role-based redirect),
`D1:L0028` (student dashboard: notifications, *daily* indices for the linked
school, measures proposed by the school and the system), `D1:L0029` (school
dashboard: list of linked students; track / update / propose measures),
`D1:L0030` (admin page), the account-type labels in `D1:L0025`. The words
"bằng email hoặc tin nhắn,.." in `D1:L0025` are a D1-only addition left
**unshaded**; the per-account notification system itself is baseline
(`D2:L0296`). **Every other D1 line quoted below is baseline.** The core
dashboard text `D1:L0134–L0139` is baseline (= `D2:L0399–L0404`).

D1 ↔ D2 Part C equivalences used below (content identical unless flagged):
`D1:L0016`=`D2:L0289`; `L0020`=`L0291`; `L0038`=`L0305`; `L0041`=`L0308`;
`L0048`=`L0315`; `L0049`=`L0316`; `L0127`=`L0392`; `L0130`=`L0395`;
`L0132`=`L0397`; `L0133`=`L0398`; `L0134–L0139`=`L0399–L0404`;
`L0142–L0144`=`L0407–L0409`; `L0146`=`L0411`; `L0172`=`L0437`;
`L0196–L0197`=`L0461–L0462`; `L0201`=`L0466`; `L0208`=`L0473`;
`L0215`=`L0480`; `L0217`=`L0482`; `L0244–L0248`=`L0509–L0513`;
`L0281`=`L0546`. Part B counterparts (reworded): `D2:L0080` (objective),
`L0087` (notification system), `L0088` (home personalised), `L0095` (home
only when signed out), `L0101` (AQI daily), `L0182` (dashboard content in one
sentence), `L0183–L0184` (disclaimers; "rất sát" = *very* closely
personalised, softened to "khá sát" in C/D1), `L0186–L0190` (school account,
tracking on Trang 1), `L0216` (research team), `L0248–L0252` (standards),
`L0254` (notification-system cost), `L0264` (UNDP evidence-based
recommendations). Lineage (`A3` §1): Part A has the daily per-school
recommendation as a page of its own (`D2:L0063–L0064`); Part B moves it into
the signed-in dashboard (`D2:L0182`).

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* / *Conflicts with
DEC-x* / *No decision yet*; where no DEC applies but an approved constraint
does (`CON-004`, `CON-007`, `CON-008`), the constraint is named in the same
pattern. "V&S" = Vision & Scope v1.3 (approved). V&S §4.1 describes M6 as
"For a signed-in user linked to a school: air quality near the school, health
advice and response scenarios by pollution level, alerts. Uses sample
recommendations in this release", citing `DEC-004`, `DEC-009`; rows matching
it are marked *Consistent with DEC-004* and the Notes say "V&S §4.1 M6".
BR-006 (V&S §2.1: "daily guidance adapted to the current air quality and to
their school's situation") is the business requirement of this area; BR-001
is shared with M1.

Agreed requirements of areas `ACC`, `SCH`, `SUB`, `MAP`, `AQ`, `HOME`, `HBK`,
`FBK` are referenced by ID and not restated — in particular FR-ACC-002 (only
signed-in users use a personal dashboard), FR-ACC-009 / FR-ACC-010 (at most
one optional linked school, changeable), FR-ACC-011 / FR-ACC-027 (linked
school shown to no one, not to school representatives), FR-ACC-016 (roles add
to general user), FR-ACC-032 (test accounts), FR-SCH-019 (school situation
staff-only, used for daily recommendations, never public), FR-SCH-024/025
(demonstrator real schools, live-demo data deleted), FR-MAP-022 (school page
nearest station), FR-MAP-025 (only verified information), FR-MAP-026 ("Link
this school"; highlight for the user only), FR-MAP-027 ("My school"),
FR-AQ-003/004/006 (US AQI labelling, levels, attribution), FR-AQ-008 (hourly),
FR-AQ-012/013 (time; no "live"), FR-AQ-014/015/017 (nearest station, type,
distance, > 10 km warning, nothing "at the school"), FR-AQ-019 (city
headline), FR-AQ-020/021 (out-of-date and "No recent data"), FR-AQ-023/024
(history charts and forecasting deferred), FR-AQ-025/026/027 (health texts
per index; CON-008 consistency), FR-HOME-002/003/004/006 (landing on the
dashboard; home reachable and not personalised; "Dashboard" navigation with
"My school" and staff tools), FR-HOME-014 (home banner from the fourth
level; none on out-of-date data), FR-HBK-025 (scenario templates deferred),
FR-FBK-021/024 ("My reports"). Overlaps with other candidate files are marked
"= AQ-Cnn / HOME-Cnn / …".

Questions moved to `DASH` by agreed areas (all carried in §3):
- ACC §1.9: "Where does a person land after sign-in; can they still open the
  public home?" (`HOME`, `DASH`) → answered by DEC-052 / FR-HOME-002–003;
  residual Q20, Q21 (with HOME Q01, ACC Q15).
- SCH §2.8: "Which schools can a general user choose as linked school?" → Q17.
- SUB §3.8: "Where the representative submits and tracks (map module vs
  dashboard, `D1:L0027–L0029`)" (`MAP`, `DASH`) → answered by DEC-040 /
  FR-MAP-027; residual Q20 (DASH-C12, C66).
- AQ §5.8: "Alert thresholds, channel, repeat rules; the 06:00 daily job
  (`D3:L0097–L0100`)" (`DASH`, `NOTIF`) → Q07–Q14 (with AQ Q14, Q15).
- AQ §5.8: "What a signed-in user without a linked school sees" → Q16 (with
  AQ Q24).
- HOME §6.8: "Dashboard content, alerts" (`DASH`, `NOTIF`) → this whole file.

---

## 1. Candidates

### 1a. Purpose and audience

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C01 | Overall objective: support Hanoi schools in reducing the impact of air pollution on children's health through information transparency, sharing good practices and **data-based adaptation recommendations**. | `D2:L0289` (baseline), `D1:L0016`, `D2:L0080` (B); A1 `D1-017` | Consistent with DEC-004 | BR-006. D1 yellow adds only "đặc biệt là học sinh…" (`A3` §2). |
| DASH-C02 | Air-quality information should be checked with the same importance as the weather, for young people, children and the adults around them. | `D2:L0291` (baseline), `D1:L0020`, `D2:L0082` (B) | Consistent with DEC-004 | BR-001 is mapped to M1 **and** M6 (V&S §2.1). Basis for a daily-habit dashboard. |
| DASH-C03 | The "Student" account is for everyone concerned — pupils, school staff, teachers, parents; it is the main account and the one the personal dashboard belongs to. | `D2:L0392`, `D2:L0397` (baseline), `D1:L0127`, `D1:L0132`, `D2:L0175`, `D2:L0180` (B); A1 §4 | Consistent with DEC-010 | = *general user*; 16+ only (DEC-013) — pupils under 16 have no dashboard (V&S risk 8). The platform does not know whether the user is a parent, pupil or staff member (DEC-020): see C60, Q25. |
| DASH-C04 | Earliest draft: the adaptation page is for "individuals and schools" adapting to each pollution response scenario. | `D2:L0063` (A); A2 `D2A-077`, `D2A-078` | Consistent with DEC-004 | **Part A only.** Names schools as an audience of the recommendations, besides individuals; M6 is for individual signed-in users (V&S §4.1). Q01, Q25. |
| DASH-C05 | Personalising air-quality information at the level of a school or its surroundings needs more demanding data; this is the basis of the home and of the personalised dashboard after sign-in. | `D2:L0473` (baseline), `D1:L0208`; A1 `D1-181`; A3 R15 | Consistent with DEC-009 | = MAP-C78. Resolved as nearest station + distance (DEC-009, DEC-048). |

### 1b. Landing, layout and links

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C06 | After sign-in, the general user no longer sees the normal home but a dashboard personalised for each account. | `D2:L0399` (baseline), `D1:L0134`, `D2:L0182` (B); A1 `D1-125` | Consistent with DEC-052 | = HOME-C18. Landing kept (FR-HOME-002); "no longer sees the home" replaced — the home stays reachable (FR-HOME-003). |
| DASH-C07 | The home is shown only when not signed in; signed-in users see their dashboard instead. | `D2:L0305` (baseline), `D1:L0038`, `D2:L0095` (B); A1 `D1-044` | Superseded by DEC-052 | = ACC-C04. FR-HOME-003. |
| DASH-C08 | After sign-in, users are redirected to a personalised dashboard **matching their role** (student, school, admin). | `D1:L0027`; A1 `D1-028`; A3 §3 row 7, R1, R2 | Superseded by DEC-052 | **D1 proposal.** = ACC-C08, MAP-C60, SUB-C85. One personal dashboard that **links** to "My school" and staff tools by role (DEC-052, DEC-040, DEC-010). Residual: Q20. |
| DASH-C09 | When the user has an account, the home itself is personalised to the school linked to the account. | `D2:L0297` (baseline), `D2:L0088` (B); A3 §3 row 6, R1 | Superseded by DEC-052 | = ACC-C05, AQ-C62. Personalisation moves to the dashboard (FR-HOME-004). |
| DASH-C10 | Without sign-in, home information is not personalised by area; only the most general information is shown. | `D2:L0316` (baseline), `D1:L0049`, `D2:L0104` (B) | Consistent with DEC-052 | Implies area/school personalisation belongs to the signed-in view. |
| DASH-C11 | The dashboard is "Trang 1" (Page 1), which also numbers the home in the detailed guide. | `D1:L0027`, `D1:L0037`, `D1:L0134`, `D1:L0144`; A1 §8 #1; A3 R1 | Superseded by DEC-004 | Module names replace page numbers (glossary *module*, "Do not use" Trang 0–4). |
| DASH-C12 | On "Trang 1", after signing in with the school account, the website shows the number of updates the school has sent, their approval state and the updates not yet approved. | `D2:L0411` (baseline), `D1:L0146`, `D2:L0409`, `D1:L0144`, `D2:L0188`, `D2:L0190` (B); A1 `D1-137` | Consistent with DEC-040 | = ACC-C24. Tracking lives in "My school" (FR-MAP-027), reached from the personal dashboard (FR-HOME-002). Borderline SUB. |
| DASH-C13 | In the school account the website has only two functions on two pages: update progress (Trang 2) and track approval (Trang 1). | `D2:L0407–L0409` (baseline), `D1:L0142–L0144`, `D2:L0186–L0188` (B); A3 R4 | Superseded by DEC-040 | One account with roles (DEC-010); the representative's tasks are grouped in "My school" (DEC-040). |
| DASH-C14 | The person in charge should mainly use the Student account to interact as a user, and switch to the School account only for official updates. | `D2:L0395` (baseline), `D1:L0130`, `D2:L0178` (B); A1 `D1-118` | Superseded by DEC-010 | One sign-in, roles add to general user (FR-ACC-012, FR-ACC-016): a representative also has a personal dashboard. Whose linked school: Q19. |

### 1c. Linked school and air quality

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C15 | The account is linked to a school, and the dashboard's air-quality content is for that linked school. | `D2:L0400` (baseline), `D1:L0135`, `D1:L0028`, `D2:L0182` (B); A1 §4 Student, §8 #19 | Consistent with DEC-020 | = ACC-C33. Link optional, at most one, changeable (FR-ACC-010); set from the school page (DEC-041, FR-MAP-026). How the link is created is undefined in the sources (A1 #19): Q17. |
| DASH-C16 | A user's personal information, **including the linked school**, is never displayed and cannot be requested or looked up in any form. | `D2:L0392` (baseline), `D1:L0127`; A1 `D1-112` | Consistent with DEC-011 | FR-ACC-011, FR-ACC-027. The dashboard is visible to its owner only (inference). |
| DASH-C17 | The dashboard shows the **hourly** air-pollution level **at the school** linked to the account. | `D2:L0400` (baseline), `D1:L0135`, `D2:L0182` (B); A1 `D1-126` | Superseded by DEC-009 | = AQ-C43, SCH-C25. "Hourly" kept (FR-AQ-008); "at the school" `Rejected` → nearest station with name, type, distance, > 10 km warning, source / index / time (FR-AQ-014, FR-AQ-015, FR-AQ-017, FR-MAP-022). |
| DASH-C18 | The student dashboard follows air-pollution indices **reported daily** for the linked school. | `D1:L0028`; A1 `D1-029`, §8 #2; A3 §3 row 8, R6 | Superseded by DEC-009 | **D1 proposal.** = AQ-C42. Conflicts with "hourly" (`D1:L0135`); hourly decided (FR-AQ-008). |
| DASH-C19 | Air-quality data is "real-time", refreshed every 10–15 minutes. | `D3:L0012`, `D3:L0017` [Y]; `D1:L0019` (D1 proposal) | Superseded by DEC-009 | Hourly; never described as "live" or "real-time" (FR-AQ-013). Existing dashboard card is titled "Live Air Quality" (§4). |

### 1d. Health advice

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C20 | The dashboard shows the related health advice ("những khuyến cáo sức khỏe liên quan"). | `D2:L0401` (baseline), `D1:L0136`, `D2:L0182` (B); A1 `D1-127` | Consistent with DEC-047 | = AQ-C81. Per level: VN_AQI → MoH / CV 5095 draft-labelled advice (FR-AQ-025); US AQI → EPA description (DEC-051, FR-AQ-026; all values in the demonstrator). "Related" to what (level only, or also the school): Q06. V&S §4.1 M6. |
| DASH-C21 | Next to the AQI value, a short explanation answers "At this pollution level, what should children be careful about?". | `D2:L0315` (baseline), `D1:L0048`, `D2:L0103` (B) | Consistent with DEC-047 | **Home** statement (= AQ-C80); the dashboard may reuse the same per-level text (FR-AQ-025/026). Q06. |
| DASH-C22 | Expertise in children's respiratory health is needed so that the website's recommendations do not mislead, cause panic or exceed the limits of community advice. | `D2:L0480` (baseline), `D1:L0215`; A1 `D1-188` | Consistent with CON-007 | = AQ-C83. Applies to health advice, scenarios and daily recommendations. |
| DASH-C23 | The home's air-quality and infographic sections are not yet published because the team lacks official data and expert advice. | `D2:L0308` (baseline), `D1:L0041`; A1 §8 #3 | Consistent with CON-007 | A1 #3: the dashboard relies on the same data and expertise but its status is not stated. DEC-004 consequence: sample / draft, labelled. |
| DASH-C24 | Ministry of Health (Cục Phòng bệnh, 04/12/2025) advice per AQI band: 101–150 pupils may be outdoors but reduce prolonged strenuous exercise; from 101 saline nose rinse and gargling; 201–300 sensitive groups incl. children avoid outdoor activity and wear PM2.5-filtering masks; ≥ 301 for 3 consecutive days consider suspending or adjusting school schedules. | A6 Items 9, 10 (checking `D1:L0138`, `D2:L0060`) | Consistent with DEC-047 | **A6-only fact** (anchored at the lines A6 checked). = AQ-C85. DEC-047 bases the VN_AQI advice on it; candidate source for scenarios (Q01) and the 101 alert threshold (Q09). |
| DASH-C25 | The team cannot build alone a medical standard for children's respiratory health or a technical standard for air-quality monitoring; it can compile and propose, but validating that content is safe for a public platform is beyond its authority. | `D2:L0509–L0513` (baseline), `D1:L0244–L0248`, `D2:L0248–L0252` (B); A1 `D1-204` | Consistent with CON-007 | Applies to every M6 text. |

### 1e. Response scenarios

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C26 | The dashboard shows "the response scenarios for each pollution level that the school should apply". | `D2:L0402` (baseline), `D1:L0137`, `D2:L0182` (B); A1 `D1-128` | No decision yet | = AQ-C81, HBK-C81. V&S §4.1 M6 lists "response scenarios by pollution level". **Whose scenarios** — generic platform scenarios, the linked school's own group-1 scenario, or research-team recommendations — is not stated: Q01. Glossary *response scenario* = a school's own plan (group 1), which this sentence does not mean literally. |
| DASH-C27 | The student dashboard also shows the measures that the school and the system propose to respond to the current situation. | `D1:L0028`; A1 `D1-030`, §8 #22 | No decision yet | **D1 proposal.** Two origins: "nhà trường" (school) and "hệ thống" (system). A1 #22: no school data entry for scenarios exists beyond the progress form. Q01, Q23. |
| DASH-C28 | There is currently no mandatory regulation or minimum standard for schools' response scenarios. | `D2:L0403` (baseline), `D1:L0138`, `D2:L0183` (B); A1 `D1-130` | Conflicts with CON-008 | = AQ-C06, SUB-C74. Outdated since Dec 2025 (A6 Item 9). Any dashboard text repeating it must be dropped. |
| DASH-C29 | Hanoi directives CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (Dec 2025): limit outdoor activities when VN_AQI is "Xấu" (≥ 151) or worse; at ≥ 301 schools suspend or adjust study time; staff monitor VN_AQI on moitruongthudo.vn. | A6 Item 9 (checking `D1:L0138`, `D2:L0031`, `D1:L0247`) | Consistent with CON-008 | **A6-only fact.** Generic scenarios and recommendations must not contradict it (FR-AQ-027). The levels are VN_AQI; the demonstrator has US AQI only (DEC-044): Q02. |
| DASH-C30 | A minimum standard for school pollution-response scenarios is needed from experts; the team cannot build it. | `D2:L0512` (baseline), `D1:L0247`, `D2:L0251` (B); A1 `D1-204` | Consistent with CON-007 | Any platform-proposed scenario is advice pending expert review. |
| DASH-C31 | A school that has published a response scenario enters it with a template; it may adjust the number of levels as well as the action for each level. | `D2:L0030` (A); A2 | Superseded by DEC-027 | **Part A only.** The group-1 template is `Deferred` (DEC-027): a school's scenario exists only as status, note and attachments (DEC-034). Levels set per school vs VN_AQI levels: Q02 (= AQ Q27). |
| DASH-C32 | For group 1 only, the website board marks whether the school's scenario meets the city's minimum standard. | `D2:L0031` (A); A6 Item 9 | Superseded by DEC-032 | **Part A only.** Internal moderator note, never public — so never shown on a dashboard. |
| DASH-C33 | The resource centre holds response-scenario templates. | `D3:L0118`; A4 | Superseded by DEC-063 | Templates `Deferred` (FR-HBK-025). A possible home for generic platform scenarios once built: Q01. |
| DASH-C34 | Solution group 1 is the school's "pollution-level response scenario" (data table `proactive_response_protocols`). | `D1:L0069`, `D2:L0014` (A), `D3:L0046` [Y]; A1 §10 | Consistent with DEC-007 | A1 §10: "kịch bản ứng phó" is both a solution group and dashboard content. Only a verified group-1 status / note / attachment could be shown (FR-MAP-025). Q01. |

### 1f. Daily recommendations

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C35 | Formula: daily recommendation = school situation + research-team recommendations + current AQI. | `D3:L0093–L0095`; A4 `D3-084`, §5 | Consistent with DEC-024 | = AQ-C77, SCH-C56. Glossary *daily recommendation*. Meaning of "+" (rule / template merge) unstated (A4 §5): Q03. Sample in the demonstrator (DEC-004). D3 Priority 3, not highlighted. |
| DASH-C36 | One purpose of the school situation is to generate personalised recommendations. | `D3:L0067`; A4 `D3-061` | Consistent with DEC-024 | = SCH-C55. FR-SCH-019. Staff-only (Q05). |
| DASH-C37 | School-situation items available as inputs: classrooms with an air purifier; monitoring method (on-site / online / none); indoor exercise facilities; written AQI policy; number of pollution-sensitive pupils; difficulties and support needs. | `D3:L0057–L0063`; A4 | Consistent with DEC-024 | Several items are sensitive or staff-only (DEC-011, DEC-031). Which items drive which advice: Q03, Q05. None exist for real schools in the demonstrator (DEC-025). |
| DASH-C38 | Research-team recommendations are an input; they come from a "research team" and are never defined (no list, format or authoring process). | `D3:L0095`, `D2:L0064` (A); A2 `D2A-080`, `D2A-084`; A4 `D3-085` | Consistent with DEC-004 | DEC-004: they do not exist yet; sample content in the demonstrator. V&S §4.3: real content is a later release. Identity of the research team *to be specified* (glossary). Q03, Q04. |
| DASH-C39 | A scheduled job runs every day at 6:00 AM. | `D3:L0097`; A4 `D3-086`, §5 | No decision yet | = AQ-C75. Time zone (ICT) unstated. Q07. |
| DASH-C40 | The daily job collects the current AQI. | `D3:L0098`; A4 `D3-087` | No decision yet | For a linked school, "current AQI" = latest hourly value of its nearest station (DEC-009)? Out-of-date handling (FR-AQ-020/021): Q08. |
| DASH-C41 | The daily job also collects the forecast. | `D3:L0098`; A4 `D3-087`, §8 #7 | Superseded by DEC-009 | = AQ-C76. Forecasting `Deferred` (FR-AQ-024). The formula does not use it anyway (A4 #7). |
| DASH-C42 | The daily job generates recommendations for **all** schools. | `D3:L0099`; A4 `D3-088` | No decision yet | All schools, participating schools, or only schools that someone has linked? Real schools without a school situation (DEC-025): Q05, Q07. |
| DASH-C43 | Earliest draft: the adaptation page's data comes from the school situation compared with the research-team recommendations; combined, they give each school a recommendation adapted to each day's pollution level. | `D2:L0064` (A); A2 `D2A-079`–`D2A-081`, W4 | Consistent with DEC-004 | **Part A only.** = SCH-C57, AQ-C86. Per **school**, per **day**. Part B moved it into the dashboard (`D2:L0182`, A3 §1). |
| DASH-C44 | Earliest draft: these recommendations count as an "indirect official notice", and schools have the right to agree to follow them without asking further permission. | `D2:L0064` (A); A2 `D2A-082`, `D2A-083`, §8 #19 | Superseded by DEC-003 | **Part A only; sentence garbled.** = AQ-C86. No official claim (CON-004); see disclaimers C59–C62. |
| DASH-C45 | Earliest draft "Page 3" is "Individuals and schools adapt to each pollution response scenario" (the daily recommendation page). | `D2:L0063` (A); A2 §3 | Superseded by DEC-004 | **Different meaning of "Page 3"**: here M6, not the handbook (= HBK-C80; do not merge). |
| DASH-C46 | Health advice and response scenarios are personalised "fairly closely" from the information the school provides. | `D2:L0404` (baseline), `D1:L0139`; `D2:L0184` (B: "rất sát", very closely); A1 `D1-131`, §8 #22 | Consistent with DEC-024 | = SCH-C58. The school situation is the only candidate school input (DEC-024); A1 #22: no other data entry exists. Privacy of that input: Q05. |
| DASH-C47 | UNDP can help build evidence-based adaptation recommendations and ensure a sound expert basis for health, environment and school content. | `D2:L0546` (baseline), `D1:L0281–L0282`, `D2:L0264` (B); A1 `D1-212` | Consistent with CON-007 | = AQ-C84. Possible origin of real research-team recommendations (V&S §4.3). Q04. |
| DASH-C48 | School-adaptation expertise is needed so that solution groups become actions suited to each school, not a scattered list of recommendations. | `D2:L0482` (baseline), `D1:L0217`; A1 `D1-190` | Consistent with CON-007 | Context for recommendation quality. |
| DASH-C49 | A research, survey and field-data support team (not needed in full at the start) aggregates feedback, runs field surveys, supports school interviews, records unresolved difficulties and turns observations into policy recommendations. | `D2:L0461–L0462` (baseline), `D1:L0196–L0197`; A1 `D1-171` | No decision yet | Candidate identity of the *research team* — but its recommendations here are **policy** recommendations, not daily ones. DEC-015 has four staff roles only. Q04. |
| DASH-C50 | The research team contacts schools that report difficulties, to support them. | `D2:L0025` (A), `D2:L0437` (baseline), `D1:L0172`; A2 `D2A-035` | Consistent with DEC-031 | Borderline SUB. Follow-up is done by operators (DEC-031). Shows the research team as an operational actor: Q04. |

### 1g. Alerts and notifications

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C51 | Send a notification when the AQI exceeds a threshold. | `D3:L0100`; A4 `D3-089`, §5 | Consistent with DEC-004 | = AQ-C78. Glossary *alert*: thresholds and channels *to be specified*. Placed in the daily job's steps (A4 §5: only at 06:00, or on every update?). Q09–Q14. V&S §4.1 M6. |
| DASH-C52 | Candidate alert thresholds: VN_AQI 151 ("Xấu", limit outdoor activities) and 301 (suspend / adjust teaching) from the Hanoi directives; MoH advice starts at 101. | A6 Items 9, 10 (checking `D1:L0138`); `D3:L0100` | Consistent with CON-008 | **A6-only fact.** DEC-057 uses the fourth level (VN_AQI ≥ 151, US AQI ≥ 151) for the home banner. Q09. |
| DASH-C53 | The student dashboard shows notifications ("theo dõi các thông báo"). | `D1:L0028`; A1 `D1-029`, §3.6 | No decision yet | **D1 proposal.** Which notifications (alerts, replies, review outcomes…): Q15. Borderline NOTIF. |
| DASH-C54 | The website has an automatic notification system per account. | `D2:L0296` (baseline), `D1:L0025`, `D2:L0087` (B), `D2:L0001` (A: "nhận thông báo theo tài khoản"); A2 `D2A-003` | No decision yet | Borderline NOTIF. Triggers undefined (A1 #21, A2 #21). |
| DASH-C55 | Notifications are sent "by email or messages, ..". | `D1:L0025`; A1 `D1-025` | No decision yet | **D1-only, unshaded** (`A3` §2). Open-ended channel list. Borderline NOTIF. Q11. |
| DASH-C56 | Open question: notification channel — email, Zalo, phone or a mobile app? | `D4:L0091`; A5 `D4-091`, Q7 | No decision yet | **D4 only.** A6 Item 7: MVP = email + in-app + web push (web push on iOS only for home-screen apps, 16.4+); Zalo OA / ZNS and SMS need a legal entity, budget, templates and opt-in; name the sender. Borderline NOTIF. Q11. |
| DASH-C57 | Open question: which user types, and roughly how many units (users), will receive notifications from the system? | `D4:L0089`; A5 `D4-089` | No decision yet | **D4 only.** Sizing → NFR, NOTIF. |
| DASH-C58 | Notifications are one of the system's components (with sign-in, data updates, content approval, interactive map, feedback); operating the notification system is a cost the student team cannot carry alone. | `D2:L0466` (baseline), `D1:L0201`, `D2:L0254` (B); A1 `D1-175` | No decision yet | Cost / feasibility context for alert channels (A6 Item 7). Borderline NFR. |

### 1h. Disclaimers

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C59 | These scenarios cannot replace the school's own rules. | `D2:L0403` (baseline), `D1:L0138`, `D2:L0183` (B); A1 `D1-129` | Consistent with DEC-003 | = AQ-C82. CON-004 (no authority over schools). Replaces Part A's "indirect official notice" (C44). |
| DASH-C60 | School staff and teachers may consult the platform's scenarios and integrate them into their own school's "response scenario for each pollution level". | `D2:L0403` (baseline), `D1:L0138`, `D2:L0183` (B) | No decision yet | Implies generic platform scenarios exist (Q01). The platform does not know who is staff (DEC-020): one text for every user, Q25. Link to submission group 1 (SUB). |
| DASH-C61 | For parents and pupils, the health advice and scenarios are for reference only; they cannot be applied mechanically or immediately, even though they are personalised fairly closely from the information the school provides. | `D2:L0404` (baseline), `D1:L0139`, `D2:L0184` (B); A1 `D1-131` | Consistent with CON-007 | = AQ-C82. Wording of the disclaimer: Q25. |
| DASH-C62 | Their main purpose is to help parents and pupils understand their rights and know how to protect their own or their children's health, and so to encourage dialogue between the school and parents and pupils. | `D2:L0404` (baseline), `D1:L0139`, `D2:L0184` (B); A1 `D1-132` | Consistent with DEC-004 | BR-006 (V&S §2.1). "Rights" not defined (Q26). |
| DASH-C63 | Recommendations must not mislead, alarm or exceed the limits of community advice (expert review). | `D2:L0480` (baseline), `D1:L0215` | Consistent with CON-007 | = C22, restated as a disclaimer constraint: labels "Draft — not yet reviewed by experts" / "Sample" (DEC-047, DEC-065). |

### 1i. Users without a linked school

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C64 | Every dashboard item in the sources (notifications, indices, hourly level, health advice, scenarios) is defined for "the school linked to the account"; no source says what a user without a linked school sees. | `D2:L0399–L0402` (baseline), `D1:L0028`, `D1:L0134–L0137`; A1 §8 #19 | Consistent with DEC-020 | DEC-020: a dashboard **without** school-specific content (FR-ACC-010 optional link). What replaces it: Q16 (= AQ Q24). |

### 1j. Other role views (D1 proposals and staff dashboards)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C65 | School dashboard: the school can follow the full list of students linked to it. | `D1:L0029`; A1 `D1-031`, §8 #4; A3 R3 | Superseded by DEC-011 | **D1 proposal.** `Rejected` (ACC §1.8; FR-ACC-027). Not even an aggregate count of linked users is decided (Q19). |
| DASH-C66 | School dashboard: the school can track, update and propose the status of its measures and results. | `D1:L0029`; A1 `D1-032`; A3 R2, R4 | Consistent with DEC-040 | **D1 proposal.** In "My school" (FR-MAP-027), linked from the personal dashboard (FR-HOME-002). |
| DASH-C67 | Admin page: the management boards monitor the whole system and review, "in rotation", users' opinions and schools' proposals about results and response measures, so they can be published. | `D1:L0030`; A1 `D1-033`, §8 #9; A3 R2, R13 | Consistent with DEC-015 | **D1 proposal.** → `ADM` (staff tools; "in rotation" = ACC §1.9 → ADM). Reached from the dashboard by role (DEC-052). |
| DASH-C68 | A submission-management dashboard with approve / reject / request-more-information tools. | `D3:L0078–L0079`; A4 | Consistent with DEC-029 | Borderline `ADM` / SUB (SUB §3.8: staff dashboard of pending submissions → ADM). |
| DASH-C69 | Admin dashboard KPIs: registered schools, share of schools with purifiers / monitoring, pending submissions, 7-day average AQI, top active schools, user-engagement metrics. | `D3:L0125–L0131`; A4 §7 | No decision yet | → `ADM` (AQ §5.8, SCH §2.8). Staff-only; "top active schools" not public (DEC-039). Not part of the personal dashboard. |
| DASH-C70 | A signed-in user can ask a school's representative for their email, giving a reason; the representative may agree or not; after a time without contact, the user may escalate through the feedback board. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 W2 | No decision yet | → `HELP`. Relevance: where the requester sees the outcome (dashboard?) — A1 W2 "requester not notified". Q15, Q22. |

### 1k. Superseded, D4 and prototype statements

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-C71 | AI-powered insights: predictive air-quality alerts customised by facility type and occupancy patterns. | `D4:L0035–L0036`; A5 `D4-043`, #8 | Superseded by DEC-004 | **D4 only.** = AQ-C79. M8 `Won't`; forecasting `Deferred` (DEC-009); facilities `Deferred` (DEC-001). |
| DASH-C72 | A cross-sector recommendation engine adapting successful strategies between facility types. | `D4:L0037`; A5 `D4-044` | Superseded by DEC-004 | **D4 only.** Also DEC-001. Not the daily recommendation. |
| DASH-C73 | Web and mobile interfaces with facility-specific dashboards. | `D4:L0060`; A5 `D4-064`, #24 | Superseded by DEC-001 | **D4 only.** No content defined. Mobile layout → NFR. |
| DASH-C74 | Problem: lack of coordinated response during severe pollution episodes. | `D4:L0014`; A5 | Superseded by DEC-001 | **D4 only**, cross-sector framing; the need (act on severe episodes) survives as alerts (C51) and the home banner (DEC-057). |
| DASH-C75 | Purpose of storing history: make near-term predictions to adapt more flexibly to air pollution. | `D3:L0027` [Y]; A4 `D3-027` | Superseded by DEC-009 | = AQ-C74. No forecast-based recommendations or alerts. History stored internally (DEC-046). |
| DASH-C76 | Prototype dismissible alert banner: "Air Quality Alert: Unhealthy (AQI: 156) · AI-Enhanced · … Schools should consider keeping students indoors during breaks and physical education classes. Updated 30 minutes ago". | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-004 | **Prototype only.** "AI-Enhanced" = M8 `Won't`; index unlabelled (FR-AQ-003); a city value; a banner from 151 exists on the home (DEC-057). Dashboard banner? Q11. |
| DASH-C77 | Prototype "Smart Alerts — Manage Alerts" card and "Set Up Facility-Specific Alerts" button (`/alerts` returns 404). | `D4:L0003` (prototype); A5 §9 | No decision yet | **Prototype only.** = AQ-C98, HOME-C71. Suggests user-managed alert settings (opt-in, thresholds): Q11, Q12. "Facility-specific" `Deferred` (DEC-001). |
| DASH-C78 | Prototype AI forecast tab: "Multi-Facility Air Quality Alert: Tomorrow" (Unhealthy 151–200, 2–6 PM) with per-sector actions (schools: reschedule outdoor activities, activate air purifiers); a "May 21–25" forecast widget. | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-009 | **Prototype only.** Forecasting `Deferred`; AI `Won't` (DEC-004); per-sector `Deferred` (DEC-001). |
| DASH-C79 | Prototype recommendations tab: "Portable Air Purifier Network — adapted from successful mall implementations for your school", other recommendations with a match % and source sector. | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-004 | **Prototype only.** Cross-sector engine (C72). Resembles the existing code's "Recommended for You" placeholder (§4): Q24. |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Implied requirement | What the sources say | Versus decisions | Notes |
|---|---|---|---|---|
| DASH-D01 | Only signed-in users (16+) have a personal dashboard; pupils under 16 receive no dashboard content and no personal alerts. | Dashboard for any "Student" account (`D1:L0134`, `D1:L0127`). | Implied by DEC-013 (not in sources) | FR-ACC-002; V&S risk 8. Public modules (home banner, DEC-057) remain their only air-quality warning. |
| DASH-D02 | The dashboard's air-quality block shows the linked school's nearest monitoring station — name, type, distance, > 10 km warning — and its latest hourly value, level, source, index and time, with interim-source attribution; nothing is presented as measured at the school. | "Hourly level at the linked school" (`D1:L0135`). | Implied by DEC-009 (not in sources) | DEC-038, DEC-043, DEC-044, DEC-048; FR-AQ-003/004/006/012/014/015/017; same content as FR-MAP-022. |
| DASH-D03 | Next to that value, the health text of its index: MoH / CV 5095 advice labelled draft for VN_AQI; the US EPA category description for US AQI (all values in the demonstrator). | "Related health advice" (`D1:L0136`). | Implied by DEC-051 (not in sources) | DEC-047; FR-AQ-025/026. |
| DASH-D04 | Out-of-date values (> 2 h) are greyed, without level colour or health text; when nothing recent exists the dashboard says "No recent data"; no other station is substituted and no sample value is shown. | Silent. | Implied by DEC-009 (not in sources) | FR-AQ-020, FR-AQ-021 (agreed defaults). Consequence for recommendations and alerts on stale data: Q08, Q13. |
| DASH-D05 | The dashboard never describes air quality as "live" or "real-time"; it says "hourly" and gives the time. | "Real-time" (`D1:L0019`), 10–15 min (`D3:L0017`). | Implied by DEC-009 (not in sources) | FR-AQ-013. Existing code: "Live Air Quality". |
| DASH-D06 | Daily recommendations and research-team recommendations in the demonstrator are sample content, visibly labelled; summaries of real sources are labelled "Draft — not yet reviewed by experts", fictitious content "Sample". | Silent on labels. | Implied by DEC-004 (not in sources) | DEC-002 (SC-2), DEC-065 by analogy, V&S §4.2 ("Daily recommendations (M6): Sample, labelled"). Which label applies to which block: Q03. |
| DASH-D07 | Health advice, scenarios and recommendations are presented as advice only after expert review; until then labelled draft / sample. | `D1:L0041`, `D1:L0215` (C22, C23). | Implied by CON-007 (not in sources) | DEC-047. ASM-004: if no experts, M6 advice cannot go live in a pilot. |
| DASH-D08 | Scenarios, daily recommendations and alerts never contradict the Hanoi directives (VN_AQI ≥ 151 limit outdoor activities; ≥ 301 suspend or adjust teaching). | "No mandatory regulation" (`D1:L0138`). | Implied by CON-008 (not in sources) | FR-AQ-027. Replaces C28. |
| DASH-D09 | A daily recommendation shown to general users must not reveal school-situation items (e.g. purifier count, number of sensitive pupils, difficulties), which are staff-only. | Recommendations built from the school situation (`D3:L0095`, `D3:L0067`) and shown to "Student" accounts. | Implied by DEC-024 (not in sources) | **Inference** from DEC-024 + FR-SCH-019 + DEC-031 + DEC-011. Confirm: Q05. |
| DASH-D10 | In the demonstrator no real school has a school situation, so any school-specific recommendation for a real linked school cannot use one; fictitious school-specific content is never attached to a real school. School-situation-based recommendations can be shown only in a live demonstration with a test representative, and are deleted afterwards. | Silent. | Implied by DEC-025 (not in sources) | Glossary *sample data* ("never attached to a real school"); FR-SCH-024/025. **Inference** — big consequence for BR-006 in the demonstrator: Q05, Q29. |
| DASH-D11 | A general user without a linked school has a personal dashboard without school-specific content. | Silent (C64). | Implied by DEC-020 (not in sources) | What it shows instead: Q16. |
| DASH-D12 | After sign-in the person lands on the personal dashboard, which links to "My school" (school representative) and to staff tools according to their roles; the public home stays reachable; the home is not personalised. | Role-specific dashboards (`D1:L0027`); home hidden when signed in (`D1:L0038`). | Implied by DEC-052 (not in sources) | FR-HOME-002, FR-HOME-003, FR-HOME-004, FR-HOME-006; DEC-040. |
| DASH-D13 | A general user sets the linked school from the school's page ("Link this school"); it is optional, at most one, and can be changed or removed at any time; it is highlighted on the map for that user only. | Link creation undefined (A1 #19). | Implied by DEC-041 (not in sources) | DEC-020; FR-ACC-010, FR-MAP-026. Whether the dashboard also offers change / remove: Q17. |
| DASH-D14 | The linked school and the dashboard's content are never visible to other users or to the school's representative; the school sees no list or count of linked users. | `D1:L0127` vs `D1:L0029`. | Implied by DEC-011 (not in sources) | FR-ACC-011, FR-ACC-027. Aggregate count for staff only? Q19. |
| DASH-D15 | Personalisation uses the linked school and the air quality only: there is no individual health data and no user category (parent, pupil, teacher), so advice, scenarios and alerts cannot be tailored to a person's health or role. | "Personalised per account" (`D1:L0134`); separate wording for staff vs parents/pupils (`D1:L0138–L0139`). | Implied by DEC-011 (not in sources) | DEC-020. Same disclaimer for everyone: Q25; per-user sensitivity settings: Q31. |
| DASH-D16 | Dashboard advice, scenarios and recommendations never present the platform as an authority: not an "official notice", not an instruction to schools. | "Indirect official notice" (`D2:L0064`, A). | Implied by DEC-003 (not in sources) | CON-004; replaces C44. |
| DASH-D17 | Anything the dashboard shows about the linked school's progress (group statuses, completion score, group-1 scenario note or attachments) is verified information only. | "Measures proposed by the school" (`D1:L0028`). | Implied by DEC-029 (not in sources) | DEC-030; FR-MAP-025. Whether the dashboard shows them at all: Q23. |
| DASH-D18 | No forecast-based recommendation or alert. | Forecast collected by the daily job (`D3:L0098`). | Implied by DEC-009 (not in sources) | FR-AQ-024. |
| DASH-D19 | Dashboard interface and platform-written content (advice, scenarios, recommendations, alert texts) are in English; proper names keep their Vietnamese form. | All sources in Vietnamese. | Implied by DEC-012 (not in sources) | CON-006; V&S risk 1. |
| DASH-D20 | A signed-in user's own feedback reports, their statuses and private replies are in "My reports". | Silent ("My reports" is New — FR-FBK-024). | Implied by DEC-073 (not in sources) | FR-FBK-021, FR-FBK-024. Placement on or off the dashboard: Q21. |
| DASH-D21 | M6 is demonstrated end to end with a labelled test general user linked to a school (e.g. sign in → dashboard → value, advice, scenario, recommendation → alert). | Silent. | Implied by DEC-002 (not in sources) | SC-1; FR-ACC-032. Which school and which alert path: Q29. |
| DASH-D22 | If an alert banner is shown on the dashboard, it follows the home banner rule: fourth level of its index or worse (VN_AQI ≥ 151, US AQI ≥ 151), with that index's health text, and none on out-of-date data. | Threshold unstated (`D3:L0100`). | Implied by DEC-057 (not in sources) | **By analogy only** (DEC-057 is for the home headline). Confirm: Q09, Q13. |
| DASH-D23 | The dashboard has no public history chart until official data is available or AQICN permits it. | History for charts (`D3:L0027`). | Implied by DEC-046 (not in sources) | FR-AQ-023. Is a signed-in view "public"? Q30. |
| DASH-D24 | Research-team material (when it exists) is received outside the platform and published by an editor with credit; no research-team role is created. | Authoring of (**) undefined (`D2:L0064`). | Implied by DEC-060 (not in sources) | **By analogy** (DEC-060 governs handbook articles); DEC-015. Confirm: Q04. |

---

## 3. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Whose response scenarios** does the dashboard show "per pollution level that the school should apply" (`D1:L0137`)? (a) generic platform scenarios per level written by editors (from CV 5095 / MoH), (b) the linked school's own group-1 scenario (verified note / attachments only, DEC-027, DEC-034), (c) the research-team recommendations, or (d) a mix (`D1:L0028`: "the school and the system")? If (a), where do they live (handbook templates are `Deferred`, DEC-063)? If (b), most schools have *not reported* (all real schools in the demonstrator). The glossary *response scenario* = a school's own plan: rename the generic ones? | `D1:L0028`, `D1:L0137–L0138`, `D2:L0030` (A), `D3:L0118`; DEC-027, DEC-032, DEC-063; A1 #22; AQ Q27; HBK Q11; C26, C27, C31–C34, C60 |
| Q02 | **Levels in the demonstrator.** Scenarios, MoH advice and directive thresholds are VN_AQI levels; the demonstrator shows US AQI only (DEC-044) and DEC-051 keeps VN_AQI advice away from US AQI values. How is a scenario or daily recommendation chosen for a US AQI value — by US EPA category, by numeric value (both use 151 / 301 as category edges), or not at all until VN_AQI? Schools' own level counts (`D2:L0030`)? | DEC-044, DEC-047, DEC-051, DEC-057; CON-008; C29, C31 |
| Q03 | **Content of a daily recommendation.** What is one: a short text per level, per school-situation item, per audience (school vs parents / pupils)? How is "+" composed (rule-based template selection, not ML)? Length? Who writes the **sample** content (editor, product owner, research team)? "Sample" or "Draft" label (DEC-065 rule)? How does it differ from the health text (FR-AQ-025/026) and the scenarios? | `D3:L0093–L0095`, `D2:L0064` (A); A4 §5; DEC-004, DEC-065; C35, C38, D06 |
| Q04 | **Research team.** Who are they (UNDP-connected experts, the student team, the field-research group of `D1:L0196–L0197`)? Do they have a platform role (DEC-015 has four), or send material for an editor to enter (as DEC-060)? Review process before publication (CON-007)? | `D3:L0095`, `D2:L0064`, `D1:L0196–L0197`, `D1:L0281`; glossary *research team*; C38, C47, C49, C50, D24 |
| Q05 | **School situation in recommendations.** May recommendations use the staff-only school situation (DEC-024 says yes) — and how is it kept private (no sentence like "your school has no purifier" or "N sensitive pupils")? Only selection of generic advice, never quoting items? Which items matter (purifiers, monitoring method, indoor facilities, written policy, sensitive pupils, difficulties)? With no situation for real schools in the demonstrator (DEC-025), is the recommendation level-only? | `D3:L0057–L0067`, `D3:L0095`, `D1:L0139`; DEC-011, DEC-024, DEC-025, DEC-031; FR-SCH-019; C36, C37, C46, D09, D10 |
| Q06 | **Dashboard blocks.** One combined "today" block or separate blocks for air quality, health advice (`D1:L0136`), scenarios (`D1:L0137`) and daily recommendation (`D3:L0093`)? Is the health advice "related" to the level only, or also to the school? Order and content of the page? | `D1:L0134–L0137`, `D3:L0093–L0099`; C20, C21, C26, C35 |
| Q07 | **The 06:00 job.** Keep it? Time zone ICT? Recommendation fixed for the day at 06:00, or recomputed on each hourly update when the level changes? Weekends / school holidays? "All schools" (`D3:L0099`) vs participating vs only linked schools? | `D3:L0097–L0099`; A4 §5; AQ Q15; C39–C42 |
| Q08 | **Which value drives the recommendation:** latest hourly value of the nearest station at 06:00, the value currently displayed, the day's maximum? What happens if it is out of date (> 2 h, FR-AQ-020) or missing (FR-AQ-021) — no recommendation, a generic one, a notice? | `D3:L0098`; DEC-009; FR-AQ-020/021; C40, D04 |
| Q09 | **Alert thresholds.** VN_AQI 151 and 301 (CON-008), the fourth level as DEC-057 (151 for both indices), MoH 101, or user-chosen? One alert per crossing of each threshold? | `D3:L0100`; A6 Items 9–10; CON-008; DEC-057; AQ Q14; C51, C52, D22 |
| Q10 | **Alert basis and timing.** Based on the linked school's nearest station? Evaluated on every hourly update, only at 06:00 (as in D3's job), or only during school hours? Night-time suppression? | `D3:L0097–L0100`; A4 §5; AQ Q14 |
| Q11 | **Alert channel and consent.** Dashboard banner / in-app list only, email, web push, later Zalo / SMS (A6 Item 7)? Opt-in or opt-out, per channel, from the dashboard settings (prototype "Manage Alerts")? Sender identity? Consent records (CON-001)? → `NOTIF`. | `D1:L0025`, `D4:L0091`, `D2:L0254` (B); A6 Item 7; C54–C58, C76, C77 |
| Q12 | **Repeat rules.** Suppress repeats while the level stays above the threshold; escalate 151 → 301; send a "back to normal" message; maximum per day? | `D3:L0100`; AQ Q14 |
| Q13 | **Stale data and US AQI.** No alert on out-of-date data (as DEC-057)? Alerts on interim US AQI values allowed — if not, the demonstrator has no alerts at all? | DEC-044, DEC-057; FR-AQ-020; C51, D22 |
| Q14 | **Alert content.** Station, index, value, level, time, health text, link to the scenario / recommendation, > 10 km warning? Same text as the home banner? | DEC-048, DEC-051, DEC-057; C76 |
| Q15 | **Notifications shown on the dashboard** (`D1:L0028`, D1 proposal). Which events: alerts, replies to "My reports" (DEC-073), operators' connection requests (DEC-072), help-request outcomes (HELP), review outcomes of a representative (or only in "My school")? Read / unread state, a bell? → `NOTIF`. | `D1:L0028`, `D1:L0133`, `D2:L0296`; A1 #21; C53, C54, C70 |
| Q16 | **Dashboard without a linked school** (moved from AQ). City headline (FR-AQ-019) with its health text, generic advice, a prompt to "link a school" (pointing to the map), no alerts, or alerts based on the city headline station? | DEC-020; AQ Q24; C64, D11 |
| Q17 | **Linking** (moved from SCH). Which schools can be linked: participating schools only, or also real schools without a representative in the demonstrator (DEC-025)? Linking only from the school page (DEC-041), or also by search from the dashboard? Change / remove from the dashboard? What if the school is deactivated or has no location / nearest station? | DEC-020, DEC-023, DEC-025, DEC-041; FR-ACC-010, FR-MAP-026, FR-SCH-011; A1 #19; ACC Q10; C15, D13 |
| Q18 | **One school only.** A parent with children in two schools, or a teacher in two schools (A1 #19): DEC-020 says at most one — confirm, and say so in the interface? | `D1:L0135`; A1 #19; DEC-020 |
| Q19 | **School representative's own dashboard.** Is their linked school set to their school by default, or chosen like any user? May staff see an aggregate count of users linked to a school (never per person)? | `D1:L0029`, `D1:L0130`; DEC-011, DEC-017, DEC-020; C14, C65, D14 |
| Q20 | **Landing and links for role combinations** (moved from ACC / SUB). A representative or staff member lands on the personal dashboard too (DEC-052)? Layout of the links to "My school" and staff tools (cards, menu)? Return to the page visited before sign-in? | `D1:L0027`; DEC-040, DEC-052; FR-HOME-002, FR-HOME-006; HOME Q01; ACC Q15; C08, C12, C66, C67 |
| Q21 | **"My reports" placement.** A section of the dashboard, or a separate page linked from it and from the navigation? | FR-FBK-024; DEC-073; D20 |
| Q22 | **Help requests (M7).** Does the dashboard list the user's help requests and their outcome? → `HELP`. | `D1:L0133`; A1 W2; C70 |
| Q23 | **Linked school's public information on the dashboard.** Show its name with a link to its page, group statuses, completion score, verified group-1 scenario? Or only air quality and advice? | `D1:L0028`; DEC-033, DEC-036; FR-MAP-020/021/025; D17 |
| Q24 | **Existing placeholders** — "My Contributions", "Trending Topics", "Recommended for You", "My Bookmarks": no source supports them. Drop, or define (e.g. bookmarks of handbook articles or schools; "recommended" = daily recommendation, not handbook suggestions)? "Trending topics" resembles forums (M8 `Won't`). | Existing code (§4); `D4:L0028`, `D4:L0037`; DEC-004; C79 |
| Q25 | **Disclaimer wording and audience.** One disclaimer for all users (the platform does not know who is staff, DEC-020) combining "cannot replace school rules", "staff may integrate them", "reference only for parents and pupils", "not an official notice"? Where shown (every block, once per page)? | `D1:L0138–L0139`, `D2:L0064` (A); DEC-003, DEC-020; CON-004, CON-007; C59–C63, D15, D16 |
| Q26 | **"Understand their rights."** Which rights — e.g. what CV 5095 asks schools to do at ≥ 151 / ≥ 301? Link to a handbook policy summary? Risk that a parent reads a recommendation as proof their school is non-compliant (CON-004, V&S risk 6)? | `D1:L0139`; CON-008; C62 |
| Q27 | **Priority inside M6.** ISS-004 recommended M6 "Later"; DEC-004 includes it. Which parts are Must / Should / Could for the demonstrator (air quality + health text; scenarios; daily recommendation; alerts; notifications list)? | ISS-004, DEC-004; V&S risk 2 |
| Q28 | **Indirect official notice (Part A).** Confirm it is dropped and that no school is told it "may follow without further permission". | `D2:L0064` (A); A2 #19; DEC-003; C44, D16 |
| Q29 | **Demonstrator flow.** Which school does the test general user link (a real school with public information only)? Is a level-based sample recommendation for a real school acceptable (not "attached" to it), while school-situation-based ones appear only in the live demonstration? How is an alert demonstrated (real data may never reach 151 during the demo; a test trigger?)? | DEC-002, DEC-025, DEC-065; SC-1, SC-2; D10, D21 |
| Q30 | **History on the dashboard.** A last-24-hours trend for the linked station: is a signed-in view "public" under AQICN's no-redistribution term (DEC-046)? | `D3:L0027`; DEC-046; CON-002; D23 |
| Q31 | **Per-user settings.** Sources are silent; DEC-011 forbids health data. Confirm no "my child has asthma" or sensitivity setting for alerts / advice. | DEC-011, DEC-020; D15 |
| Q32 | **Retention** of generated recommendations, alerts and notification records; are daily recommendations stored (audit) or computed on display? → `NFR`. | `D3:L0097–L0100`; DEC-021 |

---

## 4. Coverage note

**Decision and product documents read:** `decision-log.md` v0.3 (ISS-001–014
and DEC-001–074 in full; esp. DEC-002, 003, 004, 009, 010, 011, 013, 015, 020,
024, 025, 027, 031, 032, 040, 041, 043–052, 057, 060, 063, 065, 073);
`glossary.md` v1.3 (all; esp. §8 personal dashboard, linked school, daily
recommendation, research-team recommendations, alert; §4 response scenario;
§5 pollution level, nearest station; §1 sample data); `vision-and-scope.md`
v1.3 (all; esp. §2.1 BR-001, BR-006, §2.2 SC-1–SC-3, §3.1, §4.1 M6, §4.2,
§4.3, §4.4, §5 CON-001, CON-004, CON-007, CON-008, §6 ASM-004, §7 risks 2, 4,
8); `requirements-register.md` (areas table; ACC–FBK all rows and every
"Questions moved to other areas" table — six rows target DASH: ACC §1.9, SCH
§2.8, SUB §3.8, AQ §5.8 ×2, HOME §6.8); `sources/README.md`;
`FBK_candidates.md` (format, §2–§4); DASH-tagged rows of `ACC_candidates.md`
(C04, C05, C08, C24, C33, Q10, Q15), `AQ_candidates.md` (C06, C42, C43, C62,
§1j C74–C79, §1k C80–C86, C98, Q14, Q15, Q24, Q26, Q27), `HOME_candidates.md`
(C18, C71, Q01, Q22), `MAP_candidates.md` (C60, C61, C78), `SCH_candidates.md`
(C25, C55–C58), `SUB_candidates.md` (C74, C85), `HBK_candidates.md` (C80, C81).

**Extractions opened:** `D1_proposal_latest.txt` L0001–L0089, L0125–L0157,
L0201–L0205, L0213–L0219, L0237–L0257, L0275–L0287 and every keyword hit
(L0090–L0124 and L0158–L0200 only through keyword hits — feedback,
submission and staffing text covered by other areas);
`D2_proposal_drafts.txt` Part A L0001–L0064 (all), Part B L0082–L0097,
L0177–L0192, L0246–L0255, L0261–L0265, Part C L0291–L0312, L0392–L0412 and
every keyword hit (incl. L0437, L0462, L0466, L0473, L0480, L0482,
L0509–L0516, L0545–L0546);
`D3_data_web.txt` L0001–L0135 (all); `D4_ai_platform.txt` L0001–L0101 (all).

**Analysis reports, sections read:** A1 §3.2, §3.6, §4 Guest / Student, §8
#1–#28 (esp. #2, #3, #4, #19, #21, #22, #28), catalog rows `D1-017`, `D1-025`,
`D1-028`–`D1-033`, `D1-044`, `D1-112`, `D1-118`, `D1-125`–`D1-132`,
`D1-171`, `D1-175`, `D1-181`, `D1-188`, `D1-190`, `D1-204`, `D1-212`, §6
entities, §10 glossary. A2 §1–§3 (Page 3, (**)), W4, `D2A-003`, `D2A-035`,
`D2A-077`–`D2A-085`, §8 #3, #4, #17, #19–#22, §9 item 9. A3 §1, §2 (highlight
layer), §3 rows 6–10, R1–R6, R13, R15, §8 #1–#4, #15. A4 §1 highlights, §2
`D3-027`, `D3-061`, `D3-084`–`D3-089`, §3, §4, §5, §6 workflow 6, §8. A5 §2
`D4-043`, `D4-044`, `D4-064`, `D4-089`, `D4-091`, §3 Q5, Q7, §8, §9
(prototype banner, AI tabs, Smart Alerts), inconsistencies #8, #12, #24. A6
Item 7, Item 9, Item 10, §4 P0–P2, §5.

**Search terms (grep over extractions and reports):** dashboard, khuyến cáo,
khuyến nghị, cảnh báo, thông báo, vượt ngưỡng, liên kết, trường liên kết,
kịch bản, cá nhân hóa / cá nhân hoá, theo giờ, hằng ngày / hàng ngày, dự báo,
nhóm nghiên cứu, Trang 1, Trang 3, chuẩn tối thiểu, alert, recommend,
forecast, predict, notification, banner.

**Absences confirmed by search:** no source defines the layout or order of
the dashboard; what "related" health advice is related to; whose response
scenarios are shown or who writes generic ones; the content, format, author
or review of research-team recommendations; how the formula's "+" works;
what the daily job does with stale or missing data; any alert threshold,
index, channel, recipient, opt-in, repeat rule or timing beyond "at 06:00"
(by placement); which notifications the dashboard lists; how a school is
linked or changed (A1 #19); what a user without a linked school sees;
disclaimer wording or placement; "My reports", bookmarks, contributions,
trending topics; per-user settings. D3's §3.2 is Priority 3 and not
highlighted. Part A's (**) is referenced once and never defined.

**Source-standing flags:** D1 yellow proposal — C08, C18, C27, C53, C65,
C66, C67 (and the D1 page numbering in C11); D1-only unshaded — C55; Part A
only — C04, C31, C32, C43, C44, C45 (Part A also in C34, C38, C50, C54);
D3 Priority 3 — C35, C38–C42, C51 (C19, C75 Priority 1 [Y]; C34 Priority 2
[Y]; C33 Priority 4; C68 Priority 2; C69 Priority 4); D4 only — C56, C57,
C71–C74; prototype only — C76–C79; A6-only fact — C24, C29, C52.

**Existing code (context only, not a source).** Read
`apps/frontend/src/app/(dashboard)/layout.tsx`,
`apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx`,
`ROLE_DASHBOARD_MAP` in `apps/frontend/src/lib/routes.ts`, `AUTH_KEYS` in
`apps/frontend/src/lib/auth.ts`, and the routes of
`apps/backend/src/modules/air-quality/air-quality.controller.ts`; searched the
backend for a scheduler (none). Divergences from sources and decisions:
1. **Role dashboards, no links.** The layout redirects each role to its own
   dashboard (`admin` → `/dashboard/admin`, `school` → `/dashboard/school`,
   `student` → `/dashboard/user`) — the D1 proposal (C08), not DEC-052 /
   DEC-010 (one person, several roles, one dashboard linking to "My school"
   and staff tools). The user sidebar offers Dashboard, Map, "Resource Hub"
   and "Settings" (pointing back to the dashboard); no Home, Feedback board,
   "My school" or staff links (FR-HOME-006).
2. **Linked school from localStorage.** `school_id` is read from
   `localStorage`, written at login from the student record (mandatory school
   per student) — not an optional, changeable link set from the school page
   (DEC-020, DEC-041). Without it the page shows "No school information" and
   "No air quality data" (Q16).
3. **Per-school air quality.** "Live Air Quality" reads
   `GET /air-quality/school/:schoolId` — values entered per school by school /
   admin accounts (`POST`, roles SCHOOL, ADMIN), `Rejected` (AQ §5.7). No
   nearest station, type, distance, source, index or attribution
   (FR-AQ-003/006/014); "Live" wording (FR-AQ-013); time via browser locale,
   not Hanoi time (FR-AQ-012); temperature shown.
4. **Levels and health text.** Labels `< 50` Good, `< 100` Moderate, else
   "Unhealthy" — not the US EPA categories (101–150 is "Unhealthy for
   Sensitive Groups") nor VN_AQI bands; ring always orange (FR-AQ-004).
   "Activities to Note" shows uncited advice ("Limit time spent outdoors",
   "Enjoy outdoor activities") at > 100 / > 50 — not the EPA descriptions
   (DEC-051) or MoH advice (DEC-047); no draft label (CON-007); thresholds
   unrelated to CON-008.
5. **Missing M6 content.** No response scenarios, no daily recommendations
   ("Recommended for You: No recommendations available"), no disclaimers, no
   sample labels, no alerts. Backend has no scheduled job (06:00 or hourly)
   and no notification module.
6. **Placeholders without source.** "My Contributions — 0 Activities",
   "Trending Topics", "My Bookmarks" (Q24). "Share your feedback" button has
   no action (FBK). No "My reports" (FR-FBK-024).
7. **Fake notifications.** A bell with a permanent red dot in the profile
   card, while the sidebar's bell is disabled (`showBell={false}`); nothing
   behind it (Q15).
8. **Naming.** Role shown as "Student" (glossary: *general user*); greeting
   uses the stored `student_name` (display name, DEC-020, is fine).

**Not repeated here (covered by agreed rows):** dashboard needs sign-in
(FR-ACC-002); linked-school rules and privacy (FR-ACC-009–011, FR-ACC-027);
school situation staff-only (FR-SCH-019); "Link this school" (FR-MAP-026);
"My school" (FR-MAP-027); school-page air quality (FR-MAP-022); all AQ
labelling, nearest-station, stale-data and health-text rules (FR-AQ-001–027);
landing and navigation (FR-HOME-002–006); home banner (FR-HOME-014); scenario
templates deferred (FR-HBK-025); "My reports" (FR-FBK-024).

**Counts:** Section 1 — 79 candidates (5 purpose, 9 landing / layout, 5
linked school & air quality, 6 health advice, 9 response scenarios, 16 daily
recommendations, 8 alerts & notifications, 5 disclaimers, 1 without linked
school, 6 other role views, 9 superseded / D4 / prototype). Versus
decisions: 38 Consistent (28 with a DEC — 7 DEC-004, 4 DEC-024, 3 DEC-047,
2 each DEC-020, DEC-040, DEC-052, 1 each DEC-003, 007, 009, 010, 011, 015,
029, 031 —; 10 with a CON — 8 CON-007, 2 CON-008), 24 Superseded (6 DEC-004,
6 DEC-009, 3 DEC-052, 2 DEC-001, 1 each DEC-003, 010, 011, 027, 032, 040,
063), 1 Conflicts (CON-008), 16 No decision yet. Section 2 — 24 decision-implied
candidates (DASH-D01–D24; D09, D10 rest on inference; D22, D24 by analogy —
flagged). Section 3 — 32 open questions.
