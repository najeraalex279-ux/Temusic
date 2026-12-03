package org.utl.ldsm403_recetario.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FavoritesScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1526))
            .padding(16.dp)
    ) {
        Text(
            text = "Mis favoritos",
            color = Color.White,
            fontSize = 24.sp
        )
    }
}

@Preview
@Composable
fun FavoritesScreenPreview() {
    FavoritesScreen()
}
