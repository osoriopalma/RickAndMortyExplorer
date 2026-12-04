package com.example.rickandmorty.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CharacterPageDto(
    //@SerializedName une el campo del JSON con la propiedad es el simil de la notacion @JsonProperty de Jackson en Spŕing
    @SerializedName("info")
    val info: PageInfoDto,
    @SerializedName("results")
    val results: List<CharacterDto>
)

data class PageInfoDto(
    @SerializedName("count")
    val count: Int,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("next")
    val next: String?,
    @SerializedName("prev")
    val prev: String?
)

data class CharacterDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("name")
    val name: String,
    @SerializedName("status")
    val status: String?,
    @SerializedName("species")
    val species: String?,
    @SerializedName("gender")
    val gender: String?,
    @SerializedName("origin")
    val origin: LocationRefDto?,
    @SerializedName("location")
    val location: LocationRefDto?,
    @SerializedName("image")
    val image: String,
    @SerializedName("episode")
    val episode: List<String>?
)

data class LocationRefDto(
    @SerializedName("name")
    val name: String?,
    @SerializedName("url")
    val url: String?
)