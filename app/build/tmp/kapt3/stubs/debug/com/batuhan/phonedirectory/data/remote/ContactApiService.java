package com.batuhan.phonedirectory.data.remote;

import com.batuhan.phonedirectory.data.model.ApiResponse;
import com.batuhan.phonedirectory.data.model.Contact;
import com.batuhan.phonedirectory.data.model.ContactRequest;
import com.batuhan.phonedirectory.data.model.ContactResponse;
import com.batuhan.phonedirectory.data.model.UserListData;
import com.batuhan.phonedirectory.data.model.UserData;
import retrofit2.Response;
import retrofit2.http.*;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\'\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\bJ\'\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00040\u0003H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ\'\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\'\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u000bH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ1\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0017"}, d2 = {"Lcom/batuhan/phonedirectory/data/remote/ContactApiService;", "", "createContact", "Lretrofit2/Response;", "Lcom/batuhan/phonedirectory/data/model/ApiResponse;", "Lcom/batuhan/phonedirectory/data/model/UserData;", "contact", "Lcom/batuhan/phonedirectory/data/model/ContactRequest;", "(Lcom/batuhan/phonedirectory/data/model/ContactRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteContact", "id", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllContacts", "Lcom/batuhan/phonedirectory/data/model/UserListData;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getContactById", "searchContacts", "", "Lcom/batuhan/phonedirectory/data/model/Contact;", "query", "updateContact", "(Ljava/lang/String;Lcom/batuhan/phonedirectory/data/model/ContactRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ContactApiService {
    
    @retrofit2.http.GET(value = "api/User/GetAll")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getAllContacts(@org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.batuhan.phonedirectory.data.model.ApiResponse<com.batuhan.phonedirectory.data.model.UserListData>>> $completion);
    
    @retrofit2.http.GET(value = "api/User/{id}")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object getContactById(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull
    java.lang.String id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.batuhan.phonedirectory.data.model.ApiResponse<com.batuhan.phonedirectory.data.model.UserData>>> $completion);
    
    @retrofit2.http.POST(value = "api/User")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object createContact(@retrofit2.http.Body
    @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contact, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.batuhan.phonedirectory.data.model.ApiResponse<com.batuhan.phonedirectory.data.model.UserData>>> $completion);
    
    @retrofit2.http.PUT(value = "api/User/{id}")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object updateContact(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull
    java.lang.String id, @retrofit2.http.Body
    @org.jetbrains.annotations.NotNull
    com.batuhan.phonedirectory.data.model.ContactRequest contact, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.batuhan.phonedirectory.data.model.ApiResponse<com.batuhan.phonedirectory.data.model.UserData>>> $completion);
    
    @retrofit2.http.DELETE(value = "api/User/{id}")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object deleteContact(@retrofit2.http.Path(value = "id")
    @org.jetbrains.annotations.NotNull
    java.lang.String id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.batuhan.phonedirectory.data.model.ApiResponse<java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "api/User/Search")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object searchContacts(@retrofit2.http.Query(value = "query")
    @org.jetbrains.annotations.NotNull
    java.lang.String query, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.batuhan.phonedirectory.data.model.Contact>>> $completion);
}