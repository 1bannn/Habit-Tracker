package com.example.aplikasihabittracker1

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

data class HabitItem(
    val emoji: String,
    val title: String,
    val subtitle: String,
    val cardColor: Color
)

val habitData = mapOf(
    "Health" to listOf(
        HabitItem("💧", "Water",                "Drink 8 glasses a day",            Color(0xFFD6EEF8)),
        HabitItem("🌅", "Wake up early",        "Begin your day with sunrise",       Color(0xFFFFF9C4)),
        HabitItem("🌙", "Sleep early",          "Rest your body with serenity",      Color(0xFFD9D6F5)),
        HabitItem("🙏", "Do religious practices","Connect with God every day",       Color(0xFFD6F0E0)),
    ),
    "Productivity" to listOf(
        HabitItem("🚫", "Avoid Distractions",   "Avoid social media while working",  Color(0xFFF5F5F5)),
        HabitItem("📖", "Learn Something New",  "Learn new things every day",        Color(0xFFFFCDD2)),
        HabitItem("📓", "Write a Daily Journal","Unwind through writing",            Color(0xFFF5F5F5)),
        HabitItem("🎨", "Enjoy Your Hobbies",   "Doing hobbies makes you happy",     Color(0xFFFFF9C4)),
    ),
    "Learning" to listOf(
        HabitItem("📚", "Make Time to Read",    "Read to learn something new",       Color(0xFFFFF9C4)),
        HabitItem("💻", "Coding",               "Build your coding skills step by step", Color(0xFFD9D6F5)),
        HabitItem("📝", "Complete Your Homework","Finish your homework on time",     Color(0xFFFFF9C4)),
        HabitItem("🎥", "Review What You've Learned", "Review and remember better", Color(0xFFFFF3E0)),
    ),
    "Work out" to listOf(
        HabitItem("🧘", "Yoga",                 "Heal your body and mind",           Color(0xFFF5F5F5)),
        HabitItem("🏃", "Jogging",              "Start with small steps",            Color(0xFFD6EEF8)),
        HabitItem("🏋️", "Hit the Gym",         "Stay strong and build strength",    Color(0xFFD9D6F5)),
        HabitItem("🚴", "Cycling",              "Feel the breeze as you ride",       Color(0xFFD6F0E0)),
    ),
    "Finance" to listOf(
        HabitItem("💰", "Save Money",           "Save a little every day",           Color(0xFFFFCDD2)),
        HabitItem("🛒", "Smart Buy",            "Avoid impulsive spending wisely",   Color(0xFFFFF9C4)),
        HabitItem("📊", "Manage your income & expenses", "Balance your spending and saving", Color(0xFFFFF9C4)),
        HabitItem("📈", "Invest Basics",        "Make your investment decisions",    Color(0xFFD6F0E0)),
    ),
    "Social" to listOf(
        HabitItem("📞", "Call a Friend",        "Stay connected with loved ones",    Color(0xFFD6EEF8)),
        HabitItem("🤝", "Help Someone Today",   "Small acts of kindness matter",     Color(0xFFD6F0E0)),
        HabitItem("👨‍👩‍👧", "Family Time",      "Spend quality time with family",   Color(0xFFFFF9C4)),
        HabitItem("💌", "Send Appreciation",    "Express gratitude to others",       Color(0xFFFFCDD2)),
    ),
    "Nutrition" to listOf(
        HabitItem("🥗", "Eat Vegetables",       "Fill your plate with greens",       Color(0xFFD6F0E0)),
        HabitItem("🍎", "Eat Fruits Daily",     "A fruit a day keeps doctor away",   Color(0xFFFFCDD2)),
        HabitItem("💧", "Stay Hydrated",        "Drink enough water daily",          Color(0xFFD6EEF8)),
        HabitItem("🚫", "Avoid Junk Food",      "Choose clean food over junk",       Color(0xFFFFF9C4)),
    )
)

@Composable
fun HabitListScreen(navController: NavController, category: String, viewModel: AppViewModel) {

    val habits = habitData[category] ?: emptyList()

    LaunchedEffect(category) { viewModel.loadChecks(category, habits) }

    // Pick emoji for header based on category
    val headerEmoji = when (category) {
        "Health"       -> "❤️"
        "Productivity" -> "💼"
        "Learning"     -> "📚"
        "Work out"     -> "🏋️"
        "Finance"      -> "💰"
        "Social"       -> "🧑‍🤝‍🧑"
        "Nutrition"    -> "🐵"
        else           -> "⭐"
    }

    Scaffold(
        containerColor = Color(0xFFF5F5F5)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            // Back button + title row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }

                Spacer(Modifier.width(8.dp))

                Text(text = headerEmoji, fontSize = 24.sp)

                Spacer(Modifier.width(8.dp))

                Text(
                    text = category,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.height(12.dp))

            // Habit cards list
            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                items(habits) { habit ->
                    HabitCard(
                        emoji     = habit.emoji,
                        title     = habit.title,
                        subtitle  = habit.subtitle,
                        cardColor = habit.cardColor,
                        category  = category,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}