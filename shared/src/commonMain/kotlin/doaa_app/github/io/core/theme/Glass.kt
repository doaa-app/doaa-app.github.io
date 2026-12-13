package doaa_app.github.io.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

// شکل مشترک گوشه‌های اجزای شیشه‌ای
internal val GlassShape = RoundedCornerShape(20.dp)

// رنگ نیمه‌شفاف سطح شیشه‌ای
internal val GlassSurface: Color
    @Composable
    get() = MaterialTheme.colorScheme.surface.copy(alpha = 0.76f)

// رنگ حاشیهٔ ظریف شیشه
internal val GlassBorder: Color
    @Composable
    get() = MaterialTheme.colorScheme.outline.copy(alpha = 0.32f)

// رنگ انعکاس نور روی سطح شیشه
internal val GlassHighlight: Color
    @Composable
    get() = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f)