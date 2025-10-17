package com.batuhan.phonedirectory.presentation.navigation;

@kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\n\u000b\f\u00a8\u0006\r"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "AddContact", "ContactDetail", "ContactList", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen$AddContact;", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen$ContactDetail;", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen$ContactList;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/navigation/Screen$AddContact;", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen;", "()V", "app_debug"})
    public static final class AddContact extends com.batuhan.phonedirectory.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.navigation.Screen.AddContact INSTANCE = null;
        
        private AddContact() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a8\u0006\b"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/navigation/Screen$ContactDetail;", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen;", "()V", "createRoute", "", "contactId", "editMode", "", "app_debug"})
    public static final class ContactDetail extends com.batuhan.phonedirectory.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.navigation.Screen.ContactDetail INSTANCE = null;
        
        private ContactDetail() {
        }
        
        @org.jetbrains.annotations.NotNull
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull
        java.lang.String contactId, boolean editMode) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 8, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/batuhan/phonedirectory/presentation/navigation/Screen$ContactList;", "Lcom/batuhan/phonedirectory/presentation/navigation/Screen;", "()V", "app_debug"})
    public static final class ContactList extends com.batuhan.phonedirectory.presentation.navigation.Screen {
        @org.jetbrains.annotations.NotNull
        public static final com.batuhan.phonedirectory.presentation.navigation.Screen.ContactList INSTANCE = null;
        
        private ContactList() {
        }
    }
}