# Project Update Summary

## TAM Tunnel - Android VPN Client (Extended)

---

## New Features Added

### 1. QR Code Import
- Integrated ZXing + CameraX dependencies
- Added QR scan option in Servers screen dropdown menu
- Camera permission added to AndroidManifest
- Scanned results parsed through existing ConfigParser

### 2. Import From File
- Added file picker using `ActivityResultContracts.OpenDocument()`
- Supports .json, .txt, and any text file
- Content is parsed line-by-line through ConfigParser

### 3. Import From URL
- New dialog in Servers screen for pasting a URL
- Fetches content via OkHttp and parses configs

### 4. Server Edit Screen
- Full server edit/add screen (`ServerEditScreen.kt`)
- Editable fields: name, address, port, uuid/password, network, security, sni, fingerprint, publicKey, shortId, path, host, serviceName, protocol
- Dropdown menus for protocol, network, security
- Save, Delete, Duplicate, Share (copy link to clipboard) actions
- ViewModel reads serverId from navigation args via SavedStateHandle

### 5. Smart Ping System
- HTTP ping added (`PingHelper.httpPing()`)
- Concurrent ping using `pingAllConcurrent()` with configurable parallelism
- Ping results color-coded: green (<100ms), yellow (<300ms), red (>300ms)
- Sorting by latency via existing Room query ORDER BY

### 6. Connection Info After VPN Connect
- Public IP fetched from api.ipify.org
- Server location (country/city) fetched from ip-api.com
- Live TCP ping to connected server
- Each item toggleable in Settings (Show IP, Show Ping, Show Location)

### 7. Local Proxy Sharing
- Configurable SOCKS and HTTP ports in Settings
- When enabled, Xray inbounds listen on 0.0.0.0 instead of 127.0.0.1
- Proxy addresses displayed on Home screen when connected
- Port configuration persisted in DataStore

### 8. MUX and Fragment Settings
- MUX: enable/disable toggle + concurrency value
- Fragment: enable/disable + packets, length, interval fields
- Settings modify generated Xray config via `XrayConfigGenerator`
- Fragment creates a separate "freedom" outbound with fragment settings
- All settings passed through VPN service intent extras

### 9. Settings UI Redesign
- Organized into sections: Connection, DNS, Advanced-MUX, Advanced-Fragment, Routing, Connection Info, Local Proxy, Interface, About, Support
- Each section has clear header
- Telegram links at bottom remain clickable

### 10. Advanced Settings Options
- Auto Reconnect
- Smart Ping
- Auto Select Fastest Server
- Auto Update Subscription

### 11. Sidebar Navigation (Drawer)
- `ModalNavigationDrawer` in MainActivity
- Items: Home, Servers, Subscriptions, Logs, Settings
- Hamburger menu icon on Home screen

### 12. Traffic Graph
- Real-time Canvas-based line graph
- Upload (primary color) and Download (tertiary color) lines
- 60-second rolling window
- Displayed on Home screen when connected

### 13. Split Tunneling
- `SplitTunnelingScreen` lists all installed apps
- Search bar for filtering
- Toggle switch per app to bypass VPN
- Bypass apps stored in Room (`AppRuleEntity`)
- Excluded apps passed to `VpnService.Builder.addDisallowedApplication()`

### 14. Real Xray Logs
- `LogBuffer` singleton streams logs from XrayProcessManager
- `LogsViewModel` exposes LogBuffer's StateFlow
- Log lines color-coded: red for errors, yellow for warnings, blue for info
- Clear logs button
- Auto-scroll to bottom

### 15. Subscription Management Screen
- Add/delete/refresh subscriptions
- Manual refresh per subscription or refresh all
- Shows last update time

---

## Files Modified

| File | Changes |
|------|---------|
| `app/build.gradle.kts` | Added CameraX, zxing-android-embedded dependencies |
| `AndroidManifest.xml` | Added CAMERA permission |
| `di/AppModule.kt` | Updated XrayProcessManager provider to include LogBuffer |
| `utils/PreferencesManager.kt` | Added 15+ new preference keys (MUX, Fragment, proxy, connection info) |
| `utils/PingHelper.kt` | Added httpPing, pingAllConcurrent, fetchPublicIp, fetchIpInfo |
| `xray/XrayConfigGenerator.kt` | Refactored with MUX, Fragment, local sharing, unified buildStreamSettings |
| `xray/XrayProcessManager.kt` | Integrated LogBuffer for real-time log streaming |
| `vpn/TAMVpnService.kt` | Added MUX/Fragment/proxy extras, split tunneling support |
| `vpn/VpnConnectionManager.kt` | Extended connect() with all new parameters |
| `repository/ServerRepository.kt` | Added updateServer, duplicateServer, getConfigFromEntity |
| `ui/MainActivity.kt` | Added ModalNavigationDrawer |
| `ui/navigation/NavGraph.kt` | Added routes for ServerEdit, ServerAdd, Subscriptions, SplitTunneling |
| `ui/screen/HomeScreen.kt` | Redesigned with connection info, traffic graph, local proxy card, drawer |
| `ui/screen/ServersScreen.kt` | Added import dropdown (link/URL/file/QR), edit/context menu |
| `ui/screen/LogsScreen.kt` | Connected to real LogBuffer, color-coded, clear button |
| `ui/screen/SettingsScreen.kt` | Full redesign with all sections |
| `ui/viewmodel/HomeViewModel.kt` | Connection info, split tunneling, MUX/Fragment pass-through |
| `ui/viewmodel/ServersViewModel.kt` | Concurrent ping, multi-import, URL fetch |
| `ui/viewmodel/SettingsViewModel.kt` | All new settings properties and setters |

## Files Created

| File | Purpose |
|------|---------|
| `utils/LogBuffer.kt` | Singleton log buffer with StateFlow |
| `ui/screen/ServerEditScreen.kt` | Server add/edit form |
| `ui/viewmodel/ServerEditViewModel.kt` | Server edit state management |
| `ui/screen/SplitTunnelingScreen.kt` | Per-app VPN bypass UI |
| `ui/viewmodel/SplitTunnelingViewModel.kt` | App list + bypass rules |
| `ui/screen/SubscriptionScreen.kt` | Subscription management UI |
| `ui/viewmodel/SubscriptionViewModel.kt` | Subscription CRUD + refresh |
| `ui/viewmodel/LogsViewModel.kt` | Wraps LogBuffer for Logs screen |

---

## Architecture

```
app/src/main/java/com/tamtunnel/app/
├── config/              # ConfigParser, ConfigSerializer, ProxyConfig models
├── database/            # Room: AppDatabase, DAOs, Entities
├── di/                  # Hilt AppModule
├── repository/          # ServerRepository, SubscriptionRepository
├── subscription/        # SubscriptionParser (Base64, JSON, Clash, sing-box)
├── ui/
│   ├── MainActivity.kt  # Entry point with Drawer navigation
│   ├── navigation/       # NavGraph with all routes
│   ├── screen/           # 7 Compose screens
│   ├── theme/            # Theme, Typography
│   └── viewmodel/        # 7 ViewModels
├── utils/               # PreferencesManager, PingHelper, TrafficMonitor, LogBuffer
├── vpn/                 # TAMVpnService, VpnConnectionManager, VpnStateManager
└── xray/                # XrayConfigGenerator, XrayProcessManager
```

**Total: 44 Kotlin source files**
