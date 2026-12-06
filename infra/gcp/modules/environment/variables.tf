variable "project_id" {
  description = "GCP project of this environment (created by the product owner, ADR 0010)."
  type        = string
}

variable "environment" {
  description = "staging or production."
  type        = string
}

variable "region" {
  description = "Singapore (NFR-032)."
  type        = string
  default     = "asia-southeast1"
}

variable "github_repository" {
  description = "owner/name of the repository allowed to deploy (Workload Identity Federation)."
  type        = string
}

variable "deploy_ref" {
  description = "Git ref allowed to deploy, e.g. refs/heads/rewrite."
  type        = string
}

variable "demonstrator_mode" {
  description = "FR-ACC-038; on during the demonstrator."
  type        = bool
  default     = true
}

variable "database_enabled" {
  description = "false deletes the database between demonstrations (staging only, DEC-199)."
  type        = bool
  default     = true
}

variable "alert_email" {
  description = "Address that receives uptime alerts; kept in terraform.tfvars, never committed."
  type        = string
  default     = ""
}
