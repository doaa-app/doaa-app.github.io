package doaa_app.github.io.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import doaa_app.github.io.presentation.component.glass.GlassCard
import doaa_app.github.io.presentation.util.matchesSearchQuery
import doaa_app.github.io.presentation.viewmodel.ContentViewModel
import org.koin.compose.viewmodel.koinViewModel

// نمایش دسته‌بندی‌های اصلی کتابخانه
@Composable
fun HomeScreen(
    onOpenCategory: (String) -> Unit,
    onOpenContent: (String, String, String) -> Unit,
    searchQuery: String,
    viewModel: ContentViewModel = koinViewModel()
) {
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت دسته‌بندی‌ها هنگام ورود به صفحه.
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    // فیلترکردن تمام محتواها بر اساس عنوان.
    val searchResults = remember(contents, searchQuery) {
        contents.flatMap { category ->
            category.items
                .filter { item ->
                    matchesSearchQuery(item.title, searchQuery)
                }
                .map { item ->
                    Triple(category.type, item.id, item.title)
                }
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
                modifier = Modifier.fillMaxSize(),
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
                            key = { it.first + "_" + it.second }
                        ) { result ->
                            GlassCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onOpenContent(
                                            result.first,
                                            result.second,
                                            result.third
                                        )
                                    }
                            ) {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = result.third,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        color = MaterialTheme.colorScheme.onSurface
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
/*
@Composable
fun HomeScreen(
    onOpenCategory: (String) -> Unit,
    onOpenContent: (String, String, String) -> Unit,
    searchQuery: String,
    viewModel: ContentViewModel = koinViewModel()
) {
    val contents by viewModel.contents.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()

    // دریافت دسته‌بندی‌ها هنگام ورود به صفحه
    LaunchedEffect(Unit) {
        viewModel.loadContents()
    }

    when {
        isLoading && contents.isEmpty() -> {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        contents.isEmpty() -> {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("محتوایی برای نمایش وجود ندارد.")
            }
        }


        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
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
}*/
