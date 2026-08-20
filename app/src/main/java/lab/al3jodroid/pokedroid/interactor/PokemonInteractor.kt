package lab.al3jodroid.pokedroid.interactor
import lab.al3jodroid.pokedroid.BuildConfig
import lab.al3jodroid.pokedroid.model.data.PokemonInfo
import lab.al3jodroid.pokedroid.repository.PokemonRepository

/**
 * The concrete implementation of our Use Case.
 * It orchestrates data from the Repository and applies specific business rules (like image URLs).
 */
class PokemonInteractor(
    private val repository: PokemonRepository
) : PokemonUseCase {

    companion object {
        // Safe environmental variables injected via Gradle BuildConfig
        const val URL_BASE = BuildConfig.IMAGE_URL
        const val PNG_EXTENSION = ".png"
        // Business Rule: Gen 1 strictly limited from Bulbasaur (1) to Mew (151)
        const val FIRST_ID = 1
        const val LAST_ID = 151
    }

    override fun generateUrlImage(pokemonNumber: Int): String {
        // We reuse our utility function to format the number (e.g., 25 to "025")
        return URL_BASE + pokemonNumberToUrlId(pokemonNumber) + PNG_EXTENSION
    }

    /**
     * The orchestrator method to fetch a Pokemon by its ID.
     * It supplements the base repository data with the image logic.
     */
    override suspend fun getPokemonById(pokemonId: Int): PokemonInfo? {
        val basePokemon = repository.getPokemonInfo(pokemonId)

        return basePokemon?.let { pokemonInfo ->
            val imageUrl = generateUrlImage(pokemonId)

            // We use Kotlin's data class copy() to build a complete instance safely
            pokemonInfo.copy(urlImage = imageUrl)
        }
    }

    /**
     * The orchestrator method for random search.
     * It handles the business limits and injects the random image.
     */
    override suspend fun getPokemonRandom(): PokemonInfo? {
        val randomId = (FIRST_ID..LAST_ID).random()
        val basePokemon = repository.getPokemonInfo(randomId)

        return basePokemon?.let { pokemonInfo ->
            // We call the single image generator directly with our random ID
            val imageUrl = generateUrlImage(randomId)
            pokemonInfo.copy(urlImage = imageUrl)
        }
    }
}