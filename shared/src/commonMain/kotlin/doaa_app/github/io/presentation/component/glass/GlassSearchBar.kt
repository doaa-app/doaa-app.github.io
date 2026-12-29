package doaa_app.github.io.presentation.component.glass

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


// نمایش نوار جست‌وجو متناسب با پلتفرم.
@Composable
expect fun GlassSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "جست‌وجو در دعا ها..."
)