package com.univ.sigoutm.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.univ.sigoutm.data.AppDatabase
import com.univ.sigoutm.data.RetrofitClient
import com.univ.sigoutm.data.SigoRepository
import com.univ.sigoutm.data.UsuarioEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class UiState {
    object Loading : UiState() //Cargando
    object LoggedOut : UiState() //pantalla login
    data class LoggedIn(val usuario: UsuarioEntity) : UiState() //Pantallahme con datos
    data class Error(val mensaje: String) : UiState() // Error en rojo
}

class SigoViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val repository = SigoRepository(RetrofitClient.api, database.usuarioDao())

    //Estado observable por la Pantalla
    private val _uiState = MutableStateFlow<UiState>(UiState.Loading)
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        verificarSesion()
    }

    //Verificar si hay datos guardados (FuncionaOffline)
    private fun verificarSesion() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val usuarioGuardado = repository.obtenerUsuarioLocal()
            if (usuarioGuardado != null) {
                _uiState.value = UiState.LoggedIn(usuarioGuardado)
            } else {
                // Si no, mandamos al Login
                _uiState.value = UiState.LoggedOut
            }
        }
    }
    fun login(user: String, pass: String) {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            val resultado = repository.login(user, pass)

            resultado.onSuccess { usuario ->
                _uiState.value = UiState.LoggedIn(usuario)
            }.onFailure { error ->
                val mensajeFinal = error.message ?: "DATOS INCORRECTOS!"
                _uiState.value = UiState.Error(mensajeFinal)
            }
        }
    }

    //cerrar sesion
    fun logout() {
        viewModelScope.launch {
            repository.cerrarSesion()
            _uiState.value = UiState.LoggedOut
        }
    }
}