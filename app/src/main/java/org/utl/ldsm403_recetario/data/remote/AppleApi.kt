package org.utl.ldsm403_recetario.data.remote

import retrofit2.http.Query
import org.utl.ldsm403_recetario.data.model.ApiResponse
import org.utl.ldsm403_recetario.data.model.Favoritos
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.model.Search
import retrofit2.http.GET

interface AppleApi {
    @GET("search")
    suspend fun getbuscar(): ApiResponse<List<Search>>

    @GET("Favorite")
    suspend fun getfavoritos(): ApiResponse<List<Favoritos>>

    @GET("Song")
    suspend fun getmusica(): ApiResponse<List<Song>>

}