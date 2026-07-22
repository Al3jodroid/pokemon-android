package lab.al3jodroid.pokedroid.common.di

import com.google.gson.GsonBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import lab.al3jodroid.pokedroid.BuildConfig
import lab.al3jodroid.pokedroid.client.api.PokemonApi
import lab.al3jodroid.pokedroid.client.api.PokemonRetrofitApi
import lab.al3jodroid.pokedroid.repository.PokemonRepository
import lab.al3jodroid.pokedroid.repository.PokemonRepositoryImpl
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class ClientModule {

    /**
     * Retrieves the HTTP client to be used by the Retrofit class.
     * Since PokéAPI doesn't require authentication, a simple client is enough.
     * @return a concrete implementation of [OkHttpClient]
     */
    @Provides
    @Singleton
    fun provideHttpClient(): OkHttpClient = OkHttpClient.Builder().build()

    /**
     * Retrieves the Retrofit implementation based on a client for HTTP requests.
     * @param client the HTTP client [OkHttpClient] to execute the server calls
     * @return a [Retrofit] implementation based on the URL defined in Gradle
     */
    @Provides
    @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.API_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
            .build()

    /**
     * Retrieves the implementation of the calls defined for the API.
     * @param retrofit the Retrofit instance that contains the call definitions
     * @return a concrete implementation of [PokemonRetrofitApi] mapped to our pure contract
     */
    @Provides
    @Singleton
    fun providePokemonApi(retrofit: Retrofit): PokemonApi = PokemonRetrofitApi(retrofit)

    /**
     * Retrieves an implementation of the repository that returns the clean domain model.
     * @param pokemonApi the API client containing the pure network contract
     * @return a [PokemonRepository] implementation (Professor Oak)
     */
    @Provides
    @Singleton
    fun providePokemonRepository(pokemonApi: PokemonApi): PokemonRepository =
        PokemonRepositoryImpl(pokemonApi)
}