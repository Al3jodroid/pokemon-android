package lab.al3jodroid.pokedroid.interactor

import lab.al3jodroid.pokedroid.model.data.PokemonInfo

// The contract defining the business logic operations
interface PokemonUseCase {
    fun generateUrlImage(pokemonNumber: Int): String

    // Orchestrates the sequential Pokemon retrieval by ID
    suspend fun getPokemonById(pokemonId: Int): PokemonInfo?

    // Orchestrates the random Pokemon retrieval under Gen 1 rules
    suspend fun getPokemonRandom(): PokemonInfo?
}