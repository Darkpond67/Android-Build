package com.headlinesnow.android.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.headlinesnow.android.data.preferences.FontSize
import com.headlinesnow.android.data.preferences.Theme
import com.headlinesnow.android.data.preferences.UserPreferencesManager
import com.headlinesnow.android.data.preferences.ViewMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

// Corrected: A dedicated UI state data class is created to hold the settings.
// This makes the screen's logic cleaner and more predictable.
data class SettingsUiState(
    val theme: Theme = Theme.SYSTEM,
    val fontSize: FontSize = FontSize.MEDIUM,
    val defaultView: ViewMode = ViewMode.LIST,
    val showImages: Boolean = true,
    val autoRefresh: Boolean = true,
    val refreshInterval: Long = 15L, // Assuming interval is in minutes
    val defaultCategory: String = "General" // Added for consistency with screen
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: UserPreferencesManager
) : ViewModel() {

    // Corrected: The preferences flow is now mapped to the SettingsUiState class
    // and exposed via a public property named 'uiState', which the screen expects.
    val uiState: StateFlow<SettingsUiState> = preferencesManager.userPreferences
        .map { prefs ->
            SettingsUiState(
                theme = prefs.theme,
                fontSize = prefs.fontSize,
                defaultView = prefs.defaultView,
                showImages = prefs.showImages,
                autoRefresh = prefs.autoRefresh,
                // Corrected: Converted Int to Long to fix the type mismatch.
                refreshInterval = prefs.refreshInterval.toLong(),
                defaultCategory = prefs.defaultCategory
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = SettingsUiState()
        )

    fun setTheme(theme: Theme) {
        viewModelScope.launch {
            preferencesManager.updateTheme(theme)
        }
    }

    fun setFontSize(fontSize: FontSize) {
        viewModelScope.launch {
            preferencesManager.updateFontSize(fontSize)
        }
    }

    fun setDefaultView(viewMode: ViewMode) {
        viewModelScope.launch {
            preferencesManager.updateDefaultView(viewMode)
        }
    }

    fun setShowImages(showImages: Boolean) {
        viewModelScope.launch {
            preferencesManager.updateShowImages(showImages)
        }
    }

    fun setAutoRefresh(autoRefresh: Boolean) {
        viewModelScope.launch {
            preferencesManager.updateAutoRefresh(autoRefresh)
        }
    }

    fun setRefreshInterval(interval: Long) {
        viewModelScope.launch {
            // Corrected: Ensure the value passed to the manager is an Int.
            preferencesManager.updateRefreshInterval(interval.toInt())
        }
    }

    // Added for consistency with screen
    fun setDefaultCategory(category: String) {
        viewModelScope.launch {
            preferencesManager.updateDefaultCategory(category)
        }
    }
}
