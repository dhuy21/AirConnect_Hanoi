# A6: External fact-check of the AirConnect Hanoi requirement documents

Date of check: 2026-11-23. Author: external fact-check agent (A6).
Inputs: D1 latest proposal, D2 drafts (Part A L0001–L0064), D3 "Data web" data requirements, D4 early AI-platform vision. Line references use the form `D#:Lxxxx`.

Confidence scale: **High** means a primary source (official text or vendor's own page) was read directly. **Medium** means reputable secondary sources (law firms, national press) agree, but the primary text was not read. **Low** means a single secondary source, or the claim is inferred.

---

## 1. Method & sources

- **Approach.** I read all four source documents and extracted factual, technical, legal and data-availability claims. I then checked each one against web sources dated up to 2026-11-23, using primary sources wherever possible:
  - vendor pages: iqair.com, aqicn.org, developers.google.com, operations.osmfoundation.org, strapi.io, contentful.com, open-meteo.com;
  - official portals: moitruongthudo.vn, cem.gov.vn;
  - Vietnamese legal databases (luatvietnam, thuvienphapluat) and national press (VTV, Nhân Dân, Znews, Hà Nội Mới, VietnamPlus);
  - law-firm analyses (DLA Piper, EY Vietnam, Rajah & Tann, Allen & Gledhill, Tilleke);
  - WHO, UNICEF and US EPA material.
- **What I could not read.** Some official pages refused automated fetches (HTTP 403/404: nongnghiepmoitruong.vn, thuvienphapluat Q&A, tapchimoitruong). The IQAir API documentation (api-docs.iqair.com) rendered empty. For these I relied on search-result extracts and say so where it matters.
- **Rules followed.** No downloads or code execution, the code repository was not touched, and no personal data went into any search. All web content was treated as data.
- **Items carried over from the prior quick check (re-confirmed briefly):**
  - Hanoi's 2-tier local government: Resolution 1656/NQ-UBTVQH15 of 16/06/2025 gives 126 commune-level units (51 wards, 75 communes), operating from 01/07/2025. Confidence: High.
  - VN_AQI is defined by Decision 1459/QĐ-TCMT of 12/11/2019. I found no replacement up to Nov 2026, and moitruongthudo.vn still cites it. Confidence: High.
  - The PDP Law 91/2025/QH15 and Decree 356/2025/NĐ-CP are both effective 01/01/2026. **New since the prior check:** the sanctions decree, Decree 330/2026/NĐ-CP, was issued 19/08/2026 and took effect immediately. Confidence: High/Medium.

---

## 2. Verification table

| # | Claim (doc refs) | Verdict | Evidence summary | Key sources | Requirement implication |
|---|---|---|---|---|---|
| 1a | IQAir is a suitable **primary** source, and an API key is enough (`D3:L0014`, `L0026`) | **Partially correct** | The free Community plan allows 5 calls/min, 500/day and 10,000/month. It returns **city-level** data only: overall US and CN AQI plus weather, and **no pollutant concentrations**. Station-level data and concentrations need the paid Startup plan; forecasts and history need Enterprise. Paid prices are not published. The API terms are not public, and the general site ToS (updated 14/07/2026) limits content to "personal, non-commercial use" and bans scraping and republication without written permission. | iqair.com/air-pollution-data-api; iqair.com/legal/terms-conditions | Free IQAir gives one Hanoi-wide number and cannot feed per-school values or "fusion". Written permission or a paid plan is needed for public display. |
| 1b | IQAir covers Hanoi stations (`D4:L0095`) | **Correct** (website) / **Partially** (free API) | The Hanoi page lists 55 stations from 51 contributors: the city portal, embassies, businesses, international schools and individuals. The index shown is the US AQI. | iqair.com/vietnam/hanoi | The free API cannot reach individual stations. |
| 2 | AQICN as **backup** source (`D3:L0016`, `D4:L0096`) | **Correct, with conditions** | The API is free with a token. The documented default quota is 1,000 requests/second. Terms: attribution to WAQI **and** the originating agency is mandatory; public use by a non-profit needs **prior e-mail notification**, and by a for-profit needs explicit agreement; no paid apps; **data "cannot be redistributed as cached or archived data"**. Values are converted to the **US EPA AQI**. Hanoi feeds come from cem.gov.vn, moitruongthudo.vn and community sensors. | aqicn.org/api; aqicn.org/faq (US EPA scale); aqicn.org/city/vietnam/hanoi | Notify WAQI before launch and show the attribution. Storing history and showing public history charts (`D3:L0027`) conflicts with the "no archived redistribution" clause, so written permission is needed. |
| 2b | The US Embassy Hanoi page as a reference (`D4:L0096`) | **Outdated** | The US State Department stopped publishing embassy monitor data in March 2025. On 22/11/2026 the aqicn "us-embassy" URL showed "Not Available" and credited cem.gov.vn. | CBS/AP Mar 2025; aqicn.org/city/vietnam/hanoi/us-embassy | Do not rely on it as a reference station. |
| 3 | moitruongthudo.vn offers a "web api" (`D3:L0133`) | **Unverifiable / likely incorrect** | The portal shows **hourly VN_AQI** (methodology: Decision 1459). On 23/11/2026 it listed 2 measurement points. No API, open-data, download or terms page was found. National press (VTV, 17/11/2026) reports "only 2 standard stations operating"; 32 older sensor stations are past their service life; the ministry installed 76 rapid sensors in Hanoi by Oct 2026. The national network has 4 stations in Hanoi (Aug 2026). | moitruongthudo.vn; vtv.vn 17/11/2026; nongnghiepmoitruong.vn (search extract) | Treat as a source only under a **data-sharing agreement** with Sở Nông nghiệp và Môi trường (not by scraping). It is the reference that Hanoi's school directive tells schools to use. |
| 3b | cem.gov.vn national data, open API | **No public API found** | Data reaches the public through the cem.gov.vn portal and aggregators such as WAQI. | cem.gov.vn; aqicn station pages | Formal request through UNDP needed. |
| 4 | "Take from several sources and statistically combine for an objective figure" (`D3:L0018`) | **Methodologically unsound as written** | IQAir reports US/CN AQI, WAQI reports US EPA AQI (with ozone as hourly "instant cast"), and the official index is VN_AQI. They differ in breakpoints and averaging (US EPA changed its PM2.5 breakpoints from 6 May 2024, with Good up to 9.0 µg/m³; VN_AQI uses NowCast hourly and 24 h daily). Averaging index values across standards gives a number that matches no standard. Professional practice is to fuse **raw concentrations** with timestamps and QA, then compute **one** index. The free sources mostly do not provide raw concentrations. | EPA PM NAAQS AQI fact sheet 2024; Decision 1459 (cem.gov.vn); aqicn FAQ | Pick **VN_AQI as the primary index** (it matches the Hanoi directive), store concentrations rather than AQI, and label the source and averaging period. Drop "statistical fusion" from MVP scope. |
| 4b | AQI "updated daily" (`D1:L0043`) vs "hourly at school" (`D1:L0135`, `D2:L0182`) vs polling every 10–15 min (`D3:L0017`) | **Inconsistent** | Sources update **hourly**, so 10–15 min polling adds no information. A free IQAir call for each of 3,000 schools is impossible (500 calls/day). | as above | Define one cadence: hourly ingest, show hourly NowCast VN_AQI plus the daily value, and deduplicate by timestamp. |
| 5 | Per-school / near-school AQI is achievable (`D1:L0135`, `L0208`) | **Not feasible with official data alone** | Hanoi has about 2–4 reference-grade stations, about 76 government rapid sensors and about 55 IQAir community stations, against about 2,954 schools. Modelled data is coarse: CAMS is about 45 km, and Google's Air Quality API supports Vietnam's local index `vnm_vea` (paid). WMO (2024) says low-cost sensors fill gaps only with co-location calibration. | WMO 2024 LCS report; Google AQ API coverage; Open-Meteo docs | Show "nearest station + distance + type" or a district/ward-level value with an explicit uncertainty label. Per-school AQI only for schools with their own calibrated sensor (fits criterion 3). |
| 6a | School list = "schools registered with Sở GD&ĐT" (`D1:L0076`, `D2:L0010`, `L0343`) | **Partially correct** | Sở GD&ĐT reports 2,954 preschool + general schools for 2025–26, of which 2,337 are public (Aug 2025). No public open-data list with coordinates was found. Hanoi's open-data catalogue (QĐ 3478/QĐ-UBND, 2023) showed no school dataset in the extracts I saw. The education sector has standardised school coordinates for GIS-based admissions, but that data is not public. | congdankhuyenhoc.vn 15/08/2025; vietnamnet; giaoduc.net.vn; QĐ 3478/2023 | The official list plus coordinates must be requested through UNDP. Crawling third-party sites is a fallback with legal and quality risk. |
| 6b | Field "Quận/huyện" (`D3:L0033`); prototype form lists 30 districts | **Outdated** | Districts were abolished from 01/07/2025, leaving 126 wards/communes. | Resolution 1656/NQ-UBTVQH15 | Replace with ward/commune (126). Optionally keep "former district" for familiarity. Also affects "group by district" (`D3:L0091`). |
| 6c | Type: "công lập / tư thục / quốc tế" (`D3:L0034`) | **Partially correct** | Legal ownership types are công lập, dân lập and tư thục. "Quốc tế" is not a legal ownership type; such schools are usually foreign-invested or private schools with international programmes. | Law on Education 2019 (knowledge; Medium) | Model ownership (legal) and programme ("international programme") as separate fields. |
| 7 | Notifications by email / SMS / Zalo / app (`D1:L0025`, `D4:L0091`, `D3:L0100`) | **Feasible, with cost and registration** | SMS needs a registered brandname (tên định danh; vendor-reported fee about 200,000 VND per name, plus per-message fees). Advertising without a brandname can be fined 20–30 M VND under Decree 330/2026 (vendor-reported). Zalo requires a **verified OA**; new OA packages from 01/06/2026 open the API only from the "Tăng trưởng" package (2.5 M VND/yr, reported), and ZNS/template messages are pre-approved and charged per message. Web Push works on iOS only for home-screen web apps (iOS 16.4+). | quasa.io 12/11/2026; brandsvietnam (VietGuys); misa/fpt Zalo guides | MVP: email plus web push. SMS and Zalo need a legal entity (UNDP or a partner), budget and opt-in consent. |
| 8a | Platform collects health-related and student data (`D3:L0062`, `D2:L0056`, `D1:L0127`) | **Legal obligations apply** | Under Law 91/2025 health data is **sensitive**. The law requires a processing impact assessment (DPIA) within 60 days of starting processing, a DPO or DP function, and breach notification within 72 h. Processing data of **children aged 7 and over** needs the consent of the child and the parent/guardian: Art. 24.2 frames this around disclosure, but Decree 330 sanctions it more broadly. "Child" means under 16. Fines apply since 19/08/2026. | DLA Piper VN; EY Decree 330 alert (Oct 2026); Rajah & Tann; Baker McKenzie | Keep sensitive-student data **aggregate only** (no names). Add an age gate and parental consent, or restrict self-registration to 16+. Prepare a DPIA. Name a controller (legal entity). |
| 8b | Hosting abroad (e.g., Railway) | **Triggers cross-border rules** | Storing data collected in Vietnam on foreign cloud counts as **cross-border transfer**, which requires a transfer impact assessment (TIA) filed within 60 days. Separately, the new Cybersecurity Law 116/2025 (effective 01/07/2026) and Decree 333/2026 keep localisation duties for certain online-service providers. | DLA Piper; Rajah & Tann; EY Decree 333 | Prefer hosting in Vietnam, or budget for a TIA and legal review. |
| 8c | Showing a school contact person's email on request (`D1:L0089`, `L0128`, `L0133`) | **Allowed with consent; design mostly OK** | A named person's email is personal data. The proposed opt-in "reveal on request" flow is consistent with consent-based processing. | PDPL (secondary) | Use role mailboxes, log consent, allow withdrawal, rate-limit requests. |
| 9 | "BQL marks whether a school's scenario meets **the city's minimum standard**" (`D2:L0031`) vs "**there is currently no mandatory regulation or minimum standard**" (`D1:L0138`, `D2:L0183`, `L0403`) | **Both inaccurate; D1 is outdated** | There is no formal technical standard (quy chuẩn) for school response scenarios. However, **binding city directives exist**: UBND HN Công văn 6356/UBND-NNMT (01/12/2025) and Sở GD&ĐT Hà Nội Công văn **5095/SGDĐT-CTTTHSSV (03/12/2025)**. These require schools to **limit outdoor activities when VN_AQI is "Xấu" (≥151)**, to **suspend or adjust teaching when VN_AQI ≥ 301**, and to monitor VN_AQI on moitruongthudo.vn. The Ministry of Health (Cục Phòng bệnh, 04/12/2025) issued AQI-band recommendations, including considering school suspension after 3 consecutive days ≥ 301. National Action Plan: Decision 2530/QĐ-TTg (19/11/2025). | luatvietnam (CV 5095); nhandan.vn 04/12/2025; znews 04/12/2025; thuvienphapluat (CV 6356) | Anchor the "city minimum" check on CV 6356/5095 thresholds and use **VN_AQI** bands. Correct the D1 sentence. Re-check for 2026–27 updates. |
| 10 | Mask & ENT-hygiene guidance can be anchored in authoritative sources (`D3:L0050-51`, `D2:L0060`) | **Partially correct** | The Ministry of Health (Dec 2025) recommends masks able to filter PM2.5 at AQI 201–300, and saline nose rinse and gargling from AQI 101. WHO has **no specific recommendation** on masks for children in air pollution. UNICEF EAP suggests KN95/KF94/FFP2 with proper fit for children; WHO/UNICEF COVID guidance says children ≤5 should generally not wear masks. | znews 04/12/2025; UNICEF EAP; WHO Q&A | Content needs medical review. Cite the Ministry of Health. Avoid brand recommendations and age-inappropriate mask advice. |
| 11 | CMS options: Strapi, Contentful (`D3:L0114`) | **Correct, but costs differ** | Strapi 5 Community is free and MIT-licensed when self-hosted; Growth is $45/month. Contentful's Free plan (10 users, 10k records, 2 locales, 100k API calls/month) is positioned "for learning and exploring"; the cheapest paid plan (Lite) is €300/month. | strapi.io/pricing-self-hosted; contentful.com/pricing | Prefer self-hosted Strapi or hard-coded content. Contentful is costly beyond the free tier. |
| 12 | "Need for Google Geocoding API" (`D3:L0040`), app uses OSM/Leaflet | **Conflicts with Google terms** | Google lets you cache lat/lng for only **30 days** (place_id can be stored indefinitely) and requires attribution. Geocoding results shown on a map must be shown on a Google map. For EEA-billed projects created from 08/07/2025, non-place_id content cannot be shown "with any map". Nominatim: max 1 req/s, bulk only as a one-off single-thread job with caching, valid User-Agent, ODbL attribution. | developers.google.com/maps/documentation/geocoding/policies; Google EEA geocoding page; osmfoundation Nominatim policy | Don't use Google Geocoding to build a permanent coordinates table for a Leaflet map. Use official GIS coordinates, school self-pinning with admin verification, and one-off cached Nominatim as a fallback. |
| X1 | Counterpart "Sở Tài nguyên và Môi trường" (`D1:L0239`, `D2:L0243`) | **Outdated** | Merged into **Sở Nông nghiệp và Môi trường Hà Nội** (QĐ 16/2025/QĐ-UBND, 28/02/2025; re-issued QĐ 60/2025/QĐ-UBND, 26/09/2025). Nationally, MONRE became the Ministry of Agriculture and Environment. | vbpl.moj.gov.vn; baodautu.vn | Update the names of stakeholders and data owners. |
| X2 | AQI colour scale "green / yellow–orange / red–purple" (`D1:L0044-47`) | **Incomplete** | VN_AQI has 6 bands: Tốt (0–50, green), Trung bình (51–100, yellow), Kém (101–150, orange), Xấu (151–200, red), Rất xấu (201–300, purple), Nguy hại (301–500, maroon). The document omits the maroon band, which is exactly the level that triggers class suspension. | Decision 1459 (High) | Specify the full 6-band VN_AQI palette and labels. |
| X3 | Forecast for daily recommendations (`D3:L0098`) | **Partially feasible** | An IQAir forecast needs the Enterprise plan. Free alternatives are coarse (CAMS about 45 km via Open-Meteo, with attribution required). | iqair; open-meteo | Use a city-level forecast only, labelled as such. |
| X4 | UNDP-UNV research July 2025; UNDP "Phòng Môi trường"; solutions mostly in international/private schools (`D1:L0009`, `L0012`) | **Unverifiable** | No public record found. Anecdotal support: international schools (UNIS, Concordia) run IQAir monitors. | iqair.com/vietnam/hanoi | Ask UNDP to confirm. |

---

## 3. Detailed findings per item

### Item 1: IQAir API

**Claims:** IQAir as the primary API (`D3:L0014`); an API key is needed (`D3:L0026`); fields required: AQI, PM2.5/PM10, O3, NO2, SO2, CO, temperature, humidity, timestamp (`D3:L0019-24`); IQAir map as a reference (`D4:L0095`).

**Plans** (iqair.com/air-pollution-data-api, read 23/11/2026; confidence High):

| Plan | Price | Call limits | Data |
|---|---|---|---|
| Community | Free | 5/min, 500/day, 10,000/month | City-level data, overall AQI (US & CN), real-time weather |
| Startup | Subscription, price on request | 100/min, 100k/day, 1M/month | Adds station-level data and pollutant concentrations |
| Enterprise | Subscription, price on request | 1,000/min, 1M/day, 10M/month | Adds 7-day daily / 3-day hourly AQI forecasts and 48 h history |

**Fields.** API responses carry `aqius`, `aqicn`, the main pollutant and weather. On the free tier this is enough for "AQI + temperature + humidity", but **not** for the PM2.5/PM10/O3/NO2/SO2/CO concentrations listed in `D3:L0021-22`.

**Terms.**
- I could not find API-specific terms; the documentation site rendered empty.
- The IQAir Terms of Use (last updated 14/07/2026; High) grant content for "personal, non-commercial use only". They prohibit copying, aggregating or republishing without permission, and prohibit automated or bot access to the Services. If permission is granted, the content must be attributed to IQAir.
- Section 23 says public-mode sensor data is available through a free API, but does not license republication.
- **Conclusion:** public display on a UNDP-associated site needs written confirmation from IQAir. Confidence: Medium.

**Hanoi coverage.** The website lists 55 stations from 51 contributors (High). The free API cannot target them individually. `nearest_city` returns the nearest *city* aggregate, so every Hanoi school would get the same value.

**Implication.**
- With about 3,000 schools, per-school calls exceed the free quota by about 6×, even at one call per school per day.
- Any per-school logic must run on our own cached data rather than per-school calls.
- IQAir is a weak "primary" source unless a paid plan or partnership is arranged.

### Item 2: AQICN / WAQI API

**Claims:** AQICN as the backup API (`D3:L0016`); learn the token process (`D3:L0015`).

**Token and quota.**
- Tokens are self-service via aqicn.org/data-platform/token. The `demo` token works only for samples.
- Default quota per the API page is "1,000 requests per second". This is generous; treat it as the vendor's own figure.

**Terms** (aqicn.org/api, read 23/11/2026; High):
- free;
- data must not be sold or used in paid apps;
- **"cannot be redistributed as cached or archived data"**;
- attribution to WAQI **and the originating EPA** (here cem.gov.vn or moitruongthudo.vn) is mandatory;
- **non-profit public use requires prior notification by email**, and for-profit public use needs explicit agreement;
- data are unvalidated;
- terms may change without notice.

**Standard.**
- US EPA AQI: the aqicn FAQ says it follows the US EPA AirNow standard. Hanoi pages state "Values are converted to the US EPA AQI standard."
- Ozone uses hourly "instant cast" rather than NowCast. The averaging used for other pollutants is not stated.
- The API returns per-pollutant **sub-indices** (`iaqi`) rather than raw concentrations. This is from my knowledge of the API; Medium confidence.

**Hanoi stations.** Feeds credit cem.gov.vn and moitruongthudo.vn, plus community and school sensors (e.g., UNIS). The former US Embassy feed stopped in March 2025.

**Implication.**
- Send the notification e-mail before going live and show both attributions.
- The history store and charts (`D3:L0027`), and any "AI prediction" built on archived WAQI data that is shown publicly, need explicit permission from WAQI.

### Item 3: moitruongthudo.vn and national sources

**Claims:** "moitruongthudo.vn (web api)" (`D3:L0133`). D4 open questions ask about number of stations, devices, data formats, open-data cost (`D4:L0085-88`). D2 asks about feasibility of merging school-station data into the city system (`D2:L0043`).

**Findings.**
- **Index and frequency.** The portal shows **VN_AQI, hourly**, citing Decision 1459/QĐ-TCMT (High). No API, open-data licence, download or terms page is visible (High for the visible site; I can't rule out an undocumented JSON endpoint).
- **Operator.** Under Sở Nông nghiệp và Môi trường Hà Nội (formerly Sở TN&MT). Hanoi's school directive explicitly points schools to VN_AQI on moitruongthudo.vn.
- **Station density** (Medium; sources count different things):
  - "only 2 standard monitoring stations operating", and 32 sensor stations past their service life (VTV, 17/11/2026);
  - the national network has 4 stations in Hanoi, with a plan for 5; data shared online with the city since 18/06/2025 (Bộ NN&MT, Aug 2026, search extract);
  - 76 rapid sensors installed by the Ministry in Hanoi by Oct 2026, with about 300 more planned from 2027.
- **National sources.** cem.gov.vn publishes on its portal (Envisoft); I found no public API. WAQI redistributes cem.gov.vn data.
- **Reliability (Low confidence).** One search extract reported the moitruongthudo.vn domain briefly expiring on a 30 Nov (likely 2025).

**Implication.**
- Replace "web api" with a formal **data-sharing request** through UNDP to Sở NN&MT and Cục Môi trường (Bộ NN&MT).
- Until then, use WAQI's redistribution of these feeds (VN-official origin, US-EPA index), or compute VN_AQI from concentrations if obtainable.
- Answer the D4 open questions with "2–5 reference stations + ~76 sensors (2026)", and re-confirm with the agency.

### Item 4: "Statistical fusion" of AQI from multiple sources

**Claim:** `D3:L0018` proposes combining sources statistically for the "most objective" value.

**Evidence.**
- **The indices are not comparable.** US EPA AQI revised its PM2.5 breakpoints on 06/05/2024 (Good ≤ 9.0 µg/m³; EPA fact sheet; High). VN_AQI (Decision 1459) uses its own breakpoints, NowCast hourly values for PM (12 h weighted) and 24 h averages for the daily value (Medium/High). The China AQI differs again.
- **Averaging is invalid.** The same air yields different numbers and categories, so an average across indices has no defined meaning.
- **Real-time convention.** Professional practice (EPA AirNow, Decision 1459) uses NowCast for hourly PM reporting.
- **Low-cost sensors need correction.** WMO (2024) stresses co-location calibration before combining low-cost sensors with reference data.

**Implication** (requirement rewrite):
1. Ingest **concentrations** with source, station ID, coordinates, timestamp, averaging period and QA flag.
2. Compute **VN_AQI** (primary, aligned with the Hanoi directive) and optionally US AQI (secondary, clearly labelled).
3. Where several stations exist, use nearest-station or inverse-distance weighting **on concentrations**, show the uncertainty, and keep provenance.
4. Free IQAir and WAQI largely expose indices rather than concentrations, so true fusion requires paid or official data. **Remove fusion from MVP.**

### Item 5: Per-school AQI feasibility

**Claims:** hourly AQI "at the linked school" (`D1:L0135`, `D2:L0182`); school-level personalisation "requires more data" (`D1:L0208`).

**Evidence.**
- Roughly 2,954 schools vs 2–5 reference stations, about 76 government sensors and about 55 community monitors (IQAir).
- Modelled fields: CAMS is about 45 km resolution. The Google Air Quality API covers Vietnam with local index `vnm_vea`; it is paid, and I could not confirm its resolution.

**Implication.**
- Display "nearest station X km away (type: reference / sensor / community)", or a ward-level value with an uncertainty badge.
- Offer true per-school data only where the school has its own monitor, which links naturally to criterion 3 (`D3:L0048`).
- Add an acceptance criterion: never present an interpolated value as a "school measurement".

### Item 6: Hanoi school data

**Claims:** a list of schools registered with Sở GD&ĐT (`D1:L0076`); source = Sở website or crawling (`D3:L0038`); fields (`D3:L0029-36`); students cannot access the official list (`D1:L0240`).

**Evidence.**
- **Counts.** 2,954 preschool + general schools for 2025–26, of which 2,337 are public; 729 public primary schools; 124 public upper-secondary schools (Sở GD&ĐT via press, Aug 2025; Medium).
- **Scope.** Universities and vocational schools are separate (D4 includes them, `D4:L0005`).
- **Open data.** Hanoi's open-data catalogue (QĐ 3478/QĐ-UBND, 04/07/2023) exists, but I found no school dataset in it.
- **Coordinates.** The education sector has standardised school coordinates for GIS-based admissions (giaoduc.net.vn, VietnamPlus); this suggests an official coordinate set exists but is not public.
- **School codes.** THPT codes are published for admissions, e.g., on a former district portal.
- **Legality of crawling.** I found no specific ban on crawling public pages of government sites. However:
  - contact names, phones and emails of individuals are personal data under PDPL;
  - third-party aggregators may have restrictive terms;
  - the Law on Data 60/2024 (effective 01/07/2025) defines open data but does not itself authorise scraping.
  - Confidence: Medium/Low.
- **Ownership types.** See 6c in the table.
- **Administrative units.** See 6b in the table.

**Implication.**
- Request the official dataset (name, code, level, ownership, ward, coordinates) through UNDP.
- Crawl only official public pages as a fallback, store no personal contact details, and validate with the schools themselves at onboarding.

### Item 7: Notification channels

**Claims:** email or messages (`D1:L0025`); email / Zalo / phone / app (`D4:L0091`); alerts on threshold (`D3:L0100`).

**Evidence.**
- **SMS.** A registered brandname is required (cost and process reported by vendors; Medium/Low). The regulator for brandnames is now under the merged Ministry of Science & Technology (former MIC); this is from my knowledge, Medium.
- **Zalo.**
  - Requires a verified OA. The new OA packages (from 01/06/2026) gate OpenAPI to "Tăng trưởng" (2.5 M VND/yr) or "Toàn diện" (6 M VND/yr) (quasa.io, 12/11/2026; Medium).
  - Template (ZNS/ZBS) messages need pre-approved templates and are billed per message; one vendor guide quotes 250–360 VND (Low). Organisational verification documents are required.
- **Web Push.** Works on iOS only for home-screen web apps, iOS 16.4+ (High, general knowledge).
- **Consent and spam rules apply** for any SMS/Zalo alerts.

**Implication.**
- MVP: **email + in-app + web push**.
- Phase 2: Zalo OA/ZNS under a legal entity (UNDP or a partner). SMS only if budgeted.
- Requirements must name the sending entity and capture opt-in.

### Item 8: Data protection (Law 91/2025, Decree 356/2025, sanctions Decree 330/2026)

**Relevant facts** (DLA Piper; EY Oct 2026; Rajah & Tann; Medium–High):
- **Sensitive data.** Health conditions are sensitive personal data. Decree 356 adds location data obtained via location services.
- **Consent.** It must be explicit; consent cannot be the default.
- **Children:**
  - a child is under 16 (Law on Children);
  - PDPL Art. 24.2 requires consent of the child (7+) **and** the parent/guardian, framed around disclosure of a child's private information;
  - Decree 330 sanctions processing children's data (7+) without both consents, and is not limited to disclosure (EY);
  - the safe reading is to obtain both consents.
- **DPIA.** A processing impact assessment must be filed with A05 (Ministry of Public Security) **within 60 days** of starting processing and kept updated. Startup/small-enterprise exemptions (5 years) exist under conditions; whether they apply to a student/UNDP project is unclear.
- **Cross-border.** Storing data on foreign cloud is a cross-border transfer, and a TIA must be filed within 60 days.
- **DPO.** A DPO or DP department, or an external provider, is required, subject to exemptions.
- **Breach notification.** Within 72 h.
- **Sanctions.** Decree 330/2026/NĐ-CP (19/08/2026, effective immediately) sets fines up to 5% of revenue for some violations. Several fixed fines run up to tens of millions of VND.
- **Cybersecurity.** Law 116/2025/QH15 (effective 01/07/2026) and Decree 333/2026 keep data-localisation duties for certain online-service providers.

**Mapping to the requirements:**
- `D3:L0062` "number of sensitive students" and `D2:L0056` "classification of sensitive students": collect **aggregate counts only**, suppress small counts when publishing, and never collect names or diagnoses.
- `D1:L0127-129` Student accounts (pupils, parents, teachers):
  - add an age gate: under 16 needs verifiable parent consent, or limit self-registration to 16+ / adults in the MVP;
  - minimise fields (name, email, linked school);
  - linking a child to a school is personal data.
- `D1:L0029`: a school dashboard that shows "the full list of linked students" needs a lawful basis and must be minimised. Consider showing only counts.
- `D1:L0089`, `L0128`, `L0133` (contact emails): opt-in reveal with logged consent; prefer role mailboxes.
- Feedback page (`D1:L0091`) accepts anonymous posts that may contain personal data about third parties, so moderation must remove personal data before publication.
- **Hosting.** Hosting outside Vietnam (e.g., Railway, US/EU/SG regions) triggers a TIA. Hosting in Vietnam removes it.
- **Controller.** Name the data controller (UNDP, a partner or a legal entity). UNDP's privileges and immunities may change which law applies; this needs UNDP Legal (open item).

### Item 9: Official guidance on school responses and the "minimum city standard"

**Claims.**
- `D2:L0031`: the BQL marks whether a scenario meets the "city's minimum standard".
- `D1:L0138`, `D2:L0183`, `L0403`: "there is currently no mandatory regulation or minimum standard".
- `D1:L0247`: a minimum standard is needed from experts.

**Evidence:**
- **Hanoi city directive.** UBND Hà Nội Công văn 6356/UBND-NNMT (01/12/2025) instructs Sở GD&ĐT accordingly.
- **Sở GD&ĐT Hà Nội Công văn 5095/SGDĐT-CTTTHSSV (03/12/2025):**
  - limit outdoor activities in hours/days when air quality is "Xấu" or worse;
  - when VN_AQI ≥ 301, schools proactively suspend or adjust study time (press: including switching to suitable teaching modes);
  - staff should monitor VN_AQI on moitruongthudo.vn.
  - Source: luatvietnam, nhandan 04/12/2025. Confidence: High on existence, Medium on exact wording.
- **Ministry of Health (Cục Phòng bệnh), 04/12/2025.** Recommendations per AQI band:
  - 101–150: pupils can be outdoors but should reduce prolonged strenuous exercise;
  - 201–300: sensitive groups including children avoid outdoor activity;
  - ≥ 301 for 3 consecutive days: consider suspending or adjusting school schedules.
- **National Action Plan.** Decision 2530/QĐ-TTg (19/11/2025) on air quality 2026–2030 (education-specific content not verified).
- **Ministry of Education.** I found no national circular from Bộ GD&ĐT specific to air pollution.

**Verdict.**
- No formal standard (quy chuẩn/tiêu chuẩn) exists for school response scenarios, so D2's "city minimum standard" is overstated.
- D1's "no mandatory regulation" is **outdated or incorrect**: binding administrative instructions with VN_AQI thresholds exist since Dec 2025.
- I could not verify whether they were reissued or updated for 2026–27.

**Implication.**
- Define the "minimum baseline" check for criterion 1 as compliance with CV 6356/5095: thresholds at Xấu (151) and Nguy hại (≥301), a monitoring source, and a parent-communication step.
- Use the Ministry of Health bands for advisory text.
- Re-verify each school year.

### Item 10: Mask and ENT-hygiene references

**Evidence.**
- **Ministry of Health (04/12/2025).** At AQI 201–300, wear masks able to filter PM2.5. From AQI 101, rinse the nose and gargle with saline morning and evening, especially after being outdoors.
- **WHO.** No specific recommendation on masks for children in polluted environments (per UNICEF Myanmar page). WHO/UNICEF COVID guidance: children ≤5 generally should not wear masks.
- **UNICEF EAP.** Suggests KN95/KF94/FFP2, fitted to the child's size, and notes masks may not suit some children.

**Verdict.** Authoritative anchors exist for ENT hygiene (Ministry of Health) and general mask advice. Child-specific mask standards are thin.

**Implication.**
- Criteria 5–6 content must cite the Ministry of Health and be reviewed by a paediatric/ENT expert (consistent with `D1:L0215`).
- Do not let schools or vendors recommend mask brands on the platform (`D2:L0060`), given the anti-commercialisation rule in `D1:L0095`.

### Item 11: CMS (Strapi, Contentful)

- **Strapi 5 Community.** Free "forever", MIT, self-hosted. Growth is $45/month for 3 users; Enterprise on request (High).
- **Contentful.**
  - Free plan: 10 users, 10k records, 2 locales, 100k API calls/month, 50 GB CDN bandwidth; positioned "for learning and exploring".
  - Lite: €300/month (High).
  - Terms for production use of the free plan were not checked in detail.
- **Implication.** Hard-code content in the MVP, or self-host Strapi. Contentful only with a sponsor budget. Both are current products.

### Item 12: Geocoding

**Google Geocoding policies** (developers.google.com, read 23/11/2026; High):
- lat/lng may be cached for at most 30 consecutive days; place_id may be stored indefinitely;
- attribution (the Google Maps logo) is required when results are not shown on a Google map;
- per Google's EEA notice (search extract, Medium): for EEA-billed projects, Geocoding content other than lat/lng and place_id may not be used "with any map"; for others, results on a map must be on a Google Map.

**Nominatim** (OSMF policy; High):
- maximum 1 request/s;
- bulk geocoding only as a small one-off single-thread job with caching; scheduled scripts limited to 4 requests/min;
- identifying User-Agent required;
- ODbL attribution;
- no heavy use.

**Implication.**
- A permanent `schools.lat/lng` table drawn on Leaflet/OSM should **not** come from Google Geocoding.
- Use, in order: official GIS coordinates; school self-pinning on the map with admin verification (fits the approval workflow `D3:L0054`); a one-off cached Nominatim run as a fallback.
- Expect poor geocoding of post-merger ward names (my inference).

---

## 4. Requirement implications (prioritised)

**P0: invalidates or must change a stated requirement**

1. **Index standard.** Adopt **VN_AQI** (6 bands, including maroon "Nguy hại") as the primary index, and label any US AQI as secondary. Drop "statistical fusion of AQI values" (`D3:L0018`). If fusion is kept later, fuse concentrations only.
2. **Data sources and licensing.**
   - IQAir free tier is city-level only, with no concentrations, 500 calls/day, and non-public terms. It cannot be the per-school "primary".
   - WAQI requires prior notification, dual attribution, and permission for archived/history display.
   - moitruongthudo.vn has **no public API**, so a formal data-sharing agreement via UNDP is needed.
   - Rewrite `D3:L0014-27` and `D3:L0133` accordingly.
3. **Administrative geography.** Replace "Quận/huyện" with **phường/xã (126)** in the data model, forms (the prototype lists 30 districts), filters and per-district reporting (`D3:L0033`, `L0091`).
4. **"Minimum standard" contradiction.** Replace both statements (`D1:L0138`/`D2:L0183`/`L0403` and `D2:L0031`) with: "no formal technical standard exists; the baseline is Hanoi CV 6356/UBND-NNMT and CV 5095/SGDĐT-CTTTHSSV (Dec 2025): limit outdoor activities at VN_AQI ≥151, suspend or adjust at ≥301".
5. **Personal-data compliance (Law 91/2025, Decree 356/2025, Decree 330/2026).**
   - name a controller;
   - DPIA within 60 days;
   - TIA if hosted abroad;
   - age gate and dual consent for users under 16 (7+ child consent plus parent);
   - sensitive-student data aggregate only;
   - consent-based contact-email reveal;
   - privacy notice;
   - 72 h breach procedure.
   - Reconsider the school dashboard listing linked students (`D1:L0029`).
6. **Per-school AQI.** Not deliverable from available data. Specify "nearest station + distance + station type" or a ward-level estimate with an uncertainty label, and use real per-school data only from school-owned monitors.

**P1: significant scope, cost or design changes**

7. **One update cadence.** Ingest hourly; display hourly (NowCast VN_AQI) and daily. Remove "updated daily" (`D1:L0043`) and the 10–15 min polling (`D3:L0017`). Forecasts are city-level only, or a paid plan.
8. **Geocoding.** Remove the dependency on Google Geocoding (`D3:L0040`). Coordinates come from official GIS data, school self-pinning with verification, or one-off Nominatim with ODbL attribution.
9. **School master data.** Request the official list (code, level, ownership, ward, coordinates) via UNDP. Separate "legal ownership type" (công lập / dân lập / tư thục) from "international programme".
10. **Notifications.** MVP uses email, in-app and web push. Zalo OA/ZNS and SMS brandname require a legal entity, budget and opt-in. Specify the sender identity.
11. **Stakeholder names.** Sở TN&MT → **Sở Nông nghiệp và Môi trường Hà Nội**; national counterparts are now under Bộ Nông nghiệp và Môi trường (Cục Môi trường). Note that management of preschool, primary and lower-secondary schools moved to commune level after 01/07/2025 (my knowledge; Medium).

**P2: content and tooling**

12. Health content (masks, ENT hygiene, AQI advice) must cite the Ministry of Health (Dec 2025) and pass expert review. No brand recommendations.
13. CMS: hard-code content or self-host Strapi (free, MIT). Avoid Contentful unless funded (Lite €300/month).
14. Replace the dead US-Embassy reference (`D4:L0096`). Show source attribution and "unvalidated data" disclaimers on every AQI widget.

---

## 5. Open items needing human or stakeholder confirmation

1. **IQAir.** Written confirmation of API terms for public, non-commercial display by a UNDP-associated platform, and the cost of the Startup plan for station-level data. (Owner: project lead; vendor contact.)
2. **WAQI.** Send the non-profit notification e-mail and ask permission to store and display history and derived forecasts.
3. **Sở Nông nghiệp và Môi trường Hà Nội / Cục Môi trường.**
   - Is there a machine-readable feed or API for moitruongthudo.vn and the 76 new sensors?
   - Current station list, data format, licence, and whether VN_AQI or raw concentrations can be shared.
4. **Sở GD&ĐT Hà Nội.**
   - Official school list with codes and GIS coordinates; permission to use it.
   - Whether CV 5095 was updated or reissued for 2026–27, and whether any formal minimum scenario template exists.
   - Which unit (Sở vs commune UBND) is the counterpart for preschool, primary and lower-secondary schools.
5. **UNDP Vietnam.**
   - Confirm the July 2025 UNDP–UNV study (`D1:L0009`) and the name of the counterpart unit ("Phòng Môi trường" could not be verified).
   - Who will be the legal **data controller**, and whether UN privileges and immunities change which data-protection law applies.
   - Hosting location policy (Vietnam vs abroad).
6. **Legal counsel (Vietnam).**
   - DPIA/TIA obligations and exemptions for this project's legal form.
   - The child-consent scope (Art. 24.2 vs Decree 330).
   - Whether Cybersecurity Law 116/2025 / Decree 333/2026 localisation applies.
   - Spam/consent rules for alerts.
7. **Medical advisers.** Paediatric/ENT review of mask and hygiene guidance, especially mask use by young children.
8. **Zalo / SMS vendors.** Current OA package and ZNS/ZBS template pricing for a non-business organisation, and verification documents required. Figures in this report come from third-party guides.
9. **Not verified by me:**
   - exact VN_AQI breakpoint table (the official PDF was not read; band ranges stated from knowledge, High);
   - aqi.in (`D4:L0097`) terms;
   - spatial resolution of Google's Air Quality API;
   - exact AQICN station count for Hanoi.
