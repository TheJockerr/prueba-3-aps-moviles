package com.example.aplicacionevaluacionappsmovile.model

import com.example.aplicacionevaluacionappsmovile.model.UsuarioResponse

data class UsuarioUIState(
    val usuario: UsuarioResponse? = null,
    val exito: Boolean = false,
    val error: String? = null
)
