package com.example.aplicacionevaluacionappsmovile.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.aplicacionevaluacionappsmovile.data.local.dao.UsuarioDao
import com.example.aplicacionevaluacionappsmovile.data.local.entity.UsuarioEntity

@Database(entities = [UsuarioEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mi_base_local"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
