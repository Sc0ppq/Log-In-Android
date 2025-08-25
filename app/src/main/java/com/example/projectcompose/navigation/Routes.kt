package com.example.projectcompose.navigation

// keeps all routes as strings
sealed class Route(val route: String) {
    data object Login : Route("login")
    data object List : Route("list")
    data object Settings : Route("settings")
    data object Weather : Route("weather")
}
