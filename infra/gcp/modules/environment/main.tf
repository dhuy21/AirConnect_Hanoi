# One environment of AirConnect Hanoi on Google Cloud (ADR 0010, DEC-199).

locals {
  name = "airconnect-${var.environment}"
  # Audience of the scheduler's OIDC tokens, checked by the backend (JobsSecurityConfig).
  jobs_audience = "https://airconnect-hanoi/jobs/${var.environment}"
  db_name       = "airconnect"
  db_user       = "airconnect"
  services = [
    "run.googleapis.com",
    "sqladmin.googleapis.com",
    "cloudscheduler.googleapis.com",
    "secretmanager.googleapis.com",
    "artifactregistry.googleapis.com",
    "iam.googleapis.com",
    "iamcredentials.googleapis.com",
    "sts.googleapis.com",
    "monitoring.googleapis.com",
  ]
}

resource "google_project_service" "this" {
  for_each           = toset(local.services)
  project            = var.project_id
  service            = each.value
  disable_on_destroy = false
}

# ---------- Images ----------

resource "google_artifact_registry_repository" "images" {
  project       = var.project_id
  location      = var.region
  repository_id = "images"
  format        = "DOCKER"
  depends_on    = [google_project_service.this]

  cleanup_policies {
    id     = "keep-recent"
    action = "KEEP"
    most_recent_versions {
      keep_count = 5
    }
  }
}

# ---------- Service accounts ----------

resource "google_service_account" "runtime" {
  project      = var.project_id
  account_id   = "app-runtime"
  display_name = "Cloud Run runtime of AirConnect Hanoi"
}

resource "google_service_account" "scheduler" {
  project      = var.project_id
  account_id   = "job-scheduler"
  display_name = "Cloud Scheduler caller of the job endpoints (ADR 0006, ADR 0010)"
}

resource "google_service_account" "deployer" {
  project      = var.project_id
  account_id   = "github-deployer"
  display_name = "GitHub Actions deployment through Workload Identity Federation"
}

resource "google_project_iam_member" "runtime_sql" {
  project = var.project_id
  role    = "roles/cloudsql.client"
  member  = "serviceAccount:${google_service_account.runtime.email}"
}

resource "google_project_iam_member" "deployer_run" {
  project = var.project_id
  role    = "roles/run.developer"
  member  = "serviceAccount:${google_service_account.deployer.email}"
}

resource "google_artifact_registry_repository_iam_member" "deployer_push" {
  project    = var.project_id
  location   = var.region
  repository = google_artifact_registry_repository.images.repository_id
  role       = "roles/artifactregistry.writer"
  member     = "serviceAccount:${google_service_account.deployer.email}"
}

resource "google_service_account_iam_member" "deployer_acts_as_runtime" {
  service_account_id = google_service_account.runtime.name
  role               = "roles/iam.serviceAccountUser"
  member             = "serviceAccount:${google_service_account.deployer.email}"
}

# ---------- Deployment from GitHub without a stored key ----------

resource "google_iam_workload_identity_pool" "github" {
  project                   = var.project_id
  workload_identity_pool_id = "github"
  depends_on                = [google_project_service.this]
}

resource "google_iam_workload_identity_pool_provider" "github" {
  project                            = var.project_id
  workload_identity_pool_id          = google_iam_workload_identity_pool.github.workload_identity_pool_id
  workload_identity_pool_provider_id = "github-actions"
  attribute_mapping = {
    "google.subject"       = "assertion.sub"
    "attribute.repository" = "assertion.repository"
    "attribute.ref"        = "assertion.ref"
  }
  attribute_condition = "assertion.repository == '${var.github_repository}' && assertion.ref == '${var.deploy_ref}'"
  oidc {
    issuer_uri = "https://token.actions.githubusercontent.com"
  }
}

resource "google_service_account_iam_member" "github_deploys" {
  service_account_id = google_service_account.deployer.name
  role               = "roles/iam.workloadIdentityUser"
  member             = "principalSet://iam.googleapis.com/${google_iam_workload_identity_pool.github.name}/attribute.repository/${var.github_repository}"
}

# ---------- Secrets ----------

resource "random_password" "database" {
  length  = 32
  special = false
}

resource "google_secret_manager_secret" "this" {
  for_each   = toset(["database-password"]) # more secrets are added by the packages that need them
  project    = var.project_id
  secret_id  = each.value
  depends_on = [google_project_service.this]
  replication {
    user_managed {
      replicas {
        location = var.region
      }
    }
  }
}

resource "google_secret_manager_secret_version" "database_password" {
  secret      = google_secret_manager_secret.this["database-password"].id
  secret_data = random_password.database.result
}

resource "google_secret_manager_secret_iam_member" "runtime_reads" {
  for_each  = google_secret_manager_secret.this
  project   = var.project_id
  secret_id = each.value.secret_id
  role      = "roles/secretmanager.secretAccessor"
  member    = "serviceAccount:${google_service_account.runtime.email}"
}

# ---------- PostgreSQL 18 (ADR 0004, ADR 0010) ----------

resource "google_sql_database_instance" "db" {
  count            = var.database_enabled ? 1 : 0
  project          = var.project_id
  name             = "${local.name}-db"
  region           = var.region
  database_version = "POSTGRES_18"
  # Staging is deleted between demonstrations (DEC-199); production keeps protection.
  deletion_protection = var.environment == "production"
  depends_on          = [google_project_service.this]

  settings {
    edition           = "ENTERPRISE" # the default for PostgreSQL 18 is ENTERPRISE_PLUS
    tier              = "db-f1-micro"
    disk_type         = "PD_SSD"
    disk_size         = 10
    availability_type = "ZONAL"

    backup_configuration {
      enabled                        = true
      point_in_time_recovery_enabled = true # off by default when created by Terraform
      transaction_log_retention_days = 7
      location                       = var.region # keep backups in Singapore
      start_time                     = "19:00"    # 02:00 in Hanoi
      backup_retention_settings {
        retained_backups = 7
        retention_unit   = "COUNT"
      }
    }

    ip_configuration {
      ipv4_enabled = true # reached only through the Cloud SQL connector and IAM; no authorised networks
      ssl_mode     = "ENCRYPTED_ONLY"
    }

    maintenance_window {
      day  = 7  # Sunday
      hour = 19 # 02:00 in Hanoi, outside 06:00-18:00 (NFR-034)
    }
  }
}

resource "google_sql_database" "app" {
  count    = var.database_enabled ? 1 : 0
  project  = var.project_id
  instance = google_sql_database_instance.db[0].name
  name     = local.db_name
}

resource "google_sql_user" "app" {
  count    = var.database_enabled ? 1 : 0
  project  = var.project_id
  instance = google_sql_database_instance.db[0].name
  name     = local.db_user
  password = random_password.database.result
}

# ---------- Application ----------

resource "google_cloud_run_v2_service" "app" {
  project             = var.project_id
  name                = "app"
  location            = var.region
  ingress             = "INGRESS_TRAFFIC_ALL"
  deletion_protection = var.environment == "production"
  depends_on          = [google_project_service.this]

  template {
    service_account = google_service_account.runtime.email
    scaling {
      min_instance_count = 0
      max_instance_count = 2
    }
    containers {
      # Placeholder until the first deployment from GitHub Actions replaces it.
      image = "us-docker.pkg.dev/cloudrun/container/hello"
      resources {
        limits            = { cpu = "1", memory = "1Gi" }
        cpu_idle          = true # request-based billing: scales to zero (ADR 0010)
        startup_cpu_boost = true
      }
      env {
        name  = "AIRCONNECT_DEMONSTRATOR_MODE"
        value = tostring(var.demonstrator_mode)
      }
      env {
        name  = "DATABASE_URL"
        value = var.database_enabled ? "jdbc:postgresql:///${local.db_name}?cloudSqlInstance=${google_sql_database_instance.db[0].connection_name}&socketFactory=com.google.cloud.sql.postgres.SocketFactory" : ""
      }
      env {
        name  = "DATABASE_USERNAME"
        value = local.db_user
      }
      env {
        name = "DATABASE_PASSWORD"
        value_source {
          secret_key_ref {
            secret  = google_secret_manager_secret.this["database-password"].secret_id
            version = "latest"
          }
        }
      }
      env {
        name  = "AIRCONNECT_JOBS_INVOKER"
        value = google_service_account.scheduler.email
      }
      env {
        name  = "AIRCONNECT_JOBS_AUDIENCE"
        value = local.jobs_audience
      }
      startup_probe {
        http_get {
          path = "/actuator/health"
        }
        initial_delay_seconds = 5
        period_seconds        = 5
        failure_threshold     = 24
      }
    }
  }

  lifecycle {
    # The image is changed by each deployment from GitHub Actions, not by Terraform.
    ignore_changes = [template[0].containers[0].image, client, client_version]
  }
}

resource "google_cloud_run_v2_service_iam_member" "public" {
  project  = var.project_id
  location = var.region
  name     = google_cloud_run_v2_service.app.name
  role     = "roles/run.invoker"
  member   = "allUsers" # a public website
}

# ---------- Scheduled work (ADR 0006 as amended by ADR 0010) ----------

resource "google_cloud_scheduler_job" "jobs" {
  for_each = {
    "every-5-minutes" = "*/5 * * * *"
    "hourly"          = "5 * * * *"
    "daily"           = "0 2 * * *"
  }
  project    = var.project_id
  region     = var.region
  name       = "jobs-${each.key}"
  schedule   = each.value
  time_zone  = "Asia/Ho_Chi_Minh"
  paused     = !var.database_enabled
  depends_on = [google_project_service.this]

  http_target {
    http_method = "POST"
    uri         = "${google_cloud_run_v2_service.app.uri}/internal/jobs/${each.key}"
    oidc_token {
      service_account_email = google_service_account.scheduler.email
      audience              = local.jobs_audience
    }
  }
}

# ---------- Monitoring (NFR-035) ----------

resource "google_monitoring_uptime_check_config" "health" {
  count        = var.database_enabled ? 1 : 0 # the application cannot start without its database
  project      = var.project_id
  display_name = "${local.name} health"
  timeout      = "10s"
  period       = "300s"
  depends_on   = [google_project_service.this]

  http_check {
    path         = "/actuator/health"
    use_ssl      = true
    validate_ssl = true
  }

  monitored_resource {
    type = "uptime_url"
    labels = {
      project_id = var.project_id
      host       = trimprefix(google_cloud_run_v2_service.app.uri, "https://")
    }
  }
}

resource "google_monitoring_notification_channel" "email" {
  count        = var.alert_email == "" ? 0 : 1
  project      = var.project_id
  display_name = "AirConnect team"
  type         = "email"
  labels = {
    email_address = var.alert_email
  }
}

resource "google_monitoring_alert_policy" "uptime" {
  count        = var.alert_email != "" && var.database_enabled ? 1 : 0
  project      = var.project_id
  display_name = "${local.name} is down"
  combiner     = "OR"
  conditions {
    display_name = "Health check failing"
    condition_threshold {
      filter          = "metric.type=\"monitoring.googleapis.com/uptime_check/check_passed\" AND resource.type=\"uptime_url\" AND metric.label.check_id=\"${google_monitoring_uptime_check_config.health[0].uptime_check_id}\""
      comparison      = "COMPARISON_GT"
      threshold_value = 1
      duration        = "600s"
      aggregations {
        alignment_period     = "300s"
        per_series_aligner   = "ALIGN_NEXT_OLDER"
        cross_series_reducer = "REDUCE_COUNT_FALSE"
        group_by_fields      = ["resource.label.project_id"]
      }
    }
  }
  notification_channels = [google_monitoring_notification_channel.email[0].id]
}
