package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.R
import org.utl.ldsm403_recetario.components.SongCard
import org.utl.ldsm403_recetario.data.repository.UiState
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun AlbumScreen(
    musicViewModel: MusicViewModel = viewModel()
) {
    val state by musicViewModel.albumes.collectAsState()
    val playlists by musicViewModel.playlists.collectAsState()

    var busqueda by remember { mutableStateOf("") }
    var nombrePlaylist by remember { mutableStateOf("") }
    var descripcionPlaylist by remember { mutableStateOf("") }
    var albumSeleccionado by remember { mutableStateOf<String?>(null) }

    if (albumSeleccionado != null) {
        AlbumDetailScreen(
            nombreAlbum = albumSeleccionado!!,
            musicViewModel = musicViewModel,
            onBack = { albumSeleccionado = null }
        )
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(colorResource(id = R.color.Fondo_P))
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Título
            item {
                Text(
                    text = "Álbumes y Playlists",
                    color = colorResource(id = R.color.Azul_Turquesa),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // BÚSQUEDA DE ÁLBUMES
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = colorResource(id = R.color.Tarjetas)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Buscar Álbum",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = busqueda,
                            onValueChange = { busqueda = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Buscar álbumes o artistas") },
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Button(
                            onClick = { musicViewModel.buscarAlbumes(busqueda) },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(id = R.color.Botones)
                            )
                        ) {
                            Text(
                                text = "Buscar",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Resultados
            when (state) {
                is UiState.Loading -> {
                    item {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator()
                        }
                    }
                }
                is UiState.Error -> {
                    item {
                        Text(
                            text = (state as UiState.Error).message,
                            color = colorResource(id = R.color.Texto)
                        )
                    }
                }
                is UiState.Success -> {
                    val albums = (state as UiState.Success).data
                    if (albums.isEmpty()) {
                        item {
                            Text(
                                text = "",
                                color = colorResource(id = R.color.Texto_Secundario)
                            )
                        }
                    } else {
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

            // REGISTRO DE PLAYLISTS
            item {
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = colorResource(id = R.color.Tarjetas)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Registrar Playlist",
                            color = Color.White,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        OutlinedTextField(
                            value = nombrePlaylist,
                            onValueChange = { nombrePlaylist = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Nombre de la Playlist") },
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedTextField(
                            value = descripcionPlaylist,
                            onValueChange = { descripcionPlaylist = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("Descripción o género") },
                            singleLine = true
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                if (nombrePlaylist.isNotBlank()) {
                                    musicViewModel.registrarPlaylist(nombrePlaylist, descripcionPlaylist)
                                    nombrePlaylist = ""
                                    descripcionPlaylist = ""
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(id = R.color.Botones)
                            )
                        ) {
                            Text(
                                text = "Guardar Playlist",
                                color = Color.Black,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Listado de Playlists
            if (playlists.isNotEmpty()) {
                item {
                    Text(
                        text = "Mis Playlists Guardadas",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                items(playlists) { playlist ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = colorResource(id = R.color.Tarjetas)
                        )
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = playlist.name,
                                color = colorResource(id = R.color.Azul_Turquesa),
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = playlist.description.ifBlank { "Sin descripción" },
                                color = colorResource(id = R.color.Texto_Secundario),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
