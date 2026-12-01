package org.utl.ldsm403_recetario.data.model

data class Song(
    val trackId: Long,
    val trackName: String?,
    val artistName: String?,
    val artworkUrl100: String?,
    val previewUrl: String?,
    val collectionName: String?
)