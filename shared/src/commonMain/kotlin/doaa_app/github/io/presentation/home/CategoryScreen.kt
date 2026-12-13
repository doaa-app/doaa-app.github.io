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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.util.matchesSearchQuery
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.compose.viewmodel.koinViewModel

// نمایش محتواهای یک دسته‌بندی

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
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت دسته‌بندی‌ها در صورت نیاز.
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    val category = contents.firstOrNull { it.type == type }

    // فیلترکردن آیتم‌های همین دسته بر اساس عنوان.
    val searchResults = remember(category, searchQuery) {
        category?.items?.filter { item ->
            matchesSearchQuery(item.title, searchQuery)
        }.orEmpty()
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
                modifier = Modifier.fillMaxSize(),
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
                                    "محتوایی با این عنوان در این دسته پیدا نشد."
                                }
                            )
                        }
                    }
                } else {
                    // نمایش آیتم‌های دسته‌بندی یا نتایج جست‌وجو.
                    items(
                        items = searchResults,
                        key = { it.id }
                    ) { item ->
                        var isFavorite by remember(item.id) {
                            mutableStateOf(false)
                        }

                        GlassCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onOpenContent(type, item.id, item.title)
                                },
                            isFavorite = isFavorite,
                            onFavoriteClick = {
                                isFavorite = !isFavorite
                            }
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.titleMedium,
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
}

/*
@Composable
fun CategoryScreen(
    type: String,
    searchQuery: String,
    onOpenContent: (String, String, String) -> Unit,
    viewModel: ContentViewModel = koinViewModel()
) {
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت دسته‌بندی‌ها در صورت نیاز
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    val category = contents.firstOrNull { it.type == type }

    when {
        isLoading && contents.isEmpty() -> {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        category == null -> {
            androidx.compose.foundation.layout.Box(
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
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = category.items,
                    key = { it.id }
                ) { item ->

                    var isFavorite by remember(item.id) {
                        mutableStateOf(false)
                    }

                    GlassCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOpenContent(type, item.id, item.title)
                            },
                        isFavorite = isFavorite,
                        onFavoriteClick = {
                            isFavorite = !isFavorite
                        }
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = item.title,
                                style = MaterialTheme.typography.titleMedium,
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
}*/
