package com.latihan.myapplicationlatihanp3_septianramasubhan

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: Double,
    val description: String,
    val imageUrl: String = "", // placeholder identifier or asset/icon reference
    val rating: Double = 4.8,
    val isFavorite: Boolean = false
)
