# Xray-core Binary

Place the Xray-core binary for Android in this directory.

## Setup Instructions

1. Download Xray-core from: https://github.com/XTLS/Xray-core/releases

2. For Android devices, you need the ARM binary. Options:
   - **arm64-v8a**: Use `Xray-android-arm64-v8a.zip` from releases (if available)
   - **armeabi-v7a**: Use `Xray-android-arm32-v7a.zip` (if available)
   - Build from source: `GOOS=android GOARCH=arm64 go build -o xray ./main`

3. Extract and rename the binary to `xray` (no extension)

4. Place the `xray` file in this directory: `app/src/main/assets/xray/xray`

5. The app will extract and run it at runtime.

## Alternative: Use libxray

Consider using pre-built Android libraries that bundle Xray-core:
- https://github.com/2dust/v2rayNG (reference implementation)
- Custom JNI wrapper with embedded core

## VPN Traffic Routing

For full VPN functionality, the app needs to route VPN tunnel traffic through the Xray proxy. This typically requires:
- **tun2socks**: Bridges TUN device to SOCKS proxy
- Or **Xray TUN inbound**: Xray can create TUN directly (requires fd passing)

The current implementation establishes the VPN and runs Xray as local SOCKS proxy. Integration with tun2socks or similar is needed for complete traffic routing.
