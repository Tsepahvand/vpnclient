#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
JNICALL_DIR="$ROOT_DIR/app/src/main/jniLibs"
TMP_DIR="$ROOT_DIR/.tmp/xray-download"

ABIS=("arm64-v8a" "armeabi-v7a" "x86_64")

asset_for_abi() {
  local abi="$1"
  case "$abi" in
    arm64-v8a) echo "Xray-android-arm64-v8a.zip" ;;
    x86_64) echo "Xray-android-amd64.zip" ;;
    armeabi-v7a)
      # Upstream currently does not publish android arm32; fallback to linux arm32-v7a.
      echo "Xray-linux-arm32-v7a.zip"
      ;;
    *)
      return 1
      ;;
  esac
}

mkdir -p "$TMP_DIR"
mkdir -p "$JNICALL_DIR"

if ! command -v curl >/dev/null 2>&1; then
  echo "curl is required" >&2
  exit 1
fi

if ! command -v unzip >/dev/null 2>&1; then
  echo "unzip is required" >&2
  exit 1
fi

LATEST_TAG="$(curl -fsSL https://api.github.com/repos/XTLS/Xray-core/releases/latest | sed -n 's/.*"tag_name":[[:space:]]*"\([^"]*\)".*/\1/p' | head -n 1)"
if [[ -z "$LATEST_TAG" ]]; then
  echo "Could not detect latest Xray release tag" >&2
  exit 1
fi

echo "Using Xray release: $LATEST_TAG"

for ABI in "${ABIS[@]}"; do
  ZIP_NAME="$(asset_for_abi "$ABI")"
  URL="https://github.com/XTLS/Xray-core/releases/download/${LATEST_TAG}/${ZIP_NAME}"
  ABI_TMP="$TMP_DIR/$ABI"
  DEST_DIR="$JNICALL_DIR/$ABI"
  DEST_FILE="$DEST_DIR/libxray.so"

  mkdir -p "$ABI_TMP" "$DEST_DIR"
  rm -f "$ABI_TMP/$ZIP_NAME" "$ABI_TMP/xray"

  echo "Downloading $ZIP_NAME for ABI $ABI"
  curl -fL "$URL" -o "$ABI_TMP/$ZIP_NAME"

  unzip -o -q "$ABI_TMP/$ZIP_NAME" -d "$ABI_TMP"

  if [[ ! -f "$ABI_TMP/xray" ]]; then
    echo "xray binary not found inside $ZIP_NAME" >&2
    exit 1
  fi

  cp "$ABI_TMP/xray" "$DEST_FILE"
  chmod 755 "$DEST_FILE"
  echo "Installed $DEST_FILE"
done

echo "Done. Xray binaries installed for: ${ABIS[*]}"
