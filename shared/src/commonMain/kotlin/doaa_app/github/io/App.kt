package doaa_app.github.io

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.core.theme.AppTheme
import doaa_app.github.io.core.theme.DefaultDarkPaletteId
import doaa_app.github.io.core.theme.DefaultLightPaletteId
import doaa_app.github.io.core.theme.ThemeMode
import doaa_app.github.io.core.theme.getAppPalette
import doaa_app.github.io.presentation.favorites.FavoritesScreen
import doaa_app.github.io.presentation.history.HistoryScreen
import doaa_app.github.io.presentation.home.CategoryScreen
import doaa_app.github.io.presentation.home.HomeScreen
import doaa_app.github.io.presentation.main.MainScreen
import doaa_app.github.io.presentation.reader.ContentDetailScreen
import doaa_app.github.io.presentation.settings.SettingsScreen
import org.koin.compose.koinInject

// نقطه ورود رابط کاربری برنامه
@Composable
fun App() {
    // دریافت ذخیره‌ساز از Koin
    val storage: AppStorage = koinInject()

    // بازیابی حالت روشن یا تاریک هنگام شروع برنامه
    var isDarkTheme by remember(storage) {
        mutableStateOf(storage.getString("theme_mode") == "dark")
    }

    // بازیابی پالت روشن و بررسی معتبر بودن شناسه آن
    var lightPaletteId by remember(storage) {
        mutableStateOf(
            getAppPalette(
                themeMode = ThemeMode.LIGHT,
                paletteId = storage.getString("light_palette")
                    ?: DefaultLightPaletteId
            ).id
        )
    }

    // بازیابی پالت تاریک و بررسی معتبر بودن شناسه آن
    var darkPaletteId by remember(storage) {
        mutableStateOf(
            getAppPalette(
                themeMode = ThemeMode.DARK,
                paletteId = storage.getString("dark_palette")
                    ?: DefaultDarkPaletteId
            ).id
        )
    }

    // انتخاب پالت متناسب با حالت فعال برنامه
    val activePaletteId = if (isDarkTheme) {
        darkPaletteId
    } else {
        lightPaletteId
    }

    AppTheme(
        themeMode = if (isDarkTheme) ThemeMode.DARK else ThemeMode.LIGHT,
        paletteId = activePaletteId
    ) {
        MainScreen(
            homeScreen = { searchQuery, onOpenCategory, onOpenContent ->
                HomeScreen(
                    onOpenCategory = onOpenCategory,
                    onOpenContent = onOpenContent,
                    searchQuery = searchQuery
                )
            },
            favoritesScreen = { onOpenContent ->
                FavoritesScreen(onOpenContent = onOpenContent)
            },
            historyScreen = { onOpenContent ->
                HistoryScreen(onOpenContent = onOpenContent)
            },
            settingsScreen = {
                    settings,
                    onSettingsChange,
                    currentIsDarkTheme,
                    currentLightPaletteId,
                    currentDarkPaletteId,
                    onLightPaletteChange,
                    onDarkPaletteChange ->

                SettingsScreen(
                    readerSettings = settings,
                    onReaderSettingsChange = onSettingsChange,
                    isDarkTheme = currentIsDarkTheme,
                    lightPaletteId = currentLightPaletteId,
                    darkPaletteId = currentDarkPaletteId,
                    onLightPaletteChange = onLightPaletteChange,
                    onDarkPaletteChange = onDarkPaletteChange
                )
            },
            categoryScreen = { type, searchQuery, onOpenContent ->
                CategoryScreen(
                    type = type,
                    searchQuery = searchQuery,
                    onOpenContent = onOpenContent
                )
            },
            contentDetailScreen = { type, id, settings ->
                ContentDetailScreen(
                    type = type,
                    id = id,
                    readerSettings = settings
                )
            },
            isDarkTheme = isDarkTheme,
            onThemeClick = {
                val newDarkTheme = !isDarkTheme

                // تغییر فوری حالت نمایش برنامه
                isDarkTheme = newDarkTheme

                // ذخیره حالت انتخاب‌شده
                storage.putString(
                    "theme_mode",
                    if (newDarkTheme) "dark" else "light"
                )
            },
            lightPaletteId = lightPaletteId,
            darkPaletteId = darkPaletteId,
            onLightPaletteChange = { newPaletteId ->

                // اعتبارسنجی شناسه پالت روشن
                val validPaletteId = getAppPalette(
                    themeMode = ThemeMode.LIGHT,
                    paletteId = newPaletteId
                ).id

                // اعمال فوری پالت روشن در صورت فعال بودن تم روشن
                lightPaletteId = validPaletteId

                // ذخیره مستقل پالت روشن
                storage.putString(
                    "light_palette",
                    validPaletteId
                )
            },
            onDarkPaletteChange = { newPaletteId ->

                // اعتبارسنجی شناسه پالت تاریک
                val validPaletteId = getAppPalette(
                    themeMode = ThemeMode.DARK,
                    paletteId = newPaletteId
                ).id

                // اعمال فوری پالت تاریک در صورت فعال بودن تم تاریک
                darkPaletteId = validPaletteId

                // ذخیره مستقل پالت تاریک
                storage.putString(
                    "dark_palette",
                    validPaletteId
                )
            }
        )
    }
}