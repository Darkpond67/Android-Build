package com.headlinesnow.android.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.headlinesnow.android.data.preferences.FontSize;
import com.headlinesnow.android.data.preferences.Theme;
import com.headlinesnow.android.data.preferences.UserPreferencesManager;
import com.headlinesnow.android.data.preferences.ViewMode;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\rJ\u000e\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u001f"}, d2 = {"Lcom/headlinesnow/android/ui/viewmodel/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "preferencesManager", "Lcom/headlinesnow/android/data/preferences/UserPreferencesManager;", "(Lcom/headlinesnow/android/data/preferences/UserPreferencesManager;)V", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/headlinesnow/android/ui/viewmodel/SettingsUiState;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "setAutoRefresh", "", "autoRefresh", "", "setDefaultCategory", "category", "", "setDefaultView", "viewMode", "Lcom/headlinesnow/android/data/preferences/ViewMode;", "setFontSize", "fontSize", "Lcom/headlinesnow/android/data/preferences/FontSize;", "setRefreshInterval", "interval", "", "setShowImages", "showImages", "setTheme", "theme", "Lcom/headlinesnow/android/data/preferences/Theme;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.UserPreferencesManager preferencesManager = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.headlinesnow.android.ui.viewmodel.SettingsUiState> uiState = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.UserPreferencesManager preferencesManager) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.headlinesnow.android.ui.viewmodel.SettingsUiState> getUiState() {
        return null;
    }
    
    public final void setTheme(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.Theme theme) {
    }
    
    public final void setFontSize(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.FontSize fontSize) {
    }
    
    public final void setDefaultView(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.ViewMode viewMode) {
    }
    
    public final void setShowImages(boolean showImages) {
    }
    
    public final void setAutoRefresh(boolean autoRefresh) {
    }
    
    public final void setRefreshInterval(long interval) {
    }
    
    public final void setDefaultCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
    }
}