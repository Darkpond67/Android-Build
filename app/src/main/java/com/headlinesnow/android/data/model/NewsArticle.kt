package com.headlinesnow.android.data.model

import com.google.gson.annotations.SerializedName
import java.time.LocalDateTime // <-- Step 1: Add this import

data class NewsArticle(
    val title: String,
    val description: String?,
    val url: String,
    @SerializedName("urlToImage")
    val imageUrl: String?,
    val publishedAt: LocalDateTime, // <-- Step 2: Change the type
    val source: NewsSource,
    val content: String?

)

data class NewsSource(
    val id: String?,
    val name: String
)

data class NewsResponse(
    val status: String,
    val totalResults: Int,
    val articles: List<NewsArticle>,
    val code: String? = null,
    val message: String? = null
)

data class WidgetNewsItem(
    val title: String,
    val source: String,
    val url: String,
    val imageUrl: String?,
    val publishedAt: String,
    val category: String = "general"
)

enum class NewsCategory(val value: String, val displayName: String) {
    GENERAL("general", "General"),
    BUSINESS("business", "Business"),
    ENTERTAINMENT("entertainment", "Entertainment"),
    HEALTH("health", "Health"),
    SCIENCE("science", "Science"),
    SPORTS("sports", "Sports"),
    TECHNOLOGY("technology", "Technology")
}