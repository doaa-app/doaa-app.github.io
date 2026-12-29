package doaa_app.github.io.data.repository

import doaa_app.github.io.data.model.ContentFile

// موتور جست‌وجوی عنوان و متن عربی محتواها.
class ContentSearchEngine(contents: List<ContentFile>) {

    // نگهداری اطلاعات سبک هر محتوای قابل جست‌وجو.
    private data class SearchEntry(
        val type: String,
        val categoryTitle: String,
        val itemId: String,
        val itemTitle: String,
        val normalizedTitle: String,
        val titleWords: List<String>,
        val arabicSections: List<ArabicEntry>
    )

    // نگهداری متن عربی نرمال‌شده و متن اصلی آن.
    private data class ArabicEntry(
        val normalizedText: String,
        val originalText: String
    )

    // مدل داخلی نتیجه جست‌وجو.
    data class SearchResult(
        val type: String,
        val categoryTitle: String,
        val itemId: String,
        val itemTitle: String,
        val matchedText: String?,
        val score: Int
    )

    // ساخت ایندکس عنوان و بخش‌های عربی فقط یک بار.
    private val entries = contents.flatMap { category ->
        category.items.map { item ->
            val normalizedTitle = normalize(item.title)

            SearchEntry(
                type = category.type,
                categoryTitle = category.title,
                itemId = item.id,
                itemTitle = item.title,
                normalizedTitle = normalizedTitle,
                titleWords = normalizedTitle.split(' '),
                arabicSections = item.sections
                    .asSequence()
                    .filter { it.type == "ar" }
                    .map { section ->
                        ArabicEntry(
                            normalizedText = normalize(section.text),
                            originalText = section.text
                        )
                    }
                    .filter { it.normalizedText.isNotBlank() }
                    .toList()
            )
        }
    }

    // جست‌وجوی سراسری یا محدود به یک دسته‌بندی.
    fun search(
        query: String,
        categoryType: String? = null
    ): List<SearchResult> {
        val normalizedQuery = normalize(query)

        val filteredEntries = entries.asSequence()
            .filter { categoryType == null || it.type == categoryType }

        if (normalizedQuery.isBlank()) {
            return filteredEntries.map { entry ->
                SearchResult(
                    type = entry.type,
                    categoryTitle = entry.categoryTitle,
                    itemId = entry.itemId,
                    itemTitle = entry.itemTitle,
                    matchedText = null,
                    score = 0
                )
            }.toList()
        }

        val queryWords = normalizedQuery.split(' ')

        return filteredEntries
            .mapNotNull { entry ->
                val titleScore = calculateTitleScore(
                    title = entry.normalizedTitle,
                    titleWords = entry.titleWords,
                    query = normalizedQuery,
                    queryWords = queryWords
                )

                val arabicMatch = findArabicMatch(
                    sections = entry.arabicSections,
                    query = normalizedQuery,
                    queryWords = queryWords
                )

                val score = maxOf(
                    titleScore,
                    arabicMatch?.second ?: 0
                )

                if (score == 0) {
                    null
                } else {
                    SearchResult(
                        type = entry.type,
                        categoryTitle = entry.categoryTitle,
                        itemId = entry.itemId,
                        itemTitle = entry.itemTitle,
                        matchedText = arabicMatch?.first,
                        score = score
                    )
                }
            }
            .sortedWith(
                compareByDescending<SearchResult> { it.score }
                    .thenBy { it.itemTitle.length }
                    .thenBy { it.itemTitle }
            )
            .toList()
    }

    // محاسبه امتیاز عنوان با اولویت عبارت کامل.
    private fun calculateTitleScore(
        title: String,
        titleWords: List<String>,
        query: String,
        queryWords: List<String>
    ): Int {
        if (title == query) return 10_000

        if (title.startsWith(query)) return 9_500

        if (title.contains(query)) return 9_000

        if (queryWords.all { queryWord ->
                titleWords.any { it == queryWord }
            }
        ) {
            return 8_000
        }

        if (queryWords.all { queryWord ->
                titleWords.any { it.startsWith(queryWord) }
            }
        ) {
            return 7_000
        }

        return 0
    }

    // پیدا کردن بهترین تطبیق در متن بخش‌های عربی.
    private fun findArabicMatch(
        sections: List<ArabicEntry>,
        query: String,
        queryWords: List<String>
    ): Pair<String, Int>? {
        var bestMatch: Pair<String, Int>? = null

        for ((normalizedText, originalText) in sections) {

            val score = when {
                normalizedText == query -> 5_000
                normalizedText.startsWith(query) -> 4_700
                normalizedText.contains(query) -> 4_500
                queryWords.all { word ->
                    normalizedText.contains(word)
                } -> 4_000
                else -> 0
            }

            if (score > (bestMatch?.second ?: 0)) {
                bestMatch = originalText.take(SNIPPET_LENGTH) to score
            }
        }

        return bestMatch
    }

    // یکسان‌سازی حروف فارسی و عربی و فاصله‌ها.
    private fun normalize(text: String): String {
        return buildString(text.length) {
            for (char in text) {
                val normalizedChar = when (char) {
                    'ي', 'ى' -> 'ی'
                    'ك' -> 'ک'
                    'أ', 'إ', 'آ', 'ٱ' -> 'ا'
                    'ؤ' -> 'و'
                    'ـ' -> ' '
                    '\u200C', '\u200D', '\u200E', '\u200F' -> ' '
                    else -> char
                }

                when {
                    isArabicDiacritic(normalizedChar) -> Unit
                    normalizedChar.isLetterOrDigit() -> append(normalizedChar)
                    normalizedChar.isWhitespace() -> append(' ')
                    else -> append(' ')
                }
            }
        }
            .trim()
            .split(' ')
            .filter { it.isNotBlank() }
            .joinToString(" ")
    }

    // تشخیص و حذف اعراب عربی.
    private fun isArabicDiacritic(char: Char): Boolean {
        return char in '\u064B'..'\u065F' ||
                char == '\u0670' ||
                char in '\u06D6'..'\u06ED'
    }

    private companion object {
        const val SNIPPET_LENGTH = 180
    }
}