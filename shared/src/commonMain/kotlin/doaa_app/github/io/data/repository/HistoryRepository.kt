package doaa_app.github.io.data.repository

import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.data.model.RecentItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json
import kotlin.time.Clock

/**
 * مدیریت بازدیدهای اخیر و ذخیره آن‌ها در حافظه محلی.
 */
class HistoryRepository(
    private val storage: AppStorage
) {

    private val json = Json

    private val _history = MutableStateFlow(loadHistory())

    val history: StateFlow<List<RecentItem>> = _history.asStateFlow()

    /** بازیابی تاریخچه ذخیره‌شده. */
    private fun loadHistory(): List<RecentItem> {
        return try {
            storage.getString(STORAGE_KEY)
                ?.let { json.decodeFromString<List<RecentItem>>(it) }
                .orEmpty()
                .sortedByDescending { it.lastVisitedTime }
        } catch (_: Exception) {
            emptyList()
        }
    }

    /** ثبت بازدید و انتقال آن به ابتدای فهرست. */
    fun add(type: String, id: String, title: String) {
        val item = RecentItem(
            type = type,
            id = id,
            title = title,
            lastVisitedTime = Clock.System.now().toEpochMilliseconds()
        )

        val updated = listOf(item) + _history.value.filterNot {
            it.type == type && it.id == id
        }

        _history.value = updated
        saveHistory(updated)
    }

    /** حذف یک بازدید از تاریخچه. */
    fun remove(type: String, id: String) {
        val updated = _history.value.filterNot {
            it.type == type && it.id == id
        }

        _history.value = updated
        saveHistory(updated)
    }

    /** حذف تمام بازدیدهای اخیر. */
    fun clear() {
        _history.value = emptyList()

        try {
            storage.remove(STORAGE_KEY)
        } catch (_: Exception) {
            // جلوگیری از توقف برنامه در صورت خطای ذخیره‌ساز.
        }
    }

    /** ذخیره فهرست بازدیدها. */
    private fun saveHistory(items: List<RecentItem>) {
        try {
            storage.putString(
                STORAGE_KEY,
                json.encodeToString(items)
            )
        } catch (_: Exception) {
            // جلوگیری از توقف برنامه در صورت خطای ذخیره‌ساز.
        }
    }

    private companion object {
        const val STORAGE_KEY = "recent_history"
    }
}