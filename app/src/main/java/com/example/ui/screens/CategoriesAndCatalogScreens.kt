package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Sort
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Clear
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.Product
import com.example.model.SortOption
import com.example.ui.components.ProductCard
import com.example.ui.theme.JetBrainsMono
import com.example.util.AppCopy
import com.example.util.formatBdt
import com.example.viewmodel.CatalogFilterState
import com.example.viewmodel.DroneFlyUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CategoriesScreen(
    uiState: DroneFlyUiState,
    onCategorySelected: (String) -> Unit,
    onOpenEnterprise: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (lang == AppLanguage.BN) "ড্রোন ও অ্যাক্সেসরিজ ক্যাটাগরি" else "Browse Categories",
                    style = MaterialTheme.typography.headlineMedium
                )
                Text(
                    text = if (lang == AppLanguage.BN) "ডিজেআই অফিশিয়াল প্রোডাক্ট লাইনআপ" else "Explore official DJI consumer, creator & enterprise lineups",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        items(uiState.categories, key = { it.id }) { category ->
            val count = uiState.allProducts.count { it.categoryId == category.id }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable {
                        if (category.isEnterprise) onOpenEnterprise()
                        else onCategorySelected(category.id)
                    }
                    .testTag("category_card_${category.id}"),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Image(
                        painter = painterResource(id = category.imageRes),
                        contentDescription = category.titleEn,
                        modifier = Modifier
                            .size(84.dp)
                            .clip(RoundedCornerShape(14.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (lang == AppLanguage.BN) category.titleBn else category.titleEn,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer
                            ) {
                                Text(
                                    text = "$count",
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(
                            text = if (lang == AppLanguage.BN) category.subtitleBn else category.subtitleEn,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            category.subcategories.take(3).forEach { sub ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerLow
                                ) {
                                    Text(
                                        text = sub,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProductListScreen(
    uiState: DroneFlyUiState,
    onSelectCategory: (String?) -> Unit,
    onUpdateFilter: ((CatalogFilterState) -> CatalogFilterState) -> Unit,
    onResetFilters: () -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    var showFilterSheet by remember { mutableStateOf(false) }
    var showSortMenu by remember { mutableStateOf(false) }
    val products = remember(uiState.allProducts, uiState.filterState) { uiState.filteredProducts }

    Column(modifier = modifier.fillMaxSize()) {
        // Category Chips Row
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                FilterChip(
                    selected = uiState.filterState.categoryId == null,
                    onClick = { onSelectCategory(null) },
                    label = { Text(if (lang == AppLanguage.BN) "সব পণ্য" else "All Products") }
                )
            }
            items(uiState.categories, key = { it.id }) { cat ->
                FilterChip(
                    selected = uiState.filterState.categoryId == cat.id,
                    onClick = { onSelectCategory(cat.id) },
                    label = { Text(if (lang == AppLanguage.BN) cat.titleBn else cat.titleEn) }
                )
            }
        }

        // Filter & Sort Toolbar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = if (lang == AppLanguage.BN) "${products.size} টি পণ্য পাওয়া গেছে" else "${products.size} Products",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { showFilterSheet = true }
                        .testTag("catalog_filter_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Outlined.FilterList, contentDescription = null, modifier = Modifier.size(16.dp))
                        Text(if (lang == AppLanguage.BN) "ফিল্টার" else "Filter", style = MaterialTheme.typography.labelLarge)
                    }
                }
                BoxWithConstraints {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { showSortMenu = true }
                            .testTag("catalog_sort_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(Icons.AutoMirrored.Outlined.Sort, contentDescription = null, modifier = Modifier.size(16.dp))
                            Text(
                                text = if (lang == AppLanguage.BN) uiState.filterState.sortOption.labelBn else uiState.filterState.sortOption.labelEn,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                    DropdownMenu(
                        expanded = showSortMenu,
                        onDismissRequest = { showSortMenu = false }
                    ) {
                        SortOption.entries.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(if (lang == AppLanguage.BN) option.labelBn else option.labelEn) },
                                onClick = {
                                    onUpdateFilter { it.copy(sortOption = option) }
                                    showSortMenu = false
                                }
                            )
                        }
                    }
                }
            }
        }

        if (products.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (lang == AppLanguage.BN) "কোনো পণ্য পাওয়া যায়নি" else "No matching drones or accessories",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(8.dp))
                TextButton(onClick = onResetFilters) {
                    Text(if (lang == AppLanguage.BN) "ফিল্টার রিসেট করুন" else "Reset all filters")
                }
            }
        } else {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val columns = if (maxWidth >= 600.dp) 3 else 2
                LazyVerticalGrid(
                    columns = GridCells.Fixed(columns),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(products, key = { it.id }) { product ->
                        ProductCard(
                            product = product,
                            isWishlisted = product.id in uiState.wishlistIds,
                            language = lang,
                            onCardClick = { onProductClick(product) },
                            onQuickViewClick = { onQuickView(product) },
                            onToggleWishlist = { onToggleWishlist(product.id) },
                            onAddToCart = { onAddToCart(product) }
                        )
                    }
                }
            }
        }
    }

    if (showFilterSheet) {
        ModalBottomSheet(onDismissRequest = { showFilterSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "প্রোডাক্ট ফিল্টার" else "Filter Products",
                        style = MaterialTheme.typography.titleLarge
                    )
                    TextButton(onClick = {
                        onResetFilters()
                        showFilterSheet = false
                    }) {
                        Text(if (lang == AppLanguage.BN) "রিসেট" else "Reset")
                    }
                }

                // Brand filter
                Text(if (lang == AppLanguage.BN) "ব্র্যান্ড" else "Brand", style = MaterialTheme.typography.titleSmall)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(null to "All", "DJI" to "DJI", "DJI Enterprise" to "DJI Enterprise", "DJI Agriculture" to "DJI Agriculture")
                        .forEach { (brandVal, label) ->
                            FilterChip(
                                selected = uiState.filterState.selectedBrand == brandVal,
                                onClick = { onUpdateFilter { it.copy(selectedBrand = brandVal) } },
                                label = { Text(label) }
                            )
                        }
                }

                // Availability
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "শুধুমাত্র স্টকে থাকা পণ্য" else "In Stock Only",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Switch(
                        checked = uiState.filterState.inStockOnly,
                        onCheckedChange = { checked -> onUpdateFilter { it.copy(inStockOnly = checked) } }
                    )
                }

                // Price range slider
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(if (lang == AppLanguage.BN) "সর্বোচ্চ বাজেট" else "Max Budget", style = MaterialTheme.typography.titleSmall)
                        Text(
                            text = formatBdt(uiState.filterState.maxPriceBdt),
                            style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Slider(
                        value = uiState.filterState.maxPriceBdt.toFloat(),
                        onValueChange = { value ->
                            onUpdateFilter { it.copy(maxPriceBdt = value.toInt()) }
                        },
                        valueRange = 25000f..2000000f
                    )
                }

                Button(
                    onClick = { showFilterSheet = false },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(if (lang == AppLanguage.BN) "ফলাফল দেখুন (${products.size})" else "Apply (${products.size} items)")
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    uiState: DroneFlyUiState,
    onQueryChange: (String) -> Unit,
    onCommitQuery: (String) -> Unit,
    onClearHistory: () -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val suggestions = listOf("Mini 4 Pro", "DJI Neo", "Air 3S", "Mavic 3 Pro", "Osmo Mobile", "Matrice 350", "Agras T50")

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Spacer(modifier = Modifier.height(4.dp))
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = onQueryChange,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("search_input_field"),
            placeholder = { Text(AppCopy.searchPlaceholder(lang)) },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = "Search") },
            trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { onQueryChange("") }) {
                        Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                    }
                }
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )

        if (uiState.searchQuery.isBlank()) {
            // Trending suggestions
            Text(
                text = if (lang == AppLanguage.BN) "জনপ্রিয় অনুসন্ধান" else "Trending Searches",
                style = MaterialTheme.typography.titleMedium
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                suggestions.forEach { term ->
                    FilterChip(
                        selected = false,
                        onClick = {
                            onQueryChange(term)
                            onCommitQuery(term)
                        },
                        label = { Text(term) }
                    )
                }
            }

            if (uiState.searchHistory.isNotEmpty()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "সাম্প্রতিক অনুসন্ধান" else "Recent Searches",
                        style = MaterialTheme.typography.titleMedium
                    )
                    TextButton(onClick = onClearHistory) {
                        Icon(Icons.Outlined.Clear, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (lang == AppLanguage.BN) "মুছুন" else "Clear")
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    uiState.searchHistory.forEach { item ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onQueryChange(item) },
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.History,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(text = item, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
            }
        } else {
            val results = remember(uiState.allProducts, uiState.searchQuery) { uiState.searchResults }
            Text(
                text = if (lang == AppLanguage.BN) "${results.size} টি ফলাফল" else "${results.size} results for \"${uiState.searchQuery}\"",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (results.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 48.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "কোনো ফলাফল পাওয়া যায়নি" else "No matching products found",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = if (lang == AppLanguage.BN) "অন্য কীওয়ার্ড দিয়ে চেষ্টা করুন" else "Try searching DJI Mini, Air 3S, Osmo, or Matrice.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                    val cols = if (maxWidth >= 600.dp) 3 else 2
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(cols),
                        contentPadding = PaddingValues(bottom = 24.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(results, key = { it.id }) { product ->
                            ProductCard(
                                product = product,
                                isWishlisted = product.id in uiState.wishlistIds,
                                language = lang,
                                onCardClick = {
                                    onCommitQuery(uiState.searchQuery)
                                    onProductClick(product)
                                },
                                onQuickViewClick = { onQuickView(product) },
                                onToggleWishlist = { onToggleWishlist(product.id) },
                                onAddToCart = { onAddToCart(product) }
                            )
                        }
                    }
                }
            }
        }
    }
}
