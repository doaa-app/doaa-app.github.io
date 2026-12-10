package doaa_app.github.io.core.di

import doaa_app.github.io.data.repository.ContentRepository
import doaa_app.github.io.data.source.ContentJsonDataSource
import doaa_app.github.io.presentation.viewmodel.ContentDetailViewModel
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

/**
 * تعریف وابستگی‌های لایهٔ داده و نمایش برنامه.
 */
val appModule = module {
    single { ContentJsonDataSource() }
    single { ContentRepository(get()) }

    viewModel { ContentViewModel(get()) }
    viewModel { ContentDetailViewModel(get()) }
}