output "service_url" {
  description = "Address of the environment (*.run.app)."
  value       = google_cloud_run_v2_service.app.uri
}

output "workload_identity_provider" {
  description = "Value of the GitHub variable GCP_WORKLOAD_IDENTITY_PROVIDER."
  value       = google_iam_workload_identity_pool_provider.github.name
}

output "deployer_service_account" {
  description = "Value of the GitHub variable GCP_DEPLOYER_SERVICE_ACCOUNT."
  value       = google_service_account.deployer.email
}

output "image_repository" {
  description = "Value of the GitHub variable GCP_IMAGE_REPOSITORY."
  value       = "${var.region}-docker.pkg.dev/${var.project_id}/${google_artifact_registry_repository.images.repository_id}/app"
}

output "database_connection_name" {
  value = var.database_enabled ? google_sql_database_instance.db[0].connection_name : null
}
