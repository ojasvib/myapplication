package com.ojasvi.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.tv.material3.*
import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.model.TileStyle
import com.ojasvi.myapplication.ui.components.*
import com.ojasvi.myapplication.ui.viewmodel.HomeViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun HomeScreen(
    onMovieClick: (String) -> Unit,
    viewModel: HomeViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedMovie by remember { mutableStateOf<Movie?>(null) }
    val firstTileFocusRequester = remember { FocusRequester() }

    // Request focus on first tile after UI is ready
    LaunchedEffect(uiState.topRowMovies) {
        if (uiState.topRowMovies.isNotEmpty()) {
            delay(300) // Small delay to ensure LazyRow is laid out
            firstTileFocusRequester.requestFocus()
        }
    }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // Left Sidebar Navigation
        SidebarNavigation(
            modifier = Modifier
                .width(80.dp)
                .fillMaxHeight()
        )

        // Main Content Area - no extra padding
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {
            when {
                uiState.isLoading -> {
                    LoadingIndicator()
                }

                uiState.error != null -> {
                    ErrorMessage(
                        message = uiState.error ?: "Unknown error",
                        onRetry = { viewModel.loadData() }
                    )
                }

                else -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 48.dp)
                    ) {
                        // Featured content at top - NON-FOCUSABLE
                        val displayMovie = selectedMovie ?: uiState.featuredMovie
                        displayMovie?.let { movie ->
                            NonFocusableFeaturedBanner(movie = movie)
                            Spacer(modifier = Modifier.height(16.dp))
                        }

                        // Top row - NO TITLE, portrait tiles - UPDATES BANNER
                        if (uiState.topRowMovies.isNotEmpty()) {
                            LazyRow(
                                contentPadding = PaddingValues(horizontal = 12.dp),
                                horizontalArrangement = Arrangement.spacedBy(20.dp)
                            ) {
                                items(uiState.topRowMovies.size) { index ->
                                    val movie = uiState.topRowMovies[index]
                                    FocusableStandardMovieTile(
                                        movie = movie,
                                        onClick = { onMovieClick(movie.id) },
                                        onFocusChanged = { isFocused ->
                                            if (isFocused) {
                                                selectedMovie = movie
                                            }
                                        },
                                        modifier = if (index == 0) {
                                            Modifier.focusRequester(firstTileFocusRequester)
                                        } else {
                                            Modifier
                                        }
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(32.dp))
                        }

                        // Continue watching section - WITH TITLE, landscape tiles
                        if (uiState.continueWatchingMovies.isNotEmpty()) {
                            MovieSectionWithLandscapeTiles(
                                title = "Continue watching",
                                movies = uiState.continueWatchingMovies,
                                onMovieClick = onMovieClick
                            )
                            Spacer(modifier = Modifier.height(32.dp))
                        }

                        // Recommended section - WITH TITLE, portrait tiles
                        if (uiState.recommendedMovies.isNotEmpty()) {
                            MovieSection(
                                title = "Recommended for you",
                                movies = uiState.recommendedMovies,
                                onMovieClick = onMovieClick
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun SidebarNavigation(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.Black)
            .fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top spacer - flexible
        Spacer(modifier = Modifier.weight(0.15f))

        // Icons in middle section with 28dp spacing
        Column(
            modifier = Modifier.weight(0.7f),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(28.dp, Alignment.CenterVertically)
        ) {
            // Search Icon
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = "Search",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )

            // Home Icon - HIGHLIGHTED (filled icon, no circle bg)
            Icon(
                imageVector = Icons.Filled.Home,
                contentDescription = "Home",
                tint = Color.White,
                modifier = Modifier.size(28.dp)
            )

            // Menu Icon
            Icon(
                imageVector = Icons.Outlined.Menu,
                contentDescription = "Menu",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )

            // Video Icon
            Icon(
                imageVector = Icons.Filled.PlayArrow,
                contentDescription = "Videos",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )

            // Favorites Icon
            Icon(
                imageVector = Icons.Outlined.Favorite,
                contentDescription = "Favorites",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )

            // Settings Icon
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = "Settings",
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(28.dp)
            )
        }

        // Bottom spacer - flexible
        Spacer(modifier = Modifier.weight(0.15f))
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MovieSection(
    title: String,
    movies: List<Movie>,
    onMovieClick: (String) -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(movies) { movie ->
                when (movie.tileStyle) {
                    TileStyle.FEATURED -> FeaturedMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )

                    TileStyle.WIDE -> WideMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )

                    TileStyle.STANDARD -> StandardMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MovieSectionWithLandscapeTiles(
    title: String,
    movies: List<Movie>,
    onMovieClick: (String) -> Unit
) {
    Column {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = Color.White,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(movies) { movie ->
                when (movie.tileStyle) {
                    TileStyle.FEATURED -> WideMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )

                    TileStyle.WIDE -> WideMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )

                    TileStyle.STANDARD -> WideMovieTile(
                        movie = movie,
                        onClick = { onMovieClick(movie.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Loading...",
            color = Color.White,
            style = androidx.tv.material3.MaterialTheme.typography.headlineMedium
        )
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun ErrorMessage(
    message: String,
    onRetry: () -> Unit
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = message,
                style = androidx.tv.material3.MaterialTheme.typography.bodyLarge,
                color = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            androidx.tv.material3.Button(onClick = onRetry) {
                Text("Retry")
            }
        }
    }
}
