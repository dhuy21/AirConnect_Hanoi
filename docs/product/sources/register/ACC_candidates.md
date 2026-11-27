# ACC — Requirement candidates: accounts, registration, sign-in, roles and access

Working input for the requirements register (area `ACC`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.0
(*visitor*, *account*, *general user*, *school representative*, *staff*,
*editor*, *moderator*, *operator*, *administrator*). Source terms such as
"Student account", "School account", "admin", "BQL", "Ban Điều hành" are
quoted only where the statement is about that source term.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
listed in `A3` §3 / §6); D2 Parts A (`L0001–L0064`) and B (`L0065–L0273`) are
earlier versions; D3 is baseline for data; D4 is a superseded cross-sector
vision; the v0 prototype (linked at `D4:L0003`) is UI reference only.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*.

---

## 1. Candidates

### 1a. Visitor vs account; sign-in

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C01 | The platform has an account-based sign-in system. | `D2:L0296` (baseline), `D1:L0025`, `D2:L0087` (B), `D2:L0001` (A), `D3:L0005–L0006`, `D1:L0201`, `D2:L0466`; A1 `D1-024`, `D1-175`; A2 `D2A-002`; A4 `D3-004` | Consistent with DEC-010 | D3 places the user system in Priority 1. |
| ACC-C02 | The platform can be used without signing in (as a *visitor*). | `D2:L0303` (baseline), `D1:L0035–L0036`, `D2:L0302`, `D2:L0092–L0093` (B); A1 `D1-042` | Consistent with DEC-013 | DEC-013 / glossary *Visitor*: M1, M2, M3 and submitting feedback in M4. |
| ACC-C03 | A visitor can submit a feedback report without signing in; the source phrases it "as a pupil, teacher or admin". | `D2:L0300` (baseline), `D1:L0033`, `D2:L0091` (B), `D1:L0174`, `D2:L0439`; A1 `D1-041`, `D1-152`; A1 §8 #14 | Consistent with DEC-013 | Borderline → FBK. "As pupil, teacher or admin" is unexplained (self-declared capacity? A3 §8 #8). Contact details of the visitor: see Q08. |
| ACC-C04 | The public home is shown only to visitors; a signed-in user sees their dashboard in its place. Without sign-in the home is not personalised by area. | `D2:L0305`, `D2:L0316` (baseline), `D1:L0038`, `D1:L0049`, `D1:L0134`, `D2:L0399`, `D2:L0095`, `D2:L0104` (B); A1 `D1-044`, `D1-052`, `D1-125` | No decision yet | Borderline → HOME / DASH. Whether a signed-in user can still reach the public home is not decided. |
| ACC-C05 | When signed in, the home page itself is personalised to the school linked to the account. | `D2:L0297` (baseline), `D2:L0088` (B); A3 §3 row 6, §7 R1 | No decision yet | Borderline → HOME / DASH. Replaced in D1 yellow edit `D1:L0026` (home not personalised; separate dashboard `D1:L0027`). Conflict between baseline and D1 proposal. |
| ACC-C06 | A signed-in general user uses the platform almost as a visitor does; the handbook and feedback board do not change after sign-in. | `D2:L0397` (baseline), `D1:L0132`, `D2:L0180` (B); A1 `D1-119`; A1 §4 Guest (reacting "implied") | Conflicts with DEC-013 | Read literally, visitors could give reactions (`D1:L0098`, `D1:L0104–L0107`). DEC-013 and glossary *Opinion* reserve reactions for signed-in users. Borderline → FBK / HBK. |
| ACC-C07 | Signing in lets a school representative update the school's information and receive better-suited support. | `D2:L0303` (baseline), `D1:L0036`, `D2:L0094` (B); A1 `D1-043` | Consistent with DEC-010 | — |
| ACC-C08 | After sign-in, the user is redirected to a personalised dashboard matching their role. | `D1:L0027`; A1 `D1-028`; A3 §3 row 7 | No decision yet | **D1 yellow-edit proposal.** With roles stacked on one account (DEC-010), "the dashboard for their role" is ambiguous (Q15). Borderline → DASH. |

### 1b. Account types, roles and how accounts are created

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C09 | There are three account types: school (nhà trường), website management board (admin), and public user ("student"). | `D2:L0296` (baseline, unlabelled), `D1:L0025` (labels school/admin/student), `D2:L0087` (B), `D3:L0007–L0009`; A1 `D1-024`; A4 `D3-005`–`D3-007`; A2 §3 (Part A implies school + BQL only) | Superseded by DEC-010 | Account types become roles on one personal account (DEC-010); names per DEC-015. Labels "school/admin/student" are a D1 yellow edit (A3 §3 row 5). Existing code (three tables, three logins) does not match (decision log, DEC-010). |
| ACC-C10 | The "Student" account is, despite its name, the ordinary-user account for everyone concerned with school air pollution: mainly pupils, school staff, teachers and parents. | `D2:L0392` (baseline), `D1:L0127`, `D1:L0132`, `D2:L0397`, `D2:L0175`, `D2:L0180` (B); A1 `D1-111`, `D1-119` | Consistent with DEC-010 | Renamed *general user* (DEC-015). Pupils only from 16 (DEC-013). Part A had no individual accounts (A2 `D2A-094`). |
| ACC-C11 | The role `student` means "ordinary pupil" (Học sinh thường). | `D3:L0007`; A4 `D3-005`; A4 §8 (role `student` has no stated capabilities) | Superseded by DEC-015 | Near-duplicate of C10 with a different meaning (pupil vs everyone). DEC-015 names the default role *general user*. |
| ACC-C12 | Teachers, school staff, parents and pupils can register an ordinary-user account themselves (self-registration). | `D2:L0394` (baseline), `D1:L0129`, `D2:L0177` (B); A1 `D1-116`, `D1-117`, W6 | Consistent with DEC-010 | Restricted to people aged 16 or older (DEC-013). |
| ACC-C13 | The "School account" is a special account, exactly one per school, used to update that school's information officially. | `D2:L0393` (baseline), `D1:L0128`, `D2:L0176` (B); A1 `D1-113` | Superseded by DEC-010 | Replaced by the *school representative* role granted to a person; a school can have several representatives over time. |
| ACC-C14 | The school-level access must be issued (cấp) by the platform; it cannot be self-created. | `D2:L0394` (baseline), `D1:L0129`, `D2:L0177` (B); A1 `D1-117` | Consistent with DEC-010 | Reinterpreted: the *school representative* role is granted by an administrator, not self-assigned. How a request reaches the administrator and how the person is verified: Q02, Q05. |
| ACC-C15 | The user of the school-level access is the school's person in charge of air pollution (người phụ trách vấn đề ô nhiễm không khí). | `D2:L0393` (baseline), `D1:L0128`, `D2:L0176` (B) | Consistent with DEC-010 | Glossary *school representative* uses this source term. |
| ACC-C16 | Normally each school is issued one School account and one Student account, both on the email the person in charge registered; in the early stage the system creates both accounts for that person. | `D2:L0394` (baseline), `D1:L0129`, `D2:L0177` (B); A1 `D1-115`, `D1-117`, W6 | Superseded by DEC-010 | One account per person. The "platform creates the account for the person in charge" practice is still an open choice (invitation vs self-registration, Q05). |
| ACC-C17 | The person in charge should use the Student account for everyday use and switch to the School account only to update or change the school's official information. | `D2:L0395` (baseline), `D1:L0130`, `D2:L0178` (B); A1 `D1-118` | Superseded by DEC-010 | No switching of accounts once the role sits on the person's own account. |
| ACC-C18 | The School portal and the Student portal accept the same email and password; they differ by entry portal and by the functions available. | `D2:L0406` (baseline), `D1:L0141`, `D2:L0186` (B: "only the entry portal differs"); A1 `D1-134`; A1 §8 #20; A3 §4 School | Superseded by DEC-010 | DEC-010 rationale: removes duplicated accounts and shared credentials. |
| ACC-C19 | Use of the school-level functions is meant to be combined with using the site as a visitor or as an ordinary user. | `D2:L0406` (baseline), `D1:L0141`, `D2:L0186` (B); A1 `D1-133` | Consistent with DEC-010 | Matches "role on top of general user". |
| ACC-C20 | A school's person in charge submits feedback-board reports through their ordinary-user sign-in (or as a visitor), not through the school-level access. | `D2:L0439` (baseline), `D1:L0174`, `D2:L0217` (B); A1 `D1-152` | Consistent with DEC-010 | Borderline → FBK. |

### 1c. What a school representative may do

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C21 | The school-level access is used to enter data and manage the school's profile (hồ sơ) on the platform. | `D2:L0395` (baseline), `D1:L0130`, `D2:L0178` (B); A1 `D1-118` | Consistent with DEC-010 | Borderline → SCH (who may edit the school record vs submit it for review). |
| ACC-C22 | A school-level user can update only their own school's information. | `D2:L0298`, `D2:L0393` (baseline), `D1:L0031`, `D1:L0128`, `D2:L0089` (B); A1 `D1-036` | Consistent with DEC-010 | DEC-010: role granted "for a given school". |
| ACC-C23 | The school-level access has only two main functions: update the school's progress (New Submission, on the map module) and track the approval of those updates (on its dashboard). | `D2:L0407–L0409` (baseline), `D1:L0142–L0144`, `D2:L0186–L0188` (B); A1 `D1-135`, `D1-136`; A3 §7 R4 | Consistent with DEC-004 | Borderline → SUB. Conflicts inside D1 with C25 (`D1:L0029`) and C27 (`D1:L0031`). |
| ACC-C24 | The school representative's dashboard shows the number of updates sent, their approval state and the updates not yet approved. | `D2:L0411` (baseline), `D1:L0146`, `D2:L0190` (B); A1 `D1-137` | Consistent with DEC-004 | Borderline → SUB / DASH. Vision §4.1 M5 "the representative tracks approval". |
| ACC-C25 | The school dashboard lets the school track, update and propose the status of its measures and results. | `D1:L0029`; A1 `D1-032`; A3 §3 row 9 | No decision yet | **D1 yellow-edit proposal.** Borderline → SUB. Conflicts with "only two functions" (C23). |
| ACC-C26 | The school dashboard lets the school see the full list of pupils ("students") linked to it. | `D1:L0029`; A1 `D1-031`, §8 #4; A3 §7 R3; A6 Item 8 | Superseded by DEC-011 | **D1 yellow-edit proposal.** Status `Rejected` in DEC-011. Contradicts `D1:L0127` / `D2:L0392`. |
| ACC-C27 | School-level users can ask nearby schools that have implemented a solution group for support. | `D2:L0298` (baseline), `D1:L0031`, `D2:L0089` (B); A1 `D1-037`, §8 #5; A3 §8 #14 | No decision yet | Borderline → HELP. Conflicts with C34 (only ordinary-user sign-in may request contact). M7 mechanism open (DEC-004). |
| ACC-C28 | When a group is "not yet", the school-level user may report difficulties; when a group is "done", it may offer help (for that group only) to schools still at "not yet". | `D2:L0025–L0026` (Part A); A2 `D2A-033`, `D2A-040` | No decision yet | Borderline → SUB / HELP. Earlier version only; difficulty reporting survives in Part C (`D2:L0427–L0436`). |
| ACC-C29 | If the account holder is a school, the school-situation item is mandatory. | `D2:L0023` (Part A); A2 `D2A-030` | No decision yet | Borderline → SUB / SCH. Earlier version only. |
| ACC-C30 | The school-level user (the person in charge) may accept or refuse to show their email to a user who asks for help. | `D2:L0393`, `D2:L0398` (baseline), `D1:L0128`, `D1:L0133`, `D2:L0176`, `D2:L0181` (B); A1 `D1-114`, `D1-121`, W2 | Consistent with DEC-010 | Borderline → HELP. Glossary: the representative "answers contact requests"; *help request*: "the school decides". The requester's mandatory reason note (`D1-122`) belongs to HELP. |

### 1d. General users: profile, visibility of personal data, contact rules

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C31 | Ordinary users' personal information (name, email, linked school, etc.) is never displayed, and there is no way to request or look it up in any form. | `D2:L0392` (baseline), `D1:L0127`, `D2:L0175` (B); A1 `D1-112`; A3 §4 Accounts | Consistent with DEC-011 | Also covers staff and representatives viewing other users? Source wording is absolute ("dưới bất kỳ hình thức nào"); whether administrators see profiles is not stated (Q09). |
| ACC-C32 | An ordinary-user account holds at least a name, an email and a linked school ("etc."). | `D2:L0392` (baseline), `D1:L0127`, `D2:L0175` (B); A6 Item 8 | Consistent with DEC-011 | Inferred from the list of protected fields. DEC-011: exact minimum profile is a later detail. |
| ACC-C33 | An ordinary-user account is linked to one school, and the personal dashboard uses that link. | `D2:L0297`, `D2:L0400` (baseline), `D1:L0028`, `D1:L0135`, `D2:L0182` (B); A1 §4 Student, §8 #19 | Consistent with DEC-011 | Borderline → DASH. Glossary *linked school*: chosen by the user, shown to no one. How it is set, changed, or whether several are allowed: Q10. |
| ACC-C34 | Only users signed in with an ordinary-user account can ask to see a school's person-in-charge email. | `D2:L0357` (baseline), `D1:L0090`, `D2:L0143` (B); A1 `D1-077` | Consistent with DEC-013 | Borderline → HELP. Under DEC-010 every account is a general user, so the "Student-only" condition reduces to "signed in". |
| ACC-C35 | Email-display requests can target only the school-level user, never another ordinary user. | `D2:L0357` (baseline), `D1:L0090`, `D2:L0143` (B); A1 `D1-078` | Consistent with DEC-011 | Borderline → HELP. |
| ACC-C36 | A user with an account can ask a school for help by clicking the published email of its person in charge; email obfuscation against spam may come later. | `D2:L0356` (baseline), `D1:L0089`, `D2:L0142` (B); A1 `D1-075`, `D1-076`, §8 #6 | No decision yet | Borderline → HELP. "Published" email conflicts with the consent gate (C30, C34). |
| ACC-C37 | The school record holds an email (contact) field. | `D3:L0036`; A4 `D3-036` | No decision yet | Borderline → SCH. Whether contact requests use this school email or the representative's personal email is open (Q11). |
| ACC-C38 | For help offers, a school leaves an email so others can contact it ("help offer bor"). | `D3:L0135`; A4 `D3-118` | No decision yet | Borderline → HELP. Loose note; meaning uncertain (A4 §8). |

### 1e. Staff roles and what they may do

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C39 | The management-board page lets the board monitor the whole system and review, "in rotation", user opinions and school proposals before publication. | `D1:L0030`; A1 `D1-033`, `D1-034`, §8 #9; A3 §3 row 10 | Consistent with DEC-015 | **D1 yellow-edit proposal.** Split by DEC-015: review → *moderator*; system oversight → *administrator*. "In rotation" unexplained. Borderline → ADM. |
| ACC-C40 | When a school submits an update, staff ("admin") are notified and must approve it before it is published. | `D2:L0347` (baseline), `D1:L0080`, `D2:L0133` (B); A1 `D1-072` | Consistent with DEC-015 | Borderline → SUB / NOTIF. Approver = *moderator* (DEC-015); only verified data public (DEC-008). |
| ACC-C41 | School updates are approved by the operations board (Ban Điều hành); in other places by the website management board (BQL / ban quản lý). | `D2:L0409`, `D2:L0412` (baseline), `D1:L0144`, `D1:L0147`, `D2:L0188`, `D2:L0191` (B), `D2:L0022` (A: BQL), `D1:L0031` (yellow: "ban quản lý"); A1 `D1-136`, `D1-138`, §8 #7; A2 `D2A-027` | Superseded by DEC-015 | Approver naming conflict resolved by DEC-015: *moderator* reviews submissions; *operator* does not approve. |
| ACC-C42 | A separate moderation team reviews schools' progress updates, checks plausibility and prevents serious errors or abuse; early on it may overlap with the editorial or operations team. | `D2:L0459–L0460` (baseline), `D1:L0194–L0195`; A1 `D1-168`, `D1-169`, `D1-170` | Consistent with DEC-015 | "May overlap early" raises whether one person can hold several staff roles (Q12). |
| ACC-C43 | The editorial board writes and edits handbook content, invites or interviews schools to write, and moderates provider articles in a separate, labelled section. | `D2:L0361–L0363`, `D2:L0455–L0456` (baseline), `D1:L0094–L0097`, `D1:L0190–L0191`, `D2:L0147–L0149`, `D2:L0229` (B); A1 `D1-081`–`D1-087`, `D1-163` | Consistent with DEC-015 | Borderline → HBK. Whether schools and providers author articles through an account: Q14. |
| ACC-C44 | The operations board triages, verifies and forwards feedback reports; contacts authorities and schools; matches "Need" and "Support" reactions; and, after verification, helps forward unanswered contact requests without forcing the school. | `D2:L0367`, `D2:L0380`, `D2:L0384`, `D2:L0398`, `D2:L0457–L0458` (baseline), `D1:L0101`, `D1:L0115`, `D1:L0119`, `D1:L0133`, `D1:L0192–L0193`; A1 `D1-091`, `D1-103`, `D1-104`, `D1-124`, `D1-165`, `D1-166` | Consistent with DEC-015 | Borderline → FBK / HELP. |
| ACC-C45 | The operations board decides whether a feedback report is published (accepted if it does not break community standards). | `D2:L0367` (baseline), `D1:L0101`, `D2:L0153` (B); A1 `D1-090`, `D1-227` | Superseded by DEC-015 | DEC-015 gives moderation of public feedback to the *moderator*. Borderline → FBK. |
| ACC-C46 | The website management board (Ban Quản lý website) and the research team use difficulty reports to contact schools to help. | `D2:L0437` (baseline), `D1:L0172`, `D2:L0216` (B), `D2:L0025` (A); A1 `D1-148`; A2 `D2A-035` | No decision yet | Borderline → SUB. "Ban Quản lý" is not mapped to a DEC-015 role; research team has no role (Q14). |
| ACC-C47 | A research, survey and field-data support team (long-term) aggregates feedback, surveys schools and records unresolved difficulties. | `D2:L0461–L0462` (baseline), `D1:L0196–L0197`; A1 `D1-171`, `D1-172` | No decision yet | No matching role in DEC-015. Needs platform access? (Q14). |
| ACC-C48 | Staff review tools let a reviewer approve, reject or ask for more information; each review records the reviewer (`reviewer_id`); success stories are approved by staff before publication. | `D3:L0069–L0079`, `D3:L0105`; A4 `D3-062`–`D3-071`, `D3-092` | Consistent with DEC-015 | Borderline → SUB. D3 says "admin"; DEC-015 role is *moderator*. Reviewer is an identifiable staff account. |
| ACC-C49 | Staff ("admin") can view the connections made between schools. | `D3:L0092`; A4 `D3-083` | No decision yet | Borderline → HELP / ADM. Which staff role is not stated. |
| ACC-C50 | An administration dashboard shows KPIs including total registered schools and user-engagement metrics. | `D3:L0125–L0131`; A4 `D3-108`–`D3-114` | No decision yet | Borderline → ADM. User-engagement metrics touch account data (privacy, CON-001). |
| ACC-C51 | The list of solution groups can be changed on the website after consultation (actor not stated). | `D2:L0335` (baseline), `D1:L0068`, `D2:L0121` (B); A1 W7 | Consistent with DEC-007 | Borderline → SCH / ADM. DEC-007 / DEC-015: *administrator* edits the list. |

### 1f. Notifications, security and legal standing (borderline)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C52 | The platform sends automatic notifications per account (by email or message); the signed-in general user's dashboard shows notifications. | `D2:L0296` (baseline, channel unstated), `D1:L0025` (yellow: "email hoặc tin nhắn"), `D1:L0028` (yellow), `D2:L0087` (B), `D2:L0001` (A); A1 `D1-025`, `D1-029`; A2 `D2A-003`; A3 §7 R7; A6 Item 7 | No decision yet | Borderline → NOTIF. Channel and account-related triggers open (Q19). |
| ACC-C53 | Because the platform has sign-in, account-based data updates and coordinates sensitive information, the technical team must be security-aware. | `D2:L0454` (baseline), `D1:L0189`; A1 `D1-162` | No decision yet | Borderline → NFR. |
| ACC-C54 | The platform must budget for data security, backup and risk handling because it manages accounts and school data. | `D2:L0470`, `D2:L0520` (baseline), `D1:L0205`, `D1:L0255`, `D2:L0254` (B); A1 `D1-179`, `D1-206` | No decision yet | Borderline → NFR. |
| ACC-C55 | The student team is not a legal entity able to operate, long-term, a platform that processes account data and carries liability for it. | `D2:L0530–L0535` (baseline), `D1:L0265–L0270`; A1 `D1-208` | Consistent with DEC-003 | Borderline → NFR / CON. The data controller for account data is unresolved (Q16; A6 Item 8, §5 item 5). |

### 1g. Superseded vision (D4) and prototype (UI reference only)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-C56 | Target users are facility managers (principals, administrators, facility managers of schools, malls, public facilities), environmental health professionals and community members (parents, shoppers, citizens). | `D4:L0004–L0009`; A5 `D4-011`–`D4-015`, §3 | Superseded by DEC-001 | **D4 only.** User classes are set in Vision §3.1. |
| ACC-C57 | The platform offers facility-specific dashboards. | `D4:L0060`; A5 `D4-064` | Superseded by DEC-001 | **D4 only.** |
| ACC-C58 | Registration is facility-based ("Register Your Facility"): a facility with a contact person (name, position, email, phone). | `D4:L0003` (prototype link); A5 §9 `/register`, §8 ("account model is facility-based") | Superseded by DEC-010 | **v0 prototype only — UI reference.** Accounts are personal (DEC-010); facility types out of scope (DEC-001). |
| ACC-C59 | Registration asks for a password of at least 8 characters with confirmation, and acceptance of terms and privacy policy. | `D4:L0003` (prototype link); A5 §9 `/register` | No decision yet | **v0 prototype only — UI reference.** Only source of any password rule. |
| ACC-C60 | A new registration is pending approval; staff review it and activate the account within 24 hours, with an email when approved. | `D4:L0003` (prototype link); A5 §9 `/register`, summary #4 | No decision yet | **v0 prototype only — UI reference.** Account approval / activation: Q06. Borderline → NOTIF. |
| ACC-C61 | Sign-in uses email and password, with "Remember me", a "Forgot password?" link and a "Register your school" link. | `D4:L0003` (prototype link); A5 §9 `/login` | No decision yet | **v0 prototype only — UI reference.** "Forgot password" page returns 404; "Register your school" reflects the school-as-account model (superseded by DEC-010). |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| ACC-D01 | Each person has exactly one account. | None in sources. Contradicted by `D1:L0129`, `D1:L0141` (two accounts for the person in charge). | Implied by DEC-010 (not in sources) | How uniqueness is enforced (per email?) is not decided (Q01). |
| ACC-D02 | Every new account gets the *general user* role by default. | None. | Implied by DEC-010, DEC-015 (not in sources) | — |
| ACC-D03 | An administrator can grant the *school representative* role to an account, for one specified school. | None (sources only "issue" a School account, `D1:L0129`). | Implied by DEC-010, DEC-015 (not in sources) | Verification of the person and request path: Q02, Q05. |
| ACC-D04 | An administrator can remove the *school representative* role from an account (e.g. when the person in charge changes). | None. | Implied by DEC-010 (not in sources) | DEC-010 rationale: "handles a change of the person in charge". Effect on earlier submissions: Q04. |
| ACC-D05 | A school can have successive representatives over time. | None (sources: one School account per school, `D1:L0128`). | Implied by DEC-010 (not in sources) | Whether several at the same time: Q03. |
| ACC-D06 | An administrator can grant and remove the staff roles *editor*, *moderator*, *operator* and *administrator*. | None. | Implied by DEC-010, DEC-015 (not in sources) | Who grants the first / further administrators: Q13. Detailed permissions → roles and permissions matrix (DEC-010, DEC-015). |
| ACC-D07 | Roles add to the *general user* role: a person with a role keeps every general-user capability. | None. | Implied by DEC-010 (not in sources) | Glossary *Role*: "on top of general user". |
| ACC-D08 | One sign-in gives access to every role a person holds; there are no separate School / Student portals or credentials. | None (sources describe two portals, `D1:L0141`). | Implied by DEC-010 (not in sources) | ISS-010 option A: "one login". |
| ACC-D09 | Registration asks the user to confirm they are 16 or older. | None (no age rule in D1–D4). | Implied by DEC-013 (not in sources) | How age is confirmed: Q07. |
| ACC-D10 | A person under 16 cannot create an account; no parental-consent flow is built. | None. | Implied by DEC-013 (not in sources) | CON-001 (child consent 7 to under 16). |
| ACC-D11 | Without an account (visitors, pupils under 16) a person cannot give opinions (reactions), use a personal dashboard or send contact / help requests. | Partly: contact requests need sign-in (`D1:L0090`); dashboard after sign-in (`D1:L0134`). Reactions-need-account is not in sources (see C06). | Implied by DEC-013 (not in sources) | Applies to handbook reactions too? (Q17). |
| ACC-D12 | The account profile holds only the minimum needed to use the platform and never individual health data. | None (sources never put health data in the profile; existing code has a mandatory health status per user, decision log DEC-011). | Implied by DEC-011 (not in sources) | Exact minimum field list: Q09. |
| ACC-D13 | The *school representative* role gives no access to the list or details of individual users (including users who linked to that school). | Related: `D1:L0127`; opposite in `D1:L0029` (yellow, rejected). | Implied by DEC-011 (not in sources) | DEC-011: "schools never see the list or the details of individual users". |
| ACC-D14 | An administrator manages accounts. | None. | Implied by DEC-015 (not in sources) | What "manage" covers (view, deactivate, delete, edit) is open: Q18. |
| ACC-D15 | In the first release, accounts are test accounts only, while workflows, roles, permissions and privacy rules work as real. | None. | Implied by DEC-002 (not in sources) | Vision §4.2. Which test personas and how reviewers get credentials: Q20. |
| ACC-D16 | Processing of account data is designed to meet CON-001 (Law 91/2025, Decree 356/2025, Decree 330/2026) already in the first release. | None in D1–D4 (A1 §9: law not mentioned in the document); A6 Item 8. | Implied by DEC-002 (not in sources) | DEC-002: legal and privacy rules designed in now. Consent wording is a later detail (DEC-011). |
| ACC-D17 | Account and role screens are in English and use the glossary role names (*general user*, *school representative*, *editor*, *moderator*, *operator*, *administrator*). | None. | Implied by DEC-012, DEC-015 (not in sources) | "Student" / "School account" not used (glossary "Do not use"). |

---

## 3. Open questions / gaps for this area

| # | Question for the owner | Refs |
|---|---|---|
| Q01 | **Account uniqueness.** How is "one account per person" enforced: one account per email address, or another identifier? Can a person change their email? | DEC-010; `D1:L0141` |
| Q02 | **Granting the school-representative role and verifying the person.** Who decides that a person really is a school's person in charge, and on what evidence (school email domain, letter from the principal, phone call, partner confirmation)? The team cannot certify school information on its own. | DEC-010, DEC-015; `D1:L0128–L0129`, `D1:L0241`; CON-004; A4 §8 Gaps ("school-account verification"); A1 §8 #20 |
| Q03 | **Several representatives at the same time?** DEC-010 says "more than one representative over time". Can two or more people hold the role for one school simultaneously? Can one person represent several schools? | DEC-010; `D1:L0128` (one per school) |
| Q04 | **Change of the person in charge.** When the role is removed: do the school's earlier submissions, difficulty reports and help-request replies stay attributed to the school? Who is notified? Do pending contact requests move to the new representative? | DEC-010 rationale; `D1:L0129` |
| Q05 | **Self-registration vs invitation for representatives.** Does a person register as a general user and then apply for the role, or does an administrator invite them (the sources' "the system creates the account for the person in charge")? Creating an account on someone's behalf needs their consent. | `D1:L0129`, `D2:L0394`; DEC-010; DEC-006 (onboarding is a later issue) |
| Q06 | **Account approval / activation.** Is a general-user account active immediately, after email verification, or after staff approval (prototype: "pending approval, activated within 24 h")? | ACC-C60; A5 §9 |
| Q07 | **How age 16+ is confirmed.** Self-declaration checkbox, or date of birth (which adds personal data)? What happens if an under-16 account is discovered? | DEC-013 ("later detail"); CON-001; A6 Item 8 |
| Q08 | **Visitor contact details on feedback reports.** Does the feedback form ask a visitor for a contact (email) so the operator can reply? Is it optional, who sees it, how long is it kept? Is "as a pupil, teacher or admin" a field? | `D1:L0033`, `D1:L0121`, `D1:L0124`; A1 §8 #14–#15; A6 Item 8 (feedback may contain third-party personal data) |
| Q09 | **Minimum profile and who sees it.** Exact field list (display name? email; linked school; capacity such as parent / teacher / pupil?). Which staff roles may view a user's profile (administrator only?), given "never displayed in any form". | DEC-011; `D1:L0127`; ACC-C31, ACC-C32 |
| Q10 | **Linked school.** Mandatory or optional at registration? Can it be changed? One or several (parent with children in two schools, teacher in two schools)? Can a staff member have one? | `D1:L0135`, `D2:L0297`; glossary *linked school*; A1 §8 #19 |
| Q11 | **Which email is shown on a contact request:** the representative's account email, or a school/role mailbox (D3 school email field)? Is the representative's consent recorded? | `D1:L0089–L0090`, `D1:L0128`, `D3:L0036`, `D3:L0135`; A6 Item 8 ("prefer role mailboxes") — mainly HELP |
| Q12 | **Several roles per person and separation of duties.** Can one person hold several staff roles (sources: moderation may overlap with editorial / operations early)? May a moderator who is also a school representative review their own school's submission? | `D1:L0195`; DEC-015 |
| Q13 | **Administrator bootstrap.** Who creates the first administrator, who may grant or remove the administrator role, and can an administrator remove their own role? | DEC-015 |
| Q14 | **Actors without a role.** Do the research team, solution providers, experts and schools writing handbook articles need accounts or a role (e.g. a *solution provider* author)? Through which role do they submit content? | `D1:L0032`, `D1:L0094–L0096`, `D1:L0172`, `D1:L0196–L0197`; glossary *research team* (to be specified), *solution provider*; A1 §8 #23 |
| Q15 | **Landing page after sign-in.** With roles stacked on one account, which page does a signed-in person land on (personal dashboard, representative view, staff tools)? Can a signed-in user still open the public home? | `D1:L0027` (yellow), `D1:L0038`, `D2:L0297` vs `D1:L0026`; ACC-C04, C05, C08 |
| Q16 | **Data controller and legal basis for account data** (named controller, DPIA, hosting location / cross-border assessment, privacy notice, breach procedure). | `D1:L0265–L0270`; CON-001; A6 Item 8 and §5 items 5–6 |
| Q17 | **Reactions on handbook articles.** DEC-013 removes reactions for people without an account; confirm this applies to handbook articles (M3) as well as the feedback board, since sources treat signed-in and visitor use as the same (`D1:L0132`). | `D1:L0098`, `D1:L0132`; DEC-013; ACC-C06 |
| Q18 | **Account deletion and deactivation.** Can a user delete their own account? Can an administrator suspend or delete one (e.g. abuse)? What happens to their feedback reports, opinions, contact requests and (for representatives) submissions? Retention period? Nothing in the sources. | DEC-015 ("accounts"); CON-001 |
| Q19 | **Credentials and sessions.** Password rules, password reset, "remember me", sign-out and session length, extra protection for staff accounts (e.g. second factor), alternative sign-in methods. Only the prototype shows anything (password ≥ 8, forgot-password link). | ACC-C59, ACC-C61; `D1:L0189` |
| Q20 | **Account-related notifications** (email verification, role granted / removed, password reset) and their channel. Borderline → NOTIF. | `D1:L0025`, `D2:L0296`; A6 Item 7 |
| Q21 | **Demonstrator test accounts.** Which personas per role are seeded, and how do partner reviewers sign in (shared demo credentials or personal accounts)? | DEC-002; Vision §4.2 |
| Q22 | **Sizing.** Expected user types and number of users (and of notification recipients) — asked in D4 and never answered. | `D4:L0089`; A5 `D4-089` |
| Q23 | **"Admin" as a feedback capacity and "review in rotation".** Two unexplained source phrases touching staff access: feedback "as … admin" (`D1:L0033`) and the board reviewing "luân phiên" (`D1:L0030`, yellow). Keep, reword or drop? | A1 §8 #9, #14; A3 §8 #6, #8 |

---

## 4. Coverage note

**Read in full:** `decision-log.md` (ISS-001…014, DEC-001…015), `glossary.md`,
`vision-and-scope.md`, `sources/README.md`, `docs/product/README.md`
(identifiers, writing rules); `D1_proposal_latest.txt` (L0001–L0334);
`D2_proposal_drafts.txt` L0001–L0477 (Parts A, B and Part C up to the
resources section) and L0494–L0536 (Part C legal standing and limits);
`D3_data_web.txt` (L0001–L0135); `D4_ai_platform.txt` (L0001–L0101).

**Not read line by line:** D2 L0478–L0493 and L0537–L0598 (Part C information,
expertise, network resources, UNDP role, urgency, conclusion). They mirror
`D1:L0206–L0229` and `D1:L0272–L0334`, which were read; keyword search found
no account-related statement in them other than those cited.

**Analysis reports, sections read:**
- A1: §2 statement catalog (rows on accounts, roles, privacy, staff, security), §4 Roles & accounts, §5 Workflows W1–W7, §7 Operations & governance, §8 Inconsistencies (#4–#9, #14–#15, #18–#21, #23), §9 Claims.
- A2: catalog rows on accounts and BQL (`D2A-002`, `-003`, `-026`…`-040`, `-046`…`-048`, `-078`, `-094`), §3 pages, §5 W1.
- A3: §3 Part C vs D1 table (yellow edits), §4 Platform overview / Accounts / Student / School, §5 Part B unique content, §6 D1-unique content, §7 R1–R16, §8 ambiguities.
- A4: catalog rows on roles, review queue, admin, help offers, KPIs; §4 data model; §6 workflows; §8 inconsistencies and gaps.
- A5: catalog rows on users and dashboards; §3 target users; §8 notes; §9 prototype analysis (`/register`, `/login`).
- A6: Item 7 (notifications), Item 8 (data protection), §4 implications, §5 open items.

**Search terms (grep over all four extractions and reports):** tài khoản,
đăng nhập, đăng ký, admin, student, school, mật khẩu, email, cấp, ban quản lý,
BQL, thông tin cá nhân, liên kết, dashboard, bảo mật, xóa / xoá, tuổi, đồng ý,
xác thực, xác minh, kích hoạt, hồ sơ, phụ trách, đại diện, cổng, phân quyền;
English: login, password, register, account, profile, privacy, sign, role,
user, auth, guest, linked, portal, issued, provision, security.

**Absences confirmed by search:** no source line mentions an age limit,
account deletion or deactivation, password rules, password reset, sign-out or
sessions, email verification, or account approval. The only password-related
lines are the shared-credentials rule (`D1:L0141`, `D2:L0186`, `D2:L0406`); the
only approval / activation and password-rule material is in the v0 prototype
(A5 §9).

**Counts:** Section 1 — 61 candidates (8 visitor / sign-in, 12 account types,
10 representative permissions, 8 general-user privacy / contact, 13 staff,
4 notifications / security / legal, 6 D4 / prototype). Of these: 28 Consistent,
12 Superseded, 1 Conflicts, 20 No decision yet. Section 2 — 17 decision-implied
candidates. Section 3 — 23 open questions.
