package org.utl.ldsm403_recetario.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.utl.ldsm403_recetario.screens.LoginScreen

@Composable
fun AppNavigation() {

    //Variable para controlar el inicio de sesión
    var sesionIniciada by remember {
        mutableStateOf(false)
    }

    //Comprbar qué pantalla se debe mostrar
    if (sesionIniciada) {

        // Si inició sesión, mostrar HomeView
        HomeView()

    } else {

        //Si no ha iniciado sesión, mostrar LoginScreen
        LoginScreen(
            onLoginSuccess = {
                sesionIniciada = true
            }
        )
    }
}

