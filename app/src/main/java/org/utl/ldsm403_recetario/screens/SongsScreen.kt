package org.utl.ldsm403_recetario.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.launch
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.MusicRepository
import org.utl.ldsm403_recetario.data.repository.UiState

@Composable
fun SongsScreen() {
    val repository = remember { MusicRepository() }
    var uiState by remember { mutableStateOf<UiState<List<Song>>>(UiState.Loading) }
    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        uiState = repository.buscarCanciones("rock")
    }

    HomeScreen(
        state = uiState,
        onSearch = { query ->
            coroutineScope.launch {
                uiState = UiState.Loading
                uiState = repository.buscarCanciones(if (query.isNotBlank()) query else "rock")
            }
        }
    )
}
