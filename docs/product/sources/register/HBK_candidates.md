# HBK — Requirement candidates: handbook / knowledge base (module M3)

Working input for the requirements register (area `HBK`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.2
(*handbook*, *article*, *provider content*, *success story*, *editor*,
*moderator*, *operator*, *administrator*, *research team*, *solution
provider*, *visitor*, *general user*, *school representative*, *opinion*,
*feedback report*, *solution group*, *verified*, *sample data*,
*demonstrator*, *infographic*). Source terms are quoted only where the
statement is about that term: "Trang 3 / Sổ tay hướng dẫn" (Page 3 /
handbook), "Sổ tay kinh nghiệm" (experience handbook), "Ban Biên tập / Nhóm
Biên tập" (editorial board → *editor*), "Ban Điều hành" (operations board →
*operator*), "Nhóm quản trị duyệt nội dung" (→ *moderator*), "nhóm nghiên
cứu" (→ *research team*), "biểu tượng cảm xúc" (reaction icons), "hàng rào
chất lượng không khí" (air-quality barriers), "tài khoản Student / School"
(→ *general user* / *school representative*). Glossary "Do not use": *Trang
0–4* → module names; *Student account* → *general user*; *Admin (for every
staff member)* → precise role; *facility / facility manager* → *school /
school representative*.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §2–§3); D2 Part A (`L0001–L0064`) is the earliest version — **its "Page
3" (`D2:L0063–L0064`) is per-school daily adaptation recommendations, not a
handbook** (`A2` §3, now module M6 / area `DASH`); D2 Part B
(`L0065–L0273`) is intermediate; D3 is the baseline for data — §3.3 success
stories sit in Group 3 = **Priority 3**, §4.1 homepage content and §4.2
resource centre in Group 4 = **Priority 4** (no yellow/red highlight on any
HBK line, `A4` §1); D4 is a superseded cross-sector vision, but its "Function
1 Knowledge Repository" is one of the two critical functions (`D4:L0039`);
the v0 prototype linked at `D4:L0003` (`/stories`, `/stories/create`,
described in `A5` §9) is a UI reference only. A6 facts are external
constraints verified 2026-11-23.

D1 yellow edits touching this area (`A3` §3): only `D1:L0030` (admin page
reviews "in rotation" user opinions and school proposals for publication;
`A3` §8 #6 asks whether Page 3 reactions are among those "opinions") and
`D1:L0025` (account labels, notifications). **Every handbook line quoted from
D1 (`L0022`, `L0032`, `L0055`, `L0060`, `L0085–L0098`, `L0116`, `L0132`,
`L0177–L0183`, `L0190–L0219`, `L0248`, `L0278–L0282`) is baseline** (identical
to Part C).

D1 ↔ D2 Part C equivalences used below (content identical unless flagged):
`D1:L0012–L0013`=`D2:L0285–L0286`; `L0022`=`L0293`; `L0032`=`L0299`;
`L0055`=`L0322`; `L0060`=`L0327`; `L0085–L0088`=`L0352–L0355`;
`L0091`=`L0358`; `L0092–L0098`=`L0359–L0364` (`D1:L0096–L0097` = one
paragraph `D2:L0363`, split by a section break, `A3` §3 row 14);
`L0107–L0111`=`L0373–L0377`; `L0113–L0114`=`L0379`; `L0116`=`L0381`;
`L0132`=`L0397`; `L0178–L0183`=`L0443–L0448`; `L0190–L0191`=`L0455–L0456`;
`L0195`=`L0460`; `L0196–L0197`=`L0461–L0462`; `L0203`=`L0468`;
`L0210`=`L0475`; `L0212`=`L0477`; `L0215`=`L0480`; `L0219`=`L0484`;
`L0224–L0225`=`L0489–L0490`; `L0248`=`L0513`; `L0280`=`L0545`;
`L0322`=`L0586`; `L0331`=`L0595`.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*; where no DEC applies but an
approved constraint does (`CON-001`, `CON-007`, `CON-008`), the constraint is
named in the same pattern. "V&S" = Vision & Scope v1.3 (approved). V&S §4.1
describes M3 as "Articles by the editorial team, by schools, and — in a
separate, labelled section — by solution providers; reactions and sharing,
no comments", citing only `D1:L0092–L0098` (no DEC of its own); rows that
match this description are marked *Consistent with DEC-004* (which puts M3
in the first release) and the Notes say "V&S §4.1 M3".

Agreed requirements of areas `ACC`, `SCH`, `SUB`, `MAP`, `AQ`, `HOME` are
referenced by ID and not restated — in particular FR-ACC-001 (visitors read
the handbook without an account), FR-ACC-002 (only signed-in users give
reactions or opinions), FR-ACC-011 (no personal information shown),
FR-ACC-017 / FR-ACC-018 (staff roles granted, several per person),
FR-ACC-032 (labelled test accounts incl. editor), FR-SUB-005 (optional note
per group), FR-SUB-007 / FR-SUB-015 (attachments, public once approved),
FR-SUB-028 (review workflow; "success stories → area HBK"), FR-SUB-030
(moderators check personal data), FR-SUB-033 ("verified" ≠ certification),
FR-SUB-034 / FR-SCH-026 (live-demonstration data labelled sample),
FR-MAP-021 (school page shows approved note and attachments of
*implemented* groups), FR-MAP-012 (no ranking), FR-HOME-006 (navigation item
"Handbook"), FR-HOME-007 ("Demonstrator — some content is sample or draft"),
FR-HOME-016 / FR-HOME-017 (infographic with "read more" link to the
handbook, labelled draft), FR-HOME-019 (three latest articles, provider
content excluded), FR-HOME-020 (visitor may open and share, must sign in to
react — on featured feedback), FR-HOME-023 (editors edit home text with the
platform's own tools), FR-HOME-025 (no testimonials). Overlaps with other
candidate files are marked "= ACC-Cnn / MAP-Cnn / SUB-Cnn / HOME-Cnn".

Questions moved to `HBK` by agreed areas (all carried in §3):
- ACC §1.9: "Do schools, providers, experts and the research team author
  content through an account (`D1:L0094–L0096`)?" → Q01, Q02 (with ACC Q14).
- ACC §1.9: "Do reactions on handbook articles also require an account
  (`D1:L0098`)?" → Q08 (with ACC Q17; largely answered by FR-ACC-002).
- SUB §3.8: "Success stories: content, review by moderator or editor,
  comments (`D3:L0101–L0106`)" → Q05 (with SUB Q27).
- MAP §4.8: "Links from a school page to its success stories and to
  handbook articles (`D1:L0085–L0088`)" → Q06, Q20 (with MAP Q11, Q12).
- HOME §6.8: "Research papers and policy summaries as handbook articles;
  editing tools" → HBK-C51, C52, D11, D12; Q13, Q03. HOME Q12 (eligibility of
  success stories for highlights) → Q05.

---

## 1. Candidates

### 1a. Purpose

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C01 | Objective 3: present a handbook guiding the setting-up of "air-quality barriers" (hàng rào chất lượng không khí), simplifying scientific information and related content in a structured, systematic way. | `D2:L0293` (baseline), `D1:L0022`, `D2:L0084` (B: "vân vân" instead of "related content… systematic"); A1 `D1-021` | Consistent with DEC-004 | = BR-004. "Air-quality barriers" is never defined (A1 §8 #26): Q21. |
| HBK-C02 | The handbook (Page 3) is a system of knowledge handbooks and implementation guides for solutions: structured, systematic, expert-level, yet written in easy-to-read language with detailed instructions. | `D2:L0299` (baseline), `D1:L0032`, `D2:L0090` (B); A1 `D1-038` | Consistent with DEC-004 | V&S §4.1 M3. Readability criteria → area `NFR`. |
| HBK-C03 | Rationale: sharing on the map is in practice "mandatory" for schools, but not every school can write a full analysis for others to study and apply, and a school that did well should not receive many similar emails — this is why the handbook exists. | `D2:L0358` (baseline), `D1:L0091`, `D2:L0144` (B); A1 `D1-079` | Consistent with DEC-004 | = MAP-C51, SUB-C83. Links M3 to M7 (fewer repeated help requests) and to the school page (C57). |
| HBK-C04 | Handbook content is presented with reasoning, evidence and clear references, in a logical, basic style suited to readers who want to go deeper (the infographic, by contrast, uses images, keywords and accessible messages). | `D2:L0322` (baseline), `D1:L0055`, `D2:L0110` (B); A1 `D1-055` | Consistent with DEC-053 | Implies each article can cite its references (Q28). = HOME-C41. |
| HBK-C05 | The editorial team must "translate" expert knowledge into plain language close to the needs of parents, schools and pupils. | `D2:L0456` (baseline), `D1:L0191`; A1 `D1-164` | Consistent with DEC-015 | *Editor* role (glossary). |
| HBK-C06 | Science- and community-communication expertise is needed: correct but hard-to-understand information does not create change; the website needs people or advisers able to turn expert knowledge into clear, logical, accessible content. | `D2:L0484` (baseline), `D1:L0219` | No decision yet | Context for editorial quality; no system requirement. = HOME-C12. |
| HBK-C07 | Many schools struggle to access reliable, easy-to-understand information that can be turned into daily concrete action; schools without clean-air solutions should find the platform a reliable, easy-to-understand source of information. | `D2:L0285–L0286` (baseline), `D1:L0012–L0013` | Consistent with DEC-004 | Problem statement (V&S §1.2). |
| HBK-C08 | Parents, teachers and schools lack one central place to find reliable information and to understand how a specific solution is implemented. | `D1:L0321–L0324`, `D2:L0586` (baseline) | Consistent with DEC-004 | V&S §1.2. = HOME-C10. |
| HBK-C09 | Information from schools themselves — progress, difficulties, lessons learned and real stories — is the "soul" of Page 2 (map) and Page 3 (handbook); without incentives and trust, schools will not keep it up to date. | `D2:L0475` (baseline), `D1:L0210` | Consistent with DEC-004 | Supports school-originated articles and success stories (C15, C60). |
| HBK-C10 | Information resources mean not only having data but being able to verify, standardise, re-present and turn it into useful knowledge for each user group. | `D2:L0477` (baseline), `D1:L0212` | No decision yet | Context for editorial workflow (C32–C41). |
| HBK-C11 | Experience already gained by Hanoi schools is not connected into a shared knowledge system and risks being lost or confined to single schools. | `D1:L0315–L0316` | Consistent with DEC-004 | Context. |
| HBK-C12 | Function 1 "Knowledge Repository" and Function 2 "Map" are the two most critical functions; if resources are limited, only these two are built first. | `D4:L0019`, `D4:L0039`; A5 `D4-026`, `D4-048`, §3 | Consistent with DEC-004 | **D4 only** (superseded vision); the priority statement is still an input to MoSCoW (Q24). Cross-sector parts: C73, C84–C86. |
| HBK-C13 | The platform needs a network connecting schools with experts and with solution providers (as well as with each other, authorities and international organisations). | `D2:L0489–L0490` (baseline), `D1:L0224–L0225`; A1 `D1-193` | No decision yet | Context for the three content origins (§1b–1c). |

### 1b. Content origins and authors

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C14 | Handbook authors can be school representatives, solution providers (such as air purifiers, monitoring systems), experts, or the website's editorial board compiling information. Part B: "any school representative… an expert, or simply the editorial board". | `D2:L0299` (baseline), `D1:L0032`, `D2:L0090` (B); A1 `D1-039`, §4 "Other actors", §8 #23 | No decision yet | Moved from ACC (§1.9). Only *editor* is a role (DEC-015); providers, experts and the research team have no role and no submission path (A1 §8 #23; ACC Q14). With DEC-010 any in-platform author needs an account + role. Q01, Q02. Glossary *article*: "by an editor, a school or a solution provider" (experts not named). |
| HBK-C15 | Origin 1 — schools: schools that implemented successfully share, in a structured and detailed way, their experience of implementation, crisis handling, choice of supplier, etc. | `D2:L0361` (baseline), `D1:L0093–L0094`, `D2:L0146–L0147` (B); A1 `D1-080` | Consistent with DEC-004 | V&S §4.1 M3 ("articles … by schools"). "Choice of supplier" meets the anti-commercialisation rule (C31, Q18). |
| HBK-C16 | Schools may volunteer to write; or the editorial board may invite a school to write; or the editorial board interviews the school and rewrites the content. | `D2:L0361` (baseline), `D1:L0094`, `D2:L0147` (B); A1 `D1-081`, W5 | Consistent with DEC-015 | Whether a volunteering school writes in the platform (school representative role, "My school" area DEC-040) or sends text to an editor: Q01. Review of school-written text: Q03. |
| HBK-C17 | Origin 3 — editorial board: it drafts articles after consulting selected third-party sources — expert interviews, press synthesis, analysis of circulars and decrees (thông tư, nghị định), etc. | `D2:L0363` (baseline), `D1:L0096`, `D2:L0149` (B); A1 `D1-086` | Consistent with DEC-015 | Sources are Vietnamese → DEC-012 (HBK-D07, Q16). Legal texts keep Vietnamese names (DEC-012). Legal review: C36. |
| HBK-C18 | The editorial board tries to diversify the most needed information by topic (theo từng chủ đề). | `D2:L0363` (baseline), `D1:L0096–L0097`, `D2:L0149` (B); A1 `D1-087` | Consistent with DEC-015 | Topic list undefined: Q10. |
| HBK-C19 | The editorial team is responsible for expert content, knowledge handbooks, experience articles, syntheses, popularisation information and explanatory / orienting content; 1–2 full-time people, encouraged to live in Hanoi for interviews, verification and contact with schools, experts and solution providers. | `D2:L0455–L0456` (baseline), `D1:L0190–L0191`, `D2:L0229` (B); A1 `D1-163`, `D1-164`, §7 | Consistent with DEC-015 | = ACC-C43. Staffing → ASM-005. Part B lists only "expert information, knowledge handbook, experience articles, etc.". |
| HBK-C20 | Once a school's implementation shows on the map, the operations board (Ban Điều hành) may consult the school and invite it to an interview on lessons learned, what made it succeed and advice for other schools; this content can be rewritten into the "experience handbook" (Sổ tay kinh nghiệm) on Page 3 for general users and visitors. | `D2:L0444–L0448` (baseline), `D1:L0179–L0183`, `D2:L0219–L0223` (B); A1 `D1-159`, W5 | No decision yet | = SUB-C82, MAP-C50, HOME-C57. **Inconsistency:** interviews by the *operations board* here vs the *editorial board* in `D1:L0094`; DEC-015 gives handbook content to *editor*, contact with schools to *operator*. Q07. Main source of *success stories* (glossary). |
| HBK-C21 | Based on feedback-board information, the operations board may also compile related expert articles to serve the user community. | `D2:L0381` (baseline), `D1:L0116`, `D2:L0164` (B); A1 W5 | No decision yet | Operator as author vs editor (DEC-015): Q17. Feedback reports must not expose submitters (DEC-011, FR-ACC-011). Borderline `FBK`. |
| HBK-C22 | A research, survey and field-data support team (later) helps synthesise feedback, survey the field, support school interviews, record unresolved difficulties and turn observations into policy recommendations; it may draw on volunteers, research collaborators, interns or academic partners. | `D2:L0461–L0462` (baseline), `D1:L0196–L0197` | No decision yet | Glossary *research team*: "who they are is *to be specified*"; no role (DEC-015). Q01. |
| HBK-C23 | Building content for Pages 2, 3 and 4, especially early on, needs budget for surveys, interviews and on-the-ground verification, since online updates alone do not show a solution's real state. | `D2:L0468` (baseline), `D1:L0203` | No decision yet | Operational; outside the platform. |
| HBK-C24 | Open question: which websites provide articles and knowledge about air pollution (list)? | `D4:L0090`; A5 Q6 | No decision yet | **D4 only.** Editorial sourcing; licensing / copyright of third-party content → Q13, `NFR`. |
| HBK-C25 | Earliest draft: when a group is "Đã" (done), schools must fill in lessons learned to inspire and spread information to other schools. | `D2:L0026` (A); A2 `D2A-039` | Superseded by DEC-027 | **Part A only.** = SUB-C29. Now an optional note (FR-SUB-005), public once approved (FR-SUB-015). Whether that note feeds the handbook: Q05. |

### 1c. Provider content

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C26 | Origin 2 — solution providers: suppliers such as air purifiers and monitoring systems, which have deployed solutions in schools or have strong potential to, may write articles introducing their solutions. | `D2:L0362` (baseline), `D1:L0095`, `D2:L0148` (B); A1 `D1-082` | Consistent with DEC-004 | V&S §4.1 M3; V&S §3.2 (providers "authors of clearly separated, moderated content"); glossary *provider content*. How providers write (account / role, or via editor): Q01. Who qualifies as a provider: Q18. |
| HBK-C27 | To prevent the website from being commercialised or used for advertising, articles written by parties with a direct interest are placed in a separate section. Part B: "usually" (thường) placed separately. | `D2:L0362` (baseline), `D1:L0095`, `D2:L0148` (B); A1 `D1-083` | Consistent with DEC-004 | V&S §4.1 M3 ("separate, labelled section"). Part C drops "usually" → always separate. |
| HBK-C28 | The provider section is moderated by the editorial board to prevent false information. | `D2:L0362` (baseline), `D1:L0095`, `D2:L0148` (B); A1 `D1-084`, W5 | Consistent with DEC-015 | Glossary *editor*: "keeping provider content separate"; *provider content*: "moderated by editors". Review states: Q03. |
| HBK-C29 | Before entering the provider section, users are clearly warned that this content is written by providers, so they can judge it correctly. | `D2:L0362` (baseline), `D1:L0095`, `D2:L0148` (B); A1 `D1-085` | Consistent with DEC-004 | Glossary: "shown with a warning". Form of warning (interstitial / banner / per-article label), and whether provider articles appear in search results and links: Q18. |
| HBK-C30 | Provider content is excluded from home highlights. | `D1:L0060` (highlights take "the newest Page 3 content"), `D1:L0095` | Consistent with DEC-054 | Agreed as FR-HOME-019; listed only to record the source tension (`D1:L0060` takes all newest content). |
| HBK-C31 | Schools and vendors should not recommend mask brands on the platform, given the anti-commercialisation rule; mask and ENT-hygiene content must cite the Ministry of Health (Dec 2025) and be reviewed by a paediatric / ENT expert. | A6 Item 10 (checks `D2:L0060`, `D1:L0095`, `D1:L0215`) | Consistent with CON-007 | **A6 only.** `D2:L0060` (A) asks whether a school recommends a specific mask brand. Extends to brand mentions in school articles (C15): Q18. |

### 1d. Editorial workflow and review

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C32 | The student team can compile, read literature, propose a presentation structure and pilot content, but confirming that the content is correct, safe and suitable for wide dissemination on a public platform is beyond its competence. | `D2:L0513` (baseline), `D1:L0248` | Consistent with CON-007 | Basis for "draft / sample" labels (HBK-D04, D05). |
| HBK-C33 | Child respiratory-health expertise is needed so that recommendations do not mislead, cause panic or exceed the limits of community advice. | `D2:L0480` (baseline), `D1:L0215` | Consistent with CON-007 | = HOME-C45. Which articles count as "health-related": Q04. |
| HBK-C34 | Air-quality monitoring expertise is needed so the website understands the indices it uses and their limits and presents them responsibly. | `D1:L0216` | Consistent with DEC-009 | Articles explaining AQI must state the index (HBK-D16). |
| HBK-C35 | School-adaptation expertise is needed so that solution groups become actions suited to schools, not a loose list of recommendations. | `D1:L0217` | No decision yet | Context for implementation guides per solution group (Q10, Q20). |
| HBK-C36 | Legal, public-administration and procedural expertise is needed, since part of the platform's value is helping schools understand implementation procedures and remove obstacles. | `D1:L0218` | No decision yet | Applies to policy summaries and analyses of circulars / decrees (C17, C52). Legal review: Q13. |
| HBK-C37 | UNDP could help standardise the popularisation content and guidance on "Trang 1 and Trang 3" (home and handbook), suggest or connect evidence-based adaptation recommendations, and ensure health, environment, school and governance content has a solid expert basis. | `D2:L0545` (baseline), `D1:L0278–L0282`; A1 `D1-211` | Consistent with CON-007 | Reviewer identity → ASM-004, Q04. DEC-003: no partner claim before agreement. |
| HBK-C38 | Implementation resources are expert-reviewed. | `D4:L0070`; A5 `D4-072` | Consistent with CON-007 | **D4 only**; "for different facility contexts" is superseded by DEC-001. = SUB-C95. |
| HBK-C39 | The home's AQI block and infographic are not yet published because the team lacks official data and expert advice; they can go online "once conditions are met". | `D1:L0041`, `D2:L0308` (baseline) | Consistent with CON-007 | HOME chose labelling over withholding (DEC-047, DEC-053). Same choice for handbook health articles (publish labelled draft vs withhold): Q04. |
| HBK-C40 | The content-approval and school-update moderation team may overlap with the editorial or operations team at first, but is a separate function long term. | `D2:L0460` (baseline), `D1:L0194–L0195` | Consistent with DEC-015 | FR-ACC-018 (several roles). Relevant to who reviews success stories (Q05). |
| HBK-C41 | The admin page monitors the whole system and reviews, "in rotation", opinions from users and schools' proposals before they are made public. | `D1:L0030`; A3 §3 row 10, §8 #6 | No decision yet | **D1 proposal.** A3 asks whether "user opinions" include Page 3 reactions. → `ADM`; Q08. |

### 1e. Article types, categories, resource centre

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C42 | Kinds of content named for the editorial team: expert content, knowledge handbooks, experience articles, syntheses, popularisation information, explanatory and orienting content. | `D2:L0456` (baseline), `D1:L0191` | No decision yet | Only source-level list of article kinds in D1/D2. Q10. |
| HBK-C43 | Resource centre (`educational_resources`): guidance documents (PDF, video). | `D3:L0115–L0117`; A4 `D3-101`, `D3-102` | No decision yet | D3 Priority 4. = HOME-C63. Part of the handbook or separate? Q11. Media → §1i. |
| HBK-C44 | Resource centre: response-scenario templates (Mẫu kịch bản ứng phó). | `D3:L0118`; A4 `D3-103` | No decision yet | = SUB-C12. DEC-027 defers the group-1 scenario template of the questionnaire; a downloadable template must respect CON-008 and CON-007. Q11. |
| HBK-C45 | Resource centre: checklists. | `D3:L0119`; A4 `D3-104` | No decision yet | Q11. |
| HBK-C46 | Resource centre: case studies. | `D3:L0120`; A4 `D3-105` | No decision yet | Overlaps success stories (§1f) and experience articles (C42). Q11. |
| HBK-C47 | Resource centre: FAQs. | `D3:L0121`; A4 `D3-106` | No decision yet | Prototype `/resources/faq` returns 404 (A5 §9). Q11. |
| HBK-C48 | Funding opportunities (`funding_opportunities`): information on funding sources for schools. | `D3:L0122–L0123`; A4 `D3-107` | No decision yet | Fields, owner, update cadence unstated (A4 §8 gaps). Q12. |
| HBK-C49 | The platform is expected to be a direct channel of support on information and administrative procedures, and to connect schools with available financial, staffing and facility resources when needed. | `D2:L0286` (baseline), `D1:L0013` | No decision yet | Context for funding and procedure content (C48, C54); matching itself → `HELP`, `FBK`. |
| HBK-C50 | Earliest draft questionnaire for adapted facilities asks where funding came from, whether government or international support was received, and how the school raised funds successfully. | `D2:L0036–L0038` (A) | Superseded by DEC-027 | **Part A only.** Questionnaires deferred; this knowledge could instead reach the handbook through interviews (C20): Q12. |
| HBK-C51 | Homepage static / CMS content: scientific research — 10–15 papers. | `D3:L0111`; A4 `D3-097` | Consistent with DEC-055 | Now handbook articles (DEC-055). = HOME-C59. Summary vs full text, copyright: Q13. |
| HBK-C52 | Homepage static / CMS content: policy summaries — 5–7 policies. | `D3:L0112`; A4 `D3-098` | Consistent with DEC-055 | Now handbook articles. = HOME-C60. Which policies (CV 6356/UBND-NNMT, CV 5095/SGDĐT-CTTTHSSV, Decision 2530/QĐ-TTg, MoH advice of Dec 2025 — A6 Item 9): Q13. CON-008. |
| HBK-C53 | Earliest draft: the home carries a résumé of new policies being applied by schools, leading to the map. | `D2:L0007` (A); A2 `D2A-009` | No decision yet | **Part A only.** = HOME-C55. "Policy" here means schools' own measures, not official texts — distinct from C52. Q13. |
| HBK-C54 | Static content may use a CMS (Strapi, Contentful) or be hard-coded in the initial phase. | `D3:L0114` (italic aside); A4 `D3-100`; A6 Item 11 | Superseded by DEC-056 | Platform's own editing tools; no external CMS (FR-HOME-023). Handbook tools: HBK-D11. |
| HBK-C55 | Experience content compiled from interviews forms an "experience handbook" (Sổ tay kinh nghiệm) section. | `D2:L0448` (baseline), `D1:L0183` | No decision yet | Is it a category of the handbook, the same as success stories, or a separate section? Q05, Q10. |
| HBK-C56 | Mask and ENT-hygiene guidance and AQI-band advice have authoritative anchors: Ministry of Health advice (04/12/2025) per AQI band; WHO has no child-specific mask recommendation; UNICEF suggests fitted KN95 / KF94 / FFP2. | A6 Items 9–10 (checks `D2:L0060`, `D3:L0050–L0051`, `D1:L0138`) | Consistent with CON-008 | **A6 only.** Candidate references for guidance articles on groups 5–6 (DEC-007). |

### 1f. Success stories

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C57 | If a school has done well on a solution group, users can click to read the story, see the practical experience and learn a suitable way of doing it. | `D2:L0352–L0355` (baseline), `D1:L0085–L0088`, `D2:L0138–L0141` (B); A1 §3.3 | No decision yet | Moved from MAP (§4.8). = MAP-C47, SUB-C81. FR-MAP-021 already shows the approved note and attachments of *implemented (verified)* groups. Whether the school page also links to success stories / articles: Q06. |
| HBK-C58 | Earliest draft: for each solution group, a function to click and follow (theo dõi) the story or achievement of any school that has implemented it (if any). | `D2:L0021` (A); A2 `D2A-025`, §8 #17 | No decision yet | **Part A only.** = MAP-C48, SUB-C80. "Theo dõi" may mean read or subscribe (→ `NOTIF`, Q23). Implies a link from a solution group to stories (Q20). |
| HBK-C59 | Once an implemented group shows on the map, the school may add advice in the note (optional); interested schools usually contact it themselves. | `D2:L0443–L0444` (baseline), `D1:L0178–L0179` | Consistent with DEC-027 | FR-SUB-005, FR-SUB-015. The note is the only school-written "story" in the agreed workflow. Q05. |
| HBK-C60 | Success stories (`success_stories`): schools share their implementation experience. | `D3:L0101–L0103`; A4 `D3-090` | No decision yet | D3 Priority 3. = SUB-C79, MAP-C52. Glossary *success story*: "where it lives (handbook or school page) … *to be specified*". Q05. |
| HBK-C61 | Success stories include illustrative images and videos. | `D3:L0104`; A4 `D3-091` | No decision yet | Personal data in images (pupils' faces, names): HBK-D13, CON-001. Types / size → `NFR`. |
| HBK-C62 | An administrator approves success stories before publication; "success story" is a submission type of the admin review queue (with review status, admin feedback, reviewer). | `D3:L0105`, `D3:L0069–L0076`; A4 `D3-065`, `D3-092`, workflow 7 | No decision yet | Moved from SUB (§3.8, Q27). FR-SUB-028 applies the review workflow to submissions, school situation and record changes **only**. Reviewer: moderator (reviews submissions, DEC-015) or editor (handbook content, DEC-015)? Q05. |
| HBK-C63 | Interactions on success stories: like and comment. | `D3:L0106`; A4 `D3-093` | No decision yet | Comments contradict the baseline (`D1:L0098`, V&S §4.1 M3, A3 R8); glossary leaves comments on success stories *to be specified*. "Like" is a reaction → FR-ACC-002. Q08, Q09. Comment moderation is a D3 gap (A4 §8). |
| HBK-C64 | Success stories and case studies come from schools, malls and public facilities. | `D4:L0021`; A5 `D4-028` | Superseded by DEC-001 | **D4 only.** = SUB-C94. Schools-only part kept by C60. |
| HBK-C65 | Schools that already have solutions can raise their reputation and their power to inspire through the platform. | `D2:L0286` (baseline), `D1:L0013` | No decision yet | Motivation for school authors; must not become a ranking (FR-MAP-012, HBK-D15). |

### 1g. Reactions, sharing, comments

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C66 | Under handbook articles, users can leave reaction icons (biểu tượng cảm xúc) or share to other social networks. | `D2:L0364` (baseline), `D1:L0098`; A1 `D1-088` | Consistent with DEC-013 | Moved from ACC (§1.9). DEC-013 / FR-ACC-002: only signed-in users react; sharing is not restricted by any decision (HBK-D01). Which icons: Q08. Networks: Q09. |
| HBK-C67 | Handbook articles have reactions and sharing only — no comments. Part B allowed comments; Part C / D1 removed them. | `D2:L0364` (baseline), `D1:L0098` vs `D2:L0150` (B); A3 §4 Page 3 row, R8 ("suggest C/D1: no comments") | Consistent with DEC-004 | V&S §4.1 M3 says "no comments". A3 judges the removal deliberate (A3 §5). Scope (all articles incl. success stories?): Q09. |
| HBK-C68 | Part B: under articles users can leave comments, opinions, reaction icons or share — "functioning like an ordinary newspaper". | `D2:L0150` (B) | No decision yet | Earlier version; contradicts V&S §4.1 M3 (approved, no comments) and C67. Listed for traceability. |
| HBK-C69 | Comments are excluded (on the feedback board) to limit personal attacks and keep the website focused on being a quality information source on air pollution. | `D2:L0379` (baseline), `D1:L0113–L0114` | No decision yet | Rationale stated for M4; A3 R8 applies it to the handbook. Borderline `FBK`. |
| HBK-C70 | Feedback-board reactions are "functional": the user clicks "Opinion" and chooses Support, Need, Innovate or Verify; the website is not designed for casual interaction. | `D2:L0373–L0377` (baseline), `D1:L0104–L0111`; A1 `D1-093`, `D1-095` | No decision yet | Borderline `FBK`. Glossary *Opinion* is defined for feedback reports only. Whether handbook "reaction icons" are these four options is not stated (A1 §8 #17, W4): Q08. |
| HBK-C71 | With a general-user ("Student") account, use is almost the same as without signing in: Page 3 (handbook) and Page 4 do not change. | `D2:L0397` (baseline), `D1:L0132`, `D2:L0180` (B); A1 `D1-119` | Conflicts with DEC-013 | = ACC-C06. Read literally, visitors could react; DEC-013 and FR-ACC-002 reserve reactions for signed-in users. Reading stays open to all (FR-ACC-001). |

### 1h. Search and navigation

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C72 | The knowledge repository is a searchable database of air-quality management strategies. | `D4:L0019–L0020`; A5 `D4-026` | No decision yet | **D4 only.** "Searchable" remains valid for schools (A5 §10). No D1–D3 source asks for search. Q14. |
| HBK-C73 | Strategies in the repository are categorised by facility type. | `D4:L0020`; A5 `D4-027` | Superseded by DEC-001 | **D4 only.** |
| HBK-C74 | The experience handbook is available to general users and to visitors. | `D2:L0448` (baseline), `D1:L0183`; A1 §3.4 | Consistent with DEC-013 | = FR-ACC-001 (not restated). |
| HBK-C75 | The home's "key news" extracts the most recently updated handbook content to introduce it to (new) users; clicking leads to the handbook. | `D2:L0327` (baseline), `D1:L0060`, `D2:L0114` (B: "người dùng mới vào"); A1 `D1-058` | Consistent with DEC-054 | = HOME-C50; agreed FR-HOME-019 (three latest, provider content excluded). "Updated" vs "published" date: Q03. |

### 1i. Media

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C76 | Handbook items can carry images and video (success stories) and PDF documents and video (guidance documents). | `D3:L0104`, `D3:L0117`; A4 `D3-091`, `D3-102` | No decision yet | Allowed types, size, storage, hosting of video (upload vs embed) → `NFR` (as DEC-034 did for submission attachments). Q15. |
| HBK-C77 | The infographic is visual and easy to understand, possibly simplified from the handbook. | `D2:L0322` (baseline), `D1:L0055` | Consistent with DEC-053 | Agreed as FR-HOME-016 (text with illustrations); listed because the editing tools that produce it are the handbook's (DEC-056, HBK-D11). |

### 1j. Links with other modules

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C78 | The infographic's information may be simplified from the handbook (Page 3) or written separately; the handbook is the in-depth, referenced version. | `D2:L0322` (baseline), `D1:L0055`, `D2:L0110` (B); A1 `D1-054` | Consistent with DEC-053 | DEC-053: summarised from handbook articles with a "read more" link (FR-HOME-016) → HBK-D10. |
| HBK-C79 | The feedback board and the handbook are linked: operators compile articles from feedback (C21); unanswered issues may be compiled into research for public bodies. | `D2:L0381`, `D1:L0116`, `D1:L0123` | No decision yet | Borderline `FBK`. Whether research compiled from feedback is published in the handbook: Q17. |
| HBK-C80 | Earliest draft "Page 3" is "Individuals and schools adapt to each pollution response scenario": daily per-school recommendations from the school situation and research-team recommendations. | `D2:L0063–L0064` (A); A2 `D2A-077`–`D2A-079`, §3 | Superseded by DEC-004 | **Part A only. Different meaning of "Page 3":** this is now M6 personal dashboard (area `DASH`), not the handbook. Do not merge. |
| HBK-C81 | The dashboard shows response scenarios per pollution level that schools should apply; staff may consult and integrate them into their own scenario, but they do not replace school rules. | `D1:L0137–L0138`, `D2:L0402–L0403` (baseline) | No decision yet | Borderline `DASH`. Overlaps the resource-centre scenario templates (C44): Q11. `D1:L0138` "no mandatory regulation" is outdated (CON-008). |

### 1k. Language and demonstrator

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C82 | All handbook source material named in the sources is Vietnamese: school experience, expert interviews, Vietnamese press, circulars and decrees. | `D1:L0094`, `D1:L0096` | Consistent with DEC-012 | Published in English, proper names and legal-text names kept in Vietnamese (DEC-012, CON-006). HBK-D07, Q16. |
| HBK-C83 | Early on, the team expected sections to stay unpublished until official data and expert advice exist ("once conditions are met"). | `D1:L0041` | Consistent with DEC-002 | Demonstrator publishes sample or draft content, labelled (V&S §4.2, SC-2) rather than withholding. HBK-D04, Q26. |

### 1l. Superseded vision and prototype

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-C84 | Implementation guides are adapted for different facility contexts; sector-specific and cross-sector best-practice guides; case studies of adaptations between facility types. | `D4:L0022`, `D4:L0068–L0069`; A5 `D4-029`, `D4-070`, `D4-071` | Superseded by DEC-001 | **D4 only.** Implementation guides as such are kept by `D1:L0032`. |
| HBK-C85 | Discussion forums by facility type, cross-sector working groups, expert Q&A sessions and webinars. | `D4:L0027–L0030` | Superseded by DEC-004 | M8 `Won't (this release)`. Relevant to the prototype "Question" category (C88). |
| HBK-C86 | Marketplace with vendor reviews and recommendations; AI engine adapting successful strategies between facility types. | `D4:L0034`, `D4:L0037` | Superseded by DEC-004 | M8 `Won't`. Vendor reviews would also break the anti-commercialisation rule (C27). |
| HBK-C87 | Prototype `/stories` ("Stories & Strategies", "SchoolAirConnect"): search box; filters Category, School Type (Public / Private / International) and Tags; tabs All Stories / Success Stories / How-To Guides / Questions; popular tags; six mock school stories each showing like and comment counts; "Load More". | `D4:L0003` (prototype link); A5 §9 `/stories` | Consistent with DEC-005 | **v0 prototype only — UI reference.** School type = ownership type (DEC-005) = SCH-C75. Like / comment counts vs C67. Q10, Q14. |
| HBK-C88 | Prototype `/stories/create` ("Share Your Story"): title; category (Success Story / How-To Guide / Question); content; images (PNG / JPG / JPEG, max 5 MB); tags (at least one of 12: Air Filtration, Green Barriers, Monitoring, Low-Cost Solutions, Community Engagement, Education, Health Protocols, Indoor Activities, Urban Greening, Student Engagement, Budget Constraints, Physical Education); "Allow comments" toggle; confirmation "will be reviewed by our team". | `D4:L0003` (prototype link); A5 §9 `/stories/create` | No decision yet | **v0 prototype only.** = SUB-C96. Implies any signed-in school author + review before publication. "Question" category ≈ Q&A (forums are M8 `Won't`): Q27. "Allow comments" vs C67. |
| HBK-C89 | Prototype home: "Featured Cross-Sector Stories" (mock, mall / school / library); navigation "Stories" and "Best Practices" (404); mock statistic "342 Cross-Sector Stories". | `D4:L0002–L0003` (image, prototype); A5 §8–§9 | Superseded by DEC-001 | **Prototype / image only.** Mock statistics also excluded by FR-HOME-024. |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Missing from sources | Versus decisions | Notes |
|---|---|---|---|---|
| HBK-D01 | A visitor (including pupils under 16) can read and share a handbook article; only a signed-in user can react to it. | `D1:L0098` lets "users" react; `D1:L0132` makes signed-in use equal to visitor use. | Implied by DEC-013 (not in sources) | = FR-ACC-001 + FR-ACC-002 applied to M3; mirrors FR-HOME-020. Answers the ACC §1.9 question unless the owner decides otherwise (Q08). |
| HBK-D02 | The *editor* role (granted by an administrator) writes, reviews and publishes handbook articles and keeps provider content in its separate section; a person may hold it with other roles. | Sources name an editorial board, not a platform role or permissions. | Implied by DEC-015 (not in sources) | Glossary *editor*; FR-ACC-017, FR-ACC-018. Permissions → roles matrix. |
| HBK-D03 | Anyone authoring in the platform does so through their one personal account plus a granted role; there is no separate provider, expert or school account type. | `D1:L0032`, `D1:L0094–L0096` name authors but no accounts. | Implied by DEC-010 (not in sources) | A *solution provider* or *expert* author role does not exist (DEC-015 lists four staff roles): Q01. |
| HBK-D04 | In the demonstrator every sample or draft article (and any sample success story, resource or funding item) is visibly labelled as sample or draft. | Sources never mention labelling. | Implied by DEC-002 (not in sources) | SC-2; V&S §4.2 ("handbook articles … sample or draft, labelled"); FR-HOME-007. Label wording: Q04. |
| HBK-D05 | Health-related handbook content is not presented as expert advice until reviewed by qualified experts; until then it carries a draft label (as "Draft — not yet reviewed by experts" of DEC-047 / DEC-053). | `D1:L0041` withholds instead of labelling. | Implied by CON-007 | Which articles are "health-related"; who reviews; how review is recorded: Q04, Q21. |
| HBK-D06 | Handbook guidance (response scenarios, outdoor activity, health advice) does not contradict CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (limit outdoor activity at VN_AQI ≥ 151, suspend or adjust at ≥ 301). | `D1:L0138` says no regulation exists (outdated). | Implied by CON-008 | Applies to scenario templates (C44) and policy summaries (C52). |
| HBK-D07 | Handbook content is published in English, including content drawn from Vietnamese sources; names of schools, wards / communes, Vietnamese authorities and legal texts keep their Vietnamese form. | All source material is Vietnamese (C82). | Implied by DEC-012 (not in sources) | CON-006; V&S risk 1. Who translates, link to originals: Q16. No multi-language support (DEC-012). |
| HBK-D08 | Sample articles and sample success stories are never attributed to a real school; content about a real school's implementation exists only from real, reviewed contributions (or, during a live demonstration, as labelled sample data deleted afterwards). | Not in sources. | Implied by DEC-025 (not in sources) | Glossary *sample data*: "never attached to a real school"; FR-SCH-026, FR-SUB-034. Existing seed posts break this (§4). How to demonstrate success stories: Q05, Q26. |
| HBK-D09 | Each article records whether it is provider content, so that it is shown in the provider section and excluded from home highlights. | `D1:L0060` takes all newest content. | Implied by DEC-054 (not in sources) | FR-HOME-019. |
| HBK-D10 | The handbook holds the article(s) behind the home infographic's "read more" link, covering the three points: effects of air pollution on children's breathing, why children are more sensitive, groups needing special care (e.g. asthma, allergic rhinitis), with sources cited and a draft label until reviewed. | `D1:L0055` allows the infographic to be "written separately". | Implied by DEC-053 (not in sources) | FR-HOME-016, FR-HOME-017; CON-007. |
| HBK-D11 | Handbook articles are written and edited with the platform's own editing tools (text with illustrations), the same tools editors use for the home text blocks (about, infographic); no external CMS. | `D3:L0114` proposes Strapi / Contentful or hard-coding. | Implied by DEC-056 (not in sources) | FR-HOME-023. Rich-text features, image insertion, preview: Q03, `ADM`. |
| HBK-D12 | Research papers and policy summaries appear as handbook articles; there are no testimonials in the handbook or elsewhere in the first release. | `D3:L0111–L0113` place them on the home. | Implied by DEC-055 (not in sources) | FR-HOME-025. |
| HBK-D13 | Articles, success stories, images and videos contain no personal data about pupils or other individuals (e.g. faces, names, health details) unless lawfully consented; editors (or reviewers) check this before publication, as moderators do for submission attachments. | Not in sources (`D3:L0104` asks for images and video). | Implied by DEC-011 (not in sources) | CON-001; parallels DEC-034 and FR-SUB-030. Consent rules for named experts / staff: Q02. |
| HBK-D14 | Handbook content does not present the platform as an official body: policy summaries and analyses of circulars / decrees cite the official text and are not presented as official interpretation or certification; partner names appear only after a formal agreement. | `D1:L0096` (analysis of decrees) is silent on framing. | Implied by DEC-003 (not in sources) | CON-004; FR-SUB-033. |
| HBK-D15 | Handbook content about schools (success stories, highlights of experience) never grades or ranks schools and offers no "top schools" listing. | Not in sources. | Implied by DEC-008 (not in sources) | DEC-039, FR-MAP-012; `D1:L0160`. |
| HBK-D16 | Articles that mention air-quality values or levels state which index they refer to (VN_AQI or US AQI) and never present a value as measured at a school. | Not in sources. | Implied by DEC-009 (not in sources) | DEC-044; glossary "Do not use" (*real-time*, *at the school*). |
| HBK-D17 | Any link from handbook content to solution groups uses the administrator-editable list of solution groups (initially six); articles tied to a retired group stay readable. | `D2:L0021` (A) links stories to items; no source defines the link. | Implied by DEC-007 (not in sources) | FR-SUB-001, FR-SUB-002. Q20. |
| HBK-D18 | The demonstrator lets reviewers see the handbook workflow end to end with test accounts (e.g. an author submits, an editor reviews and publishes, the article appears with its label). | Not in sources. | Implied by DEC-002 (not in sources) | SC-1; FR-ACC-032 (test editor account). Exact workflow depends on Q01, Q03. |
| HBK-D19 | The handbook is named "Handbook" in the interface and navigation, and its items "articles". | Sources use "Trang 3", "sổ tay"; prototype "Stories"; code "Resources". | Implied by DEC-004 (not in sources) | Glossary *handbook*, *article*; FR-HOME-006. Existing code diverges (§4). |

---

## 3. Open questions and gaps

| # | Question | Refs |
|---|---|---|
| Q01 | **Who authors through the platform, with which account and role** (moved from ACC). Options: (a) only *editors* write in the platform; schools, providers, experts and the research team send material outside it and the editor publishes with attribution; (b) a *school representative* can also draft an article or success story (e.g. from "My school", DEC-040) for editor review; (c) a new role for *solution provider* authors (and/or *expert* authors), granted by an administrator, limited to the provider section; (d) operators may draft articles from feedback (`D1:L0116`). DEC-010 requires one personal account + roles; DEC-015 lists only four staff roles. | `D1:L0032`, `D1:L0094–L0096`, `D1:L0116`, `D1:L0179–L0183`, `D1:L0197`; HBK-C14, C16, C20–C22, C26, D02, D03; ACC Q14; A1 §8 #23 |
| Q02 | **Author attribution shown on an article.** School name, person's name, provider company, "Editorial team", interviewed expert? FR-ACC-011 forbids showing users' personal information; named experts or staff need consent (CON-001). For content compiled from interviews, credit the school? Existing code shows "School ID: n". | HBK-C14, C20, D13; FR-ACC-011; §4 |
| Q03 | **Editorial workflow and states.** Draft → in review → published → unpublished / archived? Reuse the review states of DEC-029 (*pending*, *approved*, *changes requested*, *rejected*) for contributed content? Does a second editor review an editor's own article? Edit after publication: new review? Show "published" and "last updated" dates (`D1:L0060` "newest updated content")? Preview before publishing? | `D1:L0095`, `D1:L0060`; `D3:L0105`; HBK-C28, C62, C75, D11 |
| Q04 | **Labels and expert review.** Which articles count as health-related (CON-007) and get "Draft — not yet reviewed by experts"? Which get "Sample" (fictitious demonstrator content, SC-2)? Can an article be both? Per-article label, section banner, or both? Publish labelled drafts (as DEC-047 / DEC-053) or withhold until reviewed (`D1:L0041`)? | `D1:L0041`, `D1:L0215`, `D1:L0248`; HBK-C32, C33, C39, C83, D04, D05; V&S §4.2 |
| Q05 | **Success stories** (moved from SUB and HOME Q12). (a) What are they: a handbook article category, a section of the school page, or both? Same as the "experience handbook" (`D1:L0183`) and "case studies" (`D3:L0120`)? (b) Who writes: the school representative (D3) or an editor after interview (`D1:L0179–L0183`)? (c) Reviewed by a moderator (D3 queue `D3:L0072`, `D3:L0105`) or an editor (DEC-015)? (d) Must it be linked to a solution group with status *implemented (verified)*? (e) Images and video (`D3:L0104`)? (f) Like and comment (`D3:L0106`) or the handbook's reactions only? (g) Eligible for home highlights (FR-HOME-019)? (h) How to show one in the demonstrator without attaching it to a real school (DEC-025, HBK-D08)? | `D3:L0101–L0106`, `D3:L0072`; `D1:L0177–L0183`, `D1:L0085–L0088`; `D2:L0021` (A); HBK-C55, C57–C63; SUB Q27; glossary *success story* |
| Q06 | **School page links** (moved from MAP). Does the school page list the school's success stories and related articles, beyond the approved note and attachments of FR-MAP-021? Does an article about a school link back to its school page? | `D1:L0085–L0088`, `D2:L0021` (A), `D1:L0091`; HBK-C57, C58; MAP Q11, Q12 |
| Q07 | **Who interviews schools and compiles content:** editorial board (`D1:L0094`) or operations board (`D1:L0179`)? Under DEC-015: operator contacts the school, editor writes? Does the platform record that an article was compiled from an interview (and with whose consent)? | `D1:L0094`, `D1:L0179–L0183`, `D1:L0193`; HBK-C16, C20 |
| Q08 | **Reactions on articles** (moved from ACC). (a) Which icons: generic emoji, a single "like" (`D3:L0106`, prototype), the four *opinions* of the feedback board (Support / Need / Innovate / Verify — "Verify" makes little sense on an article), or a "helpful" mark? The existing code uses 1–5 star ratings. (b) Confirm sign-in is required (FR-ACC-002, HBK-D01). (c) One reaction per user per article, changeable? (d) Counts public? (e) Used for anything (ordering, highlights, analytics)? (f) Are reactions among the "user opinions" reviewed by staff (`D1:L0030`)? (g) On account deletion, kept anonymised (as DEC-021 for opinions) or removed? | `D1:L0098`, `D1:L0107–L0114`, `D1:L0030`; `D3:L0106`; HBK-C66, C70, C71, D01; A1 §8 #17; ACC Q17 |
| Q09 | **Comments and sharing.** Confirm no comments anywhere in the handbook, including success stories (`D1:L0098`, V&S §4.1 M3) vs `D2:L0150` (B), `D3:L0106`, prototype "Allow comments". Sharing: which networks (e.g. Facebook, Zalo) or "copy link" only; each article with its own shareable URL; share preview metadata (→ `NFR`). | HBK-C63, C66–C69, C87, C88; A3 R8 |
| Q10 | **Categories, topics and tags for the first release.** Candidate dimensions from the sources: content kind (implementation guide / how-to, experience or success story, research summary, policy summary, FAQ, checklist, template, funding opportunity, provider content — `D1:L0191`, `D3:L0111–L0123`, DEC-055); topic per solution group (DEC-007); "topics" of the editorial board (`D1:L0097`); school level / ownership type (prototype "School Type"); prototype tags (12). Which lists, fixed or editable, and by whom (editor or administrator)? | HBK-C18, C42–C55, C87, C88, D17 |
| Q11 | **Resource-centre items in the first release.** Which of PDF / video guides, response-scenario templates, checklists, case studies and FAQs (`D3:L0115–L0121`, Priority 4) are in the demonstrator, and are they handbook articles with attachments or a separate "resources" section? Scenario templates: allowed before the group-1 template is designed by experts (DEC-027), and consistent with CON-008; relation to dashboard response scenarios (`D1:L0137`). | HBK-C43–C47, C81; DEC-027; CON-007, CON-008 |
| Q12 | **Funding opportunities.** An article type, or a list with fields (funder, amount, eligibility, deadline, link, last checked)? Who keeps it current; expired items hidden? The demonstrator must not show invented grants as real (existing seed data does — §4). Does knowledge on how schools funded equipment (`D2:L0036–L0038`, A) belong here? | `D3:L0122–L0123`, `D1:L0013`; HBK-C48–C50 |
| Q13 | **Research papers and policy summaries** (moved from HOME). Summaries with a link to the original, or hosted full texts (copyright, `NFR`)? How many in the demonstrator (D3 says 10–15 and 5–7)? Which policies: CV 6356/UBND-NNMT, CV 5095/SGDĐT-CTTTHSSV, Decision 2530/QĐ-TTg, Ministry of Health advice (A6 Item 9) — and schools' own policies (`D2:L0007`, A)? Legal review (`D1:L0218`)? Re-check each school year (A6 Item 9)? Sources list for editors (`D4:L0090`)? | `D3:L0111–L0112`, `D2:L0007`, `D1:L0096`, `D1:L0218`, `D4:L0090`; HBK-C24, C36, C51–C53, D12, D14 |
| Q14 | **Search and filters.** Full-text search (title, summary, body, tags)? Filters by category, topic / solution group, tag, origin (editor / school / provider), school level or ownership type? Sorted newest first? Diacritics-insensitive search for Vietnamese proper names (as FR-MAP-013)? Pagination or "load more"? Does search cover the provider section, and with its warning? | `D4:L0020`; prototype `/stories`; HBK-C72, C87; existing code (§4) |
| Q15 | **Media.** Images, video (upload or embed from a video platform?), PDF; allowed types and size limits (prototype: PNG / JPG / JPEG ≤ 5 MB) → `NFR`; image alt text (accessibility, `NFR`); a cover image per article (existing code requires one)? | `D3:L0104`, `D3:L0117`; HBK-C61, C76, C88, D13 |
| Q16 | **Translation of Vietnamese sources.** Who translates; is the original title and link to the Vietnamese source shown; are legal citations kept in Vietnamese with an English gloss; is a "translated from Vietnamese" note shown? | `D1:L0096`; DEC-012; HBK-C17, C82, D07 |
| Q17 | **Articles compiled from feedback** (`D1:L0116`). Drafted by operators, published by editors? How are feedback reports anonymised in them (DEC-011)? Is research compiled from unresolved issues (`D1:L0123`) published in the handbook? | HBK-C21, C79 |
| Q18 | **Provider section rules.** Who qualifies as a solution provider; how the warning is shown (once on entry, on every article, both); a "Provider content" label on each article; may providers mention prices, brands, contact details; may school articles name suppliers (`D1:L0094` "choice of supplier") or mask brands (A6 Item 10); conflict-of-interest disclosure; are provider articles reachable from search, categories and solution-group links? | `D1:L0094–L0095`, `D2:L0060` (A); HBK-C26–C31, D09 |
| Q19 | **Notifications.** Notify an author of the review outcome; notify editors of new contributions; let users "follow" new stories (`D2:L0021` "theo dõi", A)? → `NOTIF`. | `D2:L0021` (A), `D1:L0025`; HBK-C58 |
| Q20 | **Links from a solution group to related articles.** From the map filter, the school page group row (FR-MAP-021, FR-MAP-024) or a group description: show "related articles" by solution-group tag? | `D2:L0021` (A), `D1:L0085–L0088`; HBK-C58, D17 |
| Q21 | **"Air-quality barriers"** (hàng rào chất lượng không khí, `D1:L0022`): a term to keep in the UI, or reworded (e.g. "protective measures")? And **expert reviewers**: who (ASM-004), is "reviewed by / on" shown on the article, how often re-reviewed? | `D1:L0022`, `D1:L0215–L0219`, `D1:L0280`; HBK-C01, C33–C38; A1 §8 #26 |
| Q22 | **Account deletion and role removal.** Articles written by a school representative who leaves: kept and credited to the school (as FR-ACC-028 for submissions)? Reactions of a deleted account: kept anonymised or removed (DEC-021 covers feedback and opinions only)? | DEC-021; FR-ACC-028, FR-ACC-031; HBK-C14 |
| Q23 | **Who may manage the handbook structure** (categories, tags, provider section text, warning text): editor or administrator? → roles matrix, `ADM`. | DEC-015; HBK-D02 |
| Q24 | **Priorities.** D4 makes the knowledge repository critical (`D4:L0039`); D3 puts success stories at Priority 3 and the resource centre / research / policy content at Priority 4. Which handbook features are Must / Should / Could for the demonstrator? | `D4:L0039`, `D3:L0081`, `D3:L0107`; HBK-C12 |
| Q25 | **Page name and route.** "Handbook" (glossary, FR-HOME-006) vs "Resources" / "Knowledge Hub" (existing code) vs "Stories" (prototype). Is the provider section a sub-page with its own route? | HBK-D19; §4 |
| Q26 | **Demonstrator content.** How many sample articles and of which kinds? May real third-party content (e.g. a summary of CV 5095) be published as *draft* (real, unreviewed) rather than *sample* (fictitious)? Is a fictitious, unnamed school allowed as author of sample success stories, given that sample schools were dropped (DEC-025)? | DEC-002, DEC-025; SC-2; V&S §4.2; HBK-C83, D04, D08 |
| Q27 | **User questions.** The prototype has a "Question" category ("Seeking Advice…"). Is asking questions part of the handbook, or left to the feedback board (M4) and help requests (M7), since forums and expert Q&A are M8 `Won't` (DEC-004)? | prototype `/stories`; `D4:L0028–L0030`; HBK-C85, C88 |
| Q28 | **Article page content.** Which fields: title, summary, body, cover image, category, tags, related solution group(s), origin / author, published and updated dates, references list (`D1:L0055` "clear references"), label (sample / draft / provider), reactions, share? | `D1:L0055`, `D1:L0095`; HBK-C04, D04, D05 |

---

## 4. Coverage note

**Decision and product documents read:** `decision-log.md` v0.3 (ISS-001–014,
DEC-001–059 in full); `glossary.md` v1.2 (all, esp. §2 roles, §6 handbook,
§7 *opinion*, "Do not use"); `vision-and-scope.md` v1.3 (all, esp. §2.1
BR-004, §2.2 SC-1/SC-2, §3.1–3.2, §4.1 M3, §4.2, §4.3, §5 CON-001, CON-004,
CON-006, CON-007, CON-008, §6 ASM-004/005, §7 risks 1, 4); `requirements-register.md`
(areas table; ACC §1.1–1.9; SCH FR-SCH-024–027; SUB FR-SUB-001–034, §3.8;
MAP FR-MAP-001–027, §4.7–4.8; AQ §5.8; HOME §6.1–6.8); `sources/README.md`;
`HOME_candidates.md` (format, §1e–1g, §2, §3, §4); HBK-relevant rows of
`ACC_candidates.md` (C06, C43, C44, C46, D11, Q14, Q17), `MAP_candidates.md`
(C47, C48, C50–C52, Q11, Q12), `SUB_candidates.md` (C12, C29, C77, C79–C83,
C94–C96, D07, Q27), `SCH_candidates.md` (C75).

**Extractions opened:** `D1_proposal_latest.txt` L0001–L0334 (all, in full);
`D2_proposal_drafts.txt` Part A L0001–L0064 (all); Part B L0084, L0090,
L0110, L0114, L0136–L0150, L0164, L0172, L0180, L0216–L0236 and every keyword
hit; Part C L0285–L0286, L0293, L0299, L0322, L0327, L0350–L0364, L0381,
L0397, L0441–L0448, L0455–L0456, L0460, L0462, L0468, L0475, L0477, L0480,
L0484, L0489–L0490, L0513, L0545, L0586, L0595 and every keyword hit;
`D3_data_web.txt` L0001–L0135 (all); `D4_ai_platform.txt` L0001–L0101 (all).

**Analysis reports, sections read:** A1 §2 rows `D1-021`, `D1-038`, `D1-039`,
`D1-054`–`D1-061`, `D1-077`–`D1-095`, `D1-159`–`D1-169`, `D1-211`; §3.4; §4
"Other actors"; §5 W4, W5; §6 handbook row; §7; §8 #1–#28 (esp. #17, #23,
#26); §10 glossary rows. A2 §1 table, §2 rows `D2A-008`, `D2A-009`,
`D2A-025`, `D2A-077`–`D2A-079`, `D2A-086`, `D2A-094`, §3 Page 3, §8 #17, #20.
A3 §2 Part A→B notes, §3 table (all rows), §4 Page 3 and Page 4 tables, §5
Part-B-only list (#12, #15), §6 D1-only list, §7 R8, R9, §8 #6. A4 §1
highlights, §2 rows `D3-065`, `D3-090`–`D3-107`, §5 data table, §6
workflows 7 and 10, §8 (all). A5 §1–§3 (rows `D4-026`–`D4-029`, `D4-048`,
`D4-070`–`D4-072`, `D4-090`), §5 Q6, §8 image, §9 `/stories`,
`/stories/create`, §10, §11 #10, #19. A6 Items 9, 10, 11, §4 P2 items
12–13, §5 item 7.

**Search terms (grep over extractions and reports):** sổ tay, Trang 3, bài
viết, biên tập, Ban Biên tập, bình luận, cảm xúc, chia sẻ lên, mạng xã hội,
nhà cung cấp, câu chuyện, phỏng vấn, kinh nghiệm, chuyên gia, success,
story / stories, resource, funding, educational, FAQ, checklist, case
stud, CMS, research paper, polic, handbook, editorial, provider, comment,
reaction, repository, search, tag, categor.

**Absences confirmed by search:** no source (D1–D3) defines an article's
fields, categories, tags, search or filters (only D4 "searchable" and the
prototype); no source says how schools, providers, experts or the research
team submit content, or with which account (A1 §8 #23); no source defines a
review workflow for school-written or editor-written articles (only provider
moderation `D1:L0095` and D3 approval of success stories `D3:L0105`); no
source names the handbook's reaction icons or says whether they need an
account; no source mentions labels (sample / draft), translation, author
attribution, publication dates, references format, media size limits, or
notifications for handbook content; D3's resource centre, funding
opportunities, research papers and policy summaries appear nowhere in
D1 / D2; no source links an article to a solution group except Part A's
"follow the story per item" (`D2:L0021`) and the map's "read the story"
(`D1:L0085–L0088`); no source defines "air-quality barriers".

**Source-standing flags:** Part A only — HBK-C25, C50, C53, C58, C80;
Part B differences noted in C02, C14, C19, C27, C68; D1 yellow proposal —
HBK-C41; D3 Priority 3 — C60–C63; D3 Priority 4 — C43–C48, C51, C52, C54;
D4 only — C12, C24, C38, C64, C72, C73, C84–C86; prototype / image only —
C87–C89; A6-only facts — C31, C56.

**Existing code (context only, not a source).** Read
`apps/frontend/src/components/pages/ResourcesPage.tsx`,
`apps/backend/src/modules/post/` (controller, service, DTO),
`apps/backend/src/modules/rating/` (controller, service, DTO),
`apps/backend/src/entities/post.entity.ts`, `rating.entity.ts`,
`packages/shared-types/src/enums.ts` (`PostType`, `RateStar`),
`apps/frontend/src/lib/routes.ts`, `components/layout/Header.tsx` (nav line),
`apps/data/posts_data.json` (50 posts), `ratings_data.json`,
first record of `schools_data.json`. Divergences from sources and decisions:
1. **Naming.** Route `/resources`, nav label "Resources", page title
   "Knowledge Hub: Best Practices for Clean Air" — glossary term is
   *handbook* (FR-HOME-006, HBK-D19, Q25).
2. **Authors.** `POST /posts` is restricted to the `school` role and every
   post requires a `school_id`: only schools can author; no editor,
   provider or expert authors, no provider section and no warning
   (HBK-C14, C26–C29, D02, D09). Roles `admin` / `school` / `student` with
   three logins contradict DEC-010.
3. **No editorial workflow.** A post is public as soon as it is created
   (`published_at` defaults to now); no draft, review, label or expert
   review (HBK-C28, D04, D05, Q03).
4. **Types.** `PostType` = case_study, best_practice, research, news, guide,
   other. "News" and "best practice" have no source basis; no success
   story, policy summary, FAQ, checklist, template, funding or provider type
   (Q10).
5. **Ratings, not reactions.** `ratings` hold 1–5 stars per (post, student);
   only the `student` role may rate; the `student_id` is taken from the
   request body, not from the signed-in token, so a user can rate in
   another user's name (authorisation hole); the average is public. Sources
   ask for reaction icons and sharing (`D1:L0098`) or likes (`D3:L0106`);
   no star ratings. No rating UI exists in the frontend (Q08).
6. **Attribution.** Cards show "School ID: n" (raw identifier) and a date
   (Q02).
7. **Media.** One cover image URL is mandatory (seed uses picsum.photos);
   no video, PDF or attachments (Q15).
8. **No article page, no sharing, no comments.** Cards look clickable but
   lead nowhere; there is no per-article URL, share action or reaction
   (HBK-C66, Q09). Absence of comments matches C67.
9. **Search and filter.** Client-side search on title, description and
   content; filter by type only; no tags, solution-group topic or school
   type (Q14).
10. **Seed content breaks decisions.** The 50 English seed posts are
    fictitious but presented as real and **attributed to real schools**
    (e.g. school 1 = "Trường Trung học phổ thông Tây Sơn": "How our school
    reduced indoor air pollutants by 40%… attendance increased by 12%") —
    contradicts DEC-025 and the glossary *sample data* (HBK-D08) and SC-2
    (no sample label). Several posts state **invented official facts**:
    "The Ministry of Education has announced new air quality standards…
    PM2.5 below 35 μg/m³… effective January 2024" and "500 million VND in
    grants" — contradicts CON-007, CON-008, DEC-003 / CON-004 (HBK-D06,
    D14, Q12). Some copy uses facility wording ("your facility",
    DEC-001).

**Not repeated here (covered by agreed rows):** visitors read the handbook
without an account (FR-ACC-001); reactions need sign-in (FR-ACC-002); no
personal information shown (FR-ACC-011); staff roles and several per person
(FR-ACC-017, FR-ACC-018); test accounts (FR-ACC-032); optional note and
attachments public once approved (FR-SUB-005, FR-SUB-007, FR-SUB-015,
FR-MAP-021); moderators check personal data (FR-SUB-030); "verified" ≠
certification (FR-SUB-033); live-demonstration data labelled sample
(FR-SCH-026, FR-SUB-034); no ranking (FR-MAP-012); navigation item
"Handbook" (FR-HOME-006); demonstrator line (FR-HOME-007); infographic
"read more" and draft label (FR-HOME-016, FR-HOME-017); three latest
articles without provider content (FR-HOME-019); editors' own tools for home
text (FR-HOME-023); no testimonials (FR-HOME-025).

**Counts:** Section 1 — 89 candidates (13 purpose, 12 content origins &
authors, 6 provider content, 10 editorial workflow & review, 15 article
types / categories / resource centre, 9 success stories, 6 reactions /
sharing / comments, 4 search & navigation, 2 media, 4 links with other
modules, 2 language & demonstrator, 6 superseded vision & prototype). Of
these: 41 Consistent (34 with a DEC — 13 DEC-004, 7 DEC-015, 3 DEC-053,
2 DEC-013, 2 DEC-054, 2 DEC-055, 1 each DEC-002, DEC-005, DEC-009,
DEC-012, DEC-027 —; 7 with a CON — 6 CON-007, 1 CON-008), 10 Superseded
(4 DEC-001, 3 DEC-004, 2 DEC-027, 1 DEC-056), 1 Conflicts (DEC-013,
= ACC-C06), 37 No decision yet. Section 2 — 19 decision-implied candidates
(HBK-D01–D19). Section 3 — 28 open questions.
