package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun FemaleHealthScreen(onNavigateToExercises: () -> Unit) {
    Scaffold(
        topBar = { DrIsmailTopBar("Female Health / خواتین کی صحت") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            item {
                Text("Period Tracker / ماہواری کا ٹریکر", style = MaterialTheme.typography.titleLarge)
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    ListItem(
                        leadingContent = { Icon(Icons.Default.CalendarMonth, null) },
                        headlineContent = { Text("Next Period in 12 days / ماہواری 12 دن میں") },
                        supportingContent = { Text("Cycle: 28 days / سائیکل: 28 دن") },
                        trailingContent = { Button(onClick = {}) { Text("Log / درج کریں") } }
                    )
                }
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text("Pregnancy (Maternity) / حمل (زچگی)", style = MaterialTheme.typography.titleLarge)
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Stage: 2nd Trimester / دوسرا سہ ماہی", style = MaterialTheme.typography.titleMedium)
                        Text("Week 24: Growth is rapid / ہفتہ 24: نشوونما تیز ہے", style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(16.dp))
                        LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.fillMaxWidth())
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("60% Journey completed / 60 فیصد سفر مکمل", style = MaterialTheme.typography.labelSmall)
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = onNavigateToExercises,
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(16.dp)
                ) {
                    Icon(Icons.Default.FitnessCenter, null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Safe Exercises / محفوظ ورزشیں")
                }
            }
        }
    }
}
