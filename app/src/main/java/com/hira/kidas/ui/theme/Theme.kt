package com.hira.kidas.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalHiraColors = staticCompositionLocalOf { LightHiraColors }

/** Accès court : Hira.colors.blue, Hira.type.title */
object Hira {
    val colors: HiraColors
        @Composable
        @ReadOnlyComposable
        get() = LocalHiraColors.current

    val type: HiraType = HiraType
}

@Composable
fun HiraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val c = if (darkTheme) DarkHiraColors else LightHiraColors

    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = c.blue,
            onPrimary = Color.White,
            background = c.bg,
            onBackground = c.t1,
            surface = c.surface,
            onSurface = c.t1,
            surfaceVariant = c.input,
            onSurfaceVariant = c.t2,
            outline = c.line,
        )
    } else {
        lightColorScheme(
            primary = c.blue,
            onPrimary = Color.White,
            background = c.bg,
            onBackground = c.t1,
            surface = c.surface,
            onSurface = c.t1,
            surfaceVariant = c.input,
            onSurfaceVariant = c.t2,
            outline = c.line,
        )
    }

    CompositionLocalProvider(LocalHiraColors provides c) {
        MaterialTheme(
            colorScheme = scheme,
            typography = HiraMaterialTypography,
            content = content,
        )
    }
}
