package doaa_app.github.io

// رابط مشترک کنترل دکمه برگشت بومی ایتا.

/** نمایش دکمه برگشت در سربرگ ایتا. */
internal expect fun showEitaaBackButton()

/** مخفی کردن دکمه برگشت در سربرگ ایتا. */
internal expect fun hideEitaaBackButton()

/** ثبت رویداد کلیک دکمه برگشت بومی ایتا. */
internal expect fun registerEitaaBackButtonCallback(
    onClick: () -> Unit
)

/** لغو ثبت رویداد کلیک دکمه برگشت بومی ایتا. */
internal expect fun unregisterEitaaBackButtonCallback()