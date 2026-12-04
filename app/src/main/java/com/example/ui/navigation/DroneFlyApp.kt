package com.example.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.AppLanguage
import com.example.model.ThemePreference
import com.example.ui.components.DroneFlyBrandTopBar
import com.example.ui.components.DroneFlyNavigationDrawer
import com.example.ui.components.DroneFlySubTopBar
import com.example.ui.components.QuickViewBottomSheet
import kotlinx.coroutines.launch
import com.example.ui.screens.AccountScreen
import com.example.ui.screens.CartScreen
import com.example.ui.screens.CategoriesScreen
import com.example.ui.screens.CheckoutPreviewScreen
import com.example.ui.screens.CompareScreen
import com.example.ui.screens.EmiCalculatorScreen
import com.example.ui.screens.EnterpriseScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.NewsScreen
import com.example.ui.screens.ProductDetailScreen
import com.example.ui.screens.ProductListScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SupportScreen
import com.example.ui.screens.WishlistScreen
import com.example.ui.theme.DroneFlyTheme
import com.example.util.AppCopy
import com.example.viewmodel.DroneFlyViewModel

object DroneFlyRoutes {
    const val HOME = "home"
    const val CATEGORIES = "categories"
    const val SEARCH = "search"
    const val WISHLIST = "wishlist"
    const val ACCOUNT = "account"
    const val PRODUCT_LIST = "product_list"
    const val PRODUCT_DETAIL = "product_detail"
    const val CART = "cart"
    const val CHECKOUT = "checkout"
    const val COMPARE = "compare"
    const val EMI = "emi"
    const val ENTERPRISE = "enterprise"
    const val NEWS = "news"
    const val SUPPORT = "support"
}

private data class BottomTab(
    val route: String,
    val labelEn: String,
    val labelBn: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val bottomTabs = listOf(
    BottomTab(DroneFlyRoutes.HOME, "Home", "হোম", Icons.Rounded.Home, Icons.Outlined.Home),
    BottomTab(DroneFlyRoutes.CATEGORIES, "Categories", "ক্যাটাগরি", Icons.Rounded.GridView, Icons.Outlined.GridView),
    BottomTab(DroneFlyRoutes.SEARCH, "Search", "খুঁজুন", Icons.Rounded.Search, Icons.Outlined.Search),
    BottomTab(DroneFlyRoutes.WISHLIST, "Wishlist", "উইশলিস্ট", Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder),
    BottomTab(DroneFlyRoutes.ACCOUNT, "Account", "অ্যাকাউন্ট", Icons.Rounded.Person, Icons.Outlined.PersonOutline)
)

@Composable
fun DroneFlyApp(
    viewModel: DroneFlyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val useDark = when (uiState.themePreference) {
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
        ThemePreference.SYSTEM -> isSystemInDarkTheme()
    }

    DroneFlyTheme(darkTheme = useDark) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val snackbarHostState = remember { SnackbarHostState() }
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
        val scope = rememberCoroutineScope()

        LaunchedEffect(uiState.snackbarMessage) {
            val msg = uiState.snackbarMessage
            if (msg != null) {
                snackbarHostState.showSnackbar(msg)
                viewModel.consumeSnackbar()
            }
        }

        val isTopLevelTab = currentRoute in setOf(
            DroneFlyRoutes.HOME,
            DroneFlyRoutes.CATEGORIES,
            DroneFlyRoutes.SEARCH,
            DroneFlyRoutes.WISHLIST,
            DroneFlyRoutes.ACCOUNT
        )

        val topLevelRouteSet = setOf(
            DroneFlyRoutes.HOME,
            DroneFlyRoutes.CATEGORIES,
            DroneFlyRoutes.SEARCH,
            DroneFlyRoutes.WISHLIST,
            DroneFlyRoutes.ACCOUNT
        )

        val navigateToTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        val navigateFromDrawer: (String) -> Unit = { route ->
            scope.launch { drawerState.close() }
            if (route in topLevelRouteSet) {
                navigateToTab(route)
            } else {
                if (route == DroneFlyRoutes.NEWS) {
                    viewModel.openNewsArticle(null)
                }
                navController.navigate(route) {
                    launchSingleTop = true
                }
            }
        }

        BackHandler(enabled = drawerState.isOpen) {
            scope.launch { drawerState.close() }
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = isTopLevelTab || drawerState.isOpen,
            drawerContent = {
                DroneFlyNavigationDrawer(
                    language = uiState.language,
                    themePreference = uiState.themePreference,
                    categories = uiState.categories,
                    cartCount = uiState.totalCartCount,
                    wishlistCount = uiState.wishlistIds.size,
                    compareCount = uiState.compareIds.size,
                    currentRoute = currentRoute,
                    onClose = { scope.launch { drawerState.close() } },
                    onNavigateRoute = navigateFromDrawer,
                    onSelectCategory = { catId ->
                        scope.launch { drawerState.close() }
                        viewModel.setCategoryFilter(catId)
                        navController.navigate(DroneFlyRoutes.PRODUCT_LIST) {
                            launchSingleTop = true
                        }
                    },
                    onToggleLanguage = {
                        val next = if (uiState.language == AppLanguage.EN) AppLanguage.BN else AppLanguage.EN
                        viewModel.setLanguage(next)
                    },
                    onToggleDarkMode = {
                        val next = if (useDark) ThemePreference.LIGHT else ThemePreference.DARK
                        viewModel.setThemePreference(next)
                    }
                )
            }
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val isExpandedWidth = maxWidth >= 600.dp

                Row(modifier = Modifier.fillMaxSize()) {
                    if (isExpandedWidth && isTopLevelTab) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            bottomTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToTab(tab.route) },
                                    icon = {
                                        BadgedBox(
                                            badge = {
                                                if (tab.route == DroneFlyRoutes.WISHLIST && uiState.wishlistIds.isNotEmpty()) {
                                                    Badge { Text(uiState.wishlistIds.size.toString()) }
                                                }
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                contentDescription = tab.labelEn
                                            )
                                        }
                                    },
                                    label = {
                                        Text(if (uiState.language == AppLanguage.BN) tab.labelBn else tab.labelEn)
                                    }
                                )
                            }
                        }
                    }

                    Scaffold(
                        contentWindowInsets = WindowInsets(0.dp),
                        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                        topBar = {
                            if (isTopLevelTab) {
                                DroneFlyBrandTopBar(
                                    cartCount = uiState.totalCartCount,
                                    compareCount = uiState.compareIds.size,
                                    language = uiState.language,
                                    onMenuClick = { scope.launch { drawerState.open() } },
                                    onCartClick = { navController.navigate(DroneFlyRoutes.CART) },
                                    onCompareClick = { navController.navigate(DroneFlyRoutes.COMPARE) },
                                    onEmiClick = { navController.navigate(DroneFlyRoutes.EMI) },
                                    onCatalogClick = {
                                        viewModel.setCategoryFilter(null)
                                        navController.navigate(DroneFlyRoutes.PRODUCT_LIST)
                                    },
                                    onToggleLanguage = {
                                        val next = if (uiState.language == AppLanguage.EN) AppLanguage.BN else AppLanguage.EN
                                        viewModel.setLanguage(next)
                                    }
                                )
                            }
                        },
                        bottomBar = {
                            if (!isExpandedWidth && isTopLevelTab) {
                                NavigationBar(
                                    windowInsets = WindowInsets.navigationBars,
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 4.dp
                                ) {
                                    bottomTabs.forEach { tab ->
                                        val selected = currentRoute == tab.route
                                        NavigationBarItem(
                                            selected = selected,
                                            onClick = { navigateToTab(tab.route) },
                                            modifier = Modifier.testTag("bottom_nav_${tab.route}"),
                                            icon = {
                                                BadgedBox(
                                                    badge = {
                                                        if (tab.route == DroneFlyRoutes.WISHLIST && uiState.wishlistIds.isNotEmpty()) {
                                                            Badge(containerColor = MaterialTheme.colorScheme.secondary) {
                                                                Text(uiState.wishlistIds.size.toString())
                                                            }
                                                        }
                                                    }
                                                ) {
                                                    Icon(
                                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                        contentDescription = tab.labelEn
                                                    )
                                                }
                                            },
                                            label = {
                                                Text(
                                                    text = if (uiState.language == AppLanguage.BN) tab.labelBn else tab.labelEn,
                                                    maxLines = 1
                                                )
                                            },
                                            colors = NavigationBarItemDefaults.colors(
                                                selectedIconColor = MaterialTheme.colorScheme.secondary,
                                                selectedTextColor = MaterialTheme.colorScheme.secondary,
                                                indicatorColor = MaterialTheme.colorScheme.primaryContainer
                                            )
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        NavHost(
                            navController = navController,
                            startDestination = DroneFlyRoutes.HOME,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            composable(DroneFlyRoutes.HOME) {
                                HomeScreen(
                                    uiState = uiState,
                                    onCategoryClick = { catId ->
                                    viewModel.setCategoryFilter(catId)
                                    navController.navigate(DroneFlyRoutes.PRODUCT_LIST)
                                },
                                onSeeAllSection = { catId ->
                                    viewModel.setCategoryFilter(catId)
                                    navController.navigate(DroneFlyRoutes.PRODUCT_LIST)
                                },
                                onProductClick = { product ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${product.id}")
                                },
                                onQuickView = { viewModel.openQuickView(it) },
                                onToggleWishlist = { viewModel.toggleWishlist(it) },
                                onAddToCart = { viewModel.addToCart(it) },
                                onOpenEmi = { navController.navigate(DroneFlyRoutes.EMI) },
                                onOpenCompare = { navController.navigate(DroneFlyRoutes.COMPARE) },
                                onOpenEnterprise = { navController.navigate(DroneFlyRoutes.ENTERPRISE) },
                                onOpenNews = { article ->
                                    viewModel.openNewsArticle(article)
                                    navController.navigate(DroneFlyRoutes.NEWS)
                                },
                                onOpenSupport = { navController.navigate(DroneFlyRoutes.SUPPORT) }
                            )
                        }

                        composable(DroneFlyRoutes.CATEGORIES) {
                            CategoriesScreen(
                                uiState = uiState,
                                onCategorySelected = { catId ->
                                    viewModel.setCategoryFilter(catId)
                                    navController.navigate(DroneFlyRoutes.PRODUCT_LIST)
                                },
                                onOpenEnterprise = { navController.navigate(DroneFlyRoutes.ENTERPRISE) }
                            )
                        }

                        composable(DroneFlyRoutes.SEARCH) {
                            SearchScreen(
                                uiState = uiState,
                                onQueryChange = { viewModel.updateSearchQuery(it) },
                                onCommitQuery = { viewModel.commitSearchToHistory(it) },
                                onClearHistory = { viewModel.clearSearchHistory() },
                                onProductClick = { product ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${product.id}")
                                },
                                onQuickView = { viewModel.openQuickView(it) },
                                onToggleWishlist = { viewModel.toggleWishlist(it) },
                                onAddToCart = { viewModel.addToCart(it) }
                            )
                        }

                        composable(DroneFlyRoutes.WISHLIST) {
                            WishlistScreen(
                                uiState = uiState,
                                onProductClick = { product ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${product.id}")
                                },
                                onQuickView = { viewModel.openQuickView(it) },
                                onToggleWishlist = { viewModel.toggleWishlist(it) },
                                onAddToCart = { viewModel.addToCart(it) },
                                onBrowseCatalog = {
                                    viewModel.setCategoryFilter(null)
                                    navController.navigate(DroneFlyRoutes.PRODUCT_LIST)
                                }
                            )
                        }

                        composable(DroneFlyRoutes.ACCOUNT) {
                            AccountScreen(
                                uiState = uiState,
                                onSetLanguage = { viewModel.setLanguage(it) },
                                onSetTheme = { viewModel.setThemePreference(it) },
                                onOpenCompare = { navController.navigate(DroneFlyRoutes.COMPARE) },
                                onOpenEmi = { navController.navigate(DroneFlyRoutes.EMI) },
                                onOpenEnterprise = { navController.navigate(DroneFlyRoutes.ENTERPRISE) },
                                onOpenNews = {
                                    viewModel.openNewsArticle(null)
                                    navController.navigate(DroneFlyRoutes.NEWS)
                                },
                                onOpenSupport = { navController.navigate(DroneFlyRoutes.SUPPORT) }
                            )
                        }

                        composable(DroneFlyRoutes.PRODUCT_LIST) {
                            Scaffold(
                                topBar = {
                                    DroneFlySubTopBar(
                                        title = if (uiState.language == AppLanguage.BN) "সকল পণ্য" else "Catalog",
                                        cartCount = uiState.totalCartCount,
                                        onBack = { navController.popBackStack() },
                                        onCartClick = { navController.navigate(DroneFlyRoutes.CART) }
                                    )
                                }
                            ) { subPadding ->
                                ProductListScreen(
                                    uiState = uiState,
                                    onSelectCategory = { viewModel.setCategoryFilter(it) },
                                    onUpdateFilter = { viewModel.updateFilterState(it) },
                                    onResetFilters = { viewModel.resetFilters() },
                                    onProductClick = { product ->
                                        navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${product.id}")
                                    },
                                    onQuickView = { viewModel.openQuickView(it) },
                                    onToggleWishlist = { viewModel.toggleWishlist(it) },
                                    onAddToCart = { viewModel.addToCart(it) },
                                    modifier = Modifier.padding(subPadding)
                                )
                            }
                        }

                        composable(
                            route = "${DroneFlyRoutes.PRODUCT_DETAIL}/{productId}",
                            arguments = listOf(navArgument("productId") { type = NavType.StringType })
                        ) { entry ->
                            val productId = entry.arguments?.getString("productId") ?: ""
                            val product = viewModel.getProductById(productId) ?: uiState.allProducts.first()
                            ProductDetailScreen(
                                product = product,
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onCartClick = { navController.navigate(DroneFlyRoutes.CART) },
                                onToggleWishlist = { viewModel.toggleWishlist(it) },
                                onToggleCompare = { viewModel.toggleCompare(it) },
                                onOpenEmi = { navController.navigate(DroneFlyRoutes.EMI) },
                                onAddToCart = { prod, variant -> viewModel.addToCart(prod, variant) },
                                onBuyNow = { prod, variant ->
                                    viewModel.addToCart(prod, variant)
                                    navController.navigate(DroneFlyRoutes.CHECKOUT)
                                },
                                onRelatedProductClick = { rel ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${rel.id}")
                                },
                                onQuickView = { viewModel.openQuickView(it) }
                            )
                        }

                        composable(DroneFlyRoutes.CART) {
                            CartScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onUpdateQty = { id, variant, delta -> viewModel.updateCartQuantity(id, variant, delta) },
                                onRemoveItem = { id, variant -> viewModel.removeFromCart(id, variant) },
                                onProductClick = { prod ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${prod.id}")
                                },
                                onProceedToCheckout = { navController.navigate(DroneFlyRoutes.CHECKOUT) }
                            )
                        }

                        composable(DroneFlyRoutes.CHECKOUT) {
                            CheckoutPreviewScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(DroneFlyRoutes.COMPARE) {
                            CompareScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() },
                                onRemoveCompare = { viewModel.toggleCompare(it) },
                                onAddCompare = { viewModel.toggleCompare(it) },
                                onProductClick = { prod ->
                                    navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${prod.id}")
                                }
                            )
                        }

                        composable(DroneFlyRoutes.EMI) {
                            EmiCalculatorScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(DroneFlyRoutes.ENTERPRISE) {
                            EnterpriseScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(DroneFlyRoutes.NEWS) {
                            NewsScreen(
                                uiState = uiState,
                                initialArticle = uiState.selectedNewsArticle,
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(DroneFlyRoutes.SUPPORT) {
                            SupportScreen(
                                uiState = uiState,
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }

                val quickViewProd = uiState.quickViewProduct
                if (quickViewProd != null) {
                    QuickViewBottomSheet(
                        product = quickViewProd,
                        language = uiState.language,
                        onDismiss = { viewModel.openQuickView(null) },
                        onAddToCart = { variant -> viewModel.addToCart(quickViewProd, variant) },
                        onOpenFullDetails = {
                            navController.navigate("${DroneFlyRoutes.PRODUCT_DETAIL}/${quickViewProd.id}")
                        }
                    )
                }
            }
        }
    }
}
