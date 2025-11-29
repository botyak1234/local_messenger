package com.example.localmessenger.data.local

import androidx.room.*
import com.example.localmessenger.data.model.Message
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: Message)

    @Query("SELECT * FROM messages WHERE (sender = :user AND receiver = :me) OR (sender = :me AND receiver = :user) ORDER BY timestamp ASC")
    fun getMessagesWithUser(me: String, user: String): Flow<List<Message>>

    @Query("DELETE FROM messages")
    suspend fun clear()
}
