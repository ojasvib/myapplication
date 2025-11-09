package com.ojasvi.myapplication.viewmodel

import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.model.TileStyle
import com.ojasvi.myapplication.data.repository.MovieRepository
import com.ojasvi.myapplication.ui.viewmodel.HomeViewModel
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private lateinit var viewModel: HomeViewModel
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
        tileStyle = TileStyle.FEATURED
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockRepository = mockk()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }

    @Test
    fun `loadData should update uiState with movies`() = runTest {
        // Given
        val moviesList = listOf(mockMovie)
        every { mockRepository.getFeaturedMovie() } returns flowOf(mockMovie)
        every { mockRepository.getContinueWatchingMovies() } returns flowOf(moviesList)
        every { mockRepository.getMovies() } returns flowOf(moviesList)

        // When
        viewModel = HomeViewModel(mockRepository)
        advanceUntilIdle()

        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNull(uiState.error)
        assertEquals(mockMovie, uiState.featuredMovie)
        assertEquals(moviesList, uiState.continueWatchingMovies)
        assertEquals(moviesList, uiState.allMovies)
    }

    @Test
    fun `loadData should handle errors`() = runTest {
        // Given
        every { mockRepository.getFeaturedMovie() } throws Exception("Test error")
        every { mockRepository.getContinueWatchingMovies() } returns flowOf(emptyList())
        every { mockRepository.getMovies() } returns flowOf(emptyList())

        // When
        viewModel = HomeViewModel(mockRepository)
        advanceUntilIdle()

        // Then
        val uiState = viewModel.uiState.value
        assertFalse(uiState.isLoading)
        assertNotNull(uiState.error)
    }

    @Test
    fun `initial state should be loading`() = runTest {
        // Given
        every { mockRepository.getFeaturedMovie() } returns flowOf(null)
        every { mockRepository.getContinueWatchingMovies() } returns flowOf(emptyList())
        every { mockRepository.getMovies() } returns flowOf(emptyList())

        // When
        viewModel = HomeViewModel(mockRepository)

        // Then
        val uiState = viewModel.uiState.value
        assertTrue(uiState.isLoading)
    }
}
