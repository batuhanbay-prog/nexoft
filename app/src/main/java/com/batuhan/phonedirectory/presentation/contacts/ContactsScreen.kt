package com.batuhan.phonedirectory.presentation.contacts

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.input.pointer.pointerInput
import kotlin.math.roundToInt
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.batuhan.phonedirectory.R
import com.batuhan.phonedirectory.data.model.Contact
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.ExperimentalFoundationApi::class, androidx.compose.ui.ExperimentalComposeUiApi::class)
@Composable
fun ContactsScreen(
    onNavigateToAddContact: () -> Unit,
    onNavigateToContactDetail: (Contact, Boolean) -> Unit,
    deletedContactId: String? = null,
    onDetailDeletionConsumed: () -> Unit = {},
    viewModel: ContactsViewModel = hiltViewModel()
) {
    val state = viewModel.state.value
    val keyboardController = LocalSoftwareKeyboardController.current
    val lifecycleOwner = LocalLifecycleOwner.current
    
    LaunchedEffect(Unit) {
        viewModel.onEvent(ContactsEvent.LoadContacts)
    }
    
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                viewModel.onEvent(ContactsEvent.RefreshContacts)
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }
    
    LaunchedEffect(deletedContactId) {
        deletedContactId?.let {
            viewModel.onEvent(ContactsEvent.ContactDeleted(it))
            onDetailDeletionConsumed()
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // Top Bar
        TopAppBar(
            title = {
                Text(
                    text = stringResource(R.string.app_name),
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1C1C1E)
                )
            },
            actions = {
                Box(
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .size(36.dp)
                        .background(
                            color = Color(0xFF007AFF),
                            shape = CircleShape
                        )
                        .clickable { onNavigateToAddContact() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Contact",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFFF5F5F5)
            )
        )
        
        // Search Bar
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            shape = RoundedCornerShape(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = null,
                    tint = Color(0xFF8E8E93),
                    modifier = Modifier.size(20.dp)
                )
                
                TextField(
                    value = state.searchQuery,
                    onValueChange = { query ->
                        viewModel.onEvent(ContactsEvent.SearchContacts(query))
                    },
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_by_name),
                            color = Color(0xFF1C1C1E),
                            fontSize = 16.sp
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp)
                        .onFocusChanged { focusState ->
                            if (focusState.isFocused && state.searchQuery.isEmpty()) {
                                viewModel.onEvent(ContactsEvent.ToggleSearchHistory(true))
                            }
                        },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedTextColor = Color(0xFF1C1C1E),
                        unfocusedTextColor = Color(0xFF1C1C1E)
                    ),
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Search
                    ),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            keyboardController?.hide()
                        }
                    ),
                    singleLine = true
                )
                
                if (state.searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = {
                            viewModel.onEvent(ContactsEvent.ClearSearch)
                            viewModel.onEvent(ContactsEvent.ToggleSearchHistory(false))
                            keyboardController?.hide()
                        }
                    ) {
                        Icon(
                            Icons.Default.Clear,
                            contentDescription = "Clear search",
                            tint = Color(0xFF8E8E93),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
        
        // Content
        when {
            state.isLoading && state.contacts.isEmpty() -> {
                EmptyContactsContent(onAddContactClick = onNavigateToAddContact)
            }
            
            state.showSearchHistory && state.searchHistory.isNotEmpty() -> {
                SearchHistoryContent(
                    searchHistory = state.searchHistory,
                    onHistoryItemClick = { query ->
                        viewModel.onEvent(ContactsEvent.SearchContacts(query))
                        viewModel.onEvent(ContactsEvent.ToggleSearchHistory(false))
                    },
                    onClearHistory = {
                        viewModel.onEvent(ContactsEvent.ClearSearchHistory)
                    }
                )
            }
            
            state.searchQuery.isNotEmpty() -> {
                SearchResultsContent(
                    searchResults = state.searchResults,
                    searchQuery = state.searchQuery,
                    isSearching = state.isSearching,
                    onContactClick = { contact ->
                        onNavigateToContactDetail(contact, false)
                    }
                )
            }
            
            state.contacts.isEmpty() -> {
                EmptyContactsContent(onAddContactClick = onNavigateToAddContact)
            }
            
            else -> {
                ContactListContent(
                    contacts = state.contacts,
                    onContactClick = { contact ->
                        onNavigateToContactDetail(contact, false)
                    },
                    onDeleteContact = { contactId ->
                        viewModel.onEvent(ContactsEvent.DeleteContact(contactId))
                    },
                    onEditContact = { contact ->
                        onNavigateToContactDetail(contact, true)
                    }
                )
            }
        }
    }
}

@Composable
private fun EmptyContactsContent(
    onAddContactClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(100.dp))
        // Circle with person icon
        Box(
            modifier = Modifier
                .size(100.dp)
                .background(
                    color = Color(0xFFE5E5EA),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.size(50.dp),
                tint = Color.White
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "No Contacts",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "Contacts you've added will appear here.",
            fontSize = 14.sp,
            color = Color(0xFF8E8E93),
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        TextButton(
            onClick = onAddContactClick
        ) {
            Text(
                text = "Create New Contact",
                color = Color(0xFF007AFF),
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ContactListContent(
    contacts: List<Contact>,
    onContactClick: (Contact) -> Unit,
    onDeleteContact: (String) -> Unit,
    onEditContact: (Contact) -> Unit
) {
    val groupedContacts = contacts.groupBy { it.firstName.first().uppercaseChar() }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
    ) {
        groupedContacts.forEach { (letter, contactsInGroup) ->
            item {
                // Alphabet Header
                Text(
                    text = letter.toString(),
                    modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF8E8E93)
                )
            }
            
            items(
                items = contactsInGroup,
                key = { it.id }
            ) { contact ->
                SwipeToDeleteItem(
                    contact = contact,
                    onClick = { onContactClick(contact) },
                    onDelete = {
                        onDeleteContact(contact.id)
                    },
                    onEdit = { onEditContact(contact) }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeToDeleteItem(
    contact: Contact,
    onClick: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val density = LocalDensity.current
    val actionWidth = 76.dp
    val totalActionWidth = actionWidth * 2
    val totalActionWidthPx = with(density) { totalActionWidth.toPx() }
    val offsetX = remember { Animatable(0f) }
    var dragJob by remember { mutableStateOf<Job?>(null) }
    val offset = offsetX.value
    val isRevealed = offset < -1f
    
    if (showDeleteDialog) {
        SwipeDeleteConfirmDialog(
            onConfirm = {
                showDeleteDialog = false
                dragJob?.cancel()
                scope.launch {
                    offsetX.animateTo(0f, tween(200))
                }
                onDelete()
            },
            onDismiss = {
                showDeleteDialog = false
                dragJob?.cancel()
                scope.launch {
                    offsetX.animateTo(0f, tween(200))
                }
            }
        )
    }

    Box(modifier = Modifier.fillMaxWidth()) {
        if (isRevealed) {
            Row(
                modifier = Modifier
                    .matchParentSize()
                    .padding(vertical = 4.dp)
                    .align(Alignment.CenterEnd),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .width(actionWidth)
                        .fillMaxHeight()
                        .background(Color(0xFF007AFF), RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp))
                        .clickable {
                            dragJob?.cancel()
                            scope.launch {
                                offsetX.animateTo(0f, tween(200))
                                onEdit()
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = "Edit",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Box(
                    modifier = Modifier
                        .width(actionWidth)
                        .fillMaxHeight()
                        .background(Color(0xFFFF3B30), RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp))
                        .clickable {
                            dragJob?.cancel()
                            showDeleteDialog = true
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Delete",
                        tint = Color.White,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }

        ContactItem(
            contact = contact,
            onClick = {
                dragJob?.cancel()
                scope.launch {
                    offsetX.animateTo(0f, tween(200))
                    onClick()
                }
            },
            modifier = Modifier
                .offset { IntOffset(offset.roundToInt(), 0) }
                .pointerInput(totalActionWidthPx) {
                    detectHorizontalDragGestures(
                        onHorizontalDrag = { change, dragAmount ->
                            change.consume()
                            val newOffset = (offsetX.value + dragAmount)
                                .coerceIn(-totalActionWidthPx, 0f)
                            dragJob?.cancel()
                            dragJob = scope.launch {
                                offsetX.snapTo(newOffset)
                            }
                        },
                        onDragCancel = {
                            dragJob?.cancel()
                            dragJob = scope.launch {
                                offsetX.animateTo(0f, tween(200))
                            }
                        },
                        onDragEnd = {
                            dragJob?.cancel()
                            val target = if (offsetX.value < -totalActionWidthPx / 2f) {
                                -totalActionWidthPx
                            } else {
                                0f
                            }
                            dragJob = scope.launch {
                                offsetX.animateTo(target, tween(200))
                            }
                        }
                    )
                }
        )
    }
}

@Composable
private fun ContactItem(
    contact: Contact,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFF2F2F7)),
                contentAlignment = Alignment.Center
            ) {
                if (contact.profilePhoto != null) {
                    AsyncImage(
                        model = contact.profilePhoto,
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                    )
                } else {
                    Icon(
                        Icons.Default.Person,
                        contentDescription = null,
                        tint = Color(0xFF8E8E93),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
            
            // Contact Info
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(
                    text = "${contact.firstName} ${contact.lastName}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = Color.Black
                )
                
                Text(
                    text = contact.phoneNumber,
                    fontSize = 14.sp,
                    color = Color(0xFF8E8E93)
                )
            }
            
            // Initial letter
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF007AFF)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = contact.firstName.first().uppercase(),
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun SearchHistoryContent(
    searchHistory: List<String>,
    onHistoryItemClick: (String) -> Unit,
    onClearHistory: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "SEARCH HISTORY",
                fontSize = 11.sp,
                color = Color(0xFF8E8E93),
                fontWeight = FontWeight.Medium,
                letterSpacing = 0.5.sp
            )
            
            TextButton(onClick = onClearHistory) {
                Text(
                    text = "Clear All",
                    color = Color(0xFF007AFF),
                    fontSize = 14.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(searchHistory) { query ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onHistoryItemClick(query) }
                        .padding(vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = null,
                        tint = Color(0xFF8E8E93),
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = query,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchResultsContent(
    searchResults: List<Contact>,
    searchQuery: String,
    isSearching: Boolean,
    onContactClick: (Contact) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        if (isSearching) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Color(0xFF007AFF))
            }
        } else if (searchResults.isEmpty()) {
            // No Results
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F5F5)),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(120.dp))
                
                Box(
                    modifier = Modifier.size(90.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .background(Color(0xFFD1D1D6), CircleShape)
                    )
                    
                    Icon(
                        Icons.Default.Search,
                        contentDescription = null,
                        modifier = Modifier
                            .size(64.dp)
                            .offset(x = 0.dp, y = 0.dp),
                        tint = Color.White
                    )
                    
                    Icon(
                        Icons.Default.Clear,
                        contentDescription = null,
                        modifier = Modifier
                            .size(14.dp)
                            .offset(x = (-4).dp, y = (-6).dp),
                        tint = Color.White
                    )
                }
                
                Spacer(modifier = Modifier.height(20.dp))
                
                Text(
                    text = "No Results",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "The user you are looking for could not be found.",
                    fontSize = 14.sp,
                    color = Color(0xFF8E8E93),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 40.dp)
                )
            }
        } else {
            // Search Results
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F5F5)),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
            ) {
                item {
                    Text(
                        text = stringResource(R.string.your_results_matches),
                        fontSize = 13.sp,
                        color = Color(0xFF8E8E93),
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                
                items(searchResults) { contact ->
                    ContactItem(
                        contact = contact,
                        onClick = { onContactClick(contact) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SwipeDeleteConfirmDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = Color.White,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.delete_contact),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = stringResource(R.string.delete_confirmation),
                fontSize = 14.sp,
                color = Color(0xFF8E8E93),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    border = BorderStroke(1.dp, Color(0xFFE5E5EA)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Black
                    )
                ) {
                    Text(
                        text = stringResource(R.string.no),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black
                    )
                ) {
                    Text(
                        text = stringResource(R.string.yes),
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
