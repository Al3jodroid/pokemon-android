package lab.al3jodroid.pokedroid.repository

import lab.al3jodroid.pokedroid.model.data.PokemonInfo

// The contract defining what our repository must do
interface PokemonRepository {
    suspend fun getPokemonInfo(pokemonId: Int): PokemonInfo?
}