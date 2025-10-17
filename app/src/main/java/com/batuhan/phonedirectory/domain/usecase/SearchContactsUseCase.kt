package com.batuhan.phonedirectory.domain.usecase

import com.batuhan.phonedirectory.data.model.Contact
import com.batuhan.phonedirectory.domain.repository.ContactRepository
import com.batuhan.phonedirectory.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class SearchContactsUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(query: String): Flow<Resource<List<Contact>>> {
        return repository.searchContacts(query)
    }
}
