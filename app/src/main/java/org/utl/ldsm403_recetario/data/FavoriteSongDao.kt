package org.utl.ldsm403_recetario.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import org.utl.ldsm403_recetario.data.model.FavoriteSong

@Dao
interface FavoriteSongDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun agregarFavorito(cancion: FavoriteSong)

    @Query("SELECT * FROM favorite_songs ORDER BY trackName ASC")
    fun obtenerFavoritos(): Flow<List<FavoriteSong>>

    @Query("DELETE FROM favorite_songs WHERE trackId = :id")
    suspend fun eliminarFavorito(id: Long)

    @Query("SELECT EXISTS(SELECT 1 FROM favorite_songs WHERE trackId = :id)")
    suspend fun esFavorito(id: Long): Boolean
}