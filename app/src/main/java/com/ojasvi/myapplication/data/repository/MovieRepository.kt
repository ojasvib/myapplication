package com.ojasvi.myapplication.data.repository

import com.ojasvi.myapplication.data.model.Movie
import com.ojasvi.myapplication.data.model.TileStyle
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class MovieRepository {

    fun getMovies(): Flow<List<Movie>> = flow {
        // Simulate network delay
        delay(500)
        emit(mockMovies)
    }

    fun getFeaturedMovie(): Flow<Movie?> = flow {
        delay(300)
        emit(mockMovies.firstOrNull { it.tileStyle == TileStyle.FEATURED })
    }

    fun getContinueWatchingMovies(): Flow<List<Movie>> = flow {
        delay(300)
        emit(mockMovies.take(6))
    }

    fun getMovieById(id: String): Movie? {
        return mockMovies.find { it.id == id }
    }

    companion object {
        private val mockMovies = listOf(
            Movie(
                id = "1",
                title = "Bajri Mafia",
                description = "Saal 2017 Mai Bajri ke khanan pai rok laga di gayi. Par fr apradh aur beimaani na saare record tod diye....",
                genre = "Film • Crime • Drama",
                duration = "1h 20min",
                year = "2024",
                rating = "U/A 16+",
                thumbnailUrl = "https://images.unsplash.com/photo-1536440136628-849c177e76a1",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4",
                tileStyle = TileStyle.FEATURED
            ),
            Movie(
                id = "2",
                title = "Crime Thriller",
                description = "A gripping crime thriller that keeps you on the edge of your seat.",
                genre = "Crime • Thriller • Drama",
                duration = "2h 15min",
                year = "2024",
                rating = "U/A 18+",
                thumbnailUrl = "https://images.unsplash.com/photo-1485846234645-a62644f84728",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "3",
                title = "Fresh Panchayet",
                description = "Episode 2 Live - A hilarious comedy series from rural India.",
                genre = "Comedy • Drama • Web Series",
                duration = "45min",
                year = "2024",
                rating = "U/A 13+",
                thumbnailUrl = "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "4",
                title = "DAAM",
                description = "A powerful drama about love, betrayal, and revenge in modern India.",
                genre = "Drama • Romance • Thriller",
                duration = "2h 30min",
                year = "2024",
                rating = "U/A 16+",
                thumbnailUrl = "https://images.unsplash.com/photo-1478720568477-152d9b164e26",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "5",
                title = "Prem Kahani",
                description = "A romantic tale of two hearts that find love against all odds.",
                genre = "Romance • Drama • Musical",
                duration = "2h 10min",
                year = "2024",
                rating = "U",
                thumbnailUrl = "https://images.unsplash.com/photo-1514306191717-452ec28c7814",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerFun.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "6",
                title = "Shiva Ke Ram Bhoomi",
                description = "An epic tale of faith, devotion, and the triumph of good over evil.",
                genre = "Film • Action • Family Drama",
                duration = "2h 45min",
                year = "2024",
                rating = "U/A 13+",
                thumbnailUrl = "https://images.unsplash.com/photo-1518676590629-3dcbd9c5a5c9",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerJoyrides.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "7",
                title = "12 Saal Ke Bacche Ki 50 Saal Ki Bahu",
                description = "A unique story that challenges societal norms and expectations.",
                genre = "Drama • Family • Social",
                duration = "1h 55min",
                year = "2024",
                rating = "U/A 13+",
                thumbnailUrl = "https://images.unsplash.com/photo-1440404653325-ab127d49abc1",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4",
                tileStyle = TileStyle.WIDE
            ),
            Movie(
                id = "8",
                title = "Bad Boys Diwali",
                description = "Action-packed entertainment this festive season with the bad boys.",
                genre = "Action • Comedy • Thriller",
                duration = "2h 20min",
                year = "2024",
                rating = "U/A 16+",
                thumbnailUrl = "https://images.unsplash.com/photo-1594908900066-3f47337549d8",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4",
                tileStyle = TileStyle.WIDE
            ),
            Movie(
                id = "9",
                title = "Badalwali",
                description = "A mystical journey through clouds and dreams in rural India.",
                genre = "Drama • Fantasy • Romance",
                duration = "2h 5min",
                year = "2024",
                rating = "U",
                thumbnailUrl = "https://images.unsplash.com/photo-1598899134739-24c46f58b8c0",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/SubaruOutbackOnStreetAndDirt.mp4",
                tileStyle = TileStyle.WIDE
            ),
            Movie(
                id = "10",
                title = "Mahabharat",
                description = "The greatest epic ever told, reimagined for the modern age.",
                genre = "Epic • Drama • Action",
                duration = "3h 15min",
                year = "2024",
                rating = "U/A 13+",
                thumbnailUrl = "https://images.unsplash.com/photo-1574267432644-f971bc7faa4a",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4",
                tileStyle = TileStyle.WIDE
            ),
            Movie(
                id = "11",
                title = "Mumbai Nights",
                description = "The city that never sleeps has stories that never end.",
                genre = "Drama • Crime • Thriller",
                duration = "2h 30min",
                year = "2024",
                rating = "U/A 18+",
                thumbnailUrl = "https://images.unsplash.com/photo-1514315384763-ba401779410f",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/VolkswagenGTIReview.mp4",
                tileStyle = TileStyle.STANDARD
            ),
            Movie(
                id = "12",
                title = "Kashmir Ki Kahani",
                description = "A poignant tale set in the beautiful valleys of Kashmir.",
                genre = "Drama • Romance • War",
                duration = "2h 25min",
                year = "2024",
                rating = "U/A 16+",
                thumbnailUrl = "https://images.unsplash.com/photo-1533613220915-609f661a6fe1",
                videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/WeAreGoingOnBullrun.mp4",
                tileStyle = TileStyle.STANDARD
            )
        )
    }
}
