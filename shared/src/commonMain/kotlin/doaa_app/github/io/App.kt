package doaa_app.github.io

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.core.theme.AppTheme
import doaa_app.github.io.core.theme.ThemeMode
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

// بازیابی تم ذخیره‌شده هنگام شروع برنامه
    var isDarkTheme by remember(storage) {
        mutableStateOf(
            storage.getString("theme_mode") == "dark"
        )
    }
    AppTheme(
        themeMode = if (isDarkTheme) {
            ThemeMode.DARK
        } else {
            ThemeMode.LIGHT
        }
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
                FavoritesScreen(
                    onOpenContent = onOpenContent
                )
            },
            historyScreen = { onOpenContent ->
                HistoryScreen(
                    onOpenContent = onOpenContent
                )
            },
            settingsScreen = { settings, onSettingsChange ->
                SettingsScreen(
                    readerSettings = settings,
                    onReaderSettingsChange = onSettingsChange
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

                // تغییر فوری تم برنامه
                isDarkTheme = newDarkTheme

                // ذخیره انتخاب جدید
                storage.putString(
                    "theme_mode",
                    if (newDarkTheme) "dark" else "light"
                )
            }
        )
    }
}