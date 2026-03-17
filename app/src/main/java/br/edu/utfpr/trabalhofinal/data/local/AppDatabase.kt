package br.edu.utfpr.trabalhofinal.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [ContaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun contaDao(): ContaDao

    companion object {
        private const val DB_NAME = "trabalho_final.db"

        fun create(context: Context): AppDatabase = Room
            .databaseBuilder(context.applicationContext, AppDatabase::class.java, DB_NAME)
            .allowMainThreadQueries()
            .build()
    }
}
