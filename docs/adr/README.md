# Architecture decision records — AirConnect Hanoi

Architecture decision records (ADRs) for the rewrite in Angular and Spring Boot
(`DEC-170`). They follow the [MADR](https://adr.github.io/madr/) template, in
English, and cite the rows of the
[requirements register](../product/requirements-register.md) and the
[decision log](../product/decision-log.md). A record is *Proposed* until the
product owner approves it; it then becomes *Accepted* and the approval is
recorded as a decision (`DEC-nnn`).

| ADR | Title | Batch | Status |
|---|---|---|---|
| [0001](0001-shared-types-from-openapi.md) | Shared types generated from OpenAPI contract (discarded code) | — | Superseded by 0002 |
| [0002](0002-application-architecture-and-repository-layout.md) | Application architecture and repository layout | A | Accepted (`DEC-191`) |
| [0003](0003-frontend-rendering-and-delivery.md) | Frontend rendering and delivery | A | Accepted (`DEC-191`) |
| [0004](0004-database.md) | Database | A | Accepted (`DEC-191`) |
| [0005](0005-file-storage.md) | Storage of uploaded files | A | Accepted (`DEC-192`) |
| [0006](0006-scheduled-jobs.md) | Scheduled jobs | A | Accepted (`DEC-191`); amended by 0010 |
| [0007](0007-hosting.md) | Hosting provider, region, environments and backups (Railway) | B | Superseded by 0010 |
| [0008](0008-email.md) | Email provider and sending | B | Accepted (`DEC-192`); amended by 0010 |
| [0009](0009-sessions-and-cookies.md) | Sessions and cookies | C | Accepted (`DEC-193`) |
| [0010](0010-hosting-google-cloud.md) | Hosting on Google Cloud Platform | — | Accepted (`DEC-199`) |
