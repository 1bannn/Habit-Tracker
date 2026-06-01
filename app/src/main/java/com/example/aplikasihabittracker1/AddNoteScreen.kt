package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun AddNoteScreen(navController: NavController, viewModel: AppViewModel) {



    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    val backgroundBrush = when (ThemeState.selectedTheme) {
        "Pita"    -> Brush.linearGradient(listOf(Color(0xFFFFF0F0), Color(0xFFFFF0F0)))
        "Bintang" -> Brush.linearGradient(listOf(Color(0xFF9AA0AD), Color(0xFF9AA0AD)))
        else      -> Brush.linearGradient(listOf(Color.White, Color.White))
    }

    val textColor = when (ThemeState.selectedTheme) {
        "Bintang" -> Color.White
        else      -> Color.Black
    }

    val fieldBackground = when (ThemeState.selectedTheme) {
        "Pita"    -> Color.White.copy(alpha = 0.80f)
        "Bintang" -> Color.White.copy(alpha = 0.15f)
        else      -> Color.White
    }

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
                .padding(horizontal = 24.dp)
        ) {
            Spacer(Modifier.height(32.dp))

            // Back button
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(
                    Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = textColor
                )
            }

            Spacer(Modifier.height(8.dp))

            // Title label
            Text(
                text = "Title",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = textColor
            )

            Spacer(Modifier.height(12.dp))

            // Title input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                placeholder = { Text("Title", color = textColor.copy(alpha = 0.4f)) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = fieldBackground,
                    focusedContainerColor = fieldBackground,
                    focusedBorderColor = OrangePrimary,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(80.dp)
            )

            Spacer(Modifier.height(20.dp))

            // Description label
            Text(
                text = "description",
                fontSize = 16.sp,
                color = textColor.copy(alpha = 0.6f)
            )

            Spacer(Modifier.height(12.dp))

            // Description input
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                placeholder = { Text("description", color = textColor.copy(alpha = 0.4f)) },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = fieldBackground,
                    focusedContainerColor = fieldBackground,
                    focusedBorderColor = OrangePrimary,
                    unfocusedBorderColor = Color.Transparent,
                    focusedTextColor = textColor,
                    unfocusedTextColor = textColor
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )

            Spacer(Modifier.height(32.dp))

            // Save button
            Button(
                onClick = {
                    if (title.isNotBlank()) {
                        viewModel.addNote(title, description)
                        navController.popBackStack()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                shape = RoundedCornerShape(50),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("Save", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }
        }
    }
}