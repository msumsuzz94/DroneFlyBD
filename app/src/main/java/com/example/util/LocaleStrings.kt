package com.example.util

import com.example.model.AppLanguage
import java.text.NumberFormat
import java.util.Locale

fun formatBdt(amount: Int): String {
    val formatter = NumberFormat.getNumberInstance(Locale("en", "BD"))
    return "৳${formatter.format(amount)}"
}

object AppCopy {
    fun navHome(lang: AppLanguage) = if (lang == AppLanguage.BN) "হোম" else "Home"
    fun navCategories(lang: AppLanguage) = if (lang == AppLanguage.BN) "ক্যাটাগরি" else "Categories"
    fun navSearch(lang: AppLanguage) = if (lang == AppLanguage.BN) "খুঁজুন" else "Search"
    fun navWishlist(lang: AppLanguage) = if (lang == AppLanguage.BN) "উইশলিস্ট" else "Wishlist"
    fun navAccount(lang: AppLanguage) = if (lang == AppLanguage.BN) "অ্যাকাউন্ট" else "Account"

    fun searchPlaceholder(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "ডিজেআই ড্রোন, গিম্বল বা পার্টস খুঁজুন..."
        else "Search DJI drones, gimbals, accessories..."

    fun previewBannerTitle(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "ইউআই প্রিভিউ মোড • লারাভেল API সংযোগের অপেক্ষায়"
        else "Visual Preview Catalog • Live Laravel /api/v1 Sync Pending"

    fun addToCart(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "কার্টে যোগ করুন" else "Add to Cart"

    fun buyNow(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "এখনই কিনুন" else "Buy Now"

    fun quickView(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "কুইক ভিউ" else "Quick View"

    fun seeAll(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "সব দেখুন" else "See All"

    fun emiUpTo(months: Int, monthlyBdt: Int, lang: AppLanguage) =
        if (lang == AppLanguage.BN) "$months মাস পর্যন্ত ইএমআই • ${formatBdt(monthlyBdt)}/মাস"
        else "EMI up to $months mo • from ${formatBdt(monthlyBdt)}/mo"

    fun cartTitle(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "শপিং কার্ট" else "Shopping Cart"

    fun checkoutTitle(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "চেকআউট প্রিভিউ" else "Checkout Preview"

    fun compareTitle(lang: AppLanguage) =
        if (lang == AppLanguage.BN) "ড্রোন তুলনা" else "Compare Models"
}
