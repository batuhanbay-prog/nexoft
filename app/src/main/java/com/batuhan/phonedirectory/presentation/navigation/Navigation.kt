package com.batuhan.phonedirectory.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import com.batuhan.phonedirectory.presentation.add_contact.AddContactScreen
import com.batuhan.phonedirectory.presentation.contact_detail.ContactDetailScreen
import com.batuhan.phonedirectory.presentation.contacts.ContactsScreen

@Composable
fun Navigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.ContactList.route
    ) {
        composable(Screen.ContactList.route) {
            val savedStateHandle = navController.currentBackStackEntry?.savedStateHandle
            val deletedId = savedStateHandle?.get<String>("deletedContactId")
            ContactsScreen(
                onNavigateToAddContact = {
                    navController.navigate(Screen.AddContact.route)
                },
                onNavigateToContactDetail = { contact, editMode ->
                    navController.navigate(Screen.ContactDetail.createRoute(contact.id, editMode))
                },
                deletedContactId = deletedId,
                onDetailDeletionConsumed = {
                    savedStateHandle?.remove<String>("deletedContactId")
                }
            )
        }
        
        composable(Screen.AddContact.route) {
            AddContactScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onContactCreated = {
                    navController.popBackStack()
                }
            )
        }
        
        composable(
            route = Screen.ContactDetail.route,
            arguments = listOf(
                navArgument("contactId") {
                    type = NavType.StringType
                },
                navArgument("editMode") {
                    type = NavType.BoolType
                    defaultValue = false
                }
            )
        ) { backStackEntry ->
            val contactId = backStackEntry.arguments?.getString("contactId") ?: ""
            val editMode = backStackEntry.arguments?.getBoolean("editMode") ?: false
            ContactDetailScreen(
                contactId = contactId,
                editMode = editMode,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onContactDeleted = {
                    navController.popBackStack()
                },
                onNotifyContactDeleted = { deletedId ->
                    navController.previousBackStackEntry?.savedStateHandle?.set("deletedContactId", deletedId)
                }
            )
        }
    }
}
