package com.headlinesnow.android.data.repository;

import com.headlinesnow.android.data.api.NewsApiService;
import com.headlinesnow.android.data.model.NewsArticle;
import com.headlinesnow.android.data.model.NewsCategory;
import com.headlinesnow.android.data.model.WidgetNewsItem;
import java.time.format.DateTimeFormatter;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007H\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0010"}, d2 = {"Lcom/headlinesnow/android/data/repository/NewsRepository;", "", "newsApiService", "Lcom/headlinesnow/android/data/api/NewsApiService;", "(Lcom/headlinesnow/android/data/api/NewsApiService;)V", "getTopHeadlines", "Lkotlin/Result;", "", "Lcom/headlinesnow/android/data/model/NewsArticle;", "category", "Lcom/headlinesnow/android/data/model/NewsCategory;", "getTopHeadlines-gIAlu-s", "(Lcom/headlinesnow/android/data/model/NewsCategory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWidgetNews", "Lcom/headlinesnow/android/data/model/WidgetNewsItem;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class NewsRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.headlinesnow.android.data.api.NewsApiService newsApiService = null;
    
    @javax.inject.Inject()
    public NewsRepository(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.api.NewsApiService newsApiService) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getWidgetNews(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.util.List<com.headlinesnow.android.data.model.WidgetNewsItem>> $completion) {
        return null;
    }
}