variable "railway_project_id" {
  description = "ID of the existing Railway project containing the services."
  type        = string
}

variable "github_repository" {
  description = "GitHub repository connected to the Railway services."
  type        = string
  default     = "SAIRAJA-2K7/soa-review"
}

variable "github_branch" {
  description = "Branch Railway builds for these services."
  type        = string
  default     = "main"
}

variable "railway_root_directory" {
  description = "Repository path used as the Docker build context."
  type        = string
  default     = "/soa-review/microservices"
}
