package com.example.kivank.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private val DarkColors = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = DarkTertiary,
    onTertiary = DarkOnTertiary,
    tertiaryContainer = DarkTertiaryContainer,
    onTertiaryContainer = DarkOnTertiaryContainer,
    error = DarkError,
    onError = DarkOnError,
    errorContainer = DarkErrorContainer,
    onErrorContainer = DarkOnErrorContainer,
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    surfaceContainer = DarkSurfaceContainer,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    inverseSurface = DarkInverseSurface,
    inverseOnSurface = DarkInverseOnSurface,
    surfaceTint = DarkSurfaceTint
)

private val LightColors = lightColorScheme(
    primary = LightPrimary,
    onPrimary = LightOnPrimary,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = LightSecondary,
    onSecondary = LightOnSecondary,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = LightTertiary,
    onTertiary = LightOnTertiary,
    tertiaryContainer = LightTertiaryContainer,
    onTertiaryContainer = LightOnTertiaryContainer,
    error = LightError,
    onError = LightOnError,
    errorContainer = LightErrorContainer,
    onErrorContainer = LightOnErrorContainer,
    background = LightBackground,
    onBackground = LightOnBackground,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    surfaceContainer = LightSurfaceContainer,
    outline = LightOutline,
    outlineVariant = LightOutlineVariant,
    inverseSurface = LightInverseSurface,
    inverseOnSurface = LightInverseOnSurface,
    surfaceTint = LightSurfaceTint
)

/**
 * Tokens del efecto "glass" (vidrio esmerilado). Cambian según el tema para
 * que el relleno translúcido y el borde siempre se vean bien.
 */
@Immutable
data class GlassTokens(
    val fill: Color,
    val fillStrong: Color,
    val borderBrush: Brush,
    val shadowColor: Color,
    val blurRadius: Dp,
    val positive: Color,
    val negative: Color,
    val warning: Color,
    val primaryFill: Color,
    val primaryFillEnd: Color
)

private fun darkGlassTokens() = GlassTokens(
    fill = Color.White.copy(alpha = 0.055f),
    fillStrong = Color.White.copy(alpha = 0.09f),
    borderBrush = Brush.linearGradient(
        listOf(Color.White.copy(alpha = 0.22f), Color.White.copy(alpha = 0.04f))
    ),
    shadowColor = Color.Black.copy(alpha = 0.55f),
    blurRadius = 28.dp,
    positive = DarkPositive,
    negative = DarkNegative,
    warning = DarkWarning,
    primaryFill = DarkPrimaryFill,
    primaryFillEnd = DarkPrimaryFillEnd
)

private fun lightGlassTokens() = GlassTokens(
    fill = Color.White.copy(alpha = 0.72f),
    fillStrong = Color.White.copy(alpha = 0.92f),
    borderBrush = Brush.linearGradient(
        listOf(Color.White.copy(alpha = 0.95f), Color.Black.copy(alpha = 0.06f))
    ),
    shadowColor = Color(0xFF14162B).copy(alpha = 0.16f),
    blurRadius = 20.dp,
    positive = LightPositive,
    negative = LightNegative,
    warning = LightWarning,
    primaryFill = LightPrimaryFill,
    primaryFillEnd = LightPrimaryFillEnd
)

val LocalGlassTokens = staticCompositionLocalOf { darkGlassTokens() }

/**
 * True si el tema activo es el oscuro. Útil para activar desenfoques reales
 * (solo disponibles desde Android 12).
 */
val isDarkTheme: Boolean
    @Composable get() = MaterialTheme.colorScheme.background == DarkBackground

/**
 * Tema de la app. Envuelve tu `MainActivity` con este composable:
 *
 *     DarkPremiumTheme {
 *         AppNavigation()
 *     }
 */
@Composable
fun DarkPremiumTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors
    val glass = if (darkTheme) darkGlassTokens() else lightGlassTokens()

    CompositionLocalProvider(LocalGlassTokens provides glass) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = DarkPremiumTypography,
            shapes = DarkPremiumShapes,
            content = content
        )
    }
}

/**
 * Alias de [DarkPremiumTheme] con el nombre que usa tu MainActivity.
 *
 * Si en algun momento cambias el import del Activity a
 * com.example.kivank.ui.theme.DarkPremiumTheme, puedes borrar esta funcion.
 */
@Composable
fun KivankTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) = DarkPremiumTheme(darkTheme = darkTheme, content = content)
