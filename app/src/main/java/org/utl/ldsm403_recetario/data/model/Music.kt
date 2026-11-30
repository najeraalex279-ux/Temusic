package org.utl.ldsm403_recetario.data.model
import com.google.gson.annotations.SerializedName

data class Character(
    val id: String? = null,
    val name: String? = null,
    val generos: String? =null,
    @SerializedName("image")
    val image: String? = null
)