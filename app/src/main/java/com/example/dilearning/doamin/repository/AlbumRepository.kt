package com.example.dilearning.doamin.repository

import com.example.dilearning.doamin.model.Album

interface AlbumRepository {
    suspend fun getAlbums(): List<Album>
}