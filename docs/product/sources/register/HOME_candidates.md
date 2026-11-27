# HOME — Requirement candidates: public home (module M1)

Working input for the requirements register (area `HOME`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.2
(*module*, *public home*, *visitor*, *general user*, *school representative*,
*editor*, *moderator*, *operator*, *infographic*, *handbook*, *article*,
*provider content*, *success story*, *feedback report*, *opinion*,
*progress summary*, *personal dashboard*, *linked school*, *pollution level*,
*monitoring station*, *interim source*, *verified*, *group status*,
*completion score*, *sample data*, *demonstrator*). Source terms such as
"Trang 0 / Trang 1 / Trang 2–4", "tài khoản Student / School", "Điểm tin
chính" (key news, here *highlights*), "thời gian thực" (real-time) and
"facility manager" are quoted only where the statement is about that source
term. Glossary "Do not use": *Trang 0–4* → module names; *real-time air
quality* → *hourly, with source and time*; *official portal* → *AirConnect
Hanoi (independent platform)*; *facility / facility manager* → *school /
school representative*.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §2–§3); D2 Part A (`L0001–L0064`) is the earliest version; D2 Part B
(`L0065–L0273`) is intermediate; D3 is the baseline for data, and its whole
§4.1 "homepage content" sits in Group 4 = **Priority 4** (lowest; L0114 is an
italic aside, `A4` §1); D4 is a superseded cross-sector vision; the v0
prototype linked at `D4:L0003` and the screenshot at `D4:L0002` are UI
references only. A6 facts are external constraints verified 2026-11-23.

D1 yellow edits touching this area (`A3` §3): `D1:L0007` ("học sinh"),
`D1:L0016` (clause), `D1:L0019` (objective 0, real-time), `D1:L0025` (role
labels), **`D1:L0026` (Trang 0 = home, introduces project goals, no
personalisation)**, **`D1:L0027` (Trang 1 = dashboard, redirect by role after
sign-in)**, `D1:L0028–L0030` (role dashboards), `D1:L0044` clause ("based on
the current AQI"). Everything else quoted from D1 is identical to Part C.
`D1:L0038` ("shown only if not signed in") and `D1:L0134` (dashboard replaces
the home) are **baseline** (= `D2:L0305`, `D2:L0399`).

D1 ↔ D2 Part C equivalences used below (content identical unless flagged):
`D1:L0013`=`D2:L0286`; `L0016`=`L0289`; `L0020`=`L0291`; `L0023`=`L0294`;
`L0025`=`L0296`; `L0036`=`L0303`; `L0037–L0038`=`L0304–L0305`;
`L0039–L0040`=`L0306–L0307`; `L0041`=`L0308`; `L0042–L0049`=`L0309–L0316`;
`L0050–L0055`=`L0317–L0322`; `L0056–L0062`=`L0323–L0329`; `L0100`=`L0366`;
`L0132–L0134`=`L0397–L0399`; `L0142–L0146`=`L0407–L0411`; `L0208`=`L0473`;
`L0280`=`L0545`. `D1:L0026` replaces `D2:L0297` (A3 §3 row 6).

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*; where no DEC applies but an
approved constraint does (`CON-003`, `CON-007`, `CON-008`), the constraint is
named in the same pattern. "V&S" = Vision & Scope v1.3 (approved).

Agreed requirements of areas `ACC`, `SCH`, `SUB`, `MAP`, `AQ` are referenced
by ID and not restated — in particular FR-ACC-001 (visitors use M1 without an
account), FR-ACC-002 (reactions need sign-in), FR-ACC-011 (no personal
information shown), FR-MAP-004 (map coverage / independence statement),
FR-MAP-012 (no ranking by score), FR-MAP-025 (verified information only),
FR-SUB-017 (date of last approved update), FR-AQ-004 (levels), FR-AQ-006
(attribution), FR-AQ-007 (WAQI notified), FR-AQ-008 (hourly), FR-AQ-012
(time), FR-AQ-013 (no "live"/"real-time"), FR-AQ-019 (city headline + station
list, "used by area HOME"), FR-AQ-020/021 (stale / no data), FR-AQ-023/024
(no public charts, no forecast), FR-AQ-025/026/027 (health texts). Overlaps
with other candidate files are marked "= ACC-Cnn / AQ-Cnn / MAP-Cnn /
SUB-Cnn".

Questions moved to `HOME` by agreed areas (all answered or carried in §3):
- ACC §1.9: "Where does a person land after sign-in; can they still open the
  public home (`D1:L0026–L0027`, `D1:L0038`)?" → Q01, Q02 (shared with `DASH`).
- MAP §4.8: "Home highlights of schools that 'just implemented' a solution
  (`D1:L0059`)" → Q11 (with MAP Q24).
- AQ §5.8: "Home for signed-in users; personalisation (`D2:L0297`,
  `D1:L0026–L0028`)" → Q03 (with AQ Q26).

---

## 1. Candidates

### 1a. Purpose and audience

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C01 | The home (Page 1, also the home page) popularises up-to-date air-pollution information and raises awareness of the importance of air quality at a basic, accessible level. | `D2:L0297` (baseline), `D1:L0026`, `D2:L0088` (B); A1 `D1-027` | Consistent with DEC-004 | = V&S §4.1 M1. The second sentence of `D2:L0297` (personalisation) is HOME-C19. |
| HOME-C02 | The home ("Trang 0") expresses the project's spirit, introduces the project's goals and presents Hanoi's current air-pollution situation. | `D1:L0026`; A3 §3 row 6, R1; A1 `D1-026` | No decision yet | **D1 proposal.** = AQ-C61. Only source for an intro / mission element on the home; V&S §4.1 M1 lists no intro. Any wording is bound by DEC-003 (HOME-D04). Q05. |
| HOME-C03 | The home is where users should start; its goal is that newcomers grasp things quickly and easily, without deep expertise. | `D2:L0307` (baseline), `D1:L0040`, `D2:L0097` (B); A1 `D1-045` | Consistent with DEC-004 | Plain-language / readability criteria → area `NFR`. |
| HOME-C04 | The home's first part is titled "Understanding air pollution and children's health correctly" (Hiểu đúng về ô nhiễm không khí và sức khỏe trẻ em). | `D2:L0306` (baseline), `D1:L0039`, `D2:L0096` (B) | Consistent with DEC-004 | Shown in English (DEC-012). |
| HOME-C05 | Objective 1: popularise official information and the air-pollution situation in Hanoi so that air quality is followed as seriously as the weather, for young people, children and related adults in Hanoi. | `D2:L0291` (baseline), `D1:L0020`, `D2:L0082` (B); A1 `D1-019` | Consistent with DEC-009 | = BR-001 = AQ-C09. "Official" → *official source*; the demonstrator uses the labelled interim source (DEC-043). |
| HOME-C06 | Earliest draft: Page 1 (home) popularises information on air pollution and its effects on children's health. | `D2:L0002` (A); A2 `D2A-004` | Consistent with DEC-004 | **Part A only.** |
| HOME-C07 | The platform has four main functional pages including the home, matching the four objective groups (the home serves objective 1). | `D2:L0296` (baseline), `D1:L0025`, `D2:L0087` (B); A1 `D1-023`, §8 #1 | Superseded by DEC-004 | Pages replaced by modules M1–M7 (glossary *module*). D1 itself lists five pages and five objectives (A1 §8 #1). |
| HOME-C08 | Beneficiaries: children, schools, parents and the urban education community; D1 adds "pupils" (học sinh). | `D2:L0280` (baseline), `D1:L0007`, `D2:L0071` (B) | Consistent with DEC-013 | "học sinh" is a **D1 proposal** (editorial). Pupils under 16 use the home as visitors (FR-ACC-001). |
| HOME-C09 | The website can be used without signing in; if the user is a school representative, signing in helps them update information and receive more suitable support. | `D2:L0303` (baseline), `D1:L0036`, `D2:L0093–L0094` (B); A1 `D1-042`, `D1-043` | Consistent with DEC-013 | First half = FR-ACC-001 (not restated). Second half is the only source text that could become a home message to representatives (Q17). |
| HOME-C10 | Parents, teachers and schools lack one central place to find reliable information, see what other schools have done, understand how a solution is implemented, and report difficulties and seek support; the platform can bridge awareness and action. | `D1:L0321–L0326` | Consistent with DEC-004 | Context for the home's purpose (V&S §1.2). Each item maps to a highlight target (HOME-C47). |
| HOME-C11 | The editorial team is responsible for expert content, handbooks, experience articles, syntheses, **popularisation information** (thông tin phổ cập) and explanatory content, and must "translate" expertise into plain language for parents, schools and pupils. | `D1:L0191`; A1 §7 | Consistent with DEC-015 | *Editor* role. Whether editors author the home's infographic and other home content: Q09, Q15. |
| HOME-C12 | Science and community communication expertise is needed: correct information that is hard to understand does not create change; the website needs people able to turn expertise into clear, logical, accessible content. | `D1:L0219` | Consistent with CON-007 | Context for infographic authoring and review (Q09). |
| HOME-C13 | A minimum communication and outreach strategy is needed so that schools, parents and the education community know and use the website. | `D1:L0204` | No decision yet | Not a system requirement; context for CTA and sharing (Q17). |

### 1b. Page numbering

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C14 | The overview numbers the home "Trang 0" and the dashboard "Trang 1". | `D1:L0026–L0027`; A3 §3 rows 6–7, R1; A1 §3 note | Superseded by DEC-004 | **D1 proposal.** Glossary: "Trang 0 / 1 / 2 / 3 / 4" → module names. |
| HOME-C15 | The detailed guide numbers the home "Trang 1" ("TRANG 1 – TRANG CHỦ (HOME)"); later text refers to popularisation content "on Trang 1 and Trang 3" and to "Trang 1 and the personalised dashboard after sign-in" as two things. | `D2:L0304`, `D2:L0473`, `D2:L0545` (baseline), `D1:L0037`, `D1:L0208`, `D1:L0280`, `D2:L0095` (B); A1 §8 #1; A3 §8 #1–2 | Superseded by DEC-004 | Inside D1 the home is both Trang 0 (L0026) and Trang 1 (L0037); Trang 1 is also the dashboard (L0027, L0134, L0144). Resolved by module names; route/URL of the home: Q04. |
| HOME-C16 | Earliest draft: three main pages, with login and per-account notifications; Page 1 is the home. | `D2:L0001–L0002` (A); A2 `D2A-001`–`D2A-004` | Superseded by DEC-004 | **Part A only.** |

### 1c. Visitor vs signed-in user; landing after sign-in

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C17 | The home is shown only when the user is not signed in; when signed in, the corresponding dashboard is shown. | `D2:L0305` (baseline), `D1:L0038`, `D2:L0095` (B); A1 `D1-044` | No decision yet | = ACC-C04. Moved from ACC (§1.9). Whether a signed-in user can still open the home: Q02. |
| HOME-C18 | After sign-in, a general user ("Student") no longer sees the normal home on Page 1 but a dashboard personalised to the account, showing the hourly pollution level "at the linked school", related health advice and response scenarios by level. | `D2:L0399–L0402` (baseline), `D1:L0134–L0137`, `D2:L0182` (B); A1 `D1-125` | No decision yet | Dashboard content → area `DASH` (M6). "At the linked school" is superseded by DEC-009 (nearest station). The replacement of the home by the dashboard is the open point (Q01–Q02). |
| HOME-C19 | When the user has an account, the information on Page 1 (the home) is personalised to the school linked to the account. | `D2:L0297` (baseline), `D2:L0088` (B); A3 §3 row 6, R1 | No decision yet | = ACC-C05, AQ-C62. Replaced in D1 by `D1:L0026–L0027` (**D1 proposal**: no personalisation on the home, separate dashboard). Inside Part C, L0297 (personalised home) and L0305 / L0399 (dashboard replaces home) can both be read as "Page 1 = home or dashboard" (A3 R1). DEC-004 makes M1 and M6 separate modules. Q03. |
| HOME-C20 | After sign-in, users are redirected to a personalised dashboard matching their role. | `D1:L0027`; A3 §3 row 7, R1; A1 `D1-028` | No decision yet | **D1 proposal.** = MAP-C60. With one account holding several roles (DEC-010, DEC-015), "their role" is ambiguous; representative tasks live in "My school" (DEC-040, FR-MAP-027). Q01. |
| HOME-C21 | For a visitor, the home is not personalised by area; "at this stage" it shows only the most topical and general air-pollution information (Part B: "not personalised at all", "the hottest information"). | `D2:L0316` (baseline), `D1:L0049`, `D2:L0104` (B); A1 `D1-052`; A3 §4 | Consistent with DEC-045 | = AQ-C60. City-level display (FR-AQ-019), not a nearest-station value. "At this stage" may hint at later personalisation (Q03). |
| HOME-C22 | A general user's account is used almost as without sign-in: the handbook and feedback board do not change; on the map they can additionally request a representative's contact; Page 1 differs (dashboard). | `D2:L0397–L0399` (baseline), `D1:L0132–L0134`, `D2:L0180–L0182` (B) | No decision yet | Reactions differ: FR-ACC-002. Contact requests → area `HELP`. For HOME only the Page 1 difference matters (Q02). |
| HOME-C23 | A school account uses two pages only: updating progress on Page 2, and tracking approval on Page 1, where after sign-in it sees the number of updates sent, their approval state and the updates not yet approved. | `D2:L0407`, `D2:L0409`, `D2:L0411` (baseline), `D1:L0142–L0146`, `D2:L0186–L0190` (B) | Consistent with DEC-040 | Tracking is part of the "My school" area (FR-MAP-027, FR-SUB-009). Whether a representative lands there after sign-in: Q01. |
| HOME-C24 | Admin page: the management board monitors the whole system and reviews user opinions and school proposals for publication. | `D1:L0030`; A3 §3 row 10 | No decision yet | **D1 proposal.** → area `ADM`. Landing page for staff: Q01. |
| HOME-C25 | Air-quality data stable enough to show users is the foundation for Page 1 (home) and for the personalised dashboard after sign-in; personalising at school level or near a school needs more demanding data. | `D2:L0473` (baseline), `D1:L0208`; A3 R15 | Consistent with DEC-009 | = AQ-C30, MAP-C78. Treats home and dashboard as distinct. |

### 1d. Today's air-quality block

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C26 | The home has a block titled "What is today's air-pollution level?" (Mức độ ô nhiễm không khí hôm nay là bao nhiêu?). | `D2:L0309` (baseline), `D1:L0042`, `D2:L0099` (B) | Consistent with DEC-045 | Title vs hourly values: Q07. |
| HOME-C27 | As soon as they arrive, users see today's air-quality index (AQI). | `D2:L0310` (baseline), `D1:L0043`, `D2:L0100` (B); A1 `D1-047` | Consistent with DEC-045 | = AQ-C59. Content fixed by FR-AQ-019 (headline = highest station, named, then the station list), "used by area HOME". |
| HOME-C28 | The home AQI is updated automatically every day. | `D2:L0310` (baseline), `D1:L0043`, `D2:L0101` (B); A1 `D1-048`; A3 R6 | Superseded by DEC-009 | = AQ-C38. Hourly (FR-AQ-008). |
| HOME-C29 | Colours, driven by the current AQI, let users recognise the level: green = good air; yellow–orange = take care; red–purple = harmful to health, especially for children. | `D2:L0311–L0314` (baseline), `D1:L0044–L0047`, `D2:L0102` (B); A6 X2 | Consistent with DEC-044 | = AQ-C02, MAP-C30. "Driven by the current AQI" is a **D1 proposal** (editorial). Three groups only; FR-AQ-004 sets the six VN_AQI bands or the US EPA categories. |
| HOME-C30 | Next to the AQI number, a short explanation answers "At this pollution level, what should children watch out for?" | `D2:L0315` (baseline), `D1:L0048`, `D2:L0103` (B); A1 `D1-050` | Consistent with DEC-047 | = AQ-C80. FR-AQ-025 (VN_AQI, draft label) / FR-AQ-026 (US AQI, EPA text — all values in the demonstrator, DEC-051). On the headline only or on every listed station: Q07. |
| HOME-C31 | The block's purpose is to bring users immediately into the "world of air quality", where related information is taken seriously and updated regularly. | `D2:L0316` (baseline), `D1:L0049`, `D2:L0104` (B); A1 `D1-051` | Consistent with DEC-009 | = AQ-C44. |
| HOME-C32 | Items 1 (today's air quality) and 2 (infographic) are not yet published on the website because the team lacks official data and expert advice; they are clear ideas and can go online once conditions are met (Part B: "easily", "still at idea stage"). | `D2:L0308` (baseline), `D1:L0041`, `D2:L0098` (B); A1 `D1-046`, `D1-225`; A3 §4 | Consistent with DEC-002 | = AQ-C10. DEC-009 / DEC-043 let the AQ block go online with the labelled interim source once WAQI is notified (FR-AQ-007); the infographic stays draft (CON-007, HOME-C42). "Mục 1 và mục 2" are unnumbered in D1 (A1 `D1-225`). |
| HOME-C33 | Objective 0: deploy a platform to centralise and process real-time air-pollution data for Hanoi. | `D1:L0019`; A3 §3 row 4, R5 | Superseded by DEC-009 | **D1 proposal.** Hourly; no "real-time" wording (FR-AQ-013). |
| HOME-C34 | Earliest draft: the home shows the live (trực tiếp) daily air-pollution level; the data source is left blank, as are the home's information sources. | `D2:L0004`, `D2:L0008` (A); A2 `D2A-005`, `D2A-006`, `D2A-011` | Superseded by DEC-009 | **Part A only.** = AQ-C11. Source now fixed (DEC-009, DEC-043). |
| HOME-C35 | Earliest draft: an "Actif carte" on the home — an interactive map of the current air-pollution situation in Hanoi. | `D2:L0005` (A); A2 `D2A-007` | No decision yet | **Part A only.** = AQ-C63, MAP-C76. DEC-045 gives a station list; DEC-038 excludes an AQ layer on the *school* map only. A station map on the home is not decided: Q08. |
| HOME-C36 | Reference pages for air-quality display: IQAir air-quality map; AQICN Hanoi "US Embassy" station page; aqi.in Hanoi dashboard. | `D4:L0094–L0097`; A6 2b | No decision yet | **D4 only**, UI reference. The US-Embassy feed stopped in March 2025 (A6 2b). Attribution: FR-AQ-006. |
| HOME-C37 | Prototype home alert banner: "Air Quality Alert: Unhealthy (AQI: 156) · AI-Enhanced · Current air quality in Hanoi is Unhealthy (AQI: 156). Schools should consider keeping students indoors during breaks and physical education classes. Updated 30 minutes ago." | `D4:L0003` (prototype); A5 §9 | No decision yet | **Prototype only.** = AQ-C96. No source or index (SC-3); "AI-Enhanced" is M8 (Won't, DEC-004). A pollution-episode banner on the home is not decided: Q22. |

### 1e. Infographic

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C38 | Block "How does air pollution affect children?": the infographic presents, briefly and visually, (a) how air pollution affects children's respiratory system, (b) why children are more sensitive than adults, (c) groups of children needing special attention (asthma, allergic rhinitis, etc.). | `D2:L0317–L0321` (baseline), `D1:L0050–L0054`, `D2:L0105–L0109` (B); A1 `D1-053` | Consistent with DEC-004 | M1 "health awareness". General health information, no personal data (DEC-011 not affected). Review: HOME-C42. |
| HOME-C39 | Infographic information is visual and easy to understand, built on images, keywords and accessible messages. | `D2:L0322` (baseline), `D1:L0055`, `D2:L0110` (B); A1 `D1-054` | Consistent with DEC-004 | Image-only content raises accessibility questions (Q09, `NFR`). |
| HOME-C40 | The infographic's information may be simplified from the handbook (Trang 3) or written separately. | `D2:L0322` (baseline), `D1:L0055`, `D2:L0110` (B) | No decision yet | Q09. |
| HOME-C41 | Where simplified from the handbook, the infographic uses images, keywords and accessible messages, while the handbook gives reasoning, evidence and clear references in a logical, basic style for readers who want depth. | `D2:L0322` (baseline), `D1:L0055`, `D2:L0110` (B); A1 `D1-055` | Consistent with DEC-004 | Implies a path from infographic to the handbook for depth (Q09). Borderline `HBK`. |
| HOME-C42 | The infographic is not yet published because the team has no expert advice (item 2 of `D1:L0041`). | `D2:L0308` (baseline), `D1:L0041`; A1 §7 | Consistent with CON-007 | Labelled draft / sample until expert review (V&S §4.2: "health advice — sample or draft, labelled"). Label wording: Q09. |
| HOME-C43 | Earliest draft: the home includes an infographic on the effects of air pollution on children's health. | `D2:L0006` (A); A2 `D2A-008` | Consistent with DEC-004 | **Part A only.** |
| HOME-C44 | Homepage static/CMS content includes infographics on air-pollution impacts: 5–10 items. | `D3:L0108–L0110`; A4 `D3-095`, `D3-096` | Consistent with DEC-004 | D3 Priority 4. D1 describes one infographic block with three points; D3 asks for 5–10 items. Q09. |
| HOME-C45 | Child respiratory-health expertise is needed so that recommendations do not mislead, cause panic or exceed community advice; the student team cannot itself confirm content is correct and safe enough to disseminate; UNDP could help standardise the popularisation content of Trang 1 (home) and Trang 3 (handbook) on an evidence base. | `D1:L0215`, `D1:L0248`, `D1:L0278–L0282`, `D2:L0545` (baseline) | Consistent with CON-007 | = AQ-C84. Who reviews: Q09; ASM-004. |
| HOME-C46 | Authoritative anchors exist for child-health messages: Ministry of Health advice (04/12/2025) — from AQI 101 reduce prolonged strenuous outdoor exercise and rinse nose / gargle with saline; at 201–300 children avoid outdoor activity and wear masks able to filter PM2.5; WHO has no child-specific mask recommendation; UNICEF suggests fitted KN95 / KF94 / FFP2; no mask-brand recommendations on the platform. | A6 Items 9–10 (checks `D2:L0060`, `D3:L0050–L0051`, `D1:L0138`); `D1:L0095` | Consistent with CON-008 | **A6 only.** DEC-047 already uses the MoH Dec 2025 advice for level texts; infographic content must not contradict CV 6356 / 5095 (CON-008). Q10. |

### 1f. Highlights ("Điểm tin chính": map / handbook / feedback board)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C47 | The home has a "key news" (Điểm tin chính) section of shortcuts taking users to the school map, the handbook and the feedback board, to help them use the website more effectively. | `D2:L0323–L0325` (baseline), `D1:L0056–L0058`, `D2:L0111–L0112` (B); A1 `D1-056` | Consistent with DEC-004 | Glossary has no term for this section; "highlights" is used here (Q16). |
| HOME-C48 | The key-news section is only a teaser; the detailed functions of the map, handbook and feedback board are described in their own sections. | `D2:L0329` (baseline), `D1:L0062`, `D2:L0116` (B) | Consistent with DEC-004 | — |
| HOME-C49 | Map highlights: cases of schools that have just (vừa) successfully implemented a new solution; clicking leads to the school map. Part B: schools that "have implemented" (đã). | `D2:L0326` (baseline), `D1:L0059`, `D2:L0113` (B); A1 `D1-057`; A3 §4 | No decision yet | Moved from MAP. = MAP-C66, SUB-C92. Only *implemented (verified)* statuses (FR-SUB-012, FR-MAP-025); recency from FR-SUB-017's date. In the demonstrator no real school has a verified group (DEC-025) → HOME-D09. Selection rules and click target: Q11. |
| HOME-C50 | Handbook highlights: the home extracts the most recently updated handbook content to introduce it to (new) users; clicking leads to the handbook. | `D2:L0327` (baseline), `D1:L0060`, `D2:L0114` (B: "người dùng mới vào"); A1 `D1-058` | No decision yet | Borderline `HBK` (not yet agreed). Provider content is in a separate section with a warning (`D1:L0095`): eligible for highlights? Q12. Demonstrator articles are sample (SC-2). |
| HOME-C51 | Feedback highlights: users see featured (nổi bật) feedback and can click it; the website then takes them to the feedback board, where they can leave a reaction or share it on other social networks, but cannot comment. Part B: "those feedback items", no "featured" qualifier. | `D2:L0328` (baseline), `D1:L0061`, `D2:L0115` (B); A1 `D1-059`–`D1-061`; A3 §4, R11 | No decision yet | Featuring rule undefined (A3 R11: reaction count or staff pick?). Reactions need sign-in (FR-ACC-002). Q13. |
| HOME-C52 | The feedback board's function of collecting reports on pollution causes and air-related difficulties is introduced first in the home's key-news section. | `D2:L0366` (baseline), `D1:L0100`, `D2:L0152` (B) | Consistent with DEC-004 | — |
| HOME-C53 | A submitted report that does not break the community standards is accepted and posted at the top of the feedback board; the upper half of the board shows accepted reports for others to see and interact with. | `D1:L0101`, `D1:L0103` | No decision yet | Borderline `FBK`. Implies featured feedback is drawn from accepted (published) reports only (HOME-D10, Q13). |
| HOME-C54 | Reactions (typically Verify or Innovate) express interest and raise the weight of an issue; sharing spreads discussion; comments are excluded to limit personal attacks and keep the site an information resource. | `D1:L0113–L0114` | No decision yet | Borderline `FBK`. "Weight" is a possible basis for "featured" (inference only). Q13. |
| HOME-C55 | Earliest draft: a résumé of new policies being applied by schools on air pollution, leading to Page 2 (map). | `D2:L0007` (A); A2 `D2A-009`, `D2A-010` | No decision yet | **Part A only.** = MAP-C67. Overlaps HOME-C49 and D3 "policy summaries" (HOME-C60). Q14, Q19. |
| HOME-C56 | Prototype home: "Featured Cross-Sector Stories" (mock stories from malls, schools and a library, Sep–Oct 2023). | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-001 | **Prototype only.** The idea of featuring success stories on the home is not in D1–D3 (Q12). |
| HOME-C57 | Once a school's implementation is shown on the map, operators may interview the school (lessons, success factors, advice) and compile it into the handbook's experience section. | `D1:L0179–L0183` | No decision yet | Borderline `HBK` (success stories). Possible link between map and handbook highlights (Q12). |

### 1g. Homepage content (D3 §4.1)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C58 | Group 4 "Content and resources" is Priority 4; the homepage has static / CMS content. | `D3:L0107–L0109`; A4 `D3-094`, `D3-095` | No decision yet | Lowest D3 priority vs M1 in the first release (DEC-004); MoSCoW: Q25. Infographics (L0110) are HOME-C44. |
| HOME-C59 | Homepage content: scientific research — 10–15 papers. | `D3:L0111`; A4 `D3-097` | No decision yet | Not in D1/D2. Home or handbook: Q14. Borderline `HBK`. |
| HOME-C60 | Homepage content: policy summaries — 5–7 policies. | `D3:L0112`; A4 `D3-098` | No decision yet | Which policies (official directives such as CV 6356 / CV 5095, CON-008, or schools' own policies as in `D2:L0007`)? Q14. Borderline `HBK`. |
| HOME-C61 | Homepage content: testimonials (no quantity given). | `D3:L0113`; A4 `D3-099` | No decision yet | Demonstrator has no real users (DEC-002): any testimonial would be fictitious and must be labelled sample (SC-2); prototype testimonials name real venues (A5 §9). Q14. |
| HOME-C62 | A CMS (Strapi, Contentful) may be used, or the content hard-coded in the initial phase. | `D3:L0114`; A4 `D3-100`; A6 Item 11 | No decision yet | Italic aside in D3. A6: Strapi Community is free (MIT, self-hosted); Contentful paid plan from €300/month — prefer hard-coded or self-hosted Strapi. Who edits: Q15. → `ADM`, `NFR`. |
| HOME-C63 | A resource centre holds guidance documents (PDF, video), response-scenario templates, checklists, case studies and FAQs, plus funding opportunities for schools. | `D3:L0115–L0123`; A4 `D3-101`–`D3-106` | No decision yet | Borderline `HBK`; listed here only because it overlaps papers / policies (Q14). |
| HOME-C64 | Open question: which websites provide articles and knowledge about air pollution? | `D4:L0090`; A5 `D4-090` (§2) | No decision yet | **D4 only.** Content sources for home and handbook (Q09, Q14). |

### 1h. Intro, mission, call to action, navigation

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C65 | Motivation and spirit: build a bridge between schools with clean-air solutions and schools lacking reliable information; be a direct support channel (information, procedures, resources); schools with solutions gain reputation and inspire; schools without find reliable, easy information, relationships and a practical call for help. | `D2:L0286` (baseline), `D1:L0013` | No decision yet | Candidate content for the intro (HOME-C02). V&S §1.3 vision is the approved wording basis. Q05. |
| HOME-C66 | General objective: a digital platform connecting and supporting Hanoi schools in reducing the impact of air pollution on children's health (D1 adds "especially pupils in Hanoi"), through transparency, sharing good practices and data-based adaptation recommendations. | `D2:L0289` (baseline), `D1:L0016`, `D2:L0080` (B) | Consistent with DEC-001 | Clause is a **D1 proposal** (editorial). Mission wording basis (Q05). |
| HOME-C67 | Objective 4: become Hanoi's official portal recording reports on pollution causes around schools and implementation difficulties. | `D2:L0294` (baseline), `D1:L0023`, `D2:L0085` (B "is the official portal"); A3 R12 | Superseded by DEC-003 | The home must not present this objective as is (HOME-D04). |
| HOME-C68 | The proposal is made by an interdisciplinary student team that took part in UN Volunteers work on Hanoi air pollution; targeted partner UNDP Vietnam; pilot scope Hanoi. | `D2:L0277–L0279` (baseline), `D1:L0004–L0006` | No decision yet | Whether the home names the team or UNDP: DEC-003 (wording changes only after a formal agreement). Q20. |
| HOME-C69 | Prototype calls to action: "Join the Community" and "Explore Stories" (hero); "Log in" and "Register Facility" (header). | `D4:L0002` (image), `D4:L0003` (prototype); A5 §8 | Superseded by DEC-016 | **Prototype only.** Facility self-registration: `Rejected` (DEC-001, DEC-010; representative role by invitation only, DEC-016). "Join" → general-user registration (FR-ACC-003) remains possible: Q17. |
| HOME-C70 | Prototype navigation: Home · Stories · Map · Best Practices · Community. | `D4:L0002` (image); A5 §8 | Superseded by DEC-004 | **Prototype only.** "Community" (forums) is M8, Won't; Stories / Best Practices ≈ handbook. Nav items: Q16. |
| HOME-C71 | Prototype "Key Features" cards: Cross-Sector Sharing (Share a Story), Interactive Map (View Map), Community Forum (Join Discussions), Smart Alerts (Manage Alerts). | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-004 | **Prototype only.** = MAP-C68 (map card). Cross-sector also DEC-001. Alerts → `DASH` / `NOTIF`. |
| HOME-C72 | Prototype footer: platform links, facility types, placeholder contact (email, phone), "© 2023 AirConnect Hanoi". | `D4:L0003` (prototype); A5 §9 | Superseded by DEC-001 | **Prototype only.** Footer contact / privacy notice / terms: Q21 (`NFR`). |

### 1i. Superseded vision, prototype and existing code

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-C73 | Product description: a platform connecting facility managers across schools, shopping malls and public spaces in Hanoi for cross-sector knowledge exchange and healthier indoor environments. | `D4:L0003`; A5 §1 | Superseded by DEC-001 | **D4 only.** Glossary: *facility manager* → *school representative*. |
| HOME-C74 | Benefits for target users: educational (commercial-grade solutions for school budgets; emergency partnerships with nearby malls; better learning environments, student health and academic performance), commercial, public and "all participants". | `D4:L0040–L0057`; A5 §3, §10 | Superseded by DEC-001 | **D4 only.** Only "better learning environments … student health" (L0044) fits a schools-only scope; the academic-performance claim has no source. |
| HOME-C75 | Long-term vision: an ecosystem across all types of public spaces; a model for cross-sector collaboration replicable in other cities. | `D4:L0082–L0083`; `D1:L0229` | Superseded by DEC-001 | Replication beyond Hanoi also in `D1:L0229` (baseline, as a long-term network aim). |
| HOME-C76 | Functions 1 (knowledge repository) and 2 (facility map) are the most critical; if resources are limited, build those first. | `D4:L0039` | Superseded by DEC-004 | **D4 only.** |
| HOME-C77 | Prototype hero: badge "Now with AI-powered insights"; H1 "Connecting Public Spaces for Cleaner Air in Hanoi"; paragraph inviting facility managers of schools, malls and public spaces; empty image placeholder; section "Serving All Public Spaces" with three sector cards. | `D4:L0002` (image), `D4:L0003`; A5 §8 | Superseded by DEC-001 | **Prototype only.** AI is M8 (Won't, DEC-004). Layout (hero + CTA + cards) is a UI reference only. |
| HOME-C78 | Prototype "AI-Powered Cross-Sector Insights": predictive alerts with a 5-day forecast, cross-sector recommendations with match %, impact reports with cross-facility benchmarking ("Top 15 %", "Top Performer"), each with a testimonial attributed to a real venue. | `D4:L0003`, `D4:L0035–L0038`; A5 §9 | Superseded by DEC-004 | **Prototype / D4 only.** Forecast `Deferred` (DEC-009); benchmarking and "top performer" contradict DEC-039; real-venue testimonials are mock. |
| HOME-C79 | Prototype "Platform Overview" mock statistics: Registered Facilities 187; Cross-Sector Stories 342; Community Posts 698; Air Quality Impact 38 % average indoor PM2.5 reduction. | `D4:L0003`; A5 §9 | No decision yet | **Prototype only.** Home statistics are not in D1–D3; if any, they must be real counts or labelled sample (SC-2); indoor PM2.5 is not measured (FR-AQ-018). Q18. |

Existing code (context only, not a source) is summarised with its
divergences in §4.

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Missing from sources | Versus decisions | Notes |
|---|---|---|---|---|
| HOME-D01 | The home's air-quality block shall be the city-level display of FR-AQ-019 (named highest station, then the station list), each value with its level (FR-AQ-004), source, index and time (FR-AQ-012, SC-3), interim attribution (FR-AQ-006), and stale / no-data handling (FR-AQ-020, FR-AQ-021). | Sources speak of one "AQI of today" (`D1:L0043`). | Implied by DEC-045 (not in sources) | Reference, not a restatement: the HOME row only places FR-AQ-019 on the home. |
| HOME-D02 | On the home, a US AQI value shows the US EPA health description (citing EPA); the draft Ministry of Health / CV 5095 advice appears only next to VN_AQI values. | `D1:L0048` asks for one child-focused text. | Implied by DEC-051 (not in sources) | FR-AQ-025 / 026. In the demonstrator the home shows EPA texts only. |
| HOME-D03 | Home copy shall not describe air-quality data as "live" or "real-time". | `D1:L0019` says real-time; `D2:L0004` says "trực tiếp". | Implied by DEC-009 (not in sources) | = FR-AQ-013. Existing code says "Live Air Quality Insights … real-time data" (§4). |
| HOME-D04 | Any intro, mission or "about" text on the home presents AirConnect Hanoi as an independent community platform run by the project team; it does not claim to be an official portal, nor present a partner (e.g. UNDP) as such before a formal agreement. | No source text addresses home wording. | Implied by DEC-003 (not in sources) | CON-004. Q05, Q20. |
| HOME-D05 | Every sample or draft item reachable from the home (infographic draft, sample handbook articles in highlights, data created during a live demonstration) is visibly labelled as sample or draft. | Sources never mention labelling. | Implied by DEC-002 (not in sources) | SC-2; FR-SCH-026, FR-SUB-034. A global "demonstrator" notice: Q06. |
| HOME-D06 | The infographic is labelled "draft — not yet reviewed by experts" (or similar) and is not presented as expert advice until reviewed. | `D1:L0041` withholds it instead of labelling it. | Implied by CON-007 | V&S §4.2. Label wording and reviewer: Q09. |
| HOME-D07 | Map highlights show only *implemented (verified)* group statuses; pending, changes-requested and rejected items, difficulty reports and the school situation never appear on the home. | `D1:L0059` does not say "verified". | Implied by DEC-030 (not in sources) | With DEC-024, DEC-031; FR-MAP-025, FR-SUB-020. |
| HOME-D08 | Highlights never select, order or rank schools by completion score; the home has no "top schools" view. | Not in sources. | Implied by DEC-039 (not in sources) | = MAP-D07; FR-MAP-012. Contrast HOME-C78. |
| HOME-D09 | In the demonstrator no real school has a verified group, so map highlights are empty except during a live demonstration; the home needs an empty state, and live-demonstration items are labelled sample while they exist. | Not in sources. | Implied by DEC-025 (not in sources) | FR-SCH-023, FR-SCH-025, FR-SCH-026, FR-SUB-034. Q11. |
| HOME-D10 | Featured feedback on the home shows only accepted, published reports and no personal information about the person who submitted them. | `D1:L0061` is silent on content shown. | Implied by DEC-011 (not in sources) | FR-ACC-011; `D1:L0101`. Fields shown: Q13. |
| HOME-D11 | From a featured report, a visitor can open and share it but must sign in to react. | `D1:L0061` lets "users" react. | Implied by DEC-013 (not in sources) | = FR-ACC-002 applied to the home path. |
| HOME-D12 | Home content is in English; proper names (schools, wards and communes, authorities, legal texts) keep their Vietnamese form. | Sources are Vietnamese. | Implied by DEC-012 (not in sources) | V&S risk 1. |
| HOME-D13 | The home uses the product name "AirConnect Hanoi". | `D1:L0009` "Hanoi Airconnect" (provisional). | Implied by DEC-014 (not in sources) | Existing code already does. |
| HOME-D14 | Home copy addresses Hanoi schools, pupils, parents and school staff; it does not address "facility managers" or other sectors. | D4 and prototype do the opposite. | Implied by DEC-001 (not in sources) | Existing code diverges (§4). |
| HOME-D15 | A "join" call to action on the home leads to general-user registration (16+, email verification); the home offers no self-service school or facility registration, since the representative role is by invitation only. | No CTA in D1–D3. | Implied by DEC-016 (not in sources) | With DEC-013, DEC-018, DEC-019; FR-ACC-003–006, FR-ACC-023. Q17. |
| HOME-D16 | The home does not promote forums, a marketplace or AI insights. | D4 / prototype promote them. | Implied by DEC-004 (not in sources) | M8 `Won't (this release)`. Existing code card "Community & Expert Network … forums" diverges. |
| HOME-D17 | The home shows no public air-quality history chart and no forecast. | `D3:L0027` asks for charts and forecasts. | Implied by DEC-046 (not in sources) | FR-AQ-023, FR-AQ-024. |

---

## 3. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Landing page after sign-in** (moved from ACC). One account can hold *general user* + *school representative* + staff roles (DEC-010, DEC-015). Where does each person land: personal dashboard (M6), "My school" (DEC-040), staff tools, or back to the page they came from? Is there a role switch? What does a general user without a linked school land on (DEC-020, AQ Q24)? Shared with `DASH`. | `D1:L0027` (D1 proposal), `D1:L0134`, `D1:L0144–L0146`, `D1:L0030`; HOME-C17, C18, C20, C23, C24; ACC Q15 |
| Q02 | **Can a signed-in user still open the public home?** Baseline says the home is "shown only if not signed in" (`D1:L0038`) and the dashboard replaces it (`D1:L0134`). Options: (a) home unreachable when signed in (redirect `/` to dashboard); (b) home stays reachable (e.g. logo, nav item), dashboard is the landing page only. Under-16 pupils are always visitors (DEC-013). | `D1:L0038`, `D1:L0134`, `D2:L0095`; HOME-C17, C22; ACC-C04; existing Header (logo always links "/") |
| Q03 | **Personalised home vs separate dashboard.** Part C personalises the home to the linked school (`D2:L0297`); D1 proposes no personalisation on the home and a separate dashboard (`D1:L0026–L0027`). Does anything on the home change for a signed-in user (e.g. a "your linked school" card with nearest-station value, a link to the dashboard)? | `D2:L0297`, `D2:L0088`, `D1:L0026–L0028`, `D1:L0049` ("at this stage"); HOME-C19, C21; AQ Q26, AQ-C62 |
| Q04 | **Numbering → names and route.** Confirm that "Trang 0 / Trang 1" disappear in favour of module names (M1 *public home*) and that the home is the site root. What is the user-facing name of the page ("Home")? | `D1:L0026`, `D1:L0037`, `D1:L0280`, `D2:L0304`; HOME-C14–C16; glossary *module* |
| Q05 | **Intro / mission block.** The project-introduction role of the home exists only in a D1 proposal (`D1:L0026`). Is there an intro / mission / "about" block on the home? Wording basis: V&S §1.3 vision, `D1:L0013`, `D1:L0016`; must respect DEC-003. Where does it sit relative to the AQ block ("as soon as they arrive", `D1:L0043`)? | HOME-C02, C65, C66, C67, D04 |
| Q06 | **Coverage / independence / demonstrator notice on the home.** DEC-042 / FR-MAP-004 put a coverage and independence statement on the map. Does the home need its own statement (independent platform, demonstrator with sample content and an interim air-quality source), and where (banner, footer, "about")? | DEC-002, DEC-003, DEC-042; FR-MAP-004; HOME-D04, D05 |
| Q07 | **Air-quality block details.** (a) Title "today's level" vs latest hourly values — show "today" at all? (b) Health text on the headline station only, or on every listed station? (c) How many stations are listed, in what order (value desc. / name)? (d) If the highest station is out of date (FR-AQ-020), is the headline the highest among recent values, or that stale station? (e) Where the interim attribution and the "US AQI — AQICN" label sit. (f) What the home shows before WAQI is notified (FR-AQ-007) — "No recent data" (FR-AQ-021)? | `D1:L0042–L0049`; DEC-045, DEC-051; FR-AQ-019–021, FR-AQ-006, FR-AQ-007; AQ Q04, Q05, Q07 |
| Q08 | **Station map on the home** ("Actif carte", Part A). A map of monitoring stations with their latest values on the home, or the station list only (DEC-045)? DEC-038 forbids an AQ layer on the school map only. | `D2:L0005`; HOME-C35; MAP Q17, AQ-C63 |
| Q09 | **Infographic.** (a) How many: one block with the three points of `D1:L0051–L0054`, or 5–10 items (`D3:L0110`)? (b) Format: image(s) or text + illustrations (accessibility)? (c) Source: simplified from handbook articles (with a link "read more") or written separately (`D1:L0055`)? (d) Who authors (editor? `D1:L0191`) and who reviews (expert, ASM-004; UNDP, `D1:L0280`)? (e) Does it cite references (MoH Dec 2025, WHO, UNICEF — A6 Items 9–10)? (f) Exact draft label (CON-007) — reuse "Draft — not yet reviewed by experts" of DEC-047? | HOME-C38–C46, D06 |
| Q10 | **Infographic content limits.** Mask and ENT-hygiene advice for young children is thin (A6 Item 10); vulnerable groups (asthma, allergic rhinitis) are named in `D1:L0054`. Which statements are allowed before expert review, and must every statement be consistent with CON-008 thresholds? | HOME-C46; A6 Items 9–10; CON-007, CON-008 |
| Q11 | **Map highlights selection** (moved from MAP). Which event qualifies as "just implemented a new solution": a group newly *implemented (verified)* by its FR-SUB-017 date? How recent (e.g. last 30 days)? How many items, ordered by date? One item per school or per group? Does a click open the school page (FR-MAP-019) or the map filtered on that group (FR-MAP-024)? Empty state in the demonstrator (HOME-D09)? | `D1:L0059`, `D2:L0326`, `D2:L0113`; HOME-C49, D07–D09; MAP Q24, MAP-C66, SUB-C92 |
| Q12 | **Handbook highlights.** How many latest articles; ordered by publication or update date? Are provider articles (`D1:L0095`, separate section with warning) and success stories (`D1:L0177–L0183`, `D3:L0101–L0106`) eligible? How is sample content labelled? | `D1:L0060`, `D2:L0114`, `D2:L0327`; HOME-C50, C56, C57 (borderline `HBK`) |
| Q13 | **Featured feedback.** What makes a report "featured" (nổi bật): number of opinions (`D1:L0113` "weight"), chosen by an operator or moderator, most recent, or a mix? How many? Which fields are shown (title, school / place, opinion counts, progress summary `D1:L0124`)? Are reports about the website itself (`D1:L0033`) excluded? Can a featured report be un-featured? | `D1:L0061`, `D2:L0328`, `D2:L0115`, `D1:L0101`, `D1:L0113–L0114`; A3 R11; HOME-C51, C53, C54, D10, D11 (borderline `FBK`) |
| Q14 | **D3 §4.1 content: home or handbook?** Research papers (10–15), policy summaries (5–7 — which policies: city directives CV 6356 / 5095, national plan, or schools' policies as in `D2:L0007`?), testimonials (allowed at all in a demonstrator without real users, DEC-002?). Same question for the resource centre (`D3:L0115–L0123`). | `D3:L0108–L0123`, `D2:L0007`, `D4:L0090`; HOME-C55, C58–C64 |
| Q15 | **CMS vs hard-coded home content.** Hard-code for the demonstrator, self-hosted Strapi, or the platform's own editor tools (as for handbook articles)? Which role edits home content (editor, DEC-015)? Update cadence? | `D3:L0114`; A6 Item 11; HOME-C11, C62 (→ `ADM`, `NFR`) |
| Q16 | **Navigation.** Which items appear in the main navigation for visitors and for signed-in users (Home, School map, Handbook, Feedback board, Sign in / Join, Dashboard, My school, staff tools)? Labels must follow the glossary (e.g. "Handbook", not "Resources"). Name of the highlights section in the UI (glossary term?). | `D1:L0057`; HOME-C47, C70; existing Header (§4) |
| Q17 | **Calls to action.** Is there a "Join" / "Sign in" CTA on the home? Wording for people under 16 (who cannot register, DEC-013)? A message for schools wishing to take part (by invitation only, DEC-016 — e.g. "contact us")? Social sharing of home content? | `D1:L0036`, `D1:L0204`; HOME-C09, C13, C69, D15 |
| Q18 | **Home statistics.** Any counts on the home (participating schools, verified groups, published articles, accepted reports)? If so, real counts only — never sample figures presented as real (SC-2). | HOME-C79; DEC-002 |
| Q19 | **Part A "résumé of policies applied by schools".** Dropped, merged into map highlights (HOME-C49), or into D3 policy summaries (HOME-C60)? | `D2:L0007`; HOME-C55 |
| Q20 | **Team and partner identity.** Does the home name the student team, UNV / UNDP research origin (`D1:L0009`, unverifiable per A6 X4) or UNDP as targeted partner? DEC-003 limits partner wording until a formal agreement. | `D1:L0004–L0006`, `D1:L0009`; HOME-C68, D04 |
| Q21 | **Footer and legal pages.** Contact, privacy notice (CON-001 requires one), terms of use, data attribution — on every page, owned by `NFR`; confirm the home relies on the shared footer. | HOME-C72; A6 Item 8 |
| Q22 | **Pollution-episode banner.** Should the home show a prominent notice when the headline reaches a high level (e.g. VN_AQI ≥ 151 / ≥ 301, CON-008), as in the prototype banner? Or are alerts only in the dashboard / notifications (`DASH`, `NOTIF`)? | HOME-C37; `D3:L0100`; CON-008 |
| Q23 | **Order of home sections.** Sources give AQ block → infographic → highlights (`D1:L0042–L0062`). Keep this order; where do intro and CTA go? | HOME-C26, C38, C47 |
| Q24 | **Who is "the user" on the home.** Sources address newcomers (`D1:L0040`, `D2:L0114` "người dùng mới vào"); D4 / prototype address facility managers. Confirm primary audience: pupils, parents, teachers, school staff (V&S §3.1 visitor). | HOME-C03, C08, D14 |
| Q25 | **Priorities.** M1 is in the first release (DEC-004), but D3 puts all homepage content at Priority 4 and D1 withholds the AQ block and infographic. Which home elements are Must / Should / Could for the demonstrator? | `D3:L0107`; `D1:L0041`; HOME-C32, C58 |

---

## 4. Coverage note

**Decision and product documents read:** `decision-log.md` v0.3 (ISS-001–014,
DEC-001–051 in full); `glossary.md` v1.2 (all); `vision-and-scope.md` v1.3
(all, esp. §2.1 BR-001, §2.2 SC-2/SC-3, §3.1, §4.1 M1, §4.2, §5 CON-004,
CON-007, CON-008, §7 risks 1, 6, 8); `requirements-register.md` (areas table;
ACC §1.1–1.3, §1.8, §1.9; SCH rows FR-SCH-001–027 headings; SUB rows
FR-SUB-009–034; MAP §4.1–4.8 all; AQ §5.1–5.8 all); `sources/README.md`;
`AQ_candidates.md` (format; §1 opening; §1f, §1k; Q04–Q26; coverage note);
HOME-relevant rows of `ACC_candidates.md` (C04, C05, Q15),
`MAP_candidates.md` (C30, C60, C66–C68, C76, C78, D07, Q17, Q24) and
`SUB_candidates.md` (C92).

**Extractions opened:** `D1_proposal_latest.txt` L0001–L0334 (L0001–L0137 in
full; L0138–L0334 read, long lines partly truncated, with L0191, L0201,
L0204, L0208, L0219, L0248, L0278, L0280, L0318, L0321, L0331 read in full);
`D2_proposal_drafts.txt` Part A L0001–L0064 (all); Part B L0065–L0137,
L0152, L0180–L0190; Part C L0277–L0332, L0366, L0397–L0411, L0472–L0473,
L0545, plus every keyword hit; `D3_data_web.txt` L0001–L0135 (all);
`D4_ai_platform.txt` L0001–L0101 (all).

**Analysis reports, sections read:** A1 §2 rows `D1-019`–`D1-064`, §3 note and
§3.1–3.2, §6 data table, §7, §8 #1–#8, glossary rows; A2 §2 rows
`D2A-001`–`D2A-015`, §3 Page 1, §8 #6, #25, §9 #4, glossary; A3 §2, §3 table
(all rows), §4 Home table, §5 (Part B-only list), §6 D1-only list, §7 R1–R15,
§8 #1–#6, #15; A4 §1 highlights, §2 rows `D3-094`–`D3-106`, §5 rows, §8 gaps,
§9; A5 §1, §2 rows `D4-049`–`D4-061`, §3, §8 (image), §9 (prototype, all
routes), §10, §11; A6 §2 table (all rows), §3 Items 9, 10, 11, §4, §5.

**Search terms (grep over extractions and reports):** trang chủ, Trang 0,
Trang 1, home, dashboard, đăng nhập, cá nhân hoá / cá nhân hóa, infographic,
Điểm tin, nổi bật, phổ cập, thời tiết, giới thiệu, tinh thần, chính sách,
testimonial, CMS, Strapi, hardcode, landing, highlight, featured.

**Absences confirmed by search:** no source (D1–D3) defines a call to action,
a "join" or "sign in" button, a navigation menu, a footer, a hero, home
statistics, or a mission statement block (only `D1:L0026`, D1 proposal, says
the home "introduces the project's goals"); no source defines how many
highlights, how recent, or what makes feedback "featured"; no source names
the infographic's author, reviewer, references or label; no source says
whether a signed-in user may still open the home (only that it is "shown
only if not signed in"); no source mentions a coverage, independence or
demonstrator notice; no source mentions the home for school representatives
or staff beyond role dashboards (`D1:L0027–L0030`, D1 proposal); D3's
research papers, policy summaries and testimonials appear nowhere in D1 / D2.

**Source-standing flags:** Part A only — HOME-C06, C16, C34, C35, C43, C55;
D1 yellow proposals — HOME-C02, C14, C20, C24, C33 (and clauses in C08,
C29, C66); Part B wording differences noted in C09, C19, C21, C32, C49–C51;
D3 Priority 4 — HOME-C44, C58–C63; D4 only — HOME-C36, C64, C73–C76;
prototype / image only — HOME-C37, C56, C69–C72, C77–C79; A6-only facts —
HOME-C46.

**Existing code (context only, not a source).** Read
`apps/frontend/src/app/(main)/page.tsx`,
`apps/frontend/src/components/pages/HomePage.tsx`,
`apps/frontend/src/components/layout/Header.tsx`, plus
`components/layout/Footer.tsx`, `lib/routes.ts`, `lib/auth.ts`
(`getDashboardRoute`), `middleware.ts`, `components/pages/AuthPage.tsx`
(redirect lines only). Divergences from sources and decisions:
1. Home copy is cross-sector / facility-based: "The collaborative hub for
   Hanoi's facility managers…", "AirConnect provides a collaborative platform
   for facility managers…", section "Empowering Facility Managers", card
   "…alerts for your facilities" — contradicts DEC-001 and the glossary "Do
   not use" (HOME-D14). Page metadata, by contrast, says "Platform for Hanoi
   schools…".
2. Card "Live Air Quality Insights — Get real-time data and alerts…" —
   "live" / "real-time" wording (FR-AQ-013, HOME-D03); the home shows **no
   air-quality value at all** (no FR-AQ-019 block, no source / index / time).
3. Card "Community & Expert Network — … participate in forums" — M8 forums
   are `Won't` (DEC-004, HOME-D16). Card "Shared Knowledge Base" ≈ handbook.
4. **No infographic, no highlights** (map / handbook / feedback) — the three
   source sections of the home (`D1:L0042–L0062`) are all missing; no
   sample / draft labels; no coverage or independence statement.
5. Hero ("Join the Movement", "Breathe Easier, Together."), "Our Mission"
   ("Uniting for Cleaner Air in Hanoi") and final CTA ("Ready to Make a
   Difference? … Join us now") have no source basis beyond the prototype;
   CTAs "Join us" → `/auth?mode=register`, "Login" → `/auth`; nothing
   addresses under-16 visitors or invitation-only representatives (Q17).
6. Signed-in behaviour: the home `/` stays public and is never redirected
   (`middleware.ts` guards `/dashboard` only); the logo always links to `/`;
   the first nav item becomes "Dashboard" (role dashboard) when signed in;
   after sign-in `AuthPage` pushes to the role dashboard
   (`ROLE_DASHBOARD_MAP[role]`) — matches the D1 proposal `D1:L0027`, while
   the home remains reachable (Q01, Q02). Roles are `admin` / `school` /
   `student` with one dashboard each — contradicts DEC-010 (one account,
   granted roles).
7. Navigation: Home/Dashboard · Map · **Resources** · Feedback (+ Logout) —
   "Resources" vs glossary *handbook*; no "Sign in" item in the header for
   visitors (only the home CTA) (Q16).
8. Footer: "Privacy Policy", "Terms of Service", "Contact" are non-links;
   icon buttons without targets (Q21).

**Not repeated here (covered by agreed rows):** visitors use M1 without an
account (FR-ACC-001); reactions need sign-in (FR-ACC-002); city headline and
station list (FR-AQ-019); levels, attribution, WAQI notice, hourly refresh,
time, no "live", stale / no data, no charts or forecast, health texts and
CON-008 consistency (FR-AQ-004, 006, 007, 008, 012, 013, 020, 021, 023,
024, 025, 026, 027); map coverage statement (FR-MAP-004); no ranking
(FR-MAP-012); verified information only (FR-MAP-025); date of last approved
update (FR-SUB-017); no personal information shown (FR-ACC-011).

**Counts:** Section 1 — 79 candidates (13 purpose & audience, 3 page
numbering, 9 visitor vs signed-in & landing, 12 air-quality block, 9
infographic, 11 highlights, 7 homepage content D3 §4.1, 8 intro / mission /
CTA / navigation, 7 superseded vision & prototype). Of these: 31 Consistent
(27 with a DEC — 13 DEC-004, 3 DEC-009, 3 DEC-045, 2 DEC-013, 1 each
DEC-001, DEC-002, DEC-015, DEC-040, DEC-044, DEC-047 —; 4 with a CON — 3
CON-007, 1 CON-008), 19 Superseded (8 DEC-004, 6 DEC-001, 3 DEC-009,
1 DEC-003, 1 DEC-016), 0 Conflicts, 29 No decision yet. Section 2 — 17
decision-implied candidates. Section 3 — 25 open questions.
