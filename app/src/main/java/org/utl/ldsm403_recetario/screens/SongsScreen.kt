package org.utl.ldsm403_recetario.screens

import androidx.compose.runtime.Composable
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.UiState

@Composable
fun SongsScreen() {
    HomeScreen(
        state = UiState.Success(emptyList<Song>()),
        onSearch = { termino ->
            // Aqui conectaremos la busqueda con la API
        }
    )
}