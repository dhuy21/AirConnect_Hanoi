# A1 — Requirements extraction: D1 "Air pollution for schools in Hanoi (website proposal).docx" (believed latest)

Source: `scratchpad/src/D1_proposal_latest.txt`, lines L0001–L0334 (all read in full). Every statement below cites line IDs from that file. Nothing is added from other documents. Inferences are labelled "(inference)".

---

## 1. Document profile

| Field | Value | Ref |
|---|---|---|
| Document type | Project proposal (ĐỀ XUẤT DỰ ÁN) | L0001 |
| Title | "Digital platform connecting the school community (Nền tảng số kết nối cộng đồng trường học) to jointly reduce the impact of air pollution on children's health in Hanoi" | L0002–L0003 |
| Product name | "Hanoi Airconnect", explicitly a working name (tạm gọi là = "provisionally called"). Spelled "Hanoi Airconnect" throughout, never "AirConnect Hanoi". | L0009, L0184, L0334 |
| Proposer / author | Interdisciplinary student team (Nhóm sinh viên liên ngành) whose members took part in UN Volunteers (UNV) work on air pollution in Hanoi | L0004 |
| Target partner / audience | UNDP Vietnam (UNDP Việt Nam). The document is a pitch asking UNDP to back the project. Its later sections argue for the student team's limits and UNDP's role. | L0005, L0236, L0273–L0308, L0333–L0334 |
| Pilot scope | Hanoi city | L0006 |
| Beneficiaries | Children, pupils, schools, parents, the urban education community | L0007 |
| Origin | Follows on from UNDP Vietnam's air-pollution research in Hanoi, carried out with UNV volunteers in July 2025 | L0009 |
| Language | Vietnamese. Some English UI labels appear (Home page, Dashboard, New Submission, Opinion, Support/Need/Innovate/Verify, school/admin/student), plus the French "moyen" | L0026–L0027, L0078, L0107–L0111, L0149 |
| Version clues | (a) Metadata line: created 2026-04-16T19:26:34Z, modified 2026-04-16T22:13:52Z, revision "1", generator LibreOffice 24.2.7.2 (Linux). The unlabelled numbers 25 / 11844 / 41840 / 53256 / 333 are probably page/word/character/paragraph counts (inference). (b) An "Objective 0" (L0019) is placed before "Một là" ("One is"), and a "Trang 0" (Page 0, L0026) appears in the overview while the detailed sections still call Home "Trang 1" (Page 1). This looks like the overview and objectives were updated later than the body (inference). (c) L0041 says items "are not yet published on the website", which implies a website/prototype already exists (inference). (d) The school dashboard "list of linked students" (L0029) and the admin page (L0030) appear only in the overview, which also suggests a later addition (inference). | METADATA line, L0019, L0026, L0037, L0041 |

### Structural outline

| Section (as headed in source) | Lines | Nature |
|---|---|---|
| Cover block (title, proposer, partner, scope, beneficiaries) | L0001–L0007 | Context |
| # BỐI CẢNH VÀ VẤN ĐỀ ĐẶT RA (Context & problem) | L0008–L0013 | Context/Problem |
| # MỤC TIÊU DỰ ÁN (Objectives): overall objective; specific objectives 0–4 | L0014–L0023 | Goals |
| # THIẾT KẾ NỀN TẢNG (TỔNG QUAN) (Platform design overview): Pages 0–4, accounts, notifications, role dashboards | L0024–L0033 | Functional overview |
| HƯỚNG DẪN SỬ DỤNG WEBSITE (User guide, unformatted heading), for guests / Student accounts | L0034–L0036 | Functional |
| # TRANG 1 – TRANG CHỦ (HOME): AQI today, infographic, Key news (Điểm tin chính) | L0037–L0062 | Functional/Content |
| # TRANG 2 – CỘNG ĐỒNG CÁC TRƯỜNG CHUNG TAY (school community map): solution groups, map, filter, contact | L0063–L0091 | Functional |
| # TRANG 3 – SỔ TAY HƯỚNG DẪN (Handbook) | L0092–L0098 | Content/Functional |
| # TRANG 4 – GHI NHẬN PHẢN HỒI… (Feedback) | L0099–L0124 | Functional/Ops |
| HƯỚNG DẪN SỬ DỤNG WEBSITE VỚI TÀI KHOẢN (User guide with accounts, unformatted heading): account model | L0125–L0130 | Roles |
| # PHẦN 1 – Student account | L0131–L0139 | Roles/Functional |
| # PHẦN 2 – School account: status tracking, New Submission, difficulties, sharing | L0140–L0183 | Roles/Functional/Ops |
| # PHÂN TÍCH NGUỒN LỰC… (Resources): HR, finance, information, expertise, network, legal entity | L0184–L0234 | Context + Ops commitments |
| # PHÂN TÍCH NHỮNG GIỚI HẠN… (Student team's limitations) | L0235–L0271 | Constraints |
| # VAI TRÒ KHÔNG THỂ THAY THẾ CỦA UNDP (UNDP's role) | L0272–L0308 | Stakeholder/Context |
| # TÍNH CẤP THIẾT (Urgency) | L0309–L0328 | Context |
| # KẾT LUẬN (Conclusion) | L0329–L0334 | Context/Goal |

Extraction artefacts: an empty heading at L0018 (`## `); objective 0 is formatted as a heading (L0019); sentences are split across lines at L0096/L0097, L0113/L0114 and L0301/L0302.

---

## 2. Statement catalog

| ID | Ref | Type | Statement | Priority/status signal |
|---|---|---|---|---|
| D1-001 | L0001–L0003 | Context | The document is a project proposal for a digital platform that connects the school community to reduce the impact of air pollution on children's health in Hanoi. | |
| D1-002 | L0004 | Stakeholder/User | The proposer is an interdisciplinary student team whose members took part in UN Volunteers work on Hanoi air pollution. | |
| D1-003 | L0005 | Stakeholder/User | The intended partner is UNDP Vietnam. | |
| D1-004 | L0006 | Constraint | The pilot scope is Hanoi city. | pilot |
| D1-005 | L0007 | Stakeholder/User | Beneficiaries are children, pupils, schools, parents and the urban education community. | |
| D1-006 | L0009 | Context | The platform is provisionally named "Hanoi Airconnect". It follows on from UNDP Vietnam's Hanoi air-pollution research, carried out with UNV volunteers in July 2025, which motivated the project. | provisional name |
| D1-007 | L0010 | Problem | Air pollution is one of the most serious environmental and health risks in Vietnam's large cities, especially Hanoi. | |
| D1-008 | L0010 | Problem | Children are the most affected group: their respiratory systems are immature, they spend a lot of time outdoors, and they depend heavily on the school environment. | |
| D1-009 | L0011 | Context | Many Hanoi schools already take measures: response scenarios by pollution level, air purifiers, air-quality monitoring, periodic respiratory checks, guidance on masks, and ear-nose-throat (ENT) hygiene. | |
| D1-010 | L0011 | Problem | These efforts are fragmented and unlinked. There is no common platform to aggregate, standardise and spread them. | |
| D1-011 | L0012 | Problem | Such solutions appear mainly in international or private (dân lập) schools with medium-to-high fees. Public schools have almost no systematic strategy beyond ad-hoc announcements and short-term measures. | |
| D1-012 | L0012 | Problem | Schools struggle to access information that is reliable, easy to understand and turnable into daily action. | |
| D1-013 | L0012 | Problem | Schools face barriers in finance, staffing, information, facilities and administrative procedures. | |
| D1-014 | L0013 | Goal | Bridge schools that already have clean-air solutions with schools that lack reliable information. | |
| D1-015 | L0013 | Goal | Provide a direct support channel for information and administrative procedures, and connect schools with available financial, staffing and facility resources when needed. | |
| D1-016 | L0013 | Goal | Schools with solutions gain reputation and inspirational value. Schools without solutions gain a reliable, understandable information source, a topic-specific network, and a practical "call for help" gateway. | |
| D1-017 | L0016 | Goal | Overall objective: build a digital platform that connects and supports Hanoi schools in reducing air-pollution impact on children's (especially pupils') health. The means are information transparency, sharing good practices, and data-based adaptation recommendations. | |
| D1-018 | L0019 | Goal | Objective 0: deploy a platform that centralises and processes real-time air-pollution data for Hanoi. | |
| D1-019 | L0020 | Goal | Objective 1: popularise official information on Hanoi air pollution, so that air quality is followed as seriously as the weather. Audience: youth, children and related adults. | |
| D1-020 | L0021 | Goal | Objective 2: share Hanoi schools' good practices, presented as a map, to strengthen connection and information-sharing between schools. | |
| D1-021 | L0022 | Goal | Objective 3: present a handbook on setting up "air-quality barriers" (hàng rào chất lượng không khí), simplifying scientific information in a structured, systematic way. | |
| D1-022 | L0023 | Goal | Objective 4: become Hanoi's official portal (cổng thông tin chính thức) for reports of pollution causes around schools (construction sites, traffic density, etc.) and of difficulties in protecting children, as a basis for support. | |
| D1-023 | L0025 | Functional | The platform has four main functional pages including the home page, matching "four" major objective groups. | |
| D1-024 | L0025 | Role/Permission | There is account-based login with three account types: school (nhà trường), admin (website management board, ban quản lý website), and student (public user, người dùng công cộng). | |
| D1-025 | L0025 | Functional | There is an automatic, per-account notification system by email or messages (tin nhắn). | channel list open-ended ("..") |
| D1-026 | L0026 | Functional | Page 0 = Home page. It introduces the project's spirit and goals. | |
| D1-027 | L0026 | Content/Editorial | Home popularises current air-pollution information and raises awareness of air-quality importance at a basic, accessible level, presenting Hanoi's current pollution situation. | |
| D1-028 | L0027 | Functional | After login, the user is redirected to a personalised dashboard for their role ("Page 1 (Dashboard)"). | |
| D1-029 | L0028 | Functional | Student dashboard: shows notifications and daily air-pollution indices for the school the user is linked to. | daily |
| D1-030 | L0028 | Functional | Student dashboard: shows measures proposed by the school and by the system for the current situation. | |
| D1-031 | L0029 | Role/Permission | School dashboard: the school can view the full list of Students linked to it. | |
| D1-032 | L0029 | Functional | School dashboard: the school can track, update and propose the status of its measures and results. | |
| D1-033 | L0030 | Role/Permission | Admin page: the management board monitors the whole system. | |
| D1-034 | L0030 | Ops/Process | Admins review, "in rotation" (luân phiên), user opinions and school proposals on results and response measures, in order to publish them to the whole system. | |
| D1-035 | L0031 | Functional | Page 2 = school community map. It shows each school's implementation status of child-protection solutions, as approved by the management board. | |
| D1-036 | L0031 | Role/Permission | Holders of a School account can update their own school's information. | |
| D1-037 | L0031 | Role/Permission | Holders of a School account can request support from nearby schools that have successfully implemented any solution. | |
| D1-038 | L0032 | Functional | Page 3 = knowledge handbook and systematic implementation guides. They are expert-level but written in easy-to-read language with detailed instructions. | |
| D1-039 | L0032 | Content/Editorial | Page 3 authors can be school representatives, solution providers (air purifiers, monitoring systems), experts, or the site's editorial board. | |
| D1-040 | L0033 | Functional | Page 4 records user feedback, and periodically aggregates it (tổng hợp lại định kỳ). Topics: causes of pollution in schools, or difficulties implementing child-protection projects in schools or with the web system. | periodic |
| D1-041 | L0033 | Role/Permission | Page 4 accepts feedback even from users who are not logged in, "as a student, teacher or admin". | |
| D1-042 | L0035–L0036 | Role/Permission | The website can be used without login. The guest or Student account is the most common case. | |
| D1-043 | L0036 | Role/Permission | For school representatives, logging in helps them update information and get better-suited support. | |
| D1-044 | L0038 | Functional | Home is shown only when not logged in. Logged-in users see their dashboard instead. | |
| D1-045 | L0040 | Content/Editorial | Home is the starting point. Newcomers should be able to grasp it quickly and easily, without deep expertise. | |
| D1-046 | L0041 | Out-of-scope/Deferred | "Items 1 and 2" (understood as the AQI-today block and the infographic) are not yet published on the website: the team lacks official data and has no expert advice yet. Both are said to be clear ideas, ready to publish when conditions are met. | NOT YET PUBLISHED |
| D1-047 | L0043 | Functional | On arrival, the user sees today's air quality index (AQI). | deferred per L0041 |
| D1-048 | L0043 | Data | The AQI is updated automatically every day. | daily |
| D1-049 | L0044–L0047 | Functional | AQI colour coding by current value: green = good air; yellow–orange = caution; red–purple = harmful to health, especially for children. | |
| D1-050 | L0048 | Content/Editorial | Next to the AQI number, a short explanation answers: "At this pollution level, what should children be careful about?" | |
| D1-051 | L0049 | Goal | Purpose: immediately bring users into the "world of air quality", where this information is taken seriously and updated often. | |
| D1-052 | L0049 | Functional | For non-logged-in users, Home is not personalised by area. It shows only the most urgent and general pollution information. | |
| D1-053 | L0051–L0054 | Content/Editorial | Infographic content: how air pollution affects children's respiratory systems; why children are more sensitive than adults; groups needing special attention (asthma, allergic rhinitis, etc.). | deferred per L0041 |
| D1-054 | L0055 | Content/Editorial | Infographic content is visual and easy. It is either simplified from Page 3 or written separately. | |
| D1-055 | L0055 | Content/Editorial | Difference between the two: the infographic uses images, keywords and accessible messages. Page 3 uses argument and evidence with clear references, in a logical, basic style for readers who want depth. | |
| D1-056 | L0057 | Functional | Home has a "Key news" (Điểm tin chính) section with shortcuts to Pages 2, 3 and 4. | |
| D1-057 | L0059 | Functional | Key news for Page 2 shows schools that just successfully implemented a new solution. Clicking opens Page 2. | |
| D1-058 | L0060 | Functional | Key news for Page 3 shows the newest Page 3 content. Clicking opens Page 3. | |
| D1-059 | L0061 | Functional | Key news for Page 4 shows featured (nổi bật) feedback. Clicking opens Page 4. | |
| D1-060 | L0061 | Functional | On Page 4, users can leave a reaction icon or share to other social networks. | |
| D1-061 | L0061 | Out-of-scope/Deferred | Page 4 has no commenting. | excluded |
| D1-062 | L0064 | Context | Page 2 is the "heart" of the website. Its spirit: "no school has to cope alone". | |
| D1-063 | L0067 | Assumption | The solution groups are an initial hypothesis of the development team, based on the UNDP/UNV research on air pollution and children's health. | hypothesis |
| D1-064 | L0068 | Functional | The solution groups may change after deeper consultation and must be easy to edit on the website. | |
| D1-065 | L0069–L0074 | Data | The current solution groups are: (1) response scenarios by pollution level; (2) adaptive facilities; (3) air-quality monitoring; (4) periodic respiratory health checks; (5) mask-use guidance; (6) ENT-hygiene guidance. | current; changeable |
| D1-066 | L0076 | Functional | On opening Page 2, users see the schools registered with the Hanoi Department of Education and Training (Sở Giáo dục và Đào tạo Hà Nội), one point per school on the map. | |
| D1-067 | L0077 | Functional | Users interact with the map in two main ways. | |
| D1-068 | L0078 | Functional | Clicking a school point shows its implementation progress for each solution group, on four levels: bad, moyen, good, excellent. | |
| D1-069 | L0079 | Functional | A checklist filter beside the map lets users show only schools that have "completed" one or more solution groups at chosen progress levels. Several groups and several levels can be selected at once. | |
| D1-070 | L0079 | Stakeholder/User | The filter serves schools looking for models to learn from, and research groups and partners identifying support needs. | |
| D1-071 | L0080 | Role/Permission | Schools update their progress through the School account. | |
| D1-072 | L0080 | Ops/Process | When a school submits an update, admin receives a notification and must click to approve before the information is published. | mandatory approval |
| D1-073 | L0082–L0084 | Functional | Users can see schools that have implemented solutions, and schools that have not implemented or not updated them. | |
| D1-074 | L0085–L0088 | Functional | If a school has done well on an item, users can click to read its story, see its practical experience, and learn the right approach. | |
| D1-075 | L0089 | Functional | A user "using an account" can request support from that school by clicking the published (công bố) email of the school's air-pollution person in charge. | |
| D1-076 | L0089 | Out-of-scope/Deferred | If the site develops further, email obfuscation/encryption (mã hóa) against spam may be considered. | future |
| D1-077 | L0090 | Role/Permission | Only users logged in with a Student account can request display of the person-in-charge's email. | |
| D1-078 | L0090 | Role/Permission | Email-display requests can target only School accounts, never another Student account. | |
| D1-079 | L0091 | Context | Sharing on the map is in practice "mandatory" (quoted) for schools. But not every school can write a full analysis, and a high-performing school should not have to answer many similar emails. This is the rationale for Page 3. | |
| D1-080 | L0093–L0094 | Content/Editorial | Handbook source 1: schools that succeeded share structured, detailed experience (implementation, crisis handling, vendor selection, etc.). | |
| D1-081 | L0094 | Ops/Process | Schools may volunteer to write, or the editorial board (Ban Biên tập) may invite them to write or interview them and rewrite the content. | |
| D1-082 | L0095 | Content/Editorial | Handbook source 2: solution providers (air purifiers, monitoring systems, etc.) may write articles introducing their solutions. | |
| D1-083 | L0095 | Constraint | Articles by parties with a direct interest are placed in a separate section, to prevent commercialisation or advertising misuse. | |
| D1-084 | L0095 | Ops/Process | The editorial board moderates that section to prevent false information. | |
| D1-085 | L0095 | Functional | Before entering that section, users are clearly warned that the content is written by providers. | |
| D1-086 | L0096 | Content/Editorial | Handbook source 3: the editorial board writes articles from selected third-party sources (expert interviews, press synthesis, analysis of circulars/decrees (thông tư, nghị định), etc.). | |
| D1-087 | L0096–L0097 | Content/Editorial | The editorial board will try to diversify the most needed information per topic. | |
| D1-088 | L0098 | Functional | Under Page 3 articles, users can leave reaction icons or share to social networks. | |
| D1-089 | L0100 | Functional | Page 4 collects user feedback on pollution causes and on air-related difficulties users face. | |
| D1-090 | L0101 | Ops/Process | After submission, if the feedback does not violate community standards, the Operations Board (Ban Điều hành) accepts it and posts it at the top of Page 4. | moderation required |
| D1-091 | L0101 | Ops/Process | The Operations Board must also contact relevant agencies or connect the needed resources so it can reply quickly. | |
| D1-092 | L0103 | Functional | The lower half of Page 4 is the submission area. The upper half shows accepted feedback for others to see and interact with. | |
| D1-093 | L0104–L0106 | Functional | For posted feedback, users can leave "functional" reactions and share to other social networks. | |
| D1-094 | L0107 | Functional | Reactions are deliberate: the user must click an "Opinion" box, which then shows four options. | |
| D1-095 | L0108–L0111 | Data | The reaction options are: Support (can help), Need (agree/empathise/also need similar support), Innovate (find the idea interesting), Verify (information is verified). | |
| D1-096 | L0113 | Functional | Reactions show interest and increase the weight (trọng số) of an issue. For this purpose users typically choose Verify or Innovate. | |
| D1-097 | L0113–L0114 | Functional | Sharing to social networks is meant to spread discussion of air-pollution topics to other platforms. | |
| D1-098 | L0114 | Out-of-scope/Deferred | Comments are excluded, to limit personal attacks and keep the site focused as a quality information source. | excluded |
| D1-099 | L0115 | Ops/Process | When users choose Need, the Operations Board may aggregate similar needs and suggest connections or solutions. | |
| D1-100 | L0115 | Ops/Process | When users choose Support, the Operations Board may consult them and, after verification, connect them with those needing help. | |
| D1-101 | L0116 | Ops/Process | The Operations Board may compile feedback-system information into expert articles for the community. | |
| D1-102 | L0118 | Context | This function is the "brain" of the website: it connects ordinary users with government bodies, international organisations and other relevant units. | |
| D1-103 | L0119 | Ops/Process | On receiving feedback, the Operations Board must aggregate and verify it, classify it, and forward it to the relevant groups. | |
| D1-104 | L0119 | Ops/Process | The Operations Board must contact relevant agencies, or schools that solved a similar problem, to seek support. | |
| D1-105 | L0120 | Ops/Process | Feedback falls into two cases: not immediately solvable; or solvable now or in part. | |
| D1-106 | L0121 | Ops/Process | For issues not immediately solvable, the user must receive a reply that confirms the issue is known, names the responsible unit it was sent to, and gives the handling plan with a time estimate. | mandatory reply |
| D1-107 | L0122 | Ops/Process | Issues solvable now (or in part) must be acted on at once within scope. Example: dust from a construction site next to a school, where the Board contacts parties for urgent measures such as tarpaulin covering. | |
| D1-108 | L0122 | Ops/Process | Parts that cannot be solved now (e.g., building-material rules, construction hours) still require a transparent reply, as in case one. | |
| D1-109 | L0123 | Ops/Process | Unresolved parts must always be recorded. They may be compiled into research to make evidence-based proposals to public bodies. | |
| D1-110 | L0124 | Functional | Replies sent privately to a user must also be summarised as progress in the public display on Page 4. | mandatory |
| D1-111 | L0127 | Role/Permission | "Student" (Học sinh) account: despite the name, it is for everyone involved in school air pollution (students, staff, teachers, parents). It is the ordinary-user account. | |
| D1-112 | L0127 | Role/Permission | A Student's personal information (name, email, linked school, etc.) is never displayed, and there is no way to request or look it up in any form. | privacy: absolute |
| D1-113 | L0128 | Role/Permission | The School account is a special account, issued once per school (one unique account per school), for officially updating that school's information. | |
| D1-114 | L0128 | Role/Permission | The School-account user (the school's air-pollution person in charge) can agree to show their email to a requester who wants support. | consent-based |
| D1-115 | L0129 | Ops/Process | Normally each school is issued one School account and one Student account, both using the email the person in charge registered with the system. | |
| D1-116 | L0129 | Role/Permission | Teachers, staff, parents and students can self-register Student accounts. | |
| D1-117 | L0129 | Role/Permission | School accounts must be issued (cấp). Student accounts can be self-created. In the early stage the system will usually create both for the school's person in charge. | early-stage practice |
| D1-118 | L0130 | Role/Permission | The School account is for data entry and managing the school's profile. The person in charge should mainly use the Student account and switch to the School account only for official updates. | recommendation |
| D1-119 | L0132 | Role/Permission | The Student account is the main account for everyone and works almost like not being logged in. Pages 3 and 4 do not change for it. | |
| D1-120 | L0133 | Functional | On Page 2, a logged-in user who sees a school with an interesting solution can request the representative's email. | |
| D1-121 | L0133 | Role/Permission | The representative may accept or refuse. | |
| D1-122 | L0133 | Functional | The requester must explain the reason in a note field when sending the request. | mandatory field |
| D1-123 | L0133 | Ops/Process | If there is no contact "after some time" and the user still thinks the reason is legitimate, they may ask the Operations Board for help by submitting feedback on Page 4. | |
| D1-124 | L0133 | Ops/Process | After verification, the Operations Board only commits to help forward the request. It cannot make the other school agree, though helping is always encouraged. | |
| D1-125 | L0134 | Functional | After login, Page 1 is no longer the normal home page but a dashboard personalised per account. | |
| D1-126 | L0135 | Functional | The Student dashboard shows hourly air-pollution levels at the school linked to the account. | hourly |
| D1-127 | L0136 | Functional | The Student dashboard shows related health recommendations. | |
| D1-128 | L0137 | Functional | The Student dashboard shows response scenarios, for each pollution level, that the school should apply. | |
| D1-129 | L0138 | Constraint | These scenarios cannot replace school regulations. Staff and teachers may consult them and integrate them into their own school's response scenario. | |
| D1-130 | L0138 | Context | There is currently no mandatory regulation or minimum standard for school response scenarios. | claim |
| D1-131 | L0139 | Content/Editorial | For parents and students, health recommendations and scenarios are for reference only and should not be applied mechanically or immediately. This holds even though they are "fairly closely" personalised from school-provided information. | disclaimer |
| D1-132 | L0139 | Goal | The recommendations help parents and students understand their rights and protect their own or their children's health, and encourage dialogue with the school. | |
| D1-133 | L0141 | Role/Permission | Using the School account is meant to go together with using the site as a guest or as a Student. | |
| D1-134 | L0141 | Role/Permission | The School portal and the Student portal can use the same email and password. They differ only in the entry portal (cổng) and the functions available. | |
| D1-135 | L0142–L0143 | Functional | The School account has only two main functions on two pages. Function 1 is on Page 2: self-update the school's progress on child-protection solutions. | |
| D1-136 | L0144 | Functional | Function 2 is on Page 1: track the approval status of updates (approved by the Operations Board). | |
| D1-137 | L0146 | Functional | The School's Page 1 shows how many updates the school has submitted, their approval status, and which updates are not yet approved. | |
| D1-138 | L0147 | Ops/Process | The Operations Board approves updates. The approval mechanism is said to be described in the section on "staffing resources to run the website". | forward reference |
| D1-139 | L0149 | Functional | After login, the school clicks "New Submission" on Page 2. | |
| D1-140 | L0150 | Functional | The school can update one item at a time. | |
| D1-141 | L0151 | Functional | Not all fields have to be filled. | |
| D1-142 | L0152 | Data | Items with no data default to "Chưa" (Not yet). | default value |
| D1-143 | L0153–L0159 | Data | The submission items are the same six solution groups shown on the map for Students and guests (repeated list). | |
| D1-144 | L0160 | Constraint | Updates are not meant to assess or rank schools. They are meant to understand the real situation and plan support for one school or for many. | |
| D1-145 | L0162–L0163 | Functional | If an item is "Chưa", the school can write about its difficulties in the note field. | |
| D1-146 | L0164–L0170 | Data | Difficulty reason categories: staffing (Nhân sự), information (Thông tin), time (Thời gian), facilities (Cơ sở vật chất), permits (Giấy phép), finance (Tài chính). | |
| D1-147 | L0171 | Functional | The school may add a free-text description. | optional |
| D1-148 | L0172 | Ops/Process | This information lets the Website Management Board (Ban Quản lý website) and the research team proactively contact the school to help, not to inspect or criticise it. | |
| D1-149 | L0172 | Constraint | Currently, difficulties can only be reported manually in the note field. | current state |
| D1-150 | L0172 | Out-of-scope/Deferred | Planned: a dedicated "report difficulty" button where the school ticks difficulties from a predefined checklist instead of typing them. | future |
| D1-151 | L0173 | Functional | Difficulty reporting through the School account and Page 4 feedback are two different mechanisms. | |
| D1-152 | L0174 | Stakeholder/User | Page 4 feedback (from guests, or schools logged in as Student) is proactive, independent and intentional, and usually signals a stronger need for resolution. | |
| D1-153 | L0175 | Stakeholder/User | School-account difficulty reporting happens alongside the update checklist. It is a passive by-product but gathers a larger volume of information. | |
| D1-154 | L0176 | Ops/Process | Researchers and the Operations Board must combine both data types, to plan support for each school or long-term general solutions. | |
| D1-155 | L0178 | Functional | Implemented items are shown on the Page 2 map to Students and guests. | |
| D1-156 | L0178 | Functional | When entering progress, the school may add advice in the note field (not mandatory). | optional |
| D1-157 | L0179 | Assumption | Once a school is shown on the map, interested schools will usually contact it themselves. | |
| D1-158 | L0179–L0182 | Ops/Process | The Operations Board may consult the school and invite it to an interview on lessons learned, success factors and advice for other schools. | |
| D1-159 | L0183 | Content/Editorial | Interview content may be rewritten as an experience handbook on Page 3 for Students and guests. | |
| D1-160 | L0185 | Constraint | Five resource groups are needed at the same time, designed as one unified operating system: human, financial, information & expertise, network, legal-entity. | |
| D1-161 | L0188–L0189 | Ops/Process | Development team (programming, web development, bug fixing): builds the UI and database, maintains the system, upgrades features, fixes technical bugs. 1–3 people, part- or full-time, can work online. | |
| D1-162 | L0189 | Non-functional | Because the site has interactive features, login, account-based data updates and coordinates sensitive information, the tech team needs security awareness, UX optimisation and fast incident response. | |
| D1-163 | L0190–L0191 | Ops/Process | Editorial team (Nhóm Biên tập): responsible for expert content, handbooks, experience articles, syntheses, popular information and explanatory content. 1–2 full-time people. | |
| D1-164 | L0191 | Ops/Process | Editorial team members are encouraged to live in Hanoi, for interviews, verification and contact with schools, experts and providers. They must be able to "translate" expert knowledge into plain language. | encouraged |
| D1-165 | L0192–L0193 | Ops/Process | Operations team (Nhóm Điều hành): handles policy, solutions and connections. It identifies schools' difficulties and strengths and matches needs with resources for short- and long-term solutions. | |
| D1-166 | L0193 | Ops/Process | The Operations team receives Page 4 feedback, classifies it, verifies it and forwards it to the relevant units. | |
| D1-167 | L0193 | Stakeholder/User | The Operations team may work closely with UNDP Vietnam's Environment unit (Phòng Môi trường) to develop research, run solution projects and bring in stakeholders. It "operates" Page 2 (heart) and Page 4 (brain). | "may" |
| D1-168 | L0194–L0195 | Ops/Process | Content-approval and school-update moderation team (Nhóm quản trị duyệt nội dung…): approves schools' progress updates, checks plausibility, and prevents serious errors or abuse. | |
| D1-169 | L0195 | Ops/Process | In the early stage this team may partly overlap with the Editorial or Operations team. Long-term it is a separate function. | |
| D1-170 | L0195 | Constraint | Moderation is critical because the Page 2 map is public and affects the credibility and reputation of both the site and the participating schools. | |
| D1-171 | L0196–L0197 | Ops/Process | Research, survey and field-data support team: aggregates feedback, runs field surveys, supports school interviews, records unresolved difficulties, and turns observations into policy recommendations. | not needed fully at start; long-term |
| D1-172 | L0197 | Ops/Process | If run with UNDP or a capable organisation, this team can draw on volunteers, research collaborators, interns or academic partners. | |
| D1-173 | L0198 | Goal | The staffing should make the platform responsive, verified and selective, and able to create real connections, not merely "keep the website running". | |
| D1-174 | L0201 | Non-functional | Website and server running costs must cover a large user base. The vision is all schools in Hanoi, so infrastructure needs are significant for stable operation. | scale: all Hanoi schools |
| D1-175 | L0201 | Functional | System components listed: account login, data updates, content approval, interactive map, feedback submission, notifications. | |
| D1-176 | L0202 | Constraint | Staff costs (technical, editorial, operations, support). Without minimal funding, quality cannot be sustained, because many functions need humans to verify, reply, edit and connect. | |
| D1-177 | L0203 | Ops/Process | Budget is needed for surveys, interviews and fact verification, especially early content for Pages 2–4. Calls, interviews, surveys and even field visits may be needed. | early phase |
| D1-178 | L0204 | Constraint | Communication and outreach costs. At least a minimal communication strategy is needed for adoption. | |
| D1-179 | L0205 | Non-functional | Costs for data security, maintenance, backup and technical-risk handling (because the site holds feedback, accounts and school data). | |
| D1-180 | L0207 | Non-functional | The information base must be reliable, up to date and actionable. | |
| D1-181 | L0208 | Data | Air-quality data (AQI or related indices) must be stable enough to display. School-level or near-school personalisation needs more demanding data. This underpins Page 1 and the personalised dashboard. | |
| D1-182 | L0209 | Data | Hanoi school data is needed: school list and map locations, and long-term the minimal attributes needed for display and connection. | |
| D1-183 | L0209 | Constraint | The student team cannot build a standard school dataset without a reliable reference source. | |
| D1-184 | L0210 | Data | Data from schools: implementation progress, difficulties, lessons, real stories (the "soul" of Pages 2–3). | |
| D1-185 | L0210 | Assumption | Without incentives and trust mechanisms, schools will not update. | |
| D1-186 | L0211 | Data | Page 4 user data on pollution causes and school-environment difficulties serves operations and research (trends, hotspots, policy gaps). | |
| D1-187 | L0212 | Non-functional | Information resources include the ability to verify, standardise and re-present data and turn it into useful knowledge for each user group. | |
| D1-188 | L0215 | Constraint | Child (respiratory) health expertise is needed, so that recommendations do not mislead, cause panic, or go beyond the limits of community advice. | |
| D1-189 | L0216 | Constraint | Air-quality monitoring expertise is needed to understand the indices, know the data's limits and present it responsibly. | |
| D1-190 | L0217 | Constraint | School-adaptation expertise is needed so the solution groups become actionable, not just a list of recommendations. | |
| D1-191 | L0218 | Constraint | Legal, public-governance and administrative-procedure expertise is needed, since part of the value is guiding schools through procedures. | |
| D1-192 | L0219 | Constraint | Science and community-communication expertise (team or advisers) is needed to turn knowledge into clear content. | |
| D1-193 | L0222–L0227 | Stakeholder/User | Network to connect schools with each other, with experts, solution providers, regulators, international organisations, researchers and other supporters. | |
| D1-194 | L0228 | Constraint | Without a network, Page 4 feedback would stop at being recorded. | |
| D1-195 | L0229 | Out-of-scope/Deferred | Scaling the model beyond Hanoi, if proven effective. | future |
| D1-196 | L0232 | Constraint | Legal standing and legitimacy are required to reach schools, receive public feedback, handle sensitive information, work with agencies and coordinate. | |
| D1-197 | L0233 | Constraint | Legal standing is needed to sign partnerships, receive funding, run finances, sign staff or tech-service contracts, and bear operating liabilities. | |
| D1-198 | L0234 | Context | Without legal standing, the project remains a student initiative. | |
| D1-199 | L0236 | Constraint | The student team can do research, idea design and small-scale technical implementation, but faces structural limits it cannot overcome without an organisation like UNDP. | |
| D1-200 | L0239 | Constraint | The team cannot work officially with the Department of Education and Training (Sở GD&ĐT), the Department of Natural Resources and Environment (Sở Tài nguyên và Môi trường) or other agencies. | |
| D1-201 | L0240 | Constraint | The team cannot access the official school list or internal management data. | |
| D1-202 | L0241 | Constraint | The team cannot validate, certify or standardise information provided by schools. | |
| D1-203 | L0242 | Assumption | The map, the progress-update mechanism and the support-coordination role need institutional trust, i.e. sponsorship or endorsement by a reputable organisation. | dependency |
| D1-204 | L0244–L0247 | Constraint | The team cannot build these standards alone: a medical standard for children's respiratory health, a technical standard for air-quality monitoring, and a minimum standard for school pollution-response scenarios. | |
| D1-205 | L0248 | Constraint | The team can synthesise, propose structure and pilot small content. Certifying it as correct and safe for public dissemination is beyond its authority. | |
| D1-206 | L0250–L0256 | Constraint | Ongoing costs (server/maintenance, tech and operations staff, surveys/verification/updates, communications/user mobilisation, data security/risk) exceed what the team can sustain. Without initial support and a long-term plan, the project will stall at a short pilot. | |
| D1-207 | L0258–L0262 | Constraint | The team lacks the network to connect schools city-wide; to link schools with government, business, expert or international support; to turn Page 4 feedback into action; and to replicate to other localities. | |
| D1-208 | L0265–L0270 | Constraint | The team is not a legal entity fit to run the platform long-term. It would struggle to set up an official operating mechanism, sign partnerships, receive funding, and carry legal liability for data or public content. | |
| D1-209 | L0273 | Stakeholder/User | UNDP's participation could be decisive in turning the student initiative into a pilot with practical and policy value. | |
| D1-210 | L0275–L0276 | Stakeholder/User | UNDP would bring legitimacy and credibility, especially with public schools and city departments, and when asking schools to share information officially. | |
| D1-211 | L0280 | Stakeholder/User | UNDP could help standardise the popular content and guides on Page 1 and Page 3. | |
| D1-212 | L0281–L0282 | Stakeholder/User | UNDP could connect expertise for evidence-based adaptation recommendations and ensure a sound expert basis for content. | |
| D1-213 | L0283 | Goal | Link the project to the global SDG frameworks SDG 3, SDG 11 and SDG 13. | |
| D1-214 | L0287–L0290 | Stakeholder/User | UNDP could connect the project with state agencies, experts and research organisations, financial/technical/communication/expert partners, and models from other countries or localities. | |
| D1-215 | L0294–L0298 | Ops/Process | UNDP could support: designing the Hanoi pilot phase; impact-evaluation criteria; monitoring usage and usefulness; adjusting based on feedback; a scaling roadmap. | pilot |
| D1-216 | L0301–L0307 | Goal | Turn platform data and feedback into analytical reports, policy proposals, evidence for future interventions, and lessons for planning child-protection programmes. | |
| D1-217 | L0312–L0313 | Context | Hanoi's air pollution is recurring and seasonal, and has become "normalised". Children cannot protect themselves, and each year of delay exposes another generation. | |
| D1-218 | L0315–L0316 | Context | Many schools act, but their initiatives are fragmented. Without a platform, experience is lost or stays confined to individual schools. | |
| D1-219 | L0318–L0319 | Context | Digital transformation is presented as a way to reorganise information flows and support decisions, enabling "soft policy" models: low-cost and high-impact. | |
| D1-220 | L0321–L0325 | Problem | Parents, teachers and schools lack one central place to find reliable information, see what other schools did, understand how a solution is implemented, and report difficulties or seek support. | |
| D1-221 | L0328 | Goal | Create an interaction ecosystem: data – schools – parents – community – support agencies. | |
| D1-222 | L0330–L0331 | Goal | Reorganise scattered information flows (air quality, school good practices, grassroots difficulties, available support resources) into one platform. | |
| D1-223 | L0332–L0333 | Context | The project needs a strategic partner with credibility and coordination capacity. UNDP Vietnam's partnership is described as key. | |
| D1-224 | L0334 | Goal | The proposers ask that Hanoi Airconnect be considered a connective pilot scheme, not just a website idea: a place where schools find each other, parents and students understand their rights and risks, difficulties are recorded systematically, and stakeholders act together. | request |
| D1-225 | L0041 | Open-question | "Mục 1 và mục 2" (items 1 and 2) are not numbered in the text. The reading "AQI today" (L0042) + "infographic" (L0050) is an inference from their order. | |
| D1-226 | L0147 | Open-question | The forward reference to an approval mechanism in the staffing section is not fulfilled in detail. L0194–L0195 describe the team's duties but not the steps, SLA or criteria. | |
| D1-227 | L0101 | Open-question | The "community standards" (tiêu chuẩn cộng đồng) used to accept Page 4 feedback are not defined anywhere in the document. | |
| D1-228 | L0133 | Open-question | The waiting period before escalating an unanswered email request ("sau một thời gian") is not defined. | |

Total rows: 228.

---

## 3. Pages/modules

Note on numbering: the overview (L0025–L0033) uses **Page 0 = Home** and **Page 1 = Dashboard**. The detailed sections (L0037, L0134, L0144, L0146, L0208, L0280) use **Page 1 = Home (guest) / Dashboard (logged-in)**. Pages 2–4 are numbered the same everywhere.

### 3.1 Home page (Trang chủ), "Page 0" (L0026) / "Page 1" (L0037)
- **Purpose:** introduce the project's goals and spirit. Popularise current air-pollution information and raise awareness at a basic level. Be the starting point: quick, easy, no expertise needed (L0026, L0040, L0049).
- **Who sees it:** guests only. Logged-in users get their dashboard instead (L0038, L0134).
- **Block "What is today's pollution level?"** (L0042–L0049)
  - Shows today's AQI on arrival, updated automatically every day (L0043).
  - Colour code: green = good; yellow–orange = caution; red–purple = harmful, especially for children (L0044–L0047).
  - Short child-oriented explanation: "what should children watch out for at this level?" (L0048).
  - Not personalised by area for guests; shows only the most urgent and general information (L0049).
  - **Status:** not yet published (no official data, no expert advice) (L0041).
- **Block "How does air pollution affect children?" (infographic)** (L0050–L0055)
  - Content: effects on the respiratory system; why children are more sensitive; vulnerable groups (asthma, allergic rhinitis, etc.).
  - Visual, keyword-based. Either simplified from Page 3 or written separately. Page 3 is the in-depth, sourced version.
  - **Status:** not yet published (L0041).
- **Block "Key news" (Điểm tin chính)** (L0056–L0062)
  - Shortcut to Page 2: schools that recently implemented a new solution successfully. Click → Page 2 (L0059).
  - Shortcut to Page 3: the latest handbook content. Click → Page 3 (L0060).
  - Shortcut to Page 4: featured feedback. Click → Page 4, where users can react or share, but not comment (L0061).

### 3.2 Dashboard ("Page 1", logged-in) (L0027–L0030, L0134–L0139, L0144–L0147)
- After login, users are redirected to a role-specific dashboard (L0027).
- **Student dashboard:**
  - Notifications (L0028).
  - Pollution indices for the linked school: "daily" (L0028) or "hourly" (L0135). These conflict (see §8).
  - Health recommendations (L0136).
  - Response scenarios per pollution level that the school should apply (L0137). Also described as measures proposed by the school and by the system (L0028).
  - **Rules:** scenarios do not replace school regulations; staff may integrate them (L0138). For parents and pupils they are reference only, not to be applied mechanically, despite being personalised from school-provided information. Their purpose is awareness of rights and school–family dialogue (L0139).
- **School dashboard:**
  - Number of updates submitted, their approval status, and pending updates (L0146).
  - Overview only (L0029): full list of linked Students, plus the ability to track, update and propose measure/result statuses.
- **Admin page** (L0030):
  - Monitor the whole system.
  - Review "in rotation" (luân phiên) user opinions and school proposals for publication.
  - Implied by L0080: receive notifications of school submissions and approve them.
  - Implied by L0068: edit the solution groups.

### 3.3 Page 2: School community map (Cộng đồng các trường chung tay) (L0031, L0063–L0091, L0133, L0149–L0183)
- **Purpose:** the site's "heart". Share good practices as a map and connect schools: "no school has to cope alone" (L0021, L0064).
- **Who sees it:** everyone. Guests and Students see the map. Logged-in Students can also request contact emails (L0090, L0133). The School account uses Page 2 for "New Submission" (L0143, L0149).
- **Solution groups block:** six current groups (L0069–L0074). They are an initial hypothesis based on UNDP/UNV research (L0067), changeable after consultation, and must be easy to edit on the site (L0068).
- **Map** (L0076):
  - One point per school registered with the Hanoi Department of Education and Training.
  - Per L0031, it shows statuses approved by the management board.
- **Interaction 1: click a school** (L0078). Shows progress per solution group on four levels: bad / moyen / good / excellent.
- **Interaction 2: checklist filter** (L0079). Select one or more groups × one or more progress levels at the same time.
- **Viewing categories:** implemented; or not implemented / not updated (L0082–L0084).
- **Drill-down:** for well-performing items, read the story, see the practical experience, learn the approach (L0085–L0088).
- **Contact request:**
  - A logged-in Student clicks/requests the person-in-charge email of a School account (L0089–L0090, L0133).
  - A note with the reason is required (L0133).
  - The School representative accepts or refuses (L0128, L0133).
  - Only School emails can be requested, never Student emails (L0090).
  - Future: email obfuscation against spam (L0089).
- **School update** (L0080, L0149–L0160). New Submission:
  - Update one item at a time; not all fields are required; default "Chưa" (Not yet).
  - Admin notification + approval required before publication.
  - Not meant for ranking (L0160).
- **Difficulty note for "Chưa" items** (L0162–L0172):
  - Free-text note plus reason categories (staffing, information, time, facilities, permits, finance) plus an optional description.
  - Currently manual in the note field only. Future: a "report difficulty" button with a checklist.
- **Advice note for implemented items:** optional (L0178).
- **Overview-only claim:** School accounts can request support from nearby schools (L0031).

### 3.4 Page 3: Handbook (Sổ tay hướng dẫn) (L0032, L0092–L0098, L0183)
- **Purpose:** systematic knowledge and implementation guides. Expert-level content in plain language with detailed instructions (L0032).
- **Rationale:** not every school can write a full analysis, and good schools should not be flooded with repeated emails (L0091).
- **Who sees it:** guests and Students; unchanged for Students (L0132, L0183).
- **Content sources** (L0094–L0097):
  1. Successful schools: volunteer writing, invitation by the editorial board, or interview-and-rewrite.
  2. Solution providers, in a separate section moderated by the editorial board, with a clear warning before entry that the content is provider-written.
  3. The editorial board, using selected third-party sources (expert interviews, press, analysis of legal texts).
  - L0032 also lists "experts" as authors.
- **Interaction:** reaction icons and social sharing under articles (L0098).
- Also fed by Operations Board interviews with schools (L0179–L0183) and by articles compiled from Page 4 feedback (L0116).

### 3.5 Page 4: Feedback, "solving difficulties together" (Ghi nhận phản hồi) (L0033, L0061, L0099–L0124, L0133, L0173–L0176)
- **Purpose:** the site's "brain". Records pollution causes around schools and implementation difficulties (in schools or with the website). It connects the public with authorities and organisations (L0023, L0033, L0118).
- **Who can submit:** anyone, including users who are not logged in (L0033). Per L0174: guests, or schools logged in as Student.
- **Layout:** lower half = submission form; upper half = accepted feedback (L0103).
- **Moderation:** the Operations Board publishes feedback at the top of Page 4 if it does not violate community standards (L0101).
- **Interactions on posted feedback:**
  - "Opinion" button → Support / Need / Innovate / Verify (L0107–L0111).
  - Social sharing (L0106).
  - No comments (L0061, L0114).
- **Reaction semantics:**
  - Reactions add weight to an issue; users typically choose Verify or Innovate for this (L0113).
  - Need → the Board aggregates similar needs and suggests connections (L0115).
  - Support → the Board consults the user and, after verification, connects them (L0115).
- **Response rules:**
  - Not-yet-solvable issues → reply with acknowledgment, the unit forwarded to, a plan, and an ETA (L0121).
  - Solvable issues → act immediately (L0122).
  - Unresolved parts are recorded for research and policy (L0123).
  - Private replies are summarised publicly on Page 4 (L0124).
- **Also the escalation channel** for unanswered contact-email requests (L0133).
- **Periodic aggregation** of feedback (L0033). The Board may turn feedback into articles (L0116).

### 3.6 Cross-cutting modules
- **Authentication:**
  - Three account types (L0025).
  - Separate School and Student portals ("cổng"); the same email and password can be used on both (L0141).
- **Notifications:** automatic, per account, by email or messages (L0025). Explicit triggers in the text:
  - Admin is notified on school submission (L0080).
  - Students see notifications on their dashboard (L0028).
  - The Page 4 user receives a reply (L0121).
- **Social sharing:** Pages 3 and 4 (L0098, L0106).

---

## 4. Roles & accounts

### Guest (not logged in)
- **Can:**
  - Use the site without login (L0036).
  - See Home (L0038), the Page 2 map and filter (L0178), Page 3 (L0183) and Page 4.
  - Submit Page 4 feedback without login (L0033, L0174).
  - Reacting/sharing is implied by L0132 ("Student account used almost like not logged in; Pages 3 and 4 unchanged"), but not stated explicitly.
- **Cannot:**
  - Request School contact emails; only logged-in Students can (L0090).
  - Get area personalisation (L0049).

### Student account (Tài khoản Student / Học sinh)
- **Meaning:** a general user account for everyone involved: students, staff, teachers, parents (L0127, L0132).
- **Creation:** self-registration (L0129). In the early stage, the system also creates one for each school's person in charge, using the same email as the School account (L0129).
- **Linked school:** the account is linked to a school (L0028, L0127, L0135). How the link is created is not specified.
- **Can:**
  - Use everything a guest can.
  - Use a personalised dashboard: notifications, daily/hourly AQI at the linked school, health recommendations, response scenarios (L0028, L0134–L0137).
  - Request a School representative's email, with a mandatory reason note (L0090, L0133).
  - Escalate via Page 4 if there is no response (L0133).
- **Cannot:** request another Student's email (L0090).
- **Privacy:** name, email, linked school, etc. are never displayed and cannot be requested or looked up in any form (L0127).
- **Conflict:** the overview says the School dashboard shows the "full list of linked students" (L0029). See §8.

### School account (Tài khoản School / nhà trường)
- **Meaning:** a special account for official school information. Exactly one per school (L0128).
- **Creation:** must be issued (cấp), i.e. not self-registered. Created with the person in charge's registered email, usually together with a Student account (L0129).
- **User:** the school's air-pollution person in charge (người phụ trách vấn đề ô nhiễm không khí) (L0128).
- **Can:**
  - Submit progress updates via "New Submission" on Page 2, item by item, partially, default "Chưa" (L0143, L0149–L0152).
  - Add difficulty notes, reason categories and descriptions (L0162–L0171).
  - Add an optional advice note (L0178).
  - Track submission count, approval status and pending updates on Page 1 (L0144, L0146).
  - Accept or refuse showing its email to a requester (L0128, L0133).
  - Per the overview only: see linked students, propose measures (L0029), and request support from nearby schools (L0031).
- **Limits:**
  - "Only two main functions, two pages" (L0142).
  - Should use the Student account for general interaction (L0130).
  - Feedback on Page 4 goes through the Student account (L0174).
- **Edge rule:** the School and Student portals may share the same email and password. They differ by entry portal and functions (L0141).

### Admin (ban quản lý website)
- Named as an account type (L0025).
- **Duties:**
  - Monitor the whole system.
  - Review, "in rotation", user opinions and school proposals for publication (L0030).
  - Receive submission notifications and approve them (L0080).
- **Creation:** not specified.
- **Relationship to the human teams in §7:** not mapped explicitly. Several board names are used interchangeably (see §8).

### Other actors (no account type defined)
- Editorial board (Ban Biên tập).
- Operations board (Ban Điều hành).
- Moderation team (Nhóm quản trị duyệt nội dung).
- Research team (nhóm nghiên cứu).
- Solution providers and experts, as Page 3 authors (L0032, L0095).
- Relevant agencies, UNDP Environment unit (L0193).

How providers and experts submit content is not specified.

---

## 5. Workflows

### W1. School progress update → approval → publication on the map
1. The school person in charge logs in through the School portal (L0141).
2. On Page 2 they click "New Submission" (L0149).
3. They update one or more of the six solution groups. Unfilled items stay "Chưa" (L0150–L0153).
4. For "Chưa" items they may add a difficulty note: reason categories and an optional description. This is manual today; a checklist button is planned (L0162–L0172).
5. For implemented items they may add an advice note (optional) (L0178).
6. On submit, admin is notified (L0080).
7. Admin / Operations Board / moderation team reviews it: plausibility, no serious errors, no abuse (L0080, L0147, L0195). The approver's name is inconsistent; see §8.
8. Once approved, the information is published on the Page 2 map (L0031, L0080, L0178). New successes may surface in Home "Key news" (L0059).
9. The school tracks counts, approval status and pending updates on its Page 1 dashboard (L0146).
10. Downstream:
    - Other schools contact it (L0179).
    - The Operations Board may invite an interview, leading to a Page 3 handbook article (L0179–L0183).
    - The Management Board and researchers use the difficulty data to offer support (L0172, L0176).

States: Draft/submitted → pending (not approved) → approved/published. A rejected state is not mentioned.

### W2. Contact-email request (Student → School)
1. A logged-in Student views a school on the Page 2 map (L0133).
2. They request the email of the school's person in charge, and must explain the reason in a note (L0090, L0133).
3. The School representative accepts or refuses (L0128, L0133).
4. If accepted, the email is shown to the requester (L0128). L0089 phrases it as clicking a "published" email.
5. If there is no contact "after some time" and the reason is legitimate, the Student submits Page 4 feedback to the Operations Board (L0133).
6. The Board verifies, then only helps forward the request. It cannot force the school to agree (L0133).

Not specified: how the school is notified of the request, any timeouts, or whether the requester is notified of a refusal.

### W3. Page 4 feedback handling
1. Any user (guest or logged-in) submits feedback in the lower half of Page 4 (L0033, L0103).
2. The Operations Board aggregates it, verifies it, classifies it and forwards it to the relevant groups (L0119).
3. If it does not violate community standards → accepted and posted at the top of Page 4 (L0101).
4. The Board contacts relevant agencies, resources, or schools that solved similar issues (L0101, L0119).
5. Branch A (not solvable now): reply to the user with acknowledgment, responsible unit, plan and ETA (L0121).
6. Branch B (solvable / partly solvable): act immediately (e.g., tarpaulin covering at a construction site). Unsolvable parts get a transparent reply as in A (L0122).
7. Unresolved parts are always recorded and may be compiled into research and proposals to public bodies (L0123).
8. The private reply is summarised as progress on the public Page 4 display (L0124).
9. Feedback is periodically aggregated (L0033) and may become expert articles (L0116). It is integrated with school difficulty data (L0176).

Not specified: how a guest receives a reply, and any rejection notice.

### W4. Reactions on Page 4 (and Page 3)
1. The user clicks "Opinion" on posted feedback (L0107).
2. They choose Support / Need / Innovate / Verify (L0108–L0111).
3. Effects:
   - Reactions increase an issue's weight (L0113).
   - Need → the Board aggregates similar needs and suggests connections or solutions (L0115).
   - Support → the Board may consult the user and, after verification, connect them to those in need (L0115).
4. Users can also share to social networks. There is no commenting (L0106, L0114).

Page 3 has generic "reaction icons" plus sharing (L0098). Whether it uses the same four options is not stated.

### W5. Handbook content production (Page 3)
- School volunteers, or the editorial board invites or interviews and rewrites → publish (L0094).
- Provider writes → editorial board moderates → published in a separate provider section behind a warning (L0095).
- Editorial board writes from third-party sources (L0096).
- Operations Board interviews successful schools → handbook (L0179–L0183).
- Operations Board compiles Page 4 feedback into articles (L0116).

### W6. Account provisioning
- The system issues a School account (one per school) and usually also a Student account, both on the person in charge's email (L0128–L0129).
- Others self-register Student accounts (L0129).
- On login, users are redirected to their role dashboard (L0027).

### W7. Solution-group maintenance
The solution groups can be edited on the site after consultation (L0068). Actor: not stated (presumably admin; inference).

---

## 6. Entities & data fields

| Entity | Attributes / values implied | Refs |
|---|---|---|
| User account (generic) | email, password, account type ∈ {student, school, admin}. Same email/password usable across School and Student portals. Notification channel (email / message). | L0025, L0141 |
| Student account | name, email, linked school, "etc." (all private, never displayed or searchable); notifications | L0127, L0028 |
| School account | one per school; person-in-charge email (consent-based disclosure); issued, not self-registered | L0128–L0129 |
| School | name; map location (point); registration with Hanoi Department of Education and Training; "minimal info" for display/connection (long-term); person in charge (contact email); list of linked Students (per L0029) | L0076, L0209, L0128, L0029 |
| Solution group (master list, editable) | (1) Response scenarios by pollution level; (2) Adaptive facilities; (3) AQ monitoring; (4) Periodic respiratory checks; (5) Mask-use guidance; (6) ENT-hygiene guidance | L0069–L0074, L0154–L0159, L0068 |
| School progress per solution group | progress level ∈ {bad, moyen, good, excellent} (L0078); default "Chưa" (L0152); also "implemented / not implemented / not updated" (L0083–L0084); note (advice or difficulty) | L0078, L0152, L0162–L0171, L0178 |
| Submission (update) | school, item(s) updated, note, difficulty reasons, description, approval status (pending/approved), submission count | L0146, L0149–L0172 |
| Difficulty reason (category) | Staffing, Information, Time, Facilities, Permits, Finance; free text | L0164–L0171 |
| AQI reading | value, date (daily, auto-updated); hourly per linked school (dashboard); colour band (green; yellow–orange; red–purple); child-oriented explanation text | L0043–L0048, L0135, L0208 |
| Health recommendation | text per pollution level (per school context) | L0136, L0139 |
| Response scenario | per pollution level; school-applicable; reference only | L0137–L0138 |
| Handbook article (Page 3) | author type ∈ {school, provider, expert, editorial board}; provider flag → separate section and warning; moderation status; references/sources; reactions; share | L0032, L0094–L0098, L0055 |
| Infographic | topic items (respiratory effects, sensitivity, vulnerable groups); source (from Page 3 or separate) | L0051–L0055 |
| Key-news item | type (school success / new handbook content / featured feedback); link target page | L0057–L0061 |
| Feedback (Page 4) | content (pollution cause or difficulty; may concern schools or the website); submitter (guest or account); moderation status (accepted if within community standards); classification; forwarding target unit; case type (not solvable now / solvable or partly); reply (acknowledgment, responsible unit, plan, ETA); public progress summary; unresolved-parts record; "featured" flag (home) | L0033, L0101, L0103, L0119–L0124, L0061 |
| Reaction | type ∈ {Support, Need, Innovate, Verify}; target (feedback; possibly article); contributes to issue weight | L0107–L0115 |
| Contact (email) request | requester (Student), target (School account), reason note (mandatory), decision (accept/refuse), timing for escalation | L0090, L0128, L0133 |
| Notification | per account; channel email / message; event (e.g., new school submission → admin) | L0025, L0080, L0028 |
| Share action | target (article/feedback), external social network | L0098, L0106 |

---

## 7. Operations & governance

| Team (Vietnamese name) | Size / conditions | Duties | Refs |
|---|---|---|---|
| Development team (Nhóm lập trình, phát triển web và sửa lỗi) | 1–3 people, part- or full-time, remote possible | UI, database, maintenance, feature upgrades, bug fixing; security awareness, UX, fast incident response | L0188–L0189 |
| Editorial team / Editorial Board (Nhóm Biên tập / Ban Biên tập) | 1–2 full-time; encouraged to live in Hanoi | Expert content, handbooks, experience articles, syntheses, popular info; "translate" expertise into plain language; invite and interview schools; moderate provider articles; write from third-party sources; diversify info by topic | L0094–L0097, L0190–L0191 |
| Operations team / Operations Board (Nhóm Điều hành / Ban Điều hành) | size not given | Policy, solutions, connections; match needs with resources. Receive, classify, verify and forward Page 4 feedback; publish acceptable feedback; reply with plan/ETA; act on solvable issues; record unresolved issues for research/policy; aggregate Need/Support reactions; compile articles. Approve school updates (L0144, L0147). Help forward contact requests. Interview successful schools. May work with the UNDP Vietnam Environment unit. "Operates" the heart (Page 2) and the brain (Page 4). | L0101, L0115–L0124, L0133, L0144, L0147, L0176, L0179, L0192–L0193 |
| Content-approval & school-update moderation team (Nhóm quản trị duyệt nội dung và kiểm duyệt cập nhật từ trường học) | may overlap with Editorial/Operations early; a separate function long-term | Approve school progress updates; check plausibility; prevent serious errors and abuse; protect the public map's credibility | L0194–L0195 |
| Research, survey & field-data support team (Nhóm hỗ trợ nghiên cứu, khảo sát…) | not needed fully at start; long-term; could draw on volunteers, research collaborators, interns, academic partners if run with UNDP | Aggregate feedback, field surveys, support interviews, record unresolved difficulties, turn observations into policy recommendations; with the Operations Board, combine Page 4 and School difficulty data | L0172, L0176, L0196–L0197 |
| Website Management Board / admin (Ban Quản lý website / admin) | — | Monitor system; review user opinions and school proposals in rotation; approve submissions; use difficulty data to contact schools | L0025, L0030, L0080, L0172 |
| UNDP Vietnam (proposed partner) | — | Legitimacy; content standardisation (Pages 1 and 3); evidence-based recommendations; SDG 3/11/13 linkage; resource connections; pilot design, impact criteria, usage monitoring, adjustment, scaling roadmap; turning data into reports and policy | L0273–L0308 |

**Other governance commitments:**
- Updates are not for ranking or assessing schools (L0160). Difficulty data is for support, not inspection (L0172).
- No comments, to prevent personal attacks (L0114).
- Provider content is segregated, moderated and labelled (L0095).
- Recommendations must not mislead, cause panic, or exceed the limits of community advice (L0215).
- Content needs expert validation before publication. AQI and infographic are held back for this reason (L0041, L0248).
- Required resources: server, staff, surveys/verification, communications, data security/backup (L0201–L0205, L0251–L0255).

---

## 8. Internal inconsistencies, ambiguities, gaps

1. **Page count and numbering conflict.**
   - L0025 says "four main functional pages, including the home page, matching four objective groups". The overview then lists Pages 0, 1, 2, 3, 4 (five; L0026–L0033), and there are five objectives, 0–4 (L0019–L0023).
   - Home is "Page 0" in the overview (L0026) but "Page 1" in the detailed guide (L0037), and Page 1 is also the dashboard (L0027, L0134, L0144).
   - Impact: ambiguous routing, navigation labels and objective-to-page traceability.
2. **AQI update frequency.** Objective 0 says real-time (L0019). Home says updated automatically daily (L0043). The Student dashboard says "daily" indices (L0028) but also "hourly" levels (L0135). Impact: unclear data-ingestion frequency.
3. **Core home content not yet publishable.** The AQI block and infographic are "not yet published" for lack of official data and expert advice (L0041). Yet Objective 0/1 (L0019–L0020) and the dashboard (L0135–L0137) rely on the same data and expertise, and their status is not stated. L0041's "Mục 1 và mục 2" are unnumbered headings, so the reference itself is ambiguous.
4. **School dashboard sees linked Students vs Student privacy.** L0029 lets schools "track the full list of linked students". L0127 says Student personal information, including linked school, is never displayed and cannot be requested or looked up in any form. This is a direct contradiction.
5. **School-account scope.**
   - L0029 lets schools "track, update, propose" measures and results.
   - L0031 lets School accounts request support from nearby schools.
   - L0142 limits the School account to only two functions (update on Page 2; track approval on Page 1).
   - L0090 restricts contact requests to Student accounts.
   - Impact: unclear permission matrix.
6. **Email "published" vs consent-gated.** L0089 has users "click the published (công bố) email". L0090, L0128 and L0133 make the email visible only on request with the representative's consent. L0089 also says "a user using an account" (any account), while L0090 says Student only.
7. **Approver identity.** School updates are approved by:
   - "admin" (L0080);
   - "management board" (L0031);
   - "Ban Điều hành" (L0144, L0147);
   - a separate "moderation team" (L0194–L0195).

   Difficulty data goes to the "Ban Quản lý website" (L0172). The admin account is "ban quản lý website" (L0025). How human boards map to the single "admin" account type is not defined, and there are no sub-roles (editor, moderator, operator).
8. **Missing approval mechanism.** L0147 promises the approval mechanism in the staffing section, but L0194–L0195 give only duties, with no steps, criteria, SLA or rejection handling. No "rejected" state or feedback to the school is defined anywhere.
9. **"Review in rotation" (luân phiên)** (L0030) is unexplained: rotation among admins, or periodic batches?
10. **Progress scale vs states.**
    - Four levels bad/moyen/good/excellent mix English and French (L0078).
    - The submission default is "Chưa" (L0152), and the view categories are "implemented / not implemented / not updated" (L0083–L0084). How "Chưa" and "not updated" map to the four levels is undefined.
    - The filter speaks of schools that "completed" groups (L0079); "completed" is undefined against the levels.
11. **"Not ranking" vs public quality levels.** L0160 says updates are not for assessing or ranking schools. Yet the public map shows per-school levels including "bad" (L0078), which is effectively a public rating.
12. **"Mandatory" sharing vs optional fields.** L0091 calls map sharing "mandatory" (in quotes) for schools. L0151 says not all fields are required and L0178 says notes are optional. Whether participation or any field is mandatory is unclear.
13. **Map population source.**
    - L0076: the map shows all schools registered with the Hanoi Department of Education and Training.
    - L0031: the map shows statuses "approved by the management board".
    - L0240: the team cannot access the official school list. L0209: it cannot build a standard school dataset without a reliable reference.
    - So the data source for the base map is unresolved.
14. **Page 4 submitter identity.** L0033 accepts feedback without login "as a student, teacher or admin", an odd role list (why admin?). L0174 says guests or schools via their Student account. Whether identity, contact details or a role selection is captured is unspecified.
15. **Replying to anonymous submitters.** L0121 requires a reply with plan and ETA to "the user", but guests can submit without login (L0033). No contact-capture field or delivery channel is defined.
16. **Undefined moderation policy.** "Community standards" (L0101) are not defined. "Periodic aggregation" (L0033) has no period. The escalation wait "after some time" (L0133) has no duration.
17. **Reaction semantics.**
    - "Verify" = "information is verified" (L0111), but any user can choose it and nothing says who verifies or what it means.
    - L0113 says users showing interest "typically choose Verify or Innovate", which mixes interest with verification.
    - There is no rule on one reaction per user, guest reactions, or how weight is calculated or used.
    - Page 3 "reaction icons" (L0098) are not said to be the same four options.
18. **Escalation through a public channel.** Unanswered private contact requests are escalated via Page 4 feedback (L0133), whose accepted items are shown publicly (L0103, L0124). Whether such escalations are public is unclear, and this may conflict with privacy expectations.
19. **Student–school linking undefined.** The dashboard depends on a "linked school" (L0028, L0135). There is no process for choosing or verifying the link, and no rule for parents with children in several schools or staff in several schools.
20. **Shared credentials across portals.** L0141 allows the same email and password for the School and Student portals, but L0129 implies two separate accounts. Whether these are one identity with two roles or two records is ambiguous, as is what happens when the person in charge changes.
21. **Notifications underspecified.** "Email or messages, .." (L0025): channels are open-ended and triggers are only partially stated (admin on submission, L0080). There are no notifications for: school on approval/rejection, school on email request, requester on decision, Page 4 submitter on reply.
22. **Personalisation basis.** The dashboard scenarios are personalised "based on school-provided information" (L0139) and "proposed by the school and system" (L0028), but no school data entry exists for scenarios or recommendations beyond the six-group progress form.
23. **Authorship and accounts for Page 3.** Providers, experts and editors author content (L0032, L0095–L0096), but there is no account type or submission path for them. Editorial staff are not an account type (only admin).
24. **"Official portal of Hanoi" claim vs legal reality.** Objective 4 aims to become "Hanoi's official portal" for reports (L0023). The document itself says the team has no legal standing or authority (L0231–L0234, L0238–L0241, L0265–L0270).
25. **Barrier lists differ slightly.** L0012 lists finance, staffing, information, facilities, administrative procedures. L0165–L0170 lists staffing, information, time, facilities, permits, finance. "Time" is new, and "administrative procedures" becomes "permits".
26. **Solution groups vs practices.** L0011 lists "installing air purifiers" as a measure. L0070 groups it under the generic "adaptive facilities" (inference). Objective 3's "air-quality barriers" (L0022) is not defined.
27. **Feedback scope includes "the web system"** (L0033): bug or usability reports are mixed into the public pollution-feedback page, with no separate channel.
28. **Overview vs detail drift.** Several capabilities appear only in the overview (L0027–L0031): admin dashboard, school "propose" measures, linked-student list, school-to-school support request. Missing details: the admin page layout, and how solution groups are edited (L0068).

---

## 9. Claims to verify

- L0009: UNDP Vietnam conducted Hanoi air-pollution research with UNV volunteers in July 2025, and the proposers took part (L0004).
- L0010: Children are the most affected group (immature respiratory systems, more outdoor time, dependence on school); "many medical and environmental studies".
- L0011: Hanoi schools already practise response scenarios, air purifiers, monitoring, periodic respiratory checks, mask and ENT-hygiene guidance ("field survey and multiple sources").
- L0012: Such solutions are mostly visible in international/private schools; public schools lack systematic strategies.
- L0019 / L0043 / L0135 / L0208: Availability of real-time, daily and hourly AQI data for Hanoi, and at school or near-school granularity. Sources and licensing are not stated.
- L0044–L0047: The green / yellow–orange / red–purple bands match an official AQI scheme. Which AQI standard (Vietnamese or other) is not stated.
- L0023: Feasibility and legality of becoming "Hanoi's official portal" for pollution reports.
- L0076: An accessible list of schools registered with the Hanoi Department of Education and Training, with locations, exists (contrast L0240).
- L0138: "There is currently no mandatory regulation or minimum standard" for school pollution-response scenarios.
- L0193: The existence and name of a UNDP Vietnam "Environment unit" (Phòng Môi trường).
- L0239: The agency named "Sở Tài nguyên và Môi trường" (Department of Natural Resources and Environment). Check its current name and status after administrative restructuring.
- L0283: The relevance of SDG 3, SDG 11, SDG 13.
- L0089: Feasibility of email obfuscation/encryption as anti-spam.
- L0122: The operations board's ability to get urgent measures (e.g., tarpaulin covering at construction sites) carried out by third parties.
- L0201: Infrastructure scale assumptions for "all schools in Hanoi".
- L0312: Hanoi air pollution is seasonal and recurring.
- L0319: "Soft policy" platforms are lower cost and highly impactful compared with infrastructure interventions.
- Legal/data-protection: handling Students' personal data, including minors (L0127). Publishing per-school status, including "bad" (L0078). Liability for public content (L0270). Applicable Vietnamese personal-data rules are not mentioned in the document.

---

## 10. Glossary (as used in this document)

| Term | Meaning in D1 | Ref |
|---|---|---|
| Hanoi Airconnect | Provisional name of the platform | L0009 |
| Student account (Tài khoản Student / Học sinh) | General-purpose public user account for anyone involved (pupils, teachers, staff, parents), not only pupils. Linked to a school. Personal data fully private. | L0025, L0127, L0132 |
| School account (Tài khoản School / nhà trường) | One issued account per school, used by the air-pollution person in charge for official updates and approval tracking. Email disclosable with consent. | L0128–L0130, L0142 |
| admin (ban quản lý website) | Website management account type; monitors and approves | L0025, L0030, L0080 |
| Người phụ trách (person in charge) | The school's designated air-pollution contact; holder of the School account | L0089, L0128–L0129 |
| Cổng School / Cổng Student (portals) | Separate login entry points; same credentials may be used | L0141 |
| Trang chủ / Home page | Guest landing page (called Page 0 in the overview, Page 1 in the guide) | L0026, L0037 |
| Dashboard | Role-specific landing page after login ("Page 1") | L0027, L0134 |
| Điểm tin chính (Key news) | Home section with teasers linking to Pages 2–4 | L0056–L0061 |
| Bản đồ cộng đồng trường học / Trang 2 | School community map with progress per solution group; the site's "heart" | L0031, L0064 |
| Nhóm giải pháp (solution groups) | The six editable categories schools report on | L0069–L0074 |
| bad / moyen / good / excellent | The four progress levels shown per school per solution group | L0078 |
| "Chưa" | Default "not yet" value for unfilled submission items | L0152 |
| New Submission | School-account action on Page 2 to submit progress | L0149 |
| note | Free-text field used for difficulty reports, advice, and contact-request reasons | L0133, L0163, L0178 |
| Sổ tay hướng dẫn / Trang 3 | Handbook of knowledge and implementation guides | L0032, L0092 |
| Ban Biên tập (Editorial Board) | Content team producing and moderating Page 3 | L0094–L0096, L0190 |
| Trang 4 / Ghi nhận phản hồi | Public feedback page on pollution causes and difficulties; the site's "brain" | L0033, L0099, L0118 |
| Ban Điều hành (Operations Board) | Team handling Page 4, connections, approvals, interviews | L0101, L0144, L0192 |
| Ban Quản lý website | Website management board (also used for admin) | L0025, L0172 |
| Opinion | Button opening the four functional reactions | L0107 |
| Support / Need / Innovate / Verify | Functional reactions: can help / also need help or empathise / interesting idea / information verified | L0108–L0111 |
| Tiêu chuẩn cộng đồng (community standards) | Undefined acceptance criteria for Page 4 feedback | L0101 |
| Hàng rào chất lượng không khí ("air-quality barrier") | Undefined term in Objective 3, presumably protective measures (inference) | L0022 |
| Kịch bản ứng phó (response scenario) | Pollution-level-based action plan; both a solution group and dashboard content | L0069, L0137 |
| UNV | UN Volunteers | L0004, L0009 |
| Sở GD&ĐT Hà Nội | Hanoi Department of Education and Training | L0076, L0239 |
| Chính sách mềm ("soft policy") | Low-cost, data-based platform interventions with wide impact | L0319 |
