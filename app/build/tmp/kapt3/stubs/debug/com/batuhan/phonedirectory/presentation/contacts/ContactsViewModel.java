package com.batuhan.phonedirectory.presentation.contacts;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.runtime.State;
import androidx.lifecycle.ViewModel;
import com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase;
import com.batuhan.phonedirectory.domain.usecase.GetAllContactsUseCase;
import com.batuhan.phonedirectory.domain.usecase.SearchContactsUseCase;
import com.batuhan.phonedirectory.util.Constants;
import com.batuhan.phonedirectory.util.Resource;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\b\u0010 \u001a\u00020\u0019H\u0002J\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001bH\u0002J\u0016\u0010%\u001a\u00020\u00192\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\'H\u0002J\u0010\u0010(\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006)"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsViewModel;", "Landroidx/lifecycle/ViewModel;", "getAllContactsUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/GetAllContactsUseCase;", "searchContactsUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/SearchContactsUseCase;", "deleteContactUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/DeleteContactUseCase;", "context", "Landroid/content/Context;", "(Lcom/batuhan/phonedirectory/domain/usecase/GetAllContactsUseCase;Lcom/batuhan/phonedirectory/domain/usecase/SearchContactsUseCase;Lcom/batuhan/phonedirectory/domain/usecase/DeleteContactUseCase;Landroid/content/Context;)V", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsState;", "gson", "Lcom/google/gson/Gson;", "searchJob", "Lkotlinx/coroutines/Job;", "sharedPrefs", "Landroid/content/SharedPreferences;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "addToSearchHistory", "", "query", "", "clearSearchHistory", "deleteContact", "contactId", "loadContacts", "loadSearchHistory", "onEvent", "event", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "removeContactFromState", "saveSearchHistory", "history", "", "searchContacts", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class ContactsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.GetAllContactsUseCase getAllContactsUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.SearchContactsUseCase searchContactsUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase deleteContactUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState<com.batuhan.phonedirectory.presentation.contacts.ContactsState> _state = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.contacts.ContactsState> state = null;
    @org.jetbrains.annotations.NotNull
    private final android.content.SharedPreferences sharedPrefs = null;
    @org.jetbrains.annotations.NotNull
    private final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.Nullable
    private kotlinx.coroutines.Job searchJob;
    
    @javax.inject.Inject
    public ContactsViewModel(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.GetAllContactsUseCase getAllContactsUseCase, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.SearchContactsUseCase searchContactsUseCase, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase deleteContactUseCase, @dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.contacts.ContactsState> getState() {
        return null;
    }
    
    public final void onEvent(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.presentation.contacts.ContactsEvent event) {
    }
    
    private final void loadContacts() {
    }
    
    private final void searchContacts(java.lang.String query) {
    }
    
    private final void removeContactFromState(java.lang.String contactId) {
    }
    
    private final void deleteContact(java.lang.String contactId) {
    }
    
    private final void addToSearchHistory(java.lang.String query) {
    }
    
    private final void loadSearchHistory() {
    }
    
    private final void saveSearchHistory(java.util.List<java.lang.String> history) {
    }
    
    private final void clearSearchHistory() {
    }
}