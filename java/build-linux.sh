#!/usr/bin/env bash
# Compila la versión Java (Linux) y deja un ejecutable listo para usar.
# Requisitos: JDK 17 o superior (javac/java). Sin dependencias externas.
set -eu
cd "$(dirname "$0")"
mkdir -p build
javac -encoding UTF-8 -d build PaginasAmarillasLuarca.java DatosEmergencia.java
# El lanzador busca datos/datos.json en el proyecto y, si no lo encuentra,
# el programa usa los datos incrustados de emergencia.
cat > paginas-amarillas-luarca <<'EOF'
#!/usr/bin/env bash
DIR="$(cd "$(dirname "$0")" && pwd)"
export PAGINAS_LUARCA_JSON="${PAGINAS_LUARCA_JSON:-$DIR/../datos/datos.json}"
# Si el JSON externo no existe, el programa usará los datos incrustados.
[ -f "$PAGINAS_LUARCA_JSON" ] || unset PAGINAS_LUARCA_JSON
exec java -cp "$DIR/build" PaginasAmarillasLuarca "$@"
EOF
chmod +x paginas-amarillas-luarca
echo "Compilado. Prueba:  ./paginas-amarillas-luarca --buscar alcalde"
