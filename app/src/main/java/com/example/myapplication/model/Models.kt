package com.example.myapplication.model

data class Patient(
    val id: String = "1",
    val name: String = "Guest Patient",
    val vitals: MutableList<VitalEntry> = mutableListOf(),
    val medicines: MutableList<Medicine> = mutableListOf()
)

data class VitalEntry(
    val label: String,
    val value: String,
    val unit: String,
    val status: String, // e.g., "Normal / نارمل"
    val colorHex: Long
)

data class Medicine(
    val name: String,
    val dosage: String,
    val price: Int,
    val imageUrl: String? = null
)

object AppData {
    val currentPatient = Patient()
    val medicines = mutableListOf(
        Medicine("Panadol / پیناڈول", "500mg", 200, "https://files.oaiusercontent.com/file-6GZ37k1C98V6p3Z9L2N4Q5R7"),
        Medicine("Arinac / ارینیک", "Daily", 150, "https://files.oaiusercontent.com/file-6GZ37k1C98V6p3Z9L2N4Q5R7")
    )
}
