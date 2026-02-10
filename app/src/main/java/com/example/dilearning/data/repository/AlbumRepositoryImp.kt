package com.example.dilearning.data.repository

import com.example.dilearning.data.mapper.toDomain
import com.example.dilearning.data.remote.AlbumApi
import com.example.dilearning.doamin.model.Album
import com.example.dilearning.doamin.repository.AlbumRepository
import javax.inject.Inject

class AlbumRepositoryImp @Inject constructor(
    private val albumApi: AlbumApi
) : AlbumRepository {
    override suspend fun getAlbums(): List<Album> {
        return albumApi.getAlbums().map { it.toDomain() }
    }
}