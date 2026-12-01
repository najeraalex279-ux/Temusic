package org.utl.ldsm403_recetario.data.remote

import retrofit2.http.Query
import org.utl.ldsm403_recetario.data.model.ApiResponse
import retrofit2.http.GET

interface AppleApi {

    @GET("search")
    suspend fun buscarCanciones(
        @Query("term") termino: String,
        @Query("entity") tipo: String = "song",
        @Query("limit") limite: Int = 25
    ): ApiResponse
}