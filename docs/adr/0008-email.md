---
status: accepted (DEC-192); amended by ADR 0010
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0008 — Email provider and sending

## Amendment (2026-12-06, ADR 0010)

With Cloud Run scaling to zero (ADR 0010), there is no dispatcher running every
minute. An email is still written to the outbox in the same transaction as its
event; **it is sent right after that transaction commits, within the same
request**. A failed attempt stays in the outbox and is retried by the 5-minute
scheduled call (ADR 0006 as amended); alert emails keep their 18:00 deadline.
Bounces and spam reports are read from the provider every hour instead of every
15 minutes. Everything else in this ADR stays.

## Context and Problem Statement

The platform sends account and security emails, workflow emails and opt-in
alert emails (FR-NOTIF-003). `DEC-130` and NFR-027 require a transactional
email service, in a Singapore or EU region if offered, on a free tier, sending
from the team's domain with SPF, DKIM and DMARC. A hard bounce or spam
complaint puts the address on the blocked-address list, stored as a hash
(NFR-028); failures are "frequent" at 5 in one hour or more than 10 % in
24 hours (NFR-029); every email footer names the project (NFR-030); in the
demonstrator an allow-list makes sending outside the team's list impossible
(NFR-031).

Which provider sends the email, and how does the backend queue, filter and
follow the emails it sends?

## Decision Drivers

- Region Singapore or EU; a data processing agreement; a known retention of
  message data, for the privacy notice (NFR-005).
- Free at the demonstrator's volume (NFR-027); under 100 emails a day at most,
  far fewer while the allow-list applies.
- No open or click tracking: the privacy notice promises no tracking.
- Bounce and complaint information available to the backend (NFR-028,
  NFR-029, FR-ADM-049).
- Sign-up possible for a student team without a legal entity.
- Alert emails only between 06:00 and 18:00 Hanoi time and dropped if not
  sent by 18:00 (FR-NOTIF-010, FR-NOTIF-033).
- One-click unsubscribe for workflow and alert emails (FR-NOTIF-005).

## Considered Options

Researched on 2026-11-28 from the providers' own pages and documentation.

| Provider | Outcome |
|---|---|
| **Scaleway Transactional Email** | Finalist |
| **Amazon SES** (Singapore) | Finalist |
| Mailjet | Possible: 6,000 a month free, EU, but a 1,000-contact cap on the free plan and transfers to the US allowed by its agreement |
| Zoho ZeptoMail | Possible: low price, but a manual account review and unclear free credit |
| SendGrid | Out: free plan retired in 2025 |
| Postmark, Mailgun, MailerSend, SMTP2GO | Out: free tier too small or paid plan over budget |
| Resend | Out: data stored in the United States |
| Brevo | Out: open and click tracking cannot be switched off without an enterprise plan |
| Mailtrap | Out: data stored in the United States |

## Decision Outcome

Chosen option: **Scaleway Transactional Email (region Paris, `fr-par`)**,
because all its data stays in the EU, it never adds tracking, its free
allowance covers the demonstrator, and an individual can sign up without a
sandbox period.

### Provider set-up

- Sender: "AirConnect Hanoi" `<no-reply@example.org>` (FR-NOTIF-008); the real
  domain replaces `example.org` outside this public repository.
- DNS: SPF and DKIM records given by Scaleway; a DMARC record, starting with
  policy `none` and moving to `quarantine` once reports show aligned mail.
- Plan: Essential (300 free emails, then 0.25 EUR per 1,000).
- Credentials (SMTP user and secret, API key) are environment variables at the
  host ([ADR 0007](0007-hosting.md)), never in the repository (NFR-026).

### Sending in the backend

- **One email component** builds and sends every email. It is the only place
  that applies the rules below, so no module can bypass them.
- **Outbox**: an email is written to an outbox table in the same transaction
  as the event that causes it, then sent by a dispatcher running every minute
  with the scheduler and lock of [ADR 0006](0006-scheduled-jobs.md). A failed
  attempt is retried with increasing delay; each attempt is recorded in the
  email send log (masked address, `DEC-160`).
- **Checks before each send**: the address is not on the blocked-address list
  (NFR-028); in demonstrator mode it is on the allow-list (NFR-031), otherwise
  the email is not sent and the send is logged as refused; the recipient's
  settings still allow this kind of email (FR-NOTIF-004, FR-NOTIF-014).
- **Alert emails** carry a deadline of 18:00 Hanoi time the same day; the
  dispatcher drops them after it (FR-NOTIF-033).
- **Protocol**: SMTP with TLS through Spring's mail support. Workflow and alert
  emails carry `List-Unsubscribe` and `List-Unsubscribe-Post` headers next to
  the link in the body (FR-NOTIF-005); the footer is the text of NFR-030.
- **Bounces and complaints**: a job reads the delivery status of recent emails
  from Scaleway's API every 15 minutes and puts hard-bounced or
  spam-reported addresses on the blocked-address list. Scaleway's webhooks
  are still documented as beta, and polling needs no public endpoint; webhooks
  may replace polling later. Scaleway's own block list is temporary (1 week,
  then 1 month), so the platform's list is the one that lasts (NFR-028).
- **Failure counting** (NFR-029, FR-ADM-049) is computed from the email send
  log by the hourly check of [ADR 0006](0006-scheduled-jobs.md).
- **Local development and tests** send to a local mail catcher, never to the
  provider.

### What goes into the privacy notice (NFR-005)

Scaleway (France) processes email addresses and message content as a
processor. Content is deleted once delivered, after a hard bounce, or after
the retry period; delivery metadata and logs are kept while the sending
domain is active; encrypted backups are kept 7 days. The wording is checked
against Scaleway's privacy page when the notice is written.

### Consequences

- Good, because the email provider is in the EU, which the privacy notice can
  state simply, and no tracking can be switched on by mistake.
- Good, because the outbox makes sending reliable and testable: no email is
  lost if the provider is down, and the allow-list is enforced in one place.
- Good, because the provider is behind one component: moving to another
  provider changes the SMTP settings and the status-reading job only.
- Bad, because Scaleway is a smaller provider and new senders start with
  stricter limits; acceptable at the demonstrator's volume.
- Bad, because bounces are seen up to 15 minutes late; acceptable for these
  volumes.
- Bad, because Scaleway keeps delivery logs for as long as the domain is
  active (it plans to shorten this in 2027); the privacy notice says so.

### Confirmation

- From staging, a verification email reaches a team inbox with SPF, DKIM and
  DMARC passing; an address not on the allow-list is refused and logged; a
  test bounce puts the address on the blocked list; an alert email queued
  after 18:00 is dropped. Each is covered by a test or a go-live checklist
  line.

## Pros and Cons of the Options

### Scaleway Transactional Email

- Good, because content, metadata, logs and backups are stored and processed
  in France only, with documented retention.
- Good, because it adds no tracking pixels and rewrites no links.
- Good, because 300 emails are free and more cost 0.25 EUR per 1,000; no
  sandbox; personal accounts accepted (payment method and phone required).
- Bad, because webhooks are still beta and its automatic block list is
  temporary; both are handled in the backend.

### Amazon SES (Singapore)

- Good, because it is in the same region as the application, with mature
  deliverability and a permanent suppression list; tracking is off unless
  configured.
- Bad, because a new account starts in a sandbox and must request production
  access, which can be delayed or refused.
- Bad, because new accounts get no free SES allowance (about 0.30 USD a month
  at this volume), so NFR-027 would need amending; set-up (IAM, SNS) is
  heavier.

### Mailjet

- Good, because 6,000 emails a month are free, with EU data centres and event
  webhooks.
- Bad, because the free plan caps contacts at 1,000 and can hold sending above
  it, and its agreement allows transfers to the United States.

### Zoho ZeptoMail

- Good, because it is cheap, with good tracking controls and signed webhooks.
- Bad, because the account goes through a manual review, there is no Singapore
  region, and the free credit and its validity are unclear.

## More Information

- Sources (read 2026-11-28): Scaleway documentation (repository
  `scaleway/docs-content`, pages on data privacy, capabilities and limits,
  webhooks and block lists); aws.amazon.com/ses/pricing and the SES developer
  guide; the pricing and privacy pages of the other providers.
- Not verified before acceptance, checked at set-up: the exact API fields that
  report a hard bounce or a spam report, and whether webhooks have left beta.
- Related: [ADR 0006](0006-scheduled-jobs.md), [ADR 0007](0007-hosting.md).
