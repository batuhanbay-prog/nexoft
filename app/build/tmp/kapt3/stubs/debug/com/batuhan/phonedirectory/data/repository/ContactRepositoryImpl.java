package com.batuhan.phonedirectory.data.repository;

import com.batuhan.phonedirectory.data.local.ContactDao;
import com.batuhan.phonedirectory.data.model.Contact;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.data.remote.ContactApiService;
import com.batuhan.phonedirectory.domain.repository.ContactRepository;
import com.batuhan.phonedirectory.util.Resource;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\t0\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\t0\bH\u0016J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\"\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00120\t0\b2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J$\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2 = {"Lcom/batuhan/phonedirectory/data/repository/ContactRepositoryImpl;", "Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;", "apiService", "Lcom/batuhan/phonedirectory/data/remote/ContactApiService;", "contactDao", "Lcom/batuhan/phonedirectory/data/local/ContactDao;", "(Lcom/batuhan/phonedirectory/data/remote/ContactApiService;Lcom/batuhan/phonedirectory/data/local/ContactDao;)V", "createContact", "Lkotlinx/coroutines/flow/Flow;", "Lcom/batuhan/phonedirectory/util/Resource;", "Lcom/batuhan/phonedirectory/data/model/Contact;", "contactRequest", "Lcom/batuhan/phonedirectory/data/model/ContactRequest;", "deleteContact", "", "id", "", "getAllContacts", "", "getContactById", "searchContacts", "query", "updateContact", "app_debug"})
public final class ContactRepositoryImpl implements com.batuhan.phonedirectory.domain.repository.ContactRepository {
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.data.remote.ContactApiService apiService = null;
    @org.jetbrains.annotations.NotNull
    private final com.batuhan.phonedirectory.data.local.ContactDao contactDao = null;
    
    @javax.inject.Inject
    public ContactRepositoryImpl(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.remote.ContactApiService apiService, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.local.ContactDao contactDao) {
        super();
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<java.util.List<com.batuhan.phonedirectory.data.model.Contact>>> getAllContacts() {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> getContactById(@org.jetbrains.annotations.NotNull
    java.lang.String id) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> createContact(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contactRequest) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> updateContact(@org.jetbrains.annotations.NotNull
    java.lang.String id, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contactRequest) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<kotlin.Unit>> deleteContact(@org.jetbrains.annotations.NotNull
    java.lang.String id) {
        return null;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<java.util.List<com.batuhan.phonedirectory.data.model.Contact>>> searchContacts(@org.jetbrains.annotations.NotNull
    java.lang.String query) {
        return null;
    }
}