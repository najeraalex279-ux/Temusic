package org.utl.ldsm403_recetario.data.remote

import retrofit2.http.GET
import retrofit2.http.Query
import org.utl.ldsm403_recetario.data.model.ApiResponse

interface AppleApi {
    @GET("search")
    suspend fun buscarCanciones(
        @Query("term") termino: String,
        @Query("media") media: String = "music"
    ): ApiResponse

    @GET("search")
    suspend fun getbuscar(): ApiResponse

    @GET("Favorite")
    suspend fun getfavoritos(): ApiResponse

    @GET("Music")
    suspend fun getmusica(): ApiResponse
}
