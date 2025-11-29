package com.example.localmessenger.network

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import io.ktor.client.*
import io.ktor.client.engine.cio.*
import io.ktor.client.plugins.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class WebSocketClient {

    private val client = HttpClient(CIO) {
        install(WebSockets)
    }

    private var session: WebSocketSession? = null

    private val _messages = MutableStateFlow<List<String>>(emptyList())
    val messages = _messages.asStateFlow()

    fun connect() {
        CoroutineScope(Dispatchers.IO).launch {
            session = client.webSocketSession(
                method = io.ktor.http.HttpMethod.Get,
                host = "127.0.0.1",
                port = 8080,
                path = "/chat"
            )

            listen()
        }
    }

    private suspend fun listen() {
        val session = session ?: return
        try {
            for (frame in session.incoming) {
                if (frame is Frame.Text) {
                    val text = frame.readText()
                    _messages.value = _messages.value + text
                }
            }
        } catch (_: Exception) {}
    }

    fun send(text: String) {
        CoroutineScope(Dispatchers.IO).launch {
            session?.send(Frame.Text(text))
        }
    }
}
