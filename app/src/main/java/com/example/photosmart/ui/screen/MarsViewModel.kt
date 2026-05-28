package com.example.photosmart.ui.screen

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.photosmart.network.MarPhoto
import com.example.photosmart.network.MarsApi
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

/**
 * Interfaz sellada que representa el estado de la interfaz de usuario para la pantalla de inicio.
 */
sealed interface MarsUiState {
    data class Success(val photos: List<MarPhoto>) : MarsUiState
    object Error : MarsUiState
    object Loading : MarsUiState
}

class MarsViewModel : ViewModel() {
    /** El estado mutable que almacena el estado de la solicitud más reciente */
    var marsUiState: MarsUiState by mutableStateOf(MarsUiState.Loading)
        private set

    init {
        getMarsPhotos()
    }

    /**
     * Obtiene información de fotos de Marte del servicio de la API de Mars.
     */
    fun getMarsPhotos() {
        viewModelScope.launch {
            marsUiState = MarsUiState.Loading
            marsUiState = try {
                val listResult = MarsApi.retrofitService.getPhotos()
                MarsUiState.Success(listResult)
            } catch (e: IOException) {
                MarsUiState.Error
            } catch (e: HttpException) {
                MarsUiState.Error
            }
        }
    }
}
