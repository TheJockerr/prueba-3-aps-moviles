package com.example.aplicacionevaluacionappsmovile.network

import retrofit2.http.*
import com.example.aplicacionevaluacionappsmovile.model.*

interface ApiService {

    @POST("api/usuarios/registro")
    suspend fun registro(@Body request: RegistroRequest): retrofit2.Response<UsuarioResponse>

    @POST("api/usuarios/login")
    suspend fun login(@Body request: LoginRequest): UsuarioResponse


    @PUT("api/usuarios/{id}/puntaje")
    suspend fun actualizarPuntaje(
        @Path("id") id: Long,
        @Query("puntaje") puntaje: Int
    ): UsuarioResponse

    @GET("api/usuarios/ranking")
    suspend fun obtenerRanking(): List<UsuarioResponse>
}
