package com.example.rickandmorty.domain.model

data class Character(
    val id: Int,
    val name: String,
    val status: CharacterStatus,
    val species: String,
    val gender: String,
    val imageUrl: String,
    val origin: String,
    val location: String,
    val episodeIds: List<Int> = emptyList()
)

enum class CharacterStatus(val apiValue: String, val label: String){
    ALIVE("alive", "Vivo"),
    DEAD("dead", "Muerto"),
    UNKNOWN("unknown", "Desconocido");

    //Todo lo declarado aquí dentro, pertenece a la clase simil al static de Java.
    companion object{
        fun fromApi(value: String?): CharacterStatus {
            return entries.firstOrNull { it.apiValue.equals(value, ignoreCase = true) } ?: UNKNOWN
        }
    }
}

    data class CharacterFilter(
        val name: String = "",
        val status: CharacterStatus? = null,
        val species: String? = null
    )