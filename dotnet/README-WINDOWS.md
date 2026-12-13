# Windows (.NET) — Páginas Amarillas del Ayuntamiento de Luarca

> 🇪🇸 Español · 🇬🇧 [English](../README.en.md) · 🇪🇺 [Euskara](../README.eu.md) · 🌍 [Bable / Asturianu](../README.ast.md)

## Qué es

Versión para **Windows** del programa «Páginas Amarillas del Ayuntamiento
de Luarca»: permite buscar los datos de contacto y las personas de
referencia del Ayuntamiento de Valdés (Luarca, Asturias) sin conexión
a internet, desde la terminal.

## Requisitos

- **.NET SDK 8 o superior** para compilar (https://dotnet.microsoft.com/download/dotnet/8.0),
  o solo el **runtime** de .NET 8 si ya te dan el ejecutable compilado.
- Windows 10/11 (funciona igual en Linux/macOS si tienes .NET, porque es
  código .NET multiplataforma; se compila igual con `dotnet build`).

## Compilar

Doble clic en **`build-windows.bat`**, o en una terminal:

```bat
dotnet publish PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
```

## Ejecutar

```bat
publish\PaginasAmarillasAytoLuarca.exe --listar
publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
publish\PaginasAmarillasAytoLuarca.exe --area hacienda
publish\PaginasAmarillasAytoLuarca.exe --grupo popular
publish\PaginasAmarillasAytoLuarca.exe --probar
publish\PaginasAmarillasAytoLuarca.exe            :: modo interactivo
```

- La búsqueda ignora mayúsculas y acentos: `oscar` encuentra a Óscar.
- Añade `--json` para obtener la salida en JSON (`--buscar gil --json`).
- Los datos viven en `..\datos\datos.json`; si no se encuentra el archivo,
  se usan los datos incrustados de emergencia (`DatosEmergencia.cs`).
  Puedes forzar otra ruta con la variable `PAGINAS_LUARCA_JSON`.

## Editar los datos

Edita `datos/datos.json` (Bloc de notas o cualquier editor). Si quieres
actualizar también la copia incrustada, ejecuta con Python 3:

```bat
python tools\generar_datos_emergencia.py
```

---

## Aviso legal

- **Carácter no oficial:** Este proyecto es una iniciativa ciudadana e informativa, sin vinculación con la administración, organismo o empresa cuyos datos se recopilan. No es un canal oficial de atención ni de tramitación.
- **Veracidad y actualización:** Los datos proceden de fuentes públicas y oficiales cuando así se indica, pero pueden contener errores o quedar desactualizados sin previo aviso. Verifica siempre la información en la fuente oficial antes de cualquier uso oficial o relevante.
- **Datos personales:** Solo se incluyen datos de contacto públicos (cargos, teléfonos de centralita/servicios y webs institucionales). Si eres una persona afectada y quieres solicitar la corrección, actualización o eliminación de tus datos, abre un *issue* en este repositorio o contacta con la persona titular del proyecto. El tratamiento se realiza conforme al Reglamento (UE) 2016/679 (RGPD) y la Ley Orgánica 3/2018 (LOPDGDD).
- **Propiedad intelectual y reutilización:** El código se distribuye bajo la licencia indicada en `LICENSE`, si existe. Los datos y contenidos de terceros pertenecen a sus respectivos titulares y deben reutilizarse respetando las condiciones publicadas por cada fuente (por ejemplo, términos de *open data* o licencia ODbL cuando proceda).
- **Responsabilidad:** La persona autora no responde del uso que se haga de la información ni de los daños derivados de decisiones tomadas basándose en ella, ni de los contenidos de los sitios enlazados. El uso de este proyecto implica aceptar este aviso.
- **Emergencias y envío de currículums:** No utilices los teléfonos, correos electrónicos ni direcciones de este directorio para casos de emergencia ni para enviar tu currículum al departamento de recursos humanos de ningún organismo o empresa. En caso de emergencia llama al 112 o contacta directamente con el servicio oficial correspondiente, y para enviar tu currículum utiliza únicamente los canales oficiales de empleo de cada organismo o empresa. Este proyecto es solo un directorio informativo y no es un canal oficial de atención, tramitación ni selección de personal.
