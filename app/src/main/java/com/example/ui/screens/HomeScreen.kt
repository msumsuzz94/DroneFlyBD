package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Article
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.FlightTakeoff
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PreviewCatalogRepository
import com.example.model.AppLanguage
import com.example.model.HomeSectionType
import com.example.model.NewsArticle
import com.example.model.Product
import com.example.ui.components.ProductCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.ObsidianCanvas
import com.example.ui.theme.LuminousSky
import com.example.util.AppCopy
import com.example.util.safeDialPhone
import com.example.util.safeOpenUrl
import com.example.viewmodel.DroneFlyUiState

@Composable
fun HomeScreen(
    uiState: DroneFlyUiState,
    onCategoryClick: (String) -> Unit,
    onSeeAllSection: (String?) -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    onOpenEmi: () -> Unit,
    onOpenCompare: () -> Unit,
    onOpenEnterprise: () -> Unit,
    onOpenNews: (NewsArticle?) -> Unit,
    onOpenSupport: () -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    val context = LocalContext.current
    val bannerPagerState = rememberPagerState(pageCount = { uiState.banners.size })

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(top = 14.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(22.dp)
    ) {
        // Promotional Banner Slider
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                HorizontalPager(
                    state = bannerPagerState,
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    pageSpacing = 12.dp
                ) { page ->
                    val banner = uiState.banners[page]
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .clip(RoundedCornerShape(22.dp))
                            .clickable {
                                if (banner.targetCategoryId == "cat_enterprise") onOpenEnterprise()
                                else onCategoryClick(banner.targetCategoryId)
                            }
                            .testTag("promo_banner_${banner.id}")
                    ) {
                        Image(
                            painter = painterResource(id = banner.imageRes),
                            contentDescription = banner.titleEn,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            ObsidianCanvas.copy(alpha = 0.94f),
                                            ObsidianCanvas.copy(alpha = 0.62f),
                                            Color.Transparent
                                        )
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = LuminousSky.copy(alpha = 0.22f),
                                border = BorderStroke(1.dp, LuminousSky.copy(alpha = 0.5f))
                            ) {
                                Text(
                                    text = if (lang == AppLanguage.BN) banner.badgeBn else banner.badgeEn,
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = Color(0xFFBAE6FD),
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }

                            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(
                                    text = if (lang == AppLanguage.BN) banner.titleBn else banner.titleEn,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White,
                                    maxLines = 2
                                )
                                Text(
                                    text = if (lang == AppLanguage.BN) banner.subtitleBn else banner.subtitleEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE2E8F0),
                                    maxLines = 2
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = Color.White
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = if (lang == AppLanguage.BN) banner.ctaBn else banner.ctaEn,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = ObsidianCanvas
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = ObsidianCanvas,
                                            modifier = Modifier.size(15.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Pager dots
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    repeat(uiState.banners.size) { idx ->
                        val active = bannerPagerState.currentPage == idx
                        Box(
                            modifier = Modifier
                                .padding(horizontal = 3.dp)
                                .height(6.dp)
                                .width(if (active) 20.dp else 6.dp)
                                .clip(CircleShape)
                                .background(
                                    if (active) MaterialTheme.colorScheme.secondary
                                    else MaterialTheme.colorScheme.outlineVariant
                                )
                        )
                    }
                }
            }
        }

        // Quick Action Utility Shortcuts
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    QuickServicePill(
                        icon = Icons.Outlined.CreditCard,
                        label = if (lang == AppLanguage.BN) "৩৬ মাস ইএমআই" else "36-Mo EMI",
                        onClick = onOpenEmi
                    )
                }
                item {
                    QuickServicePill(
                        icon = Icons.Outlined.Balance,
                        label = if (lang == AppLanguage.BN) "তুলনা (${uiState.compareIds.size})" else "Compare (${uiState.compareIds.size})",
                        onClick = onOpenCompare
                    )
                }
                item {
                    QuickServicePill(
                        icon = Icons.Outlined.Business,
                        label = if (lang == AppLanguage.BN) "এন্টারপ্রাইজ" else "Enterprise",
                        onClick = onOpenEnterprise
                    )
                }
                item {
                    QuickServicePill(
                        icon = Icons.AutoMirrored.Outlined.Article,
                        label = if (lang == AppLanguage.BN) "ড্রোন আইন ও নিউজ" else "BD Drone Laws",
                        onClick = { onOpenNews(null) }
                    )
                }
                item {
                    QuickServicePill(
                        icon = Icons.Outlined.SupportAgent,
                        label = if (lang == AppLanguage.BN) "সাপোর্ট" else "Support",
                        onClick = onOpenSupport
                    )
                }
            }
        }

        // Exclusive Offers
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "এক্সক্লুসিভ অফার" else "Exclusive Offers",
                subtitle = if (lang == AppLanguage.BN) "বিশেষ ছাড় ও বান্ডেল ডিল" else "Limited-time savings on authorized DJI combos",
                products = uiState.allProducts.filter { HomeSectionType.EXCLUSIVE_OFFERS in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onSeeAllSection(null) },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // New Arrivals
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "নতুন আগমন" else "New Arrivals",
                subtitle = if (lang == AppLanguage.BN) "সর্বশেষ ডিজেআই ড্রোন ও গিম্বল" else "Latest releases available in Bangladesh",
                products = uiState.allProducts.filter { HomeSectionType.NEW_ARRIVALS in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onSeeAllSection(null) },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // Best-Selling Products
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "বেস্ট সেলিং" else "Best-Selling Products",
                subtitle = if (lang == AppLanguage.BN) "গ্রাহকদের সবচেয়ে পছন্দের মডেল" else "Most trusted aerial platforms in BD",
                products = uiState.allProducts.filter { HomeSectionType.BEST_SELLING in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onSeeAllSection(null) },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // DJI Drone Series
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "ডিজেআই ড্রোন সিরিজ" else "DJI Drone Series",
                subtitle = if (lang == AppLanguage.BN) "মিনি ৫ প্রো, ম্যাভিক ৪, এয়ার, লিটো ও এফপিভি" else "Mini 5 Pro, Mavic 4, Air 3S, Lito & Avata",
                products = uiState.allProducts.filter { HomeSectionType.DJI_DRONE_SERIES in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onCategoryClick("cat_mini_drones") },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // Pocket & Action Cameras (Updated website category)
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "পকেট ও অ্যাকশন ক্যামেরা" else "Pocket & Action Cameras",
                subtitle = if (lang == AppLanguage.BN) "ওসমো অ্যাকশন ৬ ও ওসমো পকেট ৩ সিরিজ" else "DJI Osmo Action 6 & Pocket 3 lineup",
                products = uiState.allProducts.filter { HomeSectionType.POCKET_ACTION_CAMERAS in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onCategoryClick("cat_cameras") },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // DJI Accessories & Creator Choice
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "গিম্বল, মাইক ও ক্রিয়েটর গিয়ার" else "Gimbals, Mic & Creator Gear",
                subtitle = if (lang == AppLanguage.BN) "ওসমো মোবাইল ৮পি, ডিজেআই মাইক ও আরএস ৪" else "Osmo Mobile 8P, DJI Mic, RS 4 & Creator Drones",
                products = uiState.allProducts.filter {
                    HomeSectionType.DJI_ACCESSORIES in it.sections || HomeSectionType.CREATOR_CHOICE in it.sections
                }.distinctBy { it.id },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onCategoryClick("cat_accessories") },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // Beginner & Budget GPS Drones (Updated website category)
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "বিগিনার ও বাজেট জিপিএস ড্রোন" else "Beginner & Budget GPS Drones",
                subtitle = if (lang == AppLanguage.BN) "কে৩ ম্যাক্স, এজিএল এক্স৩ আল্ট্রা ও স্টার্টার মডেল" else "Entry-level 4K folding GPS drones with store service",
                products = uiState.allProducts.filter { HomeSectionType.BUDGET_GPS_DRONES in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onCategoryClick("cat_budget_gps") },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // Pre-Order Zone
        item {
            ProductRailSection(
                title = if (lang == AppLanguage.BN) "প্রি-অর্ডার জোন" else "Pre-Order Zone",
                subtitle = if (lang == AppLanguage.BN) "আসন্ন ও স্পেশাল অর্ডার ড্রোন রিজার্ভ করুন" else "Reserve flagship FPV and enterprise units",
                products = uiState.allProducts.filter { HomeSectionType.PRE_ORDER_ZONE in it.sections },
                wishlistIds = uiState.wishlistIds,
                language = lang,
                onSeeAll = { onCategoryClick("cat_preorder") },
                onProductClick = onProductClick,
                onQuickView = onQuickView,
                onToggleWishlist = onToggleWishlist,
                onAddToCart = onAddToCart
            )
        }

        // Agriculture & Industrial Series + Enterprise Solutions Spotlight
        item {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ProductRailSection(
                    title = if (lang == AppLanguage.BN) "কৃষি ও ইন্ডাস্ট্রিয়াল সিরিজ" else "DJI Agriculture & Industrial Series",
                    subtitle = if (lang == AppLanguage.BN) "ম্যাট্রিস ও অ্যাগ্রাস এন্টারপ্রাইজ সলিউশন" else "Heavy-lift spraying, LiDAR & thermal payloads",
                    products = uiState.allProducts.filter { HomeSectionType.AGRICULTURE_INDUSTRIAL in it.sections },
                    wishlistIds = uiState.wishlistIds,
                    language = lang,
                    onSeeAll = { onCategoryClick("cat_enterprise") },
                    onProductClick = onProductClick,
                    onQuickView = onQuickView,
                    onToggleWishlist = onToggleWishlist,
                    onAddToCart = onAddToCart
                )

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(20.dp))
                        .clickable(onClick = onOpenEnterprise),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.inverseSurface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.inversePrimary.copy(alpha = 0.2f)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.FlightTakeoff,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.inversePrimary,
                                modifier = Modifier
                                    .padding(12.dp)
                                    .size(28.dp)
                            )
                        }
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.BN) "এন্টারপ্রাইজ ও সরকারি সমাধান" else "Enterprise & Gov Solutions",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.inverseOnSurface
                            )
                            Text(
                                text = if (lang == AppLanguage.BN) "কর্পোরেট কোটেশন, পিও এবং সিএএবি অনুমোদন সহায়তা" else "Request formal B2B quotations for Matrice, Dock & Agras fleets",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.inverseOnSurface.copy(alpha = 0.78f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "Open Enterprise",
                            tint = MaterialTheme.colorScheme.inverseOnSurface
                        )
                    }
                }
            }
        }

        // Latest News & BD Drone Laws
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    title = if (lang == AppLanguage.BN) "নিউজ, ড্রোন আইন ও গাইড" else "Latest News & BD Drone Laws",
                    subtitle = if (lang == AppLanguage.BN) "সিএএবি নীতিমালা ও জিইও জোন তথ্য" else "CAAB regulations, GEO zones & buyer guides",
                    actionLabel = AppCopy.seeAll(lang),
                    onActionClick = { onOpenNews(null) }
                )

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(uiState.newsArticles, key = { it.id }) { article ->
                        Surface(
                            modifier = Modifier
                                .width(276.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onOpenNews(article) },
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
                                        .height(124.dp),
                                    contentScale = ContentScale.Crop
                                )
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "${article.tag} • ${article.readTime}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = if (lang == AppLanguage.BN) article.titleBn else article.titleEn,
                                        style = MaterialTheme.typography.titleMedium,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = if (lang == AppLanguage.BN) article.summaryBn else article.summaryEn,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Verified Trust, Delivery & Customer Support Card
        item {
            val support = PreviewCatalogRepository.supportInfo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Trust & Delivery SLA Strip (from droneflybd.com)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TrustMetricTile(
                        title = if (lang == AppLanguage.BN) "২০২০ থেকে" else "Est. 2020",
                        subtitle = if (lang == AppLanguage.BN) "বিশ্বস্ত শপ" else "Trusted Store",
                        modifier = Modifier.weight(1f)
                    )
                    TrustMetricTile(
                        title = if (lang == AppLanguage.BN) "১–২ দিন" else "1–2 Days",
                        subtitle = if (lang == AppLanguage.BN) "৳১০০ / ৳২০০" else "৳100 / ৳200",
                        modifier = Modifier.weight(1f)
                    )
                    TrustMetricTile(
                        title = if (lang == AppLanguage.BN) "১ বছর" else "1-Yr DJI",
                        subtitle = if (lang == AppLanguage.BN) "ওয়ারেন্টি" else "Int'l Warranty",
                        modifier = Modifier.weight(1f)
                    )
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BN) "ড্রোন ফ্লাই বিডি কাস্টমার সাপোর্ট" else "Drone Fly BD Customer Support",
                            style = MaterialTheme.typography.titleLarge
                        )
                        Row(
                            verticalAlignment = Alignment.Top,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = if (lang == AppLanguage.BN) support.showroomAddressBn else support.showroomAddressEn,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { context.safeDialPhone(support.hotline) },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Rounded.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (lang == AppLanguage.BN) "হটলাইন কল" else "Hotline")
                        }
                        OutlinedButton(
                            onClick = {
                                val cleanNumber = support.whatsappPrimary.replace("+", "")
                                context.safeOpenUrl("https://wa.me/$cleanNumber")
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.secondary)
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("WhatsApp")
                        }
                    }
                        OutlinedButton(
                            onClick = onOpenSupport,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(if (lang == AppLanguage.BN) "সাপোর্ট, ওয়ারেন্টি ও এফএকিউ দেখুন" else "All Support Channels, Warranty & FAQ")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TrustMetricTile(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.secondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun QuickServicePill(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun ProductRailSection(
    title: String,
    subtitle: String,
    products: List<Product>,
    wishlistIds: Set<String>,
    language: AppLanguage,
    onSeeAll: () -> Unit,
    onProductClick: (Product) -> Unit,
    onQuickView: (Product) -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit
) {
    if (products.isEmpty()) return
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        SectionHeader(
            title = title,
            subtitle = subtitle,
            actionLabel = AppCopy.seeAll(language),
            onActionClick = onSeeAll
        )
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(products, key = { it.id }) { product ->
                ProductCard(
                    product = product,
                    isWishlisted = product.id in wishlistIds,
                    language = language,
                    onCardClick = { onProductClick(product) },
                    onQuickViewClick = { onQuickView(product) },
                    onToggleWishlist = { onToggleWishlist(product.id) },
                    onAddToCart = { onAddToCart(product) },
                    modifier = Modifier.width(194.dp)
                )
            }
        }
    }
}
