# 📚 Didactic Guide — Yellow Pages of the Luarca Town Council

> 🇪🇸 [Español](GUIA_DIDACTICA_ES.md) · 🇬🇧 **English** · 🇪🇺 [Euskara](GUIA_DIDACTICA_EU.md) · 🌍 [Bable / Asturianu](GUIA_DIDACTICA_AST.md)

A step-by-step guide to understanding how this program works and how to
modify it. It is meant for classroom use, computer workshops or
self-learners: you do not need to code to *use* it, but you will for
the final exercises.

## 1. What problem does it solve?

A town council (Valdés, based in Luarca) publishes its data scattered
across several web pages: contact, organisation chart, municipal
corporation… This program gathers that public data into **one single
file** (`datos/datos.json`, 30 contacts) and lets you search it offline,
like pocket-sized "yellow pages":

- general phone **+34 985 640 085** and email **buzon@ayto-valdes.net**;
- Plaza Alfonso X el Sabio, 33700 Luarca;
- mayor, delegated councillors and municipal groups (2023-2027);
- municipal services (Finance, Social Services, Culture…).

**Key idea of the project:** *data* is separated from *code*. The same
`datos.json` is read by two different programs: one in **Java** for
Linux and one in **.NET (C#)** for Windows. If a phone number changes
tomorrow, you edit one file and both versions are up to date.

## 2. Anatomy of the project (what each folder is)

```
paginas-amarillas-ayuntamiento-de-luarca/
├── datos/datos.json            ← THE DATA (30 editable contacts)
├── java/
│   ├── PaginasAmarillasLuarca.java   ← Linux program (Java)
│   ├── DatosEmergencia.java          ← embedded copy of the data
│   └── build-linux.sh                ← compiles and creates the launcher
├── dotnet/
│   ├── build-windows.bat             ← builds on Windows (.NET 8)
│   └── PaginasAmarillasAytoLuarca/
│       ├── Program.cs                ← Windows program (.NET)
│       └── DatosEmergencia.cs        ← embedded copy of the data
├── tools/generar_datos_emergencia.py ← regenerates the embedded copies
├── scripts/probar.sh                 ← tests BOTH versions
├── scripts/mirror_sync.sh            ← syncs GitHub ⇄ GitLab by hand
└── docs/                             ← this guide in 4 languages
```

## 3. First steps (no coding needed)

### Linux (Java)

```bash
cd java && bash build-linux.sh
./paginas-amarillas-luarca --listar          # all 30 contacts
./paginas-amarillas-luarca --buscar alcalde  # the mayor
./paginas-amarillas-luarca --buscar oscar    # no accent: it works!
./paginas-amarillas-luarca --area hacienda   # filter by area (Finance)
./paginas-amarillas-luarca --grupo popular   # filter by group (PP)
./paginas-amarillas-luarca                   # interactive mode
```

In interactive mode you type commands such as `buscar gil`, `listar`,
`area cultura`, `salir` (the command words are Spanish in both builds;
see the table below).

### Windows (.NET)

Double-click `dotnet\build-windows.bat`, then:

```bat
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --probar
```

### Common commands (identical in both versions)

| Command | What it does |
|---|---|
| `--listar` | Shows all 30 contacts |
| `--buscar <text>` | Searches name, role, area, notes and keywords |
| `--area <text>` | Searches only the area field |
| `--cargo <text>` | Searches only role/area/type |
| `--grupo <text>` | Searches only the municipal group |
| `--id <id>` | Shows one contact by its identifier |
| `--probar` | Self-test: 9 automatic checks |
| `--json` | Added to any of the above: JSON output |
| `--help` | Help |

## 4. How the program searches (the big idea)

Suppose you type `OSCAR`. The program, in both Java and .NET:

1. **Normalises** your text and each contact's text: lower-cases it and
   **strips accents** (Unicode NFD technique: `Ó` decomposes into `O` +
   combining accent, which is removed). That is why `oscar`, `Óscar`
   and `ÓSCAR` all find the same person.
2. It splits your search into words (`gil lopez` → `gil` + `lopez`) and
   requires **all** of them to appear in the contact's text (an "AND"
   search).
3. It shows the matching contacts, sorted by name.

Each contact also has a `palabrasClave` field with synonyms (`alcalde`
= mayor, `hacienda` = finance, `impuestos` = taxes…) so you can find it
even if you don't remember the exact name.

## 5. The data file: editing it (guided exercise)

Open `datos/datos.json` with any text editor. Each contact is a block:

```json
{
  "id": "oscar-perez-suarez",
  "nombre": "Óscar Pérez Suárez",
  "tipo": "Persona",
  "cargo": "Alcalde-Presidente",
  "area": "Alcaldía",
  "grupo": "Grupo Municipal Socialista (PSOE)",
  "telefono": "985 640 085",
  "email": "buzon@ayto-valdes.net",
  "direccion": "Plaza Alfonso X el Sabio, 33700 Luarca, Valdés, Asturias",
  "web": "https://www.valdes.es/organigrama",
  "horario": "Confirmar cita ... por teléfono",
  "notas": "Preside la corporación (2023-2027) ...",
  "palabrasClave": "alcalde oscar perez ..."
}
```

**Rules so nothing breaks:** double quotes around texts, a comma `,`
between blocks (but not after the last one), and no line breaks inside
a quoted string. If the program cannot find the file, it uses the
embedded emergency copy: the program **never** runs out of data. To
refresh that copy after editing: `python3 tools/generar_datos_emergencia.py`.

> ⚖️ **Data ethics:** do not copy personal phone numbers/emails that are
> not public. If a detail is not on valdes.es, use the general contact
> and say so in `notas`, exactly as this project does.

## 6. How it is built inside (for programmers)

- **Java** (`PaginasAmarillasLuarca.java`, a single file, JDK only): a
  `Contacto` class, a small hand-written JSON parser (our JSON is flat:
  nested-free text objects), normalised search via
  `java.text.Normalizer`, and CLI + interactive mode via `System.in`.
- **.NET** (`Program.cs`): the same design, but JSON is read by
  `System.Text.Json` (built into .NET) and normalisation uses
  `Normalize(FormD)` plus the `\p{Mn}+` pattern. The `.csproj` targets
  `net8.0` with `<RollForward>LatestMajor</RollForward>`, so it runs on
  .NET 8 **or newer** (on this development machine only runtime 10 was
  installed; without that setting the app compiled but would not start:
  the self-test caught it and this was the fix).
- **`DatosEmergencia`** (Java and C#): the same `datos.json` embedded in
  the executable via the script in `tools/`. It is the safety net if
  someone copies only the executable without the `datos/` folder.
- **Self-test (`--probar`)**: 9 checks (mayor, accent-free `oscar`,
  `gil`, Finance, Popular group, filters, "no such thing", general
  phone). `scripts/probar.sh` runs it on both versions.

## 7. Exercises

1. **Search and compare:** run `--buscar garcia` and `--area cultura`.
   Which field changes? Why do different names come out?
2. **No accents:** search `alcaldia`, `educacion`, `movilidad` (the last
   one does not exist: watch the "Sin resultados" message).
3. **Edit a detail:** change a contact's `horario` in `datos.json`,
   run it again and check the change. Then revert it.
4. **Create a new contact:** copy a block, change its `id`, `nombre`
   and `palabrasClave`, and find it by that keyword.
5. **Lonely executable:** build, copy only the executable to another
   folder without `datos/`, and run it: it must work from the embedded
   data. Explain why.
6. **JSON for another tool:** save `--listar --json` to a file and open
   it with Python (`json.load`), counting the contacts.
7. **Two languages, one design:** open `Program.cs` and
   `PaginasAmarillasLuarca.java` and locate in both: normalisation,
   search and the self-test. What is identical and what changes?
8. **Extend the self-test:** add a new check (e.g. `--id
   maria-bueno-redruello`) in Java **and** .NET, then run
   `scripts/probar.sh`.

## 8. Typical problems

| Symptom | Likely cause | Fix |
|---|---|---|
| "Sin resultados" when searching | Word not present in any field | Try `--listar` and copy a word from there |
| .NET won't start on a machine | .NET 8+ runtime missing | Install .NET 8 or newer (or rebuild with the SDK present) |
| `javac` not found | JDK missing | Install a JDK 17+ (`sudo apt install default-jdk`) |
| "Old" data after editing | You're running a copy in another folder | Check the "Fuente de datos" line when listing |
| Broken JSON after editing | Extra comma or unclosed quote | Compare with `git diff datos/datos.json` and fix |

## 9. Where to go next

- Repeat the program for another town council: change only
  `datos.json` (that's the point of separating data and code).
- Add a graphical interface (Swing/JavaFX on Linux,
  WPF/WinForms on Windows) reusing the same search class.
- Publish new versions as *Releases* with a ZIP and keep the
  GitHub ⇄ GitLab mirror working (see `scripts/mirror_sync.sh`).

---
*Independent educational project. Public data: valdes.es (contact,
organisation chart and municipal corporation), checked on 2026-12-12.
MIT licence.*
