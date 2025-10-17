package com.batuhan.phonedirectory.presentation.contacts

import com.batuhan.phonedirectory.data.model.Contact

data class ContactsState(
    val contacts: List<Contact> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val searchResults: List<Contact> = emptyList(),
    val isSearching: Boolean = false,
    val searchHistory: List<String> = emptyList(),
    val showSearchHistory: Boolean = false
)
