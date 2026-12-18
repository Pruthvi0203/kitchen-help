package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val LightColorScheme = lightColorScheme(
    primary = TerracottaPrimary,
    onPrimary = OnTerracottaPrimary,
    primaryContainer = ApricotContainer,
    onPrimaryContainer = OnApricotContainer,
    secondary = SageSecondary,
    onSecondary = OnSageSecondary,
    secondaryContainer = SageContainer,
    onSecondaryContainer = OnSageContainer,
    tertiary = SaffronTertiary,
    onTertiary = OnSaffronTertiary,
    tertiaryContainer = SaffronContainer,
    onTertiaryContainer = OnSaffronContainer,
    background = OatBackground,
    onBackground = EspressoInk,
    surface = OatBackground,
    onSurface = EspressoInk,
    surfaceVariant = ToastedAlmond,
    onSurfaceVariant = WarmCocoa,
    surfaceContainerLowest = LinenCard,
    surfaceContainerLow = LinenLow,
    surfaceContainer = LinenMid,
    surfaceContainerHigh = LinenHigh,
    outline = WarmOutline,
    outlineVariant = SubtleOutline,
    error = ChiliError
)

private val DarkColorScheme = darkColorScheme(
    primary = EmberPrimary,
    onPrimary = OnEmberPrimary,
    primaryContainer = EmberContainer,
    onPrimaryContainer = OnEmberContainer,
    secondary = SoftSageSecondary,
    onSecondary = OnSoftSageSecondary,
    secondaryContainer = DarkSageContainer,
    onSecondaryContainer = OnDarkSageContainer,
    tertiary = ButterTertiary,
    onTertiary = OnButterTertiary,
    tertiaryContainer = DarkButterContainer,
    onTertiaryContainer = OnDarkButterContainer,
    background = CastIronBackground,
    onBackground = CreamInk,
    surface = CastIronBackground,
    onSurface = CreamInk,
    surfaceVariant = CharcoalVariant,
    onSurfaceVariant = MutedAlmond,
    surfaceContainerLowest = CastIronLowest,
    surfaceContainerLow = CastIronLow,
    surfaceContainer = CastIronMid,
    surfaceContainerHigh = CastIronHigh,
    outline = DarkOutline,
    outlineVariant = DarkSubtleOutline,
    error = DarkChiliError
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun FirstPanTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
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
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
