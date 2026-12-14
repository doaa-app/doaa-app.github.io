package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/** نگهداری شناسه محتوای موردعلاقه. */
@Serializable
data class FavoriteItem(
    val type: String,
    val id: String
)