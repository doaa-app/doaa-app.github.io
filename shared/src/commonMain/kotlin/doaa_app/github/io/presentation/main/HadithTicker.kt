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


// نمایش چرخشی احادیث با انیمیشن تایپ تدریجی
@Composable
fun HadithTicker(
    contents: List<ContentFile>,
    currentIndex: Int,
    onIndexChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val hadiths = remember(contents) {
        contents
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
    }


    var visibleTitle by remember(hadiths) {
        mutableStateOf("")
    }

    var visibleText by remember(hadiths) {
        mutableStateOf("")
    }

    // اجرای انیمیشن و تعویض حدیث هر یک دقیقه
    LaunchedEffect(hadiths, currentIndex)  {
        if (hadiths.isEmpty()) return@LaunchedEffect

        while (true) {
            val item = hadiths[currentIndex]

            val title = item.sections
                .first { it.type == "ar" }
                .title.orEmpty()

            val text = item.sections
                .first { it.type == "fa" }
                .text

            visibleTitle = ""
            visibleText = ""

            // نمایش تدریجی نام گوینده
            for (index in title.indices) {
                visibleTitle = title.take(index + 1)
                delay(35.milliseconds)
            }

            // نمایش تدریجی ترجمه فارسی
            for (index in text.indices) {
                visibleText = text.take(index + 1)
                delay(35.milliseconds)
            }

            delay(10_000.milliseconds)

            onIndexChange((currentIndex + 1) % hadiths.size)
        }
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
}}