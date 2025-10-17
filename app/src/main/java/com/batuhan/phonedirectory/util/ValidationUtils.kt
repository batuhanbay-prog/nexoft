package com.batuhan.phonedirectory.util

object ValidationUtils {
    
    fun isValidName(name: String): Boolean {
        return name.isNotBlank() && name.trim().length >= 2 && name.all { it.isLetter() || it.isWhitespace() }
    }
    
    fun isValidPhoneNumber(phone: String): Boolean {
        val cleanPhone = phone.replace(Regex("[^0-9+]"), "")
        return cleanPhone.isNotEmpty() && cleanPhone.length >= 10 && cleanPhone.length <= 15
    }
    
    fun formatName(name: String): String {
        return name.trim().split(" ").joinToString(" ") { word ->
            word.lowercase().replaceFirstChar { 
                if (it.isLowerCase()) it.titlecase() else it.toString() 
            }
        }
    }
    
    fun formatPhoneNumber(phone: String): String {
        return phone.replace(Regex("[^0-9+]"), "")
    }
}
