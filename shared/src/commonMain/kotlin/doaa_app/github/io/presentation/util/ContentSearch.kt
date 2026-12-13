package doaa_app.github.io.presentation.util

/**
 * ابزار مشترک جست‌وجو در عنوان محتواها.
 */

// نرمال‌سازی حروف و فاصله‌ها برای جست‌وجوی یکسان فارسی و عربی.
fun normalizeSearchText(text: String): String {
    return text
        .replace('ي', 'ی')
        .replace('ى', 'ی')
        .replace('ك', 'ک')
        .replace('أ', 'ا')
        .replace('إ', 'ا')
        .replace('آ', 'ا')
        .replace('ؤ', 'و')
        .replace('ئ', 'ی')
        .replace('ـ', ' ')
        .replace(Regex("[\\u064B-\\u065F\\u0670]"), "")
        .trim()
        .replace(Regex("\\s+"), " ")
}

// بررسی می‌کند تمام بخش‌های عبارت جست‌وجو در ابتدای یکی از کلمات عنوان باشند.
fun matchesSearchQuery(title: String, query: String): Boolean {
    val normalizedTitle = normalizeSearchText(title)
    val normalizedQuery = normalizeSearchText(query)

    if (normalizedQuery.isBlank()) return true

    val titleWords = normalizedTitle.split(' ')
    val queryWords = normalizedQuery.split(' ')

    return queryWords.all { queryWord ->
        titleWords.any { titleWord ->
            titleWord.startsWith(queryWord)
        }
    }
}