package com.example.a30days

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30days.ui.screens.WellnessScreen
import com.example.a30days.ui.theme._30DaysTheme

/**
 * Actividad principal que aloja la aplicación de 30 Days of Wellness
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _30DaysTheme {
                WellnessApp()
            }
        }
    }
}

@Composable
fun WellnessApp() {
    WellnessScreen(
        modifier = Modifier.fillMaxSize()
    )
}

@Preview(showBackground = true)
@Composable
fun WellnessAppPreview() {
    _30DaysTheme {
        WellnessApp()
    }
}

@Preview(showBackground = true, name = "Dark Theme")
@Composable
fun WellnessAppDarkPreview() {
    _30DaysTheme(darkTheme = true) {
        WellnessApp()
    }
}