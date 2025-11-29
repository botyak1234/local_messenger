package com.example.localmessenger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.localmessenger.server.LocalServer
import com.example.localmessenger.ui.ChatScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        LocalServer.start(8080)

        setContent {
            ChatScreen()
        }
    }
}
