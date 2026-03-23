# TAM Tunnel

A production-ready Android VPN client application for Xray/V2Ray configurations.

## Features

- **Server Management**: Add configs manually, from clipboard, URL, file, QR code, or subscription
- **Protocols**: VLESS, VMESS, Trojan, Shadowsocks (Reality, gRPC, WebSocket, HTTP2, TCP)
- **Subscription**: Base64, JSON, Clash, sing-box formats with auto-update
- **Connection**: Android VpnService with Xray-core
- **Ping/Latency**: TCP ping for all servers
- **Traffic**: Upload/download speed and total usage
- **Logs**: Connection and Xray logs
- **DNS**: Custom DNS support
- **Split Tunneling**: App-level routing (bypass apps)
- **UI**: Material 3, Jetpack Compose, Dark/Light mode

## Setup

### 1. Open in Android Studio

Open this project in Android Studio (Hedgehog or newer). It will sync Gradle and download dependencies.

### 2. Xray-core Binary

Place the Xray-core binary in `app/src/main/assets/xray/`:

1. Download from https://github.com/XTLS/Xray-core/releases
2. For Android ARM64: Use or build the android-arm64 binary
3. Rename to `xray` and place in `app/src/main/assets/xray/xray`

See `app/src/main/assets/xray/README.md` for detailed instructions.

### 3. Build

```bash
./gradlew assembleDebug
```

Or use Android Studio: Build → Make Project

## Project Structure

```
app/
├── src/main/
│   ├── java/com/tamtunnel/app/
│   │   ├── config/          # Config parsing (VLESS, VMESS, etc.)
│   │   ├── database/        # Room entities and DAOs
│   │   ├── di/              # Hilt dependency injection
│   │   ├── repository/      # Data repositories
│   │   ├── subscription/    # Subscription parser
│   │   ├── ui/              # Compose screens and ViewModels
│   │   ├── utils/           # Preferences, Ping, Traffic
│   │   ├── vpn/             # VpnService, ConnectionManager
│   │   └── xray/             # Config generator, Process manager
│   ├── res/
│   └── assets/xray/         # Place xray binary here
```

## Architecture

- **MVVM + Clean Architecture**
- **Hilt** for dependency injection
- **Room** for local database
- **Jetpack Compose** for UI
- **Kotlin Coroutines & Flow** for async

## Support

- Channel: [t.me/TAMtunnel](https://t.me/TAMtunnel)
- Bot: [t.me/TAMtunnel_bot](https://t.me/TAMtunnel_bot)

## License

MIT
