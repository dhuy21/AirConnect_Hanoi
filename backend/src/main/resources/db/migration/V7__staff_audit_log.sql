-- Audit log (roadmap R-08; schema §5.6, P-18) and the notification codes of R-08 (§5.9).
-- The foreign key of demonstration_session_id is added with that table (C-13).

CREATE TABLE audit_log_entry (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  actor_ref uuid NOT NULL,
  actor_role text NOT NULL CHECK (actor_role IN ('editor', 'moderator', 'operator', 'administrator')),
  action text NOT NULL CHECK (action IN ('role_grant', 'role_removal', 'invitation', 'suspension', 'reinstatement', 'account_deletion', 'school_record_change', 'solution_group_change', 'review_decision', 'report_moderation', 'label_change', 'featuring', 'status_change', 'connection', 'demonstration_session', 'export', 'submitter_access', 'reference_list_change', 'station_visibility', 'home_content_change', 'abuse_case_outcome', 'sample_removal')),
  item_type text NOT NULL,
  item_ref uuid NOT NULL,
  related_ref uuid,
  deletion_reason text CHECK (deletion_reason IN ('at_request', 'rule_breach', 'under_16', 'other')),
  demonstration_session_id uuid,
  occurred_at timestamptz NOT NULL,
  created_at timestamptz NOT NULL DEFAULT now(),
  CHECK (deletion_reason IS NULL OR action = 'account_deletion')
);
CREATE INDEX audit_log_occurred_idx ON audit_log_entry (occurred_at);

-- Nobody, administrators included, can change the log (FR-ADM-041, P-18).
CREATE FUNCTION audit_log_is_append_only() RETURNS trigger LANGUAGE plpgsql AS $$
BEGIN RAISE EXCEPTION 'audit log entries cannot be changed or deleted (FR-ADM-041)'; END $$;
CREATE TRIGGER audit_log_append_only BEFORE UPDATE OR DELETE ON audit_log_entry
  FOR EACH ROW EXECUTE FUNCTION audit_log_is_append_only();

ALTER TABLE notification DROP CONSTRAINT notification_event_type_check;
ALTER TABLE notification ADD CONSTRAINT notification_event_type_check CHECK (event_type IN (
  'password_reset', 'password_changed', 'temporary_lock',
  'role_granted', 'role_removed', 'account_suspended', 'account_reinstated'));
