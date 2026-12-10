package doaa_app.github.io.data.source

import doaa_app.github.io.data.model.ContentFile
import doaa_app.shared.generated.resources.Res
import kotlinx.serialization.SerializationException
import kotlinx.serialization.json.Json

/**
 * خواندن و تبدیل فایل‌های محتوایی JSON به مدل ContentFile.
 */
class ContentJsonDataSource {

    private val json = Json {
        ignoreUnknownKeys = false
    }

    /**
     * بارگذاری و تبدیل یک فایل JSON از منابع برنامه.
     */
    suspend fun load(fileName: String): ContentFile {
        val content = Res.readBytes("files/content/$fileName")
            .decodeToString()

        return try {
            json.decodeFromString<ContentFile>(content)
        } catch (exception: SerializationException) {
            throw IllegalStateException(
                "خطا در ساختار فایل محتوایی: $fileName",
                exception
            )
        }
    }
}