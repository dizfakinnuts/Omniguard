package com.omniguard.ui.navigation

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Timeline : Screen("timeline")
    object VoiceInput : Screen("voice_input")
    object Mission : Screen("mission")
    object Settings : Screen("settings")
}
