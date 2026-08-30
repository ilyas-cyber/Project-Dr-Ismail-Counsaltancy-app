package com.example.myapplication.ui

import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.model.Medicine
import com.example.myapplication.model.VitalEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.CertificatePinner
import okhttp3.OkHttpClient
import okhttp3.Request

data class MedicalState(
    val connectionStatus: String = "Idle",
    val vitals: List<VitalEntry> = emptyList(),
    val medicines: List<Medicine> = listOf(
        Medicine("Panadol / پیناڈول", "500mg", 200, "https://files.oaiusercontent.com/file-6GZ37k1C98V6p3Z9L2N4Q5R7"),
        Medicine("Arinac / ارینیک", "Daily", 150, "https://files.oaiusercontent.com/file-6GZ37k1C98V6p3Z9L2N4Q5R7")
    ),
    val records: List<RecordEntry> = listOf(
        RecordEntry("Blood Report", "2023-10-01", "PDF"),
        RecordEntry("X-Ray", "2023-10-05", "Image")
    )
)

data class RecordEntry(val title: String, val date: String, val type: String, val uri: Uri? = null)

class MedicalViewModel : ViewModel() {
    private val _state = MutableStateFlow(MedicalState())
    val state: StateFlow<MedicalState> = _state.asStateFlow()

    fun testConnection() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.update { it.copy(connectionStatus = "Connecting...") }
            
            val pinner = CertificatePinner.Builder()
                .add("google.com", "sha256/AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA=") // FAKE PIN
                .build()

            val client = OkHttpClient.Builder()
                .certificatePinner(pinner)
                .build()

            val request = Request.Builder()
                .url("https://google.com")
                .build()

            try {
                client.newCall(request).execute().use { response ->
                    val status = if (response.isSuccessful) "Success!" else "Failed: ${response.code}"
                    _state.update { it.copy(connectionStatus = status) }
                }
            } catch (e: Exception) {
                Log.e("SecurityLab", "Connection failed!", e)
                _state.update { it.copy(connectionStatus = "Error: ${e.message}") }
            }
        }
    }

    fun addVital(bp: String, temp: String) {
        val newVitals = _state.value.vitals.toMutableList()
        if (bp.isNotEmpty()) {
            val status = if (bp.contains("/") && bp.split("/")[0].toInt() > 130) "High / زیادہ" else "Normal / نارمل"
            newVitals.add(0, VitalEntry("BP / بلڈ پریشر", bp, "mmHg", status, 0xFFFF0000))
        }
        if (temp.isNotEmpty()) {
            val status = if (temp.toFloatOrNull() ?: 0f > 99.0) "High / زیادہ" else "Normal / نارمل"
            newVitals.add(0, VitalEntry("Temp / بخار", temp, "°F", status, 0xFF0000FF))
        }
        _state.update { it.copy(vitals = newVitals) }
    }

    fun addMedicine(name: String, dosage: String, price: Int, uri: Uri?) {
        val newMed = Medicine(name, dosage, price, uri?.toString())
        _state.update { it.copy(medicines = listOf(newMed) + it.medicines) }
    }

    fun addRecord(title: String, type: String, uri: Uri?) {
        val newRecord = RecordEntry(title, "Today", type, uri)
        _state.update { it.copy(records = listOf(newRecord) + it.records) }
    }
}
