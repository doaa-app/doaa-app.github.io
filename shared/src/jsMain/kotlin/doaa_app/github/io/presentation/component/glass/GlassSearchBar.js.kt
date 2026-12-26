// پیاده‌سازی نوار جست‌وجو با ورودی HTML برای خروجی WebAssembly.
package doaa_app.github.io.presentation.component.glass

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.HtmlElementView
import doaa_app.github.io.core.theme.GlassBorder
import doaa_app.github.io.core.theme.GlassHighlight
import doaa_app.github.io.core.theme.GlassShape
import doaa_app.github.io.core.theme.GlassSurface
import doaa_app.shared.generated.resources.Res
import doaa_app.shared.generated.resources.ic_search
import kotlinx.browser.document
import org.jetbrains.compose.resources.painterResource
import org.w3c.dom.HTMLInputElement


// نمایش ورودی HTML واقعی با حفظ پس‌زمینه گلس.
// نمایش ورودی HTML واقعی با حفظ ظاهر گلس و رنگ متن متناسب با تم.
@Composable
actual fun GlassSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier,
    placeholder: String
) {
    // نگهداری آخرین تابع تغییر متن.
    val latestOnQueryChange = rememberUpdatedState(onQueryChange)

    // دریافت رنگ متن از تم فعال برنامه.
    val textColor = MaterialTheme.colorScheme.onSurface.toArgb()
    val textColorCss = buildString {
        append("#")
        append((textColor and 0xFFFFFF).toString(16).padStart(6, '0'))
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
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
    ) {

        // ایجاد ورودی واقعی HTML در لایه وب.
        HtmlElementView(
            factory = {
                (document.createElement("input") as HTMLInputElement).apply {
                    type = "text"
                    setAttribute("placeholder", placeholder)
                    setAttribute("autocomplete", "off")
                    setAttribute("dir", "rtl")

                    style.cssText = """
                        display: block;
                        width: 100%;
                        height: 100%;
                        box-sizing: border-box;
                        padding-inline-start: 48px;
                        padding-inline-end: 12px;
                        border: none;
                        outline: none;
                        background: transparent;
                        direction: rtl;
                        text-align: right;
                        font-family: inherit;
                        font-size: 16px;
                        font-weight: 400;
                        color: $textColorCss;
                        caret-color: #176B55;
                        -webkit-appearance: none;
                        appearance: none;
                        user-select: text;
                        -webkit-user-select: text;
                    """.trimIndent()

                    // انتقال متن تایپ‌شده به وضعیت مشترک جست‌وجو.
                    addEventListener("input") {
                        latestOnQueryChange.value(this.value)
                    }
                }
            },
            modifier = Modifier.fillMaxSize(),
            update = { input ->
                if (input.value != query) {
                    input.value = query
                }

                input.setAttribute("placeholder", placeholder)
                input.style.color = textColorCss
            }
        )

        // نمایش آیکون جست‌وجو در سمت راست ورودی.
        Image(
            painter = painterResource(Res.drawable.ic_search),
            contentDescription = "جست‌وجو",
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 8.dp)
                .size(30.dp)
        )
    }
}