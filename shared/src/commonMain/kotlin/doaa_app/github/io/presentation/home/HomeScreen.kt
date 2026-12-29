package doaa_app.github.io.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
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
import androidx.compose.ui.text.buildAnnotatedString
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

// نمایش دسته‌بندی‌های اصلی کتابخانه
@Composable
fun HomeScreen(
    onOpenCategory: (String) -> Unit,
    onOpenContent: (String, String, String) -> Unit,
    searchQuery: String,
    viewModel: ContentViewModel = koinViewModel()
) {
    // دریافت وضعیت علاقه‌مندی‌ها.
    val favoritesRepository: FavoritesRepository = koinInject()
    val favoriteItems by favoritesRepository.favorites.collectAsState()
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val listState = rememberLazyListState()
    // دریافت دسته‌بندی‌ها هنگام ورود به صفحه.
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    // ساخت موتور جست‌وجو فقط هنگام تغییر محتواها.
    val searchEngine = remember(contents) {
        ContentSearchEngine(contents)
    }

// جست‌وجوی سراسری در عنوان و متن عربی.
    val searchResults = remember(searchEngine, searchQuery) {
        searchEngine.search(searchQuery)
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

        contents.isEmpty() -> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("محتوایی برای نمایش وجود ندارد.")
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
                if (searchQuery.isNotBlank()) {
                    // نمایش نتایج جست‌وجوی سراسری.
                    if (searchResults.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("محتوایی با این عنوان پیدا نشد.")
                            }
                        }
                    } else {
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
                                    Text(
                                        text = result.itemTitle,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,

                                    )

                                    Spacer(Modifier.height(5.dp))

                                    // نمایش متن عربی منطبق، در صورت وجود.
                                    result.matchedText?.let { matchedText ->
                                        Text(
                                            text = matchedText,
                                            textAlign = TextAlign.Center,
                                            maxLines = 2
                                        )
                                    }

                                    Spacer(Modifier.height(5.dp))
                                    // نمایش نام دسته‌بندی در نتایج Home.
                                    Text(
                                        text = buildAnnotatedString {
                                            append("دسته‌بندی: ")
                                            append(result.categoryTitle)
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        fontSize = 16.sp,
                                    )
                                }
                            }
                        }
                    }
                } else {

                    // نمایش دسته‌بندی‌ها در حالت عادی.
                    items(
                        items = contents,
                        key = { it.type }
                    ) { category ->
                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onOpenCategory(category.type)
                                }
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = category.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    textAlign = TextAlign.End,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                                Text(
                                    text = category.items
                                        .take(5)
                                        .joinToString("، ") { it.title },
                                    style = MaterialTheme.typography.bodySmall,
                                    fontSize = 14.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}