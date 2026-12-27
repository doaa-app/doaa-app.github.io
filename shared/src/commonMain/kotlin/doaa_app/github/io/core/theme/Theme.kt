package doaa_app.github.io.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color

// حالت نمایش تم برنامه
enum class ThemeMode {
    LIGHT,
    DARK
}

// پیدا کردن پالت با شناسه و بازگشت به پالت پیش‌فرض همان حالت
internal fun getAppPalette(
    themeMode: ThemeMode,
    paletteId: String
): AppPalette {
    val palettes = when (themeMode) {
        ThemeMode.LIGHT -> LightPalettes
        ThemeMode.DARK -> DarkPalettes
    }

    val defaultId = when (themeMode) {
        ThemeMode.LIGHT -> DefaultLightPaletteId
        ThemeMode.DARK -> DefaultDarkPaletteId
    }

    return palettes.firstOrNull { it.id == paletteId }
        ?: palettes.first { it.id == defaultId }
}

// تبدیل اطلاعات پالت به رنگ‌بندی تم روشن Material3
private fun AppPalette.toLightColorScheme() = lightColorScheme(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,

    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondary,
    onSecondaryContainer = onSecondary,

    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,

    background = background,
    onBackground = onBackground,

    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,

    outline = outline,
    outlineVariant = outlineVariant,

    error = Color(0xFFBA1A1A),
    onError = Color.White
)

// تبدیل اطلاعات پالت به رنگ‌بندی تم تاریک Material3
private fun AppPalette.toDarkColorScheme() = darkColorScheme(
    primary = primary,
    onPrimary = onPrimary,
    primaryContainer = primaryContainer,
    onPrimaryContainer = onPrimaryContainer,

    secondary = secondary,
    onSecondary = onSecondary,
    secondaryContainer = secondary,
    onSecondaryContainer = onSecondary,

    tertiary = tertiary,
    onTertiary = onTertiary,
    tertiaryContainer = tertiaryContainer,
    onTertiaryContainer = onTertiaryContainer,

    background = background,
    onBackground = onBackground,

    surface = surface,
    onSurface = onSurface,
    surfaceVariant = surfaceVariant,
    onSurfaceVariant = onSurfaceVariant,

    outline = outline,
    outlineVariant = outlineVariant,

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

// اعمال پالت انتخاب‌شده روی کل رابط کاربری برنامه
@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    paletteId: String = when (themeMode) {
        ThemeMode.LIGHT -> DefaultLightPaletteId
        ThemeMode.DARK -> DefaultDarkPaletteId
    },
    content: @Composable () -> Unit
) {
    val palette = getAppPalette(themeMode, paletteId)

    val colorScheme = remember(themeMode, paletteId) {
        when (themeMode) {
            ThemeMode.LIGHT -> palette.toLightColorScheme()
            ThemeMode.DARK -> palette.toDarkColorScheme()
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography.typography(),
        content = content
    )
}