package com.example.aplicacionevaluacionappsmovile.repository

import android.util.Log
import com.example.aplicacionevaluacionappsmovile.data.local.dao.UsuarioDao
import com.example.aplicacionevaluacionappsmovile.data.local.entity.UsuarioEntity
import com.example.aplicacionevaluacionappsmovile.model.LoginRequest
import com.example.aplicacionevaluacionappsmovile.model.RegistroRequest
import com.example.aplicacionevaluacionappsmovile.model.UsuarioResponse
import com.example.aplicacionevaluacionappsmovile.network.RetrofitClient

class UsuarioRepository(private val usuarioDao: UsuarioDao) {

    private val api = RetrofitClient.api

    suspend fun registro(username: String, password: String): UsuarioResponse? {
        return try {
            val response = api.registro(RegistroRequest(username, password))
            if (response.isSuccessful) {
                val usuario = response.body()
                usuario?.let {
                    usuarioDao.guardarUsuario(UsuarioEntity(it.id, it.username, it.puntaje))
                }
                usuario
            } else {
                // 🔍 LOG DE ERROR DETALLADO
                val errorBody = response.errorBody()?.string()
                Log.e("RegistroAPI", "Error en registro: ${response.code()} - $errorBody")
                null
            }
        } catch (e: Exception) {
            Log.e("RegistroAPI", "Excepción: ${e.message}", e)
            null
        }
    }

    suspend fun login(username: String, password: String): UsuarioResponse? {
        val request = LoginRequest(username, password)
        return try {
            // llama a la API
            val usuario = RetrofitClient.api.login(request)

            // guarda en la base local si login fue exitoso
            usuarioDao.guardarUsuario(
                UsuarioEntity(usuario.id, usuario.username, usuario.puntaje)
            )

            usuario // debuelve el usuario logueado

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
    suspend fun guardarUsuarioLocal(usuario: UsuarioEntity) {
        usuarioDao.guardarUsuario(usuario)
    }


    suspend fun obtenerUsuarioLocal(): UsuarioEntity? = usuarioDao.obtenerUsuario()

    suspend fun eliminarUsuarioLocal() = usuarioDao.eliminarUsuario()

    suspend fun actualizarPuntaje(id: Long, puntaje: Int): UsuarioResponse {
        return api.actualizarPuntaje(id, puntaje)
    }

    suspend fun obtenerRanking(): List<UsuarioResponse> {
        return api.obtenerRanking()
    }
}
