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
