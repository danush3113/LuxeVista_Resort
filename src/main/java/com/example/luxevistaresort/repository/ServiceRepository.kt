package com.example.luxevistaresort.repository

import android.content.Context
import com.example.luxevistaresort.data.AppDatabase
import com.example.luxevistaresort.data.service.ServiceEntity

class ServiceRepository(context: Context) {
    private val dao = AppDatabase.getDatabase(context).serviceDao()

    suspend fun getAllServices(): List<ServiceEntity> = dao.getAllServices()
}
