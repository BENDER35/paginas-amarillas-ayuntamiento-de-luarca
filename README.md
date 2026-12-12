# 📒 Páginas Amarillas del Ayuntamiento de Luarca

> 🇪🇸 **Español** · 🇬🇧 [English](README.en.md) · 🇪🇺 [Euskara](README.eu.md) · 🌍 [Bable / Asturianu](README.ast.md)

Programa para **buscar los datos de contacto y las personas de
referencia del Ayuntamiento de Valdés (Luarca, Asturias)**, sin conexión
a internet. Incluye el teléfono general, el correo del ayuntamiento, la
sede electrónica, los concejales y concejalas de la corporación
(2023-2027) y los servicios municipales con su responsable político.

![Licencia MIT](https://img.shields.io/badge/licencia-MIT-green)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![.NET](https://img.shields.io/badge/.NET-8%2B-blueviolet)

## ✨ Qué incluye

- **Versión Linux en Java** (`java/`) — un solo archivo, sin dependencias.
- **Versión Windows en .NET 8** (`dotnet/`) — código .NET multiplataforma.
- **Datos públicos reales** (`datos/datos.json`, 30 contactos), consultados
  en [www.valdes.es](https://www.valdes.es/contacto) el 12-12-2026:
  teléfono **985 640 085**, correo **buzon@ayto-valdes.net**,
  Plaza Alfonso X el Sabio, 33700 Luarca.
- Búsqueda que **ignora mayúsculas y acentos** (`oscar` encuentra a Óscar)
  y filtros por área, cargo y grupo municipal.
- Salida en texto o en **JSON** (`--json`), modo interactivo y autoprueba (`--probar`).
- Guía didáctica en 🇪🇸 español, 🇬🇧 inglés, 🇪🇺 euskera y 🌍 bable/asturianu
  (carpeta `docs/`).

> ℹ️ **Nota de honestidad de datos:** no se inventan teléfonos ni correos
> personales no publicados. Cuando un servicio o una persona no tiene
> teléfono/correo público propio, la ficha indica el teléfono y el correo
> generales del ayuntamiento y recomienda pedir derivación. Las
> delegaciones siguen el organigrama municipal (Resolución de Alcaldía
> 3/2026); si la web municipal se actualiza, basta editar `datos.json`.

## 🚀 Uso rápido

### 🐧 Linux (Java)

Requisitos: JDK 17 o superior.

```bash
cd java
bash build-linux.sh
./paginas-amarillas-luarca --listar
./paginas-amarillas-luarca --buscar alcalde
./paginas-amarillas-luarca --area hacienda
./paginas-amarillas-luarca --grupo popular
./paginas-amarillas-luarca --probar        # autoprueba
./paginas-amarillas-luarca                 # modo interactivo
```

Manual, sin el script:

```bash
javac -encoding UTF-8 -d build PaginasAmarillasLuarca.java DatosEmergencia.java
java -cp build PaginasAmarillasLuarca --buscar gil
```

### 🪟 Windows (.NET 8)

Requisitos: [.NET SDK 8+](https://dotnet.microsoft.com/download/dotnet/8.0)
para compilar (para ejecutar basta el runtime de .NET 8 o superior).

Doble clic en `dotnet\build-windows.bat`, o en una terminal:

```bat
dotnet publish dotnet\PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --area hacienda
publish\PaginasAmarillasAytoLuarca.exe --probar
```

Ambas versiones aceptan también: `--cargo`, `--id <identificador>`,
`--help`, búsqueda libre (`programa hacienda`) y `--json`
(`--buscar gil --json` devuelve JSON válido).

En modo interactivo se escribe: `buscar <texto>`, `listar`, `area <texto>`,
`grupo <texto>`, `cargo <texto>`, `ayuda`, `salir`.

## 📝 Editar los datos

Todo está en [`datos/datos.json`](datos/datos.json): cada contacto es un
objeto con `id`, `nombre`, `tipo`, `cargo`, `area`, `grupo`, `telefono`,
`email`, `direccion`, `web`, `horario`, `notas` y `palabrasClave`
(palabras extra para encontrarlo al buscar). Si editas el archivo, los
programas lo usan directamente; para actualizar además la copia
incrustada de emergencia:

```bash
python3 tools/generar_datos_emergencia.py
```

También puedes indicar otra ruta de datos con la variable de entorno
`PAGINAS_LUARCA_JSON`. Sin archivo de datos, ambos programas funcionan
con la copia incrustada (30 contactos).

## ✅ Pruebas

```bash
bash scripts/probar.sh
```

Compila y prueba ambas versiones: búsqueda del alcalde, búsqueda sin
acentos («oscar», «gil»), servicio de Hacienda, grupo Popular, filtros
por área/grupo, búsqueda sin resultados y teléfono general
985 640 085. Resultado al entregarse la v1.0.0: **todas superadas en
Java y en .NET** (ver `RESULTADO_PRUEBAS.md`).

## 🔀 Repositorio y espejo (GitHub ⇄ GitLab)

- GitHub: https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-luarca
- GitLab (espejo): https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca

El espejo es **automático y bidireccional**:

1. Cada push a GitHub se refleja en GitLab (`git push --mirror`) mediante
   el workflow `.github/workflows/mirror-a-gitlab.yml`.
2. Cada push a GitLab (`main` o etiquetas) se refleja en GitHub mediante
   el job `mirror-a-github` de `.gitlab-ci.yml`.
3. Como refuerzo, un job programado de GitHub Actions
   (`.github/workflows/espejo-gitlab-a-github-programado.yml`, cada 15 min)
   refleja en GitHub cualquier avance que solo exista en GitLab
   (útil si la cuota de minutos de GitLab CI está agotada; solo empuja
   avances *fast-forward*: si una rama diverge, no toca nada).
4. Rescate manual en local: `bash scripts/mirror_sync.sh`.

Empujar referencias no crea commits nuevos, así que ambos espejos
terminan sin bucles: el segundo en llegar encuentra los mismos SHA.

## 📦 Descargas (release en ZIP)

Cada versión publicada incluye **`paginas-amarillas-ayuntamiento-de-luarca-vX.Y.Z.zip`**
(fuentes Java + .NET, datos, docs y scripts) en las *Releases* de GitHub
y de GitLab. Descomprime y sigue el «Uso rápido» de arriba.

## 📚 Documentación

- 🇪🇸 [Guía didáctica (español)](docs/GUIA_DIDACTICA_ES.md)
- 🇬🇧 [Didactic guide (English)](docs/GUIA_DIDACTICA_EN.md)
- 🇪🇺 [Gida didaktikoa (euskara)](docs/GUIA_DIDACTICA_EU.md)
- 🌍 [Guía didáctica n'asturianu/bable](docs/GUIA_DIDACTICA_AST.md)
- 🪟 [Windows (.NET)](dotnet/README-WINDOWS.md)

## ⚖️ Licencia y fuentes

MIT — ver [`LICENSE`](LICENSE). Datos públicos consultados en
[valdes.es](https://www.valdes.es): [contacto](https://www.valdes.es/contacto),
[organigrama](https://www.valdes.es/organigrama) y
[pleno y corporación municipal](https://www.valdes.es/pleno-y-corporacion-municipal)
(12-12-2026). Este es un proyecto didáctico independiente; ante cualquier
duda sobre un dato concreto, prevalece la información de la web municipal.

<!-- PLATAFORMAS:INICIO -->
## Plataformas: Windows · Android (APK) · Termux y espejo GitHub <-> GitLab

| Plataforma | Versión en este repo | Uso |
|---|---|---|
| Linux | Programa principal del repo (`java/DatosEmergencia.java`) | Ejecuta el programa como indica el README principal |
| Windows | `windows/paginas-amarillas-ayuntamiento-de-luarca.cmd` / `windows/paginas-amarillas-ayuntamiento-de-luarca.ps1`, o el proyecto .NET: `dotnet/PaginasAmarillasAytoLuarca/PaginasAmarillasAytoLuarca.csproj` | `powershell -ExecutionPolicy Bypass -File windows\paginas-amarillas-ayuntamiento-de-luarca.ps1 --list` · `windows\paginas-amarillas-ayuntamiento-de-luarca.cmd` |
| Android (APK) | `android/paginas-amarillas-ayuntamiento-de-luarca.apk` (WebView + puente a Termux) | Instala el APK y pulsa «Ejecutar en Termux» (requiere Termux de F-Droid) |
| Termux | `termux/paginas-amarillas-ayuntamiento-de-luarca.sh` | `bash termux/paginas-amarillas-ayuntamiento-de-luarca.sh --install` · `bash termux/paginas-amarillas-ayuntamiento-de-luarca.sh --list` · `bash termux/paginas-amarillas-ayuntamiento-de-luarca.sh --run 1` |

- **Espejo bidireccional automático:** GitHub: https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-luarca · GitLab: https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca
- GitLab → GitHub: *push mirror* nativo de GitLab (Settings → Repository → Mirroring) + respaldo `mirror-pull-gitlab.yml`.
- GitHub → GitLab: workflow `mirror-to-gitlab.yml` + `scripts/mirror.sh --to gitlab` (sin `--force`; si diverge, avisa).
- Verificar sin escribir: `bash scripts/mirror.sh --to gitlab --verify` y `bash scripts/mirror.sh --to github --verify`.
- Detalle completo y comandos de compilación: [`PLATAFORMAS.md`](PLATAFORMAS.md).
<!-- PLATAFORMAS:FIN -->
