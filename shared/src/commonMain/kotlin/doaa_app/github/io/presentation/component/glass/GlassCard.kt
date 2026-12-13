package doaa_app.github.io.presentation.component.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.AbsoluteAlignment
import androidx.compose.ui.graphics.Color
import doaa_app.github.io.core.theme.GlassBorder
import doaa_app.github.io.core.theme.GlassHighlight
import doaa_app.github.io.core.theme.GlassShape
import doaa_app.github.io.core.theme.GlassSurface

/**
 * کارت شیشه‌ای مشترک برای استفاده در صفحات برنامه
 */

// کارت شیشه‌ای با قابلیت حذف رنگ پس‌زمینه
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    transparent: Boolean = false,
    isFavorite: Boolean = false,
    onFavoriteClick: (() -> Unit)? = null,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(GlassShape)
            .then(
                if (!transparent) {
                    Modifier.background(GlassSurface)
                } else {
                    Modifier
                }
            )
            .background(
                if (transparent) {
                    MaterialTheme.colorScheme.surface
                } else {
                    GlassSurface
                }
            )
            .then(
                if (!transparent) {
                    Modifier.background(
                        Brush.verticalGradient(
                            colors = listOf(
                                GlassHighlight,
                                Color.Transparent
                            )
                        )
                    )
                } else {
                    Modifier
                }
            )
            .border(
                width = 1.dp,
                color = GlassBorder,
                shape = GlassShape
            )
            .padding(16.dp),
        content = {
            content()

            if (onFavoriteClick != null) {
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier
                        .align(AbsoluteAlignment.CenterLeft)
                ) {
                    Icon(
                        imageVector = if (isFavorite) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Outlined.FavoriteBorder
                        },
                        contentDescription = if (isFavorite) {
                            "حذف از علاقه‌مندی‌ها"
                        } else {
                            "افزودن به علاقه‌مندی‌ها"
                        },
                        tint = if (isFavorite) {
                            Color.Red
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }
    )
}