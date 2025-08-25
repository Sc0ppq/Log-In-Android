package com.example.projectcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.projectcompose.activities.ListScreenHost
import com.example.projectcompose.activities.LoginScreen
import com.example.projectcompose.activities.SettingsScreen
import com.example.projectcompose.navigation.BottomBar
import com.example.projectcompose.navigation.Route
import com.example.projectcompose.navigation.WeatherRoute
import com.example.projectcompose.ui.theme.ProjectComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val darkPref = Prefs.isDarkMode(this)

        setContent {
            var darkState by remember { mutableStateOf(darkPref) }

            ProjectComposeTheme(darkTheme = darkState, dynamicColor = false) {
                val navController = rememberNavController()

                val bottomBarRoutes = remember {
                    setOf(Route.List.route, Route.Settings.route, Route.Weather.route)
                }

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                Scaffold(
                    bottomBar = {
                        if (currentDestination?.route in bottomBarRoutes) {
                            BottomBar(
                                currentRoute = currentDestination?.route,
                                onNavigate = { route ->
                                    navController.navigate(route) {
                                        launchSingleTop = true // avoid multiple copies of the same destination
                                        // save and restore state when changing tabs
                                        restoreState = true
                                        popUpTo(navController.graph.findStartDestination().id) {
                                            saveState = true
                                        }
                                    }
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Route.Login.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Route.Login.route) {
                            LoginScreen(
                                onOpenSettings = { navController.navigate(Route.Settings.route) },
                                onLoginSuccess = {
                                    navController.navigate(Route.List.route) {
                                        popUpTo(Route.Login.route) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                        composable(Route.List.route) { ListScreenHost() }
                        composable(Route.Settings.route) {
                            SettingsScreen(
                                dark = darkState,
                                onDarkChange = { isDark ->
                                    Prefs.saveDarkMode(this@MainActivity, isDark)
                                    darkState = isDark
                                }
                            )
                        }
                        composable(Route.Weather.route) {
                            WeatherRoute()
                        }
                    }
                }
            }
        }
    }
}
