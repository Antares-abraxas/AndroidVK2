package com.example.android2.data.remote

data class GiphyResponse(
    val data: List<GifData>,
    val pagination: Pagination,
    val meta: Meta
)

data class GifData(
    val id: String,
    val images: Images
)

data class Images(
    val original: Original
)

data class Original(
    val url: String,
    val width: String,
    val height: String
)

data class Pagination(
    val total_count: Int,
    val count: Int,
    val offset: Int
)

data class Meta(
    val status: Int,
    val msg: String,
    val response_id: String
)