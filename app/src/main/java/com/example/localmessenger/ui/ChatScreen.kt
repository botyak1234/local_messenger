package com.example.localmessenger.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ChatScreen(vm: ChatViewModel = viewModel()) {
    val messages by vm.messages.collectAsState()

    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        Column(modifier = Modifier.weight(1f)) {
            messages.forEach { msg ->
                Text(text = msg)
            }
        }

        Row {
            BasicTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier
                    .weight(1f)
                    .padding(8.dp)
            )

            Button(onClick = {
                if (text.isNotBlank()) {
                    vm.sendMessage(text)
                    text = ""
                }
            }) {
                Text("Send")
            }
        }
    }
}
