package com.example.sennaccess

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import com.example.sennaccess.ui.theme.LandingScreen
import com.example.sennaccess.ui.theme.LoginScreen
import com.example.sennaccess.ui.theme.RegisterScreen
import com.example.sennaccess.ui.theme.PasswordRecoveryScreen
import com.example.sennaccess.ui.theme.FingerprintScreen
import com.example.sennaccess.ui.theme.SennaccessTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SennaccessTheme {
                var currentScreen by remember { mutableStateOf("landing") }

                Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
                    when (currentScreen) {
                        "landing" -> LandingScreen(
                            onNavigateToLogin = { currentScreen = "login" },
                            onNavigateToRegister = { currentScreen = "register" }
                        )
                        "login" -> LoginScreen(
                            onNavigateToRegister = { currentScreen = "register" },
                            onNavigateToRecovery = { currentScreen = "recovery" },
                            onNavigateToFingerprint = { currentScreen = "fingerprint" }
                        )
                        "register" -> RegisterScreen(
                            onBackToLogin = { currentScreen = "login" }
                        )
                        "recovery" -> PasswordRecoveryScreen(
                            onBackToLogin = { currentScreen = "landing" }
                        )
                        "fingerprint" -> FingerprintScreen(
                            onBackToLogin = { currentScreen = "login" },
                            onNavigateToLoading = { currentScreen = "landing" }
                        )
                    }
                }
            }
        }
    }
}