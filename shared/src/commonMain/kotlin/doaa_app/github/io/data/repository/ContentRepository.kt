package doaa_app.github.io.data.repository

import doaa_app.github.io.data.model.ContentFile
import doaa_app.github.io.data.model.ContentItem
import doaa_app.github.io.data.source.ContentJsonDataSource
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * مدیریت دسترسی به محتوای برنامه و نگهداری نسخه‌های بارگذاری‌شده در حافظه.
 */
class ContentRepository(
    private val dataSource: ContentJsonDataSource
) {

    private val mutex = Mutex()

    private val cache = mutableMapOf<String, ContentFile>()

    private val contentFiles = mapOf(
        "dua" to "duas.json",
        "ziyarat" to "ziyarat.json",
        "munajat" to "munajat.json",
        "azkar" to "azkar.json",
        "taqibat" to "taqibat.json",
        "daily_amal" to "amalerozane.json",
        "monthly_amal" to "amalemahane.json",
        "mustahab_namaz" to "mustahabnamaz.json",
        "hirz" to "hirz.json",
        "adab" to "adab.json",
        "surah" to "surahs.json",
        "sahifa_sajjadiya" to "sahifesajjadiye.json",
        "hadith" to "hadiths.json"
    )

    /**
     * دریافت محتوای یک دسته بر اساس نوع آن.
     * در صورت ناشناخته بودن نوع، null برمی‌گرداند.
     */
    suspend fun getByType(type: String): ContentFile? {
        return mutex.withLock {
            cache[type]?.let { return@withLock it }

            val fileName = contentFiles[type]
                ?: return@withLock null

            dataSource.load(fileName).also {
                cache[type] = it
            }
        }
    }

    /**
     * دریافت تمام دسته‌های محتوایی برنامه.
     */
    suspend fun getAll(): List<ContentFile> {
        return contentFiles.keys.mapNotNull { type ->
            getByType(type)
        }
    }

    /**
     * پاک‌کردن محتوای ذخیره‌شده در حافظه برای بارگذاری مجدد.
     */
    suspend fun clearCache() {
        mutex.withLock {
            cache.clear()
        }
    }

    /**
     * دریافت یک محتوای مشخص بر اساس نوع دسته و شناسهٔ محتوا.
     */
    suspend fun getItemById(
        type: String,
        id: String
    ): ContentItem? {
        return getByType(type)
            ?.items
            ?.firstOrNull { it.id == id }
    }
}