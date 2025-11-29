package com.example.localmessenger.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val sender: String,
    val receiver: String,
    val content: String,
    val timestamp: Long,
    val isLocalUser: Boolean // true — сообщение отправлено мной
)
