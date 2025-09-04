package com.headlinesnow.android.widget;

import android.content.Context;
import androidx.glance.GlanceId;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetReceiver;
import com.headlinesnow.android.data.repository.NewsRepository;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;

@dagger.hilt.android.AndroidEntryPoint()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/headlinesnow/android/widget/CompactNewsWidgetReceiver;", "Landroidx/glance/appwidget/GlanceAppWidgetReceiver;", "()V", "glanceAppWidget", "Landroidx/glance/appwidget/GlanceAppWidget;", "getGlanceAppWidget", "()Landroidx/glance/appwidget/GlanceAppWidget;", "newsRepository", "Lcom/headlinesnow/android/data/repository/NewsRepository;", "getNewsRepository", "()Lcom/headlinesnow/android/data/repository/NewsRepository;", "setNewsRepository", "(Lcom/headlinesnow/android/data/repository/NewsRepository;)V", "app_debug"})
public final class CompactNewsWidgetReceiver extends androidx.glance.appwidget.GlanceAppWidgetReceiver {
    @javax.inject.Inject()
    public com.headlinesnow.android.data.repository.NewsRepository newsRepository;
    @org.jetbrains.annotations.NotNull()
    private final androidx.glance.appwidget.GlanceAppWidget glanceAppWidget = null;
    
    public CompactNewsWidgetReceiver() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.headlinesnow.android.data.repository.NewsRepository getNewsRepository() {
        return null;
    }
    
    public final void setNewsRepository(@org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.data.repository.NewsRepository p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public androidx.glance.appwidget.GlanceAppWidget getGlanceAppWidget() {
        return null;
    }
}