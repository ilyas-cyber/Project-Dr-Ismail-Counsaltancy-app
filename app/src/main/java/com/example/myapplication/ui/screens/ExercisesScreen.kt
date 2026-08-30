package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar

data class Exercise(val name: String, val trimester: String, val benefits: String)

@Composable
fun ExercisesScreen() {
    val exercises = listOf(
        Exercise("Prenatal Yoga", "1st Trimester", "Relieves stress and improves flexibility"),
        Exercise("Pelvic Tilts", "All Trimesters", "Strengthens abdominal muscles and reduces back pain"),
        Exercise("Walking", "2nd Trimester", "Maintains cardiovascular health"),
        Exercise("Squats (Modified)", "3rd Trimester", "Prepares pelvic floor for delivery")
    )

    Scaffold(
        topBar = { DrIsmailTopBar("Maternity Exercises") }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
            items(exercises) { ex ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    ListItem(
                        headlineContent = { Text(ex.name) },
                        supportingContent = { Text("${ex.trimester} • ${ex.benefits}") },
                        trailingContent = { 
                            IconButton(onClick = {}) {
                                Icon(Icons.Default.PlayArrow, contentDescription = "Watch Video")
                            }
                        }
                    )
                }
            }
        }
    }
}
