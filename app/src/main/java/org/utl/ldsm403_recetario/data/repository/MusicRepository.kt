package org.utl.ldsm403_recetario.data.repository

import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.remote.RetrofitInstance

class MusicRepository {

    suspend fun buscarCanciones(
        termino: String
    ): UiState<List<Song>> {

        return try {

            val respuesta = RetrofitInstance.api.buscarCanciones(termino)

            UiState.Success(respuesta.results)

        } catch (e: Exception) {
            e.printStackTrace()
            UiState.Error(
                e.message ?: "Error al obtener canciones"
            )
        }
    }

    suspend fun buscarAlbumes(termino: String): List<Song> {
        val respuesta = RetrofitInstance.api.buscarAlbumes(termino)
        return respuesta.results
    }
}