package doaa_app.github.io.core.storage

import kotlin.js.ExperimentalWasmJsInterop

/**
 * پیاده‌سازی ذخیره‌سازی محلی برای Kotlin/Wasm.
 */
actual fun createAppStorage(): AppStorage = object : AppStorage {

    /** خواندن امن مقدار ذخیره‌شده. */
    override fun getString(key: String): String? = wasmGetString(key)

    /** ذخیره امن مقدار جدید. */
    override fun putString(key: String, value: String): Boolean =
        wasmPutString(key, value)

    /** حذف امن مقدار ذخیره‌شده. */
    override fun remove(key: String): Boolean = wasmRemove(key)
}

/** خواندن مقدار از LocalStorage در Wasm. */
@OptIn(ExperimentalWasmJsInterop::class)
private fun wasmGetString(key: String): String? = js(
    """
    {
        try {
            return window.localStorage.getItem(key);
        } catch (error) {
            return null;
        }
    }
    """
)

/** ذخیره مقدار در LocalStorage در Wasm. */
@OptIn(ExperimentalWasmJsInterop::class)
private fun wasmPutString(key: String, value: String): Boolean = js(
    """
    {
        try {
            window.localStorage.setItem(key, value);
            return true;
        } catch (error) {
            return false;
        }
    }
    """
)

/** حذف مقدار از LocalStorage در Wasm. */
@OptIn(ExperimentalWasmJsInterop::class)
private fun wasmRemove(key: String): Boolean = js(
    """
    {
        try {
            window.localStorage.removeItem(key);
            return true;
        } catch (error) {
            return false;
        }
    }
    """
)