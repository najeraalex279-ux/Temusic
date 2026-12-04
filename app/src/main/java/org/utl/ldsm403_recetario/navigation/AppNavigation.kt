package org.utl.ldsm403_recetario.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.utl.ldsm403_recetario.screens.LoginScreen

@Composable
fun AppNavigation() {

    var sesionIniciada by remember {
        mutableStateOf(false)
    }

    if (sesionIniciada) {

        HomeView()

    } else {

        LoginScreen(
            onLoginSuccess = {
                sesionIniciada = true
            }
        )
    }
}
