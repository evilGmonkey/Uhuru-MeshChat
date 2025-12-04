package com.meshchat.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = ForestGreenLight,
    secondary = Amber,
    tertiary = AmberDark,
    background = Charcoal,
    surface = Gray900,
    onPrimary = OffWhite,
    onSecondary = Charcoal,
    onBackground = OffWhite,
    onSurface = OffWhite,
    error = CoralRed
)

private val LightColorScheme = lightColorScheme(
    primary = ForestGreen,
    secondary = Amber,
    tertiary = AmberDark,
    background = OffWhite,
    surface = Gray100,
    onPrimary = OffWhite,
    onSecondary = Charcoal,
    onBackground = Charcoal,
    onSurface = Charcoal,
    error = CoralRed
)

@Composable
fun MeshChatTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }
    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
