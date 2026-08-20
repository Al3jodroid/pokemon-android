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
import lab.al3jodroid.pokedroid.ui.state.PokemonUiState
import javax.inject.Inject

const val INITIAL_COUNT = 1 // Initial value for Pokemon sequence

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val useCase: PokemonUseCase
) : ViewModel() {

    // Helper string for the log messages
    private val mTag = PokemonViewModel::class.java.simpleName

    private var countPokemon = INITIAL_COUNT

    //We evolve our state from PokemonInfo? to PokemonUiState
    private val _pokemonState = MutableStateFlow<PokemonUiState>(PokemonUiState.Loading)
    val pokemonState: StateFlow<PokemonUiState> = _pokemonState.asStateFlow()

    // State to track if the random mode is active (Default: false)
    private val _isRandomMode = MutableStateFlow(false)
    val isRandomMode: StateFlow<Boolean> = _isRandomMode.asStateFlow()

    init {
        // We fetch our first Pokémon sequentially as soon as the ViewModel starts
        getPokemonSequential()
    }

    // Action to toggle the selection mode reactively
    fun toggleRandomMode() {
        _isRandomMode.value = !_isRandomMode.value
        Log.d(mTag, "Random mode changed to: ${_isRandomMode.value}")
    }

    // The sequential asynchrony handler triggered by the UI sequence
    fun getPokemonSequential() {
        viewModelScope.launch {
            Log.d(mTag, "Fetching Pokemon with ID: $countPokemon from server...")
            // Before hitting the network, we emit the Loading state
            _pokemonState.value = PokemonUiState.Loading

            try {
                // We call the UseCase using our sequential counter
                val result = useCase.getPokemonById(countPokemon)

                if (result != null) {
                    // Success! We deliver our pure Domain Model wrapped in Success
                    _pokemonState.value = PokemonUiState.Success(result)

                    // Golden Rule: Visualizing data in debug console
                    Log.d(mTag, "Pokemon Data Retrieved: $result")

                    // We increase the counter for the next tap
                    countPokemon++
                } else {
                    _pokemonState.value = PokemonUiState.Error("The wild Pokémon escaped!")
                }
            } catch (e: Exception) {
                // Golden Rule: We capture any unexpected error and emit it safely
                _pokemonState.value = PokemonUiState.Error(
                    e.localizedMessage ?: "An unexpected error occurred"
                )
                Log.e(mTag, "Error retrieving Pokemon sequence: ", e)
            }
        }
    }

    // The random asynchrony handler triggered by the UI random action
    fun getPokemonRandom() {
        viewModelScope.launch {
            Log.d(mTag, "Fetching a random Pokemon from server...")

            // Before hitting the network, we emit the Loading state
            _pokemonState.value = PokemonUiState.Loading

            try {
                // We call the UseCase's random method (already defined in the contract)
                val result = useCase.getPokemonRandom()

                if (result != null) {
                    // Success! We deliver our pure Domain Model wrapped in Success
                    _pokemonState.value = PokemonUiState.Success(result)

                    // Golden Rule: Visualizing data in debug console
                    Log.d(mTag, "Random Pokemon Data Retrieved: $result")
                } else {
                    _pokemonState.value = PokemonUiState.Error("The wild Pokémon escaped!")
                }
            } catch (e: Exception) {
                // Golden Rule: We capture any unexpected error and emit it safely
                _pokemonState.value = PokemonUiState.Error(
                    e.localizedMessage ?: "An unexpected error occurred"
                )
                Log.e(mTag, "Error retrieving random Pokemon: ", e)
            }
        }
    }
}
