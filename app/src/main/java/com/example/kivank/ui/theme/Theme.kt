package com.example.kivank.ui.theme

import android.app.Activity
import android.graphics.drawable.ColorDrawable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import com.example.kivank.R

private val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun KivankTheme(content: @Composable () -> Unit) {
    val colorScheme = darkColorScheme(
        primary = colorResource(R.color.kivank_primary),
        onPrimary = colorResource(R.color.kivank_on_primary),
        primaryContainer = colorResource(R.color.kivank_primary_container),
        onPrimaryContainer = colorResource(R.color.kivank_on_primary_container),
        secondary = colorResource(R.color.kivank_secondary),
        onSecondary = colorResource(R.color.kivank_on_secondary),
        secondaryContainer = colorResource(R.color.kivank_secondary_container),
        onSecondaryContainer = colorResource(R.color.kivank_on_secondary_container),
        tertiary = colorResource(R.color.kivank_tertiary),
        onTertiary = colorResource(R.color.kivank_on_tertiary),
        tertiaryContainer = colorResource(R.color.kivank_tertiary_container),
        onTertiaryContainer = colorResource(R.color.kivank_on_tertiary_container),
        background = colorResource(R.color.kivank_background),
        onBackground = colorResource(R.color.kivank_on_background),
        surface = colorResource(R.color.kivank_surface),
        onSurface = colorResource(R.color.kivank_on_surface),
        surfaceVariant = colorResource(R.color.kivank_surface_variant),
        onSurfaceVariant = colorResource(R.color.kivank_on_surface_variant),
        outline = colorResource(R.color.kivank_outline),
        outlineVariant = colorResource(R.color.kivank_outline_variant),
        error = colorResource(R.color.kivank_error),
        onError = colorResource(R.color.kivank_on_error),
        errorContainer = colorResource(R.color.kivank_error_container),
        onErrorContainer = colorResource(R.color.kivank_on_error_container)
    )

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.setBackgroundDrawable(ColorDrawable(colorScheme.background.toArgb()))
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = AppShapes
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = colorScheme.background,
            content = content
        )
    }
}