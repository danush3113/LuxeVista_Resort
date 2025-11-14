package com.example.luxevistaresort.data.user

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val name: String,
    val preferences: String,
    val travelDates: String,
    val password: String
)
