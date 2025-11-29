package com.example.localmessenger.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val username: String, // уникальное имя в локальной сети

    val lastOnline: Long = System.currentTimeMillis()
)
