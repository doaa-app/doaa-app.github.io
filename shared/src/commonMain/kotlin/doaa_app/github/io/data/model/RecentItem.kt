package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/** نگهداری اطلاعات آخرین محتوای مشاهده‌شده. */
@Serializable
data class RecentItem(
    val type: String,
    val id: String,
    val title: String,
    val lastVisitedTime: Long
)