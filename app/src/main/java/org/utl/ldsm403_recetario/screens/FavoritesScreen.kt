
package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import org.utl.ldsm403_recetario.R
import org.utl.ldsm403_recetario.components.SongCard
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.viewmodel.MusicViewModel

@Composable
fun FavoritesScreen(
    musicViewModel: MusicViewModel = viewModel()
) {
    val favoritos by musicViewModel.favoritos.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.Fondo_P))
            .padding(16.dp)
    ) {
        Text(
            text = "Mis favoritos",
            color = Color.White,
            fontSize = 24.sp
        )

        Spacer(modifier = Modifier.height(15.dp))

        if (favoritos.isEmpty()) {
            Text(
                text = "Todavía no tienes canciones favoritas",
                color = Color(0xFF94A3B8),
                fontSize = 14.sp
            )
        } else {
            LazyColumn {
                items(
                    items = favoritos,
                    key = { it.trackId }
                ) { favorita ->

                    val song = Song(
                        trackId = favorita.trackId,
                        trackName = favorita.trackName,
                        artistName = favorita.artistName,
                        artworkUrl100 = favorita.artworkUrl100,
                        previewUrl = favorita.previewUrl,
                        collectionName = favorita.collectionName
                    )

                    SongCard(
                        song = song,
                        isFavorite = true,
                        onFavoriteClick = {
                            musicViewModel.eliminarFavorito(
                                favorita.trackId
                            )
                        }
                    )
                }
            }
        }
    }
}