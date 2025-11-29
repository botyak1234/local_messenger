package com.example.localmessenger.server

import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.websocket.*
import io.ktor.websocket.*
import kotlinx.coroutines.channels.consumeEach

object LocalServer {

    private var server: ApplicationEngine? = null

    fun start(i: Int) {
        if (server != null) return

        server = embeddedServer(Netty, port = 8080) {
            install(WebSockets)

            routing {
                webSocket("/chat") {
                    send("Connected to local server!")

                    incoming.consumeEach { frame ->
                        if (frame is Frame.Text) {
                            val text = frame.readText()
                            outgoing.send(Frame.Text("Echo: $text"))
                        }
                    }
                }
            }
        }.start(wait = false)
    }

    fun stop() {
        server?.stop()
        server = null
    }
}
