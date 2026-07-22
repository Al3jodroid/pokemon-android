package lab.al3jodroid.pokedroid.interactor

import lab.al3jodroid.pokedroid.model.data.PokemonInfo

// The contract defining the business logic operations
interface PokemonUseCase {
    fun generateRandomUrlImage(pokemonNumber: Int): String
    fun generateUrlImage(pokemonNumber: Int): String

    // New function to orchestrate the complete Pokemon retrieval
    suspend fun getCompletePokemon(pokemonId: Int): PokemonInfo?
}