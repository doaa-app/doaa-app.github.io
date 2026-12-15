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
 * نمایش پنل تنظیمات محیط مطالعه.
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
    val scrollState = rememberScrollState()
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
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "تنظیمات مطالعه",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    TextButton(
                        onClick = {
                            onSettingsChange(ReaderSettings())
                        }
                    ) {
                        Text("بازنشانی")
                    }
                }

                HorizontalDivider()

                // انتخاب حالت نمایش زبان‌ها.
                SettingGroup(title = "حالت نمایش") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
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

                // انتخاب خانواده فونت.
                SettingGroup(title = "نوع قلم") {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf(
                            "vazirmatn" to "وزیرمتن",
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

                HorizontalDivider()

                // تنظیمات متن عربی.
                Text(
                    text = "تنظیمات متن عربی",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                TextStyleSettings(
                    style = settings.arabic,
                    defaultSize = 24f,
                    onChange = {
                        onSettingsChange(settings.copy(arabic = it))
                    }
                )

                HorizontalDivider()

                // تنظیمات متن فارسی.
                Text(
                    text = "تنظیمات متن فارسی",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                TextStyleSettings(
                    style = settings.persian,
                    defaultSize = 18f,
                    onChange = {
                        onSettingsChange(settings.copy(persian = it))
                    }
                )

                HorizontalDivider()

                // انتخاب رنگ پس‌زمینه مطالعه.
                SettingGroup(title = "رنگ پس‌زمینه متن") {
                    ColorSelector(
                        selectedColor = settings.backgroundColor,
                        onColorSelected = {
                            onSettingsChange(
                                settings.copy(backgroundColor = it)
                            )
                        },
                        allowDefault = true
                    )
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
        SettingGroup(title = "رنگ متن") {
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
fun SettingLabel(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.bodyMedium,
        color = MaterialTheme.colorScheme.onSurface
    )
}