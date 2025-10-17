package com.batuhan.phonedirectory.domain.repository;

import com.batuhan.phonedirectory.data.model.Contact;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.util.Resource;
import kotlinx.coroutines.flow.Flow;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001c\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00040\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\u00040\u0003H&J\u001c\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\"\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\u00040\u00032\u0006\u0010\u0010\u001a\u00020\u000bH&J$\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\u0012"}, d2 = {"Lcom/batuhan/phonedirectory/domain/repository/ContactRepository;", "", "createContact", "Lkotlinx/coroutines/flow/Flow;", "Lcom/batuhan/phonedirectory/util/Resource;", "Lcom/batuhan/phonedirectory/data/model/Contact;", "contactRequest", "Lcom/batuhan/phonedirectory/data/model/ContactRequest;", "deleteContact", "", "id", "", "getAllContacts", "", "getContactById", "searchContacts", "query", "updateContact", "app_debug"})
public abstract interface ContactRepository {
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<java.util.List<com.batuhan.phonedirectory.data.model.Contact>>> getAllContacts();
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> getContactById(@org.jetbrains.annotations.NotNull
    java.lang.String id);
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> createContact(@org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contactRequest);
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<com.batuhan.phonedirectory.data.model.Contact>> updateContact(@org.jetbrains.annotations.NotNull
    java.lang.String id, @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contactRequest);
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<kotlin.Unit>> deleteContact(@org.jetbrains.annotations.NotNull
    java.lang.String id);
    
    @org.jetbrains.annotations.NotNull
    public abstract kotlinx.coroutines.flow.Flow<com.batuhan.phonedirectory.util.Resource<java.util.List<com.batuhan.phonedirectory.data.model.Contact>>> searchContacts(@org.jetbrains.annotations.NotNull
    java.lang.String query);
}