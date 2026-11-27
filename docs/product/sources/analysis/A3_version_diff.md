# A3 — Version diff of the AirConnect Hanoi proposal (Part B → Part C → D1)

Citation format: `D1:Lxxxx` = latest proposal (`src/D1_proposal_latest.txt`), `D2:Lxxxx` = drafts file (`src/D2_proposal_drafts.txt`). "B" = D2 Part B (D2:L0065–L0273), "C" = D2 Part C (D2:L0274–L0598), "A" = D2 Part A (D2:L0001–L0064, referenced only).

Method: I read all of D1 (L0001–L0334) and all of D2 Parts B and C (L0065–L0598) line by line. Then I ran `difflib` twice on C vs D1: once raw, and once normalized to remove heading markers, roman numerals, "1." numbering, bullet indentation and mid-sentence line splits. B vs D1 was compared by hand, section by section, because B is a full rewrite. I also inspected the two source `.docx` files read-only: `docProps`, zip timestamps, and run-level shading in `word/document.xml`. That inspection produced the strongest chronology evidence (§2).

---

## 1. Files & parts profile (line ranges, structure outline of B, C, D1)

| Item | Lines | Source / metadata | Character |
|---|---|---|---|
| D1 | L0001–L0334 | `Air pollution for schools in Hanoi (website proposal).docx`. Metadata: created 2026-04-16T19:26:34Z, modified 2026-04-16T22:13:52Z, revision 1, TotalTime 4, LibreOffice 24.2.7.2 on Linux, 25 pages / 11,844 words | Polished full proposal plus a set of **yellow-shaded insertions** (see §2) |
| D2 (whole) | L0001–L0598 | `… (website proposal) (1).docx`. It has **no** `docProps` (typical of a Google Docs export). All zip entries are dated 2026-11-23 06:19, which is the export date, not the authoring date | Three stacked drafts |
| Part A | D2:L0001–L0064 | — | Brainstorm with **3 main pages** (D2:L0001). Out of scope here |
| Part B | D2:L0065–L0273 | — | Intermediate full proposal. Sections I–VIII. Resource section mostly **empty placeholders** |
| Part C | D2:L0274–L0598 | — | Polished full proposal. Same I–VIII skeleton as B, with "### 1." sub-numbering |

**Structure outline (line ranges)**

| Section | Part B | Part C | D1 |
|---|---|---|---|
| Title block / proposer / partner / scope / beneficiaries | L0065–L0071 | L0274–L0280 | L0001–L0007 |
| I. Context (Bối cảnh) | L0072–L0077 | L0281–L0286 | L0008–L0013 |
| II. Objectives (general + specific) | L0078–L0085 (4 objectives) | L0287–L0294 (4 objectives) | L0014–L0023 (**"0:" + 4 objectives**) |
| III. Platform overview | L0086–L0091 (Trang 1–4) | L0295–L0300 (Trang 1–4) | L0024–L0033 (**Trang 0–4 + 3 role dashboards**) |
| User guide, anonymous/Student (heading) | L0092–L0094 | L0301–L0303 | L0034–L0036 |
| Home (Trang 1 – Trang chủ) | L0095–L0116 | L0304–L0329 | L0037–L0062 |
| Page 2 – School community map | L0117–L0144 | L0330–L0358 | L0063–L0091 |
| Page 3 – Handbook | L0145–L0150 | L0359–L0364 | L0092–L0098 |
| Page 4 – Feedback | L0151–L0172 | L0365–L0389 | L0099–L0124 |
| Accounts (general) | L0173–L0178 | L0390–L0395 | L0125–L0130 |
| Part 1 – Student account | L0179–L0184 | L0396–L0404 | L0131–L0139 |
| Part 2 – School account | L0185–L0223 | L0405–L0448 | L0140–L0183 |
| IV. Resources | L0224–L0238 (**only HR partially, finance 1 bullet + empty bullet, 4 empty headings**) | L0449–L0499 (6 subsections, complete) | L0184–L0234 (same as C) |
| V. Limitations | L0239–L0260 (4 limitations) | L0500–L0536 (5 limitations) | L0235–L0271 (5) |
| VI. UNDP role | L0261–L0265 (3 short paragraphs) | L0537–L0572 (5 subsections) | L0272–L0308 (5) |
| VII. Urgency | L0266–L0270 (3 reasons) | L0573–L0592 (5 subsections) | L0309–L0328 (5) |
| VIII. Conclusion | L0271–L0273 (2 paragraphs) | L0593–L0598 (5 paragraphs) | L0329–L0334 (5) |

---

## 2. Chronology verdict with evidence

**Verdict:** **Part A → Part B → Part C → D1.** D1 is Part C plus one round of highlighted edits. It is the newest content. Part C is the direct parent of D1, and the two are not identical (§3).

**Evidence that A is older than B (A itself is out of scope; cited only to place B)**
- A proposes "3 trang chính" (D2:L0001) with Trang 3 = daily per-school adaptation recommendations (D2:L0063–L0064). B moves to 4 pages (D2:L0087). B relocates the per-school daily recommendations into the logged-in Dashboard (D2:L0182).
- A's six checklist items (1)–(6) (D2:L0014–L0019) become B's six solution groups (D2:L0122–L0127).
- A's six difficulty categories plus "[note kỹ thuật] nút" (button) (D2:L0025) become B's note-now / button-later rule (D2:L0205–L0216).
- A makes "(*) Hiện trạng" mandatory (D2:L0023). B relaxes this to "Không cần điền hết mọi mục" (no need to fill every field) (D2:L0195).

**Evidence that B is older than C**
- B has unfinished placeholders that C fills: finance has 1 bullet and an empty "- " (D2:L0232–L0234); Information, Expertise, Network and Legal are empty headings (D2:L0235–L0238). C fills all of them (D2:L0464–L0499).
- B has errors that C fixes:
  - Duplicate heading "1. Cập nhật thông tin rất đơn giản" over the approval-tracking text (D2:L0189 vs L0192). C renames it "1. Theo dõi trạng thái cập nhật" (D2:L0410).
  - Truncated sentence (D2:L0217). C completes it with "là hai cơ chế khác nhau" (are two different mechanisms) (D2:L0438).
  - Typo "được biết bởi" (D2:L0146). C changes it to "được hình thành từ ba nguồn chính" (formed from three main sources) (D2:L0360).
  - Page 4 progress summary placed "ở phần bình luận" (in the comment section) (D2:L0172), which contradicts B's own no-comment rule (D2:L0162). C changes it to "phần hiển thị công khai trên Trang 4" (the public display area of Page 4) (D2:L0389).
- C keeps B's heading skeleton (I–VIII, "### 1.") while rewriting the prose. That pattern fits a revision made in the same Google Doc.

**Evidence that C is older than D1 (D1 = C + edits)**
- After normalization, every content difference between C and D1 is an **addition or replacement in D1**. No sentence exists only in C, apart from the one paragraph D1 replaced (C D2:L0297).
- In D1's `document.xml`, every one of those additions is a run with **yellow shading (`w:shd fill="FFFF00"`)**. That is the usual way to mark edits against a base text. The shaded runs are:
  - "học sinh," (D1:L0007)
  - "đặc biệt là học sinh trên địa bàn thành phố Hà Nội" (D1:L0016)
  - "0 : Triển khai một nền tảng…" (D1:L0019)
  - "(nhà trường : school – ban quản lý website: admin – người dùng công cộng: student" (D1:L0025)
  - "Trang 0: …" (D1:L0026)
  - "Trang 1 ( Dashboard)…" (D1:L0027)
  - The three role-dashboard paragraphs (D1:L0028–L0030)
  - "đã được ban quản lý phê duyệt" (D1:L0031)
  - "và tổng hợp lại định kỳ" / "hoặc hệ thống web" (D1:L0033)
  - "sẽ được thể hiện dựa trên chỉ số AQI hiện tại" (D1:L0044)
- Only one D1 addition is unshaded: "bằng email hoặc tin nhắn,.." (D1:L0025).
- Part B and Part C contain no comparable shading. The only coloured run in D2 is the near-black quote at D2:L0103/L0315.
- The D1 insertions read like a rough draft and contrast with C's polished prose: an empty heading "## " (D1:L0018), the "0 :" numbering, doubled spaces, "tin nhắn,..", a lowercase "trình bày" after a full stop (D1:L0026), and the Anglicism "public" (D1:L0030).
- D1 was saved in LibreOffice on Linux on 2026-04-16 (revision 1, TotalTime 4). It looks like an offline copy of the C text that someone annotated.
- **Caveat:** the D2 file was exported on 2026-11-23 and still lacks D1's edits. So D1 is a **side branch**: it was edited locally and the edits never reached the shared draft. It is not a later state of the shared Google Doc. Nothing shows that C was edited after the fork, because C has no content that D1 lacks.

**Likely sequence:**
1. A (brainstorm, 3 pages).
2. B (first full proposal, 4 pages, incomplete resources).
3. C (polished, complete).
4. D1 (C plus highlighted requirement edits, 2026-04-16): Trang 0 / role dashboards / real-time objective.

---

## 3. Part C vs D1 — differences table

Part C ≠ D1. There are **11 content differences**: 6 substantive, 3 clarifications (one a minor scope change), 1 audience-emphasis edit and 1 editorial artifact. On top of these come layout-only differences grouped in rows F1–F3.

| # | Ref C | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|---|
| 1 | D2:L0280 | D1:L0007 | modified (added words) | Beneficiaries add "học sinh" (pupils): "Trẻ em, **học sinh**, nhà trường…" | editorial (audience emphasis) |
| 2 | D2:L0289 | D1:L0016 | modified (added clause) | General objective adds "**đặc biệt là học sinh trên địa bàn thành phố Hà Nội**" (especially pupils in Hanoi) | editorial (emphasis; scope unchanged) |
| 3 | — | D1:L0018 | added | Empty heading "## " | editorial (artifact) |
| 4 | — | D1:L0019 | added | **Objective "0 :"**: "Triển khai một nền tảng để tập trung hóa và xử lý các số liệu thời gian thực…" (deploy a platform to centralize and process real-time air-pollution data for Hanoi). It is styled as a Heading 2, unlike objectives 1–4 | **substantive**: adds a data-ingestion/processing backbone as a top objective |
| 5 | D2:L0296 | D1:L0025 | modified | Account roles get system labels: "nhà trường : **school** – ban quản lý website: **admin** – người dùng công cộng: **student**". Notifications become "**bằng email hoặc tin nhắn**" (by email or message/SMS). The notification wording is not shaded | **substantive** (notification channels). Role labels are editorial |
| 6 | D2:L0297 | D1:L0026 | replaced | C: "**Trang 1**, đồng thời là trang chủ… Trong trường hợp người dùng đã có tài khoản, thông tin ở trang này sẽ được cá nhân hóa…" (Page 1 is the homepage and is personalized when logged in). D1: "**Trang 0**: là Trang chủ (Home page)… giới thiệu về mục tiêu của dự án… trình bày… tình trạng ô nhiễm không khí hiện nay tại Hà Nội" (Page 0 is Home; it introduces the project goals and shows current pollution status). Personalization moves off Home | **substantive**: renumbers pages; Home gains a project-introduction role; Home is no longer personalized |
| 7 | — | D1:L0027 | added | "**Trang 1 (Dashboard)**: Sau khi người dùng đăng nhập, họ sẽ được chuyển hướng tới trang dashboard cá nhân hóa tương ứng với vai trò của họ" (after login, users are redirected to a role-specific dashboard) | **substantive**: Dashboard becomes a page; login redirect by role |
| 8 | — | D1:L0028 | added | Student dashboard: notifications, pollution indices "**báo hằng ngày**" (reported daily) for the linked school, and measures proposed by the school and the system | **substantive**: says "daily", which conflicts with "theo giờ" (hourly) at D1:L0135 |
| 9 | — | D1:L0029 | added | School dashboard: "**theo dõi toàn bộ danh sách học sinh được liên kết**" (view the full list of linked students). Also "theo dõi, cập nhật, đề xuất tình trạng của các biện pháp và kết quả" (track, update and propose the status of measures and results) | **substantive**: new data exposure; conflicts with the Student privacy rule (D1:L0127) and with "only two functions" (D1:L0142) |
| 10 | — | D1:L0030 | added | Admin dashboard: monitor the whole system; "xét duyệt luân phiên các ý kiến từ người dùng và các đề xuất…của các nhà trường nhằm mục đích có thể public" (review, "in rotation", user opinions and school proposals for publishing) | **substantive**: first explicit admin page or role description |
| 11 | D2:L0298 | D1:L0031 | modified (added clause) | The map shows each school's status "**đã được ban quản lý phê duyệt**" (only once approved by management) | clarification. The rule already existed (D2:L0347 = D1:L0080) |
| 12 | D2:L0300 | D1:L0033 | modified | Page 4 becomes "ghi nhận **và tổng hợp lại định kỳ**" (record **and periodically aggregate**) feedback. Scope extends to difficulties "trong trường **hoặc hệ thống web**" (or with the website itself) | **substantive** (minor): periodic aggregation output; feedback about the platform itself |
| 13 | D2:L0311 | D1:L0044 | modified | AQI colours "**sẽ được thể hiện dựa trên chỉ số AQI hiện tại**" (driven by the current AQI) | clarification (editorial) |
| 14 | D2:L0363 / L0379 / L0566 | D1:L0096–L0097 / L0113–L0114 / L0301–L0302 | modified (split) | One paragraph is split across two lines mid-sentence. In the D1 docx the split at "Nhìn chung," is a section break (`sectPr nextPage`) inside the paragraph | none (layout artifact) |
| F1 | D2:L0274–L0276 | D1:L0001–L0003 | modified | Title lines: headings in C, plain text in D1 | none |
| F2 | all section headings, e.g. D2:L0281, L0287, L0309, L0342, L0410, L0449… | D1:L0008, L0014, L0042, L0075, L0145, L0184… | modified | C has roman numerals "I.–VIII." and "1./2./3." sub-numbering. In D1 these are absent from the extracted text and heading levels move up one step. D1 has 140 `numPr` list paragraphs, so the numbering may be auto-numbering the converter did not render | none (likely an extraction or format artifact) |
| F3 | D2:L0301–L0302, L0390; bullets throughout | D1:L0034–L0035, L0125; bullets throughout | modified | "HƯỚNG DẪN SỬ DỤNG WEBSITE" / "…VỚI TÀI KHOẢN" lose heading style in D1, and the subtitle "(Dưới dạng khách…)" becomes a heading. Bullet indentation differs | none |

**Which is newer:** D1 (see §2: shaded insertions, a C-subset relationship and the 2026-04-16 LibreOffice save).

---

## 4. Part B vs D1 — substantive differences table (grouped by section)

Wording-only rewrites are grouped at the end of each section rather than listed one by one. "Substantive" means the change alters scope, behaviour, rules, data, roles or the proposal's factual claims.

### Objectives

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| — | D1:L0018–L0019 | added | **Objective "0"**: real-time data centralization and processing platform | **substantive** |
| D2:L0080 | D1:L0016 | modified | General objective adds "especially pupils in Hanoi" | editorial (emphasis) |
| D2:L0085 | D1:L0023 | modified | **"Bốn là"**: B says "**Là** cổng thông tin chính thức của Hà Nội… **từ đó triển khai** các giải pháp hỗ trợ" (the platform **is** the official portal and **from it implements** support solutions). D1 says "**Trở thành** cổng thông tin chính thức… **từ đó tạo cơ sở để triển khai**…" (**become** the official portal and **create the basis for** implementing solutions) | **substantive** (scope softening): the platform records and refers; it does not itself carry out remediation. It also becomes aspirational ("become"), not a claim |
| D2:L0082–L0084 | D1:L0020–L0022 | modified | Objectives 1–3 reworded ("có trọng số như" → "với mức độ coi trọng tương tự"; "vân vân" → "các nội dung liên quan khác… có hệ thống") | editorial |
| D2:L0071 | D1:L0007 | modified | Beneficiaries add "học sinh" | editorial |

### Context (framing; not a requirements section, listed for completeness)

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0073 | D1:L0009 | modified | B: the platform "ra đời như **một phần của** nghiên cứu… triển khai bởi UNDP" (born **as part of** the UNDP research). D1: "hình thành như **một phần nối tiếp từ** nghiên cứu" (a **follow-on from** the research). Also "nhóm nghiên cứu" → "nhóm đề xuất" | editorial, but it changes how the UNDP relationship is framed |
| D2:L0076 | D1:L0012 | modified | B: "**Phụ huynh và học sinh** vẫn gặp khó khăn trong việc tiếp cận thông tin" (parents and pupils struggle to access information). D1: "Nhiều **cơ sở giáo dục**… vẫn gặp khó khăn lớn…" (educational institutions struggle). Also "chỉ xuất hiện" → "chỉ xuất hiện **tương đối rõ**", and "không có chiến lược" → "chưa có chiến lược **hệ thống**" | editorial (problem statement re-targeted) |

### Platform overview

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0087 | D1:L0025 | modified | Role labels school/admin/student added. Notifications "bằng email hoặc tin nhắn" (by email or message) added | **substantive** (channels) |
| D2:L0088 | D1:L0026 | replaced | B: **Trang 1 = homepage, personalized to the user's school when logged in**. D1: **Trang 0 = Home**, which introduces the project goals, popularizes information and shows Hanoi's current pollution. No personalization on Home | **substantive** (page numbering and Home role) |
| — | D1:L0027 | added | **Trang 1 = Dashboard**, with a role-based redirect after login | **substantive** |
| — | D1:L0028 | added | Student dashboard (notifications, **daily** indices for the linked school, measures) | **substantive** |
| — | D1:L0029 | added | School dashboard (**list of linked students**; track/update/propose measures and results) | **substantive** |
| — | D1:L0030 | added | Admin dashboard (system monitoring; review user opinions and school proposals for publication) | **substantive** |
| D2:L0089 | D1:L0031 | modified | The map shows only admin-approved statuses | clarification (same rule already in B at D2:L0133) |
| D2:L0090 | D1:L0032 | modified | Page 3 description reworded | editorial |
| D2:L0091 | D1:L0033 | modified | Page 4 adds periodic aggregation and feedback about "hệ thống web" | **substantive** (minor) |
| D2:L0087 | D1:L0025 | unchanged | Both still say "**bốn** trang chức năng chính, tính cả trang chủ" (four main pages including Home). D1 now lists Trang 0–4 (five) | ambiguity (see §8) |

### Home (Trang chủ)

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0095 | D1:L0037–L0038 | modified | Heading "TRANG 1 – TRANG CHỦ (HOME)" is kept in both. The rule "shown only when logged out, otherwise the Dashboard" is kept. B's cross-reference "(Xem kỹ hơn ở dưới)" is dropped | none. But D1's heading conflicts with D1:L0026 "Trang 0" |
| D2:L0098 | D1:L0041 | modified | Note about sections 1–2 not yet published. B: they can go online "**dễ dàng**" (easily) and are "đang dừng lại ở mức ý tưởng" (still only an idea). D1: they are "ở mức ý tưởng **rõ ràng**" (a clear idea) and can go online "**khi đủ điều kiện**" (once conditions are met) | editorial/minor. D1 makes publication conditional on official data and expert sign-off |
| D2:L0101–L0102 | D1:L0043–L0047 | modified | AQI colour bands are the same. D1 adds "based on the current AQI" | clarification |
| D2:L0104 | D1:L0049 | modified | "thông tin nóng hổi nhất" → "thông tin nóng **và khái quát** nhất" (hottest and most general). Both: no regional personalization when logged out | editorial |
| D2:L0113 | D1:L0059 | modified | Highlights from Page 2: "đã triển khai" → "**vừa** triển khai" (recently deployed) | editorial/minor (implies a recency criterion) |
| D2:L0115 | D1:L0061 | modified | Highlights from Page 4: B "những phản hồi trên" (the feedback items). D1 "những phản hồi **nổi bật**" (featured feedback). Both: reactions and share only, no comments | minor substantive (implies a featuring or selection rule) |
| D2:L0110, L0112, L0114, L0116 | D1:L0055, L0057, L0060, L0062 | modified | Infographic and shortcut text reworded | editorial |

### Page 2 – School community map

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0122–L0127 | D1:L0069–L0074 | unchanged | Same 6 solution groups | none |
| D2:L0131 | D1:L0078 | unchanged (reworded) | Same 4 progress levels: bad, moyen, good, excellent | none |
| D2:L0132 | D1:L0079 | modified | Filter: "đã hoàn thành nhóm nội dung" → "đã hoàn thành **một hoặc nhiều** nhóm nội dung" (one or more groups); multi-select is kept | clarification |
| D2:L0133 | D1:L0080 | modified | Approval rule is the same. B's cross-reference "(sẽ giải thích kỹ hơn ở mục về tài khoản trường **và admin** bên dưới)" is removed. B promised an admin section that never appears in B. D1 adds only the one-line admin dashboard (D1:L0030) | editorial. An admin section is still missing |
| D2:L0142–L0144 | D1:L0089–L0091 | modified | Email request rules are the same (Student login only; School emails only; anti-spam encryption is a future idea) | editorial |

### Page 3 – Handbook

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0150 | D1:L0098 | modified (feature removed) | B: "người dùng có thể để lại **bình luận, ý kiến**, biểu tượng cảm xúc hoặc chia sẻ… (chức năng như một trang báo thông thường)" (comments, opinions, reactions and shares, like a normal news site). D1: "để lại biểu tượng cảm xúc hoặc chia sẻ" (**reactions and share only**) | **substantive**: comments removed from Page 3 |
| D2:L0146–L0149 | D1:L0093–L0097 | modified | Same three content sources (schools, vendors in a separate moderated section with a warning, editorial board). Typo fixed and wording tightened | editorial |

### Page 4 – Feedback

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0172 | D1:L0124 | modified | Website replies: progress summary shown "ở **phần bình luận**" (in the comment section, B) vs "ở **phần hiển thị công khai trên Trang 4**" (public display on Page 4, D1) | **substantive**: removes the implied comment thread and resolves B's self-contradiction with D2:L0162 |
| D2:L0155 | D1:L0103 | modified | Upper half shows "các phản hồi được gửi lên đa dạng" (the variety of submitted feedback, B) vs "các phản hồi **đã được chấp nhận**" (accepted feedback, D1) | clarification (B:L0153 already requires acceptance) |
| D2:L0153 | D1:L0101 | modified | "**thường** Ban Điều hành sẽ chấp nhận" (usually accepts, B) → "Ban Điều hành sẽ chấp nhận" (accepts, D1) | editorial |
| D2:L0156–L0164 | D1:L0104–L0116 | unchanged (reworded) | Same "Opinion" button with 4 reactions (Support/Need/Innovate/Verify). Same no-comment rule and same reasons | none |
| D2:L0169 | D1:L0121 | modified | Reply must name the responsible unit: "(liệt kê cụ thể tên)" (list the name explicitly, B) vs "đơn vị phụ trách nào" (which unit, D1) | editorial |
| D2:L0165–L0171 | D1:L0117–L0123 | unchanged (reworded) | Same two cases (cannot solve now / can solve fully or partly). Same construction-dust example | none |

### Accounts (general)

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0175 | D1:L0127 | unchanged (reworded) | Student = everyone. Personal data (name, email, linked school) is **never shown or searchable** | none. D1:L0029 now conflicts with it |
| D2:L0176 | D1:L0128 | modified | "Tài khoản nhà trường" → "Tài khoản School". "có chấp nhận hiển thị email" → "**có thể** chấp nhận" (may consent to show email) | editorial |
| D2:L0177–L0178 | D1:L0129–L0130 | modified | Same rules: School accounts are issued (one per school); Student accounts are self-registered; at the start the system creates both for the school's focal person. B's lead-in "Sau đây là hướng dẫn…" is dropped | editorial |

### Student

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0179 | D1:L0131 | modified | Heading "TÀI KHOẢN HỌC SINH" → "TÀI KHOẢN STUDENT" | editorial |
| D2:L0182 | D1:L0134–L0137 | modified | Same dashboard content: **hourly** AQI at the linked school, health advice, response scenarios. D1 turns it into bullets | none. D1:L0028 says "daily" |
| D2:L0184 | D1:L0139 | modified | "cá nhân hoá **rất** sát" → "**khá** sát" (very closely → fairly closely personalized) | editorial (softened claim) |
| D2:L0180–L0181, L0183 | D1:L0132–L0133, L0138 | modified | Email-request flow (note with reason; escalation via Page 4; admin cannot force a school) is the same | none |

### School

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0186 | D1:L0141 | modified | Same email and password on the School and Student portals. B: "only the entry gate differs". D1: "the difference is the entry gate **and the functions**" | clarification |
| D2:L0189 | D1:L0145 | modified | Mis-titled heading "Cập nhật thông tin rất đơn giản" → "Theo dõi trạng thái cập nhật" (track update status) | editorial (fix) |
| D2:L0186–L0188 | D1:L0142–L0144 | unchanged | "Chỉ có (duy nhất) hai chức năng chính… hai trang duy nhất" (only two functions on two pages: update on Page 2, track approval on Page 1) | none. D1:L0029 now conflicts |
| D2:L0205–L0216 | D1:L0161–L0172 | unchanged (reworded) | Same 6 difficulty categories. Note field now, dedicated button later | none |
| D2:L0217 | D1:L0173–L0176 | modified | B's sentence is truncated. D1 completes it ("là hai cơ chế khác nhau") and uses bullets | editorial |
| D2:L0219 | D1:L0179 | modified | Ban Điều hành "**cũng sẽ** chủ động tham vấn" (will proactively consult, B) → "**cũng có thể**" (may, D1) | minor (operational obligation weakened) |

### Resources

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0225 | D1:L0185 | modified | Both list "five" resource groups, combining information and expertise, but define six subsections. D1 adds "a unified operating system" framing | editorial. The inconsistency is inherited |
| D2:L0228 | D1:L0188–L0189 | expanded | Dev team, 1–3 people, part- or full-time, online: same. D1 adds duties (UI, DB, maintenance) and requires **security awareness, UX, fast incident response** | substantive (non-functional expectations) |
| D2:L0229 | D1:L0190–L0191 | expanded | Editorial team, 1–2 full-time, Hanoi-based: same. D1 adds verification and the "translation" of expert knowledge | editorial/minor |
| D2:L0230 | D1:L0192–L0193 | expanded | Operations team (Ban Điều hành) with the UNDP Environment unit: same. D1 makes it **the receiver of Page 4 feedback (classify, verify, forward)** | substantive (assigns Page 4 workflow ownership) |
| — | D1:L0194–L0195 | added | **New team: content and school-update moderation** (Nhóm quản trị duyệt nội dung…), which approves school progress updates and checks plausibility and abuse | **substantive**: an approval or moderator function separate from editorial and operations |
| — | D1:L0196–L0197 | added | **New team: research, survey and field data** (can come from volunteers or interns) | substantive (operational) |
| D2:L0232–L0234 | D1:L0199–L0205 | expanded | B has only "server for heavy traffic" plus an empty bullet. D1 has 5 cost groups: infra (lists login, data updates, approval, interactive map, feedback and notifications), staff, survey and verification, communication, data security / backup / maintenance | substantive (completes the section) |
| D2:L0235 (empty) | D1:L0206–L0212 | added | Information resources: AQI data (school-level personalization needs more), official school list and locations, school-provided data, Page 4 data as research data | **substantive** (names the data dependencies) |
| D2:L0236 (empty) | D1:L0213–L0219 | added | Expertise: 5 domains (child respiratory health, AQ monitoring, school adaptation, legal/administrative, science communication) | substantive (content-validation dependencies) |
| D2:L0237 (empty) | D1:L0220–L0229 | added | Network resources: 5 connection types; needed so Page 4 is not just "recorded" | substantive (documentary) |
| D2:L0238 (empty) | D1:L0230–L0234 | added | Legal-entity resources | substantive (documentary) |

### Limitations

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0241–L0246 | D1:L0237–L0242 | expanded | Institutional limitation: adds "hoặc các cơ quan có chức năng liên quan" (or other competent agencies) and says the map, update mechanism and coordination need institutional trust | editorial |
| D2:L0247–L0252 | D1:L0243–L0248 | modified/moved | The standardization limitation keeps the same 3 standards. B's sentence on UNDP's advantage (D2:L0252) moves to the UNDP section (D1:L0278). D1 adds that students can compile and pilot but cannot validate | editorial (moved) |
| D2:L0254 | D1:L0249–L0256 | modified | Financial limitation becomes a bullet list. B names "**vận hành hệ thống thông báo**" (operating the notification system) as a cost; D1's list omits it (notifications appear only in the infra paragraph, D1:L0201) | editorial |
| D2:L0256–L0260 | D1:L0258–L0263 | expanded | Network limitation adds "chuyên gia" (experts) and "**Kêu gọi… biến phản hồi ở Trang 4 thành hành động thực tế**" (mobilize parties to turn Page 4 feedback into action) | editorial |
| — | D1:L0264–L0271 | added | **5th limitation: legal status and operating liability** (public feedback, school data, account data, signing agreements, receiving funds) | substantive (documentary) |

### UNDP

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0262–L0265 | D1:L0272–L0299 | expanded | B: 3 short levels (legitimacy; standardization incl. SDG 3/11/13; resources, pilot, evaluation, scaling). D1: 4 detailed subsections with bullet lists. Notably UNDP would "**Chuẩn hóa các nội dung phổ cập và hướng dẫn trên Trang 1 và Trang 3**" (standardize the content on Pages 1 and 3) (D1:L0280) | editorial. D1:L0280 still uses the old page number ("Trang 1" = Home) |
| — | D1:L0300–L0308 | added | **New UNDP role: turn platform data and feedback into reports, policy proposals and evidence** | substantive (positions the platform as a data source, which implies exportable or aggregated data) |

### Urgency

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0268 | D1:L0311–L0313 | modified | B claims pollution "**có xu hướng gia tăng**" (is trending upward). D1 drops that claim and says it has become "bình thường hóa" (normalized). "không có cơ chế bảo vệ hiệu quả" → "không có đủ công cụ bảo vệ phù hợp" | editorial (factual claim removed) |
| D2:L0270 | D1:L0317–L0319 | modified | "chi phí thấp nhưng tác động cao" (low cost, high impact) → "chi phí tương đối thấp hơn so với nhiều can thiệp hạ tầng lớn" (relatively lower cost than big infrastructure interventions) | editorial (softened claim) |
| — | D1:L0320–L0328 | added | Two new urgency reasons: awareness–action gap (4 user needs) and impact beyond a website (ecosystem) | editorial |

### Conclusion

| Ref B | Ref D1 | Change type | Content | Requirement impact |
|---|---|---|---|---|
| D2:L0272–L0273 | D1:L0330–L0334 | expanded | D1 adds "cộng đồng" (community) to the ecosystem. It names the **four information flows** (AQ data, school good practice, grassroots difficulties, support resources), recaps the limitations, and asks for consideration as a connective pilot | editorial. D1:L0331 is a useful scope summary |

**Count of substantive (requirement-relevant) differences B → D1: 17.**
- 8 from the D1 highlight layer: Objective 0, notification channels, Trang 0 Home, Trang 1 Dashboard redirect, student / school / admin dashboards, Page 4 periodic aggregation and "web system" scope.
- 9 from the B → C rewrite: Bốn là wording, Page 3 comments removed, Page 4 progress summary location, "featured" feedback, moderation team, research/field team, Ops ownership of Page 4, completed finance / information / expertise sections with their data dependencies, and the UNDP data-to-policy role.
- In addition, about 10 minor or documentary changes (5th limitation, network/legal sections, softened obligations such as "sẽ" → "có thể") and many purely editorial rewrites.

---

## 5. Content unique to Part B (not in D1) — full list with refs

1. D2:L0073: the platform is "a **part of**" the UNDP study (D1 says "a follow-on from").
2. D2:L0076: the access-to-information problem is attributed to **parents and pupils**.
3. D2:L0076: "hầu như không có chiến lược nào" (practically no strategy) without the "systemic" qualifier. D2:L0079 has the "thường chỉ xuất hiện" phrasing without "tương đối rõ".
4. D2:L0085: "**Là** cổng thông tin chính thức… **từ đó triển khai** các giải pháp hỗ trợ" (the platform itself implements solutions).
5. D2:L0088: **Trang 1 = homepage, personalized to the user's school when logged in** (also in C at D2:L0297; replaced in D1).
6. D2:L0095: cross-reference "(Xem kỹ hơn ở dưới)".
7. D2:L0098: the two home sections "có thể đưa lên website **dễ dàng**".
8. D2:L0104: "**hoàn toàn** chưa được cá nhân hoá" and "nóng hổi nhất".
9. D2:L0115: feedback teasers without the "featured" qualifier.
10. D2:L0133: promise of a section explaining "tài khoản trường **và admin**" (never delivered in B; dropped in D1).
11. D2:L0146: "được biết bởi" (typo).
12. D2:L0150: **comments and opinions under Page 3 articles, "like a normal newspaper"**.
13. D2:L0153: "**thường**" (usually) accepted.
14. D2:L0169: "(liệt kê cụ thể tên)": explicit naming of the responsible unit.
15. D2:L0172: progress summary in the "**phần bình luận**" (comment section) of Page 4.
16. D2:L0178: "Sau đây là hướng dẫn cách dùng sau khi đã đăng nhập".
17. D2:L0184: personalization "rất sát" (very close).
18. D2:L0186: "chỉ là cổng vào sẽ khác nhau" (only the gate differs; D1 adds "and functions").
19. D2:L0189 and L0192: duplicated heading "Cập nhật thông tin rất đơn giản".
20. D2:L0217: truncated comparison sentence.
21. D2:L0219: Ban Điều hành "**sẽ**" (will) proactively consult schools.
22. D2:L0223: "Của nhà trường, từ đó viết vào Sổ tay…" (fragment).
23. D2:L0228–L0230: compact 3-team staffing with headcounts. The headcounts survive in D1, so only the compact form is unique.
24. D2:L0232–L0238: finance with one bullet plus an empty bullet; four empty resource headings (placeholders).
25. D2:L0252: UNDP advantage stated inside the standardization limitation (moved in D1).
26. D2:L0254: "**vận hành hệ thống thông báo**" (notification system operation) named as a cost.
27. D2:L0262: "ba cấp độ" (three-level) structure of UNDP value.
28. D2:L0267–L0268: "ba lý do chính" (three reasons) and the claim "**có xu hướng gia tăng**" (pollution increasing).
29. D2:L0270: "chi phí thấp nhưng tác động cao".
30. D2:L0272: ecosystem "dữ liệu – nhà trường – phụ huynh – chính sách" without "cộng đồng".

None of these is a feature that D1 lost by mistake. The only functional items in B that D1 does not carry are **Page 3 comments (#12)** and **Home personalization on Trang 1 (#5)**. Both look like deliberate decisions. #5 was replaced by the separate Dashboard.

---

## 6. Content unique to D1 (not in Part B) — full list with refs

**From the D1 highlight layer (also absent from C):**
1. D1:L0007: beneficiaries include "học sinh".
2. D1:L0016: general objective "especially pupils in Hanoi".
3. D1:L0018–L0019: **Objective 0: real-time data centralization and processing**.
4. D1:L0025: role labels **school / admin / student**; notifications **by email or message**.
5. D1:L0026: **Trang 0 = Home** (project-goal introduction plus current Hanoi pollution status).
6. D1:L0027: **Trang 1 = Dashboard**, role-based redirect after login.
7. D1:L0028: **Student dashboard**: notifications, daily indices for the linked school, measures from the school and the system.
8. D1:L0029: **School dashboard**: list of linked students; track, update and propose measure statuses and results.
9. D1:L0030: **Admin dashboard**: monitor the system; review user opinions and school proposals for publication.
10. D1:L0031: the map shows only admin-approved data.
11. D1:L0033: Page 4 **periodically aggregates** feedback; scope includes problems with the **web system**.
12. D1:L0044: AQI colour mapped from the current AQI.

**From the B → C rewrite (present in C and D1, absent from B):**
13. D1:L0041: publish home sections 1–2 "khi đủ điều kiện" (once conditions are met).
14. D1:L0059: "vừa triển khai" (recently deployed) highlight criterion.
15. D1:L0061: "phản hồi **nổi bật**" (featured feedback).
16. D1:L0079: filter "một hoặc nhiều nhóm" (one or more groups).
17. D1:L0098: **Page 3: reactions and share only (no comments)**.
18. D1:L0103: only accepted feedback is displayed on Page 4.
19. D1:L0124: reply progress summary in the **public display area of Page 4**.
20. D1:L0141: School and Student portals differ by gate **and functions**.
21. D1:L0145: heading "Theo dõi trạng thái cập nhật".
22. D1:L0173–L0175: explicit "two different mechanisms" comparison (Page 4 vs school difficulty report).
23. D1:L0185: resources framed as a unified operating system.
24. D1:L0189: dev team needs **security awareness, UX, fast incident response**.
25. D1:L0191: editorial team "translates" expert knowledge.
26. D1:L0193: Ops team receives, classifies, verifies and forwards Page 4 feedback; "Page 2 = heart, Page 4 = brain".
27. D1:L0194–L0195: **moderation team for content and school updates**.
28. D1:L0196–L0197: **research / survey / field-data team**.
29. D1:L0198: staffing rationale.
30. D1:L0200–L0205: full financial resources (5 cost groups).
31. D1:L0206–L0212: information resources (AQI data, official school list and geolocation, school data, Page 4 data).
32. D1:L0213–L0219: expertise resources (5 domains).
33. D1:L0220–L0229: network resources.
34. D1:L0230–L0234: legal-entity resources.
35. D1:L0242: core functions require institutional trust.
36. D1:L0248: students can compile and pilot but cannot validate standards.
37. D1:L0250–L0256: financial limitation as a 5-item list.
38. D1:L0261: mobilizing parties to turn Page 4 feedback into action.
39. D1:L0264–L0271: **legal status and operating-liability limitation**.
40. D1:L0273–L0299: expanded UNDP role, including standardizing "Trang 1 và Trang 3" content (L0280) and the pilot/evaluation bullet list (L0294–L0298).
41. D1:L0300–L0308: **UNDP turns platform data into policy value** (reports, policy proposals, evidence, lessons).
42. D1:L0310: urgency intro.
43. D1:L0312: "normalized" pollution framing (replacing "increasing").
44. D1:L0316: knowledge-loss argument.
45. D1:L0319: "relatively lower cost than major infrastructure".
46. D1:L0320–L0326: awareness–action gap with 4 user needs.
47. D1:L0327–L0328: ecosystem impact beyond a website.
48. D1:L0331: the four information flows.
49. D1:L0332: recap of the limitations.
50. D1:L0334: call to treat the project as a connective pilot.

---

## 7. Requirement-changing differences — summary and suggested authoritative version

These are **suggestions**; the human decides. "Suggest D1" means adopt the newest text and resolve the conflicts noted.

| # | Item | B | C | D1 | Requirement impact | Suggestion |
|---|---|---|---|---|---|---|
| R1 | **Page numbering / Home vs Dashboard** | Trang 1 = Home, personalized when logged in (D2:L0088) | same (D2:L0297) | Trang 0 = Home (intro and current pollution); Trang 1 = role Dashboard (D1:L0026–L0027) | Routing and IA: separate Home and Dashboard routes; redirect after login by role | **Suggest D1.** It matches the body text, which already shows a Dashboard instead of Home after login (B D2:L0095, L0182; D1 L0038, L0134). Then fix D1's stale "Trang 1 – Trang chủ" (L0037), "bốn trang" (L0025) and "Trang 1 và Trang 3" (L0280) |
| R2 | **Role-specific dashboards (school, admin)** | none; School has only 2 functions | none | School and admin dashboards (D1:L0029–L0030) | New pages and permissions; the admin UI is formally in scope | **Suggest D1** for the existence of the dashboards. Confirm their exact content with the team (conflicts R3 and R4) |
| R3 | **School sees list of linked students** | Student data never shown or searchable (D2:L0175) | same | School dashboard lists linked students (D1:L0029), while D1:L0127 keeps the privacy rule | Privacy and authorization conflict | **Unresolved; needs a decision.** Suggest keeping the privacy rule (B/C/D1:L0127) unless the team confirms that schools may see an aggregate count or a limited list |
| R4 | **School account scope** | "only two functions on two pages" (D2:L0186–L0188) | same | Same sentence (D1:L0142), plus the dashboard can "theo dõi, cập nhật, đề xuất" measures (D1:L0029) | Is updating done on the Page 2 "New Submission" form or on the Dashboard? | Suggest keeping the B/C/D1 body rule (update on Page 2, track on Page 1) and reading L0029 as an overview unless clarified |
| R5 | **Objective 0: real-time data centralization** | absent | absent | D1:L0019 | Adds an ingestion and processing pipeline as a top-level goal. The proposal elsewhere says AQI updates **daily** (D1:L0043) and that the Home AQI section is not yet published (D1:L0041) | **Suggest D1** if the team confirms it is a development-side objective. Decide the refresh granularity (real-time / hourly / daily; see R6) |
| R6 | **Data refresh granularity** | Home: daily (D2:L0101); Dashboard: hourly (D2:L0182) | same | Adds "real-time" (L0019) and "daily" in the student dashboard (L0028); keeps hourly (L0135) and daily Home (L0043) | Conflicting non-functional requirement | Needs a decision. Suggest: Home = latest or daily summary; Dashboard = hourly (most specific statement, consistent across B/C/D1) |
| R7 | **Notification channels** | automatic, per account; channel unspecified (D2:L0087) | same | email or "tin nhắn" (message) (D1:L0025) | Notification service scope | **Suggest D1.** Clarify whether "tin nhắn" means SMS or in-app |
| R8 | **Page 3 comments** | allowed: comments, opinions, reactions, share (D2:L0150) | reactions and share only (D2:L0364) | reactions and share only (D1:L0098) | Removes the comment feature and its moderation load | **Suggest C/D1 (no comments)**, consistent with the stated rationale against personal attacks (D1:L0114) |
| R9 | **Page 4 reply progress location** | "phần bình luận" (D2:L0172) | public display area (D2:L0389) | same (D1:L0124) | No comment thread; admin-authored progress shown publicly on each feedback item | **Suggest C/D1** |
| R10 | **Page 4 periodic aggregation; feedback about the website** | absent | absent | D1:L0033 | Needs periodic aggregate views or reports; a feedback category for platform issues | Suggest D1; specify the aggregation period and the category list |
| R11 | **Featured feedback on Home** | "phản hồi trên" (D2:L0115) | "nổi bật" (D2:L0328) | "nổi bật" (D1:L0061) | Needs a featuring rule (reaction count? admin pick?) | Suggest C/D1; define the selection rule |
| R12 | **"Bốn là" objective** | platform **is** the portal and **implements** solutions (D2:L0085) | **becomes** the portal and **creates the basis** (D2:L0294) | same as C (D1:L0023) | Narrows the platform's responsibility to recording, referral and evidence | **Suggest C/D1** |
| R13 | **Approval / moderation roles** | admin/BQL/Ban Điều hành approve (D2:L0133, L0191) | adds a moderation team (D2:L0459–L0460) | same as C, plus the admin dashboard reviews user opinions (D1:L0030) | May justify a moderator permission distinct from admin, or at least an approval queue | Suggest D1; confirm whether "admin" is one role or several (editor / moderator / operator) |
| R14 | **Map displays only approved data** | rule present (D2:L0133) | same | restated in the overview (D1:L0031) | None (clarification) | Any version |
| R15 | **Data dependencies** (official school list and geolocation; AQI source good enough for school-level personalization) | not stated (empty section D2:L0235) | stated (D2:L0473–L0474) | stated (D1:L0208–L0209) | External data requirements | Suggest C/D1 |
| R16 | **Non-functional: security, UX, incident response; backup** | absent | present (D2:L0454, L0470) | present (D1:L0189, L0205) | NFRs | Suggest C/D1 |

---

## 8. Ambiguities found while comparing

1. **Page count:** D1:L0025 (like B and C) says "bốn trang chức năng chính, tính cả trang chủ" (four main pages including Home), but D1:L0026–L0033 enumerates **Trang 0, 1, 2, 3, 4**. The Dashboard may not count as a "functional page", or "four" may simply be stale.
2. **Home page number:** D1:L0026 says Home = Trang 0, but the section heading at D1:L0037 is still "TRANG 1 – TRANG CHỦ (HOME)". D1:L0280 (UNDP) still refers to "Trang 1 và Trang 3" for popularization content, meaning the Home page. D1:L0208 links "Trang 1 và Dashboard" as if they were different.
3. **Privacy vs school dashboard:** D1:L0029 (school sees linked students) contradicts D1:L0127 (no personal data shown or searchable "dưới bất kỳ hình thức nào", in any form).
4. **School account functions:** D1:L0142 says "only two functions / two pages". D1:L0029 adds dashboard update and propose features. Where updates are submitted (Page 2 "New Submission", D1:L0149, vs the Dashboard) is unclear.
5. **Refresh rate:** "real-time" (D1:L0019) vs "daily" (D1:L0028, L0043) vs "hourly" (D1:L0135).
6. **Admin dashboard wording:** "xét duyệt **luân phiên**" (review "in rotation / in turns", D1:L0030) is unclear. It could mean rotating reviewers or periodic batches. Which "ý kiến từ người dùng" (user opinions) need review is also unclear: Page 4 feedback only, or Page 3 reactions too?
7. **Naming of the approving body:** "admin" (D1:L0080), "Ban Điều hành" (L0101, L0147), "ban quản lý" (L0030–L0031), "Ban Quản lý website" (L0172), "Nhóm quản trị duyệt nội dung" (L0194). B has the same spread (BQL, Ban Điều hành, admin). Whether these are one system role or several is unspecified.
8. **"admin" as a feedback sender:** Page 4 accepts feedback "dưới tư cách học sinh, giáo viên hoặc admin" (D1:L0033; B D2:L0091). An admin submitting feedback is odd. "Teacher" is not a separate account type (teachers use Student, D1:L0127).
9. **"hoặc hệ thống web"** (D1:L0033): whether Page 4 also serves as a bug or feature-feedback channel for the platform is unclear. If so, it needs a separate category or route.
10. **Resource count:** "năm nhóm nguồn lực" (five groups), combining information and expertise (D1:L0185; B D2:L0225), vs six subsections (D1:L0186–L0234).
11. **Objective 0 status:** the empty heading (D1:L0018) and the "0 :" label suggest a draft insertion. It is unclear whether it is an objective to the UNDP audience or an internal technical prerequisite.
12. **"tin nhắn"** (D1:L0025) could mean SMS, in-app message or chat app. The trailing ",.." suggests an unfinished list.
13. **Progress scale vs Đã/Chưa:**
    - Both B and D1 use a 4-level map scale "bad, moyen, good, excellent" (mixed English and French; D1:L0078) while school submissions default to "Chưa" (not yet) (D1:L0152).
    - The filter speaks of "đã hoàn thành" (completed) (D1:L0079).
    - The mapping between the levels and Đã/Chưa is undefined in every version.
14. **Who may request support from a school:** the overview says schools with School accounts can "yêu cầu hỗ trợ từ các trường lân cận" (request support from nearby schools) (D1:L0031; B D2:L0089). The detailed rule says only Student-logged-in users can request a school's email (D1:L0090; B D2:L0143). This is inherited, not new.
15. **Home sections 1–2 publication:** D1:L0041 says they are not yet published for lack of official data and expert review. D1's new Objective 0 and the dashboards depend on the same data, so the release status of those features is unclear.
16. **Formatting differences C vs D1** (numbering, heading levels, plain-text titles) may be conversion artifacts. D1 contains 140 auto-numbered list paragraphs, so the absence of "I./1." in the extracted text is not proof that the numbering was removed.
17. **Branching:** D2 (exported 2026-11-23) does not contain D1's 2026-04-16 edits. Either the edits were never merged back into the shared draft, or D2's Part C is a stale copy. In both cases the team is not working from a single agreed text, and the human should confirm whether the D1 highlight layer is approved.
