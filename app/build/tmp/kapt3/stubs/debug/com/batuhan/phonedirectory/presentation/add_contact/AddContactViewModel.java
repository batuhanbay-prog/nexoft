package com.batuhan.phonedirectory.presentation.add_contact;

import androidx.compose.runtime.State;
import androidx.lifecycle.ViewModel;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.domain.usecase.CreateContactUseCase;
import com.batuhan.phonedirectory.util.Resource;
import com.batuhan.phonedirectory.util.ValidationUtils;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u000fH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0014"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactViewModel;", "Landroidx/lifecycle/ViewModel;", "createContactUseCase", "Lcom/batuhan/phonedirectory/domain/usecase/CreateContactUseCase;", "(Lcom/batuhan/phonedirectory/domain/usecase/CreateContactUseCase;)V", "_state", "Landroidx/compose/runtime/MutableState;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactState;", "state", "Landroidx/compose/runtime/State;", "getState", "()Landroidx/compose/runtime/State;", "isFormValid", "", "onEvent", "", "event", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "resetState", "saveContact", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class AddContactViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.usecase.CreateContactUseCase createContactUseCase = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.MutableState<com.batuhan.phonedirectory.presentation.add_contact.AddContactState> _state = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.add_contact.AddContactState> state = null;
    
    @javax.inject.Inject
    public AddContactViewModel(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.usecase.CreateContactUseCase createContactUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.compose.runtime.State<com.batuhan.phonedirectory.presentation.add_contact.AddContactState> getState() {
        return null;
    }
    
    public final void onEvent(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent event) {
    }
    
    private final void saveContact() {
    }
    
    private final void resetState() {
    }
    
    public final boolean isFormValid() {
        return false;
    }
}