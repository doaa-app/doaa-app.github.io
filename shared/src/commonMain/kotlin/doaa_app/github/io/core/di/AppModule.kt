package doaa_app.github.io.core.di

import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.core.storage.createAppStorage
import doaa_app.github.io.data.repository.ContentRepository
import doaa_app.github.io.data.repository.FavoritesRepository
import doaa_app.github.io.data.repository.HistoryRepository
import doaa_app.github.io.data.repository.ReaderSettingsRepository
import doaa_app.github.io.data.source.ContentJsonDataSource
import doaa_app.github.io.presentation.viewmodel.ContentDetailViewModel
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * تعریف وابستگی‌های لایه داده، ذخیره‌سازی و نمایش برنامه.
 */
val appModule = module {

    single<AppStorage> {
        createAppStorage()
    }

    single {
        ContentJsonDataSource()
    }

    single {
        ContentRepository(get())
    }

    viewModel {
        ContentViewModel(get())
    }

    viewModel {
        ContentDetailViewModel(get())
    }

    single { FavoritesRepository(get()) }

    single { HistoryRepository(get()) }

    single { ReaderSettingsRepository(get()) }
}