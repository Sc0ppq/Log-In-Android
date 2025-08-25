package com.example.projectcompose.navigation

import android.content.res.Configuration
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.projectcompose.ui.theme.ProjectComposeTheme


@Composable
fun BottomBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    // list of tabs
    val items = listOf(
        BottomItem("List", Icons.AutoMirrored.Filled.List, Route.List.route),
        BottomItem("Settings", Icons.Filled.Settings, Route.Settings.route),
        BottomItem("Weather", Icons.Filled.WbSunny, Route.Weather.route),
    )
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface,
        tonalElevation = NavigationBarDefaults.Elevation
    ) {
        items.forEach { item ->
            // marks the tab as selected if the route matches the current route
            val selected = currentRoute == item.route

            NavigationBarItem(
                selected = selected,
                onClick = { onNavigate(item.route) },
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                    selectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    disabledIconColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
                    disabledTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.38f),
                )
            )
        }
    }
}

private data class BottomItem(
    val label: String,
    val icon: ImageVector,
    val route: String
)


@Preview(
    name = "BottomBar – Light (Profile selected)",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Composable
private fun BottomBarPreviewLight() {
    ProjectComposeTheme(darkTheme = false, dynamicColor = false) {
        BottomBar(
            currentRoute = Route.Weather.route,
            onNavigate = {}
        )
    }
}

@Preview(
    name = "BottomBar – Dark (Settings selected)",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun BottomBarPreviewDark() {
    ProjectComposeTheme(darkTheme = true, dynamicColor = false) {
        BottomBar(
            currentRoute = Route.Settings.route,
            onNavigate = {}
        )
    }
}
