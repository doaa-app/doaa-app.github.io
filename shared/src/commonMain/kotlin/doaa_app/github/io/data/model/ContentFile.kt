package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * نگهداری اطلاعات یک فایل دسته‌بندی محتوایی.
 */
@Serializable
data class ContentFile(
    val type: String,
    val title: String,
    val items: List<ContentItem>
)