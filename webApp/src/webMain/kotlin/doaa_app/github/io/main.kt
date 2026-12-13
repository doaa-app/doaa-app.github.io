package doaa_app.github.io

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.ComposeViewport
import doaa_app.github.io.core.di.initKoin

/**
 * نقطه شروع اجرای برنامک دعا.
 */
fun main() {
    initKoin()

    // آماده‌سازی SDK ایتا پیش از شروع رابط کاربری.
    val connected = initializeEitaaWebApp()
    println("Eitaa SDK available: $connected")

    ComposeViewport {
        App()
    }
}
/*
fun main() {
    initKoin()

    ComposeViewport {
        LaunchedEffect(Unit) {
            val connected = initializeEitaaWebApp()
            println("Eitaa SDK available: $connected")
        }

        App()
    }
}*/
