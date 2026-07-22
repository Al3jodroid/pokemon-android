package lab.al3jodroid.pokedroid.model.mapper

import lab.al3jodroid.pokedroid.model.data.PokemonInfo
import lab.al3jodroid.pokedroid.model.dto.PokemonDto

/**
 * Maps the [PokemonDto] data transfer object to the domain-level [PokemonInfo] model.
 *
 * @param imageUrl The resolved image URL for this Pokémon.
 * @return A new instance of [PokemonInfo] populated with the details from the DTO.
 */
fun PokemonDto.toDomainModel(imageUrl: String): PokemonInfo {
    return PokemonInfo(
            id = this.id ?: 0,
            name = this.name ?: "",
            // We navigate through the nested structure to extract only the type name
            species = this.types?.mapNotNull { it.type?.name } ?: emptyList(),
            // We extract only the name of each move
            movements = this.moves?.mapNotNull { it.move?.name } ?: emptyList(),
            urlImage = imageUrl
    )
}
