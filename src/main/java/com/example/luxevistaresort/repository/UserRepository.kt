package com.example.luxevistaresort.repository

import android.content.Context
import com.example.luxevistaresort.data.AppDatabase
import com.example.luxevistaresort.data.user.UserEntity

class UserRepository(context: Context) {
    private val dao = AppDatabase.getDatabase(context).userDao()

    suspend fun getProfile(): UserEntity? = dao.getProfile()

    suspend fun updateProfile(user: UserEntity) {
        dao.updateUser(user)
    }

}
