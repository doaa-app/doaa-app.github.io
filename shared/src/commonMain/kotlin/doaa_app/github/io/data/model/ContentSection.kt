package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * نمایش یک بخش از محتوای دعا، زیارت، سوره و سایر محتواها.
 */
@Serializable
data class ContentSection(
    val type: String,
    val text: String,
    val title: String? = null,
    val audio: AudioInfo? = null
)