package org.utl.ldsm403_recetario.data.repository

import org.utl.ldsm403_recetario.data.remote.AppleApi
import org.utl.ldsm403_recetario.data.model.*

class AppleRepository(
    private val api: AppleApi
) {
    suspend fun getbuscar()= api.getbuscar().results
    suspend fun getfavoritos() = api.getfavoritos().results
    suspend fun getmusica ()= api.getmusica().results
    suspend fun buscarAlbumes(termino: String)= api.buscarAlbumes(termino).results
}