package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.AddShoppingCart
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.Product
import com.example.ui.components.DroneFlySubTopBar
import com.example.ui.components.ProductCard
import com.example.ui.components.StockBadgePill
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.PreOrderAmber
import com.example.ui.theme.SaleCrimson
import com.example.ui.theme.StockEmerald
import com.example.util.AppCopy
import com.example.util.formatBdt
import com.example.util.safeShareText
import com.example.viewmodel.DroneFlyUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProductDetailScreen(
    product: Product,
    uiState: DroneFlyUiState,
    onBack: () -> Unit,
    onCartClick: () -> Unit,
    onToggleWishlist: (String) -> Unit,
    onToggleCompare: (String) -> Unit,
    onOpenEmi: () -> Unit,
    onAddToCart: (Product, String) -> Unit,
    onBuyNow: (Product, String) -> Unit,
    onRelatedProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit
) {
    val lang = uiState.language
    val context = LocalContext.current
    val isWishlisted = product.id in uiState.wishlistIds
    val isCompared = product.id in uiState.compareIds
    var selectedVariant by remember(product.id) { mutableStateOf(product.variants.first()) }
    val galleryPagerState = rememberPagerState(pageCount = { product.galleryRes.size })
    val relatedProducts = uiState.allProducts.filter { it.id != product.id && it.categoryId == product.categoryId }
        .ifEmpty { uiState.allProducts.filter { it.id != product.id }.take(4) }

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = product.seriesTag,
                cartCount = uiState.totalCartCount,
                onBack = onBack,
                onCartClick = onCartClick
            )
        },
        bottomBar = {
            Surface(
                tonalElevation = 6.dp,
                shadowElevation = 8.dp,
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { onAddToCart(product, selectedVariant) },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("detail_add_to_cart"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Rounded.AddShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(AppCopy.addToCart(lang))
                    }
                    Button(
                        onClick = { onBuyNow(product, selectedVariant) },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("detail_buy_now"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(AppCopy.buyNow(lang))
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Image Gallery Pager
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(290.dp)
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                ) {
                    HorizontalPager(state = galleryPagerState) { page ->
                        Image(
                            painter = painterResource(id = product.galleryRes[page]),
                            contentDescription = product.name,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                            shadowElevation = 2.dp
                        ) {
                            IconButton(onClick = { onToggleWishlist(product.id) }) {
                                Icon(
                                    imageVector = if (isWishlisted) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = "Wishlist",
                                    tint = if (isWishlisted) SaleCrimson else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                            shadowElevation = 2.dp
                        ) {
                            IconButton(
                                onClick = {
                                    context.safeShareText(
                                        subject = product.name,
                                        body = "${product.name} (${formatBdt(product.priceBdt)}) at Drone Fly BD — https://www.droneflybd.com/"
                                    )
                                }
                            ) {
                                Icon(Icons.Outlined.Share, contentDescription = "Share Product")
                            }
                        }
                    }

                    if (product.galleryRes.size > 1) {
                        Row(
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(bottom = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            repeat(product.galleryRes.size) { idx ->
                                Box(
                                    modifier = Modifier
                                        .size(if (galleryPagerState.currentPage == idx) 9.dp else 6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (galleryPagerState.currentPage == idx) MaterialTheme.colorScheme.secondary
                                            else MaterialTheme.colorScheme.surface.copy(alpha = 0.7f)
                                        )
                                )
                            }
                        }
                    }
                }
            }

            // Title, Stock, Rating, Price
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            StockBadgePill(status = product.stockStatus, language = lang)
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.surfaceContainer
                            ) {
                                Text(
                                    text = product.brand,
                                    style = MaterialTheme.typography.labelSmall,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Rounded.Star, contentDescription = null, tint = PreOrderAmber, modifier = Modifier.size(16.dp))
                            Text(
                                text = "${product.rating} (${product.reviewCount})",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }

                    Text(
                        text = product.name,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Row(
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = formatBdt(product.priceBdt),
                            style = MaterialTheme.typography.displaySmall.copy(fontFamily = JetBrainsMono),
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (product.originalPriceBdt != null) {
                            Text(
                                text = formatBdt(product.originalPriceBdt),
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = JetBrainsMono,
                                    textDecoration = TextDecoration.LineThrough
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                    }

                    Text(
                        text = if (lang == AppLanguage.BN) product.shortSummaryBn else product.shortSummaryEn,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Variant Selector
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "প্যাকেজ / কম্বো নির্বাচন" else "Select Configuration",
                        style = MaterialTheme.typography.titleMedium
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        product.variants.forEach { variant ->
                            FilterChip(
                                selected = selectedVariant == variant,
                                onClick = { selectedVariant = variant },
                                label = { Text(variant) }
                            )
                        }
                    }
                }
            }

            // EMI & Warranty & Compare Action Cards
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val monthlySample = product.priceBdt / product.maxEmiMonths
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(onClick = onOpenEmi),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(Icons.Outlined.CreditCard, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = AppCopy.emiUpTo(product.maxEmiMonths, monthlySample, lang),
                                    style = MaterialTheme.typography.titleSmall
                                )
                                Text(
                                    text = if (lang == AppLanguage.BN) "৩২টি পর্যন্ত ব্যাংক কার্ড ইএমআই (ব্যাংক শর্ত প্রযোজ্য)" else "Up to 32 partner banks • Tap for EMI calculator",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(Icons.Outlined.VerifiedUser, contentDescription = null, tint = StockEmerald)
                                Text(product.specs.warranty, style = MaterialTheme.typography.bodyMedium)
                            }
                            HorizontalDivider()
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(Icons.Outlined.LocalShipping, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Text(
                                    text = if (lang == AppLanguage.BN) product.deliveryNoteBn else product.deliveryNoteEn,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }

                    OutlinedButton(
                        onClick = { onToggleCompare(product.id) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Outlined.Balance, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (isCompared) {
                                if (lang == AppLanguage.BN) "তুলনা তালিকা থেকে সরান" else "Added to Compare (Tap to Remove)"
                            } else {
                                if (lang == AppLanguage.BN) "অন্য মডেলের সাথে তুলনা করুন" else "Add to Compare Models"
                            }
                        )
                    }
                }
            }

            // Highlights
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "প্রধান বৈশিষ্ট্য" else "Key Highlights",
                        style = MaterialTheme.typography.titleLarge
                    )
                    product.highlights.forEach { hl ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = StockEmerald, modifier = Modifier.size(17.dp))
                            Text(hl, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }

            // Technical Specs Matrix
            item {
                Column(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.BN) "টেকনিক্যাল স্পেসিফিকেশন" else "Technical Specifications",
                        style = MaterialTheme.typography.titleLarge
                    )
                    val specRows = listOf(
                        "Camera" to product.specs.camera,
                        "Flight Time" to product.specs.flightTime,
                        "Max Range" to product.specs.maxRange,
                        "Weight" to product.specs.weight,
                        "Obstacle Sensor" to product.specs.sensor,
                        "Video" to product.specs.videoResolution,
                        "Battery" to product.specs.battery,
                        "Controller" to product.specs.controller,
                        "Warranty" to product.specs.warranty
                    )
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            specRows.forEachIndexed { idx, (label, value) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 11.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.weight(0.4f)
                                    )
                                    Text(
                                        text = value,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                        modifier = Modifier.weight(0.6f)
                                    )
                                }
                                if (idx < specRows.lastIndex) HorizontalDivider()
                            }
                        }
                    }
                }
            }

            // Related Products
            if (relatedProducts.isNotEmpty()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = if (lang == AppLanguage.BN) "সম্পর্কিত পণ্য" else "Related & Similar Models",
                            style = MaterialTheme.typography.titleLarge,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        )
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(relatedProducts, key = { it.id }) { related ->
                                ProductCard(
                                    product = related,
                                    isWishlisted = related.id in uiState.wishlistIds,
                                    language = lang,
                                    onCardClick = { onRelatedProductClick(related) },
                                    onQuickViewClick = { onQuickView(related) },
                                    onToggleWishlist = { onToggleWishlist(related.id) },
                                    onAddToCart = { onAddToCart(related, related.variants.first()) },
                                    modifier = Modifier.width(185.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CompareScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit,
    onRemoveCompare: (String) -> Unit,
    onAddCompare: (String) -> Unit,
    onProductClick: (Product) -> Unit
) {
    val lang = uiState.language
    val selected = uiState.compareProducts
    val availableToAdd = uiState.allProducts.filter { it.id !in uiState.compareIds }

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = AppCopy.compareTitle(lang),
                cartCount = uiState.totalCartCount,
                onBack = onBack
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (availableToAdd.isNotEmpty() && selected.size < 3) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (lang == AppLanguage.BN) "তুলনার জন্য মডেল যোগ করুন (সর্বোচ্চ ৩টি)" else "Add model to compare (up to 3)",
                            style = MaterialTheme.typography.titleSmall
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(availableToAdd, key = { it.id }) { prod ->
                                FilterChip(
                                    selected = false,
                                    onClick = { onAddCompare(prod.id) },
                                    label = { Text("+ ${prod.name}") }
                                )
                            }
                        }
                    }
                }
            }

            if (selected.isEmpty()) {
                item {
                    Text(
                        text = if (lang == AppLanguage.BN) "তুলনার জন্য কোনো মডেল নির্বাচিত নেই।" else "Select 2 or 3 drones above to compare specifications side-by-side.",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else {
                item {
                    val hScroll = rememberScrollState()
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.horizontalScroll(hScroll)) {
                            // Header Row
                            Row(modifier = Modifier.padding(12.dp)) {
                                Box(modifier = Modifier.width(110.dp)) {
                                    Text(
                                        text = if (lang == AppLanguage.BN) "স্পেসিফিকেশন" else "Attribute",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                selected.forEach { prod ->
                                    Column(
                                        modifier = Modifier
                                            .width(154.dp)
                                            .padding(horizontal = 6.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Image(
                                                painter = painterResource(id = prod.imageRes),
                                                contentDescription = prod.name,
                                                modifier = Modifier
                                                    .size(56.dp)
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .clickable { onProductClick(prod) },
                                                contentScale = ContentScale.Crop
                                            )
                                            IconButton(onClick = { onRemoveCompare(prod.id) }) {
                                                Icon(Icons.Rounded.Close, contentDescription = "Remove", modifier = Modifier.size(18.dp))
                                            }
                                        }
                                        Text(
                                            text = prod.name,
                                            style = MaterialTheme.typography.titleSmall,
                                            maxLines = 2
                                        )
                                        Text(
                                            text = formatBdt(prod.priceBdt),
                                            style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                                            color = MaterialTheme.colorScheme.secondary
                                        )
                                    }
                                }
                            }
                            HorizontalDivider()

                            val rows: List<Pair<String, (Product) -> String>> = listOf(
                                "Camera" to { it.specs.camera },
                                "Flight Time" to { it.specs.flightTime },
                                "Max Range" to { it.specs.maxRange },
                                "Weight" to { it.specs.weight },
                                "Sensor" to { it.specs.sensor },
                                "Video" to { it.specs.videoResolution },
                                "Battery" to { it.specs.battery },
                                "Controller" to { it.specs.controller },
                                "Warranty" to { it.specs.warranty }
                            )
                            rows.forEachIndexed { idx, (attr, extractor) ->
                                Row(
                                    modifier = Modifier
                                        .background(
                                            if (idx % 2 == 0) MaterialTheme.colorScheme.surface
                                            else MaterialTheme.colorScheme.surfaceContainerLow
                                        )
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = attr,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.width(110.dp)
                                    )
                                    selected.forEach { prod ->
                                        Text(
                                            text = extractor(prod),
                                            style = MaterialTheme.typography.bodySmall,
                                            modifier = Modifier
                                                .width(154.dp)
                                                .padding(horizontal = 6.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
