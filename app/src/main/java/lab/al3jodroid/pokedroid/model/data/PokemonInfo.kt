package lab.al3jodroid.pokedroid.model.data

data class PokemonInfo(
    val id: Int,
    val name: String,
    val species: List<String>,
    val movements: List<String>,
    val urlImage: String
)

