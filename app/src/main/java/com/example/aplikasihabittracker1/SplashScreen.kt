package com.example.aplikasihabittracker1

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

val OrangePrimary = Color(0xFFF5A623)
val OrangeLight = Color(0xFFFFF3E0)

@Composable
fun SplashScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        // App title at top
        Text(
            text = "HABIT TRACKER & GOAL PLANNER",
            color = OrangePrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(48.dp))

        // Orange checkmark icon
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(120.dp)
                .background(Color.Transparent)
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "Checkmark",
                tint = OrangePrimary,
                modifier = Modifier.size(100.dp)
            )
        }

        Spacer(Modifier.height(48.dp))

        // Tagline
        Text(
            text = "Let's start your good habits today",
            color = OrangePrimary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(4.dp))

        // Dotted divider line
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            repeat(7) {
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .background(OrangePrimary, shape = RoundedCornerShape(50))
                )
                Spacer(Modifier.width(4.dp))
            }
        }

        Spacer(Modifier.height(4.dp))

        Text(
            text = "make every step count",
            color = OrangePrimary,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(40.dp))

        // Start button
        Button(
            onClick = { navController.navigate("login") },
            colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
            shape = RoundedCornerShape(50),
            modifier = Modifier
                .fillMaxWidth(0.6f)
                .height(50.dp)
        ) {
            Text(
                text = "start",
                color = Color.White,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
    }
}