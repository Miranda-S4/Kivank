package com.example.kivank.ui.theme

import androidx.compose.material3.Typography as MaterialTypography
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight

private val Base = MaterialTypography()

val Typography = MaterialTypography(
    displayLarge = Base.displayLarge.copy(fontFamily = FontFamily.SansSerif),
    displayMedium = Base.displayMedium.copy(fontFamily = FontFamily.SansSerif),
    displaySmall = Base.displaySmall.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold
    ),
    headlineLarge = Base.headlineLarge.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold
    ),
    headlineMedium = Base.headlineMedium.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Bold
    ),
    headlineSmall = Base.headlineSmall.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold
    ),
    titleLarge = Base.titleLarge.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold
    ),
    titleMedium = Base.titleMedium.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold
    ),
    titleSmall = Base.titleSmall.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium
    ),
    bodyLarge = Base.bodyLarge.copy(fontFamily = FontFamily.SansSerif),
    bodyMedium = Base.bodyMedium.copy(fontFamily = FontFamily.SansSerif),
    bodySmall = Base.bodySmall.copy(fontFamily = FontFamily.SansSerif),
    labelLarge = Base.labelLarge.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.SemiBold
    ),
    labelMedium = Base.labelMedium.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium
    ),
    labelSmall = Base.labelSmall.copy(
        fontFamily = FontFamily.SansSerif,
        fontWeight = FontWeight.Medium
    )
)