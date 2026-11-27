# HELP — Requirement candidates: school-to-school help (module M7)

Working input for the requirements register (area `HELP`). Candidates only:
nothing here is an agreed requirement and nothing here decides between the
mechanisms. Terms follow `glossary.md` v1.3 (*help request*, *help offer*,
*school representative*, *general user*, *operator*, *moderator*,
*administrator*, *staff*, *participating school*, *solution group*, *group
status*, *verified*, *difficulty report*, *school situation*, *feedback
report*, *opinion*, *progress summary*, *success story*, *demonstrator*,
*sample data*). Source terms are quoted only where the statement is about that
term: "yêu cầu hỗ trợ / yêu cầu hiển thị email" (→ *help request*), "đề nghị
trợ giúp / đề nghị hỗ trợ (help_offers)" (→ *help offer*), "người phụ trách
vấn đề ô nhiễm không khí / người đại diện / tài khoản School" (→ *school
representative*), "tài khoản Student" (→ *general user*), "Ban Điều hành /
Nhóm Điều hành" (→ *operator*), "BQL / Ban quản lý / admin" (→ precise staff
role), "Trang 2 / Trang 4" (→ school map / feedback board), "hệ thống kết nối"
(connection system), "trường lân cận" (neighbouring schools). Glossary "Do not
use": *Student (account)* → *general user*; *School account* → *school
representative*; *Trang 0–4* → module names; *criterion / tiêu chí* →
*solution group*; *district* → *ward / commune*; *facility* → *school*.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 = Part C + yellow-highlighted edits (proposals only, `A3` §2).
**No D1 yellow edit touches the M7 mechanisms**: the only shaded run near this
area is "đã được ban quản lý phê duyệt" inside `D1:L0031`; the clause "yêu cầu
hỗ trợ từ các trường lân cận" in the same line is baseline (`D2:L0298`,
`D2:L0089` B). The words "bằng email hoặc tin nhắn,.." in `D1:L0025` are a
D1-only, **unshaded** addition (`A3` §2). Every other D1 line quoted below is
baseline. D2 Part A (`L0001–L0064`) is the earliest brainstorm; its help-offer
button (`D2:L0026`) appears **only in Part A**. D2 Part B (`L0065–L0273`) is
intermediate. D3 is the baseline for data: its §3.1 (`D3:L0082–L0092`) is
**Group 3 = Priority 3** ("TÍNH NĂNG BỔ SUNG"); yellow = important (`A4` §1):
`D3:L0087` (label "help_offers"), `L0089`, `L0090`, `L0091`, `L0092` are
yellow, `L0088` is not; `D3:L0135` is a trailing loose note in a separate "+"
list (`A4` §1, §8). D4 is a superseded cross-sector vision; the v0 prototype
is a UI reference only. `A6` facts are external constraints verified
2026-11-23.

D1 ↔ D2 equivalences used below (content identical unless flagged; Part B
reworded): `D1:L0013`=`D2:L0286` (B `L0077`); `L0021`=`L0292`;
`L0025`=`L0296` (B `L0087`); `L0031`=`L0298` (B `L0089`); `L0036`=`L0303` (B
`L0094`); `L0064`=`L0331`; `L0085–L0089`=`L0352–L0356` (B `L0138–L0142`);
`L0090`=`L0357` (B `L0143`); `L0091`=`L0358` (B `L0144`); `L0101`=`L0367`;
`L0115`=`L0380` (B `L0163`); `L0118`=`L0383`; `L0119`=`L0384` (B `L0167`);
`L0127`=`L0392` (B `L0175`); `L0128`=`L0393` (B `L0176`); `L0129`=`L0394` (B
`L0177`); `L0130`=`L0395` (B `L0178`); `L0133`=`L0398` (B `L0181`);
`L0142–L0144`=`L0407–L0409`; `L0172`=`L0437` (B `L0216`);
`L0173–L0175`=`L0438–L0440` (B `L0217`); `L0176`=`L0441`;
`L0179–L0183`=`L0444–L0448` (B `L0219–L0223`); `L0193`=`L0458` (B `L0230`);
`L0221–L0227`=`L0486–L0492`; `L0242`=`L0507`; `L0258–L0259`=`L0523–L0524`
(B `L0256–L0257`); `L0323–L0325`=`L0587–L0589`. A3 §3 confirms the M7 text is
unchanged from B to D1 except "có chấp nhận" → "**có thể** chấp nhận"
(`D2:L0176` → `D1:L0128`), editorial.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* / *Conflicts with
DEC-x* / *No decision yet*; where no DEC applies but an approved constraint
does (`CON-001`, `CON-003`, `CON-004`), the constraint is named in the same
pattern. "V&S" = Vision & Scope v1.3 (approved). V&S §4.1 describes M7 as "A
user or school can ask a school that has implemented a solution group for
help; the school decides whether to share contact details", citing `DEC-004`
("mechanism to be decided"); rows matching it are marked *Consistent with
DEC-004* and the Notes say "V&S §4.1 M7". BR-007 ("Help schools that need
support reach schools that can offer it") is the business requirement of this
area. `DEC-004` consequences: M7 "has several conflicting mechanisms in the
sources (`D1:L0089–L0090`, `D3:L0087–L0090`, `D3:L0135`); to be resolved in
the detailed decisions"; ISS-004 had recommended M7 "Later".

**Mechanism tags** (Notes column, in brackets):
- **[a]** D1 / D2 Part C — a signed-in user asks for the representative's
  email with a reason note; the representative accepts or refuses; escalation
  through the feedback board; operators only forward.
- **[b]** D2 Part A — for a group at "Đã", the school presses a button to offer
  help on that group to schools at "Chưa".
- **[c]** D3 `help_offers` — an approved school offers help; the system
  connects School A (needs) ↔ School B (offers); form, not messaging; admin
  sees connections; loose note "school leaves an email to help".
- **[d]** D1 overview — schools (School account) request support from
  neighbouring schools that implemented a solution.
- **[e]** D4 — resource-sharing marketplace, equipment lending, bulk
  purchasing, emergency partnerships with malls (superseded).
- **[ops]** related staff-mediated connection (operators, Need / Support,
  difficulty follow-up).

Agreed requirements of areas `ACC`…`DASH` are referenced by ID and not
restated — in particular FR-ACC-002 (only signed-in users send help requests),
FR-ACC-011 (no user's personal information shown to other users or to school
representatives), FR-ACC-016 (roles add to general user), FR-ACC-025 (one
representative per school), FR-ACC-026 / FR-ACC-028 (change of representative;
school content stays with the school), FR-ACC-027 (representative sees no
individual users), FR-ACC-030 (suspension for abuse), FR-ACC-032 (test
accounts), FR-SCH-009 / FR-SCH-024 (participating schools; demonstrator real
schools without representative), FR-SCH-021 / FR-SCH-022 (public general email
and phone, never a named person's), FR-SCH-025 / FR-SCH-026 (live-demo data
deleted, labelled sample), FR-SCH-027 (general email only if the school
publishes it), FR-SUB-012 / FR-SUB-013 (group statuses), FR-SUB-015
(not-yet notes and difficulty reports staff-only), FR-SUB-019–FR-SUB-022
(difficulty reports; operators follow up), FR-SUB-033 ("verified" is not
certification), FR-MAP-021 / FR-MAP-025 (school page shows verified groups
only), FR-MAP-027 ("My school"), FR-HBK-012 (operators draft articles from
interviews), FR-HBK-016–FR-HBK-018 (success stories on the school page and
handbook), FR-HBK-026 (questions go to the board or help requests), FR-FBK-002
(two public categories), FR-FBK-008 (community standards), FR-FBK-014 (no
comments), FR-FBK-017 / FR-FBK-018 (operators see and connect Need / Support
users with consent; connections recorded), FR-FBK-020 / FR-FBK-022 (public
status, 7-day target), FR-FBK-026 (no official claim), FR-FBK-027 (private
contact form), FR-FBK-030 (rate limits, flagging), FR-FBK-032 (periodic
surveys postponed), FR-DASH-020 (notification list incl. help-request
outcomes). Overlaps with other candidate files are marked "= ACC-Cnn /
MAP-Cnn / …".

Questions moved to `HELP` by agreed areas (all carried in §4):
- ACC §1.9: "Which email is shown when a school accepts a help request
  (`D1:L0089–L0090`, `D3:L0135`)?" → Q04 (with ACC Q11).
- SCH §2.8: "Which contact is used when a school accepts a help request
  (`D1:L0089`)?" → Q04 (with SCH Q09).
- SUB §3.8: "Help offers from schools with an implemented group (`D2:L0026`,
  `D3:L0087–L0089`)" → Q13, Q15 (with SUB Q25).
- MAP §4.7 (not carried over): "Click the published email of the person in
  charge (`D1:L0089`) — Replaced — `DEC-026`, area `HELP`" → C46, Q04.
- MAP §4.8: "Help-request entry on the school page; who can see it; help
  offers shown on the page (`D1:L0089–L0090`, `D1:L0133`)" → Q13, Q16 (with
  MAP Q14).
- FBK §8.8: "Escalation of unanswered help requests through the board
  (`D1:L0133`)" → Q08 (with FBK Q23).
- DASH §9.8: "The user's help requests and their outcomes" → Q12 (with DASH
  Q22; FR-DASH-020 already lists help-request outcomes as notifications).

---

## 1. Candidates

### 1a. Purpose and context

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C01 | The team's main motive is a bridge between schools that have clean-air solutions and schools that lack reliable information; the platform is also meant as a direct support channel on information and administrative procedures, connecting schools with available financial, staffing and facility resources when needed; schools with solutions gain reputation, schools without find "a source of relationships" and "a close, practical call-for-help gateway" (cổng kêu gọi giúp đỡ). | `D2:L0286` (baseline), `D1:L0013`, `D2:L0077` (B); A1 `D1-015`, `D1-016` | Consistent with DEC-004 | [all] BR-007. = FBK-C06, HBK-C49. "Reputation" of helping schools: Q23. |
| HELP-C02 | Objective 2: share schools' good practices as a map, raising connection and information-sharing between schools on air pollution. | `D2:L0292` (baseline), `D1:L0021` | Consistent with DEC-004 | [all] BR-002 / BR-007. |
| HELP-C03 | The school map is "the heart of the website": "no school has to cope alone"; the map "supports schools in connecting with each other". | `D2:L0331`, `D2:L0383` (baseline), `D1:L0064`, `D1:L0118` | Consistent with DEC-004 | [all] Places M7 on the map / school page (C42, Q16). |
| HELP-C04 | Parents, teachers and schools lack one place to see what other schools have done, understand how a solution was implemented, and report difficulties and **seek support**; the platform should become "where schools find each other", organising information on "resources that can support". | `D2:L0587–L0589` (baseline), `D1:L0323–L0325`, `D1:L0331`, `D1:L0334` | Consistent with DEC-004 | [all] V&S §1.3 vision ("ask for help"). |
| HELP-C05 | The map filter (groups × progress) is useful for schools that want to learn from suitable models, and lets research groups and partners identify support needs. | `D1:L0079` (baseline) | Consistent with DEC-008 | [all] Finding a school to ask (FR-MAP-015, filter by group status). "Identify support needs" from public statuses only — difficulty reports are staff-only (DEC-031). Q14. |
| HELP-C06 | The platform needs a network to connect schools with each other, with experts, with solution providers, with authorities, and with international organisations or other supporters. | `D2:L0486–L0492` (baseline), `D1:L0221–L0227` | No decision yet | [all] Only school ↔ school is M7; the other links are operators' work (DEC-015). Provider content deferred (DEC-064): no school ↔ provider matching (Q28). |
| HELP-C07 | The student team lacks a network wide enough to connect schools city-wide or with government, business, experts or international supporters; this bridging role is UNDP's strength. | `D2:L0523–L0524` (baseline), `D1:L0258–L0259`, `D1:L0263`, `D2:L0256–L0257` (B) | Consistent with DEC-003 | [all] Context; depends on ASM-001, ASM-005. |
| HELP-C08 | Core functions — map, progress updates and the **coordinating role for support** — need institutional trust; without a reputable sponsor, schools and authorities may not take part. | `D2:L0507` (baseline), `D1:L0242` | Consistent with CON-004 | [all] Help requests and offers rely on schools trusting the platform. |
| HELP-C09 | Once a school's implemented solution is shown on the map, interested schools usually contact the school themselves. | `D2:L0444` (baseline), `D1:L0179`, `D2:L0219` (B); A1 `D1-157` | No decision yet | [all] Assumption. = SCH-C66, SUB-C36, MAP-C50. Presumes a reachable contact: the public general email / phone (DEC-026) already allows this without M7 (§3 D06). |

### 1b. Mechanism [a] — contact request by a signed-in user (baseline)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C10 | After signing in, a user who sees on the map a school that has implemented an interesting solution can request the email of the school's representative. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 `D1-120`, W2 | Consistent with DEC-004 | [a] V&S §4.1 M7. = MAP-C57, DASH-C70, HOME-C22. Request target is "a school", for "a solution" (per group? C43, Q03). Sign-in: FR-ACC-002. |
| HELP-C11 | The representative (the school's person in charge of air pollution, holder of the School account) may accept to show their email to a requester who wants support, or refuse. | `D2:L0393`, `D2:L0398` (baseline), `D1:L0128`, `D1:L0133`, `D2:L0176`, `D2:L0181` (B); A1 `D1-114`, `D1-121` | Consistent with DEC-026 | [a] DEC-026 rationale: "sharing a representative's personal email stays the school's decision". Glossary: the representative "answers contact requests"; *help request*: "the school decides". = ACC-C30. What exactly is shared: Q04; refusal handling: Q09. |
| HELP-C12 | The requester must explain the reason in a note when sending the request. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 `D1-122`, §10 "note" | No decision yet | [a] Required ("cần"). Length, structure, language (DEC-074 covers feedback reports only): Q06. |
| HELP-C13 | Only a person signed in with a "Student" account can request display of the person-in-charge's email. | `D2:L0357` (baseline), `D1:L0090`, `D2:L0143` (B); A1 `D1-077` | Consistent with DEC-013 | [a] Under DEC-010 every account is a general user, so "Student only" reduces to "signed in, 16+" (DEC-013 consequences: under-16 pupils have no contact requests). = ACC-C34, MAP-C58. Contradicts [d] C31 (school-level requester): Q02. |
| HELP-C14 | A request can target only a School account's email, never another Student account's email. | `D2:L0357` (baseline), `D1:L0090`, `D2:L0143` (B); A1 `D1-078` | Consistent with DEC-011 | [a] = ACC-C35. FR-ACC-011. Only a school's representative can be asked. |
| HELP-C15 | A general user's personal information (name, email, linked school, etc.) is never displayed, and there is no way to request or look it up in any form. | `D2:L0392` (baseline), `D1:L0127`, `D2:L0175` (B); A1 `D1-112` | Consistent with DEC-011 | [a] Agreed as FR-ACC-011. For M7 it bears on what the representative sees of the requester (§3 D03, Q05). |

### 1c. Mechanism [b] — help-offer button (earliest draft only)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C16 | For items whose status is "Đã" (done), the school account may press a button "đề nghị trợ giúp" to offer help — **for that item only** — to schools whose status on it is "Chưa" (not yet). | `D2:L0026` (A); A2 `D2A-040`, W3 | No decision yet | [b] **Part A only.** = SUB-C34, MAP-C64, ACC-C28. Not stated: broadcast or targeted, how contact happens, staff mediation, whether the item must be verified (A2 W3). Q13–Q15. |
| HELP-C17 | "Đề nghị trợ giúp" can mean "offer help" or "request help"; the context (a "Đã" school toward "Chưa" schools) suggests offering. | `D2:L0026` (A); A2 §8 #16, §10 | No decision yet | [b] Glossary v1.3 *help offer* reads it as an offer (cites `D2:L0026`). |
| HELP-C18 | When an item is "Đã", besides waiting for the management board's approval before publication, the school fills in lessons learned; every school update goes to the board's pending queue and is published after confirmation (phone call, field survey…). | `D2:L0022`, `D2:L0026` (A); A2 `D2A-038`, W1 | Consistent with DEC-030 | [b] Every declaration is reviewed (FR-SUB-027). Whether a help offer may exist only once the group is *implemented (verified)*: Q13 (§3 D04 by analogy). |
| HELP-C19 | Items not updated by the school stay at the default "Chưa". | `D2:L0024` (A); A2 §8 #14 | Superseded by DEC-030 | [b] Default replaced by *not reported* (FR-SUB-013). The offer's targets ("schools at Chưa") now split into *not yet implemented* (verified, public) and *not reported*: Q15. |
| HELP-C20 | When an item is "Chưa", the school may report difficulties in six categories to the management board, after which the research team contacts the school to help; the report can be a simple button with an optional description. | `D2:L0025` (A); A2 `D2A-033` | Consistent with DEC-031 | [b] [ops] The *need* side of [b]: kept as staff-only difficulty reports followed up by operators (FR-SUB-019–FR-SUB-021). |
| HELP-C21 | For "Đã" items, schools **need** to enter lessons learned to inspire and spread information to other schools. | `D2:L0026` (A); A2 `D2A-039` | Superseded by DEC-027 | [b] Optional note (FR-SUB-005; SUB §3.7). Listed because it is the content a helper school would share. |

### 1d. Mechanism [c] — `help_offers` (data requirements)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C22 | `help_offers`: a school that has met a criterion (status *approved*) can offer help to other schools. | `D3:L0087` [Y], `D3:L0088`; A4 `D3-077` | No decision yet | [c] Priority 3. = SUB-C35, MAP-C65. "Approved" per criterion or for all six (A4 §8): Q13. Glossary *help offer*: mechanism to be specified. |
| HELP-C23 | Connection system: School A (needs support) ↔ School B (provides support), so they can share resources with each other, build mutual trust and help each other. | `D3:L0089` [Y]; A4 `D3-078`, `D3-079`, workflow 4 | No decision yet | [c] Who makes the match — the system, staff or the schools — is not stated (A4 §6). DEC-015 gives operators "matching needs and offers" (C52). How School A's need is expressed: Q14. "Share resources" vs marketplace Won't (C36): Q28. |
| HELP-C24 | Help is given through a form, not necessarily messaging, to limit spam. | `D3:L0090` [Y, note]; A4 `D3-080` | No decision yet | [c] = FBK-C64. Compatible with [a]'s structured request with a note; argues against an in-platform chat (cf. no comments, FR-FBK-014). Q04, Q18. |
| HELP-C25 | Periodically collect opinions from users and schools, possibly split by district rather than all at once. | `D3:L0091` [Y, note]; A4 `D3-081`, `D3-082` | Conflicts with CON-003 | [c] "By district" conflicts with CON-003 (wards / communes). Periodic surveys are postponed by agreed FR-FBK-032 (Won't). Placed inside `help_offers`, it may mean follow-up of connections (inference): Q24. |
| HELP-C26 | Admin can see the connections ("giữa các kết nối", read as "between schools"). | `D3:L0092` [Y, note]; A4 `D3-083` | No decision yet | [c] = ACC-C49. Which staff role (operator per DEC-015?), what is recorded, analogy with "connections are recorded" (DEC-072): Q17. |
| HELP-C27 | Loose note "help offer bor: trường để lại email để giúp đỡ" — a school leaves an email in order to help. | `D3:L0135` [loose note]; A4 `D3-118`, §8 ("bor" = box / board / "for"?) | No decision yet | [c] = ACC-C38. Possibly a public "help offer box" on the school page. Which email (school general email, already public by DEC-026, or the representative's): Q04, Q13. A4 §8 #6: may or may not be the same mechanism as the form (C24). |
| HELP-C28 | `difficulty_reports`: a school that does not meet a criterion reports difficulties (six types); the management board contacts it to help. | `D3:L0083–L0086`; A4 | Consistent with DEC-031 | [c] [ops] The *need* side of [c] (School A); staff-only. Whether operators may use it to match a helper school without the school's consent: Q14. |
| HELP-C29 | The school situation includes "difficulties and support needs" (Khó khăn và nhu cầu hỗ trợ). | `D3:L0063`; A4 | Consistent with DEC-024 | [c] Staff-only (FR-SCH-019); usable by operators, never public (§3 D09). |
| HELP-C30 | Difficulty reports and help offers belong to Group 3, "additional features", Priority 3. | `D3:L0081–L0082`; A4 §1 | No decision yet | [c] DEC-004 puts M7 in the first release; MoSCoW inside the release is set in the register: Q01. |

### 1e. Mechanism [d] — schools request support from neighbouring schools

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C31 | On the map, schools with a School account can update their own information, **or request support from neighbouring (lân cận) schools that have successfully implemented any solution**. | `D2:L0298` (baseline), `D1:L0031` (only "đã được ban quản lý phê duyệt" is yellow), `D2:L0089` (B); A1 §3.3, §8 #5, #28; A3 §8 #14 | No decision yet | [d] Overview only — never detailed. Contradicts [a] "Student only" (C13) and the two-function School account (D1:L0142, C33 notes). = ACC-C27, MAP-C38. V&S §4.1 M7 says "a user **or school**". "Neighbouring" implies proximity: Q03, Q14. |
| HELP-C32 | If the user is a school representative, signing in helps them update information and **receive more suitable support**. | `D2:L0303` (baseline), `D1:L0036`, `D2:L0094` (B); A1 `D1-043` | No decision yet | [d] The representative as a *receiver* of support (school-level need). Via M7, difficulty follow-up (DEC-031) or both: Q02. |
| HELP-C33 | The person in charge should mainly use the Student account to interact as a user, and the School account only to update official information; the School account has only two functions (update progress; track approval). | `D2:L0395`, `D2:L0407–L0409` (baseline), `D1:L0130`, `D1:L0142–L0144`, `D2:L0178` (B); A1 §8 #5 | Superseded by DEC-010 | [d] One account with roles (FR-ACC-012, FR-ACC-016): a representative can send help requests as a general user. Whether a request then speaks *for their school*: Q02. = DASH-C14. |
| HELP-C34 | A school can raise a difficulty in two ways: a feedback report on the board (as a visitor or through its "Student" account — active, deliberate) or a difficulty report inside the School account (passive, larger volume); they are different mechanisms and must be combined by researchers and operators. | `D2:L0438–L0441` (baseline), `D1:L0173–L0176`, `D2:L0217` (B) | Consistent with DEC-068 | [d] [ops] FBK category 2 "difficulties in implementing a solution" (FR-FBK-002). A help request would be a third channel: Q22. |

### 1f. Mechanism [e] — cross-sector resource sharing (superseded vision)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C35 | The platform connects facility managers of schools, malls and public spaces to share best practices, strategies **and resources**; problems include duplicated efforts, missed adaptation, lack of coordinated response in severe episodes and inability to leverage collective purchasing power. | `D4:L0003`, `D4:L0011–L0015`; A5 §2 | Superseded by DEC-001 | [e] Cross-sector scope `Deferred`. Coordinated school-to-school help survives only as BR-007. |
| HELP-C36 | Resource Sharing Marketplace: bulk purchasing across facility types, equipment lending and sharing programmes, vendor reviews. | `D4:L0031–L0034`; A5 `D4-040`, `D4-041`, #14 | Superseded by DEC-004 | [e] M8 marketplace `Won't (this release)`. A5 #14: public-procurement rules, liability for lent equipment, vendor-review conflicts unaddressed. Informal lending agreed between two schools after a connection: Q28. |
| HELP-C37 | Schools benefit from emergency partnerships with nearby malls during severe pollution events (prototype: backup clean-air space for a neighbouring school's sensitive pupils). | `D4:L0043`; A5 `D4-050`, #15, §9 | Superseded by DEC-001 | [e] Prototype is UI reference only. Safety and liability unaddressed (A5 #15). |
| HELP-C38 | Benefits: reputation from community partnerships, savings through shared resources and knowledge, reduced implementation costs, collaborative problem-solving. | `D4:L0047–L0048`, `D4:L0054`, `D4:L0056` | Superseded by DEC-001 | [e] Cross-sector framing. |
| HELP-C39 | Collaborative community: discussion forums by facility type and challenge, cross-sector working groups, expert Q&A and webinars. | `D4:L0027–L0030`; A5 | Superseded by DEC-004 | [e] Forums `Won't` (FBK §8.7). |
| HELP-C40 | Success metrics: quantity and quality of cross-sector knowledge exchanges; cost savings from collaborative purchasing and resource sharing; number of successful strategy adaptations. | `D4:L0077`, `D4:L0079–L0080`; A5 #16 | Superseded by DEC-001 | [e] A school-to-school count (requests, connections) could be a pilot metric (V&S §2.2 lists none for M7): Q27. |
| HELP-C41 | "Secure data sharing protocols between different facility types". | `D4:L0061`; A5 #13 | Superseded by DEC-001 | [e] What is shared, by whom, under what privacy terms is unstated (A5 #13). |

### 1g. Entry points

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C42 | If a school has done well on a solution group, the user can click to read its story, see its practical experience and learn the approach; then (if signed in) request support from that school. | `D2:L0352–L0356` (baseline), `D1:L0085–L0089`, `D2:L0138–L0142` (B) | Consistent with DEC-061 | [a] Stories are on the school page (FR-HBK-018); approved notes / attachments per group (FR-MAP-021). The request entry sits next to them: per group row or per school, shown to visitors or not — Q16. |
| HELP-C43 | Both the offer and the request are scoped to one solution: the offer is "for that item only" (Part A); the request follows seeing "a school that implemented an interesting solution" (Part C). | `D2:L0026` (A), `D2:L0398` (baseline), `D1:L0133` | No decision yet | [a] [b] Suggests a request or offer is tied to a *solution group* of a school, not to the school as a whole. Glossary *help request*: "to a school that has implemented a solution group". Q03. |

### 1h. What is shared

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C44 | Each school is normally issued a School account and a Student account on the email the person in charge registered; teachers, staff, parents and pupils self-register Student accounts. | `D2:L0394` (baseline), `D1:L0129`, `D2:L0177` (B) | Superseded by DEC-010 | [a] One personal account; the representative is invited by email (DEC-016). "The representative's email" would be their account email — possibly a personal address: Q04. |
| HELP-C45 | Minimum school information includes an email (no "optional" marker). | `D3:L0036`; A4 `D3-036` | Consistent with DEC-026 | [c] DEC-026: the school's general email is public on its page when available (FR-SCH-001: optional; FR-SCH-027: only if the school publishes it). Candidate for "what is shared" (Q04) — but it is already public. |
| HELP-C46 | A signed-in user can request support from a school by clicking the **published** email of its person in charge of air pollution. | `D2:L0356` (baseline), `D1:L0089`, `D2:L0142` (B); A1 `D1-075`, §8 #6 | Superseded by DEC-026 | [a] Register MAP §4.7: "Replaced — DEC-026, area HELP". The public page shows only the school's own contacts, never a named person's (FR-SCH-022). A1 §8 #6: "published" contradicts the consent gate (C11, C13); L0089 also says "a user using an account" (any account). = MAP-C59, ACC-C36, SCH-C65. |
| HELP-C47 | Fact-check: a named person's email is personal data; the proposed opt-in "reveal on request" flow is consistent with consent-based processing — use role mailboxes, log consent, allow withdrawal, rate-limit requests. | Claims `D1:L0089`, `D1:L0128`, `D1:L0133`; A6 Item 8, table row 8c, §4 P0 #5 | Consistent with CON-001 | [a] External constraint. Role mailbox vs personal address: Q04; consent record and withdrawal: Q20; rate limits: Q18. |

### 1i. Escalation

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C48 | If, after some time, the requester has had no contact and still considers the reason legitimate, they may contact the operations board for help in reaching the school, **by sending feedback on the feedback board**. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 `D1-123`, W2 | No decision yet | [a] = FBK-C62. An escalation is neither public category of DEC-068 (pollution cause; implementation difficulty) unless read as category 2; the private contact form (FR-FBK-027) is the other channel. Q08. |
| HELP-C49 | After verification, operators can only commit to help forward the request; they cannot intervene in whether the other school agrees to help, though helping is always encouraged. | `D2:L0398` (baseline), `D1:L0133`, `D2:L0181` (B); A1 `D1-124` | Consistent with DEC-015 | [a] [ops] Operator: "contact with … schools" (DEC-015); no power over schools (CON-004, FR-FBK-026). What operators verify (the reason? the requester?) and how they forward: Q08. = ACC-C44 (part). |
| HELP-C50 | The waiting time before escalation ("sau một thời gian") is not defined. | `D1:L0133`; A1 `D1-228`, §8 #16 | No decision yet | [a] Q07. |
| HELP-C51 | Accepted feedback reports are shown publicly on the board; replies sent privately must also be summarised publicly for other users. | `D2:L0369`, `D2:L0389` (baseline), `D1:L0103`, `D1:L0124`; A1 §8 #18 | Consistent with DEC-073 | [a] Public status and progress summary agreed (FR-FBK-020). Consequence: an escalation sent through the board would make a private contact request public, naming the school that did not answer (A1 §8 #18; ranking / reputation risk, V&S risk 6). Q08. |

### 1j. Operators' role

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C52 | The operations team handles policy, solutions and connections: it knows the schools' difficulties and strengths and **connects places in need with matching resources** to complete short- or long-term solutions; it also receives, classifies, verifies and forwards feedback. | `D2:L0458` (baseline), `D1:L0193`, `D2:L0230` (B); A1 §7 | Consistent with DEC-015 | [ops] [c] DEC-015 operator: "matching needs and offers". = SUB-C57. Whether M7 matching is operator-run (vs system / self-service): Q14. |
| HELP-C53 | On the board, a user who needs similar help chooses *Need*: operators aggregate similar needs and suggest connections or solutions; a user able to help chooses *Support*: operators consult them and, after verification, connect them with those in need. | `D2:L0380` (baseline), `D1:L0115`, `D2:L0163` (B); A1 `D1-099`, `D1-100` | Consistent with DEC-072 | [ops] Agreed FR-FBK-017 / FR-FBK-018 (contact details exchanged only when both agree; connections recorded). Same connection record as M7? Q22. = FBK-C38. |
| HELP-C54 | On receiving feedback, operators contact the relevant agencies **or schools that have successfully solved a similar problem** to seek support, and connect the needed resources to reply quickly. | `D2:L0367`, `D2:L0384` (baseline), `D1:L0101`, `D1:L0119`, `D2:L0167` (B); A1 `D1-091`, `D1-104` | Consistent with DEC-015 | [ops] Staff-mediated school-to-school help, outside the request flow. Whether operators may contact a helper school on a requester's behalf without a help request: Q14. |
| HELP-C55 | Difficulty information lets the website management and the research team proactively contact the school to support it, not to inspect or criticise. | `D2:L0437` (baseline), `D1:L0172`, `D2:L0216` (B); A1 `D1-148` | Consistent with DEC-031 | [ops] Agreed FR-SUB-021 (operators follow up). |
| HELP-C56 | Researchers and operators must combine feedback-board data and difficulty reports to find suitable support for each school, or long-term solutions for many schools. | `D2:L0441` (baseline), `D1:L0176` | Consistent with DEC-031 | [ops] Staff-only use of difficulty data. |
| HELP-C57 | Operators may consult an implemented school and invite it to an interview on lessons learned, success factors and advice for other schools, compiled into the handbook. | `D2:L0444–L0448` (baseline), `D1:L0179–L0183`, `D2:L0219–L0223` (B) | Consistent with DEC-060 | [ops] FR-HBK-012. Reduces repeated individual requests (C58). = MAP-C50. |
| HELP-C58 | Sharing on the map is in practice "mandatory" for schools, but not every school can write a full analysis, and a school that did very well should not receive many similar emails — hence the handbook. | `D2:L0358` (baseline), `D1:L0091`, `D2:L0144` (B); A1 `D1-079`, §8 #12 | Consistent with DEC-061 | [ops] [a] Success stories on the school page and in the handbook (FR-HBK-018) as the first answer before a request; request volume limits: Q18. = SUB-C83. "Mandatory" vs optional fields (A1 §8 #12). |
| HELP-C59 | Many functions need people to verify, respond, edit and **connect**; staffing aims to make the site "capable of creating substantive connections". | `D2:L0463`, `D2:L0467` (baseline), `D1:L0198`, `D1:L0202` | No decision yet | [ops] Depends on ASM-005 (operators available in a pilot). |

### 1k. Tracking and notifications

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C60 | The website has an automatic notification system per account (D1 adds, unshaded: "by email or messages, .."); the earliest draft already has login with notifications per account. | `D2:L0296` (baseline), `D1:L0025`, `D2:L0001` (A); A1 `D1-025`, §8 #21; A3 R7 | Consistent with DEC-082 | [a] [c] DEC-082 lists "help-request outcomes" for the requester; no source names any help trigger (A1 §8 #21: no notification to the school on a request, none to the requester on a decision). Channels → `NOTIF` (A6 Item 7). Q11. |

No source describes tracking states, a list of requests, timestamps of
decisions or any expiry for help requests or offers (search confirmed, §5);
see Q10, Q12.

### 1l. Demonstrator

No source statement concerns M7 in the demonstrator; the sources predate
DEC-002 / DEC-025. The demonstrator rules are decision-implied (§3 D11, D12;
Q25).

### 1m. Personal data and spam

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HELP-C61 | If the website is developed further, the team may consider encrypting / obfuscating the email against spam. | `D2:L0356` (baseline), `D1:L0089`, `D2:L0142` (B); A1 `D1-076`, §9 | No decision yet | [a] "Future". Applies to whichever email is revealed or shown (DEC-026 general email is already public) → `NFR`. Q18. |
| HELP-C62 | Because the website handles sign-in, account data and the **coordination of sensitive information**, the technical team needs security awareness; data safety, backup and risk handling are a cost item. | `D1:L0189`, `D1:L0205`, `D1:L0255` (baseline, = Part C) | Consistent with CON-001 | [a] [c] Revealed emails, reason notes and connection records are personal data (C47). → `NFR`. |

Other spam / privacy statements are in place: C14, C15 (no request for a
user's data), C24 (form, not messaging, against spam), C47 (consent, role
mailboxes, rate limits).

### 1n. Superseded statements and existing code

Superseded rows are kept in their sections: C19 (default "Chưa", DEC-030), C21
(lessons learned required, DEC-027), C33 (School account used only for
updates, DEC-010), C44 (School + Student accounts on the same email, DEC-010),
C46 (published email of the person in charge, DEC-026), C35–C41 (D4, DEC-001 /
DEC-004). Divergences of the existing `help` module are in §5 (context only,
not a source).

---

## 2. Mechanism comparison

| Aspect | [a] Contact request (D1 / D2 Part C) | [b] Help-offer button (D2 Part A) | [c] `help_offers` (D3) | [d] School asks neighbours (D1 overview) |
|---|---|---|---|---|
| **Standing** | Baseline, detailed; unchanged B → C → D1 | Earliest brainstorm only; dropped from B and C | Data baseline, Priority 3, yellow (= important) except L0088; plus a loose note | Baseline overview sentence, never detailed |
| **Who initiates** | A signed-in general user ("Student" account) — needer | The helper school (School account), on a group it has done | The helper school ("approved" on a criterion); the system then connects | The needing school (School account) |
| **Who responds** | The school's representative (person in charge): accept / refuse | Not stated — schools at "Chưa" on that group | Not stated — School A (needs) is linked to School B (offers) | Neighbouring school that implemented a solution |
| **Scope** | A school with an "interesting implemented solution" (group implied) | That group only | Per criterion ("đáp ứng tiêu chí"; per group or all six unclear) | "Any solution" of a neighbouring school |
| **What is exchanged** | The representative's email is shown to the requester (L0128); L0089 says click a "published" email | Not stated | Help "by form, not necessarily messaging"; "school leaves an email to help" (L0135); "share resources, trust, help" | Not stated |
| **Consent** | Representative's consent per request; requester's own data never shown (L0127) | Implicit (school chooses to offer) | Implicit for B; A's consent not stated | Not stated |
| **Staff role** | None in the normal flow; operators only forward after escalation via the board, cannot force (L0133) | Board approves the "Đã" item first (L0026) | "System" connects; admin views connections (L0092); periodic feedback (L0091) | Not stated |
| **Prerequisites** | Signed in; target is a School account, never a user | Group status "Đã", awaiting / after approval | Criterion *approved* | School account; "lân cận" (proximity) |
| **Anti-spam** | Future email obfuscation (L0089); handbook to avoid repeated emails (L0091) | — | Form instead of messaging (L0090) | — |
| **Follow-up** | Escalation after "some time" via the feedback board | — | Periodic opinions from users and schools | — |
| **Fit with decisions** | DEC-013 / DEC-010 (any signed-in 16+), DEC-011, DEC-026 (no published personal email; sharing is the school's decision), DEC-082 (outcome notified) | DEC-030 (targets split into *not yet implemented* / *not reported*) | DEC-015 (operators match needs and offers), DEC-024 / DEC-031 (needs data staff-only) | DEC-010 (a representative is also a general user); V&S M7 "a user or school" |
| **Sources** | `D1:L0089–L0091`, `D1:L0127–L0128`, `D1:L0133`; `D2:L0356–L0358`, `D2:L0392–L0393`, `D2:L0398`; B `D2:L0142–L0144`, `L0175–L0176`, `L0181` | `D2:L0026` (with `L0022`, `L0024`, `L0025`) | `D3:L0087–L0092`, `D3:L0135` (with `L0083–L0086`, `L0063`, `L0036`) | `D1:L0031`, `D2:L0298`, `D2:L0089` (B); related `D1:L0036` |

[e] (D4) is not compared: superseded by DEC-001 / DEC-004. The [ops]
staff-mediated connection (C52–C56; DEC-015, DEC-031, DEC-072) is a fifth
path already agreed for the feedback board and difficulty reports.

---

## 3. Requirements implied by decisions but absent from the sources

| Cand | Statement | Versus decisions | Notes |
|---|---|---|---|
| HELP-D01 | Any signed-in person can send a help request as a general user, whatever other roles they hold (school representative, staff). | Implied by DEC-010 (not in sources) | FR-ACC-016. The "Student only" rule (C13) collapses. Whether a representative's request is presented as coming from their school: Q02. |
| HELP-D02 | A help request is addressed to the school's single current representative; a school without a representative (not participating, or a real school in the demonstrator) cannot receive help requests. | Implied by DEC-017 (not in sources) | With DEC-023, DEC-025; FR-ACC-025, FR-SCH-009, FR-SCH-024. Entry hidden or disabled for such schools: Q16. |
| HELP-D03 | The representative does not see the requester's display name, email or linked school through the request; only what the requester writes in the note, unless the requester chooses to share contact details. | Implied by DEC-011 (not in sources) | FR-ACC-011, FR-ACC-027. **Inference**: the sources only protect "Student" data from lookup (C15). How the representative can then reply: Q04, Q05. |
| HELP-D04 | Help requests and help offers can concern only solution groups whose status is *implemented (verified)*. | Implied by DEC-030 (not in sources) | Only verified information is public (FR-MAP-025); glossary *help request* / *help offer*: a group the school "has implemented". **Inference**: Part A ("Đã", awaiting approval) and D3 ("approved") differ. Q03, Q13. |
| HELP-D05 | A named person's email is shared only with that person's explicit consent, given for the request (not by default), recorded with its date, and withdrawable. | Implied by DEC-026 (not in sources) | With DEC-011, CON-001; A6 8c ("log consent, allow withdrawal"). Q20. |
| HELP-D06 | The school's general email and phone remain shown on the public school page independently of M7, so anyone can contact the school's own address without a help request. | Implied by DEC-026 (not in sources) | FR-SCH-021. **Inference** on the consequence: M7 adds value only for reaching the representative directly or through a staff relay — this shapes Q04. |
| HELP-D07 | The requester is notified in the dashboard notification list when the representative accepts or refuses (and, by analogy, when operators act on an escalation). | Implied by DEC-082 (not in sources) | FR-DASH-020. Channel and email copy → `NOTIF`. Representative's notification of a new request is not in DEC-082: Q11. |
| HELP-D08 | Escalated help requests and any staff matching of needs and offers are handled by operators. | Implied by DEC-015 (not in sources) | Operator: "contact with … schools, matching needs and offers". Permissions → roles and permissions matrix. |
| HELP-D09 | Help offers, matching and notifications must not reveal staff-only data: difficulty reports, the school situation (incl. "difficulties and support needs") and notes of *not yet implemented* groups. A school's need may appear publicly only through its public group status or its own feedback report. | Implied by DEC-031 (not in sources) | With DEC-024, FR-SUB-015, FR-SCH-019. Q14, Q15. |
| HELP-D10 | No public list of help offers or of schools needing help is sorted or ranked by completion score. | Implied by DEC-039 (not in sources) | **By analogy** with lists of schools (FR-MAP-012); V&S risk 6. Q23. |
| HELP-D11 | In the demonstrator, help requests, offers and connections exist only during a live demonstration (test general user → test representative on a real school), are labelled sample while they exist, and are deleted afterwards. | Implied by DEC-025 (not in sources) | FR-SCH-025, FR-SCH-026; analogy DEC-065 (success stories). SC-1 needs M7 shown end to end. Q25. |
| HELP-D12 | No sample help request, offer or connection is attached to a real school outside a live demonstration. | Implied by DEC-025 (not in sources) | FR-SCH-023. The existing seed of help exchanges between real schools (§5 #6) does not comply. |
| HELP-D13 | Requests, notes and connection records are personal data: they are kept only as long as needed and erased or anonymised when the requester deletes their account. | Implied by DEC-021 (not in sources) | **By analogy** with feedback reports (profile erased, content anonymised). Retention periods → `NFR`. Q20. |
| HELP-D14 | After a change of representative, help requests and offers stay with the school; the former representative's email is no longer shared and pending requests are answered by the new representative. | Implied by DEC-017 (not in sources) | FR-ACC-026, FR-ACC-028. **Inference**. Q21. |
| HELP-D15 | The representative answers help requests and manages the school's help offers from "My school". | Implied by DEC-040 (not in sources) | **Inference**: DEC-040 groups the representative's tasks but does not list M7. Q12. |
| HELP-D16 | An administrator can suspend an account that abuses help requests or offers (e.g. spam, harassment, advertising). | Implied by DEC-021 (not in sources) | FR-ACC-030 ("e.g. abuse"). Per-user limits and reporting abuse: Q18, Q19. |
| HELP-D17 | Help offers and accepted requests are never presented as official endorsement or certification of a school's solution, and operators' forwarding of a request is not presented as an order to the school. | Implied by DEC-003 (not in sources) | CON-004, FR-SUB-033, FR-FBK-026. |
| HELP-D18 | If an escalation is published on the feedback board, it follows moderation (no personal data, no naming of individuals) and the public status / progress summary rules: it may name the school, never its representative. | Implied by DEC-069 (not in sources) | With DEC-073; applies only if the public board is chosen (Q08). |
| HELP-D19 | People under 16 cannot send help requests. | Implied by DEC-013 (not in sources) | Explicit in DEC-013 consequences ("no … contact requests (M7)"); already covered by FR-ACC-002 + FR-ACC-004 — listed for completeness, not to be repeated. |

---

## 4. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Which mechanism(s) for the first release?** [a] relayed contact request only; [a] + help offers ([b]/[c]) shown on school pages; [c] system or operator matching of needs and offers; [d] school-to-school requests; or staff-mediated connection only ([ops], as FBK Need / Support)? MoSCoW for M7 (ISS-004 recommended "Later"; DEC-004 includes it; D3 marks it Priority 3). | DEC-004; ISS-004; V&S risk 2; C10, C16, C22, C30, C31, C52 |
| Q02 | **Who may request help?** Any signed-in general user (parent, teacher, pupil 16+) [a]; only a school representative on behalf of their school [d]; or both — and is a representative's request labelled as coming from their school? Can staff send requests? Glossary says "from a general user", V&S M7 "a user or school". | `D1:L0031`, `D1:L0036`, `D1:L0090`; A1 §8 #5; A3 §8 #14; DEC-010; FR-ACC-016; C13, C31–C33, D01 |
| Q03 | **What a request targets.** A school as a whole, or one solution group of a school? Only *implemented (verified)* groups? Should the platform suggest "neighbouring" schools (`lân cận`: same ward/commune, distance, same level or ownership type)? | `D1:L0031`, `D1:L0133`, `D2:L0026`; DEC-030; FR-MAP-011; C31, C43, D04 |
| Q04 | **What is shared on acceptance** (moved from ACC §1.9, SCH §2.8; MAP §4.7). The representative's account email (the invitation address, DEC-016, possibly personal)? The school's general email (already public under DEC-026 — so pointless as a "reveal")? A role mailbox entered by the representative (A6 "prefer role mailboxes")? A choice made by the representative at each acceptance? Or no email at all: the platform relays the request by email to the representative, who replies directly — or an in-platform message (D3: "not necessarily messaging")? Phone? | `D1:L0089–L0090`, `D1:L0128`, `D1:L0129`, `D3:L0036`, `D3:L0090`, `D3:L0135`; A6 8c; DEC-016, DEC-026; FR-SCH-021/022; ACC Q11; SCH Q09; C11, C27, C44–C47, D05, D06 |
| Q05 | **Requester identity.** Does the representative see anything about the requester (display name, linked school, the fact they are a representative of school X)? Does the requester's email go to the representative on acceptance (two-way exchange with both consents, as DEC-072), or does the requester simply write to the revealed address? | `D1:L0127`; DEC-011, DEC-072; FR-ACC-011, FR-ACC-027; C15, D03 |
| Q06 | **Reason note.** Required (`D1:L0133`: "cần")? Minimum / maximum length? Structured fields (which group, kind of help: advice, documents, visit, materials)? May it be written in Vietnamese (DEC-074 covers feedback reports only)? Reminder not to include personal data (FR-SUB-023 analogy)? | `D1:L0133`; DEC-012, DEC-074; C12 |
| Q07 | **Response deadline.** How long before a request expires or may be escalated ("sau một thời gian")? Reminders to the representative? Target time for operators after an escalation (7 days as DEC-073?)? | `D1:L0133`; A1 `D1-228`, §8 #16; DEC-073; C50 |
| Q08 | **Escalation channel** (moved from FBK §8.8). Through the public feedback board (which category? public once accepted — A1 §8 #18), the private contact form (FR-FBK-027), or an "ask the operators" action on the request itself (private, operator-only)? What do operators "verify" (the reason's legitimacy, the requester)? How do they "forward" (email, phone, in-platform)? Is the requester told the outcome? | `D1:L0133`, `D1:L0103`, `D1:L0124`; A1 §8 #18; DEC-068, DEC-069, DEC-073; FBK Q23; C48–C51, D18 |
| Q09 | **Refusal.** Must the representative give a reason? Is the requester notified of a refusal (A1 W2: not specified)? Can the requester ask again (cooldown), or escalate after a refusal (the source escalates only on "no contact")? | `D1:L0128`, `D1:L0133`; A1 W2; DEC-082; C11 |
| Q10 | **Tracking states.** E.g. *pending*, *accepted*, *refused*, *expired*, *escalated*, *forwarded*, *withdrawn*, *closed*? Can the requester withdraw? Are decision dates recorded? (No source states any.) | A1 W2; A4 §8 gaps ("help-offer lifecycle"); C60 |
| Q11 | **Notifications.** Representative notified of a new request (in-app — DEC-082 lists only review outcomes for representatives — and / or email)? Requester notified of acceptance, refusal, expiry? Operators notified of escalations? Schools notified of a new help offer on a group they have not implemented? → `NOTIF`. | `D1:L0025`, `D2:L0001` (A); A1 §8 #21; DEC-082; FR-DASH-020; C60, D07 |
| Q12 | **Lists** (moved from DASH §9.8). A "My help requests" list with outcomes on the requester's dashboard? An inbox of received requests and the school's offers in "My school" (DEC-040)? History kept for how long? | DEC-040, DEC-082; FR-DASH-020, FR-MAP-027; DASH Q22; D15 |
| Q13 | **Help offers** (moved from SUB §3.8, MAP §4.8). Who creates them (the representative), per group, only once the group is *implemented (verified)* — or as part of the submission (Part A button)? Content: free text of what the school can offer, a contact choice ("leaves an email", L0135)? Shown publicly on the school page (e.g. "This school offers help on group X"), only to signed-in users, only to representatives of schools that have not implemented the group, or only to operators for matching? Reviewed by a moderator before publication? Withdrawn / expire? | `D2:L0026`, `D3:L0087–L0090`, `D3:L0135`; DEC-029, DEC-030; SUB Q25; MAP Q14; C16–C18, C22–C27, D04 |
| Q14 | **Matching.** Does the system suggest pairs (School A with a need on group X ↔ School B offering on X; by proximity "lân cận", level, ownership type), do operators match manually (DEC-015), or do schools find each other on the map? How is School A's need expressed — its public *not yet implemented* status, an explicit help request, a difficulty report (staff-only)? May operators use difficulty reports or the school situation to approach a helper school without School A's consent? Consent of both before details are exchanged (as DEC-072)? | `D1:L0031`, `D1:L0079`, `D1:L0115`, `D1:L0119`, `D1:L0193`, `D3:L0063`, `D3:L0083–L0089`; DEC-015, DEC-024, DEC-031, DEC-072; C05, C23, C28, C29, C52–C54, D09 |
| Q15 | **Targets of an offer.** Under DEC-030, "schools at Chưa" means *not yet implemented* (verified) only, or also *not reported*? Are targets pushed a notification (spam risk) or does the offer simply appear on the helper's page? | `D2:L0024`, `D2:L0026`; A2 §8 #14; DEC-030; C16, C19 |
| Q16 | **Help-request entry on the school page** (moved from MAP §4.8, MAP Q14). Shown to visitors with a "sign in to ask for help" prompt, or hidden? A button per *implemented (verified)* group row, or one per school? Hidden for schools without a representative (D02)? Shown next to success stories so users read them first (C58)? | `D1:L0085–L0091`, `D1:L0133`; DEC-013, DEC-023, DEC-025, DEC-026, DEC-061; FR-ACC-002, FR-MAP-021; C42, C43, D02 |
| Q17 | **What operators (and administrators) see.** All requests with notes and outcomes, or only escalated ones? All offers and connections (D3 "admin can see the connections")? Is a connection recorded when a request is accepted? Aggregate counts for reports (→ `ADM`)? | `D3:L0092`; DEC-015, DEC-072; FR-FBK-018; C26 |
| Q18 | **Spam and abuse limits.** Maximum pending requests per user and per school per day; one request per user per school / group at a time; ability for a representative to block or report a requester; obfuscation of the revealed or public email (image, relay address) → `NFR`. | `D1:L0089`, `D1:L0091`, `D3:L0090`; A6 8c ("rate-limit requests"); FR-FBK-030; C24, C47, C58, C61, D16 |
| Q19 | **Content rules.** Do notes and offers follow the community standards (no personal data, no insults, no advertising — e.g. a private school promoting itself, or a supplier posing as a helper)? Are offers moderated before publication (DEC-069 analogy)? | DEC-064, DEC-069; FR-FBK-008; C24 |
| Q20 | **Consent and retention.** Is the representative's consent recorded per request? Can they withdraw it (the requester already has the email)? How long are requests, notes and revealed-email logs kept (DEC-067 analogy: deleted when closed)? → `NFR`. | A6 Item 8, 8c; CON-001; DEC-021, DEC-067; C47, D05, D13 |
| Q21 | **Representative change or absence.** What happens to pending requests when the role is removed (FR-ACC-026)? With one representative per school (DEC-017), who answers when they are away? Can the representative delegate or forward to a colleague or use the school's general mailbox instead of their own? | DEC-017; FR-ACC-025/026/028; C11, D14 |
| Q22 | **Relation with the feedback board's Need / Support connections** (DEC-072). One "connection" concept and record for both, or separate? Does a help request from a school with a public difficulty report link to it? | `D1:L0115`, `D1:L0173–L0176`; DEC-072; FR-FBK-018; FBK Q15; C34, C53 |
| Q23 | **Reputation and ranking.** Is a public "offers help" badge or a count of help given shown (`D1:L0013`: helping schools "gain reputation")? Any public list of schools needing help (ranking risk, V&S risk 6)? | `D1:L0013`; DEC-033, DEC-039; C01, D10 |
| Q24 | **Follow-up of connections** (`D3:L0091`). After an accepted request or a match, ask both parties whether help happened (a short "was this useful?") — or postponed with periodic surveys (FR-FBK-032)? | `D3:L0091`; FR-FBK-032; CON-003; C25 |
| Q25 | **Demonstrator flow.** Live demonstration only (test general user asks a test representative on a real school; test operator handles an escalation), then everything deleted (D11)? Or a fictitious, clearly labelled "sample school" for M7 only — which DEC-025 does not provide for? How is the existing seed of help exchanges between real schools handled (§5)? | DEC-002, DEC-025, DEC-065; FR-SCH-025/026, FR-ACC-032; SC-1, SC-2; D11, D12 |
| Q26 | **Glossary wording.** Glossary *help request* ("asking for help or for contact details") and *help offer* are "mechanism to be specified"; V&S uses "contact requests" for general users and representatives. One term (help request) or two (help request / contact request)? A term for "connection"? | Glossary §8; V&S §3.1, §4.1; C10, C22, C26 |
| Q27 | **Metrics and partner reporting.** Count requests, acceptances, connections, escalations as pilot metrics (V&S §2.2 names none for M7)? Aggregated only (FR-FBK-029 analogy) → `ADM`. | `D4:L0077`; V&S §2.2; C40 |
| Q28 | **Kinds of help in scope.** Advice and documents only, or also visits, shared materials, lending equipment between two schools once connected (the marketplace is `Won't`, DEC-004)? Help from providers, experts or authorities (C06) is outside M7? | `D3:L0089`, `D4:L0031–L0034`, `D1:L0221–L0227`; DEC-004, DEC-064; C06, C23, C36 |

---

## 5. Coverage note

**Decision and product documents read:** `decision-log.md` v0.3 (ISS-001–014
and DEC-001–082 in full; esp. DEC-002, 003, 004, 010, 011, 013, 015, 016, 017,
021, 023, 024, 025, 026, 027, 029, 030, 031, 039, 040, 061, 065, 067, 068,
069, 071, 072, 073, 074, 082); `glossary.md` v1.3 (all; esp. §2 *school
representative*, *operator*; §8 *help request*, *help offer*);
`vision-and-scope.md` v1.3 (all; esp. §1.3, §2.1 BR-007, §2.2 SC-1, §3.1,
§4.1 M7, §4.2, §4.4, §5 CON-001, CON-004, §6 ASM-005, §7 risks 2, 6);
`requirements-register.md` (areas table; ACC–DASH all rows; every "Questions
moved to other areas" and "not carried over" table — seven rows target HELP:
ACC §1.9, SCH §2.8, SUB §3.8, MAP §4.7, MAP §4.8, FBK §8.8, DASH §9.8; plus
FR-ACC-002, FR-HBK-026, FR-FBK-018, FR-DASH-020 naming M7);
`sources/README.md`; `DASH_candidates.md` (format); HELP-tagged rows of
`ACC_candidates.md` (C27, C28, C30, C34–C36, C38, C44, C49, Q11),
`SCH_candidates.md` (C65, C66, Q09), `SUB_candidates.md` (C34–C36, C57, C83,
Q25), `MAP_candidates.md` (C38, C50, C57–C59, C64, C65, Q14),
`FBK_candidates.md` (C06, C38, C62, C64, Q15, Q23), `HBK_candidates.md`
(C49), `HOME_candidates.md` (C22), `DASH_candidates.md` (C14, C70, Q15, Q22).

**Extractions opened:** `D1_proposal_latest.txt` L0001–L0337 (all);
`D2_proposal_drafts.txt` Part A L0001–L0064 (all), Part B L0077, L0089,
L0094, L0138–L0147, L0160–L0168, L0175–L0184, L0186, L0192–L0200,
L0214–L0233, L0255–L0265, Part C L0286, L0292, L0298, L0303, L0331,
L0344–L0345, L0350–L0358, L0366–L0369, L0380, L0389, L0383–L0384, L0392–L0398,
L0437–L0448, L0456–L0459, L0463, L0467, L0486–L0494, L0507, L0520–L0528, L0587–L0598 and
every keyword hit; `D3_data_web.txt` L0001–L0135 (all); `D4_ai_platform.txt`
L0001–L0101 (all).

**Analysis reports, sections read:** A1 §1 (Page 2 row), catalog `D1-015`,
`D1-016`, `D1-025`, `D1-043`, `D1-075`–`D1-079`, `D1-091`, `D1-095`,
`D1-099`, `D1-100`, `D1-104`, `D1-112`, `D1-114`, `D1-115`, `D1-120`–`D1-124`,
`D1-148`, `D1-157`, `D1-228`, §3.3, §4 roles, W2, W3, §6 entities, §7 boards,
§8 #1–#28 (esp. #5, #6, #12, #16, #18, #21, #28), §9, §10. A2 catalog
`D2A-033`, `D2A-038`–`D2A-040`, `D2A-086`, `D2A-093`, §5–§6, W1, W3, entities,
§8 #14, #16, #18, #21, glossary. A3 §1, §2 (highlight layer), §3 rows 5, 11,
B→D1 rows for `D2:L0089`, `L0142–L0144`, `L0175–L0176`, `L0180–L0181`,
`L0186`, R7, R13, R14, §8 #7, #8, #14. A4 §1 (highlights, structure), catalog
`D3-036`, `D3-077`–`D3-083`, `D3-118`, §4 data model, workflow 4–5, §8
(inconsistency #6, ambiguities, gaps). A5 catalog `D4-040`, `D4-041`,
`D4-050`, `D4-079`, §3, §9 prototype, inconsistencies #10, #13–#16. A6 table
rows 7, 8a, 8c, Items 6, 7, 8, §4 P0 #5, P1 #10.

**Search terms (grep over extractions and reports):** email, spam, mã hóa,
hỗ trợ, giúp đỡ, trợ giúp, đề nghị, yêu cầu, liên hệ, liên lạc, kết nối,
lân cận, đại diện, người phụ trách, note, Ban Điều hành, help, offer,
help_offers, connection, contact, marketplace, lending, bulk, emergency,
partnership, resource.

**Absences confirmed by search:** no source defines what is shown to the
requester beyond "the email"; any in-platform message; what the
representative sees of the requester; a waiting period, expiry or reminder;
tracking states or a list of requests; notifications for a request, decision
or offer; who makes a D3 match or how School A's need is recorded; whether
offers are public; anti-spam limits beyond "future obfuscation" and "form";
anything about help in the demonstrator; any metric for M7.

**Source-standing flags:** Part A only — C16, C17, C18, C19, C20, C21 (and
part of C43); D3 Priority 3 — C22–C30 (yellow: C22 label, C23, C24, C25, C26;
not highlighted: L0088 in C22, C28, C29 (Priority 2), C30; loose note: C27);
D1-only unshaded — C60 ("by email or messages"); D1 yellow — only the
approval clause in C31's line (not the support-request clause); D4 only —
C35–C41; prototype only — part of C37; A6-only fact — C47; overview only (not
detailed) — C31. Every other candidate is baseline D2 Part C (= D1).

**Existing code (context only, not a source).** Read
`apps/backend/src/modules/help/` (`help.controller.ts`, `help.service.ts`,
`help.module.ts`, `dto/index.ts`), `apps/backend/src/entities/help.entity.ts`,
`HelpType` / `HelpStatus` in `packages/shared-types/src/enums.ts`, the `helps`
table in `apps/backend/src/migrations/1776375713795-InitialSchema.ts`, the
helps seed in `apps/backend/src/seed.ts` and `apps/data/help_data.json`, the
`email` / `password` columns of `apps/backend/src/entities/school.entity.ts`;
searched `apps/frontend/src` for any help UI (none). Divergences from sources
and decisions:
1. **One record per pair of schools, ever.** Table `helps` has a composite
   primary key (`from_school_id`, `to_school_id`) and no id: a school can hold
   at most one request / offer towards a given school. `create()` builds the
   entity with that key and calls `save()`, which updates an existing row with
   the same key — a second request from A to B overwrites the first (content
   and status) instead of adding one. No history, no link to a solution group
   (C43, Q03).
2. **School-to-school only; general users cannot request.** Both ends are
   schools; `POST /helps` is restricted to role `SCHOOL`. Mechanism [a]
   (a general user asks a representative, C10, C13) and D01 are not
   supported; the code follows [d] (C31) with the old School account
   (DEC-010, DEC-016 not applied).
3. **Impersonation.** `from_school_id` is taken from the request body, not
   from the signed-in account: any school account can create requests or
   offers in the name of any other school. `status` is also accepted from the
   body at creation, so a request can be created already *accepted*.
4. **Anyone signed in can decide and read.** `PATCH
   /helps/:fromId/:toId/status` has only the JWT guard: any signed-in user
   (a "student", any school, admin) can accept or reject any request on the
   target school's behalf — not only its representative (C11). `GET
   /helps/school/:schoolId` lets any signed-in user read every request and
   offer of any school, including their free-text content (C15, D03,
   FR-ACC-011 spirit).
5. **Semantics differ from every mechanism.** `type` ∈ request / offer /
   other and `status` ∈ pending / accepted / rejected / other ("other"
   undefined). An "offer" is a directed record to one school, not an offer on
   a group to schools that have not implemented it ([b], [c]). No reason note
   distinct from `content`, no email or contact exchange, no consent record
   (D05), no escalation, expiry or withdrawal (Q07, Q10), no operator or
   administrator view of connections (C26), no notifications (D07), only
   `created_at` (no decision date).
6. **Fictitious help between real schools.** `apps/data/help_data.json` seeds
   10 rows (5 request, 4 offer, 1 other; 5 pending, 5 accepted) between real
   Hanoi schools of the seed (e.g. ids 1 and 2 = THPT Tây Sơn and THPT Phan Chu
   Trinh), in English, as if they had exchanged help — conflicts with DEC-025
   / FR-SCH-023 (D12).
7. **School email doubles as login.** The school record holds `email`
   (unique) and `password`: the school's address is both a sign-in credential
   of the old School account and its contact (DEC-010; FR-SCH-022 keeps the
   general email as a contact only).
8. **No interface.** No frontend page calls `/helps`; there is no entry point
   on the map or school page (Q16).

**Not repeated here (covered by agreed rows):** help requests need sign-in
and 16+ (FR-ACC-002, FR-ACC-004); no user data shown to others or to
representatives (FR-ACC-011, FR-ACC-027); one representative per school
(FR-ACC-025); public general email / phone only, never a named person's
(FR-SCH-021, FR-SCH-022, FR-SCH-027); difficulty reports staff-only and
followed up by operators (FR-SUB-019–FR-SUB-022); only verified information
on school pages (FR-MAP-025); success stories on the school page
(FR-HBK-016–FR-HBK-018); Need / Support connections with consent
(FR-FBK-017, FR-FBK-018); public report statuses and 7-day target
(FR-FBK-020, FR-FBK-022); private contact form (FR-FBK-027); rate limits on
reports (FR-FBK-030); periodic surveys postponed (FR-FBK-032); notification
list with help-request outcomes (FR-DASH-020); live-demo data deletion and
labels (FR-SCH-025, FR-SCH-026).

**Counts:** Section 1 — 62 candidates (9 purpose / context, 6 mechanism [a],
6 mechanism [b], 9 mechanism [c], 4 mechanism [d], 7 mechanism [e], 2 entry
points, 4 what is shared, 4 escalation, 8 operators' role, 1 tracking &
notifications, 0 demonstrator, 2 personal data & spam). Versus decisions: 31
Consistent (28 with a DEC — 5 DEC-004, 4 DEC-031, 3 DEC-015, 2 each DEC-011,
DEC-026, DEC-061, 1 each DEC-003, 008, 013, 024, 030, 060, 068, 072, 073,
082 —; 3 with a CON — 2 CON-001, 1 CON-004), 12 Superseded (5 DEC-001, 2
DEC-004, 2 DEC-010, 1 each DEC-026, DEC-027, DEC-030), 1 Conflicts (CON-003),
18 No decision yet. Section 2 — comparison of 4 mechanisms ([e] superseded,
[ops] noted). Section 3 — 19 decision-implied candidates (HELP-D01–D19; D03,
D04, D06, D14, D15 rest on inference and D10, D13 on analogy — flagged; D19
already covered, listed for completeness). Section 4 — 28 open questions.
