package org.utl.ldsm403_recetario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import org.utl.ldsm403_recetario.data.repository.UiState
import org.utl.ldsm403_recetario.screens.HomeScreen
import org.utl.ldsm403_recetario.ui.theme.LDSM403_RecetarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
    LDSM403_RecetarioTheme{
        HomeScreen(
            state = UiState.Loading,
            onSearch = {

            }
        )

             }
           }
        }
    }


