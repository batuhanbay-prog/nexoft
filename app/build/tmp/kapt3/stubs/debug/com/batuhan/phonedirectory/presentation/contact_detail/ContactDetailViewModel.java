package com.batuhan.phonedirectory.presentation.contact_detail;

import android.content.ContentValues;
import android.content.Context;
import android.provider.ContactsContract;
import androidx.compose.runtime.State;
import androidx.lifecycle.ViewModel;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.domain.repository.ContactRepository;
import com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase;
import com.batuhan.phonedirectory.domain.usecase.UpdateContactUseCase;
import com.batuhan.phonedirectory.util.Resource;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0013H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contact_detail/ContactDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;", "updateContactUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/UpdateContactUseCase;", "deleteContactUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/DeleteContactUseCase;", "context", "Landroid/content/Context;", "(Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;Lcom/batuhan/phonedirectory/domain/usecase/UpdateContactUseCase;Lcom/batuhan/phonedirectory/domain/usecase/DeleteContactUseCase;Landroid/content/Context;)V", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/batuhan/phonedirectory/presentation/contact_detail/ContactDetailState;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "cancelEdit", "", "deleteContact", "loadContact", "contactId", "", "onEvent", "event", "Lcom/batuhan/phonedirectory/presentation/contact_detail/ContactDetailEvent;", "saveChanges", "saveToPhoneContacts", "toggleEditMode", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class ContactDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.repository.ContactRepository repository = null;
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.UpdateContactUseCase updateContactUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase deleteContactUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState<com.batuhan.phonedirectory.presentation.contact_detail.ContactDetailState> _state = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.contact_detail.ContactDetailState> state = null;
    
    @javax.inject.Inject
    public ContactDetailViewModel(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.repository.ContactRepository repository, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.UpdateContactUseCase updateContactUseCase, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase deleteContactUseCase, @dagger.hilt.android.qualifiers.ApplicationContext
    @org.jetbrains.annotations.NotNull
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.contact_detail.ContactDetailState> getState() {
        return null;
    }
    
    public final void onEvent(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.presentation.contact_detail.ContactDetailEvent event) {
    }
    
    private final void loadContact(java.lang.String contactId) {
    }
    
    private final void toggleEditMode() {
    }
    
    private final void saveChanges() {
    }
    
    private final void cancelEdit() {
    }
    
    private final void deleteContact() {
    }
    
    private final void saveToPhoneContacts() {
    }
}