# FBK — Requirement candidates: feedback board (module M4)

Working input for the requirements register (area `FBK`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.2
(*feedback board*, *feedback report*, *community standards*, *opinion*,
*progress summary*, *difficulty report*, *visitor*, *general user*, *school
representative*, *moderator*, *operator*, *editor*, *administrator*, *research
team*, *verified*, *ward / commune*, *demonstrator*, *sample data*, *personal
data*). Source terms are quoted only where the statement is about that term:
"Trang 4 / Ghi nhận phản hồi, cùng nhau giải quyết khó khăn" (Page 4 /
recording feedback, solving difficulties together → *feedback board*),
"phản hồi / phản ánh" (→ *feedback report*), "tiêu chuẩn cộng đồng" (→
*community standards*), "biểu tượng cảm xúc có tính chức năng" (functional
reaction icons → *opinion*), "tóm tắt tiến độ" (→ *progress summary*), "Ban
Điều hành / Nhóm Điều hành" (operations board → *operator*; for publication
→ *moderator*, DEC-015), "Ban Quản lý (BQL) / admin" (→ precise staff role),
"Nhóm hỗ trợ nghiên cứu, khảo sát…" (→ *research team*?), "tài khoản Student /
School" (→ *general user* / *school representative*), "đầu não" (the "brain"),
"quận" (district → *ward / commune*, CON-003). Glossary "Do not use":
*Trang 0–4* → module names; *official portal* → independent platform
(DEC-003); *Admin (for every staff member)* → precise role; *district* →
*ward / commune*.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §2–§3); D2 Part A (`L0001–L0064`) has **no feedback page at all** (3
pages only, `A2` `D2A-094`); D2 Part B (`L0065–L0273`) is intermediate (its
Page 4 is `D2:L0151–L0172`); D3 is the baseline for data — **D3 has no
feedback-board data at all** (no table, no field, no workflow); its only
related line is the periodic opinion survey `D3:L0091` (Group 3 = Priority 3,
**yellow-highlighted** = important, `A4` §1, `D3-081`/`D3-082`); D4 is a
superseded cross-sector vision (forums, Q&A, "regular user feedback
collection"); the v0 prototype (`D4:L0003`, `A5` §9) is a UI reference only.
A6 facts are external constraints verified 2026-11-23.

**D1 yellow edits touching this area** (`A3` §2, §3 row 12): in `D1:L0033`
only the phrases "**và tổng hợp lại định kỳ**" (and periodically aggregates)
and "**hoặc hệ thống web**" (or with the web system) are proposals; the rest
of `D1:L0033` is baseline (= `D2:L0300`). `D1:L0030` (admin page reviews "in
rotation" user opinions for publication) is a proposal. In `D1:L0025` the
account-type labels are yellow; "bằng email hoặc tin nhắn,.." (by email or
messages) is a D1-only addition left unshaded; the per-account notification
system itself is baseline (`D2:L0296`). **Every other D1 line quoted below is
baseline.**

D1 ↔ D2 Part C equivalences used below (content identical unless flagged):
`D1:L0013`=`D2:L0286`; `L0023`=`L0294`; `L0033`=`L0300` (minus yellow);
`L0036`=`L0303`; `L0061`=`L0328`; `L0099–L0101`=`L0365–L0367`;
`L0103–L0106`=`L0369–L0372`; `L0107–L0111`=`L0373–L0377`;
`L0113–L0114`=`L0379`; `L0115`=`L0380`; `L0116`=`L0381`;
`L0117–L0118`=`L0382–L0383`; `L0119`=`L0384`; `L0120`=`L0385`;
`L0121`=`L0386`; `L0122`=`L0387`; `L0123`=`L0388`; `L0124`=`L0389`;
`L0127`=`L0392`; `L0132`=`L0397`; `L0133`=`L0398`;
`L0173–L0175`=`L0438–L0440`; `L0176`=`L0441`; `L0189`=`L0454`;
`L0192–L0193`=`L0457–L0458`; `L0196–L0197`=`L0461–L0462`;
`L0201–L0203`=`L0466–L0468`; `L0205`=`L0470`; `L0211`=`L0476`;
`L0228`=`L0493`; `L0232`=`L0497`; `L0261`=`L0526`; `L0265`=`L0530`;
`L0294–L0298`=`L0559–L0563`; `L0300–L0307`=`L0565–L0571`;
`L0321–L0325`=`L0585–L0589`; `L0331`=`L0595`; `L0334`=`L0598`.
Part B counterparts (reworded): `D2:L0085` (objective 4, "**is** the official
portal"), `L0091` (Page 4 overview), `L0115` (home teaser, no "featured"),
`L0151–L0172` (Page 4), `L0181` (escalation), `L0217` (two mechanisms,
truncated), `L0230` (operations team, no Page 4 duty).

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*; where no DEC applies but an
approved constraint does (`CON-001`, `CON-003`, `CON-004`), the constraint
is named in the same pattern. "V&S" = Vision & Scope v1.3 (approved). V&S
§4.1 describes M4 as "Anyone can report pollution causes around schools or
difficulties; accepted reports are public with functional reactions and a
public progress summary; operators follow up", citing only
`D1:L0099–L0124` (no DEC of its own); rows matching that description are
marked *Consistent with DEC-004* (M4 in the first release) and the Notes say
"V&S §4.1 M4". BR-005 (V&S §2.1) is the business requirement of this area.

Agreed requirements of areas `ACC`, `SCH`, `SUB`, `MAP`, `AQ`, `HOME`, `HBK`
are referenced by ID and not restated — in particular FR-ACC-001 (a visitor
can submit a feedback report without an account), FR-ACC-002 (only signed-in
users give reactions or opinions), FR-ACC-011 (no user's personal information
shown to other users or schools), FR-ACC-016 (roles add to general user),
FR-ACC-017 / FR-ACC-018 (staff roles granted; several per person), FR-ACC-030
(administrator suspends or deletes accounts, e.g. abuse), FR-ACC-031 (on
deletion, published feedback reports and opinions kept but anonymised),
FR-ACC-032 (test accounts incl. moderator and operator), FR-SCH-004 (ward /
commune, no district), FR-SUB-019–FR-SUB-022 (difficulty reports: categories,
staff only, operator follow-up open / contacted / closed, reach operators
without review), FR-SUB-030 (moderators check personal data in submissions),
FR-SUB-033 ("verified" = approved in the platform's review, not
certification), FR-HOME-006 (navigation item "Feedback board"), FR-HOME-009
("Your school wants to take part?" contact form handled by staff → this
area), FR-HOME-020 (up to three published reports featured by operators or
moderators; visitors open and share, sign in to react), FR-HBK-012
(operators may draft anonymised articles from feedback reports; an editor
publishes), FR-HBK-022 (no comments on articles or success stories),
FR-HBK-023 (handbook sharing: link, Facebook, Zalo), FR-HBK-026 (user
questions are not handbook content; they go to the feedback board or help
requests). Overlaps with other candidate files are marked "= ACC-Cnn /
HOME-Cnn / SUB-Cnn / HBK-Cnn / MAP-Cnn".

Questions moved to `FBK` by agreed areas (all carried in §3):
- ACC §1.9: "Does the feedback form collect a visitor's contact details; what
  is 'as a pupil, teacher or admin' (`D1:L0033`)?" → Q03, Q04 (with ACC Q08,
  Q23).
- MAP §4.8: "Site-wide help or contact widget (`D2:L0011` reference layout)"
  → Q25 (with MAP Q29; also `NFR`).
- HOME §6.8: "Contact form for schools wanting to take part" → Q24 (DEC-059,
  FR-HOME-009). HOME Q13 (featured feedback) is answered by DEC-054 /
  FR-HOME-020 except the residual points in Q29.
- HBK §7.8: "Anonymising feedback reports reused in articles" → Q22 / FBK-D09
  (FR-HBK-012; HBK Q17).
- Borderline rows already tagged `FBK` elsewhere: ACC-C03, C06, C20, C44,
  C45; HOME-C51, C53, C54; SUB-C51, C52; HBK-C21, C49, C69, C70, C79; MAP-C69.

---

## 1. Candidates

### 1a. Purpose

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C01 | Objective 4: record reports on causes of air pollution **around** schools (construction sites, traffic density, etc.) or on difficulties in implementing solutions protecting children from air pollution, as a basis for corresponding support. | `D2:L0294` (baseline), `D1:L0023`, `D2:L0085` (B); A1 `D1-022` | Consistent with DEC-004 | = BR-005. V&S §4.1 M4. |
| FBK-C02 | …by **becoming Hanoi's official portal** (cổng thông tin chính thức) for such reports. Part B goes further: the platform **is** the official portal and **from it implements** support solutions; C/D1 soften this to "become" and "create the basis for" implementing solutions. | `D2:L0294`, `D1:L0023`, `D2:L0085` (B); A3 §4 Objectives row, R12; A1 §8 #24 | Superseded by DEC-003 | DEC-003: reworded as a long-term aim conditional on a partner mandate; glossary "Do not use: official portal". BR-005 note: the board records and refers. `CON-004`. |
| FBK-C03 | Page 4 records user feedback about causes of pollution **in** schools, or difficulties in implementing projects protecting children from air pollution in schools. | `D2:L0300` (baseline), `D1:L0033`, `D2:L0091` (B); A1 `D1-040` | Consistent with DEC-004 | "In schools" here vs "around schools" in C01 vs "difficulties users face" in C04: geographic scope of a report → Q06. D1 yellow additions to this line: C15, C52. |
| FBK-C04 | Page 4 "Recording feedback, solving difficulties together" collects users' feedback about causes of air pollution or air-related difficulties they face; it is first introduced in the home's key-news section. | `D2:L0365–L0366` (baseline), `D1:L0099–L0100`, `D2:L0151–L0152` (B); A1 `D1-089` | Consistent with DEC-004 | Glossary *feedback report*. = HOME-C52. |
| FBK-C05 | The feedback function is the website's "brain" (the school map is the "heart"): it connects general users with government bodies, international organisations and other relevant units. | `D2:L0383` (baseline), `D1:L0118`, `D2:L0166` (B), `D1:L0193`; A1 `D1-102` | Consistent with DEC-004 | DEC-003: connection is by an independent platform, not an official channel. |
| FBK-C06 | The platform is meant to be a direct support channel on information and administrative procedures and, for schools without solutions, "a close, practical call-for-help gateway" (cổng kêu gọi giúp đỡ). | `D2:L0286` (baseline), `D1:L0013`; A1 `D1-015`, `D1-016` | No decision yet | = HBK-C49. Borderline `HELP` (M7 mechanism undecided, DEC-004). |
| FBK-C07 | Parents, teachers and schools lack one place to "report difficulties and seek support"; the platform should be where difficulties from the ground are recorded systematically and scattered information flows (incl. grassroots difficulties) are reorganised. | `D2:L0589` (baseline), `D1:L0321–L0325`, `D1:L0331`, `D1:L0334`; A1 `D1-220`, `D1-222`, `D1-224` | Consistent with DEC-004 | V&S §1.2 problem statement. |
| FBK-C08 | Without a network of partners, feedback "would stop at being recorded"; the student team lacks the network to mobilise parties who can turn Page 4 feedback into real action (a role expected from UNDP). | `D2:L0493` (baseline), `D1:L0228`, `D1:L0261`, `D2:L0526`; A1 `D1-194`, `D1-207` | Consistent with DEC-003 | Dependency, not a system requirement. Related: ASM-001, ASM-005. |
| FBK-C09 | Receiving public feedback, handling sensitive information and coordinating with agencies need legal standing; the student team cannot bear legal liability for public content or data. | `D2:L0497` (baseline), `D1:L0232`, `D1:L0265–L0270`, `D2:L0530`; A1 `D1-196` | Consistent with CON-004 | Affects moderation (liability for published reports, Q10) and replies that name authorities (FBK-D10). |

### 1b. Submitting: who, categories, fields, contact

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C10 | Page 4 accepts feedback even from users who are not signed in. | `D2:L0300` (baseline), `D1:L0033`, `D2:L0091` (B); A1 `D1-041` | Consistent with DEC-013 | = ACC-C03; FR-ACC-001. Visitors include pupils under 16 (DEC-013) → personal data of children (C66, FBK-D15, Q03). |
| FBK-C11 | Feedback is submitted "as a pupil, teacher or admin" (dưới tư cách học sinh, giáo viên hoặc admin). | `D2:L0300` (baseline), `D1:L0033`, `D2:L0091` (B); A1 §8 #14; A3 §8 #8 | No decision yet | Unexplained: a self-declared capacity field? Why "admin"? Parents and staff missing. DEC-020 does not ask an account holder's category (parent / teacher / pupil) — analogous tension. ACC Q23. → Q04. |
| FBK-C12 | Feedback is sent by visitors, or by school staff signed in with their ordinary (Student) account — not through the school-level access; it is a proactive, independent, intentional act and usually signals more urgency. | `D2:L0439` (baseline), `D1:L0174`, `D2:L0217` (B, truncated); A1 `D1-152` | Consistent with DEC-010 | = ACC-C20. A school representative keeps general-user capabilities (FR-ACC-016). Whether a report by a representative is shown as "from the school": Q05. |
| FBK-C13 | Part B: the board receives feedback on pollution causes or difficulties "of individuals or units related to schools" in implementing solutions. | `D2:L0115` (B only) | No decision yet | Organisations as submitters are not mentioned in C/D1. |
| FBK-C14 | Report topics named in the sources: (i) causes of pollution around / in schools, e.g. construction sites, traffic density, construction dust; (ii) difficulties implementing child-protection solutions; (iii) air-related difficulties users face; (iv) an unanswered contact request (C62). | `D1:L0023`, `D1:L0033`, `D1:L0100`, `D1:L0122`, `D1:L0133` | No decision yet | No category list exists anywhere (A1 §6 "Feedback" entity has "content" only). → Q01. User questions also land here (FR-HBK-026). |
| FBK-C15 | (D1 proposal) Feedback may also concern difficulties "with the web system" — i.e. reports about the website itself. | `D1:L0033` (yellow); A3 §3 row 12, R10, §8 #9; A1 §8 #27 | No decision yet | Bug / usability reports mixed into a public pollution board, with no separate channel. → Q01, Q25. Related: D4 "regular user feedback collection" (C60). |
| FBK-C16 | Reporting a difficulty within the school's declaration and sending a feedback report are two different mechanisms: the feedback report is proactive and more urgent; the difficulty report is a passive by-product of the update checklist but collects more information. | `D2:L0438–L0440` (baseline), `D1:L0173–L0175`, `D2:L0217` (B); A1 `D1-151`–`D1-153` | Consistent with DEC-031 | = SUB-C51. Glossary: *difficulty report* is distinct from *feedback report*; difficulty reports are staff only (FR-SUB-020). FBK-D18. |
| FBK-C17 | The lower half of Page 4 is the area for sending feedback (the submission form). | `D2:L0369` (baseline), `D1:L0103`, `D2:L0155` (B); A1 `D1-092` | Consistent with DEC-004 | V&S §4.1 M4. No field is defined anywhere (A1 §6) → Q02. |
| FBK-C18 | Data a report must carry, as implied by the described workflow: content (cause or difficulty; may concern a school or the website); submitter (visitor or account); moderation result; classification; unit forwarded to; case type (not solvable now / solvable or partly); reply (acknowledgement, responsible unit, plan, ETA); public progress summary; record of unresolved parts; "featured" flag. | `D1:L0033`, `D1:L0061`, `D1:L0101`, `D1:L0103`, `D1:L0119–L0124`; A1 §6 "Feedback (Page 4)" | No decision yet | Derived by A1 from the workflow, not stated as a field list. Location, photos and contact are absent (Q02, Q06, Q07). |
| FBK-C19 | The person who sent a report must receive a reply (C45, C48), and the board accepts reports from visitors — but no contact field or delivery channel for visitors is defined. | `D1:L0033`, `D1:L0121`, `D1:L0124`; A1 §8 #15, W3 ("how a guest receives a reply" not specified) | No decision yet | Moved from ACC (ACC Q08). Existing code makes name and email mandatory (§4). → Q03, Q16. |
| FBK-C20 | The website has an automatic notification system per account ("by email or messages" — D1-only words). | `D2:L0296` (baseline), `D1:L0025`, `D2:L0087` (B); A1 `D1-025`, §8 #21 | No decision yet | Only account holders have an account to notify; no trigger for "reply to submitter" is stated. Borderline `NOTIF`. A6 Item 7: MVP channels email + in-app + web push. |

### 1c. Moderation and community standards

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C21 | A submitted report is published at the top of Page 4 only if it does not violate the community standards (Part B: "usually" accepted). | `D2:L0367` (baseline), `D1:L0101`, `D2:L0153` (B); A1 `D1-090`; A3 §4 Page 4 row | Consistent with DEC-015 | Glossary *community standards*; DEC-015 moderator "moderation of feedback". = HOME-C53. |
| FBK-C22 | The operations board (Ban Điều hành) is the body that accepts and publishes reports. | `D2:L0367` (baseline), `D1:L0101`, `D2:L0153` (B) | Superseded by DEC-015 | = ACC-C45. DEC-015 gives publication to the *moderator*, follow-up to the *operator* (FBK-D01, D02). |
| FBK-C23 | The community standards are not defined anywhere. | `D1:L0101`; A1 `D1-227`, §8 #16 | No decision yet | Glossary: content *to be specified*. → Q08. |
| FBK-C24 | (D1 proposal) The management board's page reviews "in rotation" (luân phiên) user opinions and schools' proposals in order to publish them to the whole system. | `D1:L0030` (yellow); A1 `D1-034`, §8 #9; A3 §8 #6 | Consistent with DEC-015 | Staff review before publication matches DEC-015. Whether "ý kiến từ người dùng" (user opinions) means feedback reports or *opinions* is unclear; "in rotation" → `ADM` (ACC §1.9). |
| FBK-C25 | On receipt, the board "aggregates and verifies the information" — a verification step whose order relative to publication (C21) is not stated. | `D2:L0384` (baseline), `D1:L0119`; A1 W3 steps 2–3 | No decision yet | Is a report published after a standards check only, or after factual verification by an operator? → Q09. |
| FBK-C26 | Moderation of public content matters because public content affects the credibility and reputation of the site and of participating schools; the moderation team may overlap with the editorial or operations team at first. | `D2:L0460` (baseline), `D1:L0195`; A1 `D1-170` | Consistent with DEC-015 | Stated for school updates; applies by analogy to reports naming a school (Q10). Overlap → FR-ACC-018. |

### 1d. Public board and sharing

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C27 | The upper half of Page 4 displays **accepted** reports so other users can see them and interact. Part B: "the variety of submitted feedback". | `D2:L0369` (baseline), `D1:L0103`, `D2:L0155` (B); A3 §4 Page 4 row | Consistent with DEC-015 | V&S §4.1 M4 "accepted reports are public". Ordering, filters, search: Q36. What is shown about the submitter: FBK-D04, Q05. |
| FBK-C28 | On published reports, users can leave "functional" reaction icons and share the report to other social networks. | `D2:L0370–L0372` (baseline), `D1:L0104–L0106`, `D2:L0156` (B); A1 `D1-093` | Consistent with DEC-013 | Opinions need sign-in (FR-ACC-002); sharing is not restricted by any decision (FBK-D03). |
| FBK-C29 | Sharing is meant to spread discussion of air-pollution topics on other platforms. | `D2:L0379` (baseline), `D1:L0113–L0114`, `D2:L0162` (B); A1 `D1-097` | No decision yet | Channels unnamed; handbook chose link / Facebook / Zalo (FR-HBK-023). Own URL per report: Q28. |
| FBK-C30 | There is no comment function, to limit personal attacks and keep the website focused on being a quality information source on air pollution. | `D2:L0379` (baseline), `D1:L0114`, `D1:L0061`, `D2:L0328`, `D2:L0162`, `D2:L0115` (B); A1 `D1-061`, `D1-098` | No decision yet | Stated in every version (B, C, D1). No DEC for M4 (DEC-061 / FR-HBK-022 cover M3 only); V&S §4.1 M4 is silent. = HBK-C69. Recommend confirming. |
| FBK-C31 | The home's key-news section shows **featured** (nổi bật) reports; clicking one opens the board, where the user can react or share but not comment. Part B: "those feedback items", no "featured" qualifier. | `D2:L0328` (baseline), `D1:L0061`, `D2:L0115` (B); A3 R11 | Consistent with DEC-054 | FR-HOME-020 (featured by operators or moderators, up to three). = HOME-C51. Residual details: Q29. |

### 1e. Opinions

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C32 | Reactions are deliberate, not casual: the user must click an "Opinion" box, which then offers four options. | `D2:L0373` (baseline), `D1:L0107`, `D2:L0156` (B); A1 `D1-094` | Consistent with DEC-013 | Glossary *opinion*: given by a signed-in user (FR-ACC-002). |
| FBK-C33 | **Support** = "can help" (có thể hỗ trợ được). | `D2:L0374` (baseline), `D1:L0108`, `D2:L0157` (B); A1 `D1-095` | Consistent with DEC-015 | Operators match needs and offers (DEC-015). |
| FBK-C34 | **Need** = "agree, empathise, or also need the corresponding support" (Part B: "or need support"). | `D2:L0375` (baseline), `D1:L0109`, `D2:L0158` (B) | Consistent with DEC-015 | Source meaning is broader than glossary "has the same need": it also covers agreement / empathy. → Q11. |
| FBK-C35 | **Innovate** = "finds the idea interesting". | `D2:L0376` (baseline), `D1:L0110`, `D2:L0159` (B) | No decision yet | Glossary repeats it; no use of Innovate is defined beyond "weight" (C37). What "idea" means on a pollution complaint: Q11. |
| FBK-C36 | **Verify** = "the information is verified" (thông tin được xác minh). | `D2:L0377` (baseline), `D1:L0111`, `D2:L0160` (B); A1 §8 #17 | No decision yet | Glossary: *meaning to be specified*. Any signed-in user could mark a report "verified", which clashes with *verified* = approved by staff (FR-SUB-033) and with CON-004. → Q11. |
| FBK-C37 | Use 1: reactions show interest and raise the "weight" (trọng số) of an issue; for this, users typically choose Verify or Innovate. | `D2:L0379` (baseline), `D1:L0113`, `D2:L0162` (B); A1 `D1-096` | No decision yet | Weight never defined (formula, display, effect on ordering or follow-up priority). Featured reports are a staff pick, not weight-based (DEC-054). = HOME-C54. → Q13. |
| FBK-C38 | Use 2: a user who needs similar help chooses Need; operators then aggregate similar needs and suggest connections or propose solutions where possible. | `D2:L0380` (baseline), `D1:L0115`, `D2:L0163` (B); A1 `D1-099` | Consistent with DEC-015 | Implies operators see who chose Need (identity) — not other users (FR-ACC-011). → Q14, Q15. Borderline `HELP`. |
| FBK-C39 | A user able to help chooses Support; operators may consult them and, **after verification**, connect them with the person needing help. | `D2:L0380` (baseline), `D1:L0115`, `D2:L0163` (B); A1 `D1-100` | Consistent with DEC-015 | What is verified (the helper's identity? capacity?) and how contact details are exchanged without exposing users: Q15. Analogy with M7 help offers (`D3:L0087–L0092`). |
| FBK-C40 | A signed-in general user uses the site almost as a visitor does; "Page 3 and Page 4 do not change" after sign-in. Read literally, visitors could react. | `D2:L0397` (baseline), `D1:L0132`, `D2:L0180` (B); A1 §4 Guest | Conflicts with DEC-013 | = ACC-C06. DEC-013 / FR-ACC-002 reserve opinions for signed-in users. |

### 1f. Follow-up by operators: triage, referral, replies, progress summary, ETA

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C41 | As soon as a report arrives, operators aggregate and verify the information, classify it and forward it to the relevant groups for handling. | `D2:L0384` (baseline), `D1:L0119`, `D2:L0167` (B); A1 `D1-103` | Consistent with DEC-015 | Classification scheme and the "relevant groups" (internal teams? external units?) are undefined → Q18. |
| FBK-C42 | Operators contact relevant agencies, or schools that have successfully solved a similar problem, to seek support; and connect the needed resources so as to reply quickly. | `D2:L0384`, `D2:L0367` (baseline), `D1:L0119`, `D1:L0101`, `D2:L0167` (B); A1 `D1-091`, `D1-104` | Consistent with DEC-015 | DEC-015 operator: "contact with authorities and schools". Contacts are informal: the team cannot work officially with the Departments (`D1:L0238–L0239`, CON-004). |
| FBK-C43 | The operations team receives Page 4 feedback, classifies, verifies and forwards it to the relevant units; it may work closely with UNDP Vietnam's Environment unit to develop research, run solution projects and bring in stakeholders; it "directly operates the heart and the brain". | `D2:L0458` (baseline), `D1:L0192–L0193`, `D2:L0230` (B: no Page 4 duty); A1 `D1-166`, `D1-167`; A3 §4 Resources row | Consistent with DEC-015 | = ACC-C44. "Phòng Môi trường" of UNDP could not be verified (A6 §5 item 5). |
| FBK-C44 | Two typical cases: the issue cannot be solved immediately; or it can be solved now, fully or in part. | `D2:L0385` (baseline), `D1:L0120`, `D2:L0168` (B); A1 `D1-105` | No decision yet | A case-type field? → Q17, Q18. |
| FBK-C45 | Case 1 (not solvable now): the user must receive a reply from the website confirming that the issue is known, which unit it was sent to (Part B: "list the name explicitly"), and the handling plan including a time estimate. | `D2:L0386` (baseline), `D1:L0121`, `D2:L0169` (B); A1 `D1-106`; A3 §4 Page 4 row | No decision yet | Mandatory reply. A plan / ETA depends on third parties the platform has no mandate over (CON-004, FBK-D10). Channel to visitors: Q03, Q16. |
| FBK-C46 | Case 2 (solvable now or in part): act at once within scope — e.g. a report of fine dust from a construction site next to a school → operators contact the parties concerned to deploy urgent measures such as covering with tarpaulins. | `D2:L0387` (baseline), `D1:L0122`, `D2:L0170` (B); A1 `D1-107`, §9 | No decision yet | An offline action; the platform can only record it. Feasibility is a claim to verify (A1 §9). |
| FBK-C47 | Parts that cannot be solved now (e.g. rules on building materials, construction hours) still require a transparent reply to the user, as in case 1. | `D2:L0387` (baseline), `D1:L0122`, `D2:L0170` (B); A1 `D1-108` | No decision yet | — |
| FBK-C48 | Replies sent privately to the user must also be summarised as progress in the report's public display on Page 4, so that other users can follow. | `D2:L0389` (baseline), `D1:L0124`; A1 `D1-110` | Consistent with DEC-004 | V&S §4.1 M4 "public progress summary"; glossary *progress summary*. Part B put it "in the comment section" (C56). States, content, author, history: Q17. |
| FBK-C49 | Many platform functions need people to verify, reply, edit and connect directly; budget is needed for surveys, interviews and on-the-ground verification (calls, interviews, field visits) of Page 4 content. | `D2:L0467–L0468` (baseline), `D1:L0202–L0203`; A1 `D1-176`, `D1-177` | No decision yet | Staffing dependency (ASM-005). Recording off-platform checks (method, date) as for submissions (FR-SUB-032)? Q18. |
| FBK-C50 | Researchers and operators combine feedback reports and school difficulty reports to plan support for each school or long-term solutions for many schools. | `D2:L0441` (baseline), `D1:L0176`, `D2:L0217` (B); A1 `D1-154` | No decision yet | = SUB-C52. Implies a staff view over both data sets (FR-SUB-021 gives operators difficulty reports). Borderline `ADM`. |
| FBK-C51 | The operators must "reply quickly" (nhanh chóng trả lời lại). | `D2:L0367` (baseline), `D1:L0101`, `D2:L0153` (B) | No decision yet | No time target anywhere. V&S §2.2 lists "time to first reply" as a later pilot measure (FBK-D19). → Q16. |

### 1g. Aggregation, surveys, research use

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C52 | (D1 proposal) Page 4 records **and periodically aggregates** (tổng hợp lại định kỳ) users' feedback. | `D1:L0033` (yellow); A1 `D1-040`, §8 #16; A3 R10 | No decision yet | Period, output (public summary? internal report? article?) and audience undefined. → Q20. |
| FBK-C53 | Unresolved parts of issues are always recorded and may be compiled into research, to make evidence-based proposals to the relevant public bodies, closer to real needs. | `D2:L0388` (baseline), `D1:L0123`, `D2:L0171` (B); A1 `D1-109` | No decision yet | = HBK-C79. A register of unresolved issues → Q19. Proposals to public bodies are outside the platform (CON-004). |
| FBK-C54 | Information on pollution causes and school-environment difficulties sent via Page 4 is not only operational data but research data, to identify trends, hotspots and policy gaps. | `D2:L0476` (baseline), `D1:L0211`; A1 `D1-186` | No decision yet | "Hotspots" presupposes a location per report (Q06). |
| FBK-C55 | Operators may compile related expert articles from feedback information for the user community. | `D2:L0381` (baseline), `D1:L0116`, `D2:L0164` (B); A1 `D1-101` | Consistent with DEC-060 | = HBK-C21. Agreed as FR-HBK-012 (operators draft, anonymised; editor publishes). Anonymisation rule: FBK-D09, Q22. |
| FBK-C56 | A research, survey and field-data support team (not needed fully at first) aggregates feedback, runs field surveys, supports school interviews, records unresolved difficulties and turns observations into policy recommendations; it may draw on volunteers, research collaborators, interns or academic partners. | `D2:L0461–L0462` (baseline), `D1:L0196–L0197`; A1 `D1-171`, `D1-172` | No decision yet | = ACC-C47. No matching role in DEC-015 (glossary *research team* is "to be specified"). → Q32. |
| FBK-C57 | (Data web, highlighted) Periodically collect the opinions of users and schools, possibly split by district rather than all at once. | `D3:L0091` (yellow, Priority 3); A4 `D3-081`, `D3-082`, §6 workflow 5 | No decision yet | Sits under D3 §3.1 (difficulty reports / help offers). Districts no longer exist → ward / commune (CON-003, FBK-D14). Survey content, channel, frequency undefined (A4 §8). → Q21. |
| FBK-C58 | The platform creates a mechanism to record difficulties, reflect needs and aggregate practice from the ground; UNDP could turn these data and feedback into analytical reports, policy proposals, evidence for future interventions, and lessons for programme planning. | `D2:L0565–L0571` (baseline), `D1:L0300–L0307`; A1 `D1-216`; A3 §4 UNDP row | No decision yet | Implies exportable aggregate data (A3). Aggregated / anonymised only: FBK-D16. Data controller and sharing agreement: A6 §5 item 5; Q22. |
| FBK-C59 | UNDP could help design the pilot, define impact criteria, monitor usage and usefulness, and adjust the model based on real feedback. | `D2:L0559–L0563` (baseline), `D1:L0294–L0298`; A1 `D1-215` | No decision yet | Pilot-phase (DEC-002: pilot needs a new decision). Feedback here = feedback on the platform (cf. C15). |
| FBK-C60 | Continuous improvement: regular user feedback collection (from all facility types) and data-driven platform enhancements based on usage patterns. | `D4:L0071–L0073`; A5 `D4-073` | No decision yet | **D4 only** (superseded vision); A5 §10 keeps the "feedback loop" valid in a schools-only scope. Overlaps C15, C57. |
| FBK-C61 | Admin analytics include "user engagement metrics". | `D3:L0131` (Priority 4); A4 `D3-114` | No decision yet | Undefined; could include report and opinion counts. Borderline `ADM`. |

### 1h. Other contact flows (school wants to take part, site help, help-request escalation)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C62 | After asking a school representative for contact details, if there is no contact "after some time" and the user still thinks the reason legitimate, the user may ask the operations board for help **by sending feedback on Page 4**; after verification the board can only commit to forwarding the request and cannot make the school agree, though help is always encouraged. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 `D1-123`, `D1-228`, W2, §8 #18 | No decision yet | = ACC-C44 (part). Borderline `HELP` (mechanism undecided, DEC-004; DEC-026). Published reports are public (C27, C48) → a private escalation would become public (A1 §8 #18). Waiting period undefined. → Q23. |
| FBK-C63 | The reference layout shows a floating "Need help?" (Avez-vous besoin d'aide?) chat button. | `D2:L0011` (Part A, image); A2 `D2A-093` | No decision yet | **Image only.** = MAP-C69. Site support, not *help request* between schools. Borderline `NFR`. → Q25. |
| FBK-C64 | Help between schools should go through a form, not necessarily messaging, to avoid spam. | `D3:L0090` (yellow, Priority 3); A4 §2 | No decision yet | Stated for help offers (`HELP`); relevant to how operators connect Need / Support users (Q15) and to spam control (Q26). |
| FBK-C65 | If the user represents a school, signing in helps them update information and receive more suitable support. | `D2:L0303` (baseline), `D1:L0036` | No decision yet | Only source text near DEC-059's "Your school wants to take part?" (FBK-D08); no contact form for schools exists in any source. |

### 1i. Personal data

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C66 | Reports from visitors may contain personal data about third parties; moderation must remove personal data before publication. | `D1:L0033`, `D1:L0103`; A6 Item 8 (cites "`D1:L0091`" — a mis-reference; the feedback page is `D1:L0033` / `D2:L0091`) | Consistent with CON-001 | Mirrors FR-SUB-030 / FR-HBK-011 for submissions and articles. Faces, plates, names of staff or neighbours (Q07, Q10). |
| FBK-C67 | All personal information of ordinary users (name, email, linked school, …) is never displayed and cannot be requested or looked up in any form. | `D2:L0392` (baseline), `D1:L0127`; A1 `D1-111` | Consistent with DEC-011 | FR-ACC-011 → published reports and opinions show no submitter identity (FBK-D04). |
| FBK-C68 | Costs for data security, maintenance, backup and technical-risk handling are needed because the platform receives users' feedback, manages accounts and holds school data; the technical team must be security-aware because the site coordinates sensitive information. | `D2:L0470`, `D2:L0454` (baseline), `D1:L0205`, `D1:L0189`; A1 `D1-179` | No decision yet | Borderline `NFR`. Infrastructure list includes "a feedback-sending system and notifications" (`D1:L0201`). |

### 1j. Superseded and earlier-version statements

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-C69 | Part B: the website's private replies are summarised as progress "in the comment section" (ở phần bình luận) — contradicting B's own no-comment rule. | `D2:L0172` (B only); A3 §2, §4, R9 | No decision yet | C/D1 replaced it with the public display (C48); A3 R9 suggests C/D1; glossary *progress summary* follows C/D1. Listed so the change is traceable. |
| FBK-C70 | D4 "Collaborative Community": discussion forums by facility type and common challenges, cross-sector working groups for shared problems, expert Q&A sessions and webinars. | `D4:L0027–L0030`; A5 `D4-036`–`D4-038` | Superseded by DEC-004 | M8 forums `Won't` (DEC-004); cross-sector DEC-001. The feedback board (no comments, C30) is the only place users raise problems. |
| FBK-C71 | Prototype "Community" nav entry, "Community Forum (Join Discussions)" card and footer with placeholder contact (email, phone). | `D4:L0003` (prototype); A5 §8, §9 | Superseded by DEC-004 | **Prototype only.** = HOME-C70, C71, C72. Placeholder contacts reappear in the existing code (§4). |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Implied requirement | What the sources say | Versus decisions | Notes |
|---|---|---|---|---|
| FBK-D01 | A **moderator** decides whether a feedback report is published, against the community standards. | Operations board publishes (`D1:L0101`); the moderation team only reviews school updates (`D1:L0194–L0195`). | Implied by DEC-015 (not in sources) | Replaces C22. |
| FBK-D02 | Publication (moderator) and follow-up (operator: triage, contacts with authorities and schools, replies, progress summary, matching Need / Support) are separate staff duties; one person may hold both roles. | One "Ban Điều hành" does both (`D1:L0101`, `D1:L0119`, `D1:L0193`); overlap allowed early on (`D1:L0195`). | Implied by DEC-015 (not in sources) | FR-ACC-018. Which role features a report: both (DEC-054). |
| FBK-D03 | A visitor (including a pupil under 16) can submit, read and share reports; only a signed-in user (16+) can give an opinion. | Signed-in use = visitor use (`D1:L0132`); "users" react (`D1:L0104`). | Implied by DEC-013 (not in sources) | = FR-ACC-001 + FR-ACC-002 applied to M4; mirrors FR-HOME-020 and HBK-D01. Consequence: under-16 pupils cannot say "Need". |
| FBK-D04 | Published reports, progress summaries and opinion displays show no personal information about the submitter or about who reacted (no name, email, display name or linked school). | Silent on what a published report shows. | Implied by DEC-011 (not in sources) | FR-ACC-011, `D1:L0127`. Whether a report may show "school representative of X" (a school, not a person): Q05. |
| FBK-D05 | When an account is deleted, its published feedback reports and opinions are kept but anonymised. | Silent. | Implied by DEC-021 (not in sources) | = FR-ACC-031. Implies reports and opinions by signed-in users are linked to the account (inference) — also needed for "one opinion per user" (Q12) and a "my reports" view (Q31). |
| FBK-D06 | An administrator can suspend or delete an account that abuses the board (e.g. offensive reports, opinion spam). | Silent (no-comment rule only, `D1:L0114`). | Implied by DEC-021 (not in sources) | = FR-ACC-030 applied to M4; visitors have no account to suspend (Q26). |
| FBK-D07 | Up to three published reports are featured on the home by operators or moderators; only accepted reports can be featured; a visitor can open and share a featured report but must sign in to react. | "Featured" without a rule (`D1:L0061`); A3 R11. | Implied by DEC-054 (not in sources) | = FR-HOME-020, HOME-D10, HOME-D11. Feature / un-feature action belongs to this area's staff tools. |
| FBK-D08 | A "Your school wants to take part?" contact form, reached from the home, is handled by staff, who may then invite a school representative. | No source has such a form. | Implied by DEC-059 (not in sources) | = FR-HOME-009; DEC-016 (invitation only), FR-ACC-021, FR-ACC-024. Fields, handler role, states: Q24. Not a public feedback report. |
| FBK-D09 | When operators reuse feedback reports in handbook articles, the reports are anonymised and an editor publishes the article. | Operators compile articles (`D1:L0116`); no anonymisation or editor step. | Implied by DEC-060 (not in sources) | = FR-HBK-012; DEC-011, CON-001. Anonymisation rule: Q22. |
| FBK-D10 | The board, replies and progress summaries present the platform as independent: they never claim official status, and "forwarded to <agency>" is not presented as that agency's acceptance or commitment. | "Official portal" (`D1:L0023`); reply names the unit and plan (`D1:L0121`). | Implied by DEC-003 (not in sources) | CON-004; BR-005 note ("records and refers"). |
| FBK-D11 | Board interface, categories, statuses and staff reply templates are in English; proper names (schools, wards / communes, authorities) keep their Vietnamese form. | All sources in Vietnamese. | Implied by DEC-012 (not in sources) | CON-006. Language of users' own report text: Q27 (V&S risk 1). |
| FBK-D12 | Navigation and page name use "Feedback board"; the page does not use "Trang 4". | "Trang 4" everywhere. | Implied by DEC-004 (not in sources) | FR-HOME-006, glossary *module*. Existing code: "Feedback" / "Connect With Us". |
| FBK-D13 | In the demonstrator there are no real users: any report shown is sample data, visibly labelled; no fictitious report attributes a problem to a real school; M4 is shown end to end (submit → moderate → publish → opinion → operator follow-up → progress summary) with test accounts, and data created in a live demonstration is labelled sample and deleted afterwards. | Silent. | Implied by DEC-002 (not in sources) | SC-1, SC-2; DEC-025 / DEC-065 by analogy (FR-SCH-025, FR-SCH-026, FR-HBK-014). Confirm the "no fictitious report about a real school" reading: Q33. |
| FBK-D14 | A report's location, if recorded, and any per-area aggregation or survey use ward / commune, never district. | Surveys "by district" (`D3:L0091`). | Implied by CON-003 (not in sources) | FR-SCH-004. Replaces "quận" in C57. |
| FBK-D15 | The board collects the minimum personal data from submitters; reports, photos (if any) and progress summaries are checked for personal data (third parties, faces, names) before publication; a privacy notice tells submitters what is kept and who sees it. | Only A6 Item 8 (C66). | Implied by DEC-011 (not in sources) | CON-001; FR-SUB-030, FR-HBK-011 analogues. |
| FBK-D16 | Feedback data shared with a partner (e.g. UNDP) for research or policy is aggregated or anonymised; no submitter identity or contact detail is shared. | Data and feedback turned into reports and policy (`D1:L0300–L0307`). | Implied by DEC-011 (not in sources) | CON-001; needs a named data controller and agreement (A6 §5 item 5). |
| FBK-D17 | Because visitors may be under 16 (DEC-013) and their age is not known, submitting a report must not require personal data from a visitor; any optional contact detail is collected under CON-001 (child consent). | Silent; existing code requires name and email. | Implied by DEC-013 (not in sources) | **Inference** from DEC-013 + CON-001 + DEC-019 (no age stored). Confirm in Q03. |
| FBK-D18 | A school's difficulty reports (staff only) are never shown on the feedback board; operators may view both data sets together. | Two mechanisms (`D1:L0173–L0176`); visibility of difficulty reports not discussed. | Implied by DEC-031 (not in sources) | FR-SUB-020, FR-SUB-021; C16, C50. |
| FBK-D19 | The system records, per report, when it was received, first replied to and closed, so that "number of reports handled and time to first reply" can be measured in a pilot. | "Reply quickly" (`D1:L0101`); no metric. | Implied by DEC-002 (not in sources) | V&S §2.2 later-pilot measures (targets not set). |

---

## 3. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Categories.** Which report categories: pollution cause (construction, traffic, burning, industry, other?), difficulty implementing a solution (by solution group? by the six difficulty categories of FR-SUB-019?), problem with the website (`D1:L0033` yellow), escalation of an unanswered help request (`D1:L0133`), user question (FR-HBK-026)? Single or multiple choice? Are some categories private (never published)? Editable by an administrator (like solution groups)? | `D1:L0023`, `D1:L0033`, `D1:L0100`, `D1:L0133`; FBK-C14, C15, C62; A3 R10 |
| Q02 | **Required fields.** Title, description (length limits), category, location (Q06), related school, date / time observed, photos (Q07), contact (Q03)? Which are mandatory? Any guidance text (e.g. "do not include names of people")? | `D1:L0103`; A1 §6; FBK-C17, C18 |
| Q03 | **Contact details of visitors** (moved from ACC). Does the form ask a visitor for an email (or phone) so operators can send the private reply (`D1:L0121`)? Optional or required? Who sees it (operators only)? How long is it kept? A visitor may be under 16 (DEC-013): is a contact field acceptable under CON-001, or must replies to visitors be public only (progress summary)? For signed-in users, is the account email used? | `D1:L0033`, `D1:L0121`, `D1:L0124`; A1 §8 #15; ACC Q08; FBK-C19, D17; A6 Item 8 |
| Q04 | **"As a pupil, teacher or admin."** Keep a self-declared capacity field (pupil / parent / teacher / school staff / other), or drop it, as DEC-020 does for accounts? Why "admin"? | `D1:L0033`, `D2:L0091`; A1 §8 #14; A3 §8 #8; ACC Q23; FBK-C11 |
| Q05 | **Anonymous publication.** What does a published report show about its author: nothing, "a visitor" / "a member", or "school representative of <school>" when a representative reports for their school? Can a signed-in user choose to appear as a visitor? | FR-ACC-011; FBK-C12, C67, D04 |
| Q06 | **Location of a report.** Linked to a school record (pick from the school list?), a ward / commune (CON-003), a map pin, a free-text address, or none? Is the board shown on the map or on a school's page ("reports near this school")? Scope "around" (`D1:L0023`) vs "in" schools (`D1:L0033`)? Needed for "hotspots" (`D1:L0211`) and per-area aggregation. | `D1:L0023`, `D1:L0033`, `D1:L0211`; FBK-C03, C54, D14 |
| Q07 | **Photos / attachments.** Allowed (evidence of a construction site, smoke)? Types, size, how many (`NFR`)? Checked for faces, licence plates, names before publication (CON-001)? Public with the report? | DEC-034 (submissions only); FBK-C66, D15 |
| Q08 | **Moderation criteria and states.** Content of the community standards (no personal data, no insults, no defamation, no advertising, on-topic, not a duplicate…)? States: *pending*, *published*, *rejected* (with reason to submitter?), *changes requested*? Can a published report be edited, hidden or unpublished later? Can a submitter withdraw it? Where are the standards shown to submitters? | `D1:L0101`; A1 `D1-227`; glossary *community standards*; FBK-C21, C23 |
| Q09 | **Publication vs follow-up.** Does publication wait for operator verification (`D1:L0119`) or only for the standards check (`D1:L0101`)? Are rejected or private reports (website problems, escalations, questions) still followed up by operators? | `D1:L0101`, `D1:L0119`; FBK-C25 |
| Q10 | **Reports naming third parties.** May a public report name a school, a construction company, a business or a person? Who checks accuracy before publication (defamation, CON-004)? Can a named school respond (right of reply via the progress summary)? Could reports and opinion counts about a school act as a public rating (V&S risk 6)? | `D1:L0122`, `D1:L0195`, `D1:L0265–L0270`; FBK-C09, C26 |
| Q11 | **Meaning of the four opinions.** Verify: "I witnessed this too", a staff-only verification mark, or dropped (clash with *verified*, FR-SUB-033)? Innovate on a complaint: "the idea is interesting" — which idea? Need: "I have the same need" or also "I agree / empathise" (`D1:L0109`)? Keep four options? | `D1:L0108–L0113`; A1 §8 #17; glossary *opinion*; FBK-C34–C37 |
| Q12 | **One opinion per user?** One option per user per report, or several of the four? Changeable and withdrawable? Opinion on one's own report? | `D1:L0107`; FBK-C32, D05 |
| Q13 | **Counts and weight.** Are counts shown publicly, per option or in total? How is "weight" (`D1:L0113`) computed and used: ordering of the board, operator priority, aggregation? Visible to visitors? | `D1:L0113`; FBK-C37; DEC-054 |
| Q14 | **Who sees who reacted.** Operators only, and only for Need / Support (needed for matching)? Never other users or schools (FR-ACC-011)? | `D1:L0115`; FBK-C38, C39, D04 |
| Q15 | **Connecting Need and Support users.** How do operators connect them without revealing identities: by contacting each by email and sharing details only with both consents? What is "verified" about a Support user? Is this the same mechanism as M7 help requests / offers (`D3:L0087–L0092`)? | `D1:L0115`; `D3:L0089–L0090`; FBK-C38, C39, C64; borderline `HELP` |
| Q16 | **Reply channel and time targets.** Private reply by email, in-app message, or dashboard? Notification to the submitter on publication, rejection, reply, status change (`NOTIF`)? Target for first reply ("quickly", `D1:L0101`) and for publication decision? Reminders to operators? | `D1:L0025`, `D1:L0101`, `D1:L0121`, `D1:L0124`; A1 §8 #21; A6 Item 7; FBK-C20, C51, D19 |
| Q17 | **Progress summary.** States (e.g. *received*, *forwarded*, *in progress*, *partly resolved*, *resolved*, *cannot be resolved now*, *closed*)? Who writes it (operator)? Does it name the agency forwarded to and show the ETA publicly (`D1:L0121`)? One summary updated over time, or a dated history? Is the private reply's content ever public beyond the summary? | `D1:L0121`, `D1:L0124`; glossary *progress summary*; FBK-C44–C48, D10 |
| Q18 | **Classification and triage fields (staff).** Case type (not solvable now / solvable or partly), category, related school or solution group, forwarded-to unit, assigned operator, internal notes, off-platform checks (method, date, as FR-SUB-032)? Duplicate / merge of similar reports? | `D1:L0119–L0122`; FBK-C41, C44, C49 |
| Q19 | **Unresolved-issues register.** What is recorded for unresolved parts (`D1:L0123`), who can see it (operators, research team), and does it feed reports to partners? | `D1:L0123`, `D1:L0197`; FBK-C53 |
| Q20 | **Periodic aggregation** (`D1:L0033` yellow). Keep the proposal? Period (monthly? per semester?), dimensions (category, ward / commune, status), output (staff dashboard, public summary page, handbook article, partner report)? | `D1:L0033`; A1 §8 #16; A3 R10; FBK-C52 |
| Q21 | **Surveys of users and schools** (`D3:L0091`). A platform feature (questionnaires sent to users and school representatives, by ward / commune) or an offline activity of the research team? Who designs them; consent; channel; in the first release? | `D3:L0091`; A4 `D3-081`, `D3-082`; FBK-C57, C60, D14 |
| Q22 | **Research use and data sharing.** What may operators, the research team and partners (UNDP) receive: aggregated counts, anonymised report texts? Anonymisation rule for reports reused in handbook articles (FR-HBK-012) and partner reports? Who is the data controller? | `D1:L0116`, `D1:L0123`, `D1:L0300–L0307`; A6 Item 8, §5 item 5; FBK-C55, C58, D09, D16 |
| Q23 | **Escalation of unanswered help requests** (`D1:L0133`). Through the public board (and so public once accepted, A1 §8 #18) or through a private category visible to operators only? Waiting period before escalation? Depends on the M7 mechanism (`HELP`). | `D1:L0133`; A1 `D1-228`, §8 #18; FBK-C62 |
| Q24 | **Contact form for schools wanting to take part** (DEC-059). Fields (school name, ward / commune, contact person's name, role, email, phone — personal data)? Who handles it (administrator, who invites; or operator)? States (new, contacted, invited, declined)? Link to the invitation and its confirmation record (FR-ACC-021, FR-ACC-024)? Same inbox as feedback reports or separate? | DEC-059, DEC-016; FR-HOME-009; FBK-C65, D08 |
| Q25 | **Site-wide help / contact** (moved from MAP). Is there a general contact form (questions, partnership proposals, press) or a help widget (`D2:L0011` image)? Are website problems (`D1:L0033` yellow) a feedback category, a separate private form, or both? Which public contact details (the existing placeholders are fictitious)? | `D2:L0011`; `D1:L0033`; MAP Q29; FBK-C15, C63, C71; §4 |
| Q26 | **Abuse and spam control.** Rate limits per visitor, CAPTCHA, duplicate detection, a "report this report" action, blocking repeated abusers who have no account? Opinions protected by sign-in (FR-ACC-002). | `D1:L0114`; `D3:L0090`; FBK-C64, D06; existing global rate limit (§4) |
| Q27 | **Language of report text.** The interface is English only (DEC-012), but most submitters write Vietnamese (V&S risk 1). Accept Vietnamese text? Do operators translate the progress summary? | DEC-012; CON-006; FBK-D11 |
| Q28 | **Sharing.** Each published report with its own URL? Channels (copy link, Facebook, Zalo as FR-HBK-023)? What a shared preview shows (no personal data)? | `D1:L0106`, `D1:L0113`; FBK-C29 |
| Q29 | **Featured reports — residual** (HOME Q13). Fields shown on the home (title, ward / commune, status, opinion counts)? Are reports about the website excluded? Un-featuring; how long a report stays featured? | DEC-054; FR-HOME-020; FBK-C31, D07 |
| Q30 | **Retention.** How long are published, rejected and resolved reports, visitor contact details and opinions kept? Hard delete vs archive? (`NFR`) | DEC-021; CON-001; FBK-D05 |
| Q31 | **"My reports".** Can a signed-in user see their own reports, their state and private replies (e.g. from the dashboard)? Can a visitor follow their report (e.g. a link sent by email)? | Not in sources; FBK-D05 |
| Q32 | **Research team.** Is it a platform role (access to aggregated or unresolved data) or outside the platform? DEC-015 has four staff roles only. | `D1:L0196–L0197`; ACC-C47, ACC Q14; glossary *research team*; FBK-C56 |
| Q33 | **Demonstrator content.** Sample reports shown on the board (how many, which categories)? May they mention real places or real schools, or only fictitious ones, labelled "Sample"? Which live-demonstration flow? | DEC-002, DEC-025, DEC-065; SC-1, SC-2; FBK-D13 |
| Q34 | **Priority.** ISS-004 recommended M4 as "Should"; DEC-004 put it in the release. Which board features are Must / Should / Could for the demonstrator (e.g. opinions and matching vs submit / moderate / progress summary)? | ISS-004, DEC-004; ASM-005 |
| Q35 | **Board listing.** Ordering (newest, most opinions, open first), filters (category, ward / commune, status), search, pagination? Are resolved reports kept on the board? | `D1:L0103`; FBK-C27 |
| Q36 | **Staff tools.** One staff inbox for reports, escalations, school participation requests and website problems, with assignment and notes (`ADM`)? Notification of new reports to moderators / operators (`NOTIF`)? | `D1:L0030` (yellow), `D1:L0119`; FBK-C24, C41 |

---

## 4. Coverage note

**Decision and product documents read:** `decision-log.md` v0.3 (ISS-001–014,
DEC-001–066 in full; esp. DEC-002, 003, 004, 010, 011, 013, 015, 016, 019,
020, 021, 025, 031, 034, 054, 059, 060, 061, 065); `glossary.md` v1.2 (all,
esp. §2 roles, §7 feedback board, §9 personal data, "Do not use");
`vision-and-scope.md` v1.3 (all, esp. §1.2, §2.1 BR-005 and note, §2.2 SC-1,
SC-2 and later-pilot measures, §3.1, §4.1 M4, §4.2, §5 CON-001, CON-003,
CON-004, CON-006, §6 ASM-005, §7 risks 1, 6, 7); `requirements-register.md`
(areas table; ACC–HBK all rows and every "Questions moved to other areas"
table — four rows target FBK: ACC §1.9, MAP §4.8, HOME §6.8, HBK §7.8);
`sources/README.md`; `HBK_candidates.md` (format, §1g, §2, §3, §4); FBK-tagged
rows of `ACC_candidates.md` (C03, C06, C20, C44, C45, C47, D11, Q08, Q23),
`HOME_candidates.md` (C51–C54, C70–C72, D10, D11, Q13, Q17), `SUB_candidates.md`
(C51, C52), `MAP_candidates.md` (C69, Q29), `HBK_candidates.md` (C21, C49,
C69, C70, C79).

**Extractions opened:** `D1_proposal_latest.txt` L0001–L0334 (all, in full);
`D2_proposal_drafts.txt` Part A L0001–L0013 and keyword hits (no feedback page
confirmed); Part B L0085–L0097, L0112–L0116, L0147–L0200, L0216–L0272 (Page 4
complete, staffing, limits); Part C L0290–L0303, L0324–L0332, L0364–L0402,
L0437–L0466, L0558–L0576, L0594–L0602 and every keyword hit;
`D3_data_web.txt` L0001–L0135 (all); `D4_ai_platform.txt` L0001–L0101 (all).

**Analysis reports, sections read:** A1 §1 outline, §2 rows `D1-014`–`D1-016`,
`D1-022`–`D1-025`, `D1-033`, `D1-034`, `D1-040`, `D1-041`, `D1-059`–`D1-061`,
`D1-089`–`D1-111`, `D1-123`, `D1-150`–`D1-154`, `D1-166`–`D1-172`,
`D1-175`–`D1-179`, `D1-185`–`D1-187`, `D1-194`–`D1-197`, `D1-207`,
`D1-215`–`D1-228`; §3.5, §3.6; §4 Guest; §5 W2, W3, W4; §6 Feedback,
Reaction, Share rows; §7 Operations team and research team rows; §8 #1–#28
(esp. #14–#18, #21, #24, #27); §9; §10. A2 §1, `D2A-003`, `D2A-093`,
`D2A-094`. A3 §1, §2, §3 row 12, §4 (Objectives, Overview, Home, Page 4,
Student, Resources, Limitations, UNDP rows), §5 #9, #15, §6 #11, #15, #18,
#19, #22, #26, #31, #38, §7 R9–R12, §8 #6, #8, #9, #12. A4 §1 highlights,
§2 `D3-081`, `D3-082`, `D3-114`, §5–§8. A5 §2 `D4-009`, `D4-015`,
`D4-036`–`D4-038`, `D4-073`, §3, §5, §8, §9, §10. A6 Item 7, Item 8, §4,
§5.

**Search terms (grep over extractions and reports):** phản hồi, phản ánh,
Trang 4, Opinion, Support, Need, Innovate, Verify, tiêu chuẩn cộng đồng, Ban
Điều hành, bình luận, chia sẻ lên, mạng xã hội, khảo sát, định kỳ, lấy ý kiến,
liên hệ, chăng bạt, công trường, đầu não, tóm tắt tiến độ, feedback, survey,
forum, community, contact, help, engagement, quận.

**Absences confirmed by search:** no source defines the report form's fields,
categories, location, attachments or contact details; no source defines the
community standards, moderation states, rejection notice, edit / withdraw
rules or appeal; no source says whether visitors can react, whether one
opinion per user applies, whether counts are shown, or how "weight" is
computed; "Verify" is never explained; no source defines a reply channel,
notification trigger or time target for replies; no progress-summary states;
no aggregation period or output; no survey design; D3 has **no** feedback
data model; Part A has **no** feedback page; no source mentions a contact
form for schools wanting to take part (DEC-059 only) or a general site
contact (only the Part A image's help bubble and the prototype footer); no
source addresses personal data in reports (only A6 Item 8), spam control for
the board, retention, language of user-written text, or a "my reports" view.

**Source-standing flags:** D1 yellow proposal — FBK-C15, C24, C52 (and the
D1-only channel words in C20); Part B only — C13, C69 (Part B variants noted
in C02, C21, C22, C27, C31, C34, C43, C45); Part A image only — C63; D3
Priority 3 / yellow — C57, C64; D3 Priority 4 — C61; D4 only — C60, C70;
prototype only — C71; A6-only fact — C66 (with a mis-cited line in A6).

**Existing code (context only, not a source).** Read
`apps/backend/src/modules/feedback/` (controller, service, module, DTO),
`apps/backend/src/entities/feedback.entity.ts`,
`apps/frontend/src/components/pages/FeedbackPage.tsx`,
`apps/frontend/src/app/(main)/feedback/page.tsx`, `apps/frontend/src/lib/routes.ts`,
feedback mentions in `components/layout/Header.tsx`, `app/sitemap.ts` and the
three dashboards, and the throttler settings in
`apps/backend/src/config/env.validation.ts`. Divergences from sources and
decisions:
1. **A private contact form, not a public board.** "Connect With Us… a
   question, a partnership proposal, or feedback": messages go to an admin
   inbox only. No publication, no upper-half list of accepted reports, no
   opinions, no sharing, no featured flag, no progress summary (C27–C31,
   C48; FR-HOME-020). It is closer to the site-wide contact of Q25 or the
   school participation form of DEC-059 (Q24) than to M4.
2. **Fields.** `full_name` (required), `email` (required, validated),
   `subject` (required), `message` (required; ≥ 10 characters in the
   frontend only), `phone` (optional). No category, location, school,
   attachment or capacity field (Q01, Q02, Q04, Q06, Q07). Mandatory name and
   email from every visitor — including pupils under 16 — conflicts with data
   minimisation and the reading of FBK-D17 (DEC-011, DEC-013, CON-001, Q03).
3. **No link to accounts.** A signed-in user's message is not linked to their
   account; no "my reports", no one-opinion-per-user basis, no DEC-021
   anonymisation path (FBK-D05, Q31).
4. **Staff workflow.** Endpoints list / unread / get / mark read / delete, all
   restricted to the `admin` role — not *moderator* / *operator* (DEC-010,
   DEC-015). No moderation states (accepted / rejected), no classification,
   forwarding, reply, case type, unresolved record or progress summary
   (C41–C48, Q08, Q17, Q18). Deletion is a hard delete (no retention rule,
   Q30). There is no staff UI for this inbox: the admin dashboard's
   "Feedback" item links to the public `/feedback` page.
5. **Personal data exposure.** The admin `GET` returns name, email and phone
   of every sender; no privacy notice on the form (FBK-D15).
6. **Spam.** Public `POST /feedback` is protected only by the global
   throttler (default 100 requests / 60 s); no CAPTCHA or duplicate check
   (Q26).
7. **Placeholder contact details presented as real:** "contact@airconnecthanoi.org",
   "+84 123 456 789", "1 Dai Co Viet, Hai Ba Trung, Hanoi" (Hai Bà Trưng is a
   former district, CON-003; A5 flags the .org domain as possibly not owned)
   — conflicts with SC-2 (sample labelled) and DEC-003 positioning (Q25).
8. **Naming.** Route `/feedback`, nav "Feedback", page title "Connect With
   Us", metadata "suggestions for improving air quality management in Hanoi"
   — glossary term *feedback board* (FR-HOME-006, FBK-D12). The general
   user's dashboard has a "Share your feedback" link to the same form.
9. **Language.** UI in English (consistent with DEC-012); no handling of
   Vietnamese input specified (Q27).

**Not repeated here (covered by agreed rows):** visitors submit without an
account (FR-ACC-001); opinions need sign-in (FR-ACC-002); no personal
information shown (FR-ACC-011); roles add to general user and several roles
per person (FR-ACC-016–FR-ACC-018); suspension and deletion, anonymisation of
reports and opinions (FR-ACC-030, FR-ACC-031); test accounts (FR-ACC-032);
ward / commune (FR-SCH-004); difficulty reports and operator follow-up
(FR-SUB-019–FR-SUB-022); "verified" ≠ certification (FR-SUB-033); navigation
item (FR-HOME-006); school participation call to action (FR-HOME-009);
featured reports on the home (FR-HOME-020); articles from feedback
(FR-HBK-012); handbook sharing channels (FR-HBK-023); user questions routed
to the board or help requests (FR-HBK-026).

**Counts:** Section 1 — 71 candidates (9 purpose, 11 submitting, 6
moderation, 5 public board & sharing, 9 opinions, 11 follow-up, 10
aggregation / surveys / research, 4 other contact flows, 3 personal data, 3
superseded). Of these: 29 Consistent (27 with a DEC — 11 DEC-015, 7 DEC-004,
3 DEC-013, 1 each DEC-003, DEC-010, DEC-011, DEC-031, DEC-054, DEC-060 —;
2 with a CON — 1 CON-001, 1 CON-004), 4 Superseded (2 DEC-004, 1 DEC-003,
1 DEC-015), 1 Conflicts (DEC-013, = ACC-C06), 37 No decision yet. Section 2 —
19 decision-implied candidates (FBK-D01–D19: 18 implied by a DEC, D14 by
CON-003; D13 and D17 rest partly on inference, flagged). Section 3 — 36 open
questions.
