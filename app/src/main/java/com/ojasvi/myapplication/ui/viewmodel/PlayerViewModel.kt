package com.ojasvi.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PlayerUiState(
    val movie: Movie? = null,
    val isLoading: Boolean = true,
    val isPlaying: Boolean = false,
    val showControls: Boolean = true,
    val currentPosition: Long = 0L,
    val duration: Long = 0L,
    val error: String? = null
)

class PlayerViewModel(
    private val repository: MovieRepository = MovieRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(PlayerUiState())
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    fun loadMovie(movieId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)

            try {
                val movie = repository.getMovieById(movieId)
                _uiState.value = _uiState.value.copy(
                    movie = movie,
                    isLoading = false,
                    error = if (movie == null) "Movie not found" else null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load movie"
                )
            }
        }
    }

    fun setIsPlaying(isPlaying: Boolean) {
        _uiState.value = _uiState.value.copy(isPlaying = isPlaying)
    }

    fun togglePlayPause() {
        _uiState.value = _uiState.value.copy(isPlaying = !_uiState.value.isPlaying)
    }

    fun showControls() {
        _uiState.value = _uiState.value.copy(showControls = true)
    }

    fun hideControls() {
        _uiState.value = _uiState.value.copy(showControls = false)
    }

    fun updatePosition(position: Long) {
        _uiState.value = _uiState.value.copy(currentPosition = position)
    }

    fun updateDuration(duration: Long) {
        _uiState.value = _uiState.value.copy(duration = duration)
    }

    fun seekTo(position: Long) {
        _uiState.value = _uiState.value.copy(currentPosition = position)
    }

    fun seekForward() {
        val newPosition =
            (_uiState.value.currentPosition + 10000).coerceAtMost(_uiState.value.duration)
        seekTo(newPosition)
    }

    fun seekBackward() {
        val newPosition = (_uiState.value.currentPosition - 10000).coerceAtLeast(0)
        seekTo(newPosition)
    }
}
