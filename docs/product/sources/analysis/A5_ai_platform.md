# A5 — Requirements extraction: "HanoiAir Pollution AI Platform .docx" (D4)

Source: `scratchpad/src/D4_ai_platform.txt` (lines L0001–L0101, all read), embedded image `D4_ai_platform__image1.png` (viewed), prototype `https://v0-storymap-mvp-development.vercel.app/` (fetched 2026-11-23 into `scratchpad/web/v0_proto/` and read as data only; no code was run).
Convention: "L00xx" = line in D4. "Proto:" = observed on the live prototype, not stated in D4. Translations from Vietnamese are mine and marked "(tr.)".

---

## 1. Document profile

**Purpose.** A "Use Case Description Overview" (L0001) for a product named **AirConnect Hanoi**. It describes a cross-sector platform that connects facility managers of **schools, shopping malls and public spaces** in Hanoi so they can share air-pollution management practices, strategies and resources (L0003). It lists users, the problem, features (in priority order), benefits, implementation approach, success metrics and long-term vision. It ends with working notes in Vietnamese: open questions, reference sites and a meeting's next steps.

**Audience (inferred, not stated).** The English body reads like a pitch or concept brief for decision makers or partners. The Vietnamese tail (L0084–L0101) reads like internal working notes from the team and/or a technical scoping partner. It asks about stations, data formats, API cost, notification channels and phases. No author, owner or recipient is named.

**Structure outline.**

| Section (as written) | Lines | Notes |
|---|---|---|
| Title "# AirConnect Hanoi: Use Case Description Overview" | L0001 | H1 |
| Embedded image (prototype homepage screenshot) | L0002 | see §8 |
| Intro paragraph (product definition + prototype hyperlink) | L0003 | name hyperlinked to v0 prototype |
| "## Target Users" (unnumbered) | L0004–L0009 | 5 segments |
| "## Problem Statement" (unnumbered) | L0010–L0016 | 1 sentence + 5 bullet consequences |
| "## 3. Solution & Key Features (Sorted by priority)" | L0017–L0039 | 5 features × 3 sub-bullets; priority rule at L0039 |
| "## 4. Benefits for Target Users:" | L0040–L0057 | 4 groups (Edu, Commercial, Public, All) |
| "## 5. Implementation Approach" | L0058–L0074 | 4 workstreams × 3 bullets |
| "Success Metrics" (no heading markup / number) | L0075–L0081 | 6 metrics |
| "## 6. Long-term Vision" | L0082–L0083 | 1 paragraph |
| "## 7. Các câu hỏi cần trả lời" ("Questions to be answered", tr.) | L0084–L0093 | 9 open questions, Vietnamese |
| "Trang reference" ("Reference pages", tr.; no heading markup) | L0094–L0097 | 3 URLs |
| "Họp 7/8/2025" ("Meeting 7/8/2025", tr.) + "Next steps:" | L0098–L0101 | 2 action items, Vietnamese |

Numbering starts at "3." (L0017). "Target Users" and "Problem Statement" carry no numbers, though they are presumably sections 1–2.

**Version/date clues.**
- The file metadata is empty (D4 header line "METADATA:").
- The only explicit date is **"Họp 7/8/2025"** (L0098). In Vietnamese DD/MM convention this is most likely 7 August 2025, but the text does not settle it (it could be 8 July 2025). The document as a whole is therefore no older than that meeting, at least for the tail.
- The file name ("HanoiAir Pollution AI Platform", with a trailing space) differs from the in-document title ("AirConnect Hanoi: Use Case Description Overview").
- Prototype (Proto) clues: the footer says "© 2023 AirConnect Hanoi"; mock stories are dated Sep–Oct 2023; the forecast widget shows "May 21–25". These are mock values and do not date the document reliably.
- The English body is undated. There is no version number, author or change log.

**Relationship hints to the schools-only proposal (from this doc only).**
- The scope is explicitly cross-sector: schools, malls and public spaces (L0003, L0005–L0009, L0064 "all three sectors"). The schools-only scope does not appear anywhere in D4's text.
- The meeting note mentions **UNDP** and **MZC** (L0101). This ties D4 to the same stakeholder context as the UNDP-addressed proposals, but D4 never says it is a proposal to UNDP.
- **Proto:** the prototype's sub-pages (/stories, /stories/create, /map, /login) are branded **"SchoolAirConnect"**. Their copy and data are school-only: "Explore how schools across Hanoi…", "Register your school", a "School Type" filter and a map with 5 schools. Only the homepage and /register are cross-sector. So the prototype appears to be a school-focused build that was re-skinned to cross-sector on two pages. It may be an ancestor or sibling of the schools-only concept. This is an inference; direction (which came first) is not established.
- The Vietnamese open questions (L0085–L0093) are sector-neutral and technical. They apply equally to a schools-only platform.

---

## 2. Statement catalog

| ID | Ref | Type | Statement (faithful, atomic) | Priority signal |
|---|---|---|---|---|
| D4-001 | L0001 | Context | The document is titled "AirConnect Hanoi: Use Case Description Overview". | — |
| D4-002 | L0002 | Context | The document embeds an image, which is a screenshot of the prototype homepage (see §8). | — |
| D4-003 | L0003 | Context | The product name "AirConnect Hanoi" is hyperlinked to a prototype at https://v0-storymap-mvp-development.vercel.app/. | — |
| D4-004 | L0003 | Goal | AirConnect Hanoi is "a comprehensive digital platform". | — |
| D4-005 | L0003 | Stakeholder/User | The platform is designed to connect facility managers across schools, shopping malls, and public spaces in Hanoi. | — |
| D4-006 | L0003 | Goal | Purpose: to share best practices, strategies, and resources for managing air pollution. | — |
| D4-007 | L0003 | Goal | The platform facilitates cross-sector knowledge exchange. | — |
| D4-008 | L0003 | Goal | The platform facilitates collaborative problem-solving. | — |
| D4-009 | L0003 | Goal | The platform facilitates community-building. | — |
| D4-010 | L0003 | Goal | Ultimate aim: create healthier **indoor** environments throughout the city. | — |
| D4-011 | L0005 | Stakeholder/User | Target user "Educational Facility Managers": principals, administrators and facility managers from primary schools, secondary schools, high schools, universities and vocational institutions. | — |
| D4-012 | L0006 | Stakeholder/User | Target user "Commercial Space Managers": operations managers, facility directors and environmental health officers from shopping malls, retail centers, department stores and markets. | — |
| D4-013 | L0007 | Stakeholder/User | Target user "Public Facility Administrators": managers of libraries, community centers, government buildings, hospitals, transportation hubs and other public spaces. | — |
| D4-014 | L0008 | Stakeholder/User | Target user "Environmental Health Professionals": consultants, researchers and public health officials working on air quality issues. | — |
| D4-015 | L0009 | Stakeholder/User | Target user "Community Members": parents, shoppers and citizens concerned about air quality in public spaces. | — |
| D4-016 | L0011 | Problem | Hanoi faces significant air pollution challenges that affect indoor air quality across all public spaces. | — |
| D4-017 | L0011 | Context | Individual facilities already implement various solutions. | — |
| D4-018 | L0011 | Problem | Cross-sector knowledge sharing is limited. | — |
| D4-019 | L0012 | Problem | Result: duplicated efforts and inefficient resource allocation. | — |
| D4-020 | L0013 | Problem | Result: missed opportunities for adapting successful strategies across different facility types. | — |
| D4-021 | L0014 | Problem | Result: lack of coordinated response during severe pollution episodes. | — |
| D4-022 | L0015 | Problem | Result: inability to leverage collective purchasing power for air quality equipment. | — |
| D4-023 | L0016 | Problem | Result: limited data for understanding the effectiveness of different approaches in various contexts. | — |
| D4-024 | L0017 | Constraint | The key features are listed "Sorted by priority". | Order = priority |
| D4-025 | L0018 | Goal | The solution is "an integrated platform". | — |
| D4-026 | L0019–L0020 | Functional | Feature 1 (Cross-Sector Knowledge Repository): a searchable database of air quality management strategies. | Function 1, critical (L0039) |
| D4-027 | L0020 | Content/Editorial | Strategies in the repository are categorized by facility type. | Function 1, critical |
| D4-028 | L0021 | Content/Editorial | The repository contains success stories and case studies from schools, malls and public facilities. | Function 1, critical |
| D4-029 | L0022 | Content/Editorial | The repository contains implementation guides adapted for different facility contexts. | Function 1, critical |
| D4-030 | L0023–L0024 | Functional | Feature 2 (Interactive Facility Map): visualization of all participating facilities across Hanoi. | Function 2, critical (L0039) |
| D4-031 | L0025 | Data | The map has a real-time air quality data overlay. | Function 2, critical |
| D4-032 | L0025 | Functional | The map provides facility-specific insights. | Function 2, critical |
| D4-033 | L0026 | Functional | The map can be filtered by facility type. | Function 2, critical |
| D4-034 | L0026 | Functional | The map can be filtered by implemented strategies. | Function 2, critical |
| D4-035 | L0026 | Functional | The map can be filtered by air quality metrics. | Function 2, critical |
| D4-036 | L0027–L0028 | Functional | Feature 3 (Collaborative Community): discussion forums organized by facility type and by common challenges. | Function 3; deferrable (L0039) |
| D4-037 | L0029 | Functional | Cross-sector working groups for shared problems. | Function 3; deferrable |
| D4-038 | L0030 | Functional | Expert Q&A sessions featuring diverse facility managers. | Function 3; deferrable |
| D4-039 | L0030 | Functional | Webinars featuring diverse facility managers. | Function 3; deferrable |
| D4-040 | L0031–L0032 | Functional | Feature 4 (Resource Sharing Marketplace): bulk purchasing opportunities across facility types. | Function 4; deferrable |
| D4-041 | L0033 | Functional | Equipment lending and sharing programs. | Function 4; deferrable |
| D4-042 | L0034 | Functional | Vendor reviews and recommendations from different facility perspectives. | Function 4; deferrable |
| D4-043 | L0035–L0036 | AI/Analytics | Feature 5 (AI-Powered Insights): predictive air quality alerts customized by facility type and occupancy patterns. | Function 5 (lowest); deferrable |
| D4-044 | L0037 | AI/Analytics | A cross-sector recommendation engine that adapts successful strategies between facility types. | Function 5; deferrable |
| D4-045 | L0038 | AI/Analytics | Automated impact reports. | Function 5; deferrable |
| D4-046 | L0038 | AI/Analytics | Cross-facility benchmarking within the impact reports. | Function 5; deferrable |
| D4-047 | L0039 | Constraint | "Function 1 and 2 are the most critical for this website." | Highest |
| D4-048 | L0039 | Out-of-scope/Deferred | "If resources are limited, only do the above 2 first." Functions 3–5 are deferred if resources are limited. | Conditional deferral |
| D4-049 | L0042 | Goal | Benefit (Educational): access to commercial-grade solutions adapted for school budgets and contexts. | — |
| D4-050 | L0043 | Goal | Benefit (Educational): emergency partnerships with nearby malls during severe pollution events. | — |
| D4-051 | L0044 | Goal | Benefit (Educational): improved learning environments leading to better student health and academic performance. | — |
| D4-052 | L0046 | Goal | Benefit (Commercial): enhanced customer experience through improved air quality. | — |
| D4-053 | L0047 | Goal | Benefit (Commercial): reputation benefits from community partnerships with schools and public facilities. | — |
| D4-054 | L0048 | Goal | Benefit (Commercial): operational cost savings through shared resources and knowledge. | — |
| D4-055 | L0050 | Goal | Benefit (Public): cost-effective implementation of proven strategies from other sectors. | — |
| D4-056 | L0051 | Goal | Benefit (Public): increased public trust through transparent air quality management. | — |
| D4-057 | L0052 | Goal | Benefit (Public): better service to vulnerable populations during pollution events. | — |
| D4-058 | L0054 | Goal | Benefit (All): reduced implementation costs through shared learning and resources. | — |
| D4-059 | L0055 | Goal | Benefit (All): faster adoption of effective strategies through cross-sector validation. | — |
| D4-060 | L0056 | Goal | Benefit (All): stronger community relationships and collaborative problem-solving. | — |
| D4-061 | L0057 | Goal | Benefit (All): greater collective impact on Hanoi's air quality challenges. | — |
| D4-062 | L0059–L0060 | Non-functional | Platform development: user-friendly **web** interface. | — |
| D4-063 | L0060 | Functional | Platform development: **mobile** interface. | — |
| D4-064 | L0060 | Functional | Facility-specific dashboards. | — |
| D4-065 | L0061 | Non-functional | Secure data sharing protocols between different facility types. | — |
| D4-066 | L0062 | Integration/External API | Integration with existing air quality monitoring networks. | — |
| D4-067 | L0063–L0064 | Ops/Process | Community building: initial recruitment across all three sectors with targeted outreach. | — |
| D4-068 | L0065 | Ops/Process | Cross-sector onboarding workshops and training sessions. | — |
| D4-069 | L0066 | Ops/Process | Regular multi-facility meetups and knowledge exchange events. | — |
| D4-070 | L0067–L0068 | Content/Editorial | Content development: sector-specific and cross-sector best practice guides. | — |
| D4-071 | L0069 | Content/Editorial | Case studies highlighting successful adaptations between facility types. | — |
| D4-072 | L0070 | Content/Editorial | Expert-reviewed implementation resources for different facility contexts. Implies an expert review workflow. | — |
| D4-073 | L0071–L0072 | Ops/Process | Continuous improvement: regular user feedback collection from all facility types. | — |
| D4-074 | L0073 | Ops/Process | Data-driven platform enhancements based on usage patterns. Implies usage analytics. | — |
| D4-075 | L0074 | Ops/Process | Ongoing research partnerships to evaluate cross-sector impact. | — |
| D4-076 | L0076 | Success-metric | Number of registered facilities across each sector. | — |
| D4-077 | L0077 | Success-metric | Quantity and quality of cross-sector knowledge exchanges. | — |
| D4-078 | L0078 | Success-metric | Measurable improvements in indoor air quality across facility types. | — |
| D4-079 | L0079 | Success-metric | Cost savings achieved through collaborative purchasing and resource sharing. | — |
| D4-080 | L0080 | Success-metric | Number of successful strategy adaptations between different facility types. | — |
| D4-081 | L0081 | Success-metric | Community health impacts, particularly for vulnerable populations. | — |
| D4-082 | L0083 | Goal | Vision: a sustainable ecosystem where knowledge, resources and strategies flow freely between all types of public spaces in Hanoi. | Long-term |
| D4-083 | L0083 | Goal | Vision: healthier indoor environments citywide. | Long-term |
| D4-084 | L0083 | Goal | Vision: the platform serves as a model for cross-sector collaboration that can be replicated in other cities. | Long-term |
| D4-085 | L0085 | Open-question | (tr.) How many monitoring stations share data, and which ones (list)? | — |
| D4-086 | L0086 | Open-question | (tr.) What type of equipment do these stations use, and how do we interact with them to send/receive data? | — |
| D4-087 | L0087 | Open-question | (tr.) What is the data format of the monitoring systems? | — |
| D4-088 | L0088 | Open-question | (tr.) For open data (API): how is data obtained, at what frequency, and how many stations must be pulled? These relate to cost. | — |
| D4-089 | L0089 | Open-question | (tr.) What user types exist, and roughly how many units (users) will receive notifications or share information from the system? | — |
| D4-090 | L0090 | Open-question | (tr.) Which websites provide articles or knowledge about air pollution (list)? | — |
| D4-091 | L0091 | Open-question | (tr.) Which notification channel: email, Zalo, phone, or a mobile app? | — |
| D4-092 | L0092 | Open-question | (tr.) Besides open data sources, will the system connect to other external systems? | — |
| D4-093 | L0093 | Open-question | (tr.) Should the project be split into phases, and how? | — |
| D4-094 | L0094–L0095 | Context | Reference page: IQAir air-quality map (Vietnamese locale, zoom 6, centered lat 21.021938 / lng 105.81881 ≈ Hanoi). | — |
| D4-095 | L0096 | Context | Reference page: AQICN, Hanoi "US Embassy" station page (Vietnamese locale). | — |
| D4-096 | L0097 | Context | Reference page: aqi.in dashboard for Vietnam / Ha Noi / Hanoi. | — |
| D4-097 | L0098 | Ops/Process | A meeting was held on "7/8/2025". | — |
| D4-098 | L0100 | Ops/Process | Next step (tr.): need confirmation from "a Minh" about allocating resources to develop the platform. | Blocking (resourcing) |
| D4-099 | L0101 | Ops/Process | Next step (tr.): from MZC's side, determine what MZC needs UNDP to provide. | Blocking (partner inputs) |

**Row count: 99.**

---

## 3. Target users & benefits per segment

| Segment (L-ref) | Members as listed | Stated benefits |
|---|---|---|
| Educational Facility Managers (L0005) | Principals, administrators, facility managers; primary, secondary, high schools, universities, vocational institutions | L0042 commercial-grade solutions adapted for school budgets/contexts; L0043 emergency partnerships with nearby malls during severe pollution events; L0044 improved learning environments leading to better student health and academic performance |
| Commercial Space Managers (L0006) | Operations managers, facility directors, environmental health officers; shopping malls, retail centers, department stores, markets | L0046 enhanced customer experience via improved AQ; L0047 reputation benefits from community partnerships with schools/public facilities; L0048 operational cost savings via shared resources and knowledge |
| Public Facility Administrators (L0007) | Managers of libraries, community centers, government buildings, hospitals, transportation hubs, other public spaces | L0050 cost-effective implementation of proven strategies from other sectors; L0051 increased public trust via transparent AQ management; L0052 better service to vulnerable populations during pollution events |
| Environmental Health Professionals (L0008) | Consultants, researchers, public health officials | **No segment-specific benefits stated.** Only the "All Participants" list applies, if they count as participants. Their implied roles appear elsewhere: "Expert Q&A" (L0030), "Expert-reviewed" resources (L0070), "research partnerships" (L0074). |
| Community Members (L0009) | Parents, shoppers, citizens | **No segment-specific benefits stated.** There is no feature aimed at them, and no role, account type or permissions are defined. |
| All Participants (L0053) | — | L0054 reduced implementation costs; L0055 faster adoption via cross-sector validation; L0056 stronger community relationships and collaborative problem-solving; L0057 greater collective impact on Hanoi's AQ |

Note: the benefits section names three facility sectors. L0064 likewise says "all three sectors", while §Target Users lists five segments.

---

## 4. Feature areas

**Priority rule (L0017 + L0039).** Features are "Sorted by priority". "Function 1 and 2 are the most critical for this website. If resources are limited, only do the above 2 first." Functions are not explicitly numbered in the text. By list order, Function 1 is the Cross-Sector Knowledge Repository and Function 2 is the Interactive Facility Map. Functions 3–5 follow in descending priority, so the AI features are lowest.

1. **Cross-Sector Knowledge Repository** (L0019) — Priority 1, critical
   - Searchable database of air quality management strategies, categorized by facility type (L0020)
   - Success stories and case studies from schools, malls and public facilities (L0021)
   - Implementation guides adapted for different facility contexts (L0022)
2. **Interactive Facility Map** (L0023) — Priority 2, critical
   - Visualization of all participating facilities across Hanoi (L0024)
   - Real-time air quality data overlay with facility-specific insights (L0025)
   - Filtering by facility type, implemented strategies and air quality metrics (L0026)
3. **Collaborative Community** (L0027) — Priority 3, deferrable
   - Discussion forums organized by facility type and common challenges (L0028)
   - Cross-sector working groups for shared problems (L0029)
   - Expert Q&A sessions and webinars featuring diverse facility managers (L0030)
4. **Resource Sharing Marketplace** (L0031) — Priority 4, deferrable
   - Bulk purchasing opportunities across facility types (L0032)
   - Equipment lending and sharing programs (L0033)
   - Vendor reviews and recommendations from different facility perspectives (L0034)
5. **AI-Powered Insights** (L0035) — Priority 5 (lowest), deferrable
   - Predictive air quality alerts customized by facility type and occupancy patterns (L0036)
   - Cross-sector recommendation engine that adapts successful strategies between facility types (L0037)
   - Automated impact reports with cross-facility benchmarking (L0038)

Cross-cutting items from §5 that act as features: web and mobile interfaces, facility-specific dashboards (L0060), secure data-sharing protocols (L0061), and integration with AQ monitoring networks (L0062). They have no stated priority.

---

## 5. Implementation approach, success metrics, long-term vision

**Implementation approach (L0058–L0074)**, four workstreams, verbatim bullets:
- *Platform Development* (L0059): user-friendly web and mobile interfaces with facility-specific dashboards (L0060); secure data sharing protocols between different facility types (L0061); integration with existing air quality monitoring networks (L0062).
- *Community Building* (L0063): initial recruitment across all three sectors with targeted outreach (L0064); cross-sector onboarding workshops and training sessions (L0065); regular multi-facility meetups and knowledge exchange events (L0066).
- *Content Development* (L0067): sector-specific and cross-sector best practice guides (L0068); case studies highlighting successful adaptations between facility types (L0069); expert-reviewed implementation resources for different facility contexts (L0070).
- *Continuous Improvement* (L0071): regular user feedback collection from all facility types (L0072); data-driven platform enhancements based on usage patterns (L0073); ongoing research partnerships to evaluate cross-sector impact (L0074).

The section gives no timeline, phases, budget, team, technology stack, hosting or owner. Phasing is raised as open question L0093.

**Success metrics (L0075–L0081).** None has a target value, baseline, timeframe or measurement method.
1. Number of registered facilities across each sector (L0076)
2. Quantity and quality of cross-sector knowledge exchanges (L0077)
3. Measurable improvements in indoor air quality across facility types (L0078)
4. Cost savings achieved through collaborative purchasing and resource sharing (L0079)
5. Number of successful strategy adaptations between different facility types (L0080)
6. Community health impacts, particularly for vulnerable populations (L0081)

**Long-term vision (L0083).** A sustainable ecosystem where knowledge, resources and strategies flow freely between all types of public spaces in Hanoi, leading to healthier indoor environments citywide. The platform is to serve as a model for cross-sector collaboration on environmental health challenges, replicable in other cities with similar air quality issues.

---

## 6. Open questions (section 7, L0084–L0093)

Heading "Các câu hỏi cần trả lời" = "Questions that need to be answered" (tr.). None is answered in D4.

| # | Ref | Original (Vietnamese) | Translation (tr.) | Decision(s) it blocks |
|---|---|---|---|---|
| Q1 | L0085 | Số lượng, danh sách các trạm quan trắc chia sẻ dữ liệu? | How many monitoring stations share data, and which ones? | Data-source selection for the "real-time AQ overlay" (L0025); map coverage; cost (ties to Q4) |
| Q2 | L0086 | Loại thiết bị, phương thức tương tác truyền nhận dữ liệu từ các trạm quan trắc này ? | Type of equipment, and the method for sending/receiving data with these stations? | Integration architecture (push/pull, protocol) for L0062; whether facility-owned sensors are ingested |
| Q3 | L0087 | Định dạng dữ liệu của các hệ thống quan trắc? | Data format of the monitoring systems? | Data model / ingestion and normalization design |
| Q4 | L0088 | Liên quan đến sử dụng open data (API), cách lấy dữ liệu, tần suất , số lượng trạm quan trắc cần lấy sẽ liên quan chi phí? | For open data (API): retrieval method, frequency, and number of stations to pull, which all relate to cost? | Choice of open-data provider/API plan, polling frequency, budget; meaning of "real-time" |
| Q5 | L0089 | Loại người dùng, Số lượng ước tính các đơn vị (user) nhận thông báo, chia sẻ thông tin từ hệ thống ? | User types, and the estimated number of units (users) that receive notifications or share information from the system? | Role/permission model, account model (per facility vs per person), notification volume and cost, capacity sizing |
| Q6 | L0090 | Danh sách các website cung cấp các bài báo, kiến thức về ô nhiễm không khí ? | List of websites providing articles/knowledge on air pollution? | Content sourcing for the Knowledge Repository (Function 1); possible aggregation/crawling scope; licensing |
| Q7 | L0091 | Phương thức gửi thông báo: email, zalo, điện thoại hay thông qua ứng dụng mobile? | Notification channel: email, Zalo, phone, or via a mobile app? | Alerting design (L0036), whether a native mobile app is needed (L0060), third-party integrations (Zalo OA, SMS gateway) |
| Q8 | L0092 | Ngoài kết nối nguồn dữ liệu mở thì có kết nối hệ thống bên ngoài khác? | Besides open data sources, any connections to other external systems? | Integration scope (e.g., government systems, facility BMS/HVAC, partner systems) |
| Q9 | L0093 | Chia dự án ra các giai đoạn (phase) ? | Split the project into phases? | Roadmap/MVP definition. Partly pre-empted by L0039 (Functions 1–2 first if resources limited), but not formalized. |

Notifications (Q5, Q7) are prominent in the questions, but the body mentions alerts only under the lowest-priority Function 5 (L0036).

---

## 7. Meeting notes & stakeholders (L0098–L0101)

**Stated exactly:**
- L0098: "Họp 7/8/2025" (Meeting 7/8/2025).
- L0099: "Next steps:"
- L0100: "Cần confirmation từ a Minh về viêc phân bổ nguồn lực phát triển platform". (tr.) Need confirmation from "a Minh" about allocating resources for developing the platform. "viêc" is a typo for "việc".
- L0101: "Từ phía MZC thì cần gì từ UNDP cung cấp". (tr.) On MZC's side, what does MZC need UNDP to provide? This is phrased as an open item or question, not a decision.

**Stakeholders named:**
- **"a Minh"**: "a" is the standard Vietnamese abbreviation of "anh" (honorific for an older or senior male). The note implies a person with authority over, or a say in, resource allocation for platform development. The doc gives no surname, organization or role.
- **MZC**: an acronym that is never expanded. Its relationship to the platform (developer? implementing partner? team?) is not stated. It is positioned as a party that will receive inputs from UNDP.
- **UNDP**: named only as a party expected to provide something to MZC. What it will provide (data, funding, contacts, approvals) is unstated.

**Unknown / not stated:** meeting attendees; agenda; decisions taken; owners and deadlines for the next steps; who "a Minh" is or which organization he belongs to; what MZC stands for; UNDP's role (sponsor, client, partner); whether the meeting relates to this cross-sector concept or to a later school-only version; and whether the date is 7 August or 8 July 2025.

**Do not resolve:** the prototype's fictional story author "Nguyen Van Minh" (Proto) shares the given name "Minh". This is most likely coincidental mock data and should not be linked to "a Minh".

---

## 8. Image analysis (L0002, `D4_ai_platform__image1.png`)

**What it is.** A desktop browser screenshot (≈1470×880 px, no browser chrome) of the AirConnect Hanoi prototype homepage. It matches the live https://v0-storymap-mvp-development.vercel.app/ homepage fetched on 2026-11-23 (same text and layout).

**Full transcription, top to bottom:**
- **Header bar:** green map-pin icon + **"AirConnect Hanoi"** (bold). Centered nav: **Home · Stories · Map · Best Practices · Community**. Right side: outlined button **"Log in"** and solid black button **"Register Facility"**.
- **Hero (light mint gradient background):** small green pill badge with a sparkle icon, "**Now with AI-powered insights**". H1: "**Connecting Public Spaces for Cleaner Air in Hanoi**". Paragraph: "Join our community of facility managers from schools, shopping malls, and public spaces sharing best practices and strategies to manage air pollution and create healthier environments." Buttons: **"Join the Community"** (black, filled) and **"Explore Stories"** (outlined). To the right is a large grey rounded rectangle with a generic image icon, an **empty image placeholder** with no real visual.
- **Section:** H2 "**Serving All Public Spaces**", with subtitle "Connecting facility managers across different sectors to share air quality solutions".
- **Three cards with green line icons:**
  - School-building icon, "**Educational Institutions**": "Schools, universities, and educational centers protecting student health and learning environments."
  - Shopping-bag icon, "**Commercial Spaces**": "Shopping malls, retail centers, and commercial complexes ensuring customer comfort and health."
  - Office-building icon, "**Public Facilities**": "Libraries, community centers, government buildings, and other public spaces serving the community."

**Implications:**
- The image confirms the cross-sector framing (3 sectors) and the "facility manager community" positioning of D4 L0003.
- The **account model is facility-based** ("Register Facility"). Individual Community Members (L0009) have no visible entry point.
- **AI is marketed in the hero badge**, although D4 ranks AI-Powered Insights as the lowest-priority Function 5 (L0035, L0039). The messaging and the priority order conflict.
- The nav shows Stories, Map, Best Practices and Community, which map roughly to Functions 1, 2 and 3. Marketplace and AI have no nav entry.
- The placeholder hero image shows an early, unfinished MVP (v0-generated).
- Palette: green/emerald accent, black buttons, white/mint background. This is a possible early visual identity, not stated as a requirement.

---

## 9. Prototype analysis (v0 link)

**Fetch result.** Reachable (HTTP 200). It is a Next.js app generated with **v0.dev**: `<title>v0 App</title>`, meta description "Created with v0", meta generator "v0.dev", and deployment slug `v0-storymap-mvp-development`, suggesting an internal name "storymap MVP". Pages are mostly server-rendered, so text is readable. The map page is client-rendered ("Loading…"), and its mock data was read from the JS bundle as text only. Leaflet 1.9.4 CSS is loaded, so the map library is Leaflet.

**Route status:**

| Route | Status | Branding |
|---|---|---|
| `/` | 200 | AirConnect Hanoi (cross-sector) |
| `/register` | 200 | AirConnect Hanoi (cross-sector) |
| `/stories` | 200 | **SchoolAirConnect** (schools-only) |
| `/stories/create` | 200 | **SchoolAirConnect** |
| `/map` | 200 (client-rendered) | **SchoolAirConnect** |
| `/login` | 200 | school wording ("Log in to access your school's account", "Register your school") |
| `/best-practices`, `/community`, `/alerts`, `/facilities/schools`, `/facilities/malls`, `/facilities/public`, `/resources/faq`, `/stories/1`…`/stories/6`, `/forgot-password`, `/privacy`, `/terms` | 404 | — |

**Homepage (`/`).** All content is mock data.
- Hero and sector cards as in §8.
- **Dismissible alert banner:** "Air Quality Alert: Unhealthy (AQI: 156) · AI-Enhanced · Current air quality in Hanoi is Unhealthy (AQI: 156). Schools should consider keeping students indoors during breaks and physical education classes. Updated 30 minutes ago".
- **"AI-Powered Cross-Sector Insights"** with three tabs: Predictive Air Quality Alerts, Cross-Sector Recommendations, Automated Impact Reports. These match D4 L0036–L0038 one-to-one.
  - *Predictions tab:* "AI-Powered Air Quality Forecast: Our AI analyzes weather patterns, traffic data, and occupancy patterns…". It shows a "Multi-Facility Air Quality Alert: Tomorrow", with AQI predicted to reach Unhealthy (151–200) from 2–6 PM due to traffic and wind. Per-sector actions: Schools "Reschedule outdoor activities, activate air purifiers"; Malls "Increase HVAC filtration, notify food court vendors"; Public Facilities "Consider reduced capacity, enhance ventilation". A 5-day forecast runs May 21–25 (AQI 95/165/135/85/65), followed by a "Set Up Facility-Specific Alerts" button. "How It Works" lists: Multi-Source Data ("government sensors, facility monitors, weather services, and occupancy patterns"), Facility-Type Learning and Cross-Sector Insights. Testimonial: "Operations Manager, Vincom Center".
  - *Recommendations tab (in bundle):* "Portable Air Purifier Network — Adapted from successful mall implementations for your school". Other recommendations, each with a match % and source sector: "Mall-Inspired HVAC Scheduling" (82%, mall), "Public Library's Quiet Zone Air Management" (78%, public) and "Emergency Response Partnerships" (75%, collaboration). Also "Adaptation Intelligence", "estimates success rates" and a "View Cross-Sector Implementation Guide" button. Testimonial attributed to "Facility Manager, Hanoi Public Library" (energy costs −25%).
  - *Reports tab (in bundle):* "Multi-Facility Air Quality Impact Report", with benchmarking "vs. Schools / vs. Malls / vs. Public Facilities / vs. Similar Facilities", "Top 15%", "Top Performer", "Bulk Purchasing Consortium", "Emergency Response Partnership" ("…backup air quality support during 3 severe pollution episodes") and "Stakeholder Reports" ("reports for different audiences: parents, customers, or community members"). Testimonial attributed to "Operations Manager, Lotte Center Hanoi".
- **"Platform Overview" mock stats:** Registered Facilities 187; Cross-Sector Stories 342; Community Posts 698; Air Quality Impact 38% average indoor PM2.5 reduction.
- **"Featured Cross-Sector Stories"** (mock, Sep–Oct 2023): "How Our Mall's Air Filtration System Inspired Local Schools", "School-Mall Partnership: Emergency Air Quality Response" and "Bulk Purchasing Power: How 5 Facilities Cut Costs by 40%" (2 schools, 2 malls, 1 library).
- **"Key Features"** cards: Cross-Sector Sharing (Share a Story), Interactive Map (View Map), Community Forum (Join Discussions), Smart Alerts (Manage Alerts).
- **Footer:** Platform links; Facility Types (Schools & Universities, Shopping Malls, Public Buildings, FAQ); placeholder contact contact@airconnecthanoi.org, +84 123 456 789; "© 2023 AirConnect Hanoi".

**`/register` ("Register Your Facility")** is the most concrete requirements evidence.
- **Fields:** Facility Name; Facility Type; Specific Type (optional); Address (min 5 chars); District (required); Facility Size (required); Daily Occupancy (required); Facility Description (optional); Current Air Quality Practices (optional); Contact Name; Position (e.g., "Facility Manager, Operations Manager"); Email; Phone (min 10 chars); Password (min 8) + Confirm; Terms & Privacy checkbox.
- **Facility Type → subtypes:**
  - Educational Institution: Primary School, Secondary School, High School, University, Vocational School, Other
  - Commercial Space: Shopping Mall, Retail Center, Department Store, Market, **Food Court**, Other
  - Public Facility: Library, Community Center, Government Building, Hospital, Transportation Hub, Other

  These mirror D4 L0005–L0007 ("Food Court" is extra).
- **Size bands:** Small <1,000 m²; Medium 1,000–5,000; Large 5,000–20,000; Very Large >20,000.
- **Daily occupancy bands:** <100; 100–500; 500–2,000; >2,000 people.
- **District list:** 30 Hanoi districts/towns (Ba Dinh, Hoan Kiem, Hai Ba Trung, Dong Da, Cau Giay, Long Bien, Tay Ho, Hoang Mai, Thanh Xuan, Ha Dong, Bac Tu Liem, Nam Tu Liem, Son Tay, Ba Vi, Chuong My, Dan Phuong, Dong Anh, Gia Lam, Hoai Duc, Me Linh, My Duc, Phu Xuyen, Phuc Tho, Quoc Oai, Soc Son, Thach That, Thanh Oai, Thanh Tri, Thuong Tin, Ung Hoa).
- **Success message:** "Your account is now pending approval. We'll review your information and activate your account within 24 hours. You'll receive an email notification once your account is approved." This implies an **admin approval workflow and email notification**; neither is stated in D4.

**`/stories` ("Stories & Strategies", SchoolAirConnect).**
- "Explore how schools across Hanoi are managing air pollution…".
- Search box plus filters: Category, **School Type** (Public / Private / International) and Tags.
- Tabs: All Stories / Success Stories / How-To Guides / Questions.
- Popular tags: Air Filtration, Green Barriers, Monitoring, Community Engagement, Low-Cost Solutions, Education, Health Protocols.
- Six mock school stories, for example "How We Reduced Indoor Air Pollution by 40%", "Creating a Clean Air Zone Around Our School" and "Seeking Advice: Managing Air Quality with Limited Budget". Each shows like and comment counts, and the page has "Load More".

**`/stories/create` ("Share Your Story").**
- Fields: Title; Category (Success Story / How-To Guide / Question); Content; Images (PNG/JPG/JPEG, max 5 MB); Tags (at least one of 12: Air Filtration, Green Barriers, Monitoring, Low-Cost Solutions, Community Engagement, Education, Health Protocols, Indoor Activities, Urban Greening, Student Engagement, Budget Constraints, Physical Education); and "Allow comments" toggle.
- Confirmation: "Your story has been submitted and will be **reviewed by our team**". This implies a moderation workflow, which D4 does not state; D4 L0070 mentions only "expert-reviewed" resources.

**`/map` ("Interactive Map", SchoolAirConnect).**
- "Explore schools and air quality data across Hanoi". Search box "Search schools or locations".
- Filters: District (6 options: Ba Dinh, Hoan Kiem, Dong Da, Cau Giay, Tay Ho, all), School Type (Public/Private/International), Best Practices (Air Filtration, Green Barriers, Monitoring, Community Engagement…). There are "Map Layers" and "View School Profile" controls.
- Info text: "Current average AQI in Hanoi is 142 (Unhealthy for Sensitive Groups). Data updated every hour from monitoring stations."
- Five mock schools with coordinates, AQI and practices: Hanoi International School (Ba Dinh, AQI 85), Chu Van An High School (Tay Ho, 112), Marie Curie Secondary School (Dong Da, 96), Vietnam-Australia School (Cau Giay, 78), Hanoi Amsterdam High School (Cau Giay, 105).
- AQI colour scale in code: ≤50 green, ≤100 yellow, ≤150 orange, ≤200 red, >200 purple. Malls and public facilities are absent from the map.

**`/login`.** Email, password, "Remember me", "Forgot password?" (404), "Register your school".

**Summary of prototype implications.**
1. The prototype implements Function 1 (stories as the repository) and Function 2 (map) partially, with mock data, plus registration and login. The AI is a static mock-up.
2. Community (forum), Best Practices, Marketplace, Alerts and facility-type pages are absent (404).
3. Mixed branding (AirConnect Hanoi vs SchoolAirConnect) shows a schools-only version existed in the prototype lineage.
4. The prototype implies requirements not in D4: admin approval of facility accounts, story moderation, email notifications, a story taxonomy (3 categories, 12 tags), a school-type taxonomy, size and occupancy bands, and an hourly data refresh.
5. All stats, testimonials and named real venues (Vincom Center, Lotte Center Hanoi, Hanoi Public Library, real school names) are **mock** and must not be treated as facts or partners.

---

## 10. Scope differences vs a schools-only platform

These elements only make sense, or change meaning, in a cross-sector scope:

- Target users "Commercial Space Managers" (malls, retail centers, department stores, markets) (L0006).
- Target users "Public Facility Administrators" (libraries, community centers, government buildings, hospitals, transportation hubs) (L0007).
- Community Members framed as "parents, **shoppers**, and citizens… in public spaces" (L0009).
- Problem framing: "across all public spaces"; "cross-sector knowledge sharing"; "adapting… across different facility types" (L0011, L0013).
- "Inability to leverage collective purchasing power" (L0015). This could apply among schools alone, but D4 frames it as cross-type.
- Repository "categorized by facility type"; case studies "from schools, malls, and public facilities"; guides "adapted for different facility contexts" (L0020–L0022).
- Map "all participating facilities" with filtering **by facility type** (L0024, L0026).
- Forums "organized by facility type"; **cross-sector working groups**; webinars with "diverse facility managers" (L0028–L0030).
- **Resource Sharing Marketplace**: bulk purchasing **across facility types**, equipment lending/sharing, vendor reviews "from different facility perspectives" (L0031–L0034).
- AI alerts "customized by facility type and **occupancy patterns**"; a **cross-sector recommendation engine**; **cross-facility benchmarking** (L0036–L0038).
- School benefit "commercial-grade solutions adapted for school budgets" (L0042).
- School benefit "**emergency partnerships with nearby malls** during severe pollution events" (L0043).
- All Commercial Spaces benefits: customer experience, reputation, operational cost savings (L0046–L0048).
- All Public Facilities benefits: cross-sector proven strategies, public trust, vulnerable populations (L0050–L0052).
- "Faster adoption… through cross-sector validation" (L0055).
- "Secure data sharing protocols **between different facility types**" (L0061).
- "Initial recruitment across all **three sectors**"; "cross-sector onboarding"; "multi-facility meetups" (L0064–L0066).
- "Sector-specific and cross-sector" guides; "adaptations between facility types" (L0068–L0069).
- Feedback "from all facility types"; research partnerships "to evaluate cross-sector impact" (L0072, L0074).
- Metrics: facilities "across each sector"; "cross-sector knowledge exchanges"; IAQ "across facility types"; "collaborative purchasing"; "strategy adaptations between different facility types" (L0076–L0080).
- Vision: "all types of public spaces"; "model for cross-sector collaboration" (L0083).
- Proto: registration with Commercial/Public facility types, size/occupancy bands, mall/public mock stories and testimonials, per-sector alert actions (for example "notify food court vendors").

Elements that remain valid in a schools-only scope: searchable strategy repository, success stories, implementation guides, map with real-time AQ overlay, forums and expert Q&A, predictive alerts, impact reports, web/mobile, integration with monitoring networks, feedback loop, all nine open questions, the reference sites, and the meeting next steps.

---

## 11. Internal inconsistencies, ambiguities, gaps

1. **Naming.** The file is called "HanoiAir Pollution AI Platform"; the title is "AirConnect Hanoi: Use Case Description Overview" (L0001); the prototype sub-pages say "SchoolAirConnect" and the deployment slug says "storymap-mvp". The "AI Platform" file name conflicts with AI being lowest priority (L0035, L0039).
2. **Priority vs emphasis.** AI is the last and deferrable function (L0039), yet it is marketed in the prototype hero ("Now with AI-powered insights", image) and in the file name.
3. **"Function 1 and 2"** (L0039) relies on implicit numbering. The bullets at L0019–L0038 are unnumbered, and "the above 2" is informal. The most likely reading is Repository + Map, but it is not explicit.
4. **Section numbering gaps.** Sections 1–2 are unnumbered (L0004, L0010). "Success Metrics" (L0075) has no heading level or number. "Trang reference" and "Họp 7/8/2025" are unheaded appendices.
5. **Indoor vs outdoor.** The goals and metrics target **indoor** air quality (L0003, L0010–L0011, L0078, L0083). The data questions and reference sites cover only **outdoor ambient** monitoring stations (L0085–L0088, L0095–L0097). D4 states no requirement for indoor sensors or for facilities to report indoor readings, so it is unclear how L0078 would be measured.
6. **"Real-time" undefined** (L0025). There is no latency or refresh requirement. Q4 (L0088) says frequency drives cost. Proto says "updated every hour" and "Updated 30 minutes ago".
7. **"Integration with existing air quality monitoring networks"** (L0062) is unspecified. The questions at L0085–L0088 show the networks, formats and protocols are unknown.
8. **Occupancy patterns** are an input to AI alerts (L0036), but no occupancy data source is defined. Proto collects only a static "Daily Occupancy" band.
9. **User segments vs benefits.** Five segments (L0005–L0009), but benefits cover only three sectors plus "All" (L0041–L0057). Environmental Health Professionals and Community Members have no benefits, features, roles or onboarding. L0064 says "all three sectors".
10. **Roles and permissions absent.** There is no definition of who can post, moderate, review (the "expert-reviewed" process at L0070 has no reviewer role), approve facilities, run webinars or administer the marketplace. Q5 (L0089) asks for user types. Proto implies admin approval and story review.
11. **Web and mobile** (L0060). It is unclear whether "mobile interfaces" means a responsive web app or a native app; Q7 (L0091) lists "ứng dụng mobile" (mobile app) as an option.
12. **Notifications.** They are central in Q5 and Q7 but appear in the body only as AI predictive alerts (Function 5, deferrable). Basic, non-AI threshold alerts are not mentioned in Functions 1–2.
13. **"Secure data sharing protocols"** (L0061): what data is shared, by whom, under what privacy terms, and whether data is public or member-only are all unstated. There is no privacy or data-protection requirement.
14. **Marketplace (L0031–L0034).** Procurement legality (public schools and government buildings follow public-procurement rules), payment handling, liability for lent equipment, and vendor-review moderation and conflicts of interest are not addressed.
15. **Emergency partnerships with malls** (L0043). Operational, safety, liability and logistics aspects (moving students into malls) are not addressed. Proto expands this into "backup air purification space for the neighboring school's sensitive students".
16. **Success metrics** have no targets, baselines, time horizon, data sources or owners. "Quality of knowledge exchanges" (L0077) and "community health impacts" (L0081) lack an operational definition.
17. **No timeline, budget, team or tech stack.** Phasing is an open question (L0093). Resource allocation is pending confirmation from "a Minh" (L0100).
18. **Language and localization.** The body is English and the questions are Vietnamese. The platform's UI language(s) are unstated. Proto is English-only.
19. **Content sourcing.** The repository must hold strategies and case studies (L0020–L0022), but sources are open (Q6, L0090). The roles of user-generated vs curated vs external articles are undefined.
20. **Reference sites' role** (L0094–L0097): it is unclear whether they are design references, data sources or competitors. The label is just "Trang reference".
21. **Meeting date** "7/8/2025" is ambiguous (DD/MM vs MM/DD). "MZC" is unexpanded. "a Minh" is unidentified. UNDP's role is undefined (L0098–L0101).
22. **Prototype vs doc.** The map in Proto shows only schools, contradicting L0024 ("all participating facilities"). Proto pages 404 for Best Practices and Community. Proto contains no Marketplace at all.
23. **Hospitals and transportation hubs** are listed as target public facilities (L0007, Proto subtypes). Their indoor-air governance (medical/clinical standards) differs markedly; D4 does not acknowledge this.
24. **"Facility-specific dashboards"** (L0060) are not described anywhere else: no content or metrics are given.

---

## 12. Claims to verify externally (list only)

- Hanoi faces significant air pollution that affects indoor air quality across all public spaces (L0011).
- Cross-sector knowledge sharing among Hanoi facilities is currently limited, leading to duplicated efforts (L0011–L0012).
- Lack of coordinated response during severe pollution episodes (L0014).
- Facilities cannot currently leverage collective purchasing power for AQ equipment (L0015).
- Improved learning environments lead to better student health and academic performance (L0044).
- Existence and accessibility of "existing air quality monitoring networks" in Hanoi that the platform can integrate with (L0062).
- Data availability, API access, terms of use, licensing and cost of IQAir, AQICN and aqi.in (L0095–L0097), and of other open data sources (L0088).
- AQICN "US Embassy" Hanoi station page is current and active (L0096).
- Zalo as a feasible notification channel (business/OA API availability, cost) (L0091).
- Replicability of the model in other cities (L0083).
- Identity and role of "a Minh", meaning of "MZC", and UNDP's role (L0100–L0101).
- Meeting date interpretation "7/8/2025" (L0098).
- Proto: all statistics (187 facilities, 342 stories, 698 posts, 38% PM2.5 reduction, "40% cost cut", "25% energy cost reduction") are mock and unverified.
- Proto: named venues and schools (Vincom Center, Lotte Center Hanoi, Hanoi Public Library, Hanoi International School, Chu Van An, Marie Curie, Vietnam-Australia School, Hanoi Amsterdam) are used without evidence of participation or consent.
- Proto: currency of the 30-item Hanoi district list, given Vietnam's 2025 administrative restructuring.
- Proto: legality/appropriateness of using a ".org" contact domain (airconnecthanoi.org) that may not be owned.

---

## 13. Glossary

| Term | Meaning in D4 context |
|---|---|
| AirConnect Hanoi | Product name; cross-sector AQ knowledge/collaboration platform (L0001, L0003) |
| SchoolAirConnect | Branding on prototype sub-pages (Proto only); schools-only variant |
| Facility manager | Generic term for the people who manage schools, malls and public buildings; the core user (L0003) |
| Facility type / sector | The three sectors: Educational, Commercial, Public (L0005–L0007, L0064) |
| Cross-sector | Across facility types (school ↔ mall ↔ public facility) (passim) |
| Knowledge Repository | Function 1: searchable strategy database, case studies, guides (L0019–L0022) |
| Interactive Facility Map | Function 2: map of participating facilities with real-time AQ overlay and filters (L0023–L0026) |
| Collaborative Community | Function 3: forums, working groups, expert Q&A/webinars (L0027–L0030) |
| Resource Sharing Marketplace | Function 4: bulk purchasing, equipment lending, vendor reviews (L0031–L0034) |
| AI-Powered Insights | Function 5: predictive alerts, recommendation engine, impact reports/benchmarking (L0035–L0038) |
| Bulk purchasing | Collective procurement of AQ equipment across facilities (L0015, L0032, L0079) |
| Occupancy patterns | Usage/attendance data used to customize alerts (L0036); source undefined |
| Benchmarking | Comparing one facility's AQ performance with other facilities/types (L0038) |
| Severe pollution episode/event | High-pollution periods triggering coordinated response/emergency partnerships (L0014, L0043, L0052) |
| Vulnerable populations | Groups needing protection during pollution events; undefined (L0052, L0081) |
| AQI | Air Quality Index. Not used in D4's text; used on Proto and on the reference sites |
| PM2.5 | Fine particulate matter. Proto only ("indoor PM2.5 reduction") |
| Trạm quan trắc | (vi) Monitoring station (L0085–L0088) |
| Open data (API) | Publicly accessible AQ data via API (L0088) |
| Zalo | Vietnamese messaging app; candidate notification channel (L0091) |
| Phase (giai đoạn) | Project phase/stage (L0093) |
| Trang reference | (vi/en mix) "Reference pages" (L0094) |
| Họp | (vi) Meeting (L0098) |
| a Minh | "anh Minh", honorific reference to a man named Minh; unidentified (L0100) |
| MZC | Unexpanded acronym; organization/party in the next steps (L0101) |
| UNDP | United Nations Development Programme; expected to provide something to MZC (L0101) |
| IQAir / AQICN / aqi.in | Third-party AQ data/visualization websites listed as references (L0095–L0097) |
| v0 | Vercel's AI UI generator (v0.dev) used to build the prototype (Proto meta) |
