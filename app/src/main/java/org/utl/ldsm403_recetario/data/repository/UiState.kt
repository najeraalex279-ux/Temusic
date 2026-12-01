package org.utl.ldsm403_recetario.data.repository

interface UiState<out T> {
    data object Loading: UiState<Nothing>
    data class Success<T>(val data: T): UiState<T>
    data class Error(val message: String): UiState<Nothing>

}