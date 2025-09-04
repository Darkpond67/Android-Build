package com.headlinesnow.android.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.state.PreferencesGlanceStateDefinition
import com.headlinesnow.android.data.model.WidgetNewsItem
import com.headlinesnow.android.data.repository.NewsRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent

class ListNewsWidgetProvider : GlanceAppWidget() {

    private lateinit var newsRepository: NewsRepository

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface ListNewsWidgetProviderEntryPoint {
        fun newsRepository(): NewsRepository
    }

    override val stateDefinition = PreferencesGlanceStateDefinition

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val entryPoint = EntryPointAccessors.fromApplication(
            context,
            ListNewsWidgetProviderEntryPoint::class.java
        )
        newsRepository = entryPoint.newsRepository()

        val articles: List<WidgetNewsItem> = newsRepository.getWidgetNews()

        provideContent {
            // Corrected: The missing 'context' parameter has been added back.
            ListNewsWidgetContent(articles = articles, context = context)
        }
    }
}

class ListNewsWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = ListNewsWidgetProvider()
}