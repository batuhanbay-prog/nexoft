package com.batuhan.phonedirectory.data.model

import com.google.gson.annotations.SerializedName

data class ContactResponse(
    @SerializedName("contacts")
    val contacts: List<Contact>
)

data class ContactRequest(
    @SerializedName("firstName")
    val firstName: String,
    
    @SerializedName("lastName")
    val lastName: String,
    
    @SerializedName("phoneNumber") 
    val phoneNumber: String,
    
    @SerializedName("profileImageUrl")
    val profileImageUrl: String? = null
)

data class ApiResponse<T>(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("messages")
    val messages: List<String>? = null,
    
    @SerializedName("data")
    val data: T? = null,
    
    @SerializedName("status")
    val status: Int
)

data class UserListData(
    @SerializedName("users")
    val users: List<Contact>
)

data class UserData(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("createdAt")
    val createdAt: String,
    
    @SerializedName("firstName")
    val firstName: String,
    
    @SerializedName("lastName")
    val lastName: String,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    
    @SerializedName("profileImageUrl")
    val profileImageUrl: String?
)
