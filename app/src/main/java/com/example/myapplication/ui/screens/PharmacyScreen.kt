package com.example.myapplication.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddAPhoto
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.ui.MedicalViewModel
import com.example.myapplication.ui.components.DrIsmailTopBar

@Composable
fun PharmacyScreen(viewModel: MedicalViewModel) {
    val state by viewModel.state.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var medName by remember { mutableStateOf("") }
    var medDosage by remember { mutableStateOf("") }
    var medPrice by remember { mutableStateOf("") }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri -> selectedImageUri = uri }
    )

    Scaffold(
        topBar = { DrIsmailTopBar("Pharmacy / فارمیسی") },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.AddAPhoto, contentDescription = "Add")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
                item {
                    Text("Medications & Prices / ادویات", style = MaterialTheme.typography.titleLarge)
                    Spacer(modifier = Modifier.height(16.dp))
                }
                items(state.medicines) { med ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                        Row(modifier = Modifier.padding(12.dp).fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(
                                model = med.imageUrl,
                                contentDescription = null,
                                modifier = Modifier.size(70.dp).clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(med.name, style = MaterialTheme.typography.titleMedium)
                                Text(med.dosage, style = MaterialTheme.typography.bodySmall)
                                Text("${med.price} PKR", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            if (showAddDialog) {
                AlertDialog(
                    onDismissRequest = { showAddDialog = false },
                    title = { Text("Add Medicine / دوا شامل کریں") },
                    text = {
                        Column {
                            OutlinedTextField(value = medName, onValueChange = { medName = it }, label = { Text("Name / نام") })
                            OutlinedTextField(value = medDosage, onValueChange = { medDosage = it }, label = { Text("Dosage / خوراک") })
                            OutlinedTextField(value = medPrice, onValueChange = { medPrice = it }, label = { Text("Price / قیمت") })
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(onClick = { 
                                photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                            }) {
                                Text(if (selectedImageUri != null) "Image Selected" else "Select Image / تصویر منتخب کریں")
                            }
                        }
                    },
                    confirmButton = {
                        Button(onClick = {
                            viewModel.addMedicine(medName, medDosage, medPrice.toIntOrNull() ?: 0, selectedImageUri)
                            showAddDialog = false
                            medName = ""
                            medDosage = ""
                            medPrice = ""
                            selectedImageUri = null
                        }) { Text("Add / شامل کریں") }
                    }
                )
            }
        }
    }
}
