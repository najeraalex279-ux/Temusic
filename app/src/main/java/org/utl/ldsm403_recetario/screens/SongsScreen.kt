package org.utl.ldsm403_recetario.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun SongsScreen(
    musicViewModel: MusicViewModel = viewModel()
) {
    val state by musicViewModel.uiState.collectAsState()

    HomeScreen(
        state = state,
        onSearch = { termino ->
            musicViewModel.buscarCanciones(termino)
        }
    )
}
