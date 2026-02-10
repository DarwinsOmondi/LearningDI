package com.example.dilearning.di

import com.example.dilearning.data.remote.AlbumApi
import com.example.dilearning.data.repository.AlbumRepositoryImp
import com.example.dilearning.doamin.repository.AlbumRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://jsonplaceholder.typicode.com/")
            .build()
    }

    @Provides
    @Singleton
    fun provideAlbumApi(retrofit: Retrofit): AlbumApi {
        return retrofit.create(AlbumApi::class.java)
    }

    @Provides
    @Singleton
    fun provideAlbumRepository(albumApi: AlbumApi): AlbumRepository {
        return AlbumRepositoryImp(albumApi)
    }

}