package com.batuhan.phonedirectory.presentation.contact_detail

import com.batuhan.phonedirectory.data.model.Contact

data class ContactDetailState(
    val contact: Contact? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isEditing: Boolean = false,
    val showDeleteDialog: Boolean = false,
    val showEditMenu: Boolean = false,
    val isUpdating: Boolean = false,
    val isDeleting: Boolean = false,
    val showToast: String? = null,
    val firstName: String = "",
    val lastName: String = "",
    val phoneNumber: String = "",
    val profilePhoto: String? = null,
    val photoTimestamp: Long = 0L,
    val isSavedToPhone: Boolean = false
)
