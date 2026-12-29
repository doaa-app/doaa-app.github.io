package doaa_app.github.io.presentation.reader

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import doaa_app.github.io.core.storage.AppStorage
import org.koin.compose.koinInject

/**
 * نمایش شمارنده مستقل برای دعاها و ذکرهای دارای Tracker.
 */
@Composable
fun ReaderTracker(
    contentType: String,
    contentId: String,
    label: String
) {
    val storage = koinInject<AppStorage>()

    // ساخت کلید مستقل برای شمارنده هر محتوا.
    val storageKey = "reader_tracker_${contentType}_${contentId}"

    // بازیابی شمارش ذخیره‌شده یا شروع از صفر.
    var count by remember(storage, storageKey) {
        mutableIntStateOf(
            storage.getString(storageKey)
                ?.toIntOrNull()
                ?.coerceAtLeast(0)
                ?: 0
        )
    }

    // افزایش شمارنده و ذخیره مقدار جدید.
    fun incrementCount() {
        if (count < Int.MAX_VALUE) {
            count += 1
            storage.putString(storageKey, count.toString())
        }
    }

    // بازنشانی شمارنده و ذخیره مقدار صفر.
    fun resetCount() {
        count = 0
        storage.putString(storageKey, "0")
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.76f),
        border = BorderStroke(
            width = 1.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.32f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // نمایش توضیح شمارنده.
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            // نمایش تعداد فعلی.
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.primary
            )

            // دکمه‌های افزایش و بازنشانی.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = ::incrementCount,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("افزایش + ۱")
                }

                OutlinedButton(
                    onClick = ::resetCount,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("صفر کردن")
                }
            }
        }
    }
}