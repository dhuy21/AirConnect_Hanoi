terraform {
  required_version = ">= 1.6"

  required_providers {
    google = {
      source  = "hashicorp/google"
      version = "~> 8.12"
    }
    random = {
      source  = "hashicorp/random"
      version = "~> 3.7"
    }
  }
  # State on the product owner's machine (DEC-199): it holds the database password.
}

# Credentials: the product owner's own login (gcloud auth application-default login).
provider "google" {
  project = var.project_id
  region  = "asia-southeast1"
}
