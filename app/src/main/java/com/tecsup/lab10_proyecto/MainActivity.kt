package com.tecsup.lab10_proyecto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.tecsup.lab10_proyecto.screens.UserListScreen
import com.tecsup.lab10_proyecto.ui.theme.Lab10_ProyectoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab10_ProyectoTheme {
                UserListScreen()
            }
        }
    }
}