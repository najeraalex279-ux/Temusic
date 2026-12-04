package org.utl.ldsm403_recetario.data.model

import androidx.room.Entity

@Entity(tableName = "playlist_songs", primaryKeys = ["trackId", "categoria"])
data class PlaylistSong(
    val trackId: Long,
    val categoria: String,
    val trackName: String?,
    val artistName: String?,
    val artworkUrl100: String?,
    val previewUrl: String?,
    val collectionName: String?
)