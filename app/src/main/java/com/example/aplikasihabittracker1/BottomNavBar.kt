package com.example.aplikasihabittracker1

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Create
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

@Composable
fun BottomNavBar(navController: NavController) {

    // Automatically tracks the current screen
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = Color.White,
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Create, contentDescription = "Journal") },
            selected = currentRoute == "journal",
            onClick = { navController.navigate("journal") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OrangePrimary,
                unselectedIconColor = Color.Gray,
                indicatorColor = Color(0xFFFFF3E0)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.DateRange, contentDescription = "Calendar") },
            selected = currentRoute == "calendar",
            onClick = { navController.navigate("calendar") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OrangePrimary,
                unselectedIconColor = Color.Gray,
                indicatorColor = Color(0xFFFFF3E0)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.CheckCircle, contentDescription = "Progress") },
            selected = currentRoute == "categories" || currentRoute == "progress", // ← highlights for both
            onClick = { navController.navigate("categories") }, // ← clicking it goes to categories
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OrangePrimary,
                unselectedIconColor = Color.Gray,
                indicatorColor = Color(0xFFFFF3E0)
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
            selected = currentRoute == "profile",
            onClick = { navController.navigate("profile") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = OrangePrimary,
                unselectedIconColor = Color.Gray,
                indicatorColor = Color(0xFFFFF3E0)

            )
        )
    }
}