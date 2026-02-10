package com.example.dilearning.doamin.usecase

import com.example.dilearning.doamin.model.Album
import com.example.dilearning.doamin.repository.AlbumRepository
import jakarta.inject.Inject

class AlbumUseCase @Inject constructor(
    private val albumRepository: AlbumRepository
) {
    suspend operator fun invoke(): List<Album> {
        return albumRepository.getAlbums()

    }
}