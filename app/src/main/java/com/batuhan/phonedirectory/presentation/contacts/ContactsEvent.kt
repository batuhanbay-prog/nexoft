package com.batuhan.phonedirectory.presentation.contacts

import com.batuhan.phonedirectory.data.model.Contact

sealed class ContactsEvent {
    object LoadContacts : ContactsEvent()
    data class SearchContacts(val query: String) : ContactsEvent()
    data class SelectContact(val contact: Contact) : ContactsEvent()
    object ClearSearch : ContactsEvent()
    object ClearSearchHistory : ContactsEvent()
    data class DeleteContact(val contactId: String) : ContactsEvent()
    object RefreshContacts : ContactsEvent()
    data class ToggleSearchHistory(val show: Boolean) : ContactsEvent()
    data class ContactDeleted(val contactId: String) : ContactsEvent()
}
