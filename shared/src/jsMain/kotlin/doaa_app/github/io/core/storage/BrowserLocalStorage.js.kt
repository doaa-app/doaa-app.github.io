package doaa_app.github.io.core.storage

/**
 * پیاده‌سازی ذخیره‌سازی محلی برای Kotlin/JS.
 */
actual fun createAppStorage(): AppStorage = object : AppStorage {

    /** خواندن امن مقدار ذخیره‌شده. */
    override fun getString(key: String): String? {
        return try {
            js("window.localStorage.getItem(key)") as String?
        } catch (_: Throwable) {
            null
        }
    }

    /** ذخیره امن مقدار جدید. */
    override fun putString(key: String, value: String): Boolean {
        return try {
            js("window.localStorage.setItem(key, value)")
            true
        } catch (_: Throwable) {
            false
        }
    }

    /** حذف امن مقدار ذخیره‌شده. */
    override fun remove(key: String): Boolean {
        return try {
            js("window.localStorage.removeItem(key)")
            true
        } catch (_: Throwable) {
            false
        }
    }
}