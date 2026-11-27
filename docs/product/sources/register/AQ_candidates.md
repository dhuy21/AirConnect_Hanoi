# AQ — Requirement candidates: air-quality data (shared by M1, M2, M6)

Working input for the requirements register (area `AQ`). Candidates only:
nothing here is an agreed requirement. Terms follow `glossary.md` v1.2
(*AQI*, *VN_AQI*, *US AQI*, *pollution level*, *monitoring station*
— *reference station* / *sensor* —, *nearest station*, *official source*,
*interim source*, *alert*, *daily recommendation*, *research-team
recommendations*, *linked school*, *personal dashboard*, *response scenario*,
*school situation*, *sample data*, *demonstrator*, *visitor*, *general user*).
Source terms such as "thời gian thực" (real-time), "API chính / dự phòng"
(primary / backup API), "Trang 0 / Trang 1", "tài khoản Student" are quoted
only where the statement is about that source term. Glossary "Do not use":
*real-time air quality* → *hourly, with source and time*; *air quality "at the
school"* → *nearest station*.

Source standing (`sources/README.md`): D2 Part C (`D2:L0274–end`) is the
baseline; D1 equals Part C plus yellow-highlighted edits (proposals only,
`A3` §3); D2 Part A (`L0001–L0064`) is the earliest version; D2 Part B
(`L0065–L0273`) is intermediate; D3 is the baseline for data and its
yellow/red highlights mean important / priority (`A4` §1: in this area
yellow on `D3:L0015`, `L0017`, `L0022`, `L0027`, `L0032`; red only on the
label "Chú ý" of `L0018`); D4 is a superseded cross-sector vision; the v0
prototype linked at `D4:L0003` and the embedded image at `D4:L0002` are UI
references only (the image shows no air-quality content, `A5` §8). A6 facts
are external constraints verified 2026-11-23 and cite the D-line they check.

Column "Versus decisions" uses exactly one of: *Consistent with DEC-x* /
*Implied by DEC-x (not in sources)* / *Superseded by DEC-x* /
*Conflicts with DEC-x* / *No decision yet*. Where no DEC applies but an
approved constraint does (`CON-002`, `CON-007`, `CON-008`), the constraint is
named in the same pattern. "V&S" = Vision & Scope v1.3 (approved).

Agreed requirements of areas `ACC`, `SCH`, `SUB`, `MAP` are referenced by ID
and not restated — in particular FR-MAP-022 (school page: nearest station,
distance, latest hourly value, labelled with source, index and time),
FR-SCH-015 (school location, no Google Geocoding), FR-SCH-016 (school
situation incl. monitoring method), FR-SUB-031 (group 1 note against the Hanoi
directives), FR-MAP-007 (marker palette distinct from pollution-level
colours). Overlaps with other candidate files are marked "= SCH-Cnn /
MAP-Cnn".

D1 ↔ D2 Part C line equivalences used below (content identical unless a D1
yellow edit is flagged): `D1:L0020`=`D2:L0291`; `L0041`=`L0308`;
`L0043`=`L0310`; `L0044–L0047`=`L0311–L0314` (D1 adds the clause "dựa trên
chỉ số AQI hiện tại", **D1 proposal**, editorial); `L0048`=`L0315`;
`L0049`=`L0316`; `L0135–L0139`=`L0400–L0404`; `L0207`=`L0472`;
`L0208`=`L0473`; `L0212`=`L0477`; `L0215`=`L0480`; `L0216`=`L0481`;
`L0239`=`L0504`; `L0246`=`L0511`; `L0280`=`L0545`; `L0287`=`L0552`. D1 yellow
edits touching this area: `D1:L0019` (objective 0, real-time), `D1:L0026`
(Trang 0 home shows current pollution), `D1:L0028` (student dashboard, "daily"
indices), `D1:L0044` clause (`A3` §3 rows 4, 6, 8, 13) — marked **D1
proposal**.

---

## 1. Candidates

### 1a. Index and pollution levels

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C01 | The AQI is the one mandatory parameter of the air-quality data; the other parameters need not all be present. | `D3:L0019–L0020`; A4 `D3-017`, `D3-018` | Consistent with DEC-009 | No source names which index (A4 §8 gaps). DEC-009 fixes VN_AQI as target. |
| AQ-C02 | Colours are driven by the current AQI so users recognise the level at a glance: green = good air; yellow–orange = take care; red–purple = harmful to health, especially for children. | `D2:L0311–L0314` (baseline), `D1:L0044–L0047`, `D2:L0102` (B); A1 `D1-049`; A3 §3 row 13 | Consistent with CON-002 | Clause "based on the current AQI" is a **D1 proposal** (editorial). Only three colour groups; VN_AQI has six bands incl. maroon (AQ-C03). Q03. |
| AQ-C03 | VN_AQI (Decision 1459/QĐ-TCMT of 12/11/2019, no replacement found up to Nov 2026) has six bands: Tốt 0–50 green; Trung bình 51–100 yellow; Kém 101–150 orange; Xấu 151–200 red; Rất xấu 201–300 purple; Nguy hại 301–500 maroon. The sources omit maroon — the level that triggers class suspension. | A6 §1, X2 (checks `D1:L0044–L0047`) | Consistent with CON-002 | A6: ranges stated from knowledge, official PDF not read (A6 §5 #9). Glossary: exact bands *to be specified*; English labels given as examples (Good, Moderate, Poor, Bad, Very bad, Hazardous). Q03. |
| AQ-C04 | Candidate sources use different indices: IQAir US AQI and CN AQI; AQICN/WAQI values "converted to the US EPA AQI"; moitruongthudo.vn VN_AQI. US EPA changed its PM2.5 breakpoints on 06/05/2024 (Good ≤ 9.0 µg/m³). The same air yields different numbers and categories. | A6 Items 1, 2, 3, 4 (checks `D3:L0014`, `D3:L0016`, `D3:L0133`, `D3:L0018`) | Consistent with DEC-009 | Basis for labelling each value with its own index and for never combining sources. |
| AQ-C05 | Hanoi directives CV 6356/UBND-NNMT (01/12/2025) and CV 5095/SGDĐT-CTTTHSSV (03/12/2025): limit outdoor activities when VN_AQI is "Xấu" or worse (≥ 151); suspend or adjust teaching when VN_AQI ≥ 301; school staff monitor VN_AQI on moitruongthudo.vn. | A6 Item 9 (checks `D1:L0138`, `D2:L0031`, `D2:L0403`) | Consistent with CON-008 | Pollution levels, health messages and any alert thresholds must keep 151 and 301 distinguishable. Not re-verified for 2026–27 (A6 §5 #4). Q14, Q16. |
| AQ-C06 | There is currently no mandatory regulation or minimum standard for school response scenarios per pollution level. | `D2:L0403` (baseline), `D1:L0138`, `D2:L0183` (B) | Conflicts with CON-008 | A6 Item 9: outdated since Dec 2025 — binding directives with VN_AQI thresholds exist (AQ-C05). Borderline DASH / SUB. |
| AQ-C07 | A school may adjust the number of pollution levels in its own response scenario, besides the action for each level. | `D2:L0030` (A); A2 §4 group 1 | Superseded by DEC-027 | **Part A only.** Group 1 template deferred (FR-SUB-003). If revived: school-defined levels vs the platform's VN_AQI levels (Q27). Borderline SUB. |
| AQ-C08 | The project needs expertise in air-quality monitoring and assessment so that the website understands the indices it uses and the limits of the data, and presents them responsibly; the student team cannot build a technical standard for air-quality monitoring on its own. | `D2:L0481`, `D2:L0511` (baseline), `D1:L0216`, `D1:L0246`, `D2:L0250` (B) | Consistent with DEC-009 | DEC-009 adopts the official standard (Decision 1459) instead of building one. Who reviews the AQ presentation: Q29. |

### 1b. Sources, terms and credentials

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C09 | Objective 1: popularise official information on Hanoi's air pollution, so that air quality is followed as seriously as the weather, for young people, children and related adults. | `D2:L0291` (baseline), `D1:L0020`, `D2:L0082` (B) | Consistent with DEC-009 | = BR-001. "Official" (chính thống) → *official source*. |
| AQ-C10 | The home air-quality block and the infographic are not yet published because the team lacks official data and expert advice; they can go online when conditions are met. | `D2:L0308` (baseline), `D1:L0041`, `D2:L0098` (B); A1 `D1-046` | Consistent with DEC-009 | DEC-009 allows a labelled interim source until official data exists (V&S §4.2). Health part → CON-007. |
| AQ-C11 | Earliest draft: the home shows the live daily air-pollution level; the data source is left blank ("Nguồn dữ liệu: "), as are the information sources. | `D2:L0004`, `D2:L0008` (A); A2 `D2A-005`, `D2A-006`, `D2A-011` | Consistent with DEC-009 | **Part A only.** Placeholder now filled by DEC-009. "Daily" → AQ-C38. |
| AQ-C12 | Primary API: IQAir. | `D3:L0014`; A4 `D3-011` | Superseded by DEC-009 | Rejected as primary. A6 Item 1: free tier city-level only, no concentrations (AQ-C15). |
| AQ-C13 | Backup API: AQICN. | `D3:L0016`; A4 `D3-013`, §3 | Consistent with DEC-009 | As an *interim source* (DEC-009 example "US AQI — AQICN"). The backup / failover role is not decided (A4 §3 "failover rule unspecified"; Q08). |
| AQ-C14 | Attention (red): take data from several sources and combine them with statistical and comparison methods to get the most general and objective figure. | `D3:L0018` [R on "Chú ý"]; A4 `D3-015`, `D3-016`, §8 #2 | Superseded by DEC-009 | `Rejected` (statistical fusion). A6 Item 4: averaging indices on different scales gives a number matching no standard; fusion only on raw concentrations, which free sources mostly lack. Also contradicts the primary/backup model of AQ-C12/C13 (A4 §8 #2). |
| AQ-C15 | IQAir API: free Community plan 5 calls/min, 500/day, 10,000/month; city-level data only (US and CN AQI, main pollutant, weather), no pollutant concentrations; station-level data and concentrations need the paid Startup plan; forecasts and 48 h history need Enterprise; prices on request; API terms not public. Site terms (14/07/2026): personal, non-commercial use only; no copying, aggregating, republishing or automated access without permission; attribution to IQAir if permitted. `nearest_city` returns a city aggregate, so every Hanoi school would get the same value; per-school calls for ~3,000 schools exceed the free quota. | A6 Item 1, 1a, 4b (checks `D3:L0014`, `D3:L0026`, `D1:L0135`) | Consistent with CON-002 | Written permission needed for public display (A6 §5 #1). Possible city-level value (Q04). Q01, Q19. |
| AQ-C16 | IQAir's Hanoi web page lists 55 stations from 51 contributors (city portal, embassies, businesses, international schools, individuals), in US AQI; the free API cannot reach individual stations. | A6 1b (checks `D4:L0095`) | Consistent with CON-002 | Community stations are a third station type (Q09). |
| AQ-C17 | AQICN / WAQI API: free with a self-service token (the `demo` token gives samples only); vendor quota 1,000 requests/s; no sale or paid apps; data "cannot be redistributed as cached or archived data"; attribution to WAQI **and** the originating agency (cem.gov.vn or moitruongthudo.vn) is mandatory; public use by a non-profit needs prior e-mail notification, by a for-profit explicit agreement; data unvalidated; terms may change without notice. Values follow the US EPA AQI; ozone uses an hourly "instant cast"; the API returns per-pollutant sub-indices (`iaqi`) rather than raw concentrations (Medium). Hanoi feeds come from cem.gov.vn, moitruongthudo.vn and community or school sensors (e.g. UNIS). | A6 Item 2, X4 (checks `D3:L0016`, `D3:L0015`, `D4:L0096`) | Consistent with CON-002 | CON-002 names attribution and no archive redistribution; the prior notification and the dual attribution are in no decision yet (AQ-D08, Q19, Q20). Meaning of "cached": Q12. |
| AQ-C18 | Reference page: the AQICN Hanoi "US Embassy" station. The US State Department stopped publishing embassy data in March 2025; on 22/11/2026 the page showed "Not Available" and credited cem.gov.vn. | `D4:L0096`; A5 `D4-095`; A6 2b | No decision yet | **D4 only.** Not to be used as a reference station (A6 §4 #14). |
| AQ-C19 | Reference page: the aqi.in dashboard for Hanoi. | `D4:L0097`; A5 `D4-096` | No decision yet | **D4 only.** Terms not verified (A6 §5 #9). |
| AQ-C20 | Reference page: the IQAir air-quality map centred on Hanoi. | `D4:L0094–L0095`; A5 `D4-094` | No decision yet | **D4 only.** = MAP-C75. Role unclear: design reference, data source or competitor. |
| AQ-C21 | Loose note at the end of the data requirements: "Thêm – moitruongthudo.vn (web api) – API" — add Hanoi's environmental-monitoring portal as a source through its web API. | `D3:L0132–L0134`; A4 `D3-116`, §3, §8 | Consistent with DEC-009 | It is the *official source*. A6 Item 3: no API, open-data, download or terms page found; use only under a data-sharing agreement, not by scraping. |
| AQ-C22 | moitruongthudo.vn shows hourly VN_AQI (Decision 1459); on 23/11/2026 it listed 2 measurement points; it is run under the Hanoi Department of Agriculture and Environment (Sở Nông nghiệp và Môi trường, formerly Sở Tài nguyên và Môi trường); Hanoi's school directive points schools to it. One search extract reported the domain briefly expiring on a 30 Nov (Low). | A6 Item 3, X1 (checks `D3:L0133`, `D1:L0239`) | Consistent with DEC-009 | = glossary *official source*. Reliability → stale data (Q07). |
| AQ-C23 | National sources: cem.gov.vn publishes on its own portal; no public API found; its data reach the public through aggregators such as WAQI; the national network has 4 stations in Hanoi (plan for 5), shared online with the city since 18/06/2025; a formal request through UNDP is needed. | A6 3b, Item 3 (checks `D3:L0133`, `D4:L0088`) | Consistent with DEC-009 | The glossary *official source* names only moitruongthudo.vn; whether national stations count as official: Q18. |
| AQ-C24 | Research how to obtain the token key of each API source (the line ends with a colon and nothing follows). | `D3:L0015` [Y][note]; A4 `D3-012` | No decision yet | A6: AQICN token self-service; IQAir key per plan. Storing keys → NFR (Q21). |
| AQ-C25 | An API key from IQAir / AQICN is required. | `D3:L0026`; A4 `D3-023` | No decision yet | IQAir part falls with AQ-C12 unless IQAir becomes the interim source (Q01). |
| AQ-C26 | Integration with existing air-quality monitoring networks. | `D4:L0062`; A5 `D4-066`, §11 #7 | Consistent with DEC-009 | **D4 only.** Networks, formats and protocols unknown (D4 open questions, AQ-C53–C56). |
| AQ-C27 | Open question: besides open data sources, will the platform connect to other external systems? | `D4:L0092`; A5 §6 | No decision yet | **D4 only.** |
| AQ-C28 | The student team has no authority to work officially with the Department of Education and Training, the Department of Natural Resources and Environment or other competent agencies. | `D2:L0504` (baseline), `D1:L0239`, `D2:L0243` (B) | Consistent with DEC-009 | DEC-009: data-sharing request "likely through a partner". Department renamed (A6 X1). Q18. |
| AQ-C29 | UNDP can connect the project with the relevant state agencies. | `D2:L0552` (baseline), `D1:L0287` | Consistent with DEC-009 | Possible route for the data agreement (Q18). Not AQ-specific. |
| AQ-C30 | The project needs air-quality information — AQI data or related indices — stable enough to show to users; personalising at school level or for the area around a school needs more demanding data; this underpins the home and the personal dashboard. | `D2:L0473` (baseline), `D1:L0208`; A1 `D1-181`; A3 R15 | Consistent with DEC-009 | = SCH-C24, MAP-C78. |
| AQ-C31 | The platform must rest on information that is reliable, up to date and actionable; "having data" is not enough — it must be verified, standardised, re-presented and turned into useful knowledge. | `D2:L0472`, `D2:L0477` (baseline), `D1:L0207`, `D1:L0212` | Consistent with DEC-009 | General principle. |
| AQ-C32 | Modelled alternatives exist: the Google Air Quality API supports Vietnam's local index `vnm_vea` (paid; resolution unconfirmed); CAMS at about 45 km via Open-Meteo (attribution required). | A6 Item 5, X3 (checks `D1:L0135`, `D3:L0098`) | No decision yet | Named in no source document. A possible VN-index interim source (Q01). Modelled values are not station measurements (DEC-009 shows the nearest station). |

### 1c. Parameters and storage

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C33 | Parameter: PM2.5 and PM10 concentrations (optional). | `D3:L0021`; A4 `D3-019` | No decision yet | Free IQAir gives none; AQICN gives sub-indices (AQ-C15, C17). Q11. |
| AQ-C34 | Parameter: O3, NO2, SO2, CO concentrations (optional; yellow = important). | `D3:L0022` [Y]; A4 `D3-020` | No decision yet | Q11. |
| AQ-C35 | Parameter: temperature and humidity (optional). | `D3:L0023`; A4 `D3-021` | No decision yet | Weather, not air quality. Q11. |
| AQ-C36 | Parameter: time of record (optional per `L0019`). | `D3:L0024`; A4 `D3-022`, §8 | Consistent with DEC-009 | SC-3 makes the time of measurement mandatory for every value shown (AQ-D02). |
| AQ-C37 | Ingest raw concentrations with source, station ID, coordinates, timestamp, averaging period and QA flag; compute VN_AQI (primary) and optionally US AQI (secondary, labelled) from them; store concentrations rather than AQI. | A6 Item 4 implication 1–2, §4 P0 #1 (checks `D3:L0018–L0024`) | No decision yet | A6 recommendation, not in the sources. Free sources mostly do not give raw concentrations (AQ-C15, C17). Q02, Q11. |

### 1d. Refresh frequency and averaging

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C38 | The home AQI of the day is updated automatically every day; earliest draft: "live daily" level. | `D2:L0310` (baseline), `D1:L0043`, `D2:L0101` (B), `D2:L0004` (A); A1 `D1-048` | Superseded by DEC-009 | Refresh target becomes hourly. Whether the home shows the latest hourly value, a daily (24 h) value or both: Q05. A3 R6 suggested "Home = latest or daily summary". |
| AQ-C39 | Section title: "real-time" air-quality data. | `D3:L0012`; A4 `D3-010` | Superseded by DEC-009 | Glossary "Do not use: real-time". |
| AQ-C40 | Update frequency: 10–15 minutes (yellow = important). | `D3:L0017` [Y]; A4 `D3-014`, §8 | Superseded by DEC-009 | Placed after the AQICN bullet: global or AQICN-only (A4 §8). A6 4b: sources update hourly, so 10–15 min polling adds no information. |
| AQ-C41 | Objective 0: deploy a platform to centralise and process real-time air-pollution data for Hanoi. | `D1:L0019`; A1 `D1-018`; A3 §3 row 4, R5 | Superseded by DEC-009 | **D1 proposal.** "Real-time" → hourly. Centralised ingestion itself is consistent with DEC-009. |
| AQ-C42 | Student dashboard: notifications and air-pollution indices reported daily for the linked school, plus the measures proposed by the school and the system. | `D1:L0028`; A1 `D1-029`; A3 §3 row 8 | Superseded by DEC-009 | **D1 proposal.** Conflicts with "hourly" (`D1:L0135`). Measures / notifications → DASH, NOTIF. |
| AQ-C43 | Personal dashboard: hourly air-pollution level at the school linked to the account. | `D2:L0400` (baseline), `D1:L0135`, `D2:L0182` (B); A1 `D1-126` | Superseded by DEC-009 | "Hourly" kept; "at the linked school" in the literal sense is `Rejected` → nearest station with distance. = SCH-C25. Borderline DASH. |
| AQ-C44 | The home information is "updated regularly" (cập nhật thường xuyên). | `D2:L0316` (baseline), `D1:L0049`, `D2:L0104` (B) | Consistent with DEC-009 | — |
| AQ-C45 | One cadence: ingest hourly; display the hourly (NowCast) VN_AQI and the daily value; deduplicate by timestamp. Sources are inconsistent: daily (`D1:L0043`), hourly (`D1:L0135`), 10–15 min (`D3:L0017`). | A6 4b, §4 P1 #7 (checks `D1:L0043`, `D1:L0135`, `D2:L0182`, `D3:L0017`) | Consistent with DEC-009 | Hourly agreed; showing the daily value too is not decided (Q05). |
| AQ-C46 | Averaging: VN_AQI uses NowCast hourly values for PM (12 h weighted) and 24 h averages for the daily value; AQICN uses an hourly "instant cast" for ozone and does not state the averaging for other pollutants; label the averaging period. | A6 Item 4, Item 2 (checks `D3:L0018`, `D3:L0016`) | No decision yet | Q06. |

### 1e. Monitoring stations and nearest station

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C47 | Per-school AQI is not feasible with official data alone: about 2,954 schools against about 2–5 reference stations, about 76 government rapid sensors and about 55 IQAir community monitors; modelled fields are coarse (CAMS ~45 km). | A6 Item 5 (checks `D1:L0135`, `D1:L0208`, `D2:L0182`) | Consistent with DEC-009 | Rationale of DEC-009. |
| AQ-C48 | Station counts in Hanoi (sources count different things): "only 2 standard stations operating" (VTV, 17/11/2026); 32 older sensor stations past their service life; 76 rapid sensors installed by the Ministry by Oct 2026, about 300 more planned from 2027; national network 4 stations (plan 5); moitruongthudo.vn listed 2 measurement points. | A6 Item 3 (checks `D3:L0133`, `D4:L0085`) | No decision yet | Which station types feed the platform: Q09. Re-confirm with the agency (A6 §5 #3). |
| AQ-C49 | Show "nearest station X km away (type: reference / sensor / community)"; never present an interpolated value as a school measurement (acceptance criterion). | A6 Item 5, §4 P0 #6 (checks `D1:L0135`, `D1:L0208`) | Consistent with DEC-009 | = MAP-C79; agreed for the school page as FR-MAP-022. Showing the station *type* is not decided (Q09). |
| AQ-C50 | Alternative: a ward-level value with an explicit uncertainty badge. | A6 Item 5, §4 P0 #6 (checks `D1:L0135`) | Superseded by DEC-009 | DEC-009 chose the nearest station. |
| AQ-C51 | Where several stations exist, use nearest-station or inverse-distance weighting **on concentrations**, show the uncertainty and keep provenance. | A6 Item 4 implication 3 (checks `D3:L0018`) | No decision yet | IDW produces an interpolated value; DEC-009 states nearest station and "never combined" across sources. Q10. |
| AQ-C52 | Low-cost sensors fill gaps only with co-location calibration against reference stations (WMO 2024); per-school data only where a school has its own calibrated monitor (fits solution group 3). | A6 Items 4, 5 (checks `D1:L0135`, `D3:L0048`) | Conflicts with DEC-009 | Per-school value from a school's own monitor contradicts "no value presented as measured at a school" as worded. Q09, Q17. |
| AQ-C53 | Open question: how many monitoring stations share data, and which ones? | `D4:L0085`; A5 `D4-085` | No decision yet | **D4 only.** A6 Item 3 answer: "2–5 reference stations + ~76 sensors (2026)", to re-confirm. |
| AQ-C54 | Open question: what equipment do these stations use, and how does the platform send / receive data with them? | `D4:L0086`; A5 `D4-086` | No decision yet | **D4 only.** |
| AQ-C55 | Open question: what is the data format of the monitoring systems? | `D4:L0087`; A5 `D4-087` | No decision yet | **D4 only.** Ask in the data-sharing request (A6 §5 #3). |
| AQ-C56 | Open question: for open data (API), the retrieval method, the frequency and the number of stations to pull all affect cost. | `D4:L0088`; A5 `D4-088` | No decision yet | **D4 only.** Hourly fixed by DEC-009; station count and cost open (Q09, Q21). |
| AQ-C57 | Schools carry coordinates (latitude, longitude) so they can be shown on the map (yellow = important). | `D3:L0011`, `D3:L0032` [Y]; A4 `D3-009` | Consistent with DEC-009 | The school location is the input for the nearest station (FR-SCH-015, SCH-D10). |
| AQ-C58 | A school's own monitoring: for an on-site station, ask how data is taken from it, how pupils, teachers and parents receive it, how up to date it is, the feasibility of merging the data into the city's or the website's common data system, and the staff needed. | `D2:L0041–L0043` (A); A2 `D2A-055`, `D2A-056`, `D2A-059` | Conflicts with DEC-009 | **Part A only.** Questionnaire deferred (FR-SUB-003). Merging a school's own readings and showing them for the school contradicts DEC-009 as worded. Borderline SUB. Q17. |

### 1f. City-level value on the public home

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C59 | On arrival, users see today's air-quality index (AQI) on the home. | `D2:L0310` (baseline), `D1:L0043`, `D2:L0100` (B); A1 `D1-047` | Consistent with DEC-004 | M1 "today's air quality". Which value (one station, several stations, a city aggregate): Q04. Daily vs hourly: AQ-C38, Q05. |
| AQ-C60 | For a visitor the home is not personalised by area; it shows only the most topical and general air-pollution information. | `D2:L0316` (baseline), `D1:L0049`, `D2:L0104` (B) | Consistent with DEC-004 | Implies a Hanoi-wide value, not a nearest-station value. Q04. |
| AQ-C61 | The home (numbered "Trang 0") introduces the project's goals, popularises up-to-date air-pollution information and presents Hanoi's current air-pollution situation. | `D1:L0026`; A3 §3 row 6, R1 | Consistent with DEC-004 | **D1 proposal.** Replaces the Part C rule AQ-C62. |
| AQ-C62 | When the user has an account, the home information is personalised to the school linked to the account. | `D2:L0297` (baseline), `D2:L0088` (B); A3 R1 | No decision yet | Replaced in D1 by a separate dashboard (`D1:L0027`, **D1 proposal**); M1 and M6 are separate modules (DEC-004). Borderline HOME / DASH. Q26. |
| AQ-C63 | Earliest home: an "Actif carte" — an interactive map of the current air-pollution situation in Hanoi. | `D2:L0005` (A); A2 `D2A-007` | No decision yet | **Part A only.** = MAP-C76. The school map has no AQ layer (DEC-038); a separate station map on the home is not decided. Q04. |

### 1g. Labelling of every value

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C64 | Show source attribution and an "unvalidated data" disclaimer on every AQI widget. | A6 §4 P2 #14, Item 2 (checks `D4:L0096`, `D3:L0016`) | Consistent with CON-002 | Attribution is in CON-002; the "unvalidated" disclaimer is not decided (Q20). |
| AQ-C65 | Label the source and the averaging period of every value. | A6 Item 4 (checks `D3:L0018`) | Consistent with DEC-009 | Source and time are SC-3; averaging period open (Q06). |
| AQ-C66 | Use VN_AQI as the primary index; any US AQI shown is clearly labelled as secondary. | A6 §4 P0 #1 (checks `D1:L0044–L0047`, `D3:L0018`) | Consistent with DEC-009 | Glossary: US AQI only when it comes from an interim source. Q02. |

### 1h. Stale or missing data

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C67 | The collected parameter set need not be complete, but AQI is mandatory (a record without AQI is not usable). | `D3:L0019`; A4 `D3-017`, §8 | No decision yet | How a missing parameter or a missing AQI is displayed: Q07, Q11. |
| AQ-C68 | A backup API exists for when the primary one cannot be used (failover rule unspecified). | `D3:L0014`, `D3:L0016`; A4 §3, §8 #2 | No decision yet | Switching source changes the source label and possibly the index and granularity (station vs city). Allowed under DEC-009? Q08. |
| AQ-C69 | Sources can disappear or change without notice: the US Embassy feed stopped in March 2025 and shows "Not Available"; AQICN data are unvalidated and its terms may change without notice; the moitruongthudo.vn domain reportedly expired briefly (Low). | A6 2b, Item 2, Item 3 (checks `D4:L0096`, `D3:L0016`, `D3:L0133`) | No decision yet | Basis for a stale / missing-data rule (Q07). |

### 1i. History and charts

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C70 | Store historical air-quality data for analysis (yellow = important). | `D3:L0027` [Y]; A4 `D3-024` | No decision yet | Internal storage of interim data: AQICN "cannot be redistributed as cached or archived data" (Q12). Retention: Q12. |
| AQ-C71 | Display charts of historical data (yellow = important). | `D3:L0027` [Y]; A4 `D3-025` | Conflicts with CON-002 | While the interim source is AQICN, public history charts redistribute archived data — needs WAQI permission (A6 Item 2). With the official feed: depends on the agreement. Q12. |
| AQ-C72 | Before going live, ask WAQI for permission to store and display history and any derived forecasts. | A6 Item 2, §5 #2 (checks `D3:L0027`) | No decision yet | Q12, Q19. |
| AQ-C73 | Admin dashboard KPI: 7-day average AQI. | `D3:L0129`; A4 `D3-112`, §7 | No decision yet | Borderline → ADM. Needs ≥ 7 days of history (AQ-C70); scope (city, station, school) and index unspecified (A4 §7). An average over time of one station and one index is not cross-source fusion. Q13. |

### 1j. Forecasting and alerts (borderline DASH / NOTIF)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C74 | Purpose of the history: make predictions for the nearest possible time horizon, to adapt more flexibly to air pollution (yellow = important). | `D3:L0027` [Y]; A4 `D3-026`, `D3-027` | Superseded by DEC-009 | Forecasting `Deferred`. |
| AQ-C75 | A scheduled job runs daily at 6:00 AM, collects the current AQI and generates recommendations for all schools. | `D3:L0097`, `D3:L0098`, `D3:L0099`; A4 `D3-086`, `D3-087`, §5 | No decision yet | Borderline → DASH. Time zone (ICT) and failure handling unstated (A4 §5). What "current AQI" at 06:00 means: latest hourly value of each school's nearest station? Q15. |
| AQ-C76 | The 6:00 AM job also collects the forecast. | `D3:L0098`; A4 `D3-087`, §8 #7 | Superseded by DEC-009 | Forecasting `Deferred`. A6 X3: IQAir forecasts need Enterprise; free alternatives are coarse (CAMS ~45 km) → city-level only, labelled, if revived. |
| AQ-C77 | Daily recommendation = school situation + research-team recommendations + current AQI. | `D3:L0093–L0095`; A4 `D3-084` | Consistent with DEC-004 | Borderline → DASH. AQ input = pollution level of the current value; for a linked school, its nearest station (DEC-009). Sample in the demonstrator. |
| AQ-C78 | Send a notification when the AQI exceeds a threshold. | `D3:L0100`; A4 `D3-089`, §5 | Consistent with DEC-004 | Borderline → NOTIF / DASH. Glossary *alert*: thresholds and channels *to be specified*. Candidate thresholds 151 / 301 (CON-008). Q14. |
| AQ-C79 | Predictive air-quality alerts customised by facility type and occupancy patterns (AI-powered insights). | `D4:L0035–L0036`; A5 `D4-043` | Superseded by DEC-004 | **D4 only.** AI insights = M8 `Won't`; forecasting `Deferred` (DEC-009); facility types `Deferred` (DEC-001). |

### 1k. Health messages per pollution level (borderline HOME / DASH)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C80 | Next to the AQI number, a short explanation answers: "At this pollution level, what should children be careful about?" | `D2:L0315` (baseline), `D1:L0048`, `D2:L0103` (B); A1 `D1-050` | Consistent with DEC-004 | Borderline → HOME. Health content labelled sample / draft until expert review (CON-007). One message per pollution level (Q16). |
| AQ-C81 | The personal dashboard shows related health advice and the response scenarios per pollution level that the school should apply. | `D2:L0401–L0402` (baseline), `D1:L0136–L0137`, `D2:L0182` (B) | Consistent with DEC-004 | Borderline → DASH. Sample in the demonstrator (V&S §4.2). Q27. |
| AQ-C82 | These scenarios cannot replace the school's own rules; staff may use them in their own response scenario. For parents and pupils the health advice and scenarios are for reference only and cannot be applied mechanically; their main purpose is to help them understand their rights and protect themselves. | `D2:L0403–L0404` (baseline), `D1:L0138–L0139`, `D2:L0183–L0184` (B) | Consistent with CON-007 | Borderline → DASH. The "no mandatory regulation" clause: AQ-C06. |
| AQ-C83 | Expertise in children's (respiratory) health is needed so that recommendations do not mislead, alarm or exceed community advice. | `D2:L0480` (baseline), `D1:L0215` | Consistent with CON-007 | — |
| AQ-C84 | UNDP can help standardise the popularisation content of the home and the handbook and base adaptation recommendations on evidence. | `D2:L0545` (baseline), `D1:L0280–L0281` | Consistent with CON-007 | Context for who reviews health messages (Q16). |
| AQ-C85 | Ministry of Health (Cục Phòng bệnh, 04/12/2025) advice per AQI band: 101–150 pupils may be outdoors but reduce prolonged strenuous exercise; from 101 saline nose rinse and gargling; 201–300 sensitive groups incl. children avoid outdoor activity and wear masks able to filter PM2.5; ≥ 301 for 3 consecutive days consider suspending or adjusting school schedules. WHO has no child-specific mask recommendation. | A6 Items 9, 10 (checks `D1:L0138`, `D3:L0050–L0051`) | No decision yet | A6 recommends these bands for advisory text. Basis of the messages: Q16. |
| AQ-C86 | Earliest draft: combining the school situation with the research-team recommendations gives adaptation recommendations matched to each day's pollution level for each school; they count as an "indirect official notice" that schools may follow without further permission. | `D2:L0063–L0064` (A); A2 `D2A-079`…`D2A-083` | Superseded by DEC-003 | **Part A only.** The daily recommendation survives in M6 (DEC-004); "official notice" wording rejected (DEC-003, CON-004). Borderline → DASH. |

### 1l. Indoor vs outdoor

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C87 | The platform aims at healthier **indoor** environments; air pollution affects indoor air quality in all public spaces; success metric: measurable improvements in indoor air quality across facility types. | `D4:L0003`, `D4:L0011`, `D4:L0078`, `D4:L0083`; A5 `D4-010`, `D4-016`, `D4-078` | No decision yet | **D4 only.** Facility types `Deferred` (DEC-001). A5 §11 #5: D4's data questions and reference sites (`D4:L0085–L0088`, `L0095–L0097`) cover only outdoor ambient stations; no indoor-data requirement. Every decision so far concerns outdoor stations. Q17. |

### 1m. Demonstrator and data agreements

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C88 | Replace the "web api" assumption with a formal data-sharing request through UNDP to the Hanoi Department of Agriculture and Environment and the national Environment Department (Cục Môi trường); ask whether a feed exists for moitruongthudo.vn and the 76 new sensors, the station list, data format, licence, and whether VN_AQI or raw concentrations can be shared. | A6 Item 3, §5 #3 (checks `D3:L0133`, `D4:L0085–L0088`) | Consistent with DEC-009 | DEC-009: request "likely through a partner". Who sends it and when: Q18. |
| AQ-C89 | Obtain IQAir's written confirmation of the terms for public, non-commercial display by a UNDP-associated platform, and the cost of station-level data. | A6 §5 #1, Item 1 (checks `D3:L0014`) | No decision yet | Only relevant if IQAir is used as interim source (Q01). |
| AQ-C90 | Meeting 7/8/2025 next steps: confirmation from "a Minh" of resources for platform development; what MZC needs UNDP to provide. | `D4:L0098–L0101`; A5 §7 | No decision yet | **D4 only.** Possible channel for the data request (Q18). Not AQ-specific. |

### 1n. Superseded and UI-reference items (D4, prototype)

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-C91 | The facility map has a real-time air-quality data overlay with facility-specific insights. | `D4:L0025`; A5 `D4-031` | Superseded by DEC-038 | **D4 only.** = MAP-C73. `Rejected`. |
| AQ-C92 | The map can be filtered by air-quality metrics. | `D4:L0026`; A5 `D4-035` | Superseded by DEC-038 | **D4 only.** = MAP-C74. `Rejected`. |
| AQ-C93 | Prototype map: each mock school has its own AQI (e.g. 85, 112, 96, 78, 105). | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-009 | **Prototype only.** = MAP-C81. |
| AQ-C94 | Prototype AQI colour scale: ≤ 50 green, ≤ 100 yellow, ≤ 150 orange, ≤ 200 red, > 200 purple. | `D4:L0003` (prototype); A5 §9 `/map` | Superseded by DEC-009 | **Prototype only.** = MAP-C82. Five US-style bands, no maroon; VN_AQI bands per CON-002. |
| AQ-C95 | Prototype map banner: "Current average AQI in Hanoi is 142 (Unhealthy for Sensitive Groups). Data updated every hour from monitoring stations." | `D4:L0003` (prototype); A5 §9 `/map` | No decision yet | **Prototype only.** = MAP-C77. Hourly matches DEC-009; a city "average" over stations is not addressed by DEC-009 (Q04); US AQI category name; no source or index shown (SC-3). |
| AQ-C96 | Prototype home banner: "Air Quality Alert: Unhealthy (AQI: 156) · AI-Enhanced · Current air quality in Hanoi is Unhealthy (AQI: 156). Schools should consider keeping students indoors during breaks and physical education classes. Updated 30 minutes ago." | `D4:L0003` (prototype); A5 §9 `/` | No decision yet | **Prototype only.** City-level value + action advice + data age (a stale-data cue). No source or index (SC-3); "AI-Enhanced" is M8 (`Won't`); US category "Unhealthy" at 156 vs VN_AQI "Xấu" ≥ 151 (CON-008). |
| AQ-C97 | Prototype "AI-Powered Air Quality Forecast": a 5-day forecast (AQI 95 / 165 / 135 / 85 / 65), "Multi-Facility Air Quality Alert: Tomorrow" (Unhealthy 151–200 from 2–6 PM), built from "government sensors, facility monitors, weather services, and occupancy patterns". | `D4:L0003` (prototype); A5 §9 `/` | Superseded by DEC-009 | **Prototype only.** Forecasting `Deferred`; multi-source fusion `Rejected`; AI insights `Won't` (DEC-004). |
| AQ-C98 | Prototype "Smart Alerts — Manage Alerts" card and "Set Up Facility-Specific Alerts" button (`/alerts` returns 404). | `D4:L0003` (prototype); A5 §9 | Consistent with DEC-004 | **Prototype only.** Alerts belong to M6; "facility-specific" `Deferred` (DEC-001). → NOTIF / DASH. |
| AQ-C99 | Prototype mock statistic: "Air Quality Impact 38% average indoor PM2.5 reduction". | `D4:L0003` (prototype); A5 §9 `/` | No decision yet | **Prototype only.** Mock (A5 §9 #5); would need indoor data that no source defines (AQ-C87). |

---

## 2. Requirements implied by decisions but absent from the sources

| Cand | Statement | Sources | Versus decisions | Notes |
|---|---|---|---|---|
| AQ-D01 | VN_AQI (Decision 1459/QĐ-TCMT) is the reference index of the platform; values from the official source are shown in VN_AQI. | No source names an index (AQ-C01, C02). | Implied by DEC-009 (not in sources) | CON-002; glossary *VN_AQI*. |
| AQ-D02 | Every air-quality value shown — home, school page, personal dashboard, alert, admin KPI — states its source, its index and its time of measurement. | `D3:L0024` makes time optional. | Implied by DEC-009 (not in sources) | SC-3. Agreed for the school page (FR-MAP-022). |
| AQ-D03 | A value from an interim source is always labelled with the source's name and its own index (e.g. "US AQI — AQICN"); US AQI appears only for interim-source values and is never presented as VN_AQI. | None. | Implied by DEC-009 (not in sources) | Glossary *US AQI*, *interim source*. Converting to VN_AQI: Q02. |
| AQ-D04 | Values from different sources are never combined (averaged, fused, weighted) into one value. | Contradicts `D3:L0018` (AQ-C14). | Implied by DEC-009 (not in sources) | Failover between sources: Q08. Averaging several stations of one source: Q04, Q10. |
| AQ-D05 | No air-quality value is presented as measured at a school; school-related values are shown as "nearest station *name*, *d* km away". | Contradicts `D1:L0135` (AQ-C43), prototype (AQ-C93). | Implied by DEC-009 (not in sources) | FR-MAP-022, SCH-D10. School-owned monitors: Q17. |
| AQ-D06 | For each school with a location, the platform determines the nearest monitoring station and the distance between them, from the school's location (FR-SCH-015) and the stations' coordinates. | None. | Implied by DEC-009 (not in sources) | DEC-038. Method, station types, maximum distance: Q09, Q10. |
| AQ-D07 | Air-quality data is ingested at least hourly, and the value shown is the latest hourly value of the station concerned. | Sources: 10–15 min, daily, real-time (AQ-C38–C42). | Implied by DEC-009 (not in sources) | Daily value as well: Q05. |
| AQ-D08 | Interim-source terms are applied: the required attribution appears wherever interim data is shown; archived interim data is not redistributed (no public history from AQICN without permission); IQAir data only for non-commercial use and with permission. | None. | Implied by DEC-009 (not in sources) | CON-002. Prior WAQI notification and dual attribution (AQ-C17): Q19, Q20. |
| AQ-D09 | No forecast is collected, computed or shown in this release (no forecast widget; the daily job, if kept, uses current values only). | Contradicts `D3:L0027`, `D3:L0098` (AQ-C74, C76). | Implied by DEC-009 (not in sources) | `Deferred`. |
| AQ-D10 | Pollution levels are the VN_AQI categories, each with its colour and label, using the exact bands of Decision 1459; the same levels are used on the home, the school page, the dashboard and for alerts. | `D1:L0044–L0047` gives three colour groups only. | Implied by DEC-009 (not in sources) | CON-002; glossary *pollution level*. Bands, labels, interim-index levels: Q03. |
| AQ-D11 | Guidance tied to pollution levels (health messages, response scenarios, alert thresholds) does not contradict the Hanoi directives: VN_AQI ≥ 151 (limit outdoor activities) and ≥ 301 (suspend or adjust teaching) are distinguishable. | Contradicts `D1:L0138` (AQ-C06). | Implied by CON-008 (not in sources) | Q14, Q16. |
| AQ-D12 | Health messages per pollution level are labelled as sample or draft until reviewed by qualified experts. | `D1:L0041` (not published without expert advice). | Implied by CON-007 (not in sources) | V&S §4.2 "health advice: sample or draft, labelled". |
| AQ-D13 | In the demonstrator, the air quality shown comes from an interim source (not sample values) and is labelled with its source and index. | None. | Implied by DEC-009 (not in sources) | V&S §4.2. If sample AQ values are ever shown, they are labelled as sample (SC-2) and not attached to real schools (DEC-025). Q23. |
| AQ-D14 | Each stored reading records its source, index, station and time of measurement, so that the interim source can be replaced by the official VN_AQI feed without rework. | None. | Implied by DEC-002 (not in sources) | "Upgradable demonstrator"; V&S §4.3 "Official VN_AQI feed — data-sharing agreement". |
| AQ-D15 | A data-sharing request is made to the Hanoi Department of Agriculture and Environment (operator of moitruongthudo.vn), likely through a partner; official data is not obtained by scraping. | `D3:L0133` assumed a web API. | Implied by DEC-009 (not in sources) | Process, not a system requirement. A6 Item 3. Q18. |
| AQ-D16 | The platform does not present air-quality data as its own official information; official data is attributed to its operator. | `D1:L0020` "thông tin chính thống". | Implied by DEC-003 (not in sources) | CON-004. |
| AQ-D17 | The school map has no air-quality layer and no air-quality filter; air quality appears on the school page only (for schools). | Contradicts `D4:L0025–L0026` (AQ-C91, C92). | Implied by DEC-038 (not in sources) | Agreed in MAP (FR-MAP-022, §4.7). Not restated. |
| AQ-D18 | Pollution-level colours stay distinct from the school-marker palette (completion score). | None. | Implied by DEC-035 (not in sources) | Agreed as FR-MAP-007. |
| AQ-D19 | Air-quality texts are in English; station names, authorities and legal texts keep their Vietnamese names. | None. | Implied by DEC-012 (not in sources) | — |
| AQ-D20 | A signed-in general user without a linked school sees no school-specific (nearest-station) air quality on the dashboard. | None. | Implied by DEC-020 (not in sources) | What they see instead: Q26. |
| AQ-D21 | The words "real-time" and "live" are not used for air-quality values; the interface says "hourly" and shows the time. | Sources use "thời gian thực" (`D3:L0012`, `D1:L0019`). | Implied by DEC-009 (not in sources) | Glossary "Do not use". Existing code says "Live Air Quality". |

---

## 3. Open questions / gaps

| Q | Question | Refs |
|---|---|---|
| Q01 | **Which interim source in the demonstrator?** AQICN (station-level, US AQI, free token, dual attribution, prior notification, no cached/archived redistribution); IQAir (free tier city-level only, non-commercial, written permission needed, quota 500/day); Google Air Quality API with Vietnam's `vnm_vea` index (paid, resolution unknown); several of them (each labelled, never combined)? | DEC-009; CON-002; A6 Items 1, 2, 5; AQ-C13, C15, C17, C32 |
| Q02 | **US AQI shown as is, or converted to VN_AQI?** Show the interim value in its own index (DEC-009 wording), or compute VN_AQI from raw concentrations where available (A6)? AQICN gives sub-indices, not concentrations (Medium); a VN_AQI computed by the platform from US sub-indices would be the platform's own calculation — acceptable, and how labelled? | DEC-009; A6 Items 2, 4, §4 P0 #1; AQ-C37, C66, D03 |
| Q03 | **Pollution-level bands, labels and colours.** The exact Decision 1459 bands (six, incl. maroon "Nguy hại" 301–500); English labels (glossary examples "Good, Moderate, Poor, Bad, Very bad, Hazardous"); colour values (accessible, distinct from markers). When a US AQI value is shown, which categories and colours — US EPA's own, or none? How do the three colour groups of `D1:L0044–L0047` map onto six bands? | `D1:L0044–L0047`; A6 X2, §5 #9; CON-002; FR-MAP-007; AQ-C02, C03, C94, D10 |
| Q04 | **City-level value for the public home.** One named reference station? The average of the official stations (same index — not cross-index fusion, but still a derived value DEC-009 does not cover)? The worst station? A city aggregate from the source (IQAir `city`)? A short list of stations instead of one number? A station map (Part A "Actif carte")? Is the visitor offered the station nearest to their own location (browser location never stored, CON-001 / Decree 356 location data)? | `D1:L0043`, `D1:L0049`, `D1:L0026`, `D2:L0005`; prototype "average AQI 142"; A6 Item 1; DEC-009; AQ-C59–C63, C95 |
| Q05 | **Hourly and/or daily value.** "Today's AQI" (`D1:L0043`): show the latest hourly value, the daily (24 h) VN_AQI, or both (A6 4b)? Same choice on the school page (FR-MAP-022 says hourly) and the dashboard? | `D1:L0043`, `D1:L0135`; A6 4b; A3 R6; AQ-C38, C45 |
| Q06 | **Averaging period.** NowCast hourly (12 h weighted) vs 1 h vs 24 h; is the averaging period shown next to the value, as A6 recommends? For interim sources whose averaging is not stated (AQICN for non-ozone pollutants)? | A6 Items 2, 4; AQ-C46, C65 |
| Q07 | **Stale and missing data.** After how long is a value stale (e.g. older than 2 h)? Display: "last updated" time, greyed value, no colour / level, no health message? Are alerts suppressed on stale data? If the nearest station has no recent value: show "no recent data", or fall back to the next-nearest station (with its distance)? What does the home show when the source is down? | `D3:L0019`; A6 2b, Items 2, 3; prototype "Updated 30 minutes ago"; AQ-C67–C69, C96 |
| Q08 | **Failover between sources.** Is a "primary + backup" arrangement allowed under DEC-009 ("never combined")? If the backup has another index or granularity (station vs city), the label changes with it; is that acceptable, or one interim source only? | `D3:L0014`, `D3:L0016`; A4 §3, §8 #2; AQ-C13, C68 |
| Q09 | **Station types shown.** Reference stations only, or also government sensors (76 rapid sensors) and community monitors (IQAir/AQICN community feeds, school sensors)? Is the station type shown with the nearest station (A6)? Is there a maximum distance beyond which no value is shown or a warning is added (rural communes far from any station)? | A6 Items 3, 5; WMO note (AQ-C52); AQ-C48, C49 |
| Q10 | **Nearest-station computation.** Straight-line distance from the school's pin? Recomputed when the station list changes or a station goes silent? Where does the station list (coordinates, type) come from for each source? Schools without coordinates? No IDW or interpolation (AQ-C51)? | DEC-009, DEC-038; FR-SCH-015; AQ-C51, D06 |
| Q11 | **Parameters stored and shown.** AQI only, or also PM2.5 / PM10, O3 / NO2 / SO2 / CO, temperature, humidity, main pollutant? Raw concentrations stored when available (A6), with units? Which are shown on the home, the school page and the dashboard? | `D3:L0019–L0024`; A6 Items 1, 2, 4; AQ-C33–C37 |
| Q12 | **History retention and charts.** Keep hourly history, and for how long? Charts on the home, the school page or the dashboard, or none? With AQICN as interim source, its terms forbid redistributing "cached or archived data": does serving the latest value from our own store already count as "cached" redistribution? Permission from WAQI before any public chart (A6 §5 #2)? | `D3:L0027`; A6 Item 2; CON-002; AQ-C70–C72 |
| Q13 | **"7-day average AQI" KPI (ADM).** City, per station, per school's nearest station? Which index? Staff-only? Requires internal history of interim data (Q12). | `D3:L0129`; A4 §7; AQ-C73 |
| Q14 | **Threshold alerts (NOTIF / DASH).** Thresholds: VN_AQI 151 and 301 (CON-008), 101 (Ministry of Health), or a user choice? Based on the linked school's nearest station? Evaluated on each hourly update or only at 06:00? Repeat suppression and "back to normal" messages? Not sent on stale data or on US AQI values? | `D3:L0100`; A6 Items 7, 9; glossary *alert*; AQ-C05, C78 |
| Q15 | **The 06:00 daily job (DASH).** Keep it (current values only, forecast deferred)? Time zone ICT? What it does when no recent value exists? Recommendations "for all schools" vs only for linked schools? | `D3:L0097–L0099`; A4 §5; AQ-C75–C77 |
| Q16 | **Health messages per level.** Which reference: Ministry of Health advice (Dec 2025), CV 5095, WHO / UNICEF? Who writes and reviews them (CON-007; UNDP's expert network)? One message per VN_AQI level, child-focused; shown also for US AQI values (different bands)? | `D1:L0048`, `D1:L0136`, `D1:L0215`, `D1:L0280`; A6 Items 9, 10; AQ-C80–C85 |
| Q17 | **Indoor vs outdoor; schools' own monitors.** The platform shows outdoor station data only (all decisions); is any indoor data in scope? May a school's own monitor (solution group 3, FR-SCH-016 "on-site") ever feed the platform, and could it be shown for that school, given DEC-009 "never presented as measured at a school"? | `D4:L0003`, `D4:L0078`; `D2:L0043` (A); A6 Item 5; A5 §11 #5; AQ-C52, C58, C87 |
| Q18 | **Official data agreement: who, with whom, when.** Who sends the request (project team, UNDP, another partner)? To the Hanoi Department of Agriculture and Environment only, or also the national Environment Department (cem.gov.vn, 4 national stations)? What to ask (station list, format, licence, VN_AQI or raw concentrations, frequency)? Do national stations count as *official source* (glossary names only moitruongthudo.vn)? | DEC-009; `D1:L0239`, `D1:L0287`, `D4:L0085–L0088`, `D4:L0101`; A6 Item 3, §5 #3; AQ-C21–C23, C28, C29, C88, D15 |
| Q19 | **Vendor permissions before the demonstrator.** Is a demonstrator reviewed by the partner with test accounts (DEC-002) "public use" requiring WAQI's prior notification or IQAir's written permission? Send the notification anyway before going online? | A6 Items 1, 2, §5 #1–#2; AQ-C17, C72, C89 |
| Q20 | **Attribution and disclaimer wording.** Exact attribution (WAQI + originating agency, per value or per widget); add "unvalidated data" and "not official" notices (A6 §4 #14, DEC-003)? | A6 Item 2, §4 #14; CON-002; AQ-C17, C64, D08, D16 |
| Q21 | **Fetching, quotas and keys (NFR).** Fetch per station per hour into our store (see Q12) vs on request; respect quotas (IQAir 500/day); where API keys and tokens are kept. | `D3:L0015`, `D3:L0026`, `D4:L0088`; A6 Items 1, 2; AQ-C24, C25, C56 |
| Q22 | **Time of measurement.** Show the source's measurement time (not the fetch time), in ICT, absolute ("14:00") or relative ("30 min ago")? | SC-3; `D3:L0024`; prototype; AQ-C36, C96 |
| Q23 | **Demonstrator fallback.** If the interim source is unavailable during a presentation, show a "no data" state, or labelled sample values (SC-2)? | DEC-002, DEC-025; AQ-D13 |
| Q24 | **Dashboard without linked school.** What air quality does a signed-in user without a linked school see — the home's city-level value, nothing? | DEC-020; AQ-D20 |
| Q25 | **D4 open questions.** Re-confirm A6's answers (2–5 reference stations, ~76 sensors in 2026) with the agency; equipment, exchange method and formats remain unknown. | `D4:L0085–L0088`; A6 Item 3; AQ-C53–C56 |
| Q26 | **Home for signed-in users.** Part C personalises the home to the linked school (`D2:L0297`); D1 redirects signed-in users to a dashboard (`D1:L0027`, D1 proposal). Does a signed-in user still see the public home's city-level value, and where is the nearest-station value of their linked school shown? → HOME / DASH. | `D2:L0297`, `D1:L0026–L0028`, `D1:L0038`, `D1:L0134`; A3 R1; AQ-C42, C62 |
| Q27 | **Levels used by response scenarios.** Dashboard scenarios "per pollution level" (`D1:L0137`): the platform's VN_AQI levels, or levels defined by each school (`D2:L0030`)? → DASH / SUB. | `D1:L0137`, `D2:L0030` (A); DEC-027; AQ-C07, C81 |
| Q28 | **Dominant pollutant and rounding.** Show the main pollutant (IQAir and VN_AQI report it) and round the AQI to an integer? Not in sources. | A6 Item 1; AQ-C33–C35 |
| Q29 | **Expert review of the AQ presentation.** Who checks that indices, levels and limits of the data are presented responsibly (`D1:L0216`)? | `D1:L0216`, `D1:L0246`; AQ-C08 |
| Q30 | **Forecasting later.** When un-deferred: city-level only and labelled (A6 X3), from a provider whose terms allow it? No action now; recorded for the decision log. | DEC-009; A6 X3; AQ-C74, C76 |

---

## 4. Coverage note

**Read in full:** `decision-log.md` index, ISS-002–ISS-004, ISS-009,
DEC-001–DEC-005, DEC-009, DEC-012, DEC-020, DEC-025, DEC-032, DEC-038–DEC-042
(plus a search of DEC-015–DEC-042 for air-quality terms: DEC-024, DEC-027,
DEC-035); `glossary.md` v1.2; `vision-and-scope.md` v1.3 (SC-3, CON-002,
CON-007, CON-008, ASM-002, §4.1–4.4, risks); `requirements-register.md`
(areas list; MAP §4.5–4.8; AQ-relevant rows FR-SCH-015, FR-SCH-016,
FR-SUB-003, FR-SUB-031, FR-MAP-007, FR-MAP-022); `sources/README.md`;
`MAP_candidates.md` (format; §1i, §1j, §2, §3); AQ-related rows of
`SCH_candidates.md` (C24, C25, C48, C60, C61, D10) and `SUB_candidates.md`
(group 3 questionnaire).

**Extractions:** `D3_data_web.txt` L0001–L0135 (all); `D4_ai_platform.txt`
L0001–L0101 (all); `D1_proposal_latest.txt` L0001–L0062, L0125–L0145,
L0207–L0222, L0236–L0252, L0272–L0300 and every keyword hit; 
`D2_proposal_drafts.txt` Part A L0001–L0052, L0061–L0064; Part B
L0081–L0110, L0177–L0186, L0243, L0250; Part C L0287–L0320, L0392–L0407,
L0467–L0481, L0504, L0511, L0545, L0552.

**Analysis reports, sections read:** A1 statement rows `D1-018`, `D1-029`,
`D1-046`–`D1-050`, `D1-126`, `D1-181`, §8 #2–#3 and data / verification lines (keyword hits); A2 `D2A-005`–`D2A-011`,
`D2A-050`–`D2A-064`, `D2A-079`–`D2A-084`; A3 §2, §3 (all rows), §4 Home and
Student rows, §7 R1, R5, R6, R15, §8 #5; A4 §1 highlights, §2 rows
`D3-009`–`D3-027`, `D3-084`–`D3-089`, `D3-109`–`D3-116`, §3, §4, §5, §7, §8;
A5 §2 rows `D4-010`–`D4-096` (AQ ones), §6, §8, §9 (all routes), §11 #5–#8,
#12; A6 in full (§1–§5).

**Search terms (grep over the extractions):** AQI, chỉ số, trạm, quan trắc,
thời gian thực, theo giờ, hằng ngày, dự báo, cảnh báo, mức độ ô nhiễm,
PM2, bụi, chính thống, dữ liệu, moitruong, IQAir, AQICN, màu, xanh, cập nhật
tự động, trong nhà, ngoài trời, khuyến cáo, khuyến nghị, thông báo, Tài
nguyên và Môi trường, carte.

**Absences confirmed by search:** no source names VN_AQI, US AQI, Decision
1459 or any index standard; no source defines numeric bands (only three
colour groups); no source mentions monitoring stations as the basis of
displayed values, a nearest station or a distance (D4 open questions aside);
no source defines a city-level value; no source mentions stale or missing
data, attribution, licences or rate limits; no source mentions NowCast or an
averaging period; no source gives a history retention period; no indoor
measurement requirement exists (D4 goals only); alert thresholds are never
given a value. The infographic (`D1:L0050–L0055`), notification channels
(`D1:L0025`, `D4:L0089`, `D4:L0091`) and the problem "lack of coordinated
response during severe pollution episodes" (`D4:L0014`) were read and left to
HOME / NOTIF / context.

**Source-standing flags:** Part A only — AQ-C07, C11, C58, C63, C86; D1 yellow proposals — AQ-C02 (clause), C41, C42, C61; D4 only —
AQ-C18–C20, C26, C27, C53–C56, C79, C87, C90, C91, C92; prototype only —
AQ-C93–C99; A6-only facts or recommendations (each citing the D-line it
checks) — AQ-C03–C05, C15–C17, C22, C23, C32, C37, C45–C52, C64–C66, C69,
C72, C85, C88, C89. D3 yellow items — AQ-C24, C34, C40, C57, C70, C71, C74;
red — AQ-C14.

**Existing code (context only, not a source):** read
`apps/backend/src/entities/air-quality.entity.ts`,
`apps/backend/src/modules/air-quality/` (controller, service, DTO),
`apps/backend/src/entities/apply.entity.ts` (relation only),
`apps/data/air_qualities_data.json`,
`apps/frontend/src/components/ui/AirQualityCard.tsx` and its only user
`apps/frontend/src/app/(dashboard)/dashboard/school/page.tsx`. Divergences
from the decisions:
1. Readings are stored **per school** (`air_qualities.school_id`) and served
   as "latest air quality for a school" (`GET /air-quality/school/:schoolId`)
   — contradicts DEC-009 / AQ-D05 (nearest station, never "at the school");
   there is no station entity, no station coordinates and no distance.
2. Readings are **entered manually** (`POST /air-quality`, roles SCHOOL or
   ADMIN) instead of ingested from an official or interim source; for the
   SCHOOL role `school_id` is set to the **user's id** (`req.user.id`), not a
   school id. No scheduled ingestion, no external API client (no cron,
   IQAir, AQICN or moitruongthudo reference found).
3. No source, index, station or averaging-period fields; `aqi` is an
   unlabelled number (SC-3, AQ-D02, AQ-D14).
4. `measured_at` is a `CreateDateColumn` — the insertion time, not the time
   of measurement (SC-3).
5. Parameters: `aqi`, `pm25`, `pm10`, `co2`, `temp`, `humidity`,
   `wind_speed`. CO2 and wind speed are not in D3; O3, NO2, SO2 and CO
   (`D3:L0022`) are missing; no raw-concentration / sub-index distinction.
6. `GET /air-quality` returns all stored readings publicly (a history feed) —
   with an AQICN interim source this would redistribute archived data
   (CON-002, AQ-C71).
7. `applies` links a solution to an air-quality reading
   (`solution_id`, `air_quality_id`); no source basis found in this area.
8. Seed `air_qualities_data.json`: 93 per-school rows, all dated
   2024-05-20 — fictitious values attached to schools; if shown they would
   need a sample label (SC-2) and must not be attached to real schools
   (DEC-025).
9. `AirQualityCard`: title "Live Air Quality - Hanoi" ("live" wording,
   AQ-D21; says Hanoi but shows one school's reading); three bands — < 50
   Good, < 100 Moderate, otherwise Unhealthy — with green / orange / red: 50
   shows as Moderate (VN_AQI 0–50 is Good), 100–500 are one "Unhealthy" band,
   so 151 and 301 (CON-008) are not distinguished, no maroon (AQ-D10, Q03);
   "Updated <local time>" without source or index (SC-3); shows PM2.5,
   PM10, temperature. Used only on the school-role dashboard, not on the
   public home or the school page. No health message, no alert, no forecast,
   no history chart, no stale-data handling.

**Not repeated here (covered by agreed rows):** school page nearest station,
distance and labelled hourly value (FR-MAP-022); no AQ layer or AQ filter on
the map (DEC-038, MAP §4.7); school location and no Google Geocoding
(FR-SCH-015); school situation item "monitoring method" (FR-SCH-016); group 1
internal note against the Hanoi directives (FR-SUB-031); marker palette
distinct from pollution-level colours (FR-MAP-007).

**Counts:** Section 1 — 99 candidates (8 index & levels, 24 sources & terms,
5 parameters & storage, 9 refresh & averaging, 12 stations & nearest
station, 5 city-level value, 3 labelling, 3 stale / missing data, 4 history &
charts, 6 forecasting & alerts, 7 health messages, 1 indoor vs outdoor, 3
demonstrator & data agreements, 9 superseded / UI-reference). Of these: 42
Consistent (32 with a DEC — 24 DEC-009, 8 DEC-004 —; 10 with a CON — 6
CON-002, 3 CON-007, 1 CON-008), 19 Superseded (14 DEC-009, 2 DEC-038, 1 each
DEC-003, DEC-004, DEC-027), 4 Conflicts (2 with DEC-009, 1 with CON-002, 1
with CON-008), 34 No decision yet. Section 2 — 21 decision-implied candidates. Section 3 — 30 open
questions.
