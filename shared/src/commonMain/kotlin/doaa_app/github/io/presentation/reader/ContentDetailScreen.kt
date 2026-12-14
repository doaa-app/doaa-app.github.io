
package doaa_app.github.io.presentation.reader

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.data.model.ContentSection
import doaa_app.github.io.data.model.ReaderDisplayMode
import doaa_app.github.io.data.model.ReaderSettings
import doaa_app.github.io.data.model.ReaderTextWeight
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.viewmodel.ContentDetailViewModel
import doaa_app.shared.generated.resources.Iran_Bold
import doaa_app.shared.generated.resources.Iran_Regular
import doaa_app.shared.generated.resources.Shabnam_Bold
import doaa_app.shared.generated.resources.Shabnam_Regular
import doaa_app.shared.generated.resources.Vazirmatn_Bold
import doaa_app.shared.generated.resources.Vazirmatn_Regular
import doaa_app.shared.generated.resources.Res
import org.jetbrains.compose.resources.Font
import org.koin.compose.viewmodel.koinViewModel

/**
 * نمایش جزئیات محتوا با تنظیمات شخصی‌سازی مطالعه.
 */
@Composable
fun ContentDetailScreen(
    type: String,
    id: String,
    readerSettings: ReaderSettings,
    viewModel: ContentDetailViewModel = koinViewModel()
) {
    val content by viewModel.content.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت محتوای انتخاب‌شده.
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
                    // نمایش بخش‌های محتوا.
                    itemsIndexed(item.sections) { index, section ->

                        // بررسی وضعیت نمایش زبان انتخاب‌شده.
                        val shouldShowSection = when (readerSettings.displayMode) {
                            ReaderDisplayMode.BOTH -> true
                            ReaderDisplayMode.ARABIC_ONLY -> section.type != "fa"
                            ReaderDisplayMode.PERSIAN_ONLY -> section.type != "ar"
                        }

                        if (shouldShowSection) {

                            // تعیین عنوان بخش.
                            val sectionHeader = when (section.type) {
                                "desc" -> "توضیحات"
                                "inst" -> "دستورالعمل"
                                "exp" -> "توضیحات تکمیلی"
                                "rec" -> "توصیه"
                                "qa" -> "سؤالات متداول"
                                else -> null
                            }

                            // نمایش عنوان فقط در ابتدای هر گروه متوالی.
                            val showHeader = sectionHeader != null &&
                                    (index == 0 ||
                                            item.sections[index - 1].type != section.type)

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

                            // نمایش عنوان متن دعا قبل از اولین بخش عربی.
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

                            // نمایش گوینده حدیث بیرون از کارت.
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

                            // نمایش بخش با تنظیمات اختصاصی مطالعه.
                            SectionContent(
                                section = section,
                                showTitle = type != "hadith",
                                readerSettings = readerSettings
                            )
                        }
                    }

                    // نمایش منابع.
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

                                            // جداسازی منابع با Divider.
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

/**
 * نمایش یک بخش از محتوا با تنظیمات مستقل زبان.
 */

@Composable
private fun SectionContent(
    section: ContentSection,
    showTitle: Boolean = true,
    readerSettings: ReaderSettings
) {
    val isArabic = section.type == "ar"
    val isPersian = section.type == "fa"
    val isReaderText = isArabic || isPersian

    // انتخاب تنظیمات متناسب با زبان متن.
    val textSettings = when {
        isArabic -> readerSettings.arabic
        isPersian -> readerSettings.persian
        else -> null
    }

    // انتخاب سبک پایه مطابق ظاهر اولیه برنامه.
    val baseTextStyle = when {
        isArabic -> MaterialTheme.typography.titleLarge
        else -> MaterialTheme.typography.bodyLarge
    }

    // انتخاب رنگ پس‌زمینه اختصاصی مطالعه.
    val readerBackground = if (isReaderText) {
        readerSettings.backgroundColor?.let(::parseReaderColor)
    } else {
        null
    }

    // انتخاب رنگ متن.
    val textColor = textSettings?.textColor
        ?.let(::parseReaderColor)
        ?: MaterialTheme.colorScheme.onSurface

    // انتخاب وزن متن با حفظ وزن پیش‌فرض Typography.
    val textWeight = textSettings?.fontWeight
        ?.toComposeFontWeight()
        ?: baseTextStyle.fontWeight

    // انتخاب اندازه و فاصله خطوط.
    val fontSize = textSettings?.fontSize ?: 18f
    val lineHeight = textSettings?.let {
        it.fontSize * it.lineHeightMultiplier
    } ?: 28f

    // انتخاب خانواده فونت ذخیره‌شده.
    val fontFamily = readerFontFamily(readerSettings.fontFamily)

    // ساخت سبک نهایی متن.
    val finalTextStyle = if (isReaderText && textSettings != null) {
        baseTextStyle.copy(
            fontFamily = fontFamily,
            fontSize = fontSize.sp,
            fontWeight = textWeight,
            lineHeight = lineHeight.sp
        )
    } else {
        baseTextStyle
    }

    GlassCard(transparent = true) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (readerBackground != null) {
                        Modifier
                            .background(
                                color = readerBackground,
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(12.dp)
                    } else {
                        Modifier
                    }
                ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // نمایش عنوان اختصاصی بخش.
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

            // نمایش متن با تنظیمات زبان.
            Text(
                text = section.text,
                modifier = Modifier.fillMaxWidth(),
                style = finalTextStyle,
                textAlign = TextAlign.Justify,
                color = if (isReaderText) {
                    textColor
                } else {
                    MaterialTheme.colorScheme.onSurface
                }
            )
        }
    }
}


/**
 * انتخاب خانواده فونت مطالعه از میان فونت‌های موجود برنامه.
 */
@Composable
fun readerFontFamily(name: String): FontFamily {
    return when (name.lowercase()) {
        "iran" -> FontFamily(
            Font(
                resource = Res.font.Iran_Regular,
                weight = FontWeight.Normal
            ),
            Font(
                resource = Res.font.Iran_Bold,
                weight = FontWeight.Bold
            )
        )

        "shabnam" -> FontFamily(
            Font(
                resource = Res.font.Shabnam_Regular,
                weight = FontWeight.Normal
            ),
            Font(
                resource = Res.font.Shabnam_Bold,
                weight = FontWeight.Bold
            )
        )

        else -> FontFamily(
            Font(
                resource = Res.font.Vazirmatn_Regular,
                weight = FontWeight.Normal
            ),
            Font(
                resource = Res.font.Vazirmatn_Bold,
                weight = FontWeight.Bold
            )
        )
    }
}


// تبدیل وزن انتخابی به وزن قابل استفاده در Compose
fun ReaderTextWeight.toComposeFontWeight(): FontWeight? {
    return when (this) {
        ReaderTextWeight.DEFAULT -> null
        ReaderTextWeight.NORMAL -> FontWeight.Normal
        ReaderTextWeight.MEDIUM -> FontWeight.Medium
        ReaderTextWeight.SEMIBOLD -> FontWeight.SemiBold
        ReaderTextWeight.BOLD -> FontWeight.Bold
    }
}

/**
 * تبدیل کد رنگ شش یا هشت رقمی به رنگ Compose.
 */
fun parseReaderColor(value: String): Color? {
    return try {
        val hex = value.removePrefix("#")

        when (hex.length) {
            6 -> {
                val color = hex.toLong(16)

                Color(
                    red = ((color shr 16) and 0xFF).toFloat() / 255f,
                    green = ((color shr 8) and 0xFF).toFloat() / 255f,
                    blue = (color and 0xFF).toFloat() / 255f
                )
            }

            8 -> {
                val color = hex.toLong(16)

                Color(
                    alpha = ((color shr 24) and 0xFF).toFloat() / 255f,
                    red = ((color shr 16) and 0xFF).toFloat() / 255f,
                    green = ((color shr 8) and 0xFF).toFloat() / 255f,
                    blue = (color and 0xFF).toFloat() / 255f
                )
            }

            else -> null
        }
    } catch (_: Exception) {
        null
    }
}


/*
@Composable
fun ContentDetailScreen(
    type: String,
    id: String,
    readerSettings: ReaderSettings,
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
}*/
