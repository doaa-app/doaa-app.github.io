package doaa_app.github.io.presentation.favorites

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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.data.repository.FavoritesRepository
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.util.dragToVerticalScroll


/** نمایش فهرست محتواهای موردعلاقه. */
@Composable
fun FavoritesScreen(
    onOpenContent: (String, String, String) -> Unit,
    viewModel: ContentViewModel = koinViewModel()
) {
    val listState = rememberLazyListState()

    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    val favoritesRepository: FavoritesRepository = koinInject()
    val favoriteItems by favoritesRepository.favorites.collectAsState()

    // بارگذاری محتوای دسته‌بندی‌ها.
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    // ساخت نقشه محتوا برای دسترسی سریع بر اساس نوع و شناسه.
    val contentByKey = remember(contents) {
        contents
            .flatMap { category ->
                category.items.map { item ->
                    (category.type to item.id) to
                            Triple(category.type, item.id, item.title)
                }
            }
            .toMap()
    }

    // حفظ ترتیب ذخیره‌شده علاقه‌مندی‌ها؛ جدیدترین مورد در ابتدا.
    val favoriteContents = remember(contentByKey, favoriteItems) {
        favoriteItems.mapNotNull { favorite ->
            contentByKey[favorite.type to favorite.id]
        }
    }

    when {
        isLoading && contents.isEmpty() -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        favoriteContents.isEmpty() -> {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "هنوز محتوایی به علاقه‌مندی‌ها اضافه نکرده‌اید.",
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
                    items = favoriteContents,
                    key = { "${it.first}_${it.second}" }
                ) { favorite ->
                    val [type, id, title] = favorite

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOpenContent(type, id, title)
                            },
                        isFavorite = true,
                        onFavoriteClick = {
                            favoritesRepository.toggle(type, id)
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = title,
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

