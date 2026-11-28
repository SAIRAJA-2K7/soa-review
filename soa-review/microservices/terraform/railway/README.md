# Railway infrastructure

This Terraform configuration describes the four Spring services and their Docker build and health-check settings. It is intentionally import-first: do not run `terraform apply` before importing the four existing Railway services and reviewing the plan. `prevent_destroy` guards against accidental service deletion.

The Railway Terraform provider does not manage the existing PostgreSQL plugin here. Database credentials, JWT and job-sync secrets, Brevo API credentials, private service URLs, `EUREKA_ENABLED=false`, and CORS origins remain configured in Railway's environment-variable UI. Do not put secret values in Terraform files or state.

## Prerequisites

- Terraform 1.5 or later.
- A Railway account/workspace API token, supplied through the `RAILWAY_TOKEN` environment variable (never commit it).
- Railway project and service IDs.
- The Railway project must already be connected to the GitHub repository for Git-based builds. The Vercel GitHub OAuth error is not fixed by this Terraform configuration.

## Import existing services

Copy `terraform.tfvars.example` to `terraform.tfvars` and set the existing Railway project ID. From this directory, initialize Terraform and import each service before planning:

```powershell
Copy-Item terraform.tfvars.example terraform.tfvars
notepad terraform.tfvars
terraform init
terraform import 'railway_service.service["gateway"]' <gateway-service-id>
terraform import 'railway_service.service["auth"]' <auth-service-id>
terraform import 'railway_service.service["job"]' <job-service-id>
terraform import 'railway_service.service["application"]' <application-service-id>
terraform plan
```

Replace each service ID with the ID from Railway. Inspect every proposed change. If the plan proposes switching a service's source, replacing it, or changing production settings unexpectedly, stop and reconcile the configuration; do not apply. This configuration has not been applied to the live project.

Terraform's local state can contain infrastructure metadata. Keep it private and encrypted at rest; do not commit it. The generated `terraform.tfvars` and state files are ignored by Git.
