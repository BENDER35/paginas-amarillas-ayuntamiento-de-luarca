#!/usr/bin/env bash
# Crea el ZIP de release: fuentes + datos + docs + Java compilado (.jar)
# + ejecutable Windows (.NET, win-x64).
# Uso:  bash scripts/crear-release-zip.sh [version] [carpeta-destino]
#   version por defecto: v1.0.0
#   destino por defecto: ./dist/
set -eu
cd "$(dirname "$0")/.."
VERSION="${1:-v1.0.0}"
DEST="${2:-dist}"
NOMBRE="paginas-amarillas-ayuntamiento-de-luarca-$VERSION"
STAGE="$(mktemp -d)"
echo "Preparando $NOMBRE en $STAGE ..."
mkdir -p "$STAGE/$NOMBRE"

# Fuentes y documentación (sin .git ni artefactos)
git archive HEAD | tar -x -C "$STAGE/$NOMBRE" 2>/dev/null || {
  # Respaldo si no hay git disponible: copiar el árbol de trabajo
  tar --exclude=.git --exclude='*/bin' --exclude='*/obj' --exclude='java/build' \
      --exclude='dotnet/publish' --exclude=dist -cf - . | tar -x -C "$STAGE/$NOMBRE"
}

# Java (Linux): compilar un .jar ejecutable
mkdir -p "$STAGE/$NOMBRE/java/build"
javac -encoding UTF-8 -d "$STAGE/$NOMBRE/java/build" \
  "$STAGE/$NOMBRE/java/PaginasAmarillasLuarca.java" "$STAGE/$NOMBRE/java/DatosEmergencia.java"
printf 'Main-Class: PaginasAmarillasLuarca\n' > "$STAGE/$NOMBRE/java/build/MANIFEST.MF"
( cd "$STAGE/$NOMBRE/java/build" && jar cfm ../paginas-amarillas-luarca.jar MANIFEST.MF *.class )
cat > "$STAGE/$NOMBRE/java/paginas-amarillas-luarca" <<'EOF'
#!/usr/bin/env bash
DIR="$(cd "$(dirname "$0")" && pwd)"
export PAGINAS_LUARCA_JSON="${PAGINAS_LUARCA_JSON:-$DIR/../datos/datos.json}"
[ -f "$PAGINAS_LUARCA_JSON" ] || unset PAGINAS_LUARCA_JSON
if [ -f "$DIR/paginas-amarillas-luarca.jar" ]; then
  exec java -jar "$DIR/paginas-amarillas-luarca.jar" "$@"
else
  exec java -cp "$DIR/build" PaginasAmarillasLuarca "$@"
fi
EOF
chmod +x "$STAGE/$NOMBRE/java/paginas-amarillas-luarca"

# .NET (Windows): publicar win-x64 (requiere runtime .NET 8+ en destino;
# con RollForward también funciona con runtimes superiores)
if command -v dotnet >/dev/null 2>&1; then
  dotnet publish "$STAGE/$NOMBRE/dotnet/PaginasAmarillasAytoLuarca/PaginasAmarillasAytoLuarca.csproj" \
    -c Release -r win-x64 --self-contained false \
    -o "$STAGE/$NOMBRE/dotnet/publish" --nologo -v q
  echo "Windows: ejecutable en dotnet/publish/PaginasAmarillasAytoLuarca.exe"
else
  echo "AVISO: dotnet no encontrado; el ZIP no incluye el ejecutable de Windows (compila con dotnet/build-windows.bat)."
fi

mkdir -p "$DEST"
( cd "$STAGE" && zip -qr "$OLDPWD/$DEST/$NOMBRE.zip" "$NOMBRE" )
echo "ZIP creado: $DEST/$NOMBRE.zip"
unzip -l "$DEST/$NOMBRE.zip" | tail -5
rm -rf "$STAGE"
