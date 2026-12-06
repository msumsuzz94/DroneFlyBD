package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.CartItem
import com.example.model.NewsArticle
import com.example.model.Product
import com.example.model.ProductCategory
import com.example.model.PromoBanner
import com.example.model.SortOption
import com.example.model.StockStatus
import com.example.model.ThemePreference
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class CatalogFilterState(
    val categoryId: String? = null,
    val onlyExclusiveOffers: Boolean = false,
    val onlyNewArrivals: Boolean = false,
    val onlyBestSellers: Boolean = false,
    val inStockOnly: Boolean = false,
    val selectedBrand: String? = null,
    val maxPriceBdt: Int = 2000000,
    val sortOption: SortOption = SortOption.FEATURED
)

data class DroneFlyUiState(
    val language: AppLanguage = AppLanguage.EN,
    val themePreference: ThemePreference = ThemePreference.LIGHT,
    val banners: List<PromoBanner> = PreviewCatalogRepository.promoBanners,
    val categories: List<ProductCategory> = PreviewCatalogRepository.categories,
    val allProducts: List<Product> = PreviewCatalogRepository.products,
    val newsArticles: List<NewsArticle> = PreviewCatalogRepository.newsArticles,
    val cartItems: List<CartItem> = listOf(
        CartItem(
            product = PreviewCatalogRepository.products.first(),
            selectedVariant = "RC 2 Fly More Combo",
            quantity = 1
        )
    ),
    val wishlistIds: Set<String> = setOf("df-mini4pro", "df-osmo-mic-kit"),
    val compareIds: List<String> = listOf("df-mini4pro", "df-air3s"),
    val searchQuery: String = "",
    val searchHistory: List<String> = listOf("DJI Mini 5 Pro", "Mavic 4 Pro", "Osmo Action 6", "Lito X1", "Osmo Mobile 8P"),
    val filterState: CatalogFilterState = CatalogFilterState(),
    val quickViewProduct: Product? = null,
    val selectedNewsArticle: NewsArticle? = null,
    val snackbarMessage: String? = null
) {
    val totalCartCount: Int get() = cartItems.sumOf { it.quantity }
    val cartSubtotalBdt: Int get() = cartItems.sumOf { it.lineTotalBdt }
    val cartTotalOriginalBdt: Int
        get() = cartItems.sumOf { (it.product.originalPriceBdt ?: it.product.priceBdt) * it.quantity }
    val cartSavingsBdt: Int get() = (cartTotalOriginalBdt - cartSubtotalBdt).coerceAtLeast(0)

    val wishlistProducts: List<Product>
        get() = allProducts.filter { it.id in wishlistIds }

    val compareProducts: List<Product>
        get() = compareIds.mapNotNull { id -> allProducts.find { it.id == id } }

    val filteredProducts: List<Product>
        get() {
            val base = allProducts.filter { p ->
                val matchesCat = filterState.categoryId == null || p.categoryId == filterState.categoryId
                val matchesBrand = filterState.selectedBrand == null || p.brand.equals(filterState.selectedBrand, ignoreCase = true)
                val matchesStock = !filterState.inStockOnly || p.stockStatus == StockStatus.IN_STOCK
                val matchesPrice = p.priceBdt <= filterState.maxPriceBdt
                matchesCat && matchesBrand && matchesStock && matchesPrice
            }
            return when (filterState.sortOption) {
                SortOption.FEATURED -> base
                SortOption.PRICE_LOW_HIGH -> base.sortedBy { it.priceBdt }
                SortOption.PRICE_HIGH_LOW -> base.sortedByDescending { it.priceBdt }
                SortOption.HIGHEST_DISCOUNT -> base.sortedByDescending { it.discountPercent }
                SortOption.TOP_RATED -> base.sortedByDescending { it.rating }
            }
        }

    val searchResults: List<Product>
        get() {
            val q = searchQuery.trim()
            if (q.isEmpty()) return emptyList()
            return allProducts.filter {
                it.name.contains(q, ignoreCase = true) ||
                    it.brand.contains(q, ignoreCase = true) ||
                    it.subcategory.contains(q, ignoreCase = true) ||
                    it.shortSummaryEn.contains(q, ignoreCase = true)
            }
        }
}

class DroneFlyViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(DroneFlyUiState())
    val uiState: StateFlow<DroneFlyUiState> = _uiState.asStateFlow()

    fun setLanguage(language: AppLanguage) {
        _uiState.update { it.copy(language = language) }
    }

    fun setThemePreference(preference: ThemePreference) {
        _uiState.update { it.copy(themePreference = preference) }
    }

    fun getProductById(productId: String): Product? =
        _uiState.value.allProducts.find { it.id == productId }

    fun toggleWishlist(productId: String) {
        _uiState.update { state ->
            val updated = if (productId in state.wishlistIds) {
                state.wishlistIds - productId
            } else {
                state.wishlistIds + productId
            }
            val added = productId in updated
            val msg = if (state.language == AppLanguage.BN) {
                if (added) "উইশলিস্টে যোগ হয়েছে" else "উইশলিস্ট থেকে সরানো হয়েছে"
            } else {
                if (added) "Saved to Wishlist" else "Removed from Wishlist"
            }
            state.copy(wishlistIds = updated, snackbarMessage = msg)
        }
    }

    fun addToCart(product: Product, variant: String = product.variants.first()) {
        _uiState.update { state ->
            val existingIndex = state.cartItems.indexOfFirst {
                it.product.id == product.id && it.selectedVariant == variant
            }
            val updatedCart = if (existingIndex >= 0) {
                state.cartItems.mapIndexed { idx, item ->
                    if (idx == existingIndex) item.copy(quantity = item.quantity + 1) else item
                }
            } else {
                state.cartItems + CartItem(product = product, selectedVariant = variant, quantity = 1)
            }
            val msg = if (state.language == AppLanguage.BN) {
                "${product.name} কার্টে যোগ হয়েছে"
            } else {
                "Added ${product.name} to cart"
            }
            state.copy(cartItems = updatedCart, snackbarMessage = msg)
        }
    }

    fun updateCartQuantity(productId: String, variant: String, delta: Int) {
        _uiState.update { state ->
            val updated = state.cartItems.mapNotNull { item ->
                if (item.product.id == productId && item.selectedVariant == variant) {
                    val newQty = item.quantity + delta
                    if (newQty <= 0) null else item.copy(quantity = newQty)
                } else item
            }
            state.copy(cartItems = updated)
        }
    }

    fun removeFromCart(productId: String, variant: String) {
        _uiState.update { state ->
            state.copy(
                cartItems = state.cartItems.filterNot {
                    it.product.id == productId && it.selectedVariant == variant
                }
            )
        }
    }

    fun toggleCompare(productId: String) {
        _uiState.update { state ->
            val current = state.compareIds
            val updated: List<String>
            val msg: String
            if (productId in current) {
                updated = current - productId
                msg = if (state.language == AppLanguage.BN) "তুলনা তালিকা থেকে সরানো হয়েছে" else "Removed from compare"
            } else if (current.size >= 3) {
                updated = current
                msg = if (state.language == AppLanguage.BN) "সর্বোচ্চ ৩টি মডেল তুলনা করা যাবে" else "Compare up to 3 models at once"
            } else {
                updated = current + productId
                msg = if (state.language == AppLanguage.BN) "তুলনার জন্য যোগ হয়েছে" else "Added to model comparison"
            }
            state.copy(compareIds = updated, snackbarMessage = msg)
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun commitSearchToHistory(query: String) {
        val trimmed = query.trim()
        if (trimmed.isEmpty()) return
        _uiState.update { state ->
            val updated = (listOf(trimmed) + state.searchHistory.filterNot { it.equals(trimmed, ignoreCase = true) }).take(8)
            state.copy(searchHistory = updated)
        }
    }

    fun clearSearchHistory() {
        _uiState.update { it.copy(searchHistory = emptyList()) }
    }

    fun setCategoryFilter(categoryId: String?) {
        _uiState.update { it.copy(filterState = it.filterState.copy(categoryId = categoryId)) }
    }

    fun updateFilterState(transform: (CatalogFilterState) -> CatalogFilterState) {
        _uiState.update { it.copy(filterState = transform(it.filterState)) }
    }

    fun resetFilters() {
        _uiState.update { it.copy(filterState = CatalogFilterState()) }
    }

    fun openQuickView(product: Product?) {
        _uiState.update { it.copy(quickViewProduct = product) }
    }

    fun openNewsArticle(article: NewsArticle?) {
        _uiState.update { it.copy(selectedNewsArticle = article) }
    }

    fun showMessage(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }

    fun consumeSnackbar() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }
}
