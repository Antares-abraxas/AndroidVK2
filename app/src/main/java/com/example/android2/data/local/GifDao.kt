package com.example.android2.data.local

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface GifDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(gifs: List<GifEntity>)

    @Query("SELECT * FROM gifs")
    fun pagingSource(): PagingSource<Int, GifEntity>

    @Query("DELETE FROM gifs")
    suspend fun clearGifs()

    @Query("SELECT * FROM gifs WHERE id = :id LIMIT 1")
    suspend fun getGifById(id: String): GifEntity?
}