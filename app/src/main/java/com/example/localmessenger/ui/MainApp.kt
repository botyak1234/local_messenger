package com.example.localmessenger.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.localmessenger.ui.screens.ChatListScreen
import com.example.localmessenger.ui.screens.ChatScreen
import com.example.localmessenger.ui.screens.LoginScreen

@Composable
fun MainApp() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "login") {
        composable("login") {
            LoginScreen(onLogin = { navController.navigate("chatList") })
        }
        composable("chatList") {
            ChatListScreen(onChatClick = { navController.navigate("chat") })
        }
        composable("chat") {
            ChatScreen()
        }
    }
}