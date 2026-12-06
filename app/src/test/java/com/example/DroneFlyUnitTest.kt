package com.example

import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.SortOption
import com.example.model.StockStatus
import com.example.model.ThemePreference
import com.example.util.AppCopy
import com.example.util.InputValidators
import com.example.util.formatBdt
import com.example.viewmodel.DroneFlyViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DroneFlyUnitTest {

    @Test
    fun `bdt currency formatter formats amounts cleanly`() {
        val formatted = formatBdt(114500)
        assertTrue(formatted.startsWith("৳"))
        assertTrue(formatted.contains("1"))
        assertTrue(formatted.contains("500"))
    }

    @Test
    fun `bilingual localization switches between English and Bangla`() {
        assertEquals("Home", AppCopy.navHome(AppLanguage.EN))
        assertEquals("হোম", AppCopy.navHome(AppLanguage.BN))
        assertEquals("Shopping Cart", AppCopy.cartTitle(AppLanguage.EN))
        assertEquals("শপিং কার্ট", AppCopy.cartTitle(AppLanguage.BN))
    }

    @Test
    fun `viewModel cart operations update counts and totals accurately`() {
        val vm = DroneFlyViewModel()
        val neo = PreviewCatalogRepository.products.first { it.id == "df-neo" }
        val initialCount = vm.uiState.value.totalCartCount
        val initialSubtotal = vm.uiState.value.cartSubtotalBdt

        vm.addToCart(neo)
        assertEquals(initialCount + 1, vm.uiState.value.totalCartCount)
        assertEquals(initialSubtotal + neo.priceBdt, vm.uiState.value.cartSubtotalBdt)

        vm.updateCartQuantity(neo.id, neo.variants.first(), 1)
        assertEquals(initialCount + 2, vm.uiState.value.totalCartCount)

        vm.removeFromCart(neo.id, neo.variants.first())
        assertEquals(initialCount, vm.uiState.value.totalCartCount)
        assertEquals(initialSubtotal, vm.uiState.value.cartSubtotalBdt)
    }

    @Test
    fun `viewModel wishlist compare search and filters work deterministically`() {
        val vm = DroneFlyViewModel()
        val air3s = PreviewCatalogRepository.products.first { it.id == "df-air3s" }
        val neo = PreviewCatalogRepository.products.first { it.id == "df-neo" }

        // Wishlist toggle
        val wasWishlisted = air3s.id in vm.uiState.value.wishlistIds
        vm.toggleWishlist(air3s.id)
        assertEquals(!wasWishlisted, air3s.id in vm.uiState.value.wishlistIds)

        // Compare limit max 3
        vm.toggleCompare(neo.id)
        assertEquals(3, vm.uiState.value.compareIds.size)
        vm.toggleCompare("df-avata2")
        assertEquals(3, vm.uiState.value.compareIds.size)

        // Search
        vm.updateSearchQuery("Matrice")
        val results = vm.uiState.value.searchResults
        assertEquals(1, results.size)
        assertEquals("DJI Matrice 350 RTK", results.first().name)
        vm.commitSearchToHistory("Matrice")
        assertEquals("Matrice", vm.uiState.value.searchHistory.first())

        // Filter & sort
        vm.updateFilterState {
            it.copy(inStockOnly = true, sortOption = SortOption.PRICE_LOW_HIGH)
        }
        val filtered = vm.uiState.value.filteredProducts
        assertTrue(filtered.isNotEmpty())
        assertTrue(filtered.all { it.stockStatus == StockStatus.IN_STOCK })
        assertEquals(filtered.map { it.priceBdt }.sorted(), filtered.map { it.priceBdt })

        // Theme & Language
        vm.setThemePreference(ThemePreference.DARK)
        assertEquals(ThemePreference.DARK, vm.uiState.value.themePreference)
    }

    @Test
    fun `verified support contact info matches Drone Fly BD hotline and address`() {
        val support = PreviewCatalogRepository.supportInfo
        assertEquals("09617356923", support.hotline)
        assertEquals("admin@droneflybd.com", support.email)
        assertEquals("+8801846744938", support.whatsappPrimary)
        assertEquals(100, support.insideDhakaShippingBdt)
        assertEquals(200, support.outsideDhakaShippingBdt)
        assertEquals(2020, support.foundedYear)
        assertTrue(support.showroomAddressEn.contains("Kuril Chowrasta"))
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-mini4pro" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-mini5pro" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-mavic4pro" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-lito-x1" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-action6" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-pocket3" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-om8p" })
        assertNotNull(PreviewCatalogRepository.products.find { it.id == "df-k3max" })
    }

    @Test
    fun `mainActivity has no WebView dependency`() {
        val fields = MainActivity::class.java.declaredFields.map { it.type.name }
        assertFalse(fields.any { it.contains("WebView", ignoreCase = true) })
    }

    @Test
    fun `external url allowlist blocks non-https and untrusted domains`() {
        assertTrue(InputValidators.isAllowedExternalHttpsUrl("https://www.droneflybd.com/"))
        assertTrue(InputValidators.isAllowedExternalHttpsUrl("https://wa.me/8801846744938"))
        assertTrue(InputValidators.isAllowedExternalHttpsUrl("https://www.facebook.com/droneflybdofficial"))
        assertTrue(InputValidators.isAllowedExternalHttpsUrl("https://www.youtube.com/@droneflybdofficial"))
        assertFalse(InputValidators.isAllowedExternalHttpsUrl("http://www.droneflybd.com/"))
        assertFalse(InputValidators.isAllowedExternalHttpsUrl("javascript:alert(1)"))
        assertFalse(InputValidators.isAllowedExternalHttpsUrl("https://evil.example/phish"))
    }

    @Test
    fun `input validators reject malformed email and phone numbers`() {
        assertTrue(InputValidators.isValidEmail("customer@droneflybd.com"))
        assertFalse(InputValidators.isValidEmail("a@."))
        assertTrue(InputValidators.isValidBangladeshPhone("+8801846744938"))
        assertTrue(InputValidators.isValidBangladeshPhone("01302826329"))
        assertFalse(InputValidators.isValidBangladeshPhone("0000000000"))
        assertEquals("Hello World", InputValidators.sanitizeSingleLine("Hello\r\nWorld"))
    }
}
