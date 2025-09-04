package com.headlinesnow.android.data.repository

import com.headlinesnow.android.data.api.NewsApiService
import com.headlinesnow.android.data.model.NewsArticle
import com.headlinesnow.android.data.model.NewsCategory
import com.headlinesnow.android.data.model.WidgetNewsItem
import java.time.format.DateTimeFormatter
import javax.inject.Inject

class NewsRepository @Inject constructor(
    private val newsApiService: NewsApiService
) {

    suspend fun getTopHeadlines(
        category: NewsCategory
    ): Result<List<NewsArticle>> {
        return try {
            val response = newsApiService.getTopHeadlines(
                category = category.name.lowercase()
            )
            if (response.isSuccessful) {
                val articles = response.body()?.articles ?: emptyList()
                Result.success(articles)
            } else {
                Result.failure(Exception("Error fetching news: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getWidgetNews(): List<WidgetNewsItem> {
        return try {
            val response = newsApiService.getTopHeadlines(
                category = NewsCategory.GENERAL.name.lowercase()
            )
            if (response.isSuccessful) {
                response.body()?.articles?.map { article ->
                    WidgetNewsItem(
                        title = article.title,
                        source = article.source.name,
                        publishedAt = article.publishedAt.format(DateTimeFormatter.ISO_DATE_TIME),
                        url = article.url,
                        // Corrected: Changed 'urlToImage' to 'imageUrl' to match the NewsArticle data class.
                        imageUrl = article.imageUrl
                    )
                } ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
}
