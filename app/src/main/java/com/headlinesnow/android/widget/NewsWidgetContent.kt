// Replace entire file
package com.headlinesnow.android.widget

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.glance.GlanceModifier
import androidx.glance.action.clickable
import androidx.glance.appwidget.action.actionStartActivity
import androidx.glance.layout.*
import androidx.glance.text.Text
import com.headlinesnow.android.MainActivity
import com.headlinesnow.android.data.model.NewsArticle

@Composable
fun NewsWidgetContent(articles: List<NewsArticle>?, context: Context) {
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .padding(8.dp)
            .clickable(actionStartActivity(Intent(context, MainActivity::class.java)))
    ) {
        if (!articles.isNullOrEmpty()) {
            articles.take(3).forEach { article ->
                Column(modifier = GlanceModifier.fillMaxWidth().padding(bottom = 8.dp)
                    .clickable(actionStartActivity(Intent(Intent.ACTION_VIEW, Uri.parse(article.url))))
                ) {
                    Text(article.title, maxLines = 2)
                }
            }
        } else {
            Box(modifier = GlanceModifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No articles available.")
            }
        }
    }
}