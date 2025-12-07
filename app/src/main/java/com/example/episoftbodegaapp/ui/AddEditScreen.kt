package com.example.episoftbodegaapp.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.episoftbodegaapp.viewmodel.ProductViewModel
import kotlinx.coroutines.launch

@Composable
fun AddEditScreen(
    vm: ProductViewModel,
    productId: Long = 0L,
    onDone: () -> Unit
) {
    val scope = rememberCoroutineScope()
    val ctx = LocalContext.current

    var name by remember { mutableStateOf(TextFieldValue("")) }
    var price by remember { mutableStateOf(TextFieldValue("")) }
    var stock by remember { mutableStateOf(TextFieldValue("")) }
    var category by remember { mutableStateOf(TextFieldValue("")) }

    val isEdit = productId != 0L

    LaunchedEffect(productId) {
        if (isEdit) {
            val p = vm.find(productId)
            if (p != null) {
                name = TextFieldValue(p.name)
                price = TextFieldValue(p.price.toString())
                stock = TextFieldValue(p.stock.toString())
                category = TextFieldValue(p.category ?: "")
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (isEdit) "Editar producto" else "Agregar producto") })
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(name, { name = it }, label = { Text("Nombre") })
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(price, { price = it }, label = { Text("Precio") })
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(stock, { stock = it }, label = { Text("Stock") })
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(category, { category = it }, label = { Text("Categoría (opcional)") })
            Spacer(Modifier.height(16.dp))

            Button(
                onClick = {
                    val n = name.text.trim()
                    val p = price.text.toDoubleOrNull()
                    val s = stock.text.toIntOrNull()

                    if (n.isEmpty() || p == null || s == null) {
                        Toast.makeText(ctx, "Complete nombre, precio y stock válidos", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (isEdit) {
                        scope.launch {
                            val existing = vm.find(productId)
                            if (existing != null) {
                                vm.updateProduct(existing.copy(
                                    name = n,
                                    price = p,
                                    stock = s,
                                    category = category.text.ifBlank { null }
                                ))
                                onDone()
                            }
                        }
                    } else {
                        vm.addProduct(n, p, s, category.text.ifBlank { null })
                        onDone()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isEdit) "Actualizar" else "Guardar")
            }
        }
    }
}
