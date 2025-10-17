package com.batuhan.phonedirectory.presentation.navigation

sealed class Screen(val route: String) {
    object ContactList : Screen("contact_list")
    object AddContact : Screen("add_contact")
    object ContactDetail : Screen("contact_detail/{contactId}?editMode={editMode}") {
        fun createRoute(contactId: String, editMode: Boolean = false) = "contact_detail/$contactId?editMode=$editMode"
    }
}
