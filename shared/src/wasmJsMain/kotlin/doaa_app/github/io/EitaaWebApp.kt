package doaa_app.github.io

/** نمایش دکمه برگشت بومی ایتا. */
@OptIn(ExperimentalWasmJsInterop::class)
internal actual fun showEitaaBackButton() {
    js(
        """
        (() => {
            window.Eitaa?.WebApp?.BackButton?.show();
        })();
        """
    )
}

/** مخفی کردن دکمه برگشت بومی ایتا. */
@OptIn(ExperimentalWasmJsInterop::class)
internal actual fun hideEitaaBackButton() {
    js(
        """
        (() => {
            window.Eitaa?.WebApp?.BackButton?.hide();
        })();
        """
    )
}

/** ثبت رویداد کلیک دکمه برگشت بومی ایتا. */
@OptIn(ExperimentalWasmJsInterop::class)
internal actual fun registerEitaaBackButtonCallback(
    onClick: () -> Unit
): Unit = js(
    """
    {
        const backButton = window.Eitaa?.WebApp?.BackButton;

        if (!backButton) return;

        const previousHandler = window.__doaaBackButtonHandler;

        if (previousHandler) {
            backButton.offClick(previousHandler);
        }

        const handler = () => onClick();

        window.__doaaBackButtonHandler = handler;
        backButton.onClick(handler);
    }
    """
)

/** لغو ثبت رویداد کلیک دکمه برگشت بومی ایتا. */
@OptIn(ExperimentalWasmJsInterop::class)
internal actual fun unregisterEitaaBackButtonCallback(): Unit = js(
    """
    {
        const backButton = window.Eitaa?.WebApp?.BackButton;
        const handler = window.__doaaBackButtonHandler;

        if (backButton && handler) {
            backButton.offClick(handler);
        }

        window.__doaaBackButtonHandler = null;
    }
    """
)