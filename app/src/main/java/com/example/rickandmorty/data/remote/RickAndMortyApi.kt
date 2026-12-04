package com.example.rickandmorty.data.remote

import com.example.rickandmorty.data.remote.dto.CharacterPageDto
import retrofit2.http.GET
import retrofit2.http.Query


interface RickAndMortyApi {
    @GET("character")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("name") name: String? = null,
        @Query("status") status: String? = null,
        @Query("species") species: String? = null
    ): CharacterPageDto

    companion object {
        const val BASE_URL = "https://rickandmortyapi.com/api/"
    }
}