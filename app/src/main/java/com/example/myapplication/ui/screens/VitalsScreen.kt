package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.MedicalViewModel
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun VitalsScreen(viewModel: MedicalViewModel) {
    val state by viewModel.state.collectAsState()
    var bpInput by remember { mutableStateOf("") }
    var tempInput by remember { mutableStateOf("") }

    Scaffold(
        topBar = { DrIsmailTopBar("Vitals & Reports / وائٹلز اور رپورٹس") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            item {
                Text("Enter Vitals / وائٹلز درج کریں", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
                
                OutlinedTextField(
                    value = bpInput,
                    onValueChange = { bpInput = it },
                    label = { Text("Blood Pressure / بلڈ پریشر (e.g. 120/80)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = tempInput,
                    onValueChange = { tempInput = it },
                    label = { Text("Temperature / درجہ حرارت (e.g. 98.6)") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = {
                        viewModel.addVital(bpInput, tempInput)
                        bpInput = ""
                        tempInput = ""
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Generate Results / نتائج تیار کریں")
                }
                Spacer(modifier = Modifier.height(24.dp))
                Text("Result History / نتائج کی تاریخ", style = MaterialTheme.typography.titleMedium)
            }
            
            items(state.vitals) { vital ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Row(modifier = Modifier.padding(16.dp).fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(vital.label, style = MaterialTheme.typography.bodyLarge)
                            Text("${vital.value} ${vital.unit}", style = MaterialTheme.typography.headlineSmall)
                        }
                        Text(vital.status, color = Color(vital.colorHex), style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}
