package com.batuhan.phonedirectory.presentation.add_contact

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.batuhan.phonedirectory.data.model.ContactRequest
import com.batuhan.phonedirectory.domain.usecase.CreateContactUseCase
import com.batuhan.phonedirectory.util.Resource
import com.batuhan.phonedirectory.util.ValidationUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddContactViewModel @Inject constructor(
    private val createContactUseCase: CreateContactUseCase
) : ViewModel() {
    
    private val _state = mutableStateOf(AddContactState())
    val state: State<AddContactState> = _state
    
    fun onEvent(event: AddContactEvent) {
        when (event) {
            is AddContactEvent.FirstNameChanged -> {
                _state.value = _state.value.copy(firstName = event.firstName)
            }
            is AddContactEvent.LastNameChanged -> {
                _state.value = _state.value.copy(lastName = event.lastName)
            }
            is AddContactEvent.PhoneNumberChanged -> {
                _state.value = _state.value.copy(phoneNumber = event.phoneNumber)
            }
            is AddContactEvent.PhotoSelected -> {
                _state.value = _state.value.copy(profilePhoto = event.photoUri)
            }
            is AddContactEvent.SaveContact -> {
                saveContact()
            }
            is AddContactEvent.CancelContact -> {
                resetState()
            }
            is AddContactEvent.ShowPhotoOptions -> {
                // Handle photo options dialog
            }
            is AddContactEvent.DismissSuccessAnimation -> {
                _state.value = _state.value.copy(showSuccessAnimation = false)
            }
        }
    }
    
    private fun saveContact() {
        val currentState = _state.value
        
        if (!ValidationUtils.isValidName(currentState.firstName)) {
            _state.value = _state.value.copy(error = "Please enter a valid first name")
            return
        }
        
        if (!ValidationUtils.isValidName(currentState.lastName)) {
            _state.value = _state.value.copy(error = "Please enter a valid last name")
            return
        }
        
        if (!ValidationUtils.isValidPhoneNumber(currentState.phoneNumber)) {
            _state.value = _state.value.copy(error = "Please enter a valid phone number")
            return
        }
        
        val contactRequest = ContactRequest(
            firstName = currentState.firstName.trim(),
            lastName = currentState.lastName.trim(),
            phoneNumber = currentState.phoneNumber.trim(),
            profileImageUrl = currentState.profilePhoto
        )
        
        createContactUseCase(contactRequest).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        isLoading = false,
                        isContactCreated = true,
                        showSuccessAnimation = true,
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
    
    private fun resetState() {
        _state.value = AddContactState()
    }
    
    fun isFormValid(): Boolean {
        val currentState = _state.value
        return currentState.firstName.isNotBlank() && 
               currentState.lastName.isNotBlank() && 
               currentState.phoneNumber.isNotBlank()
    }
}
