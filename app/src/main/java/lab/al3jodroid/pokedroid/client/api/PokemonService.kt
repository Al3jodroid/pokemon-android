package lab.al3jodroid.pokedroid.client.api

import lab.al3jodroid.pokedroid.model.dto.PokemonDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

// The Retrofit definition for server calls
interface PokemonService {
    // Companion object to hold our API constants and avoid hardcoded strings
    companion object {
        const val POKEMON_BY_ID = "pokemon/{id}"
        const val ID_VAR = "id"
    }

    // We use the constants defined in the companion object
    @GET(POKEMON_BY_ID)
    suspend fun getPokemonById(@Path(ID_VAR) pokemonId: Int): Response<PokemonDto>
}