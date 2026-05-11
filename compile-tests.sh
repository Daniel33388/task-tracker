#!/usr/bin/env bash
set -euo pipefail

SRC_DIR="src"
TEST_DIR="test"
OUT_DIR="out"
OUT_TEST_DIR="out-test"

echo "Compiling sources..."
SOURCES=$(find "$SRC_DIR" -name "*.java")
mkdir -p "$OUT_DIR"
javac --release 21 -sourcepath "$SRC_DIR" -d "$OUT_DIR" $SOURCES

echo "Compiling tests..."
TEST_SOURCES=$(find "$TEST_DIR" -name "*.java")
mkdir -p "$OUT_TEST_DIR"
javac --release 21 -cp "$OUT_DIR" -d "$OUT_TEST_DIR" $TEST_SOURCES

echo "Done. Run tests with: ./run-tests.sh"
