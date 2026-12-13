package doaa_app.github.io.presentation.component.glass

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import doaa_app.github.io.core.theme.GlassBorder
import doaa_app.github.io.core.theme.GlassHighlight
import doaa_app.github.io.core.theme.GlassShape
import doaa_app.github.io.core.theme.GlassSurface
import doaa_app.shared.generated.resources.Res
import doaa_app.shared.generated.resources.ic_search
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.text.input.ImeAction

// نوار جست‌وجوی شیشه‌ای
@Composable
fun GlassSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "جست‌وجو در دعا ها..."
) {
    // دسترسی به کنترل فوکوس و صفحه‌کلید.
    val focusManager = LocalFocusManager.current
    val keyboardController = LocalSoftwareKeyboardController.current

    // بستن صفحه‌کلید و حذف فوکوس.
    fun closeKeyboard() {
        focusManager.clearFocus()
        keyboardController?.hide()
    }
    CompositionLocalProvider(
        LocalLayoutDirection provides LayoutDirection.Rtl
    ) {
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
            OutlinedTextField(
                value = query,
                onValueChange = onQueryChange,
                modifier = Modifier
                    .fillMaxSize(),
                singleLine = true,
                shape = GlassShape,
                textStyle = MaterialTheme.typography.bodyMedium.copy(
                    textAlign = TextAlign.Right
                ),
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = {
                        closeKeyboard()
                    }
                ),
                placeholder = {
                    Text(
                        text = placeholder,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Right,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.55f)
                    )
                },
                leadingIcon = {
                    Image(
                        painter = painterResource(Res.drawable.ic_search),
                        contentDescription = "جست‌وجو",
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .clickable {
                                closeKeyboard()
                            }
                            .size(30.dp)
                    )
                },

                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedBorderColor = Color.Transparent,
                    unfocusedBorderColor = Color.Transparent,
                    cursorColor = MaterialTheme.colorScheme.primary,
                    focusedPlaceholderColor = Color.Transparent,
                    unfocusedPlaceholderColor = Color.Transparent
                )
            )
        }
    }
}