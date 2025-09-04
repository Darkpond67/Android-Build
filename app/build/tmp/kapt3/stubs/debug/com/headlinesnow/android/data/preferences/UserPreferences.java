package com.headlinesnow.android.data.preferences;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.Flow;
import javax.inject.Inject;
import javax.inject.Singleton;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0005H\u00c6\u0003J\t\u0010#\u001a\u00020\u0007H\u00c6\u0003J\t\u0010$\u001a\u00020\tH\u00c6\u0003J\t\u0010%\u001a\u00020\tH\u00c6\u0003J\t\u0010&\u001a\u00020\fH\u00c6\u0003J\t\u0010\'\u001a\u00020\u000eH\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u000eH\u00c6\u0003Jc\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001J\t\u0010.\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\n\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0010\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001b\u00a8\u0006/"}, d2 = {"Lcom/headlinesnow/android/data/preferences/UserPreferences;", "", "refreshInterval", "", "fontSize", "Lcom/headlinesnow/android/data/preferences/FontSize;", "defaultView", "Lcom/headlinesnow/android/data/preferences/ViewMode;", "showImages", "", "autoRefresh", "theme", "Lcom/headlinesnow/android/data/preferences/Theme;", "selectedCategory", "", "widgetRefreshInterval", "defaultCategory", "(ILcom/headlinesnow/android/data/preferences/FontSize;Lcom/headlinesnow/android/data/preferences/ViewMode;ZZLcom/headlinesnow/android/data/preferences/Theme;Ljava/lang/String;ILjava/lang/String;)V", "getAutoRefresh", "()Z", "getDefaultCategory", "()Ljava/lang/String;", "getDefaultView", "()Lcom/headlinesnow/android/data/preferences/ViewMode;", "getFontSize", "()Lcom/headlinesnow/android/data/preferences/FontSize;", "getRefreshInterval", "()I", "getSelectedCategory", "getShowImages", "getTheme", "()Lcom/headlinesnow/android/data/preferences/Theme;", "getWidgetRefreshInterval", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class UserPreferences {
    private final int refreshInterval = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.FontSize fontSize = null;
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.ViewMode defaultView = null;
    private final boolean showImages = false;
    private final boolean autoRefresh = false;
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.preferences.Theme theme = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String selectedCategory = null;
    private final int widgetRefreshInterval = 0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String defaultCategory = null;
    
    public UserPreferences(int refreshInterval, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.FontSize fontSize, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.ViewMode defaultView, boolean showImages, boolean autoRefresh, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.Theme theme, @org.jetbrains.annotations.NotNull()
    java.lang.String selectedCategory, int widgetRefreshInterval, @org.jetbrains.annotations.NotNull()
    java.lang.String defaultCategory) {
        super();
    }
    
    public final int getRefreshInterval() {
        return 0;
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
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.Theme getTheme() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSelectedCategory() {
        return null;
    }
    
    public final int getWidgetRefreshInterval() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getDefaultCategory() {
        return null;
    }
    
    public UserPreferences() {
        super();
    }
    
    public final int component1() {
        return 0;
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
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.Theme component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component7() {
        return null;
    }
    
    public final int component8() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.preferences.UserPreferences copy(int refreshInterval, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.FontSize fontSize, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.ViewMode defaultView, boolean showImages, boolean autoRefresh, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.preferences.Theme theme, @org.jetbrains.annotations.NotNull()
    java.lang.String selectedCategory, int widgetRefreshInterval, @org.jetbrains.annotations.NotNull()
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