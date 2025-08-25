package com.example.projectcompose.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = color1,
    onPrimary = color3,
    background = color3,
    surface = color1,
    surfaceVariant = color1,
    onSurfaceVariant = color3,
    outline = color1,
    onBackground = color1,
    onPrimaryContainer = color1,
    primaryContainer = color3,
    secondary = color2
)

private val LightColorScheme = lightColorScheme(
    primary = color3,
    onPrimary = color1,
    background = color1,
    surface = color3,
    surfaceVariant = color3,
    onSurfaceVariant = color1,
    outline = color3,
    onBackground = color3,
    onPrimaryContainer = color3,
    primaryContainer = color1,
    secondary = color2

)

@Composable
fun ProjectComposeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}