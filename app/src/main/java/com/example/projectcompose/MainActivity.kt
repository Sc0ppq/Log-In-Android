package com.example.projectcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.projectcompose.Prefs
import com.example.projectcompose.activities.ListScreenHost
import com.example.projectcompose.activities.LoginScreen
import com.example.projectcompose.activities.SettingsScreen
import com.example.projectcompose.ui.theme.ProjectComposeTheme
import androidx.compose.runtime.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // get theme from preferences
        var dark = Prefs.isDarkMode(this)

        setContent {
            var darkState by remember { mutableStateOf(dark) }

            ProjectComposeTheme(darkTheme = darkState) {
                val nav = rememberNavController()

                NavHost(navController = nav, startDestination = "login") {
                    composable("login") {
                        LoginScreen(
                            onOpenSettings = { nav.navigate("settings") },
                            onLoginSuccess = { nav.navigate("list") }
                        )
                    }
                    composable("list") { ListScreenHost() }
                    composable("settings") {
                        SettingsScreen(
                            dark = darkState,
                            onDarkChange = { isDark ->
                                // save and update dark mode state
                                Prefs.saveDarkMode(this@MainActivity, isDark)
                                darkState = isDark
                            }
                        )
                    }
                }
            }
        }
    }
}
