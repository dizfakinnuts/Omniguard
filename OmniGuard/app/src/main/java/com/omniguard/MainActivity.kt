package com.omniguard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.omniguard.ui.navigation.Screen
import com.omniguard.ui.screens.OnboardingScreen
import com.omniguard.ui.screens.TimelineScreen
import com.omniguard.ui.theme.OmniGuardTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            OmniGuardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    OmniGuardAppNavigation()
                }
            }
        }
    }
}

@Composable
fun OmniGuardAppNavigation() {
    val navController = rememberNavController()
    
    // TODO: Check if onboarding is completed
    val startDestination = Screen.Timeline.route

    NavHost(navController = navController, startDestination = startDestination) {
        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onFinishOnboarding = {
                    navController.navigate(Screen.Timeline.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Timeline.route) {
            TimelineScreen(
                onRecordClick = { /* TODO: Open Voice Dialog */ }
            )
        }
        composable(Screen.Mission.route) {
            com.omniguard.ui.screens.MissionScreen(
                onMissionComplete = {
                    navController.popBackStack()
                }
            )
        }
    }
}
