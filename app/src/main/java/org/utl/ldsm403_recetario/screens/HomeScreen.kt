package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

// Colores de NOVA MUSIC
val Fondo = Color(0xFF0D1526)
val Tarjeta = Color(0xFF151F33)
val Morado = Color(0xFF8B5CF6)
val Turquesa = Color(0xFF06C8E8)
val Texto = Color.White
val TextoSecundario = Color(0xFF94A3B8)

@Composable
fun HomeScreen() {

    var busqueda by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "⚡ NOVA MUSIC",
                    color = Turquesa,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "STREAM YOUR MUSIC",
                    color = TextoSecundario,
                    fontSize = 10.sp,
                    letterSpacing = 2.sp
                )
            }

            Text(
                text = "👤",
                fontSize = 27.sp
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // BIENVENIDA
        Text(
            text = "¡Hola, amante de la música!",
            color = Texto,
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Descubre música que te encanta",
            color = TextoSecundario,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(20.dp))

        // BUSCADOR
        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = {
                Text("Buscar canciones o artistas...")
            },
            leadingIcon = {
                Text("🔍")
            },
            trailingIcon = {
                Text("🎵")
            },
            singleLine = true,
            shape = RoundedCornerShape(15.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Texto,
                unfocusedTextColor = Texto,
                focusedBorderColor = Turquesa,
                unfocusedBorderColor = Color(0xFF35415A),
                focusedContainerColor = Tarjeta,
                unfocusedContainerColor = Tarjeta,
                focusedPlaceholderColor = TextoSecundario,
                unfocusedPlaceholderColor = TextoSecundario
            )
        )

        Spacer(modifier = Modifier.height(25.dp))

        // ARTISTAS POPULARES
        Text(
            text = "Artistas populares",
            color = Texto,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Artista("🎧", "Daft Punk")
            Artista("🎤", "The Weeknd")
            Artista("🎵", "Bad Bunny")
        }

        Spacer(modifier = Modifier.height(25.dp))

        // ALBUMES RECOMENDADOS
        Text(
            text = "Álbumes recomendados",
            color = Texto,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Album("🌌", "Discovery", "Daft Punk")
            Album("🌙", "After Hours", "The Weeknd")
        }

        Spacer(modifier = Modifier.height(25.dp))

        // CANCIONES
        Text(
            text = "Canciones para ti",
            color = Texto,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Cancion("Get Lucky", "Daft Punk", "🎧", "6:09")
        Cancion("Blinding Lights", "The Weeknd", "🌃", "3:20")
        Cancion("One More Time", "Daft Punk", "💿", "5:20")
        Cancion("Starboy", "The Weeknd", "⭐", "3:50")

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// COMPONENTE DE ARTISTA
@Composable
fun Artista(
    emoji: String,
    nombre: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(95.dp)
    ) {

        Box(
            modifier = Modifier
                .size(70.dp)
                .background(Morado.copy(alpha = 0.25f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 32.sp)
        }

        Spacer(modifier = Modifier.height(7.dp))

        Text(
            text = nombre,
            color = Texto,
            fontSize = 12.sp
        )
    }
}

// COMPONENTE DE ALBUM
@Composable
fun Album(
    emoji: String,
    nombre: String,
    artista: String
) {

    Column(
        modifier = Modifier
            .weight(1f)
            .background(Tarjeta, RoundedCornerShape(15.dp))
            .padding(10.dp)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(115.dp)
                .background(
                    Brush.linearGradient(
                        listOf(Morado, Color(0xFF172B49))
                    ),
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 48.sp)
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = nombre,
            color = Texto,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = artista,
            color = TextoSecundario,
            fontSize = 12.sp
        )
    }
}

// COMPONENTE DE CANCION
@Composable
fun Cancion(
    nombre: String,
    artista: String,
    emoji: String,
    duracion: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .background(Tarjeta, RoundedCornerShape(12.dp))
            .clickable { }
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Box(
            modifier = Modifier
                .size(48.dp)
                .background(Morado.copy(alpha = 0.3f), RoundedCornerShape(10.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(emoji, fontSize = 24.sp)
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = nombre,
                color = Texto,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = artista,
                color = TextoSecundario,
                fontSize = 12.sp
            )
        }

        Text(
            text = duracion,
            color = TextoSecundario,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text(
            text = "♡",
            color = Morado,
            fontSize = 24.sp
        )
    }
}