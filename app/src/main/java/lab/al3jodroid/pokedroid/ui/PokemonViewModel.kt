package lab.al3jodroid.pokedroid.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import lab.al3jodroid.pokedroid.interactor.PokemonUseCase
import lab.al3jodroid.pokedroid.model.data.PokemonInfo
import javax.inject.Inject

const val INITIAL_COUNT = 1 // Initial value for Pokemon sequence

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val useCase: PokemonUseCase
) : ViewModel() {

    // Helper string for the log messages
    private val mTag = PokemonViewModel::class.java.simpleName

    private var countPokemon = INITIAL_COUNT

    // We update our state to hold the complete PokemonInfo instead of just a String
    private val _pokemonState: MutableStateFlow<PokemonInfo?> = MutableStateFlow(null)
    val pokemonState: StateFlow<PokemonInfo?> = _pokemonState.asStateFlow()

    fun getPokemonSequence() {
        // Since getCompletePokemon is a suspend function, we need a coroutine scope
        viewModelScope.launch {
            Log.d(mTag, "Fetching Pokemon with ID: $countPokemon from server...")

            // 1. We call our Use Case to orchestrate the network and the image URL
            val pokemonInfo = useCase.getCompletePokemon(countPokemon)

            // 2. We update our state so the UI can react to it later
            _pokemonState.value = pokemonInfo

            // 3. We print the result in the console for debug purposes
            Log.d(mTag, "Pokemon Data Retrieved: $pokemonInfo")

            // We increase the counter for the next tap
            countPokemon++
        }
    }

    fun getPokemonRandom() {
        // TODO: We will implement random logic using useCase.getCompletePokemon() later
        Log.d(mTag, "Random Pokemon requested (Not yet implemented)")
    }
}