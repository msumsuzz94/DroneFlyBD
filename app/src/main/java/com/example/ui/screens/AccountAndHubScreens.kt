package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Article
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.Language
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.NewsArticle
import com.example.model.ThemePreference
import com.example.ui.components.DroneFlySubTopBar
import com.example.ui.theme.JetBrainsMono
import com.example.util.InputValidators
import com.example.util.formatBdt
import com.example.util.safeDialPhone
import com.example.util.safeOpenUrl
import com.example.util.safeSendEmail
import com.example.viewmodel.DroneFlyUiState

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AccountScreen(
    uiState: DroneFlyUiState,
    onSetLanguage: (AppLanguage) -> Unit,
    onSetTheme: (ThemePreference) -> Unit,
    onOpenCompare: () -> Unit,
    onOpenEmi: () -> Unit,
    onOpenEnterprise: () -> Unit,
    onOpenNews: () -> Unit,
    onOpenSupport: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    var showAuthSheet by remember { mutableStateOf(false) }
    var showOrdersDialog by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Account Sign-in / Profile Card
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.inverseSurface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.14f)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PersonOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.inverseOnSurface,
                                modifier = Modifier
                                    .padding(12.dp)
                                    .size(28.dp)
                            )
                        }
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BN) "ড্রোন ফ্লাই বিডি অ্যাকাউন্ট" else "Drone Fly BD Account",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.inverseOnSurface
                            )
                            Text(
                                text = if (lang == AppLanguage.BN) "গেস্ট প্রিভিউ • লারাভেল স্যাংকটাম লগইন বাকি" else "Guest Preview • Connect Laravel Sanctum Auth",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.78f)
                            )
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { showAuthSheet = true },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("account_signin_button"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            )
                        ) {
                            Text(if (lang == AppLanguage.BN) "সাইন ইন / রেজিস্টার" else "Sign In / Register")
                        }
                    }
                }
            }
        }

        // Language & Theme Controls
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Outlined.Language, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = if (lang == AppLanguage.BN) "ভাষা (Language)" else "Language",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = lang == AppLanguage.EN,
                            onClick = { onSetLanguage(AppLanguage.EN) },
                            label = { Text("English") }
                        )
                        FilterChip(
                            selected = lang == AppLanguage.BN,
                            onClick = { onSetLanguage(AppLanguage.BN) },
                            label = { Text("বাংলা (Bangla)") }
                        )
                    }
                    HorizontalDivider()
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Outlined.DarkMode, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                        Text(
                            text = if (lang == AppLanguage.BN) "থিম মোড" else "Appearance",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ThemePreference.entries.forEach { pref ->
                            FilterChip(
                                selected = uiState.themePreference == pref,
                                onClick = { onSetTheme(pref) },
                                label = { Text(pref.name.lowercase().replaceFirstChar { it.uppercase() }) }
                            )
                        }
                    }
                }
            }
        }

        // Dashboard Menu
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column {
                    AccountMenuItem(
                        icon = Icons.Outlined.LocalShipping,
                        title = if (lang == AppLanguage.BN) "আমার অর্ডার ও ট্র্যাকিং" else "My Orders & Tracking",
                        subtitle = if (lang == AppLanguage.BN) "ব্যাংকেন্ড সিঙ্ক হলে লাইভ অর্ডার দেখাবে" else "Syncs with Laravel /api/v1/orders",
                        onClick = { showOrdersDialog = true }
                    )
                    HorizontalDivider()
                    AccountMenuItem(
                        icon = Icons.Outlined.Balance,
                        title = if (lang == AppLanguage.BN) "ড্রোন তুলনা (${uiState.compareIds.size})" else "Compare Drones (${uiState.compareIds.size})",
                        subtitle = if (lang == AppLanguage.BN) "পাশাপাশি স্পেসিফিকেশন তুলনা" else "Side-by-side spec comparison",
                        onClick = onOpenCompare
                    )
                    HorizontalDivider()
                    AccountMenuItem(
                        icon = Icons.Outlined.CreditCard,
                        title = if (lang == AppLanguage.BN) "ইএমআই ক্যালকুলেটর (৩৬ মাস পর্যন্ত)" else "EMI Calculator (Up to 36 Months)",
                        subtitle = if (lang == AppLanguage.BN) "৩২টি পর্যন্ত ব্যাংক কার্ড ইএমআই তথ্য" else "Partner banks & installment estimator",
                        onClick = onOpenEmi
                    )
                    HorizontalDivider()
                    AccountMenuItem(
                        icon = Icons.Outlined.Business,
                        title = if (lang == AppLanguage.BN) "এন্টারপ্রাইজ ও সরকারি সলিউশন" else "Enterprise & Gov Solutions",
                        subtitle = if (lang == AppLanguage.BN) "ম্যাট্রিস, অ্যাগ্রাস ও কোটেশন ফর্ম" else "Matrice, Agras & corporate quotes",
                        onClick = onOpenEnterprise
                    )
                    HorizontalDivider()
                    AccountMenuItem(
                        icon = Icons.AutoMirrored.Outlined.Article,
                        title = if (lang == AppLanguage.BN) "নিউজ, ড্রোন আইন ও জিইও জোন" else "News, BD Drone Laws & GEO Zones",
                        subtitle = if (lang == AppLanguage.BN) "সিএএবি নীতিমালা ও বায়িং গাইড" else "CAAB rules & aerial guides",
                        onClick = onOpenNews
                    )
                    HorizontalDivider()
                    AccountMenuItem(
                        icon = Icons.Outlined.SupportAgent,
                        title = if (lang == AppLanguage.BN) "সাপোর্ট, ওয়ারেন্টি ও এফএকিউ" else "Customer Support, Warranty & FAQ",
                        subtitle = if (lang == AppLanguage.BN) "হটলাইন: 09617356923 • কুড়িল, ঢাকা" else "Hotline: 09617356923 • Kuril, Dhaka",
                        onClick = onOpenSupport
                    )
                }
            }
        }
    }

    if (showAuthSheet) {
        var authEmail by remember { mutableStateOf("") }
        var authPassword by remember { mutableStateOf("") }
        var passwordVisible by remember { mutableStateOf(false) }
        AlertDialog(
            onDismissRequest = {
                authPassword = ""
                showAuthSheet = false
            },
            title = { Text(if (lang == AppLanguage.BN) "অ্যাকাউন্ট সাইন ইন (প্রিভিউ)" else "Customer Sign In (UI Preview)") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BN)
                            "লারাভেল /api/v1/auth এন্ডপয়েন্ট সংযুক্ত হলে বিদ্যমান ওয়েবসাইট অ্যাকাউন্ট দিয়েই লগইন কাজ করবে।"
                        else
                            "Customer login will authenticate directly against the existing DroneFlyBD.com Laravel user database once /api/v1/auth is wired.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = authEmail,
                        onValueChange = { authEmail = InputValidators.sanitizeSingleLine(it, 100) },
                        label = { Text("Email or Phone") },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = authPassword,
                        onValueChange = { authPassword = it.take(128) },
                        label = { Text("Password") },
                        singleLine = true,
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                    contentDescription = if (passwordVisible) "Hide password" else "Show password"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    authPassword = ""
                    showAuthSheet = false
                }) { Text("Close") }
            }
        )
    }

    if (showOrdersDialog) {
        AlertDialog(
            onDismissRequest = { showOrdersDialog = false },
            title = { Text(if (lang == AppLanguage.BN) "অর্ডার হিস্ট্রি" else "Orders & Tracking") },
            text = {
                Text(
                    if (lang == AppLanguage.BN)
                        "কোনো ভুয়া অর্ডার দেখানো হয়নি। সাইন ইন ও লারাভেল /api/v1/orders সংযুক্ত হলে আপনার প্রকৃত অর্ডার ও ট্র্যাকিং তথ্য এখানে দেখাবে।"
                    else
                        "No simulated orders are shown. Sign in after connecting Laravel /api/v1/orders to view live order history, invoices, and tracking."
                )
            },
            confirmButton = {
                TextButton(onClick = { showOrdersDialog = false }) { Text("OK") }
            }
        )
    }
}

@Composable
private fun AccountMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EmiCalculatorScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit
) {
    val lang = uiState.language
    var selectedProduct by remember { mutableStateOf(uiState.allProducts.first()) }
    var selectedMonths by remember { mutableIntStateOf(12) }
    val tenures = listOf(3, 6, 9, 12, 18, 24, 36)
    val baseMonthly = selectedProduct.priceBdt / selectedMonths

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = if (lang == AppLanguage.BN) "ইএমআই ক্যালকুলেটর" else "EMI Estimator (Up to 36 Mo)",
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
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BN) "আনুমানিক মাসিক কিস্তি" else "Estimated Base Installment",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.72f)
                        )
                        Text(
                            text = "${formatBdt(baseMonthly)} / mo",
                            style = MaterialTheme.typography.displaySmall.copy(fontFamily = JetBrainsMono),
                            color = MaterialTheme.colorScheme.inverseOnSurface
                        )
                        Text(
                            text = "${selectedProduct.name} • ${formatBdt(selectedProduct.priceBdt)} over $selectedMonths months",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.82f)
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (lang == AppLanguage.BN) "মডেল নির্বাচন করুন" else "Select Product", style = MaterialTheme.typography.titleMedium)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        uiState.allProducts.take(6).forEach { prod ->
                            FilterChip(
                                selected = selectedProduct.id == prod.id,
                                onClick = { selectedProduct = prod },
                                label = { Text(prod.name) }
                            )
                        }
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (lang == AppLanguage.BN) "মেয়াদ নির্বাচন করুন (মাস)" else "Tenure (Months)", style = MaterialTheme.typography.titleMedium)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        tenures.forEach { m ->
                            FilterChip(
                                selected = selectedMonths == m,
                                onClick = { selectedMonths = m },
                                label = { Text("$m mo") }
                            )
                        }
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (lang == AppLanguage.BN) "সহযোগী ব্যাংক ও শর্তাবলী" else "Partner Banks & Terms",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "ড্রোন ফ্লাই বিডি বাংলাদেশের ৩২টি পর্যন্ত ব্যাংকের ক্রেডিট কার্ডে ৩৬ মাস পর্যন্ত ইএমআই সুবিধা দেয়। চূড়ান্ত প্রসেসিং ফি ও সুদের হার কার্ড ইস্যুকারী ব্যাংক ও লাইভ গেটওয়ের শর্তানুযায়ী প্রযোজ্য।"
                            else
                                "Drone Fly BD advertises EMI up to 36 months across up to 32 banks in Bangladesh. Exact tenure eligibility and any bank processing charges are governed by your issuing bank at checkout.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider()
                        PreviewCatalogRepository.emiBankSummary.forEach { bank ->
                            Text("• $bank", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun EnterpriseScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit
) {
    val lang = uiState.language
    val context = LocalContext.current
    var orgName by remember { mutableStateOf("") }
    var contactPerson by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var equipment by remember { mutableStateOf("DJI Matrice 350 RTK / Agras T50") }
    var quantity by remember { mutableStateOf("1") }
    var projectDetails by remember { mutableStateOf("") }
    var enterpriseError by remember { mutableStateOf<String?>(null) }
    var showQuoteNotice by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = if (lang == AppLanguage.BN) "এন্টারপ্রাইজ সলিউশন" else "Enterprise Solutions",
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "DJI Enterprise • Agriculture • Dock",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.inversePrimary
                        )
                        Text(
                            text = if (lang == AppLanguage.BN) "ইন্ডাস্ট্রিয়াল ও কৃষি ড্রোন কোটেশন" else "B2B & Government Fleet Procurement",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.inverseOnSurface
                        )
                        Text(
                            text = "Matrice 350 RTK • Agras T50 • DJI Dock 2 • Zenmuse LiDAR & Thermal Payloads",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.8f)
                        )
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BN) "কোটেশন অনুরোধ ফর্ম" else "Request Formal Quotation",
                        style = MaterialTheme.typography.titleLarge
                    )
                    OutlinedTextField(value = orgName, onValueChange = { orgName = it }, label = { Text("Organization / Company Name") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = contactPerson, onValueChange = { contactPerson = it }, label = { Text("Contact Person") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Corporate Email") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = equipment, onValueChange = { equipment = it }, label = { Text("Equipment / Payload Required") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    OutlinedTextField(value = projectDetails, onValueChange = { projectDetails = it }, label = { Text("Project Details & CAAB Requirements") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

                    if (enterpriseError != null) {
                        Text(
                            text = enterpriseError!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    Button(
                        onClick = {
                            val qtyNum = quantity.trim().toIntOrNull() ?: 0
                            enterpriseError = when {
                                InputValidators.sanitizeSingleLine(orgName).length < 2 ->
                                    if (lang == AppLanguage.BN) "প্রতিষ্ঠানের নাম লিখুন" else "Please enter organization name."
                                InputValidators.sanitizeSingleLine(contactPerson).length < 2 ->
                                    if (lang == AppLanguage.BN) "যোগাযোগকারীর নাম লিখুন" else "Please enter contact person."
                                !InputValidators.isValidBangladeshPhone(phone) ->
                                    if (lang == AppLanguage.BN) "সঠিক বাংলাদেশি ফোন নম্বর দিন (যেমন 018...)" else "Please enter a valid Bangladesh phone number."
                                !InputValidators.isValidEmail(email) ->
                                    if (lang == AppLanguage.BN) "সঠিক কর্পোরেট ইমেইল দিন" else "Please enter a valid corporate email."
                                qtyNum <= 0 ->
                                    if (lang == AppLanguage.BN) "সঠিক পরিমাণ দিন" else "Quantity must be at least 1."
                                else -> null
                            }
                            if (enterpriseError == null) {
                                showQuoteNotice = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(if (lang == AppLanguage.BN) "কোটেশন অনুরোধ পাঠান" else "Submit Quotation Request")
                    }

                    OutlinedButton(
                        onClick = {
                            val cleanNumber = PreviewCatalogRepository.supportInfo.whatsappPrimary.replace("+", "")
                            context.safeOpenUrl("https://wa.me/$cleanNumber")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Direct Enterprise WhatsApp")
                    }
                }
            }
        }
    }

    if (showQuoteNotice) {
        AlertDialog(
            onDismissRequest = { showQuoteNotice = false },
            title = { Text("Laravel Backend Endpoint Needed") },
            text = {
                Text("Enterprise quotation submission requires the Laravel /api/v1/enterprise-quotes endpoint. You can also reach the Enterprise desk directly via WhatsApp (+8801846744938).")
            },
            confirmButton = {
                TextButton(onClick = { showQuoteNotice = false }) { Text("OK") }
            }
        )
    }
}

@Composable
fun NewsScreen(
    uiState: DroneFlyUiState,
    initialArticle: NewsArticle?,
    onBack: () -> Unit
) {
    val lang = uiState.language
    var readingArticle by remember(initialArticle) { mutableStateOf(initialArticle) }

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = if (lang == AppLanguage.BN) "নিউজ, ড্রোন আইন ও গাইড" else "News & BD Drone Laws",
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(uiState.newsArticles, key = { it.id }) { article ->
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { readingArticle = article },
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = article.imageRes),
                            contentDescription = article.titleEn,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            contentScale = ContentScale.Crop
                        )
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "${article.tag} • ${article.dateLabel} • ${article.readTime}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Text(
                                text = if (lang == AppLanguage.BN) article.titleBn else article.titleEn,
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(
                                text = if (lang == AppLanguage.BN) article.summaryBn else article.summaryEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    if (readingArticle != null) {
        val art = readingArticle!!
        AlertDialog(
            onDismissRequest = { readingArticle = null },
            title = { Text(if (lang == AppLanguage.BN) art.titleBn else art.titleEn) },
            text = { Text(art.fullBodyEn) },
            confirmButton = {
                TextButton(onClick = { readingArticle = null }) { Text("Close") }
            }
        )
    }
}

@Composable
fun SupportScreen(
    uiState: DroneFlyUiState,
    onBack: () -> Unit
) {
    val lang = uiState.language
    val context = LocalContext.current
    val support = PreviewCatalogRepository.supportInfo

    Scaffold(
        topBar = {
            DroneFlySubTopBar(
                title = if (lang == AppLanguage.BN) "কাস্টমার সাপোর্ট ও নীতিমালা" else "Support, Warranty & FAQ",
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(
                            text = if (lang == AppLanguage.BN) "সরাসরি যোগাযোগ" else "Verified Contact Channels",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                            Icon(Icons.Rounded.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Column {
                                Text(if (lang == AppLanguage.BN) support.showroomAddressBn else support.showroomAddressEn, style = MaterialTheme.typography.bodyMedium)
                                Text(support.hoursLabel, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { context.safeDialPhone(support.hotline) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(support.hotline)
                            }
                            OutlinedButton(
                                onClick = {
                                    val clean = support.whatsappPrimary.replace("+", "")
                                    context.safeOpenUrl("https://wa.me/$clean")
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.AutoMirrored.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("WhatsApp")
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = { context.safeSendEmail(support.email) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Email, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Email")
                            }
                            OutlinedButton(
                                onClick = { context.safeOpenUrl(support.youtubeChannelUrl) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.PlayCircle, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("YouTube")
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = { context.safeOpenUrl(support.facebookPageUrl) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Text("Facebook / Messenger")
                            }
                            OutlinedButton(
                                onClick = { context.safeOpenUrl(support.websiteUrl) },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(Icons.Rounded.Public, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Website")
                            }
                        }
                        Text(
                            text = "Email: ${support.email} • WhatsApp 2: ${support.whatsappSecondary}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = if (lang == AppLanguage.BN) "ড্রোন ফ্লাই বিডি সম্পর্কে" else "About Drone Fly BD",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "${support.foundedYear} সালে প্রতিষ্ঠিত (প্রতিষ্ঠাতা: ${support.founderName})—ড্রোন ফ্লাই বিডি বাংলাদেশের অন্যতম বিশ্বস্ত অথরাইজড ডিজেআই ড্রোন ও ক্যামেরা শপ। ${support.enterpriseExpansionYear} সাল থেকে কর্পোরেট, কৃষি ও সরকারি প্রতিষ্ঠানের জন্য ডিজেআই এন্টারপ্রাইজ সলিউশন যুক্ত করা হয়েছে।"
                            else
                                "Founded in ${support.foundedYear} by ${support.founderName}, Drone Fly BD is a specialized authorized DJI dealer in Bangladesh. Expanded in ${support.enterpriseExpansionYear} into DJI Enterprise, agricultural spraying, mapping payloads, and institutional/government drone solutions.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.LocalShipping, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (lang == AppLanguage.BN) "ডেলিভারি সময় ও চার্জ" else "Delivery Timeline & Rates",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "ঢাকার ভেতরে: ১–২ দিন (স্টক সাপেক্ষে সেম-ডে অপশন) — ৳${support.insideDhakaShippingBdt}।\nঢাকার বাইরে (সারা বাংলাদেশ): ১–২ দিনে কুরিয়ার — ৳${support.outsideDhakaShippingBdt}। কুড়িল শোরুম পিকআপ সম্পূর্ণ ফ্রি।"
                            else
                                "Inside Dhaka: 1–2 days (same-day option subject to stock) — ৳${support.insideDhakaShippingBdt}. Outside Dhaka (nationwide courier): 1–2 days — ৳${support.outsideDhakaShippingBdt}. Kuril Chowrasta showroom pickup is free.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider()
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.VerifiedUser, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (lang == AppLanguage.BN) "অফিসিয়াল ওয়ারেন্টি ও সার্ভিসিং" else "Official Warranty & After-Sales",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "অথরাইজড ডিজেআই পণ্যে ১ বছরের অফিসিয়াল ইন্টারন্যাশনাল ওয়ারেন্টি ও স্টোর সার্ভিসিং সাপোর্ট রয়েছে। এটি ম্যানুফ্যাকচারিং ত্রুটি কভার করে; তবে ক্র্যাশ, আঘাত, পানির ক্ষতি বা প্রপেলারের মতো কনজিউমেবল যন্ত্রাংশ ওয়ারেন্টির বাইরে।"
                            else
                                "Authorized DJI products include a 1-Year Official DJI International Warranty plus store servicing support (firmware updates, setup orientation, and RMA guidance). Covers manufacturing defects; excludes crashes, collisions, water damage, and consumables such as propellers.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider()
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Outlined.Notifications, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (lang == AppLanguage.BN) "রিটার্ন ও রিফান্ড নীতিমালা" else "Return & Refund Policy",
                                style = MaterialTheme.typography.titleMedium
                            )
                        }
                        Text(
                            text = "Exact return eligibility windows and sealed-box terms sync from DroneFlyBD.com policy pages. Please confirm unit inspection terms at showroom pickup or courier unboxing.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        HorizontalDivider()
                        Text("Privacy, Terms & Data Deletion", style = MaterialTheme.typography.titleMedium)
                        Text(
                            text = if (lang == AppLanguage.BN)
                                "আপনার নাম, ফোন, ইমেইল ও ঠিকানা শুধুমাত্র অর্ডার ও ডেলিভারির কাজে HTTPS এনক্রিপশনের মাধ্যমে ব্যবহৃত হয়। অ্যাকাউন্ট বা ডেটা মুছে ফেলতে droneflybd.com, ${support.email} অথবা হটলাইনে (${support.hotline}) যোগাযোগ করুন।"
                            else
                                "Customer account, contact, and delivery details are transmitted strictly over HTTPS for order fulfillment. Card/MFS credentials are handled only by licensed payment gateways. To request account or personal data deletion, visit droneflybd.com, email ${support.email}, or call hotline ${support.hotline}.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
