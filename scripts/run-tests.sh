#!/bin/bash

# Script para ejecutar pruebas
echo "=== EJECUTANDO PRUEBAS ==="

PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
CLASSES_DIR="$PROJECT_DIR/build/classes"

# Compilar si no existe el directorio de clases
if [ ! -d "$CLASSES_DIR" ] || [ -z "$(ls -A "$CLASSES_DIR")" ]; then
    echo "Compilando primero..."
    ./scripts/compile.sh
fi

echo "Ejecutando pruebas..."
java -cp "$CLASSES_DIR" com.osb.utils.test.NumberMultiplierTest

# Guardar resultado
TEST_RESULT=$?

if [ $TEST_RESULT -eq 0 ]; then
    echo -e "\n✅ TODAS LAS PRUEBAS PASARON"
    exit 0
else
    echo -e "\n❌ ALGUNAS PRUEBAS FALLARON"
    exit 1
fi