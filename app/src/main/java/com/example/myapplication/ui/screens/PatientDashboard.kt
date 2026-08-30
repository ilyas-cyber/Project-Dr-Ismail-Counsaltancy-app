package com.example.myapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.myapplication.R
import com.example.myapplication.ui.Screen
import com.example.myapplication.ui.components.DrIsmailTopBar

data class DashboardItem(val title: String, val icon: ImageVector, val screen: Screen)

@Composable
fun PatientDashboard(onNavigate: (Screen) -> Unit) {
    val items = listOf(
        DashboardItem("Consult / مشاورت", Icons.Default.Payments, Screen.Payment),
        DashboardItem("Pulse / دھڑکن", Icons.Default.Favorite, Screen.Heartbeat),
        DashboardItem("Vitals / وائٹلز", Icons.Default.Assessment, Screen.Vitals),
        DashboardItem("Medics / ادویات", Icons.Default.LocalPharmacy, Screen.Pharmacy),
        DashboardItem("Female / خواتین", Icons.Default.PregnantWoman, Screen.FemaleHealth),
        DashboardItem("AI Chat / اے آئی", Icons.Default.Chat, Screen.AiSupport),
        DashboardItem("Reports / ریکارڈز", Icons.Default.Description, Screen.MedicalRecords),
        DashboardItem("FAQs / سوالات", Icons.Default.QuestionAnswer, Screen.Faq),
        DashboardItem("Pain AI / درد", Icons.Default.Mood, Screen.PainMap)
    )

    Scaffold(
        topBar = { DrIsmailTopBar("Patient Portal / مریض پورٹل") }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().background(MaterialTheme.colorScheme.background)) {
            // Professional Header Card
            Card(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = R.drawable.dr_ismail_logo,
                        contentDescription = "Logo",
                        modifier = Modifier.size(80.dp).clip(CircleShape).background(Color.White).padding(2.dp).clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Dr. Ismail / ڈاکٹر اسماعیل", style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                        Text("Senior Medical Consultant", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.8f))
                        Text("Online / آن لائن", style = MaterialTheme.typography.labelSmall, color = Color.Green, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Text("Quick Services / فوری خدمات", modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                modifier = Modifier.fillMaxSize().padding(horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items) { item ->
                    Card(
                        onClick = { onNavigate(item.screen) },
                        modifier = Modifier.height(110.dp),
                        shape = RoundedCornerShape(16.dp),
                        elevation = CardDefaults.cardElevation(2.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize().padding(8.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                                modifier = Modifier.size(45.dp)
                            ) {
                                Icon(item.icon, null, modifier = Modifier.padding(10.dp).size(25.dp), tint = MaterialTheme.colorScheme.primary)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(item.title, style = MaterialTheme.typography.labelSmall, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
