#!/usr/bin/env bash
set -euo pipefail

SRC_DIR="src"
OUT_DIR="out"

echo "Compiling Task Tracker..."

SOURCES=$(find "$SRC_DIR" -name "*.java")

mkdir -p "$OUT_DIR"

javac --release 21 -sourcepath "$SRC_DIR" -d "$OUT_DIR" $SOURCES

echo "Compilation successful. Classes in '$OUT_DIR/'."
