package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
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



@Composable
fun ProfileScreen(navController: NavController, viewModel: AppViewModel) {

    // Pick background based on selected theme
    // Update backgroundBrush:
    val backgroundBrush = when (ThemeState.selectedTheme) {
        "Pita"    -> Brush.linearGradient(listOf(Color(0xFFFFF0F0), Color(0xFFFFF0F0)))
        "Bintang" -> Brush.linearGradient(listOf(Color(0xFF9AA0AD), Color(0xFF9AA0AD)))
        else      -> Brush.linearGradient(listOf(Color.White, Color.White)) // Default
    }

// Update textColor:
    val textColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black // Default + Pita both use black text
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
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(Modifier.height(32.dp))

                // Title
                Text(
                    text = "PROFIL",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = textColor
                )

                Spacer(Modifier.height(32.dp))

                // Avatar circle
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color(0xFFD0D0D0).copy(alpha = 0.7f))
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(20.dp))

                // Name
                Text(
                    text = "KELOMPOK 4",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    color = textColor,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(Modifier.height(40.dp))

                // Appearance button
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.85f)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(16.dp)),
                    onClick = { navController.navigate("appearance") }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(text = "🎨", fontSize = 24.sp)
                        Spacer(Modifier.width(16.dp))
                        Text(
                            text = "Appearance",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PatternOverlay(theme: String) {
    Box(modifier = Modifier.fillMaxSize()) {
        when (theme) {
            "Pita"    -> PitaPattern(small = false)
            "Bintang" -> BintangPattern(small = false)
            // Default → no pattern, just white, nothing to render
        }
    }
}