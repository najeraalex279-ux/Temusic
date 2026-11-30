package org.utl.ldsm403_recetario.data.remote

import androidx.contentpager.content.Query
import org.utl.ldsm403_recetario.data.model.ApiResponse
import retrofit2.http.GET

interface AppleApi {

    @GET("search")
    suspend fun buscar(): ApiResponse
}