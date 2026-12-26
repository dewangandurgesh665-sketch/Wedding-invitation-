package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val RoyalLightColorScheme = lightColorScheme(
    primary = AntiqueGold,
    onPrimary = CardIvory,
    primaryContainer = LightGoldFoil,
    onPrimaryContainer = RosewoodInk,
    secondary = LavenderDeep,
    onSecondary = CardIvory,
    secondaryContainer = LavenderSilk,
    onSecondaryContainer = RosewoodInk,
    tertiary = BlushDeep,
    onTertiary = CardIvory,
    tertiaryContainer = BlushPetal,
    onTertiaryContainer = RosewoodInk,
    background = IvoryCanvas,
    onBackground = RosewoodInk,
    surface = CardIvory,
    onSurface = RosewoodInk,
    surfaceVariant = WarmCream,
    onSurfaceVariant = PlumMuted,
    outline = SoftGoldBorder,
    outlineVariant = BlushRose,
    error = ErrorGarnet,
    onError = CardIvory,
    errorContainer = ErrorGarnetSoft,
    onErrorContainer = ErrorGarnet,
)

val WeddingShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(36.dp),
)

@Composable
fun WeddingInvitationTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = RoyalLightColorScheme,
        typography = WeddingTypography,
        shapes = WeddingShapes,
        content = content,
    )
}
