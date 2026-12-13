# 📒 Yellow Pages of the Luarca Town Council

> 🇪🇸 [Español](README.md) · 🇬🇧 **English** · 🇪🇺 [Euskara](README.eu.md) · 🌍 [Bable / Asturianu](README.ast.md)

A program to **search the contact details and reference people of the
Valdés Town Council (Luarca, Asturias)**, offline. It includes the
general phone number, the council's email, the electronic office,
the councillors of the corporation (2023-2027) and the municipal
services with the councillor responsible for each one.

![MIT license](https://img.shields.io/badge/license-MIT-green)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![.NET](https://img.shields.io/badge/.NET-8%2B-blueviolet)

## ✨ What's included

- **Linux version in Java** (`java/`) — a single file, no dependencies.
- **Windows version in .NET 8** (`dotnet/`) — cross-platform .NET code.
- **Real public data** (`datos/datos.json`, 30 contacts), checked at
  [www.valdes.es](https://www.valdes.es/contacto) on 2026-12-12:
  phone **+34 985 640 085**, email **buzon@ayto-valdes.net**,
  Plaza Alfonso X el Sabio, 33700 Luarca.
- Search that **ignores case and accents** (`oscar` finds Óscar) plus
  filters by area, role and municipal group.
- Plain-text or **JSON** output (`--json`), interactive mode and a
  built-in self-test (`--probar`).
- Didactic guide in 🇪🇸 Spanish, 🇬🇧 English, 🇪🇺 Basque and
  🌍 Asturian (bable) in the `docs/` folder.

> ℹ️ **Data honesty note:** unpublished personal phone numbers or emails
> are never invented. When a service or person has no public direct
> contact, the card shows the council's general phone/email and suggests
> asking to be put through. Responsibilities follow the municipal
> organisation chart (Mayor's Resolution 3/2026); if valdes.es changes,
> just edit `datos.json`.

## 🚀 Quick start

### 🐧 Linux (Java)

Requires JDK 17 or newer.

```bash
cd java
bash build-linux.sh
./paginas-amarillas-luarca --listar
./paginas-amarillas-luarca --buscar alcalde   # "buscar" = search; also works: buscar hacienda
./paginas-amarillas-luarca --area hacienda
./paginas-amarillas-luarca --grupo popular
./paginas-amarillas-luarca --probar           # self-test
./paginas-amarillas-luarca                    # interactive mode
```

By hand, without the script:

```bash
javac -encoding UTF-8 -d build PaginasAmarillasLuarca.java DatosEmergencia.java
java -cp build PaginasAmarillasLuarca --buscar gil
```

### 🪟 Windows (.NET 8)

Requires the [.NET SDK 8+](https://dotnet.microsoft.com/download/dotnet/8.0)
to build (to run, the .NET 8+ runtime is enough).

Double-click `dotnet\build-windows.bat`, or in a terminal:

```bat
dotnet publish dotnet\PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --area hacienda
publish\PaginasAmarillasAytoLuarca.exe --probar
```

Both versions also accept `--cargo` (role), `--id <id>`, `--help`,
free-text search (`program hacienda`) and `--json`
(`--buscar gil --json` returns valid JSON). Command names are kept in
Spanish in both builds on purpose: they are what the `--probar`
self-test and the docs use (buscar=list/search, área=area, grupo=group,
cargo=role, listar=list, salir=quit).

## 📝 Editing the data

Everything lives in [`datos/datos.json`](datos/datos.json): each contact
is an object with `id`, `nombre`, `tipo`, `cargo`, `area`, `grupo`,
`telefono`, `email`, `direccion`, `web`, `horario`, `notas` and
`palabrasClave` (extra keywords so the contact is easy to find). Editing
that file is enough for the programs to use your changes; to also
refresh the built-in emergency copy run:

```bash
python3 tools/generar_datos_emergencia.py
```

You can point the apps at another data file with the
`PAGINAS_LUARCA_JSON` environment variable. Without any data file, both
programs fall back to the embedded copy (30 contacts).

## ✅ Tests

```bash
bash scripts/probar.sh
```

It builds and tests both versions: finding the mayor, accent-free
search (`oscar`, `gil`), the Finance service, the Popular group,
area/group filters, a no-results search and the general number
985 640 085. At release v1.0.0: **all passed on Java and .NET**
(see `RESULTADO_PRUEBAS.md`, in Spanish).

## 🔀 Repository and mirror (GitHub ⇄ GitLab)

- GitHub: https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-luarca
- GitLab (mirror): https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca

The mirror is **automatic and bidirectional**:

1. Every push to GitHub is mirrored to GitLab (`git push --mirror`) by
   `.github/workflows/mirror-a-gitlab.yml`.
2. Every push to GitLab (`main` or tags) is mirrored to GitHub by the
   `mirror-a-github` job in `.gitlab-ci.yml`.
3. As a safety net, a scheduled GitHub Actions job
   (`.github/workflows/espejo-gitlab-a-github-programado.yml`, every
   15 min) mirrors back any GitLab-only progress (useful if the GitLab
   CI minute quota is exhausted; it only pushes fast-forwards and
   leaves diverged branches untouched).
4. Manual rescue on your machine: `bash scripts/mirror_sync.sh`.

Pushing refs creates no new commits, so both directions settle with no
infinite loops: the second one to arrive finds the same SHAs already there.

## 📦 Downloads (ZIP release)

Every published version ships
**`paginas-amarillas-ayuntamiento-de-luarca-vX.Y.Z.zip`**
(Java + .NET sources, data, docs and scripts) in the GitHub and GitLab
*Releases*. Unzip it and follow the "Quick start" above.

## 📚 Documentation

- 🇪🇸 [Spanish didactic guide](docs/GUIA_DIDACTICA_ES.md)
- 🇬🇧 [English didactic guide](docs/GUIA_DIDACTICA_EN.md)
- 🇪🇺 [Basque guide](docs/GUIA_DIDACTICA_EU.md)
- 🌍 [Asturian (bable) guide](docs/GUIA_DIDACTICA_AST.md)
- 🪟 [Windows (.NET)](dotnet/README-WINDOWS.md)

## ⚖️ Licence and sources

MIT — see [`LICENSE`](LICENSE). Public data checked at
[valdes.es](https://www.valdes.es): [contact](https://www.valdes.es/contacto),
[organisation chart](https://www.valdes.es/organigrama) and
[plenary and municipal corporation](https://www.valdes.es/pleno-y-corporacion-municipal)
(2026-12-12). This is an independent educational project; for any
specific detail, the municipal website prevails.

---

## Legal notice

- **Unofficial nature:** This is a citizen, information-only initiative, with no affiliation to the administration, body or company whose data are collected here. It is not an official service or processing channel.
- **Accuracy and updates:** The data come from public, official sources where stated, but may contain errors or become outdated without prior notice. Always verify the information at the official source before any official or relevant use.
- **Personal data:** Only public contact data are included (public offices, switchboard/service phone numbers and institutional websites). If you are an affected person and wish to request correction, updating or deletion of your data, please open an issue in this repository or contact the project owner. Processing complies with Regulation (EU) 2016/679 (GDPR) and Spanish Organic Law 3/2018 (LOPDGDD).
- **Intellectual property and reuse:** The code is distributed under the licence stated in `LICENSE`, if any. Third-party data and content belong to their respective owners and must be reused in accordance with the terms published by each source (for example, open data terms or the ODbL licence where applicable).
- **Liability:** The author is not liable for how the information is used, for damage arising from decisions based on it, or for the content of linked sites. Using this project implies acceptance of this notice.
- **Emergencies and submitting CVs:** Do not use the phone numbers, email addresses or postal addresses in this directory for emergencies or to send your CV to the human resources department of any body or company listed here. In an emergency call 112 or contact the relevant official service directly, and to submit your CV use only the official employment channels of each body or company. This project is only an information directory and is not an official channel for assistance, processing or staff recruitment.

<!-- email-linkedin-v1.1.0 -->
## Search by email and LinkedIn (v1.1.0, 2026-12-13)

Every database in this series supports searching by email address and by LinkedIn account. Common dependency-free tool:

```bash
python3 buscar_contactos.py --email text
python3 buscar_contactos.py --linkedin company
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

The `email_verificacion` column shows each email's status (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) and the `linkedin` column holds the verified corporate page when one exists. Per-repository detail: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
