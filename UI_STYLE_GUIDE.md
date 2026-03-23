# TAM Tunnel UI Style Guide

## Visual Direction
- Modern, calm, premium aesthetic with soft gradients and clean cards.
- Primary focus on clarity of connection state and quick access to main actions.
- Minimal clutter with clear hierarchy: connect action -> server -> connection details -> traffic.

## Color Palette
- `Primary`: `#6547B2` (light) / `#BFA7FF` (dark)
- `Secondary`: `#435B9A` (light) / `#B9C4FF` (dark)
- `Tertiary (success accent)`: `#006A60` (light) / `#8DE5D4` (dark)
- `Error`: `#B3261E` (light) / `#FFB4AB` (dark)
- `Background`: `#F5F7FF` (light) / `#0F1118` (dark)
- `Surface`: `#FFFFFF` (light) / `#131722` (dark)

## Connection Status Colors
- `Connected`: use `primaryContainer` + `onPrimaryContainer`
- `Connecting`: use `tertiaryContainer` + `onTertiaryContainer`
- `Disconnected`: use `surfaceVariant` + `onSurfaceVariant`
- `Failed`: use `errorContainer` + `onErrorContainer`

## Typography
- Use Material 3 typography scale from `ui/theme/Type.kt`.
- Key emphasis:
  - Main action labels: `titleMedium` / `titleSmall`, semi-bold
  - Secondary metadata: `bodySmall`, `labelSmall`
  - Status and chips: `labelSmall`, semi-bold

## Spacing & Layout
- Screen horizontal padding: `16-20dp`
- Card internal padding: `12-16dp`
- Vertical rhythm between sections: `10-12dp`
- Keep primary action (connect button) in top fold area.

## Elevation & Depth
- Prefer `ElevatedCard` for important content.
- Use subtle gradient backgrounds for premium depth.
- Avoid heavy shadows; keep depth soft and readable.

## Motion & Interaction
- Connect button:
  - Pulse animation when connecting.
  - Color transitions by state.
- Screen transitions:
  - Fade + slight vertical motion on navigation changes.
- Interactive elements:
  - Clickable rows with ripple feedback.
  - On-demand ping (`Click to show`) to reduce network overhead.

## UX Rules
- Prioritize actions:
  1. Connect/Disconnect
  2. Server selection
  3. Connection diagnostics
  4. Traffic visibility
- Keep labels explicit and short.
- Never hide state; always show clear status chip in top bar.

## Responsiveness
- Use `fillMaxWidth`, weighted cards, and scalable paddings.
- Avoid fixed-width components except intentional controls (e.g., connect button).
- Designed to adapt from compact phones to larger tablets.

## Implemented Components
- `StatusPill` for color-coded connection state.
- `HeroConnectButton` with animated connecting feedback.
- `ModernMetricCard` for upload/download stat blocks.
- Upgraded navigation drawer with selected-state highlighting and gradient header.
