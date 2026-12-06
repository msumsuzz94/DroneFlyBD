package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast

fun Context.safeDialPhone(phoneNumber: String) {
    val sanitized = phoneNumber.filter { it.isDigit() || it == '+' }
    if (sanitized.isEmpty()) return
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$sanitized"))
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "No dialer available. Call $sanitized", Toast.LENGTH_SHORT).show()
    }
}

fun Context.safeOpenUrl(url: String) {
    if (!InputValidators.isAllowedExternalHttpsUrl(url)) {
        Toast.makeText(this, "Blocked untrusted or non-HTTPS link", Toast.LENGTH_SHORT).show()
        return
    }
    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url.trim()))
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "No browser available to open link", Toast.LENGTH_SHORT).show()
    }
}

fun Context.safeShareText(subject: String, body: String) {
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, InputValidators.sanitizeSingleLine(subject, 120))
        putExtra(Intent.EXTRA_TEXT, InputValidators.sanitizeSingleLine(body, 280))
    }
    try {
        startActivity(Intent.createChooser(shareIntent, InputValidators.sanitizeSingleLine(subject, 80)))
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "No sharing app available", Toast.LENGTH_SHORT).show()
    }
}

fun Context.safeSendEmail(emailAddress: String, subject: String = "Drone Fly BD Inquiry") {
    val cleanEmail = InputValidators.sanitizeSingleLine(emailAddress, 100)
    if (!InputValidators.isValidEmail(cleanEmail)) return
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:$cleanEmail")
        putExtra(Intent.EXTRA_SUBJECT, InputValidators.sanitizeSingleLine(subject, 120))
    }
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        Toast.makeText(this, "No email app found. Email $cleanEmail", Toast.LENGTH_SHORT).show()
    }
}
