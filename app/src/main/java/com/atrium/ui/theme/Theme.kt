package com.atrium.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = AtriumOrange,
    secondary = AtriumYellow,
    tertiary = AtriumYellowContainer,
    background = AtriumBlack,
    surface = AtriumBlackSurface,
    onPrimary = Color.Black,
    onSecondary = Color.Black,
    onTertiary = AtriumOnYellowContainer,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = AtriumOrange,
    secondary = AtriumYellow,
    tertiary = AtriumBlack,
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.Black,
    onTertiary = Color.White,
    onBackground = AtriumBlack,
    onSurface = AtriumBlack,
    primaryContainer = AtriumOrangeContainer,
    onPrimaryContainer = AtriumOnOrangeContainer,
    secondaryContainer = AtriumYellowContainer,
    onSecondaryContainer = AtriumOnYellowContainer
)

@Composable
fun AtriumTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    // Disabled by default to honor the custom theme colors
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