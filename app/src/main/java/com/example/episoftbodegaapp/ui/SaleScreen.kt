package com.example.episoftbodegaapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.episoftbodegaapp.data.Product
import com.example.episoftbodegaapp.viewmodel.ProductViewModel
import kotlinx.coroutines.launch

@Composable
fun SaleScreen(
    vm: ProductViewModel,
    productId: Long,
    onDone: () -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()

    var qty by remember { mutableStateOf(TextFieldValue("1")) }
    var product by remember { mutableStateOf<Product?>(null) }

    LaunchedEffect(productId) {
        product = vm.find(productId)
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Registrar venta") }) }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            if (product == null) {
                Text("Cargando producto…")
                return@Column
            }

            Text("Producto: ${product!!.name}")
            Text("Stock actual: ${product!!.stock}")

            OutlinedTextField(
                value = qty,
                onValueChange = { qty = it },
                label = { Text("Cantidad vendida") },
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            )

            Button(
                onClick = {
                    val q = qty.text.toIntOrNull()
                    if (q == null) {
                        Toast.makeText(ctx, "Cantidad inválida", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    vm.registerSale(
                        productId, q,
                        onError = { Toast.makeText(ctx, it, Toast.LENGTH_SHORT).show() },
                        onSuccess = {
                            Toast.makeText(ctx, "Venta registrada", Toast.LENGTH_SHORT).show()
                            onDone()
                        }
                    )
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrar venta")
            }
        }
    }
}
