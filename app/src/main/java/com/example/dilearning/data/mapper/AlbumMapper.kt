package com.example.dilearning.data.mapper

import com.example.dilearning.data.remote.AlbumDTO
import com.example.dilearning.doamin.model.Album


fun AlbumDTO.toDomain(): Album {
    return Album(
        artist = artist,
        title = title,
        url = url,
        thumbnailUrl = thumbnailUrl
    )
}