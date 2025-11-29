package com.example.localmessenger.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.localmessenger.network.WebSocketClient
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val client = WebSocketClient()

    val messages = client.messages
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    init {
        client.connect()
    }

    fun sendMessage(text: String) {
        client.send(text)
    }
}
