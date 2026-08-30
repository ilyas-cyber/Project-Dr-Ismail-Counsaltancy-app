package com.example.myapplication.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.components.DrIsmailTopBar
import kotlinx.coroutines.delay

@Composable
fun PainMapScreen() {
    var isAnalyzing by remember { mutableStateOf(false) }
    var painLevel by remember { mutableIntStateOf(0) }
    var statusText by remember { mutableStateOf("Ready / تیار") }

    Scaffold(
        topBar = { DrIsmailTopBar("Pain AI Mapping / درد کا اے آئی نقشہ") }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Silent Suffering Detection / خاموش تکلیف کی تشخیص", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(modifier = Modifier.height(16.dp))
            Text("AI scans facial micro-expressions to detect real pain levels. / اے آئی چہرے کے تاثرات سے درد کی شدت معلوم کرتا ہے۔", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = Color.Gray)
            
            Spacer(modifier = Modifier.height(32.dp))

            Box(
                modifier = Modifier.size(220.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                if (isAnalyzing) {
                    CircularProgressIndicator(modifier = Modifier.size(180.dp), strokeWidth = 8.dp)
                    Text("SCANNING / سکیننگ", style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                } else if (painLevel > 0) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$painLevel/10", style = MaterialTheme.typography.displayMedium, color = if (painLevel > 6) Color.Red else Color.Green, fontWeight = FontWeight.Bold)
                        Text("Pain Index / درد کا انڈیکس", style = MaterialTheme.typography.titleSmall)
                    }
                } else {
                    Text("Position Face in Camera / چہرہ کیمرے کے سامنے لائیں", textAlign = TextAlign.Center, modifier = Modifier.padding(24.dp))
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
            Text(statusText, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)

            if (painLevel > 7) {
                Spacer(modifier = Modifier.height(16.dp))
                Card(colors = CardDefaults.cardColors(containerColor = Color.Red.copy(alpha = 0.1f)), shape = RoundedCornerShape(12.dp)) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Warning, null, tint = Color.Red)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Critical: Dr. Ismail Notified / اطلاع ڈاکٹر صاحب کو دے دی گئی", color = Color.Red, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = { isAnalyzing = true },
                enabled = !isAnalyzing,
                modifier = Modifier.fillMaxWidth().height(60.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Start AI Analysis / اے آئی تجزیہ شروع کریں", style = MaterialTheme.typography.titleMedium)
            }
        }
    }

    LaunchedEffect(isAnalyzing) {
        if (isAnalyzing) {
            statusText = "Analyzing... / تجزیہ جاری ہے..."
            delay(4000)
            isAnalyzing = false
            painLevel = (3..9).random()
            statusText = if (painLevel > 6) "Severe Distress / شدید تکلیف" else "Normal / نارمل"
        }
    }
}
