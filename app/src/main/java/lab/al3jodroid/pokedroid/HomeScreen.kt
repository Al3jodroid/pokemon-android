package lab.al3jodroid.pokedroid

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import lab.al3jodroid.pokedroid.ui.PokemonViewModel
import lab.al3jodroid.pokedroid.ui.components.ErrorScreen
import lab.al3jodroid.pokedroid.ui.components.LoadingScreen
import lab.al3jodroid.pokedroid.ui.components.PokemonCard
import lab.al3jodroid.pokedroid.ui.state.PokemonUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val viewModel = hiltViewModel<PokemonViewModel>()
    val isRandomMode by viewModel.isRandomMode.collectAsState()

    Scaffold(
        topBar = {
            // We switch from CenterAlignedTopAppBar to TopAppBar to align the title to the left
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text(stringResource(R.string.app_name))
                },
                // Now we have plenty of horizontal space for our switch!
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 12.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.mode_random),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Switch(
                            checked = isRandomMode,
                            onCheckedChange = { viewModel.toggleRandomMode() }
                        )
                    }
                }
            )
        },
        floatingActionButton = { RenderFloatingActionButton(viewModel) }
    ) { innerPadding ->
        HomeContent(viewModel, innerPadding)
    }
}
@OptIn(ExperimentalAnimationApi::class) // <-- In case your Compose version requires it
@Composable
fun HomeContent(viewModel: PokemonViewModel, innerPadding: PaddingValues) {
    // We collect the state using "by" (requires import androidx.compose.runtime.getValue)
    val state by viewModel.pokemonState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        contentAlignment = Alignment.Center
    ) {
        // We explicitly pass the generic type <PokemonUiState> to solve the compiler type inference issue
        AnimatedContent(
            targetState = state,
            label = "screen_state_transitions"
        ) { targetState ->
            // The compiler now knows exactly which sealed states to evaluate
            when (targetState) {
                is PokemonUiState.Loading -> {
                    LoadingScreen()
                }
                is PokemonUiState.Success -> {
                    PokemonCard(pokemon = targetState.pokemon)
                }
                is PokemonUiState.Error -> {
                    ErrorScreen(
                        message = targetState.message,
                        onRetry = { viewModel.getPokemonSequential() }
                    )
                }
            }
        }
    }
}

@Composable
fun RenderFloatingActionButton(viewModel: PokemonViewModel) {
    //  We collect our random mode state reactively
    val isRandomMode by viewModel.isRandomMode.collectAsState()

    FloatingActionButton(
        // The click action triggers the correct ViewModel method based on the active mode
        onClick = {
            if (isRandomMode) {
                viewModel.getPokemonRandom()
            } else {
                viewModel.getPokemonSequential()
            }
        },
        containerColor = MaterialTheme.colorScheme.secondaryContainer,
        contentColor = MaterialTheme.colorScheme.secondary
    ) {
        //  Compose dynamically swaps the icon depending on the state value
        Crossfade(
            targetState = isRandomMode,
            label = "fab_icon_transition" // Useful for Compose Layout Inspector debugging
        ) { targetRandomMode ->
            Icon(
                imageVector = if (targetRandomMode) Icons.Filled.Shuffle else Icons.Filled.Add,
                contentDescription = if (targetRandomMode) stringResource(R.string.desc_fetch_random) else stringResource(R.string.desc_fetch_next)
            )
        }
    }
}