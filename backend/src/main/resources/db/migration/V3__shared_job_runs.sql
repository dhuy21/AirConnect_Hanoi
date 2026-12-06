-- Scheduled job runs and the job lock (roadmap R-04; schema §5.7, ADR 0006).
-- scheduled_job_run is filled by the jobs listed in its check, from R-10 on.

CREATE TABLE scheduled_job_run (
  id uuid PRIMARY KEY DEFAULT uuidv7(),
  job text NOT NULL CHECK (job IN ('air_quality_fetch', 'alert_check', 'failure_check', 'help_reminder', 'retention', 'bounce_check')),
  started_at timestamptz NOT NULL,
  ended_at timestamptz,
  outcome text CHECK (outcome IN ('success', 'failure')),
  message text CHECK (char_length(message) <= 500),
  created_at timestamptz NOT NULL DEFAULT now(),
  updated_at timestamptz NOT NULL DEFAULT now()
);
CREATE INDEX job_run_idx ON scheduled_job_run (job, started_at DESC);

-- Lock table of the ShedLock library, in the shape it defines.
CREATE TABLE shedlock (
  name varchar(64) PRIMARY KEY,
  lock_until timestamp NOT NULL,
  locked_at timestamp NOT NULL,
  locked_by varchar(255) NOT NULL
);
