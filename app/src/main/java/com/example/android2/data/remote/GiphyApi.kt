package com.example.android2.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface GiphyApi {

    @GET("v1/gifs/trending")
    suspend fun getTrending(
        @Query("api_key") apiKey: String = API_KEY,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): GiphyResponse

    companion object {
        const val BASE_URL = "https://api.giphy.com/"
        const val API_KEY = "Z9JsYHvix32RW5kcrURqZvlTmkVVfP0j"
    }
}