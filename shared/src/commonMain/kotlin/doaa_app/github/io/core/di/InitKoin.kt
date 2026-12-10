package doaa_app.github.io.core.di

import org.koin.core.context.startKoin

/**
 * راه‌اندازی سیستم Dependency Injection برنامه.
 */
fun initKoin() {
    startKoin {
        modules(appModule)
    }
}