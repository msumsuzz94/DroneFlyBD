package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.SortOption
import com.example.ui.navigation.DroneFlyApp
import com.example.ui.navigation.DroneFlyRoutes
import com.example.viewmodel.DroneFlyViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class DroneFlyUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun `home renders advanced header with menu button and no search bar`() {
        composeTestRule.setContent { DroneFlyApp() }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithText("DRONE FLY BD").assertIsDisplayed()
        composeTestRule.onNodeWithTag("open_menu_drawer_button").assertIsDisplayed()
        composeTestRule.onNodeWithTag("home_search_bar").assertDoesNotExist()

        // Toggle EN -> BN
        composeTestRule.onNodeWithTag("language_toggle_button").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithText("হোম").assertIsDisplayed()
        composeTestRule.onNodeWithText("ক্যাটাগরি").assertIsDisplayed()
    }

    @Test
    fun `navigation across all 5 tabs and search filtering works`() {
        composeTestRule.setContent { DroneFlyApp() }
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("bottom_nav_${DroneFlyRoutes.CATEGORIES}").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Browse Categories").assertIsDisplayed()

        composeTestRule.onNodeWithTag("bottom_nav_${DroneFlyRoutes.SEARCH}").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("search_input_field").performTextInput("Matrice")
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("DJI Matrice 350 RTK").assertIsDisplayed()

        composeTestRule.onNodeWithTag("bottom_nav_${DroneFlyRoutes.WISHLIST}").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("DJI Mini 4 Pro (RC 2 Fly More)").assertIsDisplayed()

        composeTestRule.onNodeWithTag("bottom_nav_${DroneFlyRoutes.ACCOUNT}").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("account_signin_button").assertIsDisplayed()
    }

    @Test
    fun `cart and checkout preview enforce validation without faking orders`() {
        composeTestRule.setContent { DroneFlyApp() }
        composeTestRule.waitForIdle()

        // Open Cart from top bar
        composeTestRule.onNodeWithTag("top_cart_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Shopping Cart").assertIsDisplayed()

        // Proceed to Checkout Preview
        composeTestRule.onNodeWithTag("proceed_checkout_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Checkout Preview").assertIsDisplayed()

        // Attempt submit with blank fields -> should display validation error, never fake success
        composeTestRule.onNodeWithTag("checkout_submit_button").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("checkout_validation_error").assertIsDisplayed()
    }

    @Test
    fun `viewModel cart wishlist compare and filtering logic is deterministic`() {
        val vm = DroneFlyViewModel()
        val air3s = PreviewCatalogRepository.products.first { it.id == "df-air3s" }
        val neo = PreviewCatalogRepository.products.first { it.id == "df-neo" }

        val initialCount = vm.uiState.value.totalCartCount
        vm.addToCart(air3s)
        assertEquals(initialCount + 1, vm.uiState.value.totalCartCount)

        vm.updateCartQuantity(air3s.id, air3s.variants.first(), -1)
        assertEquals(initialCount, vm.uiState.value.totalCartCount)

        // Compare max limit of 3 models
        vm.toggleCompare(neo.id)
        assertEquals(3, vm.uiState.value.compareIds.size)
        vm.toggleCompare("df-avata2")
        assertEquals(3, vm.uiState.value.compareIds.size)

        // Wishlist toggle
        val hadAir3s = air3s.id in vm.uiState.value.wishlistIds
        vm.toggleWishlist(air3s.id)
        assertEquals(!hadAir3s, air3s.id in vm.uiState.value.wishlistIds)

        // Sorting & filtering
        vm.updateFilterState { it.copy(sortOption = SortOption.PRICE_LOW_HIGH) }
        val sortedPrices = vm.uiState.value.filteredProducts.map { it.priceBdt }
        assertEquals(sortedPrices.sorted(), sortedPrices)

        // Language switch
        vm.setLanguage(AppLanguage.BN)
        assertEquals(AppLanguage.BN, vm.uiState.value.language)
        assertFalse(vm.uiState.value.allProducts.isEmpty())
        assertTrue(vm.uiState.value.cartSubtotalBdt > 0)
    }
}
