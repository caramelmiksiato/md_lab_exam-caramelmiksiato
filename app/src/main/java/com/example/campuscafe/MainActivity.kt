package com.example.campuscafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.campuscafe.navigation.AppNavigation
import com.example.campuscafe.ui.theme.CampusCafeTheme

// One Activity for the whole app (Module 8).
// The NavHost inside AppNavigation() decides which screen is visible.
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampusCafeTheme {
                AppNavigation()
            }
        }
    }
}
