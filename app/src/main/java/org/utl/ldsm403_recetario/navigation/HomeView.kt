package org.utl.ldsm403_recetario.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.utl.ldsm403_recetario.components.BottomBar
import org.utl.ldsm403_recetario.screens.AlbumScreen
import org.utl.ldsm403_recetario.screens.FavoritesScreen
import org.utl.ldsm403_recetario.screens.SongsScreen

@Composable
fun HomeView() {

    var selectedItem by remember {
        mutableStateOf(0)
    }

    Scaffold(
        bottomBar = {
            BottomBar(
                selectedItem = selectedItem,
                onItemSelected = {
                    selectedItem = it
                }
            )
        }
    ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            when (selectedItem) {
                0 -> SongsScreen()
                1 -> AlbumScreen()
                2 -> FavoritesScreen()
            }
        }
    }
}


@Preview
@Composable
fun HomeViewPreview(){
    AppNavigation()
}
