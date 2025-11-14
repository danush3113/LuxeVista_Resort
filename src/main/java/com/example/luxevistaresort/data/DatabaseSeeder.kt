package com.example.luxevistaresort.data

import android.R
import android.content.Context
import com.example.luxevistaresort.data.rooms.RoomEntity
import com.example.luxevistaresort.data.service.ServiceEntity
import com.example.luxevistaresort.data.user.UserEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DatabaseSeeder {
    fun seedRooms(context: Context) {
        val dao = AppDatabase.getDatabase(context).roomDao()

        val ocenId = context.resources.getIdentifier("ocen", "drawable", context.packageName)
        val deluxId = context.resources.getIdentifier("delux", "drawable", context.packageName)
        val gardenId = context.resources.getIdentifier("garden", "drawable", context.packageName)

        CoroutineScope(Dispatchers.IO).launch {
            val existing = dao.getAllRooms()
            if (existing.isEmpty()) {
                dao.insertAll(
                    listOf(
                        RoomEntity(title = "Ocean View Suite", description = "Luxury suite with balcony and ocean view", pricePerNight = 450.0, imageResId = ocenId),
                        RoomEntity(title = "Deluxe Room", description = "Spacious room with king-size bed", pricePerNight = 300.0, imageResId = deluxId),
                        RoomEntity(title = "Garden Villa", description = "Private villa surrounded by tropical gardens", pricePerNight = 550.0, imageResId = gardenId)
                    )
                )
            }
        }
    }
    fun seedServices(context: Context) {
        val dao = AppDatabase.getDatabase(context).serviceDao()

        val spaId = context.resources.getIdentifier("spa", "drawable", context.packageName)
        val foodId = context.resources.getIdentifier("food", "drawable", context.packageName)
        val poolId = context.resources.getIdentifier("pool", "drawable", context.packageName)


        CoroutineScope(Dispatchers.IO).launch {
            val existing = dao.getAllServices()
            if (existing.isEmpty()) {
                dao.insertAll(
                    listOf(
                        ServiceEntity(name = "Spa Treatment", description = "Relaxing massage and facial", price = 150.0, imageResId = spaId),
                        ServiceEntity(name = "Fine Dining", description = "5-star dinner reservation", price = 200.0, imageResId = foodId),
                        ServiceEntity(name = "Poolside Cabana", description = "Private shaded lounge by the pool", price = 100.0, imageResId = poolId)
                    )
                )
            }
        }
    }
}
