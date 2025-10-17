package com.batuhan.phonedirectory.presentation.add_contact;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\b\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "", "()V", "CancelContact", "DismissSuccessAnimation", "FirstNameChanged", "LastNameChanged", "PhoneNumberChanged", "PhotoSelected", "SaveContact", "ShowPhotoOptions", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$CancelContact;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$DismissSuccessAnimation;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$FirstNameChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$LastNameChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$PhoneNumberChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$PhotoSelected;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$SaveContact;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$ShowPhotoOptions;", "app_debug"})
public abstract class AddContactEvent {
    
    private AddContactEvent() {
        super();
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$CancelContact;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "()V", "app_debug"})
    public static final class CancelContact extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.CancelContact INSTANCE = null;
        
        private CancelContact() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$DismissSuccessAnimation;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "()V", "app_debug"})
    public static final class DismissSuccessAnimation extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.DismissSuccessAnimation INSTANCE = null;
        
        private DismissSuccessAnimation() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$FirstNameChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "firstName", "", "(Ljava/lang/String;)V", "getFirstName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class FirstNameChanged extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String firstName = null;
        
        public FirstNameChanged(@org.jetbrains.annotations.NotNull
        java.lang.String firstName) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getFirstName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.FirstNameChanged copy(@org.jetbrains.annotations.NotNull
        java.lang.String firstName) {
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
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$LastNameChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "lastName", "", "(Ljava/lang/String;)V", "getLastName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class LastNameChanged extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String lastName = null;
        
        public LastNameChanged(@org.jetbrains.annotations.NotNull
        java.lang.String lastName) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getLastName() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.LastNameChanged copy(@org.jetbrains.annotations.NotNull
        java.lang.String lastName) {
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
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$PhoneNumberChanged;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "phoneNumber", "", "(Ljava/lang/String;)V", "getPhoneNumber", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class PhoneNumberChanged extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String phoneNumber = null;
        
        public PhoneNumberChanged(@org.jetbrains.annotations.NotNull
        java.lang.String phoneNumber) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getPhoneNumber() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.PhoneNumberChanged copy(@org.jetbrains.annotations.NotNull
        java.lang.String phoneNumber) {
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
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$PhotoSelected;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "photoUri", "", "(Ljava/lang/String;)V", "getPhotoUri", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
    public static final class PhotoSelected extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        private final java.lang.String photoUri = null;
        
        public PhotoSelected(@org.jetbrains.annotations.NotNull
        java.lang.String photoUri) {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String getPhotoUri() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String component1() {
            return null;
        }
        
        @org.jetbrains.annotations.NotNull
        public final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.PhotoSelected copy(@org.jetbrains.annotations.NotNull
        java.lang.String photoUri) {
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
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$SaveContact;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "()V", "app_debug"})
    public static final class SaveContact extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.SaveContact INSTANCE = null;
        
        private SaveContact() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent$ShowPhotoOptions;", "Lcom/batuhan/phonedirectory/presentation/add_contact/AddContactEvent;", "()V", "app_debug"})
    public static final class ShowPhotoOptions extends com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.add_contact.AddContactEvent.ShowPhotoOptions INSTANCE = null;
        
        private ShowPhotoOptions() {
        }
    }
}