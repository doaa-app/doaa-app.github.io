package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * نگهداری آدرس و مدت زمان فایل صوتی.
 */
@Serializable
data class AudioInfo(
    val url: String,
    val duration: Int? = null
)