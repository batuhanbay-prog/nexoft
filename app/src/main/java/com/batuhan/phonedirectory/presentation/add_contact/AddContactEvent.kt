package com.batuhan.phonedirectory.presentation.add_contact

sealed class AddContactEvent {
    data class FirstNameChanged(val firstName: String) : AddContactEvent()
    data class LastNameChanged(val lastName: String) : AddContactEvent()
    data class PhoneNumberChanged(val phoneNumber: String) : AddContactEvent()
    data class PhotoSelected(val photoUri: String) : AddContactEvent()
    object SaveContact : AddContactEvent()
    object CancelContact : AddContactEvent()
    object ShowPhotoOptions : AddContactEvent()
    object DismissSuccessAnimation : AddContactEvent()
}
