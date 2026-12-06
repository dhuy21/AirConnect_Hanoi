-- Notification list (roadmap R-07; schema §5.1). Each package adds its event
-- codes (§5.9) to the check by replacing notification_event_type_check.
-- The foreign key of demonstration_session_id is added with that table (C-13).

CREATE TABLE notification (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  recipient_account_id uuid NOT NULL REFERENCES account (id) ON DELETE CASCADE,
  event_type text NOT NULL,
  related_item_type text,
  related_item_id uuid,
  is_read boolean NOT NULL DEFAULT false,
  emailed boolean NOT NULL DEFAULT false,
  demonstration_session_id uuid,
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now(),
  CONSTRAINT notification_event_type_check CHECK (event_type IN ('password_reset', 'password_changed', 'temporary_lock')),
  CHECK ((related_item_type IS NULL) = (related_item_id IS NULL))
);
CREATE INDEX notification_list_idx ON notification (recipient_account_id, is_read, created_at DESC);
CREATE INDEX notification_session_idx ON notification (demonstration_session_id) WHERE demonstration_session_id IS NOT NULL;
