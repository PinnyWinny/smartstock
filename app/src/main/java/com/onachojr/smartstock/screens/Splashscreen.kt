package com.onachojr.smartstock.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigate: (String) -> Unit) {

    val auth = FirebaseAuth.getInstance()

    LaunchedEffect(true) {
        delay(2000)

        if (auth.currentUser != null) {
            onNavigate("dashboard")
        } else {
            onNavigate("login")
        }
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("SmartStock", fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}