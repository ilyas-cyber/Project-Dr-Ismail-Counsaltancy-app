package com.example.myapplication.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.NetworkCheck
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.MedicalViewModel
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun MedicalRecordsScreen(viewModel: MedicalViewModel) {
    val state by viewModel.state.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var recordTitle by remember { mutableStateOf("") }
    var recordType by remember { mutableStateOf("Image") }
    var selectedUri by remember { mutableStateOf<Uri?>(null) }

    val pickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> selectedUri = uri }
    )

    Scaffold(
        topBar = { DrIsmailTopBar("Records / ریکارڈز") },
        floatingActionButton = {
            Column(horizontalAlignment = Alignment.End) {
                FloatingActionButton(onClick = { viewModel.testConnection() }) {
                    Icon(Icons.Default.NetworkCheck, contentDescription = "Test Pinning")
                }
                Spacer(modifier = Modifier.height(8.dp))
                FloatingActionButton(onClick = { showAddDialog = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                Card(modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Connection Status:", style = MaterialTheme.typography.labelLarge)
                        Text(state.connectionStatus, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.primary)
                    }
                }
                
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(state.records) { record ->
                        ListItem(
                            headlineContent = { Text(record.title) },
                            supportingContent = { Text("${record.date} • ${record.type}") },
                            trailingContent = { TextButton(onClick = {}) { Text("View / دیکھیں") } }
                        )
                        HorizontalDivider()
                    }
                }
            }
            
            if (showAddDialog) {
                AlertDialog(
                    onDismissRequest = { showAddDialog = false },
                    title = { Text("Upload Record / ریکارڈ اپ لوڈ کریں") },
                    text = {
                        Column {
                            OutlinedTextField(value = recordTitle, onValueChange = { recordTitle = it }, label = { Text("Title / عنوان") })
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = { 
                                pickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            }) {
                                Text(if (selectedUri != null) "File Selected" else "Select File / فائل منتخب کریں")
                            }
                        }
                    },
                    confirmButton = {
                        Button(onClick = {
                            viewModel.addRecord(recordTitle, recordType, selectedUri)
                            showAddDialog = false
                            recordTitle = ""
                            selectedUri = null
                        }) { Text("Upload / اپ لوڈ کریں") }
                    }
                )
            }
        }
    }
}
