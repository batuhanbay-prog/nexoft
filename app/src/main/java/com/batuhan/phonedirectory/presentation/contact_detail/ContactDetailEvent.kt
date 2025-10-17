package com.batuhan.phonedirectory.presentation.contact_detail

sealed class ContactDetailEvent {
    data class LoadContact(val contactId: String) : ContactDetailEvent()
    object ToggleEditMode : ContactDetailEvent()
    object ShowEditMenu : ContactDetailEvent()
    object HideEditMenu : ContactDetailEvent()
    object ShowDeleteDialog : ContactDetailEvent()
    object HideDeleteDialog : ContactDetailEvent()
    object DeleteContact : ContactDetailEvent()
    object SaveToPhone : ContactDetailEvent()
    object SaveChanges : ContactDetailEvent()
    object CancelEdit : ContactDetailEvent()
    data class UpdateFirstName(val firstName: String) : ContactDetailEvent()
    data class UpdateLastName(val lastName: String) : ContactDetailEvent()
    data class UpdatePhoneNumber(val phoneNumber: String) : ContactDetailEvent()
    data class UpdatePhoto(val photoUri: String) : ContactDetailEvent()
    object DismissToast : ContactDetailEvent()
}
