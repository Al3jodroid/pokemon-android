package lab.al3jodroid.pokedroid.interactor
import lab.al3jodroid.pokedroid.BuildConfig
import lab.al3jodroid.pokedroid.model.data.PokemonInfo
import lab.al3jodroid.pokedroid.repository.PokemonRepository

/**
 * The concrete implementation of our Use Case.
 * It orchestrates data from the Repository and applies specific business rules (like image URLs).
 */
class PokemonInteractor(private val repository: PokemonRepository) : PokemonUseCase {

    companion object {
        // We replace the hardcoded string with our shiny new BuildConfig variable
        val URL_BASE = BuildConfig.IMAGE_URL
        const val PNG_EXTENSION = ".png"
    }

    override fun generateUrlImage(pokemonNumber: Int): String {
        // We reuse our utility function to format the number (e.g., 25 to "025")
        return URL_BASE + pokemonNumberToUrlId(pokemonNumber) + PNG_EXTENSION
    }

    override fun generateRandomUrlImage(pokemonNumber: Int): String {
        TODO("Not yet implemented")
    }

    /**
     * The orchestrator method. It fetches the base data from the repository
     * and supplements it with the business logic (the image URL).
     */
    override suspend fun getCompletePokemon(pokemonId: Int): PokemonInfo? {
        // 1. We ask the repository for the base Pokemon info
        val basePokemon = repository.getPokemonInfo(pokemonId)

        // 2. If we caught it (it's not null), we append the image URL
        return basePokemon?.let { pokemonInfo ->
            val imageUrl = generateUrlImage(pokemonId)

            // 3. We use Kotlin's data class copy() to create a new, complete instance
            pokemonInfo.copy(urlImage = imageUrl)
        }
    }
}