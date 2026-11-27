# NOTIF — Requirement candidates: notifications (shared by all modules)

Working input for the requirements register (area `NOTIF`). Candidates only:
nothing here is an agreed requirement and nothing here decides anything. This
area is mostly a **synthesis**: the agreed areas `ACC` … `HELP` already define
events that notify someone, and nine "Questions moved to other areas" tables
send delivery questions here (ACC §1.9, SUB §3.8, AQ §5.8, HOME §6.8, HBK §7.8,
FBK §8.8, DASH §9.8, HELP §10.6; plus the "→ area `NOTIF`" notes on
FR-ACC-006, FR-ACC-014, FR-ACC-021, FR-FBK-021, FR-DASH-017, FR-HELP-015 and
the consequences of DEC-016, DEC-018, DEC-080, DEC-082).

Terms follow `glossary.md` v1.4 (*general user*, *school representative*,
*staff*, *editor*, *moderator*, *operator*, *administrator*, *alert*,
*submission*, *review*, *review state*, *feedback report*, *opinion*,
*progress summary*, *help request*, *help offer*, *linked school*,
*demonstrator*, *sample data*). Source terms quoted only where the statement is
about the term: "thông báo" (notification / notice), "tin nhắn" (message — SMS,
in-app or chat app is ambiguous, `A3` §8 #12), "cảnh báo" (alert), "theo dõi"
(follow — read or subscribe, `A2` §8 #17), "BQL / Ban quản lý / admin" (→ the
precise staff role), "Ban Điều hành" (→ *operator*), "tài khoản Student /
School" (→ *general user* / *school representative*).

**Source standing** (`sources/README.md`, `A3` §2): D2 Part C
(`D2:L0274–end`) is the baseline; D1 = Part C + yellow-shaded edits
(proposals). `D1:L0025` and `D1:L0028–L0030` are D1 additions:
- **Shading discrepancy.** The brief and `ACC_candidates.md` (ACC-C52) call the
  channel words of `D1:L0025` "yellow"; `A3` §2 states that "bằng email hoặc
  tin nhắn,.." is **the only unshaded D1 addition** (the role labels in the
  same line are shaded). `HELP_candidates.md` and `DASH_candidates.md` follow
  A3. This file follows A3: *D1-only, unshaded*. Either way it is not baseline
  text (`D2:L0296` has no channel).
- `D1:L0028` (dashboard "follows notifications") is a **D1 proposal** (shaded).
- D2 Part A (`L0001–L0064`) is the earliest brainstorm; Part B
  (`L0065–L0273`) intermediate. D3 §3 (`D3:L0081–L0106`) is **Priority 3**
  ("TÍNH NĂNG BỔ SUNG", `A4`). D4 is a superseded cross-sector vision; its
  Vietnamese tail (`D4:L0084–L0101`) is a list of open questions; the v0
  prototype is a UI reference only (`A5` §9). `A6` facts are external,
  verified 2026-11-23.

D1 ↔ D2 equivalences used: `D1:L0025`=`D2:L0296` (B `L0087`);
`D1:L0080`=`D2:L0347` (B `L0133`); `D1:L0089–L0091`=`D2:L0356–L0358` (B
`L0142–L0144`); `D1:L0101`=`D2:L0367`; `D1:L0119`=`D2:L0384`;
`D1:L0121`=`D2:L0386`; `D1:L0124`=`D2:L0389`; `D1:L0127`=`D2:L0392`;
`D1:L0128`=`D2:L0393` (B `L0176`); `D1:L0133`=`D2:L0398` (B `L0181`);
`D1:L0172`=`D2:L0437`; `D1:L0201`=`D2:L0466`.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* / *Conflicts with
DEC-x* / *No decision yet*; where only an approved constraint applies it is
named in the same pattern (`CON-001` …). Where a rule comes from an *agreed
requirement marked New* (no source, no DEC), §3 says "Implied by FR-x
(agreed)". Agreed requirements are referenced by ID, not restated.

**Existing code (checked read-only, 2026-11-25).** No notification system
exists:
- `apps/backend/package.json` has no mail, SMTP, push or queue/scheduler
  dependency (no nodemailer-type library, no `@nestjs/schedule`, no Bull);
  `@nestjs/throttler` with Redis storage exists (API rate limiting only).
- No notification entity among the 12 entities in
  `apps/backend/src/entities/` and no notification module in
  `apps/backend/src/modules/`.
- `.env.example` has no mail / SMTP / push variables (only
  `SEED_ADMIN_EMAIL`).
- No hourly or 06:00 job exists, so nothing could trigger alerts
  (FR-DASH-018).
- Front end: a **decorative bell icon with a hard-coded red dot** in
  `apps/frontend/src/components/layout/DashboardSidebar.tsx` (`showBell`) and
  in `apps/frontend/src/app/(dashboard)/dashboard/user/page.tsx`; no data
  behind it.
- `feedback.entity.ts` has a mandatory `email` column (existing form,
  `Rejected` by DEC-067).

---

## 1. Event inventory

### 1a. Events that agreed requirements or decisions say notify someone

"Channel(s) already decided" lists only what an agreed FR or a DEC states;
"—" means no channel is decided. "List" = the dashboard notification list
with read/unread state (DEC-082, FR-DASH-020).

| Event | Trigger | Recipient (role) | Channel(s) already decided | Source | Undecided |
|---|---|---|---|---|---|
| NOTIF-E01 Email verification | A person registers (FR-ACC-003) | The registering person (no usable account yet) | **Email** with a confirmation link | FR-ACC-006; DEC-018; ACC §1.9 | Link validity and single use; resend; sender; text; what is sent when the address already has an account (FR-ACC-007) without revealing that it exists; welcome message after confirmation (Q17, Q18). |
| NOTIF-E02 Invitation to become school representative | An administrator invites an email address for a given school (FR-ACC-021) | Invited person, with or without an account | **Email** with an acceptance link ("invites a person by email"; "accept … through a link") | FR-ACC-021, FR-ACC-022; DEC-016; `D2:L0394`, `D1:L0129` | Expiry, reminder, cancellation; also in the list if the address has an account; administrator told of acceptance / expiry (B03); behaviour if the invitee already represents a school (FR-ACC-025); content (school name in Vietnamese, DEC-012) (Q17, Q18). |
| NOTIF-E03 Password reset | A person asks to reset a forgotten password | Account holder | **Email** with a reset link | FR-ACC-014 (Should, New); v0 prototype "Forgot password?" (`A5` §9) | Link validity, single use; neutral answer whether or not the address exists; "your password was changed" confirmation (B06); request rate limit (Q17, Q25). |
| NOTIF-E04 New solution-group submission (and resubmission) | A representative sends a submission (FR-SUB-004) or resends after *changes requested* / *rejected* (FR-SUB-026) | **Moderators** — except one who represents that school (FR-ACC-019) | — (source: "admin receives a notification", channel unstated) | `D1:L0080` = `D2:L0347`, `D2:L0133` (B); FR-SUB-024, FR-SUB-026; DEC-015, DEC-028; SUB §3.8 | All moderators, an assigned one, or "in rotation" (`D1:L0030` → `ADM`); in-app staff list vs email; immediate vs digest; pending-count only (`D3:L0128`) (Q08, Q09). |
| NOTIF-E05 Review outcome of a group | A moderator approves, requests changes or rejects a group, with a reason for the last two (FR-SUB-024) | **School representative** of the school | **List** ("for school representatives, review outcomes"); also visible in "My school" (FR-SUB-009, FR-MAP-027) | DEC-082, DEC-028, DEC-029; FR-DASH-020, FR-SUB-009; SUB §3.8 | Email as well?; one notification per group or per submission (groups reviewed separately, DEC-028); reason shown in the notification or only in "My school"; moderator's name shown or not (FR-SUB-029 records it) (Q02, Q19). |
| NOTIF-E06 Proposed school-record change | Representative proposes a change, incl. the map pin (FR-SCH-013, FR-SCH-015); moderator reviews (FR-SUB-028) | Moderators (new item); representative (outcome) | Outcome: **List** (DEC-082 "review outcomes", same workflow per FR-SUB-028) | FR-SCH-013, FR-SUB-028; DEC-022, DEC-082 | As E04 / E05. |
| NOTIF-E07 School-situation change | Representative sends or changes the school situation (FR-SCH-017, FR-SCH-018) | Moderators (new item); representative (outcome) | Outcome: **List** (as E06) | FR-SCH-018, FR-SUB-028; DEC-024, DEC-082 | As E04 / E05. Content must not leak situation items beyond staff and the school (FR-SCH-019). |
| NOTIF-E08 Difficulty report reaches operators | A submission containing a difficulty report is sent — before review | **Operators** | — ("shall reach operators"; may mean "appears in their list") | FR-SUB-022 (Should, New), FR-SUB-021; `D1:L0172`; DEC-031 | Active notification or list entry only; all operators or an assigned one; does a follow-up state change (open / contacted / closed) notify the school? (B10, Q08). |
| NOTIF-E09 Handbook article submitted / reviewed | Representative submits an article from "My school"; an editor reviews it (pending / approved / changes requested / rejected, with reason) | **Editors** (new item); representative (outcome) | Outcome: **List** — *only if* DEC-082 "review outcomes" covers editor reviews (interpretation) | FR-HBK-007; DEC-060, DEC-066, DEC-082; HBK §7.8 | Editors' channel; whether DEC-082 covers article reviews; notice when the approved article is published or later unpublished (B26) (Q19). |
| NOTIF-E10 Success story submitted / reviewed | Representative submits a story; a moderator reviews it through the submission workflow | Moderators (new item); representative (outcome) | Outcome: **List** (interpretation of DEC-082, as E09) | FR-HBK-016, FR-HBK-018; DEC-061, DEC-082 | As E04 / E05. (FR-HBK-016 cites "FR-SUB-022 to FR-SUB-024" for the workflow; FR-SUB-022 is the difficulty-report rule — see §5.) |
| NOTIF-E11 Help offer submitted / moderated | Representative writes or edits an offer (FR-HELP-001, FR-HELP-003) | Moderators (new item); representative (outcome) | Outcome: **List** (interpretation of DEC-082) | FR-HELP-002, FR-HELP-003; DEC-088, DEC-082 | As E04 / E05. |
| NOTIF-E12 New feedback report | Anyone submits a report (FR-FBK-001) | **Moderators** (publication check); operators once published (triage, FR-FBK-019) | — | FR-FBK-008, FR-FBK-019; `D1:L0101`, `D1:L0119`; DEC-069; FBK §8.8 | Immediate vs queue vs digest; volume from anonymous visitors (rate limit FR-FBK-030); operators notified on publication or only see the board (Q08, Q09, Q20). |
| NOTIF-E13 Report rejected, with reason | A moderator rejects a report (FR-FBK-008) | Submitter **who left an email** (visitor) or **has an account** | Visitor: **email** (their only channel, FR-FBK-004); account holder: — ("receives the reason") | FR-FBK-010 (Should, New); DEC-067 | Channel for account holders ("My reports" / List / email); content (which community standard); can they correct and resubmit? (Q12, Q20). |
| NOTIF-E14 Private reply from operators | An operator replies privately to a report's submitter | Submitter | Visitor who left an email: **email**; signed-in user: **"My reports"** + **List** ("replies to My reports") | FR-FBK-021, FR-FBK-024; DEC-073, DEC-082; `D1:L0121`, `D1:L0124` | Email copy to signed-in users; can a visitor answer the email (reply-to, two-way)?; sender; visitor email deleted when the report is closed (FR-FBK-004) → the closing reply must go out first (Q06, Q12). |
| NOTIF-E15 Report status / progress-summary change | Operator changes status (received → forwarded → in progress → resolved / cannot be resolved now) or the summary; "facts checked" label (FR-FBK-009) | Submitter (and, by publication, everyone) | Public status and summary on the board; status visible in "My reports" (pull) | FR-FBK-020, FR-FBK-024, FR-FBK-009; DEC-073 | Whether a status change notifies the submitter at all — DEC-082 lists only "replies" (Q20). |
| NOTIF-E16 Operator connection request (Need / Support) | An operator contacts users who chose *Need* or *Support* on a report | Those general users | **List** ("operators' connection requests") | FR-FBK-018, FR-FBK-017; DEC-071, DEC-072, DEC-082; `D1:L0115` | Email; how the user answers (accept / decline in the list?); operator told of the answer; what contact detail is exchanged once both agree, and through which channel; expiry (Q21). |
| NOTIF-E17 Published report flagged | A reader flags a published report | Moderators | — | FR-FBK-030 (Should, New) | Channel; immediate or threshold of flags (Q20). |
| NOTIF-E18 Contact-form message | Someone sends the private contact form (website problem, school wishing to take part, general question) | **Staff** (role not named); a school request may lead to an administrator's invitation (E02) | — ; the form asks for "an email address for the reply" | FR-FBK-027, FR-FBK-028; FR-HOME-009; DEC-059, DEC-068 | Which role receives which type; acknowledgment of receipt; is the reply sent from the platform or from a staff mailbox; retention (→ `NFR`) (Q06, Q08). |
| NOTIF-E19 Air-quality alert — dashboard | Nearest station of the user's linked school reaches level 4 (≥ 151) or level 6 (≥ 301) of its index, at an hourly update between 06:00 and 18:00 Hanoi time; one alert per crossing; none on out-of-date data; US AQI included | **General user with a linked school** (any role); none without a linked school (DEC-075) | **Dashboard banner** + **List** ("alerts") | FR-DASH-016, FR-DASH-018, FR-DASH-019, FR-DASH-020, FR-DASH-006; DEC-080, DEC-082, DEC-075; `D3:L0100` | Banner dismissible / until when; "back to normal"; meaning of "one alert per crossing" when the level drops and rises again within the day (Q23). |
| NOTIF-E20 Air-quality alert — email | Same as E19 | Same, **only if opted in** | **Email**, opt-in, switchable off at any time | FR-DASH-017; DEC-080; `CON-001` | Where the setting lives (prototype "Manage Alerts"); consent record; unsubscribe link; daily maximum; content labels and attribution (§3 D10, D11); late or failed sends outside 06:00–18:00 (Q03–Q05, Q11, Q23). |
| NOTIF-E21 Public pollution banner (home) | Headline station at level 4 of its index or worse; not on out-of-date data | Everyone (public) | **Home banner** | FR-HOME-014; DEC-057 | Not a per-account notification; listed for completeness. Same wording as the alert? (Q23). |
| NOTIF-E22 New help request | A representative sends a request on a verified group of another school | **Receiving school representative** | — (FR-HELP-015 says "notified"; DEC-082's list does not name this event) | FR-HELP-015 (Should, New), FR-HELP-005, FR-HELP-006 | List and/or email; content (requesting school, group, note in Vietnamese or English, DEC-074); reminder before 14 days (Q22). |
| NOTIF-E23 Help-request outcome | Receiving representative accepts or refuses (optional reason) | **Requesting school representative** | **List** ("help-request outcomes"); "My school" lists states (FR-HELP-014) | FR-HELP-008, FR-HELP-015, FR-HELP-014; DEC-082, DEC-083, DEC-084 | Email as well? (Q22). |
| NOTIF-E24 Email exchange on acceptance | A request is accepted | **Both** representatives (each receives the other's account email) | — ("receives") | FR-HELP-009; DEC-085; `D1:L0128` | Delivered in the list, by email, or shown in "My school"; recorded consent (DEC-085) (Q22). |
| NOTIF-E25 Help-request escalation | Requester uses "Ask the operators" after 14 days without answer | **Operators** | — | FR-HELP-011, FR-HELP-015, FR-HELP-016; DEC-086; `D1:L0133` | Which operator(s); requester told of the escalation outcome (it is recorded) (Q08, Q22). |
| NOTIF-E26 Operator's reminder to a school | An operator handles an escalation | Receiving school representative | — ("an operator reminds the school") | FR-HELP-011; DEC-086 | Through the platform (list / email) or outside it (phone, the school's general email, DEC-026)? (Q22, Q29). |
| NOTIF-E27 Live-demonstration flows | A live demonstration runs E04–E26 with test accounts on real schools | Test accounts (FR-ACC-032) | As each event above | FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HBK-019, FR-DASH-024, FR-HELP-018; DEC-025, DEC-089 | Are emails really sent? to which addresses? Notifications deleted with the session data? Labelled sample? (Q13). |

### 1b. Events in agreed requirements for which no notification is decided

Candidate events only; each one goes to §4.

| Event | Trigger (agreed FR) | Possible recipient | Refs |
|---|---|---|---|
| NOTIF-B01 Staff role granted / removed | Administrator grants or removes editor, moderator, operator, administrator (FR-ACC-017) | The person | ACC Q20 (`ACC_candidates.md`); Q18 |
| NOTIF-B02 Representative role removed | FR-ACC-026 | Former representative | Q18 |
| NOTIF-B03 Invitation accepted / expired | FR-ACC-022 | Inviting administrator | Q18 |
| NOTIF-B04 Account suspended / reinstated | FR-ACC-030 | The person | Q18, Q32 |
| NOTIF-B05 Account deleted (by admin, or self — confirmation) | FR-ACC-029, FR-ACC-030 | The person | Q18 |
| NOTIF-B06 Password changed | FR-ACC-014 | Account holder (security confirmation) | Q18 |
| NOTIF-B07 Linked school deactivated | FR-SCH-011 | Users linked to it (lose school content and alerts, DEC-075); its representative | Q18 |
| NOTIF-B08 Solution group retired while items are pending | FR-SUB-002 | Representatives with pending items | Q19 |
| NOTIF-B09 Submission withdrawn | FR-SUB-010 | Moderators | Q19 |
| NOTIF-B10 Difficulty-report follow-up state changed | FR-SUB-021 | School representative? | Q19 |
| NOTIF-B11 Report published | FR-FBK-008 | Submitter | Q20 |
| NOTIF-B12 Report assigned to an operator | FR-FBK-019 | That operator | Q08, Q20 |
| NOTIF-B13 First-reply target (7 days) approaching / missed | FR-FBK-022, FR-FBK-023 | Operators | Q20 |
| NOTIF-B14 Report featured in home highlights | FR-HOME-020 | Submitter? | Q20 |
| NOTIF-B15 Need / Support user answers a connection request; both agree | FR-FBK-018 | Operator; the two users (contact exchange) | Q21 |
| NOTIF-B16 Help request withdrawn | FR-HELP-010 | Receiving representative | Q22 |
| NOTIF-B17 14 days without answer | FR-HELP-011 | Requester ("you can ask the operators"); receiver (reminder) | Q22 |
| NOTIF-B18 Help request expired (30 days) | FR-HELP-012 | Requester and receiver | Q22 |
| NOTIF-B19 New representative inherits pending requests and offers | FR-HELP-013 | New representative | Q22 |
| NOTIF-B20 New help offer on a group another school has not implemented | FR-HELP-001 | Other schools | HELP Q11; DEC-083 (no automatic matching) makes this unlikely |
| NOTIF-B21 Handbook article from a representative unpublished | FR-HBK-006 | Representative | Q19 |
| NOTIF-B22 "Follow" a school's story or a solution group | `D2:L0021` (A) — no FR | Followers | NOTIF-C09; Q28 |
| NOTIF-B23 Daily recommendation ready at 06:00 | FR-DASH-011 | General users | Shown on the dashboard only; a daily email digest is nowhere stated (Q09) |
| NOTIF-B24 Air quality back below the threshold | FR-DASH-018 | Alerted users | DASH Q12; Q23 |
| NOTIF-B25 Air-quality feed stale or failing; email delivery failing | FR-AQ-020, FR-AQ-021 | Administrators | Operational → `ADM` / `NFR`; Q33 |

---

## 2. Source candidates

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| NOTIF-C01 | Earliest draft: 3 main pages, with login and receiving notifications per account ("nhận thông báo theo tài khoản"). | `D2:L0001` (A); A2 `D2A-003` | Consistent with DEC-082 | **Part A only.** Content and channel unspecified (A2 §8 #21: triggers not stated). |
| NOTIF-C02 | The website has account login (school – website management board – public users) and an **automatic per-account notification system**. | `D2:L0296` (baseline), `D2:L0087` (B) | Consistent with DEC-082 | Baseline. No channel, no trigger. = ACC-C52, DASH-C54, SUB-C86, FBK-C20, HELP-C60. |
| NOTIF-C03 | The automatic per-account notifications are sent "**by email or messages, ..**" ("bằng email hoặc tin nhắn,.."). | `D1:L0025`; A1 `D1-025`; A3 §3 row 5, R7, §8 #12 | No decision yet | **D1-only, unshaded** (A3 §2; see shading discrepancy above). Open-ended list (",.."). "Tin nhắn" = SMS, in-app message or chat app — unclear (A3 #12). Email is decided only for specific events (E01–E03, E13, E14, E20). Q01, Q15. |
| NOTIF-C04 | Student dashboard: users follow their notifications ("theo dõi các thông báo") and the daily air-pollution indices of their linked school, plus the measures proposed by the school and the system. | `D1:L0028`; A1 `D1-029`; A3 §3 row 8 | Consistent with DEC-082 | **D1 proposal.** DEC-082 rationale cites this line. "Daily indices" superseded by DEC-009 (hourly). = DASH-C53. |
| NOTIF-C05 | After a school sends a progress update, **admin receives a notification** and must click to approve before the information is published. | `D1:L0080` = `D2:L0347` (baseline), `D2:L0133` (B); A1 `D1-072`, §5 W1 step 6 | Consistent with DEC-015 | The only staff trigger stated in any source. Reviewer = *moderator* (DEC-015). Channel unstated. → E04. = SUB-C58, ACC-C40, MAP-C07. |
| NOTIF-C06 | School dashboard: schools can follow ("theo dõi"), update and propose the status of their measures and results (also: list of linked students). | `D1:L0029`; A1 §3.6 | Consistent with DEC-040 | **D1 proposal.** "Follow" = tracking in "My school" (FR-MAP-027), not push. Linked-students list `Rejected` by DEC-011 → no notification may tell a school who linked it (§3 D03). |
| NOTIF-C07 | After signing in with the school account, the site shows the number of updates sent, their approval status and the updates not yet approved; approval is by the operations board. | `D2:L0409–L0411` (baseline) | Consistent with DEC-029 | Pull-style tracking: no notification of outcome is stated (A1 §8 #21; SUB Q20). Approver = moderator (DEC-015). → E05. |
| NOTIF-C08 | Management-board page: boards monitor the whole system and review "in rotation" (luân phiên) user opinions and schools' proposals before publishing. | `D1:L0030`; A1 `D1-034`, §8 #9 | Consistent with DEC-015 | **D1 proposal.** Relevant to staff routing (all vs rotation vs assigned). "In rotation" → `ADM` (ACC §1.9). Q08. |
| NOTIF-C09 | For each solution group there is a function to click and **follow** ("ấn và theo dõi") the story or achievement of any school that implemented it. | `D2:L0021` (A); A2 `D2A-025`, §8 #17 | No decision yet | **Part A only.** "Theo dõi" = view or subscribe. If subscribe → a subscription notification (B22). = HBK-C58, MAP-C48. Q28. |
| NOTIF-C10 | Research-team recommendations combined with the school situation give a daily recommendation per school, regarded as an "indirect official notice" ("thông báo chính thức gián tiếp") schools may follow without further permission. | `D2:L0064` (A); A2 `D2A-083`, §8 #19 | Superseded by DEC-003 | **Part A only.** Not a notification channel; A2: "link to per-account notifications (L0001) is plausible but not stated". Recommendations are reference only (FR-DASH-015). |
| NOTIF-C11 | When a report does not break community standards, the operations board publishes it at the top of Page 4, contacts the relevant agencies or resources and **replies quickly**. | `D1:L0101` = `D2:L0367` (baseline), `D2:L0153` (B) | Consistent with DEC-073 | "Quickly" → 7-day first-reply target (FR-FBK-022). Reminder to staff not stated (B13). |
| NOTIF-C12 | As soon as a report arrives, operators aggregate and verify it, classify it and forward it to the relevant groups. | `D1:L0119` = `D2:L0384` (baseline), `D2:L0167` (B); A1 `D1-103` | Consistent with DEC-015 | Implies staff learn of new reports at once (E12); channel unstated. |
| NOTIF-C13 | For issues that cannot be solved at once, the user **must receive a reply** confirming the issue is known, which unit it was sent to and the plan, with a time estimate. | `D1:L0121` = `D2:L0386` (baseline), `D2:L0169` (B); A1 `D1-106` | Consistent with DEC-073 | → E14. Channel to visitors: email if left (DEC-067). |
| NOTIF-C14 | Replies sent privately to the user are also summarised publicly on Page 4. | `D1:L0124` = `D2:L0389` (baseline); `D2:L0172` (B: "in the comments") | Consistent with DEC-073 | Private reply + public progress summary (FR-FBK-020, FR-FBK-021). Whether a summary update notifies the submitter: Q20. |
| NOTIF-C15 | A signed-in user who sees an interesting solution can request the representative's email, explaining the reason in a note; the representative may agree or not; after a time without contact the user may contact the operations board through Page 4; operators can only help send the request, not force the school. | `D1:L0133` = `D2:L0398` (baseline), `D2:L0181` (B); A1 `D1-120`, `D1-228`, W2 | Superseded by DEC-084 | Requester = representative only (DEC-084); escalation private, after 14 days (DEC-086). A1 W2: "not specified: how the school is notified of the request … or whether the requester is notified of a refusal". → E22–E26. |
| NOTIF-C16 | The school-account user may accept to show their email to a requester who wants support. | `D1:L0128` = `D2:L0393` (baseline), `D2:L0176` (B); A1 `D1-114` | Consistent with DEC-085 | Made symmetric by DEC-085 (both emails). The disclosure is itself a delivered message (E24). |
| NOTIF-C17 | A user can ask for support by clicking the published email of the school's person in charge; email obfuscation against spam may come later; only Student accounts can ask, and only for a School account's email; a school that did well should not have to receive many similar emails (rationale for the handbook). | `D1:L0089–L0091` = `D2:L0356–L0358` (baseline), `D2:L0142–L0144` (B); A1 `D1-075`–`D1-079` | Superseded by DEC-085 | "Published email" replaced (DEC-026, DEC-085). L0091 is context for **email load / rate limits** on schools (FR-HELP-007 limits requests). |
| NOTIF-C18 | Difficulty information helps the management board and the research team contact the school proactively to support it, not to inspect. | `D1:L0172` = `D2:L0437` (baseline) | Consistent with DEC-031 | Operators follow up (FR-SUB-021, FR-SUB-022 → E08). Contact channel with the school unstated. |
| NOTIF-C19 | The website includes login, data updates, content approval, an interactive map, a feedback system **and notifications**; infrastructure needs are not small. | `D1:L0201` = `D2:L0466` (baseline); A1 `D1-175` | No decision yet | Cost / infrastructure context → `NFR`. = DASH-C58. |
| NOTIF-C20 | Maintaining the platform, field verification, surveys, **operating the notification system** and data security exceed a student team's finances. | `D2:L0254` (B); A3 §5 row L0254, #26 | No decision yet | **Part B only** (D1's list drops it). Cost context for paid channels (SMS, Zalo — A6 Item 7). Q15, Q27. |
| NOTIF-C21 | Daily recommendations: a cron job runs every day at 6:00 AM, collects current AQI and forecast, generates recommendations for all schools and **sends notifications when the AQI exceeds a threshold**. | `D3:L0097–L0100` (Priority 3); A4 `D3-086`–`D3-089`, §5, §8 | Consistent with DEC-080 | DEC-080 sets thresholds (≥ 151, ≥ 301), hourly checks 06:00–18:00, banner + opt-in email; forecast input superseded (DEC-009, FR-AQ-024). A4: channel, recipients, opt-in unspecified. → E19, E20. = AQ-C78. |
| NOTIF-C22 | Admin KPI: number of submissions awaiting review. | `D3:L0128`; A4 | No decision yet | → `ADM`. A pending count is an alternative or complement to per-item staff notifications (Q09). |
| NOTIF-C23 | Loose note: "help offer: the school leaves an email to help". | `D3:L0135`; A4 §1, §8 | Superseded by DEC-085 | Emails are exchanged only on acceptance. |
| NOTIF-C24 | AI-powered insights: predictive air-quality alerts customised by facility type and occupancy patterns. | `D4:L0036`; A5 `D4-043`, #8, #12 | Superseded by DEC-004 | AI insights = M8 `Won't`; facilities `Deferred` (DEC-001); forecasting `Deferred` (DEC-009); no forecast-based alert (FR-DASH-023). |
| NOTIF-C25 | Web **and mobile** interfaces with facility-specific dashboards. | `D4:L0060`; A5 | No decision yet | A native mobile app is not decided anywhere (DEC-004 lists modules, not platforms); relevant to "via a mobile app" (C27). Q16. |
| NOTIF-C26 | Open question: which user types exist, and roughly how many units (users) will **receive notifications** or share information from the system? | `D4:L0089`; A5 `D4-089`, Q5 | No decision yet | **D4 only.** User types closed by DEC-010/DEC-015. Volume → `NFR` (ACC §1.9 moved "expected number of users"). Q27. |
| NOTIF-C27 | Open question: **notification channel — email, Zalo, phone, or a mobile app?** | `D4:L0091`; A5 `D4-091`, Q7, §11 | No decision yet | **D4 only.** Email decided for some events only. Zalo needs a verified OA and paid package (A6 Item 7). "Phone" = SMS or calls? Q01, Q15, Q16. |
| NOTIF-C28 | Prototype: dismissible alert banner "Air Quality Alert: Unhealthy (AQI: 156) · AI-Enhanced · … Schools should consider keeping students indoors during breaks and physical education classes. Updated 30 minutes ago". | v0 prototype (`D4:L0003` link); A5 §9 | Superseded by DEC-004 | **Prototype only.** "AI-Enhanced" `Won't`; unlabelled index (FR-AQ-003); banner idea kept by DEC-057 (home) and DEC-080 (dashboard). = DASH-C76. Dismissal: Q23. |
| NOTIF-C29 | Prototype: "Smart Alerts — Manage Alerts" card; "Set Up Facility-Specific Alerts" button; `/alerts` returns 404. | v0 prototype; A5 §9 | Consistent with DEC-080 | **Prototype only.** Suggests user-managed alert settings — matches the opt-in email switch (FR-DASH-017); "facility-specific" `Deferred` (DEC-001). = DASH-C77, AQ-C98, HOME-C71. Q03. |
| NOTIF-C30 | Prototype: after registration "Your account is now pending approval … within 24 hours. You'll receive an **email notification** once your account is approved." | v0 prototype `/register`; A5 §9, summary #4 | Superseded by DEC-018 | **Prototype only.** Staff approval `Rejected`; replaced by email verification (E01). = ACC-C60. |
| NOTIF-C31 | Prototype: `/login` has "Forgot password?" (link returns 404). | v0 prototype `/login`; A5 §9 | No decision yet | **Prototype only.** Agreed as FR-ACC-014 (Should, New) → E03. |
| NOTIF-C32 | Personal information of general users (name, email, linked school, etc.) is never displayed and cannot be requested or looked up in any form. | `D1:L0127` = `D2:L0392` (baseline), `D2:L0175` (B); A1 `D1-112` | Consistent with DEC-011 | Binds notification content: no other user's data in any notification (§3 D02). |
| NOTIF-C33 | *(External fact-check, not a source statement.)* SMS needs a registered brandname (fee + per-message cost); Zalo needs a verified OA, a paid package for OpenAPI from 01/06/2026 (2.5 M or 6 M VND/yr) and pre-approved, per-message-billed ZNS/ZBS templates with organisational verification; web push works on iOS only for home-screen web apps (iOS 16.4+); consent and spam rules apply to SMS / Zalo alerts. Implication: **MVP email + in-app + web push; Zalo OA/ZNS later under a legal entity (UNDP or a partner); SMS only if budgeted; requirements must name the sending entity and capture opt-in.** | `A6` Item 7, §2 row 7, §4 #10, §5 #8 | No decision yet | Recommendation, not decision. Only email + in-app (+ banner) are decided for given events; web push undecided (Q14); Zalo / SMS: Q15; sender: Q06; opt-in: Q03. |

Analysis notes used in §4 (not candidates): A1 §8 #21 ("notifications
underspecified … no notifications for: school on approval/rejection, school on
email request, requester on decision, Page 4 submitter on reply") — all four
are now covered by decisions or agreed FRs (E05, E22, E23, E14); A2 §8 #21;
A3 R7 ("clarify whether 'tin nhắn' means SMS or in-app"); A4 §5/§8 (threshold
alerts: recipients, channel, frequency, opt-in unspecified); A5 #12
(notifications central in D4's questions but only as AI alerts in the body).

---

## 3. Requirements implied by decisions but absent from the sources

| Cand | Statement | Versus decisions | Notes |
|---|---|---|---|
| NOTIF-D01 | Notification and email templates are written in English; proper names (schools, wards / communes, authorities, legal texts) keep their Vietnamese form; user-written text quoted in a notification (report title, help-request note, reason) is shown as written, possibly Vietnamese. | Implied by DEC-012 (not in sources) | With DEC-074; CON-006. V&S risk 1 (users read Vietnamese): Q31. |
| NOTIF-D02 | No notification or email reveals another user's personal information (display name, email, linked school); the only exceptions are the help-request acceptance (both representatives' account emails, DEC-085) and Need / Support connections after both agree (DEC-072). | Implied by DEC-011 (not in sources) | FR-ACC-011, FR-FBK-012. Source C32. Quoted user text may still contain personal data: Q26. |
| NOTIF-D03 | No notification to a school representative tells which users, or how many, linked that school. | Implied by DEC-011 (not in sources) | FR-ACC-027; source C06 (linked-students list rejected). |
| NOTIF-D04 | Notifications about difficulty reports, school-situation items and notes of *not yet implemented* groups go to staff and to the school concerned only — never to other users or schools, never public. | Implied by DEC-031 (not in sources) | With DEC-024; FR-SUB-015, FR-SUB-020, FR-SCH-019. |
| NOTIF-D05 | Staff notifications follow the staff roles: submissions, school-record and school-situation changes, success stories, help offers, new and flagged feedback reports → moderators; representatives' handbook articles → editors; difficulty reports, report follow-up, Need / Support connections, help escalations → operators; representative invitations and school participation requests → administrators. | Implied by DEC-015 (not in sources) | With DEC-060, DEC-066, DEC-068, DEC-059, DEC-086. **Inference** for the contact form ("staff"). All holders vs assigned: Q08. |
| NOTIF-D06 | A moderator is not notified of — or cannot act on — a review item from the school they represent. | Implied by FR-ACC-019 (agreed) | Conflict-of-interest rule; applies to E04, E06, E07, E10, E11. A person with several staff roles (FR-ACC-018) should not receive duplicate notices: Q08. |
| NOTIF-D07 | Before email verification, the only message sent to an address is the verification email; an invitation may be sent to an address that has no account yet. | Implied by DEC-018 (not in sources) | With DEC-016; FR-ACC-006, FR-ACC-022. **Inference**. |
| NOTIF-D08 | People under 16 have no account and therefore receive no account notifications or alerts; as visitors they may receive feedback emails only if they leave an address, which the form advises against. | Implied by DEC-013 (not in sources) | With DEC-067; FR-FBK-004; V&S risk 8. Consent for an under-16 visitor's email: Q05, Q12. |
| NOTIF-D09 | A visitor's email is used only for messages about that report (rejection reason, private replies) and is deleted when the report is closed; nothing is sent to it afterwards. | Implied by DEC-067 (not in sources) | FR-FBK-004, FR-FBK-010, FR-FBK-021. **Inference** on "only that report". Publication / status notices: Q12. |
| NOTIF-D10 | An alert (banner, list or email) showing an interim value states "US AQI — AQICN", never VN_AQI, and carries the attribution required by WAQI and the originating agency. | Implied by DEC-044 (not in sources) | With CON-002; FR-AQ-003, FR-AQ-006, FR-DASH-019. **Inference**: whether the AQICN terms require attribution inside an email is not verified (A6 Item 2 covers display) — Q23. |
| NOTIF-D11 | Alert texts use the health text of the value's index — VN_AQI advice labelled "Draft — not yet reviewed by experts", US EPA description for US AQI — and never present the platform as an authority or the alert as an official notice. | Implied by DEC-047 (not in sources) | With DEC-051, DEC-003; CON-007, CON-008; FR-DASH-015, FR-DASH-019. |
| NOTIF-D12 | Alert emails are sent only to users who opted in, and the user can switch them off at any time; the opt-in and its withdrawal are recorded. | Implied by DEC-080 (not in sources) | FR-DASH-017; CON-001. "Recorded" is an **inference** from CON-001 (consent); A6 Item 7 "capture opt-in". Q03–Q05. |
| NOTIF-D13 | No alert is produced from forecasts or from out-of-date data. | Implied by DEC-009 (not in sources) | Already FR-DASH-018, FR-DASH-023; listed for completeness, not to be repeated. |
| NOTIF-D14 | A review-outcome notification for *changes requested* or *rejected* gives (or links to) the moderator's reason. | Implied by DEC-029 (not in sources) | FR-SUB-024, FR-SUB-009. Whether the moderator is named: Q19. |
| NOTIF-D15 | Notifications about a school's items (review outcomes, help requests, operator reminders) go to its **current** representative; after a change of representative the former one stops receiving them and pending items notify the new one. | Implied by DEC-017 (not in sources) | FR-ACC-026, FR-ACC-028, FR-HELP-013. **Inference**. B19. |
| NOTIF-D16 | When an account is deleted, its notifications and notification settings are erased with the profile and nothing more is sent to its address. | Implied by DEC-021 (not in sources) | FR-ACC-031. Suspended accounts: Q32. Retention of notifications → `NFR` (DASH §9.8). |
| NOTIF-D17 | The sender of every message is "AirConnect Hanoi", presented as the independent project team; no message suggests it comes from UNDP, the Department of Education and Training or another authority until a mandate exists. | Implied by DEC-003 (not in sources) | With DEC-014; CON-004. A6 Item 7: "name the sending entity". Domain and legal sender: Q06. |
| NOTIF-D18 | In the demonstrator, notifications go only to test accounts; no message is sent to a real school, including its public general email address. | Implied by DEC-025 (not in sources) | With DEC-002, DEC-026; V&S §4.2 ("Users: test accounts only"); FR-ACC-032. **Inference**. Q13. |
| NOTIF-D19 | Notifications created during a live demonstration are deleted with the session data, and while they exist are labelled sample; emails already sent cannot be recalled. | Implied by DEC-025 (not in sources) | FR-SCH-025, FR-SCH-026, FR-SUB-034, FR-HELP-018; DEC-089. **Inference** ("everything created"). Q13. |
| NOTIF-D20 | The help-acceptance message containing the other representative's email reaches only the two representatives, and the acceptance (who, when) is recorded as the consent. | Implied by DEC-085 (not in sources) | FR-HELP-009; CON-001. |
| NOTIF-D21 | A connection request (Need / Support) carries no contact detail; contact details are exchanged only after both users agree, and the connection is recorded. | Implied by DEC-072 (not in sources) | FR-FBK-017, FR-FBK-018. Channel of the exchange: Q21. |
| NOTIF-D22 | Every list notification has a read / unread state. | Implied by DEC-082 (not in sources) | Already FR-DASH-020; for completeness. Badge on the existing bell icon, "mark all read", deep links: Q24. |
| NOTIF-D23 | A user without a linked school receives no air-quality alert of any channel. | Implied by DEC-075 (not in sources) | Already FR-DASH-006; for completeness. |
| NOTIF-D24 | An email-delivery service processes users' email addresses: it must be covered by the privacy notice and, if hosted abroad, by a cross-border transfer assessment. | Implied by CON-001 (not in sources) | A6 Item 8. **Inference** → `NFR`. Q07. |

---

## 4. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Channels in the first release.** Decided so far: dashboard list (DEC-082), dashboard banner (DEC-080), home banner (DEC-057), and email for E01–E03, E13 (visitors), E14 (visitors), E20 (opt-in). Is email the general second channel for every account event, or only for those? Is web push in (A6 recommends email + in-app + web push)? Anything else? | `D1:L0025`, `D2:L0296`, `D4:L0091`; A3 R7; A6 Item 7; C02, C03, C27, C33 |
| Q02 | **Email vs list only, per event.** Review outcomes (E05–E07, E09–E11), new help request (E22), help outcome (E23), email exchange (E24), connection request (E16), replies to signed-in users (E14), rejection to account holders (E13), all staff events (E04, E08, E12, E17, E18, E25). A matrix event × channel is needed. | DEC-082; FR-DASH-020; §1a |
| Q03 | **Categories and opt-in / opt-out.** Proposed split to confirm: *transactional* (verification, invitation, reset — always sent); *workflow* (reviews, replies, help, connections, staff work — default on, opt-out allowed?); *optional* (alert emails — opt-in, DEC-080). Per-category or per-channel settings? Where (dashboard settings; prototype "Manage Alerts")? Can staff opt out of staff notifications? | DEC-080; FR-DASH-017; C29; D12 |
| Q04 | **Unsubscribe.** A one-click unsubscribe link in every optional email (alerts) and in workflow emails? Working without signing in? Unsubscribe for visitors (no account)? Transactional emails without one? | FR-DASH-017; A6 Item 7 ("consent and spam rules"); whether Vietnamese anti-spam rules apply to email is **not verified** in A6 (only SMS / Zalo) |
| Q05 | **Consent records (CON-001).** Record date, channel, wording of each opt-in and its withdrawal? Consent of a visitor (possibly under 16) for the optional feedback email (DEC-067)? | CON-001; A6 Items 7, 8; D08, D12 |
| Q06 | **Sender identity and domain.** Sender name "AirConnect Hanoi" (DEC-014) as an independent team (DEC-003) — which legal entity or person is the sender? Which domain (not chosen)? A no-reply address or a reply-to staff mailbox for operator replies (E14) and contact-form answers (E18)? | A6 Item 7 ("name the sending entity"), §4 #10; DEC-003; D17 |
| Q07 | **Email provider and data location.** Which service; hosted in Vietnam or abroad (cross-border assessment, CON-001); sending limits; cost. → `NFR`. | A6 Item 8; `D2:L0254` (B); C19, C20; D24 |
| Q08 | **Staff routing.** For each staff event: all holders of the role, an assigned person (FR-FBK-019 assigns reports), or a rotation (`D1:L0030`, → `ADM`)? Who receives contact-form messages (FR-FBK-027 says "staff")? People with several roles (FR-ACC-018) — no duplicates? Conflict of interest (FR-ACC-019). | DEC-015; `D1:L0030`, `D1:L0080`, `D1:L0119`; C05, C08, C12; D05, D06; FBK Q36 |
| Q09 | **Immediate vs digest.** Immediate notice per item, a daily digest (staff: pending items, cf. KPI `D3:L0128`; users: replies), or a pending count only? Any daily summary email for users (daily recommendation, B23)? Load on schools (`D1:L0091`). | C17, C22; B23 |
| Q10 | **Quiet hours.** Alerts are limited to 06:00–18:00 Hanoi time (DEC-080). Do other emails (staff, workflow) respect quiet hours or weekends / school holidays? | DEC-080; DASH Q07, Q10 |
| Q11 | **Delivery failures.** Bounces and invalid addresses (visitor typos), retries, resending verification / invitation, logging of what was sent, an administrator view of failures; an alert whose send fails or is delayed past 18:00 — drop or send late? | FR-DASH-018; B25 |
| Q12 | **Visitor emails.** Beyond rejection reason (E13) and private replies (E14): acknowledgment of receipt, publication notice (B11), status changes (E15)? Can the visitor reply? What is the final message before the address is deleted at closure (FR-FBK-004)? | DEC-067, DEC-073; FR-FBK-004, FR-FBK-010, FR-FBK-021; D08, D09; FBK Q16 |
| Q13 | **Demonstrator behaviour.** Are emails actually sent in the demonstrator and during live demonstrations? To team-controlled test addresses only, or to partner reviewers' real addresses (how reviewers sign in is *to be specified*, FR-ACC-032)? A mail-capture / preview mode instead of real sending? Notifications deleted and labelled sample (D19)? Guarantee that no real school's public email is contacted (D18). | DEC-002, DEC-025, DEC-089; FR-ACC-032, FR-SCH-025, FR-SCH-026; V&S §4.2; D18, D19 |
| Q14 | **Web push.** In the first release or later? Only for alerts or for all events? Permission prompt and consent; iOS limitation (home-screen web apps, 16.4+). | A6 Item 7; C33 |
| Q15 | **Zalo / SMS later.** Record as `Deferred` until a legal entity (UNDP or a partner), budget, approved templates and opt-in exist? What did "tin nhắn" (`D1:L0025`) and "điện thoại" (`D4:L0091`) mean — SMS, phone calls, in-app messages? | `D1:L0025`, `D4:L0091`, `D2:L0254` (B); A3 #12; A6 Item 7; C03, C20, C27, C33 |
| Q16 | **Mobile app.** Is a native mobile app (and its push notifications) out of scope for the first release? No decision covers it. | `D4:L0060`, `D4:L0091`; C25, C27 |
| Q17 | **Link lifetimes and single use.** Verification, invitation and reset links: validity period, single use, invalidation when a new one is sent (→ `NFR` security?). | FR-ACC-006, FR-ACC-014, FR-ACC-021, FR-ACC-022 |
| Q18 | **Account and role notifications.** Notify: staff role granted / removed (B01), representative role removed (B02), invitation accepted / expired to the administrator (B03), suspension / reinstatement (B04), deletion confirmation (B05), password changed (B06), linked school deactivated (B07)? Welcome after verification? | FR-ACC-017, FR-ACC-022, FR-ACC-026, FR-ACC-029, FR-ACC-030, FR-SCH-011; ACC Q20 |
| Q19 | **Review notifications.** Does DEC-082 "review outcomes" cover handbook articles (editor review), success stories and help offers, as well as submissions, school-record and school-situation changes? One notification per group or per submission (DEC-028)? Reason included (D14)? Moderator named? Notify on withdrawal (B09), retired group (B08), difficulty follow-up (B10), article unpublished (B21)? | DEC-028, DEC-029, DEC-061, DEC-066, DEC-082, DEC-088; FR-SUB-009; SUB Q20; HBK Q19 |
| Q20 | **Feedback notifications.** New report to moderators (E12) and operators; flagged report (E17); publication (B11); status / summary changes and "facts checked" (E15); assignment (B12); 7-day reminders to operators (B13); featured on the home (B14)? | FR-FBK-008–FR-FBK-024, FR-FBK-030; DEC-069, DEC-073; FBK Q16, Q36 |
| Q21 | **Need / Support connections.** How a user answers a connection request; operator told of answers (B15); what contact detail is exchanged once both agree (account email?) and through which channel; expiry of an unanswered request. | DEC-072; FR-FBK-018; D21 |
| Q22 | **Help-request notifications.** New request to the receiving representative — list and/or email (E22; not in DEC-082's list); how the emails are delivered on acceptance (E24); "you can now ask the operators" at 14 days (B17); expiry at 30 days (B18); withdrawal (B16); escalation routing (E25); how an operator's reminder reaches the school (E26); the requester told of the escalation outcome; new representative (B19). | DEC-082, DEC-085, DEC-086; FR-HELP-008–FR-HELP-016; HELP Q11 |
| Q23 | **Remaining alert details.** "Back to normal" message (B24); maximum alerts per day; banner dismissal and duration; behaviour when the level falls and rises again the same day; same text as the home banner; attribution and index label inside the email (D10); alerts for staff roles (they are general users too, FR-ACC-016). | DEC-057, DEC-080; FR-DASH-016–FR-DASH-019; DASH Q12, Q14; AQ Q14 |
| Q24 | **Notification list behaviour.** Badge count on the bell (existing decorative icon), "mark all read", deep links (signing in when opened from an email), pagination, how long items stay (retention → `NFR`); do staff events appear in the same list or in a staff inbox (`ADM`)? | DEC-082; FR-DASH-020; DASH §9.8; FBK Q36 |
| Q25 | **Rate limits.** Caps on verification resends, reset requests, invitations, alert emails per user per day, and messages to a school (help requests already limited, FR-HELP-007); protection against using the platform to mail-bomb an address (reset / verification to someone else's email). | FR-FBK-030, FR-HELP-007; `D1:L0091`; C17; existing Redis throttler (API only) |
| Q26 | **Personal data in message content.** Quote user-written text (report title, description, help note, reasons) in emails, or send a short notice with a link? Staff emails with full report text leave the platform. | DEC-011; FR-SUB-023, FR-FBK-005, FR-HELP-006; D02 |
| Q27 | **Volume and cost.** Expected number of recipients and messages (sizing, provider tier, cost) → `NFR`. | `D4:L0089`, `D2:L0254` (B), `D1:L0201`; C19, C20, C26 |
| Q28 | **Subscriptions.** Should users be able to "follow" a solution group, a school or new success stories and be notified (`D2:L0021` "theo dõi", Part A)? | C09; B22; HBK Q19; MAP Q12 |
| Q29 | **School general email.** The school's public general email (DEC-026) is never a notification recipient — or may operators use it for reminders (E26) or difficulty follow-up (E08)? | DEC-026; FR-SCH-022; D18 |
| Q30 | **Change of account email.** No FR lets a user change their email; if allowed: re-verification of the new address, notice to the old one. | FR-ACC-007, FR-ACC-009 |
| Q31 | **Language of messages.** English only (DEC-012), or a Vietnamese line for visitors who wrote in Vietnamese (DEC-074, V&S risk 1)? Revisiting needs a new decision. | DEC-012, DEC-074; D01 |
| Q32 | **Suspended accounts.** Do they still receive alerts or workflow emails? Pending items of a suspended representative? | FR-ACC-030; D16 |
| Q33 | **Operational notices to administrators.** Air-quality feed stale or failing, email delivery failing (B25) → `ADM` / `NFR`. | FR-AQ-020, FR-AQ-021 |

---

## 5. Coverage note

**Decision and product documents read:** `requirements-register.md` v0.1
(areas 1–10 in full, incl. every "not carried over" and "Questions moved to
other areas" table; the nine NOTIF-bound rows are listed at the top);
`decision-log.md` v0.3 (index, ISS-010–014, DEC-001–DEC-089; in full
DEC-002, 003, 010–026, 040, 057, 059–089); `glossary.md` v1.4 (all; esp.
*alert*, *staff*, *editor*, *moderator*, *operator*, *administrator*, *review
state*, *help request*, *sample data*); `vision-and-scope.md` v1.4 (header,
§2.2 SC-1–SC-5, §4.1–§4.4, §5 CON-001–CON-008, §6 ASM, §7 risks); format
example `sources/register/HELP_candidates.md` (§§1–5); NOTIF-tagged rows of
`ACC_candidates.md` (C40, C52, C60, Q20), `SUB_candidates.md` (C58, C86, Q20),
`MAP_candidates.md` (C07, C48, Q12), `AQ_candidates.md` (C42, C78, C98,
Q14), `HOME_candidates.md` (C71, Q22), `HBK_candidates.md` (C58, Q19),
`FBK_candidates.md` (C20, C24, C41, C45, C51, D10–D19, Q16, Q18, Q36),
`DASH_candidates.md` (C53–C58, C70, C76, C77, D01–D24, Q07–Q15),
`HELP_candidates.md` (C60, D07, Q11).

**Extractions opened (lines actually read):** `D1_proposal_latest.txt`
L0012, L0025–L0033, L0080, L0089–L0091, L0095, L0101, L0115, L0119, L0121, L0122,
L0124, L0127–L0129, L0133–L0138, L0141, L0153, L0172, L0179, L0201, L0203
(plus every keyword hit); `D2_proposal_drafts.txt` L0001, L0021, L0022,
L0064, L0076, L0087, L0133, L0142–L0144, L0148, L0175–L0177, L0181, L0186,
L0188, L0254, L0285, L0296, L0347, L0356–L0358, L0362, L0384, L0386–L0389,
L0392–L0394, L0398, L0406, L0408–L0413, L0466, L0561; `D3_data_web.txt`
L0036, L0092–L0101, L0127–L0135; `D4_ai_platform.txt` L0027–L0064,
L0083–L0093. Keyword searches (all four files): thông báo, email, tin nhắn,
cảnh báo, nhắc, liên hệ, theo dõi, Zalo, SMS, notif, alert, push, mobile,
channel, message.

**Analysis reports, sections read:** A1 catalog `D1-025`, `D1-029`, `D1-072`,
`D1-075`–`D1-079`, `D1-112`, `D1-114`, `D1-120`, `D1-175`, `D1-228`, §3.6, §4
roles, §5 W1–W2, §6 entities, §8 #6, #20, #21; A2 `D2A-003`, `D2A-025`,
`D2A-083`, §8 #17, #19, #21; A3 §2 (highlight layer), §3 rows 5, 8, §5 rows
L0199–L0205 / L0254, §7 R7, §8 #12; A4 §1, `D3-086`–`D3-089`, §5, §8; A5
`D4-043`, `D4-089`, `D4-091`, Q5, Q7, §9 (prototype), #8, #10, #12, glossary;
A6 §2 rows 2, 7, 8a, 8c, Item 7 (full), Item 8, §4 #10, §5 #2, #8.

**Keyword hits deliberately not turned into candidates:** `D1:L0012` /
`D2:L0076` / `D2:L0285` ("thông báo tức thời" = schools' own ad-hoc notices,
context of the problem); `D1:L0119`–`L0122` "liên hệ" (operators contacting
agencies — off-platform, covered by `FBK`); `D1:L0179` (schools contact each
other themselves — `HELP`); `D1:L0203` (calls, interviews, field visits —
off-platform verification, FR-SUB-032); `D2:L0022` (A, verification by phone
— same); `D3:L0036` (school email field — FR-SCH-001); `D1:L0141`,
`D2:L0186`, `D2:L0406` (same email on two portals — `ACC`, DEC-010);
`D2:L0561` ("theo dõi" = monitor platform usage — `ADM`); `D1:L0033` "tổng
hợp lại định kỳ" (periodic aggregation of feedback — `ADM`); A6 Item 2 /
DEC-050 (the team's one-off email to WAQI — a manual task, not a system
event, FR-AQ-007); A6 8a (72-hour breach notification to the authority —
`NFR`).

**Observations for the product owner (no action taken):**
1. Shading of `D1:L0025` "bằng email hoặc tin nhắn": A3 §2 says unshaded;
   the brief and ACC-C52 say yellow.
2. `glossary.md` v1.4 *alert* still says "Thresholds and channels *to be
   specified*", although DEC-080 fixed the thresholds and the dashboard / email
   channels — a glossary update candidate.
3. FR-HBK-016 cites "FR-SUB-022 to FR-SUB-024" as the submission workflow;
   FR-SUB-022 is the difficulty-report rule and the workflow rules are
   FR-SUB-024–FR-SUB-030 — probably a reference slip.
4. DEC-082's list does not include "new help request" for the receiving
   representative, while FR-HELP-015 (agreed, New) requires that they be
   notified — channel open (Q22).
5. A1 §8 #21's four missing notifications are now covered (E05, E14, E22,
   E23); what remains open is the channel for each.

**Counts:** 27 decided / implied events (E01–E27) + 25 events without a
decided notification (B01–B25); 33 source candidates (C01–C33, incl. 4
prototype-only and 1 external fact-check); 24 decision-implied (D01–D24;
D07, D09, D10, D12, D15, D18, D19, D24 rest on inference; D06 on an agreed
New FR); 33 open questions (Q01–Q33).
