package com.gestionstock

data class Product(
    val id: Int = 0,
    val name: String,
    val category: String,
    val quantity: Int,
    val purchasePrice: Double,
    val sellingPrice: Double,
    val expirationDate: String
)
