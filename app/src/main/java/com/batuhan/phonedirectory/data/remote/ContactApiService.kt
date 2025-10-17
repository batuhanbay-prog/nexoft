package com.batuhan.phonedirectory.data.remote

import com.batuhan.phonedirectory.data.model.ApiResponse
import com.batuhan.phonedirectory.data.model.Contact
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.data.model.ContactResponse
import com.batuhan.phonedirectory.data.model.UserListData
import com.batuhan.phonedirectory.data.model.UserData
import retrofit2.Response
import retrofit2.http.*

interface ContactApiService {
    
    @GET("api/User/GetAll")
    suspend fun getAllContacts(): Response<ApiResponse<UserListData>>
    
    @GET("api/User/{id}")
    suspend fun getContactById(@Path("id") id: String): Response<ApiResponse<UserData>>
    
    @POST("api/User")
    suspend fun createContact(
        @Body contact: ContactRequest
    ): Response<ApiResponse<UserData>>
    
    @PUT("api/User/{id}")
    suspend fun updateContact(
        @Path("id") id: String,
        @Body contact: ContactRequest
    ): Response<ApiResponse<UserData>>
    
    @DELETE("api/User/{id}")
    suspend fun deleteContact(@Path("id") id: String): Response<ApiResponse<Any>>
    
    @GET("api/User/Search")
    suspend fun searchContacts(@Query("query") query: String): Response<List<Contact>>
}
