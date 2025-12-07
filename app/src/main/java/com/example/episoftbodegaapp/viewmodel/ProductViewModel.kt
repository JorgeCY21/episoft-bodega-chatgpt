package com.example.episoftbodegaapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.episoftbodegaapp.data.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ProductViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: ProductRepository

    val products: Flow<List<Product>>

    init {
        val db = AppDatabase.getInstance(app)
        repo = ProductRepository(db.productDao())
        products = repo.allProducts()
    }

    fun addProduct(name: String, price: Double, stock: Int, category: String?) {
        viewModelScope.launch {
            repo.add(Product(name = name, price = price, stock = stock, category = category))
        }
    }

    fun updateProduct(product: Product) {
        viewModelScope.launch { repo.update(product) }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch { repo.delete(product) }
    }

    fun registerSale(productId: Long, qty: Int, onError: (String) -> Unit, onSuccess: () -> Unit) {
        viewModelScope.launch {
            val p = repo.find(productId)
            if (p == null) {
                onError("Producto no encontrado")
                return@launch
            }
            if (qty <= 0) {
                onError("Cantidad inválida")
                return@launch
            }
            if (p.stock < qty) {
                onError("Stock insuficiente")
                return@launch
            }

            repo.update(p.copy(stock = p.stock - qty))
            onSuccess()
        }
    }

    suspend fun find(id: Long) = repo.find(id)
}
