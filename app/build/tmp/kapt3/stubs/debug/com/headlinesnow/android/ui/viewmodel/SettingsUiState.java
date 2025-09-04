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

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\tH\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\t\u0010\"\u001a\u00020\fH\u00c6\u0003J\t\u0010#\u001a\u00020\u000eH\u00c6\u0003JO\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010%\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c\u00a8\u0006*"}, d2 = {"Lcom/headlinesnow/android/ui/viewmodel/SettingsUiState;", "", "theme", "Lcom/headlinesnow/android/data/preferences/Theme;", "fontSize", "Lcom/headlinesnow/android/data/preferences/FontSize;", "defaultView", "Lcom/headlinesnow/android/data/preferences/ViewMode;", "showImages", "", "autoRefresh", "refreshInterval", "", "defaultCategory", "", "(Lcom/headlinesnow/android/data/preferences/Theme;Lcom/headlinesnow/android/data/preferences/FontSize;Lcom/headlinesnow/android/data/preferences/ViewMode;ZZJLjava/lang/String;)V", "getAutoRefresh", "()Z", "getDefaultCategory", "()Ljava/lang/String;", "getDefaultView", "()Lcom/headlinesnow/android/data/preferences/ViewMode;", "getFontSize", "()Lcom/headlinesnow/android/data/preferences/FontSize;", "getRefreshInterval", "()J", "getShowImages", "getTheme", "()Lcom/headlinesnow/android/data/preferences/Theme;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class SettingsUiState {
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.Theme theme = null;
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.FontSize fontSize = null;
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.ViewMode defaultView = null;
    private final boolean showImages = false;
    private final boolean autoRefresh = false;
    private final long refreshInterval = 0L;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String defaultCategory = null;
    
    public SettingsUiState(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.Theme theme, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.FontSize fontSize, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.ViewMode defaultView, boolean showImages, boolean autoRefresh, long refreshInterval, @org.jetbrains.annotations.NotNull()
    java.lang.String defaultCategory) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.Theme getTheme() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.FontSize getFontSize() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.ViewMode getDefaultView() {
        return null;
    }
    
    public final boolean getShowImages() {
        return false;
    }
    
    public final boolean getAutoRefresh() {
        return false;
    }
    
    public final long getRefreshInterval() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDefaultCategory() {
        return null;
    }
    
    public SettingsUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.Theme component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.FontSize component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.ViewMode component3() {
        return null;
    }
    
    public final boolean component4() {
        return false;
    }
    
    public final boolean component5() {
        return false;
    }
    
    public final long component6() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.ui.viewmodel.SettingsUiState copy(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.Theme theme, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.FontSize fontSize, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.ViewMode defaultView, boolean showImages, boolean autoRefresh, long refreshInterval, @org.jetbrains.annotations.NotNull()
    java.lang.String defaultCategory) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}