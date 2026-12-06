-- Email outbox, send log and blocked addresses (roadmap R-04; schema §5.2 to §5.4, ADR 0008).
-- The foreign keys of recipient_account_id (to account, R-05) and of
-- demonstration_session_id (to demonstration_session) are added by the
-- migrations that create those tables (convention C-13).

CREATE TABLE email_outbox (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  recipient_email text NOT NULL CHECK (char_length(recipient_email) <= 254),
  recipient_account_id uuid,
  email_kind text NOT NULL CHECK (email_kind IN ('account_security', 'workflow', 'alert')),
  email_group text CHECK (email_group IN ('review', 'help', 'report', 'staff', 'alert')),
  event_type text NOT NULL,
  subject text NOT NULL,
  body_text text NOT NULL,
  not_after timestamptz,
  state text NOT NULL DEFAULT 'queued' CHECK (state IN ('queued', 'sending', 'retry')),
  attempts integer NOT NULL DEFAULT 0,
  next_attempt_at timestamptz NOT NULL DEFAULT now(),
  demonstration_session_id uuid,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX email_outbox_due_idx ON email_outbox (state, next_attempt_at);
CREATE INDEX email_outbox_session_idx ON email_outbox (demonstration_session_id) WHERE demonstration_session_id IS NOT NULL;

CREATE TABLE email_send_log (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  recipient_masked text NOT NULL,
  recipient_hash text NOT NULL,
  email_kind text NOT NULL CHECK (email_kind IN ('account_security', 'workflow', 'alert')),
  event_type text NOT NULL,
  outcome text NOT NULL CHECK (outcome IN ('sent', 'failed', 'hard_bounce', 'spam_complaint', 'refused', 'dropped')),
  provider_message_id text,
  sent_at timestamptz NOT NULL,
  demonstration_session_id uuid,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX email_send_log_sent_idx ON email_send_log (sent_at);
CREATE INDEX email_send_log_provider_idx ON email_send_log (provider_message_id);
CREATE INDEX email_send_log_session_idx ON email_send_log (demonstration_session_id) WHERE demonstration_session_id IS NOT NULL;

CREATE TABLE blocked_email_address (
  address_hash text PRIMARY KEY,
  reason text NOT NULL CHECK (reason IN ('hard_bounce', 'spam_complaint')),
  marked_at timestamptz NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
