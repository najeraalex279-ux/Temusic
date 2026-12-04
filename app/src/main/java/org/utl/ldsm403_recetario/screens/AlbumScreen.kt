package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.R
import org.utl.ldsm403_recetario.components.SongCard
import org.utl.ldsm403_recetario.data.repository.UiState
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun AlbumScreen(
    musicViewModel: MusicViewModel= viewModel()
){
    val state by musicViewModel.albumes.collectAsState()
    var busqueda by remember { mutableStateOf("") }
    var albumSeleccionado by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        musicViewModel.buscarAlbumes(busqueda)
    }

    if (albumSeleccionado != null) {
        AlbumDetailScreen(
            nombreAlbum = albumSeleccionado!!,
            musicViewModel = musicViewModel,
            onBack = { albumSeleccionado = null }
        )
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(id = R.color.Fondo_P))
                .padding(16.dp)
        ) {
            Text(
                text="Álbumes",
                color = colorResource(id= R.color.Azul_Turquesa),
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(15.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = {
                    busqueda = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar álbumes")},
                singleLine = true
            )

            Button(
                onClick = {musicViewModel.buscarAlbumes(busqueda)},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buscar")
            }
            Spacer(modifier = Modifier.height(20.dp))

            when (state){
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
                    val albums = (state as UiState.Success).data
                    if(albums.isEmpty()){
                        Text(
                            text= "No hay álbumes",
                            color = colorResource(id = R.color.Texto)
                        )
                    }else {
                        LazyColumn {
                            items(albums) { song ->
                                SongCard(
                                    song = song.copy(trackName = song.collectionName),
                                    isFavorite = false,
                                    onSongClick = {
                                        song.collectionName?.let {
                                            albumSeleccionado = it
                                        }
                                    },
                                    onFavoriteClick = { }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}