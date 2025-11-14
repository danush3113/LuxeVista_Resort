package com.example.luxevistaresort.repository

import android.content.Context
import com.example.luxevistaresort.data.AppDatabase
import com.example.luxevistaresort.data.user.UserEntity

class AuthRepository(context: Context) {
    private val userDao = AppDatabase.getDatabase(context).userDao()

    suspend fun register(user: UserEntity): Boolean {
        userDao.insertUser(user)
        return true
    }

    suspend fun login(email: String, password: String): UserEntity? {
        return userDao.getUserByEmailAndPassword(email, password)
    }

    suspend fun getUserByEmail(email: String): UserEntity? {
        return userDao.getUserByEmail(email)
    }
}
