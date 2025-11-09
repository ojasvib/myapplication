package com.ojasvi.myapplication.navigation

import android.R.attr.type
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.ojasvi.myapplication.ui.screens.HomeScreen
import com.ojasvi.myapplication.ui.screens.PlayerScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Player : Screen("player/{movieId}") {
        fun createRoute(movieId: String) = "player/$movieId"
    }
}

@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onMovieClick = { movieId ->
                    navController.navigate(Screen.Player.createRoute(movieId))
                }
            )
        }

        composable(
            route = Screen.Player.route,
            arguments = listOf(
                navArgument("movieId") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("movieId") ?: return@composable
            PlayerScreen(
                movieId = movieId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
