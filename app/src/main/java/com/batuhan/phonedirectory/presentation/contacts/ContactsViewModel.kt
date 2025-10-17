package com.batuhan.phonedirectory.presentation.contacts

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.batuhan.phonedirectory.domain.usecase.DeleteContactUseCase
import com.batuhan.phonedirectory.domain.usecase.GetAllContactsUseCase
import com.batuhan.phonedirectory.domain.usecase.SearchContactsUseCase
import com.batuhan.phonedirectory.util.Constants
import com.batuhan.phonedirectory.util.Resource
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ContactsViewModel @Inject constructor(
    private val getAllContactsUseCase: GetAllContactsUseCase,
    private val searchContactsUseCase: SearchContactsUseCase,
    private val deleteContactUseCase: DeleteContactUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _state = mutableStateOf(ContactsState())
    val state: State<ContactsState> = _state
    
    private val sharedPrefs: SharedPreferences = 
        context.getSharedPreferences("search_history", Context.MODE_PRIVATE)
    private val gson = Gson()
    
    private var searchJob: Job? = null
    
    init {
        loadContacts()
        loadSearchHistory()
    }
    
    fun onEvent(event: ContactsEvent) {
        when (event) {
            is ContactsEvent.LoadContacts -> {
                loadContacts()
            }
            is ContactsEvent.SearchContacts -> {
                searchContacts(event.query)
            }
            is ContactsEvent.SelectContact -> {
                // Navigate to contact detail
            }
            is ContactsEvent.ClearSearch -> {
                _state.value = _state.value.copy(
                    searchQuery = "",
                    searchResults = emptyList(),
                    isSearching = false,
                    showSearchHistory = false
                )
            }
            is ContactsEvent.ClearSearchHistory -> {
                clearSearchHistory()
            }
            is ContactsEvent.DeleteContact -> {
                deleteContact(event.contactId)
            }
            is ContactsEvent.RefreshContacts -> {
                loadContacts()
            }
            is ContactsEvent.ToggleSearchHistory -> {
                _state.value = _state.value.copy(
                    showSearchHistory = event.show
                )
            }
            is ContactsEvent.ContactDeleted -> {
                removeContactFromState(event.contactId)
            }
        }
    }
    
    private fun loadContacts() {
        getAllContactsUseCase().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = _state.value.copy(
                        contacts = result.data ?: emptyList(),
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
    
    private fun searchContacts(query: String) {
        searchJob?.cancel()
        
        _state.value = _state.value.copy(
            searchQuery = query,
            showSearchHistory = query.isEmpty()
        )
        
        if (query.isEmpty()) {
            _state.value = _state.value.copy(
                searchResults = emptyList(),
                isSearching = false
            )
            return
        }
        
        searchJob = viewModelScope.launch {
            _state.value = _state.value.copy(isSearching = true)
            delay(300)
            
            val trimmedQuery = query.trim()
            if (trimmedQuery.length >= 2) {
                addToSearchHistory(trimmedQuery)
            }
            
            val localResults = _state.value.contacts.filter { contact ->
                val fullName = "${contact.firstName} ${contact.lastName}".trim()
                contact.firstName.contains(trimmedQuery, ignoreCase = true) ||
                contact.lastName.contains(trimmedQuery, ignoreCase = true) ||
                fullName.contains(trimmedQuery, ignoreCase = true) ||
                contact.phoneNumber.contains(trimmedQuery, ignoreCase = true)
            }
            
            if (localResults.isNotEmpty()) {
                _state.value = _state.value.copy(
                    searchResults = localResults,
                    isSearching = false,
                    error = null
                )
            }
            
            searchContactsUseCase(trimmedQuery).onEach { result ->
                when (result) {
                    is Resource.Success -> {
                        val mergedResults = result.data?.let { remote ->
                            (localResults + remote).distinctBy { it.id }
                        } ?: localResults
                        _state.value = _state.value.copy(
                            searchResults = mergedResults,
                            isSearching = false,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(
                            searchResults = localResults,
                            isSearching = false,
                            error = result.message
                        )
                    }
                    is Resource.Loading -> {
                        _state.value = _state.value.copy(isSearching = true)
                    }
                }
            }.launchIn(viewModelScope)
        }
    }
    
    private fun removeContactFromState(contactId: String) {
        val currentState = _state.value
        val updatedContacts = currentState.contacts.filterNot { it.id == contactId }
        val updatedResults = currentState.searchResults.filterNot { it.id == contactId }
        _state.value = currentState.copy(
            contacts = updatedContacts,
            searchResults = updatedResults
        )
    }
    
    private fun deleteContact(contactId: String) {
        removeContactFromState(contactId)
        viewModelScope.launch {
            deleteContactUseCase(contactId).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        loadContacts() // Refresh list
                    }
                    is Resource.Error -> {
                        _state.value = _state.value.copy(error = result.message)
                    }
                    is Resource.Loading -> {
                        // Show loading if needed
                    }
                }
            }
        }
    }
    
    private fun addToSearchHistory(query: String) {
        val currentHistory = _state.value.searchHistory.toMutableList()
        if (currentHistory.contains(query)) {
            currentHistory.remove(query)
        }
        currentHistory.add(0, query)
        if (currentHistory.size > Constants.MAX_SEARCH_HISTORY) {
            currentHistory.removeLast()
        }
        
        _state.value = _state.value.copy(searchHistory = currentHistory)
        saveSearchHistory(currentHistory)
    }
    
    private fun loadSearchHistory() {
        val historyJson = sharedPrefs.getString("history", "[]")
        val type = object : TypeToken<List<String>>() {}.type
        val history: List<String> = gson.fromJson(historyJson, type) ?: emptyList()
        _state.value = _state.value.copy(searchHistory = history)
    }
    
    private fun saveSearchHistory(history: List<String>) {
        val historyJson = gson.toJson(history)
        sharedPrefs.edit().putString("history", historyJson).apply()
    }
    
    private fun clearSearchHistory() {
        _state.value = _state.value.copy(searchHistory = emptyList())
        sharedPrefs.edit().clear().apply()
    }
}
