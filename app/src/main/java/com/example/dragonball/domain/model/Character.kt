package com.example.dragonball.domain.model

data class Character(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val image: String,
    val affiliation: String
)
