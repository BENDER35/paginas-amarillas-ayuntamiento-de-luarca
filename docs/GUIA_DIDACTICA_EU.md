# 📚 Gida didaktikoa — Luarcako Udaletxearen Orri Horiak

> 🇪🇸 [Español](GUIA_DIDACTICA_ES.md) · 🇬🇧 [English](GUIA_DIDACTICA_EN.md) · 🇪🇺 **Euskara** · 🌍 [Bable / Asturianu](GUIA_DIDACTICA_AST.md)

Urratsez urrats programa honek nola funtzionatzen duen eta nola aldatu
ikasi nahi baduzu, gida hau zuretzat da. Klasean, informatika-tailer
batean edo norberak ikasteko erabil daiteke: ez duzu programatzen jakin
behar *erabiltzeko*, baina bai azken ariketetarako.

## 1. Zer problema konpontzen du?

Udaletxe batek (Valdésekoak, Luarcako egoitza) bere datuak web-orri
desberdinetan argitaratzen ditu: kontaktua, organigrama, udal-korporazioa…
Programa honek datu publiko horiek **fitxategi bakarrean** biltzen ditu
(`datos/datos.json`, 30 kontaktu) eta internetik gabe bilatzeko aukera
ematen du, poltsikorako «orri horien» moduan:

- telefono orokorra **985 640 085** eta posta **buzon@ayto-valdes.net**;
- Plaza Alfonso X el Sabio, 33700 Luarca;
- alkatea, zinegotzi delegatuak eta udal-taldeak (2023-2027);
- udal-zerbitzuak (Ogasuna, Gizarte Zerbitzuak, Kultura…).

**Proiektuaren funtsezko ideia:** *datuak* kodetik bereizita daude.
`datos.json` bera bi programa desberdinek irakurtzen dute: **Java**ra
Linuxerako eta **.NET (C#)**ra Windowsarentzat. Bihar telefono bat
aldatzen bada, fitxategi bakarra editatzen duzu eta bi bertsioak
eguneratuta geratzen dira.

## 2. Proiektuaren anatomia (karpeta bakoitza zer den)

```
paginas-amarillas-ayuntamiento-de-luarca/
├── datos/datos.json            ← DATUAK (30 kontaktu editagarri)
├── java/
│   ├── PaginasAmarillasLuarca.java   ← Linux programa (Java)
│   ├── DatosEmergencia.java          ← datuen txertatutako kopia
│   └── build-linux.sh                ← konpilatzen du eta abiarazlea sortzen
├── dotnet/
│   ├── build-windows.bat             ← Windowsen konpilatzen du (.NET 8)
│   └── PaginasAmarillasAytoLuarca/
│       ├── Program.cs                ← Windows programa (.NET)
│       └── DatosEmergencia.cs        ← datuen txertatutako kopia
├── tools/generar_datos_emergencia.py ← txertatutako kopiak birsortzen ditu
├── scripts/probar.sh                 ← BI bertsioak probatzen ditu
├── scripts/mirror_sync.sh            ← GitHub ⇄ GitLab eskuz sinkronizatzen ditu
└── docs/                             ← gida hau 4 hizkuntzatan
```

## 3. Lehen urratsak (programatu gabe)

### Linux (Java)

```bash
cd java && bash build-linux.sh
./paginas-amarillas-luarca --listar          # 30 kontaktuak
./paginas-amarillas-luarca --buscar alcalde  # alkatea
./paginas-amarillas-luarca --buscar oscar    # azenturik gabe: funtzionatzen du!
./paginas-amarillas-luarca --area hacienda   # area iragazkia (Ogasuna)
./paginas-amarillas-luarca --grupo popular   # talde iragazkia (PP)
./paginas-amarillas-luarca                   # modu interaktiboa
```

Modu interaktiboan `buscar gil`, `listar`, `area cultura`, `salir`
bezalako aginduak idazten dituzu (bi buildetan agindu-esaldiak
gaztelaniaz daude; ikus beheko taula).

### Windows (.NET)

Egin klik bikoitza `dotnet\build-windows.bat` fitxategian eta gero:

```bat
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --probar
```

### Agindu ohikoak (bi bertsioetan berdinak)

| Agindua | Zer egiten duen |
|---|---|
| `--listar` | 30 kontaktuak erakusten ditu |
| `--buscar <testua>` | Izenan, karguan, arean, oharretan eta gako-hitzetan bilatzen du |
| `--area <testua>` | Area eremuaren barruan soilik bilatzen du |
| `--cargo <testua>` | Kargu/area/mota eremuetan soilik bilatzen du |
| `--grupo <testua>` | Udal-taldean soilik bilatzen du |
| `--id <id>` | Kontaktu bat erakusten du bere identifikatzailearen arabera |
| `--probar` | Azken autotesta: 9 egiaztapen automatiko |
| `--json` | Aurrekoei gehituta: JSON irteera |
| `--help` | Laguntza |

## 4. Nola bilatzen duen programak (ideiarik garrantzitsuena)

Demagun `OSCAR` idazten duzula. Programak, Javan zein .NETen:

1. **Testua normalizatzen du** —arena nahiz kontaktu bakoitzarena—:
   minuskulaz jartzen du eta **azentuak kentzen ditu** (Unicode NFD
   teknika: `Ó` `O` + azentu bihurtzen da eta azentua ezabatzen da).
   Horregatik `oscar`, `Óscar` eta `ÓSCAR` gauza bera aurkitzen dute.
2. Bilaketa hitzetan zatitzen du (`gil lopez` → `gil` + `lopez`) eta
   **guztiak** kontaktu ez testuan agertzea eskatzen du
   («ETA» bilaketa).
3. Baldintza betetzen duten kontaktuak erakusten ditu, izenez
   ordenatuta.

Gainera, kontaktu bakoitzak `palabrasClave` eremu bat du, sinonimoekin
(`alcalde`=alkatea, `hacienda`=ogasuna, `impuestos`=zergak…), izen
zehatza gogoratzen ez duzunean ere aurkitzeko.

## 5. Datu-fitxategia: editatzen (ariketa gidatua)

Ireki `datos/datos.json` edozein testu-editorekin. Kontaktu bakoitza
bloke bat da:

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

**Ez hausteko arauak:** komatxo bikoitzak testuetan, koma `,` blokearen
artean (baina azkenaren ondoren ez) eta lerro-jauzirik ez komatxoen
barruan. Programak fitxategia aurkitzen ez badu, txertatutako
larrialdiko kopia erabiltzen du: programak **ez du inoiz** daturik gabe
geratzen. Kopia hori editatu ondoren eguneratzeko:
`python3 tools/generar_datos_emergencia.py`.

> ⚖️ **Datuen etika:** ez kopiatu publikoki ez dauden telefono edo posta
> pertsonalak. Datu bat valdes.es webgunean ez badago, erabili kontaktu
> orokorra eta adierazi `notas` eremuan, proiektu honek egiten duen
> bezala.

## 6. Barrutik nola dagoen egina (programatzaileentzat)

- **Java** (`PaginasAmarillasLuarca.java`, fitxategi bakarra, JDK
  soilik): `Contacto` klase bat, eskuz idatzitako JSON parser txiki bat
  (gure JSON laua da: testu-objektuak habiaratu gabe), bilaketa
  normalizatua `java.text.Normalizer` erabiliz, eta CLI + modu
  interaktiboa `System.in` bidez.
- **.NET** (`Program.cs`): diseinu bera, baina JSONa
  `System.Text.Json`-ek (.NETen txertatua) irakurtzen du eta
  normalizazioak `Normalize(FormD)` eta `\p{Mn}+` eredua erabiltzen
  ditu. `.csproj`-ak `net8.0` helburu du `<RollForward>LatestMajor</RollForward>`
  aukerarekin, beraz .NET 8 **edo berriagoarekin** funtzionatzen du
  (garapen-makina honetan 10 runtimea soilik zegoen instalatuta;
  ezarpen hori gabe aplikazioak konpilatzen zuen baina ez zen
  abiarazten: autotetak hauteman zuen eta horrela konpondu zen).
- **`DatosEmergencia`** (Java eta C#): `datos.json` bera executablean
  txertatua, `tools/` scriptaren bidez. Segurtasun-sarea da norbaitek
  executablea soilik kopiatzen badu `datos/` karperarik gabe.
- **Azken autotesta (`--probar`)**: 9 egiaztapen (alkatea, `oscar`
  azenturik gabe, `gil`, Ogasuna, Talde Popularra, iragazkiak,
  «ez da existitzen», telefono orokorra). `scripts/probar.sh`-k bi
  bertsioetan exekutatzen du.

## 7. Ariketak

1. **Bilatu eta konparatu:** exekutatu `--buscar garcia` eta
   `--area cultura`. Zein eremu aldatzen da? Zergatik ateratzen dira
   izen desberdinak?
2. **Azenturik gabe:** bilatu `alcaldia`, `educacion`, `movilidad`
   (azken hau ez da existitzen: ikusi «Sin resultados» mezua).
3. **Datu bat editatu:** aldatu `datos.json` fitxategiko kontaktu
   baten `horario` eremua, exekutatu berriro eta egiaztatu aldaketa.
   Gero desegin aldaketa.
4. **Kontaktu berri bat sortu:** kopiatu bloke bat, aldatu bere `id`,
   `nombre` eta `palabrasClave`, eta aurkitu gako-hitz horrekin
   bilatuz.
5. **Executable bakarti:** konpilatu, kopiatu executablea soilik beste
   karpeta batera `datos/` gabe, eta exekutatu: txertatutako datuekin
   funtzionatu behar du. Azaldu zergatik.
6. **JSON beste tresna baterako:** gorde `--listar --json` fitxategi
   batean eta ireki Pythonekin (`json.load`), kontaktuak zenbatuz.
7. **Bi hizkuntza, diseinu bat:** ireki `Program.cs` eta
   `PaginasAmarillasLuarca.java` eta aurkitu bietan: normalizazioa,
   bilaketa eta autotesta. Zer den berdina eta zer aldatzen den?
8. **Azken autotesta zabaldu:** gehitu egiaztapen berri bat (adibidez
   `--id maria-bueno-redruello`) Javan **eta** .NETen, eta exekutatu
   `scripts/probar.sh`.

## 8. Arazo ohikoak

| Sintoma | Balizko kausa | Konponbidea |
|---|---|---|
| «Sin resultados» bilatzean | Hitza ez dago inongo eremutan antzekorik ere | Saiatu `--listar` eta kopiatu hitz bat hortik |
| .NET ez abiarazten makina batean | .NET 8+ runtimea falta da | Instalatu .NET 8 edo berriagoa (edo birkonpilatu dagoen SDKarekin) |
| `javac` ez aurkitu | JDK falta da | Instalatu JDK 17+ bat (`sudo apt install default-jdk`) |
| Datu «zaharrekin» editatu ondoren | Beste karpeta bateko kopia exekutatzen ari zara | Begiratu «Fuente de datos» lerroa zerrendatzean |
| JSONa hautsita editatu ondoren | Koma gehiegi edo komatxo itxi gabe | Konparatu `git diff datos/datos.json`-rekin eta zuzendu |

## 9. Aurrera jarraitzeko

- Errepikatu programa beste udaletxe baterako: aldatu soilik
  `datos.json` (horrexegatik bereizten dira datuak eta kodea).
- Gehitu interfaze grafiko bat (Swing/JavaFX Linuxen,
  WPF/WinForms Windowsen) bilaketa-klase bera berrerabiliz.
- Argitaratu bertsio berriak *Release* gisa ZIParekin eta mantendu
  GitHub ⇄ GitLab ispilua funtzionatzen (ikus
  `scripts/mirror_sync.sh`).

---
*Hezkuntza-proiektu independentea. Datu publikoak: valdes.es
(kontaktua, organigrama eta udal-korporazioa), 2026-12-12an
egiaztatuak. MIT lizentzia.*
