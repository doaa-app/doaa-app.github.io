package doaa_app.github.io.data.repository

import doaa_app.github.io.core.storage.AppStorage
import doaa_app.github.io.data.model.ReaderSettings
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json

/**
 * مدیریت تنظیمات مطالعه و ذخیره آن‌ها در حافظه محلی.
 */
class ReaderSettingsRepository(
    private val storage: AppStorage
) {
    private val json = Json

    private val _settings = MutableStateFlow(loadSettings())

    /** تنظیمات جاری مطالعه. */
    val settings: StateFlow<ReaderSettings> = _settings.asStateFlow()

    /** بازیابی تنظیمات ذخیره‌شده. */
    private fun loadSettings(): ReaderSettings {
        return try {
            storage.getString(STORAGE_KEY)
                ?.let { json.decodeFromString<ReaderSettings>(it) }
                ?: ReaderSettings()
        } catch (_: Exception) {
            ReaderSettings()
        }
    }

    /** اعمال و ذخیره تنظیمات جدید. */
    fun update(settings: ReaderSettings) {
        _settings.value = settings
        saveSettings(settings)
    }

    /** بازگردانی تنظیمات مطالعه به مقادیر پیش‌فرض. */
    fun reset() {
        _settings.value = ReaderSettings()

        try {
            storage.remove(STORAGE_KEY)
        } catch (_: Exception) {
            // جلوگیری از توقف برنامه در صورت خطای ذخیره‌ساز.
        }
    }

    /** ذخیره تنظیمات جاری. */
    private fun saveSettings(settings: ReaderSettings) {
        try {
            storage.putString(
                STORAGE_KEY,
                json.encodeToString(settings)
            )
        } catch (_: Exception) {
            // جلوگیری از توقف برنامه در صورت خطای ذخیره‌ساز.
        }
    }

    private companion object {
        const val STORAGE_KEY = "reader_settings"
    }
}