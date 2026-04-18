package com.example.workoutgenerator.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val AppColorScheme = darkColorScheme(
    primary = AppBlue,
    onPrimary = AppTextPrimary,
    primaryContainer = AppBlueDark,
    onPrimaryContainer = AppTextPrimary,
    secondary = AppBlue,
    onSecondary = AppTextPrimary,
    secondaryContainer = AppSurfaceVariant,
    onSecondaryContainer = AppTextPrimary,
    tertiary = AppBlue,
    onTertiary = AppTextPrimary,
    tertiaryContainer = AppSurfaceVariant,
    onTertiaryContainer = AppTextPrimary,
    background = AppBackground,
    onBackground = AppTextPrimary,
    surface = AppSurface,
    onSurface = AppTextPrimary,
    surfaceVariant = AppSurfaceVariant,
    onSurfaceVariant = AppTextSecondary,
    outline = AppOutline
)

@Composable
fun WorkoutGeneratorTheme(content: @Composable () -> Unit) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = AppBackground.toArgb()
            window.navigationBarColor = AppBackground.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
