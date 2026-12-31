package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LovelyBlushColorScheme = lightColorScheme(
    primary = BerryRose,
    onPrimary = Color.White,
    primaryContainer = SoftPetalPink,
    onPrimaryContainer = BerryRoseDark,
    secondary = RoseGold,
    onSecondary = Color.White,
    secondaryContainer = GoldMistContainer,
    onSecondaryContainer = CocoaPlum,
    tertiary = DustyLavender,
    onTertiary = Color.White,
    background = BlushCanvas,
    onBackground = CocoaPlum,
    surface = PearlWhite,
    onSurface = CocoaPlum,
    surfaceVariant = RoseMistSurface,
    onSurfaceVariant = SoftMauve,
    surfaceContainerLowest = Color.White,
    surfaceContainerLow = PearlWhite,
    surfaceContainer = RoseMistSurface,
    surfaceContainerHigh = SoftPetalPink,
    surfaceContainerHighest = Color(0xFFF7DCE6),
    outline = PetalBorder,
    outlineVariant = Color(0xFFEFC5D2),
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(10.dp),
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp),
)

@Composable
fun DearPilyaTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LovelyBlushColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content,
    )
}
