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

    private val _uiState =
        MutableStateFlow<UiState<List<Song>>>(UiState.Success(emptyList()))

    val uiState: StateFlow<UiState<List<Song>>> = _uiState

    init {
        buscarCanciones("rock")
    }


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
    // Lista de álbumes
    val albumes = MutableStateFlow<UiState<List<Song>>>(UiState.Success(emptyList()))

    fun buscarAlbumes(termino: String) {
        if (termino.isBlank()) {
            albumes.value = UiState.Error("Escribe un artista o álbum para buscar")
            return
        }
        viewModelScope.launch {
            albumes.value = UiState.Loading
            try {

                val resultado = repository.buscarCanciones(termino.trim())

                if (resultado is UiState.Success) {

                    val listaAlbumes = resultado.data
                        .filter { !it.collectionName.isNullOrBlank() }
                        .distinctBy { it.collectionName }

                    albumes.value = UiState.Success(listaAlbumes)
                } else if (resultado is UiState.Error) {
                    albumes.value = UiState.Error(resultado.message)
                }
            } catch (e: Exception) {
                albumes.value = UiState.Error("Error: ${e.message}")
            }
        }
    }

    private val _cancionesAlbumState = MutableStateFlow<UiState<List<Song>>>(UiState.Success(emptyList()))
    val cancionesAlbumState: StateFlow<UiState<List<Song>>> = _cancionesAlbumState

    fun cargarCancionesDeAlbum(nombreAlbum: String) {
        viewModelScope.launch {
            _cancionesAlbumState.value = UiState.Loading
            try {
                val resultado = repository.buscarCanciones(nombreAlbum)
                _cancionesAlbumState.value = resultado
            } catch (e: Exception) {
                _cancionesAlbumState.value = UiState.Error("Error al cargar canciones: ${e.message}")
            }
        }
    }

    // Registro de Playlists (estilo PuntoVenta)
    data class Playlist(
        val id: Long = System.currentTimeMillis(),
        val name: String,
        val description: String
    )

    private val _playlists = MutableStateFlow<List<Playlist>>(emptyList())
    val playlists: StateFlow<List<Playlist>> = _playlists

    fun registrarPlaylist(name: String, description: String) {
        if (name.isBlank()) return
        val nueva = Playlist(name = name.trim(), description = description.trim())
        _playlists.value = _playlists.value + nueva
    }
}
