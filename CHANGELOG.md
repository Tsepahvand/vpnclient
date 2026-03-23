# Changelog

## 2026-03-08 - Audit and Stabilization Pass

### Fixed
- Fixed broken Android Gradle Plugin version in `build.gradle.kts` (`8.13.2` -> `8.2.2`).
- Aligned Gradle wrapper distribution to `gradle-8.2-bin.zip` for AGP compatibility.
- Added missing `gradle-wrapper.jar` support path usage (`gradlew`/`gradlew.bat` ready).
- Fixed `TAMVpnService` lifecycle cleanup race where `onDestroy()` cancelled scope before disconnect work.
- Fixed parser JVM incompatibility by replacing `android.util.Base64` usage in parser paths with `java.util.Base64`.
- Fixed URL import performing blocking network operations on main thread in `ServersViewModel`.
- Fixed response resource leak in URL import by wrapping OkHttp call in `use {}`.
- Fixed potential unsupported icon usage in drawer (`Subscriptions` icon).
- Replaced legacy external-QR intent flow with embedded ZXing `ScanContract` flow.

### Added
- Added parser validation helper: `ConfigValidator`.
- Added parser unit tests:
  - `ConfigParserTest`
  - `SubscriptionParserTest`
- Added GitHub Actions workflow:
  - `.github/workflows/android.yml`
  - Builds debug APK and runs unit tests
- Added About screen and route in drawer navigation.
- Added test dependencies (`junit`, `truth`, `kotlinx-coroutines-test`).

### Improved
- Strengthened parser base64 decoding with flexible URL/standard decoder fallback and padding normalization.
- Improved import robustness for multiline config batches.
- Improved project CI readiness with executable wrapper scripts.

### Remaining
- Full VPN data-plane routing through Xray still requires native TUN bridge (`tun2socks`/xray-tun fd integration).
- In current code, control-plane and process lifecycle are implemented, but complete user-space packet forwarding is still dependent on adding native tunneling component binaries.
