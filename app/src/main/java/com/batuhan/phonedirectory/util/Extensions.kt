package com.batuhan.phonedirectory.util

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

fun Context.showToast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun String.isValidPhoneNumber(): Boolean {
    return this.isNotEmpty() && this.matches(Regex("^[+]?[0-9]{10,15}$"))
}

fun String.formatPhoneNumber(): String {
    return this.replace(Regex("[^+0-9]"), "")
}

fun String.capitalizeWords(): String {
    return this.split(" ").joinToString(" ") { word ->
        word.lowercase().replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
    }
}
