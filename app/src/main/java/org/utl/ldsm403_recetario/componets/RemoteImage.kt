package org.utl.ldsm403_recetario.componets

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.remote.core.operations.RootContentDescription
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import java.nio.file.WatchEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemoteImage(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop
){
    AsyncImage(
        model=imageUrl,
        contentDescription = contentDescription,
        modifier = modifier,
    )
}