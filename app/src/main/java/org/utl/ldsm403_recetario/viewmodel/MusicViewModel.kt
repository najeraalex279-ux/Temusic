package org.utl.ldsm403_recetario.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.utl.ldsm403_recetario.data.FavoritesDatabase
import org.utl.ldsm403_recetario.data.model.FavoriteSong
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.MusicRepository
import org.utl.ldsm403_recetario.data.repository.UiState

class MusicViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MusicRepository()

    // Conexión con Room
    private val favoriteDao = FavoritesDatabase
        .getDatabase(application)
        .favoriteSongDao()

    // Estado de búsqueda
    private val _uiState =
        MutableStateFlow<UiState<List<Song>>>(UiState.Success(emptyList()))

    val uiState: StateFlow<UiState<List<Song>>> = _uiState

    init {
        buscarCanciones("rock")
    }

    // Lista de favoritos observada desde Room
    val favoritos = favoriteDao.obtenerFavoritos().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun buscarCanciones(termino: String) {
        if (termino.isBlank()) {
            _uiState.value =
                UiState.Error("Escribe una canción o artista para buscar")
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _uiState.value = repository.buscarCanciones(termino.trim())
        }
    }

    // Agregar o quitar una canción de favoritos
    fun alternarFavorito(song: Song) {
        viewModelScope.launch {
            val existe = favoriteDao.esFavorito(song.trackId)

            if (existe) {
                favoriteDao.eliminarFavorito(song.trackId)
            } else {
                favoriteDao.agregarFavorito(
                    FavoriteSong(
                        trackId = song.trackId,
                        trackName = song.trackName,
                        artistName = song.artistName,
                        artworkUrl100 = song.artworkUrl100,
                        previewUrl = song.previewUrl,
                        collectionName = song.collectionName
                    )
                )
            }
        }
    }

    // Eliminar directamente de favoritos
    fun eliminarFavorito(id: Long) {
        viewModelScope.launch {
            favoriteDao.eliminarFavorito(id)
        }
    }
}
