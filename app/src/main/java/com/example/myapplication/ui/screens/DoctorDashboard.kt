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
fun DoctorDashboard(onNavigateToVitals: () -> Unit) {
    Scaffold(
        topBar = { DrIsmailTopBar("Doctor Dashboard") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            item {
                Text("Patient Health Summary", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
                
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        RecoveryStatItem("Fully Recovered", 75)
                        RecoveryStatItem("Still Suffering", 20)
                        RecoveryStatItem("Critical Condition", 5)
                    }
                }
                
                Spacer(modifier = Modifier.height(32.dp))
                Text("Patient Requests", style = MaterialTheme.typography.titleMedium)
            }
            
            items(listOf("Ahmad Ali", "Sara Khan", "John Doe")) { patient ->
                ListItem(
                    headlineContent = { Text(patient) },
                    supportingContent = { Text("Needs vitals review") },
                    trailingContent = { 
                        Button(onClick = onNavigateToVitals) {
                            Text("Review Vitals")
                        }
                    }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun RecoveryStatItem(label: String, percentage: Int) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text(label)
            Text("$percentage%")
        }
        LinearProgressIndicator(
            progress = { percentage / 100f },
            modifier = Modifier.fillMaxWidth().height(8.dp),
        )
    }
}
