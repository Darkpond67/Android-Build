package com.headlinesnow.android.widget

import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.layout.Column
import androidx.glance.layout.padding
import androidx.glance.text.Text
import com.headlinesnow.android.data.model.NewsArticle
import java.time.LocalDateTime
import java.time.ZoneOffset
import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlinx.datetime.toKotlinInstant

@Composable
fun CompactNewsWidgetContent(articles: List<NewsArticle>) {
    Column(modifier = GlanceModifier.padding(8.dp)) {
        articles.take(4).forEach { article ->
            Text(
                text = article.title ?: "No Title",
                modifier = GlanceModifier.padding(bottom = 4.dp)
            )
            val timeAgo = formatTimeAgo(article.publishedAt)
            Text(text = "Published: $timeAgo")
        }
    }
}

/**
 * Helper function to format a date object into a relative time string (e.g., "5m ago").
 * This function now correctly handles a LocalDateTime object.
 */
fun formatTimeAgo(dateTime: LocalDateTime?): String {
    if (dateTime == null) return "Just now"

    return try {
        // Get the current time as a kotlinx.datetime.Instant
        val now: Instant = Clock.System.now()

        // Convert the java.time.LocalDateTime to a kotlinx.datetime.Instant, assuming UTC
        val articleInstant: Instant = dateTime.toInstant(ZoneOffset.UTC).toKotlinInstant()

        // Calculate the duration between now and the article's publication time.
        val duration = now - articleInstant

        // Format the duration into a readable string.
        when {
            duration.inWholeMinutes < 1 -> "Just now"
            duration.inWholeMinutes < 60 -> "${duration.inWholeMinutes}m ago"
            duration.inWholeHours < 24 -> "${duration.inWholeHours}h ago"
            else -> "${duration.inWholeDays}d ago"
        }
    } catch (e: Exception) {
        // If parsing fails, return a fallback string.
        "Recently"
    }
}
