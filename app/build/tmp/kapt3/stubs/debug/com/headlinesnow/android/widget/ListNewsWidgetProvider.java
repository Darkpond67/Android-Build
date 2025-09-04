package com.headlinesnow.android.widget;

import android.content.Context;
import androidx.glance.GlanceId;
import androidx.glance.appwidget.GlanceAppWidget;
import androidx.glance.appwidget.GlanceAppWidgetReceiver;
import androidx.glance.state.PreferencesGlanceStateDefinition;
import com.headlinesnow.android.data.model.WidgetNewsItem;
import com.headlinesnow.android.data.repository.NewsRepository;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.components.SingletonComponent;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\u0005\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011"}, d2 = {"Lcom/headlinesnow/android/widget/ListNewsWidgetProvider;", "Landroidx/glance/appwidget/GlanceAppWidget;", "()V", "newsRepository", "Lcom/headlinesnow/android/data/repository/NewsRepository;", "stateDefinition", "Landroidx/glance/state/PreferencesGlanceStateDefinition;", "getStateDefinition", "()Landroidx/glance/state/PreferencesGlanceStateDefinition;", "provideGlance", "", "context", "Landroid/content/Context;", "id", "Landroidx/glance/GlanceId;", "(Landroid/content/Context;Landroidx/glance/GlanceId;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ListNewsWidgetProviderEntryPoint", "app_debug"})
public final class ListNewsWidgetProvider extends androidx.glance.appwidget.GlanceAppWidget {
    private com.headlinesnow.android.data.repository.NewsRepository newsRepository;
    @org.jetbrains.annotations.NotNull()
    private final androidx.glance.state.PreferencesGlanceStateDefinition stateDefinition = null;
    
    public ListNewsWidgetProvider() {
        super(0);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public androidx.glance.state.PreferencesGlanceStateDefinition getStateDefinition() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object provideGlance(@org.jetbrains.annotations.NotNull()
    android.content.Context context, @org.jetbrains.annotations.NotNull()
    androidx.glance.GlanceId id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004"}, d2 = {"Lcom/headlinesnow/android/widget/ListNewsWidgetProvider$ListNewsWidgetProviderEntryPoint;", "", "newsRepository", "Lcom/headlinesnow/android/data/repository/NewsRepository;", "app_debug"})
    @dagger.hilt.EntryPoint()
    @dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
    public static abstract interface ListNewsWidgetProviderEntryPoint {
        
        @org.jetbrains.annotations.NotNull()
        public abstract com.headlinesnow.android.data.repository.NewsRepository newsRepository();
    }
}