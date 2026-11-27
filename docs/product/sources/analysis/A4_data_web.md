# A4 — Requirements extraction: "Data web.docx" (D3)

Source: `src/D3_data_web.txt` (L0001–L0135, all lines read), cross-checked against the raw `word/document.xml` in `/home/dhuy21/Documents/dev/Projets/AirConnect_Hanoi/Data web.docx` (read-only inspection with `python3 -I` + `zipfile`; .docx not modified).

---

## 1. Document profile

**Title:** "YÊU CẦU DỮ LIỆU - DỰ ÁN AIRCONNECT HA NOI" (Data requirements – AirConnect Ha Noi project) (L0001). "Ha Noi" is written without diacritics in the title.

**Stated purpose (MỤC TIÊU, L0002–L0003):** describe the data requirements for "the air-quality information system and school support in Hanoi" (hệ thống thông tin chất lượng không khí và hỗ trợ trường học tại Hà Nội).

**Actual content:** the title says data requirements, but the content mixes data (tables, fields), functional features (approval workflow, help matching, notifications, likes/comments, dashboards), ops (cron job), and open to-do notes. Group 3 is explicitly named "TÍNH NĂNG BỔ SUNG" (additional *features*), not data.

**Structure outline (priority groups → line range):**

| Block | Lines | Sub-sections |
|---|---|---|
| Header + purpose | L0001–L0003 | — |
| NHÓM 1: Basic data (DỮ LIỆU CƠ BẢN) — **Priority 1** | L0004–L0041 | 1.1 User system (L0005–L0011); 1.2 Real-time air-quality data (L0012–L0027); 1.3 Hanoi school list (L0028–L0041) |
| NHÓM 2: Core functional data (DỮ LIỆU CHỨC NĂNG CỐT LÕI) — **Priority 2** | L0042–L0080 | 2.1 Six evaluation criteria + table (L0043–L0055); 2.2 School current status, mandatory (L0056–L0067); 2.3 Approval system (L0068–L0080) |
| NHÓM 3: Additional features (TÍNH NĂNG BỔ SUNG) — **Priority 3** | L0081–L0106 | 3.1 Difficulty reports & help offers (L0082–L0092); 3.2 Daily recommendations (L0093–L0100); 3.3 Success stories (L0101–L0106) |
| NHÓM 4: Content & resources (NỘI DUNG VÀ TÀI NGUYÊN) — **Priority 4** | L0107–L0131 | 4.1 Homepage content (L0108–L0114); 4.2 Resource centre (L0115–L0123); 4.3 Analytics & statistics (L0124–L0131) |
| Trailing loose notes | L0132–L0135 | "Thêm", "moitruongthudo.vn (web api)", "API", "help offer bor: …" |

**Version clues:** none in the text — no version number, date, author, or change log. The package has **no `docProps/core.xml` / `app.xml`** (so no author/created/modified metadata). All zip entries carry the same timestamp 2026-11-23 06:20:28. All `w:rsid*` attributes are `00000000`, paragraphs carry `w14:paraId` values, font is "Times"/"Courier New", horizontal rules are VML `v:rect o:hr="t"` and the table has a `w:tblGridChange w:id="0"` — together these are the typical signature of a **Google Docs → .docx export** (inference, not stated in the document). Typos and informal phrasing ("dúng" for dùng, "nhưn" for nhưng, "tổng quả" for tổng quát, "ra đưa ra", "bor", diacritic-less "truong de lai email de giup do") suggest a working draft, not a finalised specification.

### Tracked-change / formatting findings (raw XML inspection)

1. **There are NO tracked changes.** A full scan of element names in `word/document.xml` finds no `w:ins`, `w:del`, `w:moveFrom`, `w:moveTo`, `w:rPrChange`, `w:pPrChange`, comments, `w:strike`/`w:dstrike` or `w:vanish`.
   - The "2 `w:ins` markers" are **false positives** of a substring search: they are exactly `<w:insideH …>` and `<w:insideV …>` — the table's inside-horizontal and inside-vertical **border** definitions in the 2.1 table's `w:tblBorders`. They are not insertions.
   - Related possible false positives: every paragraph/run has `w:rsidDel="00000000"` (a null revision-save ID emitted by Google Docs export, not a deletion), and the table has `w:tblGridChange w:id="0"` (Google Docs always emits this; the "old" grid equals the current grid 680/1625/3095/4235 — no substantive change).
2. **No strikethrough** anywhere → no visually "deleted" content.
3. **Highlights (82 `w:highlight` elements) — two colours:**
   - **Red highlight — only on the label "Chú ý : "** (Attention) at L0018 (the multi-source statistical fusion note). The rest of L0018 is unhighlighted.
   - **Yellow highlight** on (whole paragraph unless noted):
     - L0015 "Tìm hiểu cơ chế lấy token key của từng nguồn API:" (research how to get token keys for each API source)
     - L0017 "Tần suất cập nhật: 10-15 phút"
     - L0022 "Nồng độ O3, NO2, SO2, CO"
     - L0027 historical-data storage + forecasting purpose
     - L0032 "Tọa độ địa lý (latitude, longitude)"
     - L0041 "Ưu và nhược điểm của bản đồ" (pros and cons of the map)
     - **The entire 2.1 table** (L0045–L0051: header row bold+yellow, all 6 rows yellow)
     - L0065 "Tính toán điểm hoàn thiện (completion score: 0-100%)"
     - L0087 the label "help_offers:" (bold+yellow)
     - L0089 the School A ↔ School B connection system
     - L0090 "Giúp đỡ theo form không nhất thiết là nhắn tin để đỡ spam"
     - L0091 the periodic user/school feedback note
     - L0092 "Admin có thể xem các kết nối giữa các kết nối"
   - Meaning of the highlights is **not stated**. Possible readings: (a) items added or changed during a later review pass (supported by the fact that several yellow lines are informal, parenthetical, or break the list structure — see 5 below); (b) items flagged for discussion or as important; (c) items still to research (L0015, L0041 are clearly to-dos). Neither reading can be confirmed.
4. **Colour (3 `w:color`):** only the role names `student`, `school`, `admin` (L0007–L0009) use green `#188038` (the colour Google Docs uses for code-style text; the paragraph mark font is Courier New). This marks them as **code identifiers/enum values** and carries no editorial meaning.
5. **Structural signals of later inserts or notes-to-self:**
   - L0015, L0041, L0090, L0091, L0092 are **unbulleted, indented paragraphs** (`w:ind left=720 firstLine=0`) placed inside or after bullet lists. L0015 even sits *between* the "API chính" and "API dự phòng" bullets and ends with a colon followed by nothing. All five are yellow-highlighted.
   - **The trailing notes L0132–L0135 are a separate list (numId 13) that uses a "+" bullet glyph**, while every other list uses "●". They directly follow the Admin Dashboard list (numId 5) with no horizontal rule or heading between them. So they are visually distinct and most likely **loose notes appended at the end, not KPIs of 4.3**.
   - L0114 (CMS or hardcode) is the only *italic* paragraph, an aside/implementation note.
   - Horizontal rules separate Header | G1 | G2 | G3 | G4. There is no rule before the trailing notes.

---

## 2. Statement catalog

Priority column: "P1"–"P4" = the group priority as given in the headings (L0004, L0042, L0081, L0107). Other signals are noted in brackets: [Y] = yellow highlight, [R] = red highlight, [note] = unbulleted/loose note, [mandatory]/[optional] where the text says so.

| ID | Ref | Type | Statement | Priority |
|---|---|---|---|---|
| D3-001 | L0001 | Context | Document is the "data requirements" (Yêu cầu dữ liệu) for project AirConnect Ha Noi. | — |
| D3-002 | L0003 | Goal | Document describes data requirements for an air-quality information system and school support system in Hanoi. | — |
| D3-003 | L0004 | Context | Group 1 "Basic data" (Dữ liệu cơ bản) is Priority 1. | P1 |
| D3-004 | L0005–L0006 | Role/Permission | The system has a user system with role-based permissions (Phân quyền). | P1 |
| D3-005 | L0007 | Role/Permission | Role `student` = ordinary student (Học sinh thường). | P1 |
| D3-006 | L0008 | Role/Permission | Role `school` = school account (Tài khoản trường học). | P1 |
| D3-007 | L0009 | Role/Permission | Role `admin` = administrator (Quản trị viên). | P1 |
| D3-008 | L0010–L0011 | Data | The school profile (Hồ sơ trường học) must include coordinates (latitude, longitude). | P1 [mandatory: "phải"] |
| D3-009 | L0011 | Functional | Schools are displayed on a map, which is why coordinates are required. | P1 |
| D3-010 | L0012 | Non-functional | Air-quality data is "real-time" (thời gian thực). | P1 |
| D3-011 | L0014 | Integration/External API | Primary AQ data API: IQAir (API chính). | P1 |
| D3-012 | L0015 | Open-question | To do: research how to obtain the token key (cơ chế lấy token key) for each API source. The line ends with ":" and nothing follows. | P1 [Y][note] |
| D3-013 | L0016 | Integration/External API | Backup AQ data API: AQICN (API dự phòng). | P1 |
| D3-014 | L0017 | Non-functional | AQ data update frequency: 10–15 minutes (Tần suất cập nhật). | P1 [Y] |
| D3-015 | L0018 | Functional | Attention: data *should* (nên) be taken from multiple sources and combined using statistical and comparison methods. | P1 [R on "Chú ý"] |
| D3-016 | L0018 | Goal | The aim of multi-source combination is the most general ("tổng quả", likely tổng quát) and objective data. | P1 [R] |
| D3-017 | L0019 | Constraint | The collected parameter set need not be complete, but AQI is mandatory. | P1 [AQI mandatory] |
| D3-018 | L0020 | Data | Parameter: AQI index (Chỉ số AQI). | P1 [mandatory] |
| D3-019 | L0021 | Data | Parameters: PM2.5 and PM10 concentrations. | P1 [optional per L0019] |
| D3-020 | L0022 | Data | Parameters: O3, NO2, SO2, CO concentrations. | P1 [Y][optional per L0019] |
| D3-021 | L0023 | Data | Parameters: temperature and humidity (Nhiệt độ, độ ẩm). | P1 [optional per L0019] |
| D3-022 | L0024 | Data | Parameter: recorded timestamp (Thời gian ghi nhận). | P1 [optional per L0019, though a timestamp is implicitly needed] |
| D3-023 | L0026 | Constraint | An API key from IQAir/AQICN is required. | P1 |
| D3-024 | L0027 | Data | Store historical AQ data (Lưu trữ dữ liệu lịch sử) for analysis. | P1 [Y] |
| D3-025 | L0027 | Functional | Display charts (biểu đồ) of historical data. | P1 [Y] |
| D3-026 | L0027 | Functional | Purpose of the history: make predictions (dự đoán) for the nearest possible time horizon. | P1 [Y] |
| D3-027 | L0027 | Goal | Forecasting aims to increase flexibility and adaptability to air pollution. | P1 [Y] |
| D3-028 | L0028 | Data | A list of Hanoi schools (Danh sách trường học Hà Nội) is required. | P1 |
| D3-029 | L0030 | Data | School minimum info: official name (Tên chính thức). | P1 |
| D3-030 | L0031 | Data | School minimum info: full address (Địa chỉ đầy đủ). | P1 |
| D3-031 | L0031 | Non-functional | Rationale for address: lets users read and grasp the location, because coordinates are not human-readable. | P1 |
| D3-032 | L0032 | Data | School minimum info: geographic coordinates (latitude, longitude). | P1 [Y] |
| D3-033 | L0033 | Data | School minimum info: district (Quận/huyện). | P1 |
| D3-034 | L0034 | Data | School minimum info: type (Loại hình): public / private / international (công lập/tư thục/quốc tế). | P1 |
| D3-035 | L0035 | Data | School info: phone number, optional (không bắt buộc). | P1 [optional] |
| D3-036 | L0036 | Data | School minimum info: email (no "optional" marker, so presumably required). | P1 |
| D3-037 | L0038 | Open-question | School-list data source: the Hanoi Department of Education and Training website (Website Sở GD&ĐT) and/or crawling. | P1 |
| D3-038 | L0039 | Open-question | How long collection and verification take (Thời gian thu thập và xác thực). | P1 |
| D3-039 | L0040 | Open-question | Whether Google Geocoding API is needed (Nhu cầu sử dụng Google Geocoding API). | P1 |
| D3-040 | L0041 | Open-question | Pros and cons of the map (Ưu và nhược điểm của bản đồ). Unclear: of which map solution, or of having a map at all. | P1 [Y][note] |
| D3-041 | L0042 | Context | Group 2 "Core functional data" (Dữ liệu chức năng cốt lõi) is Priority 2. | P2 |
| D3-042 | L0043 | Functional | Schools are evaluated against six criteria (Sáu tiêu chí đánh giá trường học). | P2 [Y table] |
| D3-043 | L0046 | Data | Criterion 1: proactive response protocol (Kịch bản ứng phó chủ động) → table `proactive_response_protocols`. | P2 [Y] |
| D3-044 | L0047 | Data | Criterion 2: facilities (Cơ sở vật chất) → table `facilities`. | P2 [Y] |
| D3-045 | L0048 | Data | Criterion 3: air-quality monitoring (Quan trắc chất lượng không khí) → table `air_quality_monitoring`. | P2 [Y] |
| D3-046 | L0049 | Data | Criterion 4: periodic respiratory health checks (Kiểm tra sức khỏe hô hấp định kỳ) → table `respiratory_health_checks`. | P2 [Y] |
| D3-047 | L0050 | Data | Criterion 5: mask-usage guidance (Hướng dẫn sử dụng khẩu trang) → table `mask_usage_guidance`. | P2 [Y] |
| D3-048 | L0051 | Data | Criterion 6: ear-nose-throat hygiene guidance (Hướng dẫn vệ sinh tai mũi họng) → table `hygiene_guidance`. | P2 [Y] |
| D3-049 | L0045–L0051 | Data | Each criterion record has a status (Trạng thái) ∈ {not_submitted, pending, approved, rejected}. | P2 [Y] |
| D3-050 | L0054 | Functional | Process: the school submits a dossier (nộp hồ sơ), the admin reviews it (duyệt), and it is then published publicly on the map (Công bố công khai trên bản đồ). | P2 |
| D3-051 | L0055 | Data | Status flow: not_submitted → pending → approved/rejected. | P2 |
| D3-052 | L0056 | Constraint | School current-status data (Hiện trạng trường học) is mandatory (bắt buộc). | P2 [mandatory] |
| D3-053 | L0058 | Data | Status field: number of classrooms with air purifiers (Số phòng học có máy lọc không khí). | P2 |
| D3-054 | L0059 | Data | Status field: AQI monitoring method (Phương thức quan trắc AQI) ∈ {on-site, online, none}. | P2 |
| D3-055 | L0060 | Data | Status field: indoor gym/exercise-room facilities (Cơ sở vật chất phòng tập trong nhà). | P2 |
| D3-056 | L0061 | Data | Status field: written AQI policy (Chính sách AQI thành văn bản). | P2 |
| D3-057 | L0062 | Data | Status field: number of students sensitive to air pollution (Số học sinh nhạy cảm). | P2 |
| D3-058 | L0063 | Data | Status field: difficulties and support needs (Khó khăn và nhu cầu hỗ trợ). | P2 |
| D3-059 | L0065 | Functional | Status data is used to compute a completion score (điểm hoàn thiện) of 0–100%. | P2 [Y] |
| D3-060 | L0066 | Functional | Status data is used to classify map marker colours (Phân loại màu sắc marker). | P2 |
| D3-061 | L0067 | Functional | Status data is used to generate personalised recommendations (khuyến nghị cá nhân hóa). | P2 |
| D3-062 | L0068–L0069 | Data | Approval system backed by an `admin_review_queue` structure. | P2 |
| D3-063 | L0070 | Data | admin_review_queue field: `submission_id`. | P2 |
| D3-064 | L0071 | Data | admin_review_queue field: `school_id`. | P2 |
| D3-065 | L0072 | Data | admin_review_queue field: `submission_type` ∈ {criteria 1–6, current status (hiện trạng), success story}. | P2 |
| D3-066 | L0073 | Data | admin_review_queue field: `submitted_at`. | P2 |
| D3-067 | L0074 | Data | admin_review_queue field: `review_status` ∈ {pending, in_review, approved, rejected}. | P2 |
| D3-068 | L0075 | Data | admin_review_queue field: `admin_feedback`. | P2 |
| D3-069 | L0076 | Data | admin_review_queue field: `reviewer_id`. | P2 |
| D3-070 | L0078 | Functional | Admin dashboard for managing submissions (Dashboard quản lý submission). | P2 |
| D3-071 | L0079 | Functional | Admin tools: approve / reject / request additional information (yêu cầu bổ sung). | P2 |
| D3-072 | L0080 | Constraint | Verification (Xác thực) before publication. | P2 |
| D3-073 | L0081 | Context | Group 3 "Additional features" (Tính năng bổ sung) is Priority 3. | P3 |
| D3-074 | L0083–L0084 | Functional | A school that does not yet meet the criteria (chưa đáp ứng tiêu chí) can file a difficulty report (`difficulty_reports`). | P3 |
| D3-075 | L0085 | Data | Six difficulty categories: financial (tài chính), personnel (nhân sự), information (thông tin), time (thời gian), facilities (cơ sở vật chất), permits/licensing (giấy phép). | P3 |
| D3-076 | L0086 | Ops/Process | The management board (Ban quản lý) contacts the school to provide support. | P3 |
| D3-077 | L0087–L0088 | Functional | A school that has met the criteria (status "approved") can offer help to other schools (`help_offers`). | P3 [Y heading] |
| D3-078 | L0089 | Functional | Connection system: School A (needs support) ↔ School B (provides support). | P3 [Y] |
| D3-079 | L0089 | Goal | Purpose of connections: share resources, build mutual trust, help each other. | P3 [Y] |
| D3-080 | L0090 | Functional | Help is offered through a form rather than (necessarily) direct messaging (nhắn tin), to reduce spam. | P3 [Y][note] |
| D3-081 | L0091 | Ops/Process | Periodically collect feedback (Định kỳ lấy ý kiến) from users and schools. | P3 [Y][note] |
| D3-082 | L0091 | Ops/Process | Feedback rounds may be split by district (theo từng quận) rather than done all at once. | P3 [Y][note] |
| D3-083 | L0092 | Functional | Admin can view the connections. Literal text: "between the connections" (giữa các kết nối), which reads as a slip for "between schools". | P3 [Y][note] |
| D3-084 | L0093–L0095 | Functional | Daily recommendation formula: Recommendation = School status + Research-team recommendations + Current AQI. | P3 |
| D3-085 | L0095 | Stakeholder/User | A "research team" (nhóm nghiên cứu) supplies recommendation content. | P3 |
| D3-086 | L0097 | Ops/Process | A cron job runs daily at 6:00 AM. | P3 |
| D3-087 | L0098 | Integration/External API | The daily job collects current AQI and forecast (dự báo). | P3 |
| D3-088 | L0099 | Functional | The daily job generates recommendations for all schools. | P3 |
| D3-089 | L0100 | Functional | Send notifications when AQI exceeds a threshold (vượt ngưỡng). | P3 |
| D3-090 | L0102–L0103 | Functional | Success stories (`success_stories`): schools share their implementation experience. | P3 |
| D3-091 | L0104 | Data | Success stories include illustrative images and videos. | P3 |
| D3-092 | L0105 | Constraint | Admin approves success stories before publication. | P3 |
| D3-093 | L0106 | Functional | Interactions on success stories: like, comment. | P3 |
| D3-094 | L0107 | Context | Group 4 "Content and resources" (Nội dung và tài nguyên) is Priority 4. | P4 |
| D3-095 | L0108–L0109 | Content/Editorial | Homepage has static/CMS content. | P4 |
| D3-096 | L0110 | Content/Editorial | Infographics on air-pollution impacts: 5–10 items. | P4 |
| D3-097 | L0111 | Content/Editorial | Scientific research (Nghiên cứu khoa học): 10–15 papers. | P4 |
| D3-098 | L0112 | Content/Editorial | Policy summaries (Tóm tắt chính sách): 5–7 policies. | P4 |
| D3-099 | L0113 | Content/Editorial | Testimonials (no quantity given). | P4 |
| D3-100 | L0114 | Out-of-scope/Deferred | A CMS (Strapi, Contentful) *may* be used, or content hardcoded in the initial phase (giai đoạn đầu). | P4 [italic aside] |
| D3-101 | L0115–L0116 | Data | Resource centre (Trung tâm tài nguyên) backed by `educational_resources`. | P4 |
| D3-102 | L0117 | Content/Editorial | Educational resources: guidance documents (PDF, video). | P4 |
| D3-103 | L0118 | Content/Editorial | Educational resources: response-protocol templates (Mẫu kịch bản ứng phó). | P4 |
| D3-104 | L0119 | Content/Editorial | Educational resources: checklists. | P4 |
| D3-105 | L0120 | Content/Editorial | Educational resources: case studies. | P4 |
| D3-106 | L0121 | Content/Editorial | Educational resources: FAQs. | P4 |
| D3-107 | L0122–L0123 | Data | `funding_opportunities`: information on funding sources for schools (nguồn tài trợ). | P4 |
| D3-108 | L0124–L0125 | Functional | Analytics and statistics via an Admin Dashboard. | P4 |
| D3-109 | L0126 | Functional | KPI: total registered schools (Tổng số trường đăng ký). | P4 |
| D3-110 | L0127 | Functional | KPI: share of schools with air purifiers / monitoring stations (Tỷ lệ trường có máy lọc/trạm quan trắc). | P4 |
| D3-111 | L0128 | Functional | KPI: number of submissions awaiting review (đang chờ duyệt). | P4 |
| D3-112 | L0129 | Functional | KPI: 7-day average AQI (AQI trung bình 7 ngày). | P4 |
| D3-113 | L0130 | Functional | KPI: top active schools. | P4 |
| D3-114 | L0131 | Functional | KPI: user engagement metrics. | P4 |
| D3-115 | L0132 | Open-question | Loose note "Thêm" ("add" / "more"). Its object is unclear. | — [note, "+" list] |
| D3-116 | L0133 | Integration/External API | Loose note: moitruongthudo.vn "(web api)", possibly an additional AQ data source to add. | — [note] |
| D3-117 | L0134 | Open-question | Loose note "API". Meaning unclear. | — [note] |
| D3-118 | L0135 | Functional | Loose note "help offer bor": a school leaves an email in order to help (trường để lại email để giúp đỡ). | — [note] |

Total: **118 rows**.

---

## 3. Data sources & integrations

| Source | Purpose (as stated) | Frequency | Required params / credentials | Open questions stated / gaps |
|---|---|---|---|---|
| **IQAir** | Primary (API chính) real-time AQ data (L0014) | 10–15 min (L0017, [Y]) | API key required (L0026). Parameters: AQI mandatory; PM2.5, PM10, O3, NO2, SO2, CO, temperature, humidity, timestamp optional (L0019–L0024) | To-do: research the token-key mechanism for each source (L0015). Not specified: plan/tier, rate limits, which stations or cities, AQI standard (US vs VN_AQI). |
| **AQICN** | Backup (API dự phòng) (L0016) | Same 10–15 min (implied; the frequency bullet follows the AQICN bullet, so it could be read as AQICN-specific) | API key/token (L0026) | Same token question (L0015). Failover rule unspecified. |
| **Multiple sources + statistical fusion** | "Should" combine sources using statistics and comparison to get general, objective data (L0018, red "Chú ý") | — | — | Method, weighting, and conflict resolution are all unspecified. This conflicts with the primary/backup model (see §8). |
| **AQ forecast** | Collected by the 06:00 daily job ("AQI hiện tại và dự báo", L0098) | Daily | — | Source unspecified: from an API, or from the in-house prediction of L0027. |
| **moitruongthudo.vn** | Loose note "moitruongthudo.vn (web api)" (L0133), possibly a candidate extra or official Hanoi source | — | — | Unclear: whether it is to be added (preceded by "Thêm", L0132), whether it has a public API, and its terms. |
| **Website Sở GD&ĐT (Hanoi Department of Education and Training)** | Candidate source for the school list (L0038) | One-off or unspecified | — | Listed under "questions to resolve". Crawling is mentioned as an alternative. Collection and verification time is open (L0039). |
| **Crawling** | Alternative way to build the school list (L0038) | — | — | Legality, target sites, and refresh are unspecified. |
| **Google Geocoding API** | Possibly for converting addresses to coordinates (L0040) | — | API key (implied) | Open question: whether it is needed at all. |
| **Map provider** | Display schools and markers (L0011, L0054, L0066) | — | — | Provider not named. To-do: "pros and cons of the map" (L0041). |
| **CMS: Strapi or Contentful** | Homepage static content (L0114) | — | — | Optional ("có thể"). Hardcoding in the initial phase is the alternative. |
| **Notification channel** | Threshold alerts (L0100) | Triggered by the daily job (implied) | — | Channel (email, push, SMS, in-app), recipients, and threshold all unspecified. |
| **Email (help offers)** | "school leaves email to help" (L0135) | — | — | Whether the email is exposed or relayed is unclear. |

---

## 4. Data model

### Named tables/entities (explicit)

| Entity | Ref | Fields / values given | Status set |
|---|---|---|---|
| **User / roles** (no table name given) | L0006–L0009 | role ∈ {student, school, admin} | — |
| **School profile / school list** (no table name given) | L0010–L0011, L0029–L0036 | official name; full address; latitude; longitude; district (quận/huyện); type ∈ {công lập, tư thục, quốc tế}; phone (optional); email | — |
| **AQ readings** (no table name; historical storage) | L0019–L0024, L0027 | AQI (mandatory); PM2.5; PM10; O3; NO2; SO2; CO; temperature; humidity; recorded time | — |
| `proactive_response_protocols` | L0046 | Criterion 1, Kịch bản ứng phó chủ động. Fields not specified. | not_submitted / pending / approved / rejected |
| `facilities` | L0047 | Criterion 2, Cơ sở vật chất. Fields not specified. | same |
| `air_quality_monitoring` | L0048 | Criterion 3, Quan trắc chất lượng không khí. Fields not specified. | same |
| `respiratory_health_checks` | L0049 | Criterion 4, Kiểm tra sức khỏe hô hấp định kỳ. Fields not specified. | same |
| `mask_usage_guidance` | L0050 | Criterion 5, Hướng dẫn sử dụng khẩu trang. Fields not specified. | same |
| `hygiene_guidance` | L0051 | Criterion 6, Hướng dẫn vệ sinh tai mũi họng. Fields not specified. | same |
| **School current status** (Hiện trạng trường học; no table name) | L0056–L0063 | classrooms_with_purifiers (count); AQI monitoring method ∈ {on-site, online, none}; indoor gym facilities; written AQI policy; sensitive-student count; difficulties & support needs | Not specified locally, but "hiện trạng" is a `submission_type` (L0072), so it is presumably reviewed |
| `admin_review_queue` | L0069–L0076 | submission_id; school_id; submission_type ∈ {criterion 1–6, hiện trạng, success story}; submitted_at; review_status; admin_feedback; reviewer_id | pending / in_review / approved / rejected |
| `difficulty_reports` | L0083–L0086 | Trigger: school not meeting criteria. Category ∈ {tài chính, nhân sự, thông tin, thời gian, cơ sở vật chất, giấy phép}. Fields otherwise unspecified. | Not specified |
| `help_offers` | L0087–L0092, L0135 | Offering school must be "approved". Links School A (needs) ↔ School B (provides). Form-based. Email left by the helping school (L0135). | Not specified |
| `success_stories` | L0102–L0106 | Experience text (implied); images; videos; likes; comments | Admin approval before publish (statuses not listed; presumably via review_status) |
| **Homepage content** (static/CMS) | L0109–L0113 | infographics (5–10); research papers (10–15); policy summaries (5–7); testimonials | — |
| `educational_resources` | L0116–L0121 | Kinds: guidance docs (PDF, video); response-protocol templates; checklists; case studies; FAQs | — |
| `funding_opportunities` | L0122–L0123 | Funding-source information for schools (fields unspecified) | — |

### Implied entities (not named; inferred from features — flag as inference)

- **Recommendation** (daily, per school; L0095–L0099), and **research-team recommendation library** (input to the formula, L0095).
- **Notification / alert** + threshold configuration (L0100).
- **AQ forecast** records (L0027, L0098).
- **Connection / match** between schools (L0089, L0092).
- **Feedback survey / response** from users and schools, possibly per district (L0091).
- **Like** and **Comment** on success stories (L0106).
- **Media assets** (images, videos, PDFs) (L0104, L0117).
- **Completion score** and **marker colour** (derived attributes of a school, L0065–L0066).
- **District** reference (L0033, L0091).
- **API source / credentials config** (L0015, L0026).
- Link **user(role=school) ↔ school profile** (implied by "Tài khoản trường học", L0008. The relationship is not specified).

### Status machines

- **Criterion status** (L0045–L0051, L0055): `not_submitted → pending → approved | rejected`. No transition from rejected is given (resubmission is unspecified). No "needs more info" state.
- **Review queue** (L0074): `pending / in_review / approved / rejected`. Transitions not drawn. Adds `in_review`, omits `not_submitted`. The "request additional info" (yêu cầu bổ sung) tool (L0079) has **no corresponding state** in either set.

---

## 5. Computations & automation

| Item | Ref | Specified | Unspecified |
|---|---|---|---|
| **Completion score 0–100%** | L0065 [Y] | Range 0–100%. Listed as a purpose of the current-status data (2.2). | Inputs (status fields only, or also the six criteria?), weights, formula, whether only approved data counts. |
| **Marker colours** | L0066 | Map markers are colour-classified, listed as a purpose of the status data. | Palette, thresholds, and basis. It could be the completion score, criteria approval, or AQI (ambiguous). |
| **Personalised recommendations** | L0067 | Generated from school status data. | Content, rules, delivery. |
| **Formula "Khuyến nghị = Hiện trạng trường + Khuyến nghị nhóm nghiên cứu + Chỉ số AQI hiện tại"** | L0095 | Three inputs: school status, research-team recommendations, current AQI. | Meaning of "+" (rule-based composition, template merge, or ML). How the research-team recommendations are authored and stored. AQI bands. The forecast is collected (L0098) but is not in the formula. |
| **Daily cron 06:00** | L0097–L0099 | Daily at 6:00 AM. Fetch current AQI + forecast. Generate recommendations for *all* schools. | Timezone (presumably ICT/UTC+7, not stated), failure/retry, per-school AQI source (nearest station?). |
| **Threshold alerts** | L0100 | Notify when AQI exceeds a threshold. | Threshold value(s), AQI standard, recipients, channel, frequency (only at 06:00, or on every 10–15 min update?). |
| **AQ ingestion** | L0017 | Every 10–15 min. | Scheduler, dedup, retention period. |
| **Forecasting from history** | L0027 [Y] | Historical data is stored *in order to* make near-term predictions. | Model, horizon ("thời gian gần nhất có thể" = as soon or near as possible), accuracy targets. |
| **Multi-source statistical fusion** | L0018 [R] | "Should" fetch from multiple sources and use statistical and comparison methods for objective data. | Method, sources list, outlier handling. Relation to primary/backup. |
| **Admin KPIs** | L0126–L0131 | List of metrics (see §7). | Definitions and computation windows (except "7 days" for AQI). |

---

## 6. Workflows

1. **Criteria submission & publication** (L0054–L0055, L0069–L0080): school submits criterion dossier (status `not_submitted → pending`) → entry in `admin_review_queue` (submission_type = criterion n) → admin reviews via submission dashboard (`in_review`) → approve / reject / request more info, with `admin_feedback`, `reviewer_id` → verification before publication → if approved, published publicly on the map. The resubmit path after rejection or a "request more info" is not described.
2. **School current-status submission** (L0056–L0067, L0072): mandatory status data → (presumably) review queue with submission_type "hiện trạng" → feeds completion score, marker colour, and personalised recommendations.
3. **Difficulty report → support** (L0083–L0086): school not meeting criteria → files report with one of six categories → management board (Ban quản lý) contacts the school to support.
4. **Help offer & matching** (L0087–L0092, L0135): approved school → offers help via a form (not direct messaging, anti-spam) / leaves an email (L0135) → system connects School A (needs) ↔ School B (provides) → admin can view connections. Who initiates the match (system, admin, or schools) is unclear.
5. **Periodic feedback** (L0091): periodically gather opinions from users and schools, possibly district by district.
6. **Daily recommendations** (L0097–L0100): 06:00 cron → fetch current AQI + forecast → compute recommendations for all schools → send alerts if AQI exceeds threshold.
7. **Success story publication** (L0102–L0106): school submits story with images/video → admin approval (submission_type "success story") → published → users like/comment.
8. **AQ data ingestion** (L0014–L0027): poll IQAir (primary), AQICN (backup), and possibly more sources every 10–15 min → (optionally) fuse statistically → store history → charts + predictions.
9. **School list bootstrapping** (L0028–L0040): source from Sở GD&ĐT website / crawling → geocode (maybe Google) → verify. All of this is still open.
10. **Content management** (L0109–L0123): homepage, resource centre, and funding info via CMS (Strapi/Contentful) or hardcoded initially. Who authors it (admin?) is not stated.

---

## 7. Admin analytics / KPIs listed (4.3, L0125–L0131)

1. Total registered schools (Tổng số trường đăng ký), L0126
2. Share of schools with air purifiers / monitoring stations (Tỷ lệ trường có máy lọc/trạm quan trắc), L0127. This is a single line that may be one combined KPI or two.
3. Number of submissions awaiting review (Số submission đang chờ duyệt), L0128
4. 7-day average AQI (AQI trung bình 7 ngày), L0129. Scope (city-wide, per district, per school) unspecified.
5. Top active schools, L0130. "Active" is undefined.
6. User engagement metrics, L0131. Undefined.

Also 2.3 "Dashboard quản lý submission" (L0078), which is operational rather than analytic. The trailing "+" list (L0132–L0135) is formatted as a separate list and is **most likely not KPIs** (see §1).

---

## 8. Internal inconsistencies, ambiguities, gaps

**Inconsistencies**
1. **Two different status sets.** The criteria use `not_submitted/pending/approved/rejected` (L0046–L0051, L0055). The review queue uses `pending/in_review/approved/rejected` (L0074). `in_review` exists only in the queue and `not_submitted` only in the criteria. Neither has a state for the "request additional info" action (L0079).
2. **Primary/backup vs multi-source fusion.** L0014/L0016 define IQAir as primary and AQICN as backup (failover model). L0018 says data should come from multiple sources combined statistically (fusion model). These are different architectures.
3. **Overlap between the six criteria (2.1) and the current status (2.2).** "AQI monitoring method" (L0059) overlaps criterion 3 `air_quality_monitoring`. "Indoor gym facilities" (L0060) and purifier count (L0058) overlap criterion 2 `facilities`. "Written AQI policy" (L0061) is close to criterion 1 `proactive_response_protocols`. It is unclear which source of truth feeds the score, the markers, and the KPI L0127.
4. **"Difficulties and support needs" appears twice:** as a status field (L0063) and as the `difficulty_reports` feature (L0083–L0085).
5. **School info is split** between 1.1 "Thông tin trường học" (coordinates only, L0010–L0011) and 1.3 (full list, L0029–L0036). Coordinates are stated twice.
6. **Help channel:** "via a form, not necessarily messaging" (L0090) vs "school leaves an email to help" (L0135). These may be compatible (the email is a form field) or may describe a different mechanism.
7. **Formula vs technical steps:** the formula uses current AQI only (L0095), while the job also collects a forecast (L0098) without saying how the forecast is used.
8. **Title/scope:** a "data requirements" document that contains features, ops, and to-dos.

**Ambiguities**
- **School "type" (Loại hình, L0034)** covers ownership only (public/private/international). The school *level* (mầm non / tiểu học / THCS / THPT) is absent. "International" is not strictly an ownership category.
- **"Đáp ứng tiêu chí (approved)" (L0088) / "chưa đáp ứng tiêu chí" (L0084):** all six criteria approved, any one, or per criterion?
- **Role `student`:** no capabilities stated. Only "user" is mentioned in feedback (L0091) and likes/comments are implied. Parents, teachers, the general public, and anonymous visitors are not mentioned. It is unclear whether "user" (L0091) = student.
- **"Ban quản lý" (L0086):** the same as `admin`, or a separate project/management-board actor?
- **"Nhóm nghiên cứu" (L0095):** the student project team or external researchers?
- **"Admin có thể xem các kết nối giữa các kết nối" (L0092):** tautological. Likely means connections between schools.
- **Marker colour basis** (L0066): status/score vs AQI.
- **Update frequency (L0017):** placed after the AQICN bullet. It could be global or AQICN-specific.
- **"Real-time" (L0012)** vs 10–15 min polling.
- **L0019 makes all non-AQI parameters optional**, including the timestamp (L0024), which is logically always needed.
- **Trailing notes (L0132–L0135).** Possible readings:
  - "Thêm" = "add (the following)" as a header to the next three notes; or "more [to come]"; or "add more KPIs".
  - "moitruongthudo.vn (web api)" = add Hanoi's environmental-monitoring portal as an additional or official data source via its web API; or investigate whether it has one.
  - "API" = a dangling reminder (e.g., "API [to research]" or "[list] APIs"). It could also continue the previous line ("web api … API").
  - "help offer bor" = likely "help offer **box**" (or "board"/"form") in which a school leaves an email so others can contact it for help. This is a refinement of `help_offers` (L0087–L0090). "bor" could also be a typo for "for" ("help offer for: trường…"). Unresolved.
- **Highlight semantics** (yellow/red) are unexplained (see §1).

**Gaps (nothing stated)**
- Field definitions for all six criterion tables and their evidence or attachments.
- Authentication, registration, school-account verification, and how a `school` user is linked to a school record.
- Privacy and consent for health-related data (sensitive-student counts L0062, respiratory health checks L0049) and for children's data. Comment moderation (L0106).
- Non-functional: performance, availability, security, hosting, language (Vietnamese/English?), accessibility, mobile, data retention.
- AQI standard and scale (US EPA AQI vs Vietnam VN_AQI), category breakpoints and colours, threshold values.
- Notification channel, recipients, and opt-in.
- Matching algorithm, help-offer lifecycle, and difficulty-report lifecycle/status.
- Feedback-survey content and frequency ("định kỳ" is undefined).
- Who authors CMS content, resources, and funding info. Update cadence.
- The relation between the map and AQ data (is AQ shown on the map? only schools are stated).
- Per-school AQ value derivation (nearest station, interpolation).
- No dates, milestones, owners, or version.

---

## 9. Claims to verify externally (list only)

1. IQAir API: availability of a free/community key, rate limits and call quotas compatible with 10–15 min polling for many Hanoi locations, forecast availability by tier, and terms on redistribution and display.
2. AQICN (WAQI) API: token issuance process, rate limits, terms of use (attribution, redistribution, commercial use), and station coverage in Hanoi.
3. moitruongthudo.vn: what organisation operates it, whether a public "web API" exists, and its terms of use and data format (VN_AQI?).
4. Which AQI standard each source uses (US AQI vs VN_AQI per Vietnamese regulation) and whether they are comparable for "statistical fusion".
5. Whether the Hanoi Department of Education and Training (Sở GD&ĐT Hà Nội) website publishes a usable school list with addresses, and whether crawling it is permitted.
6. Validity of "Quận/huyện" (district) as an address field given Vietnam's 2025 administrative reorganisation (removal of the district level; new ward/commune units in Hanoi).
7. Google Geocoding API pricing, terms (e.g., restrictions on storing results or using them with non-Google maps), and accuracy for Vietnamese addresses.
8. Strapi vs Contentful licensing and cost for this use.
9. Suitability of the six criteria (response protocols, facilities, monitoring, respiratory checks, mask guidance, ENT hygiene) against health or education authority guidance.
10. Legal requirements for processing children's and health data in Vietnam (e.g., personal data protection decree/law).

---

## 10. Glossary

| Term (VI / code) | English |
|---|---|
| Yêu cầu dữ liệu | Data requirements |
| Nhóm / Priority | Group / priority tier (1 highest … 4) |
| Phân quyền | Permissions / role assignment |
| student / Học sinh thường | Ordinary student user |
| school / Tài khoản trường học | School account |
| admin / Quản trị viên | Administrator |
| Hồ sơ trường học | School profile; also "nộp hồ sơ" = submit a dossier |
| API chính / API dự phòng | Primary API / backup API |
| Tần suất cập nhật | Update frequency |
| Chú ý | Attention / note |
| Thông số | Parameters |
| Chỉ số AQI | Air Quality Index value |
| Nồng độ | Concentration |
| Thời gian ghi nhận | Recorded time / timestamp |
| Dữ liệu lịch sử | Historical data |
| Dự đoán / Dự báo | Prediction / forecast |
| Tên chính thức | Official name |
| Quận/huyện | Urban district / rural district |
| Loại hình: công lập / tư thục / quốc tế | School type: public / private / international |
| Sở GD&ĐT | (Hanoi) Department of Education and Training |
| Tiêu chí | Criterion |
| Kịch bản ứng phó chủ động | Proactive response protocol/scenario (`proactive_response_protocols`) |
| Cơ sở vật chất | Facilities/infrastructure (`facilities`) |
| Quan trắc chất lượng không khí | Air-quality monitoring (`air_quality_monitoring`) |
| Kiểm tra sức khỏe hô hấp định kỳ | Periodic respiratory health checks (`respiratory_health_checks`) |
| Hướng dẫn sử dụng khẩu trang | Mask-usage guidance (`mask_usage_guidance`) |
| Hướng dẫn vệ sinh tai mũi họng | Ear-nose-throat hygiene guidance (`hygiene_guidance`) |
| Trạng thái | Status |
| Hiện trạng trường học | School current status / baseline situation |
| Máy lọc không khí | Air purifier |
| on-site / online / none | Monitoring method: own sensor at school / online data / none |
| Phòng tập trong nhà | Indoor gym / exercise room |
| Chính sách AQI thành văn bản | Written AQI policy |
| Học sinh nhạy cảm | Students sensitive (to air pollution) |
| Điểm hoàn thiện (completion score) | Completion score, 0–100% |
| Khuyến nghị (cá nhân hóa / hàng ngày) | Recommendation (personalised / daily) |
| Duyệt / phê duyệt / yêu cầu bổ sung | Review / approve / request additional information |
| Xác thực | Verification/validation |
| Công bố công khai | Publish publicly |
| Báo cáo khó khăn (`difficulty_reports`) | Difficulty report |
| tài chính / nhân sự / thông tin / thời gian / cơ sở vật chất / giấy phép | financial / personnel / information / time / facilities / permits |
| Ban quản lý | Management board |
| Đề nghị hỗ trợ (`help_offers`) | Offer of help |
| Hệ thống kết nối | Connection/matching system |
| Lấy ý kiến | Collect feedback/opinions |
| Nhóm nghiên cứu | Research team |
| Vượt ngưỡng | Exceeds threshold |
| Câu chuyện thành công (`success_stories`) | Success stories |
| Trung tâm tài nguyên (`educational_resources`) | Resource centre |
| Mẫu kịch bản ứng phó | Response-protocol template |
| Nguồn tài trợ (`funding_opportunities`) | Funding sources/opportunities |
| Tổng số trường đăng ký | Total registered schools |
| Trạm quan trắc | Monitoring station |
| Đang chờ duyệt | Pending review |
| moitruongthudo.vn | Hanoi environmental-monitoring web portal (named only; nature to verify) |
| Thêm | "Add" / "more" (loose note) |
