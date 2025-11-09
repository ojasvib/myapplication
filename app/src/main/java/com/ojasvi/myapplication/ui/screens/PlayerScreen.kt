package com.ojasvi.myapplication.ui.screens

import android.view.KeyEvent
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.tv.material3.Button
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.ojasvi.myapplication.ui.components.PlayerControlsOverlay
import com.ojasvi.myapplication.ui.viewmodel.PlayerViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun PlayerScreen(
    movieId: String,
    onBack: () -> Unit,
    viewModel: PlayerViewModel = viewModel()
) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    var exoPlayer by remember { mutableStateOf<ExoPlayer?>(null) }
    var showControls by remember { mutableStateOf(false) }
    var showSkipTrailer by remember { mutableStateOf(true) }
    var hasShownControlsOnce by remember { mutableStateOf(false) }
    val skipTrailerFocusRequester = remember { FocusRequester() }

    // Initialize player
    DisposableEffect(movieId) {
        viewModel.loadMovie(movieId)

        val player = ExoPlayer.Builder(context).build()
        exoPlayer = player

        // Add listener for playback state
        player.addListener(object : Player.Listener {
            override fun onIsPlayingChanged(isPlaying: Boolean) {
                viewModel.setIsPlaying(isPlaying)
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                if (playbackState == Player.STATE_READY) {
                    viewModel.updateDuration(player.duration)
                }
            }
        })

        onDispose {
            player.release()
        }
    }

    // Load video when movie is available
    LaunchedEffect(uiState.movie) {
        uiState.movie?.let { movie ->
            exoPlayer?.let { player ->
                val mediaItem = MediaItem.fromUri(movie.videoUrl)
                player.setMediaItem(mediaItem)
                player.prepare()
                player.playWhenReady = true
            }
        }
    }

    // Update position periodically and check if skip trailer should be hidden
    LaunchedEffect(exoPlayer, uiState.isPlaying) {
        while (exoPlayer != null) {
            val currentPos = exoPlayer?.currentPosition ?: 0L
            viewModel.updatePosition(currentPos)

            // Hide skip trailer after 5 seconds
            if (currentPos > 5000) {
                showSkipTrailer = false
            }

            delay(100)
        }
    }

    // Auto-hide controls after 5 seconds when playing (only if controls have been shown once)
    LaunchedEffect(showControls, uiState.isPlaying, hasShownControlsOnce) {
        if (showControls && uiState.isPlaying && hasShownControlsOnce) {
            delay(5000)
            showControls = false
        }
    }

    // Focus skip trailer button initially
    LaunchedEffect(showSkipTrailer) {
        if (showSkipTrailer) {
            delay(500) // Small delay to ensure UI is ready
            skipTrailerFocusRequester.requestFocus()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .onKeyEvent { keyEvent ->
                // Show controls on any key press
                if (keyEvent.nativeKeyEvent.action == KeyEvent.ACTION_DOWN) {
                    when (keyEvent.nativeKeyEvent.keyCode) {
                        KeyEvent.KEYCODE_DPAD_UP,
                        KeyEvent.KEYCODE_DPAD_DOWN,
                        KeyEvent.KEYCODE_DPAD_LEFT,
                        KeyEvent.KEYCODE_DPAD_RIGHT -> {
                            // Show controls on navigation keys
                            if (!showControls && !showSkipTrailer) {
                                showControls = true
                                hasShownControlsOnce = true
                                true // Consume the event to show controls
                            } else {
                                false // Let the event propagate for navigation
                            }
                        }

                        KeyEvent.KEYCODE_DPAD_CENTER,
                        KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
                        KeyEvent.KEYCODE_MEDIA_PLAY,
                        KeyEvent.KEYCODE_MEDIA_PAUSE -> {
                            if (!showControls && !showSkipTrailer) {
                                // Toggle play/pause AND show controls
                                exoPlayer?.let { player ->
                                    if (player.isPlaying) {
                                        player.pause()
                                    } else {
                                        player.play()
                                    }
                                }
                                showControls = true
                                hasShownControlsOnce = true
                                true
                            } else if (showSkipTrailer) {
                                // Skip trailer is focused, let it handle the event
                                false
                            } else {
                                // Controls are showing, navigation will be handled by controls
                                false
                            }
                        }

                        KeyEvent.KEYCODE_BACK -> {
                            onBack()
                            true
                        }

                        else -> false
                    }
                } else {
                    false
                }
            }
            .focusable()
    ) {
        when {
            uiState.isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Loading...",
                        color = Color.White,
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }

            uiState.error != null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = uiState.error ?: "Unknown error",
                            color = Color.White,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = onBack) {
                            Text("Go Back")
                        }
                    }
                }
            }

            uiState.movie != null && exoPlayer != null -> {
                // Video Player
                AndroidView(
                    factory = { context ->
                        PlayerView(context).apply {
                            player = exoPlayer
                            useController = false // We'll use custom controls
                            layoutParams = FrameLayout.LayoutParams(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.MATCH_PARENT
                            )
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                )

                // Skip Trailer Button (centered vertically on right side, visible for first 5 seconds)
                if (showSkipTrailer && uiState.currentPosition < 5000) {
                    Button(
                        onClick = {
                            exoPlayer?.seekTo(10000) // Skip to 10 seconds
                            viewModel.seekTo(10000)
                            showSkipTrailer = false
                        },
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 32.dp)
                            .focusRequester(skipTrailerFocusRequester)
                    ) {
                        Text(
                            text = "Skip Trailer",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                // Custom Controls Overlay (only when showControls is true)
                if (showControls) {
                    PlayerControlsOverlay(
                        movie = uiState.movie!!,
                        isPlaying = uiState.isPlaying,
                        currentPosition = uiState.currentPosition,
                        duration = uiState.duration,
                        onPlayPause = {
                            exoPlayer?.let { player ->
                                if (player.isPlaying) {
                                    player.pause()
                                } else {
                                    player.play()
                                }
                            }
                            // Don't call togglePlayPause - the listener will update the state via setIsPlaying
                        },
                        onSeekForward = {
                            val newPosition = (uiState.currentPosition + 10000)
                                .coerceAtMost(uiState.duration)
                            exoPlayer?.seekTo(newPosition)
                            viewModel.seekTo(newPosition)
                        },
                        onSeekBackward = {
                            val newPosition = (uiState.currentPosition - 10000)
                                .coerceAtLeast(0)
                            exoPlayer?.seekTo(newPosition)
                            viewModel.seekTo(newPosition)
                        },
                        onSeekTo = { position ->
                            exoPlayer?.seekTo(position)
                            viewModel.seekTo(position)
                        },
                        onBack = onBack
                    )
                }
            }
        }
    }
}
