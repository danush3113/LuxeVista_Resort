package com.example.luxevistaresort.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.luxevistaresort.data.rooms.RoomDao
import com.example.luxevistaresort.data.rooms.RoomEntity
import com.example.luxevistaresort.data.service.ServiceDao
import com.example.luxevistaresort.data.service.ServiceEntity
import com.example.luxevistaresort.data.user.UserDao
import com.example.luxevistaresort.data.user.UserEntity

@Database(entities = [RoomEntity::class, ServiceEntity::class, UserEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun roomDao(): RoomDao
    abstract fun serviceDao(): ServiceDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "luxevista_db" // Database name
                )
                    .fallbackToDestructiveMigration() // WARNING: Deletes data on schema change (use only during development)
                    .build()

                INSTANCE = instance
                instance
            }
        }

    }
}