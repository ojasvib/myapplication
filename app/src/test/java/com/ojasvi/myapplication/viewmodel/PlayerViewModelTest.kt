package com.ojasvi.myapplication.viewmodel

import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.model.TileStyle
import com.ojasvi.myapplication.data.repository.MovieRepository
import com.ojasvi.myapplication.ui.viewmodel.PlayerViewModel
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class PlayerViewModelTest {

    private lateinit var viewModel: PlayerViewModel
    private lateinit var mockRepository: MovieRepository
    private val testDispatcher = StandardTestDispatcher()

    private val mockMovie = Movie(
        id = "1",
        title = "Test Movie",
        description = "Test Description",
        genre = "Test Genre",
        duration = "1h 30min",
        year = "2024",
        rating = "U/A",
        thumbnailUrl = "https://test.com/image.jpg",
        videoUrl = "https://test.com/video.mp4",
        tileStyle = TileStyle.STANDARD
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = mockk()
        viewModel = PlayerViewModel(mockRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }

    @Test
    fun `loadMovie should update uiState with movie`() = runTest {
        // Given
        every { mockRepository.getMovieById("1") } returns mockMovie

        // When
        viewModel.loadMovie("1")
        advanceUntilIdle()

        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertEquals(mockMovie, uiState.movie)
        assertNull(uiState.error)
    }

    @Test
    fun `loadMovie should handle movie not found`() = runTest {
        // Given
        every { mockRepository.getMovieById("999") } returns null

        // When
        viewModel.loadMovie("999")
        advanceUntilIdle()

        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNull(uiState.movie)
        assertEquals("Movie not found", uiState.error)
    }

    @Test
    fun `togglePlayPause should toggle isPlaying state`() = runTest {
        // Given
        val initialState = viewModel.uiState.value.isPlaying

        // When
        viewModel.togglePlayPause()
        advanceUntilIdle()

        // Then
        assertEquals(!initialState, viewModel.uiState.value.isPlaying)
    }

    @Test
    fun `showControls should set showControls to true`() = runTest {
        // When
        viewModel.showControls()
        advanceUntilIdle()

        // Then
        assertTrue(viewModel.uiState.value.showControls)
    }

    @Test
    fun `hideControls should set showControls to false`() = runTest {
        // When
        viewModel.hideControls()
        advanceUntilIdle()

        // Then
        assertFalse(viewModel.uiState.value.showControls)
    }

    @Test
    fun `seekForward should increase position by 10 seconds`() = runTest {
        // Given
        viewModel.updatePosition(5000)
        viewModel.updateDuration(100000)

        // When
        viewModel.seekForward()
        advanceUntilIdle()

        // Then
        assertEquals(15000, viewModel.uiState.value.currentPosition)
    }

    @Test
    fun `seekBackward should decrease position by 10 seconds`() = runTest {
        // Given
        viewModel.updatePosition(15000)
        viewModel.updateDuration(100000)

        // When
        viewModel.seekBackward()
        advanceUntilIdle()

        // Then
        assertEquals(5000, viewModel.uiState.value.currentPosition)
    }

    @Test
    fun `seekForward should not exceed duration`() = runTest {
        // Given
        viewModel.updatePosition(95000)
        viewModel.updateDuration(100000)

        // When
        viewModel.seekForward()
        advanceUntilIdle()

        // Then
        assertEquals(100000, viewModel.uiState.value.currentPosition)
    }

    @Test
    fun `seekBackward should not go below zero`() = runTest {
        // Given
        viewModel.updatePosition(5000)

        // When
        viewModel.seekBackward()
        advanceUntilIdle()

        // Then
        assertEquals(0, viewModel.uiState.value.currentPosition)
    }
}
