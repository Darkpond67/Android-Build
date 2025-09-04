package com.headlinesnow.android.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

@Singleton
class UserPreferencesManager @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        val REFRESH_INTERVAL = intPreferencesKey("refresh_interval")
        val FONT_SIZE = stringPreferencesKey("font_size")
        val DEFAULT_VIEW = stringPreferencesKey("default_view")
        val SHOW_IMAGES = booleanPreferencesKey("show_images")
        val AUTO_REFRESH = booleanPreferencesKey("auto_refresh")
        val THEME = stringPreferencesKey("theme")
        val SELECTED_CATEGORY = stringPreferencesKey("selected_category")
        val WIDGET_REFRESH_INTERVAL = intPreferencesKey("widget_refresh_interval")
        // Corrected: Added the missing key for the default category.
        val DEFAULT_CATEGORY = stringPreferencesKey("default_category")
    }

    val userPreferences: Flow<UserPreferences> = context.dataStore.data.map { preferences ->
        UserPreferences(
            refreshInterval = preferences[REFRESH_INTERVAL] ?: 30,
            fontSize = FontSize.valueOf(preferences[FONT_SIZE] ?: "MEDIUM"),
            defaultView = ViewMode.valueOf(preferences[DEFAULT_VIEW] ?: "GRID"),
            showImages = preferences[SHOW_IMAGES] ?: true,
            autoRefresh = preferences[AUTO_REFRESH] ?: true,
            theme = Theme.valueOf(preferences[THEME] ?: "LIGHT"),
            selectedCategory = preferences[SELECTED_CATEGORY] ?: "general",
            widgetRefreshInterval = preferences[WIDGET_REFRESH_INTERVAL] ?: 15,
            // Corrected: Read the default category from preferences.
            defaultCategory = preferences[DEFAULT_CATEGORY] ?: "General"
        )
    }

    suspend fun updateRefreshInterval(interval: Int) {
        context.dataStore.edit { preferences ->
            preferences[REFRESH_INTERVAL] = interval
        }
    }

    suspend fun updateFontSize(fontSize: FontSize) {
        context.dataStore.edit { preferences ->
            preferences[FONT_SIZE] = fontSize.name
        }
    }

    suspend fun updateDefaultView(viewMode: ViewMode) {
        context.dataStore.edit { preferences ->
            preferences[DEFAULT_VIEW] = viewMode.name
        }
    }

    suspend fun updateShowImages(showImages: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[SHOW_IMAGES] = showImages
        }
    }

    suspend fun updateAutoRefresh(autoRefresh: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[AUTO_REFRESH] = autoRefresh
        }
    }

    suspend fun updateTheme(theme: Theme) {
        context.dataStore.edit { preferences ->
            preferences[THEME] = theme.name
        }
    }

    suspend fun updateSelectedCategory(category: String) {
        context.dataStore.edit { preferences ->
            preferences[SELECTED_CATEGORY] = category
        }
    }

    suspend fun updateWidgetRefreshInterval(interval: Int) {
        context.dataStore.edit { preferences ->
            preferences[WIDGET_REFRESH_INTERVAL] = interval
        }
    }

    // Corrected: Added the missing function to update the default category.
    suspend fun updateDefaultCategory(category: String) {
        context.dataStore.edit { preferences ->
            preferences[DEFAULT_CATEGORY] = category
        }
    }
}

data class UserPreferences(
    val refreshInterval: Int = 30,
    val fontSize: FontSize = FontSize.MEDIUM,
    val defaultView: ViewMode = ViewMode.GRID,
    val showImages: Boolean = true,
    val autoRefresh: Boolean = true,
    val theme: Theme = Theme.LIGHT,
    val selectedCategory: String = "general",
    val widgetRefreshInterval: Int = 15,
    // Corrected: Added the missing property to the data class.
    val defaultCategory: String = "General"
)

enum class FontSize { SMALL, MEDIUM, LARGE }
enum class ViewMode { GRID, LIST, COMPACT }
enum class Theme { LIGHT, DARK, SYSTEM }
