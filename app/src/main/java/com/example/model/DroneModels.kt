package com.example.model

import androidx.annotation.DrawableRes

enum class AppLanguage { EN, BN }

enum class ThemePreference { SYSTEM, LIGHT, DARK }

enum class StockStatus(val labelEn: String, val labelBn: String) {
    IN_STOCK("In Stock", "স্টকে আছে"),
    PRE_ORDER("Pre-Order", "প্রি-অর্ডার"),
    LIMITED("Low Stock", "সীমিত স্টক"),
    OUT_OF_STOCK("Out of Stock", "স্টক শেষ")
}

enum class SortOption(val labelEn: String, val labelBn: String) {
    FEATURED("Featured", "জনপ্রিয়"),
    PRICE_LOW_HIGH("Price: Low to High", "দাম: কম থেকে বেশি"),
    PRICE_HIGH_LOW("Price: High to Low", "দাম: বেশি থেকে কম"),
    HIGHEST_DISCOUNT("Biggest Savings", "সর্বোচ্চ ছাড়"),
    TOP_RATED("Top Rated", "সেরা রেটিং")
}

enum class HomeSectionType {
    EXCLUSIVE_OFFERS,
    NEW_ARRIVALS,
    BEST_SELLING,
    DJI_DRONE_SERIES,
    POCKET_ACTION_CAMERAS,
    DJI_ACCESSORIES,
    BUDGET_GPS_DRONES,
    AGRICULTURE_INDUSTRIAL,
    CREATOR_CHOICE,
    PRE_ORDER_ZONE
}

data class ProductSpecs(
    val camera: String,
    val flightTime: String,
    val maxRange: String,
    val weight: String,
    val sensor: String,
    val videoResolution: String,
    val battery: String,
    val controller: String,
    val warranty: String
)

data class Product(
    val id: String,
    val slug: String,
    val name: String,
    val categoryId: String,
    val subcategory: String,
    val brand: String,
    val seriesTag: String,
    val priceBdt: Int,
    val originalPriceBdt: Int? = null,
    val stockStatus: StockStatus,
    val rating: Double,
    val reviewCount: Int,
    @DrawableRes val imageRes: Int,
    @DrawableRes val galleryRes: List<Int>,
    val shortSummaryEn: String,
    val shortSummaryBn: String,
    val highlights: List<String>,
    val specs: ProductSpecs,
    val emiEligible: Boolean = true,
    val maxEmiMonths: Int = 36,
    val deliveryNoteEn: String = "1–2 Days Inside Dhaka (৳100) • Nationwide (৳200)",
    val deliveryNoteBn: String = "ঢাকায় ১–২ দিন (৳১০০) • সারা দেশে ১–২ দিন (৳২০০)",
    val sections: Set<HomeSectionType> = emptySet(),
    val variants: List<String> = listOf("Standard Combo", "Fly More Combo")
) {
    val discountPercent: Int
        get() = if (originalPriceBdt != null && originalPriceBdt > priceBdt) {
            (((originalPriceBdt - priceBdt).toFloat() / originalPriceBdt.toFloat()) * 100).toInt()
        } else 0
}

data class ProductCategory(
    val id: String,
    val titleEn: String,
    val titleBn: String,
    val subtitleEn: String,
    val subtitleBn: String,
    val subcategories: List<String>,
    @DrawableRes val imageRes: Int,
    val isEnterprise: Boolean = false
)

data class PromoBanner(
    val id: String,
    val badgeEn: String,
    val badgeBn: String,
    val titleEn: String,
    val titleBn: String,
    val subtitleEn: String,
    val subtitleBn: String,
    val ctaEn: String,
    val ctaBn: String,
    val targetCategoryId: String,
    @DrawableRes val imageRes: Int
)

data class CartItem(
    val product: Product,
    val selectedVariant: String,
    val quantity: Int
) {
    val lineTotalBdt: Int get() = product.priceBdt * quantity
}

data class NewsArticle(
    val id: String,
    val tag: String,
    val titleEn: String,
    val titleBn: String,
    val summaryEn: String,
    val summaryBn: String,
    val fullBodyEn: String,
    val dateLabel: String,
    val readTime: String,
    @DrawableRes val imageRes: Int
)

data class SupportContactInfo(
    val hotline: String = "09617356923",
    val email: String = "admin@droneflybd.com",
    val whatsappPrimary: String = "+8801846744938",
    val whatsappSecondary: String = "+8801302826329",
    val facebookPageUrl: String = "https://www.facebook.com/droneflybdofficial",
    val youtubeChannelUrl: String = "https://www.youtube.com/@droneflybdofficial",
    val websiteUrl: String = "https://www.droneflybd.com/",
    val showroomAddressEn: String = "K-53, Kuril Chowrasta (Beside Sahara Kuril Central Masjid / Opposite Jamuna Future Park), Dhaka-1229",
    val showroomAddressBn: String = "কে-৫৩, কুড়িল চৌরাস্তা (সাহারা কুড়িল সেন্ট্রাল মসজিদের পাশে / যমুনা ফিউচার পার্কের বিপরীতে), ঢাকা-১২২৯",
    val hoursLabel: String = "Sat – Thu: 10:30 AM – 8:30 PM (Verify live hours)",
    val foundedYear: Int = 2020,
    val enterpriseExpansionYear: Int = 2025,
    val founderName: String = "Md. Tonmoy Khan",
    val insideDhakaShippingBdt: Int = 100,
    val outsideDhakaShippingBdt: Int = 200
)
