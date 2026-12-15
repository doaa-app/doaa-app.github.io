
package doaa_app.github.io.presentation.util

import androidx.compose.foundation.gestures.ScrollableState
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.gestures.scrollBy
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.input.pointer.pointerInput
import kotlinx.coroutines.launch

/**
 * افزودن قابلیت کشیدن افقی با موس.
 */
fun Modifier.dragToHorizontalScroll(
    state: ScrollableState
): Modifier = composed {
    val scope = rememberCoroutineScope()

    pointerInput(state) {
        detectHorizontalDragGestures { change, dragAmount ->
            change.consume()

            scope.launch {
                state.scrollBy(dragAmount)
            }
        }
    }
}

/**
 * افزودن قابلیت کشیدن عمودی با موس.
 */
fun Modifier.dragToVerticalScroll(
    state: ScrollableState
): Modifier = composed {
    val scope = rememberCoroutineScope()

    pointerInput(state) {
        detectVerticalDragGestures { change, dragAmount ->
            change.consume()

            scope.launch {
                state.scrollBy(-dragAmount)
            }
        }
    }
}


