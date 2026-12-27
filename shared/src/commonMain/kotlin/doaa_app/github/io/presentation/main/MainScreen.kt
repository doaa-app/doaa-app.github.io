package doaa_app.github.io.presentation.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import doaa_app.github.io.core.navigation.AppNavigation
import doaa_app.github.io.core.navigation.AppRoute
import doaa_app.github.io.core.navigation.navigateToRoot
import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.core.theme.DefaultDarkPaletteId
import doaa_app.github.io.core.theme.DefaultLightPaletteId
import doaa_app.github.io.data.model.ReaderSettings
import doaa_app.github.io.data.repository.FavoritesRepository
import doaa_app.github.io.data.repository.HistoryRepository
import doaa_app.github.io.data.repository.ReaderSettingsRepository
import doaa_app.github.io.hideEitaaBackButton
import doaa_app.github.io.presentation.component.glass.BottomBarItem
import doaa_app.github.io.presentation.component.glass.GlassBottomBar
import doaa_app.github.io.presentation.component.glass.GlassSearchBar
import doaa_app.github.io.presentation.component.glass.GlassTopBar
import doaa_app.github.io.presentation.component.glass.GlassTopBarMode
import doaa_app.github.io.presentation.reader.ReaderSettingsSheet
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import doaa_app.github.io.registerEitaaBackButtonCallback
import doaa_app.github.io.showEitaaBackButton
import doaa_app.github.io.unregisterEitaaBackButtonCallback
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

/**
 * مدیریت پوسته اصلی، نوارها و مسیریابی صفحات برنامه.
 */
@Composable
fun MainScreen(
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
    isDarkTheme: Boolean = false,
    onThemeClick: () -> Unit = {},
    lightPaletteId: String,
    darkPaletteId: String,
    onLightPaletteChange: (String) -> Unit,
    onDarkPaletteChange: (String) -> Unit

) {

    // دریافت ذخیره‌ساز محلی برنامه.
    val appStorage: AppStorage = koinInject()

    // ایجاد کنترلر و وضعیت‌های مشترک صفحات
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val isHome = destination?.hasRoute<AppRoute.Home>() == true
    val isCategory = destination?.hasRoute<AppRoute.Category>() == true
    // نگهداری مستقل عبارت جست‌وجو برای خانه و دسته‌بندی.
    var homeSearchQuery by rememberSaveable { mutableStateOf("") }
    var categorySearchQuery by rememberSaveable { mutableStateOf("") }

    val searchQuery = when {
        isHome -> homeSearchQuery
        isCategory -> categorySearchQuery
        else -> ""
    }
    // پاک‌کردن جست‌وجوی دسته‌بندی هنگام بازگشت به خانه.
    LaunchedEffect(isHome) {
        if (isHome) {
            categorySearchQuery = ""
        }
    }

    // نگهداری شماره حدیث فعلی هنگام جابه‌جایی بین صفحات.
    var currentHadithIndex by rememberSaveable {
        mutableIntStateOf(
            appStorage.getString("current_hadith_index")
                ?.toIntOrNull()
                ?: 0
        )
    }

    // دریافت اطلاعات احادیث برای نمایش در صفحه خانه
    val contentViewModel: ContentViewModel = koinViewModel()
    val appContents by contentViewModel.contents.collectAsState()

    LaunchedEffect(Unit) {
        contentViewModel.loadContents()
    }


    val isFavorites = destination?.hasRoute<AppRoute.Favorites>() == true
    val isHistory = destination?.hasRoute<AppRoute.History>() == true
    val isSettings = destination?.hasRoute<AppRoute.Settings>() == true
    val isContentDetail = destination?.hasRoute<AppRoute.ContentDetail>() == true

    // هماهنگ‌سازی دکمه برگشت بومی ایتا با صفحه فعلی.
    LaunchedEffect(isHome) {
        if (isHome) {
            hideEitaaBackButton()
        } else {
            showEitaaBackButton()
        }
    }
    // نگهداری آخرین منطق بازگشت برای callback دکمه بومی ایتا.
    val currentBackAction = rememberUpdatedState {
        if (isFavorites || isHistory || isSettings) {
            navController.navigateToRoot(AppRoute.Home)
        } else {
            navController.popBackStack()
        }
    }

    // اتصال و مدیریت چرخه عمر رویداد دکمه برگشت ایتا.
    DisposableEffect(navController) {
        registerEitaaBackButtonCallback {
            currentBackAction.value().let { }
        }

        onDispose {
            unregisterEitaaBackButtonCallback()
        }
    }

    // دریافت اطلاعات مسیر صفحه مطالعه
    val contentRoute = if (isContentDetail) {
        backStackEntry?.toRoute<AppRoute.ContentDetail>()
    } else {
        null
    }

    val showBottomBar = !isContentDetail
    val showSearchBar = isHome || isCategory


    // تعیین حالت نوار بالا بر اساس صفحه فعلی.
    val topBarMode = when {
        isContentDetail -> GlassTopBarMode.READER
        isCategory -> GlassTopBarMode.LIST
        isFavorites -> GlassTopBarMode.FAVORITES
        isHistory -> GlassTopBarMode.HISTORY
        isSettings -> GlassTopBarMode.SETTINGS
        else -> GlassTopBarMode.ROOT
    }

    // تعیین عنوان متناسب با صفحه فعلی
    val title = when {
        isHome -> "دعا"
        isFavorites -> "علاقه‌مندی‌ ها"
        isHistory -> "بازدیدهای اخیر"
        isSettings -> "تنظیمات"
        isCategory -> categoryTitle(
            backStackEntry?.toRoute<AppRoute.Category>()?.type
        )

        isContentDetail -> contentRoute?.title.orEmpty()
        else -> "دعا"
    }

    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    val favoritesRepository: FavoritesRepository = koinInject()
    val historyRepository: HistoryRepository = koinInject()

    // دریافت مخزن تنظیمات مطالعه.
    val readerSettingsRepository: ReaderSettingsRepository = koinInject()

    // مشاهده زنده تنظیمات مطالعه.
    val readerSettings by readerSettingsRepository.settings.collectAsState()

    // وضعیت نمایش پنل تنظیمات مطالعه.
    var showReaderSettings by rememberSaveable {
        mutableStateOf(false)
    }


// جلوگیری از بستن فوکوس در اولین نمایش برنامه.
    var hasInitializedDestination by remember {
        mutableStateOf(false)
    }

// بستن صفحه‌کلید فقط هنگام تغییر واقعی صفحه.
    LaunchedEffect(destination) {
        if (destination != null) {
            if (hasInitializedDestination) {
                focusManager.clearFocus()
                keyboardController?.hide()
            } else {
                hasInitializedDestination = true
            }
        }
    }


    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Column(
                modifier = Modifier.padding(
                    start = 16.dp,
                    end = 16.dp,
                    top = 12.dp
                )
            ) {
                // نمایش نوار بالای متناسب با صفحه فعلی.
                GlassTopBar(
                    title = title,
                    mode = topBarMode,
                    isDarkTheme = isDarkTheme,
                    onThemeClick = onThemeClick,
                    showMosqueIcon = isHome,
                    onBackClick = {
                        if (isFavorites || isHistory || isSettings) {
                            navController.navigateToRoot(AppRoute.Home)
                        } else {
                            navController.popBackStack()
                        }
                    },
                    onReaderSettingsClick = {
                        showReaderSettings = true
                    },
                    onRemoveClick = {
                        when {
                            isFavorites -> favoritesRepository.clear()
                            isHistory -> historyRepository.clear()
                        }
                    },
                    onResetClick = {
                        // بازگردانی تنظیمات مطالعه به حالت اولیه
                        readerSettingsRepository.reset()

                        // بازگردانی پالت تم فعال به پیش‌فرض خودش
                        if (isDarkTheme) {
                            onDarkPaletteChange(DefaultDarkPaletteId)
                        } else {
                            onLightPaletteChange(DefaultLightPaletteId)
                        }
                    }
                )

                // نمایش حدیث روز فقط در صفحه خانه.
                if (isHome) {
                    HadithTicker(
                        contents = appContents,
                        currentIndex = currentHadithIndex,
                        onIndexChange = {
                            currentHadithIndex = it
                            appStorage.putString("current_hadith_index", it.toString())
                        },
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }

                if (showSearchBar) {
                    GlassSearchBar(
                        query = searchQuery,
                        onQueryChange = {
                            if (isHome) {
                                homeSearchQuery = it
                            } else if (isCategory) {
                                categorySearchQuery = it
                            }
                        },
                        modifier = Modifier.padding(
                            start = 0.dp,
                            end = 0.dp,
                            top = if (isCategory) 30.dp else 20.dp,
                            bottom = 8.dp
                        ),
                        placeholder = if (isCategory) {
                            "جست‌وجو در ${categoryTitle(backStackEntry?.toRoute<AppRoute.Category>()?.type)}..."
                        } else {
                            "جست‌وجو در دسته ‌بندی‌ ها..."
                        }
                    )
                }

            }
        },
        bottomBar = {
            if (showBottomBar) {
                GlassBottomBar(
                    selectedItem = when {
                        isFavorites -> BottomBarItem.FAVORITES
                        isHistory -> BottomBarItem.RECENT
                        isSettings -> BottomBarItem.SETTINGS
                        else -> BottomBarItem.HOME
                    },
                    onItemSelected = { item ->
                        // جلوگیری از اجرای مجدد صفحه فعال.
                        val isCurrentItem = when (item) {
                            BottomBarItem.HOME -> isHome
                            BottomBarItem.FAVORITES -> isFavorites
                            BottomBarItem.RECENT -> isHistory
                            BottomBarItem.SETTINGS -> isSettings
                        }

                        if (!isCurrentItem) {
                            val route = when (item) {
                                BottomBarItem.HOME -> AppRoute.Home
                                BottomBarItem.FAVORITES -> AppRoute.Favorites
                                BottomBarItem.RECENT -> AppRoute.History
                                BottomBarItem.SETTINGS -> AppRoute.Settings
                            }

                            navController.navigateToRoot(route)
                        }
                    },
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 8.dp
                    )
                )
            }
        }
    ) { innerPadding ->

        // نمایش صفحات داخل فضای باقی‌مانده از Scaffold
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)

        ) {
            AppNavigation(
                navController = navController,
                searchQuery = searchQuery,
                homeScreen = homeScreen,
                favoritesScreen = favoritesScreen,
                historyScreen = historyScreen,
                settingsScreen = settingsScreen,
                categoryScreen = categoryScreen,
                onReaderSettingsChange = { updatedSettings ->
                    readerSettingsRepository.update(updatedSettings)
                },
                contentDetailScreen = contentDetailScreen,
                readerSettings = readerSettings,
                historyRepository = historyRepository,

                // انتقال وضعیت تم و پالت‌ها به صفحه تنظیمات
                isDarkTheme = isDarkTheme,
                lightPaletteId = lightPaletteId,
                darkPaletteId = darkPaletteId,
                onLightPaletteChange = onLightPaletteChange,
                onDarkPaletteChange = onDarkPaletteChange
            )
        }
    }
    // نمایش پنل تنظیمات مطالعه.
    if (showReaderSettings) {
        ReaderSettingsSheet(
            settings = readerSettings,
            onSettingsChange = { updatedSettings ->
                readerSettingsRepository.update(updatedSettings)
            },
            onDismiss = {
                showReaderSettings = false
            }
        )
    }
}

// تبدیل شناسه دسته‌بندی به عنوان فارسی
private fun categoryTitle(type: String?): String {
    return when (type) {
        "dua" -> "دعا ها"
        "ziyarat" -> "زیارت‌ نامه ‌ها"
        "munajat" -> "مناجات‌ ها"
        "azkar" -> "اذکار و تسبیحات"
        "taqibat" -> "تعقیبات نماز"
        "daily_amal" -> "اعمال روزانه و هفتگی"
        "monthly_amal" -> "اعمال ماه ها و مناسبت ها"
        "mustahab_namaz" -> "نماز های مستحبی"
        "hirz" -> "حرز ها و تعویذات"
        "adab" -> "آداب و اعمال دینی"
        "surah" -> "سوره ها و آیات منتخب"
        "sahifa_sajjadiya" -> "صحیفه سجادیه"
        "hadith" -> "احادیث"
        else -> "دسته‌بندی"
    }
}