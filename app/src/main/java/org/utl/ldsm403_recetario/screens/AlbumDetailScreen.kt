package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.R
import org.utl.ldsm403_recetario.components.SongCard
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.UiState
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun AlbumDetailScreen(
    nombreAlbum: String,
    onBack: () -> Unit,
    musicViewModel: MusicViewModel = viewModel()
) {
    val state by musicViewModel.cancionesAlbumState.collectAsState()
    val favoritos by musicViewModel.favoritos.collectAsState()
    var selectedSong by remember { mutableStateOf<Song?>(null) }

    // Cargar las canciones al abrir la pantalla
    LaunchedEffect(nombreAlbum) {
        musicViewModel.cargarCancionesDeAlbum(nombreAlbum)
    }

    if (selectedSong != null) {
        SongDetailScreen(
            song = selectedSong!!,
            onBack = { selectedSong = null }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(id = R.color.Fondo_P))
                .padding(16.dp)
        ) {
            Button(onClick = onBack) {
                Text("← Regresar")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = nombreAlbum,
                color = colorResource(id = R.color.Azul_Turquesa),
                fontSize = 22.sp
            )

            Spacer(modifier = Modifier.height(15.dp))

            when (state) {
                is UiState.Loading -> {
                    CircularProgressIndicator()
                }
                is UiState.Error -> {
                    Text(
                        text = (state as UiState.Error).message,
                        color = colorResource(id = R.color.Texto)
                    )
                }
                is UiState.Success -> {
                    val canciones = (state as UiState.Success).data
                    val idsFavoritos = favoritos.map { it.trackId }.toSet()

                    LazyColumn {
                        items(canciones) { song ->
                            SongCard(
                                song = song,
                                isFavorite = idsFavoritos.contains(song.trackId),
                                onSongClick = {
                                    selectedSong = song
                                },
                                onFavoriteClick = {
                                    musicViewModel.alternarFavorito(song)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}