package com.onachojr.smartstock.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.onachojr.smartstock.screens.*
import com.google.firebase.auth.FirebaseAuth

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val auth = FirebaseAuth.getInstance()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // 🔵 SPLASH SCREEN
        composable(Screen.Splash.route) {
            SplashScreen { route ->

                if (auth.currentUser != null) {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                } else {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            }
        }

        // 🔐 LOGIN SCREEN
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onGoToSignup = {
                    navController.navigate(Screen.Signup.route)
                }
            )
        }

        // 🆕 SIGNUP SCREEN
        composable(Screen.Signup.route) {
            SignupScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // 📊 DASHBOARD
        composable(Screen.Dashboard.route) {
            DashboardScreen()
        }
        composable(Screen.Inventory.route) {
            InventoryScreen()
        }
    }
}
