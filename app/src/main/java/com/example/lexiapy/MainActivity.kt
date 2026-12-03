package com.example.lexiapy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.lexiapy.ui.LexiaApp
import com.example.lexiapy.ui.theme.LexIAParaguayTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LexIAParaguayTheme {
                LexiaApp()
            }
        }
    }
}
