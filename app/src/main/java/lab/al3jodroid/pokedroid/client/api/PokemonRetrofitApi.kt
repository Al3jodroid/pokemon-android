package lab.al3jodroid.pokedroid.client.api

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import lab.al3jodroid.pokedroid.model.dto.PokemonDto
import retrofit2.Retrofit

/**
 * A class that implements the calls defined by the [PokemonApi]
 * with the help of the [PokemonService] retrofit definition for server calls.
 */
class PokemonRetrofitApi(retrofit: Retrofit) : PokemonApi {

    // The service that executes the different API methods defined
    private val mService: PokemonService = retrofit.create(PokemonService::class.java)

    override suspend fun getPokemonById(id: Int): Result<PokemonDto?> {
        try {
            // We ensure the network call runs safely on the IO dispatcher
            return withContext(Dispatchers.IO) {

                val response = mService.getPokemonById(id)

                // runCatching provides a very Kotlin-idiomatic way to handle block execution
                response.runCatching {
                    return@withContext if (this.isSuccessful) {
                        Result.success(this.body())
                    } else {
                        Result.failure(Exception("Error fetching Pokemon: ${this.code()}"))
                    }
                }
            }
        } catch (e: Exception) {
            // Catching network failures (e.g., no internet connection)
            return Result.failure(e)
        }
    }
}