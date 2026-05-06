package com.example.com.pdm0126.labo3aplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.com.pdm0126.labo3aplicacion.Pantallas.Nav
import com.example.com.pdm0126.labo3aplicacion.ui.theme.Labo3AplicacionTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Labo3AplicacionTheme {
                Nav()
            }
        }
    }
}
