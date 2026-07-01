package com.example.dragonball.domain.repository

import com.example.dragonball.domain.model.Character

interface CharacterRepository {
    suspend fun getAllCharacters(): List<Character>
    suspend fun getCharactersByName(name: String): List<Character>
}
