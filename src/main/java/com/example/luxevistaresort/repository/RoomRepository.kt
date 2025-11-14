package com.example.luxevistaresort.repository

import android.content.Context
import com.example.luxevistaresort.data.AppDatabase
import com.example.luxevistaresort.data.rooms.RoomEntity

class RoomRepository(context: Context) {
    private val dao = AppDatabase.getDatabase(context).roomDao()

    suspend fun getRooms(): List<RoomEntity> = dao.getAllRooms()
}
