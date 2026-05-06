package com.example.com.pdm0126.labo3aplicacion.Pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


@Composable
fun ListadoNombres(navController: NavHostController) {

    val ListaClientes = remember { mutableStateListOf<String>("Adonay") }

    var nombre by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.DarkGray),
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Button(
            onClick = {
                navController.popBackStack()
            }
        ) {
            Text("Regresa al menu")
        }

        TextField(
            value = nombre,
            onValueChange = { newText ->
                nombre = newText
            },
            label = { Text("Ingrese el nombre") },
            modifier = Modifier.padding(12.dp)
        )

        Button(
            onClick = { ListaClientes.add(nombre)
                nombre = ""},
            modifier = Modifier.padding(10.dp)
        ) {
            Text("Agregar ")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Listado de nombres y \n posicion en la lista: ",
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                color = Color.White
            )

            Button(
                onClick = { ListaClientes.clear() }
            ) {
                Text("Limpiar Listado")
            }
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxHeight(1f)
        ) {
            itemsIndexed(ListaClientes.toList()) { i, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${item} - ",
                        fontSize = 14.sp,
                        color = Color.White
                    )
                    Text(
                        text = (i + 1).toString(),
                        fontSize = 14.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}