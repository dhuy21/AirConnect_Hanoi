-- Accounts, email settings, email-link tokens and consent records (roadmap R-05; schema §2.1, §2.3, §2.4, §2.6).
-- role_grant comes with R-08 and refresh_token with R-06. Foreign keys to tables of
-- later packages (school, demonstration_session, help_request, connection_request)
-- are added by the migrations that create them (convention C-13).

CREATE TABLE account (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  email text NOT NULL CHECK (char_length(email) <= 254),
  pending_email text CHECK (char_length(pending_email) <= 254),
  password_hash text NOT NULL,
  display_name text NOT NULL CHECK (char_length(display_name) BETWEEN 1 AND 50),
  age_confirmed_on date NOT NULL,
  linked_school_id uuid,
  state text NOT NULL CHECK (state IN ('unverified', 'active', 'suspended')),
  suspension_reason text,
  is_test_account boolean NOT NULL DEFAULT false,
  last_sign_in_at timestamptz,
  token_version integer NOT NULL DEFAULT 0,
  failed_sign_in_count integer NOT NULL DEFAULT 0,
  locked_until timestamptz,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK ((state = 'suspended') = (suspension_reason IS NOT NULL))
);
CREATE UNIQUE INDEX account_email_key ON account (lower(email));
CREATE INDEX account_state_created_idx ON account (state, created_at);

CREATE TABLE email_settings (
  account_id uuid PRIMARY KEY REFERENCES account (id) ON DELETE CASCADE,
  review_emails boolean NOT NULL DEFAULT true,
  help_emails boolean NOT NULL DEFAULT true,
  report_emails boolean NOT NULL DEFAULT true,
  staff_emails boolean NOT NULL DEFAULT true,
  alert_opt_in boolean NOT NULL DEFAULT false,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);

CREATE TABLE email_link_token (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  account_id uuid NOT NULL REFERENCES account (id) ON DELETE CASCADE,
  purpose text NOT NULL CHECK (purpose IN ('email_verification', 'email_change_verification', 'password_reset', 'unsubscribe')),
  email_group text CHECK (email_group IN ('review', 'help', 'report', 'staff', 'alert')),
  token_hash text NOT NULL,
  expires_at timestamptz,
  used_at timestamptz,
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK ((purpose = 'unsubscribe') = (email_group IS NOT NULL)),
  CHECK ((purpose = 'unsubscribe') = (expires_at IS NULL))
);
CREATE UNIQUE INDEX email_link_token_hash_key ON email_link_token (token_hash);
CREATE UNIQUE INDEX email_link_token_unsubscribe_key ON email_link_token (account_id, email_group) WHERE purpose = 'unsubscribe';

CREATE TABLE consent_record (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  subject_ref uuid NOT NULL,
  subject_email text NOT NULL CHECK (char_length(subject_email) <= 254),
  consent_type text NOT NULL CHECK (consent_type IN ('privacy_notice', 'alert_opt_in', 'alert_withdrawal', 'help_request_acceptance', 'need_support_agreement')),
  recorded_at timestamptz NOT NULL,
  wording_version text NOT NULL CHECK (char_length(wording_version) <= 100),
  channel text NOT NULL CHECK (channel IN ('registration_form', 'email_settings', 'unsubscribe_link', 'notification', 'my_school')),
  help_request_id uuid,
  connection_request_id uuid,
  demonstration_session_id uuid,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CHECK ((consent_type = 'help_request_acceptance') = (help_request_id IS NOT NULL)),
  CHECK ((consent_type = 'need_support_agreement') = (connection_request_id IS NOT NULL))
);
CREATE INDEX consent_record_subject_idx ON consent_record (subject_ref);
CREATE INDEX consent_record_session_idx ON consent_record (demonstration_session_id) WHERE demonstration_session_id IS NOT NULL;

-- Nothing is sent to a deleted account (FR-NOTIF-015, schema §5.2).
ALTER TABLE email_outbox ADD FOREIGN KEY (recipient_account_id) REFERENCES account (id) ON DELETE CASCADE;
