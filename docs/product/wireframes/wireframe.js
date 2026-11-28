/* AirConnect Hanoi — low-fidelity wireframes: shared shell and review tooling.
   Each screen page holds only its own content in <template id="screen">;
   this script wraps it in the shared shell (band, header, footer), draws it
   in a 360 px mobile frame and a 1200 px desktop frame, and lets the reviewer
   switch states. Elements carry data-when="key:value ..." (all keys must
   match; "|" separates alternatives). */

/* Screen inventory of user-flows.md §35, with the wireframe batch. */
const SCREENS = [
  // Batch 0 — shell and sample screen
  { file: 'school-page.html', name: 'School page', batch: 0, flows: 'UF-01, 02, 11, 14–16, 18, 19', drawn: true },
  // Batch 1 — public and account screens (UF-01 to UF-10)
  { file: 'home.html', name: 'Home', batch: 1, flows: 'UF-01 to 08, 12' , drawn: true },
  { file: 'school-map.html', name: 'School map', batch: 1, flows: 'UF-02, 11' , drawn: true },
  { file: 'handbook.html', name: 'Handbook', batch: 1, flows: 'UF-01, 03' , drawn: true },
  { file: 'article-page.html', name: 'Article page', batch: 1, flows: 'UF-01 to 03, 12, 17' , drawn: true },
  { file: 'success-story-page.html', name: 'Success story page', batch: 1, flows: 'UF-03, 17' , drawn: true },
  { file: 'feedback-board.html', name: 'Feedback board', batch: 1, flows: 'UF-04, 05' , drawn: true },
  { file: 'feedback-report-page.html', name: 'Feedback report page', batch: 1, flows: 'UF-01, 04, 05, 12' , drawn: true },
  { file: 'feedback-report-form.html', name: 'Feedback report form', batch: 1, flows: 'UF-04' , drawn: true },
  { file: 'my-reports.html', name: 'My reports', batch: 1, flows: 'UF-04' , drawn: true },
  { file: 'contact-form.html', name: 'Contact form', batch: 1, flows: 'UF-04, 06, 20' , drawn: true },
  { file: 'legal-pages.html', name: 'Legal pages', batch: 1, flows: 'UF-07' , drawn: true },
  { file: 'registration.html', name: 'Registration', batch: 1, flows: 'UF-07, 13, 32' , drawn: true },
  { file: 'email-verification.html', name: 'Email verification', batch: 1, flows: 'UF-07, 09' , drawn: true },
  { file: 'sign-in.html', name: 'Sign-in', batch: 1, flows: 'UF-03, 05, 07, 08, 12, 20' , drawn: true },
  { file: 'password-reset-request.html', name: 'Password reset request', batch: 1, flows: 'UF-08' , drawn: true },
  { file: 'set-new-password.html', name: 'Set new password', batch: 1, flows: 'UF-08' , drawn: true },
  { file: 'my-account.html', name: 'My account', batch: 1, flows: 'UF-09' , drawn: true },
  { file: 'email-settings.html', name: 'Email settings', batch: 1, flows: 'UF-10, 11' , drawn: true },
  { file: 'unsubscribe-page.html', name: 'Unsubscribe page', batch: 1, flows: 'UF-10' , drawn: true },
  // Batch 2 — general user and school representative (UF-11 to UF-20)
  { file: 'personal-dashboard.html', name: 'Personal dashboard', batch: 2, flows: 'UF-04, 08 to 11, 13 to 15, 19, 20, 24, 26, 30 to 33' , drawn: true },
  { file: 'invitation-acceptance.html', name: 'Invitation acceptance', batch: 2, flows: 'UF-13' , drawn: true },
  { file: 'my-school.html', name: 'My school', batch: 2, flows: 'UF-13 to 20, 26, 33' , drawn: true },
  { file: 'school-situation-form.html', name: 'School situation form', batch: 2, flows: 'UF-14' , drawn: true },
  { file: 'submission-form.html', name: 'Submission form', batch: 2, flows: 'UF-14, 15' , drawn: true },
  { file: 'school-record-proposal-form.html', name: 'School record proposal form', batch: 2, flows: 'UF-16' , drawn: true },
  { file: 'article-submission-form.html', name: 'Article submission form', batch: 2, flows: 'UF-17' , drawn: true },
  { file: 'success-story-form.html', name: 'Success story form', batch: 2, flows: 'UF-17' , drawn: true },
  { file: 'help-offer-form.html', name: 'Help offer form', batch: 2, flows: 'UF-18, 33' , drawn: true },
  { file: 'help-request-form.html', name: 'Help request form', batch: 2, flows: 'UF-19, 33' , drawn: true },
  // Batch 3 — staff (UF-21 to UF-31)
  { file: 'staff-area.html', name: 'Staff area', batch: 3, flows: 'UF-27 to 33' , drawn: true },
  { file: 'work-queue.html', name: 'Work queue', batch: 3, flows: 'UF-21 to 23, 25 to 28, 31' , drawn: true },
  { file: 'report-moderation.html', name: 'Report moderation', batch: 3, flows: 'UF-21' , drawn: true },
  { file: 'review-item.html', name: 'Review item', batch: 3, flows: 'UF-22, 33' , drawn: true },
  { file: 'report-follow-up.html', name: 'Report follow-up', batch: 3, flows: 'UF-23, 24' , drawn: true },
  { file: 'difficulty-report-follow-up.html', name: 'Difficulty report follow-up', batch: 3, flows: 'UF-25' , drawn: true },
  { file: 'help-escalation.html', name: 'Help escalation', batch: 3, flows: 'UF-26' , drawn: true },
  { file: 'article-editor.html', name: 'Article editor', batch: 3, flows: 'UF-27' , drawn: true },
  { file: 'home-content-editor.html', name: 'Home content editor', batch: 3, flows: 'UF-27, 29' , drawn: true },
  { file: 'guidance-texts.html', name: 'Guidance texts', batch: 3, flows: 'UF-27' , drawn: true },
  { file: 'expert-review.html', name: 'Expert review', batch: 3, flows: 'UF-27' , drawn: true },
  { file: 'account-administration.html', name: 'Account administration', batch: 3, flows: 'UF-28, 32' , drawn: true },
  { file: 'contact-message.html', name: 'Contact message', batch: 3, flows: 'UF-28, 31' , drawn: true },
  { file: 'school-administration.html', name: 'School administration', batch: 3, flows: 'UF-13, 29' , drawn: true },
  { file: 'school-import.html', name: 'School import', batch: 3, flows: 'UF-29, 32' , drawn: true },
  { file: 'solution-groups.html', name: 'Solution groups', batch: 3, flows: 'UF-29' , drawn: true },
  { file: 'reference-lists.html', name: 'Reference lists', batch: 3, flows: 'UF-29' , drawn: true },
  { file: 'monitoring-stations.html', name: 'Monitoring stations', batch: 3, flows: 'UF-29' , drawn: true },
  { file: 'analytics.html', name: 'Analytics', batch: 3, flows: 'UF-30' , drawn: true },
  { file: 'status-page.html', name: 'Status page', batch: 3, flows: 'UF-30' , drawn: true },
  { file: 'audit-log.html', name: 'Audit log', batch: 3, flows: 'UF-30' , drawn: true },
  // Batch 4 — demonstrator mode only (UF-32, UF-33)
  { file: 'demonstration-session.html', name: 'Demonstration session', batch: 4, flows: 'UF-33' , drawn: true },
  { file: 'sample-items.html', name: 'Sample items', batch: 4, flows: 'UF-32' , drawn: true },
];

const BATCHES = {
  0: 'Batch 0 — shared shell and sample screen',
  1: 'Batch 1 — public and account screens (UF-01 to UF-10)',
  2: 'Batch 2 — general user and school representative (UF-11 to UF-20)',
  3: 'Batch 3 — staff (UF-21 to UF-31)',
  4: 'Batch 4 — demonstrator mode only (UF-32, UF-33)',
};

const slugFile = (slug) => slug + '.html';
const isDrawn = (file) => SCREENS.some((s) => s.file === file && s.drawn);

/* Shared shell (FR-HOME-006, NFR-055, NFR-056, DEC-183 (4) PC-15). */
const SHELL_TOP = `
<div class="s-band" data-when="mode:on">Demonstrator — sample content, forms limited to test accounts <i class="n">S1</i></div>
<header class="s-header">
  <a class="s-logo" data-to="home">AirConnect Hanoi</a>
  <button class="s-menu-btn" type="button" aria-expanded="false">☰ Menu</button>
  <nav class="s-nav" aria-label="Main">
    <a data-to="home" data-nav="home">Home</a>
    <a data-to="school-map" data-nav="map">School map</a>
    <a data-to="handbook" data-nav="handbook">Handbook</a>
    <a data-to="feedback-board" data-nav="feedback">Feedback board</a>
    <i class="n">S2</i>
  </nav>
  <div class="s-account">
    <a data-to="sign-in" data-when="shell:visitor">Sign in</a>
    <a class="btn primary" data-to="registration" data-when="shell:visitor">Join</a>
    <a data-to="personal-dashboard" data-when="shell:user shell:rep shell:staff">Dashboard</a>
    <a data-to="personal-dashboard" data-when="shell:user shell:rep shell:staff" aria-label="Notifications, 3 unread">🔔 3</a>
    <a data-to="my-school" data-when="shell:rep">My school</a>
    <a data-to="staff-area" data-when="shell:staff">Staff area</a>
    <details class="s-user" data-when="shell:user shell:rep shell:staff">
      <summary>[Display name] ▾</summary>
      <ul>
        <li><a data-to="my-account">My account</a></li>
        <li><a data-to="email-settings">Email settings</a></li>
        <li><a data-to="home">Sign out</a></li>
      </ul>
    </details>
    <i class="n">S3</i>
  </div>
</header>`;

const SHELL_BOTTOM = `
<footer class="s-footer">
  <ul>
    <li><a data-to="legal-pages">Privacy notice</a></li>
    <li><a data-to="legal-pages">Terms of use</a></li>
    <li><a data-to="legal-pages">Community standards</a></li>
    <li><a data-to="legal-pages">Data sources and attribution</a></li>
    <li><a data-to="legal-pages">About and disclaimer</a></li>
    <li><a data-to="legal-pages">Accessibility statement</a></li>
    <li><a data-to="contact-form">Contact us</a></li>
  </ul>
  <p>Independent platform — not an official portal.</p>
  <p>Map data © OpenStreetMap contributors · Air quality: World Air Quality Index project (aqicn.org) <i class="n">S4</i></p>
</footer>`;

const SHELL_NOTES = [
  ['S1', 'Demonstrator band on every page, only in demonstrator mode.', 'NFR-055, FR-ACC-038'],
  ['S2', 'Main navigation: Home, School map, Handbook, Feedback board. On phones it folds behind "Menu". The current page is marked in bold, not only by colour.', 'FR-HOME-006, NFR-042, NFR-043'],
  ['S3', 'Visitors: "Sign in" and "Join". Signed-in people: "Dashboard" and the notification bell with the unread count (it opens the notification list on the dashboard), plus "My school" for a representative and "Staff area" for staff; the user menu holds "My account", "Email settings" and "Sign out".', 'FR-HOME-003, FR-HOME-006, FR-HOME-008, FR-NOTIF-045, DEC-183 (4)'],
  ['S4', 'Footer on every page: the six legal pages, the contact form, "Independent platform — not an official portal", map and air-quality attributions.', 'NFR-056, NFR-057'],
];

/* ---------- State matching ---------- */

function matches(expr, state) {
  return expr.split('|').some((alt) => {
    const conds = {};
    alt.trim().split(/\s+/).filter(Boolean).forEach((tok) => {
      const [k, v] = tok.split(':');
      (conds[k] = conds[k] || []).push(v);
    });
    return Object.entries(conds).every(([k, vs]) => vs.includes(state[k]));
  });
}

function currentState() {
  const state = {};
  document.querySelectorAll('.wf-controls select[data-key]').forEach((sel) => {
    state[sel.dataset.key] = sel.value;
    const opt = sel.selectedOptions[0];
    if (opt && opt.dataset.shell) state.shell = opt.dataset.shell;
  });
  if (!state.shell) state.shell = 'visitor';
  return state;
}

function applyState() {
  const state = currentState();
  document.querySelectorAll('.wf-device [data-when]').forEach((el) => {
    el.hidden = !matches(el.dataset.when, state);
  });
}

/* ---------- Links between screens ---------- */

function wireLinks(root) {
  root.querySelectorAll('[data-to]').forEach((a) => {
    const file = slugFile(a.dataset.to);
    if (isDrawn(file)) {
      a.href = file;
    } else {
      a.href = '#';
      a.classList.add('todo');
      a.title = 'Not drawn yet';
      a.addEventListener('click', (e) => e.preventDefault());
    }
  });
}

/* ---------- Screen page ---------- */

function buildScreenPage() {
  const tpl = document.getElementById('screen');
  const nav = document.body.dataset.nav;

  // Controls shared by every page: demonstrator mode, viewport, notes.
  const controls = document.querySelector('.wf-controls');
  controls.insertAdjacentHTML('afterbegin', `
    <label>Demonstrator mode <select data-key="mode"><option value="off">off (real product)</option><option value="on">on</option></select></label>`);
  controls.insertAdjacentHTML('beforeend', `
    <span><button type="button" data-vp="both" aria-pressed="true">Both</button>
    <button type="button" data-vp="mobile" aria-pressed="false">Mobile 360</button>
    <button type="button" data-vp="desktop" aria-pressed="false">Desktop 1200</button></span>
    <label><input type="checkbox" class="wf-toggle-notes" checked> Notes</label>`);

  const frames = document.querySelector('.wf-frames');
  [['mobile', 'Mobile — 360 px'], ['desktop', 'Desktop — 1200 px']].forEach(([cls, caption]) => {
    const frame = document.createElement('div');
    frame.className = 'wf-frame ' + cls;
    frame.innerHTML = `<p class="wf-caption">${caption}</p><div class="wf-device">${SHELL_TOP}<main class="s-main"></main>${SHELL_BOTTOM}</div>`;
    frame.querySelector('.s-main').appendChild(tpl.content.cloneNode(true));
    if (nav) {
      const cur = frame.querySelector(`.s-nav [data-nav="${nav}"]`);
      if (cur) cur.setAttribute('aria-current', 'page');
    }
    const header = frame.querySelector('.s-header');
    const menuBtn = frame.querySelector('.s-menu-btn');
    menuBtn.addEventListener('click', () => {
      const open = header.classList.toggle('open');
      menuBtn.setAttribute('aria-expanded', String(open));
    });
    frames.appendChild(frame);
  });

  wireLinks(frames);

  // Shell notes are appended to the page's own notes table.
  const tbody = document.querySelector('.wf-notes tbody');
  if (tbody) {
    SHELL_NOTES.forEach(([n, what, rows]) => {
      tbody.insertAdjacentHTML('beforeend', `<tr><td><i class="n">${n}</i></td><td>${what}</td><td><code>${rows}</code></td></tr>`);
    });
  }

  controls.addEventListener('change', (e) => {
    if (e.target.matches('.wf-toggle-notes')) {
      document.body.classList.toggle('no-notes', !e.target.checked);
    } else {
      applyState();
    }
  });
  controls.querySelectorAll('[data-vp]').forEach((btn) => {
    btn.addEventListener('click', () => {
      controls.querySelectorAll('[data-vp]').forEach((b) => b.setAttribute('aria-pressed', String(b === btn)));
      const vp = btn.dataset.vp;
      frames.querySelector('.mobile').hidden = vp === 'desktop';
      frames.querySelector('.desktop').hidden = vp === 'mobile';
    });
  });

  applyState();
}

/* ---------- Index page ---------- */

function buildIndex() {
  const out = document.getElementById('screens');
  Object.entries(BATCHES).forEach(([b, title]) => {
    const rows = SCREENS.filter((s) => String(s.batch) === b).map((s) => `
      <tr>
        <td>${s.drawn ? `<a href="${s.file}">${s.name}</a>` : s.name}</td>
        <td>${s.flows}</td>
        <td>${s.drawn ? 'Drawn' : 'To draw'}</td>
      </tr>`).join('');
    out.insertAdjacentHTML('beforeend', `
      <h2>${title}</h2>
      <table><thead><tr><th>Screen</th><th>Flows</th><th>State</th></tr></thead><tbody>${rows}</tbody></table>`);
  });
  const drawn = SCREENS.filter((s) => s.drawn).length;
  document.getElementById('count').textContent = `${drawn} of ${SCREENS.length} screens drawn.`;
}

if (document.getElementById('screen')) buildScreenPage();
if (document.getElementById('screens')) buildIndex();
