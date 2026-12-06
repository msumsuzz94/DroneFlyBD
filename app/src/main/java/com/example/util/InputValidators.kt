package com.example.util

object InputValidators {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
    private val bdPhoneRegex = Regex("^(\\+?880|0)1[3-9]\\d{8}$")

    fun sanitizeSingleLine(input: String, maxLength: Int = 120): String =
        input.replace(Regex("[\\r\\n\\t]+"), " ").trim().take(maxLength)

    fun isValidEmail(email: String): Boolean =
        emailRegex.matches(email.trim())

    fun isValidBangladeshPhone(phone: String): Boolean {
        val compact = phone.trim().replace(" ", "").replace("-", "")
        return bdPhoneRegex.matches(compact)
    }

    fun isAllowedExternalHttpsUrl(url: String): Boolean {
        val allowedHosts = setOf(
            "www.droneflybd.com",
            "droneflybd.com",
            "wa.me",
            "www.facebook.com",
            "facebook.com",
            "www.youtube.com",
            "youtube.com"
        )
        val trimmed = url.trim()
        if (!trimmed.startsWith("https://", ignoreCase = true)) return false
        val host = trimmed.removePrefix("https://")
            .substringBefore("/")
            .substringBefore("?")
            .substringBefore(":")
            .lowercase()
        return host in allowedHosts
    }
}
