package com.example.lexiapy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.lexiapy.ui.LexiaApp
import com.example.lexiapy.ui.theme.LexIAParaguayTheme
import com.example.lexiapy.ui.theme.ThemePreferences

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            val systemDark = isSystemInDarkTheme()
            var isDarkTheme by remember {
                mutableStateOf(ThemePreferences.getIsDarkMode(context, systemDark))
            }

            LexIAParaguayTheme(darkTheme = isDarkTheme) {
                LexiaApp(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = {
                        val next = !isDarkTheme
                        isDarkTheme = next
                        ThemePreferences.setIsDarkMode(context, next)
                    }
                )
            }
        }
    }
}
