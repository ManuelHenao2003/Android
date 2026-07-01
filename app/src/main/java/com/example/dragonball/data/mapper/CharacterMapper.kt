package com.example.dragonball.data.mapper

import com.example.dragonball.data.remote.dto.CharacterDto
import com.example.dragonball.domain.model.Character

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        ki = ki,
        maxKi = maxKi,
        race = race,
        gender = gender,
        image = image,
        affiliation = affiliation
    )
}
