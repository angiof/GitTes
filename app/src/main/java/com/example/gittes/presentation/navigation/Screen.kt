package com.example.gittes.presentation.navigation

sealed class Screen(val route: String) {
    object Search : Screen("search")
    object Watchers : Screen("watchers/{owner}/{repo}") {
        fun createRoute(owner: String, repo: String) = "watchers/$owner/$repo"
    }
    object Profile : Screen("profile/{username}/{avatarUrl}") {
        fun createRoute(username: String, avatarUrl: String) =
            "profile/$username/${java.net.URLEncoder.encode(avatarUrl, "UTF-8")}"
    }
}
