#!/bin/bash

# Script completo de build
echo "=== BUILD COMPLETO DEL PROYECTO ==="

# Dar permisos de ejecución
chmod +x scripts/*.sh

# Paso 1: Compilar
echo -e "\n1. Compilando..."
./scripts/compile.sh

if [ $? -ne 0 ]; then
    echo "❌ Falló la compilación"
    exit 1
fi

# Paso 2: Ejecutar pruebas
echo -e "\n2. Ejecutando pruebas..."
./scripts/run-tests.sh

if [ $? -ne 0 ]; then
    echo "❌ Fallaron las pruebas"
    exit 1
fi

# Paso 3: Crear JAR
echo -e "\n3. Creando JAR..."
./scripts/create-jar.sh

if [ $? -ne 0 ]; then
    echo "❌ Falló la creación del JAR"
    exit 1
fi

echo -e "\n🎉 BUILD COMPLETADO EXITOSAMENTE"
echo "JAR disponible en: build/jar/OSB_NumberMultiplier.jar"