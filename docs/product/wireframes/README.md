# Wireframes — AirConnect Hanoi

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Approved | 1.0 | Product owner | 2026-11-28 |

Low-fidelity wireframes of the screens listed in the
[user flows](../user-flows.md) (§35, screen inventory). They fix layout, order
of information and states; visual design (colours, fonts, icons) comes later.
They are review material, not product code.

## How to open

Open [`index.html`](index.html) in a browser (no server or internet access
needed). Each screen page shows a 360 px mobile frame and a 1200 px desktop
frame. The bar at the top switches:

- **Demonstrator mode** off (the real product) or on;
- the **viewer** (visitor, general user, representative, staff…) and the
  screen's own states (empty, error, out-of-date data…);
- **viewport** (both, mobile, desktop) and the numbered **notes**.

## Conventions

- Grey boxes and real English labels; Vietnamese names keep their Vietnamese
  form (`DEC-012`). All school and person data is fictional.
- Values the documents do not fix are shown in brackets, e.g. `[Station name]`.
- Blue numbered badges link a part of the screen to the notes table, which
  cites the register rows. A note marked **Wireframe proposal** is a layout
  choice not required by any row, to be approved with the screen; once
  approved it reads **Approved layout** with its decision.
- Shared shell (band, header, navigation, user menu, footer) and the screen
  list live in [`wireframe.js`](wireframe.js) and [`wireframe.css`](wireframe.css);
  a screen page holds only its own content.

## Batches

| Batch | Screens | State |
|---|---|---|
| 0 | Shared shell and the **School page** as the sample screen | Approved (`DEC-187`) |
| 1 | Public and account screens (UF-01 to UF-10), 19 screens | Approved (`DEC-187`) |
| 2 | General user and school representative (UF-11 to UF-20), 10 screens | Approved (`DEC-188`) |
| 3 | Staff (UF-21 to UF-31), 21 screens | Approved (`DEC-189`) |
| 4 | Demonstrator mode only (UF-32, UF-33), 2 screens | Approved (`DEC-190`) |
