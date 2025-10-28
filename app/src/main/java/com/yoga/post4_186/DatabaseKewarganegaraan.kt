package com.yoga.post4_186


import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Data_Kewarganegaraan::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseKewarganegaraan : RoomDatabase() {

    abstract fun datakewarnegaraanDAO(): DatakewarnegaraanDAO

    companion object {
        @Volatile
        private var INSTANCE: DatabaseKewarganegaraan? = null

        fun getDatabase(context: Context): DatabaseKewarganegaraan {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseKewarganegaraan::class.java,
                    "data_kewarganegaraan_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}