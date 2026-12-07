#!/bin/bash
cd "$(dirname "$0")/.."
rm -rf out
mkdir -p out/main out/test
javac -d out/main $(find java/src -name "*.java") || exit 1
javac -cp out/main -d out/test $(find java/test -name "*.java") || exit 1
case "$1" in
  test) java -cp out/main:out/test EjecutarPruebas ;;
  *)    java -cp out/main app.Main "${@}" ;;
esac
