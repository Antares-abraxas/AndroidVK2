package com.example.android2.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "gifs")
data class GifEntity(
    @PrimaryKey val id: String,
    val url: String,
    val width: Int,
    val height: Int
) : android.os.Parcelable