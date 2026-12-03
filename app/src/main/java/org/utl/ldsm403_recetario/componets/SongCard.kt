package org.utl.ldsm403_recetario.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import org.utl.ldsm403_recetario.R
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.utl.ldsm403_recetario.data.model.Song

@Composable
fun SongCard(
    song: Song,
    isFavorite: Boolean = false,
    onFavoriteClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResource(id = R.color.Tarjetas)
        )
    ) {

        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(55.dp)
                    .background(
                        colorResource(id = R.color.Morado),
                        RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "♫",
                    color = colorResource(id = R.color.Texto),
                    fontSize = 28.sp
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = song.trackName ?: "Cancion sin nombre",
                    color = colorResource(id = R.color.Texto),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )

                Text(
                    text = song.artistName ?: "Artista desconocido",
                    color = colorResource(id = R.color.Texto_Secundario),
                    fontSize = 12.sp
                )
            }

            Text(
                text = if (isFavorite) "♥" else "♡",
                color = colorResource(id = R.color.Azul_Turquesa),
                fontSize = 25.sp,
                modifier = Modifier.clickable {
                    onFavoriteClick()
                }
            )
        }
    }
}
