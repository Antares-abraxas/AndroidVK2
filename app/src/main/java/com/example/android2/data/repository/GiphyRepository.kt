package com.example.android2.data.repository

import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.android2.data.local.GifDatabase
import com.example.android2.data.local.GifEntity
import com.example.android2.data.paging.GiphyRemoteMediator
import com.example.android2.data.remote.GiphyApi
import kotlinx.coroutines.flow.Flow

class GiphyRepository(
    private val api: GiphyApi,
    private val database: GifDatabase
) {

    @OptIn(ExperimentalPagingApi::class)
    fun getGifStream(): Flow<PagingData<GifEntity>> {
        val pagingSourceFactory = { database.gifDao().pagingSource() }

        return Pager(
            config = PagingConfig(pageSize = GiphyRemoteMediator.PAGE_SIZE, enablePlaceholders = false),
            remoteMediator = GiphyRemoteMediator(
                api = api,
                database = database
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow
    }

    suspend fun getGifById(id: String): GifEntity? {
        return database.gifDao().getGifById(id)
    }
}