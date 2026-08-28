package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val HabeebyGoldBadge = Color(0xFFFDF7E7)

private val DarkColorScheme = darkColorScheme(
    primary = HabeebyGold,
    onPrimary = HabeebyObsidian,
    primaryContainer = HabeebyEmerald,
    onPrimaryContainer = HabeebyGoldLight,
    secondary = HabeebyGoldAccent,
    onSecondary = HabeebyObsidian,
    secondaryContainer = HabeebyCharcoal,
    onSecondaryContainer = HabeebyGoldLight,
    tertiary = HabeebyTabbyGreen,
    onTertiary = Color.White,
    background = HabeebyObsidian,
    onBackground = HabeebyWarmWhite,
    surface = HabeebySurfaceDark,
    onSurface = HabeebyWarmWhite,
    surfaceVariant = HabeebyCharcoal,
    onSurfaceVariant = HabeebySandMuted,
    outline = HabeebyGoldDark
)

private val LightColorScheme = lightColorScheme(
    primary = HabeebyEmerald,
    onPrimary = Color.White,
    primaryContainer = HabeebyGoldBadge,
    onPrimaryContainer = HabeebyEmeraldDark,
    secondary = HabeebyGoldDark,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF6EFE0),
    onSecondaryContainer = HabeebyEmeraldDark,
    tertiary = HabeebyTabbyGreen,
    onTertiary = Color.White,
    background = HabeebyAlabaster,
    onBackground = HabeebyTextPrimary,
    surface = HabeebyWarmWhite,
    onSurface = HabeebyTextPrimary,
    surfaceVariant = Color(0xFFF4F0E6),
    onSurfaceVariant = HabeebyTextSecondary,
    outline = HabeebyChampagneBorder
)

@Composable
fun HabeebyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = colorScheme.background.toArgb()
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
