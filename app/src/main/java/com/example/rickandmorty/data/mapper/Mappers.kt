package com.example.rickandmorty.data.mapper

import com.example.rickandmorty.data.remote.dto.CharacterDto
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.domain.model.CharacterStatus

fun CharacterDto.toDomain() = Character(
    id = id,
    name = name,
    status = CharacterStatus.fromApi(status),
    species = species.orEmpty(),
    gender = gender.orEmpty(),
    imageUrl = image,
    origin = origin?.name.orEmpty(),
    location = location?.name.orEmpty(),
    // "https://rickandmortyapi.com/api/episode/28" -> 28
    episodeIds = episode.orEmpty().mapNotNull { it.substringAfterLast('/').toIntOrNull() }
)