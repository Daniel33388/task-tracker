#!/usr/bin/env bash
set -euo pipefail

OUT_DIR="out"

if [ ! -d "$OUT_DIR" ]; then
  echo "Error: '$OUT_DIR/' not found. Run ./compile.sh first."
  exit 1
fi

java -cp "$OUT_DIR" Main "$@"
