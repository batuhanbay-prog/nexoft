package com.batuhan.phonedirectory.domain.usecase

import com.batuhan.phonedirectory.data.model.Contact
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.domain.repository.ContactRepository
import com.batuhan.phonedirectory.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UpdateContactUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(id: String, contactRequest: ContactRequest): Flow<Resource<Contact>> {
        return repository.updateContact(id, contactRequest)
    }
}
