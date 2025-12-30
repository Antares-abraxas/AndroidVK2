package com.example.android2.ui.theme

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.example.android2.R
import com.example.android2.data.local.GifEntity
import com.example.android2.viewmodel.GifViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GifScreen(
    viewModel: GifViewModel = hiltViewModel(),
    navController: NavController
) {
    val lazyPagingItems = viewModel.gifs.collectAsLazyPagingItems()

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalItemSpacing = 8.dp
    ) {
        items(lazyPagingItems.itemCount) { index ->
            val gif = lazyPagingItems[index] ?: return@items
            GifItem(gif = gif, navController = navController)
        }

        lazyPagingItems.apply {
            when {
                loadState.refresh is LoadState.Loading -> {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        LoadingIndicator(modifier = Modifier.fillMaxSize())
                    }
                }
                loadState.append is LoadState.Loading -> {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        LoadingIndicator(modifier = Modifier.fillMaxWidth().padding(16.dp))
                    }
                }
                loadState.refresh is LoadState.Error -> {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        ErrorItem(
                            message = stringResource(R.string.error_loading),
                            onRetry = { retry() }
                        )
                    }
                }
                loadState.append is LoadState.Error -> {
                    item(span = StaggeredGridItemSpan.FullLine) {
                        ErrorItem(
                            message = stringResource(R.string.error_loading_more),
                            onRetry = { retry() }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun GifItem(
    gif: GifEntity,
    navController: NavController
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            navController.navigate("detail/${gif.id}")
        }
    ) {
        AsyncImage(
            model = gif.url,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
private fun LoadingIndicator(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorItem(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = message, style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onRetry) {
            Text(stringResource(R.string.retry))
        }
    }
}