package com.batuhan.phonedirectory.data.repository

import com.batuhan.phonedirectory.data.local.ContactDao
import com.batuhan.phonedirectory.data.model.Contact
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.data.remote.ContactApiService
import com.batuhan.phonedirectory.domain.repository.ContactRepository
import com.batuhan.phonedirectory.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ContactRepositoryImpl @Inject constructor(
    private val apiService: ContactApiService,
    private val contactDao: ContactDao
) : ContactRepository {
    
    override fun getAllContacts(): Flow<Resource<List<Contact>>> = flow {
        emit(Resource.Loading())
        
        try {
            // Show local data first
            val localContacts = contactDao.getAllContacts()
            localContacts.collect { contacts ->
                if (contacts.isNotEmpty()) {
                    emit(Resource.Success(contacts))
                }
            }
            
            // Then fetch from remote
            val response = apiService.getAllContacts()
            if (response.isSuccessful && response.body()?.success == true) {
                val apiResponse = response.body()!!
                val remoteContacts = apiResponse.data?.users ?: emptyList()
                if (remoteContacts.isNotEmpty()) {
                    contactDao.deleteAllContacts()
                    contactDao.insertContacts(remoteContacts)
                    emit(Resource.Success(remoteContacts))
                }
            } else {
                emit(Resource.Error("Contacts could not be loaded"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Network error: ${e.message}"))
        }
    }
    
    override fun getContactById(id: String): Flow<Resource<Contact>> = flow {
        emit(Resource.Loading())
        
        try {
            val localContact = contactDao.getContactById(id)
            if (localContact != null) {
                emit(Resource.Success(localContact))
            }
            
            val response = apiService.getContactById(id)
            if (response.isSuccessful && response.body()?.success == true) {
                val userData = response.body()!!.data
                if (userData != null) {
                    val contact = Contact(
                        id = userData.id,
                        firstName = userData.firstName,
                        lastName = userData.lastName,
                        phoneNumber = userData.phoneNumber,
                        profilePhoto = userData.profileImageUrl
                    )
                    contactDao.insertContact(contact)
                    emit(Resource.Success(contact))
                } else {
                    emit(Resource.Error("Contact not found"))
                }
            } else {
                emit(Resource.Error("Contact not found"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.message}"))
        }
    }
    
    override fun createContact(contactRequest: ContactRequest): Flow<Resource<Contact>> = flow {
        emit(Resource.Loading())
        
        try {
            val response = apiService.createContact(contactRequest)
            if (response.isSuccessful && response.body()?.success == true) {
                val userData = response.body()!!.data
                if (userData != null) {
                    val contact = Contact(
                        id = userData.id,
                        firstName = userData.firstName,
                        lastName = userData.lastName,
                        phoneNumber = userData.phoneNumber,
                        profilePhoto = userData.profileImageUrl
                    )
                    contactDao.insertContact(contact)
                    emit(Resource.Success(contact))
                } else {
                    emit(Resource.Error("Contact could not be created"))
                }
            } else {
                emit(Resource.Error("Contact could not be created"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.message}"))
        }
    }
    
    override fun updateContact(id: String, contactRequest: ContactRequest): Flow<Resource<Contact>> = flow {
        emit(Resource.Loading())
        
        try {
            val response = apiService.updateContact(id, contactRequest)
            if (response.isSuccessful && response.body()?.success == true) {
                val userData = response.body()!!.data
                if (userData != null) {
                    val contact = Contact(
                        id = userData.id,
                        firstName = userData.firstName,
                        lastName = userData.lastName,
                        phoneNumber = userData.phoneNumber,
                        profilePhoto = userData.profileImageUrl
                    )
                    contactDao.updateContact(contact)
                    emit(Resource.Success(contact))
                } else {
                    emit(Resource.Error("Contact could not be updated"))
                }
            } else {
                emit(Resource.Error("Contact could not be updated"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.message}"))
        }
    }
    
    override fun deleteContact(id: String): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        
        try {
            val response = apiService.deleteContact(id)
            if (response.isSuccessful && response.body()?.success == true) {
                contactDao.deleteContactById(id)
                emit(Resource.Success(Unit))
            } else {
                emit(Resource.Error("Contact could not be deleted"))
            }
        } catch (e: Exception) {
            emit(Resource.Error("Error: ${e.message}"))
        }
    }
    
    override fun searchContacts(query: String): Flow<Resource<List<Contact>>> = flow {
        emit(Resource.Loading())
        
        try {
            // Remote search
            val response = apiService.searchContacts(query)
            if (response.isSuccessful && response.body() != null) {
                val results = response.body()!!
                emit(Resource.Success(results))
            } else {
                emit(Resource.Success(emptyList()))
            }
        } catch (e: Exception) {
            emit(Resource.Success(emptyList()))
        }
    }
}
