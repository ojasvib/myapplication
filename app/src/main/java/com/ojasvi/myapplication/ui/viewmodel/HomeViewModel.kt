package com.ojasvi.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = true,
    val featuredMovie: Movie? = null,
    val topRowMovies: List<Movie> = emptyList(),
    val continueWatchingMovies: List<Movie> = emptyList(),
    val recommendedMovies: List<Movie> = emptyList(),
    val error: String? = null
)

class HomeViewModel(
    private val repository: MovieRepository = MovieRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)

            try {
                // Load all data concurrently
                launch {
                    repository.getFeaturedMovie().collect { movie ->
                        _uiState.value = _uiState.value.copy(featuredMovie = movie)
                    }
                }

                launch {
                    repository.getMovies().collect { movies ->
                        // Split movies into different sections
                        val topRow = movies.take(6)
                        val continueWatching = movies.drop(6).take(5)
                        val recommended = movies.drop(11)

                        _uiState.value = _uiState.value.copy(
                            topRowMovies = topRow,
                            continueWatchingMovies = continueWatching,
                            recommendedMovies = recommended,
                            isLoading = false
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "An error occurred"
                )
            }
        }
    }
}
