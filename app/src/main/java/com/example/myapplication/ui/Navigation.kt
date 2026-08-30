package com.example.myapplication.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.screens.*

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object PatientDashboard : Screen("patient_dashboard")
    object DoctorDashboard : Screen("doctor_dashboard")
    object Payment : Screen("payment")
    object Booking : Screen("booking")
    object Heartbeat : Screen("heartbeat")
    object AiSupport : Screen("ai_support")
    object Faq : Screen("faq")
    object MedicalRecords : Screen("medical_records")
    object Vitals : Screen("vitals")
    object Pharmacy : Screen("pharmacy")
    object FemaleHealth : Screen("female_health")
    object Exercises : Screen("exercises")
    object PainMap : Screen("pain_map")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: MedicalViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { isDoctor ->
                    if (isDoctor) {
                        navController.navigate(Screen.DoctorDashboard.route)
                    } else {
                        navController.navigate(Screen.PatientDashboard.route)
                    }
                }
            )
        }
        composable(Screen.PatientDashboard.route) {
            PatientDashboard(
                onNavigate = { screen -> navController.navigate(screen.route) }
            )
        }
        composable(Screen.DoctorDashboard.route) {
            DoctorDashboard(
                onNavigateToVitals = { navController.navigate(Screen.Vitals.route) }
            )
        }
        composable(Screen.Payment.route) {
            PaymentScreen(
                onPaymentSuccess = { navController.navigate(Screen.Booking.route) }
            )
        }
        composable(Screen.Booking.route) { BookingScreen() }
        composable(Screen.Heartbeat.route) { HeartbeatScreen() }
        composable(Screen.AiSupport.route) { AiSupportScreen() }
        composable(Screen.Faq.route) { FaqScreen() }
        composable(Screen.MedicalRecords.route) { MedicalRecordsScreen(viewModel) }
        composable(Screen.Vitals.route) { VitalsScreen(viewModel) }
        composable(Screen.Pharmacy.route) { PharmacyScreen(viewModel) }
        composable(Screen.FemaleHealth.route) { FemaleHealthScreen(
            onNavigateToExercises = { navController.navigate(Screen.Exercises.route) }
        ) }
        composable(Screen.Exercises.route) { ExercisesScreen() }
        composable(Screen.PainMap.route) { PainMapScreen() }
    }
}
