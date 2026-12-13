package doaa_app.github.io.presentation.reader

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.data.model.ContentSection
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.viewmodel.ContentDetailViewModel
import org.koin.compose.viewmodel.koinViewModel

// نمایش متن و جزئیات محتوای انتخاب‌شده

@Composable
fun ContentDetailScreen(
    type: String,
    id: String,
    viewModel: ContentDetailViewModel = koinViewModel()
) {
    val content by viewModel.content.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت محتوای انتخاب‌شده
    LaunchedEffect(type, id) {
        viewModel.loadContent(type, id)
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            content == null -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("محتوای موردنظر پیدا نشد.")
                }
            }

            else -> {
                val item = content!!

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // نمایش بخش‌های محتوا
                    itemsIndexed(item.sections) { index, section ->

                        // تعیین عنوان بخش
                        val sectionHeader = when (section.type) {
                            "desc" -> "توضیحات"
                            "inst" -> "دستورالعمل"
                            "exp" -> "توضیحات تکمیلی"
                            "rec" -> "توصیه"
                            "qa" -> "سؤالات متداول"
                            else -> null
                        }

                        // نمایش عنوان فقط در ابتدای هر گروه متوالی
                        val showHeader = sectionHeader != null &&
                                (index == 0 || item.sections[index - 1].type != section.type)

                        if (showHeader) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                if (section.type == "qa") {
                                    Spacer(Modifier.height(10.dp))
                                }

                                Text(
                                    text = sectionHeader,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Spacer(Modifier.height(4.dp))
                            }
                        }

                        // نمایش عنوان متن دعا فقط یک بار، قبل از اولین بخش عربی
                        if (
                            type != "hadith" &&
                            section.type == "ar" &&
                            item.sections.take(index).none { it.type == "ar" }
                        ) {
                            Text(
                                text = "متن دعا",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        // نمایش گوینده حدیث بیرون از کارت
                        if (type == "hadith" && section.type == "ar") {
                            section.title?.let { title ->
                                Text(
                                    text = title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                        }

                        SectionContent(
                            section = section,
                            showTitle = type != "hadith"
                        )
                    }

                    // نمایش منابع
                    if (item.sources.isNotEmpty()) {
                        item {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    text = "منابع",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                GlassCard(transparent = true) {
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        item.sources.forEachIndexed { index, source ->

                                            // جداسازی منابع با Divider
                                            if (index > 0) {
                                                HorizontalDivider(
                                                    color = MaterialTheme.colorScheme.outlineVariant,
                                                    thickness = 2.dp
                                                )
                                            }

                                            Column(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Text(
                                                    text = source.title,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )

                                                source.author?.let { author ->
                                                    Text(
                                                        text = author,
                                                        style = MaterialTheme.typography.titleSmall,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// نمایش یک بخش از محتوای مطالعه
@Composable
private fun SectionContent(
    section: ContentSection,
    showTitle: Boolean = true
) {
    val isArabic = section.type == "ar"

    GlassCard(transparent = true) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // نمایش عنوان اختصاصی بخش در صورت فعال بودن
            if (showTitle) {
                section.title?.let { title ->
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Justify,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // نمایش متن عربی یا فارسی
            Text(
                text = section.text,
                modifier = Modifier.fillMaxWidth(),
                style = if (isArabic) {
                    MaterialTheme.typography.titleLarge
                } else {
                    MaterialTheme.typography.bodyLarge
                },
                textAlign = TextAlign.Justify,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}