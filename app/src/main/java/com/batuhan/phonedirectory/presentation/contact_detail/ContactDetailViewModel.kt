package com.batuhan.phonedirectory.presentation.contact_detail

import android.content.ContentValues
import android.content.Context
import android.provider.ContactsContract
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.domain.repository.ContactRepository
import com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase
import com.batuhan.phonedirectory.domain.usecase.UpdateContactUseCase
import com.batuhan.phonedirectory.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactDetailViewModel @Inject constructor(
    private val repository: ContactRepository,
    private val updateContactUseCase: UpdateContactUseCase,
    private val deleteContactUseCase: DeleteContactUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _state = mutableStateOf(ContactDetailState())
    val state: State<ContactDetailState> = _state
    
    fun onEvent(event: ContactDetailEvent) {
        when (event) {
            is ContactDetailEvent.LoadContact -> {
                loadContact(event.contactId)
            }
            is ContactDetailEvent.ToggleEditMode -> {
                toggleEditMode()
            }
            is ContactDetailEvent.ShowEditMenu -> {
                _state.value = _state.value.copy(showEditMenu = true)
            }
            is ContactDetailEvent.HideEditMenu -> {
                _state.value = _state.value.copy(showEditMenu = false)
            }
            is ContactDetailEvent.ShowDeleteDialog -> {
                _state.value = _state.value.copy(
                    showDeleteDialog = true,
                    showEditMenu = false
                )
            }
            is ContactDetailEvent.HideDeleteDialog -> {
                _state.value = _state.value.copy(showDeleteDialog = false)
            }
            is ContactDetailEvent.DeleteContact -> {
                deleteContact()
            }
            is ContactDetailEvent.SaveToPhone -> {
                saveToPhoneContacts()
            }
            is ContactDetailEvent.SaveChanges -> {
                saveChanges()
            }
            is ContactDetailEvent.CancelEdit -> {
                cancelEdit()
            }
            is ContactDetailEvent.UpdateFirstName -> {
                _state.value = _state.value.copy(firstName = event.firstName)
            }
            is ContactDetailEvent.UpdateLastName -> {
                _state.value = _state.value.copy(lastName = event.lastName)
            }
            is ContactDetailEvent.UpdatePhoneNumber -> {
                _state.value = _state.value.copy(phoneNumber = event.phoneNumber)
            }
            is ContactDetailEvent.UpdatePhoto -> {
                _state.value = _state.value.copy(
                    profilePhoto = event.photoUri,
                    photoTimestamp = System.currentTimeMillis()
                )
            }
            is ContactDetailEvent.DismissToast -> {
                _state.value = _state.value.copy(showToast = null)
            }
        }
    }
    
    private fun loadContact(contactId: String) {
        repository.getContactById(contactId).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    val contact = result.data
                    _state.value = _state.value.copy(
                        contact = contact,
                        firstName = contact?.firstName ?: "",
                        lastName = contact?.lastName ?: "",
                        phoneNumber = contact?.phoneNumber ?: "",
                        profilePhoto = contact?.profilePhoto,
                        photoTimestamp = System.currentTimeMillis(),
                        isLoading = false,
                        error = null
                    )
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }
    
    private fun toggleEditMode() {
        val currentState = _state.value
        if (currentState.isEditing) {
            // Cancel edit - restore original values
            currentState.contact?.let { contact ->
                _state.value = _state.value.copy(
                    isEditing = false,
                    firstName = contact.firstName,
                    lastName = contact.lastName,
                    phoneNumber = contact.phoneNumber,
                    profilePhoto = contact.profilePhoto,
                    photoTimestamp = System.currentTimeMillis()
                )
            }
        } else {
            _state.value = _state.value.copy(
                isEditing = true,
                showEditMenu = false
            )
        }
    }
    
    private fun saveChanges() {
        val currentState = _state.value
        val contact = currentState.contact ?: return
        
        if (currentState.firstName.isBlank() || 
            currentState.lastName.isBlank() || 
            currentState.phoneNumber.isBlank()) {
            _state.value = _state.value.copy(error = "All fields must be filled")
            return
        }
        
        val contactRequest = ContactRequest(
            firstName = currentState.firstName.trim(),
            lastName = currentState.lastName.trim(),
            phoneNumber = currentState.phoneNumber.trim(),
            profileImageUrl = currentState.profilePhoto
        )
        
        updateContactUseCase(contact.id, contactRequest).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        contact = result.data,
                        isEditing = false,
                        isUpdating = false,
                        showToast = "Contact updated",
                        error = null
                    )
                }
                is Resource.Error -> {
                    _state.value = _state.value.copy(
                        isUpdating = false,
                        error = result.message
                    )
                }
                is Resource.Loading -> {
                    _state.value = _state.value.copy(isUpdating = true)
                }
            }
        }.launchIn(viewModelScope)
    }
    
    private fun cancelEdit() {
        val currentState = _state.value
        currentState.contact?.let { contact ->
            _state.value = _state.value.copy(
                isEditing = false,
                firstName = contact.firstName,
                lastName = contact.lastName,
                phoneNumber = contact.phoneNumber,
                profilePhoto = contact.profilePhoto,
                photoTimestamp = System.currentTimeMillis()
            )
        }
    }
    
    private fun deleteContact() {
        val contact = _state.value.contact ?: return
        
        viewModelScope.launch {
            _state.value = _state.value.copy(isDeleting = true)
            
            deleteContactUseCase(contact.id).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _state.value = _state.value.copy(
                            isDeleting = false,
                            showDeleteDialog = false,
                            showToast = "Contact deleted"
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            isDeleting = false,
                            showDeleteDialog = false,
                            error = result.message
                        )
                    }
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isDeleting = true)
                    }
                }
            }
        }
    }
    
    private fun saveToPhoneContacts() {
        val contact = _state.value.contact ?: return
        
        viewModelScope.launch {
            try {
                val values = ContentValues().apply {
                    put(ContactsContract.RawContacts.ACCOUNT_TYPE, null as String?)
                    put(ContactsContract.RawContacts.ACCOUNT_NAME, null as String?)
                }
                
                val rawContactUri = context.contentResolver.insert(
                    ContactsContract.RawContacts.CONTENT_URI, values
                )
                
                val rawContactId = rawContactUri?.lastPathSegment?.toLong()
                
                // Add name
                val nameValues = ContentValues().apply {
                    put(ContactsContract.Data.RAW_CONTACT_ID, rawContactId)
                    put(ContactsContract.Data.MIMETYPE, 
                        ContactsContract.CommonDataKinds.StructuredName.CONTENT_ITEM_TYPE)
                    put(ContactsContract.CommonDataKinds.StructuredName.GIVEN_NAME, 
                        contact.firstName)
                    put(ContactsContract.CommonDataKinds.StructuredName.FAMILY_NAME, 
                        contact.lastName)
                }
                context.contentResolver.insert(ContactsContract.Data.CONTENT_URI, nameValues)
                
                // Add phone number
                val phoneValues = ContentValues().apply {
                    put(ContactsContract.Data.RAW_CONTACT_ID, rawContactId)
                    put(ContactsContract.Data.MIMETYPE, 
                        ContactsContract.CommonDataKinds.Phone.CONTENT_ITEM_TYPE)
                    put(ContactsContract.CommonDataKinds.Phone.NUMBER, contact.phoneNumber)
                    put(ContactsContract.CommonDataKinds.Phone.TYPE, 
                        ContactsContract.CommonDataKinds.Phone.TYPE_MOBILE)
                }
                context.contentResolver.insert(ContactsContract.Data.CONTENT_URI, phoneValues)
                
                _state.value = _state.value.copy(
                    isSavedToPhone = true,
                    showToast = "User is added yo your phone!"
                )
                
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = "Telefon rehberine kaydedilemedi: ${e.message}"
                )
            }
        }
    }
}
