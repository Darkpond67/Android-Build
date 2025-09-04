package com.headlinesnow.android.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Corrected: Added all necessary imports
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.headlinesnow.android.ui.viewmodel.SettingsViewModel

@Composable
fun SettingsScreen(
    navController: NavController,
    // hiltViewModel() is now correctly resolved.
    settingsViewModel: SettingsViewModel = hiltViewModel()
) {
    // collectAsStateWithLifecycle is now resolved, allowing access to the uiState.
    val settingsState by settingsViewModel.uiState.collectAsStateWithLifecycle()

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Settings")
        Spacer(modifier = Modifier.height(16.dp))
        CategorySelector(
            selectedCategory = settingsState.defaultCategory,
            // ViewModel methods are now correctly resolved.
            onCategorySelected = { settingsViewModel.setDefaultCategory(it) }
        )
        Spacer(modifier = Modifier.height(16.dp))
        RefreshIntervalSelector(
            selectedInterval = settingsState.refreshInterval,
            onIntervalSelected = { settingsViewModel.setRefreshInterval(it) }
        )
    }
}

// Placeholder: Replace with your actual implementation
@Composable
fun CategorySelector(selectedCategory: String, onCategorySelected: (String) -> Unit) {
    Text(text = "Placeholder for Category Selector: $selectedCategory")
}

// Placeholder: Replace with your actual implementation
@Composable
fun RefreshIntervalSelector(selectedInterval: Long, onIntervalSelected: (Long) -> Unit) {
    Text(text = "Placeholder for Refresh Interval Selector: $selectedInterval")
}