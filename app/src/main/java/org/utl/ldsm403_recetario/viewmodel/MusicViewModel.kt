package org.utl.ldsm403_recetario.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import org.utl.ldsm403_recetario.data.model.Song
import org.utl.ldsm403_recetario.data.repository.MusicRepository
import org.utl.ldsm403_recetario.data.repository.UiState

class MusicViewModel : ViewModel() {

    private val repository = MusicRepository()

    private val _uiState =
        MutableStateFlow<UiState<List<Song>>>(UiState.Success(emptyList()))

    val uiState: StateFlow<UiState<List<Song>>> = _uiState

    fun buscarCanciones(termino: String) {
        if (termino.isBlank()) {
            _uiState.value = UiState.Error("Escribe una canción o artista para buscar")
            return
        }

        viewModelScope.launch {
            _uiState.value = UiState.Loading
            _uiState.value = repository.buscarCanciones(termino.trim())
        }
    }
}
