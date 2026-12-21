package doaa_app.github.io.presentation.reader

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetValue
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.core.theme.ReaderDarkGreen
import doaa_app.github.io.core.theme.ReaderLavender
import doaa_app.github.io.core.theme.ReaderMint
import doaa_app.github.io.core.theme.ReaderOlive
import doaa_app.github.io.core.theme.ReaderPaper
import doaa_app.github.io.core.theme.ReaderPeach
import doaa_app.github.io.core.theme.ReaderRose
import doaa_app.github.io.core.theme.ReaderSage
import doaa_app.github.io.core.theme.ReaderSand
import doaa_app.github.io.core.theme.ReaderSilver
import doaa_app.github.io.core.theme.ReaderSky
import doaa_app.github.io.core.theme.ReaderSoftBlue
import doaa_app.github.io.core.theme.ReaderSoftGray
import doaa_app.github.io.core.theme.ReaderSoftGreen
import doaa_app.github.io.core.theme.ReaderWarmCream
import doaa_app.github.io.core.theme.ReaderWhite
import doaa_app.github.io.data.model.ReaderDisplayMode
import doaa_app.github.io.data.model.ReaderSettings
import doaa_app.github.io.data.model.ReaderTextStyle
import doaa_app.github.io.data.model.ReaderTextWeight
import doaa_app.github.io.presentation.util.dragToHorizontalScroll

/**
 * نمایش تنظیمات سریع و خلاصه مطالعه در شیت.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderSettingsSheet(
    settings: ReaderSettings,
    onSettingsChange: (ReaderSettings) -> Unit,
    onDismiss: () -> Unit
) {
    val sheetState = rememberBottomSheetState(
        initialValue = SheetValue.Hidden
    )

    val arabicSize = settings.arabic.fontSize.coerceIn(12f, 40f)
    val arabicHeight = settings.arabic.lineHeightMultiplier.coerceIn(1.2f, 3f)
    val persianSize = settings.persian.fontSize.coerceIn(12f, 40f)
    val persianHeight = settings.persian.lineHeightMultiplier.coerceIn(1.2f, 3f)

    // مدیریت وضعیت اسلایدرهای متن عربی و فارسی.
    val arabicSizeSlider = remember {
        SliderState(value = arabicSize, trackRange = 12f..40f)
    }
    val arabicHeightSlider = remember {
        SliderState(value = arabicHeight, trackRange = 1.2f..3f)
    }
    val persianSizeSlider = remember {
        SliderState(value = persianSize, trackRange = 12f..40f)
    }
    val persianHeightSlider = remember {
        SliderState(value = persianHeight, trackRange = 1.2f..3f)
    }

    // هماهنگ‌سازی اسلایدرها با تنظیمات ذخیره‌شده.
    LaunchedEffect(arabicSize) {
        arabicSizeSlider.value = arabicSize
    }
    LaunchedEffect(arabicHeight) {
        arabicHeightSlider.value = arabicHeight
    }
    LaunchedEffect(persianSize) {
        persianSizeSlider.value = persianSize
    }
    LaunchedEffect(persianHeight) {
        persianHeightSlider.value = persianHeight
    }

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        ModalBottomSheet(
            onDismissRequest = onDismiss,
            sheetState = sheetState
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // عنوان شیت و دکمه بازنشانی تنظیمات.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "تنظیمات مطالعه",
                        fontSize = 18.sp,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    TextButton(
                        onClick = {
                            onSettingsChange(ReaderSettings())
                        }
                    ) {
                        Text(
                            text = "بازنشانی",
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }

                HorizontalDivider()

                // انتخاب حالت نمایش و نوع قلم در یک ردیف.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // حالت نمایش.
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        SettingLabel("حالت نمایش")

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ReaderDisplayMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = settings.displayMode == mode,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(displayMode = mode)
                                        )
                                    },
                                    label = {
                                        Text(
                                            when (mode) {
                                                ReaderDisplayMode.BOTH -> "هر دو"
                                                ReaderDisplayMode.ARABIC_ONLY -> "عربی"
                                                ReaderDisplayMode.PERSIAN_ONLY -> "فارسی"
                                            }
                                        )
                                    }
                                )
                            }
                        }
                    }

                    // جداکننده عمودی.
                    VerticalDivider(
                        modifier = Modifier
                            .height(64.dp)
                            .padding(horizontal = 8.dp),
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                    // نوع قلم.
                    Column(
                        modifier = Modifier.weight(1f)
                    ) {
                        SettingLabel("نوع قلم")

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(
                                "vazirmatn" to "وزیر",
                                "iran" to "ایران",
                                "shabnam" to "شبنم"
                            ).forEach { [font, label] ->
                                FilterChip(
                                    selected = settings.fontFamily == font,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(fontFamily = font)
                                        )
                                    },
                                    label = { Text(label) }
                                )
                            }
                        }
                    }
                }

                HorizontalDivider()

                // تنظیمات سریع متن عربی.
                // تنظیمات متن عربی و فارسی در دو ستون کنار هم.
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top
                ) {
                    // تنظیمات متن عربی.
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "متن عربی",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        SettingGroup(title = "ضخامت متن") {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                FilterChip(
                                    selected = settings.arabic.fontWeight == ReaderTextWeight.NORMAL,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(
                                                arabic = settings.arabic.copy(
                                                    fontWeight = ReaderTextWeight.NORMAL
                                                )
                                            )
                                        )
                                    },
                                    label = { Text("معمولی") }
                                )

                                FilterChip(
                                    selected = settings.arabic.fontWeight == ReaderTextWeight.BOLD,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(
                                                arabic = settings.arabic.copy(
                                                    fontWeight = ReaderTextWeight.BOLD
                                                )
                                            )
                                        )
                                    },
                                    label = { Text("ضخیم") }
                                )
                            }
                        }

                        SettingGroup(title = "اندازه: ${arabicSize.toInt()}") {
                            Slider(
                                state = arabicSizeSlider,
                                onValueChange = { value ->
                                    onSettingsChange(
                                        settings.copy(
                                            arabic = settings.arabic.copy(fontSize = value)
                                        )
                                    )
                                },
                                onValueChangeFinished = null
                            )
                        }

                        SettingGroup(
                            title = "ارتفاع خط: ${(arabicHeight * 10).toInt() / 10f}"
                        ) {
                            Slider(
                                state = arabicHeightSlider,
                                onValueChange = { value ->
                                    onSettingsChange(
                                        settings.copy(
                                            arabic = settings.arabic.copy(
                                                lineHeightMultiplier = value
                                            )
                                        )
                                    )
                                },
                                onValueChangeFinished = null
                            )
                        }
                    }

                    // جداکننده عمودی.
                    VerticalDivider(
                        modifier = Modifier
                            .height(290.dp)
                            .padding(horizontal = 8.dp),
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                    // تنظیمات متن فارسی.
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "متن فارسی",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        SettingGroup(title = "ضخامت متن") {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                FilterChip(
                                    selected = settings.persian.fontWeight == ReaderTextWeight.NORMAL,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(
                                                persian = settings.persian.copy(
                                                    fontWeight = ReaderTextWeight.NORMAL
                                                )
                                            )
                                        )
                                    },
                                    label = { Text("معمولی") }
                                )

                                FilterChip(
                                    selected = settings.persian.fontWeight == ReaderTextWeight.BOLD,
                                    onClick = {
                                        onSettingsChange(
                                            settings.copy(
                                                persian = settings.persian.copy(
                                                    fontWeight = ReaderTextWeight.BOLD
                                                )
                                            )
                                        )
                                    },
                                    label = { Text("ضخیم") }
                                )
                            }
                        }

                        SettingGroup(title = "اندازه: ${persianSize.toInt()}") {
                            Slider(
                                state = persianSizeSlider,
                                onValueChange = { value ->
                                    onSettingsChange(
                                        settings.copy(
                                            persian = settings.persian.copy(fontSize = value)
                                        )
                                    )
                                },
                                onValueChangeFinished = null
                            )
                        }

                        SettingGroup(
                            title = "ارتفاع خط: ${(persianHeight * 10).toInt() / 10f}"
                        ) {
                            Slider(
                                state = persianHeightSlider,
                                onValueChange = { value ->
                                    onSettingsChange(
                                        settings.copy(
                                            persian = settings.persian.copy(
                                                lineHeightMultiplier = value
                                            )
                                        )
                                    )
                                },
                                onValueChangeFinished = null
                            )
                        }
                    }
                }
            }
        }
    }
}

/**
 * نمایش تنظیمات مستقل اندازه، ضخامت، فاصله خطوط و رنگ متن.
 */
@Composable
fun TextStyleSettings(
    style: ReaderTextStyle,
    defaultSize: Float,
    onChange: (ReaderTextStyle) -> Unit
) {
    val safeFontSize = style.fontSize
        .takeIf { it in 12f..40f }
        ?: defaultSize.coerceIn(12f, 40f)

    val safeLineHeight = style.lineHeightMultiplier.coerceIn(1.2f, 3f)

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // تنظیم اندازه متن.
        Column {
            SettingLabel("اندازه متن: ${safeFontSize.toInt()}")

            val fontSizeSliderState = remember {
                SliderState(
                    value = safeFontSize,
                    trackRange = 12f..40f
                )
            }

            LaunchedEffect(safeFontSize) {
                fontSizeSliderState.value = safeFontSize
            }

            Slider(
                state = fontSizeSliderState,
                onValueChange = { value ->
                    onChange(style.copy(fontSize = value))
                },
                onValueChangeFinished = null
            )
        }

        // تنظیم ضخامت متن.
        SettingGroup(title = "ضخامت متن") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ReaderTextWeight.entries.forEach { weight ->
                    FilterChip(
                        selected = style.fontWeight == weight,
                        onClick = {
                            onChange(style.copy(fontWeight = weight))
                        },
                        label = {
                            Text(
                                when (weight) {
                                    ReaderTextWeight.DEFAULT -> "پیش‌ فرض"
                                    ReaderTextWeight.NORMAL -> "معمولی"
                                    ReaderTextWeight.MEDIUM -> "متوسط"
                                    ReaderTextWeight.SEMIBOLD -> "نیمه ‌ضخیم"
                                    ReaderTextWeight.BOLD -> "ضخیم"
                                }
                            )
                        }
                    )
                }
            }
        }

        // تنظیم فاصله خطوط.
        Column {
            SettingLabel(
                "فاصله خطوط: ${(safeLineHeight * 10).toInt() / 10f}"
            )

            val lineHeightSliderState = remember {
                SliderState(
                    value = safeLineHeight,
                    trackRange = 1.2f..3f
                )
            }

            LaunchedEffect(safeLineHeight) {
                lineHeightSliderState.value = safeLineHeight
            }

            Slider(
                state = lineHeightSliderState,
                onValueChange = { value ->
                    onChange(style.copy(lineHeightMultiplier = value))
                },
                onValueChangeFinished = null
            )
        }

        // انتخاب رنگ متن.
        SettingGroup(title = "رنگ متن ⟵") {
            ColorSelector(
                selectedColor = style.textColor,
                onColorSelected = {
                    onChange(style.copy(textColor = it))
                },
                allowDefault = true
            )
        }
    }
}


/**
 * نمایش انتخابگر رنگ با رنگ‌های آماده.
 */

@Composable
fun ColorSelector(
    selectedColor: String?,
    onColorSelected: (String?) -> Unit,
    allowDefault: Boolean
) {
    val scrollState = rememberScrollState()
    // دریافت رنگ‌ها از پالت اصلی برنامه
    val colors = listOf(
        ReaderPaper,
        ReaderWhite,
        ReaderWarmCream,
        ReaderSoftGreen,
        ReaderSoftBlue,
        ReaderSoftGray,
        ReaderSage,
        ReaderDarkGreen,
        ReaderLavender,
        ReaderRose,
        ReaderSand,
        ReaderMint,
        ReaderSky,
        ReaderPeach,
        ReaderSilver,
        ReaderOlive
    )

    // محاسبه رنگ انتخاب‌شده
    fun Color.toHexString(): String {
        return "#${toArgb().toUInt().toString(16).uppercase().takeLast(6).padStart(6, '0')}"
    }

    // کادر یکپارچه انتخاب رنگ
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(12.dp)
            .horizontalScroll(scrollState)
            .dragToHorizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // انتخاب رنگ پیش‌فرض
        if (allowDefault) {
            FilterChip(
                selected = selectedColor == null,
                onClick = {
                    onColorSelected(null)
                },
                label = {
                    Text("پیش‌فرض")
                }
            )
        }

        // نمایش رنگ‌های پالت
        colors.forEach { color ->
            val colorCode = color.toHexString()
            val isSelected = selectedColor.equals(colorCode, ignoreCase = true)

            Box(
                modifier = Modifier
                    .size(38.dp)
                    .border(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant
                        },
                        shape = CircleShape
                    )
                    .padding(3.dp)
                    .background(color, CircleShape)
                    .clickable {
                        onColorSelected(colorCode)
                    },
                contentAlignment = Alignment.Center
            ) {
                // علامت رنگ انتخاب‌شده
                if (isSelected) {
                    Text(
                        text = "✓",
                        color = if (color.luminance() > 0.5f) {
                            Color.Black
                        } else {
                            Color.White
                        },
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}


/**
 * نمایش عنوان گروه تنظیمات.
 */
@Composable
fun SettingGroup(
    title: String,
    content: @Composable () -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        SettingLabel(title)
        content()
    }
}

/**
 * نمایش عنوان یک گزینه تنظیمات.
 */
@Composable
private fun SettingLabel(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )
}