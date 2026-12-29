package doaa_app.github.io.presentation.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import doaa_app.github.io.data.model.ContentFile
import doaa_app.github.io.presentation.component.glass.GlassCard
import kotlinx.coroutines.delay
import kotlin.collections.orEmpty
import kotlin.time.Duration.Companion.milliseconds



// نمایش چرخشی و متوازن احادیث معصومان در صفحه اصلی.

@Composable
fun HadithTicker(
    contents: List<ContentFile>,
    currentIndex: Int,
    onIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    // یکسان‌سازی عنوان گوینده برای تشخیص دقیق‌تر.
    fun normalizeSpeakerTitle(title: String): String {
        return title
            .replace('ي', 'ی')
            .replace('ى', 'ی')
            .replace('ك', 'ک')
            .filterNot { it in '\u064B'..'\u065F' || it == '\u0670' }
            .filter { it.isLetterOrDigit() }
            .lowercase()
    }

    // تشخیص گروه هر حدیث بر اساس عنوان گوینده.
    fun identifySpeaker(title: String): String {
        val normalized = normalizeSpeakerTitle(title)

        return when {
            normalized.contains("پیامبر") ||
                    normalized.contains("رسولخدا") ||
                    normalized.contains("حضرتمحمد") -> "prophet"

            normalized.contains("فاطمهزهرا") ||
                    normalized.contains("حضرتفاطمه") -> "fatima"

            normalized.contains("امامعلی") ||
                    normalized.contains("امیرالمومنین") ||
                    normalized.contains("حضرتعلی") -> "ali"

            normalized.contains("امامحسن") -> "hasan"

            normalized.contains("امامحسین") -> "hossein"

            normalized.contains("امامسجاد") ||
                    normalized.contains("زینالعابدین") -> "sajjad"

            normalized.contains("امامباقر") -> "baqir"

            normalized.contains("امامصادق") -> "sadiq"

            normalized.contains("امامکاظم") ||
                    normalized.contains("امامموسیکاظم") -> "kazem"

            normalized.contains("امامرضا") -> "reza"

            normalized.contains("امامجواد") -> "javad"

            normalized.contains("امامهادی") -> "hadi"

            normalized.contains("امامعسکری") -> "askari"

            normalized.contains("اماممهدی") ||
                    normalized.contains("امامزمان") ||
                    normalized.contains("صاحبالزمان") -> "mahdi"

            else -> "unknown"
        }
    }

    // استخراج احادیث و مرتب‌سازی نوبتی بر اساس گوینده.
    val hadiths = remember(contents) {
        val sourceHadiths = contents
            .firstOrNull { it.type == "hadith" }
            ?.items
            ?.filter { item ->
                item.sections.any {
                    it.type == "ar" && !it.title.isNullOrBlank()
                } && item.sections.any {
                    it.type == "fa" && it.text.isNotBlank()
                }
            }
            .orEmpty()

        // ترتیب ثابت نمایش گویندگان.
        val speakerOrder = listOf(
            "prophet",
            "ali",
            "fatima",
            "hasan",
            "hossein",
            "sajjad",
            "baqir",
            "sadiq",
            "kazem",
            "reza",
            "javad",
            "hadi",
            "askari",
            "mahdi"
        )

        // دسته‌بندی احادیث بدون تغییر ترتیب اولیه هر گروه.
        val groupedHadiths = sourceHadiths.groupBy { item ->
            val title = item.sections
                .firstOrNull { it.type == "ar" }
                ?.title
                .orEmpty()

            identifySpeaker(title)
        }

        // تشکیل فهرست گروه‌ها با حفظ ترتیب مورد نظر.
        val orderedGroups = speakerOrder
            .mapNotNull { groupedHadiths[it] }
            .toMutableList()
            .apply {
                groupedHadiths["unknown"]?.let { add(it) }
            }

        // ترکیب نوبتی احادیث گروه‌ها.
        val result = sourceHadiths.toMutableList().apply {
            clear()
        }

        val positions = IntArray(orderedGroups.size)

        while (true) {
            var hasMore = false

            orderedGroups.forEachIndexed { index, group ->
                val position = positions[index]

                if (position < group.size) {
                    result.add(group[position])
                    positions[index]++
                    hasMore = true
                }
            }

            if (!hasMore) break
        }

        result
    }

    var visibleTitle by remember(hadiths) {
        mutableStateOf("")
    }

    var visibleText by remember(hadiths) {
        mutableStateOf("")
    }

    // اجرای انیمیشن و تعویض حدیث هر یک دقیقه.
    LaunchedEffect(hadiths, currentIndex) {
        if (hadiths.isEmpty()) return@LaunchedEffect

        val safeIndex = currentIndex.mod(hadiths.size)
        val item = hadiths[safeIndex]

        val title = item.sections
            .firstOrNull { it.type == "ar" }
            ?.title
            .orEmpty()

        val text = item.sections
            .firstOrNull { it.type == "fa" }
            ?.text
            .orEmpty()

        visibleTitle = ""
        visibleText = ""

        // نمایش تدریجی نام گوینده.
        for (index in title.indices) {
            visibleTitle = title.take(index + 1)
            delay(35.milliseconds)
        }

        // نمایش تدریجی ترجمه فارسی.
        for (index in text.indices) {
            visibleText = text.take(index + 1)
            delay(35.milliseconds)
        }

        delay(10_000.milliseconds)

        onIndexChange((safeIndex + 1) % hadiths.size)
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        if (hadiths.isNotEmpty()) {
            GlassCard(
                modifier = modifier
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = visibleTitle,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Start
                    )

                    Text(
                        text = visibleText,
                        modifier = Modifier.fillMaxWidth(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Start
                    )
                }
            }
        }
    }
}
