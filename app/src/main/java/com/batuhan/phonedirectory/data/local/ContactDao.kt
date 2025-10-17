package com.batuhan.phonedirectory.data.local

import androidx.room.*
import com.batuhan.phonedirectory.data.model.Contact
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {
    
    @Query("SELECT * FROM contacts ORDER BY firstName ASC")
    fun getAllContacts(): Flow<List<Contact>>
    
    @Query("SELECT * FROM contacts WHERE id = :id")
    suspend fun getContactById(id: String): Contact?
    
    @Query("SELECT * FROM contacts WHERE LOWER(firstName) LIKE '%' || LOWER(:query) || '%' OR LOWER(lastName) LIKE '%' || LOWER(:query) || '%' OR phoneNumber LIKE '%' || :query || '%'")
    fun searchContacts(query: String): Flow<List<Contact>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: Contact)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContacts(contacts: List<Contact>)
    
    @Update
    suspend fun updateContact(contact: Contact)
    
    @Delete
    suspend fun deleteContact(contact: Contact)
    
    @Query("DELETE FROM contacts WHERE id = :id")
    suspend fun deleteContactById(id: String)
    
    @Query("DELETE FROM contacts")
    suspend fun deleteAllContacts()
}
