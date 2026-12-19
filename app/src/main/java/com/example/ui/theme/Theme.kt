package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val ArabicSpeakColorScheme = lightColorScheme(
    primary = PastelBlue,
    onPrimary = TextDark,
    primaryContainer = PastelBlueLight,
    onPrimaryContainer = TextDark,
    secondary = PastelMint,
    onSecondary = TextDark,
    secondaryContainer = PastelMintLight,
    onSecondaryContainer = TextDark,
    tertiary = PastelYellow,
    onTertiary = TextDark,
    tertiaryContainer = PastelYellowLight,
    onTertiaryContainer = TextDark,
    background = BgSkyLight,
    onBackground = TextDark,
    surface = SurfaceWhite,
    onSurface = TextDark,
    surfaceVariant = PastelLavender,
    onSurfaceVariant = TextSecondary,
    outline = BorderSoft,
    error = ErrorTextDark,
    onError = SurfaceWhite,
    errorContainer = ErrorBgSoft,
    onErrorContainer = ErrorTextDark
)

val ArabicSpeakShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun ArabicSpeakTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ArabicSpeakColorScheme,
        typography = ArabicSpeakTypography,
        shapes = ArabicSpeakShapes,
        content = content
    )
}
