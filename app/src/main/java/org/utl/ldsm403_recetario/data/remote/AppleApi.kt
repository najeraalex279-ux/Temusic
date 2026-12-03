package org.utl.ldsm403_recetario.data.remote

import retrofit2.http.Query
import org.utl.ldsm403_recetario.data.model.ApiResponse
import retrofit2.http.GET

interface AppleApi {
    @GET("search")
    suspend fun getbuscar(): ApiResponse

    @GET("Favorite")
    suspend fun getfavoritos(): ApiResponse

    @GET("Music")
    suspend fun getmusica(): ApiResponse

}