package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

data class Message(val text: String, val isUser: Boolean)

@Composable
fun AiSupportScreen() {
    var inputText by remember { mutableStateOf("") }
    val messages = remember { mutableStateListOf(Message("Hello! I am Dr. Ismail's AI assistant. / ہیلو! میں ڈاکٹر اسماعیل کا اے آئی اسسٹنٹ ہوں۔", false)) }

    Scaffold(
        topBar = { DrIsmailTopBar("AI Support / اے آئی سپورٹ") }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            LazyColumn(modifier = Modifier.weight(1f).padding(16.dp)) {
                items(messages) { msg ->
                    ChatBubble(msg)
                }
            }
            Row(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Ask something... / کچھ پوچھیں...") }
                )
                IconButton(onClick = {
                    if (inputText.isNotBlank()) {
                        messages.add(Message(inputText, true))
                        messages.add(Message("I'm analyzing your request. Dr. Ismail will respond soon. / میں آپ کی درخواست کا تجزیہ کر رہا ہوں۔ ڈاکٹر اسماعیل جلد جواب دیں گے۔", false))
                        inputText = ""
                    }
                }) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send")
                }
            }
        }
    }
}

@Composable
fun ChatBubble(message: Message) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalAlignment = if (message.isUser) androidx.compose.ui.Alignment.End else androidx.compose.ui.Alignment.Start
    ) {
        Surface(
            color = if (message.isUser) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
            shape = MaterialTheme.shapes.medium
        ) {
            Text(message.text, modifier = Modifier.padding(8.dp), color = if (message.isUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer)
        }
    }
}
