package com.example.aplicacionevaluacionappsmovile.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuario")
data class UsuarioEntity(
    @PrimaryKey val id: Long,
    val username: String,
    val puntaje: Int
)
