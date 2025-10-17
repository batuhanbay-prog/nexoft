package com.batuhan.phonedirectory.presentation.add_contact

data class AddContactState(
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val profilePhoto: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isContactCreated: Boolean = false,
    val showSuccessAnimation: Boolean = false
)
