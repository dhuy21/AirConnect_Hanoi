# Product sources

Raw inputs behind the product documents in `docs/product/`. Nothing in this
folder is a requirement by itself — it is the evidence that requirements are
traced back to.

- `extracted/` — line-numbered plain-text extractions of the original `.docx`
  requirement documents.
- `analysis/` — structured analysis reports produced from those extractions
  (one per document, plus a version diff and an external fact-check).
- `register/` — per-area candidate lists gathered from all sources while
  building the requirements register (`<AREA>_candidates.md`). Working input,
  not requirements.

Extracted and analysed on **2026-11-23**. The original `.docx` files are not
versioned (see `.gitignore`); their checksums are recorded below so any
extraction can be matched to the exact file it came from.

## Source documents

| ID | Original file | Language | What it is |
|---|---|---|---|
| **D1** | `Air pollution for schools in Hanoi (website proposal).docx` | VI | Latest proposal to UNDP Vietnam. Equals D2 Part C **plus yellow-highlighted local edits** (saved 2026-04-16). |
| **D2** | `Air pollution for schools in Hanoi (website proposal) (1).docx` | VI | Three stacked versions of the proposal: **Part A** `L0001–L0064` earliest brainstorm (3 pages, per-criterion questionnaires); **Part B** `L0065–L0273` intermediate draft; **Part C** `L0274–end` complete proposal. |
| **D3** | `Data web.docx` | VI | Data requirements, grouped by Priority 1–4. |
| **D4** | `HanoiAir Pollution AI Platform .docx` | EN + VI | Early cross-sector vision ("Use Case Description Overview"), open questions, meeting note of 7/8/2025, link to a v0 prototype. |

Version lineage of the proposal (see `analysis/A3_version_diff.md`):
**D2 Part A → D2 Part B → D2 Part C → D1**.

### SHA-256 of the originals

```
a6dc8d6213f2f22e2ca016db29cad44dd6bf209f500e55036bc942b70ee95965  Air pollution for schools in Hanoi (website proposal) (1).docx
4fdd7a36c4ed5c694fd69e211e56662de2a3ed2905864f8d776638cef4f46b96  Air pollution for schools in Hanoi (website proposal).docx
cb5cbef03bfa4a344c78382d8d2ea6e158dbd0344900018457ba03f99e62a96c  Data web.docx
99e060fd78713c440a6f31db8c88d5b850a5092a137b58ff4ee18849f1c6a9d0  HanoiAir Pollution AI Platform .docx
```

## How sources are weighed

Ruled by the product owner on 2026-11-23. When sources disagree, the conflict
is recorded in the decision log — it is never resolved silently.

| Source | Standing |
|---|---|
| D2 Part C (= D1 without its yellow edits) | **Baseline** for business and functional intent. |
| D1 yellow-highlighted edits | **Proposals only** — not agreed; each one is treated as an open conflict. |
| D3 | Baseline for data requirements. Its yellow/red highlights mean **important / priority**. |
| D2 Parts A and B | Earlier versions. Used for detail missing from Part C (e.g. the per-criterion questionnaires in Part A). |
| D4 | Superseded vision (cross-sector scope). Kept for context, open questions and stakeholder notes. |
| v0 prototype linked from D4 | **UI / idea reference only**, not a requirement source. |
| `analysis/A6_fact_check.md` | External constraints (law, data availability, vendor terms). Verified 2026-11-23; re-check before relying on it. |

## Citing a source

Use `<doc>:L<line>` exactly as the line prefixes appear in `extracted/`, e.g.
`D1:L0135`, `D2:L0031`, `D3:L0018`. A range is written `D2:L0274–L0300`.
The analysis reports use the same scheme, and their own catalog IDs
(`D1-042`, `D2A-017`, `D3-005`, `D4-011`) may also be cited.

## Analysis reports

| File | Covers |
|---|---|
| `A1_proposal_latest.md` | D1 in full: statement catalog, pages, roles, workflows, data, inconsistencies. |
| `A2_earliest_draft.md` | D2 Part A: per-criterion questionnaires, embedded image, gaps. |
| `A3_version_diff.md` | D2 Part B → Part C → D1: chronology and every requirement-changing difference. |
| `A4_data_web.md` | D3: data model, integrations, automation, highlight analysis. |
| `A5_ai_platform.md` | D4: cross-sector features, meeting notes, embedded image, v0 prototype. |
| `A6_fact_check.md` | External verification of claims in D1–D4 (AQI standards and APIs, school data, notifications, personal-data law, Hanoi directives). |

The reports were produced by AI agents reading every line of the extractions.
They are working analysis, not approved documents: findings must be confirmed
against the extracted text before they become requirements.

## Extraction method and limits

- Text was read straight from each `.docx` (`word/document.xml`). Every
  non-empty paragraph became one line `Lnnnn:`; table rows appear as
  `| cell | cell |` between `[TABLE]` and `[/TABLE]`; headings are prefixed with
  `#`, list items with `-`; hyperlink targets are shown as `<url>`; embedded
  images are marked `[IMAGE: media/…]`.
- No comments, footnotes or tracked changes exist in the originals.
  Highlight colours are **not** visible in the text; they are documented in
  `analysis/A3_version_diff.md` (D1) and `analysis/A4_data_web.md` (D3).
- The two embedded images (a Mondial Relay screenshot in D2 Part A; a prototype
  screenshot in D4) are described in reports A2 and A5 but not stored here.
