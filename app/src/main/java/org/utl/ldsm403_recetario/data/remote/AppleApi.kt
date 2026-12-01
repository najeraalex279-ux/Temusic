package org.utl.ldsm403_recetario.data.remote

import org.utl.ldsm403_recetario.data.model.ApiResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface AppleApi {

    @GET("search")
    suspend fun buscarCanciones(
        @Query("term") termino: String,
        @Query("country") pais: String = "mx",
        @Query("media") medio: String = "music",
        @Query("entity") tipo: String = "song",
        @Query("limit") limite: Int = 25
    ): ApiResponse
}
