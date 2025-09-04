package com.headlinesnow.android.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
// Corrected: Added all necessary imports
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.headlinesnow.android.data.model.NewsArticle
import com.headlinesnow.android.ui.components.NewsItemCard
import com.headlinesnow.android.ui.viewmodel.HomeViewModel
import com.headlinesnow.android.ui.viewmodel.HomeUiState

@Composable
fun HomeScreen(
    navController: NavController,
    // hiltViewModel() is now correctly resolved with the new import.
    homeViewModel: HomeViewModel = hiltViewModel()
) {
    // collectAsStateWithLifecycle is now correctly resolved.
    val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()

    Box(modifier = Modifier.fillMaxSize()) {
        // The 'when' statement can now correctly resolve the sealed interface states.
        when (val state = uiState) {
            is HomeUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is HomeUiState.Success -> {
                NewsList(articles = state.articles, onArticleClick = {
                    // TODO: Handle article click, e.g., navigate to a detail screen
                })
            }
            is HomeUiState.Error -> {
                Text(
                    text = state.message,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun NewsList(
    articles: List<NewsArticle>,
    onArticleClick: (NewsArticle) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(articles) { article ->
            NewsItemCard(
                article = article,
                onArticleClick = onArticleClick
            )
        }
    }
}