# 📚 Guía didáctica — Páxines Amarilles del Conceyu de Lluarca

> 🇪🇸 [Español](GUIA_DIDACTICA_ES.md) · 🇬🇧 [English](GUIA_DIDACTICA_EN.md) · 🇪🇺 [Euskara](GUIA_DIDACTICA_EU.md) · 🌍 **Bable / Asturianu**

Guía pa aprender, pasu a pasu, cómo funciona esti programa y cómo
modificalu. Ta pensada pa usala en clase, nun taller d'informática o
pa autodidaques: nun precises saber programar pa *usalu*, pero sí pa
los exercicios finales.

## 1. ¿Qué problema resuelve?

Un conceyu (el de Valdés, con sede en Lluarca) espubliza los sos datos
repartíos en delles páxines web: contautu, organigrama, corporación
municipal… Esti programa xunta esos datos públicos nun **únicu
ficheru** (`datos/datos.json`, 30 contactos) y dexa buscalos ensin
internet, como unes «páxines amarilles» de bolsu:

- teléfonu xeneral **985 640 085** y correu **buzon@ayto-valdes.net**;
- Plaza Alfonso X el Sabio, 33700 Lluarca;
- alcalde, conceyales delegaos y grupos municipales (2023-2027);
- servicios municipales (Facenda, Servicios Sociales, Cultura…).

**Idea clave del proyeutu:** los *datos* tan separaos del *programa*.
El mesmu `datos.json` lléelo dos programes distintos: un en **Java**
pa Linux y otru en **.NET (C#)** pa Windows. Si mañana camuda un
teléfonu, edites un solu ficheru y ambes versiones queden actualizaes.

## 2. Anatomía del proyeutu (qué ye cada carpeta)

```
paginas-amarillas-ayuntamiento-de-luarca/
├── datos/datos.json            ← LOS DATOS (30 contactos editables)
├── java/
│   ├── PaginasAmarillasLuarca.java   ← programa Linux (Java)
│   ├── DatosEmergencia.java          ← copia de los datos incrustada
│   └── build-linux.sh                ← compila y crea el llanzador
├── dotnet/
│   ├── build-windows.bat             ← compila en Windows (.NET 8)
│   └── PaginasAmarillasAytoLuarca/
│       ├── Program.cs                ← programa Windows (.NET)
│       └── DatosEmergencia.cs        ← copia de los datos incrustada
├── tools/generar_datos_emergencia.py ← rexenera les copies incrustaes
├── scripts/probar.sh                 ← prueba AMBES versiones
├── scripts/mirror_sync.sh            ← sincroniza GitHub ⇄ GitLab a mano
└── docs/                             ← esta guía en 4 idiomes
```

## 3. Primeros pasos ( ensin saber programar)

### Linux (Java)

```bash
cd java && bash build-linux.sh
./paginas-amarillas-luarca --listar          # los 30 contactos
./paginas-amarillas-luarca --buscar alcalde  # l'alcalde
./paginas-amarillas-luarca --buscar oscar    # ensin acentu: ¡funciona!
./paginas-amarillas-luarca --area hacienda   # filtru por área (Facenda)
./paginas-amarillas-luarca --grupo popular   # filtru por grupu (PP)
./paginas-amarillas-luarca                   # mou interactivo
```

Nel mou interactivo escribes órdenes como `buscar gil`, `listar`,
`area cultura`, `salir` (los nomes de comandu queden en castellanu
nos dos builds; vease la tabla d'abaxu).

### Windows (.NET)

Doble clic en `dotnet\build-windows.bat` y llueu:

```bat
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --probar
```

### Comandos comunes (idénticos nes dos versiones)

| Comandu | Qué fai |
|---|---|
| `--listar` | Amuesa los 30 contactos |
| `--buscar <testu>` | Busca por nome, cargu, área, notes y palabres clave |
| `--area <testu>` | Busca solo nel campu área |
| `--cargo <testu>` | Busca solo en cargu/área/tipu |
| `--grupo <testu>` | Busca solo nel grupu municipal |
| `--id <id>` | Amuesa un contautu pol so identificador |
| `--probar` | Autoprueba: 9 comprobaciones automátiques |
| `--json` | Amesta a lo anterior: salida en formatu JSON |
| `--help` | Ayúa |

## 4. Cómo busca'l programa (la idea más importante)

Imaxina que yescribes `OSCAR`. El programa, tanto en Java como en .NET:

1. **Normaliza** el to testu y el de cada contautu: pásalu a minúscules
   y **quita los acentos** (cola téunica Unicode *NFD*: descompon `Ó`
   en `O` + acentu y elimina l'accentu). Por eso `oscar`, `Óscar` y
   `ÓSCAR` atopen lo mesmo.
2. Parte la to busca en palabres (`gil lopez` → `gil` + `lopez`) y
   exixe que **toles** apaezan nel testu del contautu (busca «AND»).
3. Amuesa los contactos que cumplen la condición, ordenaos por nome.

Amás cada contautu tien un campu `palabrasClave` con sinónimos
(`alcalde`, `hacienda`, `impuestos`…) pa que seya fácil atopa-y anque
nun recuerdes el so nome exactu.

## 5. El ficheru de datos: edita-y (exerciciu guiáu)

Abre `datos/datos.json` con cualquier editor de testu. Cada contautu
ye un bloque:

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

**Regles pa nun romper nada:** comilles dobles nos testos, coma `,`
ente bloques (pero nun tres el últimu), y nengún saltu de llinia
dientro d'una comilla. Si'l programa nun atopa'l ficheru, usa la copia
incrustada d'emerxencia: el programa **nunca** quédase ensin datos.
Pa actualizar esa copia tres editar: `python3 tools/generar_datos_emergencia.py`.

> ⚖️ **Ética de datos:** nun copies teléfonos/correos personales que
> nun sían públicos. Si un datu nun ta en valdes.es, usa'l contautu
> xeneral y dilu en `notas`, como fai esti proyeutu.

## 6. Cómo ta fechu per dientro (pa quien programa)

- **Java** (`PaginasAmarillasLuarca.java`, un solu ficheru, solo JDK):
  una clase `Contacto`, un parser JSON mínimu escritu a mano (el
  nuesu JSON ye planu: oxetos de testu ensin aniellase), busca
  normalizada con `java.text.Normalizer`, y CLI + mou interactivo
  con `System.in`.
- **.NET** (`Program.cs`): el mesmu diseñu, pero'l JSON lléelo
  `System.Text.Json` (incluíu en .NET) y la normalización usa
  `Normalize(FormD)` + la espresión `\p{Mn}+`. El `.csproj` apunta a
  `net8.0` con `<RollForward>LatestMajor</RollForward>`, asina
  funciona con .NET 8 **o superior** (nesta máquina de desarrollu
  solo había runtime 10 y, ensin esi axuste, la app compilaba pero
  nun arrancaba: la autoprueba detectó-y y correxóse asina).
- **`DatosEmergencia`** (Java y C#): el mesmu `datos.json` incrustáu
  nel executable col script de `tools/`. Ye la rede de seguridá si
  daquién copia solu l'executable ensin la carpeta `datos/`.
- **Autoprueba (`--probar`)**: 9 comprobaciones (alcalde, «oscar»
  ensin acentu, «gil», Facenda, grupu Popular, filtros, «nun esiste»,
  teléfonu xeneral). `scripts/probar.sh` execútala nes dos versiones.

## 7. Exercicios

1. **Busca y compara:** executa `--buscar garcia` y `--area cultura`.
   ¿Qué campu camuda? ¿Por qué salen nomes distintos?
2. **Ensin acentos:** busca `alcaldia`, `educacion`, `movilidad` (esti
   últimu nun esiste: observa'l mensaxe «Sin resultados»).
3. **Edita un datu:** camuda'l `horario` d'un contautu en `datos.json`,
   execútalu de nuevu y comprueba'l cambiu. Llueu revierti'l cambiu.
4. **Crea un contautu nuevu:** copia un bloque, cámbiale `id`, `nombre`
   y `palabrasClave`, y atópalu buscándo-y por esa pallabra clave.
5. **Solo executable:** compila, copia únicamente l'executable n'otra
   carpeta ensin `datos/` y execútalu: tien que funcionar colos datos
   incrustaos. Esplica por qué.
6. **JSON pa otra ferramienta:** guarda `--listar --json` nun ficheru
   y ábre-y con Python (`json.load`) contando los contactos.
7. **Dos llingües, un diseñu:** abre `Program.cs` y
   `PaginasAmarillasLuarca.java` y llocaliza en dambos: la
   normalización, la busca y la autoprueba. ¿Qué ye idénticu y
   qué camuda?
8. **Amplía la autoprueba:** añade una comprobación nueva (p. ex.
   `--id maria-bueno-redruello`) en Java **y** en .NET, y executa
   `scripts/probar.sh`.

## 8. Problemes típicos

| Síntoma | Causa probable | Solución |
|---|---|---|
| «Sin resultados» al buscar | Pallabra nun ta en nengún campu | Prueba `--listar` y copia una pallabra d'ellí |
| .NET nun arranca nun equipu | Falta'l runtime de .NET 8+ | Instala .NET 8 o superior (o recompila col SDK presente) |
| `javac` nun s'atopa | Falta'l JDK | Instala un JDK 17+ (`sudo apt install default-jdk`) |
| Datos «vieyos» tres editar | Executes una copia n'otra carpeta | Revisa la llinia «Fuente de datos» al listar |
| JSON rotu tres editar | Coma de más o comilla ensin cerrar | Compara con `git diff datos/datos.json` y correxi |

## 9. Pa seguir aprendiendo

- Repite'l programa pa otru conceyu: camuda solo `datos.json`
  (esa ye la gracia de separar datos y códigu).
- Añade un mou gráficu (Swing/JavaFX en Linux, WPF/WinForms en
  Windows) reutilizando la mesma clase de busca.
- Espubliza versiones nueves como *Release* con ZIP y dexa l'espeyu
  GitHub ⇄ GitLab funcionando (verase `scripts/mirror_sync.sh`).

---
*Proyeutu didácticu independiente. Datos públicos: valdes.es
(contautu, organigrama y corporación municipal), consultaos el
12-12-2026. Llicencia MIT.*
