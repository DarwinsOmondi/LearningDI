package com.example.dilearning.data.remote

import retrofit2.http.GET

interface AlbumApi {
    @GET("albums")
    suspend fun getAlbums(): List<AlbumDTO>
}