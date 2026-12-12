# 📚 Guía didáctica — Páginas Amarillas del Ayuntamiento de Luarca

> 🇪🇸 **Español** · 🇬🇧 [English](GUIA_DIDACTICA_EN.md) · 🇪🇺 [Euskara](GUIA_DIDACTICA_EU.md) · 🌍 [Bable / Asturianu](GUIA_DIDACTICA_AST.md)

Una guía para aprender, paso a paso, cómo funciona este programa y cómo
modificarlo. Está pensada para usarla en clase, en un taller de informática
o para autodidactas: no necesitas saber programar para usarlo, y sí
para los ejercicios finales.

## 1. ¿Qué problema resuelve?

Un ayuntamiento (el de Valdés, con sede en Luarca) publica sus datos
repartidos en varias páginas web: contacto, organigrama, corporación
municipal… Este programa reúne esos datos públicos en **un solo archivo**
(`datos/datos.json`, 30 contactos) y permite buscarlos sin internet,
como unas «páginas amarillas» de bolsillo:

- teléfono general **985 640 085** y correo **buzon@ayto-valdes.net**;
- Plaza Alfonso X el Sabio, 33700 Luarca;
- alcalde, concejales/as delegados/as y grupos municipales (2023-2027);
- servicios municipales (Hacienda, Servicios Sociales, Cultura…).

**Idea clave del proyecto:** los *datos* están separados del *programa*.
El mismo `datos.json` lo leen dos programas distintos: uno en **Java**
para Linux y otro en **.NET (C#)** para Windows. Si mañana cambia un
teléfono, editas un solo archivo y ambas versiones quedan actualizadas.

## 2. Anatomía del proyecto (qué es cada carpeta)

```
paginas-amarillas-ayuntamiento-de-luarca/
├── datos/datos.json            ← LOS DATOS (30 contactos editables)
├── java/
│   ├── PaginasAmarillasLuarca.java   ← programa Linux (Java)
│   ├── DatosEmergencia.java          ← copia de los datos incrustada
│   └── build-linux.sh                ← compila y crea el lanzador
├── dotnet/
│   ├── build-windows.bat             ← compila en Windows (.NET 8)
│   └── PaginasAmarillasAytoLuarca/
│       ├── Program.cs                ← programa Windows (.NET)
│       └── DatosEmergencia.cs        ← copia de los datos incrustada
├── tools/generar_datos_emergencia.py ← regenera las copias incrustadas
├── scripts/probar.sh                 ← prueba AMBAS versiones
├── scripts/mirror_sync.sh            ← sincroniza GitHub ⇄ GitLab a mano
└── docs/                             ← esta guía en 4 idiomas
```

## 3. Primeros pasos (sin saber programar)

### Linux (Java)

```bash
cd java && bash build-linux.sh
./paginas-amarillas-luarca --listar          # los 30 contactos
./paginas-amarillas-luarca --buscar alcalde  # el alcalde
./paginas-amarillas-luarca --buscar oscar    # sin acento: ¡funciona!
./paginas-amarillas-luarca --area hacienda   # filtro por área
./paginas-amarillas-luarca --grupo popular   # filtro por grupo (PP)
./paginas-amarillas-luarca                   # modo interactivo
```

En el modo interactivo escribes órdenes como `buscar gil`, `listar`,
`area cultura`, `salir`.

### Windows (.NET)

Doble clic en `dotnet\build-windows.bat` y luego:

```bat
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --probar
```

### Comandos comunes (idénticos en ambas versiones)

| Comando | Qué hace |
|---|---|
| `--listar` | Muestra los 30 contactos |
| `--buscar <texto>` | Busca en nombre, cargo, área, notas y palabras clave |
| `--area <texto>` | Busca solo en el campo área |
| `--cargo <texto>` | Busca solo en cargo/área/tipo |
| `--grupo <texto>` | Busca solo en el grupo municipal |
| `--id <id>` | Muestra un contacto por su identificador |
| `--probar` | Autoprueba: 9 comprobaciones automáticas |
| `--json` | Añadido a lo anterior: salida en formato JSON |
| `--help` | Ayuda |

## 4. Cómo busca el programa (la idea más importante)

Imagina que escribes `OSCAR`. El programa, tanto en Java como en .NET:

1. **Normaliza** tu texto y el de cada contacto: pasa a minúsculas y
   **quita los acentos** (con la técnica Unicode *NFD*: descompone
   `Ó` en `O` + acento y elimina el acento). Por eso `oscar`, `Óscar`
   y `ÓSCAR` encuentran lo mismo.
2. Parte tu búsqueda en palabras (`gil lopez` → `gil` + `lopez`) y exige
   que **todas** aparezcan en el texto del contacto (búsqueda «AND»).
3. Muestra los contactos que cumplen la condición, ordenados por nombre.

Además cada contacto tiene un campo `palabrasClave` con sinónimos
(`alcalde`, `hacienda`, `impuestos`…) para que sea fácil encontrarlo
aunque no recuerdes su nombre exacto.

## 5. El archivo de datos: editarlo (ejercicio guiado)

Abre `datos/datos.json` con cualquier editor de texto. Cada contacto es
un bloque:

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

**Reglas para no romper nada:** comillas dobles en los textos, coma
`,` entre bloques (pero no tras el último), y ningún salto de línea
dentro de una comilla. Si el programa no encuentra el archivo, usa la
copia incrustada de emergencia: el programa **nunca** se queda sin datos.
Para actualizar esa copia tras editar: `python3 tools/generar_datos_emergencia.py`.

> ⚖️ **Ética de datos:** no copies teléfonos/correos personales que no
> sean públicos. Si un dato no está en valdes.es, usa el contacto
> general y dilo en `notas`, como hace este proyecto.

## 6. Cómo está hecho por dentro (para quien programa)

- **Java** (`PaginasAmarillasLuarca.java`, un solo archivo, solo JDK):
  una clase `Contacto`, un parser JSON mínimo escrito a mano (nuestro
  JSON es plano: objetos de texto sin anidar), búsqueda normalizada con
  `java.text.Normalizer`, y CLI + modo interactivo con `System.in`.
- **.NET** (`Program.cs`): el mismo diseño, pero el JSON lo lee
  `System.Text.Json` (incluido en .NET) y la normalización usa
  `Normalize(FormD)` + la expresión `\p{Mn}+`. El `.csproj` apunta a
  `net8.0` con `<RollForward>LatestMajor</RollForward>`, así funciona
  con .NET 8 **o superior** (en esta máquina de desarrollo solo había
  runtime 10 y, sin ese ajuste, la app compilaba pero no arrancaba:
  la autoprueba lo detectó y se corrigió así).
- **`DatosEmergencia`** (Java y C#): el mismo `datos.json` incrustado en
  el ejecutable mediante el script de `tools/`. Es la red de seguridad
  si alguien copia solo el ejecutable sin la carpeta `datos/`.
- **Autoprueba (`--probar`)**: 9 comprobaciones (alcalde, «oscar» sin
  acento, «gil», Hacienda, grupo Popular, filtros, «no existe», teléfono
  general). `scripts/probar.sh` la ejecuta en ambas versiones.

## 7. Ejercicios

1. **Busca y compara:** ejecuta `--buscar garcia` y `--area cultura`.
   ¿Qué campo cambia? ¿Por qué salen nombres distintos?
2. **Sin acentos:** busca `alcaldia`, `educacion`, `movilidad` (este
   último no existe: observa el mensaje «Sin resultados»).
3. **Edita un dato:** cambia el `horario` de un contacto en `datos.json`,
   ejecútalo de nuevo y comprueba el cambio. Luego revierte el cambio.
4. **Crea un contacto nuevo:** copia un bloque, cámbiale `id`, `nombre`
   y `palabrasClave`, y encuéntralo buscándole por esa palabra clave.
5. **Solo ejecutable:** compila, copia únicamente el ejecutable a otra
   carpeta sin `datos/` y ejecútalo: debe funcionar con los datos
   incrustados. Explica por qué.
6. **JSON para otra herramienta:** guarda `--listar --json` en un
   archivo y ábrelo con Python (`json.load`) contando los contactos.
7. **Dos lenguajes, un diseño:** abre `Program.cs` y
   `PaginasAmarillasLuarca.java` y localiza en ambos: la normalización,
   la búsqueda y la autoprueba. ¿Qué es idéntico y qué cambia?
8. **Amplía la autoprueba:** añade una comprobación nueva (p. ej.
   `--id maria-bueno-redruello`) en Java **y** en .NET, y ejecuta
   `scripts/probar.sh`.

## 8. Problemas típicos

| Síntoma | Causa probable | Solución |
|---|---|---|
| «Sin resultados» al buscar | Palabra no está ni parecida en ningún campo | Prueba `--listar` y copia una palabra de ahí |
| `.NET` no arranca en un equipo | Falta el runtime de .NET 8+ | Instala .NET 8 o superior (o recompila con el SDK presente) |
| `javac` no encontrado | Falta el JDK | Instala un JDK 17+ (`sudo apt install default-jdk`) |
| Datos «viejos» tras editar | Ejecutas una copia en otra carpeta | Revisa la línea «Fuente de datos» / `origenDatos` al listar |
| JSON roto tras editar | Coma de más o comilla sin cerrar | Compara con `git diff datos/datos.json` y corrige |

## 9. Para seguir aprendiendo

- Repite el programa para otro ayuntamiento: cambia solo `datos.json`
  (esa es la gracia de separar datos y código).
- Añade un modo gráfico (Swing/JavaFX en Linux, WPF/WinForms en
  Windows) reutilizando la misma clase de búsqueda.
- Publica nuevas versiones como *Release* con ZIP y deja el espejo
  GitHub ⇄ GitLab funcionando (ver `scripts/mirror_sync.sh`).

---
*Proyecto didáctico independiente. Datos públicos: valdes.es (contacto,
organigrama y corporación municipal), consultados el 12-12-2026.
Licencia MIT.*
