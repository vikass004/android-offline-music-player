package com.musicplayer.offline.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.musicplayer.offline.ui.screens.home.HomeScreen
import com.musicplayer.offline.ui.screens.library.LibraryScreen
import com.musicplayer.offline.ui.screens.player.PlayerScreen

@Composable
fun MusicPlayerNavigation(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(
                onNavigateToLibrary = { navController.navigate("library") },
                onNavigateToPlayer = { navController.navigate("player") }
            )
        }
        
        composable("library") {
            LibraryScreen(
                onNavigateBack = { navController.popBackStack() },
                onSongSelected = { navController.navigate("player") }
            )
        }
        
        composable("player") {
            PlayerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
