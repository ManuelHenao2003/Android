package com.example.dragonball.data.remote.api

import com.example.dragonball.data.remote.dto.CharacterApiResponse
import com.example.dragonball.data.remote.dto.CharacterDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CharacterApiService {

    @GET("characters")
    suspend fun getAllCharacters(
        @Query("limit") limit: Int = 100
    ): CharacterApiResponse

    @GET("characters")
    suspend fun getCharactersByName(
        @Query("name") name: String
    ): List<CharacterDto>
}
