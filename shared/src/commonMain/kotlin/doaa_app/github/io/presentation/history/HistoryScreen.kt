package doaa_app.github.io.presentation.history

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.koin.compose.koinInject
import doaa_app.github.io.data.repository.HistoryRepository
import doaa_app.github.io.data.repository.FavoritesRepository
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.util.dragToVerticalScroll

/**
 * نمایش فهرست آخرین محتواهای مشاهده‌شده.
 */
@Composable
fun HistoryScreen(
    onOpenContent: (String, String, String) -> Unit
) {
    val listState = rememberLazyListState()
    val historyRepository: HistoryRepository = koinInject()
    val favoritesRepository: FavoritesRepository = koinInject()

    val historyItems by historyRepository.history.collectAsState()
    val favoriteItems by favoritesRepository.favorites.collectAsState()

    when {
        historyItems.isEmpty() -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "هنوز محتوایی مشاهده نکرده‌اید.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .dragToVerticalScroll(listState),
                state = listState,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = historyItems,
                    key = { "${it.type}_${it.id}" }
                ) { item ->

                    val isFavorite = favoriteItems.any {
                        it.type == item.type && it.id == item.id
                    }

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOpenContent(
                                    item.type,
                                    item.id,
                                    item.title
                                )
                            },
                        isFavorite = isFavorite,
                        onFavoriteClick = {
                            favoritesRepository.toggle(
                                item.type,
                                item.id
                            )
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
                                textAlign = TextAlign.End,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}