package com.manalejandro.oneplace.ui.theme
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
private val LightColors = lightColorScheme(
    primary = Green800,
    onPrimary = SurfaceLight,
    primaryContainer = Green200,
    onPrimaryContainer = Green900,
    secondary = Green600,
    onSecondary = SurfaceLight,
    secondaryContainer = Green50,
    onSecondaryContainer = Green800,
    tertiary = Amber400,
    onTertiary = OnSurfaceLight,
    background = SurfaceLight,
    surface = SurfaceLight,
    onBackground = OnSurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = Green50,
    onSurfaceVariant = Green900
)
private val DarkColors = darkColorScheme(
    primary = Green400,
    onPrimary = Green900,
    primaryContainer = Green800,
    onPrimaryContainer = Green200,
    secondary = Green200,
    onSecondary = Green900,
    secondaryContainer = Green900,
    onSecondaryContainer = Green200,
    tertiary = Amber200,
    onTertiary = OnSurfaceLight,
    background = SurfaceDark,
    surface = SurfaceDark,
    onBackground = OnSurfaceDark,
    onSurface = OnSurfaceDark
)
@Composable
fun OnePlaceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val ctx = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
