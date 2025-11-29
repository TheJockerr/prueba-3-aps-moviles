package com.example.aplicacionevaluacionappsmovile.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.aplicacionevaluacionappsmovile.data.local.database.AppDatabase
import com.example.aplicacionevaluacionappsmovile.repository.UsuarioRepository

class UsuarioViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val database = AppDatabase.getDatabase(context)
        val repository = UsuarioRepository(database.usuarioDao())
        return UsuarioViewModel(repository) as T
    }
}
