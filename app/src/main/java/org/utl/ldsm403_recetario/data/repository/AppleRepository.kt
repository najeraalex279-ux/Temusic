package org.utl.ldsm403_recetario.data.repository

import org.utl.ldsm403_recetario.data.remote.AppleApi

class AppleRepository(
    private val api: AppleApi
) {
    suspend fun getbuscar()= api.getbuscar().data
    suspend fun getfavoritos() = api.getfavoritos().data
    suspend fun getmusica ()= api.getmusica().data
}