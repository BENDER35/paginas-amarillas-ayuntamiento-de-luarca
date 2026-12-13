# 📒 Páxines Amarilles del Conceyu de Lluarca

> 🇪🇸 [Español](README.md) · 🇬🇧 [English](README.en.md) · 🇪🇺 [Euskara](README.eu.md) · 🌍 **Bable / Asturianu**

Programa pa **buscar los datos de contautu y les persones de referencia
del Conceyu de Valdés (Lluarca, Asturies)**, ensin conexón a internet.
Inclúi'l teléfonu xeneral, el correu del conceyu, la sede electrónica,
les conceyales y conceyala de la corporación (2023-2027) y los servicios
municipales cola so persona responsable política.

![Llicencia MIT](https://img.shields.io/badge/llicencia-MIT-green)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![.NET](https://img.shields.io/badge/.NET-8%2B-blueviolet)

## ✨ Qué inclúi

- **Versión pa Linux en Java** (`java/`) — un solu ficheru, ensin dependencies.
- **Versión pa Windows en .NET 8** (`dotnet/`) — códigu .NET multiplataforma.
- **Datos públicos reales** (`datos/datos.json`, 30 contactos), consultaos
  en [www.valdes.es](https://www.valdes.es/contacto) el 12-12-2026:
  teléfonu **985 640 085**, correu **buzon@ayto-valdes.net**,
  Plaza Alfonso X el Sabio, 33700 Lluarca.
- Busca que **ignora mayúscules y acentos** (`oscar` atopa a Óscar) y
  filtros por área, cargu y grupu municipal.
- Salida en testu o en **JSON** (`--json`), mou interactivo y autoprueba (`--probar`).
- Guía didáctica en 🇪🇸 español, 🇬🇧 inglés, 🇪🇺 eusquera y 🌍 asturianu
  (bable) na carpeta `docs/`.

> ℹ️ **Nota d'honestidá de datos:** nun s'inventen teléfonos nin correos
> personales non publicaos. Cuando un serviciu o una persona nun tien
> teléfonu/correo públicu propiu, la ficha indica'l teléfonu y el correu
> xenerales del conceyu y conseya pedir que-y pasen cola llamada. Les
> delegaciones siguen l'organigrama municipal (Resolución d'Alcaldía
> 3/2026); si la web municipal s'actualiza, basta editar `datos.json`.

## 🚀 Úsu rápidu

### 🐧 Linux (Java)

Precisa JDK 17 o superior.

```bash
cd java
bash build-linux.sh
./paginas-amarillas-luarca --listar
./paginas-amarillas-luarca --buscar alcalde
./paginas-amarillas-luarca --area hacienda
./paginas-amarillas-luarca --grupo popular
./paginas-amarillas-luarca --probar        # autoprueba
./paginas-amarillas-luarca                 # mou interactivo
```

A mano, ensin el script:

```bash
javac -encoding UTF-8 -d build PaginasAmarillasLuarca.java DatosEmergencia.java
java -cp build PaginasAmarillasLuarca --buscar gil
```

### 🪟 Windows (.NET 8)

Pa compilar precisa'l [.NET SDK 8+](https://dotnet.microsoft.com/download/dotnet/8.0)
(pa executar basta'l runtime de .NET 8 o superior).

Doble clic en `dotnet\build-windows.bat`, o nuna terminal:

```bat
dotnet publish dotnet\PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --area hacienda
publish\PaginasAmarillasAytoLuarca.exe --probar
```

Ambes versiones acepten tamién: `--cargo`, `--id <id>`, `--help`,
busca llibre (`programa hacienda`) y `--json`
(`--buscar gil --json` devuelve JSON válidu). Los nomes de comandu
queden en castellanu nos dos builds a posta: son los que usa
la autoprueba `--probar` y la documentación (buscar, área, grupu,
cargu, listar, salir).

## 📝 Editar los datos

Todo ta en [`datos/datos.json`](datos/datos.json): cada contautu ye un
oxetu con `id`, `nombre`, `tipo`, `cargo`, `area`, `grupo`, `telefono`,
`email`, `direccion`, `web`, `horario`, `notas` y `palabrasClave`
(palabres extra pa atopa-y al buscar). Siyes edites, los programes
úsenlos direutamente; pa actualizar tamién la copia incrustada
d'emerxencia:

```bash
python3 tools/generar_datos_emergencia.py
```

Tamién pues indicar otra ruta de datos cola variable d'entornu
`PAGINAS_LUARCA_JSON`. Ensin ficheru de datos, dambos programes
funcionen cola copia incrustada (30 contactos).

## ✅ Pruebes

```bash
bash scripts/probar.sh
```

Compila y prueba ambes versiones: busca l'alcalde, busca ensin acentos
(«oscar», «gil»), serviciu de Facenda (Hacienda), grupu Popular,
filtros por área/grupu, busca ensin resultaos y teléfonu xeneral
985 640 085. Resultáu al entregase la v1.0.0: **todes superaes en
Java y en .NET** (vease `RESULTADO_PRUEBAS.md`, en castellanu).

## 🔀 Repositoriu y espeyu (GitHub ⇄ GitLab)

- GitHub: https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-luarca
- GitLab (espeyu): https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca

L'espeyu ye **automáticu y bidireccional**:

1. Cada push a GitHub refléxase en GitLab (`git push --mirror`) col
   workflow `.github/workflows/mirror-a-gitlab.yml`.
2. Cada push a GitLab (`main` o etiquetes) refléxase en GitHub col
   trabayu `mirror-a-github` de `.gitlab-ci.yml`.
3. Como refuerzu, un trabayu programao de GitHub Actions
   (`.github/workflows/espejo-gitlab-a-github-programado.yml`, cada
   15 min) reflexa en GitHub cualquier avance que solo esista en GitLab
   (útil si la cuota de minutos de GitLab CI ta escosada; solo empuja
   avances *fast-forward*: si una rama diverxe, nun toca nada).
4. Rescate manual en local: `bash scripts/mirror_sync.sh`.

Empuxar referencies nun crea commits nuevos, asina que dambos espeyos
acaben ensin bucles: el segundu en llegar atopa los mesmos SHA.

## 📦 Descargues (release en ZIP)

Cada versión publicada inclúi
**`paginas-amarillas-ayuntamiento-de-luarca-vX.Y.Z.zip`**
(fontes Java + .NET, datos, docs y scripts) nes *Releases* de GitHub
y de GitLab. Descomprime y sigue l'«Úsu rápidu» d'arriba.

## 📚 Documentación

- 🇪🇸 [Guía didáctica (castellanu)](docs/GUIA_DIDACTICA_ES.md)
- 🇬🇧 [Didactic guide (English)](docs/GUIA_DIDACTICA_EN.md)
- 🇪🇺 [Gida didaktikoa (euskara)](docs/GUIA_DIDACTICA_EU.md)
- 🌍 [Guía didáctica n'asturianu/bable](docs/GUIA_DIDACTICA_AST.md)
- 🪟 [Windows (.NET)](dotnet/README-WINDOWS.md)

## ⚖️ Llicencia y fontes

MIT — vease [`LICENSE`](LICENSE). Datos públicos consultaos en
[valdes.es](https://www.valdes.es): [contactu](https://www.valdes.es/contacto),
[organigrama](https://www.valdes.es/organigrama) y
[plenu y corporación municipal](https://www.valdes.es/pleno-y-corporacion-municipal)
(12-12-2026). Esti ye un proyeutu didácticu independiente; ante
cualquier dulda sobre un datu concretu, prevalez la información de la
web municipal.

---

## Avisu llegal

- **Carácter non oficial:** Esti proyeutu ye una iniciativa ciudadana ya informativa, ensin vinculación cola alministración, organismu o empresa de la que se recueyen los datos. Nun ye un canal oficial d'atención nin de tramitación.
- **Veracidá y actualización:** Los datos vienen de fontes públiques y oficiales cuando asina s'indica, pero pueden contener fallos o quedar desactualizaos ensin preavisu. Verifica siempre la información na fonte oficial enantes de cualquier usu oficial o relevante.
- **Datos personales:** Solo s'inclúin datos de contautu públicos (cargos, teléfonos de centralina/servicios y webs institucionales). Si yes una persona afeutada y quies solicitar la correición, actualización o eliminación de los tos datos, abre un *issue* nesti repositoriu o contauta cola persona titular del proyeutu. El tratamientu realízase conforme al Reglamentu (UE) 2016/679 (RGPD) y la Llei Orgánica 3/2018 (LOPDGDD).
- **Propiedá intelectual y reutilización:** El códigu distribúise baxo la llicencia indicada en `LICENSE`, si esiste. Los datos y conteníos de terceros pertenecen a los sos correspondientes titulares y tienen que reutilizase respetando les condiciones publicaes por cada fonte (por exemplu, términos d'*open data* o llicencia ODbL cuando proceda).
- **Responsabilidá:** La persona autora nun responde del usu que se faiga de la información nin de los daños derivaos de decisiones tomaes basándose nella, nin de los conteníos de los sitios enllazaos. L'usu d'esti proyeutu implica aceptar esti avisu.
- **Emerxencies y unviu de currículums:** Nun uses los teléfonos, correos electrónicos nin direiciones d'esti direutoriu pa casos d'emerxencia nin pa unviar el tos currículum al departamentu de recursos humanos de nengún organismu nin empresa. Nuna emerxencia llama al 112 o contauta direutamente col serviciu oficial correspondiente, y pa unviar el tos currículum usa namái los canales oficiales d'emplegu de cada organismu o empresa. Esti proyeutu ye namái un direutoriu informativu y nun ye un canal oficial d'atención, tramitación nin selección de personal.

<!-- email-linkedin-v1.1.0 -->
## Busca por corréu electrónicu y LinkedIn (v1.1.0, 2026-12-13)

Toles les bases de datos d'esta serie acepten busca por corréu electrónicu y por cuenta de LinkedIn. Ferramienta común ensin dependencies:

```bash
python3 buscar_contactos.py --email testu
python3 buscar_contactos.py --linkedin empresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

La columna `email_verificacion` amuesa l'estáu de cada corréu (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) y la columna `linkedin` contién la páxina corporativa verificada cuando esiste. Detalle por repositoriu: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
