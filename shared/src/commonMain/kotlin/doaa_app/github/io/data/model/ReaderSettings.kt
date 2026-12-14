package doaa_app.github.io.data.model

import kotlinx.serialization.Serializable

/**
 * مدل تنظیمات شخصی‌سازی محیط مطالعه.
 */

/** حالت نمایش متن عربی و فارسی. */
@Serializable
enum class ReaderDisplayMode {
    BOTH,
    ARABIC_ONLY,
    PERSIAN_ONLY
}

/** ضخامت متن. */
@Serializable
enum class ReaderTextWeight {
    DEFAULT,
    NORMAL,
    MEDIUM,
    SEMIBOLD,
    BOLD
}

/** تنظیمات مستقل هر زبان. */
@Serializable
data class ReaderTextStyle(
    val fontSize: Float,
    val fontWeight: ReaderTextWeight,
    val lineHeightMultiplier: Float,
    val textColor: String? = null
)

/** تنظیمات کامل محیط مطالعه. */
@Serializable
data class ReaderSettings(
    val displayMode: ReaderDisplayMode = ReaderDisplayMode.BOTH,

    val arabic: ReaderTextStyle = ReaderTextStyle(
        fontSize = 24f,
        fontWeight = ReaderTextWeight.DEFAULT,
        lineHeightMultiplier = 1.8f
    ),

    val persian: ReaderTextStyle = ReaderTextStyle(
        fontSize = 18f,
        fontWeight = ReaderTextWeight.DEFAULT,
        lineHeightMultiplier = 1.7f
    ),

    val fontFamily: String = "vazirmatn",

    val backgroundColor: String? = null
)