package com.example.dragonball.data.remote.dto

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CharacterDto(
    @Json(name = "id") val id: Int,
    @Json(name = "name") val name: String,
    @Json(name = "ki") val ki: String,
    @Json(name = "maxKi") val maxKi: String,
    @Json(name = "race") val race: String,
    @Json(name = "gender") val gender: String,
    @Json(name = "description") val description: String,
    @Json(name = "image") val image: String,
    @Json(name = "affiliation") val affiliation: String
)
