package lab.al3jodroid.pokedroid.common.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import lab.al3jodroid.pokedroid.interactor.PokemonInteractor
import lab.al3jodroid.pokedroid.interactor.PokemonUseCase
import lab.al3jodroid.pokedroid.repository.PokemonRepository
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class InteractorModule {

    /**
     * Retrieves the implementation of our business logic (Use Case).
     * @param repository The data repository, automatically provided by Hilt from ClientModule.
     * @return a [PokemonUseCase] implementation (our Orchestrator)
     */
    @Provides
    @Singleton
    fun providesPokemonUseCase(
        repository: PokemonRepository
    ): PokemonUseCase {
        // We inject the repository into the interactor
        return PokemonInteractor(repository)
    }
}