package com.example.aplicacionevaluacionappsmovile.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aplicacionevaluacionappsmovile.data.local.entity.UsuarioEntity
import com.example.aplicacionevaluacionappsmovile.model.UsuarioResponse
import com.example.aplicacionevaluacionappsmovile.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class UsuarioViewModel(private val repository: UsuarioRepository) : ViewModel() {

    private val _usuarioLogueado = MutableStateFlow<UsuarioResponse?>(null)
    val usuarioLogueado: StateFlow<UsuarioResponse?> = _usuarioLogueado

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _ranking = MutableLiveData<List<UsuarioResponse>>()
    val ranking: LiveData<List<UsuarioResponse>> = _ranking

    // login con guardado localsqlite
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading


    fun login(username: String, password: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val usuario = repository.login(username, password)
                if (usuario != null) {
                    // Guardar en la DB local (si repository.login aún no lo hizo)
                    repository.guardarUsuarioLocal(UsuarioEntity(usuario.id, usuario.username, usuario.puntaje))

                    _usuarioLogueado.value = usuario
                    _error.value = null
                } else {
                    _error.value = "Usuario o contraseña incorrectos"
                }
            } catch (e: Exception) {
                _error.value = "Error al iniciar sesión: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    // ranking con Retrofit, online, api
    fun obtenerRanking() {
        viewModelScope.launch {
            try {
                val resultado = repository.obtenerRanking()
                _ranking.postValue(resultado) // usa postValue por seguridad
                Log.i("Ranking", "Ranking cargado: ${resultado.size} usuarios")
            } catch (e: Exception) {
                Log.e("Ranking", "Error al obtener el ranking: ${e.message}", e)
                _ranking.postValue(emptyList()) // evita null crash
            }
        }
    }


    //Usuario local desde SQLite
    fun cargarUsuarioLocal() {
        viewModelScope.launch {
            val usuarioLocal = repository.obtenerUsuarioLocal()
            usuarioLocal?.let {
                _usuarioLogueado.value = UsuarioResponse(it.id, it.username, it.puntaje)
            }
        }
    }

    fun registrarUsuario(username: String, password: String) {
        viewModelScope.launch {
            try {
                val usuario = repository.registro(username, password)
                if (usuario != null) {
                    _usuarioLogueado.value = usuario
                    _error.value = null
                } else {
                    _error.value = "No se pudo registrar el usuario"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Error desconocido al registrar"
            }
        }
    }
    fun logout() {
        viewModelScope.launch {
            repository.eliminarUsuarioLocal() // borra SQLite
            _usuarioLogueado.value = null   // mata sesión en memoria
        }
    }






    // estado público para UI

}
