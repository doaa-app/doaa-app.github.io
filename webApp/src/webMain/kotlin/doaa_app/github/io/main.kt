package doaa_app.github.io

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.window.ComposeViewport

/**
 * نقطه شروع اجرای برنامک دعا.
 */
fun main() {
    ComposeViewport {
        LaunchedEffect(Unit) {
            val connected = initializeEitaaWebApp()

            println("Eitaa SDK available: $connected")
        }

        App()
    }
}