package com.example.mahincalling

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mahincalling.ui.MainScreen
import com.example.mahincalling.ui.theme.MAHINCallingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MAHINCallingTheme {
                MainScreen()
            }
        }
    }
}