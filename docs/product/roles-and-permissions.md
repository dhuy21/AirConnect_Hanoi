# Roles and permissions — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 2.0 | Product owner | 2026-11-27 |

**Changes in 2.0** (`DEC-181`): stepping down and deletion requests of suspended accounts are sent to the team's contact address or through the contact form, and requests received by email are entered by an administrator (rule 10, ACC rows, Q-18, Q-20; `DEC-171`); "in demonstrator mode" for switchable behaviour (rules 11–12, footnotes).

This document states who may do and see what on the platform. It is the basis
for the server-side permission checks and their tests: permissions are checked
on the server for every request (NFR-019). Built from
[`requirements-register.md`](requirements-register.md) v1.1 and
[`decision-log.md`](decision-log.md) (`DEC-135`…`DEC-156`); terms are used as
defined in [`glossary.md`](glossary.md).

## 1. Roles

| Role (column) | Meaning |
|---|---|
| Visitor | A person who is not signed in. |
| General user | A signed-in account with no other role; every role below keeps all general-user capabilities. |
| School representative | The one account that represents one participating school; acts for that school only. |
| Editor | Staff role: writes and publishes handbook and guidance content, reviews representatives' articles. |
| Moderator | Staff role: reviews school submissions and school items, moderates feedback reports. |
| Operator | Staff role: follows up feedback reports, difficulty reports and escalated help requests. |
| Administrator | Staff role: manages accounts, roles, schools, reference lists, demonstration sessions and the platform. |

## 2. General rules

1. **Exclusivity.** A duty given to one staff role is exclusive to that role unless a row names another role (`DEC-135`).
2. **No implicit administrator powers.** Administrators have no powers of other staff roles; an administrator who needs them grants themselves the role, which is logged in the audit log (`DEC-136`, FR-ADM-001).
3. **Several roles.** Roles add to general user; a person holding several roles has the union of their columns (FR-ACC-016, FR-ACC-018, `DEC-010`).
4. **Staff area.** Staff tools exist only in the Staff area, in a section per staff role held; staff-tool actions are `—` for Visitor, General user and School representative (FR-ADM-001, `DEC-102`).
5. **Granting roles.** Roles are granted to an account by an administrator only (FR-ACC-017, `DEC-010`).
6. **Representative scope.** The School-rep column always means *own school only*; a person represents at most one school and a school has at most one representative (FR-ACC-027, FR-ACC-025, `DEC-017`).
7. **Conflict of interest.** Nobody reviews, moderates or follows up items of the school they represent; an administrator who represents a school does not edit that school's record directly (moderator review instead); moderators and operators do not handle feedback reports whose related school is the one they represent (FR-ACC-019, FR-ADM-004, FR-ADM-005, FR-ADM-052, `DEC-138`).
8. **Self-actions.** Any staff member may give up their own staff role, except the last administrator; the last administrator cannot delete their own account; an administrator may grant themselves staff roles, logged; nobody requests or assigns the representative role to themselves (FR-ACC-020, FR-ACC-023, FR-ACC-033, `DEC-137`).
9. **Work queues.** Acting on an unassigned queue item takes it; a taken item can be acted on only by its assignee — other holders reassign it first (FR-ADM-003, FR-ADM-051, `DEC-152`).
10. **Suspended accounts.** A suspended account cannot sign in (it sees a suspension message), keeps its roles and published content, and may request deletion by writing to the team's contact address given in the privacy notice or through the contact form — a request received by email is entered by an administrator as a contact message, like data requests; reinstatement restores everything (FR-ACC-035, NFR-019, `DEC-151`, `DEC-171`).
11. **Test accounts, partner reviewers, online forms.** Administrators create and label test accounts; only staff mark items as *Sample*; partner reviewers hold labelled non-staff test accounts; in demonstrator mode, forms are limited to test accounts and allow-listed emails (NFR-001, `DEC-108`, `DEC-118`, FR-ACC-036, `DEC-153`).
12. **Demonstration sessions.** Inside a session every role keeps its matrix limits; only the test accounts chosen for the session see its data; in demonstrator mode the representative role exists only inside a session; the session log is read by administrators (FR-ADM-035, `DEC-115`, `DEC-146`).
13. **Privacy invariants.** No user sees another user's personal information, except the two consented email exchanges; reviewers and handlers are shown to schools and submitters by role name only; audit entries never contain Need / Support identities or visitor emails (FR-ACC-011, FR-NOTIF-040, FR-ADM-043, `DEC-142`).

## 3. Action matrix

**Legend.** `✓` allowed · `own` own school (representative) or own item (user) only · `—` not allowed · `inh` inherited general-user capability (follows the General-user cell) · `n/a` not applicable · superscript numbers = conditions listed under each area table.

### ACC — accounts, roles, access

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Public modules (home, map, school pages, handbook, feedback board) — read | ✓ | ✓ | inh | inh | inh | inh | inh | FR-ACC-001, FR-HOME-001, FR-HOME-003, NFR-001, DEC-118 |
| Account — register (self) | ✓¹ | n/a | n/a | n/a | n/a | n/a | n/a | FR-ACC-003–008, NFR-001, DEC-118 |
| Account — sign in (one sign-in for every role) | ✓² | n/a | n/a | n/a | n/a | n/a | n/a | FR-ACC-012, FR-ACC-006, FR-ACC-035, DEC-151 |
| Account — sign out | n/a | ✓ | inh | inh | inh | inh | inh | FR-ACC-013 |
| Password — reset through an email link | ✓ | ✓ | inh | inh | inh | inh | inh | FR-ACC-014, NFR-020 |
| Own password — change while signed in | n/a | ✓³ | inh | inh | inh | inh | inh | FR-ACC-034, FR-NOTIF-011, NFR-019, DEC-150 |
| Own account data (all fields) — view | n/a | ✓ | inh | inh | inh | inh | inh | FR-ACC-009, FR-ACC-034, DEC-150 |
| Own display name — change | n/a | ✓ | inh | inh | inh | inh | inh | FR-ACC-034, DEC-150 |
| Own email — change | n/a | ✓⁴ | inh | inh | inh | inh | inh | FR-ACC-034, FR-ACC-006, FR-ACC-007, DEC-150 |
| Own linked school — set / change / remove | — | ✓ | inh | inh | inh | inh | inh | FR-ACC-010, FR-MAP-026, FR-DASH-007, FR-ACC-002 |
| Own account — delete | n/a | ✓ | inh | inh | inh | inh | inh⁵ | FR-ACC-029, FR-ACC-020, FR-ACC-033, DEC-137 |
| Own account while suspended — request deletion (contact address or contact form) | n/a | ✓ | inh | inh | inh | inh | inh | FR-ACC-035, DEC-151, DEC-171 |
| Other accounts — view account data | — | — | — | — | — | — | ✓⁶ | FR-ACC-011, FR-ACC-027, FR-ADM-022, DEC-135, DEC-140 |
| Accounts — search by email | — | — | — | — | — | — | ✓ | FR-ADM-022, DEC-135, DEC-140 |
| Staff roles — grant to another person | — | — | — | — | — | — | ✓ | FR-ACC-017, FR-ADM-021, DEC-010 |
| Staff role — grant to oneself | — | — | — | — | — | — | ✓⁷ | FR-ACC-033, FR-ADM-040, DEC-136, DEC-137 |
| Staff roles — remove from another person | — | — | — | — | — | — | ✓ | FR-ACC-017, FR-ADM-021, DEC-135 |
| Own staff role — give up | n/a | n/a | n/a | ✓ | ✓ | ✓ | ✓⁵ | FR-ACC-020, FR-ACC-033, DEC-137 |
| Administrator role — remove from the last remaining administrator | — | — | — | — | — | — | — | FR-ACC-020, DEC-137 |
| First administrator — create through the public interface | — | — | — | — | — | — | — | FR-ACC-020, NFR-026 |
| Representative — invite a person for a school (recorded confirmation of the person in charge) | — | — | — | — | — | — | ✓ | FR-ACC-021, FR-ACC-024, FR-ADM-026, DEC-016 |
| Representative invitation — resend / revoke | — | — | — | — | — | — | ✓ | FR-ADM-025, DEC-016 |
| Representative and invitation per school — view state | — | — | — | — | — | — | ✓ | FR-ADM-024, DEC-135 |
| Representative invitation — accept | ✓⁸ | ✓⁸ | — | inh⁸ | inh⁸ | inh⁸ | inh⁸ | FR-ACC-022, FR-ACC-025, FR-ACC-019 |
| Representative role — request or assign to oneself | — | — | — | — | — | — | — | FR-ACC-023, DEC-016 |
| Representative role — ask to step down (contact address or contact form) | — | — | own | — | — | — | — | FR-ACC-037, DEC-149, DEC-171 |
| Representative role — remove | — | — | — | — | — | — | ✓⁹ | FR-ACC-026, FR-ACC-037, DEC-135, DEC-149 |
| Another account — suspend / reinstate (reason recorded) | — | — | — | — | — | — | ✓¹⁰ | FR-ACC-030, FR-ACC-035, FR-ADM-021, FR-ADM-023, DEC-117, DEC-135, DEC-151 |
| Another account — delete (reason recorded) | — | — | — | — | — | — | ✓ | FR-ACC-030, FR-ADM-021, FR-ADM-023, DEC-021, DEC-135 |
| Test account — create and label | — | — | — | — | — | — | ✓ | FR-ACC-032, FR-ACC-036, FR-ACC-008, DEC-108, DEC-153 |

1. Age 16 or older (FR-ACC-004), email confirmed before use (FR-ACC-006); in demonstrator mode, test accounts only (NFR-001, DEC-118).
2. A suspended account cannot sign in; it sees a suspension message (FR-ACC-035, DEC-151).
3. Current password required (FR-ACC-034).
4. The new address is verified before it replaces the old one (FR-ACC-034, FR-ACC-006).
5. Not the last administrator: the last administrator can neither give up the administrator role nor delete their own account (FR-ACC-020, FR-ACC-033, DEC-137).
6. Email, display name, roles, linked school, creation date, last sign-in; age-confirmation and consent records only when answering a request about one's own data (FR-ADM-022, DEC-140).
7. Logged in the audit log (FR-ADM-040, DEC-136, DEC-137).
8. Only when invited for that school and not already representing a school (FR-ACC-021, FR-ACC-022, FR-ACC-025).
9. Access ends at once with the role; the next representative sees earlier items as "submitted by the school's representative", without the account (FR-ACC-037, NFR-019, DEC-149).
10. The suspended account keeps its roles and published content; reinstatement restores everything (FR-ACC-035, DEC-151).

### SCH — school records and school situation

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| School public information — view | ✓ | ✓ | inh | inh | inh | inh | inh | FR-SCH-021, FR-MAP-019, FR-MAP-020 |
| School record — create | — | — | — | — | — | — | ✓ | FR-SCH-011, DEC-022, DEC-135 |
| School record — edit directly, without review | — | — | — | — | — | — | ✓¹ | FR-SCH-013, FR-SCH-014, FR-ADM-029, FR-ADM-052, DEC-135, DEC-138 |
| School record — deactivate | — | — | — | — | — | — | ✓ | FR-SCH-011, DEC-135 |
| Schools — load from spreadsheet / add single schools | — | — | — | — | — | — | ✓ | FR-ADM-027, DEC-109, DEC-135 |
| School record — propose a change (incl. map pin) | — | — | own | — | — | — | — | FR-SCH-013, FR-SCH-015, FR-MAP-027, DEC-022 |
| School-record proposal — review | — | — | — | — | ✓² | — | — | FR-SCH-013, FR-SUB-028, FR-ACC-019, FR-ADM-004, DEC-135, DEC-136 |
| School situation — complete / change (sent for review) | — | — | own | — | — | — | — | FR-SCH-016–018, FR-MAP-027, DEC-139 |
| School situation — review a change | — | — | — | — | ✓² | — | — | FR-SCH-018, FR-SUB-028, FR-ADM-004, DEC-139 |
| School situation — view | — | — | own | — | ✓ | ✓ | — | FR-SCH-018, FR-SCH-019, FR-DASH-012, DEC-139 |

1. Not for the school the administrator represents: changes to it go through moderator review (FR-ADM-052, DEC-138).
2. Not for the school the moderator represents (FR-ACC-019, FR-ADM-004).

### SUB — submissions, difficulty reports, review

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Solution groups — add / rename / edit / retire | — | — | — | — | — | — | ✓ | FR-SUB-001, FR-SUB-002, FR-ADM-030, DEC-007, DEC-135 |
| Group status, completion score, last approved date — view | ✓ | ✓ | inh | inh | inh | inh | inh | FR-SUB-012, FR-SUB-016, FR-SUB-017 |
| Submission — send (one or more groups, optional notes) | — | — | own¹ | — | — | — | — | FR-SUB-004, FR-SUB-005, FR-SUB-008 |
| Submission — attach documents / images | — | — | own | — | — | — | — | FR-SUB-007, DEC-034 |
| Submission — withdraw while pending | — | — | own | — | — | — | — | FR-SUB-010 |
| Submission — edit and resend after *changes requested* / *rejected* | — | — | own | — | — | — | — | FR-SUB-026, DEC-029 |
| Submission (pending or reviewed) — view | — | — | own | — | ✓ | — | — | FR-SUB-009, FR-SUB-024, FR-MAP-025, DEC-136, DEC-139 |
| Submission — review each group (approve / request changes / reject, with reason) | — | — | — | — | ✓² | — | — | FR-SUB-024, FR-SUB-029, FR-ACC-019, FR-ADM-004, DEC-135, DEC-136 |
| Submission review — note a check done outside the platform | — | — | — | — | ✓ | — | — | FR-SUB-032, DEC-135, DEC-141 |
| Group 1 — record internal note on consistency with the Hanoi directives | — | — | — | — | ✓ | — | — | FR-SUB-031, DEC-032, DEC-135, DEC-141 |
| Review history (submissions, reviews, past statuses) — view | — | — | own³ | — | ✓ | — | ✓⁴ | FR-SUB-009, FR-SUB-018, FR-ADM-006, FR-ADM-043, FR-MAP-025, DEC-141 |
| Difficulty report — add (to a *not yet implemented* group) | — | — | own | — | — | — | — | FR-SUB-006, FR-SUB-019, DEC-031 |
| Difficulty report — view | — | — | own | — | ✓ | ✓ | —⁵ | FR-SUB-020, FR-SUB-021, DEC-031, DEC-134, DEC-139 |
| Difficulty report — record follow-up (open / contacted / closed, note) | — | — | — | — | — | ✓⁶ | — | FR-SUB-021, FR-ADM-005, FR-ADM-011, DEC-135 |

1. First progress submission only after the school situation was sent (FR-SUB-008, FR-SCH-017).
2. Not for the school the moderator represents (FR-ACC-019, FR-ADM-004).
3. Without reviewer identity (shown as "Moderator"), the internal group-1 note and the external-check note (FR-ADM-043, DEC-141).
4. Read-only: decisions, reasons, dates and statuses; not the notes of *not yet implemented* groups (DEC-139, DEC-141).
5. Counts only, on the analytics page (DEC-139, DEC-148).
6. Not for the school the operator represents (FR-ADM-005).

### MAP — school map and school page

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| School map, list, filters, search — use | ✓ | ✓ | inh | inh | inh | inh | inh | FR-MAP-001–018, FR-ACC-001 |
| School page — view verified statuses, approved notes and attachments, success stories, help offers | ✓ | ✓ | inh | inh | inh | inh | inh | FR-MAP-021, FR-MAP-025, FR-HBK-018, FR-HELP-002 |
| "My school" area — use | — | — | own | — | — | — | — | FR-MAP-027, FR-DASH-002, DEC-040 |

### AQ — air-quality data

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Air quality (latest hourly values, nearest station, health text) — view | ✓ | ✓ | inh | inh | inh | inh | inh | FR-HOME-011, FR-MAP-022, FR-DASH-005, FR-AQ-019 |
| Air-quality hourly history — view | — | — | — | ✓ | ✓ | ✓ | ✓ | FR-AQ-022, FR-ADM-044, DEC-046, DEC-141 |
| Monitoring station — hide a faulty station | — | — | — | — | — | — | ✓ | FR-ADM-032, DEC-112, DEC-135 |
| Monitoring station — add / edit | — | — | — | — | — | — | — | FR-ADM-032 |

### HOME — public home

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| About block — edit | — | — | — | — | — | — | ✓ | FR-ADM-018, DEC-113 |
| Infographic — edit | — | — | — | ✓ | — | — | — | FR-HOME-023, FR-ADM-016, DEC-053, DEC-135, DEC-136 |
| "Draft — not yet reviewed by experts" label — remove (record expert and date) | — | — | — | — | — | — | ✓ | FR-ADM-017, DEC-113 |
| Feedback report — feature in home highlights / remove from them | — | — | — | — | ✓¹ | ✓¹ | — | FR-HOME-020, FR-ADM-014, DEC-054, DEC-117, DEC-135, DEC-136, DEC-138 |

1. Not for reports whose related school is the one the staff member represents (FR-ADM-052, DEC-138).

### HBK — handbook

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Article — read, search, filter | ✓ | ✓ | inh | inh | inh | inh | inh | FR-ACC-001, FR-HBK-003, FR-HBK-005 |
| Article — write, save draft, publish (no second review), unpublish | — | — | — | ✓ | — | — | — | FR-HBK-006, FR-ADM-016, DEC-066, DEC-135, DEC-136 |
| Article — submit from "My school" | — | — | own | — | — | — | — | FR-HBK-007, DEC-060 |
| Representative's article — edit and resend after review | — | — | own | — | — | — | — | FR-HBK-007 |
| Representative's article — review (pending / approved / changes requested / rejected, reason) | — | — | — | ✓¹ | — | — | — | FR-HBK-007, FR-ADM-005, DEC-066, DEC-135, DEC-136 |
| Anonymised article draft from reports or interviews — write | — | — | — | ✓ | — | ✓² | — | FR-HBK-006, FR-HBK-012, DEC-117, DEC-135, DEC-136 |
| Material from providers, experts, research team — publish with credit | — | — | — | ✓ | — | — | — | FR-HBK-008, DEC-060, DEC-135 |
| Guidance texts (general response scenarios, daily-recommendation texts, VN_AQI health advice) — edit | — | — | — | ✓ | — | — | — | FR-ADM-016, FR-DASH-008, FR-DASH-014, DEC-113, DEC-135 |
| Daily-recommendation rule table — edit | — | — | — | — | — | — | — | FR-ADM-019 |
| Published content — delete (e.g. take-down request) | — | — | — | — | — | — | ✓ | FR-ADM-020 |
| Article — rate 1–5 stars (once, changeable) | — | ✓ | inh | inh | inh | inh | inh | FR-HBK-020, FR-ACC-002, DEC-062 |
| Article / success story / report — comment | — | — | — | — | — | — | — | FR-HBK-022, FR-FBK-014 |
| Article / success story / report — share link | ✓ | ✓ | inh | inh | inh | inh | inh | FR-HBK-023, FR-FBK-013 |
| Success story — submit | — | — | own³ | — | — | — | — | FR-HBK-016, FR-HBK-017, DEC-061 |
| Success story — review | — | — | — | — | ✓⁴ | — | — | FR-HBK-016, FR-ADM-004, DEC-061, DEC-135, DEC-136 |
| Success story — rate with stars | — | — | — | — | — | — | — | FR-HBK-021 |

1. Not for articles of the school the editor represents (FR-ADM-005).
2. The draft goes to the editors' queue for publication (FR-HBK-012, DEC-117).
3. Only on own school's *implemented (verified)* groups (FR-HBK-017).
4. Not for the school the moderator represents (FR-ACC-019, FR-ADM-004).

### FBK — feedback board and contact form

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Feedback report — submit | ✓¹ | ✓¹ | inh | inh | inh | inh | inh | FR-FBK-001, FR-FBK-003, NFR-001, NFR-021, DEC-134 |
| Feedback report — leave an optional contact email | ✓¹ | n/a | n/a | n/a | n/a | n/a | n/a | FR-FBK-004, FR-FBK-021, DEC-067 |
| Rejected report — send again | ✓¹ | ✓¹ | inh | inh | inh | inh | inh | FR-ADM-010 |
| Feedback report — edit its text | — | — | — | — | — | — | — | FR-ADM-010, FR-ADM-053, DEC-147 |
| Feedback report — moderate before publication (publish / reject with reason, check photos) | — | — | — | — | ✓² | — | — | FR-FBK-006, FR-FBK-008, FR-FBK-010, DEC-069, DEC-135, DEC-136, DEC-138 |
| Published reports board — view, filter | ✓ | ✓ | inh | inh | inh | inh | inh | FR-FBK-011, NFR-001 |
| Opinion (Support / Need / Innovate / I have seen this too) — give, change, remove | — | ✓ | inh | inh | inh | inh | inh | FR-FBK-015, FR-ACC-002, FR-HOME-020 |
| Opinion counts — view | ✓ | ✓ | inh | inh | inh | inh | inh | FR-FBK-016 |
| Need / Support choosers — see who they are | — | — | — | — | — | ✓² | — | FR-FBK-017, DEC-071, DEC-142 |
| Need / Support users — send connection request, record connection | — | — | — | — | — | ✓² | — | FR-FBK-018, FR-NOTIF-029, DEC-072, DEC-142 |
| Connection request — answer Agree / Decline | — | own³ | inh | inh | inh | inh | inh | FR-FBK-018, FR-NOTIF-029, FR-NOTIF-051, DEC-154 |
| Report — classify, record forwarded-to unit, internal notes, assign to an operator | — | — | — | — | — | ✓² | — | FR-FBK-019, FR-ADM-011, FR-ADM-013, DEC-135, DEC-138 |
| Report — set public status and progress summary | — | — | — | — | — | ✓² | — | FR-FBK-020, DEC-073, DEC-135 |
| Report — set "Facts checked by the platform team" | — | — | — | — | — | ✓² | — | FR-FBK-009, DEC-069, DEC-135 |
| Report — private reply to the submitter | — | — | — | — | — | ✓²⁴ | — | FR-FBK-021, FR-ADM-011, DEC-135, DEC-143 |
| Report — close (*resolved* / *cannot be resolved now*) | — | — | — | — | — | ✓² | — | FR-ADM-012, DEC-114, DEC-135 |
| Report — reopen | — | — | — | — | — | ✓²⁵ | — | FR-ADM-012, FR-ADM-053, DEC-114, DEC-147 |
| Report — record unresolved parts for research | — | — | — | — | — | ✓² | — | FR-FBK-025, DEC-135, DEC-141 |
| Published report — flag to moderators | — | ✓⁶ | inh | inh | inh | inh | inh | FR-FBK-030, FR-ADM-009, DEC-145 |
| Flagged report — keep or unpublish (reason recorded) | — | — | — | — | ✓² | — | — | FR-ADM-009, DEC-135, DEC-136, DEC-147 |
| Published report (not flagged) — unpublish | — | — | — | — | ✓² | — | — | FR-ADM-014, FR-ADM-053, DEC-147 |
| Feedback report — raise an abuse case to administrators | — | — | — | — | ✓ | — | — | FR-FBK-033, DEC-143 |
| Account behind a feedback report — see | — | — | — | — | — | — | ✓⁷ | FR-FBK-012, FR-FBK-033, FR-ACC-011, DEC-143 |
| "My reports" — view own reports, statuses, private replies | n/a | own | inh | inh | inh | inh | inh | FR-FBK-021, FR-FBK-024 |
| Contact form — send a message | ✓¹ | ✓¹ | inh | inh | inh | inh | inh | FR-FBK-027, FR-FBK-028, NFR-001, NFR-021 |
| Contact message — handle (states *new / answered / closed*, reply) | — | — | — | ✓⁸⁹ | ✓⁸⁹ | ✓⁸⁹ | ✓⁹ | FR-ADM-015, FR-NOTIF-035, DEC-111, DEC-144 |
| Contact message — pass to the operators', moderators' or editors' queue | — | — | — | — | — | — | ✓ | FR-ADM-015, DEC-111, DEC-135, DEC-144 |

1. In demonstrator mode: a form used without signing in is accepted only with an email address on the team's allow-list; signed-in use is by test accounts only (NFR-001, DEC-118, DEC-134); rate limits NFR-021.
2. Not for reports whose related school is the one the staff member represents (FR-ADM-052, DEC-138).
3. Answered Agree / Decline in the notification; emails are exchanged and recorded as consent only when both users agree; no reminder; a decline is final (FR-NOTIF-051, NFR-006, DEC-154).
4. Routed by the system to the submitter's "My reports" or contact email; the account behind the report is not shown (DEC-143).
5. Only reports closed as *resolved* or *cannot be resolved now*; never rejected reports (FR-ADM-053, DEC-147).
6. Signed-in users only; the flagger is recorded (against duplicate flags) but not shown to moderators and not told the outcome (FR-ADM-009, DEC-145).
7. Only to handle an abuse case raised by a moderator; logged in the audit log (FR-FBK-033, DEC-143).
8. Only messages an administrator passed to that role's queue; never requests about one's own data (FR-ADM-015, DEC-111, DEC-144).
9. Replies in the platform; the system emails the sender, whose address the handler never sees (DEC-144).

### DASH — personal dashboard

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Personal dashboard (air quality, scenario, daily recommendation, alerts banner) — use | — | ✓ | inh | inh | inh | inh | inh | FR-DASH-001, FR-DASH-016, FR-ACC-002 |
| Dashboard links to "My school" / Staff area | — | — | own | ✓¹ | ✓¹ | ✓¹ | ✓¹ | FR-DASH-002, FR-HOME-002, FR-ADM-001 |

1. Only the sections of the staff roles the person holds (FR-ADM-001).

### HELP — school-to-school help

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Help offer — write, edit, withdraw | — | — | own¹ | — | — | — | — | FR-HELP-001, FR-HELP-003, DEC-083 |
| Help offer — review (states of DEC-029) | — | — | — | — | ✓² | — | — | FR-HELP-002, FR-ADM-004, DEC-088, DEC-117, DEC-135, DEC-136 |
| Approved help offer — view on school page | ✓ | ✓ | inh | inh | inh | inh | inh | FR-HELP-002 |
| Help request — send ("Ask for help") | — | — | own³ | — | — | — | — | FR-HELP-004, FR-HELP-005, FR-HELP-007, DEC-084 |
| Received help request — accept / refuse | — | — | own⁴ | — | — | — | — | FR-HELP-008, FR-HELP-009, FR-HELP-011, DEC-142 |
| Help request — withdraw while pending | — | — | own | — | — | — | — | FR-HELP-010 |
| Help request — escalate to operators after 14 days | — | — | own | — | — | — | — | FR-HELP-011, DEC-086 |
| Escalated request — view, remind the school, record outcome | — | — | — | — | — | ✓⁵ | — | FR-HELP-011, FR-HELP-016, FR-NOTIF-024, FR-ADM-005, DEC-135, DEC-142 |
| Non-escalated help request — view details | — | — | own | — | — | — | — | FR-HELP-014, FR-HELP-016, FR-HELP-017, DEC-142 |
| Help requests — counts (requests, acceptances, connections) | — | — | — | — | — | ✓⁶ | ✓⁶ | FR-HELP-016, FR-ADM-044, DEC-142, DEC-148 |
| Public list of schools needing help, badges or counts of help given | — | — | — | — | — | — | — | FR-HELP-017 |

1. Only on own school's *implemented (verified)* groups (FR-HELP-001).
2. Not for the school the moderator represents (FR-ACC-019, FR-ADM-004).
3. Targets another participating school's verified group; at most 1 pending request per target and group, 5 in total (FR-HELP-005, FR-HELP-007).
4. On acceptance, emails are exchanged between the two representatives only (FR-HELP-009, DEC-142).
5. Without the exchanged emails; not for requests of the school the operator represents (FR-ADM-005, DEC-142).
6. Counts only, on the analytics page (FR-ADM-044, DEC-142, DEC-148).

### NOTIF — notifications

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Own notification list — view, mark read | — | own | inh | inh | inh | inh | inh | FR-DASH-020, FR-NOTIF-002, FR-NOTIF-045 |
| Own email settings (workflow types, alert opt-in) — change | — | own | inh | inh | inh | inh | inh | FR-NOTIF-004, FR-DASH-017, DEC-092 |
| Workflow / alert email — one-click unsubscribe without signing in | ✓ | ✓ | inh | inh | inh | inh | inh | FR-NOTIF-005 |
| New staff item — be notified (all holders, then the assignee) | — | — | — | ✓¹² | ✓¹² | ✓¹² | ✓¹ | FR-NOTIF-034–037, FR-ADM-052, DEC-093, DEC-138 |

1. Only for the queues of the staff roles held; one notification per item for multi-role holders; once assigned, later notifications go to the assignee only (FR-NOTIF-034, FR-NOTIF-037).
2. Not for items of the school the staff member represents, including feedback reports whose related school it is (FR-ACC-019, FR-ADM-005, FR-NOTIF-036, FR-ADM-052).

### ADM — staff area, administration, analytics

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Staff area — enter | — | — | — | ✓¹ | ✓¹ | ✓¹ | ✓¹ | FR-ADM-001, DEC-102 |
| Work queue of own role — view (oldest first, counts, filters) | — | — | — | ✓¹² | ✓¹² | ✓¹² | ✓¹ | FR-ADM-002, FR-ADM-004, FR-ADM-005, FR-ADM-052 |
| Queue item — take | — | — | — | ✓¹³ | ✓¹³ | ✓¹³ | ✓¹³ | FR-ADM-003, FR-ADM-051, DEC-103, DEC-152 |
| Queue item — release / reassign (also one taken by someone else) | — | — | — | ✓¹ | ✓¹ | ✓¹ | ✓¹ | FR-ADM-003, DEC-103 |
| Queue item taken by another holder — act on it without reassigning | — | — | — | — | — | — | — | FR-ADM-003, FR-ADM-051, DEC-152 |
| Another role's queue — view or act | — | — | — | — | — | — | —⁴ | FR-ADM-001, DEC-136 |
| Analytics page — view | — | — | — | — | — | ✓ | ✓ | FR-ADM-044, FR-ADM-047, DEC-104, DEC-148 |
| Analytics — export CSV | — | — | — | — | — | — | ✓ | FR-ADM-046, NFR-024, DEC-105, DEC-148 |
| Audit log — read | — | — | — | — | — | — | ✓⁵ | FR-ADM-041, DEC-110, DEC-142 |
| Audit log — edit / delete entries | — | — | — | — | — | — | — | FR-ADM-041 |
| Status page — view | — | — | — | — | — | — | ✓ | FR-ADM-048, DEC-116, DEC-135 |
| Feed-failure / email-failure alerts — receive | — | — | — | — | — | — | ✓ | FR-ADM-049, DEC-135 |
| Reference lists (difficulty categories, pollution-cause types, forwarded-to units) — add / rename / retire | — | — | — | — | — | — | ✓ | FR-ADM-031, DEC-112, DEC-135 |
| Reference list entry — delete; article types, wards / communes — edit | — | — | — | — | — | — | — | FR-ADM-031, DEC-112 |
| Item — mark as "Sample" when creating it | — | — | — | ✓ | ✓ | ✓ | ✓ | FR-ADM-038, FR-ACC-036, DEC-153 |
| Sample items — list and remove together | — | — | — | — | — | — | ✓ | FR-ADM-038, DEC-135 |
| Demonstration session — open (choose real schools and test accounts) | — | — | — | — | — | — | ✓ | FR-ADM-033, DEC-106, DEC-135 |
| Demonstration session — assign the representative role to a test account | — | — | — | — | — | — | ✓ | FR-ADM-035, FR-SCH-025, DEC-115, DEC-135 |
| Representative role — assign directly to a real account | — | — | — | — | — | — | — | FR-ADM-035, DEC-115 |
| Demonstration session — "End and delete" (reminded after 24 h) | — | — | — | — | — | — | ✓ | FR-ADM-034, DEC-106, DEC-135 |
| Demonstration-session data — view | — | ✓⁶ | own⁶ | ✓⁷ | ✓⁷ | ✓⁷ | ✓⁷ | FR-ADM-036, FR-MAP-005, DEC-107, DEC-146 |
| Demonstration-session log — read | — | — | — | — | — | — | ✓ | FR-ADM-034, DEC-133, DEC-146 |

1. Only the sections and queues of the staff roles the person holds (FR-ADM-001–003); one notification per item for multi-role holders (FR-NOTIF-037).
2. Not for items of the school the staff member represents, including feedback reports whose related school it is (FR-ACC-019, FR-ADM-004, FR-ADM-005, FR-ADM-052).
3. Acting on an unassigned item takes it; a taken item is acted on only by its assignee (FR-ADM-051, DEC-152).
4. An administrator who needs it grants themselves the role, logged in the audit log (FR-ACC-033, DEC-136).
5. Entries never contain Need / Support identities or visitor emails; a connection is logged as operator + report + connection identifier (DEC-142).
6. Only the test accounts chosen for that session; the test representative only for its session school (FR-ADM-033, FR-ADM-036, DEC-146).
7. Within the limits this matrix gives the role (DEC-146).

### NFR — only where it grants or limits access

| Object — action | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Online demonstrator — read | ✓ | ✓ | inh | inh | inh | inh | inh | NFR-001, NFR-002, DEC-118 |
| Registration / feedback form / contact form in demonstrator mode — use | ✓¹ | ✓¹ | inh | inh | inh | inh | inh | NFR-001, DEC-118, DEC-134 |
| Request about one's own data (access, correction, deletion, withdrawal) — send | ✓³ | ✓³ | inh | inh | inh | inh | inh | NFR-010, FR-FBK-027, DEC-156 |
| Request about one's own data — answer | — | — | — | — | — | — | ✓² | NFR-010, FR-ADM-015, DEC-140, DEC-144 |
| Any request — permission checked on the server; role removal or suspension refuses existing tokens at once | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | ✓ | NFR-019, DEC-124 |

1. In demonstrator mode: a form used without signing in is accepted only with an allow-listed email; signed-in use is by test accounts only (NFR-001, DEC-118, DEC-134); rate limits NFR-021.
2. May open that person's account data, including age-confirmation and consent records (DEC-140, DEC-144).
3. Through the contact form, or by email to the address in the privacy notice, which is not limited to test accounts (NFR-010, DEC-156).

## 4. Visibility of sensitive data

**Legend.** `V` view · `E` edit · `V+E` view and edit · `—` not visible · `own` own school (representative) or own item · `inh` follows the General-user cell · "self" = the data subject's access to their own data; a "self" entry in the General-user column applies to every signed-in role (rule 3).

| Data / field | Visitor | General user | School rep | Editor | Moderator | Operator | Administrator | Source |
|---|---|---|---|---|---|---|---|---|
| Account email (another person's) | — | — (self: V+E) | — (help exchange: see below) | — | — | — | V | FR-ACC-011, FR-ACC-027, FR-ACC-034, FR-NOTIF-040, FR-ADM-022, DEC-140, DEC-150 |
| Display name | — | — (self: V+E) | — | — | — | — | V | FR-ACC-011, FR-ACC-034, FR-FBK-012, FR-ADM-043, DEC-140, DEC-150 |
| Linked school | — | — (self: V+E) | — | — | — | — | V | FR-ACC-010, FR-ACC-011, FR-ACC-027, FR-NOTIF-041, FR-ADM-022, DEC-140 |
| Creation date / last sign-in | — | — (self: V) | — | — | — | — | V | FR-ADM-022, DEC-133, DEC-140, DEC-150 |
| Roles of an account | — | — (self: V) | — | — | — | — | V+E | FR-ACC-011, FR-ACC-017, FR-ADM-022, DEC-140 |
| Age-confirmation record | — | — (self: V) | — | — | — | — | V (data request only) | FR-ACC-005, FR-ACC-009, NFR-010, DEC-140, DEC-150 |
| Consent records | — | — (self: V) | — | — | — | — | V (data request only) | NFR-006, NFR-015, FR-NOTIF-006, DEC-140, DEC-150 |
| Identity of a school's representative | — | — | — (other schools; email only on an accepted help request) | — | — | — | V | FR-SCH-022, FR-ACC-011, FR-ADM-024, FR-HELP-009, DEC-140 |
| Account that submitted a school item | — | — | — (shown as "submitted by the school's representative") | — | — | — | — | FR-ACC-028, FR-ACC-037, FR-ADM-043, DEC-140, DEC-149 |
| Invitation records and confirmation of the person in charge | — | — | — | — | — | — | V+E | FR-ACC-024, FR-ADM-024, FR-ADM-026, DEC-135 |
| Visitor email on a feedback report | — | — | — | — | — | V | — (not in the audit log either) | FR-FBK-004, FR-ADM-012, DEC-067, DEC-133, DEC-142 |
| Account that submitted a feedback report | — | — (self: own reports in "My reports") | — | — | — | — | V only for an abuse case raised by a moderator (logged) | FR-FBK-010, FR-FBK-012, FR-FBK-021, FR-FBK-033, FR-ACC-011, DEC-143 |
| Contact-form message text | — | — | — | V+E (passed messages) | V+E (passed messages) | V+E (passed messages) | V+E | FR-ADM-015, DEC-111, DEC-144 |
| Contact-form sender email | — | — | — | — | — | — | — (system sends replies) | FR-FBK-028, FR-ADM-015, DEC-144 |
| School situation (6 items) | — | — | own V+E | — | V (reviews changes) | V | — | FR-SCH-016–019, FR-DASH-012, DEC-024, DEC-139 |
| Difficulty reports | — | — | own V+E (add) | — | V | V+E (follow-up) | — (counts on the analytics page) | FR-SUB-006, FR-SUB-020, FR-SUB-021, FR-ADM-046, DEC-031, DEC-134, DEC-139 |
| Notes of *not yet implemented* groups | — | — | own V+E | — | V | — | — | FR-SUB-005, FR-SUB-009, FR-SUB-015 (amended), FR-SUB-024, FR-SUB-030, FR-NOTIF-042, DEC-139 |
| Internal group-1 note (Hanoi directives) | — | — | — | — | V+E | — | V | FR-SUB-031, DEC-032, DEC-141 |
| Note of a check done outside the platform | — | — | — | — | V+E | — | V | FR-SUB-032, DEC-141 |
| Pending items and attachments before approval | — | — | own V | V (representatives' articles in review) | V | — | — | FR-MAP-025, FR-SUB-009, FR-HBK-007, NFR-023, DEC-136 |
| Review history / reasons / dates | — | — | own V (reviewer shown by role name) | V+E (article reviews) | V+E | — | V | FR-SUB-009, FR-SUB-017, FR-SUB-018, FR-ADM-006, FR-HBK-007, FR-MAP-025, DEC-141 |
| Reviewer / handler identity | — | — | — (role name only) | V (own role's items) | V (own role's items) | V (own role's items) | V | FR-ADM-003, FR-ADM-040, FR-ADM-041, FR-ADM-043, FR-SUB-029, DEC-141 |
| Help-request note and states | — | — | own V | — | — | V escalated (no emails); counts otherwise | counts only | FR-HELP-006, FR-HELP-014, FR-HELP-016, FR-HELP-017, FR-ADM-044, DEC-142 |
| Help-request email exchange (on acceptance) | — | — | own V (the two representatives) | — | — | — | — | FR-HELP-009, FR-NOTIF-021, FR-NOTIF-040, DEC-085, DEC-142 |
| Need / Support identities | — | — (self: V+E own opinion) | — | — | — | V | — (not in the audit log either) | FR-FBK-012, FR-FBK-015, FR-FBK-017, DEC-071, DEC-142 |
| Need / Support connection records and exchanged emails | — | own (other's email after both agree) | inh | — | — | V (records, no emails) | audit entry only (operator, report, connection identifier) | FR-FBK-018, FR-NOTIF-029, FR-NOTIF-040, FR-NOTIF-051, FR-ADM-040, FR-ADM-041, DEC-142, DEC-154 |
| Report internal notes, classification, assignee | — | — | — | — | — | V+E | V | FR-FBK-019, FR-ADM-003, DEC-141 |
| Unresolved parts of a report (research) | — | — | — | — | — | V+E | V | FR-FBK-025, DEC-141 |
| Private replies on a report | own (by email, if left) | own | inh | — | — | V+E | — | FR-FBK-021, FR-FBK-024, FR-NOTIF-025, DEC-135, DEC-136, DEC-143 |
| Flags on reports (flag, decision, flagger identity) | — | own flag (not told the outcome) | inh | — | V+E (flagger identity not shown) | — | — | FR-FBK-030, FR-ADM-009, DEC-145 |
| Audit log | — | — | — | — | — | — | V (no E; no Need / Support identities or visitor emails) | FR-ADM-040, FR-ADM-041, FR-ADM-042, DEC-142 |
| Status page (incl. partly masked failed emails) | — | — | — | — | — | — | V | FR-ADM-048, DEC-116, DEC-133, DEC-135 |
| Analytics page | — | — | — | — | — | V | V | FR-ADM-044, FR-ADM-047, DEC-104, DEC-148 |
| CSV export | — | — | — | — | — | — | V (generate) | FR-ADM-046, NFR-024, NFR-053, DEC-105, DEC-148 |
| Air-quality hourly history | — | — | — | V | V | V | V | FR-AQ-022, FR-ADM-044, DEC-046, DEC-141 |
| Demonstration-session data | — | V (chosen test accounts only) | own V+E (test representative, session school) | as the role's limits | as the role's limits | as the role's limits | as the role's limits; E: end and delete | FR-ADM-033–036, DEC-106, DEC-107, DEC-146 |
| Demonstration-session log | — | — | — | — | — | — | V | FR-ADM-034, FR-ADM-041, DEC-133, DEC-146 |

## 5. Decisions raised by this document

| Question | Decision | Decision in one line |
|---|---|---|
| Q-01 | `DEC-135` | A duty given to one staff role is exclusive to it unless a row names another role. |
| Q-02 | `DEC-136` | Administrators have no implicit powers of other staff roles; they grant themselves the role, logged. |
| Q-03 | `DEC-137` | Staff may give up their own staff role except the last administrator, who also cannot delete their account; self-grant logged (FR-ACC-033). |
| Q-04 | `DEC-138` | Conflict of interest extended to administrators' direct school edits and to feedback reports about one's own school (FR-ADM-052). |
| Q-05 | `DEC-139` | School situation: moderators (review) and operators view it, with own representatives; editors and administrators do not. |
| Q-06 | `DEC-139` | Difficulty reports: operators and moderators (+ own representatives), administrators counts only; notes of *not yet implemented* groups: moderators + own representatives. |
| Q-07 | `DEC-140` | Account data for administrators only (FR-ADM-022 fields + display name); age and consent records only for data requests. |
| Q-08 | `DEC-141` | Internal records: the writing role views / edits, administrators read-only; group-1 and external-check notes never shown to the school; air-quality history for all staff. |
| Q-09 | `DEC-142` | Audit entries never contain Need / Support identities or visitor emails. |
| Q-10 | `DEC-142` | Help-request emails only for the two representatives; operators see escalated requests without emails; others counts only. |
| Q-11 | `DEC-143` | The account behind a feedback report is hidden from staff; administrators see it only for a moderator-raised abuse case, logged (FR-FBK-033). |
| Q-12 | `DEC-144` | Contact-form handlers never see the sender's address; data requests handled by administrators only. |
| Q-13 | `DEC-145` | Only signed-in users flag; the flagger is recorded but not shown to moderators. |
| Q-14 | `DEC-146` | In a demonstration session roles keep their limits; only chosen test accounts see its data; administrators read the session log. |
| Q-15 | `DEC-147` | Only moderators unpublish; operators reopen only *resolved* / *cannot be resolved now* reports, never rejected ones (FR-ADM-053). |
| Q-16 | `DEC-147` | Nobody edits a feedback report's text. |
| Q-17 | `DEC-148` | Analytics page for administrators and operators; CSV export for administrators only. |
| Q-18 | `DEC-149` | A representative asks to step down by writing to the team's contact address or via the contact form (`DEC-171`); an administrator removes the role; access ends at once (FR-ACC-037). |
| Q-19 | `DEC-150` | Every user views all own data and changes display name, password (current required) and email (verified) (FR-ACC-034). |
| Q-20 | `DEC-151` | A suspended account cannot sign in, keeps roles and content, may request deletion by writing to the team's contact address or via the contact form (`DEC-171`); reinstatement restores everything (FR-ACC-035). |
| Q-21 | `DEC-152` | Acting on an unassigned item takes it; only the assignee acts on a taken item (FR-ADM-051). |
| Q-22 | `DEC-153` | Administrators create and label test accounts; only staff mark items as *Sample* (FR-ACC-036). |
| Q-23 | `DEC-154` | Need / Support connection: Agree / Decline in the notification, exchange on both agreeing, recorded as consent, no reminder, decline final (FR-NOTIF-051). |
| — | `DEC-155` | This document adopted; requirements register v1.1. |
| — | `DEC-156` | Data requests also by email to the address in the privacy notice; three matrix interpretations confirmed (administrators do not see who submitted a school's items, view but do not edit others' email and linked school; operators do not see Need / Support exchanged emails). |

## Remaining gaps

None.
