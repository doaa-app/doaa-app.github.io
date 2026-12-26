package doaa_app.github.io.presentation.component.glass

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import doaa_app.github.io.core.theme.GlassBorder
import doaa_app.github.io.core.theme.GlassHighlight
import doaa_app.github.io.core.theme.GlassShape
import doaa_app.github.io.core.theme.GlassSurface

/**
 * کارت شیشه‌ای مشترک برای استفاده در صفحات برنامه
 */

@Composable
// کارت شیشه‌ای با پشتیبانی اختیاری از علاقه‌مندی.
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
            .padding(16.dp)
    ) {
        if (onFavoriteClick != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onFavoriteClick,
                    modifier = Modifier.size(40.dp)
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
                Spacer(modifier = Modifier.width(4.dp))
                Box(
                    modifier = Modifier.weight(1f)
                ) {
                    content()
                }

            }
        } else {
            content()
        }
    }
}