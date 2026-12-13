package doaa_app.github.io.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

enum class ThemeMode {
    LIGHT,
    DARK,
}

private val LightColorScheme = lightColorScheme(
    primary = LightPrimary,
    onPrimary = Color.White,
    primaryContainer = LightSecondary,
    onPrimaryContainer = LightText,

    secondary = LightSecondary,
    onSecondary = LightText,
    secondaryContainer = LightSecondary,
    onSecondaryContainer = LightText,

    tertiary = LightAccent,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFF3E7CE),
    onTertiaryContainer = Color(0xFF493518),

    background = LightBackground,
    onBackground = LightText,

    surface = LightSurface,
    onSurface = LightText,
    surfaceVariant = LightSecondary,
    onSurfaceVariant = Color(0xFF46564D),

    outline = Color(0xFF78877D),
    outlineVariant = Color(0xFFD5DED7),

    error = Color(0xFFBA1A1A),
    onError = Color.White
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = Color(0xFF00382A),
    primaryContainer = DarkSecondary,
    onPrimaryContainer = Color(0xFFB7EBD1),

    secondary = DarkSecondary,
    onSecondary = DarkText,
    secondaryContainer = DarkSecondary,
    onSecondaryContainer = DarkText,

    tertiary = DarkAccent,
    onTertiary = Color(0xFF3D2D0A),
    tertiaryContainer = Color(0xFF59451D),
    onTertiaryContainer = Color(0xFFF5DEA9),

    background = DarkBackground,
    onBackground = DarkText,

    surface = DarkSurface,
    onSurface = DarkText,
    surfaceVariant = Color(0xFF344C40),
    onSurfaceVariant = Color(0xFFC1D0C6),

    outline = Color(0xFF899B8F),
    outlineVariant = Color(0xFF465A4E),

    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

@Composable
fun AppTheme(
    themeMode: ThemeMode = ThemeMode.LIGHT,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = when (themeMode) {
            ThemeMode.LIGHT -> LightColorScheme
            ThemeMode.DARK -> DarkColorScheme
        },
        typography = AppTypography.typography(),
        content = content
    )
}