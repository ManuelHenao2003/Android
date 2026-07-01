package com.example.dragonball.data.repository

import com.example.dragonball.data.mapper.toDomain
import com.example.dragonball.data.remote.api.CharacterApiService
import com.example.dragonball.domain.model.Character
import com.example.dragonball.domain.repository.CharacterRepository
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val api: CharacterApiService
) : CharacterRepository {

    override suspend fun getAllCharacters(): List<Character> {
        val response = api.getAllCharacters()
        return response.items.map { it.toDomain() }
    }

    override suspend fun getCharactersByName(name: String): List<Character> {
        val response = api.getCharactersByName(name)
        return response.map { it.toDomain() }
    }
}
