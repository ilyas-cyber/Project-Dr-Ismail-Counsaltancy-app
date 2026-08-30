package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun PaymentScreen(onPaymentSuccess: () -> Unit) {
    var isProcessing by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { DrIsmailTopBar("Payment / ادائیگی") }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Consultancy Fee / فیس", style = MaterialTheme.typography.titleMedium)
            Text("2000 PKR", style = MaterialTheme.typography.displayMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Transfer to / یہاں بھیجیں:", style = MaterialTheme.typography.bodyMedium)
                    Text("03362126945", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.secondary)
                    Text("(JazzCash / EasyPaisa)", style = MaterialTheme.typography.labelSmall)
                }
            }

            Spacer(modifier = Modifier.height(48.dp))
            
            if (isProcessing) {
                CircularProgressIndicator()
            } else {
                Button(
                    onClick = { 
                        isProcessing = true
                        onPaymentSuccess() 
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp)
                ) {
                    Text("I Have Paid / میں نے ادائیگی کر دی ہے")
                }
            }
        }
    }
}
