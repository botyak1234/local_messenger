package com.example.localmessenger.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ChatListScreen(onChatClick: () -> Unit) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Список чатов", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(12.dp))

        repeat(5) { index ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
                    .clickable { onChatClick() }
            ) {
                Text(
                    "Чат с пользователем $index",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}