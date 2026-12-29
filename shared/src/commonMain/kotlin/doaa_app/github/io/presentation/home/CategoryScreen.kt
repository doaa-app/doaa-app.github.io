package doaa_app.github.io.presentation.home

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
import doaa_app.github.io.data.repository.ContentSearchEngine
import doaa_app.github.io.data.repository.FavoritesRepository
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.util.dragToVerticalScroll
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel

/**
 * نمایش محتواهای یک دسته‌بندی با قابلیت جست‌وجوی محدود به همان دسته.
 */

@Composable
fun CategoryScreen(
    type: String,
    searchQuery: String,
    onOpenContent: (String, String, String) -> Unit,
    viewModel: ContentViewModel = koinViewModel()
) {
    val listState = rememberLazyListState()
    // دریافت مخزن مشترک علاقه‌مندی‌ها
    val favoritesRepository: FavoritesRepository = koinInject()
    val favoriteItems by favoritesRepository.favorites.collectAsState()
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت دسته‌بندی‌ها در صورت نیاز.
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    val category = contents.firstOrNull { it.type == type }

    // ساخت موتور جست‌وجو با استفاده از محتوای بارگذاری‌شده.
    val searchEngine = remember(contents) {
        ContentSearchEngine(contents)
    }

// جست‌وجو فقط در دسته‌ی جاری.
    val searchResults = remember(searchEngine, searchQuery, type) {
        searchEngine.search(
            query = searchQuery,
            categoryType = type
        )
    }
    // بازگشت به ابتدای فهرست پس از پاک شدن جست‌وجو.
    LaunchedEffect(searchQuery) {
        if (searchQuery.isBlank()) {
            listState.scrollToItem(0)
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

        category == null -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (contents.isEmpty()) {
                        "محتوایی برای نمایش وجود ندارد."
                    } else {
                        "دسته‌بندی موردنظر پیدا نشد."
                    }
                )
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
                    .dragToVerticalScroll(listState),
                state = listState,
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                if (searchResults.isEmpty()) {
                    // نمایش پیام در صورت پیدا نشدن نتیجه.
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = if (searchQuery.isBlank()) {
                                    "محتوایی برای نمایش در این دسته وجود ندارد."
                                } else {
                                    "محتوایی با این عبارت در این دسته پیدا نشد."
                                }
                            )
                        }
                    }
                } else {
                    // نمایش نتایج جست‌وجو در دسته‌ی جاری.
                    items(
                        items = searchResults,
                        key = { "${it.type}_${it.itemId}" },
                        contentType = { "search_result" }
                    ) { result ->

                        val isFavorite = favoriteItems.any {
                            it.type == result.type && it.id == result.itemId
                        }

                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onOpenContent(
                                        result.type,
                                        result.itemId,
                                        result.itemTitle
                                    )
                                },
                            isFavorite = isFavorite,
                            onFavoriteClick = {
                                favoritesRepository.toggle(
                                    result.type,
                                    result.itemId
                                )
                            }
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // نمایش عنوان محتوا.
                                Text(
                                    text = result.itemTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.End,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                // نمایش متن عربی منطبق با جست‌وجو.
                                result.matchedText?.let { matchedText ->
                                    Text(
                                        text = matchedText,
                                        textAlign = TextAlign.Center,
                                        maxLines = 2,

                                    )
                                }
                            }
                        }
                    }
                }

            }
        }
    }
}