package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

data class FaqItem(val question: String, val answer: String)

@Composable
fun FaqScreen() {
    val faqs = listOf(
        FaqItem("How to book an appointment?", "Pay the 2000 PKR fee first, then select an available slot."),
        FaqItem("Is Dr. Ismail available 24/7?", "Dr. Ismail is available during the booked slots."),
        FaqItem("How to measure heart rate?", "Go to Heartbeat monitor and follow the instructions."),
        FaqItem("Where can I upload my X-rays?", "Use the 'My Records' section in the dashboard.")
    )

    Scaffold(
        topBar = { DrIsmailTopBar("Frequently Asked Questions") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            items(faqs) { faq ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(faq.question, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(faq.answer, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}
