package com.maxivankin.athletica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.maxivankin.athletica.ui.navigation.AthleticaApp
import com.maxivankin.athletica.ui.theme.AthleticaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AthleticaTheme {
                AthleticaApp()
            }
        }
    }
}
