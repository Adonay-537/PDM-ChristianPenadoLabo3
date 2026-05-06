package com.example.com.pdm0126.labo3aplicacion.Pantallas
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable
import java.security.Principal

@Serializable
object RutaPrincipal

@Serializable
object RutaListado

@Serializable
object RutaSensor

@Composable
fun Nav(){
    val navController = rememberNavController()

    NavHost(navController, startDestination = RutaPrincipal) {
        composable<RutaPrincipal>{
            Principal(navController)
        }

        composable<RutaListado>{
            ListadoNombres(navController)
        }

        composable<RutaSensor>{
            Sensor(navController)
        }
    }
}