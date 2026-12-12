# Resultado de las pruebas — Páginas Amarillas del Ayuntamiento de Luarca (v1.0.0)

Fecha: 12 de diciembre de 2026 · Máquina: Linux (OpenJDK 25.0.5.1, .NET SDK 10.0.116)

## Resumen

| Prueba | Resultado |
|---|---|
| `scripts/probar.sh` (Java + .NET) | ✅ Todas superadas |
| Autoprueba Java (`--probar`, 30 contactos) | ✅ 9/9 |
| Autoprueba .NET (`--probar`, 30 contactos) | ✅ 9/9 |
| Modo interactivo Java (`buscar gil`, `salir`) | ✅ |
| Modo interactivo .NET (`buscar hacienda`, `salir`) | ✅ |
| Salida `--json` válida (ambas, verificada con Python) | ✅ 30 contactos |
| Fallback sin `datos/datos.json` (datos incrustados) | ✅ Java y .NET |
| Lanzador `java/build-linux.sh` | ✅ |
| Búsqueda sin resultados (`zz-no-existe-999`) | ✅ mensaje correcto, sin fallos |

## Incidencia encontrada y corregida durante las pruebas

La primera compilación .NET (`net8.0`) generaba el ejecutable pero **no
arrancaba** en esta máquina, donde solo está instalado el runtime de
.NET 10:

```
You must install or update .NET to run this application.
Framework: 'Microsoft.NETCore.App', version '8.0.0'
The following frameworks were found: 10.0.16
```

**Corrección:** se añadió `<RollForward>LatestMajor</RollForward>` al
`.csproj`. La aplicación sigue escrita para .NET 8, pero ahora puede
ejecutarse con .NET 8 **o cualquier runtime superior**. Tras el cambio,
`scripts/probar.sh` pasó completo (Java y .NET). Este mismo ajuste
permite usar imágenes actuales de CI (SDK 10) sin problemas.

## Datos verificados en la fuente

- Web municipal: <https://www.valdes.es>
- Contacto (teléfono 985 640 085, buzon@ayto-valdes.net): <https://www.valdes.es/contacto>
- Organigrama y delegaciones (Resolución 3/2026): <https://www.valdes.es/organigrama>
- Corporación municipal 2023-2027: <https://www.valdes.es/pleno-y-corporacion-municipal>

Se comprobó que la página de corporación y la de organigrama muestran
distribuciones de delegaciones distintas (reorganización reciente); el
programa sigue el organigrama y lo indica en las notas de cada ficha.
No se han incluido teléfonos/correos personales no publicados.
