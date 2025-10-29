package com.example.gittes.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.gittes.presentation.profile.ProfileScreen
import com.example.gittes.presentation.search.SearchScreen
import com.example.gittes.presentation.watchers.WatchersScreen
import java.net.URLDecoder

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Search.route
    ) {
        composable(Screen.Search.route) {
            SearchScreen(
                onRepositoryClick = { repository ->
                    val route = Screen.Watchers.createRoute(
                        repository.owner.login,
                        repository.name
                    )
                    navController.navigate(route)
                }
            )
        }

        composable(
            route = Screen.Watchers.route,
            arguments = listOf(
                navArgument("owner") { type = NavType.StringType },
                navArgument("repo") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val owner = backStackEntry.arguments?.getString("owner") ?: ""
            val repo = backStackEntry.arguments?.getString("repo") ?: ""

            WatchersScreen(
                owner = owner,
                repo = repo,
                onWatcherClick = { user ->
                    val route = Screen.Profile.createRoute(
                        user.login,
                        user.avatarUrl
                    )
                    navController.navigate(route)
                },
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(
            route = Screen.Profile.route,
            arguments = listOf(
                navArgument("username") { type = NavType.StringType },
                navArgument("avatarUrl") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val username = backStackEntry.arguments?.getString("username") ?: ""
            val avatarUrl = backStackEntry.arguments?.getString("avatarUrl")?.let {
                URLDecoder.decode(it, "UTF-8")
            } ?: ""

            ProfileScreen(
                username = username,
                avatarUrl = avatarUrl,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
