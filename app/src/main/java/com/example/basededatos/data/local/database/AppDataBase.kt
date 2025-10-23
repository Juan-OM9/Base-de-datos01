package com.example.basededatos.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Insert
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.basededatos.data.local.dao.PostDao
import com.example.basededatos.data.local.entity.PostEntity
import kotlinx.serialization.Contextual

@Database(entities = [PostEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
    // Puedes agregar más DAOs según tus necesidades

    //Singleton para la base de datos
    companion object {
        private var instance: AppDatabase? = null
        fun getInstance(context: Context): AppDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database"
                ).build()
            }
            return instance!!
        }
    }
}
