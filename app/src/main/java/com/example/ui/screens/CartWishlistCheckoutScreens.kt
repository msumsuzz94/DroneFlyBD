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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.Product
import com.example.ui.components.DroneFlySubTopBar
import com.example.ui.components.ProductCard
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.StockEmerald
import com.example.util.AppCopy
import com.example.util.InputValidators
import com.example.util.formatBdt
import com.example.viewmodel.DroneFlyUiState

@Composable
fun WishlistScreen(
    uiState: DroneFlyUiState,
    onProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    onBrowseCatalog: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val items = uiState.wishlistProducts

    if (items.isEmpty()) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow
            ) {
                Icon(
                    imageVector = Icons.Outlined.FavoriteBorder,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier
                        .padding(20.dp)
                        .size(40.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (lang == AppLanguage.BN) "আপনার উইশলিস্ট খালি" else "Your Wishlist is Empty",
                style = MaterialTheme.typography.titleLarge
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (lang == AppLanguage.BN) "পছন্দের ড্রোন বা অ্যাক্সেসরিজ সংরক্ষণ করুন" else "Save DJI drones and creator gear to compare or buy later.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(18.dp))
            Button(onClick = onBrowseCatalog, shape = RoundedCornerShape(12.dp)) {
                Text(if (lang == AppLanguage.BN) "পণ্য দেখুন" else "Explore Catalog")
            }
        }
    } else {
        Column(modifier = modifier.fillMaxSize()) {
            Text(
                text = if (lang == AppLanguage.BN) "উইশলিস্ট (${items.size})" else "Saved Wishlist (${items.size})",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val cols = if (maxWidth >= 600.dp) 3 else 2
                LazyVerticalGrid(
                    columns = GridCells.Fixed(cols),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items, key = { it.id }) { product ->
                        ProductCard(
                            product = product,
                            isWishlisted = true,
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
}

@Composable
fun CartScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit,
    onUpdateQty: (String, String, Int) -> Unit,
    onRemoveItem: (String, String) -> Unit,
    onProductClick: (Product) -> Unit,
    onProceedToCheckout: () -> Unit
) {
    val lang = uiState.language
    var couponInput by remember { mutableStateOf("") }
    var couponNotice by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = AppCopy.cartTitle(lang),
                cartCount = uiState.totalCartCount,
                onBack = onBack
            )
        },
        bottomBar = {
            if (uiState.cartItems.isNotEmpty()) {
                Surface(
                    tonalElevation = 6.dp,
                    shadowElevation = 8.dp,
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = if (lang == AppLanguage.BN) "মোট (${uiState.totalCartCount} টি)" else "Subtotal (${uiState.totalCartCount} items)",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = formatBdt(uiState.cartSubtotalBdt),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = JetBrainsMono,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Button(
                            onClick = onProceedToCheckout,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("proceed_checkout_button"),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(if (lang == AppLanguage.BN) "চেকআউট প্রিভিউতে যান" else "Continue to Checkout Preview")
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        if (uiState.cartItems.isEmpty()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = Icons.Outlined.ShoppingBag,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = MaterialTheme.colorScheme.secondary
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = if (lang == AppLanguage.BN) "আপনার কার্ট খালি" else "Your Cart is Empty",
                    style = MaterialTheme.typography.titleLarge
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedButton(onClick = onBack, shape = RoundedCornerShape(12.dp)) {
                    Text(if (lang == AppLanguage.BN) "শপিংয়ে ফিরে যান" else "Continue Shopping")
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(uiState.cartItems, key = { "${it.product.id}_${it.selectedVariant}" }) { item ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = item.product.imageRes),
                                contentDescription = item.product.name,
                                modifier = Modifier
                                    .size(80.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onProductClick(item.product) },
                                contentScale = ContentScale.Crop
                            )
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = item.product.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        modifier = Modifier.weight(1f)
                                    )
                                    IconButton(
                                        onClick = { onRemoveItem(item.product.id, item.selectedVariant) },
                                        modifier = Modifier.size(28.dp)
                                    ) {
                                        Icon(
                                            Icons.Outlined.DeleteOutline,
                                            contentDescription = "Remove item",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Text(
                                    text = item.selectedVariant,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = formatBdt(item.lineTotalBdt),
                                        style = MaterialTheme.typography.titleMedium.copy(
                                            fontFamily = JetBrainsMono,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            IconButton(
                                                onClick = { onUpdateQty(item.product.id, item.selectedVariant, -1) },
                                                modifier = Modifier.size(34.dp)
                                            ) {
                                                Icon(Icons.Rounded.Remove, contentDescription = "Decrease", modifier = Modifier.size(16.dp))
                                            }
                                            Text(
                                                text = item.quantity.toString(),
                                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = JetBrainsMono),
                                                modifier = Modifier.padding(horizontal = 6.dp)
                                            )
                                            IconButton(
                                                onClick = { onUpdateQty(item.product.id, item.selectedVariant, 1) },
                                                modifier = Modifier.size(34.dp)
                                            ) {
                                                Icon(Icons.Rounded.Add, contentDescription = "Increase", modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Coupon preview
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                OutlinedTextField(
                                    value = couponInput,
                                    onValueChange = { couponInput = it },
                                    placeholder = { Text(if (lang == AppLanguage.BN) "কুপন কোড" else "Coupon code") },
                                    modifier = Modifier.weight(1f),
                                    singleLine = true,
                                    shape = RoundedCornerShape(12.dp)
                                )
                                Button(
                                    onClick = {
                                        couponNotice = if (lang == AppLanguage.BN) {
                                            "কুপন যাচাইকরণ লাইভ লারাভেল /api/v1 এর সাথে যুক্ত হলে কার্যকর হবে।"
                                        } else {
                                            "Coupon validation requires live Laravel /api/v1 connection (no fake discount applied)."
                                        }
                                    },
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.height(54.dp)
                                ) {
                                    Text(if (lang == AppLanguage.BN) "প্রয়োগ" else "Apply")
                                }
                            }
                            if (couponNotice != null) {
                                Text(
                                    text = couponNotice!!,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            HorizontalDivider()
                            SummaryLine(
                                label = if (lang == AppLanguage.BN) "সাবটোটাল" else "Subtotal",
                                value = formatBdt(uiState.cartSubtotalBdt)
                            )
                            if (uiState.cartSavingsBdt > 0) {
                                SummaryLine(
                                    label = if (lang == AppLanguage.BN) "কম্বো সাশ্রয়" else "Instant Savings",
                                    value = "-${formatBdt(uiState.cartSavingsBdt)}",
                                    highlight = true
                                )
                            }
                            SummaryLine(
                                label = if (lang == AppLanguage.BN) "ডেলিভারি (১–২ দিন)" else "Delivery (1–2 Days)",
                                value = if (lang == AppLanguage.BN) "ঢাকা ৳১০০ • বাইরে ৳২০০" else "৳100 Dhaka • ৳200 BD"
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryLine(label: String, value: String, highlight: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontFamily = JetBrainsMono,
                fontWeight = FontWeight.SemiBold
            ),
            color = if (highlight) StockEmerald else MaterialTheme.colorScheme.onSurface
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CheckoutPreviewScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit
) {
    val lang = uiState.language
    var fullName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var selectedDistrict by remember { mutableStateOf("Dhaka") }
    var districtExpanded by remember { mutableStateOf(false) }
    var address by remember { mutableStateOf("") }
    var orderNotes by remember { mutableStateOf("") }
    var selectedShipping by remember { mutableStateOf("Inside Dhaka (1–2 Days) — ৳100") }
    var selectedPayment by remember { mutableStateOf("SSLCommerz (Cards / MFS / EMI)") }
    var validationError by remember { mutableStateOf<String?>(null) }
    var showBackendNoticeDialog by remember { mutableStateOf(false) }

    val support = PreviewCatalogRepository.supportInfo
    val shippingOptions = listOf(
        "Inside Dhaka (1–2 Days) — ৳100",
        "Outside Dhaka (1–2 Days) — ৳200",
        "Kuril Showroom Pickup (Free)"
    )
    val shippingFeeBdt = when {
        selectedShipping.contains("Free") -> 0
        selectedShipping.contains("Outside") -> support.outsideDhakaShippingBdt
        else -> support.insideDhakaShippingBdt
    }
    val estimatedTotalBdt = uiState.cartSubtotalBdt + shippingFeeBdt
    val paymentOptions = listOf(
        "SSLCommerz (Cards / MFS / EMI)",
        "bKash Tokenized Checkout",
        "Nagad Digital Payment",
        "Cash on Delivery (Subject to verification)"
    )

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = AppCopy.checkoutTitle(lang),
                cartCount = uiState.totalCartCount,
                onBack = onBack
            )
        },
        bottomBar = {
            Surface(tonalElevation = 6.dp, shadowElevation = 8.dp) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SummaryLine(
                        label = if (lang == AppLanguage.BN) "ডেলিভারি চার্জ" else "Delivery Fee",
                        value = if (shippingFeeBdt == 0) (if (lang == AppLanguage.BN) "ফ্রি" else "Free") else formatBdt(shippingFeeBdt),
                        highlight = shippingFeeBdt == 0
                    )
                    if (validationError != null) {
                        Text(
                            text = validationError!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("checkout_validation_error")
                        )
                    }
                    Button(
                        onClick = {
                            validationError = when {
                                InputValidators.sanitizeSingleLine(fullName).length < 2 ->
                                    if (lang == AppLanguage.BN) "অনুগ্রহ করে আপনার পুরো নাম লিখুন" else "Please enter your full name."
                                !InputValidators.isValidBangladeshPhone(phone) ->
                                    if (lang == AppLanguage.BN) "সঠিক বাংলাদেশি মোবাইল নম্বর দিন (যেমন 018...)" else "Please enter a valid Bangladesh phone number."
                                !InputValidators.isValidEmail(email) ->
                                    if (lang == AppLanguage.BN) "সঠিক ইমেইল ঠিকানা লিখুন" else "Please enter a valid email address."
                                InputValidators.sanitizeSingleLine(address, 240).length < 5 ->
                                    if (lang == AppLanguage.BN) "বিস্তারিত ডেলিভারি ঠিকানা লিখুন" else "Please enter your delivery address."
                                else -> null
                            }
                            if (validationError == null) {
                                showBackendNoticeDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("checkout_submit_button"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            if (lang == AppLanguage.BN) "অর্ডার যাচাই করুন (${formatBdt(estimatedTotalBdt)})"
                            else "Verify & Submit (${formatBdt(estimatedTotalBdt)})"
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Outlined.Info, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "এটি একটি চেকআউট ইউআই প্রিভিউ। লারাভেল /api/v1 ও পেমেন্ট গেটওয়ে সংযোগ ছাড়া কোনো ভুয়া অর্ডার সম্পন্ন হবে না।"
                            else
                                "UI Preview Only: Real orders and payments are verified strictly by the DroneFlyBD.com Laravel backend.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BN) "১. গ্রাহক ও ডেলিভারি তথ্য" else "1. Customer & Delivery Details",
                        style = MaterialTheme.typography.titleMedium
                    )
                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = { Text(if (lang == AppLanguage.BN) "পুরো নাম" else "Full Name") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = phone,
                        onValueChange = { phone = it },
                        label = { Text(if (lang == AppLanguage.BN) "মোবাইল নম্বর (+880)" else "Phone Number (+880)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text(if (lang == AppLanguage.BN) "ইমেইল" else "Email Address") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenuBox(
                        expanded = districtExpanded,
                        onExpandedChange = { districtExpanded = !districtExpanded }
                    ) {
                        OutlinedTextField(
                            value = selectedDistrict,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(if (lang == AppLanguage.BN) "জেলা" else "District / City") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = districtExpanded) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                            shape = RoundedCornerShape(12.dp)
                        )
                        ExposedDropdownMenu(
                            expanded = districtExpanded,
                            onDismissRequest = { districtExpanded = false }
                        ) {
                            PreviewCatalogRepository.bangladeshDistricts.forEach { district ->
                                DropdownMenuItem(
                                    text = { Text(district) },
                                    onClick = {
                                        selectedDistrict = district
                                        districtExpanded = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = address,
                        onValueChange = { address = it },
                        label = { Text(if (lang == AppLanguage.BN) "বিস্তারিত ঠিকানা" else "Street / House / Area") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2,
                        shape = RoundedCornerShape(12.dp)
                    )
                    OutlinedTextField(
                        value = orderNotes,
                        onValueChange = { orderNotes = it },
                        label = { Text(if (lang == AppLanguage.BN) "অর্ডার নোট (ঐচ্ছিক)" else "Order Notes (Optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp)
                    )
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BN) "২. ডেলিভারি পদ্ধতি" else "2. Shipping Method",
                        style = MaterialTheme.typography.titleMedium
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        shippingOptions.forEach { option ->
                            FilterChip(
                                selected = selectedShipping == option,
                                onClick = { selectedShipping = option },
                                label = { Text(option) }
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BN) "৩. পেমেন্ট গেটওয়ে (ব্যাংকেন্ডে যাচাইকৃত)" else "3. Payment Method",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column {
                            paymentOptions.forEachIndexed { idx, method ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { selectedPayment = method }
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    RadioButton(
                                        selected = selectedPayment == method,
                                        onClick = { selectedPayment = method }
                                    )
                                    Text(method, style = MaterialTheme.typography.bodyMedium)
                                }
                                if (idx < paymentOptions.lastIndex) HorizontalDivider()
                            }
                        }
                    }
                }
            }
        }
    }

    if (showBackendNoticeDialog) {
        AlertDialog(
            onDismissRequest = { showBackendNoticeDialog = false },
            title = {
                Text(if (lang == AppLanguage.BN) "ব্যাংকেন্ড সংযোগ প্রয়োজন" else "Backend Verification Required")
            },
            text = {
                Text(
                    if (lang == AppLanguage.BN)
                        "অর্ডার তৈরি এবং পেমেন্ট ($selectedPayment) যাচাই করার জন্য DroneFlyBD.com-এর লারাভেল /api/v1 চেকআউট এন্ডপয়েন্ট সংযুক্ত করতে হবে। কোনো ভুয়া অর্ডার বা পেমেন্ট দেখানো হয়নি।"
                    else
                        "Submitting an order and verifying $selectedPayment requires connecting the live DroneFlyBD.com Laravel /api/v1 checkout & gateway endpoints. No simulated transaction was executed."
                )
            },
            confirmButton = {
                TextButton(onClick = { showBackendNoticeDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}
