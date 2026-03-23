package com.tamtunnel.app.vpn

enum class VpnState {
    DISCONNECTED,
    CONNECTING,
    CONNECTED,
    FAILED
}

object VpnStateBroadcast {
    const val ACTION_STATE_CHANGED = "com.tamtunnel.app.VPN_STATE_CHANGED"
    const val EXTRA_STATE = "state"
    const val EXTRA_ERROR = "error"
}
