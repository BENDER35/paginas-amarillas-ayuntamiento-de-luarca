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

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Búsqueda por correo y LinkedIn (v1.1.0, 2026-12-13)

Todas las bases de datos de esta serie aceptan búsqueda por correo electrónico y por cuenta de LinkedIn. Herramienta común sin dependencias:

```bash
python3 buscar_contactos.py --email texto
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` indica el estado de cada correo (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contiene la página corporativa verificada cuando existe. Detalle por repositorio: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.

---

## Versión para Linux de bajos recursos / equipos antiguos (release aparte)

Se publica una release separada **`v2026.12.20-lowres`** pensada para equipos con pocos recursos o hardware antiguo.

### Qué incluye (cuando aplica)
- `*-lowres-linux-x86_64.zip` / `.tar.gz`: paquete portable para Linux (incluye scripts `.py`/`.sh`, `.jar` Java si existe, y datos). Funciona en PCs antiguos con Linux 32/64-bit y pocos recursos.
- `*_lowres_amd64.deb`: paquete Debian/Ubuntu (amd64) que instala el contenido en `/opt/<app>/` y un lanzador en `/usr/local/bin/`.
- Para repos con Java: se incluye JAR ejecutable (`java -jar ...`) compatible con JRE 8+ (apto para equipos antiguos).
- Para repos con Python: script ejecutable con Python 3 (sin dependencias pesadas).
- Para repos con .NET: se incluye código fuente y se recomienda la build framework-dependent para bajo consumo; binarios self-contained solo en arquitecturas soportadas.

### Recomendaciones para equipos antiguos / bajos recursos
- Linux: usar el `.deb` o el `.tar.gz` portable. Preferir el JAR/script (mínimo consumo de RAM).
- Windows antiguo: usar el `.jar` con JRE 8+ o el `.exe` si se incluye.
- Evitar ejecutar varias búsquedas en paralelo; usar `--help` para opciones de límite.
- No requiere GPU ni servicios en segundo plano.
