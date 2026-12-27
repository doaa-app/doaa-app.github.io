package doaa_app.github.io.core.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navOptions
import androidx.navigation.toRoute
import doaa_app.github.io.data.model.ReaderSettings
import doaa_app.github.io.data.repository.HistoryRepository

// مدیریت مسیرها و جابه‌جایی بین صفحات برنامه
@Composable
fun AppNavigation(
    homeScreen: @Composable (
        searchQuery: String,
        onOpenCategory: (String) -> Unit,
        onOpenContent: (String, String, String) -> Unit
    ) -> Unit,
    favoritesScreen: @Composable (
        onOpenContent: (String, String, String) -> Unit
    ) -> Unit,
    historyScreen: @Composable (
        onOpenContent: (String, String, String) -> Unit
    ) -> Unit,
    settingsScreen: @Composable (
        readerSettings: ReaderSettings,
        onReaderSettingsChange: (ReaderSettings) -> Unit,
        isDarkTheme: Boolean,
        lightPaletteId: String,
        darkPaletteId: String,
        onLightPaletteChange: (String) -> Unit,
        onDarkPaletteChange: (String) -> Unit
    ) -> Unit,
    categoryScreen: @Composable (
        type: String,
        searchQuery: String,
        onOpenContent: (String, String, String) -> Unit
    ) -> Unit,
    contentDetailScreen: @Composable (
        type: String,
        id: String,
        readerSettings: ReaderSettings
    ) -> Unit,
    readerSettings: ReaderSettings,
    searchQuery: String,
    onReaderSettingsChange: (ReaderSettings) -> Unit,
    isDarkTheme: Boolean,
    lightPaletteId: String,
    darkPaletteId: String,
    onLightPaletteChange: (String) -> Unit,
    onDarkPaletteChange: (String) -> Unit,
    navController: NavHostController = rememberNavController(),
    historyRepository: HistoryRepository
) {

    NavHost(
        navController = navController,
        startDestination = AppRoute.Home,
        enterTransition = {
            fadeIn(
                animationSpec = tween(durationMillis = 300)
            )
        },
        exitTransition = {
            fadeOut(
                animationSpec = tween(durationMillis = 300)
            )
        },
        popEnterTransition = {
            fadeIn(
                animationSpec = tween(durationMillis = 300)
            )
        },
        popExitTransition = {
            fadeOut(
                animationSpec = tween(durationMillis = 300)
            )
        }
    ) {
        // صفحه اصلی
        composable<AppRoute.Home> {
            homeScreen(
                searchQuery,
                { type ->
                    navController.navigate(AppRoute.Category(type))
                },
                { type, id, title ->
                    navController.navigate(
                        AppRoute.ContentDetail(
                            type = type,
                            id = id,
                            title = title
                        )
                    )
                }
            )
        }

        // صفحه علاقه‌مندی‌ها
        composable<AppRoute.Favorites> {
            favoritesScreen { type, id, title ->
                navController.navigate(
                    AppRoute.ContentDetail(type, id, title)
                )
            }
        }

        // صفحه تاریخچه
        composable<AppRoute.History> {
            historyScreen { type, id, title ->
                navController.navigate(
                    AppRoute.ContentDetail(
                        type = type,
                        id = id,
                        title = title
                    )
                )
            }
        }

        // صفحه تنظیمات
        composable<AppRoute.Settings> {
            settingsScreen(
                readerSettings,
                onReaderSettingsChange,
                isDarkTheme,
                lightPaletteId,
                darkPaletteId,
                onLightPaletteChange,
                onDarkPaletteChange
            )
        }

        // صفحه فهرست یک دسته‌بندی
        composable<AppRoute.Category> { entry ->
            val route = entry.toRoute<AppRoute.Category>()

            categoryScreen(
                route.type,
                searchQuery
            ) { type, id, title ->
                navController.navigate(
                    AppRoute.ContentDetail(
                        type = type,
                        id = id,
                        title = title
                    )
                )
            }
        }

        // صفحه مطالعه محتوا
        composable<AppRoute.ContentDetail> { entry ->
            val route = entry.toRoute<AppRoute.ContentDetail>()

            // ثبت بازدید محتوای بازشده.
            LaunchedEffect(route.type, route.id) {
                historyRepository.add(
                    type = route.type,
                    id = route.id,
                    title = route.title
                )
            }
            contentDetailScreen(
                route.type,
                route.id,
                readerSettings
            )
        }
    }

}

// جابه‌جایی بین مقصدهای اصلی برنامه
// جابه‌جایی بین مقصدهای اصلی و حذف صفحات فرزند از مسیر قبلی.
fun NavHostController.navigateToRoot(route: AppRoute) {
    navigate(
        route = route,
        navOptions = navOptions {
            popUpTo<AppRoute.Home> {
                inclusive = false
                saveState = false
            }
            launchSingleTop = true
            restoreState = false
        }
    )
}