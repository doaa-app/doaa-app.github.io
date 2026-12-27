package doaa_app.github.io.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.core.theme.DarkPalettes
import doaa_app.github.io.core.theme.DefaultDarkPaletteId
import doaa_app.github.io.core.theme.DefaultLightPaletteId
import doaa_app.github.io.core.theme.LightPalettes
import doaa_app.github.io.data.model.ReaderDisplayMode
import doaa_app.github.io.data.model.ReaderSettings
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.reader.ColorSelector
import doaa_app.github.io.presentation.reader.SettingGroup
import doaa_app.github.io.presentation.reader.TextStyleSettings
import doaa_app.github.io.presentation.reader.parseReaderColor
import doaa_app.github.io.presentation.reader.readerFontFamily
import doaa_app.github.io.presentation.reader.toComposeFontWeight
import doaa_app.github.io.presentation.util.dragToVerticalScroll

/*
 * نمایش تنظیمات مطالعه و مدیریت پالت‌های رنگی برنامه
 */
@Composable
fun SettingsScreen(
    readerSettings: ReaderSettings,
    onReaderSettingsChange: (ReaderSettings) -> Unit,
    isDarkTheme: Boolean,
    lightPaletteId: String,
    darkPaletteId: String,
    onLightPaletteChange: (String) -> Unit,
    onDarkPaletteChange: (String) -> Unit
) {
    val settingsScrollState = rememberScrollState()

    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 16.dp, end = 16.dp, top = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // پیش‌نمایش متن عربی و ترجمه فارسی
            SettingGroup(title = "پیش‌ نمایش متن") {
                GlassCard(transparent = true) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = readerSettings.backgroundColor
                                    ?.let(::parseReaderColor)
                                    ?: MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (readerSettings.displayMode != ReaderDisplayMode.PERSIAN_ONLY) {
                            Text(
                                text = "اللَّهُمَّ اجْعَلْ قَلْبِي مُطْمَئِنًّا بِذِكْرِكَ",
                                modifier = Modifier.fillMaxWidth(),
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = readerFontFamily(readerSettings.fontFamily),
                                    fontSize = readerSettings.arabic.fontSize.sp,
                                    fontWeight = readerSettings.arabic.fontWeight
                                        .toComposeFontWeight()
                                        ?: MaterialTheme.typography.titleLarge.fontWeight,
                                    lineHeight = (
                                            readerSettings.arabic.fontSize *
                                                    readerSettings.arabic.lineHeightMultiplier
                                            ).sp
                                ),
                                textAlign = TextAlign.Center,
                                color = readerSettings.arabic.textColor
                                    ?.let(::parseReaderColor)
                                    ?: MaterialTheme.colorScheme.onSurface
                            )
                        }

                        if (readerSettings.displayMode == ReaderDisplayMode.BOTH) {
                            HorizontalDivider()
                        }

                        if (readerSettings.displayMode != ReaderDisplayMode.ARABIC_ONLY) {
                            Text(
                                text = "خدایا، دلم را با یاد خود آرام و مطمئن قرار بده.",
                                modifier = Modifier.fillMaxWidth(),
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontFamily = readerFontFamily(readerSettings.fontFamily),
                                    fontSize = readerSettings.persian.fontSize.sp,
                                    fontWeight = readerSettings.persian.fontWeight
                                        .toComposeFontWeight()
                                        ?: MaterialTheme.typography.bodyLarge.fontWeight,
                                    lineHeight = (
                                            readerSettings.persian.fontSize *
                                                    readerSettings.persian.lineHeightMultiplier
                                            ).sp
                                ),
                                textAlign = TextAlign.Center,
                                color = readerSettings.persian.textColor
                                    ?.let(::parseReaderColor)
                                    ?: MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // محتوای قابل پیمایش تنظیمات
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(settingsScrollState)
                    .dragToVerticalScroll(settingsScrollState),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // انتخاب پالت‌های رنگی برنامه
                // انتخاب پالت رنگی متناسب با تم فعال
                GlassCard {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "رنگ‌بندی برنامه",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            Text(
                                text = if (isDarkTheme) "تم تاریک" else "تم روشن",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        HorizontalDivider()

                        if (isDarkTheme) {

                            // انتخاب پالت تاریک
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                DarkPalettes.forEach { palette ->
                                    FilterChip(
                                        selected = darkPaletteId == palette.id,
                                        onClick = {
                                            onDarkPaletteChange(palette.id)
                                        },
                                        label = {
                                            Text(palette.name)
                                        }
                                    )
                                }
                            }

                            // بازگردانی پالت تاریک به حالت اولیه
                            TextButton(
                                onClick = {
                                    onDarkPaletteChange(DefaultDarkPaletteId)
                                }
                            ) {
                                Text("بازگشت به پیش‌فرض")
                            }

                        } else {

                            // انتخاب پالت روشن
                            FlowRow(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                LightPalettes.forEach { palette ->
                                    FilterChip(
                                        selected = lightPaletteId == palette.id,
                                        onClick = {
                                            onLightPaletteChange(palette.id)
                                        },
                                        label = {
                                            Text(palette.name)
                                        }
                                    )
                                }
                            }

                            // بازگردانی پالت روشن به حالت اولیه
                            TextButton(
                                onClick = {
                                    onLightPaletteChange(DefaultLightPaletteId)
                                }
                            ) {
                                Text("بازگشت به پیش‌فرض")
                            }
                        }
                    }
                }

                // تنظیمات مطالعه
                GlassCard {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "تنظیمات مطالعه",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            TextButton(
                                onClick = {
                                    onReaderSettingsChange(ReaderSettings())
                                }
                            ) {
                                Text("بازنشانی")
                            }
                        }

                        HorizontalDivider()

                        // انتخاب حالت نمایش زبان‌ها
                        SettingGroup(title = "حالت نمایش") {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ReaderDisplayMode.entries.forEach { mode ->
                                    FilterChip(
                                        selected = readerSettings.displayMode == mode,
                                        onClick = {
                                            onReaderSettingsChange(
                                                readerSettings.copy(displayMode = mode)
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

                        // انتخاب خانواده فونت
                        SettingGroup(title = "نوع قلم") {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(
                                    "vazirmatn" to "وزیرمتن",
                                    "iran" to "ایران",
                                    "shabnam" to "شبنم"
                                ).forEach { option ->
                                    FilterChip(
                                        selected = readerSettings.fontFamily == option.first,
                                        onClick = {
                                            onReaderSettingsChange(
                                                readerSettings.copy(fontFamily = option.first)
                                            )
                                        },
                                        label = {
                                            Text(option.second)
                                        }
                                    )
                                }
                            }
                        }

                        HorizontalDivider()

                        // تنظیمات متن عربی
                        Text(
                            text = "تنظیمات متن عربی",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        TextStyleSettings(
                            style = readerSettings.arabic,
                            defaultSize = 24f,
                            onChange = {
                                onReaderSettingsChange(
                                    readerSettings.copy(arabic = it)
                                )
                            }
                        )

                        HorizontalDivider()

                        // تنظیمات متن فارسی
                        Text(
                            text = "تنظیمات متن فارسی",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        TextStyleSettings(
                            style = readerSettings.persian,
                            defaultSize = 18f,
                            onChange = {
                                onReaderSettingsChange(
                                    readerSettings.copy(persian = it)
                                )
                            }
                        )

                        HorizontalDivider()

                        // انتخاب رنگ پس‌زمینه مطالعه
                        SettingGroup(title = "رنگ پس‌زمینه متن ⟵") {
                            ColorSelector(
                                selectedColor = readerSettings.backgroundColor,
                                onColorSelected = {
                                    onReaderSettingsChange(
                                        readerSettings.copy(backgroundColor = it)
                                    )
                                },
                                allowDefault = true
                            )
                        }
                    }
                }
            }
        }
    }
}