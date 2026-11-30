package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text

@Composable
fun HomeSCreen(){
    var busqueda by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                Text(
                text = "NOVA MUSIC",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "TU MUSICA",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }
                Text(
                    text = "icon",
                    fontSize = 24.sp,
                )
             }
    Spacer(modifier = Modifier.height(16.dp))

    Text(
        text = "Hola amante de la musica",
        color = Texto,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold
    )
    Text(
        text = "Busca tu cancion favorita",
        color = TextoSecundario,
        fontSize = 16.sp
    )
    Spacer(modifier = Modifier.height(16.dp))

    OutlinedTextField(
        value = busqueda,
        onValueChange = { busqueda = it },
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Busca tu cancion") },
        leadingIcon = {
            Text("q")
        },
        trailingIcon = {
            Text("x")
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
