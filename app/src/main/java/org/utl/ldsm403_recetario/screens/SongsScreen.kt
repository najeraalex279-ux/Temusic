package org.utl.ldsm403_recetario.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.components.HomeScreen
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun SongsScreen(
    musicViewModel: MusicViewModel = viewModel()
) {
    val state by musicViewModel.uiState.collectAsState()
    val favoritos by musicViewModel.favoritos.collectAsState()

    HomeScreen(
        state = state,
        onSearch = { termino ->
            musicViewModel.buscarCanciones(termino)
        },
        favoritos = favoritos.map { it.trackId }.toSet(),
        onFavoriteClick = { song ->
            musicViewModel.alternarFavorito(song)
        }
    )
}
