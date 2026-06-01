package com.example.aplikasihabittracker1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplikasihabittracker1.ui.theme.AplikasiHabitTracker1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AplikasiHabitTracker1Theme {
                val navController = rememberNavController()
                val viewModel: AppViewModel = viewModel()

                // Auto-navigate if already logged in
                val startDest = if (viewModel.loggedInUser != null) "categories" else "splash"

                NavHost(
                    navController = navController,
                    startDestination = startDest
                ) {
                    composable("splash")     { SplashScreen(navController) }
                    composable("login")      { LoginScreen(navController, viewModel) }
                    composable("signup")     { SignUpScreen(navController, viewModel) }
                    composable("categories") { HabitCategoryScreen(navController) }
                    composable("journal")    { JournalScreen(navController, viewModel) }
                    composable("addnote")    { AddNoteScreen(navController, viewModel) }
                    composable("calendar")   { CalendarScreen(navController) }
                    composable("profile")    { ProfileScreen(navController, viewModel) }
                    composable("appearance") { AppearanceScreen(navController, viewModel) }
                    composable("progress")   { PlaceholderScreen(navController, "Progress") }
                    composable("habits/{category}") { backStackEntry ->
                        val category = backStackEntry.arguments
                            ?.getString("category") ?: "Health"
                        HabitListScreen(navController, category, viewModel)
                    }
                }
            }
        }
    }
}