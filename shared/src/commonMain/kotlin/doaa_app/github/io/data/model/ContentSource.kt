package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * نگهداری اطلاعات منبع و مرجع یک محتوا.
 */
@Serializable
data class ContentSource(
    val title: String,
    val author: String? = null,
    val url: String? = null
)