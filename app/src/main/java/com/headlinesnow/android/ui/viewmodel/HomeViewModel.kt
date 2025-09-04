package com.headlinesnow.android.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.headlinesnow.android.data.model.NewsArticle
import com.headlinesnow.android.data.model.NewsCategory
import com.headlinesnow.android.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val articles: List<NewsArticle>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val newsRepository: NewsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadNews()
    }

    fun refreshNews() {
        loadNews()
    }

    private fun loadNews() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading

            // Corrected: getTopHeadlines is a suspend function that returns a Result directly.
            // We no longer need to .collect() it as if it were a Flow.
            val result = newsRepository.getTopHeadlines(
                category = NewsCategory.GENERAL
            )

            result.fold(
                onSuccess = { articles ->
                    _uiState.value = HomeUiState.Success(articles)
                },
                onFailure = { exception ->
                    _uiState.value = HomeUiState.Error(exception.message ?: "An unknown error occurred")
                }
            )
        }
    }
}
