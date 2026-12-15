package doaa_app.github.io.core.storage

/**
 * قرارداد ذخیره و بازیابی اطلاعات محلی برنامه.
 */
interface AppStorage {

    /** خواندن مقدار ذخیره‌شده. */
    fun getString(key: String): String?

    /** ذخیره مقدار جدید و اعلام موفقیت عملیات. */
    fun putString(key: String, value: String): Boolean

    /** حذف مقدار ذخیره‌شده و اعلام موفقیت عملیات. */
    fun remove(key: String): Boolean
}

/** ساخت ذخیره‌ساز متناسب با پلتفرم اجرا. */
expect fun createAppStorage(): AppStorage

