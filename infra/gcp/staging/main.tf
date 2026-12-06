# Staging of AirConnect Hanoi on Google Cloud (roadmap R-02, ADR 0010).

variable "project_id" {
  description = "The staging GCP project, created by the product owner."
  type        = string
}

variable "database_enabled" {
  description = "false deletes the staging database between demonstrations (DEC-199)."
  type        = bool
  default     = true
}

variable "alert_email" {
  description = "Uptime alerts; set in terraform.tfvars, never committed."
  type        = string
  default     = ""
}

module "staging" {
  source            = "../modules/environment"
  project_id        = var.project_id
  environment       = "staging"
  github_repository = "dhuy21/AirConnect_Hanoi"
  deploy_ref        = "refs/heads/rewrite"
  demonstrator_mode = true
  database_enabled  = var.database_enabled
  alert_email       = var.alert_email
}

output "service_url" {
  value = module.staging.service_url
}

output "github_variables" {
  description = "Values to enter as GitHub repository variables (not secrets) for the deployment workflow."
  value = {
    GCP_WORKLOAD_IDENTITY_PROVIDER = module.staging.workload_identity_provider
    GCP_DEPLOYER_SERVICE_ACCOUNT   = module.staging.deployer_service_account
    GCP_IMAGE_REPOSITORY           = module.staging.image_repository
    GCP_PROJECT_ID                 = var.project_id
  }
}
