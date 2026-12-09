@file:OptIn(kotlin.js.ExperimentalWasmJsInterop::class)

package doaa_app.github.io

import kotlin.js.js

/**
 * بررسی SDK ایتا و اجرای دستورها اولیه آن.
 */
internal fun initializeEitaaWebApp(): Boolean = js(
    """
    (() => {
        const webApp = window.Eitaa?.WebApp;

        if (!webApp) {
            return false;
        }

        webApp.ready();
        webApp.expand();

        return true;
    })()
    """
)