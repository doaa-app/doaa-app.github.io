package doaa_app.github.io.presentation.component.glass

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import doaa_app.shared.generated.resources.Res
import doaa_app.shared.generated.resources.ic_favorit
import doaa_app.shared.generated.resources.ic_home
import doaa_app.shared.generated.resources.ic_mosque
import doaa_app.shared.generated.resources.ic_settings
import doaa_app.shared.generated.resources.ic_time
import org.jetbrains.compose.resources.painterResource

// گزینه‌های نوار پایینی
enum class BottomBarItem {
    HOME,
    FAVORITES,
    RECENT,
    SETTINGS
}

// نوار پایینی شیشه‌ای برنامه
@Composable
fun GlassBottomBar(
    selectedItem: BottomBarItem,
    onItemSelected: (BottomBarItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        Triple(BottomBarItem.SETTINGS, "تنظیمات", Res.drawable.ic_settings),
        Triple(BottomBarItem.RECENT, "بازدید اخیر", Res.drawable.ic_time),
        Triple(BottomBarItem.FAVORITES, "علاقه‌ مندی", Res.drawable.ic_favorit),
        Triple(BottomBarItem.HOME, "خانه", Res.drawable.ic_mosque)
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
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
            ),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { [item, title, icon] ->
            val selected = selectedItem == item

            val contentColor = if (selected) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .clickable {
                        onItemSelected(item)
                    }
                    .padding(vertical = 5.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(icon),
                    contentDescription = title,
                    modifier = Modifier.size(25.dp),
                )

                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = contentColor,
                    maxLines = 1
                )
            }
        }
    }
}