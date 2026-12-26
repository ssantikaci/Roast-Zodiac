package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.ZodiacElement

private val DarkColorScheme = darkColorScheme(
    primary = VermilionDark,
    onPrimary = Color(0xFF2B0705),
    primaryContainer = VermilionDarkContainer,
    onPrimaryContainer = OnVermilionDarkContainer,
    secondary = JadeDark,
    onSecondary = Color(0xFF00382E),
    secondaryContainer = JadeDarkContainer,
    onSecondaryContainer = OnJadeDarkContainer,
    tertiary = GoldDark,
    onTertiary = Color(0xFF3A2800),
    tertiaryContainer = GoldDarkContainer,
    onTertiaryContainer = OnGoldDarkContainer,
    background = ObsidianBg,
    onBackground = CreamOnObsidian,
    surface = ObsidianSurface,
    onSurface = CreamOnObsidian,
    surfaceVariant = ObsidianSurfaceVariant,
    onSurfaceVariant = CreamMuted,
    surfaceContainerLowest = Color(0xFF0E0B0A),
    surfaceContainerLow = ObsidianSurfaceContainerLow,
    surfaceContainer = ObsidianSurface,
    surfaceContainerHigh = ObsidianSurfaceContainerHigh,
    surfaceContainerHighest = Color(0xFF3A2E27),
    outline = ObsidianOutline,
    outlineVariant = ObsidianOutlineVariant,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
)

private val LightColorScheme = lightColorScheme(
    primary = VermilionLight,
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = VermilionLightContainer,
    onPrimaryContainer = OnVermilionLightContainer,
    secondary = JadeLight,
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = JadeLightContainer,
    onSecondaryContainer = OnJadeLightContainer,
    tertiary = GoldLight,
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = GoldLightContainer,
    onTertiaryContainer = OnGoldLightContainer,
    background = ParchmentBg,
    onBackground = InkOnParchment,
    surface = ParchmentSurface,
    onSurface = InkOnParchment,
    surfaceVariant = ParchmentSurfaceVariant,
    onSurfaceVariant = InkMuted,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = ParchmentSurfaceContainerLow,
    surfaceContainer = ParchmentSurface,
    surfaceContainerHigh = ParchmentSurfaceContainerHigh,
    surfaceContainerHighest = Color(0xFFDFD0B7),
    outline = ParchmentOutline,
    outlineVariant = ParchmentOutlineVariant,
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp),
)

enum class ThemeMode(val label: String) {
    SYSTEM("System"),
    DARK("Lacquer"),
    LIGHT("Parchment"),
}

@Composable
fun SourZodiacTheme(
    themeMode: ThemeMode = ThemeMode.DARK,
    content: @Composable () -> Unit,
) {
    val useDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
    }

    CompositionLocalProvider(LocalIsDarkTheme provides useDark) {
        MaterialTheme(
            colorScheme = if (useDark) DarkColorScheme else LightColorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content,
        )
    }
}

val LocalIsDarkTheme = staticCompositionLocalOf { true }

data class ElementSealPalette(
    val container: Color,
    val border: Color,
)

@Composable
fun elementSealColors(element: ZodiacElement): ElementSealPalette {
    val isDark = LocalIsDarkTheme.current
    return when (element) {
        ZodiacElement.WOOD -> if (isDark) {
            ElementSealPalette(ElementWoodBgDark, ElementWoodBorderDark)
        } else {
            ElementSealPalette(ElementWoodBgLight, ElementWoodBorderLight)
        }
        ZodiacElement.FIRE -> if (isDark) {
            ElementSealPalette(ElementFireBgDark, ElementFireBorderDark)
        } else {
            ElementSealPalette(ElementFireBgLight, ElementFireBorderLight)
        }
        ZodiacElement.EARTH -> if (isDark) {
            ElementSealPalette(ElementEarthBgDark, ElementEarthBorderDark)
        } else {
            ElementSealPalette(ElementEarthBgLight, ElementEarthBorderLight)
        }
        ZodiacElement.METAL -> if (isDark) {
            ElementSealPalette(ElementMetalBgDark, ElementMetalBorderDark)
        } else {
            ElementSealPalette(ElementMetalBgLight, ElementMetalBorderLight)
        }
        ZodiacElement.WATER -> if (isDark) {
            ElementSealPalette(ElementWaterBgDark, ElementWaterBorderDark)
        } else {
            ElementSealPalette(ElementWaterBgLight, ElementWaterBorderLight)
        }
    }
}
