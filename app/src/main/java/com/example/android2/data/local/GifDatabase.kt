package com.example.android2.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [GifEntity::class, RemoteKeys::class], version = 1, exportSchema = true)
abstract class GifDatabase : RoomDatabase() {
    abstract fun gifDao(): GifDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}