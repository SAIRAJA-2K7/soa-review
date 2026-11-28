terraform {
  required_version = ">= 1.5.0"

  required_providers {
    railway = {
      source  = "terraform-community-providers/railway"
      version = "0.6.3"
    }
  }
}

provider "railway" {}

locals {
  services = {
    gateway = {
      name            = "gateway"
      dockerfile_path = "gateway/Dockerfile"
      healthcheck     = "/actuator/health"
    }
    auth = {
      name            = "auth-service"
      dockerfile_path = "auth-service/Dockerfile"
      healthcheck     = "/api/auth/health"
    }
    job = {
      name            = "job-service"
      dockerfile_path = "job-service/Dockerfile"
      healthcheck     = "/actuator/health"
    }
    application = {
      name            = "application-service"
      dockerfile_path = "application-service/Dockerfile"
      healthcheck     = "/actuator/health"
    }
  }
}

resource "railway_service" "service" {
  for_each = local.services

  name                       = each.value.name
  project_id                 = var.railway_project_id
  source_repo                = var.github_repository
  source_repo_branch         = var.github_branch
  root_directory             = var.railway_root_directory
  dockerfile_path            = each.value.dockerfile_path
  healthcheck_path           = each.value.healthcheck
  healthcheck_timeout        = 120
  restart_policy_type        = "ON_FAILURE"
  restart_policy_max_retries = 5

  lifecycle {
    prevent_destroy = true
  }
}
