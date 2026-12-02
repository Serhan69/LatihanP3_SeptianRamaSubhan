package com.latihan.myapplicationlatihanp3_septianramasubhan

data class CatalogUiState(
    val products: List<Product> = emptyList(),
    val searchQuery: String = "",
    val selectedCategory: String = "Semua",
    val categories: List<String> = listOf("Semua", "Elektronik", "Gadget", "Fashion", "Aksesoris"),
    val isLoading: Boolean = false,
    val selectedProductForDetail: Product? = null
)
