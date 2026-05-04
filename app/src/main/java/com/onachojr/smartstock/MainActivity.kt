package com.onachojr.smartstock

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.onachojr.smartstock.navigation.NavGraph
import com.onachojr.smartstock.ui.theme.SmartstockTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SmartstockTheme {
                NavGraph()
            }
        }
    }
}