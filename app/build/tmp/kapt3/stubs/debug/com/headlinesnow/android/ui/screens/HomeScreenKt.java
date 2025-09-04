package com.headlinesnow.android.ui.screens;

import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.navigation.NavController;
import com.headlinesnow.android.data.model.NewsArticle;
import com.headlinesnow.android.ui.viewmodel.HomeViewModel;
import com.headlinesnow.android.ui.viewmodel.HomeUiState;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001a\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007\u001a4\u0010\u0006\u001a\u00020\u00012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007\u00a8\u0006\u000e"}, d2 = {"HomeScreen", "", "navController", "Landroidx/navigation/NavController;", "homeViewModel", "Lcom/headlinesnow/android/ui/viewmodel/HomeViewModel;", "NewsList", "articles", "", "Lcom/headlinesnow/android/data/model/NewsArticle;", "onArticleClick", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "app_debug"})
public final class HomeScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void HomeScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.headlinesnow.android.ui.viewmodel.HomeViewModel homeViewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NewsList(@org.jetbrains.annotations.NotNull()
    java.util.List<com.headlinesnow.android.data.model.NewsArticle> articles, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.headlinesnow.android.data.model.NewsArticle, kotlin.Unit> onArticleClick, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.Modifier modifier) {
    }
}