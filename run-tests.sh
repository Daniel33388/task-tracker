#!/usr/bin/env bash
set -euo pipefail

OUT_DIR="out"
OUT_TEST_DIR="out-test"

if [ ! -d "$OUT_TEST_DIR" ]; then
  echo "Error: '$OUT_TEST_DIR/' not found. Run ./compile-tests.sh first."
  exit 1
fi

java -cp "$OUT_DIR:$OUT_TEST_DIR" TestRunner
