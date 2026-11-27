# SUB — Requirement candidates: school progress submission and review (M5)

Working input for the requirements register (area `SUB`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.1
(*solution group*, *response scenario*, *group status* with the values
*implemented (verified)* / *not yet implemented* / *not reported*,
*submission*, *review*, *review state*, *verified*, *completion score*,
*difficulty report*, *feedback report*, *school situation*, *school
representative*, *moderator*, *operator*, *administrator*, *staff*,
*research team*, *success story*, *help offer*, *pollution level*,
*sample data*). Source terms such as "Đã" / "Chưa", "BQL Website",
"Ban Điều hành", "admin", "School account", "tiêu chí", "hiện trạng" are
quoted only where the statement is about that source term.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §3); D2 Part A (`L0001–L0064`) is the earliest version, used here for the
per-group questionnaires that Part C dropped; D2 Part B (`L0065–L0273`) is an
intermediate version; D3 is the baseline for data and its yellow/red
highlights mean important / priority; D4 is a superseded cross-sector vision;
the v0 prototype (linked at `D4:L0003`) is UI reference only.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*. Where no DEC applies but an
approved constraint of Vision & Scope does (`CON-004`, `CON-007`, `CON-008`),
the constraint is named in the same pattern.

Agreed requirements of areas `ACC` and `SCH` are referenced by ID
(`FR-ACC-…`, `FR-SCH-…`) and not restated. Overlaps with the candidate files
`ACC_candidates.md` / `SCH_candidates.md` are marked "= ACC-Cnn / SCH-Cnn".

For the M5 text in D1 (`D1:L0140–L0183`, `L0080`, `L0194–L0197`,
`L0203`), every cited D1 line is identical in content to its D2 Part C
counterpart (`D2:L0405–L0448`, `L0347`, `L0459–L0462`, `L0468`). The only D1
yellow edits touching this area are `D1:L0027`, `D1:L0029`, `D1:L0030` and the
clause "đã được ban quản lý phê duyệt" in `D1:L0031` (`A3` §3 rows 7, 9, 10,
11); they are marked **D1 proposal**.

---

## 1. Candidates

### 1a. Solution groups and their questions

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C01 | Schools report progress on six solution groups: (1) pollution-level response scenario, (2) adapted facilities, (3) air-quality monitoring, (4) periodic respiratory check-ups, (5) mask-use guidance, (6) ENT-hygiene guidance. | `D2:L0336–L0341` (baseline), `D1:L0069–L0074`, `D2:L0122–L0127` (B), `D2:L0014–L0019` (A), `D3:L0045–L0051`; A4 `D3-042`…`D3-048` | Consistent with DEC-007 | Same six in every version. Existing code: 5 groups on the map, 4 in the submission form (DEC-007 consequence). D3 table yellow = priority. |
| SUB-C02 | The list of solution groups is an initial hypothesis built on the UNDP / UNV research on air pollution and children's health; after deeper consultation it can change and is easily edited on the website. | `D2:L0334–L0335` (baseline), `D1:L0067–L0068`, `D2:L0120–L0121` (B); A1 W7 | Consistent with DEC-007 | Source names no editor; DEC-007 / DEC-015: *administrator*. Whether the questions inside a group are editable too is not stated (Q05). |
| SUB-C03 | The items of a submission are the same solution groups that are shown on the school map to visitors and general users. | `D2:L0418–L0424` (baseline), `D1:L0153–L0159`, `D2:L0197–L0203` (B) | Consistent with DEC-007 | — |
| SUB-C04 | The earliest draft phrases each group as a has / has-not statement shown at each school point: (1) has or has not published a proactive response for each pollution level; (2) has or has not got facilities adapted to the harms of air pollution; (3) has or has not got a monitoring station or an online air-quality monitoring process at the school; (4) has or has not got a periodic respiratory health-check process; (5) has or has not got guidance for pupils on using standard-compliant masks correctly; (6) has or has not got guidance for pupils on correct ENT hygiene. | `D2:L0013–L0019` (A); A2 `D2A-017`…`D2A-023` | Consistent with DEC-007 | **Part A only.** Wording of groups 1, 3, 5 is narrower than the Part C names (group 1 = "published"; group 3 = "station or online process"; group 5 = "standard-compliant … correctly"). |
| SUB-C05 | Each of the six criteria has its own data table: `proactive_response_protocols`, `facilities`, `air_quality_monitoring`, `respiratory_health_checks`, `mask_usage_guidance`, `hygiene_guidance`; fields are not specified. | `D3:L0043–L0051`; A4 §4 | Consistent with DEC-007 | **Yellow = priority.** One fixed table per group sits uneasily with an administrator-editable list (DEC-007): adding a seventh group would need a new table (Q05). |
| SUB-C06 | The six items are "criteria for evaluating schools" (Sáu tiêu chí đánh giá trường học). | `D3:L0043`; A4 `D3-042` | Superseded by DEC-008 | Factual status, no grading (DEC-008); glossary "Do not use: criterion". |
| SUB-C07 | Many Hanoi schools already apply such measures: response scenarios by pollution level, installing air purifiers, air-quality monitoring, periodic respiratory check-ups, guidance on masks and ENT hygiene; the efforts are fragmented. | `D2:L0284` (baseline), `D1:L0011`; A1 §8 #26 | Consistent with DEC-007 | Context. "Installing air purifiers" falls under group 2 *adapted facilities* (inference, A1 §8 #26). |
| SUB-C08 | Expertise in school adaptation is needed so that the solution groups become actions fitting each school, not a list of scattered recommendations. | `D2:L0482` (baseline), `D1:L0217`; A1 §7 | No decision yet | Supports expert review of the group definitions and questions (Q05, Q09). |
| SUB-C09 | The student team cannot build or validate on its own: a medical standard for children's respiratory health, a technical standard for air-quality monitoring, and a minimum standard for school response scenarios. | `D2:L0509–L0513` (baseline), `D1:L0244–L0248`, `D2:L0248–L0252` (B); A6 Item 9 | No decision yet | Bears on the group 1 check (SUB-C73…C75) and on any "quality" judgement of groups 3–4. `CON-007`. |
| SUB-C10 | Group 1: if the school has published a response scenario, it is asked to enter its scenario into the system following a template ("như mẫu này"). | `D2:L0028–L0030` (A); A2 `D2A-041`…`D2A-043` | No decision yet | **Part A only.** The template is absent from the document (A2 §1: no table or image for it). Branch "not published" not specified. Full detail: §2 group 1. |
| SUB-C11 | [technical note] Group 1: the school may adjust the number of levels of its response scenario, as well as the content of each response action for each level. | `D2:L0030` (A); A2 `D2A-044`, `D2A-045`, §8 #7 | No decision yet | **Part A only.** Glossary *pollution level* = a VN_AQI category (`CON-002`); `CON-008` thresholds are VN_AQI 151 / 301. School-defined levels make the directive check (SUB-C75) and comparisons harder (Q08). |
| SUB-C12 | The resource centre holds response-scenario templates (Mẫu kịch bản ứng phó), with guidance documents, checklists, case studies and FAQs. | `D3:L0115–L0121`; A4 `D3-103` | No decision yet | Borderline → HBK. Possible source of the missing group 1 template (SUB-C10). Priority 4. |
| SUB-C13 | Group 2 asks whether the school has air purifiers in enclosed spaces and whether it has an air-quality monitoring station; if the answers are yes, it asks for the main funding source, government or international support received, the key to raising the funds, and technical / cost / distributor / construction details with difficulties, solutions and advice. | `D2:L0033–L0039` (A); A2 `D2A-049`…`D2A-054`, §8 #10–11 | No decision yet | **Part A only.** = SCH-C61 (first half). Overlaps the *school situation* item "classrooms with an air purifier" (DEC-024, FR-SCH-016) and group 3 (station). Distributor / vendor details touch the anti-advertising rule (`D1:L0095`). Full detail: §2 group 2. |
| SUB-C14 | Group 3 asks in what form the school monitors air quality — on-site station, monitoring process via the internet, or no / irregular monitoring — with follow-up questions for the first two options (process, benefits and difficulties with advice, later use of the data). | `D2:L0041–L0050` (A); A2 `D2A-055`…`D2A-064` | No decision yet | **Part A only.** = SCH-C61 (second half). The three options equal the *school situation* item "monitoring method (on-site, online, none)" (DEC-024, FR-SCH-016). No follow-up and no status mapping for option 3 (Q06). |
| SUB-C15 | Group 4 asks whether the school has any plan for periodic respiratory health monitoring of pupils or for grouping children at high risk; if yes, it asks about the check sessions and about how the school classifies pupils' health information (definition of the sensitive group, reference standard, coverage in the response scenario, awareness of parents and teachers). | `D2:L0053–L0056` (A); A2 `D2A-065`…`D2A-070` | Consistent with DEC-011 | **Part A only.** = SCH-C62. DEC-011: kept at school level; no individual data; any count is an *aggregate figure* (FR-SCH-020). The question is broader than the group name (A2 §8 #13). |
| SUB-C16 | Group 5 asks whether the school has any rule or guidance for pupils on using standard-compliant masks and wearing them correctly; if yes, against which organisation's medical recommendation the school checks "standard" masks and whether it recommends a specific mask brand; the text then breaks off mid-sentence. | `D2:L0058–L0060` (A); A2 `D2A-071`…`D2A-074` | No decision yet | **Part A only. Truncated.** No question on "wearing correctly". A6 Item 10: do not let schools or vendors recommend mask brands (`D1:L0095`). |
| SUB-C17 | Group 6 (ENT-hygiene guidance) has a heading but no question. | `D2:L0061` (A); A2 `D2A-075` | No decision yet | **Part A only. Empty.** DEC-007 consequence: questions of groups 5 and 6 are a later detailed issue. |
| SUB-C18 | [technical note] If possible, questions are split as small as possible so that schools can answer in detail. | `D2:L0046`, `D2:L0051` (A); A2 `D2A-060` | No decision yet | **Part A only.** Stated for group 3; reads as a general UX intent. Opposite direction to Part C "very simple" updates (SUB-C20…C22). |
| SUB-C19 | Content of groups 5 and 6 should cite the Ministry of Health guidance of 04/12/2025 (masks able to filter PM2.5 at AQI 201–300; nose rinsing and saline gargling from AQI 101) and be reviewed by a paediatric / ENT expert; schools and vendors should not recommend mask brands. | `D2:L0060–L0061` (A); A6 Item 10, §4 #12 | Consistent with CON-007 | **A6 only** (external fact-check, not a requirement source). Relevant if the platform suggests questions or reference answers for groups 5–6. |

### 1b. Submission form, partial updates, notes and lessons

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C20 | After signing in, the school clicks "New Submission" on the school-map module to update its progress. | `D2:L0414` (baseline), `D1:L0149`, `D2:L0193` (B); A1 `D1-139` | Consistent with DEC-010 | Via the *school representative* role and one sign-in (FR-ACC-012). Heading "Updating information is very simple" (`D2:L0413`). Location of the form (map module vs dashboard, cf. SUB-C30, C31) is UI. |
| SUB-C21 | In a submission the school can update one item at a time (Cập nhật từng nội dung một). | `D2:L0415` (baseline), `D1:L0150`, `D2:L0194` (B); A1 `D1-140` | No decision yet | Ambiguous: "one group per submission" or "item by item, as many as wanted" (A1 W1 step 3 reads "one or more") (Q02). |
| SUB-C22 | The school does not have to fill in every item. | `D2:L0416` (baseline), `D1:L0151`, `D2:L0195` (B); A1 `D1-141`; A3 §2 | No decision yet | Partial updates. Part B relaxed Part A's mandatory school situation (A3 §2); DEC-024 restores it for the school situation only (FR-SCH-017). |
| SUB-C23 | Items for which the school has nothing yet are left with the default "Chưa" (not yet); in the earliest draft, items also default to "Chưa" when the school has made no new update. | `D2:L0417` (baseline), `D1:L0152`, `D2:L0196` (B), `D2:L0024` (A); A1 `D1-142`; A2 `D2A-032`, §8 #14 | Conflicts with DEC-008 | If "Chưa" is shown as *not yet implemented*, a group the school never answered shows *not yet implemented* instead of *not reported*; the source default merges "not done" and "not reported" (A2 §8 #14) (Q03). |
| SUB-C24 | The school account holder can update the items (1)–(6) and the school situation (*); the update goes to the BQL Website's pending-confirmation queue. | `D2:L0022` (A); A2 `D2A-026`, `D2A-027` | Consistent with DEC-010 | **Part A only.** = SCH-C38 (first half). Review part: SUB-C63. |
| SUB-C25 | Items other than the school situation are optional inputs. | `D2:L0024` (A); A2 `D2A-031` | No decision yet | **Part A only.** Same intent as SUB-C22. School situation mandatory: FR-SCH-017. |
| SUB-C26 | Process: the school submits a dossier (nộp hồ sơ) per criterion → admin reviews → published on the map. | `D3:L0053–L0054`; A4 `D3-050`, §6 W1 | Consistent with DEC-008 | Reviewer = *moderator* (DEC-015). "Dossier" content undefined (fields of SUB-C05 unspecified). |
| SUB-C27 | Each review-queue entry has one submission type: criterion 1–6, school situation, or success story. | `D3:L0072`; A4 `D3-065` | No decision yet | Implies one solution group per submission; glossary *submission* allows "one or more solution groups and/or the school situation" (Q02). = SCH-C41. |
| SUB-C28 | If a group has been implemented, the school may add advice in the note field when entering its progress; this is not mandatory. | `D2:L0443` (baseline), `D1:L0178`, `D2:L0219` (B); A1 `D1-156` | No decision yet | One free-text note per group? Shared with the difficulty note (SUB-C44)? Public with the *implemented (verified)* status? (Q04). |
| SUB-C29 | When the status is "Đã", schools need to fill in information about lessons learned, to inspire other schools and spread the information. | `D2:L0026` (A); A2 `D2A-039` | No decision yet | **Part A only.** Mandatory ("cần") in Part A; optional advice note in the baseline (SUB-C28). Source weighting favours Part C (Q04). Borderline → HBK. |
| SUB-C30 | The school-level access has only two main functions: update the school's progress (New Submission, map module) and track the approval of those updates (dashboard). | `D2:L0407–L0409` (baseline), `D1:L0142–L0144`, `D2:L0186–L0188` (B); A1 `D1-135`, `D1-136` | Superseded by DEC-022 | DEC-022 adds proposed changes to the basic school record; DEC-024 adds the school situation. = ACC-C23, SCH-C37. |
| SUB-C31 | The school dashboard lets the school track, update and propose the status of its measures and results (and see linked students). | `D1:L0029`; A1 `D1-032`; A3 §3 row 9 | No decision yet | **D1 proposal.** The "linked students" part is `Rejected` (DEC-011, FR-ACC-027). = ACC-C25. Where updates are entered (dashboard vs map module): A3 R4. |
| SUB-C32 | Updating on the website is not meant to assess or rank schools, but to understand their real situation so as to plan support for each school or for many schools. | `D2:L0425` (baseline), `D1:L0160`, `D2:L0204` (B); A1 `D1-144` | Consistent with DEC-008 | = SCH-C59. Constrains the completion score (internal only) and wording of review outcomes. |
| SUB-C33 | Information from the schools themselves (progress, difficulties, lessons learned, real stories) is the "soul" of the map and handbook; without incentives and trust schools will not update; the progress-update mechanism needs institutional trust (sponsorship by a reputable organisation). | `D2:L0475`, `D2:L0507` (baseline), `D1:L0210`, `D1:L0242`; A1 `D1-184`, `D1-185` | Consistent with DEC-003 | = SCH-C29, SCH-C32. Participation depends on a partner (`ASM-006`). |
| SUB-C34 | For items with status "Đã", the school can click a button to offer help — for that item only — to schools whose status is "Chưa". | `D2:L0026` (A); A2 `D2A-040`, §8 #16 | No decision yet | **Part A only.** Borderline → HELP. = ACC-C28 (second half). Whether the item must be *verified* first is not stated. |
| SUB-C35 | A school that meets a criterion (approved) can offer help to other schools (`help_offers`); the system connects School A (needs help) with School B (offers help). | `D3:L0087–L0089`; A4 `D3-077`, `D3-078` | No decision yet | Borderline → HELP. **Yellow = priority.** Ties the help offer to an approved *submission* per group. |
| SUB-C36 | Once a school appears on the map as implemented, interested schools usually contact it themselves. | `D2:L0444` (baseline), `D1:L0179`, `D2:L0219` (B); A1 `D1-157` | No decision yet | Borderline → HELP (assumption). |

### 1c. Group status and how an answer maps to it

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C37 | Each item has a binary status: "Đã" (done) or "Chưa" (not yet). | `D2:L0014–L0019`, `D2:L0024–L0026` (A); `D2:L0417`, `D2:L0427` (baseline); A2 §4 general rules | Consistent with DEC-008 | Factual, no grade. DEC-008 adds a third public value *not reported* (SUB-C23, Q03). |
| SUB-C38 | The system lets users see the schools that have implemented a solution, or that have not implemented it or not updated it. | `D2:L0349–L0351` (baseline), `D1:L0082–L0084`, `D2:L0135–L0137` (B) | Superseded by DEC-008 | DEC-008 separates *not yet implemented* from *not reported*. Borderline → MAP. |
| SUB-C39 | On each school point the map shows progress on each solution group on four levels: bad, moyen, good, excellent. | `D2:L0345` (baseline), `D1:L0078`, `D2:L0131` (B); A1 §8 #10–11 | Superseded by DEC-008 | `Rejected` (public grading). Borderline → MAP. |
| SUB-C40 | Beside the map, a checklist filter lets users show only schools that have completed one or more solution groups, at the progress level wanted, combining several groups and levels; the earliest draft has a yes/no checklist per item. | `D2:L0346` (baseline), `D1:L0079`, `D2:L0132` (B), `D2:L0012` (A); A3 §4 | Superseded by DEC-008 | Progress levels rejected; a filter by group status remains possible. Borderline → MAP. |
| SUB-C41 | If a group has been implemented, this is shown on the school map to visitors and general users. | `D2:L0443` (baseline), `D1:L0178`, `D2:L0219` (B); A1 `D1-155` | Consistent with DEC-008 | Only after approval (SUB-C42). Borderline → MAP. |
| SUB-C42 | The map shows each school's implementation status only once approved by the management board. | `D1:L0031` (clause), `D2:L0347` (baseline rule), `D2:L0022` (A); A3 §3 row 11 | Consistent with DEC-008 | The clause in `D1:L0031` is a **D1 proposal** restating the baseline rule. = SCH-C63. |
| SUB-C43 | A school that does not yet meet a criterion (chưa đáp ứng tiêu chí) can report difficulties; a school that has met a criterion (đã đáp ứng tiêu chí, "approved") can offer help. | `D3:L0084`, `D3:L0088`; A4 §8 Ambiguities | No decision yet | D3 equates "implemented" with "approved" (review state) and uses evaluation wording ("meet the criterion"); per group or all six is unclear (A4 §8). Glossary separates *group status* and *review state* (Q01, Q03). |

### 1d. Difficulty reports

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C44 | If an item is "Chưa", the school can leave content related to a difficulty report in the note field; in the earliest draft, schools with status "Chưa" have the right to "Report" difficulties to the BQL Website. | `D2:L0427–L0428` (baseline), `D1:L0162–L0163`, `D2:L0206–L0207` (B), `D2:L0025` (A); A1 `D1-145`; A2 `D2A-033` | No decision yet | Glossary *difficulty report*: part of a submission, for a group not yet implemented. Not available for implemented groups (Q11). |
| SUB-C45 | Difficulty categories: staffing (nhân sự), information (thông tin), time (thời gian), facilities (cơ sở vật chất), permits (giấy phép), finance (tài chính). | `D2:L0429–L0435` (baseline), `D1:L0164–L0170`, `D2:L0208–L0214` (B), `D2:L0025` (A), `D3:L0085`; A1 `D1-146`; A2 `D2A-034`; A4 `D3-075` | No decision yet | Same six in all versions (order differs). Glossary lists them. Single or multiple choice not stated (A2 §5 W2) (Q11). |
| SUB-C46 | The school may add a free-text description if it wants. | `D2:L0436` (baseline), `D1:L0171`, `D2:L0215` (B), `D2:L0025` (A); A1 `D1-147`; A2 `D2A-037` | No decision yet | Free text may carry personal data (`CON-001`, DEC-011) (Q12). |
| SUB-C47 | The difficulty information helps the website management board (Ban Quản lý website) and the research team proactively contact the school to support it — not to inspect or criticise; in the earliest draft the research team contacts the school; in D3 the management board (Ban quản lý) contacts it. | `D2:L0437` (baseline), `D1:L0172`, `D2:L0216` (B), `D2:L0025` (A), `D3:L0086`; A1 `D1-148`; A2 `D2A-035`; A4 `D3-076` | No decision yet | DEC-015 gives "contact with schools, matching needs and offers" to the *operator*; the *research team* has no role (glossary *to be specified*). = ACC-C46 (Q13). |
| SUB-C48 | At present schools can report difficulties only manually, in the note field. | `D2:L0437` (baseline), `D1:L0172`; A1 `D1-149` | No decision yet | "Hiện tại" refers to the proposal's own state, not to a release (Q10). |
| SUB-C49 | In future the website will have a dedicated "report difficulty" button, so that the school ticks difficulties on a predefined list instead of writing them; the earliest draft already says the report "can be made simple with a button", with an optional detailed description. | `D2:L0437` (baseline), `D1:L0172`, `D2:L0216` (B), `D2:L0025` (A, [note kỹ thuật]); A1 `D1-150`; A2 `D2A-036` | No decision yet | Future in the baseline; tech note in Part A (Q10). |
| SUB-C50 | A school that does not yet meet a criterion files a difficulty report (`difficulty_reports`) with one of six difficulty types. | `D3:L0082–L0085`; A4 `D3-074`, `D3-075` | No decision yet | Priority 3 (D3 group 3). Lifecycle / status of a difficulty report not stated (A4 §8 Gaps). |
| SUB-C51 | Reporting a difficulty within the school's declaration and sending a feedback report on the feedback board are two different mechanisms: a feedback report (from visitors, or school staff as general users) is proactive, independent and usually more urgent; a difficulty report is a passive by-product of completing the update checklist but collects more information. | `D2:L0438–L0440` (baseline), `D1:L0173–L0175`, `D2:L0217` (B, truncated); A1 `D1-151`…`D1-153` | No decision yet | Borderline → FBK. Glossary: *difficulty report* distinct from *feedback report*. |
| SUB-C52 | Researchers and the operations board (Ban Điều hành) combine difficulty reports and feedback reports to plan support for each school or long-term solutions for many schools. | `D2:L0441` (baseline), `D1:L0176`, `D2:L0217` (B); A1 `D1-154` | No decision yet | Borderline → FBK / ADM. Implies a staff view over both data sets. |
| SUB-C53 | Schools face barriers of finance, staffing, information, facilities and administrative procedures. | `D2:L0285` (baseline), `D1:L0012`; A1 §8 #25 | No decision yet | Context. Differs from the category list (SUB-C45): no "time"; "administrative procedures" instead of "permits". |
| SUB-C54 | The school situation includes "difficulties and support needs" (Khó khăn và nhu cầu hỗ trợ). | `D3:L0063`; A4 `D3-058`, §8 #4 | Consistent with DEC-024 | FR-SCH-016. Relation to the per-group *difficulty reports* (same data, or a general statement?) is open (= SCH-C52, SCH Q05) (Q14). |
| SUB-C55 | The platform records difficulties and needs from the grassroots; well run, this is valuable data that UNDP can turn into reports, policy proposals and evidence. | `D2:L0566` (baseline), `D1:L0301–L0307`; A3 §6 #41 | No decision yet | Borderline → ADM (aggregated, anonymised exports?). |
| SUB-C56 | A research, survey and field-data support team (not needed fully at the start) aggregates feedback, carries out field surveys, supports school interviews and records unresolved difficulties. | `D2:L0462` (baseline), `D1:L0197`; A1 §7 | No decision yet | No matching staff role in DEC-015 (*research team* to be specified). Borderline → ADM. |
| SUB-C57 | The operations board knows the schools' difficulties and strengths and connects needs with matching resources to complete short- or long-term solutions. | `D2:L0458` (baseline), `D1:L0193`, `D2:L0230` (B) | Consistent with DEC-015 | *Operator* role. Borderline → HELP. |

### 1e. Review workflow and review states

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C58 | After a school sends a progress update, staff ("admin") receive a notification and must click to approve it before the information is published. | `D2:L0347` (baseline), `D1:L0080`, `D2:L0133` (B); A1 `D1-072` | Consistent with DEC-008 | Reviewer = *moderator* (DEC-015). Borderline → NOTIF. = ACC-C40, SCH-C39. |
| SUB-C59 | Approval of school updates is the responsibility of the website operations board (Ban Điều hành). | `D2:L0409`, `D2:L0412` (baseline), `D1:L0144`, `D1:L0147`, `D2:L0188`, `D2:L0191` (B); A1 `D1-136`, `D1-138`, §8 #7 | Superseded by DEC-015 | DEC-015: the *moderator* reviews submissions; the *operator* follows up feedback and contacts schools. |
| SUB-C60 | The approval mechanism "will be explained in the staffing section"; that section lists the team's duties but no steps, criteria, time limits or rejection handling. | `D2:L0412` (baseline), `D1:L0147`; A1 `D1-226`, §8 #8 | No decision yet | Gap (Q15–Q18). |
| SUB-C61 | A content and school-update moderation team approves the progress updates sent by schools, checks that the information is plausible, and ensures there are no serious errors or abuse of the system; this matters because the public school map affects the credibility and reputation of the website and of the participating schools. | `D2:L0459–L0460` (baseline), `D1:L0194–L0195`; A1 `D1-168`, `D1-170`; A3 §4 Resources | Consistent with DEC-015 | Only review criteria stated: plausibility, no serious error, no abuse. = SCH-C40. |
| SUB-C62 | The moderation team may partly overlap with the editorial or operations team at first, but is a separate function in the long term. | `D2:L0460` (baseline), `D1:L0195`; A1 `D1-169` | Consistent with DEC-015 | FR-ACC-018 (several staff roles per person). |
| SUB-C63 | School updates go to the BQL Website's pending-confirmation queue; after confirmation (by phone call, on-site survey, etc.) the information is officially published. | `D2:L0022` (A); A2 `D2A-027`…`D2A-029`, §5 W1 | Consistent with DEC-008 | **Part A only.** = SCH-C38. Offline verification (phone, site visit) inside or outside the platform: Q16. |
| SUB-C64 | When the status is "Đã", the item also waits for BQL Website approval before it is published. | `D2:L0026` (A); A2 `D2A-038` | Consistent with DEC-008 | **Part A only.** Whether "Chưa" declarations and difficulty reports also need review is not stated (A2 §8 #18) (Q17). |
| SUB-C65 | Understanding the real situation of a solution or a difficulty often cannot rely on online updates alone: calls, interviews, surveys and even field visits are needed; budget is needed for survey, verification and updating of information. | `D2:L0468`, `D2:L0518` (baseline), `D1:L0203`, `D1:L0253`, `D2:L0254` (B); A1 `D1-177` | No decision yet | = SCH-C30. Supports recording an offline check in the review (Q16). |
| SUB-C66 | The team cannot confirm, certify or standardise information provided by schools. | `D2:L0506` (baseline), `D1:L0241`, `D2:L0245` (B); A1 `D1-202` | Consistent with DEC-003 | `CON-004`. *Verified* = approved in review, not certified on behalf of an authority (SUB-D14). = SCH-C28. |
| SUB-C67 | The review queue (`admin_review_queue`) records for each submission: submission id, school id, submission type, submission time (`submitted_at`), review state (`review_status`), reviewer feedback (`admin_feedback`) and reviewer (`reviewer_id`). | `D3:L0068–L0076`; A4 `D3-062`…`D3-069` | No decision yet | Reviewer = an identifiable staff account (= ACC-C48). Submitting account not listed (FR-ACC-028 requires it). |
| SUB-C68 | Review states of the queue: pending / in_review / approved / rejected. | `D3:L0074`; A4 `D3-067`, §4 Status machines | No decision yet | Conflicts with SUB-C69 (no `not_submitted`, adds `in_review`). Glossary *review state*: exact list to be specified (Q15). |
| SUB-C69 | Each criterion has a status not_submitted / pending / approved / rejected; flow not_submitted → pending → approved / rejected. | `D3:L0045–L0051`, `D3:L0055`; A4 `D3-049`, `D3-051`, §8 #1 | No decision yet | **Yellow = priority** (table). Mixes *review state* and *group status*: `not_submitted` ≈ *not reported*. No transition after `rejected` (resubmission) (Q15, Q18). |
| SUB-C70 | Staff have a dashboard to manage submissions. | `D3:L0077–L0078`; A4 `D3-070` | No decision yet | Borderline → ADM. Filters, ordering, assignment not stated. |
| SUB-C71 | Review tools: approve, reject, request additional information (yêu cầu bổ sung). | `D3:L0079`; A4 `D3-071`, §4 | No decision yet | No review state for "more information requested" in either D3 list (Q15). = ACC-C48. |
| SUB-C72 | Information is verified before it is published. | `D3:L0080`; A4 `D3-072` | Consistent with DEC-008 | = SCH-C42. |
| SUB-C73 | Group 1 only: there is an extra note column filled by the BQL Website; besides confirming before publishing, the BQL marks whether the school's actions do or do not meet the city's minimum standard, and the solution (if any). | `D2:L0031` (A); A2 `D2A-046`…`D2A-048`, §8 #8 | No decision yet | **Part A only.** Whether the note / mark is public is not stated; a public "does not meet" mark is close to a grade (DEC-008) (Q07). A6 Item 9: no formal "city minimum standard" exists. |
| SUB-C74 | There is currently no mandatory regulation or minimum standard for schools' "response scenarios for each pollution level"; staff may consult the platform's scenarios and integrate them into their school's own. | `D2:L0403` (baseline), `D1:L0138`, `D2:L0183` (B); A6 Item 9 | Superseded by CON-008 | A6: outdated since Dec 2025 (CV 6356/UBND-NNMT, CV 5095/SGDĐT-CTTTHSSV). Context is the personal dashboard — borderline → DASH. |
| SUB-C75 | The minimum baseline for checking group 1 can be compliance with Hanoi directives CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (Dec 2025): limit outdoor activities at VN_AQI ≥ 151 ("Xấu"), suspend or adjust at ≥ 301, monitor VN_AQI on moitruongthudo.vn; re-verify each school year. | `D2:L0031` (A); A6 Item 9, §4 #4 | Consistent with DEC-007 | **A6 only** (recommendation replacing "city minimum standard"). DEC-007 consequence ("can be checked against"); `CON-008`. A6 also suggests a parent-communication step. Who checks and what is shown: Q07. |
| SUB-C76 | The management boards' page monitors the whole system and reviews "in rotation" (luân phiên) user opinions and schools' proposals on results and response measures, so that they can be published. | `D1:L0030`; A1 `D1-033`, `D1-034`; A3 §3 row 10 | No decision yet | **D1 proposal.** Meaning of "in rotation" → ADM (ACC §1.9). |

### 1f. Review types

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C77 | Submission types reviewed: solution groups 1–6, school situation, success story. | `D3:L0072`; A4 `D3-065` | Consistent with DEC-024 | DEC-024 / FR-SCH-018: school-situation changes reviewed. Basic-record changes (DEC-022, FR-SCH-013) are not in D3's list (SUB-D07). Success story borderline → HBK. = SCH-C41. |
| SUB-C78 | The school situation is mandatory for schools (Part A: mandatory input if the account holder is a school; D3: "bắt buộc"). | `D2:L0023` (A), `D3:L0056`; A2 `D2A-030`; A4 `D3-052` | Consistent with DEC-024 | FR-SCH-017 (before the first progress submission), FR-SCH-018 (reviewed). Listed here only for the gating of the submission (Q19). |
| SUB-C79 | Success stories: schools share their implementation experience with images and videos; staff approve them before publication; users can like and comment. | `D3:L0101–L0106`; A4 `D3-090`…`D3-093` | No decision yet | Borderline → HBK. Only place where media attachments are mentioned (Q21). Comments vs no-comment rule (`D1:L0098`): glossary *success story* to be specified. |
| SUB-C80 | For each item, there is a function to click and follow the story or achievement of any school that has implemented it (if any). | `D2:L0021` (A); A2 `D2A-025`, §8 #17 | No decision yet | **Part A only.** Borderline → MAP / HBK. "Theo dõi" = read or subscribe. |
| SUB-C81 | If a school has done well on an item, users can click to read its story, see the practical experience and learn a suitable way of doing it. | `D2:L0352–L0355` (baseline), `D1:L0085–L0088`, `D2:L0138–L0141` (B) | No decision yet | Borderline → MAP / HBK. Source of the story (advice note SUB-C28, success story SUB-C79, handbook) not stated. |
| SUB-C82 | The operations board may consult the school and invite it to an interview on lessons learned, what made it succeed and advice for other schools; the content can be rewritten into the experience handbook. | `D2:L0444–L0448` (baseline), `D1:L0179–L0183`, `D2:L0219–L0223` (B, "sẽ"); A1 `D1-158`, `D1-159` | No decision yet | Borderline → HBK. Part B "will", Part C "may" (A3 §4). |
| SUB-C83 | Sharing on the map is in practice "mandatory" for schools, but not every school can write a full analysis, and a school that did well should not receive many similar emails — hence the handbook. | `D2:L0358` (baseline), `D1:L0091`, `D2:L0144` (B); A1 §8 #12 | No decision yet | Borderline → HBK / HELP. "Mandatory" conflicts with optional fields (SUB-C22). |

### 1g. What the school representative sees

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C84 | On its dashboard the school sees the number of updates it has sent, their approval state and the updates not yet approved. | `D2:L0410–L0411` (baseline), `D1:L0145–L0146`, `D2:L0190` (B, mis-titled heading); A1 `D1-137` | Consistent with DEC-004 | Vision §4.1 M5 "the representative tracks approval". = ACC-C24. Rejection reason / reviewer feedback not mentioned (Q20). |
| SUB-C85 | After signing in, users are redirected to a personalised dashboard matching their role. | `D1:L0027`; A3 §3 row 7, R1 | No decision yet | **D1 proposal.** Borderline → DASH. Where the representative's tracking view lives. |
| SUB-C86 | The website has automatic per-account notifications (D1 adds: by email or message). | `D2:L0296` (baseline), `D1:L0025`, `D2:L0001` (A); A3 R7 | No decision yet | Borderline → NOTIF. Only stated trigger in this area: new submission → staff (SUB-C58). No notification to the school on approval, rejection or request for information (A1 §8 #21) (Q20). |

### 1h. Completion score, history and freshness

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C87 | The school situation is used to compute a completion score (0–100 %). | `D3:L0064–L0065`; A4 `D3-059`, §5 | Consistent with DEC-008 | **Yellow = priority.** Internal only (DEC-008, FR-SCH-019). Inputs and formula not stated (Q22). = SCH-C53. |
| SUB-C88 | The school situation is used to classify the colours of map markers. | `D3:L0066`; A4 `D3-060`, §5 | No decision yet | Borderline → MAP. Colours derived from the score would make it public (DEC-008). = SCH-C54. |
| SUB-C89 | Staff dashboard KPI: number of submissions awaiting review. | `D3:L0128`; A4 `D3-111` | No decision yet | Borderline → ADM. |
| SUB-C90 | Staff dashboard KPI: top active schools. | `D3:L0130`; A4 `D3-113` | No decision yet | Borderline → ADM. "Active" undefined; must stay internal to avoid a ranking (DEC-008). |
| SUB-C91 | Each submission records when it was submitted (`submitted_at`). | `D3:L0073`; A4 `D3-066` | No decision yet | Only time field in the sources; no review date, no "last verified update" date, no history of past statuses (Q23). |
| SUB-C92 | The public home's highlights can show schools that have just implemented a new solution, linking to the school map. | `D2:L0326` (baseline), `D1:L0059`, `D2:L0113` (B, "đã" instead of "vừa"); A3 §4 Home | No decision yet | Borderline → HOME. "Recently" implies a date of the verified update (Q23). |

### 1i. Superseded vision (D4) and prototype (UI reference only)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-C93 | The facility map can be filtered by facility type, implemented strategies and air-quality metrics. | `D4:L0026`; A5 `D4-033`…`D4-035` | Superseded by DEC-001 | **D4 only.** Borderline → MAP. "Implemented strategies" ≈ group status filter. = SCH-C70. |
| SUB-C94 | The knowledge repository holds success stories and case studies from schools, malls and public facilities. | `D4:L0021`; A5 `D4-028` | Superseded by DEC-001 | **D4 only.** Borderline → HBK. |
| SUB-C95 | Implementation resources are expert-reviewed. | `D4:L0070`; A5 `D4-072` | Superseded by DEC-001 | **D4 only** (cross-sector). Same idea kept by `CON-007`. Borderline → HBK. |
| SUB-C96 | "Share Your Story": title, category (Success Story / How-To Guide / Question), content, images (PNG/JPG/JPEG, max 5 MB), at least one tag, "allow comments" toggle; on sending, "Your story has been submitted and will be reviewed by our team". | `D4:L0003` (prototype link); A5 §9 `/stories/create` | No decision yet | **v0 prototype only — UI reference.** Borderline → HBK. Only place where an image upload limit appears (Q21). |
| SUB-C97 | The prototype map filters schools by "Best Practices" (Air Filtration, Green Barriers, Monitoring, Community Engagement…). | `D4:L0003` (prototype link); A5 §9 `/map` | Superseded by DEC-007 | **v0 prototype only — UI reference.** Not the six solution groups. Borderline → MAP. |

---

## 2. Per-group questionnaire inventory (D2 Part A, `L0014–L0064`)

Faithful English translation of the earliest draft. "Q" = question, "→" =
follow-up asked on the branch shown. Part A has no table and no template for
group 1 (A2 §1). Nothing of this survives in Part B, Part C or D1, which keep
only the status, notes and difficulty categories (§2.8).

### 2.0 General rules applying to every group (`D2:L0021–L0026`)

| # | Rule (translation) | Ref |
|---|---|---|
| G1 | For each item there is a function to click and follow the story or achievement that any school has implemented (if any). | `D2:L0021` |
| G2 | The school account holder can update the items; the information goes to the BQL Website's pending-confirmation queue. After confirmation (by phone call, on-site survey, etc.) it is officially published on the website. | `D2:L0022` |
| G3 | Item (*) school situation: mandatory input if the account holder is a school. | `D2:L0023` |
| G4 | Optional items: if the school has made no new update, the items stay at the default "Chưa". | `D2:L0024` |
| G5 | If the status is "Chưa", school accounts may "Report" difficulties under 6 categories (finance, staffing, information, time, facilities, permits) to the BQL Website; the research team then contacts the school to support it. [technical note] The report can be made simple with a button, with a detailed description attached if wanted. | `D2:L0025` |
| G6 | If the status is "Đã", besides waiting for BQL Website approval before publication, schools need to fill in lessons learned to inspire and spread information to other schools. For items with "Đã", the school may also click a button to offer help (for that item only) to schools with "Chưa". | `D2:L0026` |

### 2.1 Group 1 — Pollution-level response scenario

Heading (`D2:L0014`, `L0027`): "Has or has not published a proactive response
to each level of air pollution."

| # | Element | Branch | Text (translation) | Ref |
|---|---|---|---|---|
| 1.0 | Trigger Q | — | Has the school published, or not, a proactive response to each level of air pollution? | `D2:L0028` |
| 1.1 | Instruction | If published | Ask the school to fill in information to enter its scenario into the system, following this template. | `D2:L0029–L0030` |
| 1.2 | [note kỹ thuật] | If published | The school may adjust the number of levels, in addition to the content of each response action for each level. | `D2:L0030` |
| 1.3 | Staff column | — | For this item only there is an extra note column filled by the BQL Website. | `D2:L0031` |
| 1.4 | Staff check | — | Besides confirming before publishing (as for the other items), the BQL Website marks whether this action of the school has or has not met the city's minimum standard, and the solution (if any). | `D2:L0031` |
| 1.5 | — | If not published | Nothing specified (general rules G4–G5 apply). | — |

**Completeness: partial.** Template missing ("như mẫu này"); pollution levels
not defined; source of the "city minimum standard" not given (A6 Item 9: none
exists; directives CV 6356 / 5095 instead — SUB-C75); answer → status mapping
implicit (published = "Đã").

### 2.2 Group 2 — Adapted facilities

Heading (`D2:L0015`, `L0032`): "Has or has not got facilities adapted to
responding to the harms of air pollution."

| # | Element | Branch | Text (translation) | Ref |
|---|---|---|---|---|
| 2.1 | Trigger Q1 | — | Does the school have air purifiers in enclosed spaces? | `D2:L0033` |
| 2.2 | Trigger Q2 | — | Does the school have an air-quality monitoring station? | `D2:L0034` |
| 2.3 | → Q1 | If the answers are yes | What is the main source of funding for these facilities? | `D2:L0035–L0036` |
| 2.4 | → Q2 | If yes | Has the school ever received support from government agencies or international organisations for these facilities? | `D2:L0037` |
| 2.5 | → Q3 | If yes | What was the key motivation or approach that made the school succeed in raising funds for these facilities? | `D2:L0038` |
| 2.6 | → Q4 (main question; split into smaller questions if needed) | If yes | Technical information on the facilities; investment capital (if possible); distributor information; construction time / per square metre; difficulties in construction and solutions; advice on installation and construction. | `D2:L0039` |
| 2.7 | — | If no | Nothing specified. | — |

**Completeness: questions present, logic ambiguous.** "If the answers are yes"
= both or either (A2 §8 #10); follow-ups asked once or per facility; Q2
overlaps group 3 (A2 §8 #11); purifiers overlap the school-situation item
"classrooms with an air purifier" (DEC-024); "yes" → "Đã" mapping implicit.

### 2.3 Group 3 — Air-quality monitoring

Heading (`D2:L0016`, `L0040`): "Has or has not got a monitoring station or an
online air-quality monitoring process at the school."

| # | Element | Branch | Text (translation) | Ref |
|---|---|---|---|---|
| 3.0 | Trigger Q (3 options) | — | In what form does the school monitor air quality? (1) a monitoring station at the school; (2) an air-monitoring process via the internet; (3) no air-quality monitoring, or irregular monitoring. | `D2:L0041` |
| 3.1 | → process | Option 1 | Monitoring process, including: how data is taken from the station; each way pupils – teachers – parents receive the data; how up to date the data is; feasibility of merging the data with the city's or the website's common data system; staff needed to maintain this monitoring system. | `D2:L0042–L0043` |
| 3.2 | → benefits | Option 1 | Benefits of monitoring and difficulties of direct monitoring (with advice, if any). | `D2:L0044` |
| 3.3 | → data use | Option 1 | What is this data usually used for after it is collected? | `D2:L0045` |
| 3.4 | [note kỹ thuật] | Option 1 | If possible, split the questions as small as possible so the school can answer in detail. | `D2:L0046` |
| 3.5 | → process | Option 2 | Monitoring process, including: the website(s) the school takes data from; how information is published to each audience — teachers, parents and pupils; how up to date the data is; staff needed to maintain this monitoring system. | `D2:L0047–L0048` |
| 3.6 | → benefits | Option 2 | Benefits of monitoring and difficulties of monitoring via website (with advice, if any). | `D2:L0049` |
| 3.7 | → data use | Option 2 | What is this data usually used for after it is collected? | `D2:L0050` |
| 3.8 | [note kỹ thuật] | Option 2 | Same as 3.4. | `D2:L0051` |
| 3.9 | — | Option 3 | Nothing specified. | — |

**Completeness: complete for options 1–2; option 3 empty.** Option 3 → "Chưa"
is implicit (Q06). The options equal the school-situation item "monitoring
method (on-site, online, none)" (DEC-024). Item 3.1 "merging data with the
city's system" touches area `AQ` (no per-school value, DEC-009).

### 2.4 Group 4 — Periodic respiratory check-ups

Heading (`D2:L0017`, `L0052`): "Has or has not got a periodic respiratory
health-check process."

| # | Element | Branch | Text (translation) | Ref |
|---|---|---|---|---|
| 4.0 | Trigger Q | — | Does the school have any plan for periodic respiratory health monitoring of pupils, or for grouping the children at high risk of being affected by air pollution? | `D2:L0053` |
| 4.1 | → check sessions | If yes | Information on the health-check session: is this respiratory check combined with or separate from the regular health check; the health-check provider; cost of the sessions and budget source; arrangement of time + venue + staff to organise the sessions. | `D2:L0054–L0055` |
| 4.2 | → classification | If yes | Classification of pupils' health information: how the school defines the group of pupils sensitive to air-pollution impacts; according to which organisation's standard or recommendation; whether the school's response scenario (if any) already includes adaptive solutions for this group; whether parents or responsible teachers know about this sensitive group, and how. | `D2:L0056` |
| 4.3 | — | If no | Nothing specified. | — |

**Completeness: complete as written.** Broader than the heading (adds high-risk
grouping). DEC-011: answers stay at school level, no data about individual
pupils (any count = aggregate figure, FR-SCH-020). Cross-link to group 1.

### 2.5 Group 5 — Mask-use guidance

Heading (`D2:L0018`, `L0057`): "Has or has not got guidance for pupils on using
standard-compliant masks, correctly."

| # | Element | Branch | Text (translation) | Ref |
|---|---|---|---|---|
| 5.0 | Trigger Q | — | Does the school have any rule or guidance for pupils on using standard-compliant masks and wearing masks correctly? | `D2:L0058` |
| 5.1 | → mask standard | If yes | Mask standard: against the medical recommendation of which organisation or body does the school check standard-compliant masks; does the school recommend that pupils use a specific mask brand; "the school …" [text ends]. | `D2:L0059–L0060` |
| 5.2 | — | If no | Nothing specified. | — |

**Completeness: truncated** mid-sentence at `D2:L0060`. No question on
"wearing correctly". Brand question at odds with anti-advertising rule
(`D1:L0095`) and A6 Item 10.

### 2.6 Group 6 — ENT-hygiene guidance

Heading (`D2:L0019`, `L0061`): "Has or has not got guidance for pupils on
correct ear-nose-throat hygiene."

| # | Element | Branch | Text | Ref |
|---|---|---|---|---|
| 6.0 | — | — | No question, branch or follow-up. | `D2:L0061` |

**Completeness: empty.** A6 Item 10: Ministry of Health (04/12/2025) gives an
anchor (nose rinsing, saline gargling from AQI 101).

### 2.7 Item (*) school situation (`D2:L0020`, `L0023`, `L0062`, `L0064`)

Heading only at `D2:L0062`; mandatory (`L0023`); feeds daily recommendations
(`L0064`). Defined later by D3 (`D3:L0057–L0063`) and fixed by DEC-024
(FR-SCH-016…020) — area `SCH`, not repeated here.

### 2.8 Later simplification (Part B → Part C → D1)

| Aspect | Part A (`D2:L0001–L0064`) | Part C baseline (`D2:L0413–L0448`) = D1 (`L0148–L0183`) |
|---|---|---|
| Per-group content | Structured questionnaire, branches, follow-ups (§2.1–2.6) | Status per group only; no questions |
| Editing | Not stated | "Update one item at a time"; "not all fields needed" (`L0415–L0416`) |
| Default | "Chưa" when no new update (`L0024`) | "Chưa" for items with nothing yet (`L0417`) |
| School situation | Mandatory (`L0023`) | Not mentioned (restored by DEC-024) |
| "Chưa" | Report difficulty, 6 categories, button possible (`L0025`) | Note + 6 categories + optional description; button in future (`L0427–L0437`) |
| "Đã" | Lessons learned needed (`L0026`); offer-help button (`L0026`) | Optional advice note (`L0443`); operators may interview (`L0444–L0448`) |
| Group 1 staff check | Note column + "city minimum standard" mark (`L0031`) | Absent |
| Review | BQL queue, phone / site survey (`L0022`) | Staff notified, must approve (`L0347`); moderation team (`L0459–L0460`) |

---

## 3. Requirements implied by decisions but absent from the sources

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| SUB-D01 | Submissions are reviewed by a *moderator* (not by an editor, operator or the "admin" of the sources). | Sources name admin / BQL / Ban Điều hành (SUB-C58, C59, C63). | Implied by DEC-015 (not in sources) | Administrator may also hold the moderator role (FR-ACC-018). |
| SUB-D02 | A moderator cannot review a submission from the school they represent. | None. | Implied by DEC-015 (not in sources) | Agreed as FR-ACC-019; applies here. |
| SUB-D03 | For each solution group the public sees only its *group status*: *implemented (verified)*, *not yet implemented* or *not reported*; no grade, level or score. | Contradicts `D1:L0078` (SUB-C39). | Implied by DEC-008 (not in sources) | Display → MAP. |
| SUB-D04 | A solution group for which the school has no verified information shows *not reported*. | Contradicts the "Chưa" default (SUB-C23). | Implied by DEC-008 (not in sources) | Also every group of every real school in the demonstrator (DEC-025, FR-SCH-023). |
| SUB-D05 | Only an approved submission changes the public group status; pending or rejected submissions are not public. | `D2:L0347`, `D1:L0031` state publication after approval, not the effect of a rejection. | Implied by DEC-008 (not in sources) | Effect on the previous verified status: Q18. |
| SUB-D06 | The completion score is visible to staff and analytics only, never to the public. | `D3:L0065` (no visibility rule). | Implied by DEC-008 (not in sources) | FR-SCH-019, SCH-D12. Visible to the school representative itself? Q22. |
| SUB-D07 | Review types include, besides solution-group submissions: school-situation changes and proposed changes to the basic school record. | `D3:L0072` lists school situation and success story, not basic-record changes. | Implied by DEC-022, DEC-024 (not in sources) | FR-SCH-013, FR-SCH-018 send their review workflow to this area. Success stories → HBK. |
| SUB-D08 | The school representative cannot send a first progress submission before the school situation is complete. | `D2:L0023`, `D3:L0056` (mandatory, no gating rule). | Implied by DEC-024 (not in sources) | FR-SCH-017. "Complete" = sent, or approved? Q19. |
| SUB-D09 | Each submission records the account that sent it; after a change of representative or deletion of the account, the school's submissions remain with the school. | `D3:L0071` (school id only). | Implied by DEC-017, DEC-021 (not in sources) | FR-ACC-028, FR-ACC-031. |
| SUB-D10 | A school representative can send submissions only for their own school. | None. | Implied by DEC-016, DEC-017 (not in sources) | FR-ACC-027. |
| SUB-D11 | An administrator can add, rename, edit or remove solution groups; the submission form follows the current list. | `D1:L0068` ("easily edited"), no actor or effect. | Implied by DEC-007 (not in sources) | Effect on existing statuses, score and history: Q05. |
| SUB-D12 | The existing implementation (five groups on the map, four in the submission form, free-text submissions typed request / offer / other) is aligned with the six groups. | Code context only (`packages/shared-types/src/enums.ts`, `submission.entity.ts`). | Implied by DEC-007 (not in sources) | Not a source; see coverage note. |
| SUB-D13 | Submissions contain no data about individual pupils; any pupil figure in a submission (e.g. group 4) is an anonymous aggregate figure. | `D2:L0056` asks about classifying pupils' health. | Implied by DEC-011 (not in sources) | FR-SCH-020 (school situation). Free-text fields: Q12. |
| SUB-D14 | "Verified" means approved in the platform's review; it is never presented as certification by an authority, including any group 1 check against the Hanoi directives. | `D1:L0241` (cannot certify). | Implied by DEC-003 (not in sources) | `CON-004`. Wording of the review outcome and of the group 1 mark (Q07). |
| SUB-D15 | Questionnaire text, group names, status values and reviewer messages are in English; school names and Vietnamese legal texts (e.g. CV 5095) keep their Vietnamese names. | None (all sources in Vietnamese). | Implied by DEC-012 (not in sources) | `CON-006`. |
| SUB-D16 | During a live demonstration, a test school representative on a real school can send a submission, a moderator can approve it, and the school map then shows the verified status. | Vision SC-1. | Implied by DEC-025 (not in sources) | FR-SCH-025. Needs test moderator account (FR-ACC-032). |
| SUB-D17 | After the live demonstration, an administrator can delete every submission, review, difficulty report and school-situation entry created during the session, returning every group of that school to *not reported*. | None. | Implied by DEC-025 (not in sources) | FR-SCH-025. Whether the deletion leaves an audit trace: Q24. |
| SUB-D18 | While they exist, submissions, reviews and difficulty reports created in a live demonstration are labelled as sample. | None. | Implied by DEC-002, DEC-025 (not in sources) | FR-SCH-026, SC-2. |
| SUB-D19 | Outside a live demonstration, no submission, difficulty report or progress is attached to a real school in the demonstrator. | None. | Implied by DEC-025 (not in sources) | FR-SCH-023. |
| SUB-D20 | Any reference answer, template or staff check for group 1 does not contradict CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (VN_AQI ≥ 151 limit outdoor activities; ≥ 301 suspend or adjust). | `D2:L0031` ("city minimum standard"); `D2:L0403` ("no standard"). | Implied by CON-008 (not in sources) | A6 Item 9. |
| SUB-D21 | Health-related reference content attached to groups 4–6 (e.g. what counts as a standard mask) is labelled as draft until reviewed by qualified experts. | `D1:L0215`, `D1:L0245` (expertise needed). | Implied by CON-007 (not in sources) | Applies only if the platform supplies such content (Q09). |

---

## 4. Open questions / gaps for this area

| Q | Question | Refs |
|---|---|---|
| Q01 | **Group status vs review state.** D3 stores one per-group field with workflow values (not_submitted / pending / approved / rejected); the glossary separates *group status* (public) from *review state* (workflow). Confirm two separate attributes, and that `not_submitted` ≈ *not reported*. | `D3:L0045–L0055`; glossary; SUB-C43, C69 |
| Q02 | **Scope of one submission.** One solution group per submission (D3 `submission_type`, "update one item at a time") or several groups and/or the school situation in one (glossary)? Is each group reviewed separately (approve group 2, reject group 3)? | `D2:L0415`, `D3:L0072`; glossary *submission*; SUB-C21, C27 |
| Q03 | **Answer → group status mapping and the "Chưa" default.** Does an unanswered group stay *not reported* (DEC-008) or become *not yet implemented* (source default)? Does a school's "Chưa" declaration become public *not yet implemented* only after review? | `D2:L0024`, `D2:L0417`, `D1:L0083–L0084`; A2 §8 #14; SUB-C23, D04 |
| Q04 | **Content of a submission.** Status only + one note (Part C), or the full Part A questionnaire? Is the advice / lessons-learned note optional (Part C) or required when "Đã" (Part A)? Is it public next to the *implemented (verified)* status? | `D2:L0026` (A), `D2:L0443`; §2.8; SUB-C28, C29 |
| Q05 | **First release: full questionnaires or status + notes?** If questionnaires: are their questions administrator-editable like the list of groups (DEC-007)? What happens to past submissions, statuses and the score when a group is edited or removed? One generic model vs D3's six fixed tables? | `D1:L0068`, `D3:L0046–L0051`; DEC-007; SUB-C02, C05, D11 |
| Q06 | **Structured answers → status.** Group 2: one of purifier / station enough for "implemented", or both? Group 3 option 3 ("no / irregular monitoring") → *not yet implemented*? Group 4: either check-ups or high-risk grouping? Group 1: "published" scenario only? | `D2:L0033–L0035`, `D2:L0041`, `D2:L0053`; A2 §8 #9–#10; SUB-C13, C14 |
| Q07 | **Group 1 staff check.** Keep the extra moderator note column and a "meets / does not meet" mark? Reference = Hanoi directives CV 6356 / 5095 (A6) instead of a non-existent "city minimum standard"? Is the mark public (risk of a grade, DEC-008) or internal? Who performs it (moderator, with expert input)? | `D2:L0031`; A6 Item 9; DEC-007; CON-004, CON-008; SUB-C73, C75 |
| Q08 | **Response-scenario levels.** May schools define their own number of levels (Part A tech note), or are levels fixed to the VN_AQI pollution levels (glossary; CON-002 / CON-008)? Is the group 1 template provided by the platform (cf. resource-centre templates, D3)? | `D2:L0030`, `D3:L0118`; SUB-C10–C12 |
| Q09 | **Missing questions for groups 5 and 6.** Group 5 is truncated, group 6 empty. Who writes them, with which reference (Ministry of Health Dec 2025; expert review, CON-007)? Drop the "recommended mask brand" question? | `D2:L0060–L0061`; A6 Item 10; SUB-C16, C17, C19 |
| Q10 | **Difficulty reports in the first release: free text or structured?** The baseline says "currently note field only, button in future"; Part A already proposes a button. For the demonstrator: a structured list of the six categories, or the note? | `D2:L0437`, `D2:L0025`; SUB-C48, C49 |
| Q11 | **Difficulty-report rules.** Only for groups *not yet implemented*? One or several categories per report? One report per group or per submission? Does it go through review? Does it have its own lifecycle (open → contacted → resolved)? | `D2:L0427–L0436`, `D3:L0083–L0086`; A2 §5 W2; A4 §8 Gaps |
| Q12 | **Visibility of difficulty reports and free text.** Staff only (which roles) or public in any form (map filter "support needs", `D1:L0079`)? How is personal data in free-text notes and descriptions avoided (DEC-011, CON-001)? | `D1:L0079`, `D1:L0172`; DEC-011 |
| Q13 | **Who handles difficulty reports.** *Operator* (contact with schools, DEC-015) or the *research team* (no role yet)? What follow-up is visible to the school? | `D2:L0025`, `D2:L0437`, `D3:L0086`; DEC-015; SUB-C47 |
| Q14 | **Difficulty reports vs school-situation item "difficulties and support needs".** Same data (derived from reports) or a separate general statement? (moved from SCH Q05.) | `D3:L0063`, `D3:L0083–L0085`; DEC-024; SUB-C54 |
| Q15 | **Review states.** Which list: not_submitted / pending / approved / rejected, or pending / in_review / approved / rejected, or another? Is there a state for "more information requested" (D3 tool, no state)? Is `in_review` needed (moderator assignment)? | `D3:L0055`, `D3:L0074`, `D3:L0079`; glossary *review state*; SUB-C68, C69, C71 |
| Q16 | **Offline verification.** Phone call / site survey (Part A) part of the review? Recorded in the platform (method, date, result) or outside it? Mandatory for some groups? | `D2:L0022`, `D2:L0468`; CON-004; SUB-C63, C65 |
| Q17 | **What needs review.** Every update (incl. "Chưa" declarations and difficulty reports), or only "implemented" claims? Review criteria beyond "plausible, no serious error, no abuse"? Target review time? | `D2:L0026`, `D2:L0460`; A2 §8 #18; SUB-C61, C64 |
| Q18 | **After a rejection or a new submission.** Can the school edit and resend a rejected submission? Can it edit or withdraw a pending one? While a new submission is pending, does the previous verified status stay public? Can an *implemented (verified)* group go back to *not yet implemented*? Can a moderator edit content before approving? | `D3:L0055` (no transition from rejected); A4 §4; SUB-D05 |
| Q19 | **School-situation gating.** Must the school situation be approved, or only sent, before the first progress submission (FR-SCH-017)? Is it one submission with the groups or separate? | DEC-024; `D3:L0072`; SUB-C78, D08 |
| Q20 | **What the representative sees.** Is a rejected submission visible to the school with the reviewer's reason (`admin_feedback`)? Is the school notified of approval, rejection or a request for information (→ NOTIF)? Does it see its own completion score? | `D2:L0411`, `D3:L0075`; A1 §8 #21; SUB-C84, C86 |
| Q21 | **Evidence and attachments.** May a submission carry documents or photos (e.g. the written response scenario, a photo of a purifier)? Sources mention media only for success stories and in the prototype story form (5 MB images). Storage, size and visibility? | `D3:L0104`; A5 §9; SUB-C79, C96 |
| Q22 | **Completion score.** Inputs: school situation only (D3), solution groups only, or both? Only verified data? Weights and formula? Who sees it (staff only; also the representative)? (moved from SCH Q18.) | `D3:L0065`; DEC-008, DEC-024; SUB-C87 |
| Q23 | **History and freshness.** Keep the history of submissions and of past group statuses? Show the date of the last verified update per group (`D1:L0059` "recently implemented")? Does a verified status expire or need re-confirmation (e.g. each school year, as A6 suggests for directives)? | `D3:L0073`, `D1:L0059`, `D1:L0083–L0084`; SCH Q20; SUB-C91, C92 |
| Q24 | **Live-demo reset.** Does the deletion after a live demonstration leave any audit record (who, when)? Can several demonstrations run on different real schools at once? | DEC-025; FR-SCH-025; SUB-D17 |
| Q25 | **Help offers from implemented groups.** Requires the group to be *verified*? Created as part of the submission (Part A button) or separately (→ HELP)? | `D2:L0026`, `D3:L0087–L0088`; SUB-C34, C35 |
| Q26 | **Where the representative submits and tracks.** Map-module "New Submission" (baseline) vs the role dashboard (D1 proposal `L0027`, `L0029`)? | `D2:L0408–L0414`, `D1:L0027`, `D1:L0029`; A3 R4 |
| Q27 | **Success stories as a review type.** Reviewed by the moderator like submissions (D3) or by the editor (handbook)? Linked to an *implemented (verified)* group? (→ HBK.) | `D3:L0072`, `D3:L0105`; DEC-015; SUB-C77, C79 |
| Q28 | **Scope of D1 "propose" and admin "review in rotation".** Do the D1 proposals (`D1:L0029`, `L0030`) add anything to M5 (e.g. schools proposing measures; reviewers taking turns)? | `D1:L0029–L0030`; SUB-C31, C76 |
| Q29 | **Overlap of group answers with school-situation items.** Purifier count, monitoring method and written policy exist both in DEC-024 items and in groups 1–3: which is the source of truth for the score and KPIs? (cf. SCH-C61.) | `D3:L0058–L0061`, `D2:L0033–L0041`; A4 §8 #3 |

---

## 5. Coverage note

**Read in full:** `decision-log.md` (ISS-001…014, DEC-001…026),
`glossary.md` v1.1, `vision-and-scope.md` v1.1, `requirements-register.md`
(areas ACC and SCH), `sources/README.md`, `sources/register/SCH_candidates.md`
(format; §1–§4) and the SUB-relevant rows of `ACC_candidates.md`;
`D1_proposal_latest.txt` (L0001–L0334); `D2_proposal_drafts.txt` Part A
(L0001–L0064) and Part B (L0117–L0258); `D3_data_web.txt` (L0001–L0135);
`D4_ai_platform.txt` (L0001–L0101).

**D2 Part C:** read L0294–L0300, L0330–L0358, L0390–L0467 in full, plus line
checks of L0284–L0285, L0303, L0326, L0475, L0477, L0480, L0482, L0506–L0513,
L0518, L0566–L0567.

**Analysis reports, sections read:** A1 §2 rows `D1-031`…`D1-034`,
`D1-071`, `D1-072`, `D1-133`…`D1-170`, `D1-226`, §3.2–3.3, §5 W1, W7, §6, §7,
§8; A2 in full (§1–§10); A3 in full (§1–§8); A4 §1 highlights, §2 rows
`D3-040`…`D3-118`, §4 data model and status machines, §5, §6, §7, §8;
A5 §9 prototype (`/stories`, `/stories/create`, `/map`) and grep for
review / approval / stories; A6 Items 9 and 10, §4 implications, §5.

**Search terms (grep over the extractions):** duyệt, phê duyệt, xác nhận,
xác minh, kiểm duyệt, cập nhật tiến độ, Submission, submission, review,
rejected, note, "Chưa", "Đã", khó khăn, bổ sung, từ chối, minh chứng, bằng
chứng, đính kèm, hình ảnh, lịch sử, điểm hoàn thiện, completion.

**Absences confirmed by search:** no source line mentions rejection reasons
shown to the school, resubmission, editing or withdrawing a submission,
evidence or attachments for progress submissions (only media for success
stories), a review date or history of group statuses, notifications to the
school about review outcomes, a review time limit, or a completion-score
formula. "Từ chối" (reject) never occurs in D1/D2; "rejected" appears only in
D3.

**Existing code (context only, not a source):**
`apps/backend/src/entities/submission.entity.ts` (type, free-text content,
school) and `review.entity.ts` (decision, date, note, admin);
`packages/shared-types/src/enums.ts` (`SubmissionType` = request / offer /
other; `ReviewDecision` = pending / accepted / rejected / other). Read only
to state SUB-D12.

**Not repeated here (covered by agreed SCH / ACC rows):** school-situation
items and visibility (FR-SCH-016…020), basic-record proposals (FR-SCH-013),
demonstrator data rules (FR-SCH-023…026), conflict of interest (FR-ACC-019),
submitter recorded (FR-ACC-028), daily recommendations from the school
situation (SCH-C55, SCH-C56).

**Counts:** Section 1 — 97 candidates (19 solution groups and questions,
17 submission form, 7 group status, 14 difficulty reports, 19 review workflow
and states, 7 review types, 3 representative tracking, 6 score and history,
5 D4 / prototype). Of these: 30 Consistent (29 with a DEC, 1 with
CON-007), 11 Superseded (10 by DEC, 1 by CON-008), 1 Conflicts (DEC-008),
55 No decision yet. Section 2 — six group inventories (1 partial, 1 ambiguous, 1 complete
for 2 of 3 options, 1 complete, 1 truncated, 1 empty) plus general rules and
a Part A vs Part C comparison. Section 3 — 21 decision-implied candidates.
Section 4 — 29 open questions.
