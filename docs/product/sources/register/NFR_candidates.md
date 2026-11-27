# NFR — Requirement candidates: non-functional requirements

Working input for the requirements register (area `NFR`, area 13, the last
area). Candidates only: nothing here is an agreed requirement and nothing here
decides between options. The collector gathers, cites, fact-checks and asks;
the product owner decides.

**Purpose.** Areas 1–12 (`ACC` … `ADM`) are Agreed. They route to `NFR` every
question about privacy and legal compliance, security, retention, hosting,
email delivery, labelling, accessibility, performance, availability, language,
operations, third-party terms and legal pages. This file (1) inventories those
routed questions and the decision consequences that point here, (2) lists every
source statement with a non-functional content, (3) lists the quality
requirements implied by agreed decisions and FRs, (4) records the
non-functional facts of the existing code and the gaps, (5) gives the results
of an external fact-check made on 2026-11-26, (6) asks the open questions,
grouped A–J, with options and a suggested default, (7) lists inconsistencies
between the agreed documents, and (8) states coverage and limits.

**Terms** follow `glossary.md` v1.6 (Approved): *account*, *general user*,
*role*, *school representative*, *staff*, *editor*, *moderator*, *operator*,
*administrator*, *visitor*, *pupil*, *partner*, *demonstrator*, *pilot*,
*sample data*, *participating school*, *school record*, *school situation*,
*solution group*, *group status*, *submission*, *review*, *review state*,
*verified*, *completion score*, *difficulty report*, *feedback report*,
*community standards*, *opinion*, *progress summary*, *article*,
*success story*, *help request*, *help offer*, *notification*, *alert*,
*linked school*, *daily recommendation*, *personal data*, *sensitive personal
data*, *aggregate figure*, *AQI*, *VN_AQI*, *US AQI*, *pollution level*,
*monitoring station*, *nearest station*, *official source*, *interim source*,
*ward / commune*. "Do not use" is respected: "Student / School account" →
*general user* / *school representative*; "admin / BQL / Ban Điều hành" →
*staff* or the precise role; "quận / huyện / district" → *ward / commune*;
"real-time" → *hourly* (quoted only when a source or the code says it);
"official portal" → *AirConnect Hanoi* (independent platform). Source words
are quoted where the wording matters: "an toàn dữ liệu" (data safety),
"bảo mật" (security), "sao lưu" (backup), "tư cách pháp nhân" (legal
standing), "mã hóa email để chống spam" (encrypt email against spam).

**Source standing** (`sources/README.md`, owner rulings 2026-11-23):
- **D2 Part C** (`D2:L0274–end`) is the **baseline**. D1 = Part C + yellow
  edits. D1 lines equal to Part C are cited "D1:Lnnnn = D2:Lmmmm (baseline)";
  every pair below was matched by text (the offset varies, +265 to +267).
- **D1 yellow edits are proposals only**, marked **(D1 proposal)**. In this
  area: `D1:L0019` (objective 0, "real-time" data platform), the role labels in
  `D1:L0025`, `D1:L0029` (school dashboard lists linked pupils). The words
  "bằng email hoặc tin nhắn,.." in `D1:L0025` are a D1-only unshaded addition
  (`A3` §2, lines 64–75).
- **D2 Part A** (`L0001–L0064`) earliest brainstorm; **Part B**
  (`L0065–L0273`) intermediate draft.
- **D3** is the baseline for data; its highlights mean priority (`A4` §1).
- **D4** is a superseded cross-sector vision (`DEC-001`); the **v0 prototype**
  (`A5` §9) is a UI reference only.
- **`A6`** (fact-check of 2026-11-23) holds external constraints; it is
  re-checked in §5 below.
- **Decisions override sources.** "V&S" = `vision-and-scope.md` Approved v1.5;
  "register" = `requirements-register.md` v0.2; "log" = `decision-log.md` v0.4.

**Local identifiers** (this file only): `M01`… moved-in items (§1);
`NFR-C01`… source candidates (§2); `NFR-D01`… implied requirements (§3);
`CF01`… code facts and `GAP-01`… gaps (§4); `F01`… fact-check results (§5);
`Q01`… open questions (§6; retention questions are the table in §6 C);
`INC-01`… inconsistencies (§7). IDs such as `MAP-Q19` or `HELP-C61` point to
the earlier candidate files.

Column "Versus decisions" uses *Consistent with X* / *Superseded by X* /
*No decision yet* (X = a DEC, CON or agreed FR). **Bold Inference** marks a
statement that rests on reasoning, not on a source or decision text.
"suggestion" marks an AI-assisted default: not a decision, not a
recommendation the owner must follow.

---

## 1. Inventory of questions moved to `NFR`

### 1a. Register rows and "Questions moved to other areas" (verified line by line)

| # | Register line | Section / row | Question routed to `NFR` | Answered in §6 |
|---|---|---|---|---|
| M01 | L0047 | Areas table, row 13 | Scope of `NFR`: "Privacy, security, sample-data labelling, accessibility, performance, language" | all |
| M02 | L0089 | FR-ACC-015 (8-character passwords) | Password storage and session security | Q20–Q24 |
| M03 | L0120 | FR-ACC-031 (deletion and anonymisation) | Retention and anonymisation rule | C (table), Q07 |
| M04 | L0149 | ACC §1.9 | Data controller, impact assessment, hosting location, retention, password storage, staff account protection, expected number of users (`D4:L0089`) | Q01, Q03, Q39, C, Q20–Q23, Q46 |
| M05 | L0276 | FR-SUB-007 (attachments) | File types, size, storage | Q27 |
| M06 | L0370 | FR-MAP-002 (OpenStreetMap + attribution) | Tile provider and its usage terms | Q62 |
| M07 | L0442 | MAP §4.8 | Mobile layout, accessibility of colours and statuses, performance, map tile provider terms | Q49–Q53, Q62 |
| M08 | L0443 | MAP §4.8 | Site-wide help or contact widget (`D2:L0011` reference layout) — `FBK`, `NFR` | Q17 |
| M09 | L0500 | FR-AQ-022 (hourly history) | Retention period of air-quality history | C, Q63 |
| M10 | L0540 | AQ §5.8 | Fetch strategy, quotas, API keys, history retention (`D3:L0015`, `D4:L0088`) | Q63, Q30, C |
| M11 | L0632 | HOME §6.8 | Footer, privacy notice, terms of use, data attribution on every page | Q14–Q16, Q06, Q64 |
| M12 | L0719 | HBK §7.8 | Media types, sizes, video hosting, alt text | Q27, Q49 |
| M13 | L0745 | FR-FBK-006 (photo check) | Photo types and sizes | Q27 |
| M14 | L0817 | FBK §8.8 | Photo types and sizes; retention of reports, emails and opinions | Q27, C |
| M15 | L0904 | DASH §9.8 | Retention of recommendations, alerts and notifications | C |
| M16 | L0974 | HELP §10.6 | Retention of requests, notes and acceptance records | C |
| M17 | L0998 | FR-NOTIF-006 (consent records) | Retention of opt-in / withdrawal records | C, Q04 |
| M18 | L1005 | FR-NOTIF-008 (sender) | Domain, provider and legal sender | Q32–Q33, Q13 |
| M19 | L1013 | FR-NOTIF-011 (account emails) | Link lifetime and single use | Q25 |
| M20 | L1082 | FR-NOTIF-045 (notification list) | Retention of list items | C |
| M21 | L1115 | NOTIF §11.14 | Domain, email provider, legal entity named as sender, hosting and cross-border transfer, privacy notice | Q32–Q33, Q01, Q09, Q39, Q06 |
| M22 | L1116 | NOTIF §11.14 | Lifetime and single use of verification, invitation and reset links; neutral answer to a reset request | Q25, Q26 |
| M23 | L1117 | NOTIF §11.14 | Rate limits on resends, resets, invitations and alert emails; protection against mail-bombing | Q26 |
| M24 | L1118 | NOTIF §11.14 | Bounces, retries, logs of sent messages; retention of notifications and consent records; volume and cost | Q35–Q38, C |
| M25 | L1206 | FR-ADM-040 (audit log) | Retention of the audit log | C |
| M26 | L1225 | FR-ADM-049 | Threshold for "frequent" email failures | Q36 |
| M27 | L1249 | ADM §12.11 | Retention of the audit log, analytics data, contact-form messages, closed reports and demonstration remnants | C |
| M28 | L1250 | ADM §12.11 | Staff account protection (two-factor sign-in, sessions, sign-out on role removal); plain-text passwords in the existing seed | Q22, Q23, Q29 |
| M29 | L1251 | ADM §12.11 | Technical monitoring (servers, errors); bounce handling; threshold for "frequent" email failures; security of CSV exports | Q42, Q35, Q36, Q28 |

### 1b. Decision consequences routed to `NFR`

| # | Log line | Decision | Text routed |
|---|---|---|---|
| M30 | L0757 | DEC-021 (deletion, suspension) | "Retention periods and the exact anonymisation rule are *to be specified* (area `NFR`)" |
| M31 | L0936 | DEC-034 (attachments) | "Allowed file types, size limits and storage are *to be specified* (area `NFR`)" |
| M32 | L1433 | DEC-100 (sender identity) | "Domain, email provider, the legal entity named as sender and the privacy notice → area `NFR`" |
| M33 | L1503 | DEC-110 (audit log) | "Retention → area `NFR`" |
| M34 | L1545 | DEC-116 (status page) | "Technical monitoring (servers, errors) → area `NFR`" |

### 1c. Decision text with an unrouted non-functional consequence

| # | Log line | Decision | Consequence |
|---|---|---|---|
| M35 | L0472, L0478–L0480 | DEC-002 | "no real end users"; "Legal and privacy rules are designed in now … even though no real personal data is processed yet" |
| M36 | L0593 | DEC-009 | Interim sources' terms apply: attribution, no redistribution of archives (AQICN), non-commercial use (IQAir) |
| M37 | L0628 | DEC-011 | "The exact minimum profile and consent wording are detailed issues for later" (profile closed by DEC-020; consent wording open) |
| M38 | L1027 | DEC-043 | Attribution to WAQI and the originating agency; no redistribution of archived data |
| M39 | L1076 | DEC-050 | WAQI notification is "a precondition for putting the demonstrator online" |
| M40 | L1360 | DEC-090 | Zalo and SMS "need a registered legal entity or partner, a budget and approved templates" |

### 1d. Earlier candidate-file items tagged `NFR` (not register rows)

| File:line | Item | Carried to |
|---|---|---|
| `ACC_candidates.md:105–107` | ACC-C53 security-aware team; C54 security / backup budget; C55 no legal entity, controller unresolved | NFR-C02, C04, C07; Q01 |
| `SCH_candidates.md:41`, `:134–135` | SCH-C04 sizing to all Hanoi schools; C67 legal entity; C68 data-security and backup costs | NFR-C03, C07, C04 |
| `MAP_candidates.md:70`, `:139`, `:154`, `:186`, `:238`, `:241`, `:246–248` | MAP-C18 reliable map at scale; C59 email obfuscation; C69 "Need help?" widget; C86 web + mobile; MAP-Q19 mobile; MAP-Q22 base map and tile terms; MAP-Q27 accessibility of statuses; MAP-Q28 performance; MAP-Q29 help widget | Q51, Q62, Q49, Q52, Q17 |
| `AQ_candidates.md:90`, `:281` | AQ-C24 token keys; AQ-Q21 fetching, quotas, keys | Q63, Q30 |
| `HOME_candidates.md:82`, `:138`, `:171`, `:186`, `:247`, `:253` | HOME-C03 plain language; C39 image-based infographic; C62 CMS; C72 prototype footer; HOME-Q15 CMS; HOME-Q21 footer and legal pages | Q54, Q49, Q14–Q16 |
| `HBK_candidates.md:135`, `:192`, `:222`, `:296`, `:298` | HBK-C24 third-party content licensing; C61 / C76 media; HBK-Q13 copyright of summaries; HBK-Q15 media types, sizes, alt text | Q66, Q27, Q49 |
| `FBK_candidates.md:106`, `:220`, `:230`, `:278`, `:301` | FBK-Q25 help widget; FBK-C63; C68 security costs; FBK-Q07 photos; FBK-Q30 retention | Q17, Q27, C |
| `DASH_candidates.md:207–208`, `:243`, `:319` | DASH-C57 number of users; C58 notification costs; C73 mobile; DASH-Q32 retention | Q46, Q51, C |
| `HELP_candidates.md:262–263`, `:319`, `:350`, `:352` | HELP-C61 email obfuscation; C62 security; D13 retention by analogy; HELP-Q18 spam limits; HELP-Q20 consent and retention | Q26, C, Q04 |
| `NOTIF_candidates.md:143`, `:169`, `:176`, `:214`, `:222`, `:236`, `:246`, `:253`, `:256`, `:262` | B25 operational notices; C19 infrastructure; C26 volume; D16 deletion; D24 email provider is a processor (cross-border); NOTIF-Q07 provider and data location; NOTIF-Q17 link lifetimes; NOTIF-Q24 list retention; NOTIF-Q27 volume and cost; NOTIF-Q33 notices | Q32–Q38, Q46, C, Q25 |
| `ADM_candidates.md:170`, `:178–180`, `:261`, `:286`, `:290`, `:327`, `:444`, `:453`, `:499`, `:511–513`, `:519–520` | ADM-C03 dev team; C11 server costs; C12 data safety; C13 legal standing; C64 engagement metrics (tracking); C79 secure data sharing; C83 number of users; D25 delivery failures; ADM-Q18 contact-form retention; ADM-Q22 invitation lifetime; ADM-Q48 view counting / cookies; ADM-Q55 bounce view; ADM-Q56 job failures; ADM-Q57 health page; ADM-Q58 staff account protection; ADM-Q59 retention | many (see §6) |

---

## 2. Source candidates

| ID | Statement (English, faithful) | Refs | Versus decisions | Notes |
|---|---|---|---|---|
| NFR-C01 | A general user's personal information — name, email, linked school, etc. — is never displayed, and there is no way to request or look it up in any form. | `D1:L0127` = `D2:L0392` (baseline), `D2:L0175` (B); A1 `D1-112` | Consistent with DEC-011, FR-ACC-011; exceptions by DEC-072, DEC-085 | Basis of the privacy requirements. "Never … in any form" is broader than the agreed exceptions (email exchange on help-request acceptance, FR-HELP-009; Need / Support connection, FR-FBK-018) — §7 INC-01. |
| NFR-C02 | The development team (1–3 people, part- or full-time, may work online) builds the interface and database, maintains and upgrades the system and fixes bugs; because the site has interaction, sign-in, account-based data updates and coordinates sensitive information ("điều phối thông tin nhạy cảm"), it needs security awareness, user-experience optimisation and a quick reaction when the system fails. | `D1:L0189` = `D2:L0454` (baseline); A1 `D1-162` | No decision yet | Sets the operating context: a very small, part-time team → simple operations, alerting, few moving parts (Q42, Q45). "Sensitive information" is not defined in the source. |
| NFR-C03 | Operating costs for the website and server must cover a large number of users, since the vision is all schools in Hanoi; the site is not static (sign-in, data updates, content review, interactive map, feedback and notification system), so infrastructure needs "are not small" for stable operation. | `D1:L0201` = `D2:L0466` (baseline), `D2:L0233` (B); A1 `D1-175` | No decision yet | Long-term scale: about 2,954 preschool + general schools (A6 Item 6a); demonstrator 30–60 schools (FR-ADM-028). Sizing → Q46, Q52. |
| NFR-C04 | Costs for data safety ("an toàn dữ liệu"), maintenance, backup ("sao lưu") and handling of technical risks are needed, because the platform receives user feedback, manages accounts and holds school data; they are "vital" for sustainability. | `D1:L0205` = `D2:L0470` (baseline); A1 `D1-179` | No decision yet | → backups (Q40), security (D). |
| NFR-C05 | Running the platform requires: server and maintenance costs; technical and operations staff; survey / verification costs; communication costs; costs of ensuring data safety and handling operating risks — beyond what a student team can sustain. Part B: maintaining the platform, field verification, surveys, operating the notification system and data security ("bảo mật dữ liệu") exceed the team's means. | `D1:L0250–L0256` (`L0251` = `D2:L0516`, `L0255` = `D2:L0520`, baseline), `D2:L0254` (B); A1 `D1-206` | No decision yet | Cost ceiling question (Q47). |
| NFR-C06 | To reach schools, receive public feedback, handle sensitive information, work with authorities and coordinate, the website needs legal standing and legitimacy; legal standing also concerns signing agreements, receiving funds, signing staff or technical-service contracts and bearing the liabilities of operating the platform. | `D1:L0232–L0234` = `D2:L0497–L0499` (baseline), `D2:L0238` (B heading); A1 `D1-196`–`D1-198` | Consistent with CON-004, DEC-003 | The controller question (Q01) and the hosting / email-provider contracts (Q39, Q32) depend on it. |
| NFR-C07 | The student team is not a legal subject able to operate long-term a platform that receives public feedback, shows information per school, processes account data and connects citizens with agencies; it cannot easily set up an official operating mechanism, sign agreements, receive funds, or "ensure legal liability when issues arise concerning data or public content". | `D1:L0265–L0270` = `D2:L0530–L0535` (baseline); A1 `D1-208` | Consistent with CON-004, DEC-003 | Liability for public content → Q13, Q18; for data → Q01. |
| NFR-C08 | The team has no authority to work officially with the Departments, to access the official school list or internal data, or to confirm or standardise information provided by schools. | `D1:L0237–L0241` (baseline; `L0239` names "Sở Tài nguyên và Môi trường", outdated, A6 X1) | Consistent with CON-004, FR-SUB-033 | Wording rule "never presented as certification" applies to all labels (NFR-D06). |
| NFR-C09 | The home is where users should start; its goal is that newcomers grasp things quickly and easily, without deep expertise ("nắm bắt nhanh – hiểu dễ – không cần kiến thức chuyên môn sâu"). | `D1:L0040` = `D2:L0307` (baseline), `D2:L0097` (B); A1 `D1-045`; = HOME-C03 | Consistent with DEC-004 | Plain-language criterion (Q54). |
| NFR-C10 | The handbook is expert-level but written in easy-to-read language with detailed instructions. | `D1:L0032` = `D2:L0299` (baseline); = HBK-C02 | Consistent with DEC-004 | Q54. |
| NFR-C11 | Infographic information is visual and easy to understand, relying on images, keywords and accessible messages. | `D1:L0055` = `D2:L0322` (baseline), `D2:L0110` (B); = HOME-C39 | Consistent with FR-HOME-016 ("text with illustrations") | Image-only content needs a text equivalent (Q49). |
| NFR-C12 | Updating information is "very simple" for a school. | `D1:L0148` = `D2:L0413` (baseline, heading) | No decision yet | Usability of "My school" forms; no measurable criterion in sources (Q54). |
| NFR-C13 | The AQI shown on entering the site is updated automatically every day. | `D1:L0043` = `D2:L0310` (baseline), `D2:L0100` (B) | Superseded by DEC-009, FR-AQ-008 (hourly) | Freshness requirement is hourly (NFR-D01). |
| NFR-C14 | Objective 0: build a platform to centralise and process "real-time" data on air pollution in Hanoi. | `D1:L0019` **(D1 proposal)** | Superseded by DEC-009, FR-AQ-013 | No "real-time" wording (glossary "Do not use"). |
| NFR-C15 | The site has account sign-in and an automatic per-account notification system "by email or messages, …". | `D1:L0025` (role labels = D1 proposal; "bằng email hoặc tin nhắn,.." unshaded D1-only), `D2:L0296` (baseline, without channels) | Superseded by DEC-090 (list + email) | Email delivery → E. |
| NFR-C16 | If the website is developed further, the team may consider encrypting the published email address to protect it against spam ("mã hóa email để chống spam"). | `D1:L0089` = `D2:L0356` (baseline), `D2:L0142` (B); = HELP-C61, MAP-C59 | No decision yet | Applies to public school general emails (FR-SCH-021) and revealed emails (FR-HELP-009). → Q26 (anti-scraping). |
| NFR-C17 | Only a signed-in user may request that the email of a school's person in charge be revealed, and only from a school, never another user's email. | `D2:L0357` (baseline), `D2:L0143` (B) | Superseded by DEC-084, DEC-085 | Kept for privacy context only. |
| NFR-C18 | Under articles, users can leave a reaction or share to other social networks. | `D1:L0098` = `D2:L0364` (baseline) | Consistent with FR-HBK-023 (copy link, Facebook, Zalo) | **Inference:** share buttons built with third-party SDKs would load trackers; plain share URLs do not (Q65). |
| NFR-C19 | After a feedback report is published, operators contact the relevant bodies "to reply quickly". | `D1:L0101` = `D2:L0367` (baseline) | Consistent with FR-FBK-022 (7-day target) | Service level, not a system quality. |
| NFR-C20 | The website can be used without signing in. | `D1:L0036` (baseline) | Consistent with FR-ACC-001 | Public pages must work without cookies other than strictly necessary ones (**Inference**, Q16). |
| NFR-C21 | Health and advice sections are not yet published because the team lacks official data and expert advice. | `D1:L0041` (baseline) | Consistent with CON-007, FR-HBK-013, FR-ADM-017 | Labelling (J). |
| NFR-C22 | The platform needs reliable, up-to-date information able to turn into action; AQI data must be stable enough to display; per-school personalisation needs more data. | `D1:L0207–L0208` (baseline) | Consistent with DEC-009 | Source / time labels and stale-data rules (NFR-D01, NFR-D05). |
| NFR-C23 | Legal, public-governance and administrative-procedure expertise is needed. | `D1:L0218` = `D2:L0483` (baseline) | No decision yet | Legal counsel for Q03, Q13 (**Inference**). |
| NFR-C24 | Data and feedback could be turned by UNDP into analysis reports, policy proposals, evidence and lessons. | `D1:L0301–L0307` (baseline) | Consistent with FR-FBK-029, FR-ADM-046 (aggregate, suppressed) | Data shared with partners: aggregate only. |
| NFR-C25 | The school dashboard can track the full list of linked pupils. | `D1:L0029` **(D1 proposal)** | Superseded by DEC-011 (Rejected) | — |
| NFR-C26 | Group 4 questionnaire: how the school classifies pupils' health information (sensitive pupils). | `D2:L0056` (A); A2 `D2A-070` | Consistent with DEC-011 (aggregate only) | Sensitive personal data must never be collected per pupil. |
| NFR-C27 | School situation includes the number of pupils sensitive to air pollution. | `D3:L0062` | Consistent with FR-SCH-020 (aggregate) | Small counts can identify a pupil; FR-SCH-019 keeps it staff-only; FR-ADM-046 suppresses < 5 in exports. |
| NFR-C28 | Updates from schools are verified by phone call or field survey before publication. | `D2:L0022` (A) | Consistent with FR-SUB-032 | Not NFR; listed for completeness of the accountability trail. |
| NFR-C29 | School and Student portals may use the same email and password. | `D1:L0141` = `D2:L0406` (baseline) | Superseded by DEC-010, FR-ACC-012 (one sign-in) | — |
| NFR-C30 | Update frequency of air-quality data: every 10–15 minutes. | `D3:L0017` | Superseded by DEC-009 (hourly) | — |
| NFR-C31 | Learn how to obtain the token key of each API; an API key from IQAir / AQICN is needed. | `D3:L0015`, `D3:L0026`; = AQ-C24 | No decision yet | API keys are secrets; kept server-side (Q30). |
| NFR-C32 | Store historical data for analysis and charts, to make short-term predictions. | `D3:L0027` | Consistent with DEC-046 (internal only); forecasting Deferred | Retention of AQ history (C) and AQICN archive clause (Q63). |
| NFR-C33 | Combine several sources with statistical methods for the most objective figure. | `D3:L0018` | Superseded by DEC-009 (Rejected) | — |
| NFR-C34 | School data sources: Department website or crawling; time to collect and verify; need for the Google Geocoding API. | `D3:L0038–L0040` | Superseded by FR-SCH-028 (no crawling), CON-005 (no Google Geocoding) | Third-party terms (A6 Item 12). |
| NFR-C35 | Help is given through a form rather than by messaging, "to limit spam". | `D3:L0090` (yellow) | Consistent with DEC-083, FR-HELP-007 | Anti-spam rule (Q26). |
| NFR-C36 | A daily cron job runs at 6:00 AM: collects current AQI and forecast, generates recommendations for all schools, sends notifications when the AQI exceeds a threshold. | `D3:L0097–L0100` | Superseded in part by DEC-079 (06:00 recommendation), DEC-080 / DEC-099 (hourly alert checks 06:00–18:00) | Scheduler reliability and time zone (NFR-D02, NFR-D03). |
| NFR-C37 | Success stories have illustrative images and video; the resource centre holds guidance documents as PDF and video. | `D3:L0104`, `D3:L0117`; = HBK-C61, C76 | Consistent with FR-HBK-016 (text, images, video) | Upload types, video hosting (Q27). |
| NFR-C38 | A CMS (Strapi, Contentful) may be used, or the content hard-coded at first. | `D3:L0114`; A6 Item 11 | Superseded by DEC-056 (own tools) | Maintainability (Q45). |
| NFR-C39 | Admin dashboard KPI: "user engagement metrics". | `D3:L0131` | Superseded by DEC-104, FR-ADM-045 (no behaviour tracking) | No analytics cookies (Q16). |
| NFR-C40 | moitruongthudo.vn ("web api") as a further source. | `D3:L0133` | Consistent with DEC-049 (via agreement) | A6 Item 3: no public API. |
| NFR-C41 | User-friendly web and mobile interfaces with facility-specific dashboards. | `D4:L0060`; A5 `D4-063`; = MAP-C86 | Facility scope superseded by DEC-001; mobile: No decision yet | Only source on mobile use (Q51). |
| NFR-C42 | Secure data-sharing protocols between facility types. | `D4:L0061`; A5 `D4-065`; = ADM-C79 | Superseded by DEC-001 | Generic security intent only. |
| NFR-C43 | Integration with existing air-quality monitoring networks. | `D4:L0062` | Consistent with DEC-009, DEC-049 | Interoperability: readings stored with source fields (FR-AQ-009). |
| NFR-C44 | Data-driven platform enhancements based on usage patterns. | `D4:L0073` | Conflicts with FR-ADM-045 (no behaviour tracking) | Superseded context (D4). |
| NFR-C45 | Open questions: open data (API), how to fetch, frequency and number of stations "will relate to cost"; types and estimated number of users receiving notifications; notification channels. | `D4:L0088`, `D4:L0089`, `D4:L0091`; A5 questions 4, 5, 7 | L0091 closed by DEC-090; L0088–L0089 No decision yet | Quotas (Q63), sizing (Q46). |
| NFR-C46 | Reference pages: IQAir map, AQICN "US Embassy" station page, aqi.in. | `D4:L0095–L0097` | AQICN consistent with DEC-043; IQAir rejected as primary | US Embassy feed stopped (A6 2b); aqi.in terms not checked (A6 §5 item 9). |
| NFR-C47 | v0 prototype (UI reference only): footer links "Privacy" and "Terms" (routes return 404), "© 2023 AirConnect Hanoi", placeholder contact `contact@airconnecthanoi.org`; sign-in with "Remember me" and "Forgot password?"; story images PNG / JPG / JPEG up to 5 MB; English-only interface. | `D4:L0003` (link); `A5` lines 299, 311, 334, 344, 405 | Not a requirement source | Ideas for Q14, Q23 ("remember me"), Q27 (5 MB). The domain `airconnecthanoi.org` is not known to be owned by the team (Q15). |
| NFR-C48 | The reference layout has a floating "Need help?" (Avez-vous besoin d'aide?) chat button. | `D2:L0011` (A, image); A2 `D2A-093`; = MAP-C69, FBK-C63 | No decision yet | Site-wide help widget (Q17). |
| NFR-C49 | The platform aims to become Hanoi's official portal for reports. | `D1:L0023` (baseline) | Superseded by DEC-003 | Legal status of the site (Q13). |

---

## 3. Decision-implied and FR-implied quality requirements

All rows are **Inference** unless the "Basis" column quotes a decision text.

| ID | Implied quality requirement | Basis | Notes |
|---|---|---|---|
| NFR-D01 | **Freshness and ingestion reliability.** Air-quality ingestion runs at least hourly; a value older than 2 hours is shown as out of date; administrators are told when the feed has failed for more than 3 hours. | FR-AQ-008, FR-AQ-020, FR-ADM-048, FR-ADM-049 | Needs a scheduler that survives redeploys and a single run per hour across replicas. |
| NFR-D02 | **Hanoi time everywhere.** Jobs and displays use Hanoi time (UTC+7, no daylight saving): 06:00 daily recommendation, hourly alert checks 06:00–18:00, alert emails dropped after 18:00, day-5 reminder, 14- and 30-day help-request timers, 24-hour open-session reminder, times of measurement. | FR-DASH-011, FR-DASH-018, FR-NOTIF-010, FR-NOTIF-033, FR-NOTIF-038, FR-HELP-011, FR-HELP-012, FR-ADM-034, FR-AQ-012 | Servers on Railway run in UTC by default (**Inference**, not checked). |
| NFR-D03 | **Exactly-once effects.** At most one alert email per threshold per user per day must hold across retries, restarts and several instances. | FR-NOTIF-031, FR-DASH-018 | Requires an idempotency record (also a retention item). |
| NFR-D04 | **Sample and draft labelling is visible, consistent and accessible** (text, not colour only), wherever the item appears: page, card, popup, email, export, shared-link preview. | SC-2; FR-SCH-026, FR-MAP-005, FR-HBK-013, FR-HBK-014, FR-FBK-031, FR-DASH-011, FR-ADM-036, FR-ADM-038, FR-ADM-044, FR-NOTIF-046, FR-HOME-007 | Label set in §6 J. |
| NFR-D05 | **Air-quality labelling**: every value shows source, index and time of measurement, and the provider's attribution, including in alert emails. | SC-3; FR-AQ-003, FR-AQ-006, FR-AQ-012, FR-NOTIF-030 | Q64. |
| NFR-D06 | **No claim of official status** in any interface text, email, page title or metadata. | DEC-003; CON-004; FR-MAP-004, FR-SUB-033, FR-FBK-026, FR-DASH-015, FR-NOTIF-008, FR-NOTIF-030 | Existing metadata describes "facility managers" (§4, gap GAP-14). |
| NFR-D07 | **Data minimisation by design**: profile limited to FR-ACC-009; date of birth never stored; "locate me" position never sent; no user-written text in emails or the audit log; no behaviour tracking; small cells suppressed. | FR-ACC-005, FR-ACC-009, FR-MAP-014, FR-NOTIF-007, FR-ADM-040, FR-ADM-045, FR-ADM-046 | Implies: no third-party analytics, logs without request bodies, error reports scrubbed (Q42). |
| NFR-D08 | **Personal data is not visible by URL or cache.** Unapproved attachments, staff-only notes, difficulty reports and demonstration-session data must not be reachable by guessing a file URL or from a shared cache. | FR-SUB-015, FR-SUB-020, FR-SCH-019, FR-ADM-036 (`DEC-107`) | Affects file storage (Q27) and page caching. |
| NFR-D09 | **Authorisation changes take effect at once**: a removed role, a suspension or a deletion stops access immediately and returns items to the queue. | FR-ACC-026, FR-ACC-030, FR-ADM-003, FR-NOTIF-014 | Existing 7-day tokens carry the role (§4, gap GAP-03). |
| NFR-D10 | **Server-side enforcement** of conflict of interest and of "last administrator". | FR-ACC-019, FR-ADM-004, FR-ADM-005, FR-ACC-020 | — |
| NFR-D11 | **Rate limits and anti-abuse** on feedback reports, contact form, sign-in, resends, resets, invitations, help requests and alert emails. | FR-FBK-030, FR-HELP-007, FR-NOTIF-031; register L1117 | Values: Q26. |
| NFR-D12 | **One-click unsubscribe without sign-in** needs a signed, unguessable token per recipient and email type; account and security emails carry none. | FR-NOTIF-003, FR-NOTIF-005; DEC-092 | Matches RFC 8058 (F18). |
| NFR-D13 | **Consent records are verifiable** (date, channel, wording, withdrawal) and kept long enough to prove consent. | FR-NOTIF-006; DEC-092; CON-001 | Decree 356 puts the burden of proof on the controller (F04). Conflicts with deletion on account erasure (§7 INC-08). |
| NFR-D14 | **Append-only audit log** that nobody can edit or delete. | FR-ADM-041 | Conflicts with "End and delete" of demonstration sessions (§7 INC-05). |
| NFR-D15 | **Complete deletion**, including files and notifications, on account deletion and on "End and delete"; backups are the remaining copy. | FR-ACC-031, FR-NOTIF-015, FR-NOTIF-047, FR-ADM-034 | Backup retention (Q40, C). |
| NFR-D16 | **Demonstrator email interlock**: emails can reach only team-controlled addresses. | FR-NOTIF-046; DEC-101 | A technical allow-list is the only way to make this testable (Q37). |
| NFR-D17 | **Uploads are safe**: allowed types, sizes and counts; images re-encoded and stripped of metadata (location in EXIF is sensitive data, F06); files scanned or at least type-checked; stored outside the app container. | FR-SUB-007, FR-FBK-003 (3 photos), FR-FBK-006, FR-HBK-016, FR-ADM-027 (spreadsheet) | Q27. |
| NFR-D18 | **CSV exports are safe and logged**: formula-injection escaping, UTF-8 encoding readable in spreadsheet software, small-cell suppression, export logged. | FR-ADM-046 | Q28. |
| NFR-D19 | **English interface with Vietnamese proper names**: UTF-8 throughout, Unicode normalisation, fonts with Vietnamese glyphs, `lang` marking of Vietnamese names for screen readers. | CON-006, DEC-012, FR-SCH-005, FR-NOTIF-009, FR-HBK-004 | Q57–Q59, Q49. |
| NFR-D20 | **Vietnamese user text** is accepted and displayed as written; length limits count characters, not bytes. | DEC-074, FR-FBK-007, FR-HELP-006 (1,000 characters) | Q59. |
| NFR-D21 | **Search without diacritics** (including đ / d) and A→Z sorting of Vietnamese names. | FR-MAP-011, FR-MAP-013, FR-HBK-005 | Q58. |
| NFR-D22 | **Mobile use**: parents and pupils open shared links from Facebook and Zalo on phones; the map, list and filters must work on small touch screens and in in-app browsers. | FR-HBK-023, FR-FBK-013, FR-MAP-014; `D4:L0060` | Q50, Q51. |
| NFR-D23 | **Accessible statuses and colours**: group statuses, completion score markers and pollution levels are conveyed by text or icon as well as colour; the list is an alternative to the map. | FR-MAP-006–FR-MAP-009, FR-AQ-004, FR-AQ-020 | Q49. |
| NFR-D24 | **Stable shareable URLs** for schools, articles, success stories and reports. | FR-MAP-019, FR-HBK-023, FR-FBK-013 | Indexing policy of the demonstrator (Q55). |
| NFR-D25 | **Go-live preconditions**: WAQI notified; fictitious seed data removed; legal pages published. | FR-AQ-007 (DEC-050), FR-ADM-039 | Q44. |
| NFR-D26 | **Operational visibility**: status page of feed, jobs and email failures; technical monitoring of servers and errors. | FR-ADM-048, FR-ADM-049; DEC-116 consequences | Q42. |
| NFR-D27 | **Expected volume**: demonstrator 30–60 schools, test accounts; long-term up to about 2,954 schools. | FR-ADM-028; V&S §4.2; A6 Item 6a; `D1:L0201` | Q46, Q52. |
| NFR-D28 | **Neutral responses** to password-reset and registration attempts (no account enumeration). | register L1116; FR-ACC-007 | Q26. |
| NFR-D29 | **Link expiry and single use** for verification, invitation and reset links; invitations visibly expire. | FR-NOTIF-011, FR-NOTIF-013, FR-ADM-024 | Q25. |
| NFR-D30 | **Versioned guidance texts** (previous versions kept) and history of submissions. | FR-ADM-016, FR-SUB-018 | Storage only; no personal data except author / reviewer ids. |
| NFR-D31 | **Privacy of moderator / operator identity** towards users. | FR-ADM-043 | Logs and emails must not expose staff names. |
| NFR-D32 | **Third-party requests are disclosed or avoided**: every external host the browser contacts (map tiles, icons, images, share buttons) receives the visitor's IP address. | **Inference** from CON-001; existing code (§4) | Q65, Q11. |

---

## 4. Existing code (facts only — not requirements)

Paths are relative to the repository root. Every line was opened.

### 4a. Facts

| # | Topic | Fact | Path:line |
|---|---|---|---|
| CF01 | Password hashing | bcrypt, cost 10 (`BCRYPT_SALT_ROUNDS = 10`); hashing at registration | `apps/backend/src/modules/auth/auth.service.ts:16`, `:147` |
| CF02 | Password check | Only `$2a$ / $2b$ / $2y$` hashes accepted | `apps/backend/src/modules/auth/auth.service.ts:33` |
| CF03 | Password policy | Registration: `@MinLength(8)`, no maximum, no composition or blocklist; sign-in DTOs only `@IsNotEmpty` | `apps/backend/src/modules/auth/dto/index.ts:32`, `:15`, `:20`, `:25` |
| CF04 | Collected fields | Registration requires first and last name, phone, birth date, sex, **health status** and school | `apps/backend/src/modules/auth/dto/index.ts:29–37` |
| CF05 | Health data stored | `health_status` column on the pupil-account entity | `apps/backend/src/entities/student.entity.ts:38` |
| CF06 | Tokens | One JWT access token, lifetime `JWT_EXPIRATION` default `7d`; secret `JWT_SECRET` minimum 8 characters; no refresh token, no revocation, no server-side sign-out | `apps/backend/src/config/env.validation.ts:30–31`; `apps/backend/src/modules/auth/auth.module.ts:26`; `apps/backend/src/modules/auth/auth.controller.ts:20–46` |
| CF07 | Role in token | `validate()` returns the role from the token payload, without a database lookup | `apps/backend/src/modules/auth/jwt.strategy.ts:24–37` |
| CF08 | Token transport | Bearer header only, expiry enforced | `apps/backend/src/modules/auth/jwt.strategy.ts:15–16` |
| CF09 | Client storage | Token, id, name, username in `localStorage`; token copied to a JavaScript-set cookie `auth_token` (`max-age` 7 days, `SameSite=Lax`, not `HttpOnly`, not `Secure`) | `apps/frontend/src/lib/auth.ts:42–47`, cleared `:53` |
| CF10 | Route guard | Next.js middleware only checks that a token cookie or header is present on `/dashboard/*` | `apps/frontend/src/middleware.ts:12–22`, `:28` |
| CF11 | Rate limits | Global throttler: `THROTTLE_TTL` 60 s, `THROTTLE_LIMIT` 100; Redis storage when `REDIS_URL` set, otherwise memory; applied globally | `apps/backend/src/app.module.ts:39–51`, `:72`; `apps/backend/src/config/env.validation.ts:42–43` |
| CF12 | Auth rate limit | `THROTTLE_AUTH = { ttl: 60_000, limit: 5 }` on the whole auth controller | `apps/backend/src/common/constants.ts:8`; `apps/backend/src/modules/auth/auth.controller.ts:16` |
| CF13 | Headers (API) | `helmet()` defaults; `compression()`; `trust proxy` in production | `apps/backend/src/main.ts:16`, `:17`, `:19–21` |
| CF14 | CORS | Origins from `CORS_ORIGINS` (comma list, default `http://localhost:3000`), `credentials: true` | `apps/backend/src/main.ts:23–31` |
| CF15 | Validation | Global `ValidationPipe` with `whitelist`, `forbidNonWhitelisted`, `transform`; no explicit body-size limit | `apps/backend/src/main.ts:36–42` |
| CF16 | API docs | Swagger at `/api/docs` outside production only | `apps/backend/src/main.ts:44–56` |
| CF17 | Headers (web) | `X-Frame-Options: DENY`, `nosniff`, `Referrer-Policy: strict-origin-when-cross-origin`, `Permissions-Policy: camera=(), microphone=(), geolocation=(self)`; no CSP, no HSTS set by the app | `apps/frontend/next.config.ts:4–9`, `:21–23` |
| CF18 | Remote images | `next/image` allows `images.unsplash.com` and `picsum.photos` | `apps/frontend/next.config.ts:15–20` |
| CF19 | Database TLS | TLS when the URL contains `sslmode=require`, `railway` or `rlwy`, or in production, with `rejectUnauthorized: false` | `apps/backend/src/config/database.config.ts:35–39`, `:49` |
| CF20 | Migrations | `synchronize: false`; migrations from `dist/migrations`; query logging on outside production | `apps/backend/src/config/database.config.ts:45–48` |
| CF21 | Migrations on deploy | Railway `preDeployCommand` runs migrations | `apps/backend/railway.toml:26` |
| CF22 | Seed | Bcrypt cost 10; refuses production without `--allow-production`; environment from `APP_ENV` → `RAILWAY_ENVIRONMENT_NAME` → `NODE_ENV` | `apps/backend/src/seed.ts:59`, `:167–174`, `:88–95` |
| CF23 | Seed passwords | Plain-text passwords in committed JSON, one per role pattern: `admin@##`, `school@##`, `student@##` | `apps/data/admins_data.json:6`; `apps/data/schools_data.json:9`; `apps/data/students_data.json:10` |
| CF24 | Seed admin vars | `SEED_ADMIN_EMAIL` / `SEED_ADMIN_PASSWORD` declared in `.env.example` | `.env.example:92–93` |
| CF25 | Logging / monitoring | `LOG_LEVEL` (pino planned), Sentry and Logtail variables declared, not wired in code | `.env.example:66`, `:80–83`, `:86` |
| CF26 | Errors | Global exception filter | `apps/backend/src/main.ts:35` |
| CF27 | Health checks | `GET /api/health`: database ping and Redis ping, not throttled; Railway health checks backend `/api/health`, frontend `/` | `apps/backend/src/modules/health/health.controller.ts:13`, `:21–28`; `apps/backend/railway.toml:19`; `apps/frontend/railway.toml:27` |
| CF28 | Restart policy | Production `ALWAYS` (10 retries), staging `ON_FAILURE`, `pr` 2 retries | `apps/backend/railway.toml:28–37` |
| CF29 | Environments | `staging` from branch `staging`, `production` from `main`, ephemeral `pr-*` per pull request | `README.md:54` |
| CF30 | Region | No Railway region declared in the repository | `apps/backend/railway.toml`, `apps/frontend/railway.toml` (whole files) |
| CF31 | Public URL | `https://airconnect-hanoi.up.railway.app` (Railway subdomain) | `apps/frontend/public/robots.txt:6`; `apps/frontend/src/app/sitemap.ts:3` |
| CF32 | Indexing | `robots.txt` allows all except `/dashboard/` and `/api/` | `apps/frontend/public/robots.txt:1–4` |
| CF33 | Local Redis | Persistence off in docker-compose | `docker-compose.yml:28` |
| CF34 | CI | Jobs lint, typecheck, build, test (`turbo run test`), OpenAPI drift (regenerates spec and types, fails on diff) | `.github/workflows/ci.yml:21`, `:34`, `:47`, `:60`, `:73–108` |
| CF35 | Code scanning | CodeQL `javascript-typescript` and `actions`, weekly | `.github/workflows/codeql.yml:22`, `:38–41` |
| CF36 | Secret scanning | gitleaks on full history | `.github/workflows/gitleaks.yml:16–19` |
| CF37 | Dependencies | Dependabot weekly (npm, Monday 06:00 Europe/Paris) | `.github/dependabot.yml:3–10` |
| CF38 | Tests | Backend `jest --passWithNoTests`; 0 `*.spec.ts` files under `apps/`; one scaffold e2e test; frontend has no test script | `apps/backend/package.json:19`; `apps/backend/test/app.e2e-spec.ts`; `apps/frontend/package.json:5–11` |
| CF39 | Language | `<html lang="en">`; no i18n library; hard-coded English strings (e.g. AQI labels "Good / Moderate / Unhealthy" with two thresholds only) | `apps/frontend/src/app/layout.tsx:15`; `apps/frontend/src/components/ui/AirQualityCard.tsx:10–14` |
| CF40 | Metadata | Site description "Collaborative platform for Hanoi facility managers to combat air pollution" | `apps/frontend/src/app/layout.tsx:6` |
| CF41 | Font | `'Inter'` declared in CSS, not loaded (no `@import`, no `next/font`), falls back to system fonts | `apps/frontend/src/app/globals.css:10` |
| CF42 | Map tiles | Leaflet `TileLayer` `https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png`, attribution `&copy; OpenStreetMap contributors` (no link); centre `[21.0285, 105.8542]`, zoom 12 | `apps/frontend/src/components/map/SchoolMap.tsx:23`, `:19`, `:22` |
| CF43 | Third-party assets | Marker icons loaded from `cdnjs.cloudflare.com` | `apps/frontend/src/components/map/SchoolMap.tsx:9–11` |
| CF44 | Air quality | No external AQ API; readings entered by school or admin accounts via `POST /api/air-quality` | `apps/backend/src/modules/air-quality/air-quality.controller.ts:48–50` |
| CF45 | Legal pages | Footer shows "Privacy Policy", "Terms of Service", "Contact" as non-link text; no such pages | `apps/frontend/src/components/layout/Footer.tsx:15–17` |
| CF46 | Absent | Email sending, file upload handling, scheduled jobs, audit log, soft delete / `updated_at`, retention jobs, 2FA, email verification, password reset, cookies or analytics, PWA | searched in `apps/` (code-audit sub-report, 2026-11-26) |

### 4b. Gaps against agreed FRs and the fact-check

| # | Gap | Against |
|---|---|---|
| GAP-01 | Health status, birth date, sex, phone collected and stored | DEC-011, DEC-019, DEC-020, FR-ACC-005, FR-ACC-009, SC-4 (CF04, CF05) |
| GAP-02 | No email verification, reset, sign-out on the server, single sign-in (three logins) | FR-ACC-006, FR-ACC-012–FR-ACC-014 (CF06) |
| GAP-03 | 7-day token with role inside; role removal or suspension not effective until expiry | FR-ACC-026, FR-ADM-003 (CF06, CF07) |
| GAP-04 | Token readable by JavaScript (localStorage, non-HttpOnly cookie) and no CSP on the web app | Security baseline (CF09, CF17) |
| GAP-05 | bcrypt cost 10 = OWASP minimum for a legacy algorithm (F19) | Q21 |
| GAP-06 | Plain-text shared passwords in committed seed files; first administrator not created at install | FR-ACC-020, FR-ADM-039, register L1250 (CF23) |
| GAP-07 | Rate limits per IP only; nothing per account or per email address | FR-FBK-030, register L1117 (CF11, CF12) |
| GAP-08 | No upload handling, storage or metadata stripping | FR-SUB-007, FR-FBK-003, FR-HBK-016 (CF46) |
| GAP-09 | No email service, domain, SPF / DKIM / DMARC | FR-NOTIF-001–FR-NOTIF-047 (CF46) |
| GAP-10 | No scheduler, no Hanoi-time handling, no AQ ingestion | FR-AQ-008, FR-DASH-011, FR-DASH-018 (CF44, CF46) |
| GAP-11 | No audit log, retention or deletion jobs | FR-ADM-040, FR-ACC-031 |
| GAP-12 | Monitoring variables present but unwired; no external uptime check | DEC-116 consequences (CF25) |
| GAP-13 | Tile URL uses `{s}.` subdomains; attribution without link to the copyright page | OSM tile policy (F15) (CF42) |
| GAP-14 | Site metadata names "facility managers"; footer has dead legal links | DEC-001, FR-HOME-010, M11 (CF40, CF45) |
| GAP-15 | No accessibility tooling or aria usage (code-audit sub-report: 0 `aria-*` / `role=` attributes, 7 `alt=`) | Q49 |
| GAP-16 | Tests pass vacuously (no backend unit tests) | Q45 (CF38) |
| GAP-17 | Public URL on a Railway subdomain and indexable | Q15, Q55 (CF31, CF32) |
| GAP-18 | Pollution-level labels: three bands with US-style names, not the six VN_AQI bands or the US EPA six categories | FR-AQ-004 (CF39) |

---

## 5. Fact-check results (accessed 2026-11-26)

Method: web research by two sub-agents plus re-reading A6; no personal data in
queries. Several official databases refused automated access
(thuvienphapluat.vn HTTP 403, vbpl.moj.gov.vn DNS failure); article numbers
from law-firm notes and article-by-article reproductions must be checked
against the official text before they are cited in a legal page.
Confidence: **High** = primary or vendor page read; **Medium** = reputable
secondary sources agree; **Low** = single source or inference.

| # | Topic | Finding | Consequence for AirConnect Hanoi | Sources | Confidence |
|---|---|---|---|---|---|
| F01 | PDP Law | Law No. **91/2025/QH15** on Personal Data Protection exists: adopted 26/06/2025, in force **01/01/2026** (Art. 38). Applies to Vietnamese agencies, organisations **and individuals**, and to foreign ones processing data of Vietnamese citizens. | CON-001 number and date confirmed. | https://hethongphapluat.com/luat-bao-ve-du-lieu-ca-nhan-2025 ; https://thuvienphapluat.vn/van-ban/Bo-may-hanh-chinh/Luat-Bao-ve-du-lieu-ca-nhan-2025-so-91-2025-QH15-625628.aspx | High |
| F02 | Decree 356 | **Decree 356/2025/ND-CP** dated 31/12/2025, in force 01/01/2026 (Art. 42), details the Law and replaces Decree 13/2023. | CON-001 confirmed. | EY alert Mar 2026: https://www.ey.com/content/dam/ey-unified-site/ey-com/vi-vn/technical/tax/documents/ey-vietnam-legal-alert-march-2026-decree-no356-2025-nd-cp-providing-detailed-guidance-for-implementation-of-personal-data-protection-law-viet.pdf ; https://luatvietnam.vn/dan-su/nghi-dinh-356-2025-nd-cp-quy-dinh-chi-tiet-luat-bao-ve-du-lieu-ca-nhan-422896-d1.html | High |
| F03 | Sanctions | **Decree 330/2026/ND-CP** exists: dated 19/08/2026, in force the same day, covers cybersecurity and PDP (PDP violations Arts. 39–71). Ceilings (PDP Law Art. 8): 3 billion VND general; 5 % of previous-year revenue for cross-border violations; individuals pay half the organisation rate. Examples (organisations): processing without valid consent up to 50 M VND; silence treated as consent 50–70 M; impact-assessment dossier not prepared / filed 20–30 M; cross-border dossier 30–50 M; late breach notice 50–70 M; no procedure for data-subject requests 10–20 M. Limitation period 1 year (Art. 3). A separate Decree 363/2026 (sanctions in the "data" field) was seen in a search snippet only. | CON-001 number confirmed. Fines for individuals (the team, F11) are half. The 1-year limitation period is a reference for keeping consent proof (C). | GV Lawyers: https://gvlawyers.com.vn/wp-content/uploads/2026/08/VN_Legal-alert_-PDP-under-Decree-No.-330.2026-1.pdf ; EY: https://www.ey.com/content/dam/ey-unified-site/ey-com/vi-vn/technical/tax/documents/ey-vn-decree-330-providing-sanctions-for-personal-data-protection.pdf ; VOV: https://vov.vn/chinh-tri/tu-1982026-tu-y-thu-thap-xu-ly-du-lieu-ca-nhan-bi-phat-toi-70-trieu-dong-post1326424.vov | High (existence, ceilings); Medium (individual amounts); Low (Decree 363) |
| F04 | Consent | Consent must be clear, specific, per purpose, verifiable (electronic allowed); silence is not consent (Law Art. 9). Withdrawal in writing or verifiable electronic form (Art. 10). Decree 356 Art. 6: website / app consent mechanisms allowed; pre-ticked boxes and confusing wording banned; the controller stores proof of time and content and bears the burden of proof; the person must be told when data is sensitive. Response times reported: withdrawal / restriction / objection 15 days, access / correction 10 days, deletion 20 days (extendable once). | FR-NOTIF-006 (consent records) is aligned; the same record is needed for the privacy notice at registration, help-request email exchange and Need / Support connections (Q04). Deletion within 20 days fits FR-ACC-029. | EY Decree 356 alert (above); hethongphapluat reproduction (above) | High (principles); Medium (deadlines) |
| F05 | Children | A child is under 16. Law Art. 24(2): the legal representative exercises the child's rights; the consent of **both the child (7+) and the representative** is required for processing that **publicises a child's private life or personal secrets**. Decree 330 Art. 60 fines processing children's data without the dual consent and without an age-verification procedure, read by EY as a broader duty. | DEC-013 (accounts from 16) avoids child accounts. Remaining exposure: visitors under 16 submitting feedback reports with an optional email or photos (FR-FBK-004, FR-FBK-003), and photos of pupils in attachments and success stories (moderated, FR-SUB-030, FR-HBK-011). CON-001's wording is the safe reading, not the literal text (§7 INC-06). | EY Decree 330 alert (above); A6 Item 8 | High (Art. 24); Medium (Decree 330 scope) |
| F06 | Sensitive data | Decree 356 Art. 4 lists sensitive data, including health status (in general), biometric and genetic data, sex life, political and religious views, criminal records, bank / card data, e-ID login credentials, ID card images, behavioural tracking on online services, and **location determined through positioning services**. | Glossary "sensitive personal data … including health" omits location (§7 INC-06). Photo EXIF GPS and device geolocation would likely count: "locate me" is already browser-only (FR-MAP-014); uploaded photos need metadata stripping (Q27). Free text (reports, help-request notes, difficulty descriptions) may contain health details: reminders exist (FR-FBK-005, FR-SUB-023, FR-HELP-006). | EY Decree 356 alert (above) | High |
| F07 | Impact-assessment dossiers | Processing impact assessment (Law Art. 21) and cross-border transfer impact assessment (Art. 20) are prepared by the controller and sent to the specialised PDP agency of the **Ministry of Public Security (A05, Department of Cybersecurity and High-Tech Crime Prevention)** within **60 days** of the first processing / transfer. "Cross-border transfer" explicitly includes using a platform or storage located abroad to process data collected in Vietnam. Updates every 6 months on a new purpose or party (Art. 22; Decree 356 Arts. 18–20). Reported change versus A6: the dossier is now **reviewed** (A05 decides within 15 days; 30 days to complete an incomplete dossier). | Hosting on Railway (any region, F21) and a foreign email provider make the platform a cross-border transferor once real personal data is processed. A6 said "filed"; the review step is new and unverified. | EY Decree 356 alert; A6 Item 8 | High (60 days, A05, foreign platform = transfer); Medium (review step, form numbers) |
| F08 | Exemptions | Law Art. 38(2): small enterprises and start-ups may skip Arts. 21, 22 and 33(2) for **5 years from 01/01/2026**; Art. 38(3): household businesses and micro-enterprises are exempt. Not available to anyone selling processing services, **directly processing sensitive data**, or processing data of a large number of people (Decree 356 Art. 41: 100,000 subjects). Art. 38(2) does **not** list Art. 20 (cross-border dossier). | The exemptions are written for registered enterprises / household businesses; **an informal student group is neither**, so it cannot rely on them as written (interpretation). Even a registered start-up would still need the cross-border dossier (probably). | EY Decree 356 alert; one commentary disagrees on Art. 20 (not cited) | High (text); Medium (Art. 20 scope; informal group) |
| F09 | Breach | Notify A05 **within 72 hours** of discovery when the breach may harm national security, public order, or people's life, health, honour or property (Law Art. 23(1)). For location or biometric data, also notify the persons concerned within 72 hours or announce publicly (Decree 356 Art. 29). Keep breach records at least 5 years. | A short breach runbook naming who acts is needed before any real personal data (Q08). | EY Decree 356 alert | High (72 h); Medium (Art. 29 detail) |
| F10 | DPO | Law Art. 33(2): designate a qualified data-protection unit or person, or hire a service provider; Decree 356: an in-house person needs a college degree, 2 years' experience and PDP training. Covered by the Art. 38 exemptions. | Without an exemption the team would need a qualified person or provider (Q12). | EY Decree 356 alert | High (duty); Medium (qualifications) |
| F11 | Controller when no legal entity | The Law applies to individuals; no exemption for personal or household purposes was found in the visible text (texts partly paywalled). The people who decide purposes and means are the controllers — here the team members as individuals; UNDP is a controller only if it decides purposes and means. A6 adds: UN privileges and immunities may change which law applies (open with UNDP Legal). | A named controller is needed for the privacy notice and the dossiers (Q01). | F01 sources; A6 Item 8, §5 item 5 | Medium |
| F12 | Decree 147 (online information) | **Decree 147/2024/ND-CP** (09/11/2024, in force 25/12/2024, replaces Decree 72/2013). No licence for specialised-service, internal and personal sites (Art. 24(2)); a general information website licence is needed only when a site publishes **aggregated content** republished from the press or from Party / state sources (Art. 24(3); Art. 3(17), 3(20)). A **social network** is a system letting users provide, exchange and share information (Art. 3(25)); licence at ≥ 10,000 visits / month averaged over 6 months or > 1,000 regular monthly users, otherwise a notification certificate (Art. 24(6)); both require a legally established entity in Vietnam (Art. 25). Social networks: remove illegal content within 24 hours of an authority's request; handle complaints within 48 hours; authenticate accounts by Vietnamese mobile number (Art. 27(3)(b)); accounts for users under 16 are registered by a parent (Art. 27(3)(a)); licensed sites need a ".vn" main domain and user data on servers with Vietnamese IP addresses (Art. 26(2), 27(2)(e)). Possible 2026 amendments and the change of competent ministry not verified. | The public feedback board (reports by anyone, public opinion counts) could fit the social-network definition in a public pilot; the team cannot obtain a licence or certificate without an entity. Handbook research / policy **summaries** with links (FR-HBK-004) are own content, not republication (interpretation). A closed demonstrator has no public users (Q13). | KPMG: https://assets.kpmg.com/content/dam/kpmg/vn/pdf/Legal-Update/2025/02/decree-147-on-internet-services-vi.pdf ; https://hethongphapluat.com/decree-no-147-2024-nd-cp-dated-november-9-2024-on-management-provision-and-use-of-internet-services-and-cyber-information | High (decree, types); Medium (thresholds, article numbers, 24 h); Low (2026 amendments) |
| F13 | Cybersecurity / localisation | **Cybersecurity Law 116/2025/QH15** (adopted 10/12/2025, in force 01/07/2026) replaces the 2018 Cybersecurity Law and the 2015 Network Information Security Law. **Decree 333/2026/ND-CP** (19/08/2026) details localisation: **domestic enterprises** providing telecom / internet / online services store users' personal information in Vietnam (account name, email, IPs, phone…) (Art. 19(2)); foreign enterprises only after a Minister of Public Security decision following unheeded requests (Art. 19(3), (6)); data kept ≥ 24 months from a request, system logs ≥ 12 months (Art. 20). Decree 53/2022 kept only for pending dossiers (Art. 31). Decree 333 Art. 16(2)(b) repeats mobile-number authentication for enterprises providing online services. | An informal non-commercial group is not an "enterprise", so localisation probably does not apply directly; it would once a Vietnamese company runs the platform. The PDP cross-border dossier applies anyway (F07). | Allen & Gledhill: https://www.allenandgledhill.com/mm/publication/articles/32083/s-new-cybersecurity-law-to-come-into-effect-1-july-2026 ; Official Gazette: https://congbaocdn.chinhphu.vn/180507251028987904/2026/9/4/470335-1787890927_v1_1788486330_signed.pdf | High (texts); Medium-Low (applicability) |
| F14 | Accessibility | **WCAG 2.2** is a W3C Recommendation (05/10/2023, updated 12/2024) and was published as **ISO/IEC 40500:2025**; WCAG 2.1 remains a valid Recommendation; 2.2 AA is a superset of 2.1 AA (except the removed 4.1.1). The UN requires its websites to meet **WCAG 2.1 AA** with enhanced text contrast; UN country-team guidance asks country websites for WCAG 2.1 AA. Vietnam: **Circular 26/2020/TT-BTTTT** (in force 01/01/2021) binds state bodies' portals and press; other organisations and individuals are only encouraged (Art. 5(2)); its appendix levels were seen in a summary only. | No legal obligation for this platform; a UNDP-facing demonstrator gains from meeting at least what the UN asks of its own sites (Q49). | https://www.w3.org/WAI/news/2025-10-21/wcag22-iso ; https://www.iso.org/standard/91029.html ; https://www.w3.org/TR/WCAG22/ ; https://www.un.org/en/webaccessibility ; https://www.undp.org/web-accessibility-undp ; https://caselaw.vn/van-ban-phap-luat/374305-thong-tu-so-26-2020-tt-btttt-ngay-23-09-2020-cua-bo-truong-bo-thong-tin-va-truyen-thong-quy-dinh-ve-viec-ap-dung-tieu-chuan-cong-nghe-ho-tro-nguoi-khuyet-tat-tiep-can-su-dung-san-pham-dich-vu-thong-tin-va-truyen-thong | High (WCAG, UN, Circular scope); Low (Circular appendix) |
| F15 | OSM tiles | OSMF tile policy: attribution visible on the map (e.g. "© OpenStreetMap contributors", linked to the copyright page, collapsible but findable); a valid **Referer** from web clients; honour caching headers; URL must be exactly `https://tile.openstreetmap.org/{z}/{x}/{y}.png`; **no** bulk download, pre-seeding, prefetch or offline mode; no SLA; access may be blocked without notice; commercial or donation-seeking services "may lose access at any time"; no numeric limit published. Free alternatives: MapTiler Free (5k sessions / 100k requests a month, non-commercial / prototyping, logo), Stadia Free (200k credits, no commercial use), CARTO basemaps (API key; 5M tile requests / month free for non-commercial, 1M commercial), Thunderforest Hobby (150k requests), Protomaps self-hosted extract (ODbL attribution only). | Existing code breaks two rules (subdomains, unlinked attribution) (GAP-13). Acceptable for a small demonstrator; a pilot needs a plan B (Q62). | https://operations.osmfoundation.org/policies/tiles/ ; https://osmfoundation.org/wiki/Licence/Attribution_Guidelines ; https://www.maptiler.com/cloud/pricing/ ; https://stadiamaps.com/pricing/ ; https://github.com/CartoDB/basemap-styles ; https://www.thunderforest.com/pricing/ ; https://docs.protomaps.com/basemaps/downloads | High (OSM, MapTiler, Stadia, Protomaps); Medium (CARTO, Thunderforest) |
| F16 | AQICN / WAQI | Re-verified A6 Item 2: attribution to the World Air Quality Index Project **and** the originating EPA is mandatory; default quota 1,000 requests / second; data **may not be redistributed as cached or archived data**; not to be sold or used in paid apps; for-profit public use needs agreement; **non-profits must notify by email beforehand**; data unvalidated; terms may change. The JSON API documentation page is script-rendered and was not readable (per-station `attributions` field: from knowledge). | Consistent with DEC-043, DEC-050, FR-AQ-006, FR-AQ-007. The team is neither a registered non-profit nor a for-profit corporation: the notification under DEC-050 should describe the project exactly (Q63). CSV export of AQ-derived figures to partners may count as redistribution (§7 INC-04). | https://aqicn.org/api/ | High (terms); Medium (attribution field) |
| F17 | IQAir | Community (free): 5 calls / min, 500 / day, 10,000 / month, city-level data; Startup 100 / min, 100k / day, 1M / month; Enterprise 1,000 / min. API attribution, caching and commercial rules **not found**; the shop terms (updated 2024-06-01) say "personal, non-commercial use only". A6 cited a different page (iqair.com/legal/terms-conditions, updated 14/07/2026). | No change: IQAir is rejected as primary (DEC-043). If ever used, written permission is needed. | https://www.iqair.com/air-pollution-data-api ; https://shop.iqair.com/pages/legal__terms-conditions | High (limits); Low (terms) |
| F18 | Email deliverability | Gmail (from 2024-02-01): **all senders** need SPF **or** DKIM, valid forward and reverse DNS, TLS, spam rate < 0.3 %, RFC 5322 format. **Bulk senders** (> 5,000 messages / day to Gmail): SPF **and** DKIM, DMARC (p=none accepted), From aligned with SPF or DKIM, **one-click unsubscribe (RFC 8058) for marketing and subscribed messages** plus a visible link, honoured within 48 hours; transactional mail (password reset, confirmations) exempt. Gmail "ramping up enforcement" from November 2025. Yahoo: same pattern, unsubscribes honoured within 2 days, "DMARC must pass" for bulk. | Volumes are far below 5,000 / day, but the all-sender rules apply, and a no-reply address "on the platform's domain" (FR-NOTIF-008) needs a domain the team controls (Q15). DEC-092 / FR-NOTIF-005 already match RFC 8058: alert emails are "subscribed messages" (List-Unsubscribe + List-Unsubscribe-Post headers); account and security emails need none (Q34). | https://support.google.com/a/answer/81126 ; https://support.google.com/a/answer/14229414 ; https://senders.yahooinc.com/best-practices/ | High (rules); Medium (alerts = subscribed messages) |
| F19 | Password storage | OWASP Password Storage Cheat Sheet: **Argon2id** preferred, minimum m = 19 MiB, t = 2, p = 1 (or equivalents); scrypt N = 2^17, r = 8, p = 1; **bcrypt** for legacy systems only, cost ≥ 10, input limited to 72 bytes (enforce a 72-byte maximum); PBKDF2-HMAC-SHA-256 600,000 iterations when FIPS is needed; optional pepper kept outside the database. | Existing bcrypt cost 10 is the minimum (GAP-05). | https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html | High |
| F20 | NIST SP 800-63B-4 | Final in **July 2025** (supersedes the 2017 / 2020 version). Passwords used as a **single factor SHALL be at least 15 characters**; used only within multi-factor, at least 8; a maximum of at least 64 SHOULD be allowed; **no composition rules**, **no periodic changes** (change on evidence of compromise); compare the whole password with a **blocklist** of common, expected and compromised values; allow password managers and autofill, SHOULD allow paste; limit consecutive failed attempts to at most 100. | FR-ACC-015 (≥ 8 characters, Should) is below NIST for single-factor accounts; it is consistent for staff if staff use two-factor sign-in (Q20, Q22). | https://pages.nist.gov/800-63-4/sp800-63b.html ; https://csrc.nist.gov/pubs/sp/800/63/b/4/final | High |
| F21 | Railway regions | Regions: US West (California, `us-west2`), US East (Virginia, `us-east4-eqdc4a`), EU West (Amsterdam, `europe-west4-drams3a`), **Southeast Asia (Singapore, `asia-southeast1-eqsg3a`)**; chosen per service (settings or config-as-code); default = account's preferred region; a volume follows its service, changing region with a volume means migration and downtime. Backups: daily (kept 6 days), weekly (27 days), monthly (89 days), manual; storage location not stated. DPA §9.1: "primary processing operations take place in the United States"; infrastructure on Google Cloud; backups "across multiple sites and regions"; SCCs for EEA transfers. No Vietnam region. | Any Railway region is outside Vietnam → cross-border transfer under the PDP Law (F07); Singapore is nearest for latency. The current services' region cannot be read from the repository (CF30) — owner to check the dashboard (Q39). | https://docs.railway.com/reference/deployment-regions ; https://docs.railway.com/reference/backups ; https://railway.com/legal/dpa | High (regions, backups, DPA text); Low (default region) |
| F22 | A6 deltas | Compared with A6 (2026-11-23): Items 1, 2, 8 confirmed; new: dossier review step (F07), exemptions not usable by an informal group (F08), Decree 147 social-network exposure (F12), OSM tile rules (F15), email sender rules (F18), password guidance (F19, F20), Railway DPA processing in the US (F21). A6 Item 7's "email + in-app + web push" was overridden by DEC-090 (web push Deferred). | — | A6 | — |

Not fact-checked in this pass (marked "not verified" where used): email
provider prices and regions, Vietnamese cloud providers, Core Web Vitals
thresholds (used from general knowledge: LCP ≤ 2.5 s, INP ≤ 200 ms,
CLS ≤ 0.1 at the 75th percentile), `.vn` domain registration rules, Decrees
343/2026 and 363/2026, CAPTCHA providers, Inter's Vietnamese glyph coverage.

---

## 6. Open questions for the product owner

"Now" = must be decided before the demonstrator goes online; "Pilot" = can be
deferred to the pilot decision (DEC-002), provided the demonstrator does not
process real people's data (Q02). Defaults are **suggestions**, not decisions.

### A. Privacy and legal

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q01 | **Who is the data controller?** The team has no legal entity (NFR-C06, NFR-C07). | (a) named team members as individuals; (b) a host organisation (university, NGO) by written agreement; (c) UNDP Vietnam (only if it decides purposes and means; privileges and immunities to check with UNDP Legal); (d) a company created by the team | (a) for the demonstrator, named in the privacy notice with a contact address; (b) or (c) before a pilot | Now (a); Pilot (b–d) | F11; CON-001; A6 §5 item 5; register L0149 |
| Q02 | **How much real personal data may the online demonstrator receive?** DEC-002 says "no real end users"; V&S §4.2 "Users: Test accounts only"; FR-NOTIF-046 forbids emails to anyone else; yet registration, the feedback form and the contact form are open to anyone (§7 INC-02). | (a) closed demonstrator: access protected (password or allow-list), registration and public forms limited to test accounts, not indexed; (b) public reading, all write forms limited to test accounts; (c) fully public | (a) or (b); revisit at the pilot | **Now** | DEC-002 (log L0472, L0478–L0480); V&S L0170; FR-FBK-001, FR-ACC-003, FR-FBK-027; F07, F12 |
| Q03 | **Impact-assessment and cross-border dossiers** (F07). | (a) prepare and file before any real personal data; (b) prepare internally now, file before the pilot after Vietnamese legal advice; (c) defer entirely to the pilot partner | (b), combined with Q02 (a) or (b) | Now (decide the gate); Pilot (file) | F07, F08; CON-001; register L0149 |
| Q04 | **Consent records.** Which consents are recorded, with which fields? Candidates: privacy notice accepted at registration (not pre-ticked); alert email opt-in / withdrawal (FR-NOTIF-006, decided); help-request acceptance = consent to email exchange (FR-HELP-009); Need / Support agreement (FR-FBK-018); visitor email and photos on a report (FR-FBK-004); contact form. | (a) record each with date, wording / notice version, channel; (b) only FR-NOTIF-006 | (a) | Now (design) | F04; DEC-092; FR-NOTIF-006 |
| Q05 | **Visitors under 16** may submit reports with an optional email and photos (FR-FBK-004 only advises). | (a) keep the advice only; (b) add "I am 16 or older, or a parent / teacher agreed" before the email and photo fields; (c) refuse email and photos without that confirmation | (b) | Pilot (Now if Q02 = c) | F05; DEC-013, DEC-067 |
| Q06 | **Privacy notice** content and language. Content: controller and contact, purposes, data list per form, legal basis (consent), recipients and processors (hosting, email provider, map tiles, other third-party hosts), cross-border transfer, retention (§C), rights and response times, complaints. Language: English only (DEC-012) or English + Vietnamese (needs a DEC refining DEC-012 for legal texts). | (a) English only; (b) English + Vietnamese for privacy notice and terms only; (c) Vietnamese authoritative | (b) — whether Vietnamese is legally required was **not verified** | Now | CON-001, CON-006; F04; register L0632, L1115 |
| Q07 | **Data-subject requests** (access, correction, deletion, withdrawal, objection). | (a) via the contact form, handled by administrators; (b) a dedicated address | (a), with the reported deadlines (10 / 15 / 20 days) | Pilot | F04; FR-ACC-029, FR-ADM-015 |
| Q08 | **Breach procedure** (72 hours to A05; persons concerned for location data). | (a) one-page runbook naming the responsible person and the steps; (b) none until the pilot | (a) — short, cheap | Now (short) | F09 |
| Q09 | **Cross-border transfer by processors**: Railway (US primary processing, F21) and the email provider (Q32). | (a) accept and disclose; (b) prefer providers with a Vietnam presence for a pilot (not checked) | (a) for the demonstrator; decide again for the pilot | Now (disclose); Pilot (choose) | F07, F21; NOTIF-D24 (`NOTIF_candidates.md:222`) |
| Q10 | **Sensitive-data guards**: strip metadata (EXIF / GPS) from every uploaded image; keep reminders against health details; never store device location. | (a) strip on upload; (b) moderator checks only | (a) | Now (when uploads exist) | F06; FR-FBK-006, FR-MAP-014 |
| Q11 | **Third-party hosts contacted by the browser** (OSM tiles, cdnjs marker icons, Unsplash images, future share buttons). | (a) self-host static assets, keep only map tiles, disclose them; (b) keep as is and disclose | (a) | Now | CF18, CF43; NFR-D32 |
| Q12 | **Data-protection contact person** (Law Art. 33(2); exemption unavailable as written, F08, F10). | (a) name one team member as contact (not a qualified DPO); (b) external provider; (c) partner's DPO | (a) for the demonstrator; (b) or (c) for a pilot | Now (a) | F10 |

### B. Legal status of the website and legal pages

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q13 | **Social-network exposure (Decree 147)** of the public feedback board, and the 24-hour take-down duty. | (a) closed demonstrator (Q02), legal advice before the pilot; (b) public board now, accept the risk; (c) run the pilot under a partner with legal standing | (a), then (c) | Pilot (decide), Now (Q02) | F12; FR-FBK-001, FR-FBK-011, FR-FBK-016 |
| Q14 | **Set of legal pages.** | Privacy notice; terms of use; community standards (glossary: "to be specified"); data sources and attribution; about / disclaimer (independent, demonstrator, not medical advice, not official); accessibility statement; cookie notice only if non-essential cookies exist | All except the cookie notice (no non-essential cookies planned, FR-ADM-045) | Now | register L0632; CF45; glossary L0118 |
| Q15 | **Domain.** FR-NOTIF-008 needs a no-reply address "on the platform's domain"; the site runs on a Railway subdomain (CF31); the prototype and seed use `airconnecthanoi.org` addresses whose ownership is unknown (NFR-C47, CF23). | (a) buy a neutral domain (.org / .com); (b) a `.vn` domain (required only for licensed sites, F12; registration rules not verified); (c) keep the Railway subdomain and no custom-domain email | (a) now; `.vn` question at the pilot | **Now** | F18; FR-NOTIF-008; register L1005, L1115 |
| Q16 | **Footer on every page**: links to legal pages and contact form; "Independent platform — not an official portal"; "Demonstrator" mark; map and data attribution where shown. | (a) yes; (b) legal links only | (a) | Now | register L0632; DEC-003; FR-AQ-006 |
| Q17 | **Site-wide help widget** ("Need help?" chat in the reference layout). | (a) none — a "Contact" link to the private contact form (FR-FBK-027); (b) chat widget (third-party, staffing) | (a) | Now | NFR-C48; register L0443 |
| Q18 | **Take-down and complaints process** for published content (authority requests, a named person's complaint). | (a) administrators, target 24 hours for authority requests, logged (FR-ADM-020, FR-ADM-040); (b) no target | (a) | Pilot | F12; FR-ADM-020 |
| Q19 | **Terms of use** content: AQ data unvalidated and from an interim source; health texts are drafts; no official status; licence granted by users for their reports and photos; account rules (16+); governing law. | (a) short terms; (b) none in the demonstrator | (a) | Now | F16; CON-004, CON-007 |

### C. Retention (one table)

Proposed options are suggestions; "(decided)" marks a period already fixed
by an agreed row. Railway backups keep deleted data up to 89 days (F21),
which the privacy notice should state.

| Data item | Agreed rule so far | Options | Suggested default (suggestion) | When |
|---|---|---|---|---|
| Active account (email, display name, password hash, linked school) | Until deleted (FR-ACC-029, FR-ACC-030) | (a) until deleted; (b) delete after 24 months without sign-in, with a warning email | (a) demonstrator; (b) pilot | Pilot |
| Unverified account (email never confirmed) | — | (a) delete after 7 days; (b) 30 days | (a) | Now |
| Age-confirmation record (FR-ACC-005) | With the account | (a) with the account | (a) | Now |
| Deleted-account remnants: anonymised reports and opinions, school submissions with the submitting account, audit entries with role + internal id | Kept, anonymised (FR-ACC-031, FR-ACC-028, FR-ADM-042) | (a) as long as the content exists; (b) internal id dropped after N years | (a) | Pilot |
| Consent records (opt-in / withdrawal, notice acceptance, help-request acceptance) | Recorded (FR-NOTIF-006); erasure on deletion unclear (FR-NOTIF-015, §7 INC-08) | (a) delete with the account; (b) keep a minimal record until 1 year after withdrawal or deletion (limitation period, F03); (c) 5 years | (b) | Now |
| Visitor email on a feedback report | Deleted when the report is closed (FR-FBK-004, FR-ADM-012) (decided) | Add a ceiling if a report stays open: (a) none; (b) 6 months after the last reply | (b) | Pilot |
| Published feedback reports and photos | — | (a) indefinitely while published; (b) archived (hidden) 2 years after closing | (a) demonstrator (samples only); (b) pilot | Pilot |
| Rejected reports and their photos | Closed on rejection (FR-ADM-012) | (a) delete 30 days after rejection; (b) 90 days | (a) | Now |
| Opinions (who chose which) | Counts public; identities to operators (FR-FBK-017) | (a) with the report; identity dropped on account deletion (decided by FR-ACC-031) | (a) | Pilot |
| Need / Support connection records (FR-FBK-018) | Recorded | (a) 12 months after the connection; (b) with the report | (a) | Pilot |
| Notification list items | Erased with the account (FR-NOTIF-015) | (a) 90 days; (b) 12 months; (c) until the account is deleted | (b) | Now |
| Alert state and alert-email log (dedupe, FR-NOTIF-031) | — | (a) 30 days; (b) 90 days | (a) | Now |
| Daily recommendations (FR-DASH-011) | — | (a) not stored, computed on display; (b) stored 30 days | (a) | Now |
| Help requests, notes, acceptance records (FR-HELP-009, FR-HELP-010) | — | (a) 12 months after closing (accepted, refused, expired, withdrawn); (b) as long as both schools participate | (a); acceptance record as consent proof per the consent-record row | Pilot |
| Submissions, reviews, history, school situation, difficulty reports | History kept (FR-SUB-018) | (a) as long as the school record exists; (b) difficulty-report free text deleted after N years | (a) | Pilot |
| Attachments of rejected or withdrawn submissions | — | (a) delete 30 days after the decision; (b) keep with history | (a) | Now |
| Audit log (FR-ADM-040) | Nobody can delete entries (FR-ADM-041) | (a) 2 years; (b) 5 years; (c) indefinitely | (a) | Pilot |
| Analytics figures (FR-ADM-044) | Aggregates only | (a) indefinitely (no personal data); raw events: none | (a) | Now |
| Contact-form messages and replies | States new / answered / closed (FR-ADM-015) | (a) 6 months after closing; (b) 12 months | (b) | Pilot |
| Demonstration remnants: session log (kept, FR-ADM-034), emails already sent, backups | Session log kept | (a) session log 12 months; (b) as long as the audit log | (b) | Now |
| Air-quality hourly history (FR-AQ-022) | Kept for staff and analytics | (a) indefinitely; (b) 2 years; (c) as WAQI answers (DEC-050) | (c), (b) meanwhile | Now |
| Email send / failure logs (FR-ADM-048, addresses masked) | — | (a) 30 days; (b) 90 days | (a) | Now |
| Server and application logs (IP addresses, user agents) | — | (a) 14 days; (b) 30 days; (c) 12 months (Decree 333 duty for enterprises, F13) | (b) | Now |
| Verification / reset / invitation tokens; sessions | — | Purge at use or expiry | Purge | Now |
| Guidance-text versions (FR-ADM-016) | Previous versions kept | (a) indefinitely | (a) | Now |
| Test accounts | Demonstrator only (FR-ACC-032) | (a) deleted at the end of the demonstrator | (a) | Pilot |

### D. Security

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q20 | **Password rules** (FR-ACC-015: ≥ 8, Should). NIST asks ≥ 15 for single-factor passwords (F20). | (a) keep 8 + common / breached-password blocklist + max ≥ 64, no composition; (b) raise to 12; (c) 15 (needs a DEC changing FR-ACC-015) | (a) for general users; staff covered by Q22 | Now | F20; register L0089 |
| Q21 | **Hashing algorithm.** | (a) Argon2id (m = 19 MiB, t = 2, p = 1); (b) bcrypt cost 12 with a 72-byte limit; (c) keep bcrypt 10 | (a), rehash existing hashes at next sign-in | Now | F19; CF01 |
| Q22 | **Two-factor sign-in for staff.** | (a) TOTP app for administrators; (b) TOTP for every staff role; (c) none in the demonstrator | (a) demonstrator; (b) pilot | Now (a) | register L1250; F20 |
| Q23 | **Sessions.** Existing: 7-day token in browser storage (CF06, CF09). Lifetimes and revocation. | (a) server-side sessions (Redis) in an HttpOnly, Secure, SameSite cookie; (b) short access token (15 min) + rotating refresh token in an HttpOnly cookie; lifetimes: general users 30 days ("remember me"), staff 12 hours absolute / 2 hours idle; all sessions ended on password change, role removal, suspension, deletion | (a) or (b) with the lifetimes shown | Now | NFR-D09; register L1250 |
| Q24 | **Brute-force protection** beyond 5 sign-ins / minute per IP. | (a) per-account backoff and temporary lock after 10 failures, with a notice email; (b) IP limits only | (a) (NIST: ≤ 100 consecutive failures) | Now | CF12; F20 |
| Q25 | **Link lifetimes, single use** (register L1116). | Verification: 24 h / 48 h / 7 days; reset: 30 min / 1 h; invitation: 7 / 14 / 30 days; all single-use, invalidated when a new one is sent; unsubscribe links: no expiry; email deep links require sign-in (FR-NOTIF-045) | Verification 48 h; reset 1 h; invitation 14 days | Now | FR-NOTIF-011, FR-NOTIF-013 |
| Q26 | **Rate limits and anti-abuse** (register L1117). | Proposed: verification resend 3 / hour / account; reset 3 / hour / address with a neutral answer; invitations 20 / day / administrator; feedback reports 5 / hour / IP; contact form 3 / hour / IP; help requests as FR-HELP-007; alert emails as FR-NOTIF-031; honeypot field on public forms; CAPTCHA: (a) none, (b) a privacy-friendly provider (third party, not checked); public school emails shown as text or obfuscated (NFR-C16) | Values shown; no CAPTCHA unless abuse appears; neutral answers for reset and registration (NFR-D28) | Now | FR-FBK-030; NFR-C16, NFR-C35 |
| Q27 | **Uploads** (FR-SUB-007, FR-FBK-003, FR-HBK-016). | Types: JPEG / PNG / WebP images, PDF documents; size: images 5 MB (prototype), PDF 10 MB; counts: 3 photos per report (decided), N attachments per group; video: (a) no upload, link to a video platform, (b) upload with a size cap; storage: object storage outside the container, private until approved; images re-encoded and metadata stripped; alt text required for published images | Values shown; video (a); private storage | Now | register L0276, L0719, L0745, L0817; NFR-D08, NFR-D17 |
| Q28 | **CSV export security** (register L1251). | Escape cells starting with `= + - @`; UTF-8 with BOM for spreadsheet software; small cells suppressed (decided); exports logged (decided); downloads only for signed-in administrators, no stored public file | All | Now | FR-ADM-046 |
| Q29 | **Secrets and seed** (register L1250). | Remove plain-text passwords from committed data; create the first administrator at install with a one-time generated password (FR-ACC-020); `JWT_SECRET` (if kept) ≥ 32 random bytes; AQICN token and email-provider keys server-side only; rotate credentials already in git history | All | **Now** | CF23, CF24, CF06; FR-ADM-039 |
| Q30 | **Web security baseline.** | CSP and HSTS on the web app; cookies Secure / HttpOnly; request-body size limit; dependency and code scanning kept (CF35–CF37); OWASP ASVS level 1 self-check before the pilot | All | Now (headers); Pilot (ASVS) | CF13–CF17 |
| Q31 | **Removal of existing sensitive fields** (health status, birth date, sex, phone) from schema and seed before going online. | (a) remove; (b) keep hidden | (a) | Now | GAP-01; DEC-011, DEC-020 |

### E. Email

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q32 | **Provider.** | Transactional services (e.g. Amazon SES, Postmark, Resend, Brevo, Mailgun — prices and regions **not verified**); SMTP of the domain host | A transactional service with an EU or Singapore region if offered and a free tier sufficient for < 100 emails / day | Now | register L1005, L1115; `NOTIF_candidates.md` Q07 |
| Q33 | **Sender identity in emails.** DEC-100 asks for the "legal entity named as sender". | (a) "AirConnect Hanoi — independent student project" + controller name (Q01) and contact-form link in the footer of every email; (b) brand name only | (a) | Now | DEC-100 (log L1433); FR-NOTIF-008 |
| Q34 | **Authentication records.** | SPF + DKIM + DMARC (p=none at first, then quarantine), aligned with the From domain; List-Unsubscribe + List-Unsubscribe-Post on workflow and alert emails; none on account and security emails | All | Now | F18; FR-NOTIF-003, FR-NOTIF-005 |
| Q35 | **Bounces and complaints** (register L1118, L1251). | Hard bounce → address marked undeliverable, no more workflow / alert email, shown masked to administrators (FR-ADM-048); complaint → treated as unsubscribe; soft bounce → up to 3 retries in 24 h; alert emails never retried after 18:00 (FR-NOTIF-033) | All | Now | FR-ADM-048 |
| Q36 | **"Frequent" email failures** (FR-ADM-049). | (a) ≥ 5 failures in one hour; (b) failure rate > 10 % over the last hour with at least 5 sends; (c) provider unreachable for 30 minutes; (d) any combination | (d) = (b) or (c) | Now | register L1225, L1251 |
| Q37 | **Demonstrator interlock** (FR-NOTIF-046). | (a) technical allow-list of recipient addresses in the demonstrator; staging and `pr-*` environments send to a mail catcher only; (b) procedure only | (a) | **Now** | DEC-101; NFR-D16 |
| Q38 | **Volume and cost.** | Demonstrator: tens per day; pilot: estimate from D4:L0089 (users × notification types) | Free tier; review at the pilot | Pilot | NFR-C45; register L1118 |

### F. Hosting and operations

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q39 | **Region** of the Railway services (not declared in the repository, CF30). | (a) Southeast Asia (Singapore); (b) US / EU; (c) a Vietnamese cloud for the pilot (not checked) | (a); check and record the current region in an ADR | **Now** | F21; register L0149 |
| Q40 | **Backups and restore.** | Enable Railway Postgres backups (daily 6 days / weekly 27 / monthly 89 days); back up uploaded files; test one restore; targets: data loss ≤ 24 h, restore ≤ 1 working day | All | Now | NFR-C04; F21 |
| Q41 | **Availability target.** | Demonstrator: best effort, guaranteed during scheduled partner reviews; pilot: 99 % monthly; maintenance outside 06:00–18:00 Hanoi time (alert window) | As shown | Pilot (target); Now (maintenance window) | NFR-C03; FR-DASH-018 |
| Q42 | **Technical monitoring** (DEC-116 consequences). | External uptime check on `/api/health` (provider not checked); error tracking with personal-data scrubbing (Sentry variables exist, CF25); structured logs without request bodies; alerts to the team by email | All | Now | CF25, CF27; register L1251 |
| Q43 | **Environments.** | `production` = demonstrator; `staging` and `pr-*` with seed / sample data only, never real personal data, emails to a mail catcher, `pr-*` deleted with the pull request | As shown | Now | CF29; Q37 |
| Q44 | **Go-live checklist.** | WAQI notified (FR-AQ-007); fictitious seed removed (FR-ADM-039); legal pages and footer (Q14, Q16); domain and email authentication (Q15, Q34); backups on (Q40); access mode set (Q02); region recorded (Q39) | All | **Now** | NFR-D25 |
| Q45 | **Maintainability.** Team of 1–3 part-time (NFR-C02); 0 backend tests (CF38). | (a) automated tests for critical flows (sign-in, review → map, alert job, deletion, session "End and delete") before going online; (b) manual test script only | (a) | Now | CF38 |
| Q46 | **Sizing.** | Demonstrator: 30–60 schools, ≤ 50 accounts; pilot: up to about 2,954 schools, users unknown (`D4:L0089`) | Plan for the pilot ceiling in data structures, not in infrastructure | Pilot | NFR-D27; register L0149 |
| Q47 | **Monthly cost ceiling** (NFR-C05). | (a) free tiers + domain; (b) a fixed budget agreed with a partner | (a) demonstrator | Now | `D1:L0250–L0256` |
| Q48 | **Scheduled-job behaviour after downtime.** | 06:00 recommendation recomputed when the service returns; missed alert checks not replayed (FR-NOTIF-033); one run across replicas | As shown | Now | NFR-D01–NFR-D03 |

### G. Quality: accessibility, devices, performance

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q49 | **Accessibility level.** | (a) WCAG 2.2 AA; (b) WCAG 2.1 AA (UN level); (c) best effort | (a) target (superset of 2.1 AA); minimum in the demonstrator: colour never the only means (statuses, markers, pollution levels), keyboard access with the list as map alternative, alt text, text equivalent of the infographic, contrast including greyed out-of-date values, form labels and errors, `lang="vi"` on Vietnamese names; automated checks + manual keyboard and screen-reader pass; full audit before the pilot | Now (minimum); Pilot (audit) | F14; NFR-D23; register L0442, L0719 |
| Q50 | **Browsers and devices.** | Last two versions of Chrome, Safari (iOS), Firefox, Edge, Samsung Internet; Zalo and Facebook in-app browsers (shared links open there); minimum width 360 px | As shown | Now | NFR-D22 |
| Q51 | **Mobile layout.** Existing map page hides list and filters below the `md` breakpoint (`MAP_candidates.md` Q19). | (a) mobile-first, map / list toggle, filters in a sheet; (b) desktop-first | (a) | Now | NFR-C41; register L0442 |
| Q52 | **Performance budgets.** | Core Web Vitals "good" at the 75th percentile on a mid-range phone over 4G (LCP ≤ 2.5 s, INP ≤ 200 ms, CLS ≤ 0.1 — general knowledge, not re-verified); home ≤ 500 KB compressed scripts and styles; map page loads Leaflet only there; API p95 < 500 ms; usable on 3G (degraded) | As shown | Pilot (measure); Now (map loading) | NFR-C03; register L0442 |
| Q53 | **Map performance.** | Clustering (FR-MAP-003); one compact marker request; tiles cached by the browser; tested with 3,000 markers | As shown | Pilot | FR-MAP-003; NFR-D27 |
| Q54 | **Plain language.** | (a) plain English, short sentences, glossary terms, readability checked for health and home texts; (b) no criterion | (a) | Now | NFR-C09–NFR-C12 |
| Q55 | **Search-engine indexing of the demonstrator.** | (a) `noindex` while a demonstrator; (b) index public pages | (a) if Q02 = (a); otherwise ask | Now | CF32; NFR-D24 |
| Q56 | **Date and time format.** | e.g. "26 Nov 2026, 14:00 (Hanoi time)", 24-hour clock | As shown | Now | FR-AQ-012; NFR-D02 |

### H. Language and content

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q57 | **English interface** (DEC-012). Strings kept in one place for a possible later translation, without a multi-language feature. | (a) yes; (b) no | (a) — no conflict with "no multi-language support is built" | Now | CON-006; V&S risk 1 |
| Q58 | **Vietnamese names: sorting and search.** A→Z (FR-MAP-011) by Vietnamese collation (Đ after D, tone marks) or plain Unicode order; search ignores diacritics including đ / d (FR-MAP-013, FR-HBK-005). | (a) Vietnamese collation + accent-insensitive search; (b) plain order | (a) | Now | NFR-D21 |
| Q59 | **Vietnamese text handling.** Unicode NFC normalisation of input; character-based limits (FR-HELP-006: 1,000); fonts with Vietnamese glyphs (CF41: Inter declared but not loaded); emails in UTF-8 | All | Now | NFR-D19, NFR-D20 |
| Q60 | **Moderators reading Vietnamese** for reports written in Vietnamese (DEC-074). | (a) required of moderators and operators; (b) machine translation for staff | (a) | Pilot | ASM-005; FR-FBK-007 |
| Q61 | **Legal pages language** — see Q06. | — | — | Now | Q06 |

### I. Third-party terms

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q62 | **Map tiles.** | (a) `tile.openstreetmap.org` with the exact URL, linked attribution, valid Referer, no prefetch, accepting possible blocking; (b) a free-tier provider (MapTiler, Stadia: non-commercial only; CARTO with key); (c) self-hosted Protomaps extract of Hanoi | (a) demonstrator; (b) or (c) for the pilot | Now (a); Pilot | F15; FR-MAP-002; register L0370, L0442 |
| Q63 | **AQICN.** Notification text describing the project exactly (not a registered non-profit); ask about storing history (DEC-050) and about including AQ-derived figures in partner CSV exports (§7 INC-04); fetch one call per hour for Hanoi stations, cached only to serve the platform's displays; token server-side. | (a) all; (b) notification only | (a) | **Now** | F16; DEC-050; FR-AQ-007 |
| Q64 | **Attribution placement.** | (a) next to every value (required) + a "Data sources" page + footer; (b) footer only | (a) | Now | FR-AQ-006; register L0632 |
| Q65 | **Share buttons** (FR-HBK-023, FR-FBK-013). | (a) plain share URLs (no third-party script); (b) official SDK widgets | (a) | Now | NFR-C18; FR-ADM-045 |
| Q66 | **Content licences** for handbook images and summaries (`HBK_candidates.md` Q13). | Own or openly licensed images only, credited; summaries with links to originals, no full-text copies; users grant a licence for their reports and photos in the terms (Q19) | As shown | Now | `HBK_candidates.md:135`, `:296` |

### J. Demonstrator labelling

| # | Question | Options | Suggested default (suggestion) | When | Refs |
|---|---|---|---|---|---|
| Q67 | **Global demonstrator mark.** FR-HOME-007 shows "Demonstrator — some content is sample or draft" in the about block only. | (a) a thin persistent banner on every page + item labels; (b) item labels only | (a) | Now | SC-2; FR-HOME-007 |
| Q68 | **Fixed label set and style**: "Sample"; "Draft — not yet reviewed by experts"; "Live demonstration — Sample"; "Public information only — this school does not report on the platform"; "Unverified report" / "Facts checked by the platform team"; "US AQI — AQICN"; "[Demonstrator]" in emails. One component, text plus icon, never colour only. | (a) yes | (a) | Now | NFR-D04 |
| Q69 | **Labels outside pages**: in shared-link previews (page title / description), CSV exports (FR-ADM-044 "Sample"), emails. | (a) everywhere; (b) pages only | (a) | Now | NFR-D04 |
| Q70 | **Glossary wording of *sample data*** ("Never attached to a real school") vs live-demonstration data attached to real schools (§7 INC-07). | (a) amend the glossary; (b) keep and read FR-SCH-026 as an exception | (a) by a DEC | Now | glossary L0043; FR-SCH-025, FR-SCH-026 |
| Q71 | **End of the demonstrator**: data wipe and label-removal checklist when moving to a pilot. | (a) define at the pilot decision | (a) | Pilot | DEC-002 |

---

## 7. Inconsistencies between agreed documents

| # | Inconsistency | Refs | Question |
|---|---|---|---|
| INC-01 | V&S SC-4 says "no individual user data is shown to schools"; agreed rows show a representative's account email to another school's representative on acceptance, and exchange users' emails after a Need / Support agreement. SC-4 (and NFR-C01 "never … in any form") is broader than the agreed exceptions. | V&S L0098; FR-HELP-009 (register L0936), FR-NOTIF-021 (L1033), FR-FBK-018 (L0767), FR-NOTIF-040 (L1072); DEC-085 | Reword SC-4 ("… except contact emails exchanged with consent") by a DEC. |
| INC-02 | DEC-002 "no real end users" and V&S §4.2 "Users: Test accounts only" vs open self-registration, an open feedback form and an open contact form; FR-NOTIF-046 forbids emails to anyone but test addresses, so a real person's email verification (FR-ACC-006) and a visitor's acknowledgment (FR-NOTIF-025) could not be sent. | log L0472, L0478–L0480; V&S L0170; FR-ACC-003, FR-ACC-006, FR-FBK-001, FR-FBK-027, FR-HOME-008, FR-NOTIF-025, FR-NOTIF-046 (L1088) | Q02. |
| INC-03 | FR-FBK-004: a visitor's email is "visible to operators only"; FR-ADM-048 shows failed emails (partly masked) to administrators. | register L0743, L1224 | Accept masked addresses for administrators, or exclude visitor addresses from the status page. |
| INC-04 | CON-002 / DEC-043: no redistribution of archived AQICN data; FR-ADM-044 includes the "7-day average AQI per station" in analytics, and FR-ADM-046 exports "the analytics figures" as CSV for partners. | V&S L0206; log L1027; register L1215, L1217 | Exclude AQ figures from exports, or ask WAQI (Q63). |
| INC-05 | FR-ADM-034 "End and delete" removes everything tagged with the session, "only the session log … is kept"; FR-ADM-040 logs review decisions, moderation, etc. (including actions on session data) and FR-ADM-041 says nobody can delete audit entries. | register L1195, L1206, L1207 | Do audit entries of session actions survive "End and delete"? |
| INC-06 | CON-001 states that children aged 7 to under 16 "need their own and a parent's consent" and DEC-011 that children's data "needs double consent"; the Law (Art. 24(2)) requires dual consent for publicising a child's private life, Decree 330 Art. 60 sanctions more broadly (F05). Glossary *sensitive personal data* names health only; Decree 356 also lists location from positioning services (F06). Not contradictions between agreed documents, but CON-001 and the glossary are simplified readings. | V&S L0205; log DEC-011 (L0613–L0629); glossary L0140 | Keep the safe reading; add location to the glossary definition? |
| INC-07 | Glossary *sample data*: "Never attached to a real school"; agreed rows attach live-demonstration data, labelled as sample, to real schools. | glossary L0043; FR-SCH-025, FR-SCH-026 (register L0218–L0219), FR-ADM-036 (L1197); DEC-025, DEC-107 | Q70. |
| INC-08 | FR-NOTIF-015 erases notification settings with the account; FR-NOTIF-006 records opt-ins and withdrawals, which Decree 356 expects the controller to be able to prove (F04). | register L1017, L0998 | Keep a minimal consent record after deletion (§6 C). |
| INC-09 | FR-ADM-045 "shall not … track user behaviour"; FR-ADM-022 shows each account's last sign-in. Minor: last sign-in is behavioural data, needed for security and inactivity rules. | register L1216, L1178 | Confirm last sign-in is allowed (and its retention). |
| INC-10 | Register area table describes `NFR` as "Privacy, security, sample-data labelling, accessibility, performance, language", while areas 1–12 also routed hosting, email delivery, retention, legal pages, third-party terms and operations to it. | register L0047; §1a | Update the scope line when `NFR` is written. |
| INC-11 | FR-ACC-015 (≥ 8 characters) vs external guidance NIST SP 800-63B-4 (≥ 15 for single-factor passwords, F20). External, not between agreed documents. | register L0089 | Q20. |

---

## 8. Coverage note

- **Read in full:** `README.md`, `sources/README.md`, `vision-and-scope.md`
  v1.5, `glossary.md` v1.6, `requirements-register.md` (all 1,253 lines),
  decision-log index and DEC-001–DEC-021, DEC-025, DEC-026, DEC-034,
  DEC-043–DEC-051, DEC-067, DEC-074, DEC-080, DEC-090–DEC-117; `A6` (all
  items used here: 1, 2, 7, 8, 11, 12, §4, §5); `D3` and `D4` in full.
- **Searched, not read line by line:** `D1` and `D2` by keywords (security,
  privacy, legal standing, backup, server, mobile, language, email, spam,
  simple / easy, update, storage); every hit was opened and is either a
  candidate above or not non-functional. `A1`–`A5` by the same keywords. All
  twelve candidate files by "NFR" (all 70+ hits are in §1d).
- **Existing code:** audited by a sub-agent across `apps/`, `packages/`,
  `docker-compose.yml`, `.github/`, Railway files; every line cited in §4 was
  reopened and verified in this session (one correction: health status is
  `dto/index.ts:36`; entities are under `apps/backend/src/entities/`). Counts
  of `aria-*` / `alt=` and the "absent" list (CF46) come from the sub-agent's
  search and were not recounted.
- **Not accessible:** the Railway dashboard (actual region, backups enabled
  or not), official Vietnamese legal databases (HTTP 403 / DNS failure),
  the AQICN JSON API documentation (script-rendered), IQAir API terms.
- **Not done:** no email-provider, Vietnamese-hosting, CAPTCHA or `.vn`
  registration research; Decrees 343/2026 and 363/2026 not read; Circular
  26/2020 appendix seen only in summary; Core Web Vitals thresholds from
  general knowledge.
- **Counts:** §1 — 29 register items, 5 routed decision consequences, 6
  further decision consequences, 11 candidate-file groups; §2 — 49 source
  candidates; §3 — 32 implied requirements; §4 — 46 code facts, 18 gaps;
  §5 — 22 fact-check results; §6 — 71 questions Q01–Q71 (A Q01–Q12,
  B Q13–Q19, D Q20–Q31, E Q32–Q38, F Q39–Q48, G Q49–Q56, H Q57–Q61,
  I Q62–Q66, J Q67–Q71) plus the retention table C (26 data items); §7 — 11
  inconsistencies.
