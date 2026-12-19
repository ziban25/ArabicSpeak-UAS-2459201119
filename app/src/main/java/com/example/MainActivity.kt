package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.navigation.ArabicSpeakApp
import com.example.ui.theme.ArabicSpeakTheme
import com.example.viewmodel.ArabicSpeakViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArabicSpeakTheme {
                val vm: ArabicSpeakViewModel = viewModel()
                ArabicSpeakApp(viewModel = vm)
            }
        }
    }
}
