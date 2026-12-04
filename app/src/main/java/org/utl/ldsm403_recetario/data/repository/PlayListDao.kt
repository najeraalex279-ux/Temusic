package org.utl.ldsm403_recetario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.utl.ldsm403_recetario.data.model.PlaylistSong

@Dao
interface PlaylistDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregarACategoria(cancion: PlaylistSong)

    @Query("SELECT * FROM playlist_songs WHERE categoria = :categoria ORDER BY trackName ASC")
    fun obtenerPorCategoria(categoria: String): Flow<List<PlaylistSong>>

    @Query("DELETE FROM playlist_songs WHERE trackId = :id AND categoria = :categoria")
    suspend fun eliminarDeCategoria(id: Long, categoria: String)

    @Query("SELECT DISTINCT categoria FROM playlist_songs")
    fun obtenerCategorias(): Flow<List<String>>
}