package com.batuhan.phonedirectory.presentation.contacts;

import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.LocalSoftwareKeyboardController;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.style.TextAlign;
import com.batuhan.phonedirectory.R;
import com.batuhan.phonedirectory.data.model.Contact;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;

@kotlin.Metadata(mv = {1, 8, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0003\u001aR\u0010\b\u001a\u00020\u00012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fH\u0003\u001aV\u0010\u0010\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0018\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007\u001a\u0016\u0010\u0019\u001a\u00020\u00012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a8\u0010\u001b\u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000e0\n2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a:\u0010\u001f\u001a\u00020\u00012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u00142\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\fH\u0003\u001a$\u0010#\u001a\u00020\u00012\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u001a:\u0010&\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003\u00a8\u0006)"}, d2 = {"ContactItem", "", "contact", "Lcom/batuhan/phonedirectory/data/model/Contact;", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "ContactListContent", "contacts", "", "onContactClick", "Lkotlin/Function1;", "onDeleteContact", "", "onEditContact", "ContactsScreen", "onNavigateToAddContact", "onNavigateToContactDetail", "Lkotlin/Function2;", "", "deletedContactId", "onDetailDeletionConsumed", "viewModel", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsViewModel;", "EmptyContactsContent", "onAddContactClick", "SearchHistoryContent", "searchHistory", "onHistoryItemClick", "onClearHistory", "SearchResultsContent", "searchResults", "searchQuery", "isSearching", "SwipeDeleteConfirmDialog", "onConfirm", "onDismiss", "SwipeToDeleteItem", "onDelete", "onEdit", "app_debug"})
public final class ContactsScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class, androidx.compose.foundation.ExperimentalFoundationApi.class, androidx.compose.ui.ExperimentalComposeUiApi.class})
    @androidx.compose.runtime.Composable
    public static final void ContactsScreen(@org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onNavigateToAddContact, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function2<? super com.batuhan.phonedirectory.data.model.Contact, ? super java.lang.Boolean, kotlin.Unit> onNavigateToContactDetail, @org.jetbrains.annotations.Nullable
    java.lang.String deletedContactId, @org.jetbrains.annotations.NotNull
    kotlin.jvm.functions.Function0<kotlin.Unit> onDetailDeletionConsumed, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.presentation.contacts.ContactsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void EmptyContactsContent(kotlin.jvm.functions.Function0<kotlin.Unit> onAddContactClick) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    private static final void ContactListContent(java.util.List<com.batuhan.phonedirectory.data.model.Contact> contacts, kotlin.jvm.functions.Function1<? super com.batuhan.phonedirectory.data.model.Contact, kotlin.Unit> onContactClick, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onDeleteContact, kotlin.jvm.functions.Function1<? super com.batuhan.phonedirectory.data.model.Contact, kotlin.Unit> onEditContact) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    private static final void SwipeToDeleteItem(com.batuhan.phonedirectory.data.model.Contact contact, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, kotlin.jvm.functions.Function0<kotlin.Unit> onDelete, kotlin.jvm.functions.Function0<kotlin.Unit> onEdit) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void ContactItem(com.batuhan.phonedirectory.data.model.Contact contact, kotlin.jvm.functions.Function0<kotlin.Unit> onClick, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void SearchHistoryContent(java.util.List<java.lang.String> searchHistory, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onHistoryItemClick, kotlin.jvm.functions.Function0<kotlin.Unit> onClearHistory) {
    }
    
    @androidx.compose.runtime.Composable
    private static final void SearchResultsContent(java.util.List<com.batuhan.phonedirectory.data.model.Contact> searchResults, java.lang.String searchQuery, boolean isSearching, kotlin.jvm.functions.Function1<? super com.batuhan.phonedirectory.data.model.Contact, kotlin.Unit> onContactClick) {
    }
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable
    private static final void SwipeDeleteConfirmDialog(kotlin.jvm.functions.Function0<kotlin.Unit> onConfirm, kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}