package com.headlinesnow.android.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.action.ActionParameters
import androidx.glance.appwidget.action.ActionCallback
import androidx.glance.appwidget.state.updateAppWidgetState
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.headlinesnow.android.data.repository.NewsRepository
import com.headlinesnow.android.worker.WidgetUpdateWorker
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class RefreshWidgetAction @Inject constructor(
    @ApplicationContext private val context: Context,
    private val newsRepository: NewsRepository
) : ActionCallback {
    
    override suspend fun onAction(
        context: Context,
        glanceId: GlanceId,
        parameters: ActionParameters
    ) {
        // Trigger immediate widget update
        updateAppWidgetState(context, glanceId) { 
            // Update loading state if needed
        }
        
        // Schedule background update
        val workRequest = OneTimeWorkRequestBuilder<WidgetUpdateWorker>()
            .build()
        
        WorkManager.getInstance(context).enqueue(workRequest)
    }
}