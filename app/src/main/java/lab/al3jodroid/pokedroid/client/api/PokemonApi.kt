package lab.al3jodroid.pokedroid.client.api

import lab.al3jodroid.pokedroid.model.dto.PokemonDto

// The pure interface defining our server calls without library lock-in
interface PokemonApi {
    // We use Kotlin's built-in Result to wrap our Ditto (DTO) or an error
    suspend fun getPokemonById(id: Int): Result<PokemonDto?>
}