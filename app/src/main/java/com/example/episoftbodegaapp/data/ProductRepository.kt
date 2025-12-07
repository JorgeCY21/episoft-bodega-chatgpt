package com.example.episoftbodegaapp.data

class ProductRepository(private val dao: ProductDao) {

    fun allProducts() = dao.getAll()

    suspend fun add(product: Product) = dao.insert(product)

    suspend fun update(product: Product) = dao.update(product)

    suspend fun delete(product: Product) = dao.delete(product)

    suspend fun find(id: Long) = dao.findById(id)
}
