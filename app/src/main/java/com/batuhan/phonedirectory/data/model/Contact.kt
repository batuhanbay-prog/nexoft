package com.batuhan.phonedirectory.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

@Entity(tableName = "contacts")
data class Contact(
    @PrimaryKey
    @SerializedName("id")
    val id: String,
    
    @SerializedName("firstName")
    val firstName: String,
    
    @SerializedName("lastName") 
    val lastName: String,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String,
    
    @SerializedName("profilePhoto")
    val profilePhoto: String? = null,
    
    val isLocalContact: Boolean = false,
    val localContactId: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)
