---
status: accepted (DEC-192)
date: 2026-11-28
decision-makers: Product owner
---

# ADR 0005 — Storage of uploaded files

## Context and Problem Statement

Users upload images (feedback-report photos, success-story images, handbook
images) and PDF documents (attachments of group updates). Uploads are JPEG,
PNG and WebP images up to 5 MB and PDFs up to 10 MB; images are re-encoded;
files are stored outside the application container and stay private until
approved (NFR-023). Metadata such as GPS location is stripped (NFR-008).
Database and files are backed up, with at most 24 hours of data loss and one
restore tested (NFR-033). Rejected or withdrawn items lose their files after
30 days (NFR-012).

Where are the file contents stored?

## Decision Drivers

- Outside the application container (NFR-023): a redeployment must not lose
  files.
- Private until approved: a file is only served after a permission check
  (NFR-023, FR-SUB-015).
- Backed up and restorable together with the database, so a restore does not
  leave records pointing to missing files (NFR-033).
- Deleted on time with their records (NFR-012, `DEC-161` "End and delete").
- Few providers: each processor must be named in the privacy notice (NFR-005).
- Volume in the demonstrator: test accounts and sample items only, so well
  under 1 GB.

## Considered Options

1. **PostgreSQL**: file contents in a dedicated table, next to their records.
2. **S3-compatible object storage** (a private bucket at the host or another
   provider).
3. **Persistent volume** attached to the application.

## Decision Outcome

Chosen option: **1. PostgreSQL**, for the demonstrator, because one database
backup then covers records and files together, one restore test proves both,
deletion happens in the same transaction as the record, and no extra provider
is needed. The choice is revisited at the pilot gate or when stored files
exceed 2 GB, whichever comes first.

- File contents are kept in a table of their own (`stored_file`: id, media
  type, size, checksum, contents), referenced by the records that use them.
  The large column is never loaded by ordinary list queries.
- All reading and writing goes through one `FileStore` component in the
  backend, so moving contents to object storage later changes one component
  and adds a copy job, not the modules that use files.
- Files are served only by a backend endpoint that checks permissions (the
  item is published, or the viewer is the author, the school's representative
  or staff). Responses carry the stored media type, `X-Content-Type-Options:
  nosniff`, and PDFs are sent as downloads.
- Images are decoded and re-encoded by the backend before storage, which also
  drops all metadata (NFR-008, NFR-023). The output format is decided with the
  skeleton, after checking which image libraries handle WebP on the JVM.
- File type is checked from the file contents, not the name; size limits are
  checked before the upload is read in full.

### Consequences

- Good, because backups, restores and deletions of records and files can never
  get out of step.
- Good, because there is no extra provider, bucket policy or access key to
  manage.
- Bad, because the database grows with the files, and managed database storage
  costs more per GB than object storage. Acceptable at the demonstrator's
  volume; the 2 GB trigger above limits it.
- Bad, because every file download passes through the backend. Acceptable:
  files are only shown on item pages, at low traffic.

### Confirmation

- Tests show that an unapproved file returns 403 or 404 to a visitor and that
  an uploaded image no longer carries EXIF data.
- The restore test of NFR-033 restores one item with its image.

## Pros and Cons of the Options

### 1. PostgreSQL

- Good, because records and files share transactions, backups and restores.
- Good, because it needs no other service.
- Bad, because it does not scale cheaply to many gigabytes.

### 2. S3-compatible object storage

- Good, because storage is cheap and scales without limit, and files can be
  served with short-lived signed links.
- Bad, because the files need their own backup (versioning or a copy job) and
  their own restore test, and a restore can leave records and files out of
  step.
- Bad, because it adds keys, bucket policies and, if outside the host, one
  more processor in the privacy notice.

### 3. Persistent volume

- Good, because files are ordinary files on disk.
- Bad, because a volume is tied to one instance and to the host's own volume
  backup, if any, which is separate from the database backup.
- Bad, because some managed hosts do not offer volumes, or not on small plans.

## More Information

- At the host chosen in [ADR 0007](0007-hosting.md) (Railway), database volume
  storage costs 0.15 USD per GB a month and the volume backups (daily kept 6
  days, weekly kept 27 days) cover the files; S3-compatible buckets exist in
  Singapore if files move out of PostgreSQL later.
- Related: [ADR 0004](0004-database.md).
