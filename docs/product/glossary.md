# Glossary — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 3.0 | Product owner | 2026-11-27 |

**Changes in 3.0** (`DEC-181`): *demonstrator mode* added; *demonstrator*, *sample data*, *test account*, *participating school* and *daily recommendation* refer to demonstrator mode where they describe switchable behaviour.

**Changes in 2.0** (`DEC-157`, `DEC-166`): *submission* no longer includes the school situation; *account* states the test-account exception; *alert* also appears in the notification list; *group update*, *guidance text*, *contact message* and *flag* added.

**Changes in 1.9** (`DEC-139`, `DEC-153`): *school situation* and *difficulty report* name the staff roles that see them; *test account* created by administrators.

**Changes in 1.8** (`DEC-134`): *test account*, *partner reviewer*, *demonstration session* and *Staff area* added; *school representative*, *operator*, *administrator*, *participating school*, *school situation*, *response scenario*, *review*, *review state*, *verified*, *difficulty report*, *monitoring station*, *article*, *success story*, *community standards*, *personal dashboard*, *linked school* and *alert* updated.

**Changes in 1.7** (`DEC-133`): *sample data* excepts live-demonstration data; *sensitive personal data* includes location data.

**Changes in 1.6** (`DEC-117`): *demonstrator*, *editor*, *moderator*, *operator*, *administrator*, *solution provider* and *provider content* updated.

**Changes in 1.5:** *alert* defined (`DEC-080`, `DEC-099`); *notification* added (`DEC-090`, `DEC-091`).

**Changes in 1.4:** *help request* and *help offer* defined (`DEC-083`–`DEC-088`).

**Changes in 1.3:** *opinion* options fixed; "Verify" renamed "I have seen this too" (`DEC-070`).

**Changes in 1.2:** *review state* list fixed (`DEC-029`); *completion score* is public and computed from verified solution groups (`DEC-033`); *difficulty report* refined (`DEC-031`).

**Changes in 1.1:** *participating school* refined (`DEC-023`); *school
situation* items fixed (`DEC-024`); *sample data* no longer covers schools in
the demonstrator (`DEC-025`).

One agreed meaning per term. Every product document, the interface and the
code use these terms exactly as defined here. Terms marked *to be specified*
are named here but detailed in the requirements register.

Conventions: [`README.md`](README.md). Decisions: [`decision-log.md`](decision-log.md).
Source references (`D1:L0127`…): [`sources/`](sources/README.md).

**Why this matters.** The source documents use one word for several things.
"Status" alone means three different things (see *school situation*, *group
status*, *review state*). "Student" names both a pupil and an account for
everyone. This glossary separates them.

---

## 1. Product

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **AirConnect Hanoi** | The product: a web platform connecting Hanoi schools to reduce the impact of air pollution on children's health. | Hanoi Airconnect (provisional) | `DEC-014` |
| **Module** | One functional part of the product, numbered M1–M7 (see *public home*, *school map*, *handbook*, *feedback board*, *school submission and review*, *personal dashboard*, *school-to-school help*). Replaces the page numbers of the sources. | Trang 0–4 | `DEC-004`; Vision & Scope §4.1 |
| **Demonstrator** | The first release: all modules working with real schools (public information only), sample content and test accounts, for review by the partner. Built as the base of the real product (SC-6); its demonstrator-only mechanisms form *demonstrator mode*. | — | `DEC-002`, `DEC-025`, `DEC-170` |
| **Demonstrator mode** | The configuration switch that groups the demonstrator-only mechanisms — labelled test accounts, demonstration sessions, Sample labels, the demonstrator band, forms limited to test accounts and allow-listed addresses, the email allow-list, no indexing — and that is switched off when the platform opens to real users. | — | FR-ACC-038, `DEC-171`, SC-6 |
| **Pilot** | A possible later release with volunteer schools and real users. Requires a new decision. | Giai đoạn thí điểm | `D1:L0292–L0294`; `DEC-002` |
| **Sample data** | Fictitious data used in demonstrator mode (e.g. articles, recommendations, figures). Always visibly labelled as sample. Never attached to a real school, except the data of a live-demonstration session, which is deleted at its end. | — | `DEC-002`, `DEC-025`, `DEC-106`, `DEC-133` |
| **Demonstration session** (live demonstration) | A period opened by an administrator in which test accounts act on chosen real schools; everything created is tagged and shown only to test accounts and staff, and deleted by "End and delete" except the session log. | — | `DEC-106`, `DEC-107`, `DEC-115` |

## 2. People, accounts and roles

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Visitor** | Anyone using the platform without signing in. Can use the public home, school map, handbook and submit feedback. | Khách không đăng nhập | `D1:L0036`; `DEC-013` |
| **Account** | A personal sign-in for one person aged 16 or older. One account per person; exception: team members also hold labelled *test accounts*, each with its own email address. | Tài khoản | `DEC-010`, `DEC-013`, `DEC-166` |
| **General user** | A person with an account and no other role: pupils aged 16+, parents, teachers, school staff. Default role of every account. | Tài khoản Student | `D1:L0127`; `DEC-010` |
| **Role** | A set of permissions granted to an account by an administrator, on top of *general user*. | — | `DEC-010` |
| **Test account** | A labelled account, created by an administrator, held by the team or given to partner reviewers to use the demonstrator; in demonstrator mode the forms accept only test accounts or an allow-listed email address. | — | `DEC-002`, `DEC-118`, `DEC-134`, `DEC-153` |
| **Partner reviewer** | A person from a partner who explores the demonstrator with a non-staff test account; representative and staff roles are shown to them in guided demonstrations. | — | `DEC-108` |
| **School representative** | Role granted to a person for one specific school. Reports that school's progress and difficulties, sends and answers help requests and writes help offers. A school can have several representatives over time. | Người phụ trách vấn đề ô nhiễm không khí của trường; tài khoản School | `D1:L0128`; `DEC-010` |
| **Staff** | Collective name for people with a staff role (*editor*, *moderator*, *operator*, *administrator*). | Ban Quản lý website (BQL), Ban Điều hành, admin | `D1:L0186–L0197`; `DEC-010` |
| **Staff area** | The one area where staff work, with a section and a *work queue* (items oldest first, with counts and filters) for each staff role the person holds. | — | `DEC-102`, `DEC-103` |
| **Editor** | Staff role responsible for handbook content (writing, reviewing representatives' articles, publishing) and for guidance texts (response scenarios, daily-recommendation texts, health advice). | Ban Biên tập | `D1:L0190–L0191`; `DEC-066`, `DEC-113` |
| **Moderator** | Staff role that reviews submissions, school-record and school-situation changes, success stories and help offers before publication, moderates public feedback and handles flags; may feature reports. | Nhóm quản trị duyệt nội dung và kiểm duyệt cập nhật | `D1:L0194–L0195`; `DEC-054`, `DEC-061`, `DEC-088` |
| **Operator** | Staff role that triages and follows up feedback reports, contacts authorities and schools, follows up difficulty reports and help escalations, and connects users who chose *Need* and *Support*; may feature reports; reads the analytics page. | Ban Điều hành | `D1:L0119`, `D1:L0192–L0193`; `DEC-054`, `DEC-072`, `DEC-086` |
| **Administrator** | Staff role that manages accounts, roles, representative invitations, schools, solution groups and reference lists, handles contact-form messages, runs demonstration sessions, removes the expert-review label, edits the about block, reads the audit log and the status page, and exports analytics as CSV. | Admin | `DEC-007`, `DEC-010`, `DEC-106`, `DEC-110`, `DEC-111` |
| **Research team** | The people who author the *research-team recommendations*. Who they are is *to be specified*. | Nhóm nghiên cứu | `D2:L0064`, `D3:L0095` |
| **Pupil** | A child or young person studying at a school. Not an account type. Pupils under 16 use the platform as visitors. | Học sinh | `DEC-013` |
| **Solution provider** | A company supplying air-quality solutions (purifiers, monitoring). May later author labelled, moderated *provider content* (deferred). | Nhà cung cấp giải pháp | `D1:L0095`; `DEC-064` |
| **Partner** | An organisation the platform works with under an agreement (targeted: UNDP Vietnam). | Đối tác | `DEC-003` |

## 3. Schools

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **School** | A primary, lower-secondary or upper-secondary school in Hanoi. | Trường học | `DEC-005` |
| **School level** | Primary (tiểu học), lower-secondary (THCS) or upper-secondary (THPT). | Cấp học | `DEC-005` |
| **Ownership type** | Public (công lập), private (tư thục) or international (quốc tế). Separate from *school level*. | Loại hình | `D3:L0034`; `DEC-005` |
| **Participating school** | A school for which a school representative has accepted an invitation. It stays participating while it temporarily has no representative; within a demonstration session, a school with a test representative counts as participating. Only participating schools appear on the school map (exception in demonstrator mode: `DEC-025`, FR-SCH-024). | — | `DEC-006`, `DEC-023`, `DEC-134` |
| **Official school list** | The list of schools registered with the Hanoi Department of Education and Training (Sở GD&ĐT), imported when a partner provides it. | Các trường đăng ký với Sở GD&ĐT | `D1:L0076`; `DEC-006` |
| **Ward / commune** | Lowest administrative unit (phường / xã); Hanoi has 126 since 2025-07-01. Used for locations instead of districts. | Phường / xã | `CON-003` |
| **School situation** | Baseline facts about a school's conditions, in six items: classrooms with an air purifier, monitoring method, indoor exercise facilities, written air-quality policy, aggregate number of sensitive pupils, difficulties and support needs. Reviewed; visible only to moderators, operators and the school's own representatives; never public. | Hiện trạng trường | `D2:L0020`, `D2:L0023`, `D3:L0056–L0063`; `DEC-011`, `DEC-024` |

## 4. Solution groups and progress

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Solution group** | One of the measures schools report on, editable by administrators. Initial list: (1) pollution-level response scenario, (2) adapted facilities, (3) air-quality monitoring, (4) periodic respiratory check-ups, (5) mask-use guidance, (6) ENT-hygiene guidance. | Nhóm giải pháp; tiêu chí | `D1:L0068–L0074`; `DEC-007` |
| **Response scenario** | A school's written plan of actions for each pollution level (solution group 1). The *general response scenario* is the editor-written guidance for each level shown on the dashboard (FR-DASH-008). | Kịch bản ứng phó (theo mức độ ô nhiễm) | `D2:L0027–L0031`; `CON-008` |
| **Group status** | The public, factual state of one solution group at one school: **implemented (verified)**, **not yet implemented**, or **not reported**. Never a grade. | Đã / Chưa | `D2:L0024–L0026`, `D1:L0083–L0084`; `DEC-008` |
| **Submission** | A school representative's update of one or more solution groups, sent for review; each group it covers is a *group update*. The school situation is not part of a submission: it is changed through a separate, reviewed school-situation change. | Cập nhật tiến độ; submission | `D1:L0148–L0153`, `D3:L0070–L0075`; `DEC-157` |
| **Group update** | The part of a submission about one solution group: the stated status (*implemented* or *not yet implemented*), an optional note, attachments and, for a group not yet implemented, an optional difficulty report. At most one per group in a submission; reviewed separately, with its own review state. | — | `DEC-028`, `DEC-157`, `DEC-158` |
| **Review** | The check of an item before it is published: by a moderator for submissions, school-record and school-situation changes, success stories and help offers; by an editor for representatives' articles. | Phê duyệt; xét duyệt | `D1:L0080`, `D3:L0068–L0080` |
| **Review state** | The workflow state of an item under review (in a submission, of each solution group): **pending**, **approved**, **changes requested** or **rejected**. | review_status | `D3:L0055`, `D3:L0074`, `D3:L0079`; `DEC-029` |
| **Verified** | Approved in review. Only verified school information is public; published feedback reports are labelled "Unverified report" until their facts are checked (FR-FBK-009). | Đã được phê duyệt | `D1:L0031`, `D1:L0080` |
| **Completion score** | The share of a school's current solution groups whose group status is *implemented (verified)*, as a percentage. Public. Not a grade or a ranking. | Điểm hoàn thiện | `D3:L0065`; `DEC-033` |
| **Difficulty report** | Part of a submission: for a solution group not yet implemented, the school indicates why, choosing one or more categories (initially finance, staffing, information, time, facilities, permits; managed by administrators, `DEC-112`) and adding an optional description. Visible only to operators, moderators and the school's own representatives; never public. Distinct from a *feedback report*. | Báo cáo khó khăn | `D1:L0161–L0172`, `D3:L0082–L0085`; `DEC-031` |

## 5. Air quality

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **AQI** | Air Quality Index, generic term. Always shown together with which index it is (*VN_AQI* or *US AQI*). | Chỉ số chất lượng không khí | `DEC-009` |
| **VN_AQI** | Vietnam's official air-quality index (Decision 1459/QĐ-TCMT). The reference index of the platform. | VN_AQI | `CON-002`; `DEC-009` |
| **US AQI** | The US EPA index used by IQAir and AQICN. Only shown when it comes from an *interim source*, and labelled as such. | — | `DEC-009` |
| **Pollution level** | A VN_AQI category (e.g. Good, Moderate, Poor, Bad, Very bad, Hazardous), each with a colour. Exact bands *to be specified* from Decision 1459. | Mức độ ô nhiễm | `D1:L0044–L0047`; `CON-002` |
| **Monitoring station** | A place where air quality is measured. *Reference station*: official, standard-grade; *sensor*: lower-cost device; *community station*: run by a community network. | Trạm quan trắc | `A6` Items 3, 5; `DEC-048` |
| **Nearest station** | The monitoring station closest to a school, shown with its distance. Air quality is never presented as measured at the school itself. | — | `DEC-009` |
| **Official source** | Air-quality data published by the Hanoi Department of Agriculture and Environment (moitruongthudo.vn) in VN_AQI. | — | `DEC-009` |
| **Interim source** | A non-official source (e.g. AQICN) used until a data agreement exists, always labelled with its name and index. | — | `DEC-009` |

## 6. Handbook

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Handbook** | The structured knowledge base of guidance articles (module M3). | Sổ tay hướng dẫn; sổ tay kiến thức | `D1:L0092–L0098` |
| **Article** | One piece of handbook content, written by an editor or a school representative; editors may also publish material from providers, experts or the research team, credited. | Bài viết | `D1:L0093–L0096`; `DEC-060` |
| **Provider content** | Articles written by solution providers: kept in a separate section, moderated by editors, and shown with a warning. *Deferred* — not in the first release. | Nội dung do nhà cung cấp viết | `D1:L0095`; `DEC-064` |
| **Success story** | A school's account of implementing a solution group, published after a moderator's review. Shown on the school page and listed in the handbook; no comments or star ratings (FR-HBK-021). | Câu chuyện thành công | `D1:L0177–L0183`, `D3:L0101–L0106`; `DEC-061` |
| **Infographic** | A visual, simplified explanation of how air pollution affects children, on the public home. | Infographic | `D1:L0050–L0055` |

## 7. Feedback board

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Feedback report** | A report submitted by anyone on the feedback board (M4) about a pollution cause around a school or a difficulty. Distinct from a *difficulty report*. | Phản hồi; phản ánh | `D1:L0099–L0101`, `D1:L0173–L0175` |
| **Community standards** | The rules a feedback report must respect to be published: no personal data, no insults, no naming of individuals, no advertising, on topic, not a duplicate. | Tiêu chuẩn cộng đồng | `D1:L0101`; `DEC-069` |
| **Opinion** | The functional reaction a signed-in user can give to a published feedback report, one per report: **Support** (can help), **Need** (has the same need), **Innovate** (finds the idea interesting), **I have seen this too**. Counts are public. | Opinion | `D1:L0107–L0111`; `DEC-070`, `DEC-071` |
| **Flag** | A signed-in user's signal to moderators that a published feedback report may break the community standards. One per user and report; the flagger is not shown to moderators; a report's open flags get one moderation decision (keep or unpublish, with a reason). | — | `DEC-145`, `DEC-163` |
| **Contact message** | A private message sent through the contact form, separate from the feedback board, with a type: website problem, school wishing to take part, general question, request about my account or data, other. Handled in the administrators' queue (*new*, *answered*, *closed*); requests about one's own data stay with administrators. | — | `DEC-068`, `DEC-111`, `DEC-144`, `DEC-163` |
| **Progress summary** | The public note on a feedback report showing what the operators have done and plan to do. | Tóm tắt tiến độ | `D1:L0121`, `D1:L0124` |

## 8. Personal dashboard and help

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Personal dashboard** | The page every signed-in user lands on after signing in (module M6); it shows the linked school's information when the user has one. | Dashboard cá nhân | `D1:L0134–L0137` |
| **Linked school** | The school a general user chooses to follow. Not shown to other users or to schools; visible to administrators (FR-ADM-022). | Trường liên kết | `D1:L0135`; `DEC-011` |
| **Daily recommendation** | Advice for the day, combining the school situation, research-team recommendations and the current pollution level. Sample content in demonstrator mode. | Khuyến nghị hằng ngày | `D3:L0093–L0100`; `DEC-004` |
| **Guidance text** | Editor-written text shown with air-quality information: the health advice for each VN_AQI level, the general response scenario for each pollution level and the daily-recommendation texts. Previous versions are kept; labelled "Draft — not yet reviewed by experts" until an administrator records the expert review. Daily-recommendation texts have fixed keys set by the coded rules; editors change only their wording. | — | `DEC-113`, `DEC-157`, `DEC-162`, `DEC-167` |
| **Research-team recommendations** | Reference advice per pollution level and school situation, authored by the research team. Not yet written. | Khuyến nghị từ nhóm nghiên cứu | `D2:L0064` |
| **Alert** | A notification to a user with a linked school when the nearest station reaches the fourth level (≥ 151) or the sixth level (≥ 301) of its index: an item in the notification list, a banner on the dashboard, at any hour while the level lasts, and, only if the user opted in, an email (at most one per threshold per day, sent only 06:00–18:00 Hanoi time). | Cảnh báo; thông báo | `D3:L0100`; `DEC-080`, `DEC-099`, `DEC-134`, `DEC-157` |
| **Notification** | A message to an account about an event that concerns it. Every notification appears in the dashboard notification list, with read/unread state; it is also emailed when the person has something to do or to read. Channels: the list and email only. | Thông báo (theo tài khoản) | `D2:L0296`; `DEC-082`, `DEC-090`, `DEC-091` |
| **Help request** | A request from a school representative, on behalf of their school, to another school about one of its *implemented (verified)* solution groups. The other school accepts or refuses; on acceptance both representatives receive each other's email. | Yêu cầu hỗ trợ; yêu cầu hiển thị email | `D1:L0089–L0090`, `D1:L0133`; `DEC-084`, `DEC-085`, `DEC-087` |
| **Help offer** | A short, moderated statement by a school representative, on one of the school's *implemented (verified)* solution groups, of the help the school can give; shown on the school page. | Đề nghị hỗ trợ (help_offers) | `D2:L0026`, `D3:L0087–L0090`; `DEC-083`, `DEC-088` |

## 9. Personal data

| Term | Definition | Vietnamese source term | Refs |
|---|---|---|---|
| **Personal data** | Any information about an identifiable person. Kept to the minimum needed to use the platform. | Dữ liệu cá nhân | `CON-001`; `DEC-011` |
| **Sensitive personal data** | Personal data the law treats as sensitive, including health and location data. Not collected about individuals; location metadata is removed from uploaded images. | Dữ liệu cá nhân nhạy cảm | `CON-001`; `DEC-011`, `DEC-133` |
| **Aggregate figure** | An anonymous count reported by a school about its pupils (e.g. number of pollution-sensitive pupils). Never linked to a person. | — | `D3:L0062`; `DEC-011` |

---

## Do not use

Terms from the sources replaced by the terms above.

| Do not use | Use instead | Why |
|---|---|---|
| Student (account) / tài khoản Student | **General user** | The "Student" account was meant for everyone (`D1:L0127`); "pupil" means a child at school. |
| School account | **School representative** (role) | One account per person; the school is not an account (`DEC-010`). |
| Admin (for every staff member) / BQL | **Staff**, or the precise role (*editor*, *moderator*, *operator*, *administrator*) | Several boards with different duties (`DEC-010`). |
| Criterion / tiêu chí | **Solution group** | Same thing; one term. |
| Status (alone) / hiện trạng | **School situation**, **group status** or **review state** | Three different meanings. |
| bad / moyen / good / excellent | **Group status** values | Public grading rejected (`DEC-008`). |
| District / quận / huyện | **Ward / commune** | Districts abolished on 2025-07-01 (`CON-003`). |
| Trang 0 / 1 / 2 / 3 / 4 | Module names (M1–M7) | Page numbers conflict between sources. |
| Real-time air quality | **Hourly**, with source and time | Refresh target is hourly (`DEC-009`). |
| Air quality "at the school" | **Nearest station** | Not measured at schools (`DEC-009`). |
| Official portal | **AirConnect Hanoi** (independent platform) | No mandate (`DEC-003`). |
| Facility / facility manager | **School** / **school representative** | Cross-sector scope deferred (`DEC-001`). |
