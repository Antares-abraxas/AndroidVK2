package com.example.android2.ui.theme

import android.annotation.SuppressLint
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.example.android2.R
import com.example.android2.data.local.GifEntity
import com.example.android2.viewmodel.GifViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun GifScreen(viewModel: GifViewModel = hiltViewModel()) {
    val lazyPagingItems = viewModel.gifs.collectAsLazyPagingItems()
    val context = LocalContext.current
    val notificationManager = remember { context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager }

    LazyVerticalStaggeredGrid(
        columns = StaggeredGridCells.Fixed(2),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalItemSpacing = 8.dp
    ) {
        items(lazyPagingItems.itemCount) { index ->
            val gif = lazyPagingItems[index] ?: return@items
            GifItem(gif = gif, index = index, context = context, notificationManager = notificationManager)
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
    index: Int,
    context: Context,
    notificationManager: NotificationManager
) {
    val title = stringResource(R.string.gif_notification_title)
    val text = stringResource(R.string.gif_notification_text, index + 1)

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(
                        context,
                        android.Manifest.permission.POST_NOTIFICATIONS
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    sendNotification(context, notificationManager, index, title, text)
                }
            } else {
                sendNotification(context, notificationManager, index, title, text)
            }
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

@SuppressLint("NotificationPermission")
@Suppress("MissingPermission")
private fun sendNotification(
    context: Context,
    notificationManager: NotificationManager,
    index: Int,
    title: String,
    text: String
) {
    val notification = NotificationCompat.Builder(context, "gif_channel")
        .setSmallIcon(R.drawable.ic_launcher_foreground)
        .setContentTitle(title)
        .setContentText(text)
        .setPriority(NotificationCompat.PRIORITY_DEFAULT)
        .build()
    notificationManager.notify(index, notification)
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