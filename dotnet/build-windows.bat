@echo off
REM ============================================================
REM  Paginas Amarillas del Ayuntamiento de Luarca (Windows / .NET)
REM  Compila la version .NET 8. Requiere el SDK de .NET 8 o superior:
REM  https://dotnet.microsoft.com/es-es/download/dotnet/8.0
REM ============================================================
cd /d "%~dp0"
echo Compilando PaginasAmarillasAytoLuarca (.NET 8, Release)...
dotnet publish PaginasAmarillasAytoLuarca\PaginasAmarillasAytoLuarca.csproj -c Release -o publish
if errorlevel 1 (
  echo.
  echo ERROR: la compilacion fallo. Revise que tiene instalado el SDK de .NET 8+.
  pause
  exit /b 1
)
echo.
echo Compilado correctamente.
echo Ejecutable:  publish\PaginasAmarillasAytoLuarca.exe
echo Prueba rapida:
echo   publish\PaginasAmarillasAytoLuarca.exe --buscar alcalde
echo.
pause
