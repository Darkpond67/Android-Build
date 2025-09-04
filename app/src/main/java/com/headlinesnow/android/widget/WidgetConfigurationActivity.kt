package com.headlinesnow.android.widget

import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class WidgetConfigurationActivity : ComponentActivity() {

    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appWidgetId = intent?.extras?.getInt(
            AppWidgetManager.EXTRA_APPWIDGET_ID,
            AppWidgetManager.INVALID_APPWIDGET_ID
        ) ?: AppWidgetManager.INVALID_APPWIDGET_ID

        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }

        setContent {
            ConfigurationScreen(onConfigurationComplete = {
                // Save settings and update widget
                scheduleWidgetUpdate()
                val resultValue = Intent().apply {
                    putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
                }
                setResult(RESULT_OK, resultValue)
                finish()
            })
        }
    }

    private fun scheduleWidgetUpdate() {
        // Placeholder for your widget scheduling logic (e.g., using WorkManager)
    }
}

@Composable
fun ConfigurationScreen(onConfigurationComplete: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Configure your widget")
        Spacer(modifier = Modifier.height(16.dp))
        CategorySelector(
            selectedCategory = "General",
            onCategorySelected = { /* Handle category selection */ }
        )
        Spacer(modifier = Modifier.height(8.dp))
        RefreshIntervalSelector(
            selectedInterval = 15L,
            onIntervalSelected = { /* Handle interval selection */ }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onConfigurationComplete) {
            Text("Save Configuration")
        }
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