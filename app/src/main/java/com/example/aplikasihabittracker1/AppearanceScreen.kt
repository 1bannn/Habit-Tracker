package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AppearanceScreen(navController: NavController, viewModel: AppViewModel) {
    var selectedTheme by remember { mutableStateOf(viewModel.selectedTheme) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(Modifier.height(32.dp))

        // Back + Title row
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = "APPEARANCE",
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
            )
        }

        Spacer(Modifier.height(32.dp))

        // Theme grid
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            // Default card
            ThemeCard(
                name = "Default",
                isSelected = selectedTheme == "Default",
                accentColor = OrangePrimary,
                onClick = {
                    selectedTheme = "Default"
                    viewModel.saveTheme("Default")
                },
                modifier = Modifier.weight(1f),
                previewContent = { DefaultPattern() }
            )

            // Pita card
            ThemeCard(
                name = "Pita",
                isSelected = selectedTheme == "Pita",
                accentColor = Color(0xFFE8A0A0),
                onClick = {
                    selectedTheme = "Pita"
                    viewModel.saveTheme("Pita")
                },
                modifier = Modifier.weight(1f),
                previewContent = { PitaPattern(small = true) }
            )

            // Bintang card
            ThemeCard(
                name = "Bintang",
                isSelected = selectedTheme == "Bintang",
                accentColor = Color(0xFF2952A3),
                onClick = {
                    selectedTheme = "Bintang"
                    viewModel.saveTheme("Bintang")
                },
                modifier = Modifier.weight(1f),
                previewContent = { BintangPattern(small = true) }
            )
        }
    }
}

@Composable
fun ThemeCard(
    name: String,
    isSelected: Boolean,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    previewContent: @Composable () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.Start,
        modifier = modifier.clickable { onClick() }
    ) {
        // Preview box
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .clip(RoundedCornerShape(16.dp))
                .then(
                    if (isSelected)
                        Modifier.border(3.dp, accentColor, RoundedCornerShape(16.dp))
                    else
                        Modifier.border(1.dp, Color(0xFFE0E0E0), RoundedCornerShape(16.dp))
                )
        ) {
            previewContent()
        }

        Spacer(Modifier.height(8.dp))

        // Radio dot + name
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(20.dp)
                    .clip(CircleShape)
                    .background(if (isSelected) accentColor else Color(0xFFD0D0D0))
            ) {
                if (isSelected) {
                    Text("✓", color = Color.White, fontSize = 11.sp,
                        textAlign = TextAlign.Center)
                }
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = name,
                fontSize = 14.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isSelected) accentColor else Color.Gray
            )
        }
    }
}

// Pita pattern: white background + small pink ribbons/flowers
@Composable
fun PitaPattern(small: Boolean = false) {
    val emojiSize = if (small) 14.sp else 20.sp
    val padding = if (small) 6.dp else 8.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF0F0))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            val rows = listOf(
                listOf("🎀", "🌸", "🎀", "🌸", "🎀"),
                listOf("🌸", "🎀", "🌸", "🎀", "🌸"),
                listOf("🎀", "🌸", "🎀", "🌸", "🎀"),
                listOf("🌸", "🎀", "🌸", "🎀", "🌸"),
            )
            rows.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    row.forEach { emoji ->
                        Text(emoji, fontSize = emojiSize)
                    }
                }
            }
        }
    }
}

// Bintang pattern: gray background + large dark navy stars
@Composable
fun BintangPattern(small: Boolean = false) {
    val emojiSize = if (small) 22.sp else 48.sp
    val padding = if (small) 4.dp else 8.dp

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF9AA0AD))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(padding),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            val rows = listOf(
                listOf("🌟", "💫", "🌟"),
                listOf("💫", "🌟", "💫"),
                listOf("🌟", "💫", "🌟"),
            )
            rows.forEach { row ->
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    row.forEach { emoji ->
                        Text(emoji, fontSize = emojiSize)
                    }
                }
            }
        }
    }
}
@Composable
fun DefaultPattern() {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("☀️", fontSize = 32.sp)
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Default",
                fontSize = 12.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Medium
            )
        }
    }
}