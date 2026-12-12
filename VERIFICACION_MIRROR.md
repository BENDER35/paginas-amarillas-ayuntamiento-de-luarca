# Verificación del espejo bidireccional GitHub <-> GitLab

Este archivo se creó con un **commit realizado directamente en GitLab**
(vía API, proyecto BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca).

- Si este archivo **aparece también en GitHub**, el espejo
  GitLab -> GitHub funciona (job `mirror-a-github` de `.gitlab-ci.yml`
  y, como refuerzo ante la cuota de minutos de GitLab CI, el job
  programado `.github/workflows/espejo-gitlab-a-github-programado.yml`).
- El sentido contrario (GitHub -> GitLab) se verificó con los workflows
  `Mirror GitHub -> GitLab` de GitHub Actions (ver historial de runs).

Proyecto: Páginas Amarillas del Ayuntamiento de Luarca.
