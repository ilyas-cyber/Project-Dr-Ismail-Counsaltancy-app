package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun BookingScreen() {
    val timeSlots = listOf("09:00 AM", "10:00 AM", "11:00 AM", "02:00 PM", "03:00 PM")

    Scaffold(
        topBar = { DrIsmailTopBar("Book Appointment") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            item {
                Text("Available Slots for Dr. Ismail", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
            }
            items(timeSlots) { slot ->
                OutlinedCard(
                    onClick = { /* Handle booking */ },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    ListItem(
                        headlineContent = { Text(slot) },
                        trailingContent = { Button(onClick = {}) { Text("Book") } }
                    )
                }
            }
        }
    }
}
