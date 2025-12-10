#!/bin/bash

# Script de compilación para proyecto Java OSB
echo "=== COMPILANDO PROYECTO OSB JAVA ==="

# Configurar variables
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
SRC_DIR="$PROJECT_DIR/src"
BUILD_DIR="$PROJECT_DIR/build"
CLASSES_DIR="$BUILD_DIR/classes"
JAR_DIR="$BUILD_DIR/jar"
LIB_DIR="$PROJECT_DIR/lib"

echo "Directorio del proyecto: $PROJECT_DIR"

# Crear directorios si no existen
mkdir -p "$CLASSES_DIR"
mkdir -p "$JAR_DIR"
mkdir -p "$LIB_DIR"

# Limpiar compilaciones anteriores
echo "Limpiando compilaciones anteriores..."
rm -rf "$CLASSES_DIR"/*

# Compilar código fuente
echo "Compilando código fuente..."
javac -d "$CLASSES_DIR" \
      -sourcepath "$SRC_DIR" \
      -Xlint:unchecked \
      $(find "$SRC_DIR" -name "*.java")

# Verificar si la compilación fue exitosa
if [ $? -eq 0 ]; then
    echo "✅ Compilación exitosa"
    echo "Clases compiladas en: $CLASSES_DIR"
    
    # Contar clases compiladas
    CLASS_COUNT=$(find "$CLASSES_DIR" -name "*.class" | wc -l)
    echo "Número de clases compiladas: $CLASS_COUNT"
else
    echo "❌ Error en la compilación"
    exit 1
fi