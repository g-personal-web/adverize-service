resource "helm_release" "advertize" {
  name       = var.release_name
  chart      = "../advertize-chart"
  namespace  = var.namespace
  create_namespace = false

  values = [file("${path.module}/values.override.yaml")]

  set {
    name  = "image.repository"
    value = var.image_repository
  }

  set {
    name  = "image.tag"
    value = var.image_tag
  }

  # Wait for resources to be ready
  timeout = 600
}
