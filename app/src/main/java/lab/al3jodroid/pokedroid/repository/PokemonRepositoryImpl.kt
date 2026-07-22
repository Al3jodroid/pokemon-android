package lab.al3jodroid.pokedroid.repository

import lab.al3jodroid.pokedroid.client.api.PokemonApi
import lab.al3jodroid.pokedroid.model.data.PokemonInfo
import lab.al3jodroid.pokedroid.model.mapper.toDomainModel

/**
 * The concrete implementation of our repository.
 * It strictly handles data retrieval and mapping, without knowing about higher-level use cases.
 */
class PokemonRepositoryImpl(
    private val pokemonApi: PokemonApi
) : PokemonRepository {

    /**
     * Retrieves a Pokémon based on the id
     * @param pokemonId the id of the Pokémon to search
     * @return a [PokemonInfo] containing the clean domain data, or null if it fails
     */
    override suspend fun getPokemonInfo(pokemonId: Int): PokemonInfo? {
        // We safely extract the DTO, and map it only if the request was successful
        return pokemonApi.getPokemonById(pokemonId).getOrNull()?.let { pokemonDto ->

            // We map the DTO to our Domain Model.
            // The image URL is left empty here; our UseCase will complement this data later.
            pokemonDto.toDomainModel( imageUrl = "")
        }
    }
}