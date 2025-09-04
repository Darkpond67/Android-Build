package com.headlinesnow.android.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.headlinesnow.android.data.repository.NewsRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

// Corrected class name and implementation
class NewsWidgetProvider : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        // Content is provided by the worker
    }
}

@AndroidEntryPoint
class NewsWidgetReceiver : GlanceAppWidgetReceiver() {
    @Inject
    lateinit var newsRepository: NewsRepository
    override val glanceAppWidget: GlanceAppWidget = NewsWidgetProvider()
}