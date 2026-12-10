package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * نگهداری اطلاعات یک محتوای مستقل در کتابخانه.
 */
@Serializable
data class ContentItem(
    val id: String,
    val title: String,
    val sections: List<ContentSection>,
    val audio: AudioInfo? = null,
    val sources: List<ContentSource> = emptyList()
)