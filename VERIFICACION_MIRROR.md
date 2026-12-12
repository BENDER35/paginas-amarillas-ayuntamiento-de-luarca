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

## Resultado de la verificación (12-12-2026)

- **GitHub → GitLab: ✅ FUNCIONA.** El workflow
  `Mirror GitHub -> GitLab` empujó `5644fd2..5b8a577` y después
  `5b8a577..360d22f` a GitLab (runs de GitHub Actions en verde).
- **GitLab → GitHub: ✅ FUNCIONA.** Este mismo archivo (commit
  `9db9f61`, creado directamente en GitLab) se reflejó en GitHub
  (`360d22f..9db9f61`) con el job
  `Espejo GitLab -> GitHub (programado)`, lanzado manualmente para la
  prueba; en régimen normal corre cada 15 minutos.
- **CI de pruebas: ✅** el workflow `Probar (Java + .NET)` de GitHub
  Actions pasó en verde en los commits verificados.
- **Nota sobre GitLab CI:** los pipelines de GitLab muestran
  `ci_quota_exceeded` (cuota de minutos de CI de la cuenta de GitLab
  agotada en este momento). Es una limitación de cuota, no un fallo del
  código: el job `mirror-a-github` de `.gitlab-ci.yml` está definido y
  funcionará cuando haya minutos. Mientras tanto, el espejo
  GitLab → GitHub queda cubierto por el job programado de GitHub Actions
  (y, en local, por `scripts/mirror_sync.sh`).
- Empujar referencias no crea commits nuevos, así que ambos sentidos
  terminan sin bucles: el segundo en llegar encuentra los mismos SHA.
