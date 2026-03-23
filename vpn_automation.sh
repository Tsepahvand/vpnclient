#!/usr/bin/env bash
set -u

APP_ID="com.tamtunnel.app"
APK_PATH="/Users/taha/code/cursor_f/vpnclient/app/build/outputs/apk/debug/app-debug.apk"
WORKDIR="/Users/taha/code/cursor_f/vpnclient"
AUTOTEST_PATH="/Users/taha/code/cursor_f/vpnclient/autotest"
CONFIG_PATH="/Users/taha/code/cursor_f/vpnclient/autotest_config.json"
LOG_DIR="/Users/taha/code/cursor_f/vpnclient/automation-logs"
MAX_ATTEMPTS="${MAX_ATTEMPTS:-4}"

mkdir -p "$LOG_DIR"

ts() { date "+%Y-%m-%d %H:%M:%S"; }
log() { echo "[$(ts)] $*"; }

run_cmd() {
  log "CMD: $*"
  eval "$@"
  local ec=$?
  log "EXIT($ec): $*"
  return $ec
}

detect_device() {
  DEVICE_ID="$(adb devices | awk 'NR>1 && $2=="device" {print $1; exit}')"
  if [[ -z "${DEVICE_ID:-}" ]]; then
    log "No connected ADB device found."
    return 1
  fi
  log "Device detected: $DEVICE_ID"
  return 0
}

build_and_install() {
  run_cmd "cd \"$WORKDIR\" && ./gradlew :app:assembleDebug" || return 1
  run_cmd "adb -s \"$DEVICE_ID\" install -r \"$APK_PATH\"" || return 1
  return 0
}

push_config_if_exists() {
  if [[ -f "$CONFIG_PATH" ]]; then
    run_cmd "adb -s \"$DEVICE_ID\" shell run-as $APP_ID mkdir -p files/autotest" || true
    run_cmd "cat \"$CONFIG_PATH\" | adb -s \"$DEVICE_ID\" shell run-as $APP_ID sh -c 'cat > files/autotest/current_config.json'" || true
    log "Config pushed (if permissions allowed): $CONFIG_PATH"
  else
    log "No external config file found at $CONFIG_PATH (skipped)."
  fi
}

prepare_binary() {
  run_cmd "adb -s \"$DEVICE_ID\" shell run-as $APP_ID ls -l files/xray" || true
  run_cmd "adb -s \"$DEVICE_ID\" shell run-as $APP_ID chmod 755 files/xray/xray" || true
  run_cmd "adb -s \"$DEVICE_ID\" shell run-as $APP_ID ls -l files/xray" || true
}

collect_build_info() {
  local out="$LOG_DIR/build-info-$(date +%Y%m%d-%H%M%S).txt"
  run_cmd "adb -s \"$DEVICE_ID\" shell dumpsys package $APP_ID | grep -E \"versionName|versionCode|firstInstallTime|lastUpdateTime\" > \"$out\"" || true
  log "Build info saved: $out"
}

attempt_connect() {
  local attempt="$1"
  local prefix="$LOG_DIR/attempt-${attempt}-$(date +%Y%m%d-%H%M%S)"
  local logcat_file="${prefix}.logcat.txt"
  local test_file="${prefix}.autotest.txt"

  run_cmd "adb -s \"$DEVICE_ID\" logcat -c" || true
  log "Starting logcat capture: $logcat_file"
  adb -s "$DEVICE_ID" logcat -v time > "$logcat_file" 2>&1 &
  local logcat_pid=$!

  log "Running autotest attempt #$attempt"
  run_cmd "\"$AUTOTEST_PATH\" > \"$test_file\" 2>&1"
  local test_ec=$?

  sleep 1
  kill "$logcat_pid" >/dev/null 2>&1 || true
  wait "$logcat_pid" 2>/dev/null || true
  log "Autotest output saved: $test_file"

  if grep -n "CONNECTED" "$test_file" >/dev/null 2>&1; then
    log "VPN CONNECTED on attempt #$attempt"
    return 0
  fi

  if grep -E -n "Permission denied|cannot run program|xray binary" "$test_file" "$logcat_file" >/dev/null 2>&1; then
    log "Detected binary permission/runtime issue on attempt #$attempt"
    prepare_binary
  fi

  if grep -E -n "Invalid config|config|parse|JSON|Xray binary not found" "$test_file" "$logcat_file" >/dev/null 2>&1; then
    log "Detected possible config/runtime setup issue on attempt #$attempt"
    push_config_if_exists
  fi

  log "Attempt #$attempt failed (exit=$test_ec)"
  return 1
}

main() {
  log "=== TAM Tunnel VPN automation started ==="
  detect_device || exit 1

  run_cmd "chmod +x \"$AUTOTEST_PATH\"" || exit 1
  build_and_install || exit 1
  push_config_if_exists
  prepare_binary
  collect_build_info

  local success=0
  local i=1
  while [[ $i -le $MAX_ATTEMPTS ]]; do
    if attempt_connect "$i"; then
      success=1
      break
    fi
    # Rebuild/redeploy between attempts in case code-level fixes were applied.
    build_and_install || true
    i=$((i + 1))
  done

  if [[ $success -eq 1 ]]; then
    log "FINAL STATUS: CONNECTED"
    exit 0
  fi

  log "FINAL STATUS: FAILED"
  log "Check logs in: $LOG_DIR"
  exit 2
}

main "$@"
