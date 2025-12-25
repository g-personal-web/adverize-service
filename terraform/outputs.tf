output "release_name" {
  value       = helm_release.advertize.name
  description = "The Helm release name created by Terraform"
}

output "chart_status" {
  value       = helm_release.advertize.status
  description = "Status of the Helm release"
}
