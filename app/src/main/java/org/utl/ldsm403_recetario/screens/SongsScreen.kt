package org.utl.ldsm403_recetario.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun SongsScreen(
    musicViewModel: MusicViewModel = viewModel()
) {
    val state by musicViewModel.uiState.collectAsState()
    val favoritos by musicViewModel.favoritos.collectAsState()
    var selectedSong by remember { mutableStateOf<Song?>(null) }

    if (selectedSong != null) {
        SongDetailScreen(
            song = selectedSong!!,
            onBack = { selectedSong = null }
        )
    } else {
        HomeScreen(
            state = state,
            onSearch = { termino ->
                musicViewModel.buscarCanciones(termino)
            },
            onSongClick = { song ->
                selectedSong = song
            },
            favoritos = favoritos.map { it.trackId }.toSet(),
            onFavoriteClick = { song ->
                musicViewModel.alternarFavorito(song)
            }
        )
    }
}
