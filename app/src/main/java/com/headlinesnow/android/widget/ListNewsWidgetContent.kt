package com.headlinesnow.android.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.layout.Column
import androidx.glance.layout.padding
import androidx.glance.text.Text
import com.headlinesnow.android.data.model.WidgetNewsItem

@Composable
fun ListNewsWidgetContent(articles: List<WidgetNewsItem>?, context: Context) {
    Column {
        // Use a 'for' loop instead of 'forEach' to stay in the composable context
        if (articles != null) {
            for (article in articles) {
                ListItem(title = article.title ?: "No title")
            }
        }
    }
}

// Placeholder: Replace with your actual Glance composable for a list item
@Composable
fun ListItem(title: String) {
    Text(text = title, modifier = GlanceModifier.padding(8.dp))
}