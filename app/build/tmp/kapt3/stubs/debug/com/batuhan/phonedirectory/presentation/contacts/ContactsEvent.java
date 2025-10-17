package com.batuhan.phonedirectory.presentation.contacts;

import com.batuhan.phonedirectory.data.model.Contact;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\t\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "", "()V", "ClearSearch", "ClearSearchHistory", "ContactDeleted", "DeleteContact", "LoadContacts", "RefreshContacts", "SearchContacts", "SelectContact", "ToggleSearchHistory", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ClearSearch;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ClearSearchHistory;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ContactDeleted;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$DeleteContact;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$LoadContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$RefreshContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$SearchContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$SelectContact;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ToggleSearchHistory;", "app_debug"})
public abstract class ContactsEvent {
    
    private ContactsEvent() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ClearSearch;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "()V", "app_debug"})
    public static final class ClearSearch extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.ClearSearch INSTANCE = null;
        
        private ClearSearch() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ClearSearchHistory;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "()V", "app_debug"})
    public static final class ClearSearchHistory extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.ClearSearchHistory INSTANCE = null;
        
        private ClearSearchHistory() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ContactDeleted;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "contactId", "", "(Ljava/lang/String;)V", "getContactId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class ContactDeleted extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String contactId = null;
        
        public ContactDeleted(@org.jetbrains.annotations.NotNull
        java.lang.String contactId) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getContactId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.ContactDeleted copy(@org.jetbrains.annotations.NotNull
        java.lang.String contactId) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$DeleteContact;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "contactId", "", "(Ljava/lang/String;)V", "getContactId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class DeleteContact extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String contactId = null;
        
        public DeleteContact(@org.jetbrains.annotations.NotNull
        java.lang.String contactId) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getContactId() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.DeleteContact copy(@org.jetbrains.annotations.NotNull
        java.lang.String contactId) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$LoadContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "()V", "app_debug"})
    public static final class LoadContacts extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.LoadContacts INSTANCE = null;
        
        private LoadContacts() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$RefreshContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "()V", "app_debug"})
    public static final class RefreshContacts extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.RefreshContacts INSTANCE = null;
        
        private RefreshContacts() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$SearchContacts;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "query", "", "(Ljava/lang/String;)V", "getQuery", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class SearchContacts extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String query = null;
        
        public SearchContacts(@org.jetbrains.annotations.NotNull
        java.lang.String query) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getQuery() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.SearchContacts copy(@org.jetbrains.annotations.NotNull
        java.lang.String query) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$SelectContact;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "contact", "Lcom/batuhan/phonedirectory/data/model/Contact;", "(Lcom/batuhan/phonedirectory/data/model/Contact;)V", "getContact", "()Lcom/batuhan/phonedirectory/data/model/Contact;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class SelectContact extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        @org.jetbrains.annotations.NotNull
        private final com.batuhan.phonedirectory.data.model.Contact contact = null;
        
        public SelectContact(@org.jetbrains.annotations.NotNull
        com.batuhan.phonedirectory.data.model.Contact contact) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.data.model.Contact getContact() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.data.model.Contact component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.SelectContact copy(@org.jetbrains.annotations.NotNull
        com.batuhan.phonedirectory.data.model.Contact contact) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent$ToggleSearchHistory;", "Lcom/batuhan/phonedirectory/presentation/contacts/ContactsEvent;", "show", "", "(Z)V", "getShow", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_debug"})
    public static final class ToggleSearchHistory extends com.batuhan.phonedirectory.presentation.contacts.ContactsEvent {
        private final boolean show = false;
        
        public ToggleSearchHistory(boolean show) {
        }
        
        public final boolean getShow() {
            return false;
        }
        
        public final boolean component1() {
            return false;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.contacts.ContactsEvent.ToggleSearchHistory copy(boolean show) {
            return null;
        }
        
        @java.lang.Override
        public boolean equals(@org.jetbrains.annotations.Nullable
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override
        @org.jetbrains.annotations.NotNull
        public java.lang.String toString() {
            return null;
        }
    }
}