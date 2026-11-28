---
status: accepted (DEC-191)
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0003 — Frontend rendering and delivery

## Context and Problem Statement

The frontend is an Angular application (`DEC-170`). Angular can render pages
in the browser only (a single-page application, SPA), on a Node server for
each request (server-side rendering, SSR), or ahead of time into static HTML
(prerendering).

How are pages rendered, and where are the built frontend files served from?
The answer decides whether the hosting needs a Node server besides the Java
backend ([ADR 0007](0007-hosting.md)), and whether the browser talks to one origin
or two ([ADR 0009](0009-sessions-and-cookies.md)).

## Decision Drivers

- The online demonstrator must ask search engines not to index it (NFR-002),
  so search ranking does not matter during the demonstrator.
- The demonstrator label must appear in shared-link previews (NFR-058,
  Should). Link-preview robots (Zalo, Facebook) read the HTML without running
  JavaScript.
- Mobile first from 360 px, including the in-app browsers of Zalo and
  Facebook (NFR-043); Core Web Vitals "good" on a mid-range phone, and the map
  library loaded on the map page only (NFR-044, Should, measured at the pilot).
- No third-party host other than the map-tile server (NFR-009): fonts, icons
  and images are served by the platform.
- Security headers, including a content security policy (NFR-025).
- Budget and team size: each extra running service costs money and attention.

## Considered Options

1. **SPA served by the backend**: Angular built to static files and served by
   the Spring Boot application, on the same origin as `/api`.
2. **SPA on a separate static host or CDN**, with the API on another origin
   (for example a subdomain).
3. **Angular SSR**: a Node server renders each page, and calls the Java API.
4. **SPA with prerendered public pages**: static HTML generated at build time
   for pages that do not change per user.

## Decision Outcome

Chosen option: **1. SPA served by the backend**, because it needs no second
service, keeps the browser on one origin (no CORS, simple cookies and content
security policy), and the demonstrator does not need search ranking.

- The Angular build output is packaged into the backend's container image (a
  multi-stage Docker build) and served by Spring Boot. Any path that is not
  `/api/**` or a static file returns `index.html`, so Angular routes work on
  reload.
- Routes are lazy-loaded; the map library is loaded only by the map page
  (NFR-044).
- Fonts with Vietnamese glyphs, icons and images are bundled and served by the
  platform (NFR-009, NFR-047).
- While demonstrator mode is on, every response carries the header
  `X-Robots-Tag: noindex` (NFR-002). This is a runtime header, so switching
  the mode off needs no rebuild (FR-ACC-038).
- `index.html` carries generic Open Graph tags (site name and description).
  The backend fills in the demonstrator label when it serves the file while
  demonstrator mode is on (NFR-058). Link previews are the same for every page.
- Hashed asset files are cached for a long time; `index.html` is not cached.

### Consequences

- Good, because one container serves the whole platform: one service to host,
  deploy and monitor.
- Good, because the browser and the API share one origin, which simplifies
  the session cookies ([ADR 0009](0009-sessions-and-cookies.md)) and the content security policy.
- Bad, because a frontend change needs a new deployment of the backend image.
  Acceptable: both are built and released together ([ADR 0002](0002-application-architecture-and-repository-layout.md)).
- Bad, because shared links show one generic preview, not the page's own
  title. Per-page previews and search ranking come with SSR or prerendering,
  which Angular adds to an existing application; this is revisited at the
  pilot, when the site may be indexed.
- Bad, because the first visit downloads the application before showing
  content; kept small by lazy-loaded routes and measured at the pilot
  (NFR-044).

### Confirmation

- The skeleton serves an Angular route on reload, returns
  `X-Robots-Tag: noindex` with demonstrator mode on and not with it off, and
  shows the label in the Open Graph tags of `index.html` with the mode on.

## Pros and Cons of the Options

### 1. SPA served by the backend

- Good, because one origin, one service, one image.
- Good, because headers, the noindex switch and the preview label are set in
  one place at runtime.
- Neutral, because the JVM serves static files; at the demonstrator's traffic
  this is not a concern.
- Bad, because previews are generic and pages are not indexable (not needed
  now).

### 2. SPA on a separate static host or CDN

- Good, because static files are served from the edge, often for free.
- Bad, because the browser talks to two origins: cross-origin requests, CORS
  set-up, and cookies that only work if both are subdomains of the team's
  domain.
- Bad, because the noindex header and the preview label must be configured on
  the static host, separately from demonstrator mode.
- Bad, because the static host is one more provider to name in the privacy
  notice (NFR-005).

### 3. Angular SSR

- Good, because each page has its own HTML, previews and search ranking.
- Bad, because it adds a Node server to run and pay for, next to the Java
  backend.
- Bad, because server rendering of a map page and of signed-in pages adds
  complexity that the demonstrator does not need.

### 4. SPA with prerendered public pages

- Good, because legal and handbook pages could be plain HTML.
- Bad, because most public pages show data that changes (air quality hourly,
  school records), so prerendering helps only a few pages.
- Neutral, because it can be added later without changing the decision.

## More Information

- Related: [ADR 0002](0002-application-architecture-and-repository-layout.md),
  [ADR 0007](0007-hosting.md), [ADR 0009](0009-sessions-and-cookies.md).
- Revisit at the pilot gate, when the platform may be indexed and per-page
  previews matter.
