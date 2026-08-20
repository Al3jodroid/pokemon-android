package lab.al3jodroid.pokedroid.ui.state

import lab.al3jodroid.pokedroid.model.data.PokemonInfo

sealed interface PokemonUiState {
    // 1. Initial or active loading state
    object Loading : PokemonUiState

    // 2. Successful state containing our pure domain model
    data class Success(val pokemon: PokemonInfo) : PokemonUiState

    // 3. Error state with a user-friendly message
    data class Error(val message: String) : PokemonUiState
}