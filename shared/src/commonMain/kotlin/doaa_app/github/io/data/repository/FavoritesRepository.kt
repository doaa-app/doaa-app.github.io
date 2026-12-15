package doaa_app.github.io.data.repository

import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.data.model.FavoriteItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json

/** مدیریت علاقه‌مندی‌ها با ذخیره‌سازی محلی. */
class FavoritesRepository(
    private val storage: AppStorage
) {
    private val json = Json

    private val _favorites = MutableStateFlow(loadFavorites())

    val favorites: StateFlow<List<FavoriteItem>> =
        _favorites.asStateFlow()

    /** بازیابی علاقه‌مندی‌های ذخیره‌شده. */
    private fun loadFavorites(): List<FavoriteItem> {
        return try {
            storage.getString(STORAGE_KEY)
                ?.let { json.decodeFromString<List<FavoriteItem>>(it) }
                .orEmpty()
        } catch (_: Exception) {
            emptyList()
        }
    }

    /** افزودن یا حذف یک محتوا از علاقه‌مندی‌ها. */
    // افزودن مورد جدید به ابتدای فهرست یا حذف مورد موجود
    fun toggle(type: String, id: String) {
        val item = FavoriteItem(type, id)
        val current = _favorites.value

        val updated = if (item in current) {
            current.filterNot { it == item }
        } else {
            listOf(item) + current
        }

        _favorites.value = updated
        saveFavorites(updated)
    }

    /** ذخیره فهرست علاقه‌مندی‌ها. */
    private fun saveFavorites(items: List<FavoriteItem>) {
        try {
            storage.putString(
                STORAGE_KEY,
                json.encodeToString(items)
            )
        } catch (_: Exception) {
            // در صورت خطای ذخیره‌سازی، برنامه متوقف نمی‌شود.
        }
    }

    private companion object {
        const val STORAGE_KEY = "favorite_items"
    }

    fun clear() {
        _favorites.value = emptyList()

        try {
            storage.remove(STORAGE_KEY)
        } catch (_: Exception) {
            // جلوگیری از توقف برنامه در صورت خطای ذخیره‌ساز.
        }
    }
}