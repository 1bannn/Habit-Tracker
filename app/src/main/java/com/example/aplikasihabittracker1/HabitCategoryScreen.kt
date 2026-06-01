package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class HabitCategory(
    val emoji: String,
    val name: String,
    val description: String
)

val categories = listOf(
    HabitCategory("❤️", "Health",       "Improve your well-being"),
    HabitCategory("💼", "Productivity", "Boost your efficiency"),
    HabitCategory("📚", "Learning",     "Expand your knowledge"),
    HabitCategory("🏋️", "Work out",    "Exercise for a healthier life"),
    HabitCategory("💰", "Finance",      "Manage your money"),
    HabitCategory("🧑‍🤝‍🧑", "Social",  "Nurture relationships"),
    HabitCategory("🐵", "Nutrition",    "Fuel your body right")
)

@Composable
fun HabitCategoryScreen(navController: NavController) {

    // Background based on theme
    val backgroundBrush = when (ThemeState.selectedTheme) {
        "Pita"    -> Brush.linearGradient(listOf(Color(0xFFFFF0F0), Color(0xFFFFF0F0)))
        "Bintang" -> Brush.linearGradient(listOf(Color(0xFF9AA0AD), Color(0xFF9AA0AD)))
        else      -> Brush.linearGradient(listOf(Color(0xFFF5F5F5), Color(0xFFF5F5F5)))
    }

    val titleColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    // Card background based on theme
    val cardColor = when (ThemeState.selectedTheme) {
        "Pita"    -> Color.White.copy(alpha = 0.75f)
        "Bintang" -> Color.White.copy(alpha = 0.20f)
        else      -> Color.White
    }

    val cardTextColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = backgroundBrush)
        ) {
            // Pattern overlay
            PatternOverlay(theme = ThemeState.selectedTheme)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(Modifier.height(24.dp))

                // Title
                Text(
                    text = "Add  New Habit",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = titleColor,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(24.dp))

                // Category list
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(categories) { category ->
                        CategoryRow(
                            category = category,
                            cardColor = cardColor,
                            textColor = cardTextColor,
                            onClick = {
                                navController.navigate("habits/${category.name}")
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryRow(
    category: HabitCategory,
    cardColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardColor),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(16.dp)
        ) {
            // Emoji circle
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.4f))
            ) {
                Text(text = category.emoji, fontSize = 24.sp)
            }

            Spacer(Modifier.width(16.dp))

            // Name and description
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = category.name,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = textColor
                )
                Text(
                    text = category.description,
                    fontSize = 12.sp,
                    color = textColor.copy(alpha = 0.6f)
                )
            }

            // Arrow
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = textColor.copy(alpha = 0.6f)
            )
        }
    }
}