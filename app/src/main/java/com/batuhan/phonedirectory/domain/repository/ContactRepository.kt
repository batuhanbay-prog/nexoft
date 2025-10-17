package com.batuhan.phonedirectory.domain.repository

import com.batuhan.phonedirectory.data.model.Contact
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.util.Resource
import kotlinx.coroutines.flow.Flow

interface ContactRepository {
    fun getAllContacts(): Flow<Resource<List<Contact>>>
    fun getContactById(id: String): Flow<Resource<Contact>>
    fun createContact(contactRequest: ContactRequest): Flow<Resource<Contact>>
    fun updateContact(id: String, contactRequest: ContactRequest): Flow<Resource<Contact>>
    fun deleteContact(id: String): Flow<Resource<Unit>>
    fun searchContacts(query: String): Flow<Resource<List<Contact>>>
}
