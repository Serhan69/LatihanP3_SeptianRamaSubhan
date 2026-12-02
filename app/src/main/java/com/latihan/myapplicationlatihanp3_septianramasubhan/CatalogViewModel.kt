package com.latihan.myapplicationlatihanp3_septianramasubhan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatalogViewModel : ViewModel() {

    // Initial mock products (at least 5 required, providing 8 modern items)
    private val initialProducts = listOf(
        Product(
            id = 1,
            name = "Wireless Noise Cancelling Headphones",
            category = "Elektronik",
            price = 1499000.0,
            description = "Headphones over-ear premium dengan fitur Active Noise Cancellation (ANC), suara bass mendalam, dan ketahanan baterai hingga 30 jam.",
            rating = 4.9
        ),
        Product(
            id = 2,
            name = "Smartwatch Apex Pro Series 5",
            category = "Gadget",
            price = 899000.0,
            description = "Jam tangan pintar dengan layar AMOLED, pemantau detak jantung 24/7, GPS built-in, dan sertifikasi tahan air 5ATM.",
            rating = 4.8
        ),
        Product(
            id = 3,
            name = "Ultra Slim Powerbank 20000mAh",
            category = "Aksesoris",
            price = 349000.0,
            description = "Powerbank berkapasitas besar dengan dukungan Fast Charging 22.5W dan port USB-C ganda untuk pengisian daya cepat.",
            rating = 4.7
        ),
        Product(
            id = 4,
            name = "Mechanical Keyboard RGB Wireless",
            category = "Elektronik",
            price = 799000.0,
            description = "Keyboard mekanikal nirkabel dengan switch hot-swappable, lampu latar RGB dinamis, dan koneksi triple mode.",
            rating = 4.9
        ),
        Product(
            id = 5,
            name = "Modern Casual Backpack Canvas",
            category = "Fashion",
            price = 450000.0,
            description = "Tas ransel kasual berbahan kanvas tahan air dengan kompartemen khusus laptop 15.6 inci dan desain ergonomis.",
            rating = 4.6
        ),
        Product(
            id = 6,
            name = "Ergonomic Wireless Mouse",
            category = "Aksesoris",
            price = 229000.0,
            description = "Mouse nirkabel ergonomis dengan sensor presisi tinggi, tombol senyap (silent click), dan baterai tahan lama.",
            rating = 4.5
        ),
        Product(
            id = 7,
            name = "Smart LED Desk Lamp Pro",
            category = "Elektronik",
            price = 299000.0,
            description = "Lampu meja LED pintar dengan penyesuaian suhu warna, kontrol sentuh, dan dukungan aplikasi smartphone.",
            rating = 4.7
        ),
        Product(
            id = 8,
            name = "Minimalist Titanium Tumbler",
            category = "Fashion",
            price = 189000.0,
            description = "Tumbler insulasi termal berbahan stainless steel premium yang menjaga suhu minuman panas atau dingin hingga 12 jam.",
            rating = 4.8
        )
    )

    private val _allProducts = MutableStateFlow(initialProducts)
    private val _searchQuery = MutableStateFlow("")
    private val _selectedCategory = MutableStateFlow("Semua")
    private val _isLoading = MutableStateFlow(false)
    private val _selectedProductForDetail = MutableStateFlow<Product?>(null)

    // Debounced search query flow
    private val debouncedSearchQuery = _searchQuery
        .debounce(300L)
        .distinctUntilChanged()

    val uiState: StateFlow<CatalogUiState> = combine(
        _allProducts,
        debouncedSearchQuery,
        _selectedCategory,
        _isLoading,
        _selectedProductForDetail
    ) { products, query, category, isLoading, selectedProduct ->
        val filtered = products.filter { product ->
            val matchesCategory = category == "Semua" || product.category.equals(category, ignoreCase = true)
            val matchesQuery = query.isBlank() ||
                product.name.contains(query, ignoreCase = true) ||
                product.description.contains(query, ignoreCase = true) ||
                product.category.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        CatalogUiState(
            products = filtered,
            searchQuery = _searchQuery.value, // Keep raw query for immediate TextField response
            selectedCategory = category,
            isLoading = isLoading,
            selectedProductForDetail = selectedProduct
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CatalogUiState(products = initialProducts)
    )

    fun onSearchQueryChanged(query: String) {
        _searchQuery.value = query
    }

    fun onCategorySelected(category: String) {
        _selectedCategory.value = category
    }

    fun toggleFavorite(productId: Int) {
        _allProducts.update { list ->
            list.map { product ->
                if (product.id == productId) {
                    product.copy(isFavorite = !product.isFavorite)
                } else {
                    product
                }
            }
        }
    }

    fun selectProductForDetail(product: Product?) {
        _selectedProductForDetail.value = product
    }

    fun refreshCatalog() {
        viewModelScope.launch {
            _isLoading.value = true
            kotlinx.coroutines.delay(600) // simulate network refresh
            _isLoading.value = false
        }
    }
}
