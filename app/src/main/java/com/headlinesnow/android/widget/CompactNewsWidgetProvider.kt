package com.headlinesnow.android.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import com.headlinesnow.android.data.repository.NewsRepository
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

// This class is now correct
class CompactNewsWidgetProvider : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        // Content is provided by the worker
    }
}

@AndroidEntryPoint
class CompactNewsWidgetReceiver : GlanceAppWidgetReceiver() {
    @Inject
    lateinit var newsRepository: NewsRepository
    override val glanceAppWidget: GlanceAppWidget = CompactNewsWidgetProvider()
}