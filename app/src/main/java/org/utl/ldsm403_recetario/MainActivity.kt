package org.utl.ldsm403_recetario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import org.utl.ldsm403_recetario.navigation.HomeView
import org.utl.ldsm403_recetario.ui.theme.LDSM403_RecetarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LDSM403_RecetarioTheme {
                HomeView()
            }
        }
    }
}

@Preview
@Composable
fun Preview() {
    LDSM403_RecetarioTheme {
        HomeView()
    }
}
