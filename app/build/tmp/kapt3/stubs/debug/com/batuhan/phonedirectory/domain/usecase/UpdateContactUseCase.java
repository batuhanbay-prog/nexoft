package com.batuhan.phonedirectory.domain.usecase;

import com.batuhan.phonedirectory.data.model.Contact;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.domain.repository.ContactRepository;
import com.batuhan.phonedirectory.util.Resource;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2 = {"Lcom/batuhan/phonedirectory/domain/usecase/UpdateContactUseCase;", "", "repository", "Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;", "(Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;)V", "invoke", "Lkotlinx/coroutines/flow/Flow;", "Lcom/batuhan/phonedirectory/util/Resource;", "Lcom/batuhan/phonedirectory/data/model/Contact;", "id", "", "contactRequest", "Lcom/batuhan/phonedirectory/data/model/ContactRequest;", "app_debug"})
public final class UpdateContactUseCase {
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.domain.repository.ContactRepository repository = null;
    
    @javax.inject.Inject
    public UpdateContactUseCase(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.domain.repository.ContactRepository repository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> invoke(@org.jetbrains.annotations.NotNull
    java.lang.String id, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contactRequest) {
        return null;
    }
}