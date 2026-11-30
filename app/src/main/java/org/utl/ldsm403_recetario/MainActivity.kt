package org.utl.ldsm403_recetario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.utl.ldsm403_recetario.ui.theme.LDSM403_RecetarioTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
    LDSM403_RecetarioTheme{
        Scaffold(
            modifier = Modifier.fillMaxSize()
        ) {innerPadding ->
            Text(
                text = "App de música gratis 🥵",
                modifier = Modifier.padding(innerPadding)
            )
             }
           }
        }
    }
}


