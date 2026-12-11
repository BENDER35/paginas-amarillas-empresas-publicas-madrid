#!/usr/bin/env bash
# Compila ambas versiones, las prueba y crea la release en ZIP:
#   dist/paginas-amarillas-empresas-publicas-madrid-v1.0.0.zip (+ .sha256)
set -euo pipefail
cd "$(dirname "$0")/.."
VERSION="${VERSION:-1.0.0}"
NOMBRE="paginas-amarillas-empresas-publicas-madrid-v${VERSION}"
ETAPA="dist/${NOMBRE}"
rm -rf "${ETAPA}"
mkdir -p "${ETAPA}/ejecutables/java-linux" "${ETAPA}/ejecutables/windows"

echo "==> Java (mvn package + tests)"
( cd java && mvn -B -q package )
cp java/target/paginas-amarillas-empresas-publicas-madrid-*-jar-with-dependencies.jar \
   "${ETAPA}/ejecutables/java-linux/"
echo "==> Prueba Java"
java -jar "${ETAPA}/ejecutables/java-linux/"paginas-amarillas-empresas-publicas-madrid-*-jar-with-dependencies.jar --self-test

echo "==> .NET CLI (prueba)"
dotnet run --project dotnet/PaginasAmarillas.Cli -c Release -- --self-test

echo "==> Windows .NET (publish win-x64 autocontenido, un solo .exe)"
dotnet publish dotnet/PaginasAmarillas.Windows -c Release -r win-x64 --self-contained true \
  -p:PublishSingleFile=true -o "${ETAPA}/ejecutables/windows"

echo "==> Código fuente, datos y documentación (sin .git ni artefactos de compilación)"
mkdir -p "${ETAPA}/codigo-fuente"
cp -r data docs tools scripts "${ETAPA}/codigo-fuente/" 2>/dev/null || true
cp -r java/src java/pom.xml "${ETAPA}/codigo-fuente/java-fuente/" 2>/dev/null || mkdir -p "${ETAPA}/codigo-fuente/java-fuente"
# copia limpia de java/ y dotnet/ sin target/bin/obj
for d in java dotnet; do
  mkdir -p "${ETAPA}/codigo-fuente/${d}"
  ( cd "$d" && find . -type d \( -name target -o -name bin -o -name obj \) -prune -o -type f -print ) | \
    while read -r f; do mkdir -p "${ETAPA}/codigo-fuente/${d}/$(dirname "$f")"; cp "$d/$f" "${ETAPA}/codigo-fuente/${d}/$f"; done
done
cp README.md CHANGELOG.md LICENSE "${ETAPA}/"
# Los ejecutables también encuentran los datos junto a ellos
mkdir -p "${ETAPA}/ejecutables/java-linux/data" "${ETAPA}/ejecutables/windows/data"
cp data/empresas_publicas_madrid.csv data/empresas_publicas_madrid.json "${ETAPA}/ejecutables/java-linux/data/"
cp data/empresas_publicas_madrid.csv data/empresas_publicas_madrid.json "${ETAPA}/ejecutables/windows/data/"

echo "==> ZIP"
( cd dist && rm -f "${NOMBRE}.zip" "${NOMBRE}.zip.sha256" && zip -rq "${NOMBRE}.zip" "${NOMBRE}" && sha256sum "${NOMBRE}.zip" > "${NOMBRE}.zip.sha256" )
ls -lh "dist/${NOMBRE}.zip"
echo "OK: dist/${NOMBRE}.zip"
