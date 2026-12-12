#!/usr/bin/env bash
# Prueba de funcionamiento de ambas versiones (Java/Linux y .NET/Windows-en-Linux).
# Uso:  bash scripts/probar.sh
set -u
cd "$(dirname "$0")/.." || exit 1
FALLOS=0

echo "=== 1) Compilar y probar la versión Java (Linux) ==="
mkdir -p java/build
if javac -encoding UTF-8 -d java/build java/PaginasAmarillasLuarca.java java/DatosEmergencia.java; then
  java -cp java/build PaginasAmarillasLuarca --probar || FALLOS=1
  java -cp java/build PaginasAmarillasLuarca --buscar alcalde >/dev/null || FALLOS=1
  java -cp java/build PaginasAmarillasLuarca --buscar "zz-no-existe-9999" | grep -qi "sin resultados" || FALLOS=1
  echo "--- interactivo (buscar gil / salir) ---"
  printf 'buscar gil\nsalir\n' | java -cp java/build PaginasAmarillasLuarca | head -20
else
  echo "FALLO: javac no compiló"; FALLOS=1
fi

echo
echo "=== 2) Compilar y probar la versión .NET (Windows) ==="
if command -v dotnet >/dev/null 2>&1; then
  if dotnet build dotnet/PaginasAmarillasAytoLuarca/PaginasAmarillasAytoLuarca.csproj --nologo -v q; then
    dotnet run --project dotnet/PaginasAmarillasAytoLuarca/PaginasAmarillasAytoLuarca.csproj --no-build -- --probar || FALLOS=1
    dotnet run --project dotnet/PaginasAmarillasAytoLuarca/PaginasAmarillasAytoLuarca.csproj --no-build -- --buscar hacienda >/dev/null || FALLOS=1
  else
    echo "FALLO: dotnet build no compiló"; FALLOS=1
  fi
else
  echo "AVISO: dotnet no está instalado; se omite la prueba .NET (en Windows se compila con build-windows.bat)"
fi

echo
if [ "$FALLOS" -eq 0 ]; then
  echo "RESULTADO GLOBAL: TODAS LAS PRUEBAS SUPERADAS"
else
  echo "RESULTADO GLOBAL: HAY FALLOS (revisa la salida anterior)"
fi
exit $FALLOS
