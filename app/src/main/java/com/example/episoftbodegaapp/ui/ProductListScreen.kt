package com.example.episoftbodegaapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.episoftbodegaapp.data.Product
import com.example.episoftbodegaapp.viewmodel.ProductViewModel

@Composable
fun ProductListScreen(
    vm: ProductViewModel,
    onEdit: (Long) -> Unit,
    onSale: (Long) -> Unit
) {
    val ctx = LocalContext.current
    val products by vm.products.collectAsState(initial = emptyList())

    Scaffold(
        topBar = { TopAppBar(title = { Text("Lista de productos") }) }
    ) { paddingValues ->

        if (products.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text("No hay productos")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(8.dp)
            ) {
                items(products) { p ->
                    ProductItem(p, onEdit, onSale, onDelete = {
                        vm.deleteProduct(p)
                        Toast.makeText(ctx, "Producto eliminado", Toast.LENGTH_SHORT).show()
                    })
                }
            }
        }
    }
}

@Composable
fun ProductItem(
    p: Product,
    onEdit: (Long) -> Unit,
    onSale: (Long) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(6.dp),
        elevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = p.name, style = MaterialTheme.typography.h6)
                Text("Precio: S/ ${p.price}")
                Text("Stock: ${p.stock}")
                p.category?.let { Text("Categoría: $it") }
            }

            Column(horizontalAlignment = Alignment.End) {
                Button(onClick = { onEdit(p.id) }, modifier = Modifier.padding(2.dp)) {
                    Text("Editar")
                }
                Button(onClick = { onSale(p.id) }, modifier = Modifier.padding(2.dp)) {
                    Text("Vender")
                }
                Button(onClick = onDelete, modifier = Modifier.padding(2.dp)) {
                    Text("Eliminar")
                }
            }
        }
    }
}
