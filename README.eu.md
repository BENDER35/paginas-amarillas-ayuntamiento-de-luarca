# 📒 Luarcako Udaletxearen Orri Horiak

> 🇪🇸 [Español](README.md) · 🇬🇧 [English](README.en.md) · 🇪🇺 **Euskara** · 🌍 [Bable / Asturianu](README.ast.md)

**Valdéseko Udaletxearen (Luarca, Asturias) kontaktu-datuak eta
erreferentziazko pertsonak bilatzeko** programa, internetik gabe.
Telefono orokorra, udalaren posta elektronikoa, egoitza elektronikoa,
2023-2027 korporazioko zinegotziak eta udal-zerbitzuak — bakoitza bere
arduradun politikoarekin — biltzen ditu.

![MIT lizentzia](https://img.shields.io/badge/lizentzia-MIT-green)
![Java](https://img.shields.io/badge/Java-17%2B-orange)
![.NET](https://img.shields.io/badge/.NET-8%2B-blueviolet)

## ✨ Zer dakar

- **Linux bertsioa Javan** (`java/`) — fitxategi bakarra, mendekotasunik gabe.
- **Windows bertsioa .NET 8n** (`dotnet/`) — plataforma anitzeko .NET kodea.
- **Benetako datu publikoak** (`datos/datos.json`, 30 kontaktu), 2026-12-12an
  [www.valdes.es](https://www.valdes.es/contacto) webgunean egiaztatuak:
  telefonoa **985 640 085**, posta **buzon@ayto-valdes.net**,
  Plaza Alfonso X el Sabio, 33700 Luarca.
- **Maiuskula eta azentuak alde batera uzten dituen** bilaketa
  (`oscar` idatzi arren Óscar aurkitzen du) eta area, kargu eta
  udal-taldearen araberako iragazkiak.
- Testu arrunta edo **JSON** irteera (`--json`), modu interaktiboa eta
  barneko autotesta (`--probar`).
- Gida didaktikoa 🇪🇸 gaztelaniaz, 🇬🇧 ingelesez, 🇪🇺 euskaraz eta
  🌍 asturianoz (bable) `docs/` karpetan.

> ℹ️ **Datuen zintzotasun-ohara:** argitaratu gabeko telefono edo posta
> pertsonalak ez dira inoiz asmatzen. Zerbitzu edo pertsona jakin batek
> zuzeneko kontaktu publikorik ez badu, fitxak udalaren telefono eta
> posta orokorrak erakusten ditu eta harekin konektatzea eskatzea
> gomendatzen du. Ardurei buruzko informazioa udal-organigramatik dator
> (Alkatearen 3/2026 Ebazpena); valdes.es aldatzen bada, `datos.json`
> editatu besterik ez dago.

## 🚀 Hasiera azkarra

### 🐧 Linux (Java)

JDK 17 edo berriagoa behar du.

```bash
cd java
bash build-linux.sh
./paginas-amarillas-luarca --listar
./paginas-amarillas-luarca --buscar alcalde
./paginas-amarillas-luarca --area hacienda
./paginas-amarillas-luarca --grupo popular
./paginas-amarillas-luarca --probar        # autotesta
./paginas-amarillas-luarca                 # modu interaktiboa
```

Eskuz, scriptik gabe:

```bash
javac -encoding UTF-8 -d build PaginasAmarillasLuarca.java DatosEmergencia.java
java -cp build PaginasAmarillasLuarca --buscar gil
```

### 🪟 Windows (.NET 8)

Konpilatzeko [.NET SDK 8+](https://dotnet.microsoft.com/download/dotnet/8.0)
behar du (exekutatzeko .NET 8+ runtimea nahikoa da).

Egin klik bikoitza `dotnet\build-windows.bat` fitxategian, edo terminalean:

```bat
dotnet publish dotnet\PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --area hacienda
publish\PaginasAmarillasAytoLuarca.exe --probar
```

Bi bertsioek honako hauek ere onartzen dituzte: `--cargo`, `--id <id>`,
`--help`, bilaketa librea (`programa hacienda`) eta `--json`
(`--buscar gil --json` JSON balioduna itzultzen du). Agindu-izenak
espainolez mantentzen dira bi buildetan nahita: `--probar`
autotestak eta dokumentazioak erabiltzen dituztenak dira
(buscar=bilatu, área=area, grupo=taldea, cargo=kargua,
listar=zerrendatu, salir=irten).

## 📝 Datuak editatzen

Dena [`datos/datos.json`](datos/datos.json) fitxategian dago: kontaktu
bakoitza objektu bat da, `id`, `nombre`, `tipo`, `cargo`, `area`,
`grupo`, `telefono`, `email`, `direccion`, `web`, `horario`, `notas` eta
`palabrasClave` eremuekin (aurkitzeko errazak egiten dituzten gako-hitz
gehigarriak). Fitxategi hori editatzea nahikoa da programak aldaketak
erabiltzeko; txertatutako larrialdiko kopia ere eguneratzeko:

```bash
python3 tools/generar_datos_emergencia.py
```

Beste datu-fitxategi bat adieraz dezakezu `PAGINAS_LUARCA_JSON`
ingurune-aldagaiarekin. Datu-fitxategirik gabe, bi programak
txertatutako kopiara jotzen dute (30 kontaktu).

## ✅ Probak

```bash
bash scripts/probar.sh
```

Bi bertsioak konpilatzen eta probatzen ditu: alkatea aurkitzea,
azenturik gabeko bilaketa (`oscar`, `gil`), Ogasun zerbitzua (Hacienda),
Talde Popularra, area/talde iragazkiak, emaitzarik gabeko bilaketa eta
985 640 085 telefono orokorra. v1.0.0 bertsioan: **denak gaindituak
Javan eta .NETen** (ikus `RESULTADO_PRUEBAS.md`, gaztelaniaz).

## 🔀 Biltegia eta ispilu (GitHub ⇄ GitLab)

- GitHub: https://github.com/BENDER35/paginas-amarillas-ayuntamiento-de-luarca
- GitLab (ispilua): https://gitlab.com/BENDER_5000/paginas-amarillas-ayuntamiento-de-luarca

Ispilua **automatikoa eta norabide bikoa** da:

1. GitHuberako push bakoitza GitLabera ispilatzen da (`git push --mirror`)
   `.github/workflows/mirror-a-gitlab.yml` lan-fluxuaren bidez.
2. GitLaberako push bakoitza (`main` edo etiketak) GitHubera ispilatzen da
   `.gitlab-ci.yml` fitxategiko `mirror-a-github` lanaren bidez.
3. Segurtasun-sare gisa, GitHub Actionseko lan programatu batek
   (`.github/workflows/espejo-gitlab-a-github-programado.yml`, 15 minuturo)
   GitLaben bakarrik dagoen aurrerapen oro GitHubera ispilatzen du
   (GitLab CIren minutuen kuota agortu bada erabilgarria; aurrerapen
   *fast-forward*ak soilik bultzatzen ditu eta adar dibergenteak
   ukitu gabe uzten ditu).
4. Eskuzko erreskatea tokikoan: `bash scripts/mirror_sync.sh`.

Erreferentziak bultzatzeak ez du commit berririk sortzen, beraz bi
noranzkoak begiztarik gabe finkatzen dira: bigarren iritsiak SHA berak
aurkitzen ditu.

## 📦 Deskargak (ZIP bertsioa)

Argitaratutako bertsio bakoitzak
**`paginas-amarillas-ayuntamiento-de-luarca-vX.Y.Z.zip`** dakar
(Java + .NET iturriak, datuak, dokumentazioa eta scriptak) GitHubeko eta
GitLabeko *Release*etan. Deskonprimitu eta jarraitu goiko «Hasiera
azkarra».

## 📚 Dokumentazioa

- 🇪🇸 [Gida didaktikoa (gaztelania)](docs/GUIA_DIDACTICA_ES.md)
- 🇬🇧 [Didactic guide (English)](docs/GUIA_DIDACTICA_EN.md)
- 🇪🇺 [Gida didaktikoa (euskara)](docs/GUIA_DIDACTICA_EU.md)
- 🌍 [Gida asturianoz / bablez](docs/GUIA_DIDACTICA_AST.md)
- 🪟 [Windows (.NET)](dotnet/README-WINDOWS.md)

## ⚖️ Lizentzia eta iturriak

MIT — ikus [`LICENSE`](LICENSE). 2026-12-12an
[valdes.es](https://www.valdes.es) webgunean egiaztatutako datu
publikoak: [kontaktua](https://www.valdes.es/contacto),
[organigrama](https://www.valdes.es/organigrama) eta
[osoko bilkura eta udal-korporazioa](https://www.valdes.es/pleno-y-corporacion-municipal).
Hezkuntza-proiektu independentea da; datu zehatz bati buruzko zalantzarik
izanez gero, udal-webguneko informazioa da nagusi.

---

## Lege-oharra

- **Izaki ez-ofiziala:** Proiektu hau herritarren ekimen informatiboa da, eta ez du loturarik datuak biltzen diren administrazio, erakunde edo enpresarekin. Ez da arreta edo tramiteetarako bide ofizial bat.
- **Egiazintasuna eta eguneratzea:** Datuak iturri publiko eta ofizialetatik datoz, hala adierazita dagoenean, baina akatsak izan ditzakete edo eguneratu gabe gelditu daitezke aurretiko abisurik gabe. Egiaztatu informazioa beti iturri ofizialean, erabilera ofizial edo garrantzitsuren aurretik.
- **Datu pertsonalak:** Harremanetarako datu publikoak bakarrik sartzen dira (kargu publikoak, zentralitako eta zerbitzuetako telefonoak, eta erakunde-webguneak). Kaltetutako pertsona bazara eta zure datuen zuzenketa, eguneratzea edo ezabatzea eskatu nahi baduzu, ireki *issue* bat biltegi honetan edo jarri harremanetan proiektuaren titularrarekin. Tratamendua (EB) 2016/679 Erregelamenduaren (DBEO/GDPR) eta 3/2018 Lege Organikoaren (LOPDGDD) arabera egiten da.
- **Jabetza intelektuala eta berrerabilpena:** Kodea `LICENSE` fitxategian adierazitako lizentziaren babesean banatzen da, halakorik badago. Hirugarrenen datuak eta edukiak dagozkien titularrenak dira, eta iturri bakoitzak argitaratutako baldintzak errespetatuz berrerabili behar dira (adibidez, open data baldintzak edo ODbL lizentzia, hala dagokionean).
- **Erantzukizuna:** Egilea ez da informazioaren erabileraz, horretan oinarritutako erabakietatik sortutako kalteez, ezta estekatutako guneetako edukiez ere erantzule egiten. Proiektu hau erabiltzeak lege-oharra onartzea dakar.
- **Larrialdiak eta curriculumak bidaltzea:** Ez erabili direktorio honetako telefonoak, helbide elektronikoak ezta helbideak ere larrialdietarako edo erakunderen edo enpresaren giza baliabideen sailera zure curriculuma bidaltzeko. Larrialdi-kasu batean deitu 112 zenbakira edo jarri harremanetan zuzenean dagokion zerbitzu ofizialarekin, eta zure curriculuma bidaltzeko erabili erakunde edo enpresa bakoitzaren lan-kanal ofizialak bakarrik. Proiektu hau informazio-direktorio bat baino ez da, eta ez da arreta, izapide edo langileen hautaketarako bide ofizial bat.

<!-- email-linkedin-v1.1.0 -->
## Posta elektronikoaren eta LinkedInen bidezko bilaketa (v1.1.0, 2026-12-13)

Serie honetako datu-base guztiek posta elektronikoaren eta LinkedIn kontuaren bidezko bilaketa onartzen dute. Mendekotasunik gabeko tresna komun:

```bash
python3 buscar_contactos.py --email testua
python3 buscar_contactos.py --linkedin enpresa
python3 buscar_contactos.py --con-email
python3 buscar_contactos.py --con-linkedin
```

`email_verificacion` zutabeak posta bakoitzaren egoera erakusten du (`ok_mx`, `sintaxis_ok_sin_mx`, `sintaxis_invalida`, `sin_correo_publicado`) eta `linkedin` zutabeak egiaztatutako enpresa orria dauka existitzen bada. Xehetasunak: `VERIFICACION_EMAIL_LINKEDIN_2026-12-13.md`.
