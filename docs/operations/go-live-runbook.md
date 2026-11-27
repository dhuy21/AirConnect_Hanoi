# Go-live runbook — P0 hotfixes (W-01 to W-06)

| Status | Version | Owner | Last updated |
|---|---|---|---|
| Draft | 0.1 | Product owner | 2026-11-27 |

> **Superseded** (`DEC-170`): describes the discarded code; kept for traceability.

How to deploy the P0 hotfixes of the [gap analysis](../product/gap-analysis.md)
safely to **staging**, then **production**, and the go-live checklist of
`DEC-131` / NFR-037. Commands target Railway from a developer machine, always
the **PostGIS** service (see [`CONTRIBUTING.md`](../../CONTRIBUTING.md)).

> **Read first.** The backend runs migrations automatically before each deploy
> (`preDeployCommand` in `apps/backend/railway.toml`). Merging into `staging`
> deploys staging at once, and migration `DropStudentSensitiveFields` then
> **permanently deletes** the students' health status, birth date, sex and
> phone. Back up **before** merging.

## 1. The pull requests

| PR | Branch | Content | Base |
|---|---|---|---|
| #55 | `fix/p0-security` | W-01 seed passwords · W-02 registration closed, sensitive fields dropped · W-03 endpoint access control | `staging` |
| #56 | `fix/p0-fixtures` | W-04 invented data removed; `bootstrap:admin`, `purge:fixtures` | `fix/p0-security` |
| #57 | `fix/p0-session` | W-05 shorter sessions, no token cookie, CSP, HSTS | `fix/p0-fixtures` |
| #58 | `fix/p0-legal` | W-06 legal pages, band, no indexing, OSM attribution; contact form closed | `fix/p0-session` |

Merge in this order. After each merge, check that the next PR's base is now
`staging` (GitHub retargets it when the merged branch is deleted; otherwise
edit the base by hand), and wait for its CI to pass again.

Recommended: merge all four into `staging`, run section 3 on staging, check
section 4, and only then open the `staging` → `main` pull request for
production.

## 2. Before merging into an environment

Do this for staging before merging #55, and for production before merging
`staging` → `main`.

1. **Back up the database.** Take a Railway backup of the PostGIS service and
   keep a `pg_dump` copy outside Railway:
   ```bash
   railway run --service PostGIS --environment <env> -- \
     sh -c 'pg_dump "$DATABASE_PUBLIC_URL" -Fc -f backup-<env>-$(date +%Y%m%d).dump'
   ```
   This needs `pg_dump` 16 on your machine; check the name of the public
   connection variable on your PostGIS service (`DATABASE_PUBLIC_URL` on the
   Railway Postgres template). Keep the dump until the legal assessment of
   step 2.6 is closed.
2. **Rotate the database password.** A database password appears in the public
   git history (commit `c07fc36`, `backend/README.md`). Treat every value that
   was ever committed as disclosed: change the PostgreSQL password of each
   environment and make sure the services' `DATABASE_URL` follow the new value.
3. **Backend variables** (Railway → Backend service):
   - `JWT_SECRET`: a new value of at least 32 characters
     (`openssl rand -base64 48`). The backend refuses to start with a shorter
     one. This also invalidates every token issued before.
   - `JWT_EXPIRATION`: delete it, or set `2h`. A value such as `7d` makes the
     backend refuse to start.
   - `REGISTRATION_ENABLED`, `CONTACT_FORM_ENABLED`: leave unset (off).
4. **Frontend variables** (Railway → Frontend service, needed at build time):
   - `NEXT_PUBLIC_API_URL`: the backend URL (the CSP `connect-src` uses it).
   - `NEXT_PUBLIC_CONTACT_EMAIL`: the team's shared contact address (`DEC-119`).
   - `NEXT_PUBLIC_REGISTRATION_ENABLED`, `NEXT_PUBLIC_CONTACT_FORM_ENABLED`: leave unset.
5. **Local `.env` of every developer:** change `JWT_EXPIRATION=7d` to `2h`, and
   use a `JWT_SECRET` of at least 32 characters.
6. **Check for real people's data.** Before anything is purged, count the
   accounts and messages that the old seed did not create:
   ```sql
   SELECT count(*) FROM students WHERE id > 25;
   SELECT count(*) FROM feedbacks;
   ```
   If real people registered (they were asked for health status, birth date,
   sex and phone) or sent messages, their data may have been readable by any
   school account (gap analysis U-02, U-03). Decide with Vietnamese legal
   advice, without delay, whether Decree 356/2025 obligations apply (notably
   notifying A05 within 72 hours of becoming aware of a breach), and keep the
   backup of step 1 for that assessment.

## 3. After the deploy

1. Check the deploy logs: migrations ran, the backend is healthy (`/api/health`).
2. **Purge the invented data and lock the disclosed accounts:**
   ```bash
   railway run --service PostGIS --environment <env> \
     pnpm --filter @airconnect/backend purge:fixtures              # dry run: read the counts
   railway run --service PostGIS --environment <env> \
     pnpm --filter @airconnect/backend purge:fixtures -- --confirm # apply
   ```
   Running it a second time must report `0 row(s) changed`.
3. **Accounts.**
   - *Staging:* to get usable test accounts, run
     `pnpm railway:seed:staging:reset` (this empties staging) and keep the
     passwords it prints once in the team's password manager.
   - *Production:* the purge locks the old accounts. If production has no
     working administrator, create one with `bootstrap:admin` (see
     `CONTRIBUTING.md`); its password is printed once.

## 4. Checks in a real browser

On staging (and then production), with the browser console open:

- [ ] No Content-Security-Policy errors in the console on `/`, `/map`, `/resources`, `/feedback`, `/auth`, a dashboard page.
- [ ] Map tiles and school markers are displayed; the attribution links to openstreetmap.org/copyright.
- [ ] The band "Demonstrator — sample content, forms limited to test accounts" is on every page, dashboards included.
- [ ] The footer links open the six legal pages; the contact email is shown, not a placeholder.
- [ ] `/feedback` and the registration tab show the demonstrator notice instead of a form.
- [ ] Sign-in with a test account works; after the token expires (2 h) the dashboard sends you back to sign-in.
- [ ] `/robots.txt` disallows everything; the page source has `noindex, nofollow`.
- [ ] The map, school list and pages are usable when they hold no progress, articles or air-quality data.

## 5. Go-live checklist (`DEC-131`, NFR-037)

| Item | State after W-01 to W-06 | Remaining action |
|---|---|---|
| Committed secrets and plain-text seed passwords removed | Done in code (W-01); gitleaks no longer ignores the seed | Rotate the DB password (2.2); purge locks the old accounts (3.2) |
| Old sensitive fields removed | Done in code and by migration (W-02) | Backup first (2.1); legal assessment if real data existed (2.6) |
| Production holds no fictitious seed data (NFR-036) | Seed refuses production (W-04) | Run `purge:fixtures --confirm` (3.2) |
| Legal pages published | Done as drafts (W-06) | Fill in the controllers' names; set `NEXT_PUBLIC_CONTACT_EMAIL`; legal review before the pilot |
| WAQI notification | Not sent; no air-quality data is shown yet | Send [the notification](waqi-notification.md) before AQICN data appears (FR-AQ-007) |
| Email allow-list | Not applicable yet: the platform sends no email, and registration and the contact form are closed | Build with the email service (P1) |
| Backups enabled and one restore tested (NFR-033) | Not evidenced | Enable Railway backups; restore one backup into a throwaway database and check it |
| Errors and uptime monitored (NFR-035) | Not set up | Set up error tracking (Sentry variables exist in `.env.example`) and an uptime check on `/api/health` and `/` |
| Domain and region (NFR-032, `DEC-120`) | Services on `*.up.railway.app` | Buy the `.org`/`.com` domain; confirm the Singapore region of every service |
| Cost ceiling 20 USD/month, alert at 80 % (NFR-040) | Not evidenced | Set a Railway usage limit and alert |
| Breach procedure (NFR-011) | Not written | Write the one-page procedure: who decides, A05 within 72 hours for real personal data |

The demonstrator is ready for partner reviews once sections 2 to 4 pass and
the first four rows of section 5 are done. The other rows must be closed
before the platform is opened to real users.
