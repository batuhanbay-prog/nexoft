package com.batuhan.phonedirectory.domain.usecase

import com.batuhan.phonedirectory.domain.repository.ContactRepository
import com.batuhan.phonedirectory.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class DeleteContactUseCase @Inject constructor(
    private val repository: ContactRepository
) {
    operator fun invoke(id: String): Flow<Resource<Unit>> {
        return repository.deleteContact(id)
    }
}
