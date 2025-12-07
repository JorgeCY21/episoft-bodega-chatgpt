package com.example.episoftbodegaapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(onAdd: () -> Unit, onList: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Episoft Bodega") })
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)  // apply scaffold padding
                .padding(16.dp),         // additional padding
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(onClick = onAdd, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Text("Agregar producto")
            }
            Button(onClick = onList, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Text("Lista de productos")
            }
        }
    }
}
