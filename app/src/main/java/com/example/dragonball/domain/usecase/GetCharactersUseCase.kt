package com.example.dragonball.domain.usecase

import com.example.dragonball.domain.model.Character
import com.example.dragonball.domain.repository.CharacterRepository
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(): List<Character> {
        return repository.getAllCharacters()
    }

    suspend operator fun invoke(name: String): List<Character> {
        return repository.getCharactersByName(name)
    }
}
