package doaa_app.github.io.presentation.component.glass

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.core.theme.GlassBorder
import doaa_app.github.io.core.theme.GlassHighlight
import doaa_app.github.io.core.theme.GlassShape
import doaa_app.github.io.core.theme.GlassSurface
import doaa_app.shared.generated.resources.Res
import doaa_app.shared.generated.resources.ic_arrow
import doaa_app.shared.generated.resources.ic_mosque
import doaa_app.shared.generated.resources.ic_remove
import doaa_app.shared.generated.resources.ic_reset
import doaa_app.shared.generated.resources.ic_settings
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import kotlin.time.Duration.Companion.milliseconds

/**
 * نوع صفحه برای تعیین آیکون‌های نوار بالا
 */
enum class GlassTopBarMode {
    ROOT,
    LIST,
    FAVORITES,
    HISTORY,
    SETTINGS,
    READER
}

/**
 * نوار بالای شیشه‌ای و عمومی برنامه
 */
// نوار بالای شیشه‌ای با آیکون اختصاصی هر صفحه.
@Composable
fun GlassTopBar(
    title: String,
    mode: GlassTopBarMode,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    showMosqueIcon: Boolean = false,
    onBackClick: () -> Unit = {},
    onThemeClick: () -> Unit = {},
    onReaderSettingsClick: () -> Unit = {},
    onRemoveClick: () -> Unit = {},
    onResetClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(GlassShape)
            .background(GlassSurface)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        GlassHighlight,
                        Color.Transparent
                    )
                )
            )
            .border(
                width = 1.dp,
                color = GlassBorder,
                shape = GlassShape
            )
            .padding(horizontal = 12.dp)
    ) {
        // عنوان صفحه و آیکون مسجد در مرکز نوار.
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 48.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showMosqueIcon) {
                Image(
                    painter = painterResource(Res.drawable.ic_mosque),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .size(24.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // آیکون بازگشت در صفحات داخلی.
        if (mode != GlassTopBarMode.ROOT) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .size(40.dp)
                    .clip(CircleShape)
                    .clickable(onClick = onBackClick),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(Res.drawable.ic_arrow),
                    contentDescription = "بازگشت",
                    modifier = Modifier.size(30.dp)
                )
            }
        }

        // آیکون سمت چپ متناسب با صفحه فعلی.
        when (mode) {
            GlassTopBarMode.ROOT -> {
                val solarRotation = rememberInfiniteTransition(
                    label = "SolarRotation"
                )

                val sunRotation by solarRotation.animateFloat(
                    initialValue = 0f,
                    targetValue = 360f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(
                            durationMillis = 12000,
                            easing = LinearEasing
                        ),
                        repeatMode = RepeatMode.Restart
                    ),
                    label = "SunRotation"
                )

                val moonRotation = remember {
                    Animatable(0f)
                }

                // مدیریت چرخش ماه و خورشید متناسب با تم.
                LaunchedEffect(isDarkTheme) {
                    if (!isDarkTheme) {
                        moonRotation.snapTo(0f)

                        while (true) {
                            delay(3000L.milliseconds)

                            moonRotation.animateTo(
                                targetValue = 360f,
                                animationSpec = tween(
                                    durationMillis = 1000,
                                    easing = LinearEasing
                                )
                            )

                            moonRotation.snapTo(0f)
                        }
                    } else {
                        moonRotation.snapTo(0f)
                    }
                }

                val rotation = if (isDarkTheme) {
                    sunRotation
                } else {
                    moonRotation.value
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onThemeClick),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isDarkTheme) "☀️" else "🌙",
                        fontSize = 20.sp,
                        modifier = Modifier.graphicsLayer {
                            rotationZ = rotation
                        },
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            GlassTopBarMode.LIST,
            GlassTopBarMode.READER -> {
                if (mode == GlassTopBarMode.READER) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .size(40.dp)
                            .clip(CircleShape)
                            .clickable(onClick = onReaderSettingsClick),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = painterResource(Res.drawable.ic_settings),
                            contentDescription = "تنظیمات مطالعه",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }

            GlassTopBarMode.FAVORITES,
            GlassTopBarMode.HISTORY -> {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onRemoveClick),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(Res.drawable.ic_remove),
                        contentDescription = "پاک کردن همه",
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            GlassTopBarMode.SETTINGS -> {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onResetClick),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(Res.drawable.ic_reset),
                        contentDescription = "بازنشانی تنظیمات",
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }
    }
}
/*
@Composable
fun GlassTopBar(
    title: String,
    mode: GlassTopBarMode,
    modifier: Modifier = Modifier,
    isDarkTheme: Boolean = false,
    showMosqueIcon: Boolean = false,
    onMenuClick: () -> Unit = {},
    onBackClick: () -> Unit = {},
    onThemeClick: () -> Unit = {},
    onReaderSettingsClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
            .clip(GlassShape)
            .background(GlassSurface)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        GlassHighlight,
                        Color.Transparent
                    )
                )
            )
            .border(
                width = 1.dp,
                color = GlassBorder,
                shape = GlassShape
            )
            .padding(horizontal = 12.dp)

    ) {
        // عنوان صفحه و آیکون مسجد در مرکز نوار
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 48.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showMosqueIcon) {
                Image(
                    painter = painterResource(Res.drawable.ic_mosque),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .size(24.dp)
                )
            }

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        // آیکون سمت راست در رابط کاربری فارسی
        Box(
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(40.dp)
                .clip(CircleShape)
                .clickable {
                    when (mode) {
                        GlassTopBarMode.ROOT -> onMenuClick()
                        GlassTopBarMode.LIST,
                        GlassTopBarMode.READER -> onBackClick()
                    }
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(
                    when (mode) {
                        GlassTopBarMode.ROOT -> Res.drawable.ic_menu
                        GlassTopBarMode.LIST,
                        GlassTopBarMode.READER -> Res.drawable.ic_arrow
                    }
                ),
                contentDescription = when (mode) {
                    GlassTopBarMode.ROOT -> "منو"
                    GlassTopBarMode.LIST,
                    GlassTopBarMode.READER -> "بازگشت"
                },
                modifier = Modifier.size(24.dp)
            )
        }

        // آیکون سمت چپ در رابط کاربری فارسی
        when (mode) {
            GlassTopBarMode.ROOT -> {
                val solarRotation = rememberInfiniteTransition(
                    label = "SolarRotation"
                )

                val sunRotation by solarRotation.animateFloat(
                    initialValue = 0f,
                    targetValue = 360f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(
                            durationMillis = 12000,
                            easing = LinearEasing
                        ),
                        repeatMode = RepeatMode.Restart
                    ),
                    label = "SunRotation"
                )

                val moonRotation = remember {
                    Animatable(0f)
                }

                LaunchedEffect(isDarkTheme) {
                    if (!isDarkTheme) {
                        moonRotation.snapTo(0f)

                        while (true) {
                            delay(3000L.milliseconds)

                            moonRotation.animateTo(
                                targetValue = 360f,
                                animationSpec = tween(
                                    durationMillis = 1000,
                                    easing = LinearEasing
                                )
                            )

                            moonRotation.snapTo(0f)
                        }
                    } else {
                        moonRotation.snapTo(0f)
                    }
                }

                val rotation = if (isDarkTheme) {
                    sunRotation
                } else {
                    moonRotation.value
                }

                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onThemeClick),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (isDarkTheme) "☀️" else "🌙",
                        fontSize = 20.sp,
                        modifier = Modifier.graphicsLayer {
                            rotationZ = rotation
                        },
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }

            GlassTopBarMode.LIST -> Unit

            GlassTopBarMode.READER -> {
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onReaderSettingsClick),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(Res.drawable.ic_settings),
                        contentDescription = "تنظیمات مطالعه",
                        modifier = Modifier.size(30.dp)
                    )
                }
            }
        }
    }
}*/
