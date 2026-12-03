package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.res.colorResource
import org.utl.ldsm403_recetario.R
import org.utl.ldsm403_recetario.components.SongCard
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.UiState

@Composable
fun HomeScreen(
    state: UiState<List<Song>>,
    onSearch: (String) -> Unit,
    onSongClick: (Song) -> Unit,
    favoritos: Set<Long>,
    onFavoriteClick: (Song) -> Unit
) {
    var busqueda by remember {
        mutableStateOf("")
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.Fondo_P))
            .padding(16.dp)
    ) {
        Text(
            text= "MUSICA",
            color = Color(0xFF06C8E8),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = busqueda,
            onValueChange = {
                busqueda = it
            },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Buscar canciones o artista")
            },
            singleLine = true
        )

        Button(
            onClick = {
                onSearch(busqueda)
            },
            modifier = Modifier
                .fillMaxWidth(),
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

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Explorar",
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            fontSize = 18.sp
        )
        Spacer(modifier = Modifier.height(10.dp))

        when (state) {
            is UiState.Loading -> {
                CircularProgressIndicator()
            }

            is UiState.Error -> {
                Text(
                    text = "Error: ${state.message}",
                    color = Color.White
                )
            }

            is UiState.Success -> {
                if (state.data.isEmpty()) {
                    Text(
                        text = "No se encontraron canciones",
                        color = Color.DarkGray
                    )
                } else {
                    LazyColumn {
                        items(state.data) { song ->
                            SongCard(
                                song = song,
                                isFavorite = favoritos.contains(song.trackId),
                                onSongClick = { onSongClick(song) },
                                onFavoriteClick = {
                                    onFavoriteClick(song)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    HomeScreen(
        state = UiState.Success(emptyList<Song>()),
        onSearch = {},
        onSongClick = {},
        favoritos = emptySet(),
        onFavoriteClick = {}
    )
}
