# Android TV OTT Platform Demo App

A complete Android TV application demonstrating a modern OTT (Over-The-Top) streaming platform with
video playback, optimized for TV remote navigation.

##  Project Overview

This is a demo Android TV app built with **Kotlin**, **Jetpack Compose**, and **MVVM architecture**.
It showcases best practices for Android TV development including:

-  TV-optimized UI with DPAD navigation
-  Video playback using ExoPlayer (Media3)
-  Multi-style movie tiles (Standard, Wide, Featured)
-  MVVM architecture with ViewModels
-  Compose-based declarative UI
-  Mock API/Repository pattern
-  Unit tests for core features
-  Proper lifecycle handling

## 🛠️ Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose for TV
- **Architecture**: MVVM (Model-View-ViewModel)
- **Video Player**: ExoPlayer (Media3)
- **Navigation**: Jetpack Navigation Compose
- **Image Loading**: Coil
- **Async/Reactive**: Kotlin Coroutines & Flow
- **Testing**: JUnit, MockK, Coroutines Test

## 📱 Features

### Home Screen

- **Featured Content**: Large hero banner showcasing featured movie
- **Continue Watching**: Horizontal row of movies user was watching
- **Content Grid**: Multiple rows of content with different tile styles
- **Multi-style Tiles**:
    - Standard (200x280dp portrait tiles)
    - Wide (360x200dp landscape tiles)
    - Featured (large hero card)
- **TV Remote Navigation**: Fully focusable and navigable with DPAD
- **Loading & Error States**: Proper UI feedback

### Player Screen

- **ExoPlayer Integration**: Smooth video playback
- **Custom Controls**:
    - Play/Pause button
    - Seek forward/backward (10 seconds)
    - Progress bar with time display
    - Back navigation
- **Auto-hide Controls**: Controls disappear after 5 seconds of inactivity
- **TV Remote Optimized**: Large, easily focusable buttons
- **Lifecycle Management**: Proper player cleanup on screen exit

##  Architecture

```
app/
├── src/
│   ├── main/
│   │   ├── java/com/ojasvi/myapplication/
│   │   │   ├── data/
│   │   │   │   ├── model/
│   │   │   │   │   └── Movie.kt           # Data models
│   │   │   │   └── repository/
│   │   │   │       └── MovieRepository.kt  # Data source
│   │   │   ├── ui/
│   │   │   │   ├── components/
│   │   │   │   │   ├── MovieCards.kt      # Reusable UI components
│   │   │   │   │   └── PlayerControls.kt  # Video player controls
│   │   │   │   ├── screens/
│   │   │   │   │   ├── HomeScreen.kt      # Home screen composable
│   │   │   │   │   └── PlayerScreen.kt    # Player screen composable
│   │   │   │   ├── viewmodel/
│   │   │   │   │   ├── HomeViewModel.kt   # Home screen business logic
│   │   │   │   │   └── PlayerViewModel.kt # Player screen business logic
│   │   │   │   └── theme/
│   │   │   │       └── Theme.kt           # App theming
│   │   │   ├── navigation/
│   │   │   │   └── Navigation.kt          # Navigation graph
│   │   │   └── MainActivity.kt            # Entry point
│   │   ├── res/                            # Resources
│   │   └── AndroidManifest.xml
│   └── test/
│       └── java/com/ojasvi/myapplication/viewmodel/
│           ├── HomeViewModelTest.kt       # Home ViewModel tests
│           └── PlayerViewModelTest.kt     # Player ViewModel tests
```

### MVVM Pattern

- **Model**: Data classes (`Movie`) and repository (`MovieRepository`)
- **View**: Composable functions (`HomeScreen`, `PlayerScreen`)
- **ViewModel**: Business logic and state management (`HomeViewModel`, `PlayerViewModel`)

##  Setup Instructions

### Prerequisites

- **Android Studio**: Hedgehog (2023.1.1) or later
- **JDK**: 11 or later
- **Android SDK**: API 21+ (minimum), API 35 (target)
- **Android TV Emulator** or physical Android TV device

### Installation Steps

1. **Clone/Extract the Project**
   ```bash
   # If using git
   git clone <repository-url>
   cd MyApplication2
   ```

2. **Open in Android Studio**
    - Open Android Studio
    - Select "Open" and navigate to the project directory
    - Wait for Gradle sync to complete

3. **Sync Gradle Dependencies**
   ```bash
   ./gradlew clean build
   ```
   Or in Android Studio: File → Sync Project with Gradle Files

4. **Set Up Android TV Emulator**
    - Open AVD Manager (Tools → Device Manager)
    - Create new Virtual Device
    - Select "TV" category
    - Choose a TV device profile (e.g., "Android TV (1080p)")
    - Select system image (API 31+ recommended)
    - Click Finish

5. **Run the App**
    - Select the TV emulator from device dropdown
    - Click Run button (▶) or press Shift+F10
    - App will install and launch on the emulator

### Build Variants

```bash
# Debug build
./gradlew assembleDebug

# Release build
./gradlew assembleRelease

# Run tests
./gradlew test

# Run all checks
./gradlew check
```

##  Dependencies

### Core Dependencies

```kotlin
// Compose for TV
androidx.tv:tv-foundation:1.0.0-alpha12
androidx.tv:tv-material:1.0.1

// ExoPlayer (Media3)
androidx.media3:media3-exoplayer:1.4.1
androidx.media3:media3-ui:1.4.1

// Navigation
androidx.navigation:navigation-compose:2.8.4

// ViewModel
androidx.lifecycle:lifecycle-viewmodel-compose:2.9.4

// Image Loading
io.coil-kt:coil-compose:2.5.0
```

### Testing Dependencies

```kotlin
junit:junit:4.13.2
io.mockk:mockk:1.13.8
org.jetbrains.kotlinx:kotlinx-coroutines-test:1.8.0
```

##  Usage Guide

### Navigation

#### On Android TV Emulator:

- **DPAD**: Use arrow keys (←↑→↓)
- **Select/Enter**: Press Enter or DPAD Center
- **Back**: Press Backspace or Escape

#### On Physical TV Remote:

- **DPAD**: Directional pad
- **Select**: Center button/OK
- **Back**: Back button

### Home Screen Navigation

1. Launch app to see featured content at top
2. Use DPAD Down to navigate to "Continue watching" row
3. Use DPAD Left/Right to browse movies
4. Press Select/Enter on a movie to play

### Player Screen Controls

1. Video auto-plays on screen load
2. Press Select/Enter to show controls
3. Use DPAD to navigate between:
    - Back button (top-left)
    - Seek backward (-10s)
    - Play/Pause
    - Seek forward (+10s)
4. Controls auto-hide after 5 seconds
5. Press Back button to return to home

## 🎬 Mock Data

The app uses mock data from `MovieRepository.kt`:

- 12 sample movies
- Mix of genres (Drama, Action, Romance, Crime, etc.)
- Different tile styles for visual variety
- Sample video URLs from Google's test video repository

### Video Sources

Public domain sample videos from:

- Big Buck Bunny
- Elephants Dream
- Sintel
- Tears of Steel

##  Testing

### Unit Tests

Located in `app/src/test/java/com/ojasvi/myapplication/viewmodel/`

**HomeViewModelTest**:

- ✅ Data loading and UI state updates
- ✅ Error handling
- ✅ Loading states

**PlayerViewModelTest**:

- ✅ Movie loading
- ✅ Play/pause functionality
- ✅ Seek operations
- ✅ Control visibility
- ✅ Edge cases (seek limits)

### Run Tests

```bash
# Run all unit tests
./gradlew test

# Run with coverage
./gradlew testDebugUnitTest

# View test report
open app/build/reports/tests/testDebugUnitTest/index.html
```

##  Design Decisions

### Repository Pattern

- Abstracts data source
- Easy to swap mock data with real API
- Testable without network calls
- Single source of truth

##  Customization

### Custom Themes

Modify `ui/theme/Theme.kt`:

```kotlin
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFYourColor),
    secondary = Color(0xFFYourColor),
    // ...
)
```

## Troubleshooting

### Emulator Performance

- Enable hardware acceleration in AVD settings
- Allocate more RAM (2GB+ recommended)
- Use x86_64 system images for better performance


## References

- [Android TV Documentation](https://developer.android.com/training/tv)
- [Compose for TV](https://developer.android.com/training/tv/playback/compose)
- [ExoPlayer Guide](https://developer.android.com/guide/topics/media/exoplayer)
- [Jetpack Compose](https://developer.android.com/jetpack/compose)
- [MVVM Architecture](https://developer.android.com/topic/architecture)

